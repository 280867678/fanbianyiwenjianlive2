package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.analytics.process.c */
/* loaded from: classes.dex */
class C6585c {

    /* renamed from: a */
    private static C6585c f24708a;

    /* renamed from: b */
    private ConcurrentHashMap<String, C6586a> f24709b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private Context f24710c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.analytics.process.c$a */
    /* loaded from: classes.dex */
    public static class C6586a {

        /* renamed from: a */
        private AtomicInteger f24711a = new AtomicInteger();

        /* renamed from: b */
        private SQLiteOpenHelper f24712b;

        /* renamed from: c */
        private SQLiteDatabase f24713c;

        private C6586a() {
        }

        /* renamed from: a */
        static C6586a m28809a(Context context, String str) {
            Context appContext = UMGlobalContext.getAppContext(context);
            C6586a c6586a = new C6586a();
            c6586a.f24712b = C6584b.m28801a(appContext, str);
            return c6586a;
        }

        /* renamed from: a */
        synchronized SQLiteDatabase mo23886a() {
            if (this.f24711a.incrementAndGet() == 1) {
                this.f24713c = this.f24712b.getWritableDatabase();
            }
            return this.f24713c;
        }

        /* renamed from: b */
        synchronized void mo23887b() {
            try {
                if (this.f24711a.decrementAndGet() == 0) {
                    this.f24713c.close();
                }
            } catch (Throwable unused) {
            }
        }
    }

    private C6585c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C6585c m28805a(Context context) {
        if (f24708a == null) {
            synchronized (C6585c.class) {
                if (f24708a == null) {
                    f24708a = new C6585c();
                }
            }
        }
        C6585c c6585c = f24708a;
        c6585c.f24710c = context;
        return c6585c;
    }

    /* renamed from: c */
    private C6586a m28806c(String str) {
        if (this.f24709b.get(str) == null) {
            C6586a m28809a = C6586a.m28809a(this.f24710c, str);
            this.f24709b.put(str, m28809a);
            return m28809a;
        }
        return this.f24709b.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized SQLiteDatabase mo23884a(String str) {
        return m28806c(str).mo23886a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void mo23885b(String str) {
        m28806c(str).mo23887b();
    }
}
