package com.google.android.exoplayer2.p180ui;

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
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.ui.SubtitleView */
/* loaded from: classes.dex */
public final class SubtitleView extends View implements TextOutput {

    /* renamed from: a */
    public static final float f17910a = 0.0533f;

    /* renamed from: b */
    public static final float f17911b = 0.08f;

    /* renamed from: c */
    private final List<SubtitlePainter> f17912c;

    /* renamed from: d */
    private List<Cue> f17913d;

    /* renamed from: e */
    private int f17914e;

    /* renamed from: f */
    private float f17915f;

    /* renamed from: g */
    private boolean f17916g;

    /* renamed from: h */
    private boolean f17917h;

    /* renamed from: i */
    private CaptionStyleCompat f17918i;

    /* renamed from: j */
    private float f17919j;

    /* renamed from: a */
    private float m20715a(int i, float f, int i2, int i3) {
        switch (i) {
            case 0:
                return f * i3;
            case 1:
                return f * i2;
            case 2:
                return f;
            default:
                return Float.MIN_VALUE;
        }
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17912c = new ArrayList();
        this.f17914e = 0;
        this.f17915f = 0.0533f;
        this.f17916g = true;
        this.f17917h = true;
        this.f17918i = CaptionStyleCompat.f16957g;
        this.f17919j = 0.08f;
    }

    @Override // com.google.android.exoplayer2.text.TextOutput
    /* renamed from: a */
    public void mo20713a(List<Cue> list) {
        setCues(list);
    }

    public void setCues(@Nullable List<Cue> list) {
        if (this.f17913d != list) {
            this.f17913d = list;
            int size = list == null ? 0 : list.size();
            while (this.f17912c.size() < size) {
                this.f17912c.add(new SubtitlePainter(getContext()));
            }
            invalidate();
        }
    }

    /* renamed from: a */
    public void m20716a(int i, float f) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        m20711b(2, TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    /* renamed from: a */
    public void m20718a() {
        setFractionalTextSize(((C2493ab.f18334a < 19 || isInEditMode()) ? 1.0f : getUserCaptionFontScaleV19()) * 0.0533f);
    }

    public void setFractionalTextSize(float f) {
        m20717a(f, false);
    }

    /* renamed from: a */
    public void m20717a(float f, boolean z) {
        m20711b(z ? 1 : 0, f);
    }

    /* renamed from: b */
    private void m20711b(int i, float f) {
        if (this.f17914e != i || this.f17915f != f) {
            this.f17914e = i;
            this.f17915f = f;
            invalidate();
        }
    }

    public void setApplyEmbeddedStyles(boolean z) {
        if (this.f17916g != z || this.f17917h != z) {
            this.f17916g = z;
            this.f17917h = z;
            invalidate();
        }
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        if (this.f17917h != z) {
            this.f17917h = z;
            invalidate();
        }
    }

    /* renamed from: b */
    public void m20712b() {
        setStyle((C2493ab.f18334a < 19 || isInEditMode()) ? CaptionStyleCompat.f16957g : getUserCaptionStyleV19());
    }

    public void setStyle(CaptionStyleCompat captionStyleCompat) {
        if (this.f17918i != captionStyleCompat) {
            this.f17918i = captionStyleCompat;
            invalidate();
        }
    }

    public void setBottomPaddingFraction(float f) {
        if (this.f17919j != f) {
            this.f17919j = f;
            invalidate();
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<Cue> list = this.f17913d;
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
            float a = m20715a(this.f17914e, this.f17915f, i2, i3);
            if (a > 0.0f) {
                while (i < size) {
                    Cue cue = this.f17913d.get(i);
                    this.f17912c.get(i).m20674a(cue, this.f17916g, this.f17917h, this.f17918i, a, m20714a(cue, i2, i3), this.f17919j, canvas, left, paddingTop, right, paddingBottom);
                    i++;
                    paddingBottom = paddingBottom;
                    right = right;
                }
            }
        }
    }

    /* renamed from: a */
    private float m20714a(Cue cue, int i, int i2) {
        if (cue.f16986w == Integer.MIN_VALUE || cue.f16987x == Float.MIN_VALUE) {
            return 0.0f;
        }
        return Math.max(m20715a(cue.f16986w, cue.f16987x, i, i2), 0.0f);
    }

    @TargetApi(19)
    private float getUserCaptionFontScaleV19() {
        return ((CaptioningManager) getContext().getSystemService("captioning")).getFontScale();
    }

    @TargetApi(19)
    private CaptionStyleCompat getUserCaptionStyleV19() {
        return CaptionStyleCompat.m21325a(((CaptioningManager) getContext().getSystemService("captioning")).getUserStyle());
    }
}
