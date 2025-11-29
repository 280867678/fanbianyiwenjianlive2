package com.gen.p172mh.webapp_extensions.rxpermission;

import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17768b;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p468c.AbstractC17784r;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.rxpermission.Permission */
/* loaded from: classes4.dex */
public class Permission {
    public final boolean granted;
    public final String name;
    public final boolean shouldShowRequestPermissionRationale;

    public Permission(String str, boolean z) {
        this(str, z, false);
    }

    public Permission(String str, boolean z, boolean z2) {
        this.name = str;
        this.granted = z;
        this.shouldShowRequestPermissionRationale = z2;
    }

    public Permission(List<Permission> list) {
        this.name = combineName(list);
        this.granted = combineGranted(list).booleanValue();
        this.shouldShowRequestPermissionRationale = combineShouldShowRequestPermissionRationale(list).booleanValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Permission permission = (Permission) obj;
        if (this.granted == permission.granted && this.shouldShowRequestPermissionRationale == permission.shouldShowRequestPermissionRationale) {
            return this.name.equals(permission.name);
        }
        return false;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + (this.granted ? 1 : 0)) * 31) + (this.shouldShowRequestPermissionRationale ? 1 : 0);
    }

    public String toString() {
        return "Permission{name='" + this.name + "', granted=" + this.granted + ", shouldShowRequestPermissionRationale=" + this.shouldShowRequestPermissionRationale + '}';
    }

    private String combineName(List<Permission> list) {
        return ((StringBuilder) AbstractC18590z.m15187e((Iterable) list).m15073u(new AbstractC17774h<Permission, String>() { // from class: com.gen.mh.webapp_extensions.rxpermission.Permission.2
            public String apply(Permission permission) throws Exception {
                return permission.name;
            }
        }).m15368a((AbstractC18590z) new StringBuilder(), (AbstractC17768b<? super AbstractC18590z, ? super T>) new AbstractC17768b<StringBuilder, String>() { // from class: com.gen.mh.webapp_extensions.rxpermission.Permission.1
            public void accept(StringBuilder sb, String str) throws Exception {
                if (sb.length() == 0) {
                    sb.append(str);
                    return;
                }
                sb.append(", ");
                sb.append(str);
            }
        }).m17206d()).toString();
    }

    private Boolean combineGranted(List<Permission> list) {
        return AbstractC18590z.m15187e((Iterable) list).m15382a((AbstractC17784r) new AbstractC17784r<Permission>() { // from class: com.gen.mh.webapp_extensions.rxpermission.Permission.3
            public boolean test(Permission permission) throws Exception {
                return permission.granted;
            }
        }).m17206d();
    }

    private Boolean combineShouldShowRequestPermissionRationale(List<Permission> list) {
        return AbstractC18590z.m15187e((Iterable) list).m15287b((AbstractC17784r) new AbstractC17784r<Permission>() { // from class: com.gen.mh.webapp_extensions.rxpermission.Permission.4
            public boolean test(Permission permission) throws Exception {
                return permission.shouldShowRequestPermissionRationale;
            }
        }).m17206d();
    }
}
