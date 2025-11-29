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

/* compiled from: CutoutDrawable.java */
/* loaded from: classes.dex */
class a extends GradientDrawable {

    /* renamed from: a  reason: collision with root package name */
    private final Paint f6963a = new Paint(1);

    /* renamed from: b  reason: collision with root package name */
    private final RectF f6964b = new RectF();

    /* renamed from: c  reason: collision with root package name */
    private int f6965c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a() {
        c();
    }

    private void c() {
        this.f6963a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f6963a.setColor(-1);
        this.f6963a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return !this.f6964b.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        a(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        b(canvas);
        super.draw(canvas);
        canvas.drawRect(this.f6964b, this.f6963a);
        a(canvas);
    }

    private void b(@NonNull Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (a(callback)) {
            ((View) callback).setLayerType(2, null);
        } else {
            c(canvas);
        }
    }

    void a(float f, float f2, float f3, float f4) {
        RectF rectF = this.f6964b;
        if (f != rectF.left || f2 != rectF.top || f3 != rectF.right || f4 != rectF.bottom) {
            this.f6964b.set(f, f2, f3, f4);
            invalidateSelf();
        }
    }

    private void c(@NonNull Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f6965c = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        } else {
            this.f6965c = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(RectF rectF) {
        a(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    private void a(@NonNull Canvas canvas) {
        if (!a(getCallback())) {
            canvas.restoreToCount(this.f6965c);
        }
    }

    private boolean a(Drawable.Callback callback) {
        return callback instanceof View;
    }
}
