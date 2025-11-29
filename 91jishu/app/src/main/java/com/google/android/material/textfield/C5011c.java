package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* renamed from: com.google.android.material.textfield.c */
/* loaded from: classes.dex */
class C5011c extends C2606h {

    /* renamed from: A */
    private int f19441A;

    /* renamed from: y */
    private final Paint f19442y;

    /* renamed from: z */
    private final RectF f19443z;

    C5011c() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5011c(C2614m c2614m) {
        super(c2614m == null ? new C2614m() : c2614m);
        this.f19442y = new Paint(1);
        m8722x0();
        this.f19443z = new RectF();
    }

    /* renamed from: r0 */
    private void m8728r0(Canvas canvas) {
        if (!m8721y0(getCallback())) {
            canvas.restoreToCount(this.f19441A);
        }
    }

    /* renamed from: s0 */
    private void m8727s0(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (!m8721y0(callback)) {
            m8725u0(canvas);
            return;
        }
        View view = (View) callback;
        if (view.getLayerType() == 2) {
            return;
        }
        view.setLayerType(2, null);
    }

    /* renamed from: u0 */
    private void m8725u0(Canvas canvas) {
        this.f19441A = Build.VERSION.SDK_INT >= 21 ? canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null) : canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
    }

    /* renamed from: x0 */
    private void m8722x0() {
        this.f19442y.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f19442y.setColor(-1);
        this.f19442y.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    /* renamed from: y0 */
    private boolean m8721y0(Drawable.Callback callback) {
        return callback instanceof View;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        m8727s0(canvas);
        super.draw(canvas);
        canvas.drawRect(this.f19443z, this.f19442y);
        m8728r0(canvas);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q0 */
    public boolean m8729q0() {
        return !this.f19443z.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t0 */
    public void m8726t0() {
        m8724v0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: v0 */
    void m8724v0(float f, float f2, float f3, float f4) {
        RectF rectF = this.f19443z;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w0 */
    public void m8723w0(RectF rectF) {
        m8724v0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
