package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;

/* renamed from: com.google.android.material.textfield.a */
/* loaded from: classes2.dex */
class CutoutDrawable extends GradientDrawable {

    /* renamed from: a */
    private final Paint f24794a = new Paint(1);

    /* renamed from: b */
    private final RectF f24795b = new RectF();

    /* renamed from: c */
    private int f24796c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CutoutDrawable() {
        m16967c();
    }

    /* renamed from: c */
    private void m16967c() {
        this.f24794a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f24794a.setColor(-1);
        this.f24794a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m16974a() {
        return !this.f24795b.isEmpty();
    }

    /* renamed from: a */
    void m16973a(float f, float f2, float f3, float f4) {
        if (f != this.f24795b.left || f2 != this.f24795b.top || f3 != this.f24795b.right || f4 != this.f24795b.bottom) {
            this.f24795b.set(f, f2, f3, f4);
            invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m16971a(RectF rectF) {
        m16973a(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m16969b() {
        m16973a(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        m16972a(canvas);
        super.draw(canvas);
        canvas.drawRect(this.f24795b, this.f24794a);
        m16966c(canvas);
    }

    /* renamed from: a */
    private void m16972a(@NonNull Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (m16970a(callback)) {
            ((View) callback).setLayerType(2, null);
        } else {
            m16968b(canvas);
        }
    }

    /* renamed from: b */
    private void m16968b(@NonNull Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f24796c = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        } else {
            this.f24796c = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
        }
    }

    /* renamed from: c */
    private void m16966c(@NonNull Canvas canvas) {
        if (!m16970a(getCallback())) {
            canvas.restoreToCount(this.f24796c);
        }
    }

    /* renamed from: a */
    private boolean m16970a(Drawable.Callback callback) {
        return callback instanceof View;
    }
}
