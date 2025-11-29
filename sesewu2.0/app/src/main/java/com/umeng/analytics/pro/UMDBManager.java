package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.analytics.pro.e */
/* loaded from: classes.dex */
public class UMDBManager {

    /* renamed from: b */
    private static SQLiteOpenHelper f3621b;

    /* renamed from: d */
    private static Context f3622d;

    /* renamed from: a */
    private AtomicInteger f3623a;

    /* renamed from: c */
    private SQLiteDatabase f3624c;

    /* compiled from: UMDBManager.java */
    /* renamed from: com.umeng.analytics.pro.e$a */
    /* loaded from: classes.dex */
    public static class C0629a {

        /* renamed from: a */
        private static final UMDBManager f3625a = new UMDBManager();

        private C0629a() {
        }
    }

    /* renamed from: a */
    public static UMDBManager m11233a(Context context) {
        if (f3622d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            f3622d = applicationContext;
            f3621b = C0625d.m11244a(applicationContext);
        }
        return C0629a.f3625a;
    }

    /* renamed from: b */
    public synchronized void m11232b() {
        try {
            if (this.f3623a.decrementAndGet() == 0) {
                this.f3624c.close();
            }
        } catch (Throwable unused) {
        }
    }

    private UMDBManager() {
        this.f3623a = new AtomicInteger();
    }

    /* renamed from: a */
    public synchronized SQLiteDatabase m11234a() {
        if (this.f3623a.incrementAndGet() == 1) {
            this.f3624c = f3621b.getWritableDatabase();
        }
        return this.f3624c;
    }
}
