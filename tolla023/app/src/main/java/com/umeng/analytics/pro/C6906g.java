package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.analytics.pro.g */
/* loaded from: classes2.dex */
public class C6906g {

    /* renamed from: b */
    private static SQLiteOpenHelper f27358b;

    /* renamed from: d */
    private static Context f27359d;

    /* renamed from: a */
    private AtomicInteger f27360a;

    /* renamed from: c */
    private SQLiteDatabase f27361c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.g$a */
    /* loaded from: classes2.dex */
    public static class C6908a {

        /* renamed from: a */
        private static final C6906g f27362a = new C6906g();

        private C6908a() {
        }
    }

    private C6906g() {
        this.f27360a = new AtomicInteger();
    }

    /* renamed from: a */
    public static C6906g m3815a(Context context) {
        if (f27359d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            f27359d = applicationContext;
            f27358b = C6903f.m3826a(applicationContext);
        }
        return C6908a.f27362a;
    }

    /* renamed from: a */
    public synchronized SQLiteDatabase m3816a() {
        if (this.f27360a.incrementAndGet() == 1) {
            this.f27361c = f27358b.getWritableDatabase();
        }
        return this.f27361c;
    }

    /* renamed from: b */
    public synchronized void m3814b() {
        try {
            if (this.f27360a.decrementAndGet() == 0) {
                this.f27361c.close();
            }
        } catch (Throwable unused) {
        }
    }
}
