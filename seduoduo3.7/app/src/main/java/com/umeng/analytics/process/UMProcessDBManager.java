package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.analytics.process.c */
/* loaded from: classes2.dex */
public class UMProcessDBManager {

    /* renamed from: a */
    public static UMProcessDBManager f34289a;

    /* renamed from: b */
    public ConcurrentHashMap<String, C4988a> f34290b = new ConcurrentHashMap<>();

    /* renamed from: c */
    public Context f34291c;

    /* renamed from: a */
    public static UMProcessDBManager m7144a(Context context) {
        if (f34289a == null) {
            synchronized (UMProcessDBManager.class) {
                if (f34289a == null) {
                    f34289a = new UMProcessDBManager();
                }
            }
        }
        UMProcessDBManager cVar = f34289a;
        cVar.f34291c = context;
        return cVar;
    }

    /* renamed from: b */
    public synchronized void m7142b(String str) {
        m7141c(str).m7138b();
    }

    /* renamed from: c */
    public final C4988a m7141c(String str) {
        if (this.f34290b.get(str) != null) {
            return this.f34290b.get(str);
        }
        C4988a a = C4988a.m7139a(this.f34291c, str);
        this.f34290b.put(str, a);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UMProcessDBManager.java */
    /* renamed from: com.umeng.analytics.process.c$a */
    /* loaded from: classes2.dex */
    public static class C4988a {

        /* renamed from: a */
        public AtomicInteger f34292a = new AtomicInteger();

        /* renamed from: b */
        public SQLiteOpenHelper f34293b;

        /* renamed from: c */
        public SQLiteDatabase f34294c;

        /* renamed from: a */
        public static C4988a m7139a(Context context, String str) {
            Context a = UMGlobalContext.m6796a(context);
            C4988a aVar = new C4988a();
            aVar.f34293b = UMProcessDBCreater.m7147a(a, str);
            return aVar;
        }

        /* renamed from: b */
        public synchronized void m7138b() {
            try {
                if (this.f34292a.decrementAndGet() == 0) {
                    this.f34294c.close();
                }
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        public synchronized SQLiteDatabase m7140a() {
            if (this.f34292a.incrementAndGet() == 1) {
                this.f34294c = this.f34293b.getWritableDatabase();
            }
            return this.f34294c;
        }
    }

    /* renamed from: a */
    public synchronized SQLiteDatabase m7143a(String str) {
        return m7141c(str).m7140a();
    }
}
