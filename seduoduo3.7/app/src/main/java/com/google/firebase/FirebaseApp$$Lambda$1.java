package com.google.firebase;

import android.content.Context;
import com.google.firebase.inject.Provider;

/* loaded from: classes2.dex */
public final /* synthetic */ class FirebaseApp$$Lambda$1 implements Provider {

    /* renamed from: a */
    public final FirebaseApp f26723a;

    /* renamed from: b */
    public final Context f26724b;

    public FirebaseApp$$Lambda$1(FirebaseApp firebaseApp, Context context) {
        this.f26723a = firebaseApp;
        this.f26724b = context;
    }

    /* renamed from: a */
    public static Provider m16677a(FirebaseApp firebaseApp, Context context) {
        return new FirebaseApp$$Lambda$1(firebaseApp, context);
    }

    @Override // com.google.firebase.inject.Provider
    public Object get() {
        return FirebaseApp.m16692a(this.f26723a, this.f26724b);
    }
}
