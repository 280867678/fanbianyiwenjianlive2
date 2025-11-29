package tencent.p253hc;

import tencent.p085c2.Priority;
import tencent.p212g2.Key;
import tencent.p212g2.Option;
import tencent.p212g2.Transformation;
import tencent.p305j2.DiskCacheStrategy;
import tencent.p522q2.DownsampleStrategy;
import tencent.p801z2.BaseRequestOptions;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.hc.a */
/* loaded from: classes.dex */
public final class GlideOptions extends RequestOptions implements Cloneable {
    /* renamed from: A */
    public GlideOptions m8296A(BaseRequestOptions<?> aVar) {
        return (GlideOptions) super.mo436a(aVar);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: a */
    public RequestOptions mo436a(BaseRequestOptions aVar) {
        return (GlideOptions) super.mo436a(aVar);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: b */
    public RequestOptions mo435b() {
        return (GlideOptions) super.mo435b();
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: c */
    public RequestOptions mo434c() {
        return (GlideOptions) super.clone();
    }

    @Override // tencent.p801z2.BaseRequestOptions
    public Object clone() {
        return (GlideOptions) super.clone();
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: d */
    public RequestOptions mo433d(Class cls) {
        return (GlideOptions) super.mo433d(cls);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: e */
    public RequestOptions mo432e(DiskCacheStrategy kVar) {
        return (GlideOptions) super.mo432e(kVar);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: f */
    public RequestOptions mo431f() {
        return (GlideOptions) super.mo431f();
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: g */
    public RequestOptions mo430g(DownsampleStrategy mVar) {
        return (GlideOptions) super.mo430g(mVar);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: h */
    public RequestOptions mo429h() {
        return (GlideOptions) super.mo429h();
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: j */
    public RequestOptions mo427j() {
        this.f26862t = true;
        return this;
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: k */
    public RequestOptions mo426k() {
        return (GlideOptions) super.mo426k();
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: l */
    public RequestOptions mo425l() {
        return (GlideOptions) super.mo425l();
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: m */
    public RequestOptions mo424m() {
        return (GlideOptions) super.mo424m();
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: o */
    public RequestOptions mo422o(int i, int i2) {
        return (GlideOptions) super.mo422o(i, i2);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: p */
    public RequestOptions mo421p(int i) {
        return (GlideOptions) super.mo421p(i);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: q */
    public RequestOptions mo420q(Priority gVar) {
        return (GlideOptions) super.mo420q(gVar);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: s */
    public RequestOptions mo418s(Option nVar, Object obj) {
        return (GlideOptions) super.mo418s(nVar, obj);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: t */
    public RequestOptions mo417t(Key mVar) {
        return (GlideOptions) super.mo417t(mVar);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: u */
    public RequestOptions mo416u(boolean z) {
        return (GlideOptions) super.mo416u(z);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: v */
    public RequestOptions mo415v(Transformation sVar) {
        return (GlideOptions) m414w(sVar, true);
    }

    @Override // tencent.p801z2.BaseRequestOptions
    /* renamed from: z */
    public RequestOptions mo411z(boolean z) {
        return (GlideOptions) super.mo411z(z);
    }
}
