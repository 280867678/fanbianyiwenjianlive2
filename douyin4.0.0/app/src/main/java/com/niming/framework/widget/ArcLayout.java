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
    private ArcLayoutSettings f28786a;

    /* renamed from: b */
    private int f28787b = 0;

    /* renamed from: c */
    private int f28788c = 0;

    /* renamed from: d */
    private Path f28789d = new Path();

    public ArcLayout(Context context) {
        super(context);
        m11762a(context, null);
    }

    public ArcLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m11762a(context, attributeSet);
    }

    /* renamed from: a */
    public void m11762a(Context context, AttributeSet attributeSet) {
        this.f28786a = new ArcLayoutSettings(context, attributeSet);
        this.f28786a.m11723a(ViewCompat.m39102P(this));
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    /* renamed from: a */
    private Path m11763a() {
        Path path = new Path();
        float c = this.f28786a.m11720c();
        switch (this.f28786a.m11719d()) {
            case 0:
                if (!this.f28786a.m11721b()) {
                    path.moveTo(0.0f, 0.0f);
                    path.lineTo(0.0f, this.f28787b - c);
                    int i = this.f28788c;
                    int i2 = this.f28787b;
                    path.quadTo(i / 2, i2 + c, i, i2 - c);
                    path.lineTo(this.f28788c, 0.0f);
                    path.close();
                    break;
                } else {
                    path.moveTo(0.0f, 0.0f);
                    path.lineTo(0.0f, this.f28787b);
                    int i3 = this.f28788c;
                    int i4 = this.f28787b;
                    path.quadTo(i3 / 2, i4 - (c * 2.0f), i3, i4);
                    path.lineTo(this.f28788c, 0.0f);
                    path.close();
                    break;
                }
            case 1:
                if (!this.f28786a.m11721b()) {
                    path.moveTo(0.0f, c);
                    int i5 = this.f28788c;
                    path.quadTo(i5 / 2, -c, i5, c);
                    path.lineTo(this.f28788c, this.f28787b);
                    path.lineTo(0.0f, this.f28787b);
                    path.close();
                    break;
                } else {
                    path.moveTo(0.0f, this.f28787b);
                    path.lineTo(0.0f, 0.0f);
                    int i6 = this.f28788c;
                    path.quadTo(i6 / 2, c * 2.0f, i6, 0.0f);
                    path.lineTo(this.f28788c, this.f28787b);
                    path.close();
                    break;
                }
            case 2:
                if (!this.f28786a.m11721b()) {
                    path.moveTo(this.f28788c, 0.0f);
                    path.lineTo(c, 0.0f);
                    int i7 = this.f28787b;
                    path.quadTo(-c, i7 / 2, c, i7);
                    path.lineTo(this.f28788c, this.f28787b);
                    path.close();
                    break;
                } else {
                    path.moveTo(this.f28788c, 0.0f);
                    path.lineTo(0.0f, 0.0f);
                    int i8 = this.f28787b;
                    path.quadTo(c * 2.0f, i8 / 2, 0.0f, i8);
                    path.lineTo(this.f28788c, this.f28787b);
                    path.close();
                    break;
                }
            case 3:
                if (!this.f28786a.m11721b()) {
                    path.moveTo(0.0f, 0.0f);
                    path.lineTo(this.f28788c - c, 0.0f);
                    int i9 = this.f28788c;
                    int i10 = this.f28787b;
                    path.quadTo(i9 + c, i10 / 2, i9 - c, i10);
                    path.lineTo(0.0f, this.f28787b);
                    path.close();
                    break;
                } else {
                    path.moveTo(0.0f, 0.0f);
                    path.lineTo(this.f28788c, 0.0f);
                    int i11 = this.f28788c;
                    float f = i11 - (c * 2.0f);
                    int i12 = this.f28787b;
                    path.quadTo(f, i12 / 2, i11, i12);
                    path.lineTo(0.0f, this.f28787b);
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
            m11760b();
        }
    }

    /* renamed from: b */
    private void m11760b() {
        if (this.f28786a != null) {
            this.f28787b = getMeasuredHeight();
            this.f28788c = getMeasuredWidth();
            if (this.f28788c > 0 && this.f28787b > 0) {
                this.f28789d = m11763a();
                ViewCompat.m38961m(this, this.f28786a.m11724a());
                if (Build.VERSION.SDK_INT >= 21 && !this.f28786a.m11721b()) {
                    ViewCompat.m38961m(this, this.f28786a.m11724a());
                    setOutlineProvider(new ViewOutlineProvider() { // from class: com.niming.framework.widget.ArcLayout.1
                        @Override // android.view.ViewOutlineProvider
                        @RequiresApi(api = 21)
                        public void getOutline(View view, Outline outline) {
                            outline.setConvexPath(ArcLayout.this.f28789d);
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
        canvas.drawPath(this.f28789d, paint);
        canvas.restoreToCount(saveLayer);
        paint.setXfermode(null);
    }
}
