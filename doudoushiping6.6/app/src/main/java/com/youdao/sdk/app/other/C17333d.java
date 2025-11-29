package com.youdao.sdk.app.other;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.app.other.d */
/* loaded from: classes5.dex */
public class C17333d {

    /* renamed from: a */
    private final AtomicInteger f55103a = new AtomicInteger();

    /* renamed from: b */
    private final String[] f55104b = {ShareConstants.DEXMODE_RAW};

    /* renamed from: c */
    private SQLiteDatabase f55105c;

    /* renamed from: d */
    private volatile long f55106d;

    /* renamed from: e */
    private DatabaseUtils.InsertHelper f55107e;

    /* renamed from: f */
    private int f55108f;

    /* renamed from: g */
    private int f55109g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17333d(SQLiteDatabase sQLiteDatabase) {
        this.f55106d = 0L;
        this.f55105c = sQLiteDatabase;
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS statistics (time INT8, raw TEXT);");
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM statistics", null);
            if (rawQuery.moveToFirst()) {
                this.f55103a.set(rawQuery.getInt(0));
            }
            rawQuery.close();
            Cursor rawQuery2 = sQLiteDatabase.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
            if (rawQuery2.moveToFirst()) {
                this.f55106d = rawQuery2.getLong(0);
            }
            rawQuery2.close();
            this.f55107e = new DatabaseUtils.InsertHelper(sQLiteDatabase, "statistics");
            this.f55108f = this.f55107e.getColumnIndex(AopConstants.TIME_KEY);
            this.f55109g = this.f55107e.getColumnIndex(ShareConstants.DEXMODE_RAW);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m18717a() {
        return this.f55103a.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public long m18713b() {
        return this.f55106d;
    }

    /* renamed from: a */
    private long m18714a(String str, long j) {
        if (this.f55105c == null) {
            return -1L;
        }
        synchronized (this.f55107e) {
            this.f55107e.prepareForInsert();
            this.f55107e.bind(this.f55108f, j);
            this.f55107e.bind(this.f55109g, str);
            long execute = this.f55107e.execute();
            if (execute < 0) {
                return -1L;
            }
            this.f55103a.incrementAndGet();
            if (execute > this.f55106d) {
                this.f55106d = execute;
            } else {
                Log.e("StatisticsDB", "_ROWID_ NOT INCREASE: " + execute + ", " + this.f55106d);
                Cursor rawQuery = this.f55105c.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
                if (rawQuery.moveToFirst()) {
                    this.f55106d = rawQuery.getLong(0);
                }
                rawQuery.close();
            }
            return execute;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public long m18715a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        return m18714a(str, System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Cursor m18716a(long j) {
        SQLiteDatabase sQLiteDatabase = this.f55105c;
        if (sQLiteDatabase == null) {
            return null;
        }
        String[] strArr = this.f55104b;
        return sQLiteDatabase.query("statistics", strArr, "_ROWID_<=" + j, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m18712b(long j) {
        int i;
        SQLiteDatabase sQLiteDatabase = this.f55105c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", "_ROWID_<=" + j, null);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
            i = 0;
        }
        this.f55103a.addAndGet(-i);
        return i > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m18711c() {
        int i;
        SQLiteDatabase sQLiteDatabase = this.f55105c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", null, null);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
            i = 0;
        }
        this.f55103a.set(0);
        return i > 0;
    }
}
