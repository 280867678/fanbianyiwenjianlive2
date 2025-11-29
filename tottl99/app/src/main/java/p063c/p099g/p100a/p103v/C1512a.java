package p063c.p099g.p100a.p103v;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.analytics.pro.C6458aq;
import p063c.p099g.p100a.C1490m;
import p063c.p099g.p100a.C1497r;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;
import p485tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: c.g.a.v.a */
/* loaded from: classes.dex */
class C1512a extends SQLiteOpenHelper implements AbstractC1514c {

    /* renamed from: a */
    private static final String[] f6978a = {C6458aq.f24123d, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, "length", IMediaFormat.KEY_MIME};

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1512a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        C1490m.m7552d(context);
    }

    /* renamed from: B */
    private C1497r m7608B(Cursor cursor) {
        return new C1497r(cursor.getString(cursor.getColumnIndexOrThrow(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL)), cursor.getLong(cursor.getColumnIndexOrThrow("length")), cursor.getString(cursor.getColumnIndexOrThrow(IMediaFormat.KEY_MIME)));
    }

    /* renamed from: l */
    private ContentValues m7609l(C1497r c1497r) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, c1497r.f6967a);
        contentValues.put("length", Long.valueOf(c1497r.f6968b));
        contentValues.put(IMediaFormat.KEY_MIME, c1497r.f6969c);
        return contentValues;
    }

    @Override // p063c.p099g.p100a.p103v.AbstractC1514c
    /* renamed from: b */
    public void mo6858b(String str, C1497r c1497r) {
        C1490m.m7549a(str, c1497r);
        boolean z = mo6859d(str) != null;
        ContentValues m7609l = m7609l(c1497r);
        if (z) {
            getWritableDatabase().update("SourceInfo", m7609l, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert("SourceInfo", null, m7609l);
        }
    }

    @Override // p063c.p099g.p100a.p103v.AbstractC1514c
    /* renamed from: d */
    public C1497r mo6859d(String str) {
        Throwable th;
        Cursor cursor;
        C1490m.m7552d(str);
        C1497r c1497r = null;
        try {
            cursor = getReadableDatabase().query("SourceInfo", f6978a, "url=?", new String[]{str}, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        c1497r = m7608B(cursor);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return c1497r;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        C1490m.m7552d(sQLiteDatabase);
        sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // p063c.p099g.p100a.p103v.AbstractC1514c
    public void release() {
        close();
    }
}
