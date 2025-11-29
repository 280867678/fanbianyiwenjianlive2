package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: UMDBManager.java */
/* loaded from: classes6.dex */
class g {

    /* renamed from: b  reason: collision with root package name */
    private static SQLiteOpenHelper f5065b;
    private static Context d;

    /* renamed from: a  reason: collision with root package name */
    private AtomicInteger f5066a;
    private SQLiteDatabase c;

    private g() {
        this.f5066a = new AtomicInteger();
    }

    /* compiled from: UMDBManager.java */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final g f5067a = new g();

        private a() {
        }
    }

    public static g a(Context context) {
        if (d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            d = applicationContext;
            f5065b = f.a(applicationContext);
        }
        return a.f5067a;
    }

    public synchronized SQLiteDatabase a() {
        if (this.f5066a.incrementAndGet() == 1) {
            this.c = f5065b.getWritableDatabase();
        }
        return this.c;
    }

    public synchronized void b() {
        try {
            if (this.f5066a.decrementAndGet() == 0) {
                this.c.close();
            }
        } catch (Throwable unused) {
        }
    }
}
