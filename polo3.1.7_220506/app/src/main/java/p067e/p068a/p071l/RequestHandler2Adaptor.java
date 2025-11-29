package p067e.p068a.p071l;

import com.amazonaws.util.AWSRequestMetrics;
import p067e.p068a.Request;
import p067e.p068a.Response;
import p067e.p068a.p097w.TimingInfo;

/* renamed from: e.a.l.d */
/* loaded from: classes.dex */
public final class RequestHandler2Adaptor extends RequestHandler2 {

    /* renamed from: a */
    public final RequestHandler f11818a;

    public RequestHandler2Adaptor(RequestHandler eVar) {
        if (eVar != null) {
            this.f11818a = eVar;
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // p067e.p068a.p071l.RequestHandler2
    /* renamed from: a */
    public void mo10877a(Request<?> fVar) {
        this.f11818a.m10874a(fVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RequestHandler2Adaptor)) {
            return false;
        }
        return this.f11818a.equals(((RequestHandler2Adaptor) obj).f11818a);
    }

    public int hashCode() {
        return this.f11818a.hashCode();
    }

    @Override // p067e.p068a.p071l.RequestHandler2
    /* renamed from: a */
    public void mo10876a(Request<?> fVar, Response<?> gVar) {
        Object obj;
        TimingInfo nVar = null;
        AWSRequestMetrics a = fVar == null ? null : fVar.mo10987a();
        if (gVar == null) {
            obj = null;
        } else {
            obj = gVar.m10966a();
        }
        if (a != null) {
            nVar = a.m21375a();
        }
        this.f11818a.m10872a(fVar, obj, nVar);
    }

    @Override // p067e.p068a.p071l.RequestHandler2
    /* renamed from: a */
    public void mo10875a(Request<?> fVar, Response<?> gVar, Exception exc) {
        this.f11818a.m10873a(fVar, exc);
    }
}
