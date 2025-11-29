package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.analytics.pro.g */
/* loaded from: classes.dex */
public class C6564g {

    /* renamed from: b */
    private static SQLiteOpenHelper f26600b;

    /* renamed from: d */
    private static Context f26601d;

    /* renamed from: a */
    private AtomicInteger f26602a;

    /* renamed from: c */
    private SQLiteDatabase f26603c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.g$a */
    /* loaded from: classes.dex */
    public static class C6566a {

        /* renamed from: a */
        private static final C6564g f26604a = new C6564g();

        private C6566a() {
        }
    }

    private C6564g() {
        this.f26602a = new AtomicInteger();
    }

    /* renamed from: a */
    public static C6564g m3686a(Context context) {
        if (f26601d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            f26601d = applicationContext;
            f26600b = C6561f.m3697a(applicationContext);
        }
        return C6566a.f26604a;
    }

    /* renamed from: a */
    public synchronized SQLiteDatabase m3687a() {
        if (this.f26602a.incrementAndGet() == 1) {
            this.f26603c = f26600b.getWritableDatabase();
        }
        return this.f26603c;
    }

    /* renamed from: b */
    public synchronized void m3685b() {
        try {
            if (this.f26602a.decrementAndGet() == 0) {
                this.f26603c.close();
            }
        } catch (Throwable unused) {
        }
    }
}
