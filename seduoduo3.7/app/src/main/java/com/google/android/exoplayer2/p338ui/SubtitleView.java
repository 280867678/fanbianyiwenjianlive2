package com.google.android.exoplayer2.p338ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.ui.SubtitleView */
/* loaded from: classes.dex */
public final class SubtitleView extends FrameLayout implements TextOutput {

    /* renamed from: a */
    public List<Cue> f19037a;

    /* renamed from: b */
    public CaptionStyleCompat f19038b;

    /* renamed from: c */
    public int f19039c;

    /* renamed from: d */
    public float f19040d;

    /* renamed from: e */
    public float f19041e;

    /* renamed from: f */
    public boolean f19042f;

    /* renamed from: g */
    public boolean f19043g;

    /* renamed from: h */
    public int f19044h;

    /* renamed from: i */
    public Output f19045i;

    /* renamed from: j */
    public View f19046j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.ui.SubtitleView$Output */
    /* loaded from: classes.dex */
    public interface Output {
        /* renamed from: a */
        void mo26030a(List<Cue> list, CaptionStyleCompat captionStyleCompat, float f, int i, float f2);
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.SubtitleView$ViewType */
    /* loaded from: classes.dex */
    public @interface ViewType {
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    private List<Cue> getCuesWithStylingPreferencesApplied() {
        if (this.f19042f && this.f19043g) {
            return this.f19037a;
        }
        ArrayList arrayList = new ArrayList(this.f19037a.size());
        for (int i = 0; i < this.f19037a.size(); i++) {
            arrayList.add(m26063a(this.f19037a.get(i)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (Util.f19577a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private CaptionStyleCompat getUserCaptionStyle() {
        if (Util.f19577a < 19 || isInEditMode()) {
            return CaptionStyleCompat.f18687a;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        if (captioningManager == null || !captioningManager.isEnabled()) {
            return CaptionStyleCompat.f18687a;
        }
        return CaptionStyleCompat.m26420a(captioningManager.getUserStyle());
    }

    private <T extends View & Output> void setView(T t) {
        removeView(this.f19046j);
        View view = this.f19046j;
        if (view instanceof WebViewSubtitleOutput) {
            ((WebViewSubtitleOutput) view).m26036a();
        }
        this.f19046j = t;
        this.f19045i = t;
        addView(t);
    }

    /* renamed from: a */
    public void m26065a(float f, boolean z) {
        m26064a(z ? 1 : 0, f);
    }

    /* renamed from: b */
    public void m26062b() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    /* renamed from: c */
    public final void m26061c() {
        this.f19045i.mo26030a(getCuesWithStylingPreferencesApplied(), this.f19038b, this.f19040d, this.f19039c, this.f19041e);
    }

    @Override // com.google.android.exoplayer2.text.TextOutput
    public void onCues(List<Cue> list) {
        setCues(list);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.f19043g = z;
        m26061c();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.f19042f = z;
        m26061c();
    }

    public void setBottomPaddingFraction(float f) {
        this.f19041e = f;
        m26061c();
    }

    public void setCues(@Nullable List<Cue> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f19037a = list;
        m26061c();
    }

    public void setFractionalTextSize(float f) {
        m26065a(f, false);
    }

    public void setStyle(CaptionStyleCompat captionStyleCompat) {
        this.f19038b = captionStyleCompat;
        m26061c();
    }

    public void setViewType(int i) {
        if (this.f19044h != i) {
            if (i == 1) {
                setView(new CanvasSubtitleOutput(getContext()));
            } else if (i == 2) {
                setView(new WebViewSubtitleOutput(getContext()));
            } else {
                throw new IllegalArgumentException();
            }
            this.f19044h = i;
        }
    }

    public SubtitleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19037a = Collections.emptyList();
        this.f19038b = CaptionStyleCompat.f18687a;
        this.f19039c = 0;
        this.f19040d = 0.0533f;
        this.f19041e = 0.08f;
        this.f19042f = true;
        this.f19043g = true;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context);
        this.f19045i = canvasSubtitleOutput;
        this.f19046j = canvasSubtitleOutput;
        addView(this.f19046j);
        this.f19044h = 1;
    }

    /* renamed from: a */
    public final void m26064a(int i, float f) {
        this.f19039c = i;
        this.f19040d = f;
        m26061c();
    }

    /* renamed from: a */
    public void m26066a() {
        setStyle(getUserCaptionStyle());
    }

    /* renamed from: a */
    public final Cue m26063a(Cue cue) {
        Cue.Builder a = cue.m26977a();
        if (!this.f19042f) {
            SubtitleViewUtils.m26058a(a);
        } else if (!this.f19043g) {
            SubtitleViewUtils.m26056b(a);
        }
        return a.m26976a();
    }
}
