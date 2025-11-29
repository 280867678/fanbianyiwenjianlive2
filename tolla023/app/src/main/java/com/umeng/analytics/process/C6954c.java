package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.analytics.process.c */
/* loaded from: classes2.dex */
class C6954c {

    /* renamed from: a */
    private static C6954c f27627a;

    /* renamed from: b */
    private ConcurrentHashMap<String, C6955a> f27628b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private Context f27629c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.analytics.process.c$a */
    /* loaded from: classes2.dex */
    public static class C6955a {

        /* renamed from: a */
        private AtomicInteger f27630a = new AtomicInteger();

        /* renamed from: b */
        private SQLiteOpenHelper f27631b;

        /* renamed from: c */
        private SQLiteDatabase f27632c;

        private C6955a() {
        }

        /* renamed from: a */
        static C6955a m3583a(Context context, String str) {
            Context appContext = UMGlobalContext.getAppContext(context);
            C6955a c6955a = new C6955a();
            c6955a.f27631b = C6953b.m3591a(appContext, str);
            return c6955a;
        }

        /* renamed from: a */
        synchronized SQLiteDatabase m3584a() {
            if (this.f27630a.incrementAndGet() == 1) {
                this.f27632c = this.f27631b.getWritableDatabase();
            }
            return this.f27632c;
        }

        /* renamed from: b */
        synchronized void m3582b() {
            try {
                if (this.f27630a.decrementAndGet() == 0) {
                    this.f27632c.close();
                }
            } catch (Throwable unused) {
            }
        }
    }

    private C6954c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C6954c m3588a(Context context) {
        if (f27627a == null) {
            synchronized (C6954c.class) {
                if (f27627a == null) {
                    f27627a = new C6954c();
                }
            }
        }
        C6954c c6954c = f27627a;
        c6954c.f27629c = context;
        return c6954c;
    }

    /* renamed from: c */
    private C6955a m3585c(String str) {
        if (this.f27628b.get(str) == null) {
            C6955a m3583a = C6955a.m3583a(this.f27629c, str);
            this.f27628b.put(str, m3583a);
            return m3583a;
        }
        return this.f27628b.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized SQLiteDatabase m3587a(String str) {
        return m3585c(str).m3584a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void m3586b(String str) {
        m3585c(str).m3582b();
    }
}
