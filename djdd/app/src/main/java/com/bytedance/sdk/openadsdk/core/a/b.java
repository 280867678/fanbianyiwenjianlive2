package com.bytedance.sdk.openadsdk.core.a;

import a.b.a.g0;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.ab;
import com.bytedance.sdk.openadsdk.core.e.e;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: ClickListener.java */
/* loaded from: classes.dex */
public class b extends c {

    /* renamed from: c  reason: collision with root package name */
    protected final k f1917c;

    /* renamed from: d  reason: collision with root package name */
    protected final String f1918d;

    /* renamed from: e  reason: collision with root package name */
    protected final int f1919e;

    /* renamed from: f  reason: collision with root package name */
    protected WeakReference<View> f1920f;

    /* renamed from: g  reason: collision with root package name */
    protected WeakReference<View> f1921g;

    /* renamed from: h  reason: collision with root package name */
    protected e f1922h;

    /* renamed from: i  reason: collision with root package name */
    protected a f1923i;

    /* renamed from: j  reason: collision with root package name */
    protected TTNativeAd f1924j;

    /* renamed from: k  reason: collision with root package name */
    protected c f1925k;
    protected com.bytedance.sdk.openadsdk.downloadnew.core.a m;
    protected Map<String, Object> n;
    protected TTNativeExpressAd o;
    protected boolean l = false;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f1916b = n.a();

    /* compiled from: ClickListener.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًٌٍٍٍََََُُُُِّٕٖٜٕٟٟٟٖٜٕٕٕٝٔٔٞٔ٘ٞ٘٘٘ٚٛ  reason: not valid java name and contains not printable characters */
        private static int m1243(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1391902027);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٍََِّْْٕٖٜٜٕٟٖٖٖٖٙ٘ٓٞٞ٘ٚٓٚٛٚٞ٘ٗٓ٘ٙٙٝ  reason: not valid java name and contains not printable characters */
        private static String m1244(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 5977));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54949));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 5352));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(View view, int i2);
    }

    public b(@g0 Context context, @g0 k kVar, @g0 String str, int i2) {
        this.f1917c = kVar;
        this.f1918d = str;
        this.f1919e = i2;
    }

    /* renamed from: ًٌٌََََُِّّّّْٟٜٕٕٜ٘ٞٝ٘ٔٛٚ٘٘ٞٗٚٞٝٗٔ٘ٝٗٞٚ  reason: not valid java name and contains not printable characters */
    private static int m1241(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1742997199);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍَُُُِِِِّّّّْْْٖٖٔ٘ٚٔٝٛ٘ٙٗٞٔ٘ٓٙٗ٘ٝٔٞ  reason: not valid java name and contains not printable characters */
    private static String m1242(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61585));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 15886));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53867));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(com.bytedance.sdk.openadsdk.downloadnew.core.a aVar) {
        this.m = aVar;
    }

    public void b(View view) {
        this.f1921g = new WeakReference<>(view);
    }

    public void c(boolean z) {
        this.l = z;
    }

    public void a(TTNativeAd tTNativeAd) {
        this.f1924j = tTNativeAd;
    }

    public void a(TTNativeExpressAd tTNativeExpressAd) {
        this.o = tTNativeExpressAd;
    }

    public void a(c cVar) {
        this.f1925k = cVar;
    }

    public void a(a aVar) {
        this.f1923i = aVar;
    }

    public void a(View view) {
        this.f1920f = new WeakReference<>(view);
    }

    public void a(Map<String, Object> map) {
        this.n = map;
    }

    @Override // com.bytedance.sdk.openadsdk.core.a.c
    public void a(View view, int i2, int i3, int i4, int i5) {
        String str;
        k kVar;
        if (this.f1916b != null) {
            long j2 = this.t;
            long j3 = this.u;
            WeakReference<View> weakReference = this.f1920f;
            View view2 = weakReference == null ? null : weakReference.get();
            WeakReference<View> weakReference2 = this.f1921g;
            this.f1922h = a(i2, i3, i4, i5, j2, j3, view2, weakReference2 == null ? null : weakReference2.get());
            a aVar = this.f1923i;
            if (aVar != null) {
                aVar.a(view, -1);
            }
            boolean l = this.f1917c.l();
            if (l) {
                str = this.f1918d;
            } else {
                str = af.a(this.f1919e);
            }
            boolean a2 = ab.a(this.f1916b, this.f1917c, this.f1919e, this.f1924j, this.o, str, this.m, l);
            if (a2 || (kVar = this.f1917c) == null || kVar.I() == null || this.f1917c.I().c() != 2) {
                d.a(this.f1916b, m1242("\uf0f2㹢툂ﾜ\uf0fa").intern(), this.f1917c, this.f1922h, this.f1918d, a2, this.n);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public e a(int i2, int i3, int i4, int i5, long j2, long j3, View view, View view2) {
        return new e.a().d(i2).c(i3).b(i4).a(i5).b(j2).a(j3).b(ag.a(view)).a(ag.a(view2)).c(ag.b(view)).d(ag.b(view2)).e(this.v).f(this.w).g(this.x).a();
    }
}
