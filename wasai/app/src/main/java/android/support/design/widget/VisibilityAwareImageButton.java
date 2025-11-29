package android.support.design.widget;

import android.widget.ImageButton;

/* renamed from: android.support.design.widget.r */
/* loaded from: classes.dex */
public class VisibilityAwareImageButton extends ImageButton {

    /* renamed from: a */
    private int f1517a;

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        m24931a(i, true);
    }

    /* renamed from: a */
    public final void m24931a(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.f1517a = i;
        }
    }

    public final int getUserSetVisibility() {
        return this.f1517a;
    }
}
