package e.x.a.a.j;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f14228a = new AtomicInteger();

    /* renamed from: b  reason: collision with root package name */
    public final String[] f14229b = {"raw"};

    /* renamed from: c  reason: collision with root package name */
    public SQLiteDatabase f14230c;

    /* renamed from: d  reason: collision with root package name */
    public volatile long f14231d;

    /* renamed from: e  reason: collision with root package name */
    public DatabaseUtils.InsertHelper f14232e;

    /* renamed from: f  reason: collision with root package name */
    public int f14233f;

    /* renamed from: g  reason: collision with root package name */
    public int f14234g;

    public d(SQLiteDatabase sQLiteDatabase) {
        this.f14231d = 0L;
        this.f14230c = sQLiteDatabase;
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS statistics (time INT8, raw TEXT);");
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM statistics", null);
            if (rawQuery.moveToFirst()) {
                this.f14228a.set(rawQuery.getInt(0));
            }
            rawQuery.close();
            Cursor rawQuery2 = sQLiteDatabase.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
            if (rawQuery2.moveToFirst()) {
                this.f14231d = rawQuery2.getLong(0);
            }
            rawQuery2.close();
            this.f14232e = new DatabaseUtils.InsertHelper(sQLiteDatabase, "statistics");
            this.f14233f = this.f14232e.getColumnIndex("time");
            this.f14234g = this.f14232e.getColumnIndex("raw");
        } catch (Exception e2) {
            Log.e("StatisticsDB", e2.getLocalizedMessage(), e2);
        }
    }

    public int a() {
        return this.f14228a.get();
    }

    public long b() {
        return this.f14231d;
    }

    public boolean c() {
        int i2;
        SQLiteDatabase sQLiteDatabase = this.f14230c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i2 = sQLiteDatabase.delete("statistics", null, null);
        } catch (Exception e2) {
            Log.e("StatisticsDB", e2.getLocalizedMessage(), e2);
            i2 = 0;
        }
        this.f14228a.set(0);
        return i2 > 0;
    }

    public final long a(String str, long j) {
        if (this.f14230c == null) {
            return -1L;
        }
        synchronized (this.f14232e) {
            this.f14232e.prepareForInsert();
            this.f14232e.bind(this.f14233f, j);
            this.f14232e.bind(this.f14234g, str);
            long execute = this.f14232e.execute();
            if (execute < 0) {
                return -1L;
            }
            this.f14228a.incrementAndGet();
            if (execute > this.f14231d) {
                this.f14231d = execute;
            } else {
                Log.e("StatisticsDB", "_ROWID_ NOT INCREASE: " + execute + ", " + this.f14231d);
                Cursor rawQuery = this.f14230c.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
                if (rawQuery.moveToFirst()) {
                    this.f14231d = rawQuery.getLong(0);
                }
                rawQuery.close();
            }
            return execute;
        }
    }

    public boolean b(long j) {
        int i2;
        SQLiteDatabase sQLiteDatabase = this.f14230c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i2 = sQLiteDatabase.delete("statistics", "_ROWID_<=" + j, null);
        } catch (Exception e2) {
            Log.e("StatisticsDB", e2.getLocalizedMessage(), e2);
            i2 = 0;
        }
        this.f14228a.addAndGet(-i2);
        return i2 > 0;
    }

    public long a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        return a(str, System.currentTimeMillis());
    }

    public Cursor a(long j) {
        SQLiteDatabase sQLiteDatabase = this.f14230c;
        if (sQLiteDatabase == null) {
            return null;
        }
        String[] strArr = this.f14229b;
        return sQLiteDatabase.query("statistics", strArr, "_ROWID_<=" + j, null, null, null, null);
    }
}
