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

    /* renamed from: a */
    private ArcLayoutSettings f26576a;

    /* renamed from: b */
    private int f26577b = 0;

    /* renamed from: c */
    private int f26578c = 0;

    /* renamed from: d */
    private Path f26579d = new Path();

    public ArcLayout(Context context) {
        super(context);
        m9382a(context, null);
    }

    public ArcLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m9382a(context, attributeSet);
    }

    /* renamed from: a */
    public void m9382a(Context context, AttributeSet attributeSet) {
        this.f26576a = new ArcLayoutSettings(context, attributeSet);
        this.f26576a.m9343a(ViewCompat.m35334P(this));
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    /* renamed from: a */
    private Path m9383a() {
        Path path = new Path();
        float c = this.f26576a.m9340c();
        switch (this.f26576a.m9339d()) {
            case 0:
                if (!this.f26576a.m9341b()) {
                    path.moveTo(0.0f, 0.0f);
                    path.lineTo(0.0f, this.f26577b - c);
                    int i = this.f26578c;
                    int i2 = this.f26577b;
                    path.quadTo(i / 2, i2 + c, i, i2 - c);
                    path.lineTo(this.f26578c, 0.0f);
                    path.close();
                    break;
                } else {
                    path.moveTo(0.0f, 0.0f);
                    path.lineTo(0.0f, this.f26577b);
                    int i3 = this.f26578c;
                    int i4 = this.f26577b;
                    path.quadTo(i3 / 2, i4 - (c * 2.0f), i3, i4);
                    path.lineTo(this.f26578c, 0.0f);
                    path.close();
                    break;
                }
            case 1:
                if (!this.f26576a.m9341b()) {
                    path.moveTo(0.0f, c);
                    int i5 = this.f26578c;
                    path.quadTo(i5 / 2, -c, i5, c);
                    path.lineTo(this.f26578c, this.f26577b);
                    path.lineTo(0.0f, this.f26577b);
                    path.close();
                    break;
                } else {
                    path.moveTo(0.0f, this.f26577b);
                    path.lineTo(0.0f, 0.0f);
                    int i6 = this.f26578c;
                    path.quadTo(i6 / 2, c * 2.0f, i6, 0.0f);
                    path.lineTo(this.f26578c, this.f26577b);
                    path.close();
                    break;
                }
            case 2:
                if (!this.f26576a.m9341b()) {
                    path.moveTo(this.f26578c, 0.0f);
                    path.lineTo(c, 0.0f);
                    int i7 = this.f26577b;
                    path.quadTo(-c, i7 / 2, c, i7);
                    path.lineTo(this.f26578c, this.f26577b);
                    path.close();
                    break;
                } else {
                    path.moveTo(this.f26578c, 0.0f);
                    path.lineTo(0.0f, 0.0f);
                    int i8 = this.f26577b;
                    path.quadTo(c * 2.0f, i8 / 2, 0.0f, i8);
                    path.lineTo(this.f26578c, this.f26577b);
                    path.close();
                    break;
                }
            case 3:
                if (!this.f26576a.m9341b()) {
                    path.moveTo(0.0f, 0.0f);
                    path.lineTo(this.f26578c - c, 0.0f);
                    int i9 = this.f26578c;
                    int i10 = this.f26577b;
                    path.quadTo(i9 + c, i10 / 2, i9 - c, i10);
                    path.lineTo(0.0f, this.f26577b);
                    path.close();
                    break;
                } else {
                    path.moveTo(0.0f, 0.0f);
                    path.lineTo(this.f26578c, 0.0f);
                    int i11 = this.f26578c;
                    float f = i11 - (c * 2.0f);
                    int i12 = this.f26577b;
                    path.quadTo(f, i12 / 2, i11, i12);
                    path.lineTo(0.0f, this.f26577b);
                    path.close();
                    break;
                }
        }
        return path;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m9380b();
        }
    }

    /* renamed from: b */
    private void m9380b() {
        if (this.f26576a != null) {
            this.f26577b = getMeasuredHeight();
            this.f26578c = getMeasuredWidth();
            if (this.f26578c > 0 && this.f26577b > 0) {
                this.f26579d = m9383a();
                ViewCompat.m35199m(this, this.f26576a.m9344a());
                if (Build.VERSION.SDK_INT >= 21 && !this.f26576a.m9341b()) {
                    ViewCompat.m35199m(this, this.f26576a.m9344a());
                    setOutlineProvider(new ViewOutlineProvider() { // from class: com.niming.framework.widget.ArcLayout.1
                        @Override // android.view.ViewOutlineProvider
                        @RequiresApi(api = 21)
                        public void getOutline(View view, Outline outline) {
                            outline.setConvexPath(ArcLayout.this.f26579d);
                        }
                    });
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        super.dispatchDraw(canvas);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY));
        canvas.drawPath(this.f26579d, paint);
        canvas.restoreToCount(saveLayer);
        paint.setXfermode(null);
    }
}
