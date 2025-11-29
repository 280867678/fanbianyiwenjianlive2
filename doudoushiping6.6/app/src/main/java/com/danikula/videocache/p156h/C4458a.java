package com.danikula.videocache.p156h;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.danikula.videocache.C4475o;
import com.danikula.videocache.C4481t;
import com.danikula.videocache.p150c.C4428d;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.danikula.videocache.h.a */
/* loaded from: classes2.dex */
class C4458a extends SQLiteOpenHelper implements AbstractC4460c {

    /* renamed from: b */
    private static final String f13003b = "SourceInfo";

    /* renamed from: c */
    private static final String f13004c = "_id";

    /* renamed from: d */
    private static final String f13005d = "url";

    /* renamed from: g */
    private static final String f13008g = "mime";

    /* renamed from: i */
    private static final String f13010i = "CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER,save_time INTEGER);";

    /* renamed from: a */
    public Context f13011a;

    /* renamed from: e */
    private static final String f13006e = "length";

    /* renamed from: f */
    private static final String f13007f = "save_time";

    /* renamed from: h */
    private static final String[] f13009h = {"_id", "url", f13006e, f13007f, "mime"};

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4458a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 2);
        C4475o.m55617a(context);
        this.f13011a = context;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        C4475o.m55617a(sQLiteDatabase);
        sQLiteDatabase.execSQL(f13010i);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // com.danikula.videocache.p156h.AbstractC4460c
    /* renamed from: a */
    public Context mo55692a() {
        return this.f13011a;
    }

    @Override // com.danikula.videocache.p156h.AbstractC4460c
    /* renamed from: a */
    public C4481t mo55691a(String str) {
        Throwable th;
        C4475o.m55617a(str);
        Cursor cursor = null;
        r0 = null;
        C4481t a = null;
        try {
            Cursor query = getReadableDatabase().query(f13003b, f13009h, "url=?", new String[]{C4428d.m55822f(str)}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        a = m55695a(query);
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

    @Override // com.danikula.videocache.p156h.AbstractC4460c
    /* renamed from: b */
    public List<C4481t> mo55689b() {
        Throwable th;
        Cursor cursor = null;
        r0 = null;
        List<C4481t> b = null;
        try {
            Cursor query = getReadableDatabase().query(f13003b, f13009h, null, null, null, null, "save_time DES");
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        b = m55693b(query);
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
            return b;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.danikula.videocache.p156h.AbstractC4460c
    /* renamed from: a */
    public void mo55690a(String str, C4481t tVar) {
        C4475o.m55613a(str, tVar);
        String f = C4428d.m55822f(str);
        boolean z = mo55691a(f) != null;
        ContentValues a = m55694a(tVar);
        if (z) {
            getWritableDatabase().update(f13003b, a, "url=?", new String[]{f});
        } else {
            getWritableDatabase().insert(f13003b, null, a);
        }
    }

    @Override // com.danikula.videocache.p156h.AbstractC4460c
    /* renamed from: c */
    public void mo55688c() {
        close();
    }

    /* renamed from: a */
    private C4481t m55695a(Cursor cursor) {
        return new C4481t(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow(f13006e)), cursor.getLong(cursor.getColumnIndexOrThrow(f13007f)), cursor.getString(cursor.getColumnIndexOrThrow("mime")));
    }

    /* renamed from: b */
    private List<C4481t> m55693b(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (!cursor.moveToFirst()) {
            return arrayList;
        }
        do {
            arrayList.add(m55695a(cursor));
        } while (cursor.moveToNext());
        return arrayList;
    }

    /* renamed from: a */
    private ContentValues m55694a(C4481t tVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", tVar.f13087a);
        contentValues.put(f13006e, Long.valueOf(tVar.f13088b));
        contentValues.put(f13007f, Long.valueOf(tVar.f13089c));
        contentValues.put("mime", tVar.f13090d);
        return contentValues;
    }
}
