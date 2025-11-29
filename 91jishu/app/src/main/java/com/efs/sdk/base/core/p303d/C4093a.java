package com.efs.sdk.base.core.p303d;

import com.efs.sdk.base.Constants;

/* renamed from: com.efs.sdk.base.core.d.a */
/* loaded from: classes.dex */
public final class C4093a {

    /* renamed from: a */
    public String f15249a;

    /* renamed from: b */
    public byte f15250b;

    /* renamed from: c */
    public int f15251c = 0;

    /* renamed from: d */
    public String f15252d = Constants.CP_NONE;

    /* renamed from: e */
    public int f15253e = 1;

    /* renamed from: f */
    long f15254f = 0;

    /* renamed from: g */
    int f15255g = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4093a(String str, byte b) {
        this.f15250b = (byte) 2;
        this.f15249a = str;
        if (b <= 0 || 3 < b) {
            throw new IllegalArgumentException("log protocol flag invalid : ".concat(String.valueOf((int) b)));
        }
        this.f15250b = b;
    }
}
