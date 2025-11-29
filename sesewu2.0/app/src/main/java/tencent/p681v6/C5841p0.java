package tencent.p681v6;

import android.content.Context;
import android.text.Layout;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.p002ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tencent.p340k6.Cue;
import tencent.p774y6.C6958m0;

/* compiled from: WebViewSubtitleOutput.java */
/* renamed from: tencent.v6.p0 */
/* loaded from: classes.dex */
public final class C5841p0 extends FrameLayout implements SubtitleView.AbstractC0326a {

    /* renamed from: a */
    public final CanvasSubtitleOutput f22457a;

    /* renamed from: b */
    public final WebView f22458b;

    /* renamed from: c */
    public List<Cue> f22459c = Collections.emptyList();

    /* renamed from: d */
    public CaptionStyleCompat f22460d = CaptionStyleCompat.f22349g;

    /* renamed from: e */
    public float f22461e = 0.0533f;

    /* renamed from: f */
    public int f22462f = 0;

    /* renamed from: g */
    public float f22463g = 0.08f;

    /* compiled from: WebViewSubtitleOutput.java */
    /* renamed from: tencent.v6.p0$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C5842a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f22464a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f22464a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22464a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22464a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C5841p0(Context context) {
        super(context, null);
        CanvasSubtitleOutput e0Var = new CanvasSubtitleOutput(context, null);
        this.f22457a = e0Var;
        WebViewSubtitleOutput o0Var = new WebViewSubtitleOutput(context, null);
        this.f22458b = o0Var;
        o0Var.setBackgroundColor(0);
        addView(e0Var);
        addView(o0Var);
    }

    /* renamed from: b */
    public static int m2387b(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    /* renamed from: c */
    public static String m2386c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i = C5842a.f22464a[alignment.ordinal()];
        return i != 1 ? i != 2 ? "center" : "end" : "start";
    }

    @Override // com.google.android.exoplayer2.p002ui.SubtitleView.AbstractC0326a
    /* renamed from: a */
    public void mo2388a(List<Cue> list, CaptionStyleCompat f0Var, float f, int i, float f2) {
        this.f22460d = f0Var;
        this.f22461e = f;
        this.f22462f = i;
        this.f22463g = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            Cue bVar = list.get(i2);
            if (bVar.f12567d != null) {
                arrayList.add(bVar);
            } else {
                arrayList2.add(bVar);
            }
        }
        if (!this.f22459c.isEmpty() || !arrayList2.isEmpty()) {
            this.f22459c = arrayList2;
            m2384e();
        }
        this.f22457a.mo2388a(arrayList, f0Var, f, i, f2);
        invalidate();
    }

    /* renamed from: d */
    public final String m2385d(int i, float f) {
        float e0 = C5817h0.m2462e0(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return e0 == -3.4028235E38f ? "unset" : C6958m0.m615n("%.2fpx", Float.valueOf(e0 / getContext().getResources().getDisplayMetrics().density));
    }

    /* JADX WARN: Code restructure failed: missing block: B:177:0x0460, code lost:
        if (((android.text.style.TypefaceSpan) r9).getFamily() != null) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01ae, code lost:
        if (r15 != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01b1, code lost:
        if (r15 != 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01b3, code lost:
        r20 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01b5, code lost:
        r3 = 2;
        r21 = r22;
        r22 = r20;
     */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04ee A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2384e() {
        /*
            Method dump skipped, instructions count: 1765
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p681v6.C5841p0.m2384e():void");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && !this.f22459c.isEmpty()) {
            m2384e();
        }
    }
}
