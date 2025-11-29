package com.bumptech.glide.p133c;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ResourceDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.c.e */
/* loaded from: classes.dex */
public class ResourceDecoderRegistry {

    /* renamed from: a */
    private final List<String> f11261a = new ArrayList();

    /* renamed from: b */
    private final Map<String, List<C1744a<?, ?>>> f11262b = new HashMap();

    /* renamed from: a */
    public synchronized void m25477a(@NonNull List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f11261a);
        this.f11261a.clear();
        for (String str : list) {
            this.f11261a.add(str);
        }
        for (String str2 : arrayList) {
            if (!list.contains(str2)) {
                this.f11261a.add(str2);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public synchronized <T, R> List<ResourceDecoder<T, R>> m25480a(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f11261a) {
            List<C1744a<?, ?>> list = this.f11262b.get(str);
            if (list != null) {
                for (C1744a<?, ?> aVar : list) {
                    if (aVar.m25474a(cls, cls2)) {
                        arrayList.add(aVar.f11264b);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: b */
    public synchronized <T, R> List<Class<R>> m25476b(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f11261a) {
            List<C1744a<?, ?>> list = this.f11262b.get(str);
            if (list != null) {
                for (C1744a<?, ?> aVar : list) {
                    if (aVar.m25474a(cls, cls2) && !arrayList.contains(aVar.f11263a)) {
                        arrayList.add(aVar.f11263a);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized <T, R> void m25478a(@NonNull String str, @NonNull ResourceDecoder<T, R> gVar, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        m25479a(str).add(new C1744a<>(cls, cls2, gVar));
    }

    /* renamed from: b */
    public synchronized <T, R> void m25475b(@NonNull String str, @NonNull ResourceDecoder<T, R> gVar, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        m25479a(str).add(0, new C1744a<>(cls, cls2, gVar));
    }

    @NonNull
    /* renamed from: a */
    private synchronized List<C1744a<?, ?>> m25479a(@NonNull String str) {
        List<C1744a<?, ?>> list;
        if (!this.f11261a.contains(str)) {
            this.f11261a.add(str);
        }
        list = this.f11262b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f11262b.put(str, list);
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceDecoderRegistry.java */
    /* renamed from: com.bumptech.glide.c.e$a */
    /* loaded from: classes.dex */
    public static class C1744a<T, R> {

        /* renamed from: a */
        final Class<R> f11263a;

        /* renamed from: b */
        final ResourceDecoder<T, R> f11264b;

        /* renamed from: c */
        private final Class<T> f11265c;

        public C1744a(@NonNull Class<T> cls, @NonNull Class<R> cls2, ResourceDecoder<T, R> gVar) {
            this.f11265c = cls;
            this.f11263a = cls2;
            this.f11264b = gVar;
        }

        /* renamed from: a */
        public boolean m25474a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f11265c.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f11263a);
        }
    }
}
