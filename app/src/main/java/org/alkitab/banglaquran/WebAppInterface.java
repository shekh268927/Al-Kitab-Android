package org.alkitab.banglaquran;
import android.content.Context;
import android.webkit.JavascriptInterface;
public class WebAppInterface {
    private final AlKitabSQLiteHelper db;
    public WebAppInterface(Context c) { db = new AlKitabSQLiteHelper(c); }
    @JavascriptInterface public void savePermanentEdit(int s, int a, int w, String p, String m) { db.saveEdit(s, a, w, p, m); }
    @JavascriptInterface public String loadAllPermanentEdits() { return db.getAllEditsJSON(); }
    @JavascriptInterface public boolean importPermanentEdits(String j) { return db.restoreAllEditsJSON(j); }
}