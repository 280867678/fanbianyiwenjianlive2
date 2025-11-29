package android.support.p014d;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* renamed from: android.support.d.v */
/* loaded from: classes.dex */
class ViewGroupOverlayApi18 implements ViewGroupOverlayImpl {

    /* renamed from: a */
    private final ViewGroupOverlay f813a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewGroupOverlayApi18(ViewGroup viewGroup) {
        this.f813a = viewGroup.getOverlay();
    }

    @Override // android.support.p014d.ViewOverlayImpl
    /* renamed from: a */
    public void mo25662a(Drawable drawable) {
        this.f813a.add(drawable);
    }

    @Override // android.support.p014d.ViewOverlayImpl
    /* renamed from: b */
    public void mo25661b(Drawable drawable) {
        this.f813a.remove(drawable);
    }

    @Override // android.support.p014d.ViewGroupOverlayImpl
    /* renamed from: a */
    public void mo25660a(View view) {
        this.f813a.add(view);
    }

    @Override // android.support.p014d.ViewGroupOverlayImpl
    /* renamed from: b */
    public void mo25659b(View view) {
        this.f813a.remove(view);
    }
}
