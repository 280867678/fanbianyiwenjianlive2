package com.flurry.android;

import java.util.Map;

/* loaded from: classes.dex */
public abstract class Consent {
    public Map<String, String> consentStrings;
    public boolean isGdprScope;

    public boolean equals(Object obj) {
        Map<String, String> map;
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Consent consent = (Consent) obj;
            if (this.isGdprScope == consent.isGdprScope() && ((map = this.consentStrings) == null ? consent.getConsentStrings() == null : map.equals(consent.getConsentStrings()))) {
                return true;
            }
        }
        return false;
    }

    public Map<String, String> getConsentStrings() {
        return this.consentStrings;
    }

    public int hashCode() {
        int i2 = (this.isGdprScope ? 1 : 0) * 31;
        Map<String, String> map = this.consentStrings;
        return i2 + (map != null ? map.hashCode() : 0);
    }

    public boolean isGdprScope() {
        return this.isGdprScope;
    }
}
