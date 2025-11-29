package tencent.p307j4;

import java.util.Map;
import java.util.Objects;
import tencent.p307j4.EventInternal;
import tencent.p583s1.outline;

/* renamed from: tencent.j4.h */
/* loaded from: classes.dex */
public final class AutoValue_EventInternal extends EventInternal {

    /* renamed from: a */
    public final String f11442a;

    /* renamed from: b */
    public final Integer f11443b;

    /* renamed from: c */
    public final EncodedPayload f11444c;

    /* renamed from: d */
    public final long f11445d;

    /* renamed from: e */
    public final long f11446e;

    /* renamed from: f */
    public final Map<String, String> f11447f;

    /* compiled from: AutoValue_EventInternal.java */
    /* renamed from: tencent.j4.h$b */
    /* loaded from: classes.dex */
    public static final class C2581b extends EventInternal.AbstractC2585a {

        /* renamed from: a */
        public String f11448a;

        /* renamed from: b */
        public Integer f11449b;

        /* renamed from: c */
        public EncodedPayload f11450c;

        /* renamed from: d */
        public Long f11451d;

        /* renamed from: e */
        public Long f11452e;

        /* renamed from: f */
        public Map<String, String> f11453f;

        @Override // tencent.p307j4.EventInternal.AbstractC2585a
        /* renamed from: b */
        public EventInternal mo7847b() {
            String str = this.f11448a == null ? " transportName" : "";
            if (this.f11450c == null) {
                str = outline.m3662D(str, " encodedPayload");
            }
            if (this.f11451d == null) {
                str = outline.m3662D(str, " eventMillis");
            }
            if (this.f11452e == null) {
                str = outline.m3662D(str, " uptimeMillis");
            }
            if (this.f11453f == null) {
                str = outline.m3662D(str, " autoMetadata");
            }
            if (str.isEmpty()) {
                return new AutoValue_EventInternal(this.f11448a, this.f11449b, this.f11450c, this.f11451d.longValue(), this.f11452e.longValue(), this.f11453f, null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }

        @Override // tencent.p307j4.EventInternal.AbstractC2585a
        /* renamed from: c */
        public Map<String, String> mo7846c() {
            Map<String, String> map = this.f11453f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // tencent.p307j4.EventInternal.AbstractC2585a
        /* renamed from: d */
        public EventInternal.AbstractC2585a mo7845d(EncodedPayload kVar) {
            Objects.requireNonNull(kVar, "Null encodedPayload");
            this.f11450c = kVar;
            return this;
        }

        @Override // tencent.p307j4.EventInternal.AbstractC2585a
        /* renamed from: e */
        public EventInternal.AbstractC2585a mo7844e(long j) {
            this.f11451d = Long.valueOf(j);
            return this;
        }

        @Override // tencent.p307j4.EventInternal.AbstractC2585a
        /* renamed from: f */
        public EventInternal.AbstractC2585a mo7843f(String str) {
            Objects.requireNonNull(str, "Null transportName");
            this.f11448a = str;
            return this;
        }

        @Override // tencent.p307j4.EventInternal.AbstractC2585a
        /* renamed from: g */
        public EventInternal.AbstractC2585a mo7842g(long j) {
            this.f11452e = Long.valueOf(j);
            return this;
        }
    }

    public AutoValue_EventInternal(String str, Integer num, EncodedPayload kVar, long j, long j2, Map map, C2580a aVar) {
        this.f11442a = str;
        this.f11443b = num;
        this.f11444c = kVar;
        this.f11445d = j;
        this.f11446e = j2;
        this.f11447f = map;
    }

    @Override // tencent.p307j4.EventInternal
    /* renamed from: c */
    public Map<String, String> mo7856c() {
        return this.f11447f;
    }

    @Override // tencent.p307j4.EventInternal
    /* renamed from: d */
    public Integer mo7855d() {
        return this.f11443b;
    }

    @Override // tencent.p307j4.EventInternal
    /* renamed from: e */
    public EncodedPayload mo7854e() {
        return this.f11444c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EventInternal)) {
            return false;
        }
        EventInternal lVar = (EventInternal) obj;
        return this.f11442a.equals(lVar.mo7851h()) && ((num = this.f11443b) != null ? num.equals(lVar.mo7855d()) : lVar.mo7855d() == null) && this.f11444c.equals(lVar.mo7854e()) && this.f11445d == lVar.mo7853f() && this.f11446e == lVar.mo7850i() && this.f11447f.equals(lVar.mo7856c());
    }

    @Override // tencent.p307j4.EventInternal
    /* renamed from: f */
    public long mo7853f() {
        return this.f11445d;
    }

    @Override // tencent.p307j4.EventInternal
    /* renamed from: h */
    public String mo7851h() {
        return this.f11442a;
    }

    public int hashCode() {
        int hashCode = (this.f11442a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f11443b;
        int hashCode2 = num == null ? 0 : num.hashCode();
        long j = this.f11445d;
        long j2 = this.f11446e;
        return ((((((((hashCode ^ hashCode2) * 1000003) ^ this.f11444c.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f11447f.hashCode();
    }

    @Override // tencent.p307j4.EventInternal
    /* renamed from: i */
    public long mo7850i() {
        return this.f11446e;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("EventInternal{transportName=");
        T.append(this.f11442a);
        T.append(", code=");
        T.append(this.f11443b);
        T.append(", encodedPayload=");
        T.append(this.f11444c);
        T.append(", eventMillis=");
        T.append(this.f11445d);
        T.append(", uptimeMillis=");
        T.append(this.f11446e);
        T.append(", autoMetadata=");
        T.append(this.f11447f);
        T.append("}");
        return T.toString();
    }
}
