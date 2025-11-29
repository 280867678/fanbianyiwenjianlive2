package com.bumptech.glide.p295q;

import com.bumptech.glide.load.AbstractC3617l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.q.e */
/* loaded from: classes.dex */
public class C3975e {

    /* renamed from: a */
    private final List<String> f15013a = new ArrayList();

    /* renamed from: b */
    private final Map<String, List<C3976a<?, ?>>> f15014b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.q.e$a */
    /* loaded from: classes.dex */
    public static class C3976a<T, R> {

        /* renamed from: a */
        private final Class<T> f15015a;

        /* renamed from: b */
        final Class<R> f15016b;

        /* renamed from: c */
        final AbstractC3617l<T, R> f15017c;

        public C3976a(Class<T> cls, Class<R> cls2, AbstractC3617l<T, R> abstractC3617l) {
            this.f15015a = cls;
            this.f15016b = cls2;
            this.f15017c = abstractC3617l;
        }

        /* renamed from: a */
        public boolean m14043a(Class<?> cls, Class<?> cls2) {
            return this.f15015a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f15016b);
        }
    }

    /* renamed from: c */
    private synchronized List<C3976a<?, ?>> m14047c(String str) {
        List<C3976a<?, ?>> list;
        if (!this.f15013a.contains(str)) {
            this.f15013a.add(str);
        }
        list = this.f15014b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f15014b.put(str, list);
        }
        return list;
    }

    /* renamed from: a */
    public synchronized <T, R> void m14049a(String str, AbstractC3617l<T, R> abstractC3617l, Class<T> cls, Class<R> cls2) {
        m14047c(str).add(new C3976a<>(cls, cls2, abstractC3617l));
    }

    /* renamed from: b */
    public synchronized <T, R> List<AbstractC3617l<T, R>> m14048b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f15013a) {
            List<C3976a<?, ?>> list = this.f15014b.get(str);
            if (list != null) {
                for (C3976a<?, ?> c3976a : list) {
                    if (c3976a.m14043a(cls, cls2)) {
                        arrayList.add(c3976a.f15017c);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public synchronized <T, R> List<Class<R>> m14046d(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f15013a) {
            List<C3976a<?, ?>> list = this.f15014b.get(str);
            if (list != null) {
                for (C3976a<?, ?> c3976a : list) {
                    if (c3976a.m14043a(cls, cls2) && !arrayList.contains(c3976a.f15016b)) {
                        arrayList.add(c3976a.f15016b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public synchronized <T, R> void m14045e(String str, AbstractC3617l<T, R> abstractC3617l, Class<T> cls, Class<R> cls2) {
        m14047c(str).add(0, new C3976a<>(cls, cls2, abstractC3617l));
    }

    /* renamed from: f */
    public synchronized void m14044f(List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f15013a);
        this.f15013a.clear();
        for (String str : list) {
            this.f15013a.add(str);
        }
        for (String str2 : arrayList) {
            if (!list.contains(str2)) {
                this.f15013a.add(str2);
            }
        }
    }
}
