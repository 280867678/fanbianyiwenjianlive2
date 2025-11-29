package p067e.p157g.p158a.p161t;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import p067e.p157g.p158a.Preconditions;
import p067e.p157g.p158a.SourceInfo;

/* renamed from: e.g.a.t.a */
/* loaded from: classes.dex */
public class DatabaseSourceInfoStorage extends SQLiteOpenHelper implements SourceInfoStorage {

    /* renamed from: b */
    public static final String[] f13335b = {"_id", "url", "length", "mime"};

    public DatabaseSourceInfoStorage(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        Preconditions.m8905a(context);
    }

    @Override // p067e.p157g.p158a.p161t.SourceInfoStorage
    /* renamed from: a */
    public SourceInfo mo8853a(String str) {
        Throwable th;
        Preconditions.m8905a(str);
        Cursor cursor = null;
        r0 = null;
        SourceInfo a = null;
        try {
            Cursor query = getReadableDatabase().query("SourceInfo", f13335b, "url=?", new String[]{str}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        a = m8855a(query);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (query != null) {
                query.close();
            }
            return a;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        Preconditions.m8905a(sQLiteDatabase);
        sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // p067e.p157g.p158a.p161t.SourceInfoStorage
    public void release() {
        close();
    }

    @Override // p067e.p157g.p158a.p161t.SourceInfoStorage
    /* renamed from: a */
    public void mo8852a(String str, SourceInfo pVar) {
        Preconditions.m8901a(str, pVar);
        boolean z = mo8853a(str) != null;
        ContentValues a = m8854a(pVar);
        if (z) {
            getWritableDatabase().update("SourceInfo", a, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert("SourceInfo", null, a);
        }
    }

    /* renamed from: a */
    public final SourceInfo m8855a(Cursor cursor) {
        return new SourceInfo(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow("length")), cursor.getString(cursor.getColumnIndexOrThrow("mime")));
    }

    /* renamed from: a */
    public final ContentValues m8854a(SourceInfo pVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", pVar.f13325a);
        contentValues.put("length", Long.valueOf(pVar.f13326b));
        contentValues.put("mime", pVar.f13327c);
        return contentValues;
    }
}
