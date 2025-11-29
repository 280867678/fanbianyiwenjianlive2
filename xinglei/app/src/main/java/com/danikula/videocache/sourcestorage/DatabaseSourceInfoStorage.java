package com.danikula.videocache.sourcestorage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.danikula.videocache.file.FileNameUtil;
import com.danikula.videocache.server.Preconditions;
import com.danikula.videocache.server.SourceInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
class DatabaseSourceInfoStorage extends SQLiteOpenHelper implements SourceInfoStorage {
    private static final String COLUMN_ID = "_id";
    private static final String COLUMN_MIME = "mime";
    private static final String COLUMN_URL = "url";
    private static final String CREATE_SQL = "CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER,save_time INTEGER);";
    private static final String TABLE = "SourceInfo";
    public Context mContext;
    private static final String COLUMN_LENGTH = "length";
    private static final String COLUMN_SAVE_TIME_LENGTH = "save_time";
    private static final String[] ALL_COLUMNS = {"_id", "url", COLUMN_LENGTH, COLUMN_SAVE_TIME_LENGTH, "mime"};

    /* JADX INFO: Access modifiers changed from: package-private */
    public DatabaseSourceInfoStorage(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 2);
        Preconditions.checkNotNull(context);
        this.mContext = context;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        Preconditions.checkNotNull(sQLiteDatabase);
        sQLiteDatabase.execSQL(CREATE_SQL);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // com.danikula.videocache.sourcestorage.SourceInfoStorage
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.danikula.videocache.sourcestorage.SourceInfoStorage
    public SourceInfo get(String str) {
        Throwable th;
        Preconditions.checkNotNull(str);
        Cursor cursor = null;
        r0 = null;
        SourceInfo convert = null;
        try {
            Cursor query = getReadableDatabase().query(TABLE, ALL_COLUMNS, "url=?", new String[]{FileNameUtil.getUrl(str)}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        convert = convert(query);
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
            return convert;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.danikula.videocache.sourcestorage.SourceInfoStorage
    public List<SourceInfo> getAll() {
        Throwable th;
        Cursor cursor = null;
        r0 = null;
        List<SourceInfo> convertAll = null;
        try {
            Cursor query = getReadableDatabase().query(TABLE, ALL_COLUMNS, null, null, null, null, "save_time DES");
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        convertAll = convertAll(query);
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
            return convertAll;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.danikula.videocache.sourcestorage.SourceInfoStorage
    public void put(String str, SourceInfo sourceInfo) {
        Preconditions.checkAllNotNull(str, sourceInfo);
        String url = FileNameUtil.getUrl(str);
        boolean z = get(url) != null;
        ContentValues convert = convert(sourceInfo);
        if (z) {
            getWritableDatabase().update(TABLE, convert, "url=?", new String[]{url});
        } else {
            getWritableDatabase().insert(TABLE, null, convert);
        }
    }

    @Override // com.danikula.videocache.sourcestorage.SourceInfoStorage
    public void release() {
        close();
    }

    private SourceInfo convert(Cursor cursor) {
        return new SourceInfo(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_LENGTH)), cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_SAVE_TIME_LENGTH)), cursor.getString(cursor.getColumnIndexOrThrow("mime")));
    }

    private List<SourceInfo> convertAll(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (!cursor.moveToFirst()) {
            return arrayList;
        }
        do {
            arrayList.add(convert(cursor));
        } while (cursor.moveToNext());
        return arrayList;
    }

    private ContentValues convert(SourceInfo sourceInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", sourceInfo.url);
        contentValues.put(COLUMN_LENGTH, Long.valueOf(sourceInfo.length));
        contentValues.put(COLUMN_SAVE_TIME_LENGTH, Long.valueOf(sourceInfo.save_time));
        contentValues.put("mime", sourceInfo.mime);
        return contentValues;
    }
}
