package com.google.firebase.components;

import com.google.firebase.p233c.AbstractC4403a;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.a */
/* loaded from: classes2.dex */
abstract class AbstractC4404a implements AbstractC4411f {
    @Override // com.google.firebase.components.AbstractC4411f
    /* renamed from: a */
    public <T> T mo16703a(Class<T> cls) {
        AbstractC4403a<T> c = mo16701c(cls);
        if (c == null) {
            return null;
        }
        return c.mo16698a();
    }

    @Override // com.google.firebase.components.AbstractC4411f
    /* renamed from: b */
    public <T> Set<T> mo16702b(Class<T> cls) {
        return mo16700d(cls).mo16698a();
    }
}
