package d.d.a.y;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import d.d.a.o;
import d.d.a.u;

/* compiled from: DatabaseSourceInfoStorage.java */
/* loaded from: classes.dex */
class a extends SQLiteOpenHelper implements c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7754a = "SourceInfo";

    /* renamed from: c  reason: collision with root package name */
    private static final String f7756c = "url";

    /* renamed from: g  reason: collision with root package name */
    private static final String f7760g = "CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);";

    /* renamed from: b  reason: collision with root package name */
    private static final String f7755b = "_id";

    /* renamed from: d  reason: collision with root package name */
    private static final String f7757d = "length";

    /* renamed from: e  reason: collision with root package name */
    private static final String f7758e = "mime";

    /* renamed from: f  reason: collision with root package name */
    private static final String[] f7759f = {f7755b, "url", f7757d, f7758e};

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        o.a(context);
    }

    @Override // d.d.a.y.c
    public u a(String str) {
        Throwable th;
        o.a(str);
        Cursor cursor = null;
        r0 = null;
        u a2 = null;
        try {
            Cursor query = getReadableDatabase().query(f7754a, f7759f, "url=?", new String[]{str}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        a2 = a(query);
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
            return a2;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        o.a(sQLiteDatabase);
        sQLiteDatabase.execSQL(f7760g);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // d.d.a.y.c
    public void a(String str, u uVar) {
        o.a(str, uVar);
        boolean z = a(str) != null;
        ContentValues a2 = a(uVar);
        if (z) {
            getWritableDatabase().update(f7754a, a2, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert(f7754a, null, a2);
        }
    }

    @Override // d.d.a.y.c
    public void a() {
        close();
    }

    private u a(Cursor cursor) {
        return new u(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow(f7757d)), cursor.getString(cursor.getColumnIndexOrThrow(f7758e)));
    }

    private ContentValues a(u uVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", uVar.f7737a);
        contentValues.put(f7757d, Long.valueOf(uVar.f7738b));
        contentValues.put(f7758e, uVar.f7739c);
        return contentValues;
    }
}
