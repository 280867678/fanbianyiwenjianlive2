package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: UMProcessDBManager.java */
/* loaded from: classes6.dex */
class c {

    /* renamed from: a  reason: collision with root package name */
    private static c f5123a;

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, a> f5124b = new ConcurrentHashMap<>();
    private Context c;

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c a(Context context) {
        if (f5123a == null) {
            synchronized (c.class) {
                if (f5123a == null) {
                    f5123a = new c();
                }
            }
        }
        c cVar = f5123a;
        cVar.c = context;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized SQLiteDatabase a(String str) {
        return c(str).a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void b(String str) {
        c(str).b();
    }

    private a c(String str) {
        if (this.f5124b.get(str) == null) {
            a a2 = a.a(this.c, str);
            this.f5124b.put(str, a2);
            return a2;
        }
        return this.f5124b.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UMProcessDBManager.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private AtomicInteger f5125a = new AtomicInteger();

        /* renamed from: b  reason: collision with root package name */
        private SQLiteOpenHelper f5126b;
        private SQLiteDatabase c;

        private a() {
        }

        static a a(Context context, String str) {
            Context appContext = UMGlobalContext.getAppContext(context);
            a aVar = new a();
            aVar.f5126b = b.a(appContext, str);
            return aVar;
        }

        synchronized SQLiteDatabase a() {
            if (this.f5125a.incrementAndGet() == 1) {
                this.c = this.f5126b.getWritableDatabase();
            }
            return this.c;
        }

        synchronized void b() {
            try {
                if (this.f5125a.decrementAndGet() == 0) {
                    this.c.close();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
