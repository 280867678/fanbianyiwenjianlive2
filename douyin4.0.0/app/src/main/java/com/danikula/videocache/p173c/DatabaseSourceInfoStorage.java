package com.danikula.videocache.p173c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.danikula.videocache.C2380n;
import com.danikula.videocache.SourceInfo;

/* renamed from: com.danikula.videocache.c.a */
/* loaded from: classes.dex */
class DatabaseSourceInfoStorage extends SQLiteOpenHelper implements SourceInfoStorage {

    /* renamed from: a */
    private static final String f14672a = "SourceInfo";

    /* renamed from: b */
    private static final String f14673b = "_id";

    /* renamed from: c */
    private static final String f14674c = "url";

    /* renamed from: e */
    private static final String f14676e = "mime";

    /* renamed from: g */
    private static final String f14678g = "CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);";

    /* renamed from: d */
    private static final String f14675d = "length";

    /* renamed from: f */
    private static final String[] f14677f = {"_id", "url", f14675d, "mime"};

    /* JADX INFO: Access modifiers changed from: package-private */
    public DatabaseSourceInfoStorage(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        C2380n.m26645a(context);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        C2380n.m26645a(sQLiteDatabase);
        sQLiteDatabase.execSQL(f14678g);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // com.danikula.videocache.p173c.SourceInfoStorage
    /* renamed from: a */
    public SourceInfo mo26727a(String str) {
        Throwable th;
        C2380n.m26645a(str);
        Cursor cursor = null;
        r0 = null;
        SourceInfo a = null;
        try {
            Cursor query = getReadableDatabase().query(f14672a, f14677f, "url=?", new String[]{str}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        a = m26730a(query);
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

    @Override // com.danikula.videocache.p173c.SourceInfoStorage
    /* renamed from: a */
    public void mo26726a(String str, SourceInfo rVar) {
        C2380n.m26641a(str, rVar);
        boolean z = mo26727a(str) != null;
        ContentValues a = m26729a(rVar);
        if (z) {
            getWritableDatabase().update(f14672a, a, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert(f14672a, null, a);
        }
    }

    @Override // com.danikula.videocache.p173c.SourceInfoStorage
    /* renamed from: a */
    public void mo26728a() {
        close();
    }

    /* renamed from: a */
    private SourceInfo m26730a(Cursor cursor) {
        return new SourceInfo(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow(f14675d)), cursor.getString(cursor.getColumnIndexOrThrow("mime")));
    }

    /* renamed from: a */
    private ContentValues m26729a(SourceInfo rVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", rVar.f14750a);
        contentValues.put(f14675d, Long.valueOf(rVar.f14751b));
        contentValues.put("mime", rVar.f14752c);
        return contentValues;
    }
}
