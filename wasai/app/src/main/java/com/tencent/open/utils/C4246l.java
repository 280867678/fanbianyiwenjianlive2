package com.tencent.open.utils;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.utils.l */
/* loaded from: classes.dex */
public final class C4246l implements Cloneable {

    /* renamed from: a */
    private long f19026a;

    public C4246l(long j) {
        this.f19026a = j;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof C4246l) && this.f19026a == ((C4246l) obj).m5433b();
    }

    /* renamed from: a */
    public byte[] m5434a() {
        long j = this.f19026a;
        return new byte[]{(byte) (255 & j), (byte) ((65280 & j) >> 8), (byte) ((16711680 & j) >> 16), (byte) ((j & 4278190080L) >> 24)};
    }

    /* renamed from: b */
    public long m5433b() {
        return this.f19026a;
    }

    public int hashCode() {
        return (int) this.f19026a;
    }
}
