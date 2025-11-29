package p067e.p475x.p476a.p477a.p478j;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: e.x.a.a.j.d */
/* loaded from: classes2.dex */
public class C6116d {

    /* renamed from: a */
    public final AtomicInteger f20491a = new AtomicInteger();

    /* renamed from: b */
    public final String[] f20492b = {"raw"};

    /* renamed from: c */
    public SQLiteDatabase f20493c;

    /* renamed from: d */
    public volatile long f20494d;

    /* renamed from: e */
    public DatabaseUtils.InsertHelper f20495e;

    /* renamed from: f */
    public int f20496f;

    /* renamed from: g */
    public int f20497g;

    public C6116d(SQLiteDatabase sQLiteDatabase) {
        this.f20494d = 0L;
        this.f20493c = sQLiteDatabase;
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS statistics (time INT8, raw TEXT);");
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM statistics", null);
            if (rawQuery.moveToFirst()) {
                this.f20491a.set(rawQuery.getInt(0));
            }
            rawQuery.close();
            Cursor rawQuery2 = sQLiteDatabase.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
            if (rawQuery2.moveToFirst()) {
                this.f20494d = rawQuery2.getLong(0);
            }
            rawQuery2.close();
            this.f20495e = new DatabaseUtils.InsertHelper(sQLiteDatabase, "statistics");
            this.f20496f = this.f20495e.getColumnIndex("time");
            this.f20497g = this.f20495e.getColumnIndex("raw");
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
        }
    }

    /* renamed from: a */
    public int m791a() {
        return this.f20491a.get();
    }

    /* renamed from: b */
    public long m787b() {
        return this.f20494d;
    }

    /* renamed from: c */
    public boolean m785c() {
        int i;
        SQLiteDatabase sQLiteDatabase = this.f20493c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", null, null);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
            i = 0;
        }
        this.f20491a.set(0);
        return i > 0;
    }

    /* renamed from: a */
    public final long m788a(String str, long j) {
        if (this.f20493c == null) {
            return -1L;
        }
        synchronized (this.f20495e) {
            this.f20495e.prepareForInsert();
            this.f20495e.bind(this.f20496f, j);
            this.f20495e.bind(this.f20497g, str);
            long execute = this.f20495e.execute();
            if (execute < 0) {
                return -1L;
            }
            this.f20491a.incrementAndGet();
            if (execute > this.f20494d) {
                this.f20494d = execute;
            } else {
                Log.e("StatisticsDB", "_ROWID_ NOT INCREASE: " + execute + ", " + this.f20494d);
                Cursor rawQuery = this.f20493c.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
                if (rawQuery.moveToFirst()) {
                    this.f20494d = rawQuery.getLong(0);
                }
                rawQuery.close();
            }
            return execute;
        }
    }

    /* renamed from: b */
    public boolean m786b(long j) {
        int i;
        SQLiteDatabase sQLiteDatabase = this.f20493c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", "_ROWID_<=" + j, null);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
            i = 0;
        }
        this.f20491a.addAndGet(-i);
        return i > 0;
    }

    /* renamed from: a */
    public long m789a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        return m788a(str, System.currentTimeMillis());
    }

    /* renamed from: a */
    public Cursor m790a(long j) {
        SQLiteDatabase sQLiteDatabase = this.f20493c;
        if (sQLiteDatabase == null) {
            return null;
        }
        String[] strArr = this.f20492b;
        return sQLiteDatabase.query("statistics", strArr, "_ROWID_<=" + j, null, null, null, null);
    }
}
