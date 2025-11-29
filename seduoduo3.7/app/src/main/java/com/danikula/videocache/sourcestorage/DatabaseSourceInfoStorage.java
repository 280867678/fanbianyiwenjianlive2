package com.danikula.videocache.sourcestorage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.danikula.videocache.Preconditions;
import com.danikula.videocache.SourceInfo;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* loaded from: classes.dex */
public class DatabaseSourceInfoStorage extends SQLiteOpenHelper implements SourceInfoStorage {

    /* renamed from: a */
    public static final String[] f12614a = {"_id", "url", "length", IMediaFormat.KEY_MIME};

    public DatabaseSourceInfoStorage(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        Preconditions.m31714a(context);
    }

    @Override // com.danikula.videocache.sourcestorage.SourceInfoStorage
    /* renamed from: a */
    public SourceInfo mo31661a(String str) {
        Preconditions.m31714a(str);
        Cursor query = getReadableDatabase().query("SourceInfo", f12614a, "url=?", new String[]{str}, null, null, null);
        SourceInfo sourceInfo = null;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    sourceInfo = m31663a(query);
                }
            } finally {
                try {
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (query != null) {
            query.close();
        }
        return sourceInfo;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        Preconditions.m31714a(sQLiteDatabase);
        sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // com.danikula.videocache.sourcestorage.SourceInfoStorage
    public void release() {
        close();
    }

    @Override // com.danikula.videocache.sourcestorage.SourceInfoStorage
    /* renamed from: a */
    public void mo31660a(String str, SourceInfo sourceInfo) {
        Preconditions.m31710a(str, sourceInfo);
        boolean z = mo31661a(str) != null;
        ContentValues a = m31662a(sourceInfo);
        if (z) {
            getWritableDatabase().update("SourceInfo", a, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert("SourceInfo", null, a);
        }
    }

    /* renamed from: a */
    public final SourceInfo m31663a(Cursor cursor) {
        return new SourceInfo(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow("length")), cursor.getString(cursor.getColumnIndexOrThrow(IMediaFormat.KEY_MIME)));
    }

    /* renamed from: a */
    public final ContentValues m31662a(SourceInfo sourceInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", sourceInfo.f12604a);
        contentValues.put("length", Long.valueOf(sourceInfo.f12605b));
        contentValues.put(IMediaFormat.KEY_MIME, sourceInfo.f12606c);
        return contentValues;
    }
}
