package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
/* renamed from: androidx.core.graphics.drawable.c */
/* loaded from: classes.dex */
class RoundedBitmapDrawable21 extends RoundedBitmapDrawable {
    /* JADX INFO: Access modifiers changed from: protected */
    public RoundedBitmapDrawable21(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        m35662f();
        outline.setRoundRect(this.f3419b, m35660h());
    }

    @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
    /* renamed from: a */
    public void mo35653a(boolean z) {
        if (this.f3418a != null) {
            this.f3418a.setHasMipMap(z);
            invalidateSelf();
        }
    }

    @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
    /* renamed from: d */
    public boolean mo35652d() {
        return this.f3418a != null && this.f3418a.hasMipMap();
    }

    @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
    /* renamed from: a */
    void mo35654a(int i, int i2, int i3, Rect rect, Rect rect2) {
        Gravity.apply(i, i2, i3, rect, rect2, 0);
    }
}
