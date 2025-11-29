package com.google.android.exoplayer2.p323ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.p323ui.C4424q0;
import com.google.android.exoplayer2.p323ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.C2295b;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p183a.C2623c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.ui.w0 */
/* loaded from: classes.dex */
public final class C4462w0 extends FrameLayout implements SubtitleView.AbstractC4386a {

    /* renamed from: a */
    private final C4394b0 f17299a;

    /* renamed from: b */
    private final WebView f17300b;

    /* renamed from: c */
    private List<C2296c> f17301c;

    /* renamed from: d */
    private C2295b f17302d;

    /* renamed from: e */
    private float f17303e;

    /* renamed from: f */
    private int f17304f;

    /* renamed from: g */
    private float f17305g;

    /* renamed from: com.google.android.exoplayer2.ui.w0$a */
    /* loaded from: classes.dex */
    class C4463a extends WebView {
        C4463a(C4462w0 c4462w0, Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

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
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.ui.w0$b */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4464b {

        /* renamed from: a */
        static final /* synthetic */ int[] f17306a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f17306a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17306a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17306a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C4462w0(Context context) {
        this(context, null);
    }

    public C4462w0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17301c = Collections.emptyList();
        this.f17302d = C2295b.f9801a;
        this.f17303e = 0.0533f;
        this.f17304f = 0;
        this.f17305g = 0.08f;
        C4394b0 c4394b0 = new C4394b0(context, attributeSet);
        this.f17299a = c4394b0;
        C4463a c4463a = new C4463a(this, context, attributeSet);
        this.f17300b = c4463a;
        c4463a.setBackgroundColor(0);
        addView(c4394b0);
        addView(c4463a);
    }

    /* renamed from: b */
    private static int m19425b(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    /* renamed from: c */
    private static String m19426c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i = C4464b.f17306a[alignment.ordinal()];
        return i != 1 ? i != 2 ? "center" : "end" : "start";
    }

    /* renamed from: d */
    private static String m19427d(C2295b c2295b) {
        int i = c2295b.f9805e;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "unset" : C2458p0.m11898C("-0.05em -0.05em 0.15em %s", C4398d0.m19305b(c2295b.f9806f)) : C2458p0.m11898C("0.06em 0.08em 0.15em %s", C4398d0.m19305b(c2295b.f9806f)) : C2458p0.m11898C("0.1em 0.12em 0.15em %s", C4398d0.m19305b(c2295b.f9806f)) : C2458p0.m11898C("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", C4398d0.m19305b(c2295b.f9806f));
    }

    /* renamed from: e */
    private String m19428e(int i, float f) {
        float m19418a = C4455t0.m19418a(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return m19418a == -3.4028235E38f ? "unset" : C2458p0.m11898C("%.2fpx", Float.valueOf(m19418a / getContext().getResources().getDisplayMetrics().density));
    }

    /* renamed from: f */
    private static String m19429f(int i) {
        return i != 1 ? i != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0148, code lost:
        if (r13 != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x014d, code lost:
        r20 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x014f, code lost:
        r21 = r22;
        r13 = 2;
        r22 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x014b, code lost:
        if (r13 != false) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010b  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m19430h() {
        String m11898C;
        int i;
        boolean z;
        float f;
        String str;
        int i2;
        int i3;
        String str2;
        int i4;
        Iterator it;
        C4462w0 c4462w0 = this;
        StringBuilder sb = new StringBuilder();
        char c = 0;
        int i5 = 1;
        float f2 = 1.2f;
        sb.append(C2458p0.m11898C("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2fem;text-shadow:%s;'>", C4398d0.m19305b(c4462w0.f17302d.f9802b), c4462w0.m19428e(c4462w0.f17304f, c4462w0.f17303e), Float.valueOf(1.2f), m19427d(c4462w0.f17302d)));
        HashMap hashMap = new HashMap();
        hashMap.put(C4398d0.m19304a("default_bg"), C2458p0.m11898C("background-color:%s;", C4398d0.m19305b(c4462w0.f17302d.f9803c)));
        int i6 = 0;
        while (i6 < c4462w0.f17301c.size()) {
            C2296c c2296c = c4462w0.f17301c.get(i6);
            float f3 = c2296c.f9815h;
            float f4 = f3 != -3.4028235E38f ? f3 * 100.0f : 50.0f;
            int m19425b = m19425b(c2296c.f9816i);
            float f5 = c2296c.f9812e;
            if (f5 == -3.4028235E38f) {
                Object[] objArr = new Object[i5];
                objArr[c] = Float.valueOf((1.0f - c4462w0.f17305g) * 100.0f);
                m11898C = C2458p0.m11898C("%.2f%%", objArr);
                i = -100;
            } else if (c2296c.f9813f != i5) {
                Object[] objArr2 = new Object[i5];
                objArr2[c] = Float.valueOf(f5 * 100.0f);
                m11898C = C2458p0.m11898C("%.2f%%", objArr2);
                i = c2296c.f9823p == i5 ? -m19425b(c2296c.f9814g) : m19425b(c2296c.f9814g);
            } else if (f5 >= 0.0f) {
                Object[] objArr3 = new Object[i5];
                objArr3[c] = Float.valueOf(f5 * f2);
                m11898C = C2458p0.m11898C("%.2fem", objArr3);
                i = 0;
            } else {
                Object[] objArr4 = new Object[i5];
                objArr4[c] = Float.valueOf(((-f5) - 1.0f) * f2);
                m11898C = C2458p0.m11898C("%.2fem", objArr4);
                i = 0;
                z = true;
                f = c2296c.f9817j;
                if (f == -3.4028235E38f) {
                    Object[] objArr5 = new Object[i5];
                    objArr5[0] = Float.valueOf(f * 100.0f);
                    str = C2458p0.m11898C("%.2f%%", objArr5);
                } else {
                    str = "fit-content";
                }
                String m19426c = m19426c(c2296c.f9810c);
                String m19429f = m19429f(c2296c.f9823p);
                String m19428e = c4462w0.m19428e(c2296c.f9821n, c2296c.f9822o);
                String m19305b = C4398d0.m19305b(!c2296c.f9819l ? c2296c.f9820m : c4462w0.f17302d.f9804d);
                int i7 = i;
                i2 = c2296c.f9823p;
                String str3 = "right";
                String str4 = "left";
                String str5 = "top";
                if (i2 == 1) {
                    if (i2 != 2) {
                        if (z) {
                            str5 = "bottom";
                        }
                        i3 = 2;
                    }
                }
                if (i2 != i3 || i2 == 1) {
                    str2 = "height";
                    i4 = i7;
                    i7 = m19425b;
                } else {
                    str2 = "width";
                    i4 = m19425b;
                }
                C4424q0.C4426b m19306a = C4424q0.m19306a(c2296c.f9809b, getContext().getResources().getDisplayMetrics().density);
                it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = it;
                    String str6 = (String) it.next();
                    String str7 = (String) hashMap.put(str6, (String) hashMap.get(str6));
                    C2427f.m11767f(str7 == null || str7.equals(hashMap.get(str6)));
                    it = it2;
                }
                sb.append(C2458p0.m11898C("<div style='position:absolute;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%);'>", str4, Float.valueOf(f4), str5, m11898C, str2, str, m19426c, m19429f, m19428e, m19305b, Integer.valueOf(i4), Integer.valueOf(i7)));
                sb.append(C2458p0.m11898C("<span class='%s'>", "default_bg"));
                sb.append(m19306a.f17130a);
                sb.append("</span>");
                sb.append("</div>");
                i6++;
                f2 = 1.2f;
                c = 0;
                c4462w0 = this;
                i5 = 1;
            }
            z = false;
            f = c2296c.f9817j;
            if (f == -3.4028235E38f) {
            }
            String m19426c2 = m19426c(c2296c.f9810c);
            String m19429f2 = m19429f(c2296c.f9823p);
            String m19428e2 = c4462w0.m19428e(c2296c.f9821n, c2296c.f9822o);
            String m19305b2 = C4398d0.m19305b(!c2296c.f9819l ? c2296c.f9820m : c4462w0.f17302d.f9804d);
            int i72 = i;
            i2 = c2296c.f9823p;
            String str32 = "right";
            String str42 = "left";
            String str52 = "top";
            if (i2 == 1) {
            }
            if (i2 != i3) {
            }
            str2 = "height";
            i4 = i72;
            i72 = m19425b;
            C4424q0.C4426b m19306a2 = C4424q0.m19306a(c2296c.f9809b, getContext().getResources().getDisplayMetrics().density);
            it = hashMap.keySet().iterator();
            while (it.hasNext()) {
            }
            sb.append(C2458p0.m11898C("<div style='position:absolute;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%);'>", str42, Float.valueOf(f4), str52, m11898C, str2, str, m19426c2, m19429f2, m19428e2, m19305b2, Integer.valueOf(i4), Integer.valueOf(i72)));
            sb.append(C2458p0.m11898C("<span class='%s'>", "default_bg"));
            sb.append(m19306a2.f17130a);
            sb.append("</span>");
            sb.append("</div>");
            i6++;
            f2 = 1.2f;
            c = 0;
            c4462w0 = this;
            i5 = 1;
        }
        sb.append("</div></body></html>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<html><head><style>");
        for (String str8 : hashMap.keySet()) {
            sb2.append(str8);
            sb2.append("{");
            sb2.append((String) hashMap.get(str8));
            sb2.append("}");
        }
        sb2.append("</style></head>");
        sb.insert(0, sb2.toString());
        this.f17300b.loadData(Base64.encodeToString(sb.toString().getBytes(C2623c.f11982c), 1), "text/html", "base64");
    }

    @Override // com.google.android.exoplayer2.p323ui.SubtitleView.AbstractC4386a
    /* renamed from: a */
    public void mo15601a(List<C2296c> list, C2295b c2295b, float f, int i, float f2) {
        this.f17302d = c2295b;
        this.f17303e = f;
        this.f17304f = i;
        this.f17305g = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C2296c c2296c = list.get(i2);
            if (c2296c.f9811d != null) {
                arrayList.add(c2296c);
            } else {
                arrayList2.add(c2296c);
            }
        }
        if (!this.f17301c.isEmpty() || !arrayList2.isEmpty()) {
            this.f17301c = arrayList2;
            m19430h();
        }
        this.f17299a.mo15601a(arrayList, c2295b, f, i, f2);
        invalidate();
    }

    /* renamed from: g */
    public void mo15703g() {
        this.f17300b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.f17301c.isEmpty()) {
            return;
        }
        m19430h();
    }
}
