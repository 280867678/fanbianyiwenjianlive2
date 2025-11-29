package tencent.p524q4;

import java.util.Map;
import java.util.Objects;
import tencent.p214g4.EnumC2096b;
import tencent.p524q4.SchedulerConfig;
import tencent.p583s1.outline;
import tencent.p617t4.Clock;

/* renamed from: tencent.q4.p */
/* loaded from: classes.dex */
public final class AutoValue_SchedulerConfig extends SchedulerConfig {

    /* renamed from: a */
    public final Clock f17693a;

    /* renamed from: b */
    public final Map<EnumC2096b, SchedulerConfig.AbstractC4473a> f17694b;

    public AutoValue_SchedulerConfig(Clock aVar, Map<EnumC2096b, SchedulerConfig.AbstractC4473a> map) {
        Objects.requireNonNull(aVar, "Null clock");
        this.f17693a = aVar;
        Objects.requireNonNull(map, "Null values");
        this.f17694b = map;
    }

    @Override // tencent.p524q4.SchedulerConfig
    /* renamed from: a */
    public Clock mo4733a() {
        return this.f17693a;
    }

    @Override // tencent.p524q4.SchedulerConfig
    /* renamed from: c */
    public Map<EnumC2096b, SchedulerConfig.AbstractC4473a> mo4731c() {
        return this.f17694b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig)) {
            return false;
        }
        SchedulerConfig sVar = (SchedulerConfig) obj;
        return this.f17693a.equals(sVar.mo4733a()) && this.f17694b.equals(sVar.mo4731c());
    }

    public int hashCode() {
        return ((this.f17693a.hashCode() ^ 1000003) * 1000003) ^ this.f17694b.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SchedulerConfig{clock=");
        T.append(this.f17693a);
        T.append(", values=");
        T.append(this.f17694b);
        T.append("}");
        return T.toString();
    }
}
