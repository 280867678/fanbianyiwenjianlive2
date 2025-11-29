package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.f */
/* loaded from: classes.dex */
public class C3427f {

    /* renamed from: a */
    private final Map<Class<?>, ?> f13879a;

    /* renamed from: com.bumptech.glide.f$a */
    /* loaded from: classes.dex */
    static final class C3428a {

        /* renamed from: a */
        private final Map<Class<?>, ?> f13880a = new HashMap();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public C3427f mo12746b() {
            return new C3427f(this);
        }
    }

    C3427f(C3428a c3428a) {
        this.f13879a = Collections.unmodifiableMap(new HashMap(c3428a.f13880a));
    }

    /* renamed from: a */
    public boolean mo12745a(Class<?> cls) {
        return this.f13879a.containsKey(cls);
    }
}
