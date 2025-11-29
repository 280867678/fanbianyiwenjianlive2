package com.google.firebase.iid;

import android.util.Base64;
import com.google.android.gms.common.internal.C3262y;
import com.google.android.gms.common.util.VisibleForTesting;
import java.security.KeyPair;

/* renamed from: com.google.firebase.iid.az */
/* loaded from: classes2.dex */
final class C4479az {

    /* renamed from: a */
    private final KeyPair f25217a;

    /* renamed from: b */
    private final long f25218b;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    public C4479az(KeyPair keyPair, long j) {
        this.f25217a = keyPair;
        this.f25218b = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final KeyPair m16572a() {
        return this.f25217a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final long m16570b() {
        return this.f25218b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4479az)) {
            return false;
        }
        C4479az azVar = (C4479az) obj;
        return this.f25218b == azVar.f25218b && this.f25217a.getPublic().equals(azVar.f25217a.getPublic()) && this.f25217a.getPrivate().equals(azVar.f25217a.getPrivate());
    }

    public final int hashCode() {
        return C3262y.m21260a(this.f25217a.getPublic(), this.f25217a.getPrivate(), Long.valueOf(this.f25218b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final String m16568c() {
        return Base64.encodeToString(this.f25217a.getPublic().getEncoded(), 11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final String m16566d() {
        return Base64.encodeToString(this.f25217a.getPrivate().getEncoded(), 11);
    }
}
