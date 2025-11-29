package tencent.p332jt;

import javax.annotation.Nullable;
import tencent.p704vt.BufferedSink;
import tencent.p704vt.ByteString;

/* renamed from: tencent.jt.e0 */
/* loaded from: classes.dex */
public class RequestBody extends AbstractC2790h0 {

    /* renamed from: a */
    public final /* synthetic */ MediaType f12120a;

    /* renamed from: b */
    public final /* synthetic */ ByteString f12121b;

    public RequestBody(MediaType yVar, ByteString iVar) {
        this.f12120a = yVar;
        this.f12121b = iVar;
    }

    @Override // tencent.p332jt.AbstractC2790h0
    /* renamed from: a */
    public long mo7567a() {
        return this.f12121b.mo2051o();
    }

    @Override // tencent.p332jt.AbstractC2790h0
    @Nullable
    /* renamed from: b */
    public MediaType mo7566b() {
        return this.f12120a;
    }

    @Override // tencent.p332jt.AbstractC2790h0
    /* renamed from: e */
    public void mo7565e(BufferedSink gVar) {
        gVar.mo2090G(this.f12121b);
    }
}
