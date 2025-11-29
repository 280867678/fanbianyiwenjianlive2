package tencent.p307j4;

import java.util.Arrays;
import java.util.Objects;
import tencent.p214g4.EnumC2096b;
import tencent.p307j4.TransportContext;
import tencent.p583s1.outline;

/* renamed from: tencent.j4.i */
/* loaded from: classes.dex */
public final class AutoValue_TransportContext extends TransportContext {

    /* renamed from: a */
    public final String f11454a;

    /* renamed from: b */
    public final byte[] f11455b;

    /* renamed from: c */
    public final EnumC2096b f11456c;

    /* compiled from: AutoValue_TransportContext.java */
    /* renamed from: tencent.j4.i$b */
    /* loaded from: classes.dex */
    public static final class C2583b extends TransportContext.AbstractC2588a {

        /* renamed from: a */
        public String f11457a;

        /* renamed from: b */
        public byte[] f11458b;

        /* renamed from: c */
        public EnumC2096b f11459c;

        @Override // tencent.p307j4.TransportContext.AbstractC2588a
        /* renamed from: a */
        public TransportContext mo7836a() {
            String str = this.f11457a == null ? " backendName" : "";
            if (this.f11459c == null) {
                str = outline.m3662D(str, " priority");
            }
            if (str.isEmpty()) {
                return new AutoValue_TransportContext(this.f11457a, this.f11458b, this.f11459c, null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }

        @Override // tencent.p307j4.TransportContext.AbstractC2588a
        /* renamed from: b */
        public TransportContext.AbstractC2588a mo7835b(String str) {
            Objects.requireNonNull(str, "Null backendName");
            this.f11457a = str;
            return this;
        }

        @Override // tencent.p307j4.TransportContext.AbstractC2588a
        /* renamed from: c */
        public TransportContext.AbstractC2588a mo7834c(EnumC2096b bVar) {
            Objects.requireNonNull(bVar, "Null priority");
            this.f11459c = bVar;
            return this;
        }
    }

    public AutoValue_TransportContext(String str, byte[] bArr, EnumC2096b bVar, C2582a aVar) {
        this.f11454a = str;
        this.f11455b = bArr;
        this.f11456c = bVar;
    }

    @Override // tencent.p307j4.TransportContext
    /* renamed from: b */
    public String mo7839b() {
        return this.f11454a;
    }

    @Override // tencent.p307j4.TransportContext
    /* renamed from: c */
    public byte[] mo7838c() {
        return this.f11455b;
    }

    @Override // tencent.p307j4.TransportContext
    /* renamed from: d */
    public EnumC2096b mo7837d() {
        return this.f11456c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TransportContext)) {
            return false;
        }
        TransportContext pVar = (TransportContext) obj;
        if (this.f11454a.equals(pVar.mo7839b())) {
            if (Arrays.equals(this.f11455b, pVar instanceof AutoValue_TransportContext ? ((AutoValue_TransportContext) pVar).f11455b : pVar.mo7838c()) && this.f11456c.equals(pVar.mo7837d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f11454a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f11455b)) * 1000003) ^ this.f11456c.hashCode();
    }
}
