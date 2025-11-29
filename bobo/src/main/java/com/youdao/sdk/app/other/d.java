package com.youdao.sdk.app.other;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* access modifiers changed from: package-private */
public class d {
    private final AtomicInteger a = new AtomicInteger();
    private final String[] b = {"raw"};
    private SQLiteDatabase c;
    private volatile long d = 0;
    private DatabaseUtils.InsertHelper e;
    private int f;
    private int g;

    /* JADX INFO: finally extract failed */
    d(SQLiteDatabase sQLiteDatabase) {
        this.c = sQLiteDatabase;
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS statistics (time INT8, raw TEXT);");
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM statistics", null);
            try {
                if (rawQuery.moveToFirst()) {
                    this.a.set(rawQuery.getInt(0));
                }
                rawQuery.close();
                Cursor rawQuery2 = sQLiteDatabase.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
                try {
                    if (rawQuery2.moveToFirst()) {
                        this.d = rawQuery2.getLong(0);
                    }
                    rawQuery2.close();
                    this.e = new DatabaseUtils.InsertHelper(sQLiteDatabase, "statistics");
                    this.f = this.e.getColumnIndex("time");
                    this.g = this.e.getColumnIndex("raw");
                } catch (Throwable th) {
                    rawQuery2.close();
                    throw th;
                }
            } catch (Throwable th2) {
                rawQuery.close();
                throw th2;
            }
        } catch (Exception e2) {
            Log.e("StatisticsDB", e2.getLocalizedMessage(), e2);
        }
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.a.get();
    }

    /* access modifiers changed from: package-private */
    public long b() {
        return this.d;
    }

    private long a(String str, long j) {
        if (this.c == null) {
            return -1;
        }
        synchronized (this.e) {
            this.e.prepareForInsert();
            this.e.bind(this.f, j);
            this.e.bind(this.g, str);
            long execute = this.e.execute();
            if (execute < 0) {
                return -1;
            }
            this.a.incrementAndGet();
            if (execute > this.d) {
                this.d = execute;
            } else {
                Log.e("StatisticsDB", "_ROWID_ NOT INCREASE: " + execute + ", " + this.d);
                Cursor rawQuery = this.c.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
                try {
                    if (rawQuery.moveToFirst()) {
                        this.d = rawQuery.getLong(0);
                    }
                } finally {
                    rawQuery.close();
                }
            }
            return execute;
        }
    }

    /* access modifiers changed from: package-private */
    public long a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return a(str, System.currentTimeMillis());
    }

    /* access modifiers changed from: package-private */
    public Cursor a(long j) {
        SQLiteDatabase sQLiteDatabase = this.c;
        if (sQLiteDatabase == null) {
            return null;
        }
        String[] strArr = this.b;
        return sQLiteDatabase.query("statistics", strArr, "_ROWID_<=" + j, null, null, null, null);
    }

    /* access modifiers changed from: package-private */
    public boolean b(long j) {
        int i;
        SQLiteDatabase sQLiteDatabase = this.c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", "_ROWID_<=" + j, null);
        } catch (Exception e2) {
            Log.e("StatisticsDB", e2.getLocalizedMessage(), e2);
            i = 0;
        }
        this.a.addAndGet(-i);
        if (i > 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean c() {
        int i;
        SQLiteDatabase sQLiteDatabase = this.c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", null, null);
        } catch (Exception e2) {
            Log.e("StatisticsDB", e2.getLocalizedMessage(), e2);
            i = 0;
        }
        this.a.set(0);
        if (i > 0) {
            return true;
        }
        return false;
    }
}
