package com.github.ybq.android.spinkit.p186b;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import com.github.ybq.android.spinkit.p184a.C5844a;

/* renamed from: com.github.ybq.android.spinkit.b.g */
/* loaded from: classes4.dex */
public abstract class AbstractC5876g extends AbstractC5864f {

    /* renamed from: m */
    private AbstractC5864f[] f16946m = mo51312t();

    /* renamed from: n */
    private int f16947n;

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: a */
    public ValueAnimator mo51311a() {
        return null;
    }

    /* renamed from: a */
    public void mo51313a(AbstractC5864f... fVarArr) {
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: a_ */
    protected void mo51319a_(Canvas canvas) {
    }

    /* renamed from: t */
    public abstract AbstractC5864f[] mo51312t();

    public AbstractC5876g() {
        m51315u();
        mo51313a(this.f16946m);
    }

    /* renamed from: u */
    private void m51315u() {
        AbstractC5864f[] fVarArr = this.f16946m;
        if (fVarArr != null) {
            for (AbstractC5864f fVar : fVarArr) {
                fVar.setCallback(this);
            }
        }
    }

    /* renamed from: c */
    public int m51317c() {
        AbstractC5864f[] fVarArr = this.f16946m;
        if (fVarArr == null) {
            return 0;
        }
        return fVarArr.length;
    }

    /* renamed from: h */
    public AbstractC5864f m51316h(int i) {
        AbstractC5864f[] fVarArr = this.f16946m;
        if (fVarArr == null) {
            return null;
        }
        return fVarArr[i];
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: a */
    public void mo51320a(int i) {
        this.f16947n = i;
        for (int i2 = 0; i2 < m51317c(); i2++) {
            m51316h(i2).mo51320a(i);
        }
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: b */
    public int mo51318b() {
        return this.f16947n;
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        mo51314a(canvas);
    }

    /* renamed from: a */
    public void mo51314a(Canvas canvas) {
        AbstractC5864f[] fVarArr = this.f16946m;
        if (fVarArr != null) {
            for (AbstractC5864f fVar : fVarArr) {
                int save = canvas.save();
                fVar.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        for (AbstractC5864f fVar : this.f16946m) {
            fVar.setBounds(rect);
        }
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Animatable
    public void start() {
        super.start();
        C5844a.m51422a(this.f16946m);
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Animatable
    public void stop() {
        super.stop();
        C5844a.m51419b(this.f16946m);
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Animatable
    public boolean isRunning() {
        return C5844a.m51418c(this.f16946m) || super.isRunning();
    }
}
