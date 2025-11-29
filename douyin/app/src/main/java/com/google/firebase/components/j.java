package com.google.firebase.components;

import com.google.firebase.k.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements a {

    /* renamed from: a  reason: collision with root package name */
    private final m f7039a;

    /* renamed from: b  reason: collision with root package name */
    private final e f7040b;

    private j(m mVar, e eVar) {
        this.f7039a = mVar;
        this.f7040b = eVar;
    }

    public static a a(m mVar, e eVar) {
        return new j(mVar, eVar);
    }

    @Override // com.google.firebase.k.a
    public Object get() {
        Object a2;
        a2 = r1.b().a(new s(this.f7040b, this.f7039a));
        return a2;
    }
}
