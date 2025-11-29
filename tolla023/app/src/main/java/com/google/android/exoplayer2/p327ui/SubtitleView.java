package com.google.android.exoplayer2.p327ui;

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
import p063c.p120j.p121a.p122a.p156n2.AbstractC2350l;
import p063c.p120j.p121a.p122a.p156n2.C2337b;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.ui.SubtitleView */
/* loaded from: classes.dex */
public final class SubtitleView extends FrameLayout implements AbstractC2350l {

    /* renamed from: a */
    private List<C2338c> f17063a;

    /* renamed from: b */
    private C2337b f17064b;

    /* renamed from: c */
    private int f17065c;

    /* renamed from: d */
    private float f17066d;

    /* renamed from: e */
    private float f17067e;

    /* renamed from: f */
    private boolean f17068f;

    /* renamed from: g */
    private boolean f17069g;

    /* renamed from: h */
    private int f17070h;

    /* renamed from: i */
    private AbstractC4481a f17071i;

    /* renamed from: j */
    private View f17072j;

    /* renamed from: com.google.android.exoplayer2.ui.SubtitleView$a */
    /* loaded from: classes.dex */
    public interface AbstractC4481a {
        /* renamed from: a */
        void mo12159a(List<C2338c> list, C2337b c2337b, float f, int i, float f2);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17063a = Collections.emptyList();
        this.f17064b = C2337b.f9835a;
        this.f17065c = 0;
        this.f17066d = 0.0533f;
        this.f17067e = 0.08f;
        this.f17068f = true;
        this.f17069g = true;
        C4489b0 c4489b0 = new C4489b0(context, attributeSet);
        this.f17071i = c4489b0;
        this.f17072j = c4489b0;
        addView(c4489b0);
        this.f17070h = 1;
    }

    /* renamed from: a */
    private C2338c m12303a(C2338c c2338c) {
        CharSequence charSequence = c2338c.f9843b;
        if (!this.f17068f) {
            C2338c.C2340b m19147b = c2338c.m19149a().m19134o(-3.4028235E38f, Integer.MIN_VALUE).m19147b();
            if (charSequence != null) {
                m19147b.m19136m(charSequence.toString());
            }
            return m19147b.m19148a();
        } else if (this.f17069g || charSequence == null) {
            return c2338c;
        } else {
            C2338c.C2340b m19134o = c2338c.m19149a().m19134o(-3.4028235E38f, Integer.MIN_VALUE);
            if (charSequence instanceof Spanned) {
                SpannableString valueOf = SpannableString.valueOf(charSequence);
                for (AbsoluteSizeSpan absoluteSizeSpan : (AbsoluteSizeSpan[]) valueOf.getSpans(0, valueOf.length(), AbsoluteSizeSpan.class)) {
                    valueOf.removeSpan(absoluteSizeSpan);
                }
                for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) valueOf.getSpans(0, valueOf.length(), RelativeSizeSpan.class)) {
                    valueOf.removeSpan(relativeSizeSpan);
                }
                m19134o.m19136m(valueOf);
            }
            return m19134o.m19148a();
        }
    }

    /* renamed from: c */
    private void m12301c(int i, float f) {
        this.f17065c = i;
        this.f17066d = f;
        m12298f();
    }

    /* renamed from: f */
    private void m12298f() {
        this.f17071i.mo12159a(m12297xf0211d97(), this.f17064b, this.f17066d, this.f17065c, this.f17067e);
    }

    /* renamed from: getCuesWithStylingPreferencesApplied */
    private List<C2338c> m12297xf0211d97() {
        if (!this.f17068f || !this.f17069g) {
            ArrayList arrayList = new ArrayList(this.f17063a.size());
            for (int i = 0; i < this.f17063a.size(); i++) {
                arrayList.add(m12303a(this.f17063a.get(i)));
            }
            return arrayList;
        }
        return this.f17063a;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (C2500p0.f10500a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C2337b getUserCaptionStyle() {
        if (C2500p0.f10500a < 19 || isInEditMode()) {
            return C2337b.f9835a;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? C2337b.f9835a : C2337b.m19152a(captioningManager.getUserStyle());
    }

    private <T extends View & AbstractC4481a> void setView(T t) {
        removeView(this.f17072j);
        View view = this.f17072j;
        if (view instanceof C4557w0) {
            ((C4557w0) view).m12153g();
        }
        this.f17072j = t;
        this.f17071i = t;
        addView(t);
    }

    /* renamed from: b */
    public void m12302b(float f, boolean z) {
        m12301c(z ? 1 : 0, f);
    }

    /* renamed from: d */
    public void m12300d() {
        setStyle(getUserCaptionStyle());
    }

    /* renamed from: e */
    public void m12299e() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2350l
    public void onCues(List<C2338c> list) {
        setCues(list);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.f17069g = z;
        m12298f();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.f17068f = z;
        m12298f();
    }

    public void setBottomPaddingFraction(float f) {
        this.f17067e = f;
        m12298f();
    }

    public void setCues(List<C2338c> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f17063a = list;
        m12298f();
    }

    public void setFractionalTextSize(float f) {
        m12302b(f, false);
    }

    public void setStyle(C2337b c2337b) {
        this.f17064b = c2337b;
        m12298f();
    }

    public void setViewType(int i) {
        KeyEvent.Callback c4489b0;
        if (this.f17070h == i) {
            return;
        }
        if (i == 1) {
            c4489b0 = new C4489b0(getContext());
        } else if (i != 2) {
            throw new IllegalArgumentException();
        } else {
            c4489b0 = new C4557w0(getContext());
        }
        setView(c4489b0);
        this.f17070h = i;
    }
}
