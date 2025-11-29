package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;

/* loaded from: classes.dex */
public final class AutoValue_PersistedEvent extends PersistedEvent {

    /* renamed from: a */
    public final long f13631a;

    /* renamed from: b */
    public final TransportContext f13632b;

    /* renamed from: c */
    public final EventInternal f13633c;

    public AutoValue_PersistedEvent(long j, TransportContext transportContext, EventInternal eventInternal) {
        this.f13631a = j;
        if (transportContext != null) {
            this.f13632b = transportContext;
            if (eventInternal != null) {
                this.f13633c = eventInternal;
                return;
            }
            throw new NullPointerException("Null event");
        }
        throw new NullPointerException("Null transportContext");
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    /* renamed from: a */
    public EventInternal mo30910a() {
        return this.f13633c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    /* renamed from: b */
    public long mo30908b() {
        return this.f13631a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    /* renamed from: c */
    public TransportContext mo30907c() {
        return this.f13632b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PersistedEvent)) {
            return false;
        }
        PersistedEvent persistedEvent = (PersistedEvent) obj;
        return this.f13631a == persistedEvent.mo30908b() && this.f13632b.equals(persistedEvent.mo30907c()) && this.f13633c.equals(persistedEvent.mo30910a());
    }

    public int hashCode() {
        long j = this.f13631a;
        return this.f13633c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f13632b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f13631a + ", transportContext=" + this.f13632b + ", event=" + this.f13633c + "}";
    }
}
