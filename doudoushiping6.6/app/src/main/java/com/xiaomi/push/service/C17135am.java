package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import com.p137d.p138a.p140b.C4332g;
import com.tomatolive.library.utils.DateUtils;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.push.C16790am;
import com.xiaomi.push.C17071j;
import com.xiaomi.push.C17072ja;
import com.xiaomi.push.C17088m;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.xiaomi.push.service.am */
/* loaded from: classes5.dex */
public final class C17135am implements AbstractC17206k {

    /* renamed from: f */
    private static volatile C17135am f54593f;

    /* renamed from: a */
    Context f54594a;

    /* renamed from: b */
    private SharedPreferences f54595b;

    /* renamed from: c */
    private long f54596c;

    /* renamed from: d */
    private volatile boolean f54597d = false;

    /* renamed from: e */
    private ConcurrentHashMap<String, AbstractRunnableC17136a> f54598e = new ConcurrentHashMap<>();

    /* renamed from: com.xiaomi.push.service.am$a */
    /* loaded from: classes5.dex */
    public static abstract class AbstractRunnableC17136a implements Runnable {

        /* renamed from: c */
        String f54599c;

        /* renamed from: d */
        long f54600d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractRunnableC17136a(String str, long j) {
            this.f54599c = str;
            this.f54600d = j;
        }

        /* renamed from: a */
        abstract void mo19245a(C17135am amVar);

        @Override // java.lang.Runnable
        public void run() {
            if (C17135am.f54593f != null) {
                Context context = C17135am.f54593f.f54594a;
                if (C16790am.m21396e(context)) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SharedPreferences sharedPreferences = C17135am.f54593f.f54595b;
                    if (currentTimeMillis - sharedPreferences.getLong(":ts-" + this.f54599c, 0L) > this.f54600d || C17071j.m19653a(context)) {
                        SharedPreferences.Editor edit = C17135am.f54593f.f54595b.edit();
                        C17072ja.m19651a(edit.putLong(":ts-" + this.f54599c, System.currentTimeMillis()));
                        mo19245a(C17135am.f54593f);
                    }
                }
            }
        }
    }

    private C17135am(Context context) {
        this.f54594a = context.getApplicationContext();
        this.f54595b = context.getSharedPreferences(C4332g.f12696a, 0);
    }

    /* renamed from: a */
    public static C17135am m19432a(Context context) {
        if (f54593f == null) {
            synchronized (C17135am.class) {
                if (f54593f == null) {
                    f54593f = new C17135am(context);
                }
            }
        }
        return f54593f;
    }

    /* renamed from: a */
    public String m19428a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f54595b;
        return sharedPreferences.getString(str + C16737c.f52579I + str2, "");
    }

    @Override // com.xiaomi.push.service.AbstractC17206k
    /* renamed from: a */
    public void mo19179a() {
        if (!this.f54597d) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f54596c >= DateUtils.ONE_HOUR_MILLIONS) {
                this.f54596c = currentTimeMillis;
                this.f54597d = true;
                C17088m.m19613a(this.f54594a).m19606a(new RunnableC17137an(this), (int) (Math.random() * 10.0d));
            }
        }
    }

    /* renamed from: a */
    public void m19431a(AbstractRunnableC17136a aVar) {
        if (this.f54598e.putIfAbsent(aVar.f54599c, aVar) == null) {
            C17088m.m19613a(this.f54594a).m19606a(aVar, ((int) (Math.random() * 30.0d)) + 10);
        }
    }

    /* renamed from: a */
    public void m19427a(String str, String str2, String str3) {
        SharedPreferences.Editor edit = f54593f.f54595b.edit();
        C17072ja.m19651a(edit.putString(str + C16737c.f52579I + str2, str3));
    }
}
