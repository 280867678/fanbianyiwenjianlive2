package p063c.p247m.p248a.p249a;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: c.m.a.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC3150a extends Drawable {

    /* renamed from: a */
    protected Paint f13191a;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC3150a() {
        Paint paint = new Paint();
        this.f13191a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f13191a.setAntiAlias(true);
        this.f13191a.setColor(-5592406);
    }

    /* renamed from: a */
    public void mo10622a(int i) {
        this.f13191a.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f13191a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f13191a.setColorFilter(colorFilter);
    }
}
