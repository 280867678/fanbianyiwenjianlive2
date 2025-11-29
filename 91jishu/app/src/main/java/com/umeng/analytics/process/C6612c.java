package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.analytics.process.c */
/* loaded from: classes.dex */
class C6612c {

    /* renamed from: a */
    private static C6612c f26869a;

    /* renamed from: b */
    private ConcurrentHashMap<String, C6613a> f26870b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private Context f26871c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.analytics.process.c$a */
    /* loaded from: classes.dex */
    public static class C6613a {

        /* renamed from: a */
        private AtomicInteger f26872a = new AtomicInteger();

        /* renamed from: b */
        private SQLiteOpenHelper f26873b;

        /* renamed from: c */
        private SQLiteDatabase f26874c;

        private C6613a() {
        }

        /* renamed from: a */
        static C6613a m3454a(Context context, String str) {
            Context appContext = UMGlobalContext.getAppContext(context);
            C6613a c6613a = new C6613a();
            c6613a.f26873b = C6611b.m3462a(appContext, str);
            return c6613a;
        }

        /* renamed from: a */
        synchronized SQLiteDatabase m3455a() {
            if (this.f26872a.incrementAndGet() == 1) {
                this.f26874c = this.f26873b.getWritableDatabase();
            }
            return this.f26874c;
        }

        /* renamed from: b */
        synchronized void m3453b() {
            try {
                if (this.f26872a.decrementAndGet() == 0) {
                    this.f26874c.close();
                }
            } catch (Throwable unused) {
            }
        }
    }

    private C6612c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C6612c m3459a(Context context) {
        if (f26869a == null) {
            synchronized (C6612c.class) {
                if (f26869a == null) {
                    f26869a = new C6612c();
                }
            }
        }
        C6612c c6612c = f26869a;
        c6612c.f26871c = context;
        return c6612c;
    }

    /* renamed from: c */
    private C6613a m3456c(String str) {
        if (this.f26870b.get(str) == null) {
            C6613a m3454a = C6613a.m3454a(this.f26871c, str);
            this.f26870b.put(str, m3454a);
            return m3454a;
        }
        return this.f26870b.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized SQLiteDatabase m3458a(String str) {
        return m3456c(str).m3455a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void m3457b(String str) {
        m3456c(str).m3453b();
    }
}
