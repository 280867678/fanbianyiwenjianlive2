package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.Map;

/* loaded from: classes.dex */
public final class AutoValue_SchedulerConfig extends SchedulerConfig {

    /* renamed from: a */
    public final Clock f13563a;

    /* renamed from: b */
    public final Map<Priority, SchedulerConfig.ConfigValue> f13564b;

    public AutoValue_SchedulerConfig(Clock clock, Map<Priority, SchedulerConfig.ConfigValue> map) {
        if (clock != null) {
            this.f13563a = clock;
            if (map != null) {
                this.f13564b = map;
                return;
            }
            throw new NullPointerException("Null values");
        }
        throw new NullPointerException("Null clock");
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    /* renamed from: b */
    public Clock mo30964b() {
        return this.f13563a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    /* renamed from: c */
    public Map<Priority, SchedulerConfig.ConfigValue> mo30963c() {
        return this.f13564b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig)) {
            return false;
        }
        SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
        return this.f13563a.equals(schedulerConfig.mo30964b()) && this.f13564b.equals(schedulerConfig.mo30963c());
    }

    public int hashCode() {
        return ((this.f13563a.hashCode() ^ 1000003) * 1000003) ^ this.f13564b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f13563a + ", values=" + this.f13564b + "}";
    }
}
