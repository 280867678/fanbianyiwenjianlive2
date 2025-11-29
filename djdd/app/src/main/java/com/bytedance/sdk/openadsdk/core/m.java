package com.bytedance.sdk.openadsdk.core;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.a.b;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import java.util.Map;

/* compiled from: InteractionManager.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final k f2292a;

    /* renamed from: b  reason: collision with root package name */
    private a f2293b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f2294c;

    /* renamed from: d  reason: collision with root package name */
    private final TTNativeAd f2295d;

    /* renamed from: e  reason: collision with root package name */
    private String f2296e;

    public m(Context context, TTNativeAd tTNativeAd, k kVar, String str) {
        this.f2296e = m1449("숫욮㷦ﾚ숪욦㷠ﾠ숯욧").intern();
        this.f2295d = tTNativeAd;
        this.f2292a = kVar;
        this.f2294c = context;
        this.f2296e = str;
        if (this.f2292a.v() == 4) {
            this.f2293b = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f2294c, this.f2292a, this.f2296e);
        }
    }

    /* renamed from: ًًٌٍٍٍَُُِِِّّْٟٕٖٖٜٕ٘ٞٝٚٔٗٙٔٔٔٓٝٓٗٙٔٛ٘٘  reason: not valid java name and contains not printable characters */
    private static String m1449(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49742));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 50883));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15748));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍَُُُُّّّْْْٕٟٜٜٜٕٜٟٖٟٞٙٛٔٓٓٗٚٗٙٙ٘ٙٞ  reason: not valid java name and contains not printable characters */
    private static int m1450(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2089905579);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(@g0 Activity activity) {
        a aVar = this.f2293b;
        if (aVar != null) {
            aVar.a(activity);
        }
    }

    public a a() {
        return this.f2293b;
    }

    public void a(@g0 ViewGroup viewGroup, List<View> list, @h0 List<View> list2, @h0 View view, final TTNativeAd.AdInteractionListener adInteractionListener) {
        a aVar = this.f2293b;
        if (aVar != null) {
            aVar.b();
        }
        d.a(this.f2292a);
        EmptyView a2 = a(viewGroup);
        if (a2 == null) {
            a2 = new EmptyView(this.f2294c, viewGroup);
            viewGroup.addView(a2);
        }
        a2.a();
        a2.setRefClickViews(list);
        a2.setRefCreativeViews(list2);
        a aVar2 = this.f2293b;
        if (aVar2 != null) {
            aVar2.a(a2);
        }
        Context context = this.f2294c;
        k kVar = this.f2292a;
        String str = this.f2296e;
        b bVar = new b(context, kVar, str, af.a(str));
        bVar.a(viewGroup);
        bVar.b(view);
        bVar.a(this.f2293b);
        bVar.a(this.f2295d);
        bVar.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.core.m.1
            /* renamed from: ًًٌٌَََََُُِّّّْٕٟٜٟٕٕٖٕٟٔٙٞ٘ٛٔٚ٘٘ٚٔٛٓٞ٘  reason: not valid java name and contains not printable characters */
            private static String m1451(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 11079));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 19621));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 23735));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًٌٌٌٌَََُُِْْْْٖٖٟٟٕٕٜٟٜٜٗٚٗ٘ٓٞٔٚٓٓٓ٘  reason: not valid java name and contains not printable characters */
            private static int m1452(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1777930235);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.a.b.a
            public void a(View view2, int i2) {
                TTNativeAd.AdInteractionListener adInteractionListener2 = adInteractionListener;
                if (adInteractionListener2 != null) {
                    adInteractionListener2.onAdClicked(view2, m.this.f2295d);
                }
            }
        });
        Context context2 = this.f2294c;
        k kVar2 = this.f2292a;
        String str2 = this.f2296e;
        com.bytedance.sdk.openadsdk.core.a.a aVar3 = new com.bytedance.sdk.openadsdk.core.a.a(context2, kVar2, str2, af.a(str2));
        aVar3.a(viewGroup);
        aVar3.b(view);
        aVar3.a(this.f2293b);
        aVar3.a(this.f2295d);
        aVar3.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.core.m.2
            /* renamed from: ًٌٌٌٍٍٍٍُُِِّْٟٟٜٕٟٖٟٜٙٓٔٛٙٓٚٞٓٓٗٔٔ٘ٙٙ٘ٛ  reason: not valid java name and contains not printable characters */
            private static String m1453(String str3) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str3.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 25167));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 39083));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 30051));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٌٍٍََََُِِّّّّْْْٜٖٕٟٕٟٜٜٔٔٙٛٓٗٚٛٛٓٗ٘  reason: not valid java name and contains not printable characters */
            private static int m1454(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-942745046);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.a.b.a
            public void a(View view2, int i2) {
                TTNativeAd.AdInteractionListener adInteractionListener2 = adInteractionListener;
                if (adInteractionListener2 != null) {
                    adInteractionListener2.onAdCreativeClick(view2, m.this.f2295d);
                }
            }
        });
        a2.a(list, bVar);
        a2.a(list2, aVar3);
        a2.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.core.m.3
            /* renamed from: ًًًٍٍٍَِِِِّّّْْْٜٖٕٕٟٕٜٜٖ٘٘ٓٗ٘٘ٛٚٚٗٗٚٝٓ  reason: not valid java name and contains not printable characters */
            private static String m1455(String str3) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str3.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 64490));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 17858));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 34385));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٍَُُُُِِْْْٕٜٜٕٖٔٛٓٙٞٙٞٙٛٚٞٚٚٞٚٗٙٝٓٙٞ  reason: not valid java name and contains not printable characters */
            private static int m1456(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-506752985);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(boolean z) {
                if (m.this.f2293b == null) {
                    return;
                }
                if (z) {
                    m.this.f2293b.b();
                } else {
                    m.this.f2293b.c();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void b() {
                if (m.this.f2293b != null) {
                    m.this.f2293b.d();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a() {
                if (m.this.f2293b != null) {
                    m.this.f2293b.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(View view2) {
                d.a(m.this.f2294c, m.this.f2292a, m.this.f2296e, (Map<String, Object>) null);
                TTNativeAd.AdInteractionListener adInteractionListener2 = adInteractionListener;
                if (adInteractionListener2 != null) {
                    adInteractionListener2.onAdShow(m.this.f2295d);
                }
                if (m.this.f2292a.O()) {
                    af.a(m.this.f2292a, view2);
                }
            }
        });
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

    public void a(TTAppDownloadListener tTAppDownloadListener) {
        a aVar = this.f2293b;
        if (aVar != null) {
            aVar.a(tTAppDownloadListener);
        }
    }
}
