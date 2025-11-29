package com.danikula.videocache.p154c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.danikula.videocache.C2032n;
import com.danikula.videocache.SourceInfo;

/* renamed from: com.danikula.videocache.c.a */
/* loaded from: classes.dex */
class DatabaseSourceInfoStorage extends SQLiteOpenHelper implements SourceInfoStorage {

    /* renamed from: a */
    private static final String f12734a = "SourceInfo";

    /* renamed from: b */
    private static final String f12735b = "_id";

    /* renamed from: c */
    private static final String f12736c = "url";

    /* renamed from: e */
    private static final String f12738e = "mime";

    /* renamed from: g */
    private static final String f12740g = "CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);";

    /* renamed from: d */
    private static final String f12737d = "length";

    /* renamed from: f */
    private static final String[] f12739f = {"_id", "url", f12737d, "mime"};

    /* JADX INFO: Access modifiers changed from: package-private */
    public DatabaseSourceInfoStorage(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        C2032n.m23962a(context);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        C2032n.m23962a(sQLiteDatabase);
        sQLiteDatabase.execSQL(f12740g);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // com.danikula.videocache.p154c.SourceInfoStorage
    /* renamed from: a */
    public SourceInfo mo24044a(String str) {
        Throwable th;
        C2032n.m23962a(str);
        Cursor cursor = null;
        r0 = null;
        SourceInfo a = null;
        try {
            Cursor query = getReadableDatabase().query(f12734a, f12739f, "url=?", new String[]{str}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        a = m24047a(query);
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

    @Override // com.danikula.videocache.p154c.SourceInfoStorage
    /* renamed from: a */
    public void mo24043a(String str, SourceInfo rVar) {
        C2032n.m23958a(str, rVar);
        boolean z = mo24044a(str) != null;
        ContentValues a = m24046a(rVar);
        if (z) {
            getWritableDatabase().update(f12734a, a, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert(f12734a, null, a);
        }
    }

    @Override // com.danikula.videocache.p154c.SourceInfoStorage
    /* renamed from: a */
    public void mo24045a() {
        close();
    }

    /* renamed from: a */
    private SourceInfo m24047a(Cursor cursor) {
        return new SourceInfo(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow(f12737d)), cursor.getString(cursor.getColumnIndexOrThrow("mime")));
    }

    /* renamed from: a */
    private ContentValues m24046a(SourceInfo rVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", rVar.f12812a);
        contentValues.put(f12737d, Long.valueOf(rVar.f12813b));
        contentValues.put("mime", rVar.f12814c);
        return contentValues;
    }
}
