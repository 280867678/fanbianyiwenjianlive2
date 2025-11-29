package tencent.p311j8;

import android.view.ViewTreeObserver;

/* compiled from: FloatingActionButtonImpl.java */
/* renamed from: tencent.j8.j */
/* loaded from: classes.dex */
public class ViewTreeObserver$OnPreDrawListenerC2616j implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ C2606h this$0;

    public ViewTreeObserver$OnPreDrawListenerC2616j(C2606h hVar) {
        this.this$0 = hVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        C2606h hVar = this.this$0;
        float rotation = hVar.f11666y.getRotation();
        if (hVar.f11659r == rotation) {
            return true;
        }
        hVar.f11659r = rotation;
        hVar.mo7770v();
        return true;
    }
}
