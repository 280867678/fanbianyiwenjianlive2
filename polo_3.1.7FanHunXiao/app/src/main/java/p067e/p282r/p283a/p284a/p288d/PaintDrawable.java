package p067e.p282r.p283a.p284a.p288d;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: e.r.a.a.d.b */
/* loaded from: classes.dex */
public abstract class PaintDrawable extends Drawable {

    /* renamed from: b */
    public Paint f17399b = new Paint();

    public PaintDrawable() {
        this.f17399b.setStyle(Paint.Style.FILL);
        this.f17399b.setAntiAlias(true);
        this.f17399b.setColor(-5592406);
    }

    /* renamed from: a */
    public void m4731a(int i) {
        this.f17399b.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f17399b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f17399b.setColorFilter(colorFilter);
    }
}
