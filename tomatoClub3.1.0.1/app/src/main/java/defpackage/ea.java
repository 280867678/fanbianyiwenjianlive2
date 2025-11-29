package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;

/* compiled from: SpriteContainer.java */
/* renamed from: ea  reason: default package */
/* loaded from: classes.dex */
public abstract class ea extends da {
    private da[] B = s();
    private int C;

    public ea() {
        t();
        a(this.B);
    }

    private void t() {
        da[] daVarArr = this.B;
        if (daVarArr != null) {
            for (da daVar : daVarArr) {
                daVar.setCallback(this);
            }
        }
    }

    @Override // defpackage.da
    public int a() {
        return this.C;
    }

    @Override // defpackage.da
    protected void a(Canvas canvas) {
    }

    public void a(da... daVarArr) {
    }

    @Override // defpackage.da
    public void b(int i) {
        this.C = i;
        for (int i2 = 0; i2 < r(); i2++) {
            h(i2).b(i);
        }
    }

    @Override // defpackage.da, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        b(canvas);
    }

    public da h(int i) {
        da[] daVarArr = this.B;
        if (daVarArr == null) {
            return null;
        }
        return daVarArr[i];
    }

    @Override // defpackage.da, android.graphics.drawable.Animatable
    public boolean isRunning() {
        return o9.a(this.B) || super.isRunning();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.da, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        for (da daVar : this.B) {
            daVar.setBounds(rect);
        }
    }

    @Override // defpackage.da
    public ValueAnimator p() {
        return null;
    }

    public int r() {
        da[] daVarArr = this.B;
        if (daVarArr == null) {
            return 0;
        }
        return daVarArr.length;
    }

    public abstract da[] s();

    @Override // defpackage.da, android.graphics.drawable.Animatable
    public void start() {
        super.start();
        o9.b(this.B);
    }

    @Override // defpackage.da, android.graphics.drawable.Animatable
    public void stop() {
        super.stop();
        o9.c(this.B);
    }

    public void b(Canvas canvas) {
        da[] daVarArr = this.B;
        if (daVarArr != null) {
            for (da daVar : daVarArr) {
                int save = canvas.save();
                daVar.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
    }
}
