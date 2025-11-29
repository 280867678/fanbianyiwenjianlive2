package com.google.android.exoplayer2.p002ui;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p340k6.Cue;
import tencent.p340k6.TextOutput;
import tencent.p681v6.C5809b0;
import tencent.p681v6.C5817h0;
import tencent.p681v6.C5841p0;
import tencent.p681v6.CanvasSubtitleOutput;
import tencent.p681v6.CaptionStyleCompat;
import tencent.p774y6.C6958m0;

/* renamed from: com.google.android.exoplayer2.ui.SubtitleView */
/* loaded from: classes.dex */
public final class SubtitleView extends FrameLayout implements TextOutput {

    /* renamed from: a */
    public List<Cue> f1839a;

    /* renamed from: b */
    public CaptionStyleCompat f1840b;

    /* renamed from: c */
    public int f1841c;

    /* renamed from: d */
    public float f1842d;

    /* renamed from: e */
    public float f1843e;

    /* renamed from: f */
    public boolean f1844f;

    /* renamed from: g */
    public boolean f1845g;

    /* renamed from: h */
    public int f1846h;

    /* renamed from: i */
    public AbstractC0326a f1847i;

    /* renamed from: j */
    public View f1848j;

    /* renamed from: com.google.android.exoplayer2.ui.SubtitleView$a */
    /* loaded from: classes.dex */
    public interface AbstractC0326a {
        /* renamed from: a */
        void mo2388a(List<Cue> list, CaptionStyleCompat f0Var, float f, int i, float f2);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    private List<Cue> getCuesWithStylingPreferencesApplied() {
        if (this.f1844f && this.f1845g) {
            return this.f1839a;
        }
        ArrayList arrayList = new ArrayList(this.f1839a.size());
        for (int i = 0; i < this.f1839a.size(); i++) {
            Cue.C2844b a = this.f1839a.get(i).m7457a();
            if (!this.f1844f) {
                a.f12594n = false;
                CharSequence charSequence = a.f12581a;
                if (charSequence instanceof Spanned) {
                    if (!(charSequence instanceof Spannable)) {
                        a.f12581a = SpannableString.valueOf(charSequence);
                    }
                    CharSequence charSequence2 = a.f12581a;
                    Objects.requireNonNull(charSequence2);
                    C5817h0.m2468c0((Spannable) charSequence2, C5809b0.f22337a);
                }
                C5817h0.m2471b0(a);
            } else if (!this.f1845g) {
                C5817h0.m2471b0(a);
            }
            arrayList.add(a.m7456a());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (C6958m0.f26345a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private CaptionStyleCompat getUserCaptionStyle() {
        int i = C6958m0.f26345a;
        if (i < 19 || isInEditMode()) {
            return CaptionStyleCompat.f22349g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        if (captioningManager == null || !captioningManager.isEnabled()) {
            return CaptionStyleCompat.f22349g;
        }
        CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
        if (i < 21) {
            return new CaptionStyleCompat(userStyle.foregroundColor, userStyle.backgroundColor, 0, userStyle.edgeType, userStyle.edgeColor, userStyle.getTypeface());
        }
        int i2 = -1;
        int i3 = userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1;
        int i4 = userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216;
        int i5 = 0;
        int i6 = userStyle.hasWindowColor() ? userStyle.windowColor : 0;
        if (userStyle.hasEdgeType()) {
            i5 = userStyle.edgeType;
        }
        int i7 = i5;
        if (userStyle.hasEdgeColor()) {
            i2 = userStyle.edgeColor;
        }
        return new CaptionStyleCompat(i3, i4, i6, i7, i2, userStyle.getTypeface());
    }

    private <T extends View & AbstractC0326a> void setView(T t) {
        removeView(this.f1848j);
        View view = this.f1848j;
        if (view instanceof C5841p0) {
            ((C5841p0) view).f22458b.destroy();
        }
        this.f1848j = t;
        this.f1847i = t;
        addView(t);
    }

    /* renamed from: a */
    public void m11923a() {
        setStyle(getUserCaptionStyle());
    }

    /* renamed from: b */
    public void m11922b() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    /* renamed from: c */
    public final void m11921c() {
        this.f1847i.mo2388a(getCuesWithStylingPreferencesApplied(), this.f1840b, this.f1842d, this.f1841c, this.f1843e);
    }

    @Override // tencent.p340k6.TextOutput
    public void onCues(List<Cue> list) {
        setCues(list);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.f1845g = z;
        m11921c();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.f1844f = z;
        m11921c();
    }

    public void setBottomPaddingFraction(float f) {
        this.f1843e = f;
        m11921c();
    }

    public void setCues(List<Cue> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f1839a = list;
        m11921c();
    }

    public void setFractionalTextSize(float f) {
        this.f1841c = 0;
        this.f1842d = f;
        m11921c();
    }

    public void setStyle(CaptionStyleCompat f0Var) {
        this.f1840b = f0Var;
        m11921c();
    }

    public void setViewType(int i) {
        if (this.f1846h != i) {
            if (i == 1) {
                setView(new CanvasSubtitleOutput(getContext(), null));
            } else if (i == 2) {
                setView(new C5841p0(getContext()));
            } else {
                throw new IllegalArgumentException();
            }
            this.f1846h = i;
        }
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1839a = Collections.emptyList();
        this.f1840b = CaptionStyleCompat.f22349g;
        this.f1841c = 0;
        this.f1842d = 0.0533f;
        this.f1843e = 0.08f;
        this.f1844f = true;
        this.f1845g = true;
        CanvasSubtitleOutput e0Var = new CanvasSubtitleOutput(context, null);
        this.f1847i = e0Var;
        this.f1848j = e0Var;
        addView(e0Var);
        this.f1846h = 1;
    }
}
