package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.support.annotation.NonNull;

/* compiled from: StateDrawable.java */
/* renamed from: d6  reason: default package */
/* loaded from: classes.dex */
public abstract class d6 extends Drawable {
    private ColorStateList a;
    private int c;
    private int d = 255;
    private final Paint b = new Paint(1);

    public d6(@NonNull ColorStateList colorStateList) {
        a(colorStateList);
    }

    private boolean a(int[] iArr) {
        int colorForState = this.a.getColorForState(iArr, this.c);
        if (colorForState == this.c) {
            return false;
        }
        this.c = colorForState;
        invalidateSelf();
        return true;
    }

    abstract void a(Canvas canvas, Paint paint);

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.b.setColor(this.c);
        this.b.setAlpha(a(Color.alpha(this.c)));
        a(canvas, this.b);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.a.isStateful() || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.d = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return a(iArr) || super.setState(iArr);
    }

    public void a(@NonNull ColorStateList colorStateList) {
        this.a = colorStateList;
        this.c = colorStateList.getDefaultColor();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i) {
        int i2 = this.d;
        return (i * (i2 + (i2 >> 7))) >> 8;
    }
}
