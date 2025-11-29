package p006b.p058q;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* renamed from: b.q.a0 */
/* loaded from: classes.dex */
class C1270a0 implements AbstractC1272b0 {

    /* renamed from: a */
    private final ViewOverlay f6136a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1270a0(View view) {
        this.f6136a = view.getOverlay();
    }

    @Override // p006b.p058q.AbstractC1272b0
    /* renamed from: a */
    public void mo20949a(Drawable drawable) {
        this.f6136a.add(drawable);
    }

    @Override // p006b.p058q.AbstractC1272b0
    /* renamed from: b */
    public void mo20948b(Drawable drawable) {
        this.f6136a.remove(drawable);
    }
}
