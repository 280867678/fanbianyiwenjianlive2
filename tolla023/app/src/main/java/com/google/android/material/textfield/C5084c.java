package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* renamed from: com.google.android.material.textfield.c */
/* loaded from: classes.dex */
class C5084c extends C2630h {

    /* renamed from: A */
    private int f19614A;

    /* renamed from: y */
    private final Paint f19615y;

    /* renamed from: z */
    private final RectF f19616z;

    C5084c() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5084c(C2638m c2638m) {
        super(c2638m == null ? new C2638m() : c2638m);
        this.f19615y = new Paint(1);
        m9632x0();
        this.f19616z = new RectF();
    }

    /* renamed from: r0 */
    private void m9638r0(Canvas canvas) {
        if (!m9631y0(getCallback())) {
            canvas.restoreToCount(this.f19614A);
        }
    }

    /* renamed from: s0 */
    private void m9637s0(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (!m9631y0(callback)) {
            m9635u0(canvas);
            return;
        }
        View view = (View) callback;
        if (view.getLayerType() == 2) {
            return;
        }
        view.setLayerType(2, null);
    }

    /* renamed from: u0 */
    private void m9635u0(Canvas canvas) {
        this.f19614A = Build.VERSION.SDK_INT >= 21 ? canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null) : canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
    }

    /* renamed from: x0 */
    private void m9632x0() {
        this.f19615y.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f19615y.setColor(-1);
        this.f19615y.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    /* renamed from: y0 */
    private boolean m9631y0(Drawable.Callback callback) {
        return callback instanceof View;
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        m9637s0(canvas);
        super.draw(canvas);
        canvas.drawRect(this.f19616z, this.f19615y);
        m9638r0(canvas);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q0 */
    public boolean m9639q0() {
        return !this.f19616z.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t0 */
    public void m9636t0() {
        m9634v0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: v0 */
    void m9634v0(float f, float f2, float f3, float f4) {
        RectF rectF = this.f19616z;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w0 */
    public void m9633w0(RectF rectF) {
        m9634v0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
