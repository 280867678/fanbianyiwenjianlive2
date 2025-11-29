package com.google.firebase.iid;

import com.google.firebase.components.f;
import com.google.firebase.components.h;
import com.google.firebase.iid.Registrar;

/* loaded from: classes.dex */
final /* synthetic */ class s implements h {

    /* renamed from: a  reason: collision with root package name */
    static final h f7143a = new s();

    private s() {
    }

    @Override // com.google.firebase.components.h
    public final Object a(f fVar) {
        return new Registrar.a((FirebaseInstanceId) fVar.a(FirebaseInstanceId.class));
    }
}
