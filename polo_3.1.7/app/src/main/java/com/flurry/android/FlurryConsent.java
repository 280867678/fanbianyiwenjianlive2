package com.flurry.android;

import android.support.annotation.Nullable;
import java.util.Map;

/* loaded from: classes.dex */
public final class FlurryConsent extends Consent {
    public FlurryConsent(boolean z, @Nullable Map<String, String> map) {
        this.isGdprScope = z;
        this.consentStrings = map;
    }
}
