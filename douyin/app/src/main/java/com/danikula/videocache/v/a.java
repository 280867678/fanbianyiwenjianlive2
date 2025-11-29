package com.danikula.videocache.v;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.danikula.videocache.n;
import com.danikula.videocache.r;

/* compiled from: DatabaseSourceInfoStorage.java */
/* loaded from: classes.dex */
class a extends SQLiteOpenHelper implements c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4385a = "SourceInfo";

    /* renamed from: b  reason: collision with root package name */
    private static final String f4386b = "_id";

    /* renamed from: c  reason: collision with root package name */
    private static final String f4387c = "url";
    private static final String e = "mime";
    private static final String g = "CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);";

    /* renamed from: d  reason: collision with root package name */
    private static final String f4388d = "length";
    private static final String[] f = {"_id", "url", f4388d, "mime"};

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        n.a(context);
    }

    @Override // com.danikula.videocache.v.c
    public void a(String str, r rVar) {
        n.a(str, rVar);
        boolean z = get(str) != null;
        ContentValues a2 = a(rVar);
        if (z) {
            getWritableDatabase().update(f4385a, a2, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert(f4385a, null, a2);
        }
    }

    @Override // com.danikula.videocache.v.c
    public r get(String str) {
        Throwable th;
        n.a(str);
        Cursor cursor = null;
        r0 = null;
        r a2 = null;
        try {
            Cursor query = getReadableDatabase().query(f4385a, f, "url=?", new String[]{str}, null, null, null);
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
        n.a(sQLiteDatabase);
        sQLiteDatabase.execSQL(g);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // com.danikula.videocache.v.c
    public void release() {
        close();
    }

    private r a(Cursor cursor) {
        return new r(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow(f4388d)), cursor.getString(cursor.getColumnIndexOrThrow("mime")));
    }

    private ContentValues a(r rVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", rVar.f4371a);
        contentValues.put(f4388d, Long.valueOf(rVar.f4372b));
        contentValues.put("mime", rVar.f4373c);
        return contentValues;
    }
}
