package com.google.firebase.components;

import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
abstract class a implements f {
    @Override // com.google.firebase.components.f
    public <T> T a(Class<T> cls) {
        com.google.firebase.k.a<T> b2 = b(cls);
        if (b2 == null) {
            return null;
        }
        return b2.get();
    }

    @Override // com.google.firebase.components.f
    public <T> Set<T> d(Class<T> cls) {
        return c(cls).get();
    }
}
