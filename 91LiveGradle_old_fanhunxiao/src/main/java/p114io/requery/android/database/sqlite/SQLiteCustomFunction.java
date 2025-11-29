package p114io.requery.android.database.sqlite;

import p114io.requery.android.database.sqlite.SQLiteDatabase;

/* renamed from: io.requery.android.database.sqlite.SQLiteCustomFunction */
public final class SQLiteCustomFunction {
    public final SQLiteDatabase.CustomFunction callback;
    public final String name;
    public final int numArgs;

    public SQLiteCustomFunction(String str, int i, SQLiteDatabase.CustomFunction customFunction) {
        if (str != null) {
            this.name = str;
            this.numArgs = i;
            this.callback = customFunction;
            return;
        }
        throw new IllegalArgumentException("name must not be null.");
    }

    private String dispatchCallback(String[] strArr) {
        return this.callback.callback(strArr);
    }
}
