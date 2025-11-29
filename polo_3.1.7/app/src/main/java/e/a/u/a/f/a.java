package e.a.u.a.f;

import com.amazonaws.services.s3.model.Permission;

/* compiled from: Grant.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public b f7808a;

    /* renamed from: b  reason: collision with root package name */
    public Permission f7809b;

    public a(b bVar, Permission permission) {
        this.f7808a = null;
        this.f7809b = null;
        this.f7808a = bVar;
        this.f7809b = permission;
    }

    public b a() {
        return this.f7808a;
    }

    public Permission b() {
        return this.f7809b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        b bVar = this.f7808a;
        if (bVar == null) {
            if (aVar.f7808a != null) {
                return false;
            }
        } else if (!bVar.equals(aVar.f7808a)) {
            return false;
        }
        return this.f7809b == aVar.f7809b;
    }

    public int hashCode() {
        b bVar = this.f7808a;
        int i2 = 0;
        int hashCode = ((bVar == null ? 0 : bVar.hashCode()) + 31) * 31;
        Permission permission = this.f7809b;
        if (permission != null) {
            i2 = permission.hashCode();
        }
        return hashCode + i2;
    }

    public String toString() {
        return "Grant [grantee=" + this.f7808a + ", permission=" + this.f7809b + "]";
    }
}
