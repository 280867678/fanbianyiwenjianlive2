package android.support.p014d;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* renamed from: android.support.d.ab */
/* loaded from: classes.dex */
class ViewOverlayApi18 implements ViewOverlayImpl {

    /* renamed from: a */
    private final ViewOverlay f645a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewOverlayApi18(View view) {
        this.f645a = view.getOverlay();
    }

    @Override // android.support.p014d.ViewOverlayImpl
    /* renamed from: a */
    public void mo25662a(Drawable drawable) {
        this.f645a.add(drawable);
    }

    @Override // android.support.p014d.ViewOverlayImpl
    /* renamed from: b */
    public void mo25661b(Drawable drawable) {
        this.f645a.remove(drawable);
    }
}
