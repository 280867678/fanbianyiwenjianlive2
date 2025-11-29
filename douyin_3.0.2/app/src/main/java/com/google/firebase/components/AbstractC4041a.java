package com.google.firebase.components;

import com.google.firebase.p213c.AbstractC4040a;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.a */
/* loaded from: classes.dex */
abstract class AbstractC4041a implements AbstractC4048f {
    @Override // com.google.firebase.components.AbstractC4048f
    /* renamed from: a */
    public <T> T mo14118a(Class<T> cls) {
        AbstractC4040a<T> c = mo14116c(cls);
        if (c == null) {
            return null;
        }
        return c.mo14113a();
    }

    @Override // com.google.firebase.components.AbstractC4048f
    /* renamed from: b */
    public <T> Set<T> mo14117b(Class<T> cls) {
        return mo14115d(cls).mo14113a();
    }
}
