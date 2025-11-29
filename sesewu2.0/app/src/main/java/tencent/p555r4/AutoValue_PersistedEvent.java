package tencent.p555r4;

import java.util.Objects;
import tencent.p307j4.EventInternal;
import tencent.p307j4.TransportContext;
import tencent.p583s1.outline;

/* renamed from: tencent.r4.y */
/* loaded from: classes.dex */
public final class AutoValue_PersistedEvent extends PersistedEvent {

    /* renamed from: a */
    public final long f18555a;

    /* renamed from: b */
    public final TransportContext f18556b;

    /* renamed from: c */
    public final EventInternal f18557c;

    public AutoValue_PersistedEvent(long j, TransportContext pVar, EventInternal lVar) {
        this.f18555a = j;
        Objects.requireNonNull(pVar, "Null transportContext");
        this.f18556b = pVar;
        Objects.requireNonNull(lVar, "Null event");
        this.f18557c = lVar;
    }

    @Override // tencent.p555r4.PersistedEvent
    /* renamed from: a */
    public EventInternal mo4415a() {
        return this.f18557c;
    }

    @Override // tencent.p555r4.PersistedEvent
    /* renamed from: b */
    public long mo4414b() {
        return this.f18555a;
    }

    @Override // tencent.p555r4.PersistedEvent
    /* renamed from: c */
    public TransportContext mo4413c() {
        return this.f18556b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PersistedEvent)) {
            return false;
        }
        PersistedEvent g0Var = (PersistedEvent) obj;
        return this.f18555a == g0Var.mo4414b() && this.f18556b.equals(g0Var.mo4413c()) && this.f18557c.equals(g0Var.mo4415a());
    }

    public int hashCode() {
        long j = this.f18555a;
        return ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f18556b.hashCode()) * 1000003) ^ this.f18557c.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("PersistedEvent{id=");
        T.append(this.f18555a);
        T.append(", transportContext=");
        T.append(this.f18556b);
        T.append(", event=");
        T.append(this.f18557c);
        T.append("}");
        return T.toString();
    }
}
