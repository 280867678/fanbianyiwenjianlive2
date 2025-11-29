package com.huawei.hms.common;

import com.huawei.hms.support.api.p337a.Status;

/* renamed from: com.huawei.hms.common.a */
/* loaded from: classes.dex */
public class ApiException extends Exception {

    /* renamed from: a */
    protected final Status f15464a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ApiException(com.huawei.hms.support.api.p337a.Status r3) {
        /*
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r3.m8043a()
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            java.lang.String r1 = r3.m8040c()
            if (r1 == 0) goto L_0x001c
            java.lang.String r1 = r3.m8040c()
            goto L_0x001e
        L_0x001c:
            java.lang.String r1 = ""
        L_0x001e:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            r2.f15464a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.common.ApiException.<init>(com.huawei.hms.support.api.a.h):void");
    }

    /* renamed from: a */
    public int m9195a() {
        return this.f15464a.m8043a();
    }
}
