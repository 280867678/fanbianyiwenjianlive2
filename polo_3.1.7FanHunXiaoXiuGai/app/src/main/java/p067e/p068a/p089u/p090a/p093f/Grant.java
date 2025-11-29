package p067e.p068a.p089u.p090a.p093f;

import com.amazonaws.services.p010s3.model.Permission;

/* renamed from: e.a.u.a.f.a */
/* loaded from: classes.dex */
public class Grant {

    /* renamed from: a */
    public Grantee f12050a;

    /* renamed from: b */
    public Permission f12051b;

    public Grant(Grantee bVar, Permission permission) {
        this.f12050a = null;
        this.f12051b = null;
        this.f12050a = bVar;
        this.f12051b = permission;
    }

    /* renamed from: a */
    public Grantee m10573a() {
        return this.f12050a;
    }

    /* renamed from: b */
    public Permission m10572b() {
        return this.f12051b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Grant.class != obj.getClass()) {
            return false;
        }
        Grant aVar = (Grant) obj;
        Grantee bVar = this.f12050a;
        if (bVar == null) {
            if (aVar.f12050a != null) {
                return false;
            }
        } else if (!bVar.equals(aVar.f12050a)) {
            return false;
        }
        return this.f12051b == aVar.f12051b;
    }

    public int hashCode() {
        Grantee bVar = this.f12050a;
        int i = 0;
        int hashCode = ((bVar == null ? 0 : bVar.hashCode()) + 31) * 31;
        Permission permission = this.f12051b;
        if (permission != null) {
            i = permission.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "Grant [grantee=" + this.f12050a + ", permission=" + this.f12051b + "]";
    }
}
