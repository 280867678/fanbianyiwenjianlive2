package com.google.firebase.iid;

import android.util.Base64;
import com.google.android.gms.common.internal.y;
import com.google.android.gms.common.util.VisibleForTesting;
import java.security.KeyPair;

/* loaded from: classes.dex */
final class a1 {

    /* renamed from: a  reason: collision with root package name */
    private final KeyPair f7102a;

    /* renamed from: b  reason: collision with root package name */
    private final long f7103b;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    public a1(KeyPair keyPair, long j) {
        this.f7102a = keyPair;
        this.f7103b = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String c() {
        return Base64.encodeToString(this.f7102a.getPublic().getEncoded(), 11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d() {
        return Base64.encodeToString(this.f7102a.getPrivate().getEncoded(), 11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long a() {
        return this.f7103b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final KeyPair b() {
        return this.f7102a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return this.f7103b == a1Var.f7103b && this.f7102a.getPublic().equals(a1Var.f7102a.getPublic()) && this.f7102a.getPrivate().equals(a1Var.f7102a.getPrivate());
    }

    public final int hashCode() {
        return y.a(this.f7102a.getPublic(), this.f7102a.getPrivate(), Long.valueOf(this.f7103b));
    }
}
