package com.flurry.sdk;

import android.support.annotation.Nullable;
import com.flurry.android.Consent;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class ef extends Consent {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1961a;

    public ef(boolean z, boolean z2, @Nullable Map<String, String> map) {
        this.f1961a = z;
        this.isGdprScope = z2;
        this.consentStrings = map;
    }

    @Override // com.flurry.android.Consent
    public boolean equals(Object obj) {
        return super.equals(obj) && this.f1961a == ((ef) obj).isLICNEnabled();
    }

    @Override // com.flurry.android.Consent
    public int hashCode() {
        return (super.hashCode() * 31) + (this.f1961a ? 1 : 0);
    }

    public boolean isLICNEnabled() {
        return this.f1961a;
    }
}
