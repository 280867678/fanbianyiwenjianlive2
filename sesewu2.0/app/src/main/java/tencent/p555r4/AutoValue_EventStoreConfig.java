package tencent.p555r4;

import tencent.p583s1.outline;

/* renamed from: tencent.r4.x */
/* loaded from: classes.dex */
public final class AutoValue_EventStoreConfig extends EventStoreConfig {

    /* renamed from: b */
    public final long f18550b;

    /* renamed from: c */
    public final int f18551c;

    /* renamed from: d */
    public final int f18552d;

    /* renamed from: e */
    public final long f18553e;

    /* renamed from: f */
    public final int f18554f;

    public AutoValue_EventStoreConfig(long j, int i, int i2, long j2, int i3, C4758a aVar) {
        this.f18550b = j;
        this.f18551c = i;
        this.f18552d = i2;
        this.f18553e = j2;
        this.f18554f = i3;
    }

    @Override // tencent.p555r4.EventStoreConfig
    /* renamed from: a */
    public int mo4420a() {
        return this.f18552d;
    }

    @Override // tencent.p555r4.EventStoreConfig
    /* renamed from: b */
    public long mo4419b() {
        return this.f18553e;
    }

    @Override // tencent.p555r4.EventStoreConfig
    /* renamed from: c */
    public int mo4418c() {
        return this.f18551c;
    }

    @Override // tencent.p555r4.EventStoreConfig
    /* renamed from: d */
    public int mo4417d() {
        return this.f18554f;
    }

    @Override // tencent.p555r4.EventStoreConfig
    /* renamed from: e */
    public long mo4416e() {
        return this.f18550b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EventStoreConfig)) {
            return false;
        }
        EventStoreConfig b0Var = (EventStoreConfig) obj;
        return this.f18550b == b0Var.mo4416e() && this.f18551c == b0Var.mo4418c() && this.f18552d == b0Var.mo4420a() && this.f18553e == b0Var.mo4419b() && this.f18554f == b0Var.mo4417d();
    }

    public int hashCode() {
        long j = this.f18550b;
        long j2 = this.f18553e;
        return ((((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f18551c) * 1000003) ^ this.f18552d) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f18554f;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("EventStoreConfig{maxStorageSizeInBytes=");
        T.append(this.f18550b);
        T.append(", loadBatchSize=");
        T.append(this.f18551c);
        T.append(", criticalSectionEnterTimeoutMs=");
        T.append(this.f18552d);
        T.append(", eventCleanUpAge=");
        T.append(this.f18553e);
        T.append(", maxBlobByteSizePerRow=");
        return outline.m3656J(T, this.f18554f, "}");
    }
}
