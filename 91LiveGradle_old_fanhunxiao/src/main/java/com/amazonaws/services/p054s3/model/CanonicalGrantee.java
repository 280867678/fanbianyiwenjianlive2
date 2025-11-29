package com.amazonaws.services.p054s3.model;

import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import java.io.Serializable;

/* renamed from: com.amazonaws.services.s3.model.CanonicalGrantee */
public class CanonicalGrantee implements Grantee, Serializable {
    private String displayName = null;

    /* renamed from: id */
    private String f1198id = null;

    @Override // com.amazonaws.services.p054s3.model.Grantee
    public String getTypeIdentifier() {
        return DatabaseFieldConfigLoader.FIELD_NAME_ID;
    }

    public CanonicalGrantee(String str) {
        setIdentifier(str);
    }

    @Override // com.amazonaws.services.p054s3.model.Grantee
    public void setIdentifier(String str) {
        this.f1198id = str;
    }

    @Override // com.amazonaws.services.p054s3.model.Grantee
    public String getIdentifier() {
        return this.f1198id;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public boolean equals(Object obj) {
        if (obj instanceof CanonicalGrantee) {
            return this.f1198id.equals(((CanonicalGrantee) obj).f1198id);
        }
        return false;
    }

    public int hashCode() {
        return this.f1198id.hashCode();
    }
}
