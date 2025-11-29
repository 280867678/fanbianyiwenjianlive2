package p006b.p058q;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* renamed from: b.q.a0 */
/* loaded from: classes.dex */
class C1252a0 implements AbstractC1254b0 {

    /* renamed from: a */
    private final ViewOverlay f6130a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1252a0(View view) {
        this.f6130a = view.getOverlay();
    }

    @Override // p006b.p058q.AbstractC1254b0
    /* renamed from: a */
    public void mo6368a(Drawable drawable) {
        this.f6130a.add(drawable);
    }

    @Override // p006b.p058q.AbstractC1254b0
    /* renamed from: b */
    public void mo6369b(Drawable drawable) {
        this.f6130a.remove(drawable);
    }
}
