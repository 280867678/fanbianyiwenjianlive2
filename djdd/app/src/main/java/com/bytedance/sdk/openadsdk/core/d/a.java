package com.bytedance.sdk.openadsdk.core.d;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.a.b;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.c;
import com.bytedance.sdk.openadsdk.core.nativeexpress.h;
import com.bytedance.sdk.openadsdk.dislike.b;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import java.util.Map;

/* compiled from: TTInteractionExpressAdImpl.java */
/* loaded from: classes.dex */
public class a extends h {

    /* renamed from: a  reason: collision with root package name */
    private NativeExpressView f1976a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f1977b;

    /* renamed from: c  reason: collision with root package name */
    private k f1978c;

    /* renamed from: d  reason: collision with root package name */
    private TTNativeExpressAd.ExpressAdInteractionListener f1979d;

    /* renamed from: f  reason: collision with root package name */
    private TTNativeExpressAd.AdInteractionListener f1980f;

    /* renamed from: g  reason: collision with root package name */
    private TTAppDownloadListener f1981g;

    /* renamed from: h  reason: collision with root package name */
    private b f1982h;

    /* renamed from: i  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.downloadnew.core.a f1983i;

    /* renamed from: j  reason: collision with root package name */
    private Dialog f1984j;

    /* renamed from: k  reason: collision with root package name */
    private ImageView f1985k;
    private FrameLayout l;
    private String m = m1284("ﯪ퍬刴ﾚﯱ퍣刣ﾋﯪ퍭刮").intern();

    public a(Context context, k kVar, AdSlot adSlot) {
        this.f1977b = context;
        this.f1978c = kVar;
        this.f1976a = new NativeExpressView(context, kVar, adSlot, this.m);
        a(this.f1976a, this.f1978c);
    }

    /* renamed from: ًٌٌٌٍُُُُِِّْْْٕٕٜٕٜٟٜٖٕٖٞٔٓ٘ٚ٘ٔٔٚٝ٘ٝ٘ٓٔ  reason: not valid java name and contains not printable characters */
    private static int m1283(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-696286097);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍٍَََُِِِِّْٕٕٟٕٖٖٟٟٕٟٚٚٓ٘ٚٗٞٓٚٗٛٞٚٚ  reason: not valid java name and contains not printable characters */
    private static String m1284(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64387));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54018));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21056));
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
        NativeExpressView nativeExpressView = this.f1976a;
        if (nativeExpressView != null) {
            nativeExpressView.i();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public View getExpressAdView() {
        return this.f1976a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public List<FilterWord> getFilterWords() {
        k kVar = this.f1978c;
        if (kVar == null) {
            return null;
        }
        return kVar.L();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public int getImageMode() {
        k kVar = this.f1978c;
        if (kVar == null) {
            return -1;
        }
        return kVar.K();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public int getInteractionType() {
        k kVar = this.f1978c;
        if (kVar == null) {
            return -1;
        }
        return kVar.v();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public Map<String, Object> getMediaExtraInfo() {
        k kVar = this.f1978c;
        if (kVar != null) {
            return kVar.R();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void render() {
        this.f1976a.g();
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
            s.b(m1284("ﯧ퍫刡ﾓﯬ퍥剠ﾖﯰ팢刮ﾊﯯ퍮剬\uffdfﯳ퍮別ﾞﯰ퍧剠ﾜﯫ퍧刣ﾔ").intern());
            return;
        }
        tTDislikeDialogAbstract.setMaterialMeta(this.f1978c);
        NativeExpressView nativeExpressView = this.f1976a;
        if (nativeExpressView != null) {
            nativeExpressView.setOuterDislike(tTDislikeDialogAbstract);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        this.f1981g = tTAppDownloadListener;
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.f1983i;
        if (aVar != null) {
            aVar.a(this.f1981g);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setExpressInteractionListener(TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener) {
        this.f1979d = expressAdInteractionListener;
        this.f1976a.setExpressInteractionListener(expressAdInteractionListener);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void showInteractionExpressAd(@g0 Activity activity) {
        if (activity != null && !activity.isFinishing()) {
            if (Looper.getMainLooper() != Looper.myLooper()) {
                s.b(m1284("떎叿ը꒯蔼꤉\ude43諗ﮣ퍖刔ﾶﯭ퍶別ﾍﯢ퍡刴ﾖﯬ퍬刅ﾇﯳ퍰別ﾌﯰ퍃判\uffd1ﯰ퍪刯ﾈ\ufbca퍬刴ﾚﯱ퍣刣ﾋﯪ퍭刮ﾾﯧ").intern());
            } else {
                a(activity);
            }
        }
    }

    private void a(Activity activity, TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        if (this.f1982h == null) {
            this.f1982h = new b(activity, this.f1978c);
        }
        this.f1982h.setDislikeInteractionCallback(dislikeInteractionCallback);
        NativeExpressView nativeExpressView = this.f1976a;
        if (nativeExpressView != null) {
            nativeExpressView.setDislike(this.f1982h);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setExpressInteractionListener(TTNativeExpressAd.AdInteractionListener adInteractionListener) {
        this.f1980f = adInteractionListener;
        this.f1979d = adInteractionListener;
        this.f1976a.setExpressInteractionListener(adInteractionListener);
    }

    private com.bytedance.sdk.openadsdk.downloadnew.core.a a(k kVar) {
        if (kVar.v() == 4) {
            return com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f1977b, kVar, this.m);
        }
        return null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void a(@g0 NativeExpressView nativeExpressView, @g0 final k kVar) {
        this.f1978c = kVar;
        this.f1983i = a(kVar);
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.f1983i;
        if (aVar != null) {
            aVar.b();
            if (nativeExpressView.getContext() != null && (nativeExpressView.getContext() instanceof Activity)) {
                this.f1983i.a((Activity) nativeExpressView.getContext());
            }
        }
        d.a(kVar);
        EmptyView a2 = a(nativeExpressView);
        if (a2 == null) {
            a2 = new EmptyView(this.f1977b, nativeExpressView);
            nativeExpressView.addView(a2);
        }
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar2 = this.f1983i;
        if (aVar2 != null) {
            aVar2.a(a2);
        }
        a2.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.core.d.a.1
            /* renamed from: ًٌٍََُّّّْْْْْْٖٟٜٟٖٕٟٕٝٙٔٗٞٗٞٝٔٓ٘ٚٝٔٗٚٗ  reason: not valid java name and contains not printable characters */
            private static int m1285(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 829224085;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٌٍَُِِِّّّْْْٕٕٜٕٜٕٜٟٖٗٔٔٓٚٔٙٝٙٞٝٗٗ  reason: not valid java name and contains not printable characters */
            private static String m1286(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 45536));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 57326));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 39437));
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
                s.b(m1286("놴\udfba驄ﾑ놔\udf8b驿ﾞ놃\udf9a驤ﾐ놎\udfab驵ﾏ높\udf8b驾ﾌ놡\udf8a").intern(), m1286("놥\udf96驽ﾍ놅\udf9d驾ﾩ놉\udf8b驺\uffdf놏\udf80驚ﾖ놎\udf8a驢ﾈ놦\udf81驮ﾊ놓\udfad驥ﾞ놎\udf89驨ﾛ뇝").intern() + z);
                if (a.this.f1983i == null) {
                    return;
                }
                if (z) {
                    if (a.this.f1983i != null) {
                        a.this.f1983i.b();
                    }
                } else if (a.this.f1983i != null) {
                    a.this.f1983i.c();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void b() {
                if (a.this.f1983i != null) {
                    a.this.f1983i.d();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a() {
                if (a.this.f1983i != null) {
                    a.this.f1983i.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(View view) {
                s.b(m1286("놴\udfba驄ﾑ놔\udf8b驿ﾞ놃\udf9a驤ﾐ놎\udfab驵ﾏ높\udf8b驾ﾌ놡\udf8a").intern(), m1286("놥\udf96驽ﾍ놅\udf9d驾ﾩ놉\udf8b驺\uffdf놳\udfa6驂ﾨ").intern());
                d.a(a.this.f1977b, kVar, a.this.m, (Map<String, Object>) null);
                if (a.this.f1979d != null) {
                    a.this.f1979d.onAdShow(view, kVar.v());
                }
                if (kVar.O()) {
                    af.a(kVar, view);
                }
                if (!a.this.f2362e.getAndSet(true) && a.this.f1976a != null) {
                    ag.a(a.this.f1977b, a.this.f1978c, a.this.m, a.this.f1976a.getWebView());
                }
                if (a.this.f1976a != null) {
                    a.this.f1976a.h();
                }
            }
        });
        c cVar = new c(this.f1977b, kVar, this.m, 3);
        cVar.a(nativeExpressView);
        cVar.a(this.f1983i);
        this.f1976a.setClickListener(cVar);
        com.bytedance.sdk.openadsdk.core.nativeexpress.b bVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.b(this.f1977b, kVar, this.m, 3);
        bVar.a(nativeExpressView);
        bVar.a(this.f1983i);
        bVar.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.core.d.a.2
            /* renamed from: ًًٌٌٍٍََََُِِّّْٖٖٕٖٟٟٟٖ٘ٙٗ٘ٝٚٓٙٚٛٓٞٚٛٗٗ  reason: not valid java name and contains not printable characters */
            private static int m1287(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 622583007;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٍٍََُِِّْْٜٖٕٟٖٙ٘ٝٙٛٓٚٔٝٓٝٞٙٚٞٔٓٞٙٙٔٚ  reason: not valid java name and contains not printable characters */
            private static String m1288(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 5890));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 54043));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 41380));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.core.a.b.a
            public void a(View view, int i2) {
                if (i2 == 2 || i2 == 3 || i2 == 5) {
                    a.this.a();
                }
            }
        });
        this.f1976a.setClickCreativeListener(bVar);
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar3 = this.f1983i;
        if (aVar3 != null) {
            aVar3.a(this.f1981g);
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

    private void a(Activity activity) {
        if (this.f1984j == null) {
            this.f1984j = new l(activity, z.g(this.f1977b, m1284("ﯷ퍶刟ﾈﯤ퍝利ﾑﯰ퍧刲ﾋﯜ퍦利ﾞﯯ퍭刧").intern()));
            this.f1984j.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.core.d.a.3
                /* renamed from: ًًٌٍٍٍََُُِِّّّّّّْٖٜٜٜٝٗٗٔٝٛٝٔٙٗٝٙٞٞٝ٘٘  reason: not valid java name and contains not printable characters */
                private static int m1289(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 612238045;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٍُُُِِِْْْٜٟٜٟٖٕٟٕٕٕٕٔٗٙٝٚ٘ٓٚٚٙٞٝٔٓٞٓ  reason: not valid java name and contains not printable characters */
                private static String m1290(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 14768));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 50153));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 56177));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (a.this.f1983i != null) {
                        a.this.f1983i.d();
                    }
                }
            });
            this.f1984j.setContentView(z.f(this.f1977b, m1284("ﯷ퍶刟ﾖﯭ퍱別ﾍﯷ퍝別ﾇﯳ퍰別ﾌﯰ퍝刡ﾛﯜ퍮刡ﾆﯬ퍷刴").intern()));
            this.l = (FrameLayout) this.f1984j.findViewById(z.e(this.f1977b, m1284("ﯷ퍶刟ﾖﯭ퍱別ﾍﯷ퍝別ﾇﯳ퍰別ﾌﯰ퍝刡ﾛﯜ퍤刬").intern()));
            int b2 = ag.b(this.f1977b) / 3;
            this.l.setMinimumWidth(b2);
            this.l.setMinimumHeight(b2);
            this.l.addView(this.f1976a, new FrameLayout.LayoutParams(-1, -1));
            this.f1985k = (ImageView) this.f1984j.findViewById(z.e(this.f1977b, m1284("ﯷ퍶刟ﾖﯭ퍱別ﾍﯷ퍝別ﾇﯳ퍰別ﾌﯰ퍝判ﾖﯰ퍮利ﾔﯦ퍝利ﾜﯬ퍬刟ﾖﯮ퍥").intern()));
            int a2 = (int) ag.a(this.f1977b, 15.0f);
            ag.a(this.f1985k, a2, a2, a2, a2);
            this.f1985k.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.d.a.4
                /* renamed from: ًًًٌٌٍٍٍََُُُُِِّّْْٕٟٜٜٕٖٕٜٔٙٔ٘٘ٚٛ٘ٙٙٙٚ  reason: not valid java name and contains not printable characters */
                private static int m1291(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1724810961;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٍََُِِِِِِّّْْْٕٟٖٛٔٚٝ٘٘ٔٗٚٞٓٛٚٝٛٗٚٞٙ  reason: not valid java name and contains not printable characters */
                private static String m1292(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 47605));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 3774));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 46047));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    a.this.a();
                    if (a.this.f1980f != null) {
                        a.this.f1980f.onAdDismiss();
                    }
                    d.a(a.this.f1977b, a.this.f1978c, m1292("릜໐뎫ﾚ릇ໟ뎼ﾋ릜໑뎱").intern());
                }
            });
        }
        if (!this.f1984j.isShowing()) {
            this.f1984j.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Dialog dialog = this.f1984j;
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
