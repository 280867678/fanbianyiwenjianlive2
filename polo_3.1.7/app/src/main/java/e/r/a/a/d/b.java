package e.r.a.a.d;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* compiled from: PaintDrawable.java */
/* loaded from: classes.dex */
public abstract class b extends Drawable {

    /* renamed from: b  reason: collision with root package name */
    public Paint f11644b = new Paint();

    public b() {
        this.f11644b.setStyle(Paint.Style.FILL);
        this.f11644b.setAntiAlias(true);
        this.f11644b.setColor(-5592406);
    }

    public void a(int i2) {
        this.f11644b.setColor(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        this.f11644b.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11644b.setColorFilter(colorFilter);
    }
}
