package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AutoValue_SchedulerConfig_ConfigValue;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class SchedulerConfig {

    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: a */
        public Clock f13576a;

        /* renamed from: b */
        public Map<Priority, ConfigValue> f13577b = new HashMap();

        /* renamed from: a */
        public Builder m30960a(Clock clock) {
            this.f13576a = clock;
            return this;
        }

        /* renamed from: a */
        public Builder m30961a(Priority priority, ConfigValue configValue) {
            this.f13577b.put(priority, configValue);
            return this;
        }

        /* renamed from: a */
        public SchedulerConfig m30962a() {
            if (this.f13576a == null) {
                throw new NullPointerException("missing required property: clock");
            } else if (this.f13577b.keySet().size() >= Priority.values().length) {
                Map<Priority, ConfigValue> map = this.f13577b;
                this.f13577b = new HashMap();
                return SchedulerConfig.m30966a(this.f13576a, map);
            } else {
                throw new IllegalStateException("Not all priorities have been configured");
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class ConfigValue {

        /* loaded from: classes.dex */
        public static abstract class Builder {
            /* renamed from: a */
            public abstract Builder mo30954a(long j);

            /* renamed from: a */
            public abstract Builder mo30953a(Set<Flag> set);

            /* renamed from: a */
            public abstract ConfigValue mo30955a();

            /* renamed from: b */
            public abstract Builder mo30952b(long j);
        }

        /* renamed from: a */
        public static Builder m30959a() {
            return new AutoValue_SchedulerConfig_ConfigValue.Builder().mo30953a(Collections.emptySet());
        }

        /* renamed from: b */
        public abstract long mo30958b();

        /* renamed from: c */
        public abstract Set<Flag> mo30957c();

        /* renamed from: d */
        public abstract long mo30956d();
    }

    /* loaded from: classes.dex */
    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    /* renamed from: a */
    public static SchedulerConfig m30967a(Clock clock) {
        return m30972a().m30961a(Priority.DEFAULT, ConfigValue.m30959a().mo30954a(30000L).mo30952b(86400000L).mo30955a()).m30961a(Priority.HIGHEST, ConfigValue.m30959a().mo30954a(1000L).mo30952b(86400000L).mo30955a()).m30961a(Priority.VERY_LOW, ConfigValue.m30959a().mo30954a(86400000L).mo30952b(86400000L).mo30953a(m30965a(Flag.NETWORK_UNMETERED, Flag.DEVICE_IDLE)).mo30955a()).m30960a(clock).m30962a();
    }

    /* renamed from: b */
    public abstract Clock mo30964b();

    /* renamed from: c */
    public abstract Map<Priority, ConfigValue> mo30963c();

    /* renamed from: a */
    public static Builder m30972a() {
        return new Builder();
    }

    /* renamed from: a */
    public static SchedulerConfig m30966a(Clock clock, Map<Priority, ConfigValue> map) {
        return new AutoValue_SchedulerConfig(clock, map);
    }

    /* renamed from: a */
    public long m30968a(Priority priority, long j, int i) {
        long a = j - mo30964b().mo30823a();
        ConfigValue configValue = mo30963c().get(priority);
        return Math.min(Math.max(m30971a(i, configValue.mo30958b()), a), configValue.mo30956d());
    }

    /* renamed from: a */
    public final long m30971a(int i, long j) {
        int i2;
        return (long) (Math.pow(3.0d, i - 1) * j * Math.max(1.0d, Math.log(10000.0d) / Math.log((j > 1 ? j : 2L) * i2)));
    }

    /* renamed from: a */
    public JobInfo.Builder m30970a(JobInfo.Builder builder, Priority priority, long j, int i) {
        builder.setMinimumLatency(m30968a(priority, j, i));
        m30969a(builder, mo30963c().get(priority).mo30957c());
        return builder;
    }

    /* renamed from: a */
    public final void m30969a(JobInfo.Builder builder, Set<Flag> set) {
        if (set.contains(Flag.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(Flag.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(Flag.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    /* renamed from: a */
    public static <T> Set<T> m30965a(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }
}
