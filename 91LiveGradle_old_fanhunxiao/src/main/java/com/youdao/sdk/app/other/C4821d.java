package com.youdao.sdk.app.other;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.j256.ormlite.android.apptools.OrmLiteConfigUtil;
import java.util.concurrent.atomic.AtomicInteger;

/* access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.app.other.d */
public class C4821d {

    /* renamed from: a */
    private final AtomicInteger f2902a = new AtomicInteger();

    /* renamed from: b */
    private final String[] f2903b = {OrmLiteConfigUtil.RAW_DIR_NAME};

    /* renamed from: c */
    private SQLiteDatabase f2904c;

    /* renamed from: d */
    private volatile long f2905d = 0;

    /* renamed from: e */
    private DatabaseUtils.InsertHelper f2906e;

    /* renamed from: f */
    private int f2907f;

    /* renamed from: g */
    private int f2908g;

    /* JADX INFO: finally extract failed */
    C4821d(SQLiteDatabase sQLiteDatabase) {
        this.f2904c = sQLiteDatabase;
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS statistics (time INT8, raw TEXT);");
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM statistics", null);
            try {
                if (rawQuery.moveToFirst()) {
                    this.f2902a.set(rawQuery.getInt(0));
                }
                rawQuery.close();
                Cursor rawQuery2 = sQLiteDatabase.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
                try {
                    if (rawQuery2.moveToFirst()) {
                        this.f2905d = rawQuery2.getLong(0);
                    }
                    rawQuery2.close();
                    this.f2906e = new DatabaseUtils.InsertHelper(sQLiteDatabase, "statistics");
                    this.f2907f = this.f2906e.getColumnIndex("time");
                    this.f2908g = this.f2906e.getColumnIndex(OrmLiteConfigUtil.RAW_DIR_NAME);
                } catch (Throwable th) {
                    rawQuery2.close();
                    throw th;
                }
            } catch (Throwable th2) {
                rawQuery.close();
                throw th2;
            }
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public int mo53202a() {
        return this.f2902a.get();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public long mo53205b() {
        return this.f2905d;
    }

    /* renamed from: a */
    private long m3152a(String str, long j) {
        if (this.f2904c == null) {
            return -1;
        }
        synchronized (this.f2906e) {
            this.f2906e.prepareForInsert();
            this.f2906e.bind(this.f2907f, j);
            this.f2906e.bind(this.f2908g, str);
            long execute = this.f2906e.execute();
            if (execute < 0) {
                return -1;
            }
            this.f2902a.incrementAndGet();
            if (execute > this.f2905d) {
                this.f2905d = execute;
            } else {
                Log.e("StatisticsDB", "_ROWID_ NOT INCREASE: " + execute + ", " + this.f2905d);
                Cursor rawQuery = this.f2904c.rawQuery("SELECT MAX(_ROWID_) FROM statistics", null);
                try {
                    if (rawQuery.moveToFirst()) {
                        this.f2905d = rawQuery.getLong(0);
                    }
                } finally {
                    rawQuery.close();
                }
            }
            return execute;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public long mo53203a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return m3152a(str, System.currentTimeMillis());
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public Cursor mo53204a(long j) {
        SQLiteDatabase sQLiteDatabase = this.f2904c;
        if (sQLiteDatabase == null) {
            return null;
        }
        String[] strArr = this.f2903b;
        return sQLiteDatabase.query("statistics", strArr, "_ROWID_<=" + j, null, null, null, null);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean mo53206b(long j) {
        int i;
        SQLiteDatabase sQLiteDatabase = this.f2904c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", "_ROWID_<=" + j, null);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
            i = 0;
        }
        this.f2902a.addAndGet(-i);
        if (i > 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean mo53207c() {
        int i;
        SQLiteDatabase sQLiteDatabase = this.f2904c;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            i = sQLiteDatabase.delete("statistics", null, null);
        } catch (Exception e) {
            Log.e("StatisticsDB", e.getLocalizedMessage(), e);
            i = 0;
        }
        this.f2902a.set(0);
        if (i > 0) {
            return true;
        }
        return false;
    }
}
