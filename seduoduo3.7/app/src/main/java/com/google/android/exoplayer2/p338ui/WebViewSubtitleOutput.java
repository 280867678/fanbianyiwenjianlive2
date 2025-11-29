package com.google.android.exoplayer2.p338ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.p338ui.SubtitleView;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.ui.WebViewSubtitleOutput */
/* loaded from: classes.dex */
public final class WebViewSubtitleOutput extends FrameLayout implements SubtitleView.Output {

    /* renamed from: a */
    public final CanvasSubtitleOutput f19066a;

    /* renamed from: b */
    public final WebView f19067b;

    /* renamed from: c */
    public List<Cue> f19068c;

    /* renamed from: d */
    public CaptionStyleCompat f19069d;

    /* renamed from: e */
    public float f19070e;

    /* renamed from: f */
    public int f19071f;

    /* renamed from: g */
    public float f19072g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.ui.WebViewSubtitleOutput$2 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C31392 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19073a = new int[Layout.Alignment.values().length];

        static {
            try {
                f19073a[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19073a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19073a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public WebViewSubtitleOutput(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static int m26035a(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    /* renamed from: b */
    public static String m26028b(int i) {
        return i != 1 ? i != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    @Override // com.google.android.exoplayer2.p338ui.SubtitleView.Output
    /* renamed from: a */
    public void mo26030a(List<Cue> list, CaptionStyleCompat captionStyleCompat, float f, int i, float f2) {
        this.f19069d = captionStyleCompat;
        this.f19070e = f;
        this.f19071f = i;
        this.f19072g = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            Cue cue = list.get(i2);
            if (cue.f18014e != null) {
                arrayList.add(cue);
            } else {
                arrayList2.add(cue);
            }
        }
        if (!this.f19068c.isEmpty() || !arrayList2.isEmpty()) {
            this.f19068c = arrayList2;
            m26029b();
        }
        this.f19066a.mo26030a(arrayList, captionStyleCompat, f, i, f2);
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x014e, code lost:
        if (r2 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0151, code lost:
        r21 = "left";
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0154, code lost:
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0154  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m26029b() {
        /*
            Method dump skipped, instructions count: 702
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p338ui.WebViewSubtitleOutput.m26029b():void");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && !this.f19068c.isEmpty()) {
            m26029b();
        }
    }

    public WebViewSubtitleOutput(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19068c = Collections.emptyList();
        this.f19069d = CaptionStyleCompat.f18687a;
        this.f19070e = 0.0533f;
        this.f19071f = 0;
        this.f19072g = 0.08f;
        this.f19066a = new CanvasSubtitleOutput(context, attributeSet);
        this.f19067b = new WebView(this, context, attributeSet) { // from class: com.google.android.exoplayer2.ui.WebViewSubtitleOutput.1
            @Override // android.webkit.WebView, android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                super.onTouchEvent(motionEvent);
                return false;
            }

            @Override // android.view.View
            public boolean performClick() {
                super.performClick();
                return false;
            }
        };
        this.f19067b.setBackgroundColor(0);
        addView(this.f19066a);
        addView(this.f19067b);
    }

    /* renamed from: a */
    public void m26036a() {
        this.f19067b.destroy();
    }

    /* renamed from: a */
    public static String m26032a(Cue cue) {
        if (cue.f18027r == 0.0f) {
            return "";
        }
        int i = cue.f18026q;
        return Util.m25329a("%s(%.2fdeg)", (i == 2 || i == 1) ? "skewY" : "skewX", Float.valueOf(cue.f18027r));
    }

    /* renamed from: a */
    public final String m26034a(int i, float f) {
        float a = SubtitleViewUtils.m26060a(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return a == -3.4028235E38f ? "unset" : Util.m25329a("%.2fpx", Float.valueOf(a / getContext().getResources().getDisplayMetrics().density));
    }

    /* renamed from: a */
    public static String m26031a(CaptionStyleCompat captionStyleCompat) {
        int i = captionStyleCompat.f18691e;
        if (i == 1) {
            return Util.m25329a("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", HtmlUtils.m26386a(captionStyleCompat.f18692f));
        }
        if (i == 2) {
            return Util.m25329a("0.1em 0.12em 0.15em %s", HtmlUtils.m26386a(captionStyleCompat.f18692f));
        }
        if (i != 3) {
            return i != 4 ? "unset" : Util.m25329a("-0.05em -0.05em 0.15em %s", HtmlUtils.m26386a(captionStyleCompat.f18692f));
        }
        return Util.m25329a("0.06em 0.08em 0.15em %s", HtmlUtils.m26386a(captionStyleCompat.f18692f));
    }

    /* renamed from: a */
    public static String m26033a(@Nullable Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i = C31392.f19073a[alignment.ordinal()];
        return i != 1 ? i != 2 ? "center" : "end" : "start";
    }
}
