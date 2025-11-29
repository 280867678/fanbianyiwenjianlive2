package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* compiled from: ViewGroupOverlayApi18.java */
@RequiresApi(18)
/* loaded from: classes.dex */
class a0 implements b0 {

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroupOverlay f1986a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(@NonNull ViewGroup viewGroup) {
        this.f1986a = viewGroup.getOverlay();
    }

    @Override // androidx.transition.h0
    public void a(@NonNull Drawable drawable) {
        this.f1986a.add(drawable);
    }

    @Override // androidx.transition.h0
    public void b(@NonNull Drawable drawable) {
        this.f1986a.remove(drawable);
    }

    @Override // androidx.transition.h0
    public void clear() {
        this.f1986a.clear();
    }

    @Override // androidx.transition.b0
    public void a(@NonNull View view) {
        this.f1986a.add(view);
    }

    @Override // androidx.transition.b0
    public void b(@NonNull View view) {
        this.f1986a.remove(view);
    }
}
