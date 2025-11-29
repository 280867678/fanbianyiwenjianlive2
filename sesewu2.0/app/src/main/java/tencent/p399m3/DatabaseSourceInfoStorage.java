package tencent.p399m3;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Objects;
import tencent.p306j3.SourceInfo;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: tencent.m3.a */
/* loaded from: classes.dex */
public class DatabaseSourceInfoStorage extends SQLiteOpenHelper implements SourceInfoStorage {

    /* renamed from: a */
    public static final String[] f13647a = {"_id", IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, "length", IMediaFormat.KEY_MIME};

    public DatabaseSourceInfoStorage(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        Objects.requireNonNull(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    @Override // tencent.p399m3.SourceInfoStorage
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p306j3.SourceInfo mo7072b(java.lang.String r9) {
        /*
            r8 = this;
            java.util.Objects.requireNonNull(r9)
            android.database.sqlite.SQLiteDatabase r0 = r8.getReadableDatabase()
            java.lang.String[] r2 = tencent.p399m3.DatabaseSourceInfoStorage.f13647a
            r1 = 1
            java.lang.String[] r4 = new java.lang.String[r1]
            r1 = 0
            r4[r1] = r9
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.String r1 = "SourceInfo"
            java.lang.String r3 = "url=?"
            android.database.Cursor r9 = r0.query(r1, r2, r3, r4, r5, r6, r7)
            if (r9 == 0) goto L53
            boolean r0 = r9.moveToFirst()     // Catch: java.lang.Throwable -> L47
            if (r0 != 0) goto L23
            goto L53
        L23:
            tencent.j3.q r0 = new tencent.j3.q     // Catch: java.lang.Throwable -> L47
            java.lang.String r1 = "url"
            int r1 = r9.getColumnIndexOrThrow(r1)     // Catch: java.lang.Throwable -> L47
            java.lang.String r1 = r9.getString(r1)     // Catch: java.lang.Throwable -> L47
            java.lang.String r2 = "length"
            int r2 = r9.getColumnIndexOrThrow(r2)     // Catch: java.lang.Throwable -> L47
            long r2 = r9.getLong(r2)     // Catch: java.lang.Throwable -> L47
            java.lang.String r4 = "mime"
            int r4 = r9.getColumnIndexOrThrow(r4)     // Catch: java.lang.Throwable -> L47
            java.lang.String r4 = r9.getString(r4)     // Catch: java.lang.Throwable -> L47
            r0.<init>(r1, r2, r4)     // Catch: java.lang.Throwable -> L47
            goto L54
        L47:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L49
        L49:
            r1 = move-exception
            r9.close()     // Catch: java.lang.Throwable -> L4e
            goto L52
        L4e:
            r9 = move-exception
            r0.addSuppressed(r9)
        L52:
            throw r1
        L53:
            r0 = 0
        L54:
            if (r9 == 0) goto L59
            r9.close()
        L59:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p399m3.DatabaseSourceInfoStorage.mo7072b(java.lang.String):tencent.j3.q");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        Objects.requireNonNull(sQLiteDatabase);
        sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // tencent.p399m3.SourceInfoStorage
    /* renamed from: q */
    public void mo7071q(String str, SourceInfo qVar) {
        Object[] objArr = {str, qVar};
        for (int i = 0; i < 2; i++) {
            Objects.requireNonNull(objArr[i]);
        }
        boolean z = mo7072b(str) != null;
        ContentValues contentValues = new ContentValues();
        contentValues.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, qVar.f11418a);
        contentValues.put("length", Long.valueOf(qVar.f11419b));
        contentValues.put(IMediaFormat.KEY_MIME, qVar.f11420c);
        if (z) {
            getWritableDatabase().update("SourceInfo", contentValues, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert("SourceInfo", null, contentValues);
        }
    }

    @Override // tencent.p399m3.SourceInfoStorage
    public void release() {
        close();
    }
}
