package tencent.p529q9;

import java.util.Objects;
import tencent.p529q9.StaticSessionData;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.w */
/* loaded from: classes.dex */
public final class AutoValue_StaticSessionData extends StaticSessionData {

    /* renamed from: a */
    public final StaticSessionData.AbstractC4535a f18040a;

    /* renamed from: b */
    public final StaticSessionData.AbstractC4537c f18041b;

    /* renamed from: c */
    public final StaticSessionData.AbstractC4536b f18042c;

    public AutoValue_StaticSessionData(StaticSessionData.AbstractC4535a aVar, StaticSessionData.AbstractC4537c cVar, StaticSessionData.AbstractC4536b bVar) {
        Objects.requireNonNull(aVar, "Null appData");
        this.f18040a = aVar;
        Objects.requireNonNull(cVar, "Null osData");
        this.f18041b = cVar;
        Objects.requireNonNull(bVar, "Null deviceData");
        this.f18042c = bVar;
    }

    @Override // tencent.p529q9.StaticSessionData
    /* renamed from: a */
    public StaticSessionData.AbstractC4535a mo4593a() {
        return this.f18040a;
    }

    @Override // tencent.p529q9.StaticSessionData
    /* renamed from: b */
    public StaticSessionData.AbstractC4536b mo4592b() {
        return this.f18042c;
    }

    @Override // tencent.p529q9.StaticSessionData
    /* renamed from: c */
    public StaticSessionData.AbstractC4537c mo4591c() {
        return this.f18041b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticSessionData)) {
            return false;
        }
        StaticSessionData c0Var = (StaticSessionData) obj;
        return this.f18040a.equals(c0Var.mo4593a()) && this.f18041b.equals(c0Var.mo4591c()) && this.f18042c.equals(c0Var.mo4592b());
    }

    public int hashCode() {
        return ((((this.f18040a.hashCode() ^ 1000003) * 1000003) ^ this.f18041b.hashCode()) * 1000003) ^ this.f18042c.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("StaticSessionData{appData=");
        T.append(this.f18040a);
        T.append(", osData=");
        T.append(this.f18041b);
        T.append(", deviceData=");
        T.append(this.f18042c);
        T.append("}");
        return T.toString();
    }
}
