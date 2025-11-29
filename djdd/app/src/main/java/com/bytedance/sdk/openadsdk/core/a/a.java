package com.bytedance.sdk.openadsdk.core.a;

import a.b.a.g0;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.a.b;
import com.bytedance.sdk.openadsdk.core.ab;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.af;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.WeakReference;

/* compiled from: ClickCreativeListener.java */
/* loaded from: classes.dex */
public class a extends b {
    private int A;

    /* renamed from: a  reason: collision with root package name */
    private boolean f1915a = true;
    private boolean y = false;
    private TTDrawFeedAd.DrawVideoListener z;

    public a(@g0 Context context, @g0 k kVar, @g0 String str, int i2) {
        super(context, kVar, str, i2);
    }

    private boolean c(View view) {
        if (view == null) {
            return false;
        }
        if (view instanceof NativeVideoTsView) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i2 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i2 >= viewGroup.getChildCount()) {
                return false;
            }
            if (c(viewGroup.getChildAt(i2))) {
                return true;
            }
            i2++;
        }
    }

    /* renamed from: ًٌٌٍَُُُِِْْٕٟٕٟٕٜٕٟٜٖٕٖٓٔٔٞٗٞ٘ٝٙٝٔٚٞٝ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m1239(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-792666378);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌَُُِِِِّْٟٟٜٟٖٜٙٙٙٔٔٛٚٝٙٗٔٔٗٔ٘ٓٓٚ٘ٛٙ  reason: not valid java name and contains not printable characters */
    private static String m1240(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 47928));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13369));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10677));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        this.z = drawVideoListener;
    }

    public void b(boolean z) {
        this.y = z;
    }

    private boolean b() {
        if (this.f1917c == null || a()) {
            return false;
        }
        if (this.f1917c.K() != 5 && this.f1917c.K() != 15) {
            return false;
        }
        if (this.A == 0) {
            this.A = af.c(this.f1917c.J());
        }
        int i2 = this.A;
        return i2 == 1 || i2 == 2 || i2 == 5;
    }

    public void a(boolean z) {
        this.f1915a = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.a.b, com.bytedance.sdk.openadsdk.core.a.c
    public void a(View view, int i2, int i3, int i4, int i5) {
        TTDrawFeedAd.DrawVideoListener drawVideoListener;
        if (b() && c(view)) {
            super.a(view, i2, i3, i4, i5);
        } else if (this.f1916b != null) {
            long j2 = this.t;
            long j3 = this.u;
            WeakReference<View> weakReference = this.f1920f;
            View view2 = weakReference == null ? null : weakReference.get();
            WeakReference<View> weakReference2 = this.f1921g;
            this.f1922h = a(i2, i3, i4, i5, j2, j3, view2, weakReference2 == null ? null : weakReference2.get());
            int v = this.f1917c.v();
            if (v == 2 || v == 3) {
                if (this.f1924j != null || this.y) {
                    d.a(this.f1916b, m1240("뭛㑕⧜ﾜ뭓㑦⧗ﾊ뭌㑍⧚ﾑ").intern(), this.f1917c, this.f1922h, this.f1918d, true, this.n);
                }
                ab.a(true);
                Context context = this.f1916b;
                k kVar = this.f1917c;
                int i6 = this.f1919e;
                boolean a2 = ab.a(context, kVar, i6, this.f1924j, this.o, af.a(i6), this.m, true);
                if (this.f1915a) {
                    d.a(this.f1916b, m1240("뭛㑕⧜ﾜ뭓").intern(), this.f1917c, this.f1922h, this.f1918d, a2, this.n);
                }
            } else if (v != 4) {
                if (v != 5) {
                    v = -1;
                } else {
                    String a3 = a(this.f1918d);
                    if (!TextUtils.isEmpty(a3)) {
                        d.a(this.f1916b, m1240("뭛㑕⧜ﾜ뭓㑦⧖ﾞ뭔㑕").intern(), this.f1917c, this.f1922h, a3, true, this.n);
                    }
                    d.a(this.f1916b, m1240("뭛㑕⧜ﾜ뭓").intern(), this.f1917c, this.f1922h, this.f1918d, af.e(view.getContext(), this.f1917c.A()), this.n);
                }
            } else if (!this.f1917c.l() || (this.f1924j == null && this.o == null)) {
                com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.m;
                if (aVar != null) {
                    aVar.h();
                    if (this.f1915a && this.m.e()) {
                        d.a(this.f1916b, m1240("뭛㑕⧜ﾜ뭓").intern(), this.f1917c, this.f1922h, this.f1918d, true, this.n);
                    }
                }
            } else {
                boolean a4 = ab.a(this.f1916b, this.f1917c, this.f1919e, this.f1924j, this.o, this.f1918d, this.m, true);
                if (this.f1915a) {
                    d.a(this.f1916b, m1240("뭛㑕⧜ﾜ뭓").intern(), this.f1917c, this.f1922h, this.f1918d, a4, this.n);
                }
            }
            b.a aVar2 = this.f1923i;
            if (aVar2 != null) {
                aVar2.a(view, v);
            }
            if (af.a(this.f1917c) && (drawVideoListener = this.z) != null) {
                drawVideoListener.onClick();
            }
        }
    }

    private boolean a() {
        return this instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private String a(String str) {
        char c2;
        int hashCode = str.hashCode();
        String intern = m1240("뭋㑉⧙ﾞ뭋㑑⧪ﾞ뭜").intern();
        switch (hashCode) {
            case -1695837674:
                if (str.equals(m1240("뭚㑘⧛ﾑ뭝㑋⧪ﾞ뭜").intern())) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -712491894:
                if (str.equals(m1240("뭝㑔⧗ﾚ뭜㑜⧑ﾠ뭙㑝").intern())) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 174971131:
                if (str.equals(intern)) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 1844104722:
                if (str.equals(m1240("뭑㑗⧁ﾚ뭊㑘⧖ﾋ뭑㑖⧛").intern())) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 1912999166:
                if (str.equals(m1240("뭜㑋⧔ﾈ뭧㑘⧑").intern())) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 2091589896:
                if (str.equals(m1240("뭋㑕⧜ﾛ뭝㑦⧗ﾞ뭖㑗⧐ﾍ뭧㑘⧑").intern())) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0 || c2 == 1) {
            return m1240("뭞㑜⧐ﾛ뭧㑚⧔ﾓ뭔").intern();
        }
        return (c2 == 2 || c2 == 3) ? m1240("뭚㑘⧛ﾑ뭝㑋⧪ﾜ뭙㑕⧙").intern() : c2 != 4 ? c2 != 5 ? "" : intern : m1240("뭑㑗⧁ﾚ뭊㑘⧖ﾋ뭑㑖⧛ﾠ뭛㑘⧙ﾓ").intern();
    }
}
