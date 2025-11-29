package com.bytedance.sdk.openadsdk.h;

/* compiled from: IncrementalTimeout.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final long f3210a;

    /* renamed from: b  reason: collision with root package name */
    private final long f3211b;

    /* renamed from: c  reason: collision with root package name */
    private final long f3212c;

    public long a(int i2) {
        if (i2 <= 0) {
            return this.f3210a;
        }
        return Math.min(this.f3210a + (this.f3211b * i2), this.f3212c);
    }
}
