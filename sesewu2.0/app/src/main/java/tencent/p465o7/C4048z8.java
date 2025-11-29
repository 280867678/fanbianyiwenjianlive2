package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.z8 */
/* loaded from: classes.dex */
public final class C4048z8 implements AbstractC3766g9 {

    /* renamed from: a */
    public final AbstractC4005w8 f16176a;

    /* renamed from: b */
    public final AbstractC3976u9 f16177b;

    /* renamed from: c */
    public final boolean f16178c;

    /* renamed from: d */
    public final AbstractC3779h7 f16179d;

    public C4048z8(AbstractC3976u9 u9Var, AbstractC3779h7 h7Var, AbstractC4005w8 w8Var) {
        this.f16177b = u9Var;
        this.f16178c = h7Var.mo6162c(w8Var);
        this.f16179d = h7Var;
        this.f16176a = w8Var;
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: a */
    public final Object mo5460a() {
        return ((C3914q7) this.f16176a.mo5605b()).m5788j();
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: b */
    public final void mo5459b(Object obj) {
        this.f16177b.mo5595g(obj);
        this.f16179d.mo6163b(obj);
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: c */
    public final int mo5458c(Object obj) {
        AbstractC3976u9 u9Var = this.f16177b;
        int b = u9Var.mo5600b(u9Var.mo5599c(obj));
        if (!this.f16178c) {
            return b;
        }
        this.f16179d.mo6164a(obj);
        throw null;
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: d */
    public final void mo5457d(Object obj, Object obj2) {
        AbstractC3976u9 u9Var = this.f16177b;
        Class cls = C3796i9.f15716a;
        u9Var.mo5594h(obj, u9Var.mo5598d(u9Var.mo5599c(obj), u9Var.mo5599c(obj2)));
        if (this.f16178c) {
            this.f16179d.mo6164a(obj2);
            throw null;
        }
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: e */
    public final void mo5456e(Object obj, byte[] bArr, int i, int i2, C3883o6 o6Var) {
        AbstractC3974u7 u7Var = (AbstractC3974u7) obj;
        if (u7Var.zzc == C3991v9.f16109f) {
            u7Var.zzc = C3991v9.m5614b();
        }
        AbstractC3929r7 r7Var = (AbstractC3929r7) obj;
        throw null;
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: f */
    public final void mo5455f(Object obj, AbstractC3857ma maVar) {
        this.f16179d.mo6164a(obj);
        throw null;
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: g */
    public final boolean mo5454g(Object obj, Object obj2) {
        if (!this.f16177b.mo5599c(obj).equals(this.f16177b.mo5599c(obj2))) {
            return false;
        }
        if (!this.f16178c) {
            return true;
        }
        this.f16179d.mo6164a(obj);
        this.f16179d.mo6164a(obj2);
        throw null;
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: h */
    public final boolean mo5453h(Object obj) {
        this.f16179d.mo6164a(obj);
        throw null;
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: i */
    public final int mo5452i(Object obj) {
        int hashCode = this.f16177b.mo5599c(obj).hashCode();
        if (!this.f16178c) {
            return hashCode;
        }
        this.f16179d.mo6164a(obj);
        throw null;
    }
}
