package com.flurry.sdk;

import android.support.annotation.Nullable;
import com.flurry.android.Consent;
import java.util.Map;

/* renamed from: com.flurry.sdk.ef */
/* loaded from: classes.dex */
public abstract class AbstractC1209ef extends Consent {

    /* renamed from: a */
    public boolean f2763a;

    public AbstractC1209ef(boolean z, boolean z2, @Nullable Map<String, String> map) {
        this.f2763a = z;
        this.isGdprScope = z2;
        this.consentStrings = map;
    }

    @Override // com.flurry.android.Consent
    public boolean equals(Object obj) {
        return super.equals(obj) && this.f2763a == ((AbstractC1209ef) obj).isLICNEnabled();
    }

    @Override // com.flurry.android.Consent
    public int hashCode() {
        return (super.hashCode() * 31) + (this.f2763a ? 1 : 0);
    }

    public boolean isLICNEnabled() {
        return this.f2763a;
    }
}
