package com.google.firebase.components;

import com.google.firebase.k.a;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements a {

    /* renamed from: a  reason: collision with root package name */
    private final Set f7041a;

    private k(Set set) {
        this.f7041a = set;
    }

    public static a a(Set set) {
        return new k(set);
    }

    @Override // com.google.firebase.k.a
    public Object get() {
        return m.a(this.f7041a);
    }
}
