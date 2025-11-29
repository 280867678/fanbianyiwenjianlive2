package com.google.android.exoplayer2.p217ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import com.google.android.exoplayer2.text.AbstractC6667j;
import com.google.android.exoplayer2.text.C6595a;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.ui.SubtitleView */
/* loaded from: classes4.dex */
public final class SubtitleView extends View implements AbstractC6667j {

    /* renamed from: a */
    public static final float f22007a = 0.0533f;

    /* renamed from: b */
    public static final float f22008b = 0.08f;

    /* renamed from: c */
    private final List<C6730f> f22009c;

    /* renamed from: d */
    private List<C6610b> f22010d;

    /* renamed from: e */
    private int f22011e;

    /* renamed from: f */
    private float f22012f;

    /* renamed from: g */
    private boolean f22013g;

    /* renamed from: h */
    private boolean f22014h;

    /* renamed from: i */
    private C6595a f22015i;

    /* renamed from: j */
    private float f22016j;

    /* renamed from: a */
    private float m48191a(int i, float f, int i2, int i3) {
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

    public SubtitleView(Context context) {
        this(context, null);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22009c = new ArrayList();
        this.f22011e = 0;
        this.f22012f = 0.0533f;
        this.f22013g = true;
        this.f22014h = true;
        this.f22015i = C6595a.f21100g;
        this.f22016j = 0.08f;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6667j
    /* renamed from: a */
    public void mo48189a(List<C6610b> list) {
        setCues(list);
    }

    public void setCues(@AbstractC0209ag List<C6610b> list) {
        if (this.f22010d != list) {
            this.f22010d = list;
            int size = list == null ? 0 : list.size();
            while (this.f22009c.size() < size) {
                this.f22009c.add(new C6730f(getContext()));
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
        m48192a(2, TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    public void setUserDefaultTextSize() {
        setFractionalTextSize(((C6812ad.f22479a < 19 || isInEditMode()) ? 1.0f : getUserCaptionFontScaleV19()) * 0.0533f);
    }

    public void setFractionalTextSize(float f) {
        setFractionalTextSize(f, false);
    }

    public void setFractionalTextSize(float f, boolean z) {
        m48192a(z ? 1 : 0, f);
    }

    /* renamed from: a */
    private void m48192a(int i, float f) {
        if (this.f22011e != i || this.f22012f != f) {
            this.f22011e = i;
            this.f22012f = f;
            invalidate();
        }
    }

    public void setApplyEmbeddedStyles(boolean z) {
        if (this.f22013g != z || this.f22014h != z) {
            this.f22013g = z;
            this.f22014h = z;
            invalidate();
        }
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        if (this.f22014h != z) {
            this.f22014h = z;
            invalidate();
        }
    }

    public void setUserDefaultStyle() {
        setStyle((C6812ad.f22479a < 19 || isInEditMode()) ? C6595a.f21100g : getUserCaptionStyleV19());
    }

    public void setStyle(C6595a aVar) {
        if (this.f22015i != aVar) {
            this.f22015i = aVar;
            invalidate();
        }
    }

    public void setBottomPaddingFraction(float f) {
        if (this.f22016j != f) {
            this.f22016j = f;
            invalidate();
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<C6610b> list = this.f22010d;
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
            float a = m48191a(this.f22011e, this.f22012f, i2, i3);
            if (a > 0.0f) {
                while (i < size) {
                    C6610b bVar = this.f22010d.get(i);
                    int i4 = paddingBottom;
                    int i5 = right;
                    this.f22009c.get(i).m48098a(bVar, this.f22013g, this.f22014h, this.f22015i, a, m48190a(bVar, i2, i3), this.f22016j, canvas, left, paddingTop, i5, i4);
                    i++;
                    paddingBottom = i4;
                    right = i5;
                }
            }
        }
    }

    /* renamed from: a */
    private float m48190a(C6610b bVar, int i, int i2) {
        if (bVar.f21354w == Integer.MIN_VALUE || bVar.f21355x == Float.MIN_VALUE) {
            return 0.0f;
        }
        return Math.max(m48191a(bVar.f21354w, bVar.f21355x, i, i2), 0.0f);
    }

    @TargetApi(19)
    private float getUserCaptionFontScaleV19() {
        return ((CaptioningManager) getContext().getSystemService("captioning")).getFontScale();
    }

    @TargetApi(19)
    private C6595a getUserCaptionStyleV19() {
        return C6595a.m48748a(((CaptioningManager) getContext().getSystemService("captioning")).getUserStyle());
    }
}
