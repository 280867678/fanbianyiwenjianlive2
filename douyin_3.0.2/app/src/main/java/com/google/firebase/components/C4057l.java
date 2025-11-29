package com.google.firebase.components;

import com.google.firebase.p213c.AbstractC4040a;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C4057l implements AbstractC4040a {

    /* renamed from: a */
    private final Set f23028a;

    private C4057l(Set set) {
        this.f23028a = set;
    }

    /* renamed from: a */
    public static AbstractC4040a m14149a(Set set) {
        return new C4057l(set);
    }

    @Override // com.google.firebase.p213c.AbstractC4040a
    /* renamed from: a */
    public Object mo14113a() {
        return C4055j.m14154a(this.f23028a);
    }
}
