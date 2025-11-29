package com.amazonaws.services.p010s3.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import p067e.p068a.p089u.p090a.p091d.S3RequesterChargedResult;
import p067e.p068a.p089u.p090a.p093f.Grant;
import p067e.p068a.p089u.p090a.p093f.Grantee;

/* renamed from: com.amazonaws.services.s3.model.AccessControlList */
/* loaded from: classes.dex */
public class AccessControlList implements Serializable, S3RequesterChargedResult {
    public static final long serialVersionUID = 8095040648034788376L;
    public List<Grant> grantList;
    public Set<Grant> grantSet;
    public boolean isRequesterCharged;
    public Owner owner = null;

    private void checkState() {
        if (this.grantSet != null && this.grantList != null) {
            throw new IllegalStateException("Both grant set and grant list cannot be null");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AccessControlList.class != obj.getClass()) {
            return false;
        }
        AccessControlList accessControlList = (AccessControlList) obj;
        Owner owner = this.owner;
        if (owner == null) {
            if (accessControlList.owner != null) {
                return false;
            }
        } else if (!owner.equals(accessControlList.owner)) {
            return false;
        }
        Set<Grant> set = this.grantSet;
        if (set == null) {
            if (accessControlList.grantSet != null) {
                return false;
            }
        } else if (!set.equals(accessControlList.grantSet)) {
            return false;
        }
        List<Grant> list = this.grantList;
        if (list == null) {
            if (accessControlList.grantList != null) {
                return false;
            }
        } else if (!list.equals(accessControlList.grantList)) {
            return false;
        }
        return true;
    }

    @Deprecated
    public Set<Grant> getGrants() {
        checkState();
        if (this.grantSet == null) {
            List<Grant> list = this.grantList;
            if (list == null) {
                this.grantSet = new HashSet();
            } else {
                this.grantSet = new HashSet(list);
                this.grantList = null;
            }
        }
        return this.grantSet;
    }

    public List<Grant> getGrantsAsList() {
        checkState();
        if (this.grantList == null) {
            Set<Grant> set = this.grantSet;
            if (set == null) {
                this.grantList = new LinkedList();
            } else {
                this.grantList = new LinkedList(set);
                this.grantSet = null;
            }
        }
        return this.grantList;
    }

    public Owner getOwner() {
        return this.owner;
    }

    public void grantAllPermissions(Grant... aVarArr) {
        for (Grant aVar : aVarArr) {
            grantPermission(aVar.m10573a(), aVar.m10572b());
        }
    }

    public void grantPermission(Grantee bVar, Permission permission) {
        getGrantsAsList().add(new Grant(bVar, permission));
    }

    public int hashCode() {
        Owner owner = this.owner;
        int i = 0;
        int hashCode = ((owner == null ? 0 : owner.hashCode()) + 31) * 31;
        Set<Grant> set = this.grantSet;
        int hashCode2 = (hashCode + (set == null ? 0 : set.hashCode())) * 31;
        List<Grant> list = this.grantList;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode2 + i;
    }

    public boolean isRequesterCharged() {
        return this.isRequesterCharged;
    }

    public void revokeAllPermissions(Grantee bVar) {
        ArrayList arrayList = new ArrayList();
        for (Grant aVar : getGrantsAsList()) {
            if (aVar.m10573a().equals(bVar)) {
                arrayList.add(aVar);
            }
        }
        this.grantList.removeAll(arrayList);
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    @Override // p067e.p068a.p089u.p090a.p091d.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
        this.isRequesterCharged = z;
    }

    public String toString() {
        return "AccessControlList [owner=" + this.owner + ", grants=" + getGrantsAsList() + "]";
    }
}
