package com.google.firebase.iid;

import android.util.Base64;
import com.google.android.gms.common.internal.C2899y;
import com.google.android.gms.common.util.VisibleForTesting;
import java.security.KeyPair;

/* renamed from: com.google.firebase.iid.az */
/* loaded from: classes.dex */
final class C4116az {

    /* renamed from: a */
    private final KeyPair f23191a;

    /* renamed from: b */
    private final long f23192b;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    public C4116az(KeyPair keyPair, long j) {
        this.f23191a = keyPair;
        this.f23192b = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final KeyPair m13987a() {
        return this.f23191a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final long m13985b() {
        return this.f23192b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4116az)) {
            return false;
        }
        C4116az azVar = (C4116az) obj;
        return this.f23192b == azVar.f23192b && this.f23191a.getPublic().equals(azVar.f23191a.getPublic()) && this.f23191a.getPrivate().equals(azVar.f23191a.getPrivate());
    }

    public final int hashCode() {
        return C2899y.m18675a(this.f23191a.getPublic(), this.f23191a.getPrivate(), Long.valueOf(this.f23192b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final String m13983c() {
        return Base64.encodeToString(this.f23191a.getPublic().getEncoded(), 11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final String m13981d() {
        return Base64.encodeToString(this.f23191a.getPrivate().getEncoded(), 11);
    }
}
