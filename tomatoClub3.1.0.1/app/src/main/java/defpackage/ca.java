package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;

/* compiled from: ShapeSprite.java */
/* renamed from: ca  reason: default package */
/* loaded from: classes.dex */
public abstract class ca extends da {
    private Paint B = new Paint();
    private int C;
    private int D;

    public ca() {
        b(-1);
        this.B.setAntiAlias(true);
        this.B.setColor(this.C);
    }

    private void r() {
        int alpha = getAlpha();
        int i = this.D;
        this.C = ((((i >>> 24) * (alpha + (alpha >> 7))) >> 8) << 24) | ((i << 8) >>> 8);
    }

    @Override // defpackage.da
    public int a() {
        return this.D;
    }

    public abstract void a(Canvas canvas, Paint paint);

    @Override // defpackage.da
    public void b(int i) {
        this.D = i;
        r();
    }

    @Override // defpackage.da, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        r();
    }

    @Override // defpackage.da, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.B.setColorFilter(colorFilter);
    }

    @Override // defpackage.da
    protected final void a(Canvas canvas) {
        this.B.setColor(this.C);
        a(canvas, this.B);
    }
}
