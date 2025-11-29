package com.amazonaws.services.p025s3.model;

import java.io.Serializable;

/* renamed from: com.amazonaws.services.s3.model.CanonicalGrantee */
/* loaded from: classes7.dex */
public class CanonicalGrantee implements Grantee, Serializable {

    /* renamed from: id */
    private String f860id = null;
    private String displayName = null;

    @Override // com.amazonaws.services.p025s3.model.Grantee
    public String getTypeIdentifier() {
        return "id";
    }

    public CanonicalGrantee(String str) {
        setIdentifier(str);
    }

    @Override // com.amazonaws.services.p025s3.model.Grantee
    public void setIdentifier(String str) {
        this.f860id = str;
    }

    @Override // com.amazonaws.services.p025s3.model.Grantee
    public String getIdentifier() {
        return this.f860id;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public boolean equals(Object obj) {
        if (obj instanceof CanonicalGrantee) {
            return this.f860id.equals(((CanonicalGrantee) obj).f860id);
        }
        return false;
    }

    public int hashCode() {
        return this.f860id.hashCode();
    }
}
