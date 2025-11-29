package tencent.p151e4;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import tencent.p676v1.C5708a;

/* renamed from: tencent.e4.g */
/* loaded from: classes.dex */
public abstract class SpriteContainer extends Sprite {

    /* renamed from: B */
    public Sprite[] f8236B;

    /* renamed from: C */
    public int f8237C;

    public SpriteContainer() {
        Sprite[] l = mo8728l();
        this.f8236B = l;
        if (l != null) {
            for (Sprite fVar : l) {
                fVar.setCallback(this);
            }
        }
        mo8729k(this.f8236B);
    }

    @Override // tencent.p151e4.Sprite
    /* renamed from: b */
    public void mo8942b(Canvas canvas) {
    }

    @Override // tencent.p151e4.Sprite
    /* renamed from: c */
    public int mo8941c() {
        return this.f8237C;
    }

    @Override // tencent.p151e4.Sprite
    /* renamed from: d */
    public ValueAnimator mo8727d() {
        return null;
    }

    @Override // tencent.p151e4.Sprite, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        mo8730h(canvas);
    }

    @Override // tencent.p151e4.Sprite
    /* renamed from: e */
    public void mo8940e(int i) {
        this.f8237C = i;
        for (int i2 = 0; i2 < m8938j(); i2++) {
            m8939i(i2).mo8940e(i);
        }
    }

    /* renamed from: h */
    public void mo8730h(Canvas canvas) {
        Sprite[] fVarArr = this.f8236B;
        if (fVarArr != null) {
            for (Sprite fVar : fVarArr) {
                int save = canvas.save();
                fVar.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
    }

    /* renamed from: i */
    public Sprite m8939i(int i) {
        Sprite[] fVarArr = this.f8236B;
        if (fVarArr == null) {
            return null;
        }
        return fVarArr[i];
    }

    @Override // tencent.p151e4.Sprite, android.graphics.drawable.Animatable
    public boolean isRunning() {
        return C5708a.m2892h0(this.f8236B) || super.isRunning();
    }

    /* renamed from: j */
    public int m8938j() {
        Sprite[] fVarArr = this.f8236B;
        if (fVarArr == null) {
            return 0;
        }
        return fVarArr.length;
    }

    /* renamed from: k */
    public void mo8729k(Sprite... fVarArr) {
    }

    /* renamed from: l */
    public abstract Sprite[] mo8728l();

    @Override // tencent.p151e4.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        for (Sprite fVar : this.f8236B) {
            fVar.setBounds(rect);
        }
    }

    @Override // tencent.p151e4.Sprite, android.graphics.drawable.Animatable
    public void start() {
        super.start();
        C5708a.m2937A0(this.f8236B);
    }

    @Override // tencent.p151e4.Sprite, android.graphics.drawable.Animatable
    public void stop() {
        super.stop();
        C5708a.m2933C0(this.f8236B);
    }
}
