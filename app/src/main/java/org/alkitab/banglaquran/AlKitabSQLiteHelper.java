package org.alkitab.banglaquran;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import org.json.JSONObject;

public class AlKitabSQLiteHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "al_kitab_permanent.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE_EDITS = "user_edits";

    public AlKitabSQLiteHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_EDITS + " (" +
                "edit_key TEXT PRIMARY KEY, " +
                "surah INTEGER, " +
                "ayah INTEGER, " +
                "word_idx INTEGER, " +
                "pron TEXT, " +
                "mean TEXT, " +
                "updated_at INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EDITS);
        onCreate(db);
    }

    public void saveEdit(int surah, int ayah, int wordIdx, String pron, String mean) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        String key = surah + "_" + ayah + "_" + wordIdx;
        values.put("edit_key", key);
        values.put("surah", surah);
        values.put("ayah", ayah);
        values.put("word_idx", wordIdx);
        values.put("pron", pron);
        values.put("mean", mean);
        values.put("updated_at", System.currentTimeMillis());
        db.insertWithOnConflict(TABLE_EDITS, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public String getAllEditsJSON() {
        JSONObject root = new JSONObject();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT edit_key, pron, mean FROM " + TABLE_EDITS, null);
        try {
            while (cursor.moveToNext()) {
                JSONObject item = new JSONObject();
                item.put("pron", cursor.getString(1));
                item.put("mean", cursor.getString(2));
                root.put(cursor.getString(0), item);
            }
        } catch (Exception ignored) {
        } finally {
            cursor.close();
        }
        return root.toString();
    }

    public boolean restoreAllEditsJSON(String jsonStr) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.beginTransaction();
        try {
            JSONObject root = new JSONObject(jsonStr);
            db.delete(TABLE_EDITS, null, null);
            java.util.Iterator<String> keys = root.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                JSONObject item = root.getJSONObject(key);
                String[] parts = key.split("_");
                if (parts.length == 3) {
                    ContentValues values = new ContentValues();
                    values.put("edit_key", key);
                    values.put("surah", Integer.parseInt(parts[0]));
                    values.put("ayah", Integer.parseInt(parts[1]));
                    values.put("word_idx", Integer.parseInt(parts[2]));
                    values.put("pron", item.optString("pron", ""));
                    values.put("mean", item.optString("mean", ""));
                    values.put("updated_at", System.currentTimeMillis());
                    db.insertWithOnConflict(TABLE_EDITS, null, values, SQLiteDatabase.CONFLICT_REPLACE);
                }
            }
            db.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            return false;
        } finally {
            db.endTransaction();
        }
    }
}