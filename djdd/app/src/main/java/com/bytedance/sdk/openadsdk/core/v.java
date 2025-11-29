package com.bytedance.sdk.openadsdk.core;

import a.b.a.g0;
import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.i.j;
import com.bytedance.sdk.openadsdk.core.nativeexpress.a;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.d;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.h;
import com.bytedance.sdk.openadsdk.h.f.b;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.w;
import com.github.mjdev.libaums.g.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TTAdNativeImpl.java */
/* loaded from: classes.dex */
public class v implements TTAdNative {

    /* renamed from: a  reason: collision with root package name */
    private final o f2421a = n.f();

    /* renamed from: b  reason: collision with root package name */
    private final Context f2422b;

    public v(Context context) {
        this.f2422b = context;
    }

    private void b(AdSlot adSlot) {
        a(adSlot);
        w.a(adSlot.getNativeAdType() > 0, m1542("冼훘\u1f16肑薎⋡윷諠倆\u1ae9\ue22c莄姲놯\ue246궲歖ⶢ铼ﾦษ仦铷ﾽุ仭铦ﾺหᨯ铼ﾦษ仦铷ﾶื价铭ﾭุ仠铼ﾶึ仭铷ﾾ\u0e3d").intern());
    }

    private void c(AdSlot adSlot) {
        a(adSlot);
        w.a(adSlot.getNativeAdType() == 0, m1542("薎⋡϶걠筦ნ샢襻爂ᤨ殤琈岆슠\ue180ﾌผ仗铦ﾞญ今铞ﾚุ仇铼ﾆฉ仆钀ￖ毀≶").intern());
    }

    /* renamed from: ًًٌٌٌٍٍَََِِّّّْْْٜٟٕٕٟٜٖٟٗٔٓٚٝ٘ٚٚٝ٘ٗٓٔٝ  reason: not valid java name and contains not printable characters */
    private static int m1541(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 225190646;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٌٌٌَُُِّٕٟٜٟٟٖٕٟٖٕٖٝٓٝٔٗ٘ٛٓٚٛٗٔٞٛٞ٘  reason: not valid java name and contains not printable characters */
    private static String m1542(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3705));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 20131));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38056));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadBannerAd(AdSlot adSlot, @g0 TTAdNative.BannerAdListener bannerAdListener) {
        if (!a(bannerAdListener)) {
            c(adSlot);
            try {
                Method a2 = ae.a(m1542("บ仌铅\uffd1ป仚铜ﾚฝ仂铆ﾜผ亍铛ﾛฒ亍铇ﾏผ仍铉ﾛช仇铃\uffd1อ价铫ￎษ仑铇ﾇ\u0e00").intern(), m1542("ต仌铉ﾛ").intern(), Context.class, AdSlot.class, TTAdNative.BannerAdListener.class);
                if (a2 != null) {
                    a2.invoke(null, this.f2422b, adSlot, bannerAdListener);
                }
            } catch (Throwable th) {
                s.b(m1542("อ价铩ﾛื仂铜ﾖฏ仆铡ﾒฉ仏").intern(), m1542("ป仂铆ﾑผ仑针ﾜถ从铘ﾐท仆铆ﾋ๙从铉ﾆป仆针ﾑถ仗针ﾚก今铛ﾋ๕亃铘ﾓช亃铋ﾗผ什铃").intern(), th);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadBannerExpressAd(AdSlot adSlot, @g0 TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (!a(nativeExpressAdListener)) {
            adSlot.setNativeAdType(1);
            a.a(this.f2422b).a(adSlot, 1, nativeExpressAdListener, c.TRANSFER_TIMEOUT);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadDrawFeedAd(AdSlot adSlot, @g0 final TTAdNative.DrawFeedAdListener drawFeedAdListener) {
        if (!a(drawFeedAdListener)) {
            a(adSlot);
            this.f2421a.a(adSlot, (l) null, 9, new o.b() { // from class: com.bytedance.sdk.openadsdk.core.v.2
                /* renamed from: ًًُِِِِّّّْْْٖٟٟٖٟٟٜٜٜٕٖٜٖٚٔٗٔٔٗٞٞٚٞٞٛٔٗ  reason: not valid java name and contains not printable characters */
                private static String m1545(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 65288));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 25544));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 43438));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٍٍُُّّْْْٖٕٟٟٖٟٖٙٗٛٝٓٓ٘ٔٔٞٚ٘ٔٝٙٗٝ٘ٙٚٚٗٚٝ  reason: not valid java name and contains not printable characters */
                private static int m1546(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1030063151;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.b
                public void a(int i2, String str) {
                    drawFeedAdListener.onError(i2, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.b
                public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                    if (aVar.c() == null || aVar.c().isEmpty()) {
                        drawFeedAdListener.onError(-3, g.a(-3));
                        return;
                    }
                    List<k> c2 = aVar.c();
                    ArrayList arrayList = new ArrayList(c2.size());
                    for (k kVar : c2) {
                        if (kVar.T()) {
                            arrayList.add(new x(v.this.f2422b, kVar, 9));
                        }
                        if (kVar.K() == 5 || kVar.K() == 15) {
                            if (!(kVar.t() == null || kVar.t().g() == null)) {
                                int d2 = af.d(kVar.J());
                                if (n.h().a(String.valueOf(d2)) && n.h().o(String.valueOf(d2))) {
                                    com.bytedance.sdk.openadsdk.h.f.a.a().a(new b().a(kVar.t().g()).a(512000).b(kVar.t().j()));
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        drawFeedAdListener.onDrawFeedAdLoad(arrayList);
                    } else {
                        drawFeedAdListener.onError(-4, g.a(-4));
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadExpressDrawFeedAd(AdSlot adSlot, @g0 TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (!a(nativeExpressAdListener)) {
            a.a(this.f2422b).a(adSlot, 9, nativeExpressAdListener, c.TRANSFER_TIMEOUT);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadFeedAd(final AdSlot adSlot, @g0 final TTAdNative.FeedAdListener feedAdListener) {
        if (!a(feedAdListener)) {
            c(adSlot);
            this.f2421a.a(adSlot, (l) null, 5, new o.b() { // from class: com.bytedance.sdk.openadsdk.core.v.1
                /* renamed from: ًٌٍُُُِِِِِّٖٖٕٜٟٜٖٟٕٕٜٟٖٙٚٗٛٞٞٚ٘ٗٗٓٙٞٛٝ  reason: not valid java name and contains not printable characters */
                private static String m1543(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 46128));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 42154));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 1370));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٍَََُُِِّْْٕٖٖٜٕٖٚ٘ٚٛٝٙٔٛٞٚٚٙٛ٘ٓٛٞٚٓٝٚ  reason: not valid java name and contains not printable characters */
                private static int m1544(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1059729128;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.b
                public void a(int i2, String str) {
                    feedAdListener.onError(i2, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.b
                public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                    if (aVar.c() == null || aVar.c().isEmpty()) {
                        feedAdListener.onError(-3, g.a(-3));
                        return;
                    }
                    List<k> c2 = aVar.c();
                    ArrayList arrayList = new ArrayList(c2.size());
                    for (k kVar : c2) {
                        if (kVar.T()) {
                            arrayList.add(new y(v.this.f2422b, kVar, 5, adSlot));
                        }
                        if (!(kVar.K() != 5 || kVar.t() == null || kVar.t().g() == null)) {
                            int d2 = af.d(kVar.J());
                            if (n.h().a(String.valueOf(d2)) && n.h().o(String.valueOf(d2))) {
                                com.bytedance.sdk.openadsdk.h.f.a.a().a(new b().a(kVar.t().g()).a(204800).b(kVar.t().j()));
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        feedAdListener.onFeedAdLoad(arrayList);
                    } else {
                        feedAdListener.onError(-4, g.a(-4));
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadFullScreenVideoAd(AdSlot adSlot, @g0 TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        if (!a(fullScreenVideoAdListener)) {
            d.a(this.f2422b).a(adSlot, fullScreenVideoAdListener);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadInteractionAd(AdSlot adSlot, @g0 final TTAdNative.InteractionAdListener interactionAdListener) {
        if (!a(interactionAdListener)) {
            c(adSlot);
            this.f2421a.a(adSlot, (l) null, 2, new o.b() { // from class: com.bytedance.sdk.openadsdk.core.v.4
                /* renamed from: ًٌٌٌٍٍٍََُُِِّّْْْٕٕٜٟٕٖٖٖٕٟٛٔ٘ٞٞ٘ٞٙٚٞٚٛ  reason: not valid java name and contains not printable characters */
                private static String m1551(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 23701));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 25514));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 32652));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٌٌٍٍٍٍٍَُِّّْْٟٖٖٕٟٕٖٖٖٟٔٛٞٓٛٓٞٞٞٗٓٓٞ  reason: not valid java name and contains not printable characters */
                private static int m1552(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 854714690;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.b
                public void a(int i2, String str) {
                    interactionAdListener.onError(i2, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.b
                public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                    if (aVar.c() == null || aVar.c().isEmpty()) {
                        interactionAdListener.onError(-3, g.a(-3));
                        return;
                    }
                    k kVar = aVar.c().get(0);
                    if (kVar.T()) {
                        final z zVar = new z(v.this.f2422b, kVar);
                        zVar.a(new j() { // from class: com.bytedance.sdk.openadsdk.core.v.4.1
                            /* renamed from: ًًٌٍٍٍٍٍََِِّْٜٕٕٟٕٖٜٜٚٝٓٝٞٔٛٓٙٓٞٛٔ٘ٙٓٛٗ  reason: not valid java name and contains not printable characters */
                            private static String m1553(String str) {
                                StringBuilder sb = new StringBuilder();
                                char[] charArray = str.toCharArray();
                                for (int i2 = 0; i2 < charArray.length; i2++) {
                                    switch (i2 % 4) {
                                        case 0:
                                            sb.append((char) (charArray[i2] ^ 2125));
                                            break;
                                        case 1:
                                            sb.append((char) (charArray[i2] ^ 43525));
                                            break;
                                        case 2:
                                            sb.append((char) (charArray[i2] ^ 50003));
                                            break;
                                        default:
                                            sb.append((char) (charArray[i2] ^ 65535));
                                            break;
                                    }
                                }
                                return sb.toString();
                            }

                            /* renamed from: ًٌٍََُُُِِّّْٟٜٕٜٟٕٜٖٝٚٝٗٛ٘ٚٝٛٙٞٚٞٔٓٝٗٙٚ  reason: not valid java name and contains not printable characters */
                            private static int m1554(int i2) {
                                int[] iArr = new int[4];
                                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                                for (int i3 = 0; i3 < iArr.length; i3++) {
                                    iArr[i3] = iArr[i3] ^ (-1332534629);
                                }
                                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                            }

                            @Override // com.bytedance.sdk.openadsdk.core.j
                            public void a() {
                                interactionAdListener.onInteractionAdLoad(zVar);
                            }

                            @Override // com.bytedance.sdk.openadsdk.core.j
                            public void b() {
                                interactionAdListener.onError(-6, g.a(-6));
                            }
                        });
                        return;
                    }
                    interactionAdListener.onError(-4, g.a(-4));
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadInteractionExpressAd(AdSlot adSlot, @g0 TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (!a(nativeExpressAdListener)) {
            adSlot.setNativeAdType(2);
            a.a(this.f2422b).a(adSlot, 2, nativeExpressAdListener, c.TRANSFER_TIMEOUT);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadNativeAd(final AdSlot adSlot, @g0 final TTAdNative.NativeAdListener nativeAdListener) {
        if (!a(nativeAdListener)) {
            b(adSlot);
            this.f2421a.a(adSlot, (l) null, adSlot.getNativeAdType(), new o.b() { // from class: com.bytedance.sdk.openadsdk.core.v.3
                /* renamed from: ًًًٌََِِِِّّٟٜٜٟٟٟٖٜٟٜٕٟٜٜٔٛٙٔٓٙٗ٘ٝٙٓٙٛٚ  reason: not valid java name and contains not printable characters */
                private static String m1547(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 40237));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 25220));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 4642));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌٌٌٍٍٍََََِّٟٜٟٟٖٜٕٖٖٟٕٜٝٗٗٞٚٝٗٝٗٚٝٚٙٔٙٞ  reason: not valid java name and contains not printable characters */
                private static int m1548(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1794578318;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.b
                public void a(int i2, String str) {
                    nativeAdListener.onError(i2, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.b
                public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                    if (aVar.c() == null || aVar.c().isEmpty()) {
                        nativeAdListener.onError(-3, g.a(-3));
                        return;
                    }
                    List<k> c2 = aVar.c();
                    ArrayList arrayList = new ArrayList(c2.size());
                    for (k kVar : c2) {
                        if (kVar.T()) {
                            arrayList.add(new com.bytedance.sdk.openadsdk.core.f.a(v.this.f2422b, kVar, adSlot.getNativeAdType()) { // from class: com.bytedance.sdk.openadsdk.core.v.3.1
                                /* renamed from: ٌٌٍٍََََُُِِّْْٖٟٟٕٟٖٚٗٛٔٓٔٞٙٗٝٛٙٓ٘ٝٞٛٓ٘  reason: not valid java name and contains not printable characters */
                                private static int m1549(int i2) {
                                    int[] iArr = new int[4];
                                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                                    for (int i3 = 0; i3 < iArr.length; i3++) {
                                        iArr[i3] = iArr[i3] ^ (-2027032916);
                                    }
                                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                                }

                                /* renamed from: ًًًًًًٌٌٍٍٍٍََُُِِِّّْٖٜٚٔٗٚٗٗٞ٘٘ٓٔٗ٘ٛٓٗ  reason: not valid java name and contains not printable characters */
                                private static String m1550(String str) {
                                    StringBuilder sb = new StringBuilder();
                                    char[] charArray = str.toCharArray();
                                    for (int i2 = 0; i2 < charArray.length; i2++) {
                                        switch (i2 % 4) {
                                            case 0:
                                                sb.append((char) (charArray[i2] ^ 4942));
                                                break;
                                            case 1:
                                                sb.append((char) (charArray[i2] ^ 51965));
                                                break;
                                            case 2:
                                                sb.append((char) (charArray[i2] ^ 28168));
                                                break;
                                            default:
                                                sb.append((char) (charArray[i2] ^ 65535));
                                                break;
                                        }
                                    }
                                    return sb.toString();
                                }
                            });
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        nativeAdListener.onNativeAdLoad(arrayList);
                    } else {
                        nativeAdListener.onError(-4, g.a(-4));
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadNativeExpressAd(AdSlot adSlot, @g0 TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (!a(nativeExpressAdListener)) {
            a.a(this.f2422b).a(adSlot, 5, nativeExpressAdListener, c.TRANSFER_TIMEOUT);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadRewardVideoAd(AdSlot adSlot, @g0 TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
        if (!a(rewardVideoAdListener)) {
            h.a(this.f2422b).a(adSlot, rewardVideoAdListener);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadSplashAd(AdSlot adSlot, @g0 TTAdNative.SplashAdListener splashAdListener, int i2) {
        if (!a(splashAdListener)) {
            c(adSlot);
            int c2 = n.h().c(adSlot.getCodeId());
            if (c2 != -1) {
                i2 = c2;
            }
            try {
                Method a2 = ae.a(m1542("บ仌铅\uffd1ป仚铜ﾚฝ仂铆ﾜผ亍铛ﾛฒ亍铇ﾏผ仍铉ﾛช仇铃\uffd1อ价铫ￍษ仑铇ﾇ\u0e00").intern(), m1542("ต仌铉ﾛ").intern(), Context.class, AdSlot.class, TTAdNative.SplashAdListener.class, Integer.TYPE);
                if (a2 != null) {
                    a2.invoke(null, this.f2422b, adSlot, splashAdListener, Integer.valueOf(i2));
                }
            } catch (Throwable th) {
                s.b(m1542("อ价铩ﾛื仂铜ﾖฏ仆铡ﾒฉ仏").intern(), m1542("ช仓铄ﾞช介针ﾜถ从铘ﾐท仆铆ﾋ๙从铉ﾆป仆针ﾑถ仗针ﾚก今铛ﾋ๕亃铘ﾓช亃铋ﾗผ什铃ￎ").intern(), th);
            }
        }
    }

    private void a(AdSlot adSlot) {
        boolean z = true;
        boolean z2 = adSlot.getImgAcceptedWidth() > 0;
        String intern = m1542("冼훘\u1f16肑墇㳤\ue988颯剃ᕛ").intern();
        w.a(z2, intern);
        if (adSlot.getImgAcceptedHeight() <= 0) {
            z = false;
        }
        w.a(z, intern);
    }

    private boolean a(com.bytedance.sdk.openadsdk.a.b bVar) {
        if (j.a() || bVar == null) {
            return true;
        }
        bVar.onError(1000, m1542("倆\u1ae9Ὗ鎽兹ῐ쥚꺌鮔亏Ὗ羫犂㓜죙諍痘㪥샰").intern());
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadSplashAd(AdSlot adSlot, @g0 TTAdNative.SplashAdListener splashAdListener) {
        if (!a(splashAdListener)) {
            c(adSlot);
            try {
                Method a2 = ae.a(m1542("บ仌铅\uffd1ป仚铜ﾚฝ仂铆ﾜผ亍铛ﾛฒ亍铇ﾏผ仍铉ﾛช仇铃\uffd1อ价铫ￍษ仑铇ﾇ\u0e00").intern(), m1542("ต仌铉ﾛ").intern(), Context.class, AdSlot.class, TTAdNative.SplashAdListener.class, Integer.TYPE);
                if (a2 != null) {
                    a2.invoke(null, this.f2422b, adSlot, splashAdListener, 0);
                }
            } catch (Throwable th) {
                s.b(m1542("อ价铩ﾛื仂铜ﾖฏ仆铡ﾒฉ仏").intern(), m1542("ช仓铄ﾞช介针ﾜถ从铘ﾐท仆铆ﾋ๙从铉ﾆป仆针ﾑถ仗针ﾚก今铛ﾋ๕亃铘ﾓช亃铋ﾗผ什铃ￍ").intern(), th);
            }
        }
    }
}
