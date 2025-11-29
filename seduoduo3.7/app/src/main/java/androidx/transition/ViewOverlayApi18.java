package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class ViewOverlayApi18 implements ViewOverlayImpl {

    /* renamed from: a */
    public final ViewOverlay f6167a;

    public ViewOverlayApi18(@NonNull View view) {
        this.f6167a = view.getOverlay();
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo36442a(@NonNull Drawable drawable) {
        this.f6167a.add(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: b */
    public void mo36441b(@NonNull Drawable drawable) {
        this.f6167a.remove(drawable);
    }
}
