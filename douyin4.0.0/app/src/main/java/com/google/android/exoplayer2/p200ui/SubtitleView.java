package com.google.android.exoplayer2.p200ui;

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
import com.google.android.exoplayer2.util.C2855ab;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.ui.SubtitleView */
/* loaded from: classes.dex */
public final class SubtitleView extends View implements TextOutput {

    /* renamed from: a */
    public static final float f19936a = 0.0533f;

    /* renamed from: b */
    public static final float f19937b = 0.08f;

    /* renamed from: c */
    private final List<SubtitlePainter> f19938c;

    /* renamed from: d */
    private List<Cue> f19939d;

    /* renamed from: e */
    private int f19940e;

    /* renamed from: f */
    private float f19941f;

    /* renamed from: g */
    private boolean f19942g;

    /* renamed from: h */
    private boolean f19943h;

    /* renamed from: i */
    private CaptionStyleCompat f19944i;

    /* renamed from: j */
    private float f19945j;

    /* renamed from: a */
    private float m23300a(int i, float f, int i2, int i3) {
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
        this.f19938c = new ArrayList();
        this.f19940e = 0;
        this.f19941f = 0.0533f;
        this.f19942g = true;
        this.f19943h = true;
        this.f19944i = CaptionStyleCompat.f18983g;
        this.f19945j = 0.08f;
    }

    @Override // com.google.android.exoplayer2.text.TextOutput
    /* renamed from: a */
    public void mo23298a(List<Cue> list) {
        setCues(list);
    }

    public void setCues(@Nullable List<Cue> list) {
        if (this.f19939d != list) {
            this.f19939d = list;
            int size = list == null ? 0 : list.size();
            while (this.f19938c.size() < size) {
                this.f19938c.add(new SubtitlePainter(getContext()));
            }
            invalidate();
        }
    }

    /* renamed from: a */
    public void m23301a(int i, float f) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        m23296b(2, TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    /* renamed from: a */
    public void m23303a() {
        setFractionalTextSize(((C2855ab.f20360a < 19 || isInEditMode()) ? 1.0f : getUserCaptionFontScaleV19()) * 0.0533f);
    }

    public void setFractionalTextSize(float f) {
        m23302a(f, false);
    }

    /* renamed from: a */
    public void m23302a(float f, boolean z) {
        m23296b(z ? 1 : 0, f);
    }

    /* renamed from: b */
    private void m23296b(int i, float f) {
        if (this.f19940e != i || this.f19941f != f) {
            this.f19940e = i;
            this.f19941f = f;
            invalidate();
        }
    }

    public void setApplyEmbeddedStyles(boolean z) {
        if (this.f19942g != z || this.f19943h != z) {
            this.f19942g = z;
            this.f19943h = z;
            invalidate();
        }
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        if (this.f19943h != z) {
            this.f19943h = z;
            invalidate();
        }
    }

    /* renamed from: b */
    public void m23297b() {
        setStyle((C2855ab.f20360a < 19 || isInEditMode()) ? CaptionStyleCompat.f18983g : getUserCaptionStyleV19());
    }

    public void setStyle(CaptionStyleCompat captionStyleCompat) {
        if (this.f19944i != captionStyleCompat) {
            this.f19944i = captionStyleCompat;
            invalidate();
        }
    }

    public void setBottomPaddingFraction(float f) {
        if (this.f19945j != f) {
            this.f19945j = f;
            invalidate();
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<Cue> list = this.f19939d;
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
            float a = m23300a(this.f19940e, this.f19941f, i2, i3);
            if (a > 0.0f) {
                while (i < size) {
                    Cue cue = this.f19939d.get(i);
                    this.f19938c.get(i).m23259a(cue, this.f19942g, this.f19943h, this.f19944i, a, m23299a(cue, i2, i3), this.f19945j, canvas, left, paddingTop, right, paddingBottom);
                    i++;
                    paddingBottom = paddingBottom;
                    right = right;
                }
            }
        }
    }

    /* renamed from: a */
    private float m23299a(Cue cue, int i, int i2) {
        if (cue.f19012w == Integer.MIN_VALUE || cue.f19013x == Float.MIN_VALUE) {
            return 0.0f;
        }
        return Math.max(m23300a(cue.f19012w, cue.f19013x, i, i2), 0.0f);
    }

    @TargetApi(19)
    private float getUserCaptionFontScaleV19() {
        return ((CaptioningManager) getContext().getSystemService("captioning")).getFontScale();
    }

    @TargetApi(19)
    private CaptionStyleCompat getUserCaptionStyleV19() {
        return CaptionStyleCompat.m23910a(((CaptioningManager) getContext().getSystemService("captioning")).getUserStyle());
    }
}
