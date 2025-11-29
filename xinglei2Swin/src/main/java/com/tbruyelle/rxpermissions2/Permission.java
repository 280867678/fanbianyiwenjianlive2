package com.tbruyelle.rxpermissions2;

import io.reactivex.Observable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.List;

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
        if (obj != null) {
            if (Permission.class == obj.getClass()) {
                Permission permission = (Permission) obj;
                if (this.granted == permission.granted && this.shouldShowRequestPermissionRationale == permission.shouldShowRequestPermissionRationale) {
                    return this.name.equals(permission.name);
                }
                return false;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.granted) * 31) + this.shouldShowRequestPermissionRationale;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Permission{name='");
        stringBuilder.append(this.name);
        stringBuilder.append('\'');
        stringBuilder.append(", granted=");
        stringBuilder.append(this.granted);
        stringBuilder.append(", shouldShowRequestPermissionRationale=");
        stringBuilder.append(this.shouldShowRequestPermissionRationale);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    private String combineName(List<Permission> list) {
        return ((StringBuilder) Observable.fromIterable(list).map(new Function<Permission, String>() {
            public String apply(Permission permission) throws Exception {
                return permission.name;
            }
        }).collectInto(new StringBuilder(), new BiConsumer<StringBuilder, String>() {
            public void accept(StringBuilder stringBuilder, String str) throws Exception {
                if (stringBuilder.length() == 0) {
                    stringBuilder.append(str);
                    return;
                }
                stringBuilder.append(", ");
                stringBuilder.append(str);
            }
        }).blockingGet()).toString();
    }

    private Boolean combineGranted(List<Permission> list) {
        return (Boolean) Observable.fromIterable(list).all(new Predicate<Permission>() {
            public boolean test(Permission permission) throws Exception {
                return permission.granted;
            }
        }).blockingGet();
    }

    private Boolean combineShouldShowRequestPermissionRationale(List<Permission> list) {
        return (Boolean) Observable.fromIterable(list).any(new Predicate<Permission>() {
            public boolean test(Permission permission) throws Exception {
                return permission.shouldShowRequestPermissionRationale;
            }
        }).blockingGet();
    }
}
