package p063c.p247m.p248a.p249a;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: c.m.a.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC3168a extends Drawable {

    /* renamed from: a */
    protected Paint f13197a;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC3168a() {
        Paint paint = new Paint();
        this.f13197a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f13197a.setAntiAlias(true);
        this.f13197a.setColor(-5592406);
    }

    /* renamed from: a */
    public void m14905a(int i) {
        this.f13197a.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f13197a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f13197a.setColorFilter(colorFilter);
    }
}
