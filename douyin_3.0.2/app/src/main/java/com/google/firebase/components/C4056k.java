package com.google.firebase.components;

import com.google.firebase.p213c.AbstractC4040a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C4056k implements AbstractC4040a {

    /* renamed from: a */
    private final C4055j f23026a;

    /* renamed from: b */
    private final C4042b f23027b;

    private C4056k(C4055j jVar, C4042b bVar) {
        this.f23026a = jVar;
        this.f23027b = bVar;
    }

    /* renamed from: a */
    public static AbstractC4040a m14150a(C4055j jVar, C4042b bVar) {
        return new C4056k(jVar, bVar);
    }

    @Override // com.google.firebase.p213c.AbstractC4040a
    /* renamed from: a */
    public Object mo14113a() {
        Object a;
        a = r1.m14182c().mo13925a(new C4067s(this.f23027b, this.f23026a));
        return a;
    }
}
