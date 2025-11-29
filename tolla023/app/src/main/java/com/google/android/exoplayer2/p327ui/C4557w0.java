package com.google.android.exoplayer2.p327ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.p327ui.C4519q0;
import com.google.android.exoplayer2.p327ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p063c.p120j.p121a.p122a.p156n2.C2337b;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p185a.C2665c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.ui.w0 */
/* loaded from: classes.dex */
public final class C4557w0 extends FrameLayout implements SubtitleView.AbstractC4481a {

    /* renamed from: a */
    private final C4489b0 f17485a;

    /* renamed from: b */
    private final WebView f17486b;

    /* renamed from: c */
    private List<C2338c> f17487c;

    /* renamed from: d */
    private C2337b f17488d;

    /* renamed from: e */
    private float f17489e;

    /* renamed from: f */
    private int f17490f;

    /* renamed from: g */
    private float f17491g;

    /* renamed from: com.google.android.exoplayer2.ui.w0$a */
    /* loaded from: classes.dex */
    class C4558a extends WebView {
        C4558a(C4557w0 c4557w0, Context context, AttributeSet attributeSet) {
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
    public static /* synthetic */ class C4559b {

        /* renamed from: a */
        static final /* synthetic */ int[] f17492a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f17492a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17492a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17492a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C4557w0(Context context) {
        this(context, null);
    }

    public C4557w0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17487c = Collections.emptyList();
        this.f17488d = C2337b.f9835a;
        this.f17489e = 0.0533f;
        this.f17490f = 0;
        this.f17491g = 0.08f;
        C4489b0 c4489b0 = new C4489b0(context, attributeSet);
        this.f17485a = c4489b0;
        C4558a c4558a = new C4558a(this, context, attributeSet);
        this.f17486b = c4558a;
        c4558a.setBackgroundColor(0);
        addView(c4489b0);
        addView(c4558a);
    }

    /* renamed from: b */
    private static int m12158b(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    /* renamed from: c */
    private static String m12157c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i = C4559b.f17492a[alignment.ordinal()];
        return i != 1 ? i != 2 ? "center" : "end" : "start";
    }

    /* renamed from: d */
    private static String m12156d(C2337b c2337b) {
        int i = c2337b.f9839e;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "unset" : C2500p0.m18458C("-0.05em -0.05em 0.15em %s", C4493d0.m12273b(c2337b.f9840f)) : C2500p0.m18458C("0.06em 0.08em 0.15em %s", C4493d0.m12273b(c2337b.f9840f)) : C2500p0.m18458C("0.1em 0.12em 0.15em %s", C4493d0.m12273b(c2337b.f9840f)) : C2500p0.m18458C("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", C4493d0.m12273b(c2337b.f9840f));
    }

    /* renamed from: e */
    private String m12155e(int i, float f) {
        float m12166a = C4550t0.m12166a(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return m12166a == -3.4028235E38f ? "unset" : C2500p0.m18458C("%.2fpx", Float.valueOf(m12166a / getContext().getResources().getDisplayMetrics().density));
    }

    /* renamed from: f */
    private static String m12154f(int i) {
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
    private void m12152h() {
        String m18458C;
        int i;
        boolean z;
        float f;
        String str;
        int i2;
        int i3;
        String str2;
        int i4;
        Iterator it;
        C4557w0 c4557w0 = this;
        StringBuilder sb = new StringBuilder();
        char c = 0;
        int i5 = 1;
        float f2 = 1.2f;
        sb.append(C2500p0.m18458C("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2fem;text-shadow:%s;'>", C4493d0.m12273b(c4557w0.f17488d.f9836b), c4557w0.m12155e(c4557w0.f17490f, c4557w0.f17489e), Float.valueOf(1.2f), m12156d(c4557w0.f17488d)));
        HashMap hashMap = new HashMap();
        hashMap.put(C4493d0.m12274a("default_bg"), C2500p0.m18458C("background-color:%s;", C4493d0.m12273b(c4557w0.f17488d.f9837c)));
        int i6 = 0;
        while (i6 < c4557w0.f17487c.size()) {
            C2338c c2338c = c4557w0.f17487c.get(i6);
            float f3 = c2338c.f9849h;
            float f4 = f3 != -3.4028235E38f ? f3 * 100.0f : 50.0f;
            int m12158b = m12158b(c2338c.f9850i);
            float f5 = c2338c.f9846e;
            if (f5 == -3.4028235E38f) {
                Object[] objArr = new Object[i5];
                objArr[c] = Float.valueOf((1.0f - c4557w0.f17491g) * 100.0f);
                m18458C = C2500p0.m18458C("%.2f%%", objArr);
                i = -100;
            } else if (c2338c.f9847f != i5) {
                Object[] objArr2 = new Object[i5];
                objArr2[c] = Float.valueOf(f5 * 100.0f);
                m18458C = C2500p0.m18458C("%.2f%%", objArr2);
                i = c2338c.f9857p == i5 ? -m12158b(c2338c.f9848g) : m12158b(c2338c.f9848g);
            } else if (f5 >= 0.0f) {
                Object[] objArr3 = new Object[i5];
                objArr3[c] = Float.valueOf(f5 * f2);
                m18458C = C2500p0.m18458C("%.2fem", objArr3);
                i = 0;
            } else {
                Object[] objArr4 = new Object[i5];
                objArr4[c] = Float.valueOf(((-f5) - 1.0f) * f2);
                m18458C = C2500p0.m18458C("%.2fem", objArr4);
                i = 0;
                z = true;
                f = c2338c.f9851j;
                if (f == -3.4028235E38f) {
                    Object[] objArr5 = new Object[i5];
                    objArr5[0] = Float.valueOf(f * 100.0f);
                    str = C2500p0.m18458C("%.2f%%", objArr5);
                } else {
                    str = "fit-content";
                }
                String m12157c = m12157c(c2338c.f9844c);
                String m12154f = m12154f(c2338c.f9857p);
                String m12155e = c4557w0.m12155e(c2338c.f9855n, c2338c.f9856o);
                String m12273b = C4493d0.m12273b(!c2338c.f9853l ? c2338c.f9854m : c4557w0.f17488d.f9838d);
                int i7 = i;
                i2 = c2338c.f9857p;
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
                    i7 = m12158b;
                } else {
                    str2 = "width";
                    i4 = m12158b;
                }
                C4519q0.C4521b m12272a = C4519q0.m12272a(c2338c.f9843b, getContext().getResources().getDisplayMetrics().density);
                it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = it;
                    String str6 = (String) it.next();
                    String str7 = (String) hashMap.put(str6, (String) hashMap.get(str6));
                    C2469f.m18566f(str7 == null || str7.equals(hashMap.get(str6)));
                    it = it2;
                }
                sb.append(C2500p0.m18458C("<div style='position:absolute;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%);'>", str4, Float.valueOf(f4), str5, m18458C, str2, str, m12157c, m12154f, m12155e, m12273b, Integer.valueOf(i4), Integer.valueOf(i7)));
                sb.append(C2500p0.m18458C("<span class='%s'>", "default_bg"));
                sb.append(m12272a.f17316a);
                sb.append("</span>");
                sb.append("</div>");
                i6++;
                f2 = 1.2f;
                c = 0;
                c4557w0 = this;
                i5 = 1;
            }
            z = false;
            f = c2338c.f9851j;
            if (f == -3.4028235E38f) {
            }
            String m12157c2 = m12157c(c2338c.f9844c);
            String m12154f2 = m12154f(c2338c.f9857p);
            String m12155e2 = c4557w0.m12155e(c2338c.f9855n, c2338c.f9856o);
            String m12273b2 = C4493d0.m12273b(!c2338c.f9853l ? c2338c.f9854m : c4557w0.f17488d.f9838d);
            int i72 = i;
            i2 = c2338c.f9857p;
            String str32 = "right";
            String str42 = "left";
            String str52 = "top";
            if (i2 == 1) {
            }
            if (i2 != i3) {
            }
            str2 = "height";
            i4 = i72;
            i72 = m12158b;
            C4519q0.C4521b m12272a2 = C4519q0.m12272a(c2338c.f9843b, getContext().getResources().getDisplayMetrics().density);
            it = hashMap.keySet().iterator();
            while (it.hasNext()) {
            }
            sb.append(C2500p0.m18458C("<div style='position:absolute;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%);'>", str42, Float.valueOf(f4), str52, m18458C, str2, str, m12157c2, m12154f2, m12155e2, m12273b2, Integer.valueOf(i4), Integer.valueOf(i72)));
            sb.append(C2500p0.m18458C("<span class='%s'>", "default_bg"));
            sb.append(m12272a2.f17316a);
            sb.append("</span>");
            sb.append("</div>");
            i6++;
            f2 = 1.2f;
            c = 0;
            c4557w0 = this;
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
        this.f17486b.loadData(Base64.encodeToString(sb.toString().getBytes(C2665c.f12016c), 1), "text/html", "base64");
    }

    @Override // com.google.android.exoplayer2.p327ui.SubtitleView.AbstractC4481a
    /* renamed from: a */
    public void mo12159a(List<C2338c> list, C2337b c2337b, float f, int i, float f2) {
        this.f17488d = c2337b;
        this.f17489e = f;
        this.f17490f = i;
        this.f17491g = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C2338c c2338c = list.get(i2);
            if (c2338c.f9845d != null) {
                arrayList.add(c2338c);
            } else {
                arrayList2.add(c2338c);
            }
        }
        if (!this.f17487c.isEmpty() || !arrayList2.isEmpty()) {
            this.f17487c = arrayList2;
            m12152h();
        }
        this.f17485a.mo12159a(arrayList, c2337b, f, i, f2);
        invalidate();
    }

    /* renamed from: g */
    public void m12153g() {
        this.f17486b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.f17487c.isEmpty()) {
            return;
        }
        m12152h();
    }
}
