package p006b.p058q;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* renamed from: b.q.a0 */
/* loaded from: classes.dex */
class C1278a0 implements AbstractC1280b0 {

    /* renamed from: a */
    private final ViewOverlay f6123a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1278a0(View view) {
        this.f6123a = view.getOverlay();
    }

    @Override // p006b.p058q.AbstractC1280b0
    /* renamed from: a */
    public void mo21994a(Drawable drawable) {
        this.f6123a.add(drawable);
    }

    @Override // p006b.p058q.AbstractC1280b0
    /* renamed from: b */
    public void mo21993b(Drawable drawable) {
        this.f6123a.remove(drawable);
    }
}
