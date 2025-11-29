package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(18)
/* renamed from: androidx.transition.ab */
/* loaded from: classes.dex */
class ViewGroupOverlayApi18 implements ViewGroupOverlayImpl {

    /* renamed from: a */
    private final ViewGroupOverlay f8730a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewGroupOverlayApi18(@NonNull ViewGroup viewGroup) {
        this.f8730a = viewGroup.getOverlay();
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo35501a(@NonNull Drawable drawable) {
        this.f8730a.add(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo35502a() {
        this.f8730a.clear();
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: b */
    public void mo35500b(@NonNull Drawable drawable) {
        this.f8730a.remove(drawable);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    /* renamed from: a */
    public void mo35523a(@NonNull View view) {
        this.f8730a.add(view);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    /* renamed from: b */
    public void mo35522b(@NonNull View view) {
        this.f8730a.remove(view);
    }
}
