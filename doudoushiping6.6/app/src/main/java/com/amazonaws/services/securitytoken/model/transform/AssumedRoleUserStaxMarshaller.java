package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.Request;
import com.amazonaws.services.securitytoken.model.AssumedRoleUser;
import com.amazonaws.util.StringUtils;

/* loaded from: classes2.dex */
class AssumedRoleUserStaxMarshaller {

    /* renamed from: a */
    private static AssumedRoleUserStaxMarshaller f9045a;

    AssumedRoleUserStaxMarshaller() {
    }

    /* renamed from: a */
    public void m62125a(AssumedRoleUser assumedRoleUser, Request<?> request, String str) {
        if (assumedRoleUser.getAssumedRoleId() != null) {
            request.mo66324b(str + "AssumedRoleId", StringUtils.m61900a(assumedRoleUser.getAssumedRoleId()));
        }
        if (assumedRoleUser.getArn() != null) {
            request.mo66324b(str + "Arn", StringUtils.m61900a(assumedRoleUser.getArn()));
        }
    }

    /* renamed from: a */
    public static AssumedRoleUserStaxMarshaller m62126a() {
        if (f9045a == null) {
            f9045a = new AssumedRoleUserStaxMarshaller();
        }
        return f9045a;
    }
}
