package com.amazonaws.services.p092s3.model;

/* renamed from: com.amazonaws.services.s3.model.Grant */
/* loaded from: classes2.dex */
public class Grant {

    /* renamed from: a */
    private Grantee f8633a;

    /* renamed from: b */
    private Permission f8634b;

    public Grant(Grantee grantee, Permission permission) {
        this.f8633a = null;
        this.f8634b = null;
        this.f8633a = grantee;
        this.f8634b = permission;
    }

    /* renamed from: a */
    public Grantee m62890a() {
        return this.f8633a;
    }

    /* renamed from: b */
    public Permission m62889b() {
        return this.f8634b;
    }

    public int hashCode() {
        Grantee grantee = this.f8633a;
        int i = 0;
        int hashCode = ((grantee == null ? 0 : grantee.hashCode()) + 31) * 31;
        Permission permission = this.f8634b;
        if (permission != null) {
            i = permission.hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Grant grant = (Grant) obj;
        Grantee grantee = this.f8633a;
        if (grantee == null) {
            if (grant.f8633a != null) {
                return false;
            }
        } else if (!grantee.equals(grant.f8633a)) {
            return false;
        }
        return this.f8634b == grant.f8634b;
    }

    public String toString() {
        return "Grant [grantee=" + this.f8633a + ", permission=" + this.f8634b + "]";
    }
}
