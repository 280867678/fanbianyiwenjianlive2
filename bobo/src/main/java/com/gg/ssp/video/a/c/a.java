package com.gg.ssp.video.a.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.gg.ssp.video.a.s;
import com.gg.ssp.video.a.z;
import com.tomato.ijk.media.player.misc.IMediaFormat;

/* access modifiers changed from: package-private */
/* compiled from: DatabaseSourceInfoStorage */
public class a extends SQLiteOpenHelper implements c {
    private static final String[] a = {TransferTable.COLUMN_ID, "url", "length", IMediaFormat.KEY_MIME};

    a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        s.a(context);
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        s.a(sQLiteDatabase);
        sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0038  */
    @Override // com.gg.ssp.video.a.c.c
    public z a(String str) {
        Throwable th;
        s.a(str);
        Cursor cursor = null;
        r0 = null;
        z zVar = null;
        try {
            Cursor query = getReadableDatabase().query("SourceInfo", a, "url=?", new String[]{str}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        zVar = a(query);
                    }
                } catch (Throwable th2) {
                    cursor = query;
                    th = th2;
                    if (cursor != null) {
                    }
                    throw th;
                }
            }
            if (query != null) {
                query.close();
            }
            return zVar;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    @Override // com.gg.ssp.video.a.c.c
    public void a(String str, z zVar) {
        s.a(str, zVar);
        boolean z = a(str) != null;
        ContentValues a2 = a(zVar);
        if (z) {
            getWritableDatabase().update("SourceInfo", a2, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert("SourceInfo", null, a2);
        }
    }

    private z a(Cursor cursor) {
        return new z(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow("length")), cursor.getString(cursor.getColumnIndexOrThrow(IMediaFormat.KEY_MIME)));
    }

    private ContentValues a(z zVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", zVar.a);
        contentValues.put("length", Long.valueOf(zVar.b));
        contentValues.put(IMediaFormat.KEY_MIME, zVar.c);
        return contentValues;
    }
}
