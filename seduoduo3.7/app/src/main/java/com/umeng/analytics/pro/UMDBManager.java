package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.analytics.pro.e */
/* loaded from: classes2.dex */
public class UMDBManager {

    /* renamed from: a */
    public static SQLiteOpenHelper f34083a;

    /* renamed from: b */
    public static Context f34084b;

    /* renamed from: c */
    public AtomicInteger f34085c;

    /* renamed from: d */
    public SQLiteDatabase f34086d;

    /* compiled from: UMDBManager.java */
    /* renamed from: com.umeng.analytics.pro.e$a */
    /* loaded from: classes2.dex */
    private static class C4964a {

        /* renamed from: a */
        public static final UMDBManager f34087a = new UMDBManager();
    }

    /* renamed from: a */
    public static UMDBManager m7346a(Context context) {
        if (f34084b == null && context != null) {
            f34084b = context.getApplicationContext();
            f34083a = C4960d.m7357a(f34084b);
        }
        return C4964a.f34087a;
    }

    /* renamed from: b */
    public synchronized void m7345b() {
        try {
            if (this.f34085c.decrementAndGet() == 0) {
                this.f34086d.close();
            }
        } catch (Throwable unused) {
        }
    }

    public UMDBManager() {
        this.f34085c = new AtomicInteger();
    }

    /* renamed from: a */
    public synchronized SQLiteDatabase m7347a() {
        if (this.f34085c.incrementAndGet() == 1) {
            this.f34086d = f34083a.getWritableDatabase();
        }
        return this.f34086d;
    }
}
