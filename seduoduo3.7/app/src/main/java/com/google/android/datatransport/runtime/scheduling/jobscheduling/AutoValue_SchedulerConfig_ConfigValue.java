package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.util.Set;

/* loaded from: classes.dex */
public final class AutoValue_SchedulerConfig_ConfigValue extends SchedulerConfig.ConfigValue {

    /* renamed from: a */
    public final long f13565a;

    /* renamed from: b */
    public final long f13566b;

    /* renamed from: c */
    public final Set<SchedulerConfig.Flag> f13567c;

    /* loaded from: classes.dex */
    static final class Builder extends SchedulerConfig.ConfigValue.Builder {

        /* renamed from: a */
        public Long f13568a;

        /* renamed from: b */
        public Long f13569b;

        /* renamed from: c */
        public Set<SchedulerConfig.Flag> f13570c;

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        /* renamed from: a */
        public SchedulerConfig.ConfigValue.Builder mo30954a(long j) {
            this.f13568a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        /* renamed from: b */
        public SchedulerConfig.ConfigValue.Builder mo30952b(long j) {
            this.f13569b = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        /* renamed from: a */
        public SchedulerConfig.ConfigValue.Builder mo30953a(Set<SchedulerConfig.Flag> set) {
            if (set != null) {
                this.f13570c = set;
                return this;
            }
            throw new NullPointerException("Null flags");
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        /* renamed from: a */
        public SchedulerConfig.ConfigValue mo30955a() {
            String str = "";
            if (this.f13568a == null) {
                str = str + " delta";
            }
            if (this.f13569b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f13570c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new AutoValue_SchedulerConfig_ConfigValue(this.f13568a.longValue(), this.f13569b.longValue(), this.f13570c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    /* renamed from: b */
    public long mo30958b() {
        return this.f13565a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    /* renamed from: c */
    public Set<SchedulerConfig.Flag> mo30957c() {
        return this.f13567c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    /* renamed from: d */
    public long mo30956d() {
        return this.f13566b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig.ConfigValue)) {
            return false;
        }
        SchedulerConfig.ConfigValue configValue = (SchedulerConfig.ConfigValue) obj;
        return this.f13565a == configValue.mo30958b() && this.f13566b == configValue.mo30956d() && this.f13567c.equals(configValue.mo30957c());
    }

    public int hashCode() {
        long j = this.f13565a;
        long j2 = this.f13566b;
        return this.f13567c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f13565a + ", maxAllowedDelay=" + this.f13566b + ", flags=" + this.f13567c + "}";
    }

    public AutoValue_SchedulerConfig_ConfigValue(long j, long j2, Set<SchedulerConfig.Flag> set) {
        this.f13565a = j;
        this.f13566b = j2;
        this.f13567c = set;
    }
}
