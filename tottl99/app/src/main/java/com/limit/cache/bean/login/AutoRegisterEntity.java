package com.limit.cache.bean.login;

import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class AutoRegisterEntity {
    private String account;
    private String password;

    public AutoRegisterEntity(String str, String str2) {
        C7234l.m30617e(str, "account");
        C7234l.m30617e(str2, "password");
        this.account = str;
        this.password = str2;
    }

    public static /* synthetic */ AutoRegisterEntity copy$default(AutoRegisterEntity autoRegisterEntity, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = autoRegisterEntity.account;
        }
        if ((i & 2) != 0) {
            str2 = autoRegisterEntity.password;
        }
        return autoRegisterEntity.copy(str, str2);
    }

    public final String component1() {
        return this.account;
    }

    public final String component2() {
        return this.password;
    }

    public final AutoRegisterEntity copy(String str, String str2) {
        C7234l.m30617e(str, "account");
        C7234l.m30617e(str2, "password");
        return new AutoRegisterEntity(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutoRegisterEntity)) {
            return false;
        }
        AutoRegisterEntity autoRegisterEntity = (AutoRegisterEntity) obj;
        return C7234l.m30613a(this.account, autoRegisterEntity.account) && C7234l.m30613a(this.password, autoRegisterEntity.password);
    }

    public final String getAccount() {
        return this.account;
    }

    public final String getPassword() {
        return this.password;
    }

    public int hashCode() {
        return (this.account.hashCode() * 31) + this.password.hashCode();
    }

    public final void setAccount(String str) {
        C7234l.m30617e(str, "<set-?>");
        this.account = str;
    }

    public final void setPassword(String str) {
        C7234l.m30617e(str, "<set-?>");
        this.password = str;
    }

    public String toString() {
        return "AutoRegisterEntity(account=" + this.account + ", password=" + this.password + ')';
    }
}
