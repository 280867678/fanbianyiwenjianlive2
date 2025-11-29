package com.google.android.exoplayer2.p322ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.p322ui.C4446q0;
import com.google.android.exoplayer2.p322ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.C2313b;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p183a.C2641c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.ui.w0 */
/* loaded from: classes.dex */
public final class C4484w0 extends FrameLayout implements SubtitleView.AbstractC4408a {

    /* renamed from: a */
    private final C4416b0 f17312a;

    /* renamed from: b */
    private final WebView f17313b;

    /* renamed from: c */
    private List<C2314c> f17314c;

    /* renamed from: d */
    private C2313b f17315d;

    /* renamed from: e */
    private float f17316e;

    /* renamed from: f */
    private int f17317f;

    /* renamed from: g */
    private float f17318g;

    /* renamed from: com.google.android.exoplayer2.ui.w0$a */
    /* loaded from: classes.dex */
    class C4485a extends WebView {
        C4485a(C4484w0 c4484w0, Context context, AttributeSet attributeSet) {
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
    public static /* synthetic */ class C4486b {

        /* renamed from: a */
        static final /* synthetic */ int[] f17319a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f17319a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17319a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17319a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C4484w0(Context context) {
        this(context, null);
    }

    public C4484w0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17314c = Collections.emptyList();
        this.f17315d = C2313b.f9807a;
        this.f17316e = 0.0533f;
        this.f17317f = 0;
        this.f17318g = 0.08f;
        C4416b0 c4416b0 = new C4416b0(context, attributeSet);
        this.f17312a = c4416b0;
        C4485a c4485a = new C4485a(this, context, attributeSet);
        this.f17313b = c4485a;
        c4485a.setBackgroundColor(0);
        addView(c4416b0);
        addView(c4485a);
    }

    /* renamed from: b */
    private static int m11248b(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    /* renamed from: c */
    private static String m11247c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i = C4486b.f17319a[alignment.ordinal()];
        return i != 1 ? i != 2 ? "center" : "end" : "start";
    }

    /* renamed from: d */
    private static String m11246d(C2313b c2313b) {
        int i = c2313b.f9811e;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "unset" : C2476p0.m17451C("-0.05em -0.05em 0.15em %s", C4420d0.m11363b(c2313b.f9812f)) : C2476p0.m17451C("0.06em 0.08em 0.15em %s", C4420d0.m11363b(c2313b.f9812f)) : C2476p0.m17451C("0.1em 0.12em 0.15em %s", C4420d0.m11363b(c2313b.f9812f)) : C2476p0.m17451C("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", C4420d0.m11363b(c2313b.f9812f));
    }

    /* renamed from: e */
    private String m11245e(int i, float f) {
        float m11256a = C4477t0.m11256a(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return m11256a == -3.4028235E38f ? "unset" : C2476p0.m17451C("%.2fpx", Float.valueOf(m11256a / getContext().getResources().getDisplayMetrics().density));
    }

    /* renamed from: f */
    private static String m11244f(int i) {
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
    private void m11242h() {
        String m17451C;
        int i;
        boolean z;
        float f;
        String str;
        int i2;
        int i3;
        String str2;
        int i4;
        Iterator it;
        C4484w0 c4484w0 = this;
        StringBuilder sb = new StringBuilder();
        char c = 0;
        int i5 = 1;
        float f2 = 1.2f;
        sb.append(C2476p0.m17451C("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2fem;text-shadow:%s;'>", C4420d0.m11363b(c4484w0.f17315d.f9808b), c4484w0.m11245e(c4484w0.f17317f, c4484w0.f17316e), Float.valueOf(1.2f), m11246d(c4484w0.f17315d)));
        HashMap hashMap = new HashMap();
        hashMap.put(C4420d0.m11364a("default_bg"), C2476p0.m17451C("background-color:%s;", C4420d0.m11363b(c4484w0.f17315d.f9809c)));
        int i6 = 0;
        while (i6 < c4484w0.f17314c.size()) {
            C2314c c2314c = c4484w0.f17314c.get(i6);
            float f3 = c2314c.f9821h;
            float f4 = f3 != -3.4028235E38f ? f3 * 100.0f : 50.0f;
            int m11248b = m11248b(c2314c.f9822i);
            float f5 = c2314c.f9818e;
            if (f5 == -3.4028235E38f) {
                Object[] objArr = new Object[i5];
                objArr[c] = Float.valueOf((1.0f - c4484w0.f17318g) * 100.0f);
                m17451C = C2476p0.m17451C("%.2f%%", objArr);
                i = -100;
            } else if (c2314c.f9819f != i5) {
                Object[] objArr2 = new Object[i5];
                objArr2[c] = Float.valueOf(f5 * 100.0f);
                m17451C = C2476p0.m17451C("%.2f%%", objArr2);
                i = c2314c.f9829p == i5 ? -m11248b(c2314c.f9820g) : m11248b(c2314c.f9820g);
            } else if (f5 >= 0.0f) {
                Object[] objArr3 = new Object[i5];
                objArr3[c] = Float.valueOf(f5 * f2);
                m17451C = C2476p0.m17451C("%.2fem", objArr3);
                i = 0;
            } else {
                Object[] objArr4 = new Object[i5];
                objArr4[c] = Float.valueOf(((-f5) - 1.0f) * f2);
                m17451C = C2476p0.m17451C("%.2fem", objArr4);
                i = 0;
                z = true;
                f = c2314c.f9823j;
                if (f == -3.4028235E38f) {
                    Object[] objArr5 = new Object[i5];
                    objArr5[0] = Float.valueOf(f * 100.0f);
                    str = C2476p0.m17451C("%.2f%%", objArr5);
                } else {
                    str = "fit-content";
                }
                String m11247c = m11247c(c2314c.f9816c);
                String m11244f = m11244f(c2314c.f9829p);
                String m11245e = c4484w0.m11245e(c2314c.f9827n, c2314c.f9828o);
                String m11363b = C4420d0.m11363b(!c2314c.f9825l ? c2314c.f9826m : c4484w0.f17315d.f9810d);
                int i7 = i;
                i2 = c2314c.f9829p;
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
                    i7 = m11248b;
                } else {
                    str2 = "width";
                    i4 = m11248b;
                }
                C4446q0.C4448b m11362a = C4446q0.m11362a(c2314c.f9815b, getContext().getResources().getDisplayMetrics().density);
                it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = it;
                    String str6 = (String) it.next();
                    String str7 = (String) hashMap.put(str6, (String) hashMap.get(str6));
                    C2445f.m17559f(str7 == null || str7.equals(hashMap.get(str6)));
                    it = it2;
                }
                sb.append(C2476p0.m17451C("<div style='position:absolute;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%);'>", str4, Float.valueOf(f4), str5, m17451C, str2, str, m11247c, m11244f, m11245e, m11363b, Integer.valueOf(i4), Integer.valueOf(i7)));
                sb.append(C2476p0.m17451C("<span class='%s'>", "default_bg"));
                sb.append(m11362a.f17143a);
                sb.append("</span>");
                sb.append("</div>");
                i6++;
                f2 = 1.2f;
                c = 0;
                c4484w0 = this;
                i5 = 1;
            }
            z = false;
            f = c2314c.f9823j;
            if (f == -3.4028235E38f) {
            }
            String m11247c2 = m11247c(c2314c.f9816c);
            String m11244f2 = m11244f(c2314c.f9829p);
            String m11245e2 = c4484w0.m11245e(c2314c.f9827n, c2314c.f9828o);
            String m11363b2 = C4420d0.m11363b(!c2314c.f9825l ? c2314c.f9826m : c4484w0.f17315d.f9810d);
            int i72 = i;
            i2 = c2314c.f9829p;
            String str32 = "right";
            String str42 = "left";
            String str52 = "top";
            if (i2 == 1) {
            }
            if (i2 != i3) {
            }
            str2 = "height";
            i4 = i72;
            i72 = m11248b;
            C4446q0.C4448b m11362a2 = C4446q0.m11362a(c2314c.f9815b, getContext().getResources().getDisplayMetrics().density);
            it = hashMap.keySet().iterator();
            while (it.hasNext()) {
            }
            sb.append(C2476p0.m17451C("<div style='position:absolute;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%);'>", str42, Float.valueOf(f4), str52, m17451C, str2, str, m11247c2, m11244f2, m11245e2, m11363b2, Integer.valueOf(i4), Integer.valueOf(i72)));
            sb.append(C2476p0.m17451C("<span class='%s'>", "default_bg"));
            sb.append(m11362a2.f17143a);
            sb.append("</span>");
            sb.append("</div>");
            i6++;
            f2 = 1.2f;
            c = 0;
            c4484w0 = this;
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
        this.f17313b.loadData(Base64.encodeToString(sb.toString().getBytes(C2641c.f11988c), 1), "text/html", "base64");
    }

    @Override // com.google.android.exoplayer2.p322ui.SubtitleView.AbstractC4408a
    /* renamed from: a */
    public void mo11249a(List<C2314c> list, C2313b c2313b, float f, int i, float f2) {
        this.f17315d = c2313b;
        this.f17316e = f;
        this.f17317f = i;
        this.f17318g = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C2314c c2314c = list.get(i2);
            if (c2314c.f9817d != null) {
                arrayList.add(c2314c);
            } else {
                arrayList2.add(c2314c);
            }
        }
        if (!this.f17314c.isEmpty() || !arrayList2.isEmpty()) {
            this.f17314c = arrayList2;
            m11242h();
        }
        this.f17312a.mo11249a(arrayList, c2313b, f, i, f2);
        invalidate();
    }

    /* renamed from: g */
    public void m11243g() {
        this.f17313b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.f17314c.isEmpty()) {
            return;
        }
        m11242h();
    }
}
