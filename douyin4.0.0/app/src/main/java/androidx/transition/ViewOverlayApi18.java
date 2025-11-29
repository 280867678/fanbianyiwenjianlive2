package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(18)
/* renamed from: androidx.transition.ah */
/* loaded from: classes.dex */
class ViewOverlayApi18 implements ViewOverlayImpl {

    /* renamed from: a */
    private final ViewOverlay f8747a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewOverlayApi18(@NonNull View view) {
        this.f8747a = view.getOverlay();
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo35501a(@NonNull Drawable drawable) {
        this.f8747a.add(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo35502a() {
        this.f8747a.clear();
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: b */
    public void mo35500b(@NonNull Drawable drawable) {
        this.f8747a.remove(drawable);
    }
}
