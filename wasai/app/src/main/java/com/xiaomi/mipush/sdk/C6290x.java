package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.xiaomi.mipush.sdk.x */
/* loaded from: classes2.dex */
public class C6290x {

    /* renamed from: a */
    private static volatile C6290x f23965a;

    /* renamed from: b */
    private Context f23966b;

    /* renamed from: c */
    private List<C6258bj> f23967c = new ArrayList();

    private C6290x(Context context) {
        this.f23966b = context.getApplicationContext();
        if (this.f23966b == null) {
            this.f23966b = context;
        }
    }

    /* renamed from: a */
    public static C6290x m2723a(Context context) {
        if (f23965a == null) {
            synchronized (C6290x.class) {
                if (f23965a == null) {
                    f23965a = new C6290x(context);
                }
            }
        }
        return f23965a;
    }

    /* renamed from: a */
    public synchronized String m2722a(EnumC6229al alVar) {
        return this.f23966b.getSharedPreferences("mipush_extra", 0).getString(alVar.name(), "");
    }

    /* renamed from: a */
    public synchronized void m2721a(EnumC6229al alVar, String str) {
        SharedPreferences sharedPreferences = this.f23966b.getSharedPreferences("mipush_extra", 0);
        sharedPreferences.edit().putString(alVar.name(), str).commit();
    }

    /* renamed from: a */
    public void m2720a(String str) {
        synchronized (this.f23967c) {
            C6258bj bjVar = new C6258bj();
            bjVar.f23897a = 0;
            bjVar.f23898b = str;
            if (this.f23967c.contains(bjVar)) {
                this.f23967c.remove(bjVar);
            }
            this.f23967c.add(bjVar);
        }
    }

    /* renamed from: b */
    public void m2719b(String str) {
        synchronized (this.f23967c) {
            C6258bj bjVar = new C6258bj();
            bjVar.f23898b = str;
            if (this.f23967c.contains(bjVar)) {
                Iterator<C6258bj> it2 = this.f23967c.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    C6258bj next = it2.next();
                    if (bjVar.equals(next)) {
                        bjVar = next;
                        break;
                    }
                }
            }
            bjVar.f23897a++;
            this.f23967c.remove(bjVar);
            this.f23967c.add(bjVar);
        }
    }

    /* renamed from: c */
    public int m2718c(String str) {
        synchronized (this.f23967c) {
            C6258bj bjVar = new C6258bj();
            bjVar.f23898b = str;
            if (this.f23967c.contains(bjVar)) {
                for (C6258bj bjVar2 : this.f23967c) {
                    if (bjVar2.equals(bjVar)) {
                        return bjVar2.f23897a;
                    }
                }
            }
            return 0;
        }
    }

    /* renamed from: d */
    public void m2717d(String str) {
        synchronized (this.f23967c) {
            C6258bj bjVar = new C6258bj();
            bjVar.f23898b = str;
            if (this.f23967c.contains(bjVar)) {
                this.f23967c.remove(bjVar);
            }
        }
    }

    /* renamed from: e */
    public boolean m2716e(String str) {
        synchronized (this.f23967c) {
            C6258bj bjVar = new C6258bj();
            bjVar.f23898b = str;
            return this.f23967c.contains(bjVar);
        }
    }
}
