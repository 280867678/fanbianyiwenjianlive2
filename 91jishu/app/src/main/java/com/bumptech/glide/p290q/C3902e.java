package com.bumptech.glide.p290q;

import com.bumptech.glide.load.AbstractC3544l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.q.e */
/* loaded from: classes.dex */
public class C3902e {

    /* renamed from: a */
    private final List<String> f14840a = new ArrayList();

    /* renamed from: b */
    private final Map<String, List<C3903a<?, ?>>> f14841b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.q.e$a */
    /* loaded from: classes.dex */
    public static class C3903a<T, R> {

        /* renamed from: a */
        private final Class<T> f14842a;

        /* renamed from: b */
        final Class<R> f14843b;

        /* renamed from: c */
        final AbstractC3544l<T, R> f14844c;

        public C3903a(Class<T> cls, Class<R> cls2, AbstractC3544l<T, R> abstractC3544l) {
            this.f14842a = cls;
            this.f14843b = cls2;
            this.f14844c = abstractC3544l;
        }

        /* renamed from: a */
        public boolean m13132a(Class<?> cls, Class<?> cls2) {
            return this.f14842a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f14843b);
        }
    }

    /* renamed from: c */
    private synchronized List<C3903a<?, ?>> m13136c(String str) {
        List<C3903a<?, ?>> list;
        if (!this.f14840a.contains(str)) {
            this.f14840a.add(str);
        }
        list = this.f14841b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f14841b.put(str, list);
        }
        return list;
    }

    /* renamed from: a */
    public synchronized <T, R> void m13138a(String str, AbstractC3544l<T, R> abstractC3544l, Class<T> cls, Class<R> cls2) {
        m13136c(str).add(new C3903a<>(cls, cls2, abstractC3544l));
    }

    /* renamed from: b */
    public synchronized <T, R> List<AbstractC3544l<T, R>> m13137b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f14840a) {
            List<C3903a<?, ?>> list = this.f14841b.get(str);
            if (list != null) {
                for (C3903a<?, ?> c3903a : list) {
                    if (c3903a.m13132a(cls, cls2)) {
                        arrayList.add(c3903a.f14844c);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public synchronized <T, R> List<Class<R>> m13135d(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f14840a) {
            List<C3903a<?, ?>> list = this.f14841b.get(str);
            if (list != null) {
                for (C3903a<?, ?> c3903a : list) {
                    if (c3903a.m13132a(cls, cls2) && !arrayList.contains(c3903a.f14843b)) {
                        arrayList.add(c3903a.f14843b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public synchronized <T, R> void m13134e(String str, AbstractC3544l<T, R> abstractC3544l, Class<T> cls, Class<R> cls2) {
        m13136c(str).add(0, new C3903a<>(cls, cls2, abstractC3544l));
    }

    /* renamed from: f */
    public synchronized void m13133f(List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f14840a);
        this.f14840a.clear();
        for (String str : list) {
            this.f14840a.add(str);
        }
        for (String str2 : arrayList) {
            if (!list.contains(str2)) {
                this.f14840a.add(str2);
            }
        }
    }
}
