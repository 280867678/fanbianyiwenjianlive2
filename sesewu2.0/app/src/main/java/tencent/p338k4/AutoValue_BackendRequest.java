package tencent.p338k4;

import java.util.Arrays;
import tencent.p307j4.EventInternal;
import tencent.p583s1.outline;

/* renamed from: tencent.k4.a */
/* loaded from: classes.dex */
public final class AutoValue_BackendRequest extends BackendRequest {

    /* renamed from: a */
    public final Iterable<EventInternal> f12382a;

    /* renamed from: b */
    public final byte[] f12383b;

    public AutoValue_BackendRequest(Iterable iterable, byte[] bArr, C2826a aVar) {
        this.f12382a = iterable;
        this.f12383b = bArr;
    }

    @Override // tencent.p338k4.BackendRequest
    /* renamed from: a */
    public Iterable<EventInternal> mo7505a() {
        return this.f12382a;
    }

    @Override // tencent.p338k4.BackendRequest
    /* renamed from: b */
    public byte[] mo7504b() {
        return this.f12383b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendRequest)) {
            return false;
        }
        BackendRequest fVar = (BackendRequest) obj;
        if (this.f12382a.equals(fVar.mo7505a())) {
            if (Arrays.equals(this.f12383b, fVar instanceof AutoValue_BackendRequest ? ((AutoValue_BackendRequest) fVar).f12383b : fVar.mo7504b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f12382a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f12383b);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BackendRequest{events=");
        T.append(this.f12382a);
        T.append(", extras=");
        T.append(Arrays.toString(this.f12383b));
        T.append("}");
        return T.toString();
    }
}
