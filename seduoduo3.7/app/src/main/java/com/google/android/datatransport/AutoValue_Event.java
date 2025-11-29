package com.google.android.datatransport;

import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class AutoValue_Event<T> extends Event<T> {

    /* renamed from: a */
    public final Integer f13298a;

    /* renamed from: b */
    public final T f13299b;

    /* renamed from: c */
    public final Priority f13300c;

    public AutoValue_Event(@Nullable Integer num, T t, Priority priority) {
        this.f13298a = num;
        if (t != null) {
            this.f13299b = t;
            if (priority != null) {
                this.f13300c = priority;
                return;
            }
            throw new NullPointerException("Null priority");
        }
        throw new NullPointerException("Null payload");
    }

    @Override // com.google.android.datatransport.Event
    @Nullable
    /* renamed from: a */
    public Integer mo31181a() {
        return this.f13298a;
    }

    @Override // com.google.android.datatransport.Event
    /* renamed from: b */
    public T mo31179b() {
        return this.f13299b;
    }

    @Override // com.google.android.datatransport.Event
    /* renamed from: c */
    public Priority mo31178c() {
        return this.f13300c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Event)) {
            return false;
        }
        Event event = (Event) obj;
        Integer num = this.f13298a;
        if (num != null ? num.equals(event.mo31181a()) : event.mo31181a() == null) {
            if (this.f13299b.equals(event.mo31179b()) && this.f13300c.equals(event.mo31178c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f13298a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f13299b.hashCode()) * 1000003) ^ this.f13300c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.f13298a + ", payload=" + this.f13299b + ", priority=" + this.f13300c + "}";
    }
}
