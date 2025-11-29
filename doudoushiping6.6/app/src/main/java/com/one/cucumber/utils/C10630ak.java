package com.one.cucumber.utils;

/* renamed from: com.one.cucumber.utils.ak */
/* loaded from: classes4.dex */
public class C10630ak {

    /* renamed from: a */
    public static final long f36121a = -1;

    /* renamed from: b */
    private long f36122b;

    /* renamed from: c */
    private final long f36123c;

    public C10630ak(long j) {
        this.f36122b = -1L;
        this.f36123c = j;
    }

    public C10630ak() {
        this(500L);
    }

    /* renamed from: a */
    public void m36601a() {
        this.f36122b = -1L;
    }

    /* renamed from: b */
    public long m36600b() {
        if (this.f36122b == -1) {
            return -1L;
        }
        return System.currentTimeMillis() - this.f36122b;
    }

    /* renamed from: c */
    public boolean m36599c() {
        long b = m36600b();
        if (b != -1 && b < this.f36123c) {
            return false;
        }
        this.f36122b = System.currentTimeMillis();
        return true;
    }
}
