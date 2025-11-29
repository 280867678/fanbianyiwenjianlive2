package com.bumptech.glide.p236d;

import com.bumptech.glide.load.ResourceDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.d.e */
/* loaded from: classes.dex */
public class ResourceDecoderRegistry {

    /* renamed from: a */
    private final List<String> f13492a = new ArrayList();

    /* renamed from: b */
    private final Map<String, List<C2699a<?, ?>>> f13493b = new HashMap();

    /* renamed from: a */
    public synchronized void m11436a(List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f13492a);
        this.f13492a.clear();
        this.f13492a.addAll(list);
        for (String str : arrayList) {
            if (!list.contains(str)) {
                this.f13492a.add(str);
            }
        }
    }

    /* renamed from: a */
    public synchronized <T, R> List<ResourceDecoder<T, R>> m11439a(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f13492a) {
            List<C2699a<?, ?>> list = this.f13493b.get(str);
            if (list != null) {
                for (C2699a<?, ?> aVar : list) {
                    if (aVar.m11434a(cls, cls2)) {
                        arrayList.add(aVar.f13495b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public synchronized <T, R> List<Class<R>> m11435b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f13492a) {
            List<C2699a<?, ?>> list = this.f13493b.get(str);
            if (list != null) {
                for (C2699a<?, ?> aVar : list) {
                    if (aVar.m11434a(cls, cls2) && !arrayList.contains(aVar.f13494a)) {
                        arrayList.add(aVar.f13494a);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized <T, R> void m11437a(String str, ResourceDecoder<T, R> kVar, Class<T> cls, Class<R> cls2) {
        m11438a(str).add(new C2699a<>(cls, cls2, kVar));
    }

    /* renamed from: a */
    private synchronized List<C2699a<?, ?>> m11438a(String str) {
        List<C2699a<?, ?>> list;
        if (!this.f13492a.contains(str)) {
            this.f13492a.add(str);
        }
        list = this.f13493b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f13493b.put(str, list);
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceDecoderRegistry.java */
    /* renamed from: com.bumptech.glide.d.e$a */
    /* loaded from: classes.dex */
    public static class C2699a<T, R> {

        /* renamed from: a */
        final Class<R> f13494a;

        /* renamed from: b */
        final ResourceDecoder<T, R> f13495b;

        /* renamed from: c */
        private final Class<T> f13496c;

        public C2699a(Class<T> cls, Class<R> cls2, ResourceDecoder<T, R> kVar) {
            this.f13496c = cls;
            this.f13494a = cls2;
            this.f13495b = kVar;
        }

        /* renamed from: a */
        public boolean m11434a(Class<?> cls, Class<?> cls2) {
            return this.f13496c.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f13494a);
        }
    }
}
