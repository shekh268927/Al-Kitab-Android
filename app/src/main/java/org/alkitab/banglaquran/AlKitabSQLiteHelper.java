package org.alkitab.banglaquran;
import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;
import org.json.JSONObject;
import java.util.Iterator;

public class AlKitabSQLiteHelper extends SQLiteOpenHelper {
    public AlKitabSQLiteHelper(Context c) { super(c, "al_kitab_permanent.db", null, 1); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE user_edits (edit_key TEXT PRIMARY KEY, pron TEXT, mean TEXT)");
    }
    @Override public void onUpgrade(SQLiteDatabase db, int o, int n) {
        db.execSQL("DROP TABLE IF EXISTS user_edits"); onCreate(db);
    }
    public void saveEdit(int s, int a, int w, String p, String m) {
        ContentValues v = new ContentValues();
        v.put("edit_key", s + "_" + a + "_" + w); v.put("pron", p); v.put("mean", m);
        getWritableDatabase().insertWithOnConflict("user_edits", null, v, SQLiteDatabase.CONFLICT_REPLACE);
    }
    public String getAllEditsJSON() {
        JSONObject r = new JSONObject();
        Cursor c = getReadableDatabase().rawQuery("SELECT edit_key, pron, mean FROM user_edits", null);
        try {
            while (c.moveToNext()) {
                JSONObject o = new JSONObject();
                o.put("pron", c.getString(1)); o.put("mean", c.getString(2));
                r.put(c.getString(0), o);
            }
        } catch (Exception ignored) {} finally { c.close(); }
        return r.toString();
    }
    public boolean restoreAllEditsJSON(String j) {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            JSONObject r = new JSONObject(j);
            db.delete("user_edits", null, null);
            Iterator<String> k = r.keys();
            while (k.hasNext()) {
                String key = k.next(); JSONObject o = r.getJSONObject(key);
                ContentValues v = new ContentValues();
                v.put("edit_key", key); v.put("pron", o.optString("pron", "")); v.put("mean", o.optString("mean", ""));
                db.insertWithOnConflict("user_edits", null, v, SQLiteDatabase.CONFLICT_REPLACE);
            }
            db.setTransactionSuccessful(); return true;
        } catch (Exception e) { return false; } finally { db.endTransaction(); }
    }
}