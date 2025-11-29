package com.google.android.exoplayer2.upstream.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.util.Assertions;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class CacheFileMetadataIndex {

    /* renamed from: a */
    public static final String[] f19346a = {VUserManagerService.TAG_NAME, "length", "last_touch_timestamp"};

    /* renamed from: b */
    public final DatabaseProvider f19347b;

    /* renamed from: c */
    public String f19348c;

    public CacheFileMetadataIndex(DatabaseProvider databaseProvider) {
        this.f19347b = databaseProvider;
    }

    @WorkerThread
    /* renamed from: a */
    public void m25869a(long j) throws DatabaseIOException {
        try {
            String hexString = Long.toHexString(j);
            this.f19348c = m25867a(hexString);
            if (VersionTable.m29602a(this.f19347b.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f19347b.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                VersionTable.m29601a(writableDatabase, 2, hexString, 1);
                m25868a(writableDatabase, this.f19348c);
                String str = this.f19348c;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 108);
                sb.append("CREATE TABLE ");
                sb.append(str);
                sb.append(" ");
                sb.append("(name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                writableDatabase.execSQL(sb.toString());
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @WorkerThread
    /* renamed from: b */
    public void m25863b(String str) throws DatabaseIOException {
        Assertions.m25717a(this.f19348c);
        try {
            this.f19347b.getWritableDatabase().delete(this.f19348c, "name = ?", new String[]{str});
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: b */
    public final Cursor m25864b() {
        Assertions.m25717a(this.f19348c);
        return this.f19347b.getReadableDatabase().query(this.f19348c, f19346a, null, null, null, null, null);
    }

    @WorkerThread
    /* renamed from: a */
    public Map<String, CacheFileMetadata> m25870a() throws DatabaseIOException {
        try {
            Cursor b = m25864b();
            HashMap hashMap = new HashMap(b.getCount());
            while (b.moveToNext()) {
                hashMap.put(b.getString(0), new CacheFileMetadata(b.getLong(1), b.getLong(2)));
            }
            if (b != null) {
                b.close();
            }
            return hashMap;
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public void m25866a(String str, long j, long j2) throws DatabaseIOException {
        Assertions.m25717a(this.f19348c);
        try {
            SQLiteDatabase writableDatabase = this.f19347b.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put(VUserManagerService.TAG_NAME, str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow(this.f19348c, null, contentValues);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public void m25865a(Set<String> set) throws DatabaseIOException {
        Assertions.m25717a(this.f19348c);
        try {
            SQLiteDatabase writableDatabase = this.f19347b.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                writableDatabase.delete(this.f19348c, "name = ?", new String[]{it.next()});
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: a */
    public static void m25868a(SQLiteDatabase sQLiteDatabase, String str) {
        String valueOf = String.valueOf(str);
        sQLiteDatabase.execSQL(valueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(valueOf) : new String("DROP TABLE IF EXISTS "));
    }

    /* renamed from: a */
    public static String m25867a(String str) {
        String valueOf = String.valueOf(str);
        return valueOf.length() != 0 ? "ExoPlayerCacheFileMetadata".concat(valueOf) : new String("ExoPlayerCacheFileMetadata");
    }
}
