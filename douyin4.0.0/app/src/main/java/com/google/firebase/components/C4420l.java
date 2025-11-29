package com.google.firebase.components;

import com.google.firebase.p233c.AbstractC4403a;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.l */
/* loaded from: classes2.dex */
public final /* synthetic */ class C4420l implements AbstractC4403a {

    /* renamed from: a */
    private final Set f25054a;

    private C4420l(Set set) {
        this.f25054a = set;
    }

    /* renamed from: a */
    public static AbstractC4403a m16734a(Set set) {
        return new C4420l(set);
    }

    @Override // com.google.firebase.p233c.AbstractC4403a
    /* renamed from: a */
    public Object mo16698a() {
        return C4418j.m16739a(this.f25054a);
    }
}
