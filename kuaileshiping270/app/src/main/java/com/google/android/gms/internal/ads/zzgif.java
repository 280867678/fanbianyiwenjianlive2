package com.google.android.gms.internal.ads;

import java.security.SecureRandom;

/* loaded from: classes6.dex */
public final class zzgif extends ThreadLocal<SecureRandom> {
    @Override // java.lang.ThreadLocal
    public final /* synthetic */ SecureRandom initialValue() {
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextLong();
        return secureRandom;
    }
}
