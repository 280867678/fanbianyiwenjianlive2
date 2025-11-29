package com.github.ybq.android.spinkit;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.qq.ssw6.R;
import tencent.p055b4.C0991a;
import tencent.p055b4.Style;
import tencent.p151e4.Sprite;
import tencent.p183f4.ChasingDots;
import tencent.p183f4.Circle;
import tencent.p183f4.CubeGrid;
import tencent.p183f4.DoubleBounce;
import tencent.p183f4.FadingCircle;
import tencent.p183f4.FoldingCube;
import tencent.p183f4.MultiplePulse;
import tencent.p183f4.MultiplePulseRing;
import tencent.p183f4.Pulse;
import tencent.p183f4.PulseRing;
import tencent.p183f4.RotatingCircle;
import tencent.p183f4.RotatingPlane;
import tencent.p183f4.ThreeBounce;
import tencent.p183f4.WanderingCubes;
import tencent.p183f4.Wave;

/* loaded from: classes.dex */
public class SpinKitView extends ProgressBar {

    /* renamed from: a */
    public Style f1459a;

    /* renamed from: b */
    public int f1460b;

    /* renamed from: c */
    public Sprite f1461c;

    public SpinKitView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i) {
        Sprite fVar;
        super.onScreenStateChanged(i);
        if (i == 0 && (fVar = this.f1461c) != null) {
            fVar.stop();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.f1461c != null && getVisibility() == 0) {
            this.f1461c.start();
        }
    }

    public void setColor(int i) {
        this.f1460b = i;
        Sprite fVar = this.f1461c;
        if (fVar != null) {
            fVar.mo8940e(i);
        }
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable instanceof Sprite) {
            setIndeterminateDrawable((Sprite) drawable);
            return;
        }
        throw new IllegalArgumentException("this d must be instanceof Sprite");
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        if (drawable instanceof Sprite) {
            ((Sprite) drawable).stop();
        }
    }

    public SpinKitView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.SpinKitViewStyle);
    }

    @Override // android.widget.ProgressBar
    public Sprite getIndeterminateDrawable() {
        return this.f1461c;
    }

    public SpinKitView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, R.style.SpinKitView);
        Sprite fVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0991a.f5720a, i, R.style.SpinKitView);
        this.f1459a = Style.values()[obtainStyledAttributes.getInt(1, 0)];
        this.f1460b = obtainStyledAttributes.getColor(0, -1);
        obtainStyledAttributes.recycle();
        switch (this.f1459a.ordinal()) {
            case 0:
                fVar = new RotatingPlane();
                break;
            case 1:
                fVar = new DoubleBounce();
                break;
            case 2:
                fVar = new Wave();
                break;
            case 3:
                fVar = new WanderingCubes();
                break;
            case 4:
                fVar = new Pulse();
                break;
            case 5:
                fVar = new ChasingDots();
                break;
            case 6:
                fVar = new ThreeBounce();
                break;
            case 7:
                fVar = new Circle();
                break;
            case 8:
                fVar = new CubeGrid();
                break;
            case 9:
                fVar = new FadingCircle();
                break;
            case 10:
                fVar = new FoldingCube();
                break;
            case 11:
                fVar = new RotatingCircle();
                break;
            case 12:
                fVar = new MultiplePulse();
                break;
            case 13:
                fVar = new PulseRing();
                break;
            case 14:
                fVar = new MultiplePulseRing();
                break;
            default:
                fVar = null;
                break;
        }
        fVar.mo8940e(this.f1460b);
        setIndeterminateDrawable(fVar);
        setIndeterminate(true);
    }

    public void setIndeterminateDrawable(Sprite fVar) {
        super.setIndeterminateDrawable((Drawable) fVar);
        this.f1461c = fVar;
        if (fVar.mo8941c() == 0) {
            this.f1461c.mo8940e(this.f1460b);
        }
        onSizeChanged(getWidth(), getHeight(), getWidth(), getHeight());
        if (getVisibility() == 0) {
            this.f1461c.start();
        }
    }
}
