package tencent.p485or;

import in.srain.cube.views.ptr.PtrFrameLayout;
import tencent.p547qr.PtrIndicator;

/* renamed from: tencent.or.c */
/* loaded from: classes.dex */
public class PtrUIHandlerHolder implements PtrUIHandler {

    /* renamed from: a */
    public PtrUIHandler f16589a;

    /* renamed from: b */
    public PtrUIHandlerHolder f16590b;

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: a */
    public void mo5284a(PtrFrameLayout ptrFrameLayout) {
        PtrUIHandlerHolder cVar = this;
        do {
            PtrUIHandler bVar = cVar.f16589a;
            if (bVar != null) {
                bVar.mo5284a(ptrFrameLayout);
            }
            cVar = cVar.f16590b;
        } while (cVar != null);
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: b */
    public void mo5283b(PtrFrameLayout ptrFrameLayout) {
        PtrUIHandlerHolder cVar = this;
        do {
            PtrUIHandler bVar = cVar.f16589a;
            if (bVar != null) {
                bVar.mo5283b(ptrFrameLayout);
            }
            cVar = cVar.f16590b;
        } while (cVar != null);
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: c */
    public void mo5282c(PtrFrameLayout ptrFrameLayout, boolean z, byte b, PtrIndicator aVar) {
        PtrUIHandlerHolder cVar = this;
        do {
            PtrUIHandler bVar = cVar.f16589a;
            if (bVar != null) {
                bVar.mo5282c(ptrFrameLayout, z, b, aVar);
            }
            cVar = cVar.f16590b;
        } while (cVar != null);
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: d */
    public void mo5281d(PtrFrameLayout ptrFrameLayout) {
        if (m5279f()) {
            PtrUIHandlerHolder cVar = this;
            do {
                PtrUIHandler bVar = cVar.f16589a;
                if (bVar != null) {
                    bVar.mo5281d(ptrFrameLayout);
                }
                cVar = cVar.f16590b;
            } while (cVar != null);
        }
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: e */
    public void mo5280e(PtrFrameLayout ptrFrameLayout) {
        PtrUIHandlerHolder cVar = this;
        do {
            PtrUIHandler bVar = cVar.f16589a;
            if (bVar != null) {
                bVar.mo5280e(ptrFrameLayout);
            }
            cVar = cVar.f16590b;
        } while (cVar != null);
    }

    /* renamed from: f */
    public boolean m5279f() {
        return this.f16589a != null;
    }
}
