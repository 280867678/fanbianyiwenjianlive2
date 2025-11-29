package com.efs.sdk.base.core.p308d;

import com.efs.sdk.base.Constants;

/* renamed from: com.efs.sdk.base.core.d.a */
/* loaded from: classes.dex */
public final class C4166a {

    /* renamed from: a */
    public String f15422a;

    /* renamed from: b */
    public byte f15423b;

    /* renamed from: c */
    public int f15424c = 0;

    /* renamed from: d */
    public String f15425d = Constants.CP_NONE;

    /* renamed from: e */
    public int f15426e = 1;

    /* renamed from: f */
    long f15427f = 0;

    /* renamed from: g */
    int f15428g = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4166a(String str, byte b) {
        this.f15423b = (byte) 2;
        this.f15422a = str;
        if (b <= 0 || 3 < b) {
            throw new IllegalArgumentException("log protocol flag invalid : ".concat(String.valueOf((int) b)));
        }
        this.f15423b = b;
    }
}
