package p063c.p099g.p100a.p103v;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.analytics.pro.C6827aq;
import p063c.p099g.p100a.C1523m;
import p063c.p099g.p100a.C1530r;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: c.g.a.v.a */
/* loaded from: classes.dex */
class C1545a extends SQLiteOpenHelper implements AbstractC1547c {

    /* renamed from: a */
    private static final String[] f6989a = {C6827aq.f27042d, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, "length", IMediaFormat.KEY_MIME};

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1545a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        C1523m.m21532d(context);
    }

    /* renamed from: D */
    private C1530r m21482D(Cursor cursor) {
        return new C1530r(cursor.getString(cursor.getColumnIndexOrThrow(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL)), cursor.getLong(cursor.getColumnIndexOrThrow("length")), cursor.getString(cursor.getColumnIndexOrThrow(IMediaFormat.KEY_MIME)));
    }

    /* renamed from: n */
    private ContentValues m21481n(C1530r c1530r) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, c1530r.f6978a);
        contentValues.put("length", Long.valueOf(c1530r.f6979b));
        contentValues.put(IMediaFormat.KEY_MIME, c1530r.f6980c);
        return contentValues;
    }

    @Override // p063c.p099g.p100a.p103v.AbstractC1547c
    /* renamed from: b */
    public void mo21480b(String str, C1530r c1530r) {
        C1523m.m21535a(str, c1530r);
        boolean z = mo21479d(str) != null;
        ContentValues m21481n = m21481n(c1530r);
        if (z) {
            getWritableDatabase().update("SourceInfo", m21481n, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert("SourceInfo", null, m21481n);
        }
    }

    @Override // p063c.p099g.p100a.p103v.AbstractC1547c
    /* renamed from: d */
    public C1530r mo21479d(String str) {
        Throwable th;
        Cursor cursor;
        C1523m.m21532d(str);
        C1530r c1530r = null;
        try {
            cursor = getReadableDatabase().query("SourceInfo", f6989a, "url=?", new String[]{str}, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        c1530r = m21482D(cursor);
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
            return c1530r;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        C1523m.m21532d(sQLiteDatabase);
        sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // p063c.p099g.p100a.p103v.AbstractC1547c
    public void release() {
        close();
    }
}
