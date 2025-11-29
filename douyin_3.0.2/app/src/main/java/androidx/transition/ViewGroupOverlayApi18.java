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
    private final ViewGroupOverlay f7344a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewGroupOverlayApi18(@NonNull ViewGroup viewGroup) {
        this.f7344a = viewGroup.getOverlay();
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo31515a(@NonNull Drawable drawable) {
        this.f7344a.add(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo31516a() {
        this.f7344a.clear();
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: b */
    public void mo31514b(@NonNull Drawable drawable) {
        this.f7344a.remove(drawable);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    /* renamed from: a */
    public void mo31537a(@NonNull View view) {
        this.f7344a.add(view);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    /* renamed from: b */
    public void mo31536b(@NonNull View view) {
        this.f7344a.remove(view);
    }
}
