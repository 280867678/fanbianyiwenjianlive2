package com.liulishuo.okdownload.p380a.p381a;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.liulishuo.okdownload.a.a.a */
/* loaded from: classes.dex */
public class BlockInfo {

    /* renamed from: a */
    private final long f16696a;

    /* renamed from: b */
    private final long f16697b;

    /* renamed from: c */
    private final AtomicLong f16698c;

    public BlockInfo(long j, long j2) {
        this(j, j2, 0L);
    }

    public BlockInfo(long j, long j2, long j3) {
        if (j < 0 || ((j2 < 0 && j2 != -1) || j3 < 0)) {
            throw new IllegalArgumentException();
        }
        this.f16696a = j;
        this.f16697b = j2;
        this.f16698c = new AtomicLong(j3);
    }

    /* renamed from: a */
    public long m7324a() {
        return this.f16698c.get();
    }

    /* renamed from: b */
    public long m7322b() {
        return this.f16696a + this.f16698c.get();
    }

    /* renamed from: c */
    public long m7321c() {
        return this.f16697b;
    }

    /* renamed from: d */
    public long m7320d() {
        return (this.f16696a + this.f16697b) - 1;
    }

    /* renamed from: a */
    public void m7323a(long j) {
        this.f16698c.addAndGet(j);
    }

    /* renamed from: e */
    public void m7319e() {
        this.f16698c.set(0L);
    }

    /* renamed from: f */
    public BlockInfo m7318f() {
        return new BlockInfo(this.f16696a, this.f16697b, this.f16698c.get());
    }

    public String toString() {
        return "[" + this.f16696a + ", " + m7320d() + ")-current:" + this.f16698c;
    }
}
