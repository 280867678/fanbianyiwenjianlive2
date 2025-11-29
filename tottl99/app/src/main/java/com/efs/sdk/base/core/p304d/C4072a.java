package com.efs.sdk.base.core.p304d;

import com.efs.sdk.base.Constants;

/* renamed from: com.efs.sdk.base.core.d.a */
/* loaded from: classes.dex */
public final class C4072a {

    /* renamed from: a */
    public String f15238a;

    /* renamed from: b */
    public byte f15239b;

    /* renamed from: c */
    public int f15240c = 0;

    /* renamed from: d */
    public String f15241d = Constants.CP_NONE;

    /* renamed from: e */
    public int f15242e = 1;

    /* renamed from: f */
    long f15243f = 0;

    /* renamed from: g */
    int f15244g = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4072a(String str, byte b) {
        this.f15239b = (byte) 2;
        this.f15238a = str;
        if (b <= 0 || 3 < b) {
            throw new IllegalArgumentException("log protocol flag invalid : ".concat(String.valueOf((int) b)));
        }
        this.f15239b = b;
    }
}
