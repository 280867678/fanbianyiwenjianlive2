package p063c.p099g.p100a.p103v;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.analytics.pro.C6485aq;
import p063c.p099g.p100a.C1508m;
import p063c.p099g.p100a.C1515r;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: c.g.a.v.a */
/* loaded from: classes.dex */
class C1530a extends SQLiteOpenHelper implements AbstractC1532c {

    /* renamed from: a */
    private static final String[] f6984a = {C6485aq.f26284d, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, "length", IMediaFormat.KEY_MIME};

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1530a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        C1508m.m20502d(context);
    }

    /* renamed from: B */
    private C1515r m20452B(Cursor cursor) {
        return new C1515r(cursor.getString(cursor.getColumnIndexOrThrow(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL)), cursor.getLong(cursor.getColumnIndexOrThrow("length")), cursor.getString(cursor.getColumnIndexOrThrow(IMediaFormat.KEY_MIME)));
    }

    /* renamed from: l */
    private ContentValues m20451l(C1515r c1515r) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, c1515r.f6973a);
        contentValues.put("length", Long.valueOf(c1515r.f6974b));
        contentValues.put(IMediaFormat.KEY_MIME, c1515r.f6975c);
        return contentValues;
    }

    @Override // p063c.p099g.p100a.p103v.AbstractC1532c
    /* renamed from: b */
    public void mo20450b(String str, C1515r c1515r) {
        C1508m.m20505a(str, c1515r);
        boolean z = mo20449d(str) != null;
        ContentValues m20451l = m20451l(c1515r);
        if (z) {
            getWritableDatabase().update("SourceInfo", m20451l, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert("SourceInfo", null, m20451l);
        }
    }

    @Override // p063c.p099g.p100a.p103v.AbstractC1532c
    /* renamed from: d */
    public C1515r mo20449d(String str) {
        Throwable th;
        Cursor cursor;
        C1508m.m20502d(str);
        C1515r c1515r = null;
        try {
            cursor = getReadableDatabase().query("SourceInfo", f6984a, "url=?", new String[]{str}, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        c1515r = m20452B(cursor);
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
            return c1515r;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        C1508m.m20502d(sQLiteDatabase);
        sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // p063c.p099g.p100a.p103v.AbstractC1532c
    public void release() {
        close();
    }
}
