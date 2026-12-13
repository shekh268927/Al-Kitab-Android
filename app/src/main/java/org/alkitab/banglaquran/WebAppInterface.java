package org.alkitab.banglaquran;

import android.content.Context;
import android.webkit.JavascriptInterface;

public class WebAppInterface {
    private final AlKitabSQLiteHelper dbHelper;

    public WebAppInterface(Context context) {
        this.dbHelper = new AlKitabSQLiteHelper(context);
    }

    @JavascriptInterface
    public void savePermanentEdit(int surah, int ayah, int wordIdx, String pron, String mean) {
        dbHelper.saveEdit(surah, ayah, wordIdx, pron, mean);
    }

    @JavascriptInterface
    public String loadAllPermanentEdits() {
        return dbHelper.getAllEditsJSON();
    }

    @JavascriptInterface
    public boolean importPermanentEdits(String jsonStr) {
        return dbHelper.restoreAllEditsJSON(jsonStr);
    }
}