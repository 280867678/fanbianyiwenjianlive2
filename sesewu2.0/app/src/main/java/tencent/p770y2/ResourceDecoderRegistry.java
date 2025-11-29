package tencent.p770y2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tencent.p212g2.ResourceDecoder;

/* renamed from: tencent.y2.e */
/* loaded from: classes.dex */
public class ResourceDecoderRegistry {

    /* renamed from: a */
    public final List<String> f26254a = new ArrayList();

    /* renamed from: b */
    public final Map<String, List<C6935a<?, ?>>> f26255b = new HashMap();

    /* compiled from: ResourceDecoderRegistry.java */
    /* renamed from: tencent.y2.e$a */
    /* loaded from: classes.dex */
    public static class C6935a<T, R> {

        /* renamed from: a */
        public final Class<T> f26256a;

        /* renamed from: b */
        public final Class<R> f26257b;

        /* renamed from: c */
        public final ResourceDecoder<T, R> f26258c;

        public C6935a(Class<T> cls, Class<R> cls2, ResourceDecoder<T, R> qVar) {
            this.f26256a = cls;
            this.f26257b = cls2;
            this.f26258c = qVar;
        }

        /* renamed from: a */
        public boolean m758a(Class<?> cls, Class<?> cls2) {
            return this.f26256a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f26257b);
        }
    }

    /* renamed from: a */
    public final synchronized List<C6935a<?, ?>> m760a(String str) {
        List<C6935a<?, ?>> list;
        if (!this.f26254a.contains(str)) {
            this.f26254a.add(str);
        }
        list = this.f26255b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f26255b.put(str, list);
        }
        return list;
    }

    /* renamed from: b */
    public synchronized <T, R> List<Class<R>> m759b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f26254a) {
            List<C6935a<?, ?>> list = this.f26255b.get(str);
            if (list != null) {
                for (C6935a<?, ?> aVar : list) {
                    if (aVar.m758a(cls, cls2) && !arrayList.contains(aVar.f26257b)) {
                        arrayList.add(aVar.f26257b);
                    }
                }
            }
        }
        return arrayList;
    }
}
