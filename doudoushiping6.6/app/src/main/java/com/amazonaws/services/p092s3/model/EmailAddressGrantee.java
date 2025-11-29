package com.amazonaws.services.p092s3.model;

/* renamed from: com.amazonaws.services.s3.model.EmailAddressGrantee */
/* loaded from: classes2.dex */
public class EmailAddressGrantee implements Grantee {

    /* renamed from: a */
    private String f8622a = null;

    @Override // com.amazonaws.services.p092s3.model.Grantee
    public String getTypeIdentifier() {
        return "emailAddress";
    }

    public EmailAddressGrantee(String str) {
        setIdentifier(str);
    }

    @Override // com.amazonaws.services.p092s3.model.Grantee
    public void setIdentifier(String str) {
        this.f8622a = str;
    }

    @Override // com.amazonaws.services.p092s3.model.Grantee
    public String getIdentifier() {
        return this.f8622a;
    }

    public int hashCode() {
        String str = this.f8622a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EmailAddressGrantee emailAddressGrantee = (EmailAddressGrantee) obj;
        String str = this.f8622a;
        if (str == null) {
            if (emailAddressGrantee.f8622a != null) {
                return false;
            }
        } else if (!str.equals(emailAddressGrantee.f8622a)) {
            return false;
        }
        return true;
    }

    public String toString() {
        return this.f8622a;
    }
}
