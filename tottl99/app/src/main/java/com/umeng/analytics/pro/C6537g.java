package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.analytics.pro.g */
/* loaded from: classes.dex */
public class C6537g {

    /* renamed from: b */
    private static SQLiteOpenHelper f24439b;

    /* renamed from: d */
    private static Context f24440d;

    /* renamed from: a */
    private AtomicInteger f24441a;

    /* renamed from: c */
    private SQLiteDatabase f24442c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.g$a */
    /* loaded from: classes.dex */
    public static class C6539a {

        /* renamed from: a */
        private static final C6537g f24443a = new C6537g();

        private C6539a() {
        }
    }

    private C6537g() {
        this.f24441a = new AtomicInteger();
    }

    /* renamed from: a */
    public static C6537g m28569a(Context context) {
        if (f24440d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            f24440d = applicationContext;
            f24439b = C6534f.m28558a(applicationContext);
        }
        return C6539a.f24443a;
    }

    /* renamed from: a */
    public synchronized SQLiteDatabase mo23760a() {
        if (this.f24441a.incrementAndGet() == 1) {
            this.f24442c = f24439b.getWritableDatabase();
        }
        return this.f24442c;
    }

    /* renamed from: b */
    public synchronized void mo23761b() {
        try {
            if (this.f24441a.decrementAndGet() == 0) {
                this.f24442c.close();
            }
        } catch (Throwable unused) {
        }
    }
}
