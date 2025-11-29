package tencent.p529q9;

import java.util.Objects;
import tencent.p529q9.StaticSessionData;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.y */
/* loaded from: classes.dex */
public final class AutoValue_StaticSessionData_DeviceData extends StaticSessionData.AbstractC4536b {

    /* renamed from: a */
    public final int f18049a;

    /* renamed from: b */
    public final String f18050b;

    /* renamed from: c */
    public final int f18051c;

    /* renamed from: d */
    public final long f18052d;

    /* renamed from: e */
    public final long f18053e;

    /* renamed from: f */
    public final boolean f18054f;

    /* renamed from: g */
    public final int f18055g;

    /* renamed from: h */
    public final String f18056h;

    /* renamed from: i */
    public final String f18057i;

    public AutoValue_StaticSessionData_DeviceData(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.f18049a = i;
        Objects.requireNonNull(str, "Null model");
        this.f18050b = str;
        this.f18051c = i2;
        this.f18052d = j;
        this.f18053e = j2;
        this.f18054f = z;
        this.f18055g = i3;
        Objects.requireNonNull(str2, "Null manufacturer");
        this.f18056h = str2;
        Objects.requireNonNull(str3, "Null modelClass");
        this.f18057i = str3;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4536b
    /* renamed from: a */
    public int mo4584a() {
        return this.f18049a;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4536b
    /* renamed from: b */
    public int mo4583b() {
        return this.f18051c;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4536b
    /* renamed from: c */
    public long mo4582c() {
        return this.f18053e;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4536b
    /* renamed from: d */
    public boolean mo4581d() {
        return this.f18054f;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4536b
    /* renamed from: e */
    public String mo4580e() {
        return this.f18056h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticSessionData.AbstractC4536b)) {
            return false;
        }
        StaticSessionData.AbstractC4536b bVar = (StaticSessionData.AbstractC4536b) obj;
        return this.f18049a == bVar.mo4584a() && this.f18050b.equals(bVar.mo4579f()) && this.f18051c == bVar.mo4583b() && this.f18052d == bVar.mo4576i() && this.f18053e == bVar.mo4582c() && this.f18054f == bVar.mo4581d() && this.f18055g == bVar.mo4577h() && this.f18056h.equals(bVar.mo4580e()) && this.f18057i.equals(bVar.mo4578g());
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4536b
    /* renamed from: f */
    public String mo4579f() {
        return this.f18050b;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4536b
    /* renamed from: g */
    public String mo4578g() {
        return this.f18057i;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4536b
    /* renamed from: h */
    public int mo4577h() {
        return this.f18055g;
    }

    public int hashCode() {
        long j = this.f18052d;
        long j2 = this.f18053e;
        return ((((((((((((((((this.f18049a ^ 1000003) * 1000003) ^ this.f18050b.hashCode()) * 1000003) ^ this.f18051c) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f18054f ? 1231 : 1237)) * 1000003) ^ this.f18055g) * 1000003) ^ this.f18056h.hashCode()) * 1000003) ^ this.f18057i.hashCode();
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4536b
    /* renamed from: i */
    public long mo4576i() {
        return this.f18052d;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DeviceData{arch=");
        T.append(this.f18049a);
        T.append(", model=");
        T.append(this.f18050b);
        T.append(", availableProcessors=");
        T.append(this.f18051c);
        T.append(", totalRam=");
        T.append(this.f18052d);
        T.append(", diskSpace=");
        T.append(this.f18053e);
        T.append(", isEmulator=");
        T.append(this.f18054f);
        T.append(", state=");
        T.append(this.f18055g);
        T.append(", manufacturer=");
        T.append(this.f18056h);
        T.append(", modelClass=");
        return outline.m3653M(T, this.f18057i, "}");
    }
}
