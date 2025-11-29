package com.google.android.exoplayer2.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.CaptionStyleCompat;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.h;
import com.google.android.exoplayer2.util.b0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class SubtitleView extends View implements h {
    public static final float w0 = 0.0533f;
    public static final float x0 = 0.08f;
    private final List<e> o0;
    private List<Cue> p0;
    private int q0;
    private float r0;
    private boolean s0;
    private boolean t0;
    private CaptionStyleCompat u0;
    private float v0;

    public SubtitleView(Context context) {
        this(context, null);
    }

    private float a(int i, float f, int i2, int i3) {
        float f2;
        if (i == 0) {
            f2 = i3;
        } else if (i == 1) {
            f2 = i2;
        } else if (i != 2) {
            return Float.MIN_VALUE;
        } else {
            return f;
        }
        return f * f2;
    }

    @TargetApi(19)
    private float getUserCaptionFontScaleV19() {
        return ((CaptioningManager) getContext().getSystemService("captioning")).getFontScale();
    }

    @TargetApi(19)
    private CaptionStyleCompat getUserCaptionStyleV19() {
        return CaptionStyleCompat.a(((CaptioningManager) getContext().getSystemService("captioning")).getUserStyle());
    }

    @Override // com.google.android.exoplayer2.text.h
    public void a(List<Cue> list) {
        setCues(list);
    }

    public void b() {
        setFractionalTextSize(((b0.f5637a < 19 || isInEditMode()) ? 1.0f : getUserCaptionFontScaleV19()) * 0.0533f);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<Cue> list = this.p0;
        int i = 0;
        int size = list == null ? 0 : list.size();
        int top2 = getTop();
        int bottom = getBottom();
        int left = getLeft() + getPaddingLeft();
        int paddingTop = getPaddingTop() + top2;
        int right = getRight() - getPaddingRight();
        int paddingBottom = bottom - getPaddingBottom();
        if (paddingBottom > paddingTop && right > left) {
            int i2 = bottom - top2;
            int i3 = paddingBottom - paddingTop;
            float a2 = a(this.q0, this.r0, i2, i3);
            if (a2 > 0.0f) {
                while (i < size) {
                    Cue cue = this.p0.get(i);
                    this.o0.get(i).a(cue, this.s0, this.t0, this.u0, a2, a(cue, i2, i3), this.v0, canvas, left, paddingTop, right, paddingBottom);
                    i++;
                    paddingBottom = paddingBottom;
                    right = right;
                }
            }
        }
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        if (this.t0 != z) {
            this.t0 = z;
            invalidate();
        }
    }

    public void setApplyEmbeddedStyles(boolean z) {
        if (this.s0 != z || this.t0 != z) {
            this.s0 = z;
            this.t0 = z;
            invalidate();
        }
    }

    public void setBottomPaddingFraction(float f) {
        if (this.v0 != f) {
            this.v0 = f;
            invalidate();
        }
    }

    public void setCues(@Nullable List<Cue> list) {
        if (this.p0 != list) {
            this.p0 = list;
            int size = list == null ? 0 : list.size();
            while (this.o0.size() < size) {
                this.o0.add(new e(getContext()));
            }
            invalidate();
        }
    }

    public void setFractionalTextSize(float f) {
        a(f, false);
    }

    public void setStyle(CaptionStyleCompat captionStyleCompat) {
        if (this.u0 != captionStyleCompat) {
            this.u0 = captionStyleCompat;
            invalidate();
        }
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0 = new ArrayList();
        this.q0 = 0;
        this.r0 = 0.0533f;
        this.s0 = true;
        this.t0 = true;
        this.u0 = CaptionStyleCompat.m;
        this.v0 = 0.08f;
    }

    public void a(int i, float f) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        b(2, TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    private void b(int i, float f) {
        if (this.q0 != i || this.r0 != f) {
            this.q0 = i;
            this.r0 = f;
            invalidate();
        }
    }

    public void a(float f, boolean z) {
        b(z ? 1 : 0, f);
    }

    public void a() {
        setStyle((b0.f5637a < 19 || isInEditMode()) ? CaptionStyleCompat.m : getUserCaptionStyleV19());
    }

    private float a(Cue cue, int i, int i2) {
        int i3 = cue.A0;
        if (i3 != Integer.MIN_VALUE) {
            float f = cue.B0;
            if (f != Float.MIN_VALUE) {
                return Math.max(a(i3, f, i, i2), 0.0f);
            }
        }
        return 0.0f;
    }
}
