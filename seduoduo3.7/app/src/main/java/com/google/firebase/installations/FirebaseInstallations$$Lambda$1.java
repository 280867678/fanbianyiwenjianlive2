package com.google.firebase.installations;

/* loaded from: classes2.dex */
public final /* synthetic */ class FirebaseInstallations$$Lambda$1 implements Runnable {

    /* renamed from: a */
    public final FirebaseInstallations f27537a;

    public FirebaseInstallations$$Lambda$1(FirebaseInstallations firebaseInstallations) {
        this.f27537a = firebaseInstallations;
    }

    /* renamed from: a */
    public static Runnable m15575a(FirebaseInstallations firebaseInstallations) {
        return new FirebaseInstallations$$Lambda$1(firebaseInstallations);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f27537a.m15587b(false);
    }
}
