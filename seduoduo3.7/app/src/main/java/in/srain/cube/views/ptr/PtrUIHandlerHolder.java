package in.srain.cube.views.ptr;

import in.srain.cube.views.ptr.indicator.PtrIndicator;

/* loaded from: classes2.dex */
public class PtrUIHandlerHolder implements PtrUIHandler {

    /* renamed from: a */
    public PtrUIHandler f35390a;

    /* renamed from: b */
    public PtrUIHandlerHolder f35391b;

    /* renamed from: a */
    public final boolean m5884a(PtrUIHandler ptrUIHandler) {
        PtrUIHandler ptrUIHandler2 = this.f35390a;
        return ptrUIHandler2 != null && ptrUIHandler2 == ptrUIHandler;
    }

    /* renamed from: b */
    public final PtrUIHandler m5882b() {
        return this.f35390a;
    }

    /* renamed from: c */
    public boolean m5881c() {
        return this.f35390a != null;
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: d */
    public void mo5812d(PtrFrameLayout ptrFrameLayout) {
        PtrUIHandlerHolder ptrUIHandlerHolder = this;
        do {
            PtrUIHandler b = ptrUIHandlerHolder.m5882b();
            if (b != null) {
                b.mo5812d(ptrFrameLayout);
            }
            ptrUIHandlerHolder = ptrUIHandlerHolder.f35391b;
        } while (ptrUIHandlerHolder != null);
    }

    /* renamed from: a */
    public static void m5883a(PtrUIHandlerHolder ptrUIHandlerHolder, PtrUIHandler ptrUIHandler) {
        if (ptrUIHandler != null && ptrUIHandlerHolder != null) {
            if (ptrUIHandlerHolder.f35390a == null) {
                ptrUIHandlerHolder.f35390a = ptrUIHandler;
                return;
            }
            while (!ptrUIHandlerHolder.m5884a(ptrUIHandler)) {
                PtrUIHandlerHolder ptrUIHandlerHolder2 = ptrUIHandlerHolder.f35391b;
                if (ptrUIHandlerHolder2 == null) {
                    PtrUIHandlerHolder ptrUIHandlerHolder3 = new PtrUIHandlerHolder();
                    ptrUIHandlerHolder3.f35390a = ptrUIHandler;
                    ptrUIHandlerHolder.f35391b = ptrUIHandlerHolder3;
                    return;
                }
                ptrUIHandlerHolder = ptrUIHandlerHolder2;
            }
        }
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: b */
    public void mo5817b(PtrFrameLayout ptrFrameLayout) {
        if (m5881c()) {
            PtrUIHandlerHolder ptrUIHandlerHolder = this;
            do {
                PtrUIHandler b = ptrUIHandlerHolder.m5882b();
                if (b != null) {
                    b.mo5817b(ptrFrameLayout);
                }
                ptrUIHandlerHolder = ptrUIHandlerHolder.f35391b;
            } while (ptrUIHandlerHolder != null);
        }
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: c */
    public void mo5814c(PtrFrameLayout ptrFrameLayout) {
        PtrUIHandlerHolder ptrUIHandlerHolder = this;
        do {
            PtrUIHandler b = ptrUIHandlerHolder.m5882b();
            if (b != null) {
                b.mo5814c(ptrFrameLayout);
            }
            ptrUIHandlerHolder = ptrUIHandlerHolder.f35391b;
        } while (ptrUIHandlerHolder != null);
    }

    /* renamed from: a */
    public static PtrUIHandlerHolder m5885a() {
        return new PtrUIHandlerHolder();
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: a */
    public void mo5821a(PtrFrameLayout ptrFrameLayout) {
        PtrUIHandlerHolder ptrUIHandlerHolder = this;
        do {
            PtrUIHandler b = ptrUIHandlerHolder.m5882b();
            if (b != null) {
                b.mo5821a(ptrFrameLayout);
            }
            ptrUIHandlerHolder = ptrUIHandlerHolder.f35391b;
        } while (ptrUIHandlerHolder != null);
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: a */
    public void mo5820a(PtrFrameLayout ptrFrameLayout, boolean z, byte b, PtrIndicator ptrIndicator) {
        PtrUIHandlerHolder ptrUIHandlerHolder = this;
        do {
            PtrUIHandler b2 = ptrUIHandlerHolder.m5882b();
            if (b2 != null) {
                b2.mo5820a(ptrFrameLayout, z, b, ptrIndicator);
            }
            ptrUIHandlerHolder = ptrUIHandlerHolder.f35391b;
        } while (ptrUIHandlerHolder != null);
    }
}
