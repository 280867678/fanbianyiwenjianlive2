package com.bytedance.sdk.openadsdk.core.video.rewardvideo;

import a.b.a.h0;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.e.r;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.b;
import com.bytedance.sdk.openadsdk.g.c;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: FullScreenVideoLoadManager.java */
/* loaded from: classes.dex */
public class d {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static volatile d f2578a;

    /* renamed from: b  reason: collision with root package name */
    private Context f2579b;

    /* renamed from: d  reason: collision with root package name */
    private AtomicBoolean f2581d = new AtomicBoolean(false);

    /* renamed from: e  reason: collision with root package name */
    private List<a> f2582e = Collections.synchronizedList(new ArrayList());

    /* renamed from: f  reason: collision with root package name */
    private ExecutorService f2583f = Executors.newSingleThreadExecutor();

    /* renamed from: g  reason: collision with root package name */
    private final BroadcastReceiver f2584g = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.d.2
        /* renamed from: ًًًٌٌََُُِِِّّْْْٖٜٕٚٗٓٝ٘ٚٙٛٔٙٞ٘ٚٓٝٝٓٚٝ٘  reason: not valid java name and contains not printable characters */
        private static int m1723(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 303114979;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍٍٍَُُّّّّْْْٕٖٕٟٛٗٝٔٛٝ٘ٚٞٚٝٞ٘ٗٛ٘٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m1724(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 43365));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50109));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58012));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (m1724("꤄쏓\ue2f8ﾍꤊ쏔\ue2f8\uffd1ꤋ쏘\ue2e8\uffd1꤆쏒\ue2f2ﾑꥋ쏾\ue2d3ﾱ꤫쏸\ue2dfﾫ꤬쏫\ue2d5ﾫꤼ쏢\ue2dfﾷꤤ쏳\ue2dbﾺ").intern().equals(intent.getAction()) && u.c(d.this.f2579b) != 0) {
                Iterator it = d.this.f2582e.iterator();
                while (it.hasNext()) {
                    d.this.f2583f.execute((Runnable) it.next());
                    it.remove();
                }
            }
        }
    };

    /* renamed from: c  reason: collision with root package name */
    private final o f2580c = n.f();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FullScreenVideoLoadManager.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        k f2593a;

        /* renamed from: b  reason: collision with root package name */
        AdSlot f2594b;

        a(k kVar, AdSlot adSlot) {
            this.f2593a = kVar;
            this.f2594b = adSlot;
        }

        /* renamed from: ًًًًٌٌٌٍٍٍٍٍٍٍَُُِِّّْٜٖٔٗٓٝٚٝٙٓٔٚٚٓٔٙٚٚ  reason: not valid java name and contains not printable characters */
        private static String m1725(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 9407));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 28549));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20000));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍَُِِّّّّّٖٟٜٕٜٜٕٕٟٗٚٗٙٛٙٗ٘ٝٔٚٞٗٗٙ٘  reason: not valid java name and contains not printable characters */
        private static int m1726(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 658223623;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            b.a(d.this.f2579b).a(this.f2593a, new b.a<Object>() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.d.a.1
                /* renamed from: ًًًًٌٌٌٌٌٍََِْْْٖٜٟٕٜٚٛٛٔ٘ٔٛٙٞٝٛ٘ٙٛٝٞٓٚٙ  reason: not valid java name and contains not printable characters */
                private static String m1727(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 44378));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 59676));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 40661));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٍٍٍَُُِِّّّّّٕٕٕٜٖٟٟٕٜٜٛٞٚٓٓٗٞٙٔٔٙٔٞٝ  reason: not valid java name and contains not printable characters */
                private static int m1728(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 3186873;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.b.a
                public void a(boolean z, Object obj) {
                    if (z) {
                        b a2 = b.a(d.this.f2579b);
                        a aVar = a.this;
                        a2.a(aVar.f2594b, aVar.f2593a);
                    }
                }
            });
        }
    }

    private d(Context context) {
        this.f2579b = context == null ? n.a() : StubApp.getOrigApplicationContext(context.getApplicationContext());
        c();
    }

    private void d() {
        if (this.f2581d.get()) {
            this.f2581d.set(false);
            try {
                this.f2579b.unregisterReceiver(this.f2584g);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ًًًٌٌٌٌٌٍٍُُُِِّّْْْْٖٟٜٖٜٜٜٔٝٔٙٙٝٚٓٛٗٗٞ  reason: not valid java name and contains not printable characters */
    private static String m1717(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56734));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29518));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44421));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌٍٍٍََُُِِّْْٕٜٟٟٛ٘ٗٓٗٞٝٛٔٚٗٓٓٗٙ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m1718(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1211611399;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        d();
    }

    private void c() {
        if (!this.f2581d.get()) {
            this.f2581d.set(true);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(m1717("\uddff猠귡ﾍ\uddf1猧귡\uffd1\uddf0猫귱\uffd1\uddfd猡귫ﾑ\uddb0猍귊ﾱ\uddd0猋귆ﾫ\uddd7猘귌ﾫ\uddc7猑귆ﾷ\udddf猀귂ﾺ").intern());
            try {
                this.f2579b.registerReceiver(this.f2584g, intentFilter);
            } catch (Exception unused) {
            }
        }
    }

    public void b() {
        AdSlot b2 = b.a(this.f2579b).b();
        if (b2 != null && !TextUtils.isEmpty(b2.getCodeId()) && b.a(this.f2579b).c(b2.getCodeId()) == null) {
            b(b2);
        }
    }

    public static d a(Context context) {
        if (f2578a == null) {
            synchronized (d.class) {
                if (f2578a == null) {
                    f2578a = new d(context);
                }
            }
        }
        return f2578a;
    }

    public void b(AdSlot adSlot) {
        s.b(m1717("\uddd8猻귩ﾓ\uddcd猭귷ﾚ\uddfb猠귓ﾖ\uddfa猫귪ﾳ\uddf1猯귡ﾲ\uddff猠귤ﾘ\uddfb猼").intern(), m1717("\uddee猼균ﾓ\uddf1猯귡\uffdf\uddf8猻귩ﾓ\uddbe猽귦ﾍ\uddfb猫귫\uffdf\udde8猧귡ﾚ\uddf1獴궥").intern() + String.valueOf(adSlot));
        a(adSlot, true, null);
    }

    private void b(final AdSlot adSlot, final boolean z, final TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        l lVar = new l();
        lVar.f2090c = z ? 2 : 1;
        if (n.h().i(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > CropImageView.DEFAULT_ASPECT_RATIO) {
            lVar.f2092e = 2;
        }
        this.f2580c.a(adSlot, lVar, 8, new o.b() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.d.1
            /* renamed from: ًًٌٌََََُُُُِّْْٟٖٕٜٕٓٓ٘ٞٝٗ٘ٞٚٔٔٓٛٙٛ٘ٔٙٗ  reason: not valid java name and contains not printable characters */
            private static int m1719(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-493162138);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٍٍَََُُِّْْْْٜٜٜٕٜٟٜٜٜٛٚٗٝٗٗٚٙ٘ٗٚٔٔٝ  reason: not valid java name and contains not printable characters */
            private static String m1720(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 18320));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 60502));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 50372));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i2, String str) {
                TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener2;
                if (!z && (fullScreenVideoAdListener2 = fullScreenVideoAdListener) != null) {
                    fullScreenVideoAdListener2.onError(i2, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener2;
                TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener3;
                TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener4;
                if (aVar.c() != null && !aVar.c().isEmpty()) {
                    s.b(m1720("䟖\uec23쒨ﾓ䟃\uec35쒶ﾚ䟵\uec38쒒ﾖ䟴\uec33쒫ﾳ䟿\uec37쒠ﾲ䟱\uec38쒥ﾘ䟵\uec24").intern(), m1720("䟷\uec33쒰\uffdf䟽\uec37쒰ﾚ䟢\uec3f쒥ﾓ䞰\uec32쒥ﾋ䟱\uec76쒷ﾊ䟳\uec35쒡ﾌ䟣\uec6c쓤").intern() + z);
                    final k kVar = aVar.c().get(0);
                    try {
                        if (kVar.w() != null && !TextUtils.isEmpty(kVar.w().a())) {
                            String a2 = kVar.w().a();
                            c cVar = new c(true);
                            cVar.a(adSlot.getCodeId());
                            cVar.a(8);
                            cVar.c(kVar.G());
                            cVar.d(kVar.J());
                            cVar.b(af.h(kVar.J()));
                            e.a(d.this.f2579b).g().a(a2, cVar);
                        }
                        r t = kVar.t();
                        if (t != null && !TextUtils.isEmpty(t.i())) {
                            com.bytedance.sdk.openadsdk.core.h.a.a().b(kVar);
                        }
                    } catch (Throwable unused) {
                    }
                    final j jVar = new j(d.this.f2579b, kVar, adSlot);
                    if (!z && (fullScreenVideoAdListener4 = fullScreenVideoAdListener) != null) {
                        fullScreenVideoAdListener4.onFullScreenVideoAdLoad(jVar);
                        if (kVar != null && kVar.c() == 1 && kVar.l()) {
                            fullScreenVideoAdListener.onFullScreenVideoCached();
                        }
                    }
                    if (kVar.T()) {
                        if (!z || n.h().p(adSlot.getCodeId()).f2218d != 1) {
                            b.a(d.this.f2579b).a(kVar, new b.a<Object>() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.d.1.1
                                /* renamed from: ٌٌٌٍٍٍََُُُّْْْٟٖٟٜٖٜ٘٘ٔٓٗٗٛٔٙٔٛٚٝ٘ٗٓٔٓٙ  reason: not valid java name and contains not printable characters */
                                private static int m1721(int i2) {
                                    int[] iArr = new int[4];
                                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                                    for (int i3 = 0; i3 < iArr.length; i3++) {
                                        iArr[i3] = iArr[i3] ^ (-1512410711);
                                    }
                                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                                }

                                /* renamed from: ًًٌٌٌٍٍٍَََُُُِْٖٜٜٕٕٞٛٛٙٚٔٚٗٞٗٛٔٙٓٔٚٛٛٙ  reason: not valid java name and contains not printable characters */
                                private static String m1722(String str) {
                                    StringBuilder sb = new StringBuilder();
                                    char[] charArray = str.toCharArray();
                                    for (int i2 = 0; i2 < charArray.length; i2++) {
                                        switch (i2 % 4) {
                                            case 0:
                                                sb.append((char) (charArray[i2] ^ 32286));
                                                break;
                                            case 1:
                                                sb.append((char) (charArray[i2] ^ 63396));
                                                break;
                                            case 2:
                                                sb.append((char) (charArray[i2] ^ 34652));
                                                break;
                                            default:
                                                sb.append((char) (charArray[i2] ^ 65535));
                                                break;
                                        }
                                    }
                                    return sb.toString();
                                }

                                @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.b.a
                                public void a(boolean z2, Object obj) {
                                    TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener5;
                                    s.b(m1722("繘\uf7d1蜰ﾓ繍\uf7c7蜮ﾚ繻\uf7ca蜊ﾖ繺\uf7c1蜳ﾳ繱\uf7c5蜸ﾲ繿\uf7ca蜽ﾘ繻\uf7d6").intern(), m1722("繺\uf7cb蜫ﾑ繲\uf7cb蜽ﾛ績\uf7d2蜵ﾛ繻\uf7cb蝼ﾙ繷\uf7c8蜹ￅ績").intern() + z2 + m1722("縲\uf784蜬ﾍ繻\uf7c8蜳ﾞ繺\uf79e蝼").intern() + z);
                                    if (z2) {
                                        jVar.a(b.a(d.this.f2579b).a(kVar));
                                    }
                                    AnonymousClass1 r3 = AnonymousClass1.this;
                                    if (!z) {
                                        com.bytedance.sdk.openadsdk.c.d.a(kVar);
                                        if (z2 && (fullScreenVideoAdListener5 = fullScreenVideoAdListener) != null) {
                                            fullScreenVideoAdListener5.onFullScreenVideoCached();
                                        }
                                    } else if (z2) {
                                        b.a(d.this.f2579b).a(adSlot, kVar);
                                    }
                                }
                            });
                        } else if (!u.d(d.this.f2579b)) {
                            d dVar = d.this;
                            dVar.a(new a(kVar, adSlot));
                        }
                    } else if (!z && (fullScreenVideoAdListener3 = fullScreenVideoAdListener) != null) {
                        fullScreenVideoAdListener3.onError(-4, g.a(-4));
                    }
                } else if (!z && (fullScreenVideoAdListener2 = fullScreenVideoAdListener) != null) {
                    fullScreenVideoAdListener2.onError(-3, g.a(-3));
                }
            }
        });
    }

    public void a() {
        try {
            b.a(this.f2579b).a();
        } catch (Throwable unused) {
        }
    }

    public void a(AdSlot adSlot) {
        b.a(this.f2579b).b(adSlot);
    }

    public void a(AdSlot adSlot, TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        s.b(m1717("\uddd8猻귩ﾓ\uddcd猭귷ﾚ\uddfb猠귓ﾖ\uddfa猫귪ﾳ\uddf1猯귡ﾲ\uddff猠귤ﾘ\uddfb猼").intern(), m1717("\uddf2猡귤ﾛ\uddbe猨귰ﾓ\uddf2獮귶ﾜ\uddec猫균ﾑ\uddbe猸귬ﾛ\uddfb猡궿\uffdf").intern() + String.valueOf(adSlot));
        b.a(this.f2579b).a(adSlot);
        a(adSlot, false, fullScreenVideoAdListener);
    }

    private void a(AdSlot adSlot, boolean z, TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        if (z) {
            b(adSlot, true, fullScreenVideoAdListener);
            return;
        }
        k c2 = b.a(this.f2579b).c(adSlot.getCodeId());
        if (c2 != null) {
            r t = c2.t();
            if (t != null && !TextUtils.isEmpty(t.i())) {
                com.bytedance.sdk.openadsdk.core.h.a.a().b(c2);
            }
            j jVar = new j(this.f2579b, c2, adSlot);
            jVar.a(b.a(this.f2579b).a(c2));
            com.bytedance.sdk.openadsdk.c.d.a(c2);
            if (fullScreenVideoAdListener != null) {
                fullScreenVideoAdListener.onFullScreenVideoAdLoad(jVar);
                fullScreenVideoAdListener.onFullScreenVideoCached();
            }
            s.b(m1717("\uddd8猻귩ﾓ\uddcd猭귷ﾚ\uddfb猠귓ﾖ\uddfa猫귪ﾳ\uddf1猯귡ﾲ\uddff猠귤ﾘ\uddfb猼").intern(), m1717("\uddf9猫귱\uffdf\uddfd猯귦ﾗ\uddfb獮귡ﾞ\uddea猯궥ﾌ\uddeb猭귦ﾚ\udded猽").intern());
            return;
        }
        b(adSlot, false, fullScreenVideoAdListener);
    }

    @h0
    public AdSlot b(String str) {
        return b.a(this.f2579b).b(str);
    }

    public void a(String str) {
        b.a(this.f2579b).a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar) {
        if (aVar != null) {
            if (this.f2582e.size() >= 1) {
                this.f2582e.remove(0);
            }
            this.f2582e.add(aVar);
        }
    }
}
