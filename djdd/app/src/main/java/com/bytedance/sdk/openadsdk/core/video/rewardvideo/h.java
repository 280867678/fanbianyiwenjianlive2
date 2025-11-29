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
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.e.r;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.f;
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

/* compiled from: RewardVideoLoadManager.java */
/* loaded from: classes.dex */
public class h {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static volatile h f2609a;

    /* renamed from: b  reason: collision with root package name */
    private Context f2610b;

    /* renamed from: d  reason: collision with root package name */
    private AtomicBoolean f2612d = new AtomicBoolean(false);

    /* renamed from: e  reason: collision with root package name */
    private List<a> f2613e = Collections.synchronizedList(new ArrayList());

    /* renamed from: f  reason: collision with root package name */
    private ExecutorService f2614f = Executors.newSingleThreadExecutor();

    /* renamed from: g  reason: collision with root package name */
    private final BroadcastReceiver f2615g = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.h.2
        /* renamed from: ًًٌٌٌٍََََُّّْٜٖٖٖٟٖٜٓٛٛٔٙٚٗٝٓٛٛٛٚٔٗٓٗ٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m1749(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1287323019;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٍٍٍٍََََُُِّْْْٟٖٕٕٕٜٕٕٜ٘ٝٓٗٓٔٚٗٓ٘ٚٛٝ٘٘ٛ  reason: not valid java name and contains not printable characters */
        private static String m1750(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35187));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 20737));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 48567));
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
            if (m1750("褒兯뷓ﾍ褜全뷓\uffd1褝兤뷃\uffd1褐兮뷙ﾑ襝兂뷸ﾱ褽兄뷴ﾫ褺兗뷾ﾫ褪兞뷴ﾷ褲兏뷰ﾺ").intern().equals(intent.getAction()) && u.c(h.this.f2610b) != 0) {
                Iterator it = h.this.f2613e.iterator();
                while (it.hasNext()) {
                    h.this.f2614f.execute((Runnable) it.next());
                    it.remove();
                }
            }
        }
    };

    /* renamed from: c  reason: collision with root package name */
    private final o f2611c = n.f();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RewardVideoLoadManager.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        k f2624a;

        /* renamed from: b  reason: collision with root package name */
        AdSlot f2625b;

        a(k kVar, AdSlot adSlot) {
            this.f2624a = kVar;
            this.f2625b = adSlot;
        }

        /* renamed from: ٌٍٍٍٍَُُُُِّّْْٟٜٜٕٟٚٙ٘ٓٓٗٙٞٓٗٓ٘ٚ٘٘ٛٛٙٚٝ  reason: not valid java name and contains not printable characters */
        private static String m1751(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 57970));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 20163));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9164));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٌٌَُِّّْْْْٟٕٖٖٖٖٖٖٕٝٔٚٞٝٝ٘ٞ٘ٙٞ٘ٚٝ  reason: not valid java name and contains not printable characters */
        private static int m1752(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 554395183;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            f.a(h.this.f2610b).a(this.f2624a, new f.a<Object>() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.h.a.1
                /* renamed from: ًٌٌٍَُِِِِِّّْْٜٟٕٕٜٗٙٛٔٔٝٙٛٞٞٙٗٗٛٓٚٚٗٔٝ  reason: not valid java name and contains not printable characters */
                private static String m1753(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 54865));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 25088));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 56532));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٌٌٌٍٍَُُُِِّْْْٟٕٟٕٟٕٕٝٚٞٙٗٙٙ٘ٓٔٓٛٝٛٚٙٙ  reason: not valid java name and contains not printable characters */
                private static int m1754(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 705015855;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.f.a
                public void a(boolean z, Object obj) {
                    if (z) {
                        f a2 = f.a(h.this.f2610b);
                        a aVar = a.this;
                        a2.a(aVar.f2625b, aVar.f2624a);
                    }
                }
            });
        }
    }

    private h(Context context) {
        this.f2610b = context == null ? n.a() : StubApp.getOrigApplicationContext(context.getApplicationContext());
        c();
    }

    private void d() {
        if (this.f2612d.get()) {
            this.f2612d.set(false);
            try {
                this.f2610b.unregisterReceiver(this.f2615g);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ًًٌٌٌٍََُُُِِّّّّّْْٜٕٕٖٖٗٗٞ٘ٚٔٝٔٚٚٚٛٛٗ٘  reason: not valid java name and contains not printable characters */
    private static int m1743(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 905626336;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍٍََُُُُُِّّْْْٟٕٖٖٜٟٕٕٖ٘ٞٞٚٔٚٙٝٚٗٛٝٓ  reason: not valid java name and contains not printable characters */
    private static String m1744(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13100));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13730));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 826));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        d();
    }

    private void c() {
        if (!this.f2612d.get()) {
            this.f2612d.set(true);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(m1744("㍍㗌͞ﾍ㍃㗋͞\uffd1㍂㗇͎\uffd1㍏㗍͔ﾑ㌂㗡͵ﾱ㍢㗧\u0379ﾫ㍥㗴ͳﾫ㍵㗽\u0379ﾷ㍭㗬ͽﾺ").intern());
            try {
                this.f2610b.registerReceiver(this.f2615g, intentFilter);
            } catch (Exception unused) {
            }
        }
    }

    public void b() {
        try {
            f.a(this.f2610b).a();
        } catch (Throwable unused) {
        }
    }

    public static h a(Context context) {
        if (f2609a == null) {
            synchronized (h.class) {
                if (f2609a == null) {
                    f2609a = new h(context);
                }
            }
        }
        return f2609a;
    }

    public void b(AdSlot adSlot) {
        s.b(m1744("㍾㗇͍ﾞ㍞㗆ͬﾖ㍈㗇͕ﾳ㍃㗃͞ﾲ㍍㗌͛ﾘ㍉㗐").intern(), m1744("㍜㗐͟ﾓ㍃㗃͞\uffdf㍞㗇͍ﾞ㍞㗆̚ﾉ㍅㗆͟ﾐ㌖㖂").intern() + String.valueOf(adSlot));
        a(adSlot, true, null);
    }

    private void b(final AdSlot adSlot, final boolean z, final TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
        l lVar = new l();
        lVar.f2089b = z ? 2 : 1;
        if (n.h().i(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > CropImageView.DEFAULT_ASPECT_RATIO) {
            lVar.f2092e = 2;
        }
        this.f2611c.a(adSlot, lVar, 7, new o.b() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.h.1
            /* renamed from: ًًًٌٍَََُُْْٟٖٟٜٖٖٖٟٜٟٓٝ٘ٔٔ٘ٞٝٗ٘ٗٓٛ٘ٙٔٛٓ  reason: not valid java name and contains not printable characters */
            private static String m1745(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 48088));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 35425));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 5766));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٍٍَُُِِّّّّْْٟٜٜٜٜٖٖٕٞٛٝ٘ٔٙٝٗٛٝٛٝٓٞٚٙٞ  reason: not valid java name and contains not printable characters */
            private static int m1746(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 658225604;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i2, String str) {
                TTAdNative.RewardVideoAdListener rewardVideoAdListener2;
                if (!z && (rewardVideoAdListener2 = rewardVideoAdListener) != null) {
                    rewardVideoAdListener2.onError(i2, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                TTAdNative.RewardVideoAdListener rewardVideoAdListener2;
                TTAdNative.RewardVideoAdListener rewardVideoAdListener3;
                TTAdNative.RewardVideoAdListener rewardVideoAdListener4;
                if (aVar.c() != null && !aVar.c().isEmpty()) {
                    s.b(m1745("뮊訄\u16f1ﾞ뮪訅ᛐﾖ뮼訄ᛩﾳ뮷言ᛢﾲ뮹訏ᛧﾘ뮽訓").intern(), m1745("뮿訄\u16f2\uffdf뮵言\u16f2ﾚ뮪計ᛧﾓ미訅ᛧﾋ뮹詁\u16f5ﾊ뮻訂ᛣﾌ뮫詛ᚦ").intern() + z);
                    final k kVar = aVar.c().get(0);
                    try {
                        if (kVar.w() != null && !TextUtils.isEmpty(kVar.w().a())) {
                            String a2 = kVar.w().a();
                            c cVar = new c(true);
                            cVar.a(adSlot.getCodeId());
                            cVar.a(7);
                            cVar.c(kVar.G());
                            cVar.d(kVar.J());
                            cVar.b(af.h(kVar.J()));
                            e.a(h.this.f2610b).g().a(a2, cVar);
                        }
                        r t = kVar.t();
                        if (t != null && !TextUtils.isEmpty(t.i())) {
                            com.bytedance.sdk.openadsdk.core.h.a.a().b(kVar);
                        }
                    } catch (Throwable unused) {
                    }
                    final k kVar2 = new k(h.this.f2610b, kVar, adSlot);
                    if (!z && (rewardVideoAdListener4 = rewardVideoAdListener) != null) {
                        rewardVideoAdListener4.onRewardVideoAdLoad(kVar2);
                        if (kVar != null && kVar.l() && kVar.c() == 1) {
                            rewardVideoAdListener.onRewardVideoCached();
                        }
                    }
                    if (kVar.T()) {
                        if (!z || n.h().p(adSlot.getCodeId()).f2218d != 1) {
                            f.a(h.this.f2610b).a(kVar, new f.a<Object>() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.h.1.1
                                /* renamed from: ًًًٌٌٌٍٍٍٍََُُِِِِِّّّْٜٟٖٜٔٞٔٛٙٗٓٗٓ٘ٚٛٚ  reason: not valid java name and contains not printable characters */
                                private static int m1747(int i2) {
                                    int[] iArr = new int[4];
                                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                                    for (int i3 = 0; i3 < iArr.length; i3++) {
                                        iArr[i3] = iArr[i3] ^ (-629484644);
                                    }
                                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                                }

                                /* renamed from: ًٌٌٌٍََُِِِِّّّٜٜٜٜٟٟٜٖٜٟٚٓٚٝٔٛٛٞٚٝٞٙٓٓٛ  reason: not valid java name and contains not printable characters */
                                private static String m1748(String str) {
                                    StringBuilder sb = new StringBuilder();
                                    char[] charArray = str.toCharArray();
                                    for (int i2 = 0; i2 < charArray.length; i2++) {
                                        switch (i2 % 4) {
                                            case 0:
                                                sb.append((char) (charArray[i2] ^ 25938));
                                                break;
                                            case 1:
                                                sb.append((char) (charArray[i2] ^ 28229));
                                                break;
                                            case 2:
                                                sb.append((char) (charArray[i2] ^ 30802));
                                                break;
                                            default:
                                                sb.append((char) (charArray[i2] ^ 65535));
                                                break;
                                        }
                                    }
                                    return sb.toString();
                                }

                                @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.f.a
                                public void a(boolean z2, Object obj) {
                                    TTAdNative.RewardVideoAdListener rewardVideoAdListener5;
                                    s.b(m1748("攀渠砥ﾞ攠渡砄ﾖ收渠砽ﾳ攽渤砶ﾲ攳渫砳ﾘ攷渷").intern(), m1748("收渪砥ﾑ放渪砳ﾛ敲渳砻ﾛ攷渪硲ﾙ攻温砷ￅ敲").intern() + z2 + m1748("敾湥砢ﾍ攷温砽ﾞ收湿硲").intern() + z);
                                    if (z2) {
                                        kVar2.a(f.a(h.this.f2610b).a(kVar));
                                    }
                                    AnonymousClass1 r3 = AnonymousClass1.this;
                                    if (!z) {
                                        d.a(kVar);
                                        if (z2 && (rewardVideoAdListener5 = rewardVideoAdListener) != null) {
                                            rewardVideoAdListener5.onRewardVideoCached();
                                        }
                                    } else if (z2) {
                                        f.a(h.this.f2610b).a(adSlot, kVar);
                                    }
                                }
                            });
                        } else if (!u.d(h.this.f2610b)) {
                            h hVar = h.this;
                            hVar.a(new a(kVar, adSlot));
                        }
                    } else if (!z && (rewardVideoAdListener3 = rewardVideoAdListener) != null) {
                        rewardVideoAdListener3.onError(-4, g.a(-4));
                    }
                } else if (!z && (rewardVideoAdListener2 = rewardVideoAdListener) != null) {
                    rewardVideoAdListener2.onError(-3, g.a(-3));
                }
            }
        });
    }

    public void a() {
        AdSlot b2 = f.a(this.f2610b).b();
        if (b2 != null && !TextUtils.isEmpty(b2.getCodeId()) && f.a(this.f2610b).c(b2.getCodeId()) == null) {
            b(b2);
        }
    }

    @h0
    public AdSlot b(String str) {
        return f.a(this.f2610b).b(str);
    }

    public void a(AdSlot adSlot) {
        f.a(this.f2610b).b(adSlot);
    }

    public void a(AdSlot adSlot, TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
        s.b(m1744("㍾㗇͍ﾞ㍞㗆ͬﾖ㍈㗇͕ﾳ㍃㗃͞ﾲ㍍㗌͛ﾘ㍉㗐").intern(), m1744("㍀㗍͛ﾛ㌌㗐͟ﾈ㍍㗐͞\uffdf㍚㗋͞ﾚ㌖㖂").intern() + String.valueOf(adSlot));
        f.a(this.f2610b).a(adSlot);
        a(adSlot, false, rewardVideoAdListener);
    }

    private void a(AdSlot adSlot, boolean z, TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
        if (z) {
            b(adSlot, true, rewardVideoAdListener);
            return;
        }
        k c2 = f.a(this.f2610b).c(adSlot.getCodeId());
        if (c2 != null) {
            r t = c2.t();
            if (t != null && !TextUtils.isEmpty(t.i())) {
                com.bytedance.sdk.openadsdk.core.h.a.a().b(c2);
            }
            k kVar = new k(this.f2610b, c2, adSlot);
            kVar.a(f.a(this.f2610b).a(c2));
            d.a(c2);
            if (rewardVideoAdListener != null) {
                rewardVideoAdListener.onRewardVideoAdLoad(kVar);
                rewardVideoAdListener.onRewardVideoCached();
            }
            s.b(m1744("㍾㗇͍ﾞ㍞㗆ͬﾖ㍈㗇͕ﾳ㍃㗃͞ﾲ㍍㗌͛ﾘ㍉㗐").intern(), m1744("㍋㗇͎\uffdf㍏㗃͙ﾗ㍉㖂͞ﾞ㍘㗃̚ﾌ㍙㗁͙ﾚ㍟㗑").intern());
            return;
        }
        b(adSlot, false, rewardVideoAdListener);
    }

    public void a(String str) {
        f.a(this.f2610b).a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar) {
        if (aVar != null) {
            if (this.f2613e.size() >= 1) {
                this.f2613e.remove(0);
            }
            this.f2613e.add(aVar);
        }
    }
}
