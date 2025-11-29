package com.amazonaws.services.p092s3.model;

import java.io.Serializable;

/* renamed from: com.amazonaws.services.s3.model.CanonicalGrantee */
/* loaded from: classes2.dex */
public class CanonicalGrantee implements Grantee, Serializable {

    /* renamed from: id */
    private String f8605id = null;
    private String displayName = null;

    @Override // com.amazonaws.services.p092s3.model.Grantee
    public String getTypeIdentifier() {
        return "id";
    }

    public CanonicalGrantee(String str) {
        setIdentifier(str);
    }

    @Override // com.amazonaws.services.p092s3.model.Grantee
    public void setIdentifier(String str) {
        this.f8605id = str;
    }

    @Override // com.amazonaws.services.p092s3.model.Grantee
    public String getIdentifier() {
        return this.f8605id;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public boolean equals(Object obj) {
        if (obj instanceof CanonicalGrantee) {
            return this.f8605id.equals(((CanonicalGrantee) obj).f8605id);
        }
        return false;
    }

    public int hashCode() {
        return this.f8605id.hashCode();
    }
}
