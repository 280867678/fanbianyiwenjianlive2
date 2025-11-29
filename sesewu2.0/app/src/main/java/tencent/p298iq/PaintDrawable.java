package tencent.p298iq;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: tencent.iq.a */
/* loaded from: classes.dex */
public abstract class PaintDrawable extends Drawable {

    /* renamed from: a */
    public Paint f10966a;

    public PaintDrawable() {
        Paint paint = new Paint();
        this.f10966a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f10966a.setAntiAlias(true);
        this.f10966a.setColor(-5592406);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f10966a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10966a.setColorFilter(colorFilter);
    }
}
