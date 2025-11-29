package p063c.p251n.p252a.p253a;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: c.n.a.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC3197a extends Drawable {

    /* renamed from: a */
    protected Paint f13252a;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC3197a() {
        Paint paint = new Paint();
        this.f13252a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f13252a.setAntiAlias(true);
        this.f13252a.setColor(-5592406);
    }

    /* renamed from: a */
    public void m15892a(int i) {
        this.f13252a.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f13252a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f13252a.setColorFilter(colorFilter);
    }
}
