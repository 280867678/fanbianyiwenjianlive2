package d.e.b.e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.duoduo.dj.App;
import com.duoduo.util.v0.a;

/* compiled from: KVDbHelper.java */
/* loaded from: classes.dex */
public class c extends SQLiteOpenHelper {
    public static final String KEY = "Key";
    public static final String NAME = "Name";
    public static final String TABLE_STRING = "StringTable";
    public static final String VALUE = "Value";

    /* renamed from: a  reason: collision with root package name */
    private static final String f7813a = "KVDbHelper";

    /* renamed from: b  reason: collision with root package name */
    private static final String f7814b = "duoduo_kv.db";

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public c(int i2) {
        super((Context) App.e(), f7814b, (SQLiteDatabase.CursorFactory) null, i2);
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        b(sQLiteDatabase);
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS StringTable ( _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, Name VARCHAR(32) NOT NULL, Key VARCHAR(32) NOT NULL, Value TEXT );");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idxTString_ALL ON StringTable(Name,Key);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getReadableDatabase() {
        a.c(f7813a, "读数据库");
        return super.getWritableDatabase();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        a.c(f7813a, "写数据库");
        return super.getWritableDatabase();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
        if (r0.isClosed() == false) goto L_0x002f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(android.database.sqlite.SQLiteDatabase r5, java.lang.String r6, java.lang.String r7) {
        /*
            r4 = this;
            r0 = 0
            r1 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x0033, Exception -> 0x0035
            r2.<init>()     // Catch: all -> 0x0033, Exception -> 0x0035
            java.lang.String r3 = "SELECT * FROM "
            r2.append(r3)     // Catch: all -> 0x0033, Exception -> 0x0035
            r2.append(r6)     // Catch: all -> 0x0033, Exception -> 0x0035
            java.lang.String r6 = " LIMIT 0"
            r2.append(r6)     // Catch: all -> 0x0033, Exception -> 0x0035
            java.lang.String r6 = r2.toString()     // Catch: all -> 0x0033, Exception -> 0x0035
            android.database.Cursor r0 = r5.rawQuery(r6, r0)     // Catch: all -> 0x0033, Exception -> 0x0035
            if (r0 == 0) goto L_0x0027
            int r5 = r0.getColumnIndex(r7)     // Catch: all -> 0x0033, Exception -> 0x0035
            r6 = -1
            if (r5 == r6) goto L_0x0027
            r5 = 1
            r1 = 1
        L_0x0027:
            if (r0 == 0) goto L_0x0042
            boolean r5 = r0.isClosed()
            if (r5 != 0) goto L_0x0042
        L_0x002f:
            r0.close()
            goto L_0x0042
        L_0x0033:
            r5 = move-exception
            goto L_0x0043
        L_0x0035:
            r5 = move-exception
            r5.printStackTrace()     // Catch: all -> 0x0033
            if (r0 == 0) goto L_0x0042
            boolean r5 = r0.isClosed()
            if (r5 != 0) goto L_0x0042
            goto L_0x002f
        L_0x0042:
            return r1
        L_0x0043:
            if (r0 == 0) goto L_0x004e
            boolean r6 = r0.isClosed()
            if (r6 != 0) goto L_0x004e
            r0.close()
        L_0x004e:
            goto L_0x0050
        L_0x004f:
            throw r5
        L_0x0050:
            goto L_0x004f
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.e.c.a(android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String):boolean");
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        if (!a(sQLiteDatabase, str, str2)) {
            sQLiteDatabase.execSQL("ALTER TABLE " + str + " ADD COLUMN " + str2 + " " + str3);
        }
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        if (!a(sQLiteDatabase, str, str2)) {
            sQLiteDatabase.execSQL("ALTER TABLE " + str + " ADD COLUMN " + str2 + " " + str3 + " DEFAULT " + str4);
        }
    }
}
