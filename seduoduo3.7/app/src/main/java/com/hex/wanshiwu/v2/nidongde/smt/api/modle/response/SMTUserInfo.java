package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTUserInfo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTUserInfo */
/* loaded from: classes2.dex */
public final class SMTUserInfo {
    @NotNull
    public final String token;
    public final int uid;

    public SMTUserInfo(int i, @NotNull String token) {
        Intrinsics.m3923c(token, "token");
        this.uid = i;
        this.token = token;
    }

    public static /* synthetic */ SMTUserInfo copy$default(SMTUserInfo sMTUserInfo, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sMTUserInfo.uid;
        }
        if ((i2 & 2) != 0) {
            str = sMTUserInfo.token;
        }
        return sMTUserInfo.copy(i, str);
    }

    public final int component1() {
        return this.uid;
    }

    @NotNull
    public final String component2() {
        return this.token;
    }

    @NotNull
    public final SMTUserInfo copy(int i, @NotNull String token) {
        Intrinsics.m3923c(token, "token");
        return new SMTUserInfo(i, token);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTUserInfo)) {
            return false;
        }
        SMTUserInfo sMTUserInfo = (SMTUserInfo) obj;
        return this.uid == sMTUserInfo.uid && Intrinsics.m3933a((Object) this.token, (Object) sMTUserInfo.token);
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public final int getUid() {
        return this.uid;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.uid).hashCode();
        return (hashCode * 31) + this.token.hashCode();
    }

    @NotNull
    public String toString() {
        return "SMTUserInfo(uid=" + this.uid + ", token=" + this.token + ')';
    }
}
