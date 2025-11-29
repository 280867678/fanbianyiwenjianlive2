package tencent.p524q4;

import com.google.auto.value.AutoValue;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import tencent.p214g4.EnumC2096b;
import tencent.p524q4.AutoValue_SchedulerConfig_ConfigValue;
import tencent.p617t4.Clock;

@AutoValue
/* renamed from: tencent.q4.s */
/* loaded from: classes.dex */
public abstract class SchedulerConfig {

    /* compiled from: SchedulerConfig.java */
    @AutoValue
    /* renamed from: tencent.q4.s$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4473a {

        /* compiled from: SchedulerConfig.java */
        @AutoValue.Builder
        /* renamed from: tencent.q4.s$a$a */
        /* loaded from: classes.dex */
        public static abstract class AbstractC4474a {
            /* renamed from: a */
            public abstract AbstractC4473a mo4726a();

            /* renamed from: b */
            public abstract AbstractC4474a mo4725b(long j);

            /* renamed from: c */
            public abstract AbstractC4474a mo4724c(long j);
        }

        /* renamed from: a */
        public static AbstractC4474a m4730a() {
            AutoValue_SchedulerConfig_ConfigValue.C4472b bVar = new AutoValue_SchedulerConfig_ConfigValue.C4472b();
            Set<EnumC4475b> emptySet = Collections.emptySet();
            Objects.requireNonNull(emptySet, "Null flags");
            bVar.f17700c = emptySet;
            return bVar;
        }

        /* renamed from: b */
        public abstract long mo4729b();

        /* renamed from: c */
        public abstract Set<EnumC4475b> mo4728c();

        /* renamed from: d */
        public abstract long mo4727d();
    }

    /* compiled from: SchedulerConfig.java */
    /* renamed from: tencent.q4.s$b */
    /* loaded from: classes.dex */
    public enum EnumC4475b {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    /* renamed from: a */
    public abstract Clock mo4733a();

    /* renamed from: b */
    public long m4732b(EnumC2096b bVar, long j, int i) {
        int i2;
        long a = j - mo4733a().mo3412a();
        AbstractC4473a aVar = mo4731c().get(bVar);
        long b = aVar.mo4729b();
        return Math.min(Math.max((long) (Math.pow(3.0d, i - 1) * b * Math.max(1.0d, Math.log(10000.0d) / Math.log((b > 1 ? b : 2L) * i2))), a), aVar.mo4727d());
    }

    /* renamed from: c */
    public abstract Map<EnumC2096b, AbstractC4473a> mo4731c();
}
