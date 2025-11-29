package com.google.android.datatransport.runtime;

import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.EventInternal;
import java.util.Map;

/* loaded from: classes.dex */
public final class AutoValue_EventInternal extends EventInternal {

    /* renamed from: a */
    public final String f13442a;

    /* renamed from: b */
    public final Integer f13443b;

    /* renamed from: c */
    public final EncodedPayload f13444c;

    /* renamed from: d */
    public final long f13445d;

    /* renamed from: e */
    public final long f13446e;

    /* renamed from: f */
    public final Map<String, String> f13447f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Builder extends EventInternal.Builder {

        /* renamed from: a */
        public String f13448a;

        /* renamed from: b */
        public Integer f13449b;

        /* renamed from: c */
        public EncodedPayload f13450c;

        /* renamed from: d */
        public Long f13451d;

        /* renamed from: e */
        public Long f13452e;

        /* renamed from: f */
        public Map<String, String> f13453f;

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* renamed from: a */
        public EventInternal.Builder mo31071a(String str) {
            if (str != null) {
                this.f13448a = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* renamed from: b */
        public EventInternal.Builder mo31065b(long j) {
            this.f13452e = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* renamed from: b */
        public Map<String, String> mo31066b() {
            Map<String, String> map = this.f13453f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* renamed from: a */
        public EventInternal.Builder mo31072a(Integer num) {
            this.f13449b = num;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* renamed from: a */
        public EventInternal.Builder mo31073a(EncodedPayload encodedPayload) {
            if (encodedPayload != null) {
                this.f13450c = encodedPayload;
                return this;
            }
            throw new NullPointerException("Null encodedPayload");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* renamed from: a */
        public EventInternal.Builder mo31074a(long j) {
            this.f13451d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* renamed from: a */
        public EventInternal.Builder mo31067a(Map<String, String> map) {
            if (map != null) {
                this.f13453f = map;
                return this;
            }
            throw new NullPointerException("Null autoMetadata");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* renamed from: a */
        public EventInternal mo31075a() {
            String str = "";
            if (this.f13448a == null) {
                str = str + " transportName";
            }
            if (this.f13450c == null) {
                str = str + " encodedPayload";
            }
            if (this.f13451d == null) {
                str = str + " eventMillis";
            }
            if (this.f13452e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f13453f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new AutoValue_EventInternal(this.f13448a, this.f13449b, this.f13450c, this.f13451d.longValue(), this.f13452e.longValue(), this.f13453f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* renamed from: b */
    public Map<String, String> mo31085b() {
        return this.f13447f;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    @Nullable
    /* renamed from: c */
    public Integer mo31083c() {
        return this.f13443b;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* renamed from: d */
    public EncodedPayload mo31081d() {
        return this.f13444c;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* renamed from: e */
    public long mo31080e() {
        return this.f13445d;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EventInternal)) {
            return false;
        }
        EventInternal eventInternal = (EventInternal) obj;
        return this.f13442a.equals(eventInternal.mo31078g()) && ((num = this.f13443b) != null ? num.equals(eventInternal.mo31083c()) : eventInternal.mo31083c() == null) && this.f13444c.equals(eventInternal.mo31081d()) && this.f13445d == eventInternal.mo31080e() && this.f13446e == eventInternal.mo31077h() && this.f13447f.equals(eventInternal.mo31085b());
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* renamed from: g */
    public String mo31078g() {
        return this.f13442a;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* renamed from: h */
    public long mo31077h() {
        return this.f13446e;
    }

    public int hashCode() {
        int hashCode = (this.f13442a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f13443b;
        int hashCode2 = num == null ? 0 : num.hashCode();
        long j = this.f13445d;
        long j2 = this.f13446e;
        return ((((((((hashCode ^ hashCode2) * 1000003) ^ this.f13444c.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f13447f.hashCode();
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f13442a + ", code=" + this.f13443b + ", encodedPayload=" + this.f13444c + ", eventMillis=" + this.f13445d + ", uptimeMillis=" + this.f13446e + ", autoMetadata=" + this.f13447f + "}";
    }

    public AutoValue_EventInternal(String str, @Nullable Integer num, EncodedPayload encodedPayload, long j, long j2, Map<String, String> map) {
        this.f13442a = str;
        this.f13443b = num;
        this.f13444c = encodedPayload;
        this.f13445d = j;
        this.f13446e = j2;
        this.f13447f = map;
    }
}
