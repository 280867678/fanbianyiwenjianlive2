package com.niming.framework.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;

/* loaded from: classes2.dex */
public class ArcLayout extends FrameLayout {
    private com.niming.framework.widget.a o0;
    private int p0 = 0;
    private int q0 = 0;
    private Path r0 = new Path();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        @RequiresApi(api = 21)
        public void getOutline(View view, Outline outline) {
            outline.setConvexPath(ArcLayout.this.r0);
        }
    }

    public ArcLayout(Context context) {
        super(context);
        a(context, null);
    }

    private Path b() {
        Path path = new Path();
        float a2 = this.o0.a();
        int c2 = this.o0.c();
        if (c2 != 0) {
            if (c2 != 1) {
                if (c2 != 2) {
                    if (c2 == 3) {
                        if (this.o0.d()) {
                            path.moveTo(0.0f, 0.0f);
                            path.lineTo(this.q0, 0.0f);
                            int i = this.q0;
                            float f = i - (a2 * 2.0f);
                            int i2 = this.p0;
                            path.quadTo(f, i2 / 2, i, i2);
                            path.lineTo(0.0f, this.p0);
                            path.close();
                        } else {
                            path.moveTo(0.0f, 0.0f);
                            path.lineTo(this.q0 - a2, 0.0f);
                            int i3 = this.q0;
                            int i4 = this.p0;
                            path.quadTo(i3 + a2, i4 / 2, i3 - a2, i4);
                            path.lineTo(0.0f, this.p0);
                            path.close();
                        }
                    }
                } else if (this.o0.d()) {
                    path.moveTo(this.q0, 0.0f);
                    path.lineTo(0.0f, 0.0f);
                    int i5 = this.p0;
                    path.quadTo(a2 * 2.0f, i5 / 2, 0.0f, i5);
                    path.lineTo(this.q0, this.p0);
                    path.close();
                } else {
                    path.moveTo(this.q0, 0.0f);
                    path.lineTo(a2, 0.0f);
                    int i6 = this.p0;
                    path.quadTo(-a2, i6 / 2, a2, i6);
                    path.lineTo(this.q0, this.p0);
                    path.close();
                }
            } else if (this.o0.d()) {
                path.moveTo(0.0f, this.p0);
                path.lineTo(0.0f, 0.0f);
                int i7 = this.q0;
                path.quadTo(i7 / 2, a2 * 2.0f, i7, 0.0f);
                path.lineTo(this.q0, this.p0);
                path.close();
            } else {
                path.moveTo(0.0f, a2);
                int i8 = this.q0;
                path.quadTo(i8 / 2, -a2, i8, a2);
                path.lineTo(this.q0, this.p0);
                path.lineTo(0.0f, this.p0);
                path.close();
            }
        } else if (this.o0.d()) {
            path.moveTo(0.0f, 0.0f);
            path.lineTo(0.0f, this.p0);
            int i9 = this.q0;
            int i10 = this.p0;
            path.quadTo(i9 / 2, i10 - (a2 * 2.0f), i9, i10);
            path.lineTo(this.q0, 0.0f);
            path.close();
        } else {
            path.moveTo(0.0f, 0.0f);
            path.lineTo(0.0f, this.p0 - a2);
            int i11 = this.q0;
            int i12 = this.p0;
            path.quadTo(i11 / 2, i12 + a2, i11, i12 - a2);
            path.lineTo(this.q0, 0.0f);
            path.close();
        }
        return path;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        super.dispatchDraw(canvas);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY));
        canvas.drawPath(this.r0, paint);
        canvas.restoreToCount(saveLayer);
        paint.setXfermode(null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            a();
        }
    }

    public void a(Context context, AttributeSet attributeSet) {
        this.o0 = new com.niming.framework.widget.a(context, attributeSet);
        this.o0.a(ViewCompat.s(this));
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    public ArcLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    private void a() {
        if (this.o0 != null) {
            this.p0 = getMeasuredHeight();
            this.q0 = getMeasuredWidth();
            if (this.q0 > 0 && this.p0 > 0) {
                this.r0 = b();
                ViewCompat.b(this, this.o0.b());
                if (Build.VERSION.SDK_INT >= 21 && !this.o0.d()) {
                    ViewCompat.b(this, this.o0.b());
                    setOutlineProvider(new a());
                }
            }
        }
    }
}
