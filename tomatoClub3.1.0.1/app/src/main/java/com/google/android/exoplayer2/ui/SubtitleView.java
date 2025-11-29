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
import com.google.android.exoplayer2.text.a;
import com.google.android.exoplayer2.text.b;
import com.google.android.exoplayer2.text.j;
import com.google.android.exoplayer2.util.a0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class SubtitleView extends View implements j {
    private final List<b> a;
    private List<b> b;
    private int c;
    private float d;
    private boolean e;
    private boolean f;
    private a g;
    private float h;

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
    private a getUserCaptionStyleV19() {
        return a.a(((CaptioningManager) getContext().getSystemService("captioning")).getUserStyle());
    }

    @Override // com.google.android.exoplayer2.text.j
    public void a(List<b> list) {
        setCues(list);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<b> list = this.b;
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
            float a = a(this.c, this.d, i2, i3);
            if (a > 0.0f) {
                while (i < size) {
                    b bVar = this.b.get(i);
                    int i4 = paddingBottom;
                    int i5 = right;
                    this.a.get(i).a(bVar, this.e, this.f, this.g, a, a(bVar, i2, i3), this.h, canvas, left, paddingTop, i5, i4);
                    i++;
                    paddingBottom = i4;
                    right = i5;
                }
            }
        }
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        if (this.f != z) {
            this.f = z;
            invalidate();
        }
    }

    public void setApplyEmbeddedStyles(boolean z) {
        if (this.e != z || this.f != z) {
            this.e = z;
            this.f = z;
            invalidate();
        }
    }

    public void setBottomPaddingFraction(float f) {
        if (this.h != f) {
            this.h = f;
            invalidate();
        }
    }

    public void setCues(@Nullable List<b> list) {
        if (this.b != list) {
            this.b = list;
            int size = list == null ? 0 : list.size();
            while (this.a.size() < size) {
                this.a.add(new b(getContext()));
            }
            invalidate();
        }
    }

    public void setFixedTextSize(int i, float f) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        a(2, TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    public void setFractionalTextSize(float f) {
        setFractionalTextSize(f, false);
    }

    public void setStyle(a aVar) {
        if (this.g != aVar) {
            this.g = aVar;
            invalidate();
        }
    }

    public void setUserDefaultStyle() {
        setStyle((a0.a < 19 || isInEditMode()) ? a.g : getUserCaptionStyleV19());
    }

    public void setUserDefaultTextSize() {
        setFractionalTextSize(((a0.a < 19 || isInEditMode()) ? 1.0f : getUserCaptionFontScaleV19()) * 0.0533f);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
        this.c = 0;
        this.d = 0.0533f;
        this.e = true;
        this.f = true;
        this.g = a.g;
        this.h = 0.08f;
    }

    private void a(int i, float f) {
        if (this.c != i || this.d != f) {
            this.c = i;
            this.d = f;
            invalidate();
        }
    }

    public void setFractionalTextSize(float f, boolean z) {
        a(z ? 1 : 0, f);
    }

    private float a(b bVar, int i, int i2) {
        int i3 = bVar.m;
        if (i3 != Integer.MIN_VALUE) {
            float f = bVar.n;
            if (f != Float.MIN_VALUE) {
                return Math.max(a(i3, f, i, i2), 0.0f);
            }
        }
        return 0.0f;
    }
}
