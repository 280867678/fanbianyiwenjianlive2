package tencent.p524q4;

import java.util.Set;
import tencent.p524q4.SchedulerConfig;
import tencent.p583s1.outline;

/* renamed from: tencent.q4.q */
/* loaded from: classes.dex */
public final class AutoValue_SchedulerConfig_ConfigValue extends SchedulerConfig.AbstractC4473a {

    /* renamed from: a */
    public final long f17695a;

    /* renamed from: b */
    public final long f17696b;

    /* renamed from: c */
    public final Set<SchedulerConfig.EnumC4475b> f17697c;

    /* compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    /* renamed from: tencent.q4.q$b */
    /* loaded from: classes.dex */
    public static final class C4472b extends SchedulerConfig.AbstractC4473a.AbstractC4474a {

        /* renamed from: a */
        public Long f17698a;

        /* renamed from: b */
        public Long f17699b;

        /* renamed from: c */
        public Set<SchedulerConfig.EnumC4475b> f17700c;

        @Override // tencent.p524q4.SchedulerConfig.AbstractC4473a.AbstractC4474a
        /* renamed from: a */
        public SchedulerConfig.AbstractC4473a mo4726a() {
            String str = this.f17698a == null ? " delta" : "";
            if (this.f17699b == null) {
                str = outline.m3662D(str, " maxAllowedDelay");
            }
            if (this.f17700c == null) {
                str = outline.m3662D(str, " flags");
            }
            if (str.isEmpty()) {
                return new AutoValue_SchedulerConfig_ConfigValue(this.f17698a.longValue(), this.f17699b.longValue(), this.f17700c, null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }

        @Override // tencent.p524q4.SchedulerConfig.AbstractC4473a.AbstractC4474a
        /* renamed from: b */
        public SchedulerConfig.AbstractC4473a.AbstractC4474a mo4725b(long j) {
            this.f17698a = Long.valueOf(j);
            return this;
        }

        @Override // tencent.p524q4.SchedulerConfig.AbstractC4473a.AbstractC4474a
        /* renamed from: c */
        public SchedulerConfig.AbstractC4473a.AbstractC4474a mo4724c(long j) {
            this.f17699b = Long.valueOf(j);
            return this;
        }
    }

    public AutoValue_SchedulerConfig_ConfigValue(long j, long j2, Set set, C4471a aVar) {
        this.f17695a = j;
        this.f17696b = j2;
        this.f17697c = set;
    }

    @Override // tencent.p524q4.SchedulerConfig.AbstractC4473a
    /* renamed from: b */
    public long mo4729b() {
        return this.f17695a;
    }

    @Override // tencent.p524q4.SchedulerConfig.AbstractC4473a
    /* renamed from: c */
    public Set<SchedulerConfig.EnumC4475b> mo4728c() {
        return this.f17697c;
    }

    @Override // tencent.p524q4.SchedulerConfig.AbstractC4473a
    /* renamed from: d */
    public long mo4727d() {
        return this.f17696b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig.AbstractC4473a)) {
            return false;
        }
        SchedulerConfig.AbstractC4473a aVar = (SchedulerConfig.AbstractC4473a) obj;
        return this.f17695a == aVar.mo4729b() && this.f17696b == aVar.mo4727d() && this.f17697c.equals(aVar.mo4728c());
    }

    public int hashCode() {
        long j = this.f17695a;
        long j2 = this.f17696b;
        return ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f17697c.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ConfigValue{delta=");
        T.append(this.f17695a);
        T.append(", maxAllowedDelay=");
        T.append(this.f17696b);
        T.append(", flags=");
        T.append(this.f17697c);
        T.append("}");
        return T.toString();
    }
}
