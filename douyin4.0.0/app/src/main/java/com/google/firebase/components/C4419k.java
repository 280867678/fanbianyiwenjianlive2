package com.google.firebase.components;

import com.google.firebase.p233c.AbstractC4403a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.k */
/* loaded from: classes2.dex */
public final /* synthetic */ class C4419k implements AbstractC4403a {

    /* renamed from: a */
    private final C4418j f25052a;

    /* renamed from: b */
    private final C4405b f25053b;

    private C4419k(C4418j jVar, C4405b bVar) {
        this.f25052a = jVar;
        this.f25053b = bVar;
    }

    /* renamed from: a */
    public static AbstractC4403a m16735a(C4418j jVar, C4405b bVar) {
        return new C4419k(jVar, bVar);
    }

    @Override // com.google.firebase.p233c.AbstractC4403a
    /* renamed from: a */
    public Object mo16698a() {
        Object a;
        a = r1.m16767c().mo16510a(new C4430s(this.f25053b, this.f25052a));
        return a;
    }
}
