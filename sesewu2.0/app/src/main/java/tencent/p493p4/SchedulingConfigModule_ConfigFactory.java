package tencent.p493p4;

import com.umeng.commonsdk.proguard.UMSysLocationCache;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import tencent.p214g4.EnumC2096b;
import tencent.p424ms.AbstractC3317a;
import tencent.p524q4.AutoValue_SchedulerConfig;
import tencent.p524q4.AutoValue_SchedulerConfig_ConfigValue;
import tencent.p524q4.SchedulerConfig;
import tencent.p617t4.Clock;

/* renamed from: tencent.p4.f */
/* loaded from: classes.dex */
public final class SchedulingConfigModule_ConfigFactory implements Object<SchedulerConfig> {

    /* renamed from: a */
    public final AbstractC3317a<Clock> f16943a;

    public SchedulingConfigModule_ConfigFactory(AbstractC3317a<Clock> aVar) {
        this.f16943a = aVar;
    }

    public Object get() {
        Clock aVar = this.f16943a.get();
        HashMap hashMap = new HashMap();
        EnumC2096b bVar = EnumC2096b.DEFAULT;
        SchedulerConfig.AbstractC4473a.AbstractC4474a a = SchedulerConfig.AbstractC4473a.m4730a();
        a.mo4725b(UMSysLocationCache.f4302d);
        a.mo4724c(86400000L);
        hashMap.put(bVar, a.mo4726a());
        EnumC2096b bVar2 = EnumC2096b.HIGHEST;
        SchedulerConfig.AbstractC4473a.AbstractC4474a a2 = SchedulerConfig.AbstractC4473a.m4730a();
        a2.mo4725b(1000L);
        a2.mo4724c(86400000L);
        hashMap.put(bVar2, a2.mo4726a());
        EnumC2096b bVar3 = EnumC2096b.VERY_LOW;
        SchedulerConfig.AbstractC4473a.AbstractC4474a a3 = SchedulerConfig.AbstractC4473a.m4730a();
        a3.mo4725b(86400000L);
        a3.mo4724c(86400000L);
        Set<SchedulerConfig.EnumC4475b> unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(SchedulerConfig.EnumC4475b.NETWORK_UNMETERED, SchedulerConfig.EnumC4475b.DEVICE_IDLE)));
        AutoValue_SchedulerConfig_ConfigValue.C4472b bVar4 = (AutoValue_SchedulerConfig_ConfigValue.C4472b) a3;
        Objects.requireNonNull(unmodifiableSet, "Null flags");
        bVar4.f17700c = unmodifiableSet;
        hashMap.put(bVar3, bVar4.mo4726a());
        Objects.requireNonNull(aVar, "missing required property: clock");
        int size = hashMap.keySet().size();
        EnumC2096b.values();
        if (size >= 3) {
            new HashMap();
            return new AutoValue_SchedulerConfig(aVar, hashMap);
        }
        throw new IllegalStateException("Not all priorities have been configured");
    }
}
