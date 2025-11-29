package com.google.android.exoplayer2.p322ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2326l;
import p063c.p118i.p119a.p120a.p154n2.C2313b;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.ui.SubtitleView */
/* loaded from: classes.dex */
public final class SubtitleView extends FrameLayout implements AbstractC2326l {

    /* renamed from: a */
    private List<C2314c> f16890a;

    /* renamed from: b */
    private C2313b f16891b;

    /* renamed from: c */
    private int f16892c;

    /* renamed from: d */
    private float f16893d;

    /* renamed from: e */
    private float f16894e;

    /* renamed from: f */
    private boolean f16895f;

    /* renamed from: g */
    private boolean f16896g;

    /* renamed from: h */
    private int f16897h;

    /* renamed from: i */
    private AbstractC4408a f16898i;

    /* renamed from: j */
    private View f16899j;

    /* renamed from: com.google.android.exoplayer2.ui.SubtitleView$a */
    /* loaded from: classes.dex */
    public interface AbstractC4408a {
        /* renamed from: a */
        void mo11249a(List<C2314c> list, C2313b c2313b, float f, int i, float f2);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16890a = Collections.emptyList();
        this.f16891b = C2313b.f9807a;
        this.f16892c = 0;
        this.f16893d = 0.0533f;
        this.f16894e = 0.08f;
        this.f16895f = true;
        this.f16896g = true;
        C4416b0 c4416b0 = new C4416b0(context, attributeSet);
        this.f16898i = c4416b0;
        this.f16899j = c4416b0;
        addView(c4416b0);
        this.f16897h = 1;
    }

    /* renamed from: a */
    private C2314c m11393a(C2314c c2314c) {
        CharSequence charSequence = c2314c.f9815b;
        if (!this.f16895f) {
            C2314c.C2316b m18140b = c2314c.m18142a().m18127o(-3.4028235E38f, Integer.MIN_VALUE).m18140b();
            if (charSequence != null) {
                m18140b.m18129m(charSequence.toString());
            }
            return m18140b.m18141a();
        } else if (this.f16896g || charSequence == null) {
            return c2314c;
        } else {
            C2314c.C2316b m18127o = c2314c.m18142a().m18127o(-3.4028235E38f, Integer.MIN_VALUE);
            if (charSequence instanceof Spanned) {
                SpannableString valueOf = SpannableString.valueOf(charSequence);
                for (AbsoluteSizeSpan absoluteSizeSpan : (AbsoluteSizeSpan[]) valueOf.getSpans(0, valueOf.length(), AbsoluteSizeSpan.class)) {
                    valueOf.removeSpan(absoluteSizeSpan);
                }
                for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) valueOf.getSpans(0, valueOf.length(), RelativeSizeSpan.class)) {
                    valueOf.removeSpan(relativeSizeSpan);
                }
                m18127o.m18129m(valueOf);
            }
            return m18127o.m18141a();
        }
    }

    /* renamed from: c */
    private void m11391c(int i, float f) {
        this.f16892c = i;
        this.f16893d = f;
        m11388f();
    }

    /* renamed from: f */
    private void m11388f() {
        this.f16898i.mo11249a(m11387xf0211d97(), this.f16891b, this.f16893d, this.f16892c, this.f16894e);
    }

    /* renamed from: getCuesWithStylingPreferencesApplied */
    private List<C2314c> m11387xf0211d97() {
        if (!this.f16895f || !this.f16896g) {
            ArrayList arrayList = new ArrayList(this.f16890a.size());
            for (int i = 0; i < this.f16890a.size(); i++) {
                arrayList.add(m11393a(this.f16890a.get(i)));
            }
            return arrayList;
        }
        return this.f16890a;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (C2476p0.f10472a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C2313b getUserCaptionStyle() {
        if (C2476p0.f10472a < 19 || isInEditMode()) {
            return C2313b.f9807a;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? C2313b.f9807a : C2313b.m18145a(captioningManager.getUserStyle());
    }

    private <T extends View & AbstractC4408a> void setView(T t) {
        removeView(this.f16899j);
        View view = this.f16899j;
        if (view instanceof C4484w0) {
            ((C4484w0) view).m11243g();
        }
        this.f16899j = t;
        this.f16898i = t;
        addView(t);
    }

    /* renamed from: b */
    public void m11392b(float f, boolean z) {
        m11391c(z ? 1 : 0, f);
    }

    /* renamed from: d */
    public void m11390d() {
        setStyle(getUserCaptionStyle());
    }

    /* renamed from: e */
    public void m11389e() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2326l
    public void onCues(List<C2314c> list) {
        setCues(list);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.f16896g = z;
        m11388f();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.f16895f = z;
        m11388f();
    }

    public void setBottomPaddingFraction(float f) {
        this.f16894e = f;
        m11388f();
    }

    public void setCues(List<C2314c> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f16890a = list;
        m11388f();
    }

    public void setFractionalTextSize(float f) {
        m11392b(f, false);
    }

    public void setStyle(C2313b c2313b) {
        this.f16891b = c2313b;
        m11388f();
    }

    public void setViewType(int i) {
        KeyEvent.Callback c4416b0;
        if (this.f16897h == i) {
            return;
        }
        if (i == 1) {
            c4416b0 = new C4416b0(getContext());
        } else if (i != 2) {
            throw new IllegalArgumentException();
        } else {
            c4416b0 = new C4484w0(getContext());
        }
        setView(c4416b0);
        this.f16897h = i;
    }
}
