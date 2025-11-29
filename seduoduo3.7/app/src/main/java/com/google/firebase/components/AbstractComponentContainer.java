package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public abstract class AbstractComponentContainer implements ComponentContainer {
    @Override // com.google.firebase.components.ComponentContainer
    /* renamed from: a */
    public <T> T mo16564a(Class<T> cls) {
        Provider<T> d = mo16561d(cls);
        if (d == null) {
            return null;
        }
        return d.get();
    }

    @Override // com.google.firebase.components.ComponentContainer
    /* renamed from: c */
    public <T> Set<T> mo16562c(Class<T> cls) {
        return mo16563b(cls).get();
    }
}
