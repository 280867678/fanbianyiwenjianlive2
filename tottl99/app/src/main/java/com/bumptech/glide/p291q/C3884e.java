package com.bumptech.glide.p291q;

import com.bumptech.glide.load.AbstractC3526l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.q.e */
/* loaded from: classes.dex */
public class C3884e {

    /* renamed from: a */
    private final List<String> f14834a = new ArrayList();

    /* renamed from: b */
    private final Map<String, List<C3885a<?, ?>>> f14835b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.q.e$a */
    /* loaded from: classes.dex */
    public static class C3885a<T, R> {

        /* renamed from: a */
        private final Class<T> f14836a;

        /* renamed from: b */
        final Class<R> f14837b;

        /* renamed from: c */
        final AbstractC3526l<T, R> f14838c;

        public C3885a(Class<T> cls, Class<R> cls2, AbstractC3526l<T, R> abstractC3526l) {
            this.f14836a = cls;
            this.f14837b = cls2;
            this.f14838c = abstractC3526l;
        }

        /* renamed from: a */
        public boolean mo13594a(Class<?> cls, Class<?> cls2) {
            return this.f14836a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f14837b);
        }
    }

    /* renamed from: c */
    private synchronized List<C3885a<?, ?>> m17177c(String str) {
        List<C3885a<?, ?>> list;
        if (!this.f14834a.contains(str)) {
            this.f14834a.add(str);
        }
        list = this.f14835b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f14835b.put(str, list);
        }
        return list;
    }

    /* renamed from: a */
    public synchronized <T, R> void mo13589a(String str, AbstractC3526l<T, R> abstractC3526l, Class<T> cls, Class<R> cls2) {
        m17177c(str).add(new C3885a<>(cls, cls2, abstractC3526l));
    }

    /* renamed from: b */
    public synchronized <T, R> List<AbstractC3526l<T, R>> mo13590b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f14834a) {
            List<C3885a<?, ?>> list = this.f14835b.get(str);
            if (list != null) {
                for (C3885a<?, ?> c3885a : list) {
                    if (c3885a.mo13594a(cls, cls2)) {
                        arrayList.add(c3885a.f14838c);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public synchronized <T, R> List<Class<R>> mo13591d(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f14834a) {
            List<C3885a<?, ?>> list = this.f14835b.get(str);
            if (list != null) {
                for (C3885a<?, ?> c3885a : list) {
                    if (c3885a.mo13594a(cls, cls2) && !arrayList.contains(c3885a.f14837b)) {
                        arrayList.add(c3885a.f14837b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public synchronized <T, R> void mo13592e(String str, AbstractC3526l<T, R> abstractC3526l, Class<T> cls, Class<R> cls2) {
        m17177c(str).add(0, new C3885a<>(cls, cls2, abstractC3526l));
    }

    /* renamed from: f */
    public synchronized void mo13593f(List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f14834a);
        this.f14834a.clear();
        for (String str : list) {
            this.f14834a.add(str);
        }
        for (String str2 : arrayList) {
            if (!list.contains(str2)) {
                this.f14834a.add(str2);
            }
        }
    }
}
