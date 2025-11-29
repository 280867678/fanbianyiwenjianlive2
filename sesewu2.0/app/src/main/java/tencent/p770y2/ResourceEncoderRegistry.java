package tencent.p770y2;

import java.util.ArrayList;
import java.util.List;
import tencent.p212g2.ResourceEncoder;

/* renamed from: tencent.y2.f */
/* loaded from: classes.dex */
public class ResourceEncoderRegistry {

    /* renamed from: a */
    public final List<C6936a<?>> f26259a = new ArrayList();

    /* compiled from: ResourceEncoderRegistry.java */
    /* renamed from: tencent.y2.f$a */
    /* loaded from: classes.dex */
    public static final class C6936a<T> {

        /* renamed from: a */
        public final Class<T> f26260a;

        /* renamed from: b */
        public final ResourceEncoder<T> f26261b;

        public C6936a(Class<T> cls, ResourceEncoder<T> rVar) {
            this.f26260a = cls;
            this.f26261b = rVar;
        }
    }

    /* renamed from: a */
    public synchronized <Z> ResourceEncoder<Z> m757a(Class<Z> cls) {
        int size = this.f26259a.size();
        for (int i = 0; i < size; i++) {
            C6936a<?> aVar = this.f26259a.get(i);
            if (aVar.f26260a.isAssignableFrom(cls)) {
                return (ResourceEncoder<Z>) aVar.f26261b;
            }
        }
        return null;
    }
}
