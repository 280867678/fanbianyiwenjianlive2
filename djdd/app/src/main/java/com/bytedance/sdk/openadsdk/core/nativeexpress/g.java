package com.bytedance.sdk.openadsdk.core.nativeexpress;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.dislike.b;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import java.util.Map;

/* compiled from: TTNativeExpressAdImpl.java */
/* loaded from: classes.dex */
public class g extends h {

    /* renamed from: a  reason: collision with root package name */
    protected NativeExpressView f2352a;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f2353b;

    /* renamed from: c  reason: collision with root package name */
    protected k f2354c;

    /* renamed from: d  reason: collision with root package name */
    protected String f2355d = m1494("ﯭ鎨쿰ﾚﯬ鎠쿶ﾠﯩ鎡").intern();

    /* renamed from: f  reason: collision with root package name */
    private TTNativeExpressAd.ExpressAdInteractionListener f2356f;

    /* renamed from: g  reason: collision with root package name */
    private TTAppDownloadListener f2357g;

    /* renamed from: h  reason: collision with root package name */
    private b f2358h;

    /* renamed from: i  reason: collision with root package name */
    private a f2359i;

    public g(Context context, k kVar, AdSlot adSlot) {
        this.f2353b = context;
        this.f2354c = kVar;
        a(context, kVar, adSlot);
    }

    /* renamed from: ٌٍٍٍٍَُِِّّّّْٕٖٖٖٖٟٜٝٔٔٙٔٝٚٔ٘ٙٓٗٔٙٝٗٓٛٝ  reason: not valid java name and contains not printable characters */
    private static int m1493(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-642024518);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٌٌٍََُُِِْْٟٟٕٖٟٟٕٕٖٝٗٝٓٛٓٞٚٓٙٝٔٔٔ٘  reason: not valid java name and contains not printable characters */
    private static String m1494(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64392));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37829));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53138));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void destroy() {
        NativeExpressView nativeExpressView = this.f2352a;
        if (nativeExpressView != null) {
            nativeExpressView.i();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public View getExpressAdView() {
        return this.f2352a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public List<FilterWord> getFilterWords() {
        k kVar = this.f2354c;
        if (kVar == null) {
            return null;
        }
        return kVar.L();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public int getImageMode() {
        k kVar = this.f2354c;
        if (kVar == null) {
            return -1;
        }
        return kVar.K();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public int getInteractionType() {
        k kVar = this.f2354c;
        if (kVar == null) {
            return -1;
        }
        return kVar.v();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public Map<String, Object> getMediaExtraInfo() {
        k kVar = this.f2354c;
        if (kVar != null) {
            return kVar.R();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void render() {
        this.f2352a.g();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setDislikeCallback(Activity activity, TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        if (dislikeInteractionCallback != null && activity != null) {
            a(activity, dislikeInteractionCallback);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setDislikeDialog(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        if (tTDislikeDialogAbstract == null) {
            s.b(m1494("ﯬ鎬쿳ﾓﯧ鎢쾲ﾖﯻ鏥쿼ﾊﯤ鎩쾾\uffdfﯸ鎩쿷ﾞﯻ鎠쾲ﾜﯠ鎠쿱ﾔ").intern());
            return;
        }
        tTDislikeDialogAbstract.setMaterialMeta(this.f2354c);
        NativeExpressView nativeExpressView = this.f2352a;
        if (nativeExpressView != null) {
            nativeExpressView.setOuterDislike(tTDislikeDialogAbstract);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        this.f2357g = tTAppDownloadListener;
        a aVar = this.f2359i;
        if (aVar != null) {
            aVar.a(this.f2357g);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setExpressInteractionListener(TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener) {
        this.f2356f = expressAdInteractionListener;
        this.f2352a.setExpressInteractionListener(expressAdInteractionListener);
    }

    public void a(Context context, k kVar, AdSlot adSlot) {
        this.f2352a = new NativeExpressView(context, kVar, adSlot, this.f2355d);
        a(this.f2352a, this.f2354c);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setExpressInteractionListener(TTNativeExpressAd.AdInteractionListener adInteractionListener) {
        this.f2356f = adInteractionListener;
        this.f2352a.setExpressInteractionListener(adInteractionListener);
    }

    private void a(Activity activity, TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        if (this.f2358h == null) {
            this.f2358h = new b(activity, this.f2354c);
        }
        this.f2358h.setDislikeInteractionCallback(dislikeInteractionCallback);
        NativeExpressView nativeExpressView = this.f2352a;
        if (nativeExpressView != null) {
            nativeExpressView.setDislike(this.f2358h);
        }
    }

    private a a(k kVar) {
        if (kVar.v() == 4) {
            return com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f2353b, kVar, this.f2355d);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"ClickableViewAccessibility"})
    public void a(@g0 NativeExpressView nativeExpressView, @g0 final k kVar) {
        this.f2354c = kVar;
        this.f2359i = a(kVar);
        a aVar = this.f2359i;
        if (aVar != null) {
            aVar.b();
            if (nativeExpressView.getContext() != null && (nativeExpressView.getContext() instanceof Activity)) {
                this.f2359i.a((Activity) nativeExpressView.getContext());
            }
        }
        d.a(kVar);
        EmptyView a2 = a(nativeExpressView);
        if (a2 == null) {
            a2 = new EmptyView(this.f2353b, nativeExpressView);
            nativeExpressView.addView(a2);
        }
        a aVar2 = this.f2359i;
        if (aVar2 != null) {
            aVar2.a(a2);
        }
        a2.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.g.1
            /* renamed from: ًًًٌٌٍََُِِِّّٕٟٖٟٟٜٖٟٟٓٛٙٞ٘ٙ٘ٓٛٙٙٛٓٝٔ٘ٝ  reason: not valid java name and contains not printable characters */
            private static int m1495(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-641281614);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌٍَََُُُِّّّْٜٜٖٕٟٜٜٕٜٛٓٗٗٞٝ٘ٙٔٞ٘ٞٙٞ  reason: not valid java name and contains not printable characters */
            private static String m1496(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 65110));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 24337));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 57052));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(boolean z) {
                if (g.this.f2359i == null) {
                    return;
                }
                if (z) {
                    if (g.this.f2359i != null) {
                        g.this.f2359i.b();
                    }
                } else if (g.this.f2359i != null) {
                    g.this.f2359i.c();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void b() {
                if (g.this.f2359i != null) {
                    g.this.f2359i.d();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a() {
                if (g.this.f2359i != null) {
                    g.this.f2359i.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(View view) {
                g gVar;
                NativeExpressView nativeExpressView2;
                s.b(m1496("︂彅\ude92ﾞ︢彸\udeaaﾚ︓彩\udeacﾍ︳形\udeafﾾ︲").intern(), m1496("︓彩\udeacﾍ︳形\udeafﾩ︿彴\udeab\uffdf︅彙\ude93ﾨ").intern());
                g gVar2 = g.this;
                d.a(gVar2.f2353b, kVar, gVar2.f2355d, (Map<String, Object>) null);
                if (g.this.f2356f != null) {
                    g.this.f2356f.onAdShow(view, kVar.v());
                }
                if (kVar.O()) {
                    af.a(kVar, view);
                }
                if (!g.this.f2362e.getAndSet(true) && (nativeExpressView2 = (gVar = g.this).f2352a) != null) {
                    ag.a(gVar.f2353b, gVar.f2354c, gVar.f2355d, nativeExpressView2.getWebView());
                }
                NativeExpressView nativeExpressView3 = g.this.f2352a;
                if (nativeExpressView3 != null) {
                    nativeExpressView3.h();
                }
            }
        });
        Context context = this.f2353b;
        String str = this.f2355d;
        c cVar = new c(context, kVar, str, af.a(str));
        cVar.a(nativeExpressView);
        cVar.a(this.f2359i);
        cVar.a(this);
        this.f2352a.setClickListener(cVar);
        Context context2 = this.f2353b;
        String str2 = this.f2355d;
        b bVar = new b(context2, kVar, str2, af.a(str2));
        bVar.a(nativeExpressView);
        bVar.a(this.f2359i);
        bVar.a(this);
        this.f2352a.setClickCreativeListener(bVar);
        a aVar3 = this.f2359i;
        if (aVar3 != null) {
            aVar3.a(this.f2357g);
        }
        a2.setNeedCheckingShow(true);
    }

    private EmptyView a(ViewGroup viewGroup) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }
}
