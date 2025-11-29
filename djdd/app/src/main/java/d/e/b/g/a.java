package d.e.b.g;

import android.app.Activity;
import android.view.View;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConfig;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTBannerAd;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.duoduo.dj.App;
import com.duoduo.dynamicdex.DuoMobAdUtils;
import com.duoduo.mobads.baidu.IAdView;
import com.duoduo.mobads.baidu.IAdViewListener;
import com.duoduo.mobads.baidu.IBaiduNative;
import com.duoduo.mobads.baidu.IBaiduNativeNetworkListener;
import com.duoduo.mobads.baidu.INativeErrorCode;
import com.duoduo.mobads.baidu.INativeResponse;
import com.duoduo.mobads.gdt.IGdtAdError;
import com.duoduo.mobads.gdt.IGdtBannerADListener;
import com.duoduo.mobads.gdt.IGdtBannerView;
import com.duoduo.mobads.gdt.nativ.IGdtNativeADUnifiedListener;
import com.duoduo.mobads.gdt.nativ.IGdtNativeUnifiedAD;
import com.duoduo.mobads.gdt.nativ.IGdtNativeUnifiedADData;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.b0;
import com.duoduo.util.f0;
import com.duoduo.util.o0;
import com.duoduo.util.p0;
import com.duoduo.util.w;
import d.e.a.a.c;
import d.e.b.g.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import org.json.JSONObject;

/* compiled from: ADMgr.java */
/* loaded from: classes.dex */
public class a {
    public static final int BAIDU_SOURCE = 0;
    public static final String BAIDU_SPLASH_EVENT = "SplashAD";
    public static final String BD_FEED_EVENT = "BaiduFeedAD";
    public static final String CUSTOM_SPLASH_AD = "SplashCustomAD";
    public static final int DD_SPLASH_SOURCE = 2;
    public static final String FEED_AD_EVENT = "FeedAD";
    public static final String FEED_AD_ON_BANNER_EVENT = "FeedAdOnBanner";
    public static final String GDT_FEED_EVENT = "GDTFeedAD";
    public static final String GDT_NE_AD_EVENT = "GDTNativeExpressAD";
    public static final int GDT_SOURCE = 1;
    public static final String GDT_SPLASH_EVENT = "GDTSplashAD";
    public static final String GDT_SPLASH_FEED_EVENT = "GDTSplashFeedAD";
    public static final String GDT_VIDEO_FEED_EVENT = "GDTVideoFeedAD";
    public static final String ID_NO_LOAD_AD = "NoLoadAD";
    public static final String KEY_NO_AD_TIMESTAMP = "NO_AD_TIMESTAMP";
    private static final String P1 = "ADMgr";
    private static final String Q1 = "BaiduADs";
    private static final String R1 = "GDTAds";
    private static final String S1 = "ToutiaoBanner";
    public static final String SONG_DETAIL_FEED_EVENT = "SongDetailFeed";
    public static final String SPLASH_EVENT = "SplashADEvent";
    public static final int SPLASH_MODE_MIXED = 1;
    public static final int SPLASH_MODE_SINGLE = 0;
    private static final String T1 = "BannerAd";
    public static final int TOUTIAO_SOURCE = 2;
    public static final String TOUTIAO_SPLASH_EVENT = "ToutiaoSplashAD";
    public static final int TOUTIAO_SPLASH_SOURCE = 3;
    public static final String TT_FEED_EVENT = "ToutiaoFeedAD";
    public static final String TT_REWARD_EVENT = "ToutiaoRewardAd";
    public static final String TT_SPLASH_FEED_EVENT = "TTSplashFeedAD";
    public static final String TT_SVIDEO_EVENT = "ToutiaoSVideoAd";
    public static final String TT_VIDEO_FEED_EVENT = "TTVideoFeedAD";
    private static final String U1 = "1106151177";
    private static final String V1 = "6060029313599147";
    private static final String W1 = "1021917176712122";
    private static final String X1 = "5021910136216013";
    private static final String Y1 = "5011915106817025";
    private static final String Z1 = "7061210139933755";
    private static final String a2 = "6041913149834669";
    private static final String b2 = "3011319189233830";
    private static final String c2 = "1011313179247161";
    private static final String d2 = "NoLoadAD";
    private static final String e2 = "5002018";
    private static final String f2 = "802018303";
    private static final String g2 = "945083387";
    private static final String h2 = "945083389";
    private static final String i2 = "945082667";
    private static final String j2 = "902018974";
    private static final String k2 = "902018732";
    private static final String l2 = "902018848";
    private static final String m2 = "902018278";
    private static final String n2 = "c5460b12";
    private static final String o2 = "6489631";
    private static final String p2 = "6489628";
    private static final String q2 = "6489630";
    private static final String r2 = "6491040";
    private static final String s2 = "3138340";
    private static final int t2 = 3;
    private static a u2 = new a();
    private static final int v2 = 10;
    private static final int w2 = 3;
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private RelativeLayout G1;
    private IGdtNativeUnifiedAD I0;
    private IGdtNativeUnifiedAD J0;
    private int J1;
    private IGdtNativeUnifiedAD K0;
    private View K1;
    private IGdtNativeUnifiedAD L0;
    private int L1;
    private IGdtNativeUnifiedAD M0;
    private boolean M1;
    private IGdtNativeUnifiedAD N0;
    private int O;
    private TTAdManager O0;
    private TTRewardVideoAd O1;
    private TTAdNative P0;
    private TTAdNative Q0;
    public int R;
    private TTAdNative R0;
    public int S;
    private IGdtNativeUnifiedAD S0;
    private com.duoduo.data.model.y.f T0;
    private LinkedList<com.duoduo.data.model.y.f> e1;

    /* renamed from: g  reason: collision with root package name */
    public String f7882g;

    /* renamed from: h  reason: collision with root package name */
    public String f7883h;

    /* renamed from: i  reason: collision with root package name */
    public String f7884i;

    /* renamed from: j  reason: collision with root package name */
    public String f7885j;
    private Random j0;

    /* renamed from: k  reason: collision with root package name */
    public String f7886k;
    private int k0;
    public String l;
    private int l0;
    public String m;
    private int m0;
    private String n;
    private int n0;
    private String o;
    private int o0;
    private int o1;
    private String p;
    private int[] p0;
    private String q;
    private int[] q0;
    private String r;
    private int[] r0;
    private int r1;
    private String s;
    private int[] s0;
    private String t;
    private List<Integer> t0;
    private String u;
    private List<Integer> u0;
    private String v;
    private List<Integer> v0;
    private String w;
    private String x;
    private String y;
    private String z;

    /* renamed from: a  reason: collision with root package name */
    private int f7876a = 0;

    /* renamed from: b  reason: collision with root package name */
    private String f7877b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f7878c = "";

    /* renamed from: d  reason: collision with root package name */
    private int f7879d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f7880e = 2500;

    /* renamed from: f  reason: collision with root package name */
    private final int f7881f = 1000;
    public int F = com.github.mjdev.libaums.g.c.TRANSFER_TIMEOUT;
    public int G = 0;
    public int H = 1;
    private String I = "";
    public int J = d.g.a.a.a.DEFAULT_RETRY_SLEEP_TIME_MILLIS;
    public List<Integer> K = new ArrayList();
    private String L = "";
    private String M = "";
    private int N = 1;
    private String P = "";
    private String Q = "";
    public int T = 10;
    private String U = "";
    public int V = 5;
    public int W = 10;
    public int X = 3;
    public int Y = 10;
    public int Z = 6;
    private int a0 = 1;
    private int b0 = 5;
    private int c0 = -1;
    private int d0 = 0;
    private int e0 = 3;
    private int f0 = 5;
    public int g0 = 30000;
    public int h0 = 60;
    public int i0 = 1;
    private int w0 = 0;
    private int x0 = 0;
    private int y0 = 0;
    private int z0 = 0;
    private int A0 = 0;
    private int B0 = 0;
    private int C0 = 0;
    private List<LinkedList<com.duoduo.data.model.y.f>> D0 = new ArrayList();
    private List<LinkedList<com.duoduo.data.model.y.f>> E0 = new ArrayList();
    private LinkedList<TTDrawFeedAd> F0 = new LinkedList<>();
    private IBaiduNative G0 = null;
    private IBaiduNative H0 = null;
    private TTAdNative.FeedAdListener U0 = new u();
    LinkedList<com.duoduo.data.model.y.f> V0 = new LinkedList<>();
    LinkedList<com.duoduo.data.model.y.f> W0 = new LinkedList<>();
    private boolean X0 = false;
    private boolean Y0 = false;
    private boolean Z0 = false;
    private int a1 = 0;
    private int b1 = 0;
    private int c1 = 0;
    private List<LinkedList<com.duoduo.data.model.y.f>> d1 = new ArrayList();
    private boolean f1 = false;
    private boolean g1 = false;
    private int h1 = 0;
    private boolean i1 = false;
    private boolean j1 = false;
    private boolean k1 = false;
    private boolean l1 = false;
    private boolean m1 = false;
    private boolean n1 = false;
    private boolean p1 = false;
    private boolean q1 = false;
    private boolean s1 = false;
    private boolean t1 = false;
    public boolean u1 = false;
    private boolean v1 = false;
    private boolean w1 = false;
    public boolean x1 = false;
    private TTAdNative.FeedAdListener y1 = new x();
    private boolean z1 = false;
    private boolean A1 = false;
    public boolean B1 = false;
    private boolean C1 = false;
    private boolean D1 = false;
    private TTAdNative.FeedAdListener E1 = new e();
    private TTAdNative.FeedAdListener F1 = new l();
    private Object H1 = null;
    private View I1 = null;
    private View.OnClickListener N1 = new m();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* renamed from: d.e.b.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0198a implements Runnable {
        RunnableC0198a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.e0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class b implements IBaiduNativeNetworkListener {

        /* compiled from: ADMgr.java */
        /* renamed from: d.e.b.g.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0199a extends c.d {
            C0199a() {
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                a.this.x();
            }
        }

        b() {
        }

        @Override // com.duoduo.mobads.baidu.IBaiduNativeNetworkListener
        public void onNativeFail(INativeErrorCode iNativeErrorCode) {
            com.duoduo.util.v0.a.b(a.P1, "baidu onDDNativeFail reason:" + iNativeErrorCode.getErrorCode());
            o0.d(a.BD_FEED_EVENT, "DuoduoFetchFailed");
            a.h(a.this);
            a.this.j1 = false;
            d.e.a.a.c.b().a(a.this.w0 * 1000, new C0199a());
        }

        @Override // com.duoduo.mobads.baidu.IBaiduNativeNetworkListener
        public void onNativeLoad(List<INativeResponse> list) {
            if (b0.a("DDBdNativeLoad", 1000L).booleanValue()) {
                if (list != null && list.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (INativeResponse iNativeResponse : list) {
                        arrayList.add(new com.duoduo.data.model.y.b(iNativeResponse, a.this.a0));
                    }
                    a.this.a(arrayList, 0);
                    i.b.a.c.e().c(new d.e.b.f.a());
                    o0.d(a.BD_FEED_EVENT, "DuoduoFetchSuccess");
                }
                a.this.j1 = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class c implements IGdtNativeADUnifiedListener {
        c() {
        }

        @Override // com.duoduo.mobads.gdt.nativ.IGdtNativeADUnifiedListener
        public void onADLoaded(List<IGdtNativeUnifiedADData> list) {
            if (list != null && list.size() > 0) {
                for (IGdtNativeUnifiedADData iGdtNativeUnifiedADData : list) {
                    ((LinkedList) a.this.d1.get(1)).add(new com.duoduo.data.model.y.d(iGdtNativeUnifiedADData, a.this.a0));
                }
                i.b.a.c.e().c(new d.e.b.f.a(3));
            }
            a.this.Z0 = false;
        }

        @Override // com.duoduo.mobads.gdt.IGdtBasicADListener
        public void onNoAD(IGdtAdError iGdtAdError) {
            a.l(a.this);
            a.this.Z0 = false;
            a.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class d implements IBaiduNativeNetworkListener {
        d() {
        }

        @Override // com.duoduo.mobads.baidu.IBaiduNativeNetworkListener
        public void onNativeFail(INativeErrorCode iNativeErrorCode) {
            a.m(a.this);
            a.this.X0 = false;
            a.this.b();
        }

        @Override // com.duoduo.mobads.baidu.IBaiduNativeNetworkListener
        public void onNativeLoad(List<INativeResponse> list) {
            if (list != null && list.size() > 0) {
                for (INativeResponse iNativeResponse : list) {
                    ((LinkedList) a.this.d1.get(0)).add(new com.duoduo.data.model.y.a(iNativeResponse, a.this.a0));
                }
                i.b.a.c.e().c(new d.e.b.f.a(3));
            }
            a.this.X0 = false;
        }
    }

    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    class e implements TTAdNative.FeedAdListener {
        e() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener, com.bytedance.sdk.openadsdk.a.b
        public void onError(int i2, String str) {
            a.this.Y0 = false;
            a.n(a.this);
            a.this.b();
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
        public void onFeedAdLoad(List<TTFeedAd> list) {
            a.this.Y0 = false;
            if (!(list == null || list.isEmpty())) {
                for (TTFeedAd tTFeedAd : list) {
                    ((LinkedList) a.this.d1.get(2)).add(new com.duoduo.data.model.y.g(tTFeedAd, a.this.a0));
                }
                i.b.a.c.e().c(new d.e.b.f.a(3));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class f implements IGdtNativeADUnifiedListener {

        /* compiled from: ADMgr.java */
        /* renamed from: d.e.b.g.a$f$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0200a extends c.d {
            C0200a() {
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                a.this.x();
            }
        }

        f() {
        }

        @Override // com.duoduo.mobads.gdt.nativ.IGdtNativeADUnifiedListener
        public void onADLoaded(List<IGdtNativeUnifiedADData> list) {
            if (list != null && list.size() > 0) {
                ArrayList arrayList = new ArrayList();
                for (IGdtNativeUnifiedADData iGdtNativeUnifiedADData : list) {
                    arrayList.add(new com.duoduo.data.model.y.c(iGdtNativeUnifiedADData, a.this.a0));
                }
                a.this.a(arrayList, 1);
                i.b.a.c.e().c(new d.e.b.f.a());
                o0.d(a.GDT_FEED_EVENT, "DDFetchSuccess");
            }
            a.this.l1 = false;
        }

        @Override // com.duoduo.mobads.gdt.IGdtBasicADListener
        public void onNoAD(IGdtAdError iGdtAdError) {
            com.duoduo.util.v0.a.b(a.P1, "GDT onDDNoAD, reason:" + iGdtAdError.getErrorMsg());
            a.p(a.this);
            a.this.l1 = false;
            d.e.a.a.c.b().a(a.this.x0 * 1000, new C0200a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class g implements IGdtNativeADUnifiedListener {

        /* compiled from: ADMgr.java */
        /* renamed from: d.e.b.g.a$g$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0201a extends c.d {
            C0201a() {
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                a.this.x();
            }
        }

        g() {
        }

        @Override // com.duoduo.mobads.gdt.nativ.IGdtNativeADUnifiedListener
        public void onADLoaded(List<IGdtNativeUnifiedADData> list) {
            if (list != null && list.size() > 0) {
                for (IGdtNativeUnifiedADData iGdtNativeUnifiedADData : list) {
                    a aVar = a.this;
                    aVar.V0.add(new com.duoduo.data.model.y.c(iGdtNativeUnifiedADData, aVar.a0));
                }
                i.b.a.c.e().c(new d.e.b.f.a());
                o0.d(a.GDT_FEED_EVENT, "DDFetchSuccess");
            }
            a.this.n1 = false;
        }

        @Override // com.duoduo.mobads.gdt.IGdtBasicADListener
        public void onNoAD(IGdtAdError iGdtAdError) {
            com.duoduo.util.v0.a.b(a.P1, "GDT onDDNoAD, reason:" + iGdtAdError.getErrorMsg());
            a.s(a.this);
            a.this.n1 = false;
            d.e.a.a.c.b().a(a.this.o1 * 1000, new C0201a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class h implements IGdtNativeADUnifiedListener {

        /* compiled from: ADMgr.java */
        /* renamed from: d.e.b.g.a$h$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0202a extends c.d {
            C0202a() {
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                a.this.x();
            }
        }

        h() {
        }

        @Override // com.duoduo.mobads.gdt.nativ.IGdtNativeADUnifiedListener
        public void onADLoaded(List<IGdtNativeUnifiedADData> list) {
            if (list != null && list.size() > 0) {
                for (IGdtNativeUnifiedADData iGdtNativeUnifiedADData : list) {
                    a aVar = a.this;
                    aVar.W0.add(new com.duoduo.data.model.y.c(iGdtNativeUnifiedADData, aVar.a0));
                }
                i.b.a.c.e().c(new d.e.b.f.a());
                o0.d(a.GDT_FEED_EVENT, "DDFetchSuccess");
            }
            a.this.q1 = false;
        }

        @Override // com.duoduo.mobads.gdt.IGdtBasicADListener
        public void onNoAD(IGdtAdError iGdtAdError) {
            com.duoduo.util.v0.a.b(a.P1, "GDT onDDNoAD, reason:" + iGdtAdError.getErrorMsg());
            a.u(a.this);
            a.this.q1 = false;
            d.e.a.a.c.b().a(a.this.r1 * 1000, new C0202a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class i implements IGdtNativeADUnifiedListener {
        i() {
        }

        @Override // com.duoduo.mobads.gdt.nativ.IGdtNativeADUnifiedListener
        public void onADLoaded(List<IGdtNativeUnifiedADData> list) {
            if (list != null && list.size() > 0) {
                for (IGdtNativeUnifiedADData iGdtNativeUnifiedADData : list) {
                    ((LinkedList) a.this.E0.get(1)).add(new com.duoduo.data.model.y.c(iGdtNativeUnifiedADData, a.this.a0));
                }
                a.this.u1 = true;
                i.b.a.c.e().c(new d.e.b.f.a(1));
            }
            a.this.t1 = false;
        }

        @Override // com.duoduo.mobads.gdt.IGdtBasicADListener
        public void onNoAD(IGdtAdError iGdtAdError) {
            o0.d(a.GDT_VIDEO_FEED_EVENT, "DDNoAD");
            com.duoduo.util.v0.a.b(a.GDT_VIDEO_FEED_EVENT, "DDNoAD");
            a.v(a.this);
            a.this.t1 = false;
            a.this.H();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class j implements IGdtNativeADUnifiedListener {
        j() {
        }

        @Override // com.duoduo.mobads.gdt.nativ.IGdtNativeADUnifiedListener
        public void onADLoaded(List<IGdtNativeUnifiedADData> list) {
            if (list != null && list.size() > 0) {
                for (IGdtNativeUnifiedADData iGdtNativeUnifiedADData : list) {
                    a.this.e1.add(new com.duoduo.data.model.y.c(iGdtNativeUnifiedADData, a.this.a0));
                }
                i.b.a.c.e().c(new d.e.b.f.a(4));
                o0.d(a.SONG_DETAIL_FEED_EVENT, "DDFetchSuccess");
            }
            a.this.g1 = false;
        }

        @Override // com.duoduo.mobads.gdt.IGdtBasicADListener
        public void onNoAD(IGdtAdError iGdtAdError) {
            o0.d(a.SONG_DETAIL_FEED_EVENT, "DDNoAD");
            a.x(a.this);
            a.this.g1 = false;
            a.this.D();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class k implements f.c {
        k() {
        }

        @Override // d.e.b.g.f.c
        public void a(String str) {
            a.this.a(str);
        }
    }

    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    class l implements TTAdNative.FeedAdListener {

        /* compiled from: ADMgr.java */
        /* renamed from: d.e.b.g.a$l$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0203a extends c.d {
            C0203a() {
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                a.this.x();
            }
        }

        l() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener, com.bytedance.sdk.openadsdk.a.b
        public void onError(int i2, String str) {
            a.this.D1 = false;
            a.B(a.this);
            d.e.a.a.c.b().a(a.this.y0 * 1000, new C0203a());
            com.duoduo.util.v0.a.b(a.P1, i2 + ":" + str);
            o0.d(a.TT_FEED_EVENT, "ADError");
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
        public void onFeedAdLoad(List<TTFeedAd> list) {
            a.this.D1 = false;
            if (list == null || list.isEmpty()) {
                com.duoduo.util.v0.a.b(a.P1, "on FeedAdLoaded: ad is null!");
                o0.d(a.TT_FEED_EVENT, "ADEmpty");
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (TTFeedAd tTFeedAd : list) {
                arrayList.add(new com.duoduo.data.model.y.i(tTFeedAd, a.this.a0));
            }
            a.this.a(arrayList, 2);
            i.b.a.c.e().c(new d.e.b.f.a());
            o0.d(a.TT_FEED_EVENT, "FetchSuccess");
        }
    }

    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class n implements IAdViewListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f7905a;

        n(Activity activity) {
            this.f7905a = activity;
        }

        @Override // com.duoduo.mobads.baidu.IAdViewListener
        public void onAdClick(JSONObject jSONObject) {
            com.duoduo.util.v0.a.e(a.P1, "onAdClick " + jSONObject.toString());
            o0.d(a.Q1, "AdClick-DD");
            o0.d(a.T1, "AdClicked_Baidu");
        }

        @Override // com.duoduo.mobads.baidu.IAdViewListener
        public void onAdClose(JSONObject jSONObject) {
            o0.d(a.Q1, "AdClose-DD");
            a.this.p0();
        }

        @Override // com.duoduo.mobads.baidu.IAdViewListener
        public void onAdFailed(String str) {
            com.duoduo.util.v0.a.e(a.P1, "onAdFailed " + str);
            o0.d(a.Q1, "AdFailed-DD");
            a aVar = a.this;
            aVar.a(this.f7905a, aVar.b(0));
        }

        @Override // com.duoduo.mobads.baidu.IAdViewListener
        public void onAdReady(IAdView iAdView) {
            com.duoduo.util.v0.a.e(a.P1, "onAdReady");
        }

        @Override // com.duoduo.mobads.baidu.IAdViewListener
        public void onAdShow(JSONObject jSONObject) {
            com.duoduo.util.v0.a.e(a.P1, "onAdShow " + jSONObject.toString());
            o0.d(a.Q1, "AdShow-DD");
            a.this.q0();
            o0.d(a.T1, "AdShow_Baidu");
        }

        @Override // com.duoduo.mobads.baidu.IAdViewListener
        public void onAdSwitch() {
            com.duoduo.util.v0.a.e(a.P1, "onAdSwitch");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class o implements IGdtBannerADListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f7907a;

        o(Activity activity) {
            this.f7907a = activity;
        }

        @Override // com.duoduo.mobads.gdt.IGdtBannerADListener
        public void onADClicked() {
            o0.d(a.T1, "AdClicked_GDT");
            o0.d(a.R1, "ADClicked-DD");
        }

        @Override // com.duoduo.mobads.gdt.IGdtBannerADListener
        public void onADCloseOverlay() {
        }

        @Override // com.duoduo.mobads.gdt.IGdtBannerADListener
        public void onADClosed() {
            o0.d(a.R1, "ADClosed-DD");
            a.this.p0();
        }

        @Override // com.duoduo.mobads.gdt.IGdtBannerADListener
        public void onADExposure() {
            o0.d(a.R1, "ADExposure-DD");
            a.this.q0();
            o0.d(a.T1, "AdShow_GDT");
        }

        @Override // com.duoduo.mobads.gdt.IGdtBannerADListener
        public void onADLeftApplication() {
        }

        @Override // com.duoduo.mobads.gdt.IGdtBannerADListener
        public void onADOpenOverlay() {
        }

        @Override // com.duoduo.mobads.gdt.IGdtBannerADListener
        public void onADReceiv() {
        }

        @Override // com.duoduo.mobads.gdt.IGdtBannerADListener
        public void onNoAD(IGdtAdError iGdtAdError) {
            com.duoduo.util.v0.a.c(a.P1, "BannerNoAD，eCode=" + iGdtAdError.getErrorMsg());
            a aVar = a.this;
            aVar.a(this.f7907a, aVar.b(1));
            o0.d(a.R1, "NoAD-DD");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class p implements TTAdNative.BannerAdListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f7909a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RelativeLayout f7910b;

        /* compiled from: ADMgr.java */
        /* renamed from: d.e.b.g.a$p$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0204a implements TTBannerAd.AdInteractionListener {
            C0204a() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTBannerAd.AdInteractionListener
            public void onAdClicked(View view, int i2) {
                o0.d(a.T1, "AdClicked_Toutiao");
                o0.d(a.S1, "AdClicked");
            }

            @Override // com.bytedance.sdk.openadsdk.TTBannerAd.AdInteractionListener
            public void onAdShow(View view, int i2) {
                a.this.q0();
                o0.d(a.T1, "AdShow_Toutiao");
                o0.d(a.S1, "AdShow");
            }
        }

        /* compiled from: ADMgr.java */
        /* loaded from: classes.dex */
        class b implements TTAdDislike.DislikeInteractionCallback {
            b() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onCancel() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onSelected(int i2, String str) {
                a.this.a();
            }
        }

        p(Activity activity, RelativeLayout relativeLayout) {
            this.f7909a = activity;
            this.f7910b = relativeLayout;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.BannerAdListener
        public void onBannerAdLoad(TTBannerAd tTBannerAd) {
            View bannerView = tTBannerAd.getBannerView();
            if (bannerView == null) {
                a aVar = a.this;
                aVar.a(this.f7909a, aVar.b(2));
                return;
            }
            tTBannerAd.setBannerInteractionListener(new C0204a());
            tTBannerAd.setShowDislikeIcon(new b());
            tTBannerAd.setSlideIntervalTime(30000);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, 180);
            layoutParams.addRule(12);
            this.f7910b.removeAllViews();
            this.f7910b.addView(bannerView, layoutParams);
            a.this.H1 = this.f7910b;
            o0.d(a.S1, "BannerAdLoad");
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.BannerAdListener, com.bytedance.sdk.openadsdk.a.b
        public void onError(int i2, String str) {
            com.duoduo.util.v0.a.b("bannerAd", str + i2);
            a aVar = a.this;
            aVar.a(this.f7909a, aVar.b(2));
            o0.d(a.S1, "Error");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class q implements TTAdNative.RewardVideoAdListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f7914a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f7915b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f7916c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f7917d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ TTAdNative f7918e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Runnable f7919f;

        q(Activity activity, String str, String str2, int i2, TTAdNative tTAdNative, Runnable runnable) {
            this.f7914a = activity;
            this.f7915b = str;
            this.f7916c = str2;
            this.f7917d = i2;
            this.f7918e = tTAdNative;
            this.f7919f = runnable;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener, com.bytedance.sdk.openadsdk.a.b
        public void onError(int i2, String str) {
            o0.d(a.TT_REWARD_EVENT, "onError");
            p0.a("AdError", "LoadRewardAdError", "error code: " + i2 + ", message: " + str, (Exception) null);
            if (a.this.B0 < 3 && NetworkStateUtil.l()) {
                a.F(a.this);
                a.this.a(this.f7914a, this.f7915b, this.f7916c, this.f7917d, this.f7918e, this.f7919f);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
        public void onRewardVideoAdLoad(TTRewardVideoAd tTRewardVideoAd) {
            o0.d(a.TT_REWARD_EVENT, "onRewardVideoAdLoad");
            a.this.O1 = tTRewardVideoAd;
            a.this.b(this.f7914a, this.f7915b, this.f7919f);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
        public void onRewardVideoCached() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class r implements TTRewardVideoAd.RewardAdInteractionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7921a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f7922b;

        r(String str, Runnable runnable) {
            this.f7921a = str;
            this.f7922b = runnable;
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onAdClose() {
            o0.d(a.TT_REWARD_EVENT, "onAdClose");
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onAdShow() {
            if (com.duoduo.media.e.x().q()) {
                com.duoduo.media.e.x().u();
            }
            o0.d(a.TT_REWARD_EVENT, "onAdShow");
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onAdVideoBarClick() {
            o0.a("2", this.f7921a, "AdClick");
            o0.d(a.TT_REWARD_EVENT, "onAdVideoBarClick");
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onRewardVerify(boolean z, int i2, String str) {
            if (z) {
                this.f7922b.run();
                o0.d(a.TT_REWARD_EVENT, "onRewardVerify");
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onSkippedVideo() {
            o0.d(a.TT_REWARD_EVENT, "onSkippedVideo");
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onVideoComplete() {
            if (com.duoduo.media.e.x().p()) {
                com.duoduo.media.e.x().v();
            }
            o0.a("2", this.f7921a, "Complete");
            o0.d(a.TT_REWARD_EVENT, "onVideoComplete");
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onVideoError() {
            o0.d(a.TT_REWARD_EVENT, "onVideoError");
        }
    }

    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    class s implements Runnable {
        s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a.this.b0();
                a.this.W();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class t implements IGdtNativeADUnifiedListener {
        t() {
        }

        @Override // com.duoduo.mobads.gdt.nativ.IGdtNativeADUnifiedListener
        public void onADLoaded(List<IGdtNativeUnifiedADData> list) {
            if (list != null && list.size() > 0) {
                if (a.this.T0 == null) {
                    a.this.T0 = new com.duoduo.data.model.y.c(list.get(0), 1);
                }
                o0.d(a.GDT_SPLASH_FEED_EVENT, "DDFetchSuccess");
            }
        }

        @Override // com.duoduo.mobads.gdt.IGdtBasicADListener
        public void onNoAD(IGdtAdError iGdtAdError) {
            com.duoduo.util.v0.a.b(a.P1, "GDT onDDNoAD, reason:" + iGdtAdError.getErrorMsg() + "code:" + iGdtAdError.getErrorCode());
            o0.d(a.GDT_SPLASH_FEED_EVENT, "DDNoAD");
        }
    }

    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    class u implements TTAdNative.FeedAdListener {
        u() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener, com.bytedance.sdk.openadsdk.a.b
        public void onError(int i2, String str) {
            com.duoduo.util.v0.a.b(a.P1, i2 + ":" + str);
            o0.d(a.TT_SPLASH_FEED_EVENT, "ADError");
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
        public void onFeedAdLoad(List<TTFeedAd> list) {
            if (list == null || list.isEmpty()) {
                com.duoduo.util.v0.a.b(a.P1, "on FeedAdLoaded: ad is null!");
                o0.d(a.TT_SPLASH_FEED_EVENT, "ADEmpty");
                return;
            }
            a.this.T0 = new com.duoduo.data.model.y.i(list.get(0), a.this.a0);
            o0.d(a.TT_SPLASH_FEED_EVENT, "FetchSuccess");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class v implements Runnable {
        v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.d0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class w implements Runnable {
        w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.c0();
        }
    }

    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    class x implements TTAdNative.FeedAdListener {
        x() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener, com.bytedance.sdk.openadsdk.a.b
        public void onError(int i2, String str) {
            a.I(a.this);
            a.this.w1 = false;
            a.this.H();
            com.duoduo.util.v0.a.b(a.P1, i2 + ":" + str);
            o0.d(a.TT_VIDEO_FEED_EVENT, "ADError");
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
        public void onFeedAdLoad(List<TTFeedAd> list) {
            a.this.w1 = false;
            if (list == null || list.isEmpty()) {
                com.duoduo.util.v0.a.b(a.P1, "on FeedAdLoaded: ad is null!");
                o0.d(a.TT_VIDEO_FEED_EVENT, "ADEmpty");
                return;
            }
            for (TTFeedAd tTFeedAd : list) {
                ((LinkedList) a.this.E0.get(2)).add(new com.duoduo.data.model.y.i(tTFeedAd, a.this.a0));
            }
            a.this.x1 = true;
            i.b.a.c.e().c(new d.e.b.f.a(1));
            o0.d(a.TT_VIDEO_FEED_EVENT, "FetchSuccess");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class y implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f7930a;

        y(Activity activity) {
            this.f7930a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.e(this.f7930a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ADMgr.java */
    /* loaded from: classes.dex */
    public class z implements TTAdNative.DrawFeedAdListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f7932a;

        /* compiled from: ADMgr.java */
        /* renamed from: d.e.b.g.a$z$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0205a extends c.d {
            C0205a() {
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                z zVar = z.this;
                a.this.a(zVar.f7932a);
            }
        }

        z(Activity activity) {
            this.f7932a = activity;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.DrawFeedAdListener
        public void onDrawFeedAdLoad(List<TTDrawFeedAd> list) {
            a.this.A1 = false;
            if (!(list == null || list.isEmpty())) {
                for (TTDrawFeedAd tTDrawFeedAd : list) {
                    tTDrawFeedAd.setActivityForDownloadApp(this.f7932a);
                    a.this.F0.add(tTDrawFeedAd);
                }
                String str = com.duoduo.ui.video.w.TAG;
                com.duoduo.util.v0.a.b(str, "onDrawFeedAdLoad" + a.this.F0.size());
                a.this.B1 = true;
                i.b.a.c.e().c(new d.e.b.f.a(2));
                o0.d(a.TT_SVIDEO_EVENT, "FetchSuccess");
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.DrawFeedAdListener, com.bytedance.sdk.openadsdk.a.b
        public void onError(int i2, String str) {
            a.this.A1 = false;
            a.d(a.this);
            o0.d(a.TT_SVIDEO_EVENT, "ADError");
            p0.a("AdError", "LoadDrawAdError", "error code: " + i2 + ", message: " + str, (Exception) null);
            d.e.a.a.c.b().a(a.this.A0 * 1000, new C0205a());
        }
    }

    private a() {
        O();
    }

    static /* synthetic */ int B(a aVar) {
        int i3 = aVar.y0;
        aVar.y0 = i3 + 1;
        return i3;
    }

    static /* synthetic */ int F(a aVar) {
        int i3 = aVar.B0;
        aVar.B0 = i3 + 1;
        return i3;
    }

    static /* synthetic */ int I(a aVar) {
        int i3 = aVar.C0;
        aVar.C0 = i3 + 1;
        return i3;
    }

    private int K() {
        int i3 = this.k0;
        int i4 = 0;
        if (i3 <= 0) {
            return 0;
        }
        int nextInt = this.j0.nextInt(i3);
        while (true) {
            int[] iArr = this.p0;
            if (i4 >= iArr.length) {
                int i5 = this.d0;
                if (i5 >= 3) {
                    return 2;
                }
                return i5;
            } else if (nextInt <= iArr[i4]) {
                return i4;
            } else {
                i4++;
            }
        }
    }

    public static a L() {
        return u2;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [android.content.Context, com.duoduo.dj.App] */
    private TTAdManager M() {
        if (this.O0 == null) {
            this.O0 = TTAdSdk.init(App.d(), new TTAdConfig.Builder().appId(this.u).appName("DJ多多").titleBarTheme(1).allowShowNotify(true).allowShowPageWhenScreenLock(true).directDownloadNetworkType(4, 3, 5).supportMultiProcess(false).build());
        }
        return this.O0;
    }

    private int N() {
        int i3 = this.o0;
        int i4 = 0;
        if (i3 <= 0) {
            return 0;
        }
        int nextInt = this.j0.nextInt(i3);
        while (true) {
            int[] iArr = this.s0;
            if (i4 >= iArr.length) {
                return 1;
            }
            if (nextInt <= iArr[i4]) {
                return i4;
            }
            i4++;
        }
    }

    private void O() {
        if (!d.e.b.a.n()) {
            d.e.b.g.f.b().a("ADConfig", new k());
        }
        try {
            a(d.e.b.g.f.b().a("ADConfig", "{}"));
            for (int i3 = 0; i3 < 3; i3++) {
                this.D0.add(new LinkedList<>());
                this.d1.add(new LinkedList<>());
                this.E0.add(new LinkedList<>());
            }
            this.e1 = new LinkedList<>();
            if (this.j0 == null) {
                this.j0 = new Random(System.currentTimeMillis());
            }
            if (q()) {
                x();
            }
            if (p()) {
                b();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        i.b.a.c.e().e(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.duoduo.dj.App] */
    private void P() {
        if (this.H0 == null) {
            this.H0 = DuoMobAdUtils.Ins.BaiduIns.getNativeAdIns(App.d(), this.f7882g, this.s, new d());
        }
        IBaiduNative iBaiduNative = this.H0;
        if (iBaiduNative != null) {
            iBaiduNative.makeRequest();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.duoduo.dj.App] */
    private void Q() {
        if (this.G0 == null) {
            this.G0 = DuoMobAdUtils.Ins.BaiduIns.getNativeAdIns(App.d(), this.f7882g, this.n, new b());
        }
        IBaiduNative iBaiduNative = this.G0;
        if (iBaiduNative != null) {
            iBaiduNative.makeRequest();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.duoduo.dj.App] */
    private void R() {
        if (this.I0 == null) {
            this.I0 = DuoMobAdUtils.Ins.GdtIns.getNativeUnifiedAD(App.d(), this.f7885j, this.D, new c());
        }
        this.I0.loadData(3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.duoduo.dj.App] */
    private void S() {
        if (this.K0 == null) {
            this.K0 = DuoMobAdUtils.Ins.GdtIns.getNativeUnifiedAD(App.d(), this.f7885j, this.A, new f());
        }
        this.K0.loadData(10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.duoduo.dj.App] */
    private void T() {
        if (this.L0 == null) {
            this.L0 = DuoMobAdUtils.Ins.GdtIns.getNativeUnifiedAD(App.d(), this.f7885j, this.B, new g());
        }
        this.L0.loadData(3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.duoduo.dj.App] */
    private void U() {
        if (this.M0 == null) {
            this.M0 = DuoMobAdUtils.Ins.GdtIns.getNativeUnifiedAD(App.d(), this.f7885j, this.C, new h());
        }
        this.M0.loadData(3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.duoduo.dj.App] */
    private void V() {
        if (this.N0 == null) {
            this.N0 = DuoMobAdUtils.Ins.GdtIns.getNativeUnifiedAD(App.d(), this.f7885j, this.r, new i());
        }
        this.N0.loadData(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.duoduo.dj.App] */
    public void W() {
        if (!"NoLoadAD".equals(this.l)) {
            if (this.S0 == null) {
                this.S0 = DuoMobAdUtils.Ins.GdtIns.getNativeUnifiedAD(App.d(), this.f7885j, this.l, new t());
            }
            this.S0.loadData(1);
        }
    }

    private void X() {
        this.n0 = 0;
        this.r0 = new int[3];
        for (int i3 = 0; i3 < 3; i3++) {
            this.n0 += this.v0.get(i3).intValue();
            this.r0[i3] = this.n0;
        }
    }

    private void Y() {
        this.k0 = 0;
        this.p0 = new int[3];
        for (int i3 = 0; i3 < 3; i3++) {
            this.k0 += this.t0.get(i3).intValue();
            this.p0[i3] = this.k0;
        }
    }

    private void Z() {
        if (this.D0.get(1).size() < this.e0) {
            y();
        }
        if (this.V0.size() < 2) {
            z();
        }
        if (this.W0.size() < 2) {
            A();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.duoduo.dj.App] */
    private void a0() {
        if (this.J0 == null) {
            this.J0 = DuoMobAdUtils.Ins.GdtIns.getNativeUnifiedAD(App.d(), this.f7885j, this.E, new j());
        }
        this.J0.loadData(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        if (!"NoLoadAD".equals(this.m)) {
            j().loadFeedAd(new AdSlot.Builder().setCodeId(this.m).setSupportDeepLink(true).setImageAcceptedSize(1080, 1920).setAdCount(1).build(), this.U0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        j().loadFeedAd(new AdSlot.Builder().setCodeId(this.t).setSupportDeepLink(true).setImageAcceptedSize(360, 640).setAdCount(5).build(), this.y1);
    }

    static /* synthetic */ int d(a aVar) {
        int i3 = aVar.A0;
        aVar.A0 = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        j().loadFeedAd(new AdSlot.Builder().setCodeId(this.z).setSupportDeepLink(true).setImageAcceptedSize(640, 320).setAdCount(3).build(), this.E1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0() {
        j().loadFeedAd(new AdSlot.Builder().setCodeId(this.v).setSupportDeepLink(true).setImageAcceptedSize(640, 320).setAdCount(1).build(), this.F1);
    }

    private void f0() {
        this.o0 = 0;
        this.s0 = new int[3];
        for (int i3 = 0; i3 < 3; i3++) {
            this.o0 += this.u0.get(i3).intValue();
            this.s0[i3] = this.o0;
        }
    }

    private boolean g0() {
        String str = this.L;
        return str != null && ("All".equals(str) || this.L.contains(com.duoduo.util.b.UMENG_CHANNEL));
    }

    static /* synthetic */ int h(a aVar) {
        int i3 = aVar.w0;
        aVar.w0 = i3 + 1;
        return i3;
    }

    private boolean h0() {
        long a3 = f0.a("InstallTime_" + com.duoduo.util.b.VERSION_NAME, 0L);
        String str = this.f7878c;
        if (str == null) {
            return false;
        }
        if (!"All".equals(str) && !this.f7878c.contains(com.duoduo.util.b.UMENG_CHANNEL)) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (a3 == 0) {
            a3 = currentTimeMillis;
        }
        return ((int) (((currentTimeMillis - a3) / 1000) / 60)) < this.f7879d;
    }

    private boolean i0() {
        String str = this.P;
        return str != null && ("All".equals(str) || this.P.contains(com.duoduo.util.b.UMENG_CHANNEL));
    }

    private boolean j0() {
        return a(0).isEmpty() && a(1).isEmpty() && a(2).isEmpty();
    }

    private boolean k0() {
        String str = this.I;
        return str != null && ("All".equals(str) || this.I.contains(com.duoduo.util.b.UMENG_CHANNEL));
    }

    static /* synthetic */ int l(a aVar) {
        int i3 = aVar.c1;
        aVar.c1 = i3 + 1;
        return i3;
    }

    private boolean l0() {
        String str = this.M;
        return str != null && ("All".equals(str) || this.M.contains(com.duoduo.util.b.UMENG_CHANNEL));
    }

    static /* synthetic */ int m(a aVar) {
        int i3 = aVar.a1;
        aVar.a1 = i3 + 1;
        return i3;
    }

    private boolean m0() {
        String str = this.U;
        return str != null && ("All".equals(str) || this.U.contains(com.duoduo.util.b.UMENG_CHANNEL));
    }

    static /* synthetic */ int n(a aVar) {
        int i3 = aVar.b1;
        aVar.b1 = i3 + 1;
        return i3;
    }

    private boolean n0() {
        return this.E0.get(0).isEmpty() && this.E0.get(1).isEmpty() && this.E0.get(2).isEmpty();
    }

    private boolean o0() {
        String str = this.Q;
        return str != null && ("All".equals(str) || this.Q.contains(com.duoduo.util.b.UMENG_CHANNEL));
    }

    static /* synthetic */ int p(a aVar) {
        int i3 = aVar.x0;
        aVar.x0 = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0() {
        this.M1 = false;
        this.H1 = null;
        this.I1.setVisibility(8);
        View view = this.K1;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0() {
        this.M1 = true;
        i.b.a.c.e().c(new d.e.b.f.c());
        if (!"DuoduoSearch".equals(com.duoduo.util.b.UMENG_CHANNEL)) {
            this.I1.setVisibility(0);
        }
    }

    private boolean r0() {
        return n() && l0();
    }

    static /* synthetic */ int s(a aVar) {
        int i3 = aVar.o1;
        aVar.o1 = i3 + 1;
        return i3;
    }

    static /* synthetic */ int u(a aVar) {
        int i3 = aVar.r1;
        aVar.r1 = i3 + 1;
        return i3;
    }

    static /* synthetic */ int v(a aVar) {
        int i3 = aVar.z0;
        aVar.z0 = i3 + 1;
        return i3;
    }

    static /* synthetic */ int x(a aVar) {
        int i3 = aVar.h1;
        aVar.h1 = i3 + 1;
        return i3;
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventNetworkStateChanged(d.e.b.f.l lVar) {
        if (lVar != null && lVar.f7857a) {
            this.x0 = 0;
            this.w0 = 0;
        }
    }

    private void A() {
        if ("NoLoadAD".equals(this.C) || this.q1) {
            return;
        }
        if (this.r1 < this.b0) {
            this.q1 = true;
            try {
                U();
            } catch (Throwable th) {
                th.printStackTrace();
                this.q1 = false;
            }
        } else if (!this.p1) {
            o0.d(GDT_FEED_EVENT, "RealNoAD");
            this.p1 = true;
        }
    }

    private void B() {
        if (!"NoLoadAD".equals(this.D) && !this.Z0) {
            this.Z0 = true;
            if (this.c1 < this.b0) {
                try {
                    R();
                } catch (Throwable th) {
                    th.printStackTrace();
                    this.Z0 = false;
                }
            }
        }
    }

    private void C() {
        if ("NoLoadAD".equals(this.r) || this.t1) {
            return;
        }
        if (this.z0 < this.b0) {
            this.t1 = true;
            try {
                V();
            } catch (Throwable th) {
                this.t1 = false;
                th.printStackTrace();
            }
        } else if (!this.s1) {
            o0.d(GDT_VIDEO_FEED_EVENT, "RealNoAD");
            com.duoduo.util.v0.a.b(GDT_VIDEO_FEED_EVENT, "RealNoAD");
            this.s1 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        if ("NoLoadAD".equals(this.E) || this.g1) {
            return;
        }
        if (this.h1 < this.b0) {
            this.g1 = true;
            try {
                a0();
            } catch (Throwable th) {
                th.printStackTrace();
                this.g1 = false;
            }
        } else if (!this.f1) {
            o0.d(SONG_DETAIL_FEED_EVENT, "RealNoAD");
            this.f1 = true;
        }
    }

    private void E() {
        if (!"NoLoadAD".equals(this.z) && !this.Y0) {
            this.Y0 = true;
            if (this.b1 < this.b0) {
                com.duoduo.util.w.a(w.b.NORMAL, new v());
            }
        }
    }

    private void F() {
        if ("NoLoadAD".equals(this.t) || this.w1) {
            return;
        }
        if (this.C0 < this.b0) {
            this.w1 = true;
            com.duoduo.util.w.a(w.b.NORMAL, new w());
        } else if (!this.v1) {
            o0.d(TT_VIDEO_FEED_EVENT, "RealNoAD");
            com.duoduo.util.v0.a.b(TT_VIDEO_FEED_EVENT, "RealNoAD");
            this.v1 = true;
        }
    }

    private void G() {
        if (this.D1 || "NoLoadAD".equals(this.v)) {
            return;
        }
        if (this.y0 < this.b0) {
            this.D1 = true;
            com.duoduo.util.w.a(w.b.NORMAL, new RunnableC0198a());
        } else if (!this.C1) {
            o0.d(TT_FEED_EVENT, "RealNoAD");
            this.C1 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        if (this.E0.get(2).size() < 5) {
            F();
        }
        if (this.E0.get(1).size() < 5) {
            C();
        }
    }

    private int I() {
        int nextInt;
        int i3 = this.l0;
        if (i3 > 0 && (nextInt = this.j0.nextInt(i3)) >= this.q0[0]) {
            return nextInt < this.m0 ? 1 : 2;
        }
        return 0;
    }

    private int J() {
        int i3 = this.n0;
        int i4 = 0;
        if (i3 <= 0) {
            return 0;
        }
        int nextInt = this.j0.nextInt(i3);
        while (true) {
            int[] iArr = this.r0;
            if (i4 >= iArr.length) {
                int i5 = this.d0;
                if (i5 >= 3) {
                    return 2;
                }
                return i5;
            } else if (nextInt <= iArr[i4]) {
                return i4;
            } else {
                i4++;
            }
        }
    }

    private void u() {
        Object obj = this.H1;
        if (obj != null) {
            if (obj instanceof IAdView) {
                ((IAdView) obj).destroy();
            } else if (obj instanceof IGdtBannerView) {
                ((IGdtBannerView) obj).destroy();
            } else if (obj instanceof RelativeLayout) {
                ((RelativeLayout) obj).removeAllViews();
            }
            p0();
        }
    }

    private void v() {
        if (!"NoLoadAD".equals(this.s) && !this.X0) {
            this.X0 = true;
            if (this.a1 < this.b0) {
                try {
                    P();
                } catch (Throwable th) {
                    th.printStackTrace();
                    this.X0 = false;
                }
            }
        }
    }

    private void w() {
        if ("NoLoadAD".equals(this.n) || this.j1) {
            return;
        }
        if (this.w0 < this.b0) {
            this.j1 = true;
            try {
                Q();
            } catch (Throwable th) {
                th.printStackTrace();
                this.j1 = false;
            }
        } else if (!this.i1) {
            o0.d(BD_FEED_EVENT, "RealNoAD");
            this.i1 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (this.D0.get(0).size() < this.e0) {
            w();
        }
        Z();
        if (this.D0.get(2).size() < this.e0) {
            G();
        }
    }

    private void y() {
        if ("NoLoadAD".equals(this.A) || this.l1) {
            return;
        }
        if (this.x0 < this.b0) {
            this.l1 = true;
            try {
                S();
            } catch (Throwable th) {
                th.printStackTrace();
                this.l1 = false;
            }
        } else if (!this.k1) {
            o0.d(GDT_FEED_EVENT, "RealNoAD");
            this.k1 = true;
        }
    }

    private void z() {
        if ("NoLoadAD".equals(this.B) || this.n1) {
            return;
        }
        if (this.o1 < this.b0) {
            this.n1 = true;
            try {
                T();
            } catch (Throwable th) {
                th.printStackTrace();
                this.n1 = false;
            }
        } else if (!this.m1) {
            o0.d(GDT_FEED_EVENT, "RealNoAD");
            this.m1 = true;
        }
    }

    public void m() {
        if (t()) {
            H();
        }
    }

    public boolean n() {
        return this.f7876a == 1 && !d.e.b.g.q.k().i() && ((System.currentTimeMillis() - f0.a(KEY_NO_AD_TIMESTAMP, 0L)) / 1000) / 60 > ((long) this.h0) && !"All".equals(this.f7877b) && !this.f7877b.contains(com.duoduo.util.b.UMENG_CHANNEL) && !h0();
    }

    public void o() {
        com.duoduo.util.w.a(w.b.NORMAL, new s());
    }

    public boolean p() {
        return n() && g0();
    }

    public boolean q() {
        return n() && i0();
    }

    public boolean r() {
        return n() && o0();
    }

    public boolean s() {
        return n() && k0();
    }

    public boolean t() {
        return n() && m0();
    }

    public TTDrawFeedAd b(Activity activity) {
        if (!this.F0.isEmpty()) {
            return this.F0.pop();
        }
        return null;
    }

    public TTAdNative c(Activity activity) {
        if (this.R0 == null) {
            this.R0 = M().createAdNative(activity);
        }
        return this.R0;
    }

    public void d(Activity activity) {
        if (this.F0.size() > 1) {
            i.b.a.c.e().c(new d.e.b.f.a(2));
        } else {
            a(activity);
        }
    }

    public com.duoduo.data.model.y.f e() {
        int i3 = this.c0;
        com.duoduo.data.model.y.f fVar = null;
        if (i3 != -1) {
            if (i3 >= 3 && (i3 = this.d0) >= 3) {
                i3 = 0;
            }
            LinkedList<com.duoduo.data.model.y.f> a3 = a(i3);
            if (!a3.isEmpty()) {
                com.duoduo.data.model.y.f pop = a3.pop();
                x();
                return pop;
            }
            x();
        } else if (!j0()) {
            int K = K();
            for (int i4 = 0; a(K).isEmpty() && i4 < 100; i4++) {
                K = K();
            }
            LinkedList<com.duoduo.data.model.y.f> a4 = a(K);
            if (!a4.isEmpty()) {
                fVar = a4.pop();
            }
            x();
            return fVar;
        } else {
            x();
        }
        o0.d(FEED_AD_EVENT, "ShowFailed");
        return null;
    }

    public com.duoduo.data.model.y.f f() {
        com.duoduo.data.model.y.f fVar;
        int i3 = this.c0;
        com.duoduo.data.model.y.f fVar2 = null;
        if (i3 != -1) {
            if (i3 >= 3 && (i3 = this.d0) >= 3) {
                i3 = 0;
            }
            LinkedList<com.duoduo.data.model.y.f> linkedList = this.d1.get(i3);
            if (!linkedList.isEmpty()) {
                try {
                    fVar = linkedList.pop();
                } catch (Exception e3) {
                    e3.printStackTrace();
                    fVar = null;
                }
                b();
                return fVar;
            }
            b();
        } else if (!j0()) {
            int J = J();
            for (int i4 = 0; this.d1.get(J).isEmpty() && i4 < 100; i4++) {
                J = J();
            }
            try {
                LinkedList<com.duoduo.data.model.y.f> linkedList2 = this.d1.get(J);
                if (!linkedList2.isEmpty()) {
                    fVar2 = linkedList2.pop();
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            b();
            return fVar2;
        } else {
            b();
        }
        return null;
    }

    public com.duoduo.data.model.y.f g() {
        LinkedList<com.duoduo.data.model.y.f> linkedList = this.E0.get(1);
        if (!linkedList.isEmpty()) {
            return linkedList.pop();
        }
        return null;
    }

    public com.duoduo.data.model.y.f h() {
        if (!this.e1.isEmpty()) {
            com.duoduo.data.model.y.f pop = this.e1.pop();
            if (this.e1.size() < 2) {
                D();
            }
            return pop;
        }
        D();
        return null;
    }

    public com.duoduo.data.model.y.f i() {
        return this.T0;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.duoduo.dj.App] */
    public TTAdNative j() {
        if (this.P0 == null) {
            this.P0 = M().createAdNative(App.d());
        }
        return this.P0;
    }

    public com.duoduo.data.model.y.f k() {
        com.duoduo.data.model.y.f fVar = null;
        if (!n0()) {
            int N = N();
            for (int i3 = 0; this.E0.get(N).isEmpty() && i3 < 100; i3++) {
                N = N();
            }
            LinkedList<com.duoduo.data.model.y.f> linkedList = this.E0.get(N);
            if (!linkedList.isEmpty()) {
                fVar = linkedList.pop();
            }
            H();
            return fVar;
        }
        H();
        return null;
    }

    public int l() {
        return this.f0;
    }

    public void b() {
        if (this.d1.get(0).size() < 2) {
            v();
        }
        if (this.d1.get(1).size() < 2) {
            B();
        }
        if (this.d1.get(2).size() < 2) {
            E();
        }
    }

    public boolean c() {
        return this.M1;
    }

    public int d() {
        return this.L1;
    }

    private void c(Activity activity, RelativeLayout relativeLayout) {
        AdSlot.Builder imageAcceptedSize = new AdSlot.Builder().setCodeId(this.y).setSupportDeepLink(true).setImageAcceptedSize(640, 100);
        c(activity).loadBannerAd(imageAcceptedSize.setUserID(d.e.b.g.q.k().c() + "").build(), new p(activity, relativeLayout));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b(int i3) {
        int I;
        int i4 = 0;
        while (true) {
            I = I();
            if (I != i3 || i4 > 20) {
                break;
            }
            i4++;
        }
        this.L1 = I;
        return I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f7876a = com.duoduo.util.s.a(jSONObject, "IsOpen", 1);
            this.f7877b = com.duoduo.util.s.a(jSONObject, "PureChannel", "Jinli");
            this.f7878c = com.duoduo.util.s.a(jSONObject, "DealyChannel", "Anzhi|LeTV|PP|Vivo|OPPO|Xiaomi|Huawei|Samsung");
            this.f7879d = com.duoduo.util.s.a(jSONObject, "DelayMinutes", 120);
            this.f7882g = com.duoduo.util.s.a(jSONObject, "BaiduAppIdV2", n2);
            this.f7884i = com.duoduo.util.s.a(jSONObject, "BaiduSplashPosIdV2", o2);
            this.p = com.duoduo.util.s.a(jSONObject, "BaiduBannerPosIdV2", p2);
            this.n = com.duoduo.util.s.a(jSONObject, "BaiduFeedPosIdV2", q2);
            this.o = com.duoduo.util.s.a(jSONObject, "BaiduInterPosIdV2", s2);
            this.s = com.duoduo.util.s.a(jSONObject, "BdFeedOnBannerPosIdV2", r2);
            this.f7885j = com.duoduo.util.s.a(jSONObject, "GdtAppId", U1);
            this.f7886k = com.duoduo.util.s.a(jSONObject, "GdtSplashPosId", V1);
            this.q = com.duoduo.util.s.a(jSONObject, "GdtBannerPosId", "NoLoadAD");
            this.A = com.duoduo.util.s.a(jSONObject, "GdtFeedPosIdV2", X1);
            this.B = com.duoduo.util.s.a(jSONObject, "GdtFeedSecondPosIdV2", Y1);
            this.C = com.duoduo.util.s.a(jSONObject, "GdtFeedThirdPosIdV2", Z1);
            this.l = com.duoduo.util.s.a(jSONObject, "GdtFeedSplashPosIdV2", W1);
            this.r = com.duoduo.util.s.a(jSONObject, "GdtVideoFeedPosIdV2", a2);
            this.D = com.duoduo.util.s.a(jSONObject, "GdtFeedOnBannerPosIdV2", c2);
            this.E = com.duoduo.util.s.a(jSONObject, "GdtSongDetailFeedPosIdV2", b2);
            this.u = com.duoduo.util.s.a(jSONObject, "ToutiaoAppId", e2);
            this.f7883h = com.duoduo.util.s.a(jSONObject, "ToutiaoSplashPosId", f2);
            this.v = com.duoduo.util.s.a(jSONObject, "ToutiaoFeedPosId", i2);
            this.w = com.duoduo.util.s.a(jSONObject, "ToutiaoRewardPosId", j2);
            this.x = com.duoduo.util.s.a(jSONObject, "ToutiaoDrawPosId", k2);
            this.y = com.duoduo.util.s.a(jSONObject, "ToutiaoBannerPosId", l2);
            this.z = com.duoduo.util.s.a(jSONObject, "TTFeedOnBannerPosId", m2);
            this.m = com.duoduo.util.s.a(jSONObject, "TTFeedSplashPosId", g2);
            this.t = com.duoduo.util.s.a(jSONObject, "TTVideoFeedPosId", h2);
            this.I = com.duoduo.util.s.a(jSONObject, "SplashADChannel", "All");
            this.G = com.duoduo.util.s.a(jSONObject, "SplashADMode", 0);
            this.H = com.duoduo.util.s.a(jSONObject, "SplashADSource", 1);
            this.I = com.duoduo.util.s.a(jSONObject, "SplashADChannel", "All");
            this.F = com.duoduo.util.s.a(jSONObject, "SplashADDuration", (int) com.github.mjdev.libaums.g.c.TRANSFER_TIMEOUT);
            this.K = com.duoduo.util.s.a(jSONObject, "SplashSourcePriority", Arrays.asList(1, 3, 0, 2));
            this.J = com.duoduo.util.s.a(jSONObject, "SplashSilenceDurationV2", 500);
            this.f7880e = com.duoduo.util.s.a(jSONObject, "SplashFeedLoadDelay", 2500);
            this.L = com.duoduo.util.s.a(jSONObject, "BannerADChannel", "none");
            this.M = com.duoduo.util.s.a(jSONObject, "VideoBannerChannel", "none");
            this.N = com.duoduo.util.s.a(jSONObject, "BannerSource", 1);
            this.O = com.duoduo.util.s.a(jSONObject, "BannerInterval", 30);
            List<Integer> a3 = com.duoduo.util.s.a(jSONObject, "BannerSourcePercent", Arrays.asList(40, 40, 20));
            this.m0 = a3.get(0).intValue() + a3.get(1).intValue();
            if (a3.size() > 2) {
                this.l0 = a3.get(0).intValue() + a3.get(1).intValue() + a3.get(2).intValue();
            } else {
                this.l0 = a3.get(0).intValue() + a3.get(1).intValue() + 20;
            }
            this.q0 = new int[]{a3.get(0).intValue(), this.m0, this.l0};
            this.P = com.duoduo.util.s.a(jSONObject, "FeedsChannel", "All");
            this.V = com.duoduo.util.s.a(jSONObject, "FeedsStartPos", 5);
            this.W = com.duoduo.util.s.a(jSONObject, "FeedsInterval", 10);
            this.X = com.duoduo.util.s.a(jSONObject, "VideoFeedsStartPos", 3);
            this.Y = com.duoduo.util.s.a(jSONObject, "VideoFeedsInterval", 10);
            this.Z = com.duoduo.util.s.a(jSONObject, "VideoFeedsDetailInterval", 6);
            this.a0 = com.duoduo.util.s.a(jSONObject, "FeedsShowTimes", 3);
            this.c0 = com.duoduo.util.s.a(jSONObject, "FeedsADSource", -1);
            this.b0 = com.duoduo.util.s.a(jSONObject, "FeedsRetryTimes", 5);
            this.d0 = com.duoduo.util.s.a(jSONObject, "FeedsDefaultSource", 1);
            this.f0 = com.duoduo.util.s.a(jSONObject, "VideoFeedsDuration", 5);
            this.U = com.duoduo.util.s.a(jSONObject, "VideoFeedsChannel", "All");
            this.Q = com.duoduo.util.s.a(jSONObject, "RewardChannel", "All");
            this.R = com.duoduo.util.s.a(jSONObject, "RewardDuration", (int) com.duoduo.util.t.T_HOUR);
            this.S = com.duoduo.util.s.a(jSONObject, "RewardCoin", 1);
            this.T = com.duoduo.util.s.a(jSONObject, "RewardCnt", 10);
            this.h0 = com.duoduo.util.s.a(jSONObject, "ShutAdDuration", 60);
            this.i0 = com.duoduo.util.s.a(jSONObject, "RewardResId", 1);
            this.g0 = com.duoduo.util.s.a(jSONObject, "FeedOnBannerShowDuration", 10000);
            this.t0 = com.duoduo.util.s.a(jSONObject, "FeedsSourcePercent", Arrays.asList(40, 60, 50));
            Y();
            this.u0 = com.duoduo.util.s.a(jSONObject, "VideoFeedsSourcePercent", Arrays.asList(0, 30, 70));
            f0();
            this.v0 = com.duoduo.util.s.a(jSONObject, "FeedOnBannerSrcPercent", Arrays.asList(30, 50, 20));
            X();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private void b(Activity activity, RelativeLayout relativeLayout) {
        IGdtBannerView bannerView = DuoMobAdUtils.Ins.GdtIns.getBannerView(activity, this.f7885j, this.q);
        if (bannerView != null) {
            bannerView.setRefresh(this.O);
            bannerView.setADListener(new o(activity));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            relativeLayout.addView(bannerView.getView(), layoutParams);
            bannerView.loadAD();
            this.H1 = bannerView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Activity activity) {
        AdSlot build = new AdSlot.Builder().setCodeId(this.x).setSupportDeepLink(true).setImageAcceptedSize(1080, 1920).setAdCount(1).build();
        if (j() != null) {
            j().loadDrawFeedAd(build, new z(activity));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Activity activity, String str, Runnable runnable) {
        this.O1.setRewardAdInteractionListener(new r(str, runnable));
        this.O1.showRewardVideoAd(activity);
    }

    public LinkedList<com.duoduo.data.model.y.f> a(int i3) {
        if (i3 != 1) {
            return this.D0.get(i3);
        }
        if (!this.D0.get(i3).isEmpty()) {
            return this.D0.get(i3);
        }
        if (!this.V0.isEmpty()) {
            return this.V0;
        }
        return this.W0;
    }

    public void a(Activity activity) {
        if ("NoLoadAD".equals(this.x) || this.A1) {
            return;
        }
        if (this.A0 < this.b0) {
            this.A1 = true;
            com.duoduo.util.w.a(w.b.NORMAL, new y(activity));
        } else if (!this.z1) {
            o0.d(TT_SVIDEO_EVENT, "RealNoAD");
            this.z1 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(List<com.duoduo.data.model.y.f> list, int i3) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            this.D0.get(i3).add(list.get(i4));
        }
    }

    public void a(Activity activity, RelativeLayout relativeLayout, View view, View view2) {
        this.K1 = view2;
        a(activity, relativeLayout, view, o0.EVENT_SONG_LIST);
    }

    public void a(Activity activity, RelativeLayout relativeLayout, View view, String str) {
        this.G1 = relativeLayout;
        boolean p3 = p();
        if ("Video".equals(str)) {
            p3 = r0();
        }
        if (p3) {
            int i3 = this.N;
            this.L1 = i3;
            a(activity, relativeLayout, i3);
            if (view != null) {
                this.I1 = view;
                this.I1.setOnClickListener(this.N1);
            }
        }
    }

    public void a() {
        u();
        o0.d(FEED_AD_ON_BANNER_EVENT, "ClickClose");
    }

    private void a(Activity activity, RelativeLayout relativeLayout, int i3) {
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
            if (i3 == 0) {
                if (!"NoLoadAD".equals(this.p)) {
                    a(activity, relativeLayout);
                }
            } else if (i3 == 1) {
                if (!"NoLoadAD".equals(this.q)) {
                    b(activity, relativeLayout);
                }
            } else if (i3 == 2 && !"NoLoadAD".equals(this.y)) {
                c(activity, relativeLayout);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, int i3) {
        this.J1++;
        if (this.J1 <= 5) {
            a(activity, this.G1, i3);
        }
    }

    private void a(Activity activity, RelativeLayout relativeLayout) {
        IAdView adViewIns = DuoMobAdUtils.Ins.BaiduIns.getAdViewIns(activity, this.f7882g, this.p, new n(activity));
        if (adViewIns != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            relativeLayout.addView(adViewIns.getAdView(), layoutParams);
            com.duoduo.util.v0.a.c(P1, "Installed Baidu AD");
            this.H1 = adViewIns;
        }
    }

    public void a(Activity activity, String str, Runnable runnable) {
        if (!"NoLoadAD".equals(this.w)) {
            if (this.Q0 == null) {
                this.Q0 = M().createAdNative(activity);
            }
            this.B0 = 0;
            a(activity, str, this.w, 1, this.Q0, runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, String str, String str2, int i3, TTAdNative tTAdNative, Runnable runnable) {
        if (tTAdNative != null) {
            AdSlot.Builder imageAcceptedSize = new AdSlot.Builder().setCodeId(str2).setSupportDeepLink(true).setImageAcceptedSize(1080, 1920);
            tTAdNative.loadRewardVideoAd(imageAcceptedSize.setUserID(d.e.b.g.q.k().c() + "").setOrientation(i3).build(), new q(activity, str, str2, i3, tTAdNative, runnable));
        }
    }
}
