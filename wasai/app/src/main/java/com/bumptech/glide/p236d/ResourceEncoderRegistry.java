package com.bumptech.glide.p236d;

import com.bumptech.glide.load.ResourceEncoder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.d.f */
/* loaded from: classes.dex */
public class ResourceEncoderRegistry {

    /* renamed from: a */
    private final List<C2700a<?>> f13497a = new ArrayList();

    /* renamed from: a */
    public synchronized <Z> void m11432a(Class<Z> cls, ResourceEncoder<Z> lVar) {
        this.f13497a.add(new C2700a<>(cls, lVar));
    }

    /* renamed from: a */
    public synchronized <Z> ResourceEncoder<Z> m11433a(Class<Z> cls) {
        int size = this.f13497a.size();
        for (int i = 0; i < size; i++) {
            C2700a<?> aVar = this.f13497a.get(i);
            if (aVar.m11431a(cls)) {
                return (ResourceEncoder<Z>) aVar.f13498a;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceEncoderRegistry.java */
    /* renamed from: com.bumptech.glide.d.f$a */
    /* loaded from: classes.dex */
    public static final class C2700a<T> {

        /* renamed from: a */
        final ResourceEncoder<T> f13498a;

        /* renamed from: b */
        private final Class<T> f13499b;

        C2700a(Class<T> cls, ResourceEncoder<T> lVar) {
            this.f13499b = cls;
            this.f13498a = lVar;
        }

        /* renamed from: a */
        boolean m11431a(Class<?> cls) {
            return this.f13499b.isAssignableFrom(cls);
        }
    }
}
