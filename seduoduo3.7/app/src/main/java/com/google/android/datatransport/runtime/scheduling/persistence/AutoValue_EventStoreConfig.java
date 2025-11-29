package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig;

/* loaded from: classes.dex */
public final class AutoValue_EventStoreConfig extends EventStoreConfig {

    /* renamed from: b */
    public final long f13621b;

    /* renamed from: c */
    public final int f13622c;

    /* renamed from: d */
    public final int f13623d;

    /* renamed from: e */
    public final long f13624e;

    /* renamed from: f */
    public final int f13625f;

    /* loaded from: classes.dex */
    static final class Builder extends EventStoreConfig.Builder {

        /* renamed from: a */
        public Long f13626a;

        /* renamed from: b */
        public Integer f13627b;

        /* renamed from: c */
        public Integer f13628c;

        /* renamed from: d */
        public Long f13629d;

        /* renamed from: e */
        public Integer f13630e;

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        /* renamed from: a */
        public EventStoreConfig.Builder mo30924a(int i) {
            this.f13628c = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        /* renamed from: b */
        public EventStoreConfig.Builder mo30921b(long j) {
            this.f13626a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        /* renamed from: c */
        public EventStoreConfig.Builder mo30920c(int i) {
            this.f13630e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        /* renamed from: a */
        public EventStoreConfig.Builder mo30923a(long j) {
            this.f13629d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        /* renamed from: b */
        public EventStoreConfig.Builder mo30922b(int i) {
            this.f13627b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        /* renamed from: a */
        public EventStoreConfig mo30925a() {
            String str = "";
            if (this.f13626a == null) {
                str = str + " maxStorageSizeInBytes";
            }
            if (this.f13627b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f13628c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f13629d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f13630e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new AutoValue_EventStoreConfig(this.f13626a.longValue(), this.f13627b.intValue(), this.f13628c.intValue(), this.f13629d.longValue(), this.f13630e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    /* renamed from: b */
    public int mo30930b() {
        return this.f13623d;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    /* renamed from: c */
    public long mo30929c() {
        return this.f13624e;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    /* renamed from: d */
    public int mo30928d() {
        return this.f13622c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    /* renamed from: e */
    public int mo30927e() {
        return this.f13625f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EventStoreConfig)) {
            return false;
        }
        EventStoreConfig eventStoreConfig = (EventStoreConfig) obj;
        return this.f13621b == eventStoreConfig.mo30926f() && this.f13622c == eventStoreConfig.mo30928d() && this.f13623d == eventStoreConfig.mo30930b() && this.f13624e == eventStoreConfig.mo30929c() && this.f13625f == eventStoreConfig.mo30927e();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    /* renamed from: f */
    public long mo30926f() {
        return this.f13621b;
    }

    public int hashCode() {
        long j = this.f13621b;
        long j2 = this.f13624e;
        return this.f13625f ^ ((((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f13622c) * 1000003) ^ this.f13623d) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f13621b + ", loadBatchSize=" + this.f13622c + ", criticalSectionEnterTimeoutMs=" + this.f13623d + ", eventCleanUpAge=" + this.f13624e + ", maxBlobByteSizePerRow=" + this.f13625f + "}";
    }

    public AutoValue_EventStoreConfig(long j, int i, int i2, long j2, int i3) {
        this.f13621b = j;
        this.f13622c = i;
        this.f13623d = i2;
        this.f13624e = j2;
        this.f13625f = i3;
    }
}
