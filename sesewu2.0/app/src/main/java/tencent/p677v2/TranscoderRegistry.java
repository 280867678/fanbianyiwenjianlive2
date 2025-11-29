package tencent.p677v2;

import java.util.ArrayList;
import java.util.List;

/* renamed from: tencent.v2.f */
/* loaded from: classes.dex */
public class TranscoderRegistry {

    /* renamed from: a */
    public final List<C5710a<?, ?>> f21692a = new ArrayList();

    /* compiled from: TranscoderRegistry.java */
    /* renamed from: tencent.v2.f$a */
    /* loaded from: classes.dex */
    public static final class C5710a<Z, R> {

        /* renamed from: a */
        public final Class<Z> f21693a;

        /* renamed from: b */
        public final Class<R> f21694b;

        /* renamed from: c */
        public final ResourceTranscoder<Z, R> f21695c;

        public C5710a(Class<Z> cls, Class<R> cls2, ResourceTranscoder<Z, R> eVar) {
            this.f21693a = cls;
            this.f21694b = cls2;
            this.f21695c = eVar;
        }

        /* renamed from: a */
        public boolean m2854a(Class<?> cls, Class<?> cls2) {
            return this.f21693a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f21694b);
        }
    }

    /* renamed from: a */
    public synchronized <Z, R> List<Class<R>> m2855a(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (C5710a<?, ?> aVar : this.f21692a) {
            if (aVar.m2854a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }
}
