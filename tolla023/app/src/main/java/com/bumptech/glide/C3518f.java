package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.f */
/* loaded from: classes.dex */
public class C3518f {

    /* renamed from: a */
    private final Map<Class<?>, ?> f14058a;

    /* renamed from: com.bumptech.glide.f$a */
    /* loaded from: classes.dex */
    static final class C3519a {

        /* renamed from: a */
        private final Map<Class<?>, ?> f14059a = new HashMap();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public C3518f m15061b() {
            return new C3518f(this);
        }
    }

    C3518f(C3519a c3519a) {
        this.f14058a = Collections.unmodifiableMap(new HashMap(c3519a.f14059a));
    }

    /* renamed from: a */
    public boolean m15063a(Class<?> cls) {
        return this.f14058a.containsKey(cls);
    }
}
