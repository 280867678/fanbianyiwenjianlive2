package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.analytics.process.c */
/* loaded from: classes.dex */
public class UMProcessDBManager {

    /* renamed from: a */
    private static UMProcessDBManager f3896a;

    /* renamed from: b */
    private ConcurrentHashMap<String, C0653a> f3897b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private Context f3898c;

    private UMProcessDBManager() {
    }

    /* renamed from: a */
    public static UMProcessDBManager m11022a(Context context) {
        if (f3896a == null) {
            synchronized (UMProcessDBManager.class) {
                if (f3896a == null) {
                    f3896a = new UMProcessDBManager();
                }
            }
        }
        UMProcessDBManager cVar = f3896a;
        cVar.f3898c = context;
        return cVar;
    }

    /* renamed from: c */
    private C0653a m11019c(String str) {
        if (this.f3897b.get(str) != null) {
            return this.f3897b.get(str);
        }
        C0653a a = C0653a.m11017a(this.f3898c, str);
        this.f3897b.put(str, a);
        return a;
    }

    /* renamed from: b */
    public synchronized void m11020b(String str) {
        m11019c(str).m11016b();
    }

    /* compiled from: UMProcessDBManager.java */
    /* renamed from: com.umeng.analytics.process.c$a */
    /* loaded from: classes.dex */
    public static class C0653a {

        /* renamed from: a */
        private AtomicInteger f3899a = new AtomicInteger();

        /* renamed from: b */
        private SQLiteOpenHelper f3900b;

        /* renamed from: c */
        private SQLiteDatabase f3901c;

        private C0653a() {
        }

        /* renamed from: a */
        public static C0653a m11017a(Context context, String str) {
            Context appContext = UMGlobalContext.getAppContext(context);
            C0653a aVar = new C0653a();
            aVar.f3900b = UMProcessDBCreater.m11025a(appContext, str);
            return aVar;
        }

        /* renamed from: b */
        public synchronized void m11016b() {
            try {
                if (this.f3899a.decrementAndGet() == 0) {
                    this.f3901c.close();
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        public synchronized SQLiteDatabase m11018a() {
            if (this.f3899a.incrementAndGet() == 1) {
                this.f3901c = this.f3900b.getWritableDatabase();
            }
            return this.f3901c;
        }
    }

    /* renamed from: a */
    public synchronized SQLiteDatabase m11021a(String str) {
        return m11019c(str).m11018a();
    }
}
