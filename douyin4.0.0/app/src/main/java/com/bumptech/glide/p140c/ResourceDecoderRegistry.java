package com.bumptech.glide.p140c;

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
    private final List<String> f13005a = new ArrayList();

    /* renamed from: b */
    private final Map<String, List<C2028a<?, ?>>> f13006b = new HashMap();

    /* renamed from: a */
    public synchronized void m28610a(@NonNull List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f13005a);
        this.f13005a.clear();
        for (String str : list) {
            this.f13005a.add(str);
        }
        for (String str2 : arrayList) {
            if (!list.contains(str2)) {
                this.f13005a.add(str2);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public synchronized <T, R> List<ResourceDecoder<T, R>> m28613a(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f13005a) {
            List<C2028a<?, ?>> list = this.f13006b.get(str);
            if (list != null) {
                for (C2028a<?, ?> aVar : list) {
                    if (aVar.m28607a(cls, cls2)) {
                        arrayList.add(aVar.f13008b);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: b */
    public synchronized <T, R> List<Class<R>> m28609b(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f13005a) {
            List<C2028a<?, ?>> list = this.f13006b.get(str);
            if (list != null) {
                for (C2028a<?, ?> aVar : list) {
                    if (aVar.m28607a(cls, cls2) && !arrayList.contains(aVar.f13007a)) {
                        arrayList.add(aVar.f13007a);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized <T, R> void m28611a(@NonNull String str, @NonNull ResourceDecoder<T, R> gVar, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        m28612a(str).add(new C2028a<>(cls, cls2, gVar));
    }

    /* renamed from: b */
    public synchronized <T, R> void m28608b(@NonNull String str, @NonNull ResourceDecoder<T, R> gVar, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        m28612a(str).add(0, new C2028a<>(cls, cls2, gVar));
    }

    @NonNull
    /* renamed from: a */
    private synchronized List<C2028a<?, ?>> m28612a(@NonNull String str) {
        List<C2028a<?, ?>> list;
        if (!this.f13005a.contains(str)) {
            this.f13005a.add(str);
        }
        list = this.f13006b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f13006b.put(str, list);
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceDecoderRegistry.java */
    /* renamed from: com.bumptech.glide.c.e$a */
    /* loaded from: classes.dex */
    public static class C2028a<T, R> {

        /* renamed from: a */
        final Class<R> f13007a;

        /* renamed from: b */
        final ResourceDecoder<T, R> f13008b;

        /* renamed from: c */
        private final Class<T> f13009c;

        public C2028a(@NonNull Class<T> cls, @NonNull Class<R> cls2, ResourceDecoder<T, R> gVar) {
            this.f13009c = cls;
            this.f13007a = cls2;
            this.f13008b = gVar;
        }

        /* renamed from: a */
        public boolean m28607a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f13009c.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f13007a);
        }
    }
}
