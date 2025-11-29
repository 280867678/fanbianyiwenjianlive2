package tencent.p743x6;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import tencent.p676v1.C5708a;
import tencent.p772y4.DatabaseIOException;
import tencent.p772y4.DatabaseProvider;

/* renamed from: tencent.x6.h */
/* loaded from: classes.dex */
public final class CacheFileMetadataIndex {

    /* renamed from: c */
    public static final String[] f25262c = {"name", "length", "last_touch_timestamp"};

    /* renamed from: a */
    public final DatabaseProvider f25263a;

    /* renamed from: b */
    public String f25264b;

    public CacheFileMetadataIndex(DatabaseProvider bVar) {
        this.f25263a = bVar;
    }

    /* renamed from: a */
    public Map<String, CacheFileMetadata> m1337a() {
        try {
            Objects.requireNonNull(this.f25264b);
            Cursor query = this.f25263a.getReadableDatabase().query(this.f25264b, f25262c, null, null, null, null, null);
            HashMap hashMap = new HashMap(query.getCount());
            while (query.moveToNext()) {
                hashMap.put(query.getString(0), new CacheFileMetadata(query.getLong(1), query.getLong(2)));
            }
            query.close();
            return hashMap;
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: b */
    public void m1336b(long j) {
        try {
            String hexString = Long.toHexString(j);
            String valueOf = String.valueOf(hexString);
            this.f25264b = valueOf.length() != 0 ? "ExoPlayerCacheFileMetadata".concat(valueOf) : new String("ExoPlayerCacheFileMetadata");
            if (C5708a.m2904b0(this.f25263a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f25263a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                C5708a.m2856z0(writableDatabase, 2, hexString, 1);
                String valueOf2 = String.valueOf(this.f25264b);
                writableDatabase.execSQL(valueOf2.length() != 0 ? "DROP TABLE IF EXISTS ".concat(valueOf2) : new String("DROP TABLE IF EXISTS "));
                String str = this.f25264b;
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

    /* renamed from: c */
    public void m1335c(Set<String> set) {
        Objects.requireNonNull(this.f25264b);
        try {
            SQLiteDatabase writableDatabase = this.f25263a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                writableDatabase.delete(this.f25264b, "name = ?", new String[]{it.next()});
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: d */
    public void m1334d(String str, long j, long j2) {
        Objects.requireNonNull(this.f25264b);
        try {
            SQLiteDatabase writableDatabase = this.f25263a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow(this.f25264b, null, contentValues);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }
}
