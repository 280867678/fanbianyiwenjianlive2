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
/* loaded from: classes14.dex */
public class C8916d {

    /* renamed from: a */
    private final AtomicInteger f4168a = new AtomicInteger();

    /* renamed from: b */
    private final String[] f4169b = {ShareConstants.DEXMODE_RAW};

    /* renamed from: c */
    private SQLiteDatabase f4170c;

    /* renamed from: d */
    private volatile long f4171d;

    /* renamed from: e */
    private DatabaseUtils.InsertHelper f4172e;

    /* renamed from: f */
    private int f4173f;

    /* renamed from: g */
    private int f4174g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8916d(SQLiteDatabase sQLiteDatabase) {
        this.f4171d = 0L;
        this.f4170c = sQLiteDatabase;
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS statistics (time INT8, raw TEXT);");
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM statistics", null);
            if (rawQuery.moveToFirst()) {
                this.f4168a.set(rawQuery.getInt(0));
            }
            rawQuery.close();
            Cursor rawQuery2 = sQLiteDatabase.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
            if (rawQuery2.moveToFirst()) {
                this.f4171d = rawQuery2.getLong(0);
            }
            rawQuery2.close();
            this.f4172e = new DatabaseUtils.InsertHelper(sQLiteDatabase, "statistics");
            this.f4173f = this.f4172e.getColumnIndex(AopConstants.TIME_KEY);
            this.f4174g = this.f4172e.getColumnIndex(ShareConstants.DEXMODE_RAW);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m354a() {
        return this.f4168a.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public long m350b() {
        return this.f4171d;
    }

    /* renamed from: a */
    private long m351a(String str, long j) {
        if (this.f4170c == null) {
            return -1L;
        }
        synchronized (this.f4172e) {
            this.f4172e.prepareForInsert();
            this.f4172e.bind(this.f4173f, j);
            this.f4172e.bind(this.f4174g, str);
            long execute = this.f4172e.execute();
            if (execute < 0) {
                return -1L;
            }
            this.f4168a.incrementAndGet();
            if (execute > this.f4171d) {
                this.f4171d = execute;
            } else {
                Log.e("StatisticsDB", "_ROWID_ NOT INCREASE: " + execute + ", " + this.f4171d);
                Cursor rawQuery = this.f4170c.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
                if (rawQuery.moveToFirst()) {
                    this.f4171d = rawQuery.getLong(0);
                }
                rawQuery.close();
            }
            return execute;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public long m352a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        return m351a(str, System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Cursor m353a(long j) {
        SQLiteDatabase sQLiteDatabase = this.f4170c;
        if (sQLiteDatabase == null) {
            return null;
        }
        String[] strArr = this.f4169b;
        return sQLiteDatabase.query("statistics", strArr, "_ROWID_<=" + j, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m349b(long j) {
        int i;
        SQLiteDatabase sQLiteDatabase = this.f4170c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", "_ROWID_<=" + j, null);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
            i = 0;
        }
        this.f4168a.addAndGet(-i);
        return i > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m348c() {
        int i;
        SQLiteDatabase sQLiteDatabase = this.f4170c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", null, null);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
            i = 0;
        }
        this.f4168a.set(0);
        return i > 0;
    }
}
