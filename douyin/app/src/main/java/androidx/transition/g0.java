package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* compiled from: ViewOverlayApi18.java */
@RequiresApi(18)
/* loaded from: classes.dex */
class g0 implements h0 {

    /* renamed from: a  reason: collision with root package name */
    private final ViewOverlay f2001a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g0(@NonNull View view) {
        this.f2001a = view.getOverlay();
    }

    @Override // androidx.transition.h0
    public void a(@NonNull Drawable drawable) {
        this.f2001a.add(drawable);
    }

    @Override // androidx.transition.h0
    public void b(@NonNull Drawable drawable) {
        this.f2001a.remove(drawable);
    }

    @Override // androidx.transition.h0
    public void clear() {
        this.f2001a.clear();
    }
}
