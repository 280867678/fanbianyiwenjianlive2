package com.google.android.exoplayer2.p013ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import java.util.ArrayList;
import java.util.List;
import p067e.p170j.p171a.p172a.p205s0.CaptionStyleCompat;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.TextOutput;
import p067e.p170j.p171a.p172a.p215u0.SubtitlePainter;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: com.google.android.exoplayer2.ui.SubtitleView */
/* loaded from: classes.dex */
public final class SubtitleView extends View implements TextOutput {

    /* renamed from: b */
    public final List<SubtitlePainter> f3702b;

    /* renamed from: c */
    public List<Cue> f3703c;

    /* renamed from: d */
    public int f3704d;

    /* renamed from: e */
    public float f3705e;

    /* renamed from: f */
    public boolean f3706f;

    /* renamed from: g */
    public boolean f3707g;

    /* renamed from: h */
    public CaptionStyleCompat f3708h;

    /* renamed from: i */
    public float f3709i;

    public SubtitleView(Context context) {
        this(context, null);
    }

    @TargetApi(19)
    private float getUserCaptionFontScaleV19() {
        return ((CaptioningManager) getContext().getSystemService("captioning")).getFontScale();
    }

    @TargetApi(19)
    private CaptionStyleCompat getUserCaptionStyleV19() {
        return CaptionStyleCompat.m6974a(((CaptioningManager) getContext().getSystemService("captioning")).getUserStyle());
    }

    /* renamed from: a */
    public final float m18920a(int i, float f, int i2, int i3) {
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

    /* renamed from: a */
    public final void m18921a(int i, float f) {
        if (this.f3704d != i || this.f3705e != f) {
            this.f3704d = i;
            this.f3705e = f;
            invalidate();
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<Cue> list = this.f3703c;
        int i = 0;
        int size = list == null ? 0 : list.size();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom > paddingTop && width > paddingLeft) {
            int i2 = paddingBottom - paddingTop;
            float a = m18920a(this.f3704d, this.f3705e, height, i2);
            if (a > 0.0f) {
                while (i < size) {
                    Cue bVar = this.f3703c.get(i);
                    this.f3702b.get(i).m6616a(bVar, this.f3706f, this.f3707g, this.f3708h, a, m18919a(bVar, height, i2), this.f3709i, canvas, paddingLeft, paddingTop, width, paddingBottom);
                    i++;
                    i2 = i2;
                    paddingBottom = paddingBottom;
                    width = width;
                    paddingLeft = paddingLeft;
                }
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.TextOutput
    public void onCues(List<Cue> list) {
        setCues(list);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        if (this.f3707g != z) {
            this.f3707g = z;
            invalidate();
        }
    }

    public void setApplyEmbeddedStyles(boolean z) {
        if (this.f3706f != z || this.f3707g != z) {
            this.f3706f = z;
            this.f3707g = z;
            invalidate();
        }
    }

    public void setBottomPaddingFraction(float f) {
        if (this.f3709i != f) {
            this.f3709i = f;
            invalidate();
        }
    }

    public void setCues(@Nullable List<Cue> list) {
        if (this.f3703c != list) {
            this.f3703c = list;
            int size = list == null ? 0 : list.size();
            while (this.f3702b.size() < size) {
                this.f3702b.add(new SubtitlePainter(getContext()));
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
        m18921a(2, TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    public void setFractionalTextSize(float f) {
        setFractionalTextSize(f, false);
    }

    public void setStyle(CaptionStyleCompat aVar) {
        if (this.f3708h != aVar) {
            this.f3708h = aVar;
            invalidate();
        }
    }

    public void setUserDefaultStyle() {
        setStyle((C4643i0.f16423a < 19 || !m18922a() || isInEditMode()) ? CaptionStyleCompat.f15725g : getUserCaptionStyleV19());
    }

    public void setUserDefaultTextSize() {
        setFractionalTextSize(((C4643i0.f16423a < 19 || isInEditMode()) ? 1.0f : getUserCaptionFontScaleV19()) * 0.0533f);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3702b = new ArrayList();
        this.f3704d = 0;
        this.f3705e = 0.0533f;
        this.f3706f = true;
        this.f3707g = true;
        this.f3708h = CaptionStyleCompat.f15725g;
        this.f3709i = 0.08f;
    }

    public void setFractionalTextSize(float f, boolean z) {
        m18921a(z ? 1 : 0, f);
    }

    /* renamed from: a */
    public final float m18919a(Cue bVar, int i, int i2) {
        int i3 = bVar.f15744n;
        if (i3 != Integer.MIN_VALUE) {
            float f = bVar.f15745o;
            if (f != Float.MIN_VALUE) {
                return Math.max(m18920a(i3, f, i, i2), 0.0f);
            }
        }
        return 0.0f;
    }

    @TargetApi(19)
    /* renamed from: a */
    public final boolean m18922a() {
        return ((CaptioningManager) getContext().getSystemService("captioning")).isEnabled();
    }
}
