package com.bytedance.sdk.openadsdk.component.splash;

import a.b.a.d0;
import a.b.a.g0;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.TTSplashAd;
import com.bytedance.sdk.openadsdk.component.splash.a;
import com.bytedance.sdk.openadsdk.core.e.j;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.f.a.d;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.m;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: SplashAdLoadManager.java */
/* loaded from: classes.dex */
public class b implements ai.a {

    /* renamed from: j  reason: collision with root package name */
    private static Set<b> f1837j = Collections.synchronizedSet(new HashSet());

    /* renamed from: a  reason: collision with root package name */
    private AdSlot f1838a;

    /* renamed from: b  reason: collision with root package name */
    private l f1839b;

    /* renamed from: d  reason: collision with root package name */
    private final o f1841d;

    /* renamed from: e  reason: collision with root package name */
    private Context f1842e;

    /* renamed from: f  reason: collision with root package name */
    private final ai f1843f;

    /* renamed from: h  reason: collision with root package name */
    private e f1845h;

    /* renamed from: i  reason: collision with root package name */
    private e f1846i;

    /* renamed from: k  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.component.splash.a f1847k;
    private boolean o;
    private long p;
    private long q;
    private a w;

    /* renamed from: c  reason: collision with root package name */
    private TTAdNative.SplashAdListener f1840c = null;

    /* renamed from: g  reason: collision with root package name */
    private final AtomicBoolean f1844g = new AtomicBoolean(false);
    private AtomicBoolean l = new AtomicBoolean(false);
    private AtomicBoolean m = new AtomicBoolean(false);
    private AtomicBoolean n = new AtomicBoolean(false);
    private long r = 0;
    private final AtomicBoolean s = new AtomicBoolean(false);
    private final AtomicBoolean t = new AtomicBoolean(false);
    private AtomicBoolean u = new AtomicBoolean(false);
    private AtomicBoolean v = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SplashAdLoadManager.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public int f1873a;

        /* renamed from: b  reason: collision with root package name */
        public int f1874b;

        /* renamed from: c  reason: collision with root package name */
        public String f1875c;

        /* renamed from: d  reason: collision with root package name */
        public TTSplashAd f1876d;

        /* renamed from: e  reason: collision with root package name */
        public d f1877e;

        public a(int i2, int i3, String str, TTSplashAd tTSplashAd, d dVar) {
            this.f1873a = i2;
            this.f1874b = i3;
            this.f1875c = str;
            this.f1876d = tTSplashAd;
            this.f1877e = dVar;
        }

        /* renamed from: ًًًٍٍٍٍَََُُُِِّّّْٟٟٖٕٟٖٚٛٝٛ٘ٓٓٝٞٙ٘ٞٙٔٙ  reason: not valid java name and contains not printable characters */
        private static int m1207(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-477479275);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍَُِِّْْٟٟٟٟٜٖٖٖٖٕٞٞٗٗٛٓٔٛٙٞٞ٘٘ٞٔٚ٘ٚ  reason: not valid java name and contains not printable characters */
        private static String m1208(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 50092));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2591));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43554));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    private b(Context context) {
        if (context != null) {
            this.f1842e = StubApp.getOrigApplicationContext(context.getApplicationContext());
        }
        this.f1841d = n.f();
        this.f1843f = new ai(Looper.myLooper(), this);
        Context context2 = this.f1842e;
        this.f1847k = com.bytedance.sdk.openadsdk.component.splash.a.a(context2 == null ? n.a() : context2);
        this.o = n.h().q();
        f1837j.add(this);
    }

    /* renamed from: ًًًًٌٌَُِِِّّْْٜٕٟٕ٘ٗٞٛٙٓٚ٘ٔٗٞٙٛٙٝٚٓٞٗٝٞ  reason: not valid java name and contains not printable characters */
    private static int m1189(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-955427313);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٍَُُُّّْْٖٜٖٕٜٕٕٜٟٟٚٝٙٗٓٞٙٗٛٗٝٚٛٞٔٗ٘  reason: not valid java name and contains not printable characters */
    private static String m1190(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 1942));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41662));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57690));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private boolean b() {
        String intern = m1190("ߥꋎ\ue136ﾞߥꋖ\ue116ﾐ߷ꋚ\ue11bﾛ").intern();
        s.e(intern, m1190("ߢꋌ\ue123\uffdfߵꋖ\ue13fﾜ\u07fdꋭ\ue12aﾞߥꋖ\ue11bﾛߕꋟ\ue139ﾗ߳ꋷ\ue129ﾩ߷ꋒ\ue133ﾛߗꋐ\ue13eﾫߤꋇ\ue109ﾗ߹ꋉ\ue11bﾛ\u07b8ꊐ\ue174\uffd1\u07b8ꊐ").intern());
        d a2 = a(15001, (com.bytedance.sdk.openadsdk.core.e.n) null);
        if (!this.f1847k.b() && !this.f1847k.a()) {
            s.e(intern, m1190("欷얷鹉꒧拦쇐\ue174\uffd1\u07b8ꊐ\ue174\uffd1\u07b8ꊐ\ue174\uffd1").intern());
            if (this.s.get() || this.t.get()) {
                a(15001, new a(2, -12, g.a(-12), null, a2), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
            }
            return false;
        } else if (this.f1847k.a(this.f1838a, true)) {
            c.a(this.f1842e);
            s.b(intern, m1190("ޫꊃ\ue167ￂޫꊃ\ue167ￂ\u07b6\uddad먂瀸悉ꊞ\ue167ￂޫꊃ\ue167ￂޫꊃ").intern());
            if (this.s.get() || this.t.get()) {
                a(15001, new a(2, -11, g.a(-11), null, a2), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
            }
            return false;
        } else {
            d();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        int n = n.h().n();
        return (2 == n || 3 == n) ? false : true;
    }

    private void d() {
        if (this.f1847k.b()) {
            this.f1847k.a(new a.b() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.1
                /* renamed from: ًًٌٌٌٍََُُِّّْٕٖٜٜٖٟٖٓٗٓٞٗ٘ٛٚٛٛٓ٘ٙٙٔٚٝٛٛ  reason: not valid java name and contains not printable characters */
                private static int m1191(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 2064666987;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًٌٍٍٍَََِِِِِِْْٖٕٟٜٜٟٕٕٓٗٝٓ٘٘ٙٔٙٚٙٝٚٝ  reason: not valid java name and contains not printable characters */
                private static String m1192(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 36572));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 60311));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 2876));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // com.bytedance.sdk.openadsdk.component.splash.a.b
                public void a(@g0 com.bytedance.sdk.openadsdk.core.e.n nVar) {
                    if (nVar.a() == null || nVar.a().t() == null || nVar.a().t().g() == null) {
                        b.this.e();
                        return;
                    }
                    String a2 = b.this.f1847k.a(nVar.a());
                    if (a2 == null) {
                        b.this.e();
                        return;
                    }
                    d a3 = b.this.a(4, nVar);
                    e a4 = b.this.a(nVar, a2);
                    b.this.n.set(nVar.a().r() == null);
                    if (b.this.o) {
                        b.this.a(nVar, a4, a2);
                    } else {
                        b.this.m.set(true);
                        s.c(m1192("躯\uebe7\u0b50ﾞ躯\uebff୰ﾐ躽\uebf3\u0b7dﾛ").intern(), m1192("샑荗晷褋\ued79摃巢胬햄\uebb9\u0b12\uffd1軲\uebe4ୌﾓ躽\uebe4\u0b54ﾾ躸\uebaa").intern() + a4);
                        b bVar = b.this;
                        bVar.a(15001, new a(1, 0, null, a4, a3), nVar, a4, a2);
                    }
                    if (nVar.a().r() != null) {
                        b.this.a(nVar, a4, a2, a3);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.component.splash.a.b
                public void a() {
                    b.this.e();
                }
            });
        } else {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f1847k.b(new a.b() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.2
            /* renamed from: ٌٌٍٍٍٍََِِِِْٟٟٕٖٜٖٞٔٛٚ٘ٙٓٛٝٙٝٔٔٝٚٗٚ٘ٔٛٝ  reason: not valid java name and contains not printable characters */
            private static int m1193(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-479597526);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٍََُُُِِِْْْٖٕٟٕٟٕٟٞٛٙٛٝٛٗٞٙٗ٘ٙٓٞٔٚ  reason: not valid java name and contains not printable characters */
            private static String m1194(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 36679));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 55304));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 25916));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.component.splash.a.b
            public void a(@g0 com.bytedance.sdk.openadsdk.core.e.n nVar) {
                d a2 = b.this.a(4, nVar);
                if (c.b(nVar)) {
                    nVar.a().c(true);
                    boolean z = false;
                    nVar.a().d(false);
                    AtomicBoolean atomicBoolean = b.this.n;
                    if (nVar.a().r() == null) {
                        z = true;
                    }
                    atomicBoolean.set(z);
                    e a3 = b.this.a(nVar, (String) null);
                    if (b.this.o) {
                        b.this.a(nVar, a3, (String) null);
                    } else {
                        s.c(m1194("輴\ud878敐ﾞ輴\ud860数ﾐ輦\ud86c敽ﾛ").intern(), m1194("轩\ud826攒\uffd1轩阅\u0dfc銴靈뮭\ueae8ꤡ\uf054荐攒\uffd1轩\ud826").intern());
                        b.this.m.set(true);
                        b bVar = b.this;
                        bVar.a(15001, new a(1, 0, null, a3, a2), nVar, a3, (String) null);
                    }
                    if (nVar.a().r() != null) {
                        b.this.a(nVar, a3, (String) null, a2);
                    }
                } else if (b.this.c()) {
                    s.b(m1194("輔\ud878敐ﾞ輴\ud860敽ﾛ輋\ud867敝ﾛ輊\ud869敒ﾞ輠\ud86d敎").intern(), m1194("\uf054荐㭃\uabb5\uf267뽘\uecdf顯\udebd䴑").intern());
                    b bVar2 = b.this;
                    bVar2.a(bVar2.f1838a);
                } else {
                    b bVar3 = b.this;
                    bVar3.a(15001, new a(2, 0, null, null, a2), nVar, (e) null, (String) null);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.splash.a.b
            public void a() {
                s.b(m1194("輴\ud878敐ﾞ輴\ud860数ﾐ輦\ud86c敽ﾛ").intern(), m1194("\uf054荐㭃\uabb5풾呩\uecdf顯\udebd䴑").intern());
                if (b.this.c()) {
                    b bVar = b.this;
                    bVar.a(bVar.f1838a);
                    return;
                }
                d a2 = b.this.a(4, (com.bytedance.sdk.openadsdk.core.e.n) null);
                b bVar2 = b.this;
                bVar2.a(15001, new a(2, 0, null, null, a2), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
            }
        });
    }

    private void f() {
        com.bytedance.sdk.openadsdk.component.splash.a aVar = this.f1847k;
        if (aVar != null) {
            aVar.a(this.f1838a, this.f1839b);
        }
    }

    public static b a(Context context) {
        return new b(context);
    }

    public void a(AdSlot adSlot, @g0 TTAdNative.SplashAdListener splashAdListener, int i2) {
        this.f1838a = adSlot;
        this.f1840c = splashAdListener;
        this.f1844g.set(false);
        this.f1845h = null;
        this.f1846i = null;
        if (i2 <= 0) {
            i2 = 3000;
        }
        this.f1843f.sendEmptyMessageDelayed(2, i2);
        int i3 = i2 - 300;
        if (i3 <= 0) {
            i3 = i2;
        }
        this.f1843f.sendEmptyMessageDelayed(3, i3);
        this.f1839b = new l();
        this.f1839b.f2093f = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.f.a.a().b(d.b().a(3).c(this.f1838a.getCodeId()).f(this.f1839b.f2088a));
        a();
    }

    private void a() {
        if (this.f1840c != null) {
            int n = n.h().n();
            String intern = m1190("ߥꋎ\ue136ﾞߥꋖ\ue116ﾐ߷ꋚ\ue11bﾛ").intern();
            if (n == 0) {
                this.s.set(false);
                this.t.set(false);
                s.b(intern, m1190("ߥꋎ\ue136ﾞߥꋖ\ue105ﾋ߯ꋎ\ue13fﾠߤꋛ\ue13bﾓ߉ꋊ\ue133ﾒ߳ꊃ\ue167ￂޫꊃ늰犏專읈").intern());
                a(this.f1838a);
            } else if (n == 1) {
                this.s.set(false);
                this.t.set(false);
                s.b(intern, m1190("ߥꋎ\ue136ﾞߥꋖ\ue105ﾋ߯ꋎ\ue13fﾠߦꋌ\ue133ﾐߤꋌ\ue133ﾋ߯ꋡ\ue139ﾞߵꋖ\ue13fﾠ߲ꋛ\ue13cﾊ߷ꋒ\ue12eￂޫꊃ\ue167ￂ䢎\uf3f6鹉꒧").intern());
                if (!b()) {
                    s.c(intern, m1190("ߥꋎ\ue136ﾞߥꋖ\ue105ﾋ߯ꋎ\ue13fﾠߦꋌ\ue133ﾐߤꋌ\ue133ﾋ߯ꋡ\ue139ﾞߵꋖ\ue13fﾠ߲ꋛ\ue13cﾊ߷ꋒ\ue12eￂޫꊃ\ue167ￂ䢎\uf3f6鹉꒧\u07bbꊓ\ue177\uffc1旱⫲鹉꒧座⾛Ṗ瀤迚\uddef龆琈比").intern());
                    a(this.f1838a);
                    return;
                }
                s.c(intern, m1190("ߥꋎ\ue136ﾞߥꋖ\ue105ﾋ߯ꋎ\ue13fﾠߦꋌ\ue133ﾐߤꋌ\ue133ﾋ߯ꋡ\ue139ﾞߵꋖ\ue13fﾠ߲ꋛ\ue13cﾊ߷ꋒ\ue12eￂޫꊃ\ue167ￂ䢎\uf3f6鹉꒧\u07bbꊓ\ue177\uffc1旱⫲鹉꒧斆\uf021ṛþ").intern());
            } else if (n == 2) {
                s.b(intern, m1190("ߥꋎ\ue136ﾞߥꋖ\ue105ﾋ߯ꋎ\ue13fﾠߵꋑ\ue134ﾜߣꋌ\ue128ﾚ߸ꋊ\ue105ﾏߤꋗ\ue135ﾍ\u07ffꋊ\ue123ﾠߤꋛ\ue13bﾓ߉ꋊ\ue133ﾒ߳ꊃ\ue167ￂޫꊃ뼬갮象컼뼥\uabb5匚ꋝ\ue132ﾚߵꋕ鹉꒧\uf89a\ueda6뀒낀犾鸞蒬").intern());
                this.s.set(true);
                this.t.set(false);
                a(this.f1838a);
                b();
            } else if (n == 3) {
                this.s.set(false);
                this.t.set(true);
                s.b(intern, m1190("ߥꋎ\ue136ﾞߥꋖ\ue105ﾋ߯ꋎ\ue13fﾠߵꋑ\ue134ﾜߣꋌ\ue128ﾚ߸ꋊ\ue105ﾙ\u07ffꋌ\ue129ﾋ߉ꋝ\ue135ﾒ߳ꋡ\ue13cﾖߤꋍ\ue12eﾠߣꋍ\ue13fￂޫꊃ\ue167ￂ姠\uf16f檭鎽姩\uf6f4뗖ﾜ\u07feꋛ\ue139ﾔ碅罹Ṗ現回\uf08e鑲現").intern());
                a(this.f1838a);
                b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d a(int i2, com.bytedance.sdk.openadsdk.core.e.n nVar) {
        String str;
        String str2;
        String str3 = null;
        if (nVar == null || nVar.a() == null) {
            str = null;
            str2 = null;
        } else {
            str2 = nVar.a().G();
            str = nVar.a().J();
            if (!TextUtils.isEmpty(str)) {
                try {
                    str3 = new JSONObject(str).getString(m1190("ߤꋛ\ue12bﾠ\u07ffꋚ").intern());
                } catch (Throwable unused) {
                }
            }
        }
        if (str3 == null) {
            str3 = this.f1839b.f2088a;
        }
        d c2 = d.b().f(str3).a(i2).c(this.f1838a.getCodeId());
        if (str2 != null) {
            c2.d(str2);
        }
        if (str != null) {
            c2.h(str);
        }
        return c2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdSlot adSlot) {
        s.e(m1190("ߥꋎ\ue136ﾞߥꋖ\ue116ﾐ߷ꋚ\ue11bﾛ").intern(), m1190("ߢꋌ\ue123\uffdfߚꋑ\ue13bﾛ߅ꋎ\ue136ﾞߥꋖ\ue11bﾛߐꋌ\ue135ﾒߘꋛ\ue12eﾈ߹ꋌ\ue131\uffd1\u07b8ꊐ\ue174\uffd1\u07b8").intern());
        final d a2 = a(3, (com.bytedance.sdk.openadsdk.core.e.n) null);
        if (n.h().i(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > CropImageView.DEFAULT_ASPECT_RATIO) {
            this.f1839b.f2092e = 2;
        }
        this.f1841d.a(adSlot, this.f1839b, 3, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.3
            /* renamed from: ًٌٍٍٍٍَََُِِِِّّْٖٖٕٗٝ٘٘ٗ٘ٞٚٝٞٛ٘ٛٛٔٔٝٗٛ٘  reason: not valid java name and contains not printable characters */
            private static int m1195(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 323092914;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٌٌٍٍََََُُّّْٜٕٕٖٕٕٜٜٛٓٛٙٙٗ٘ٝٔٞٞٔٚٓٙٞ  reason: not valid java name and contains not printable characters */
            private static String m1196(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 49186));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 11980));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 3196));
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
                a2.b(i2).g(str);
                b bVar = b.this;
                bVar.a(15000, new a(2, i2, str, null, a2), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
                s.b(m1196("쁑⺼ఐﾞ쁑⺤రﾐ쁃⺨ఽﾛ").intern(), str + i2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar != null) {
                    a2.f(aVar.a());
                }
                boolean b2 = c.b(aVar);
                String intern = m1196("뽳倐螋鎽뚦炳堶瘜\ua7b2矽腙").intern();
                String intern2 = m1196("쁱⺼ఐﾞ쁑⺤ఽﾛ쁮⺣ఝﾛ쁯⺭ఒﾞ쁅⺩ఎ").intern();
                if (b2) {
                    k kVar = aVar.c().get(0);
                    String J = kVar.J();
                    String G = kVar.G();
                    if (!TextUtils.isEmpty(J)) {
                        a2.h(J).d(G);
                        try {
                            a2.f(new JSONObject(J).getString(m1196("쁐⺩\u0c0dﾠ쁋⺨").intern()));
                        } catch (Throwable unused) {
                        }
                    }
                    if (kVar.T()) {
                        b.this.p = 0L;
                        b bVar = b.this;
                        bVar.a(aVar, bVar.f1842e, a2);
                        return;
                    }
                    a2.b(-3).g(g.a(-3));
                    b.this.a(15000, new a(2, -3, g.a(-3), null, a2), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
                    s.b(intern2, intern);
                    return;
                }
                a2.b(-3).g(g.a(-3));
                b.this.a(15000, new a(2, -3, g.a(-3), null, a2), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
                s.b(intern2, intern);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.bytedance.sdk.openadsdk.core.e.a aVar, Context context, final d dVar) {
        if (c.b(aVar) && context != null) {
            int i2 = 0;
            final k kVar = aVar.c().get(0);
            j x = kVar.x();
            if (x == null) {
                x = kVar.z().get(0);
            }
            final String a2 = x.a();
            int b2 = x.b();
            final boolean z = kVar.t() != null;
            this.q = System.currentTimeMillis();
            this.r = SystemClock.elapsedRealtime();
            if (z) {
                i2 = 2;
            }
            c.a(kVar, i2);
            m.a(context, a2, b2, new m.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.4
                /* renamed from: ًًًٌٍََََُُِِّّّْْٕٖٕٜٜٜٟٕٟٓٔٓٛٝٞٝٛٛٙ٘ٗٝ  reason: not valid java name and contains not printable characters */
                private static String m1197(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 30334));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 20161));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 56617));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٌٍََُُُُِِِّّْٕٖٕٜٖٝٞٔٞٞٚٙٗٝ٘ٙٚٛٔٝٗٗٓ  reason: not valid java name and contains not printable characters */
                private static int m1198(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ (-1328544178);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.m.a
                @d0
                public void a(@g0 byte[] bArr) {
                    c.a(aVar);
                    c.a(kVar);
                    boolean z2 = z;
                    String intern = m1197("瘍亱\udd45ﾞ瘍亩\udd76ﾞ瘚").intern();
                    if (!z2) {
                        com.bytedance.sdk.openadsdk.c.d.a(kVar, intern, m1197("瘚亮\udd5eﾑ瘒亮\udd48ﾛ瘡亢\udd5bﾚ瘟亵\udd40ﾉ瘛亞\udd4dﾊ瘌亠\udd5dﾖ瘑亯").intern(), System.currentTimeMillis() - b.this.q);
                    }
                    if (bArr != null) {
                        boolean z3 = false;
                        kVar.d(false);
                        e eVar = new e(b.this.f1842e, kVar, b.this.f1838a, intern);
                        b.this.f1846i = eVar;
                        eVar.a(bArr);
                        AtomicBoolean atomicBoolean = b.this.n;
                        if (kVar.r() == null) {
                            z3 = true;
                        }
                        atomicBoolean.set(z3);
                        b.this.a(15000, new a(1, 0, null, eVar, dVar), (com.bytedance.sdk.openadsdk.core.e.n) null, eVar, (String) null);
                        b.this.a((com.bytedance.sdk.openadsdk.core.e.n) null, eVar, (String) null, dVar);
                        if (z) {
                            c.a(b.this.r, false, true, kVar, 0L, null);
                            return;
                        }
                        return;
                    }
                    c.a(dVar, a2);
                    dVar.b(-7).g(g.a(-7));
                    b.this.a(15000, new a(2, -7, g.a(-7), null, dVar), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
                    if (z) {
                        c.a(b.this.r, false, false, kVar, -7, null);
                    }
                    s.b(m1197("瘭亱\udd45ﾞ瘍亩\udd68ﾛ瘲亮\udd48ﾛ瘳亠\udd47ﾞ瘙交\udd5b").intern(), m1197("₀㲆辉炂⽏쏤").intern());
                }

                @Override // com.bytedance.sdk.openadsdk.utils.m.a
                @d0
                public void a() {
                    c.a(aVar);
                    c.a(dVar, a2);
                    dVar.b(-7).g(g.a(-7));
                    s.b(m1197("瘍亱\udd45ﾞ瘍亩\udd65ﾐ瘟亥\udd68ﾛ").intern(), m1197("瘍亱\udd45ﾞ瘍亩\udd65ﾐ瘟亥\udd04ￒ癓们\udd1cￒ瘲亮\udd48ﾛ瘷京\udd48ﾘ瘛亃\udd50ﾋ瘛亲\udd04ﾐ瘐亇\udd48ﾖ瘒交\udd4dￒ瘝亮\udd4dﾚ癃").intern() + (-7) + m1197("癒京\udd5aﾘ癃").intern() + g.a(-7));
                    b bVar = b.this;
                    bVar.a(15000, new a(2, -7, g.a(-7), null, dVar), (com.bytedance.sdk.openadsdk.core.e.n) null, (e) null, (String) null);
                    if (z) {
                        c.a(b.this.r, false, false, kVar, -7L, null);
                    }
                    s.b(m1197("瘭亱\udd45ﾞ瘍亩\udd68ﾛ瘲亮\udd48ﾛ瘳亠\udd47ﾞ瘙交\udd5b").intern(), m1197("₀㲆辉炂⽏쏤").intern());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.bytedance.sdk.openadsdk.core.e.n nVar, final e eVar, final String str, final d dVar) {
        if (!this.l.getAndSet(true) && eVar != null) {
            eVar.renderExpressAd(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.5
                /* renamed from: ٌٍٍٍٍٍََُُِِِْٜٕٕٖٜٗٗٓٔٗٗٝٝٝٚٞٚٛٝٓٗٞٙٞٝٔ  reason: not valid java name and contains not printable characters */
                private static String m1199(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 58838));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 24550));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 6375));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌٌٌٌٍُُِِِّْْْْْٖٟٖٕٟٜٖٕٝٞٚٚٞٗٝٚٔٗٛٔٚ٘٘ٝ  reason: not valid java name and contains not printable characters */
                private static int m1200(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1423530166);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                public void onAdClicked(View view, int i2) {
                }

                @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                public void onAdShow(View view, int i2) {
                }

                @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                public void onRenderFail(View view, String str2, int i2) {
                    b.this.n.set(true);
                    s.b(m1199("\ue5a5徖ᢋﾞ\ue5a5徎\u18abﾐ\ue5b7徂ᢦﾛ").intern(), m1199("诤㠵ᣊￒ헝徉ᢉﾭ\ue5b3很ᢃﾚ\ue5a4徠ᢆﾖ\ue5ba忆ᢔﾋ\ue5b7徔ᢓ\uffd1\ue5f8忈ᣉﾌ\ue5a6徊ᢆﾌ\ue5be徧ᢃￂ").intern() + eVar);
                    int i3 = nVar == null ? 15000 : 15001;
                    b bVar = b.this;
                    bVar.a(i3, new a(1, 0, null, eVar, dVar), nVar, eVar, str);
                    c.a(b.this.f1842e);
                }

                @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                public void onRenderSuccess(View view, float f2, float f3) {
                    b.this.n.set(true);
                    int i2 = nVar == null ? 15000 : 15001;
                    StringBuilder sb = new StringBuilder();
                    sb.append(m1199("诤㠵ᣊￒ헝徉ᢉﾭ\ue5b3很ᢃﾚ\ue5a4徵ᢒﾜ\ue5b5徃ᢔﾌ\ue5f6徕ᢓﾞ\ue5a4徒ᣉ\uffd1\ue5f8忈ᣚ").intern());
                    sb.append(i2 == 15000 ? m1199("빈㨐").intern() : m1199("髅Ҿ").intern());
                    s.b(m1199("\ue5a5徖ᢋﾞ\ue5a5徎\u18abﾐ\ue5b7徂ᢦﾛ").intern(), sb.toString());
                    b bVar = b.this;
                    bVar.a(i2, new a(1, 0, null, eVar, dVar), nVar, eVar, str);
                    c.a(b.this.f1842e);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.bytedance.sdk.openadsdk.core.e.n nVar, final e eVar, final String str) {
        String intern = m1190("ߥꋎ\ue136ﾞߥꋖ\ue116ﾐ߷ꋚ\ue11bﾛ").intern();
        s.c(intern, m1190("旱⫲\ue17aﾜ\u07feꋛ\ue139ﾔߗꋚ\ue11cﾍ߹ꋓ\ue109ﾚߤꋈ\ue13fﾍ\u07b6쩾谑胬峎ꊐ\ue174\uffd1\u07b8").intern());
        if (c.a(nVar)) {
            k a2 = nVar.a();
            final d a3 = a(4, nVar);
            n.f().a(a2.G(), a2.J(), new o.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.b.6
                /* renamed from: ٌٍٍٍَََُُِِِّّّْْٟٜٟٖٕٕٜٟٟٔٛٚٝٔٙ٘٘ٗٔٛٙٙٓ  reason: not valid java name and contains not printable characters */
                private static String m1201(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 57794));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 39237));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 6182));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌٌٌَِِْْْْْٖٖٜٖٕٕٟٜٖٟٖٓٓٛٙٞٛٝٝٝ٘ٛٚٗٔٚٝٚٞ  reason: not valid java name and contains not printable characters */
                private static int m1202(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1351993532);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.a
                public void a(boolean z, long j2, long j3) {
                    c.a(b.this.f1838a, z, j2, j3);
                    String intern2 = m1201("\ue1b1餵ᡊﾞ\ue1b1餭ᡪﾐ\ue1a3餡ᡧﾛ").intern();
                    if (z && !b.this.f1844g.get()) {
                        s.b(intern2, m1201("\ue1a1餭ᡃﾜ\ue1a9饥稶굠뜜ᕆ᠈\uffd1\ue1ec饫᠈\uffd1\ue1ec").intern());
                        b.this.m.set(true);
                        b bVar = b.this;
                        bVar.a(15001, new a(1, 0, null, eVar, a3), nVar, eVar, str);
                    } else if (b.this.c()) {
                        s.b(m1201("\ue191餵ᡊﾞ\ue1b1餭ᡧﾛ\ue18e餪ᡇﾛ\ue18f餤ᡈﾞ\ue1a5餠ᡔ").intern(), m1201("뻂씊釠杮黑숝䙙\uabb5꿏칭窳髁蛝ﭓ缊铞淁\uec6d䗔ꤡ淁좿䮝").intern());
                        b bVar2 = b.this;
                        bVar2.a(bVar2.f1838a);
                    } else {
                        s.b(intern2, m1201("뾴쪔鏑鎽뻂씊釠杮\ue1a1餭ᡃﾜ\ue1a9饥䄗狚\ue1e2ﲥ輦깲麓\ue799鏑鎽").intern());
                        int i2 = (int) j2;
                        a3.b(i2).g(g.a(i2));
                        b bVar3 = b.this;
                        bVar3.a(15001, new a(2, 0, null, null, a3), nVar, (e) null, (String) null);
                    }
                    c.a(b.this.f1842e);
                }
            });
            return;
        }
        s.b(intern, m1190("ߵꋖ\ue13fﾜ\u07fdꋿ\ue13eﾹߤꋑ\ue137ﾬ߳ꋌ\ue12cﾚߤꊞ\ue139ﾗ߳ꋝ\ue131\uffdf߰ꋟ\ue133ﾓ\u07b6ꊟ\ue17b\uffde\u07b7").intern());
        if (c()) {
            s.b(intern, m1190("ߵꋖ\ue13fﾜ\u07fdꋿ\ue13eﾹߤꋑ\ue137ﾬ߳ꋌ\ue12cﾚߤꊞ\ue139ﾗ߳ꋝ\ue131\uffdf߰ꋟ\ue133ﾓ\u07b6ꊟ\ue17b\uffde\u07b7ꊞ\ue177ￒ\u07bbꊀ\ue17aﾋߤꋇ\ue116ﾐ߷ꋚ\ue109ﾏߺꋟ\ue129ﾗߗꋚ\ue11cﾍ߹ꋓ\ue114ﾚߢꋉ\ue135ﾍ\u07fdꊞ\ue17b\uffde\u07b7").intern());
            a(this.f1838a);
            return;
        }
        d a4 = a(4, (com.bytedance.sdk.openadsdk.core.e.n) null);
        s.b(intern, m1190("ߵꋖ\ue13fﾜ\u07fdꋿ\ue13eﾹߤꋑ\ue137ﾬ߳ꋌ\ue12cﾚߤꊞ\ue139ﾗ߳ꋝ\ue131\uffdf߰ꋟ\ue133ﾓ\u07b6ꊟ\ue17b\uffde\u07b7ꊞ\ue177ￒ\u07bbꊀ\ue17aﾍ߳ꋊ\ue12fﾍ߸ꊞ\ue139ﾞߺꋒ\ue138ﾞߵꋕ\ue17a\uffde\u07b7ꊟ").intern());
        a(15001, new a(2, 0, null, null, a4), nVar, (e) null, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0110, code lost:
        if (r8.v.get() != false) goto L_0x012b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0112, code lost:
        com.bytedance.sdk.openadsdk.utils.s.d(m1190("ߥꋎ\ue136ﾞߥꋖ\ue116ﾐ߷ꋚ\ue11bﾛ").intern(), m1190("ߥꋎ\ue136ﾞߥꋖ\ue11bﾛ߂ꋌ\ue123ﾼ߷ꋒ\ue136ﾝ߷ꋝ\ue131\uffdf專읈檭鎽座⾛Ṓꑡ扠\uf3f6랄ó碅罹溂鍞先嶷\ue174\uffd1\u07b8\ud9f7뻟胬峎").intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x012a, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x012b, code lost:
        com.bytedance.sdk.openadsdk.utils.s.d(m1190("ߥꋎ\ue136ﾞߥꋖ\ue116ﾐ߷ꋚ\ue11bﾛ").intern(), m1190("ߥꋎ\ue136ﾞߥꋖ\ue11bﾛ߂ꋌ\ue123ﾼ߷ꋒ\ue136ﾝ߷ꋝ\ue131\uffdf專읈檭鎽座⾛Ṓ胬峎\uf3f6랄ó專읈땔ꤡ\uf89fꊐ\ue174\uffd1\u07b8").intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0148, code lost:
        if (r8.m.get() == false) goto L_0x0174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0150, code lost:
        if (r8.n.get() == false) goto L_0x0174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0154, code lost:
        if (r8.w == null) goto L_0x0174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0156, code lost:
        com.bytedance.sdk.openadsdk.utils.s.d(m1190("ߥꋎ\ue136ﾞߥꋖ\ue116ﾐ߷ꋚ\ue11bﾛ").intern(), m1190("ߥꋎ\ue136ﾞߥꋖ\ue11bﾛ߂ꋌ\ue123ﾼ߷ꋒ\ue136ﾝ߷ꋝ\ue131\uffdf專읈檭鎽座⾛Ṓ胬峎\uf3f6랄ó專읈땔ꤡ\uf89fꊐ\ue174\uffd1\u07b8ﺣ檏ꤡ讕\uddad먂鷯唉嶿").intern());
        a(r8.w);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0173, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0174, code lost:
        com.bytedance.sdk.openadsdk.utils.s.d(m1190("ߥꋎ\ue136ﾞߥꋖ\ue116ﾐ߷ꋚ\ue11bﾛ").intern(), m1190("ߥꋎ\ue136ﾞߥꋖ\ue11bﾛ߂ꋌ\ue123ﾼ߷ꋒ\ue136ﾝ߷ꋝ\ue131\uffdf專읈檭鎽座⾛Ṓ胬峎\uf3f6랄ó專읈땔ꤡ\uf89fꊐ\ue174\uffd1\u07b8ﺣ檏ꤡ讕\uddad먂ꛎ誳嶿").intern());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(int r9, com.bytedance.sdk.openadsdk.component.splash.b.a r10, com.bytedance.sdk.openadsdk.core.e.n r11, com.bytedance.sdk.openadsdk.component.splash.e r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.splash.b.a(int, com.bytedance.sdk.openadsdk.component.splash.b$a, com.bytedance.sdk.openadsdk.core.e.n, com.bytedance.sdk.openadsdk.component.splash.e, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e a(com.bytedance.sdk.openadsdk.core.e.n nVar, String str) {
        if (!c.a(nVar)) {
            return null;
        }
        if (str != null) {
            nVar.a().d(true);
        }
        e eVar = new e(this.f1842e, nVar.a(), str, this.f1838a, m1190("ߥꋎ\ue136ﾞߥꋖ\ue105ﾞ߲").intern());
        this.f1845h = eVar;
        return eVar;
    }

    private synchronized void a(a aVar) {
        s.e(m1190("ߥꋎ\ue136ﾞߥꋖ\ue116ﾐ߷ꋚ\ue11bﾛ").intern(), m1190("߹ꋐ\ue119ﾞߺꋒ\ue138ﾞߵꋕ\ue17a\uffd1\u07b8ꊐ\ue174\uffd1\u07b8").intern());
        f();
        if (aVar == null) {
            s.a(m1190("ߥꋎ\ue136ﾞߥꋖ\ue11bﾛߚꋗ\ue129ﾋ߳ꋐ\ue13fﾍ\u07b6ꋗ\ue129\uffdf߸ꋋ\ue136ﾓ\u07baꊞ\ue12eﾗ߳ꋐ\ue17aﾍ߳ꋊ\ue12fﾍ߸").intern());
            f1837j.remove(this);
        } else if (this.f1840c == null) {
            s.a(m1190("ߥꋎ\ue136ﾞߥꋖ\ue11bﾛߚꋗ\ue129ﾋ߳ꋐ\ue13fﾍ\u07b6ꋗ\ue129\uffdf߸ꋋ\ue136ﾓ\u07baꊞ\ue12eﾗ߳ꋐ\ue17aﾍ߳ꋊ\ue12fﾍ߸").intern());
            if (aVar.f1873a == 3) {
                a(aVar.f1877e);
            }
            f1837j.remove(this);
        } else if (!this.f1844g.get()) {
            this.f1844g.set(true);
            int i2 = aVar.f1873a;
            if (i2 == 1) {
                com.bytedance.sdk.openadsdk.f.a.a().c(aVar.f1877e);
                this.f1840c.onSplashAdLoad(aVar.f1876d);
            } else if (i2 == 2) {
                com.bytedance.sdk.openadsdk.f.a.a().d(aVar.f1877e);
                this.f1840c.onError(aVar.f1874b, aVar.f1875c);
            } else if (i2 != 3) {
                this.f1840c.onError(-2, g.a(-2));
            } else {
                a(aVar.f1877e);
                this.f1840c.onTimeout();
            }
            if (this.f1843f != null) {
                this.f1843f.removeMessages(2);
                this.f1843f.removeMessages(3);
            }
            this.f1840c = null;
            f1837j.remove(this);
        } else {
            this.f1840c = null;
            if (aVar.f1873a == 3) {
                a(aVar.f1877e);
            }
            f1837j.remove(this);
        }
    }

    private void a(d dVar) {
        com.bytedance.sdk.openadsdk.f.a.a().d(dVar);
        com.bytedance.sdk.openadsdk.f.a.a().g(dVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x011f, code lost:
        if (r8 != null) goto L_0x0126;
     */
    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.os.Message r8) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.splash.b.a(android.os.Message):void");
    }
}
