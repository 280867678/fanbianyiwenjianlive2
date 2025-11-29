package tencent.p253hc;

import android.content.Context;
import tencent.p085c2.C1236i;
import tencent.p085c2.Glide;
import tencent.p085c2.Priority;
import tencent.p085c2.RequestManager;
import tencent.p212g2.Key;
import tencent.p212g2.Option;
import tencent.p212g2.Transformation;
import tencent.p305j2.DiskCacheStrategy;
import tencent.p522q2.DownsampleStrategy;
import tencent.p801z2.BaseRequestOptions;
import tencent.p801z2.RequestListener;

/* renamed from: tencent.hc.b */
/* loaded from: classes.dex */
public class GlideRequest<TranscodeType> extends C1236i<TranscodeType> implements Cloneable {
    public GlideRequest(Glide cVar, RequestManager jVar, Class<TranscodeType> cls, Context context) {
        super(cVar, jVar, cls, context);
    }

    @Override // tencent.p085c2.C1236i
    /* renamed from: A */
    public C1236i mo8295A(RequestListener eVar) {
        return (GlideRequest) super.mo8295A(eVar);
    }

    @Override // tencent.p085c2.C1236i
    /* renamed from: B */
    public C1236i mo8294B(BaseRequestOptions aVar) {
        return (GlideRequest) super.mo436a(aVar);
    }

    @Override // tencent.p085c2.C1236i
    /* renamed from: H */
    public C1236i mo8292H(Object obj) {
        return (GlideRequest) m9534J(obj);
    }

    @Override // tencent.p085c2.C1236i
    /* renamed from: I */
    public C1236i mo8291I(String str) {
        return (GlideRequest) m9534J(str);
    }

    /* renamed from: L */
    public GlideRequest<TranscodeType> clone() {
        return (GlideRequest) super.clone();
    }

    @Override // tencent.p085c2.C1236i, tencent.p801z2.BaseRequestOptions
    /* renamed from: a */
    public BaseRequestOptions mo436a(BaseRequestOptions aVar) {
        return (GlideRequest) super.mo436a(aVar);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: d */
    public BaseRequestOptions mo433d(Class cls) {
        return (GlideRequest) super.mo433d(cls);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: e */
    public BaseRequestOptions mo432e(DiskCacheStrategy kVar) {
        return (GlideRequest) super.mo432e(kVar);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: g */
    public BaseRequestOptions mo430g(DownsampleStrategy mVar) {
        return (GlideRequest) super.mo430g(mVar);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: j */
    public BaseRequestOptions mo427j() {
        this.f26862t = true;
        return this;
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: k */
    public BaseRequestOptions mo426k() {
        return (GlideRequest) super.mo426k();
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: l */
    public BaseRequestOptions mo425l() {
        return (GlideRequest) super.mo425l();
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: m */
    public BaseRequestOptions mo424m() {
        return (GlideRequest) super.mo424m();
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: o */
    public BaseRequestOptions mo422o(int i, int i2) {
        return (GlideRequest) super.mo422o(i, i2);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: p */
    public BaseRequestOptions mo421p(int i) {
        return (GlideRequest) super.mo421p(i);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: q */
    public BaseRequestOptions mo420q(Priority gVar) {
        return (GlideRequest) super.mo420q(gVar);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: s */
    public BaseRequestOptions mo418s(Option nVar, Object obj) {
        return (GlideRequest) super.mo418s(nVar, obj);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: t */
    public BaseRequestOptions mo417t(Key mVar) {
        return (GlideRequest) super.mo417t(mVar);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: u */
    public BaseRequestOptions mo416u(boolean z) {
        return (GlideRequest) super.mo416u(z);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: v */
    public BaseRequestOptions mo415v(Transformation sVar) {
        return (GlideRequest) m414w(sVar, true);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: z */
    public BaseRequestOptions mo411z(boolean z) {
        return (GlideRequest) super.mo411z(z);
    }
}
