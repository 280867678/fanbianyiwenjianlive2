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
/* loaded from: classes.dex */
class CutoutDrawable extends GradientDrawable {

    /* renamed from: a */
    private final Paint f22768a = new Paint(1);

    /* renamed from: b */
    private final RectF f22769b = new RectF();

    /* renamed from: c */
    private int f22770c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CutoutDrawable() {
        m14382c();
    }

    /* renamed from: c */
    private void m14382c() {
        this.f22768a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f22768a.setColor(-1);
        this.f22768a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m14389a() {
        return !this.f22769b.isEmpty();
    }

    /* renamed from: a */
    void m14388a(float f, float f2, float f3, float f4) {
        if (f != this.f22769b.left || f2 != this.f22769b.top || f3 != this.f22769b.right || f4 != this.f22769b.bottom) {
            this.f22769b.set(f, f2, f3, f4);
            invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14386a(RectF rectF) {
        m14388a(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14384b() {
        m14388a(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        m14387a(canvas);
        super.draw(canvas);
        canvas.drawRect(this.f22769b, this.f22768a);
        m14381c(canvas);
    }

    /* renamed from: a */
    private void m14387a(@NonNull Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (m14385a(callback)) {
            ((View) callback).setLayerType(2, null);
        } else {
            m14383b(canvas);
        }
    }

    /* renamed from: b */
    private void m14383b(@NonNull Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f22770c = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        } else {
            this.f22770c = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
        }
    }

    /* renamed from: c */
    private void m14381c(@NonNull Canvas canvas) {
        if (!m14385a(getCallback())) {
            canvas.restoreToCount(this.f22770c);
        }
    }

    /* renamed from: a */
    private boolean m14385a(Drawable.Callback callback) {
        return callback instanceof View;
    }
}
