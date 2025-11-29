package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import cn.jiguang.internal.JConstants;
import com.xiaomi.push.C6299af;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6337bg;
import com.xiaomi.push.C6620r;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.xiaomi.push.service.bk */
/* loaded from: classes2.dex */
public final class C6696bk implements AbstractC6653ai {

    /* renamed from: a */
    private static volatile C6696bk f25994a;

    /* renamed from: a */
    private long f25995a;

    /* renamed from: a */
    Context f25996a;

    /* renamed from: a */
    private SharedPreferences f25997a;

    /* renamed from: a */
    private volatile boolean f25999a = false;

    /* renamed from: a */
    private ConcurrentHashMap<String, AbstractRunnableC6697a> f25998a = new ConcurrentHashMap<>();

    /* renamed from: com.xiaomi.push.service.bk$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractRunnableC6697a implements Runnable {

        /* renamed from: a */
        long f26000a;

        /* renamed from: a */
        String f26001a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractRunnableC6697a(String str, long j) {
            this.f26001a = str;
            this.f26000a = j;
        }

        /* renamed from: a */
        abstract void mo425a(C6696bk bkVar);

        @Override // java.lang.Runnable
        public void run() {
            if (C6696bk.f25994a != null) {
                Context context = C6696bk.f25994a.f25996a;
                if (C6337bg.m2561d(context)) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SharedPreferences sharedPreferences = C6696bk.f25994a.f25997a;
                    if (currentTimeMillis - sharedPreferences.getLong(":ts-" + this.f26001a, 0L) > this.f26000a || C6299af.m2693a(context)) {
                        SharedPreferences.Editor edit = C6696bk.f25994a.f25997a.edit();
                        C6620r.m912a(edit.putLong(":ts-" + this.f26001a, System.currentTimeMillis()));
                        mo425a(C6696bk.f25994a);
                    }
                }
            }
        }
    }

    private C6696bk(Context context) {
        this.f25996a = context.getApplicationContext();
        this.f25997a = context.getSharedPreferences("sync", 0);
    }

    /* renamed from: a */
    public static C6696bk m576a(Context context) {
        if (f25994a == null) {
            synchronized (C6696bk.class) {
                if (f25994a == null) {
                    f25994a = new C6696bk(context);
                }
            }
        }
        return f25994a;
    }

    /* renamed from: a */
    public String m571a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f25997a;
        return sharedPreferences.getString(str + ":" + str2, "");
    }

    @Override // com.xiaomi.push.service.AbstractC6653ai
    /* renamed from: a */
    public void mo577a() {
        if (!this.f25999a) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f25995a >= JConstants.HOUR) {
                this.f25995a = currentTimeMillis;
                this.f25999a = true;
                C6302ai.m2687a(this.f25996a).m2677a(new RunnableC6698bl(this), (int) (Math.random() * 10.0d));
            }
        }
    }

    /* renamed from: a */
    public void m575a(AbstractRunnableC6697a aVar) {
        if (this.f25998a.putIfAbsent(aVar.f26001a, aVar) == null) {
            C6302ai.m2687a(this.f25996a).m2677a(aVar, ((int) (Math.random() * 30.0d)) + 10);
        }
    }

    /* renamed from: a */
    public void m570a(String str, String str2, String str3) {
        SharedPreferences.Editor edit = f25994a.f25997a.edit();
        C6620r.m912a(edit.putString(str + ":" + str2, str3));
    }
}
