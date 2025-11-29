package com.amazonaws.services.s3.model;

import e.a.u.a.d.v;
import e.a.u.a.f.a;
import e.a.u.a.f.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class AccessControlList implements Serializable, v {
    public static final long serialVersionUID = 8095040648034788376L;
    public List<a> grantList;
    public Set<a> grantSet;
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
        Set<a> set = this.grantSet;
        if (set == null) {
            if (accessControlList.grantSet != null) {
                return false;
            }
        } else if (!set.equals(accessControlList.grantSet)) {
            return false;
        }
        List<a> list = this.grantList;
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
    public Set<a> getGrants() {
        checkState();
        if (this.grantSet == null) {
            List<a> list = this.grantList;
            if (list == null) {
                this.grantSet = new HashSet();
            } else {
                this.grantSet = new HashSet(list);
                this.grantList = null;
            }
        }
        return this.grantSet;
    }

    public List<a> getGrantsAsList() {
        checkState();
        if (this.grantList == null) {
            Set<a> set = this.grantSet;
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

    public void grantAllPermissions(a... aVarArr) {
        for (a aVar : aVarArr) {
            grantPermission(aVar.a(), aVar.b());
        }
    }

    public void grantPermission(b bVar, Permission permission) {
        getGrantsAsList().add(new a(bVar, permission));
    }

    public int hashCode() {
        Owner owner = this.owner;
        int i2 = 0;
        int hashCode = ((owner == null ? 0 : owner.hashCode()) + 31) * 31;
        Set<a> set = this.grantSet;
        int hashCode2 = (hashCode + (set == null ? 0 : set.hashCode())) * 31;
        List<a> list = this.grantList;
        if (list != null) {
            i2 = list.hashCode();
        }
        return hashCode2 + i2;
    }

    public boolean isRequesterCharged() {
        return this.isRequesterCharged;
    }

    public void revokeAllPermissions(b bVar) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : getGrantsAsList()) {
            if (aVar.a().equals(bVar)) {
                arrayList.add(aVar);
            }
        }
        this.grantList.removeAll(arrayList);
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    @Override // e.a.u.a.d.v
    public void setRequesterCharged(boolean z) {
        this.isRequesterCharged = z;
    }

    public String toString() {
        return "AccessControlList [owner=" + this.owner + ", grants=" + getGrantsAsList() + "]";
    }
}
