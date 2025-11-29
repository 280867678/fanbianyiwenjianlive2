package tencent.p338k4;

import java.util.Objects;
import tencent.p338k4.BackendResponse;
import tencent.p583s1.outline;

/* renamed from: tencent.k4.b */
/* loaded from: classes.dex */
public final class AutoValue_BackendResponse extends BackendResponse {

    /* renamed from: a */
    public final BackendResponse.EnumC2827a f12384a;

    /* renamed from: b */
    public final long f12385b;

    public AutoValue_BackendResponse(BackendResponse.EnumC2827a aVar, long j) {
        Objects.requireNonNull(aVar, "Null status");
        this.f12384a = aVar;
        this.f12385b = j;
    }

    @Override // tencent.p338k4.BackendResponse
    /* renamed from: b */
    public long mo7502b() {
        return this.f12385b;
    }

    @Override // tencent.p338k4.BackendResponse
    /* renamed from: c */
    public BackendResponse.EnumC2827a mo7501c() {
        return this.f12384a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendResponse)) {
            return false;
        }
        BackendResponse gVar = (BackendResponse) obj;
        return this.f12384a.equals(gVar.mo7501c()) && this.f12385b == gVar.mo7502b();
    }

    public int hashCode() {
        long j = this.f12385b;
        return ((this.f12384a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BackendResponse{status=");
        T.append(this.f12384a);
        T.append(", nextRequestWaitMillis=");
        T.append(this.f12385b);
        T.append("}");
        return T.toString();
    }
}
