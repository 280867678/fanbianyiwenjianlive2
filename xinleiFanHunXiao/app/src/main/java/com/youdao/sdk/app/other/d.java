package com.youdao.sdk.app.other;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.hotfix.tk.shareutil.ShareConstants;
import com.slzhibo.library.analytics.AopConstants;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes14.dex */
public class d {
    private final AtomicInteger a = new AtomicInteger();
    private final String[] b = {ShareConstants.DEXMODE_RAW};
    private SQLiteDatabase c;
    private volatile long d;
    private DatabaseUtils.InsertHelper e;
    private int f;
    private int g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(SQLiteDatabase sQLiteDatabase) {
        this.d = 0L;
        this.c = sQLiteDatabase;
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS statistics (time INT8, raw TEXT);");
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM statistics", null);
            if (rawQuery.moveToFirst()) {
                this.a.set(rawQuery.getInt(0));
            }
            rawQuery.close();
            Cursor rawQuery2 = sQLiteDatabase.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
            if (rawQuery2.moveToFirst()) {
                this.d = rawQuery2.getLong(0);
            }
            rawQuery2.close();
            this.e = new DatabaseUtils.InsertHelper(sQLiteDatabase, "statistics");
            this.f = this.e.getColumnIndex(AopConstants.TIME_KEY);
            this.g = this.e.getColumnIndex(ShareConstants.DEXMODE_RAW);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a() {
        return this.a.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long b() {
        return this.d;
    }

    private long a(String str, long j) {
        if (this.c == null) {
            return -1L;
        }
        synchronized (this.e) {
            this.e.prepareForInsert();
            this.e.bind(this.f, j);
            this.e.bind(this.g, str);
            long execute = this.e.execute();
            if (execute < 0) {
                return -1L;
            }
            this.a.incrementAndGet();
            if (execute > this.d) {
                this.d = execute;
            } else {
                Log.e("StatisticsDB", "_ROWID_ NOT INCREASE: " + execute + ", " + this.d);
                Cursor rawQuery = this.c.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
                if (rawQuery.moveToFirst()) {
                    this.d = rawQuery.getLong(0);
                }
                rawQuery.close();
            }
            return execute;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        return a(str, System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cursor a(long j) {
        SQLiteDatabase sQLiteDatabase = this.c;
        if (sQLiteDatabase == null) {
            return null;
        }
        String[] strArr = this.b;
        return sQLiteDatabase.query("statistics", strArr, "_ROWID_<=" + j, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(long j) {
        int i;
        SQLiteDatabase sQLiteDatabase = this.c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", "_ROWID_<=" + j, null);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
            i = 0;
        }
        this.a.addAndGet(-i);
        return i > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        int i;
        SQLiteDatabase sQLiteDatabase = this.c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", null, null);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
            i = 0;
        }
        this.a.set(0);
        return i > 0;
    }
}
