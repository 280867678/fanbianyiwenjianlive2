package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ResetPasswordResponse.kt */
/* renamed from: com.qq.ssw.v2.api.model.ResetPasswordResponse */
/* loaded from: classes.dex */
public final class ResetPasswordResponse {
    private final String oldPwd;

    public ResetPasswordResponse(String str) {
        C5964j.m2153e(str, "oldPwd");
        this.oldPwd = str;
    }

    public static /* synthetic */ ResetPasswordResponse copy$default(ResetPasswordResponse resetPasswordResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resetPasswordResponse.oldPwd;
        }
        return resetPasswordResponse.copy(str);
    }

    public final String component1() {
        return this.oldPwd;
    }

    public final ResetPasswordResponse copy(String str) {
        C5964j.m2153e(str, "oldPwd");
        return new ResetPasswordResponse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ResetPasswordResponse) && C5964j.m2157a(this.oldPwd, ((ResetPasswordResponse) obj).oldPwd);
    }

    public final String getOldPwd() {
        return this.oldPwd;
    }

    public int hashCode() {
        return this.oldPwd.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("ResetPasswordResponse(oldPwd="), this.oldPwd, ')');
    }
}
