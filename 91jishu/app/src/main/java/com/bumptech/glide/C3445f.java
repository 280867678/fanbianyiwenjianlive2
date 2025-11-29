package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.f */
/* loaded from: classes.dex */
public class C3445f {

    /* renamed from: a */
    private final Map<Class<?>, ?> f13885a;

    /* renamed from: com.bumptech.glide.f$a */
    /* loaded from: classes.dex */
    static final class C3446a {

        /* renamed from: a */
        private final Map<Class<?>, ?> f13886a = new HashMap();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public C3445f m14150b() {
            return new C3445f(this);
        }
    }

    C3445f(C3446a c3446a) {
        this.f13885a = Collections.unmodifiableMap(new HashMap(c3446a.f13886a));
    }

    /* renamed from: a */
    public boolean m14152a(Class<?> cls) {
        return this.f13885a.containsKey(cls);
    }
}
