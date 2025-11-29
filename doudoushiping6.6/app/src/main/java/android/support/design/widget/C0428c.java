package android.support.design.widget;

import android.graphics.Outline;
import android.support.annotation.AbstractC0213ak;

@AbstractC0213ak(m72229a = 21)
/* renamed from: android.support.design.widget.c */
/* loaded from: classes3.dex */
class C0428c extends C0427b {
    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        copyBounds(this.f1481b);
        outline.setOval(this.f1481b);
    }
}
