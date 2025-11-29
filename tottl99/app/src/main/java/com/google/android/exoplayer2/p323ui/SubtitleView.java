package com.google.android.exoplayer2.p323ui;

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
import p063c.p118i.p119a.p120a.p154n2.AbstractC2308l;
import p063c.p118i.p119a.p120a.p154n2.C2295b;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.ui.SubtitleView */
/* loaded from: classes.dex */
public final class SubtitleView extends FrameLayout implements AbstractC2308l {

    /* renamed from: a */
    private List<C2296c> f16877a;

    /* renamed from: b */
    private C2295b f16878b;

    /* renamed from: c */
    private int f16879c;

    /* renamed from: d */
    private float f16880d;

    /* renamed from: e */
    private float f16881e;

    /* renamed from: f */
    private boolean f16882f;

    /* renamed from: g */
    private boolean f16883g;

    /* renamed from: h */
    private int f16884h;

    /* renamed from: i */
    private AbstractC4386a f16885i;

    /* renamed from: j */
    private View f16886j;

    /* renamed from: com.google.android.exoplayer2.ui.SubtitleView$a */
    /* loaded from: classes.dex */
    public interface AbstractC4386a {
        /* renamed from: a */
        void mo15601a(List<C2296c> list, C2295b c2295b, float f, int i, float f2);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16877a = Collections.emptyList();
        this.f16878b = C2295b.f9801a;
        this.f16879c = 0;
        this.f16880d = 0.0533f;
        this.f16881e = 0.08f;
        this.f16882f = true;
        this.f16883g = true;
        C4394b0 c4394b0 = new C4394b0(context, attributeSet);
        this.f16885i = c4394b0;
        this.f16886j = c4394b0;
        addView(c4394b0);
        this.f16884h = 1;
    }

    /* renamed from: a */
    private C2296c m19273a(C2296c c2296c) {
        CharSequence charSequence = c2296c.f9809b;
        if (!this.f16882f) {
            C2296c.C2298b mo8571b = c2296c.mo8569a().mo8584o(-3.4028235E38f, Integer.MIN_VALUE).mo8571b();
            if (charSequence != null) {
                mo8571b.mo8582m(charSequence.toString());
            }
            return mo8571b.mo8570a();
        } else if (this.f16883g || charSequence == null) {
            return c2296c;
        } else {
            C2296c.C2298b mo8584o = c2296c.mo8569a().mo8584o(-3.4028235E38f, Integer.MIN_VALUE);
            if (charSequence instanceof Spanned) {
                SpannableString valueOf = SpannableString.valueOf(charSequence);
                for (AbsoluteSizeSpan absoluteSizeSpan : (AbsoluteSizeSpan[]) valueOf.getSpans(0, valueOf.length(), AbsoluteSizeSpan.class)) {
                    valueOf.removeSpan(absoluteSizeSpan);
                }
                for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) valueOf.getSpans(0, valueOf.length(), RelativeSizeSpan.class)) {
                    valueOf.removeSpan(relativeSizeSpan);
                }
                mo8584o.mo8582m(valueOf);
            }
            return mo8584o.mo8570a();
        }
    }

    /* renamed from: c */
    private void m19274c(int i, float f) {
        this.f16879c = i;
        this.f16880d = f;
        m19275f();
    }

    /* renamed from: f */
    private void m19275f() {
        this.f16885i.mo15601a(m32979xf0211d97(), this.f16878b, this.f16880d, this.f16879c, this.f16881e);
    }

    /* renamed from: getCuesWithStylingPreferencesApplied */
    private List<C2296c> m32979xf0211d97() {
        if (!this.f16882f || !this.f16883g) {
            ArrayList arrayList = new ArrayList(this.f16877a.size());
            for (int i = 0; i < this.f16877a.size(); i++) {
                arrayList.add(m19273a(this.f16877a.get(i)));
            }
            return arrayList;
        }
        return this.f16877a;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (C2458p0.f10466a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C2295b getUserCaptionStyle() {
        if (C2458p0.f10466a < 19 || isInEditMode()) {
            return C2295b.f9801a;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? C2295b.f9801a : C2295b.m11062a(captioningManager.getUserStyle());
    }

    private <T extends View & AbstractC4386a> void setView(T t) {
        removeView(this.f16886j);
        View view = this.f16886j;
        if (view instanceof C4462w0) {
            ((C4462w0) view).mo15703g();
        }
        this.f16886j = t;
        this.f16885i = t;
        addView(t);
    }

    /* renamed from: b */
    public void mo15591b(float f, boolean z) {
        m19274c(z ? 1 : 0, f);
    }

    /* renamed from: d */
    public void mo15592d() {
        setStyle(getUserCaptionStyle());
    }

    /* renamed from: e */
    public void mo15593e() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2308l
    public void onCues(List<C2296c> list) {
        setCues(list);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.f16883g = z;
        m19275f();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.f16882f = z;
        m19275f();
    }

    public void setBottomPaddingFraction(float f) {
        this.f16881e = f;
        m19275f();
    }

    public void setCues(List<C2296c> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f16877a = list;
        m19275f();
    }

    public void setFractionalTextSize(float f) {
        mo15591b(f, false);
    }

    public void setStyle(C2295b c2295b) {
        this.f16878b = c2295b;
        m19275f();
    }

    public void setViewType(int i) {
        KeyEvent.Callback c4394b0;
        if (this.f16884h == i) {
            return;
        }
        if (i == 1) {
            c4394b0 = new C4394b0(getContext());
        } else if (i != 2) {
            throw new IllegalArgumentException();
        } else {
            c4394b0 = new C4462w0(getContext());
        }
        setView(c4394b0);
        this.f16884h = i;
    }
}
