package com.google.android.exoplayer2.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import e.j.a.a.s0.a;
import e.j.a.a.s0.b;
import e.j.a.a.s0.j;
import e.j.a.a.u0.e;
import e.j.a.a.w0.i0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class SubtitleView extends View implements j {

    /* renamed from: b  reason: collision with root package name */
    public final List<e> f2603b;

    /* renamed from: c  reason: collision with root package name */
    public List<b> f2604c;

    /* renamed from: d  reason: collision with root package name */
    public int f2605d;

    /* renamed from: e  reason: collision with root package name */
    public float f2606e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2607f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2608g;

    /* renamed from: h  reason: collision with root package name */
    public a f2609h;

    /* renamed from: i  reason: collision with root package name */
    public float f2610i;

    public SubtitleView(Context context) {
        this(context, null);
    }

    @TargetApi(19)
    private float getUserCaptionFontScaleV19() {
        return ((CaptioningManager) getContext().getSystemService("captioning")).getFontScale();
    }

    @TargetApi(19)
    private a getUserCaptionStyleV19() {
        return a.a(((CaptioningManager) getContext().getSystemService("captioning")).getUserStyle());
    }

    public final float a(int i2, float f2, int i3, int i4) {
        float f3;
        if (i2 == 0) {
            f3 = i4;
        } else if (i2 == 1) {
            f3 = i3;
        } else if (i2 != 2) {
            return Float.MIN_VALUE;
        } else {
            return f2;
        }
        return f2 * f3;
    }

    public final void a(int i2, float f2) {
        if (this.f2605d != i2 || this.f2606e != f2) {
            this.f2605d = i2;
            this.f2606e = f2;
            invalidate();
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<b> list = this.f2604c;
        int i2 = 0;
        int size = list == null ? 0 : list.size();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom > paddingTop && width > paddingLeft) {
            int i3 = paddingBottom - paddingTop;
            float a2 = a(this.f2605d, this.f2606e, height, i3);
            if (a2 > 0.0f) {
                while (i2 < size) {
                    b bVar = this.f2604c.get(i2);
                    this.f2603b.get(i2).a(bVar, this.f2607f, this.f2608g, this.f2609h, a2, a(bVar, height, i3), this.f2610i, canvas, paddingLeft, paddingTop, width, paddingBottom);
                    i2++;
                    i3 = i3;
                    paddingBottom = paddingBottom;
                    width = width;
                    paddingLeft = paddingLeft;
                }
            }
        }
    }

    @Override // e.j.a.a.s0.j
    public void onCues(List<b> list) {
        setCues(list);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        if (this.f2608g != z) {
            this.f2608g = z;
            invalidate();
        }
    }

    public void setApplyEmbeddedStyles(boolean z) {
        if (this.f2607f != z || this.f2608g != z) {
            this.f2607f = z;
            this.f2608g = z;
            invalidate();
        }
    }

    public void setBottomPaddingFraction(float f2) {
        if (this.f2610i != f2) {
            this.f2610i = f2;
            invalidate();
        }
    }

    public void setCues(@Nullable List<b> list) {
        if (this.f2604c != list) {
            this.f2604c = list;
            int size = list == null ? 0 : list.size();
            while (this.f2603b.size() < size) {
                this.f2603b.add(new e(getContext()));
            }
            invalidate();
        }
    }

    public void setFixedTextSize(int i2, float f2) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        a(2, TypedValue.applyDimension(i2, f2, resources.getDisplayMetrics()));
    }

    public void setFractionalTextSize(float f2) {
        setFractionalTextSize(f2, false);
    }

    public void setStyle(a aVar) {
        if (this.f2609h != aVar) {
            this.f2609h = aVar;
            invalidate();
        }
    }

    public void setUserDefaultStyle() {
        setStyle((i0.f10860a < 19 || !a() || isInEditMode()) ? a.f10376g : getUserCaptionStyleV19());
    }

    public void setUserDefaultTextSize() {
        setFractionalTextSize(((i0.f10860a < 19 || isInEditMode()) ? 1.0f : getUserCaptionFontScaleV19()) * 0.0533f);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2603b = new ArrayList();
        this.f2605d = 0;
        this.f2606e = 0.0533f;
        this.f2607f = true;
        this.f2608g = true;
        this.f2609h = a.f10376g;
        this.f2610i = 0.08f;
    }

    public void setFractionalTextSize(float f2, boolean z) {
        a(z ? 1 : 0, f2);
    }

    public final float a(b bVar, int i2, int i3) {
        int i4 = bVar.n;
        if (i4 != Integer.MIN_VALUE) {
            float f2 = bVar.o;
            if (f2 != Float.MIN_VALUE) {
                return Math.max(a(i4, f2, i2, i3), 0.0f);
            }
        }
        return 0.0f;
    }

    @TargetApi(19)
    public final boolean a() {
        return ((CaptioningManager) getContext().getSystemService("captioning")).isEnabled();
    }
}
