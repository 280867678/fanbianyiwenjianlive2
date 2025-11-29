package com.youdao.sdk.app.other;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.hotfix.p082tk.shareutil.ShareConstants;
import com.slzhibo.library.analytics.AopConstants;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.app.other.d */
/* loaded from: classes10.dex */
public class C8933d {

    /* renamed from: a */
    private final AtomicInteger f4171a = new AtomicInteger();

    /* renamed from: b */
    private final String[] f4172b = {ShareConstants.DEXMODE_RAW};

    /* renamed from: c */
    private SQLiteDatabase f4173c;

    /* renamed from: d */
    private volatile long f4174d;

    /* renamed from: e */
    private DatabaseUtils.InsertHelper f4175e;

    /* renamed from: f */
    private int f4176f;

    /* renamed from: g */
    private int f4177g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8933d(SQLiteDatabase sQLiteDatabase) {
        this.f4174d = 0L;
        this.f4173c = sQLiteDatabase;
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS statistics (time INT8, raw TEXT);");
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM statistics", null);
            if (rawQuery.moveToFirst()) {
                this.f4171a.set(rawQuery.getInt(0));
            }
            rawQuery.close();
            Cursor rawQuery2 = sQLiteDatabase.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
            if (rawQuery2.moveToFirst()) {
                this.f4174d = rawQuery2.getLong(0);
            }
            rawQuery2.close();
            this.f4175e = new DatabaseUtils.InsertHelper(sQLiteDatabase, "statistics");
            this.f4176f = this.f4175e.getColumnIndex(AopConstants.TIME_KEY);
            this.f4177g = this.f4175e.getColumnIndex(ShareConstants.DEXMODE_RAW);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m227a() {
        return this.f4171a.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public long m223b() {
        return this.f4174d;
    }

    /* renamed from: a */
    private long m224a(String str, long j) {
        if (this.f4173c == null) {
            return -1L;
        }
        synchronized (this.f4175e) {
            this.f4175e.prepareForInsert();
            this.f4175e.bind(this.f4176f, j);
            this.f4175e.bind(this.f4177g, str);
            long execute = this.f4175e.execute();
            if (execute < 0) {
                return -1L;
            }
            this.f4171a.incrementAndGet();
            if (execute > this.f4174d) {
                this.f4174d = execute;
            } else {
                Log.e("StatisticsDB", "_ROWID_ NOT INCREASE: " + execute + ", " + this.f4174d);
                Cursor rawQuery = this.f4173c.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
                if (rawQuery.moveToFirst()) {
                    this.f4174d = rawQuery.getLong(0);
                }
                rawQuery.close();
            }
            return execute;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public long m225a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        return m224a(str, System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Cursor m226a(long j) {
        SQLiteDatabase sQLiteDatabase = this.f4173c;
        if (sQLiteDatabase == null) {
            return null;
        }
        String[] strArr = this.f4172b;
        return sQLiteDatabase.query("statistics", strArr, "_ROWID_<=" + j, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m222b(long j) {
        int i;
        SQLiteDatabase sQLiteDatabase = this.f4173c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", "_ROWID_<=" + j, null);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
            i = 0;
        }
        this.f4171a.addAndGet(-i);
        return i > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m221c() {
        int i;
        SQLiteDatabase sQLiteDatabase = this.f4173c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", null, null);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
            i = 0;
        }
        this.f4171a.set(0);
        return i > 0;
    }
}
