package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.xiaomi.mipush.sdk.ac */
/* loaded from: classes3.dex */
public class C16693ac {

    /* renamed from: a */
    private static volatile C16693ac f52476a;

    /* renamed from: b */
    private Context f52477b;

    /* renamed from: c */
    private List<C16733bm> f52478c = new ArrayList();

    private C16693ac(Context context) {
        this.f52477b = context.getApplicationContext();
        if (this.f52477b == null) {
            this.f52477b = context;
        }
    }

    /* renamed from: a */
    public static C16693ac m21879a(Context context) {
        if (f52476a == null) {
            synchronized (C16693ac.class) {
                if (f52476a == null) {
                    f52476a = new C16693ac(context);
                }
            }
        }
        return f52476a;
    }

    /* renamed from: a */
    public synchronized String m21878a(EnumC16711at atVar) {
        return this.f52477b.getSharedPreferences("mipush_extra", 0).getString(atVar.name(), "");
    }

    /* renamed from: a */
    public synchronized void m21877a(EnumC16711at atVar, String str) {
        SharedPreferences sharedPreferences = this.f52477b.getSharedPreferences("mipush_extra", 0);
        sharedPreferences.edit().putString(atVar.name(), str).commit();
    }

    /* renamed from: a */
    public void m21876a(String str) {
        synchronized (this.f52478c) {
            C16733bm bmVar = new C16733bm();
            bmVar.f52564a = 0;
            bmVar.f52565b = str;
            if (this.f52478c.contains(bmVar)) {
                this.f52478c.remove(bmVar);
            }
            this.f52478c.add(bmVar);
        }
    }

    /* renamed from: b */
    public void m21875b(String str) {
        synchronized (this.f52478c) {
            C16733bm bmVar = new C16733bm();
            bmVar.f52565b = str;
            if (this.f52478c.contains(bmVar)) {
                Iterator<C16733bm> it2 = this.f52478c.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    C16733bm next = it2.next();
                    if (bmVar.equals(next)) {
                        bmVar = next;
                        break;
                    }
                }
            }
            bmVar.f52564a++;
            this.f52478c.remove(bmVar);
            this.f52478c.add(bmVar);
        }
    }

    /* renamed from: c */
    public int m21874c(String str) {
        synchronized (this.f52478c) {
            C16733bm bmVar = new C16733bm();
            bmVar.f52565b = str;
            if (this.f52478c.contains(bmVar)) {
                for (C16733bm bmVar2 : this.f52478c) {
                    if (bmVar2.equals(bmVar)) {
                        return bmVar2.f52564a;
                    }
                }
            }
            return 0;
        }
    }

    /* renamed from: d */
    public void m21873d(String str) {
        synchronized (this.f52478c) {
            C16733bm bmVar = new C16733bm();
            bmVar.f52565b = str;
            if (this.f52478c.contains(bmVar)) {
                this.f52478c.remove(bmVar);
            }
        }
    }

    /* renamed from: e */
    public boolean m21872e(String str) {
        synchronized (this.f52478c) {
            C16733bm bmVar = new C16733bm();
            bmVar.f52565b = str;
            return this.f52478c.contains(bmVar);
        }
    }
}
