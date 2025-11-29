package com.google.firebase.installations;

/* loaded from: classes2.dex */
public final /* synthetic */ class FirebaseInstallations$$Lambda$4 implements Runnable {

    /* renamed from: a */
    public final FirebaseInstallations f27541a;

    /* renamed from: b */
    public final boolean f27542b;

    public FirebaseInstallations$$Lambda$4(FirebaseInstallations firebaseInstallations, boolean z) {
        this.f27541a = firebaseInstallations;
        this.f27542b = z;
    }

    /* renamed from: a */
    public static Runnable m15574a(FirebaseInstallations firebaseInstallations, boolean z) {
        return new FirebaseInstallations$$Lambda$4(firebaseInstallations, z);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f27541a.m15592a(this.f27542b);
    }
}
