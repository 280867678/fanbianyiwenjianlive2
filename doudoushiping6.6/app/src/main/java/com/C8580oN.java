package com;

import arm.n7;
import arm.te;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: ۖۖۖۢۖۢۖۖۢۢۢۖۖۖۖۖۖۢۢۢۖۢۖۖۢۖۖۖۖۢ */
/* renamed from: com.oN */
/* loaded from: classes6.dex */
public class C8580oN {

    /* renamed from: a */
    public final List<String> f27665a = new ArrayList();

    /* renamed from: b */
    public final Map<String, List<te.a<?, ?>>> f27666b = new HashMap();

    /* renamed from: a */
    public synchronized <T, R> List<n7<T, R>> m42106a(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f27665a) {
            List<te.a<?, ?>> list = this.f27666b.get(str);
            if (list != null) {
                for (C8579oM oMVar : list) {
                    if (oMVar.m42107a(cls, cls2)) {
                        arrayList.add(oMVar.f27664c);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final synchronized List<te.a<?, ?>> m42105a(String str) {
        List<te.a<?, ?>> list;
        if (!this.f27665a.contains(str)) {
            this.f27665a.add(str);
        }
        list = this.f27666b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f27666b.put(str, list);
        }
        return list;
    }

    /* renamed from: a */
    public synchronized <T, R> void m42104a(String str, n7<T, R> n7Var, Class<T> cls, Class<R> cls2) {
        m42105a(str).add(new C8579oM(cls, cls2, n7Var));
    }

    /* renamed from: a */
    public synchronized void m42103a(List<String> list) {
        ArrayList arrayList = new ArrayList(this.f27665a);
        this.f27665a.clear();
        for (String str : list) {
            this.f27665a.add(str);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!list.contains(str2)) {
                this.f27665a.add(str2);
            }
        }
    }

    /* renamed from: b */
    public synchronized <T, R> List<Class<R>> m42102b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f27665a) {
            List<te.a<?, ?>> list = this.f27666b.get(str);
            if (list != null) {
                for (C8579oM oMVar : list) {
                    if (oMVar.m42107a(cls, cls2) && !arrayList.contains(oMVar.f27663b)) {
                        arrayList.add(oMVar.f27663b);
                    }
                }
            }
        }
        return arrayList;
    }
}
