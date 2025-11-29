package com.amazonaws.services.p025s3.model;

import com.slzhibo.library.p115ui.view.widget.matisse.internal.loader.AlbumLoader;

/* renamed from: com.amazonaws.services.s3.model.GroupGrantee */
/* loaded from: classes7.dex */
public enum GroupGrantee implements Grantee {
    AllUsers("http://acs.amazonaws.com/groups/global/AllUsers"),
    AuthenticatedUsers("http://acs.amazonaws.com/groups/global/AuthenticatedUsers"),
    LogDelivery("http://acs.amazonaws.com/groups/s3/LogDelivery");
    
    private String groupUri;

    @Override // com.amazonaws.services.p025s3.model.Grantee
    public String getTypeIdentifier() {
        return AlbumLoader.COLUMN_URI;
    }

    GroupGrantee(String str) {
        this.groupUri = str;
    }

    @Override // com.amazonaws.services.p025s3.model.Grantee
    public String getIdentifier() {
        return this.groupUri;
    }

    @Override // com.amazonaws.services.p025s3.model.Grantee
    public void setIdentifier(String str) {
        throw new UnsupportedOperationException("Group grantees have preset identifiers that cannot be modified.");
    }

    @Override // java.lang.Enum
    public String toString() {
        return "GroupGrantee [" + this.groupUri + "]";
    }

    public static GroupGrantee parseGroupGrantee(String str) {
        GroupGrantee[] values;
        for (GroupGrantee groupGrantee : values()) {
            if (groupGrantee.groupUri.equals(str)) {
                return groupGrantee;
            }
        }
        return null;
    }
}
