package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* renamed from: com.google.android.material.textfield.c */
/* loaded from: classes.dex */
class C4987c extends C2588h {

    /* renamed from: A */
    private int f19428A;

    /* renamed from: y */
    private final Paint f19429y;

    /* renamed from: z */
    private final RectF f19430z;

    C4987c() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4987c(C2596m c2596m) {
        super(c2596m == null ? new C2596m() : c2596m);
        this.f19429y = new Paint(1);
        m22352x0();
        this.f19430z = new RectF();
    }

    /* renamed from: r0 */
    private void m22349r0(Canvas canvas) {
        if (!m22353y0(getCallback())) {
            canvas.restoreToCount(this.f19428A);
        }
    }

    /* renamed from: s0 */
    private void m22350s0(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (!m22353y0(callback)) {
            m22351u0(canvas);
            return;
        }
        View view = (View) callback;
        if (view.getLayerType() == 2) {
            return;
        }
        view.setLayerType(2, null);
    }

    /* renamed from: u0 */
    private void m22351u0(Canvas canvas) {
        this.f19428A = Build.VERSION.SDK_INT >= 21 ? canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null) : canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
    }

    /* renamed from: x0 */
    private void m22352x0() {
        this.f19429y.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f19429y.setColor(-1);
        this.f19429y.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    /* renamed from: y0 */
    private boolean m22353y0(Drawable.Callback callback) {
        return callback instanceof View;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        m22350s0(canvas);
        super.draw(canvas);
        canvas.drawRect(this.f19430z, this.f19429y);
        m22349r0(canvas);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q0 */
    public boolean mo18256q0() {
        return !this.f19430z.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t0 */
    public void mo18257t0() {
        mo18258v0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: v0 */
    void mo18258v0(float f, float f2, float f3, float f4) {
        RectF rectF = this.f19430z;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w0 */
    public void mo18259w0(RectF rectF) {
        mo18258v0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
