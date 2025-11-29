package com.vivo.push.p423f;

import android.text.TextUtils;

/* renamed from: com.vivo.push.f.e */
/* loaded from: classes2.dex */
public final class PushPackageInfo {

    /* renamed from: a */
    private String f19187a;

    /* renamed from: d */
    private String f19190d;

    /* renamed from: b */
    private long f19188b = -1;

    /* renamed from: c */
    private int f19189c = -1;

    /* renamed from: e */
    private boolean f19191e = false;

    /* renamed from: f */
    private boolean f19192f = false;

    public PushPackageInfo(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f19187a = str;
            return;
        }
        throw new IllegalAccessError("PushPackageInfo need a non-null pkgName.");
    }

    /* renamed from: a */
    public final String m5235a() {
        return this.f19187a;
    }

    /* renamed from: b */
    public final long m5230b() {
        return this.f19188b;
    }

    /* renamed from: a */
    public final void m5233a(long j) {
        this.f19188b = j;
    }

    /* renamed from: c */
    public final boolean m5228c() {
        return this.f19191e;
    }

    /* renamed from: a */
    public final void m5231a(boolean z) {
        this.f19191e = z;
    }

    /* renamed from: d */
    public final boolean m5227d() {
        return this.f19192f;
    }

    /* renamed from: b */
    public final void m5229b(boolean z) {
        this.f19192f = z;
    }

    /* renamed from: a */
    public final void m5234a(int i) {
        this.f19189c = i;
    }

    /* renamed from: a */
    public final void m5232a(String str) {
        this.f19190d = str;
    }

    public final String toString() {
        return "PushPackageInfo{mPackageName=" + this.f19187a + ", mPushVersion=" + this.f19188b + ", mPackageVersion=" + this.f19189c + ", mInBlackList=" + this.f19191e + ", mPushEnable=" + this.f19192f + "}";
    }
}
