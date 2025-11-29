package com.bytedance.sdk.openadsdk.activity;

import a.b.a.h0;
import a.b.a.l0;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteCallbackList;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.ITTAppDownloadListener;
import com.bytedance.sdk.openadsdk.c.j;
import com.bytedance.sdk.openadsdk.core.a.e;
import com.bytedance.sdk.openadsdk.core.ac;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i.l;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.core.video.view.RewardDislikeDialog;
import com.bytedance.sdk.openadsdk.core.video.view.RewardDislikeToast;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.c;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.e.b;
import com.bytedance.sdk.openadsdk.e.c;
import com.bytedance.sdk.openadsdk.f.a.d;
import com.bytedance.sdk.openadsdk.utils.HomeWatcherReceiver;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.p;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class TTBaseVideoActivity extends Activity implements b, HomeWatcherReceiver.a, ai.a {
    protected static RemoteCallbackList<ITTAppDownloadListener> Z;
    a A;
    w B;
    w C;
    HomeWatcherReceiver D;
    String G;
    String H;
    int I;
    int J;
    String K;
    int M;
    int P;
    protected com.bytedance.sdk.openadsdk.core.widget.a X;

    /* renamed from: a  reason: collision with root package name */
    TopProxyLayout f1564a;
    private e aA;
    private boolean aB;
    private c aC;
    private boolean aD;
    private AtomicBoolean aE;
    private View.OnClickListener aF;
    private boolean aG;
    private ExecutorService aH;
    private int aI;
    protected IListenerManager aa;
    protected String ab;
    LinearLayout af;
    TTRoundRectImageView ag;
    TextView ah;
    TTRatingBar ai;
    TextView aj;
    TextView ak;
    boolean ap;
    TextView aq;
    String aw;
    boolean ax;
    View ay;
    protected com.bytedance.sdk.openadsdk.e.a az;

    /* renamed from: b  reason: collision with root package name */
    RelativeLayout f1565b;

    /* renamed from: c  reason: collision with root package name */
    Context f1566c;

    /* renamed from: d  reason: collision with root package name */
    SSWebView f1567d;

    /* renamed from: e  reason: collision with root package name */
    SSWebView f1568e;

    /* renamed from: f  reason: collision with root package name */
    ImageView f1569f;

    /* renamed from: g  reason: collision with root package name */
    RelativeLayout f1570g;

    /* renamed from: h  reason: collision with root package name */
    TTRoundRectImageView f1571h;

    /* renamed from: i  reason: collision with root package name */
    TextView f1572i;

    /* renamed from: j  reason: collision with root package name */
    TextView f1573j;

    /* renamed from: k  reason: collision with root package name */
    TextView f1574k;
    FrameLayout l;
    FrameLayout m;
    FrameLayout n;
    TTRatingBar o;
    k p;
    j q;
    String r;
    long t;
    String u;
    int v;
    RewardDislikeDialog x;
    RewardDislikeToast y;
    com.bytedance.sdk.openadsdk.core.video.nativevideo.c z;
    boolean s = true;
    boolean w = false;
    final ai E = new ai(Looper.getMainLooper(), this);
    final Map<String, a> F = Collections.synchronizedMap(new HashMap());
    boolean L = false;
    int N = 5;
    int O = 3;
    final AtomicBoolean Q = new AtomicBoolean(false);
    final AtomicBoolean R = new AtomicBoolean(false);
    final AtomicBoolean S = new AtomicBoolean(false);
    final AtomicBoolean T = new AtomicBoolean(false);
    final AtomicBoolean U = new AtomicBoolean(false);
    final AtomicBoolean V = new AtomicBoolean(false);
    protected final AtomicBoolean W = new AtomicBoolean(false);
    protected final String Y = Build.MODEL;
    protected boolean ac = false;
    protected boolean ad = false;
    protected int ae = 0;
    AtomicBoolean al = new AtomicBoolean(true);
    int am = 0;
    String an = "";
    int ao = 7;
    long ar = 0;
    int as = 0;
    long at = 0;
    long au = 0;
    AtomicBoolean av = new AtomicBoolean(false);

    public TTBaseVideoActivity() {
        this.aw = this instanceof TTRewardVideoActivity ? m907("犰\uda87\uf140ﾞ犰\uda86\uf152ﾛ犝\uda94\uf15eﾛ犧\uda8d").intern() : m907("犤\uda97\uf15bﾓ犱\uda81\uf145ﾚ犧\uda8c\uf168ﾖ犬\uda96\uf152ﾍ犱\uda96\uf15eﾋ犫\uda83\uf15bﾠ犣\uda86").intern();
        this.ax = false;
        this.aD = true;
        this.aE = new AtomicBoolean(false);
        this.ay = null;
        this.aF = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.2
            /* renamed from: ًًٌٌٍٍُُُُُِِْْْٜٜٕٖٕٟٜٕٟٝٓٝٝ٘ٝٝٚٔٚٗٛٗٓٛ  reason: not valid java name and contains not printable characters */
            private static String m919(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 35741));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 53257));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 12041));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٍٍَُِّّّّْٟٟٜٟٕٟٜٖٜٟٜٜٖٙٓٛٓٙ٘ٙٗٓٙٗٞٚ  reason: not valid java name and contains not printable characters */
            private static int m920(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2049771478;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTBaseVideoActivity.this.a(view);
            }
        };
        this.aG = false;
        this.az = new com.bytedance.sdk.openadsdk.e.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.5
            /* renamed from: ًًًًٌٌٍََُُُِّّْْٟٕٕٜٟٜٟٜٖٕٓٓٗٛٝٙٗ٘ٗٞٞٗٔ  reason: not valid java name and contains not printable characters */
            private static int m925(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-553456619);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٍَََُّّْْٕٜٜٜٜٕٖٕٖٜٝٓ٘ٝ٘ٛٙٔٞ٘ٝٝٔٛٛٓٗٙٝ  reason: not valid java name and contains not printable characters */
            private static String m926(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 60572));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 60437));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 33735));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.e.a
            public int a() {
                SSWebView sSWebView = TTBaseVideoActivity.this.f1567d;
                int measuredHeight = sSWebView != null ? sSWebView.getMeasuredHeight() : -1;
                s.c(m926("\uecc8\uec41莆ﾑ\uecf8\uec67莨ﾖ\uecf8\uec5a莥ﾕ\uecf9\uec76莳").intern(), m926("\uecf1\uec42莢ﾝ\uecca\uec7c莢ﾈ\ueca2\uec2b菹\uffc1\uecf4\uec70莮ﾘ\uecf4\uec61菺").intern() + measuredHeight);
                return measuredHeight <= 0 ? ag.c(TTBaseVideoActivity.this.f1566c) : measuredHeight;
            }

            @Override // com.bytedance.sdk.openadsdk.e.a
            public int b() {
                SSWebView sSWebView = TTBaseVideoActivity.this.f1567d;
                int measuredWidth = sSWebView != null ? sSWebView.getMeasuredWidth() : -1;
                s.c(m926("\uecc8\uec41莆ﾑ\uecf8\uec67莨ﾖ\uecf8\uec5a莥ﾕ\uecf9\uec76莳").intern(), m926("\uecf1\uec42莢ﾝ\uecca\uec7c莢ﾈ\ueca2\uec2b菹\uffc1\ueceb\uec7c莣ﾋ\uecf4\uec28").intern() + measuredWidth);
                return measuredWidth <= 0 ? ag.b(TTBaseVideoActivity.this.f1566c) : measuredWidth;
            }
        };
        this.aI = -1;
    }

    private String G() {
        k kVar;
        String m = n.h().m();
        String intern = m907("犒\uda8e\uf156ﾆ犣\uda80\uf15bﾚ").intern();
        s.c(intern, m907("犥\uda87\uf143ﾯ犮\uda83\uf14eﾞ犠\uda8e\uf152ﾳ犭\uda83\uf153ﾷ狷\udab7\uf145ﾓ狯\udadc\uf15bﾐ犣\uda86\uf17fￊ犗\uda90\uf15bￂ").intern() + m);
        if (TextUtils.isEmpty(m) || (kVar = this.p) == null || kVar.H() == null) {
            return m;
        }
        String intern2 = this.N == 15 ? m907("犲\uda8d\uf145ﾋ犰\uda83\uf15eﾋ").intern() : m907("犮\uda83\uf159ﾛ犱\uda81\uf156ﾏ犧").intern();
        String c2 = this.p.H().c();
        int e2 = this.p.H().e();
        int f2 = this.p.H().f();
        String a2 = this.p.w().a();
        String G = this.p.G();
        String d2 = this.p.H().d();
        String b2 = this.p.H().b();
        String c3 = this.p.H().c();
        String D = this.p.D();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(m907("犣\uda92\uf147ﾑ犣\uda8f\uf152ￂ").intern());
        stringBuffer.append(URLEncoder.encode(c2));
        stringBuffer.append(m907("狤\uda91\uf143ﾞ犰\uda91\uf10a").intern());
        stringBuffer.append(e2);
        stringBuffer.append(m907("狤\uda81\uf158ﾒ犯\uda87\uf159ﾋ犱\udadf").intern());
        stringBuffer.append(f2);
        stringBuffer.append(m907("狤\uda8b\uf154ﾐ犬\udadf").intern());
        stringBuffer.append(URLEncoder.encode(a2));
        stringBuffer.append(m907("狤\uda86\uf158ﾈ犬\uda8e\uf158ﾞ犦\uda8b\uf159ﾘ狿").intern());
        stringBuffer.append(true);
        stringBuffer.append(m907("狤\uda8b\uf153ￂ").intern());
        stringBuffer.append(URLEncoder.encode(G));
        stringBuffer.append(m907("狤\uda92\uf15cﾘ犝\uda8c\uf156ﾒ犧\udadf").intern());
        stringBuffer.append(URLEncoder.encode(d2));
        stringBuffer.append(m907("狤\uda86\uf158ﾈ犬\uda8e\uf158ﾞ犦\udabd\uf142ﾍ犮\udadf").intern());
        stringBuffer.append(URLEncoder.encode(b2));
        stringBuffer.append(m907("狤\uda8c\uf156ﾒ犧\udadf").intern());
        stringBuffer.append(URLEncoder.encode(c3));
        stringBuffer.append(m907("狤\uda8d\uf145ﾖ犧\uda8c\uf143ﾞ状\uda8b\uf158ﾑ狿").intern());
        stringBuffer.append(intern2);
        stringBuffer.append(m907("狤\uda83\uf147ﾏ状\uda8b\uf143ﾓ犧\udadf").intern());
        stringBuffer.append(URLEncoder.encode(D));
        String str = m + m907("狽").intern() + stringBuffer.toString();
        s.c(intern, m907("犒\uda8e\uf156ﾆ犣\uda80\uf15bﾚ狯\uda8e\uf158ﾞ犦\udaaa\uf102ﾪ犰\uda8e\uf10a").intern() + str);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        SSWebView sSWebView;
        if (!this.aE.getAndSet(true) && (sSWebView = this.f1567d) != null && this.f1568e != null) {
            ag.a(sSWebView, 0);
            ag.a(this.f1568e, 8);
        }
    }

    private void I() {
        this.af = (LinearLayout) findViewById(z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf151ﾊ犮\uda8e\uf168ﾚ犬\uda86\uf154ﾞ犰\uda86\uf168ﾝ犣\uda81\uf15cﾊ犲").intern()));
        this.ag = (TTRoundRectImageView) findViewById(z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf156ﾛ犝\uda8b\uf154ﾐ犬\udabd\uf155ﾞ犡\uda89\uf142ﾏ").intern()));
        this.ah = (TextView) findViewById(z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf156ﾛ犝\uda83\uf147ﾏ犬\uda83\uf15aﾚ犝\uda80\uf156ﾜ犩\uda97\uf147").intern()));
        this.ai = (TTRatingBar) findViewById(z.e(this, m907("状\uda96\uf168ﾍ犠\udabd\uf144ﾜ犭\uda90\uf152ﾠ犠\uda83\uf154ﾔ犷\uda92").intern()));
        this.aj = (TextView) findViewById(z.e(this, m907("状\uda96\uf168ﾜ犭\uda8f\uf15aﾚ犬\uda96\uf168ﾝ犣\uda81\uf15cﾊ犲").intern()));
        this.ak = (TextView) findViewById(z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf156ﾛ犝\uda86\uf158ﾈ犬\uda8e\uf158ﾞ犦\udabd\uf155ﾞ犡\uda89\uf142ﾏ").intern()));
        TTRatingBar tTRatingBar = this.ai;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.ai.setStarFillNum(4);
            this.ai.setStarImageWidth(ag.c(this, 16.0f));
            this.ai.setStarImageHeight(ag.c(this, 16.0f));
            this.ai.setStarImagePadding(ag.c(this, 4.0f));
            this.ai.a();
        }
    }

    private void J() {
        k kVar = this.p;
        if (kVar != null) {
            int d2 = af.d(kVar.J());
            d f2 = d.b().a(this.ao).c(String.valueOf(d2)).f(af.h(this.p.J()));
            f2.b(this.am).g(this.an);
            f2.h(this.p.J()).d(this.p.G());
            com.bytedance.sdk.openadsdk.f.a.a().l(f2);
        }
    }

    private void K() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        if (cVar != null && cVar.t() != null) {
            this.t = this.z.m();
            if (this.z.t().h() || !this.z.t().l()) {
                this.z.h();
                this.z.k();
                this.aG = true;
            }
        }
    }

    private void L() {
        TopProxyLayout topProxyLayout = this.f1564a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowSound(false);
        }
    }

    private void M() {
        this.y.a(m907("ቪ蜐錧굠ᄒ鑆ꋺ晷跎儕ꏈ渲\u2bcf뤲뾓\uab19跃").intern());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        this.y.a(m907("Ꮭ囀醟襻ℏ䍪ึ\ufff5დ鐎괱뇅ቪ蓄陒餋㷚埊螳ꆀ⚈閱殻").intern());
    }

    /* renamed from: ًٌٍٍٍَُِِّّّّْْْٟٟٜٖٜٜٕٜٞٔٝٗٙ٘ٓٓٛٚ٘ٗٝٓٓٛ  reason: not valid java name and contains not printable characters */
    private static String m907(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29378));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 56034));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61751));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍَُِِّّّْْْٜٖٖٟٕٜٖٖٟٖٟٖٜٚٔٞٙٓٞٙٔٞٔٛٝٗٔ  reason: not valid java name and contains not printable characters */
    private static int m908(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1844560170);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.utils.HomeWatcherReceiver.a
    public void A() {
        this.ax = true;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.HomeWatcherReceiver.a
    public void B() {
        this.ax = true;
    }

    public double C() {
        k kVar = this.p;
        if (kVar == null || kVar.t() == null) {
            return 0.0d;
        }
        return this.p.t().d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void D() {
        if (!isFinishing()) {
            if (this.V.get()) {
                M();
                return;
            }
            if (this.x == null) {
                w();
            }
            this.x.a();
        }
    }

    public abstract void E();

    protected abstract void F();

    protected abstract void a(View view, int i2, int i3, int i4, int i5);

    protected abstract boolean a(long j2, boolean z);

    public abstract void d(int i2);

    protected boolean d() {
        if (this.f1568e == null) {
            return false;
        }
        String G = G();
        if (TextUtils.isEmpty(G)) {
            return false;
        }
        this.f1568e.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.webview.c(this.f1566c, this.C, this.p.G(), null) { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.6
            /* renamed from: ًًًٌٌٌٍََّّٜٟٜٖٜٟٖٜٛٙٛٚٛٔ٘ٞٗٗٗٔٝٔٔ٘ٚٞٔٛ٘  reason: not valid java name and contains not printable characters */
            private static String m927(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 7105));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 61346));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 24155));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٍَُِِّّْٟٜٖٕٖٜٖٟٟٖٟٔٔٚٛٗٞ٘ٛٙٗٔٗ٘ٗٝٙ  reason: not valid java name and contains not printable characters */
            private static int m928(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1508541459);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                if (TTBaseVideoActivity.this.aD) {
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    tTBaseVideoActivity.a(tTBaseVideoActivity.aw, m927("ᮭ\uefcd帺ﾛᮨ\uefcc帼ﾠᮩ\uef97帄ﾌ᮴\uefc1常ﾚ᮲\uefd1").intern());
                }
                super.onPageFinished(webView, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                TTBaseVideoActivity.this.aD = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                TTBaseVideoActivity.this.aD = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i2, String str, String str2) {
                super.onReceivedError(webView, i2, str, str2);
                TTBaseVideoActivity.this.aD = false;
            }
        });
        this.f1568e.loadUrl(G);
        this.f1568e.getSettings().setDisplayZoomControls(false);
        this.f1568e.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.webview.b(this.C, this.q));
        this.f1568e.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.7
            /* renamed from: ًًٌٌٍَُُْٜٖٖٖٕٖٕٖٜٕٖٟٔٚٛٓٛٛٓٔٛٝٝٓ٘ٞٝ٘ٙٛٝ  reason: not valid java name and contains not printable characters */
            private static String m929(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 38329));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 25382));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 45662));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٍََُِِّّّْْٖٕٜٟٟٟٟٟٕٟٜٟ٘ٚ٘ٙٗٝٗٓ٘ٔٔٚٗ  reason: not valid java name and contains not printable characters */
            private static int m930(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1417160113);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                if (TTBaseVideoActivity.this.F.containsKey(str)) {
                    a aVar = TTBaseVideoActivity.this.F.get(str);
                    if (aVar != null) {
                        aVar.f();
                    }
                } else {
                    k kVar = TTBaseVideoActivity.this.p;
                    String str5 = null;
                    if (!(kVar == null || kVar.w() == null)) {
                        str5 = TTBaseVideoActivity.this.p.w().a();
                    }
                    a a2 = com.bytedance.sdk.openadsdk.downloadnew.a.a(TTBaseVideoActivity.this, str, str5);
                    TTBaseVideoActivity.this.F.put(str, a2);
                    a2.f();
                }
                TTBaseVideoActivity.this.E();
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() {
        TextView textView = this.f1574k;
        if (textView != null) {
            textView.setText(this.ad ? u() : t());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f() {
        String str;
        if (this.f1573j != null) {
            int i2 = 6870;
            if (this.p.H() != null) {
                i2 = this.p.H().f();
            }
            String a2 = z.a(this, m907("状\uda96\uf168ﾜ犭\uda8f\uf15aﾚ犬\uda96\uf168ﾑ犷\uda8f").intern());
            if (i2 > 10000) {
                str = (i2 / 10000) + m907("㳅").intern();
            } else {
                str = i2 + "";
            }
            this.f1573j.setText(String.format(a2, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g() {
        if (this.f1571h != null) {
            if (this.p.w() == null || TextUtils.isEmpty(this.p.w().a())) {
                this.f1571h.setImageResource(z.d(this, m907("状\uda96\uf168ﾞ犦\udabd\uf15bﾐ犥\uda8d\uf168ﾌ犯\uda83\uf15bﾓ").intern()));
            } else {
                com.bytedance.sdk.openadsdk.g.e.a(this.f1566c).a(this.p.w().a(), this.f1571h);
            }
        }
        if (this.f1572i == null) {
            return;
        }
        if (this.N != 15 || this.p.H() == null || TextUtils.isEmpty(this.p.H().c())) {
            this.f1572i.setText(this.p.D());
        } else {
            this.f1572i.setText(this.p.H().c());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h() {
        this.K = this.p.t() != null ? this.p.t().h() : null;
        if (!TextUtils.isEmpty(this.K) && this.N == 15) {
            if (this.K.contains(m907("狽").intern())) {
                this.K += m907("狤\uda8d\uf145ﾖ犧\uda8c\uf143ﾞ状\uda8b\uf158ﾑ狿\uda92\uf158ﾍ状\uda90\uf156ﾖ状").intern();
                return;
            }
            this.K += m907("狽\uda8d\uf145ﾖ犧\uda8c\uf143ﾞ状\uda8b\uf158ﾑ狿\uda92\uf158ﾍ状\uda90\uf156ﾖ状").intern();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i() {
        if (!this.p.l() || this.p.c() != 1) {
            k kVar = this.p;
            if (kVar == null) {
                return;
            }
            if (kVar.d() == 0) {
                TextView textView = this.aq;
                if (textView != null) {
                    textView.setVisibility(8);
                    return;
                }
                return;
            }
            TextView textView2 = this.aq;
            if (textView2 != null) {
                textView2.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView3 = this.aq;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
    }

    protected void j() {
        TextView textView = this.aq;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k() {
        String str;
        if (this.ag != null) {
            if (this.p.w() == null || TextUtils.isEmpty(this.p.w().a())) {
                this.ag.setImageResource(z.d(this, m907("状\uda96\uf168ﾞ犦\udabd\uf15bﾐ犥\uda8d\uf168ﾌ犯\uda83\uf15bﾓ").intern()));
            } else {
                com.bytedance.sdk.openadsdk.g.e.a(this.f1566c).a(this.p.w().a(), this.ag);
            }
        }
        if (this.ah != null) {
            if (this.p.H() == null || TextUtils.isEmpty(this.p.H().c())) {
                this.ah.setText(this.p.D());
            } else {
                this.ah.setText(this.p.H().c());
            }
        }
        if (this.aj != null) {
            int i2 = 6870;
            if (this.p.H() != null) {
                i2 = this.p.H().f();
            }
            String a2 = z.a(this, m907("状\uda96\uf168ﾜ犭\uda8f\uf15aﾚ犬\uda96\uf168ﾑ犷\uda8f\uf168ﾝ犣\uda81\uf15cﾊ犲").intern());
            if (i2 > 10000) {
                str = (i2 / 10000) + m907("㳅").intern();
            } else {
                str = i2 + "";
            }
            this.aj.setText(String.format(a2, str));
        }
        TextView textView = this.ak;
        if (textView != null) {
            textView.setText(t());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l() {
        if (this.f1565b != null) {
            Keyframe ofFloat = Keyframe.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            Keyframe ofFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
            Keyframe ofFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
            Keyframe ofFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
            Keyframe ofFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
            Keyframe ofFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.f1565b, PropertyValuesHolder.ofKeyframe(m907("犱\uda81\uf156ﾓ犧\udaba").intern(), ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6), PropertyValuesHolder.ofKeyframe(m907("犱\uda81\uf156ﾓ犧\udabb").intern(), ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6));
            ofPropertyValuesHolder.setDuration(1000L);
            ofPropertyValuesHolder.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m() {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(this.ab)) {
            hashMap.put(m907("犰\uda8b\uf143ﾠ犱\uda81\uf152ﾑ犧").intern(), this.ab);
        }
        this.B = new w(this.f1566c);
        this.B.a(this.f1567d).a(this.p).a(this.G).b(this.H).a(this.I).a(this.ap).a(this.az).c(af.g(this.p)).a(hashMap);
        this.C = new w(this);
        this.C.a(this.f1568e).a(this.p).a(this.G).b(this.H).a(this.I).c(af.g(this.p));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n() {
        k kVar;
        if ((Build.VERSION.SDK_INT < 17 || !isDestroyed()) && !isFinishing()) {
            com.bytedance.sdk.openadsdk.core.widget.a aVar = this.X;
            if (aVar != null && aVar.isShowing()) {
                this.X.dismiss();
            }
            RewardDislikeToast rewardDislikeToast = this.y;
            if (rewardDislikeToast != null) {
                rewardDislikeToast.a();
            }
            TopProxyLayout topProxyLayout = this.f1564a;
            if (topProxyLayout != null) {
                topProxyLayout.setShowSkip(false);
                this.f1564a.setShowCountDown(false);
                this.f1564a.setShowDislike(false);
            }
            if (!this.Q.getAndSet(true)) {
                if (this.al.get() || (kVar = this.p) == null || kVar.l()) {
                    this.f1567d.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                    this.f1569f.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                    this.f1570g.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                    this.f1567d.setVisibility(0);
                    k kVar2 = this.p;
                    if (kVar2 == null || !kVar2.l()) {
                        k kVar3 = this.p;
                        if (kVar3 != null && !kVar3.l()) {
                            int l = n.h().l(String.valueOf(this.P));
                            if (l == -1) {
                                this.f1569f.setVisibility(0);
                                this.f1570g.setVisibility(0);
                            } else if (l >= 0) {
                                this.E.sendEmptyMessageDelayed(600, l);
                            }
                        }
                    } else {
                        int n = n.h().n(String.valueOf(this.P));
                        if (n == -1) {
                            this.f1569f.setVisibility(0);
                            this.f1570g.setVisibility(0);
                        } else if (n >= 0) {
                            this.E.sendEmptyMessageDelayed(600, n);
                        }
                    }
                    this.E.sendEmptyMessageDelayed(500, 20L);
                    a(this.L, true);
                    b(true);
                    j();
                    w wVar = this.B;
                    if (wVar != null) {
                        wVar.b(true);
                        return;
                    }
                    return;
                }
                this.f1567d.setVisibility(8);
                ag.a(this.af, 0);
                this.f1569f.setVisibility(0);
                this.f1570g.setVisibility(0);
                L();
                J();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        return (cVar == null || cVar.t() == null || !this.z.t().g()) ? false : true;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // android.app.Activity
    protected void onCreate(@h0 Bundle bundle) {
        if (bundle != null) {
            this.aB = bundle.getBoolean(m907("犫\uda91\uf168ﾝ犣\uda90\uf168ﾜ犮\uda8b\uf154ﾔ犝\uda84\uf15eﾍ犱\uda96").intern());
        }
        super.onCreate(bundle);
        if (h.b().k()) {
            getWindow().addFlags(2621440);
        }
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(a.b.u.a.c.a.IME_FLAG_NO_PERSONALIZED_LEARNING);
        } catch (Throwable unused) {
        }
        try {
            n.a(this);
        } catch (Throwable unused2) {
        }
        if (bundle != null) {
            String intern = m907("犴\uda8b\uf153ﾚ犭\udabd\uf154ﾊ犰\uda90\uf152ﾑ状").intern();
            if (bundle.getLong(intern) > 0) {
                this.t = bundle.getLong(intern, 0L);
            }
        }
        this.f1566c = this;
        this.aC = new c(StubApp.getOrigApplicationContext(getApplicationContext()));
        this.aC.a(this);
        this.aI = this.aC.c();
        s.b(m907("犭\uda8c\uf161ﾐ犮\uda97\uf15aﾚ犁\uda8a\uf156ﾑ犥\uda87\uf153").intern(), m907("犭\uda8c\uf174ﾍ犧\uda83\uf143ﾚ狢\udadc\uf109\uffc1狼\udadc\uf109\uffdf犯\udab4\uf158ﾓ犷\uda8f\uf152\uffdf狿\udac2").intern() + this.aI);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        RewardDislikeToast rewardDislikeToast = this.y;
        if (rewardDislikeToast != null) {
            rewardDislikeToast.b();
        }
        ai aiVar = this.E;
        if (aiVar != null) {
            aiVar.removeCallbacksAndMessages(null);
        }
        ac.a(this.f1566c, this.f1567d);
        ac.a(this.f1567d);
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        if (cVar != null) {
            cVar.k();
            this.z = null;
        }
        this.f1567d = null;
        w wVar = this.B;
        if (wVar != null) {
            wVar.d();
        }
        a aVar = this.A;
        if (aVar != null) {
            aVar.d();
        }
        j jVar = this.q;
        if (jVar != null) {
            jVar.c();
        }
        c cVar2 = this.aC;
        if (cVar2 != null) {
            cVar2.b();
            this.aC.a(null);
        }
        b(StubApp.getOrigApplicationContext(getApplicationContext()));
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            try {
                a(m907("犰\uda87\uf154ﾆ犡\uda8e\uf152ﾭ犧\uda91").intern(), 0L, 0L, "", "");
            } catch (Throwable th) {
                s.c(m907("犖\udab6\uf175ﾞ犱\uda87\uf161ﾖ犦\uda87\uf158ﾾ犡\uda96\uf15eﾉ犫\uda96\uf14e").intern(), m907("犰\uda87\uf15aﾐ犴\uda87\uf117ﾙ犰\uda8d\uf15a\uffdf犋\udab6\uf163ﾾ犲\uda92\uf173ﾐ犵\uda8c\uf15bﾐ犣\uda86\uf17bﾖ犱\uda96\uf152ﾑ犧\uda90\uf117ﾋ犪\uda90\uf158ﾈ狢\udaa7\uf14fﾜ犧\uda92\uf143ﾖ犭\uda8c\uf117ￅ狢").intern(), th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPause() {
        /*
            r3 = this;
            super.onPause()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 >= r1) goto L_0x0080
            java.lang.String r0 = r3.Y
            java.lang.String r1 = "犁\udada\uf10fￎ狵\udaa6"
            java.lang.String r1 = m907(r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x0080
            java.lang.String r0 = r3.Y
            java.lang.String r1 = "犏\udad7"
            java.lang.String r1 = m907(r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x0080
            java.lang.String r0 = r3.Y
            java.lang.String r1 = "犐\udad5\uf143"
            java.lang.String r1 = m907(r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0040
            goto L_0x0080
        L_0x0040:
            boolean r0 = r3.o()     // Catch: all -> 0x0054
            if (r0 == 0) goto L_0x0083
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.U     // Catch: all -> 0x0054
            boolean r0 = r0.get()     // Catch: all -> 0x0054
            if (r0 != 0) goto L_0x0083
            com.bytedance.sdk.openadsdk.core.video.nativevideo.c r0 = r3.z     // Catch: all -> 0x0054
            r0.h()     // Catch: all -> 0x0054
            goto L_0x0083
        L_0x0054:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "犭\uda8c\uf167ﾞ犷\uda91\uf152\uffdf状\uda8a\uf145ﾐ犵\udac2\uf172ﾇ犡\uda87\uf147ﾋ犫\uda8d\uf159\uffdf狸"
            java.lang.String r2 = m907(r2)
            java.lang.String r2 = r2.intern()
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "犖\udab6\uf175ﾞ犱\uda87\uf161ﾖ犦\uda87\uf158ﾾ犡\uda96\uf15eﾉ犫\uda96\uf14e"
            java.lang.String r1 = m907(r1)
            java.lang.String r1 = r1.intern()
            com.bytedance.sdk.openadsdk.utils.s.e(r1, r0)
            goto L_0x0083
        L_0x0080:
            r3.K()
        L_0x0083:
            com.bytedance.sdk.openadsdk.core.w r0 = r3.B
            if (r0 == 0) goto L_0x0097
            r0.c()
            com.bytedance.sdk.openadsdk.core.w r0 = r3.B
            r1 = 0
            r0.b(r1)
            r3.b(r1)
            r0 = 1
            r3.a(r0, r1)
        L_0x0097:
            com.bytedance.sdk.openadsdk.downloadnew.core.a r0 = r3.A
            if (r0 == 0) goto L_0x009e
            r0.c()
        L_0x009e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.onPause():void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onResume() {
        k kVar;
        if (this.N == 15) {
            setRequestedOrientation(1);
        } else {
            setRequestedOrientation(0);
        }
        super.onResume();
        c cVar = this.aC;
        if (cVar != null) {
            cVar.a(this);
            this.aC.a();
        }
        if (!this.Q.get()) {
            if (Build.VERSION.SDK_INT < 26) {
                if (!m907("犁\udada\uf10fￎ狵\udaa6").intern().equals(this.Y)) {
                    if (!m907("犏\udad7").intern().equals(this.Y)) {
                        if (!m907("犐\udad5\uf143").intern().equals(this.Y)) {
                            if (p() && !this.U.get()) {
                                this.z.j();
                            }
                        }
                    }
                }
            }
            x();
        }
        w wVar = this.B;
        if (wVar != null) {
            wVar.b();
            SSWebView sSWebView = this.f1567d;
            if (sSWebView != null) {
                if (sSWebView.getVisibility() == 0) {
                    this.B.b(true);
                    b(true);
                    a(false, true);
                } else {
                    this.B.b(false);
                    b(false);
                    a(true, false);
                }
            }
        }
        a aVar = this.A;
        if (aVar != null) {
            aVar.a(this);
            this.A.b();
        }
        j jVar = this.q;
        if (jVar != null) {
            jVar.a();
        }
        if (this.av.get() && (kVar = this.p) != null && kVar.c() == 1 && this.p.l()) {
            c(m907("犰\uda87\uf143ﾊ犰\uda8c\uf168ﾙ犭\uda90\uf152ﾘ犰\uda8d\uf142ﾑ犦").intern());
            this.E.sendEmptyMessageDelayed(600, this.at * 1000);
            Message obtain = Message.obtain();
            obtain.what = 700;
            obtain.arg1 = this.as;
            this.E.sendMessage(obtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putString(m907("犯\uda83\uf143ﾚ犰\uda8b\uf156ﾓ犝\uda8f\uf152ﾋ犣").intern(), this.p != null ? this.p.X().toString() : null);
            bundle.putString(m907("犯\uda97\uf15bﾋ犫\udabd\uf147ﾍ犭\uda81\uf152ﾌ犱\udabd\uf15aﾚ状\uda83\uf168ﾒ犦\udad7").intern(), this.r);
            bundle.putLong(m907("犴\uda8b\uf153ﾚ犭\udabd\uf154ﾊ犰\uda90\uf152ﾑ状").intern(), this.z == null ? this.t : this.z.m());
            bundle.putString(m907("犴\uda8b\uf153ﾚ犭\udabd\uf154ﾞ犡\uda8a\uf152ﾠ犷\uda90\uf15b").intern(), this.u);
            bundle.putInt(m907("犭\uda90\uf15eﾚ犬\uda96\uf156ﾋ犫\uda8d\uf159").intern(), this.v);
            bundle.putBoolean(m907("犫\uda91\uf168ﾒ犷\uda96\uf152").intern(), this.L);
            bundle.putBoolean(m907("犫\uda91\uf168ﾝ犣\uda90\uf168ﾜ犮\uda8b\uf154ﾔ犝\uda84\uf15eﾍ犱\uda96").intern(), this.aB);
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        j jVar = this.q;
        if (jVar != null) {
            jVar.b();
        }
        k kVar = this.p;
        if (kVar != null && kVar.c() == 1 && this.p.l()) {
            this.E.removeMessages(700);
            this.E.removeMessages(600);
            c(m907("犥\uda8d\uf168ﾝ犣\uda81\uf15cﾘ犰\uda8d\uf142ﾑ犦").intern());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean p() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        return (cVar == null || cVar.t() == null || !this.z.t().i()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean q() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        return cVar != null && cVar.w();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    void r() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        k kVar;
        if (this.p != null) {
            this.aA = new e(this, this.p, this instanceof TTRewardVideoActivity ? m907("犰\uda87\uf140ﾞ犰\uda86\uf152ﾛ犝\uda94\uf15eﾛ犧\uda8d").intern() : m907("犤\uda97\uf15bﾓ犱\uda81\uf145ﾚ犧\uda8c\uf168ﾖ犬\uda96\uf152ﾍ犱\uda96\uf15eﾋ犫\uda83\uf15bﾠ犣\uda86").intern(), this.I) { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.10
                /* renamed from: ًٌٍٍٍَََُّّٟٕٕٕٚٔ٘ٙٝٗٝ٘ٗ٘ٝ٘ٔٔٝٔٛٗ٘ٗٙ٘ٛٞٔ  reason: not valid java name and contains not printable characters */
                private static String m911(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 13824));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 27170));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 38636));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًٌٌٌٌٍََُِِّْْٕٟٜٙ٘ٚٗٔٓٓٔٛٓٝٗٗٞٝٞٞٓٝٗ٘  reason: not valid java name and contains not printable characters */
                private static int m912(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1178644462);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.a.e
                public void a_(View view, int i2, int i3, int i4, int i5) {
                    TTBaseVideoActivity.this.a(view, i2, i3, i4, i5);
                    TTBaseVideoActivity.this.aB = view.getId() == z.e(TTBaseVideoActivity.this, m911("㙴橖隳ﾉ㙩橆隉ﾐ㙟橐隉ﾈ㙡橐隈ﾠ㙢橃隞").intern());
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    tTBaseVideoActivity.ay = view;
                    if (tTBaseVideoActivity.A == null) {
                        tTBaseVideoActivity.a(view);
                    } else if (view.getId() == z.e(TTBaseVideoActivity.this, m911("㙴橖隳ﾍ㙢橽隟ﾜ㙯橐隉").intern())) {
                        TTBaseVideoActivity.this.a(m911("㙣橎隅ﾜ㙫橽障ﾓ㙡橛隳ﾌ㙴橃隞ﾠ㙬橇隚ﾚ㙬").intern(), (JSONObject) null);
                    } else if (view.getId() == z.e(TTBaseVideoActivity.this, m911("㙴橖隳ﾜ㙯橏隁ﾚ㙮橖隳ﾉ㙥橐隘ﾖ㙣橃隀").intern())) {
                        TTBaseVideoActivity.this.a(m911("㙣橎隅ﾜ㙫橽障ﾓ㙡橛隳ﾌ㙴橃隞ﾠ㙮橗隁ﾌ").intern(), (JSONObject) null);
                    } else if (view.getId() == z.e(TTBaseVideoActivity.this, m911("㙴橖隳ﾍ㙥橕隍ﾍ㙤橽隍ﾛ㙟橃障ﾏ㙮橃隁ﾚ").intern())) {
                        TTBaseVideoActivity.this.a(m911("㙣橎隅ﾜ㙫橽障ﾓ㙡橛隳ﾌ㙯橗隞ﾜ㙥").intern(), (JSONObject) null);
                    } else if (view.getId() == z.e(TTBaseVideoActivity.this, m911("㙴橖隳ﾍ㙥橕隍ﾍ㙤橽隍ﾛ㙟橋随ﾐ㙮").intern())) {
                        TTBaseVideoActivity.this.a(m911("㙣橎隅ﾜ㙫橽障ﾓ㙡橛隳ﾓ㙯橅隃").intern(), (JSONObject) null);
                    }
                }
            };
            this.aA.a(this.f1565b);
            if (!TextUtils.isEmpty(this.ab)) {
                HashMap hashMap = new HashMap();
                hashMap.put(m907("犰\uda8b\uf143ﾠ犱\uda81\uf152ﾑ犧").intern(), this.ab);
                this.aA.a(hashMap);
            }
            a aVar = this.A;
            if (aVar != null) {
                this.aA.a(aVar);
                this.A.a(1, new a.AbstractC0070a() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.11
                    /* renamed from: ًٌٌٌٍٍٍَُّْٖٕٜٕٕٕٟٝٓٓٔٞ٘ٚٛٚٓ٘ٙٝٓٛٓٓٞٔٞٔٙ  reason: not valid java name and contains not printable characters */
                    private static int m913(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ 671807245;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ًًًًًٌٌٍَِِّْْٖٜٖٖٟٖٖٟٜٖٖٕٕٝٗٗ٘ٗٝٓٝٗ٘ٔ٘ٔ  reason: not valid java name and contains not printable characters */
                    private static String m914(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 755));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 30913));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 50952));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a.AbstractC0070a
                    public boolean a(int i2, k kVar2, String str, String str2, Object obj) {
                        if (i2 != 1 || kVar2 == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                            return true;
                        }
                        String intern = m914("ʁ碤읿ﾞʁ碥읭ﾛʬ碷읡ﾛʖ碮").intern();
                        boolean equals = str.equals(intern);
                        Object intern2 = m914("ʐ碭읡ﾜʘ碞읻ﾋʒ碳일").intern();
                        if (!equals || !str2.equals(intern2)) {
                            String intern3 = m914("ʕ碴읤ﾓʀ碢읺ﾚʖ碯읗ﾖʝ碵읭ﾍʀ碵읡ﾋʚ碠읤ﾠʒ碥").intern();
                            if (!str.equals(intern3) || !str2.equals(intern2)) {
                                boolean equals2 = str.equals(intern3);
                                String intern4 = m914("ʐ碭읡ﾜʘ碞인ﾓʒ碸읗ﾐʃ碤읦").intern();
                                String intern5 = m914("ʐ碭읡ﾜʘ碞읧ﾏʖ碯").intern();
                                if (equals2 || str.equals(intern)) {
                                    char c2 = 65535;
                                    int hashCode = str2.hashCode();
                                    if (hashCode != -1297985154) {
                                        if (hashCode != -777040223) {
                                            if (hashCode == 1682049151 && str2.equals(m914("ʐ碭읡ﾜʘ碞인ﾞʆ碲읭").intern())) {
                                                c2 = 0;
                                            }
                                        } else if (str2.equals(intern5)) {
                                            c2 = 2;
                                        }
                                    } else if (str2.equals(m914("ʐ碭읡ﾜʘ碞읫ﾐʝ碵읡ﾑʆ碤").intern())) {
                                        c2 = 1;
                                    }
                                    if (c2 == 0) {
                                        TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                                        com.bytedance.sdk.openadsdk.c.d.a(tTBaseVideoActivity, tTBaseVideoActivity.p, str, m914("ʐ碭읡ﾜʘ碞인ﾓʒ碸읗ﾏʒ碴읻ﾚ").intern(), (Map<String, Object>) null);
                                        return false;
                                    } else if (c2 == 1) {
                                        TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                                        com.bytedance.sdk.openadsdk.c.d.a(tTBaseVideoActivity2, tTBaseVideoActivity2.p, str, m914("ʐ碭읡ﾜʘ碞인ﾓʒ碸읗ﾜʜ碯일ﾖʝ碴읭").intern(), (Map<String, Object>) null);
                                        return false;
                                    } else if (c2 == 2) {
                                        TTBaseVideoActivity tTBaseVideoActivity3 = TTBaseVideoActivity.this;
                                        com.bytedance.sdk.openadsdk.c.d.p(tTBaseVideoActivity3.f1566c, tTBaseVideoActivity3.p, str, intern4, null);
                                        return false;
                                    }
                                } else if (str.equals(m914("ʁ碤읿ﾞʁ碥읭ﾛʬ碷읡ﾛʖ碮읗ﾓʒ碯읬ﾖʝ碦인ﾞʔ碤").intern()) && intern5.equals(str2) && TTBaseVideoActivity.this.p.l() && TTBaseVideoActivity.this.p.c() == 1) {
                                    TTBaseVideoActivity tTBaseVideoActivity4 = TTBaseVideoActivity.this;
                                    com.bytedance.sdk.openadsdk.c.d.p(tTBaseVideoActivity4.f1566c, tTBaseVideoActivity4.p, str, intern4, null);
                                    return false;
                                }
                                return true;
                            }
                            TTBaseVideoActivity tTBaseVideoActivity5 = TTBaseVideoActivity.this;
                            tTBaseVideoActivity5.a(tTBaseVideoActivity5.ay);
                            TTBaseVideoActivity.this.ay = null;
                            return false;
                        }
                        TTBaseVideoActivity tTBaseVideoActivity6 = TTBaseVideoActivity.this;
                        tTBaseVideoActivity6.a(tTBaseVideoActivity6.ay);
                        TTBaseVideoActivity.this.ay = null;
                        return false;
                    }
                });
            }
            k kVar2 = this.p;
            if (!(kVar2 == null || kVar2.f() == null)) {
                if (this.p.f().f2012e) {
                    this.f1574k.setOnClickListener(this.aA);
                    this.f1574k.setOnTouchListener(this.aA);
                } else {
                    this.f1574k.setOnClickListener(this.aF);
                }
                boolean z = this.ac;
                String intern = m907("犖\udab6\uf175ﾞ犱\uda87\uf161ﾖ犦\uda87\uf158ﾾ犡\uda96\uf15eﾉ犫\uda96\uf14eￜ犯\udab0\uf15bﾻ犭\uda95\uf159ﾓ犭\uda83\uf153ﾽ犣\uda90").intern();
                if (z) {
                    if (this.p.f().f2008a) {
                        ag.a((View) this.f1565b, (View.OnClickListener) this.aA, intern);
                        ag.a((View) this.f1565b, (View.OnTouchListener) this.aA, intern);
                        this.f1572i.setOnClickListener(this.aA);
                        this.f1572i.setOnTouchListener(this.aA);
                        this.f1573j.setOnClickListener(this.aA);
                        this.f1573j.setOnTouchListener(this.aA);
                        this.o.setOnClickListener(this.aA);
                        this.o.setOnTouchListener(this.aA);
                        this.f1571h.setOnClickListener(this.aA);
                        this.f1571h.setOnTouchListener(this.aA);
                    } else {
                        ag.a(this.f1565b, this.aF, intern);
                        this.f1572i.setOnClickListener(this.aF);
                        this.f1573j.setOnClickListener(this.aF);
                        this.o.setOnClickListener(this.aF);
                        this.f1571h.setOnClickListener(this.aF);
                    }
                } else if (this.p.f().f2010c) {
                    ag.a((View) this.f1565b, (View.OnClickListener) this.aA, intern);
                    ag.a((View) this.f1565b, (View.OnTouchListener) this.aA, intern);
                } else {
                    ag.a(this.f1565b, this.aF, intern);
                }
            }
            if (!(this.l == null || (kVar = this.p) == null || kVar.f() == null)) {
                if (this.p.f().f2013f) {
                    this.l.setOnClickListener(this.aA);
                } else {
                    this.l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.12
                        /* renamed from: ًًًٌٌٍٍٍٍُِِِّٖٜٖٖٖٖٖٜٜٖٗٗٚ٘ٞٗٗٝٛٙٚٞ٘ٝٞٓ  reason: not valid java name and contains not printable characters */
                        private static int m915(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ 588926635;
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        /* renamed from: ًًٍَُِّّّّْْٖٕٟٕٖٖٜٜٙٚٗٝٔٙٝٛٗٝٗٝٛٔٛٙٛٝٗٗ  reason: not valid java name and contains not printable characters */
                        private static String m916(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 51054));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 4970));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 50776));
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
                            TTBaseVideoActivity.this.a(view);
                        }
                    });
                }
            }
            if (this.ac) {
                if (!(this.p.f() == null || (frameLayout2 = this.m) == null)) {
                    frameLayout2.setVisibility(0);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.m.getLayoutParams();
                    layoutParams.height = this.ae;
                    this.m.setLayoutParams(layoutParams);
                    if (this.p.f().f2009b) {
                        this.m.setOnClickListener(this.aA);
                        this.m.setOnTouchListener(this.aA);
                    } else {
                        this.m.setOnClickListener(this.aF);
                    }
                }
                if (!(this.p.f() == null || (frameLayout = this.n) == null)) {
                    frameLayout.setVisibility(0);
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.n.getLayoutParams();
                    layoutParams2.height = this.ae;
                    this.n.setLayoutParams(layoutParams2);
                    if (this.p.f().f2011d) {
                        this.n.setOnClickListener(this.aA);
                        this.n.setOnTouchListener(this.aA);
                    } else {
                        this.n.setOnClickListener(this.aF);
                    }
                }
            }
            ag.a(this.af, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.13
                /* renamed from: ًٍََُُِِِّّّْٖٜٖٖٕٖٜٓٗ٘ٛٔٙٔٞٚٔٙ٘ٗٗٛٓٝٙٛٞ  reason: not valid java name and contains not printable characters */
                private static int m917(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1616464239);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًٍٍََُِِِْْْٖٟٖٖٖٜٖٖٕٟٚٔٞٔٓٗٛٗٞٔٗٛ٘ٙٔٗ  reason: not valid java name and contains not printable characters */
                private static String m918(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 14700));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 17667));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 37475));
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
                }
            }, m907("犖\udab6\uf175ﾞ犱\uda87\uf161ﾖ犦\uda87\uf158ﾾ犡\uda96\uf15eﾉ犫\uda96\uf14eￜ犯\udaae\uf17bﾺ犬\uda86\uf174ﾞ犰\uda86\uf175ﾞ犡\uda89\uf142ﾏ").intern());
            this.ak.setOnClickListener(this.aA);
            this.ak.setOnTouchListener(this.aA);
        }
    }

    protected JSONObject s() {
        int i2;
        long j2;
        try {
            if (this.z != null) {
                j2 = this.z.p();
                i2 = this.z.q();
            } else {
                j2 = 0;
                i2 = 0;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(m907("犦\uda97\uf145ﾞ状\uda8b\uf158ﾑ").intern(), j2);
                jSONObject.put(m907("犲\uda87\uf145ﾜ犧\uda8c\uf143").intern(), i2);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    protected String t() {
        k kVar = this.p;
        String intern = m907("ࠉ覑뼼炂").intern();
        if (kVar == null) {
            return intern;
        }
        if (TextUtils.isEmpty(kVar.F())) {
            return this.p.v() != 4 ? m907("ᔧ귩竑鼺").intern() : intern;
        }
        return this.p.F();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:2|(1:4)|5|57|6|(2:10|(7:12|59|14|17|(1:20)|21|(1:23)(4:24|(2:26|(1:(1:29)(1:(1:31))))(2:32|(1:(1:(1:48)(1:(1:50))))(1:(1:39)(1:(1:41))))|(1:54)|55)))|13|59|14|17|(1:20)|21|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
        r0 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.String u() {
        /*
            r7 = this;
            java.lang.String r0 = com.bytedance.sdk.openadsdk.utils.af.b(r7)
            if (r0 != 0) goto L_0x0008
            java.lang.String r0 = ""
        L_0x0008:
            r1 = 0
            r2 = 1
            java.util.Locale r3 = java.util.Locale.CHINESE     // Catch: all -> 0x003d
            java.lang.String r3 = r3.getLanguage()     // Catch: all -> 0x003d
            boolean r3 = r0.equals(r3)     // Catch: all -> 0x003d
            if (r3 != 0) goto L_0x0031
            java.util.Locale r3 = java.util.Locale.CHINA     // Catch: all -> 0x003d
            java.lang.String r3 = r3.getLanguage()     // Catch: all -> 0x003d
            boolean r3 = r0.equals(r3)     // Catch: all -> 0x003d
            if (r3 != 0) goto L_0x0031
            java.util.Locale r3 = java.util.Locale.TRADITIONAL_CHINESE     // Catch: all -> 0x003d
            java.lang.String r3 = r3.getLanguage()     // Catch: all -> 0x003d
            boolean r3 = r0.equals(r3)     // Catch: all -> 0x003d
            if (r3 == 0) goto L_0x002f
            goto L_0x0031
        L_0x002f:
            r3 = 0
            goto L_0x0032
        L_0x0031:
            r3 = 1
        L_0x0032:
            java.util.Locale r4 = java.util.Locale.ENGLISH     // Catch: all -> 0x003e
            java.lang.String r4 = r4.getLanguage()     // Catch: all -> 0x003e
            boolean r0 = r0.equals(r4)     // Catch: all -> 0x003e
            goto L_0x003f
        L_0x003d:
            r3 = 1
        L_0x003e:
            r0 = 0
        L_0x003f:
            java.lang.String r4 = "㳉喟"
            java.lang.String r4 = m907(r4)
            java.lang.String r4 = r4.intern()
            if (r3 == 0) goto L_0x004c
            goto L_0x0058
        L_0x004c:
            if (r0 == 0) goto L_0x0058
            java.lang.String r4 = "犋\uda8c\uf144ﾋ犣\uda8e\uf15b"
            java.lang.String r4 = m907(r4)
            java.lang.String r4 = r4.intern()
        L_0x0058:
            com.bytedance.sdk.openadsdk.core.e.k r5 = r7.p
            if (r5 != 0) goto L_0x005d
            return r4
        L_0x005d:
            java.lang.String r5 = r5.F()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 == 0) goto L_0x008a
            com.bytedance.sdk.openadsdk.core.e.k r1 = r7.p
            int r1 = r1.v()
            r2 = 4
            if (r1 == r2) goto L_0x00c9
            if (r3 == 0) goto L_0x007d
            java.lang.String r4 = "ᔧ귩"
            java.lang.String r4 = m907(r4)
            java.lang.String r4 = r4.intern()
            goto L_0x00c9
        L_0x007d:
            if (r0 == 0) goto L_0x00c9
            java.lang.String r4 = "犔\uda8b\uf152ﾈ"
            java.lang.String r4 = m907(r4)
            java.lang.String r4 = r4.intern()
            goto L_0x00c9
        L_0x008a:
            com.bytedance.sdk.openadsdk.core.e.k r4 = r7.p
            java.lang.String r4 = r4.F()
            if (r4 == 0) goto L_0x00ad
            boolean r5 = com.bytedance.sdk.openadsdk.utils.af.j(r4)
            if (r5 == 0) goto L_0x00ad
            int r5 = r4.length()
            r6 = 2
            if (r5 <= r6) goto L_0x00ad
            if (r3 == 0) goto L_0x00a6
            java.lang.String r4 = r7.e(r2)
            goto L_0x00c9
        L_0x00a6:
            if (r0 == 0) goto L_0x00c9
            java.lang.String r4 = r7.e(r1)
            goto L_0x00c9
        L_0x00ad:
            if (r4 == 0) goto L_0x00c9
            boolean r5 = com.bytedance.sdk.openadsdk.utils.af.j(r4)
            if (r5 != 0) goto L_0x00c9
            int r5 = r4.length()
            r6 = 7
            if (r5 <= r6) goto L_0x00c9
            if (r3 == 0) goto L_0x00c3
            java.lang.String r4 = r7.e(r2)
            goto L_0x00c9
        L_0x00c3:
            if (r0 == 0) goto L_0x00c9
            java.lang.String r4 = r7.e(r1)
        L_0x00c9:
            if (r0 == 0) goto L_0x00e6
            boolean r0 = com.bytedance.sdk.openadsdk.utils.af.j(r4)
            if (r0 != 0) goto L_0x00e6
            android.widget.TextView r0 = r7.f1574k
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            r1 = 1082130432(0x40800000, float:4.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.ag.c(r7, r1)
            r0.bottomMargin = r1
            android.widget.TextView r1 = r7.f1574k
            r1.setLayoutParams(r0)
        L_0x00e6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.u():java.lang.String");
    }

    void v() {
        if (this.ad) {
            int[] iArr = {Color.parseColor(m907("狡\udad2\uf107\uffc8狲\udaa4\uf171").intern())};
            com.bytedance.sdk.openadsdk.core.widget.c.a((LinearLayout) findViewById(z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf156ﾛ犝\uda86\uf158ﾈ犬\uda8e\uf158ﾞ犦\udabd\uf15bﾞ犻\uda8d\uf142ﾋ").intern())), new c.a().a(iArr[0]).b(Color.parseColor(m907("狡\udada\uf107ￏ狲\udad2\uf107ￏ狲").intern())).a(iArr).c(ag.c(this, 17.0f)).d(0).e(ag.c(this, 3.0f)));
        }
    }

    void w() {
        if (this.x == null) {
            this.x = new RewardDislikeDialog(this, this.p);
            this.x.setCallback(new RewardDislikeDialog.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.3
                /* renamed from: ًًٌٌٌٍٍَََّّّْْٟٟٖٕٜٖٟٕٜٖ٘ٞٓٔٗ٘ٛٞٓٙٚٚٝٝٓ  reason: not valid java name and contains not printable characters */
                private static int m921(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1188117647;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٌٍَُِّْْْٜٖٕٜٖٜ٘ٞ٘ٞٞٞٞٛٚٛٝٔ٘ٝٝٝٔٛٛٝٝٙ  reason: not valid java name and contains not printable characters */
                private static String m922(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 42886));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 45367));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 6427));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.view.RewardDislikeDialog.a
                public void a(View view) {
                    TTBaseVideoActivity.this.U.set(true);
                    if (TTBaseVideoActivity.this.o()) {
                        TTBaseVideoActivity.this.z.h();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.view.RewardDislikeDialog.a
                public void b(View view) {
                    TTBaseVideoActivity.this.U.set(false);
                    if (TTBaseVideoActivity.this.p()) {
                        TTBaseVideoActivity.this.z.j();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.view.RewardDislikeDialog.a
                public void c(View view) {
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.view.RewardDislikeDialog.a
                public void a(int i2, FilterWord filterWord) {
                    if (!TTBaseVideoActivity.this.V.get() && filterWord != null && !filterWord.hasSecondOptions()) {
                        TTBaseVideoActivity.this.V.set(true);
                        TTBaseVideoActivity.this.N();
                    }
                }
            });
            ((FrameLayout) findViewById(16908290)).addView(this.x);
        }
        if (this.y == null) {
            this.y = new RewardDislikeToast(this);
            ((FrameLayout) findViewById(16908290)).addView(this.y);
        }
    }

    protected void x() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar;
        if (this.R.getAndSet(false) || (cVar = this.z) == null) {
            return;
        }
        if (cVar.t() != null) {
            com.bytedance.sdk.openadsdk.core.video.b.d t = this.z.t();
            if (t.i() || t.j()) {
                ((com.bytedance.sdk.openadsdk.core.video.rewardvideo.a) this.z).x();
                a(this.t, true);
            }
        } else if (this.aG) {
            ((com.bytedance.sdk.openadsdk.core.video.rewardvideo.a) this.z).x();
            a(this.t, true);
            this.aG = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ExecutorService y() {
        if (this.aH == null) {
            this.aH = Executors.newSingleThreadExecutor();
        }
        return this.aH;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z() {
        k kVar;
        TopProxyLayout topProxyLayout = this.f1564a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowSkip(false);
            this.f1564a.setShowCountDown(false);
            this.f1564a.setShowDislike(false);
        }
        RewardDislikeToast rewardDislikeToast = this.y;
        if (rewardDislikeToast != null) {
            rewardDislikeToast.a();
        }
        if (!this.Q.getAndSet(true)) {
            this.T.set(true);
            if (this.al.get() || (kVar = this.p) == null || kVar.l()) {
                if (Build.VERSION.SDK_INT >= 11) {
                    this.f1567d.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                    this.f1569f.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                    this.f1570g.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                }
                this.f1567d.setVisibility(0);
                k kVar2 = this.p;
                if (kVar2 == null || !kVar2.l()) {
                    k kVar3 = this.p;
                    if (kVar3 != null && !kVar3.l()) {
                        int l = n.h().l(String.valueOf(this.P));
                        if (l == -1) {
                            this.f1569f.setVisibility(0);
                            this.f1570g.setVisibility(0);
                        } else if (l >= 0) {
                            this.E.sendEmptyMessageDelayed(600, l);
                        }
                    }
                } else {
                    int n = n.h().n(String.valueOf(this.P));
                    if (n == -1) {
                        this.f1569f.setVisibility(0);
                        this.f1570g.setVisibility(0);
                    } else if (n >= 0) {
                        this.E.sendEmptyMessageDelayed(600, n);
                    }
                }
                this.E.sendEmptyMessageDelayed(500, 100L);
                a(this.L, true);
                w wVar = this.B;
                if (wVar != null) {
                    wVar.b(true);
                    b(true);
                }
                j();
                return;
            }
            this.f1567d.setVisibility(8);
            ag.a(this.af, 0);
            this.f1569f.setVisibility(0);
            this.f1570g.setVisibility(0);
            L();
            J();
            if ((this instanceof TTFullScreenVideoActivity) && this.z != null && o() && this.T.get()) {
                this.z.i();
                this.z.l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        this.f1564a = (TopProxyLayout) findViewById(z.e(this, m907("状\uda96\uf168ﾋ犭\uda92\uf168ﾓ犣\uda9b\uf158ﾊ状\udabd\uf147ﾍ犭\uda9a\uf14e").intern()));
        TopProxyLayout topProxyLayout = this.f1564a;
        if (topProxyLayout != null) {
            topProxyLayout.a(this instanceof TTRewardVideoActivity, this.p);
        }
        this.f1568e = (SSWebView) findViewById(z.e(this, m907("状\uda96\uf168ﾝ犰\uda8d\uf140ﾌ犧\uda90\uf168ﾈ犧\uda80\uf141ﾖ犧\uda95\uf168ﾓ犭\uda83\uf153ﾖ犬\uda85").intern()));
        this.f1567d = (SSWebView) findViewById(z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf155ﾍ犭\uda95\uf144ﾚ犰\udabd\uf140ﾚ犠\uda94\uf15eﾚ犵").intern()));
        this.f1570g = (RelativeLayout) findViewById(z.e(this, m907("状\uda96\uf168ﾉ犫\uda86\uf152ﾐ犝\uda83\uf153ﾠ犡\uda8e\uf158ﾌ犧\udabd\uf15bﾞ犻\uda8d\uf142ﾋ").intern()));
        this.f1569f = (ImageView) findViewById(z.e(this, m907("状\uda96\uf168ﾉ犫\uda86\uf152ﾐ犝\uda83\uf153ﾠ犡\uda8e\uf158ﾌ犧").intern()));
        this.aq = (TextView) findViewById(z.e(this, m907("状\uda96\uf168ﾞ犦\udabd\uf15bﾐ犥\uda8d").intern()));
        this.l = (FrameLayout) findViewById(z.e(this, m907("状\uda96\uf168ﾉ犫\uda86\uf152ﾐ犝\uda90\uf152ﾈ犣\uda90\uf153ﾠ犡\uda8d\uf159ﾋ犣\uda8b\uf159ﾚ犰").intern()));
        this.m = (FrameLayout) findViewById(z.e(this, m907("状\uda96\uf168ﾜ犮\uda8b\uf154ﾔ犝\uda97\uf147ﾏ犧\uda90\uf168ﾑ犭\uda8c\uf168ﾜ犭\uda8c\uf143ﾚ犬\uda96\uf168ﾓ犣\uda9b\uf158ﾊ状").intern()));
        this.n = (FrameLayout) findViewById(z.e(this, m907("状\uda96\uf168ﾜ犮\uda8b\uf154ﾔ犝\uda8e\uf158ﾈ犧\uda90\uf168ﾑ犭\uda8c\uf168ﾜ犭\uda8c\uf143ﾚ犬\uda96\uf168ﾓ犣\uda9b\uf158ﾊ状").intern()));
        this.af = (LinearLayout) findViewById(z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf151ﾊ犮\uda8e\uf168ﾚ犬\uda86\uf154ﾞ犰\uda86\uf168ﾝ犣\uda81\uf15cﾊ犲").intern()));
        this.f1574k = (TextView) findViewById(z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf156ﾛ犝\uda86\uf158ﾈ犬\uda8e\uf158ﾞ犦").intern()));
        this.f1565b = (RelativeLayout) findViewById(z.e(this, m907("状\uda96\uf168ﾉ犫\uda86\uf152ﾐ犝\uda90\uf152ﾈ犣\uda90\uf153ﾠ犠\uda83\uf145").intern()));
        this.f1571h = (TTRoundRectImageView) findViewById(z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf156ﾛ犝\uda8b\uf154ﾐ犬").intern()));
        this.f1572i = (TextView) findViewById(z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf156ﾛ犝\uda83\uf147ﾏ犬\uda83\uf15aﾚ").intern()));
        this.f1573j = (TextView) findViewById(z.e(this, m907("状\uda96\uf168ﾜ犭\uda8f\uf15aﾚ犬\uda96\uf168ﾉ犧\uda90\uf143ﾖ犡\uda83\uf15b").intern()));
        this.o = (TTRatingBar) findViewById(z.e(this, m907("状\uda96\uf168ﾍ犠\udabd\uf144ﾜ犭\uda90\uf152").intern()));
        TTRatingBar tTRatingBar = this.o;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.o.setStarFillNum(4);
            this.o.setStarImageWidth(ag.c(this, 15.0f));
            this.o.setStarImageHeight(ag.c(this, 14.0f));
            this.o.setStarImagePadding(ag.c(this, 4.0f));
            this.o.a();
        }
        k kVar = this.p;
        if (kVar != null && kVar.l()) {
            this.f1567d.setBackgroundColor(-16777216);
            this.f1568e.setBackgroundColor(-16777216);
            if (this.p.c() == 1) {
                ag.a(this.l, 8);
                ag.a(this.m, 8);
                ag.a(this.n, 8);
                ag.a(this.f1565b, 8);
                ag.a(this.f1572i, 8);
                ag.a(this.f1571h, 8);
                ag.a(this.f1573j, 8);
                ag.a(this.o, 8);
                ag.a(this.f1569f, 8);
                ag.a(this.f1570g, 8);
                ag.a(this.f1567d, 4);
                ag.a(this.f1568e, 0);
                ag.a(this.f1574k, 8);
                ag.a(this.aq, 8);
                TopProxyLayout topProxyLayout2 = this.f1564a;
                if (topProxyLayout2 != null) {
                    topProxyLayout2.setShowSound(false);
                }
            }
        }
        SSWebView sSWebView = this.f1567d;
        if (sSWebView != null) {
            sSWebView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
                /* renamed from: ًًٌٌٍٍٍٍُّّّْٜٕٜٟٖٟٟٜٖٜٕٟٙٓٗ٘ٗٙٗٔٞٓٙٞٞٞ٘  reason: not valid java name and contains not printable characters */
                private static int m909(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 947579419;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: َُُّْٕٖٕٖٕٖٕٖٟٕٕ٘ٛٔٓٚٞٝ٘ٞٔٓٞٗٓٙٛٚٗٔ٘ٓٝ٘ٞ  reason: not valid java name and contains not printable characters */
                private static String m910(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 38575));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 54360));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 14917));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                @l0(api = 16)
                public void onGlobalLayout() {
                    if (Build.VERSION.SDK_INT >= 16) {
                        TTBaseVideoActivity.this.f1567d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    } else {
                        TTBaseVideoActivity.this.f1567d.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                    }
                    int measuredWidth = TTBaseVideoActivity.this.f1567d.getMeasuredWidth();
                    int measuredHeight = TTBaseVideoActivity.this.f1567d.getMeasuredHeight();
                    if (TTBaseVideoActivity.this.f1567d.getVisibility() == 0) {
                        TTBaseVideoActivity.this.a(measuredWidth, measuredHeight);
                    }
                }
            });
        }
        I();
        if (!this.s) {
            ag.a(this.f1565b, 4);
        }
        try {
            if (this.ac && this.p != null && this.p.K() == 5) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f1574k.getLayoutParams();
                layoutParams.height = (int) ag.a(this, 55.0f);
                layoutParams.topMargin = (int) ag.a(this, 20.0f);
                this.f1574k.setLayoutParams(layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f1565b.getLayoutParams();
                layoutParams2.bottomMargin = (int) ag.a(this, 12.0f);
                this.f1565b.setLayoutParams(layoutParams2);
            }
        } catch (Throwable unused) {
        }
        if (this.p != null && this.ac && this.l != null) {
            int b2 = ag.b((Context) this);
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.l.getLayoutParams();
            layoutParams3.width = b2;
            int i2 = (b2 * 9) / 16;
            layoutParams3.height = i2;
            this.l.setLayoutParams(layoutParams3);
            this.ae = (ag.c((Context) this) - i2) / 2;
            s.e(m907("犖\udab6\uf175ﾞ犱\uda87\uf161ﾖ犦\uda87\uf158ﾾ犡\uda96\uf15eﾉ犫\uda96\uf14e").intern(), m907("犌\uda8d\uf159ﾼ犭\uda8c\uf143ﾚ犬\uda96\uf176ﾍ犧\uda83\uf17fﾚ犫\uda85\uf15fﾋ狸").intern() + this.ae);
        }
    }

    private String e(boolean z) {
        k kVar = this.p;
        if (kVar == null) {
            return null;
        }
        return z ? kVar.v() != 4 ? m907("ᔧ귩").intern() : m907("㳉喟").intern() : kVar.v() != 4 ? m907("犔\uda8b\uf152ﾈ").intern() : m907("犋\uda8c\uf144ﾋ犣\uda8e\uf15b").intern();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.O = this.p.k();
        if (this.O == -200) {
            l h2 = n.h();
            this.O = h2.k(this.P + "");
        }
        if (this.O == -1 && this.s) {
            ag.a(this.f1565b, 0);
        }
    }

    void a() {
        if (this.N == 15) {
            TextView textView = this.f1572i;
            if (textView != null) {
                textView.setMaxWidth((int) ag.a(this, 153.0f));
            }
        } else {
            TextView textView2 = this.f1572i;
            if (textView2 != null) {
                textView2.setMaxWidth((int) ag.a(this, 404.0f));
            }
            d(false);
        }
        if (this instanceof TTFullScreenVideoActivity) {
            ag.a(this.f1565b, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(String str) {
        if (this.p.c() != 1 || !this.p.l()) {
            boolean a2 = a(this.t, false);
            this.R.set(true);
            if (!a2) {
                n();
                HashMap hashMap = new HashMap();
                hashMap.put(m907("犴\uda80\uf143ﾋ犝\uda91\uf15cﾖ犲\udabd\uf143ﾆ犲\uda87").intern(), 1);
                a(str, hashMap);
            }
        }
    }

    private void d(boolean z) {
        if (!z) {
            TTRoundRectImageView tTRoundRectImageView = this.ag;
            if (tTRoundRectImageView != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) tTRoundRectImageView.getLayoutParams();
                layoutParams.setMargins(0, (int) ag.a(this, 50.0f), 0, 0);
                this.ag.setLayoutParams(layoutParams);
            }
            TextView textView = this.ak;
            if (textView != null) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView.getLayoutParams();
                layoutParams2.setMargins(0, (int) ag.a(this, 35.0f), 0, 0);
                layoutParams2.width = (int) ag.a(this, 342.0f);
                this.ak.setLayoutParams(layoutParams2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        com.bytedance.sdk.openadsdk.c.d.b(this, this.p, str, str2, (JSONObject) null);
    }

    private void a(SSWebView sSWebView) {
        if (sSWebView != null) {
            com.bytedance.sdk.openadsdk.core.widget.webview.a.a(this.f1566c).a(false).b(false).a(sSWebView);
            sSWebView.getSettings().setUserAgentString(p.a(sSWebView, this.J));
            if (Build.VERSION.SDK_INT >= 21) {
                sSWebView.getSettings().setMixedContentMode(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public IListenerManager b(int i2) {
        if (this.aa == null) {
            this.aa = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a()).a(i2));
        }
        return this.aa;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(String str) {
        SSWebView sSWebView = this.f1567d;
        if (sSWebView != null) {
            this.q = new j(this, this.p, sSWebView).a(true);
            this.q.a(str);
            this.f1567d.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.webview.c(this.f1566c, this.B, this.G, this.q) { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.8
                /* renamed from: ًًٌٍَََََُِِّّْٜٕٖٕٖٖٜٕٟٜٕٟٕٜٙٚٓٞٙٞ٘ٞٚٝ٘  reason: not valid java name and contains not printable characters */
                private static String m931(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 36272));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 12801));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 42857));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌٍُُِّّّّّّّٟٜٟٜٟٖٟٓٔٓٚٛٞٗٝٙٛٝٔٙٚٗٙٞ٘٘ٝ٘  reason: not valid java name and contains not printable characters */
                private static int m932(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 2024679564;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str2) {
                    super.onPageFinished(webView, str2);
                    try {
                        if (TTBaseVideoActivity.this.al.get() && TTBaseVideoActivity.this.p.c() == 1 && TTBaseVideoActivity.this.p.l()) {
                            TTBaseVideoActivity.this.H();
                            TTBaseVideoActivity.this.b(true);
                            if (this.f2877b != null) {
                                this.f2877b.b(true);
                            }
                            TTBaseVideoActivity.this.a(TTBaseVideoActivity.this.aw, m931("跀㉸Ꜷﾓ跟㉠꜍ﾖ跞㉦Ꜷﾌ跅㉢꜊ﾚ跃㉲").intern());
                        }
                    } catch (Throwable unused) {
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                    super.onPageStarted(webView, str2, bitmap);
                    k kVar = TTBaseVideoActivity.this.p;
                    if (kVar != null && kVar.l() && TTBaseVideoActivity.this.p.c() == 1) {
                        boolean z = TTBaseVideoActivity.this instanceof TTRewardVideoActivity;
                        int m = n.h().m(String.valueOf(TTBaseVideoActivity.this.P));
                        int a2 = n.h().a(String.valueOf(TTBaseVideoActivity.this.P), z);
                        TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                        long j2 = a2;
                        tTBaseVideoActivity.at = j2;
                        tTBaseVideoActivity.au = j2;
                        tTBaseVideoActivity.E.sendEmptyMessageDelayed(600, a2 * 1000);
                        Message obtain = Message.obtain();
                        obtain.what = 700;
                        obtain.arg1 = m;
                        TTBaseVideoActivity.this.E.sendMessage(obtain);
                        TTBaseVideoActivity.this.ar = System.currentTimeMillis();
                        HashMap hashMap = null;
                        if (!TextUtils.isEmpty(TTBaseVideoActivity.this.ab)) {
                            hashMap = new HashMap();
                            hashMap.put(m931("跂㉨ꜝﾠ跃㉢꜌ﾑ跕").intern(), TTBaseVideoActivity.this.ab);
                        }
                        if (z) {
                            com.bytedance.sdk.openadsdk.c.d.a(this.f2878c, TTBaseVideoActivity.this.p, m931("跂㉤ꜞﾞ跂㉥꜌ﾛ路㉷꜀ﾛ跕㉮").intern(), hashMap);
                        } else {
                            com.bytedance.sdk.openadsdk.c.d.a(this.f2878c, TTBaseVideoActivity.this.p, m931("跖㉴꜅ﾓ跃㉢ꜛﾚ跕㉯Ꜷﾖ跞㉵꜌ﾍ跃㉵꜀ﾋ跙㉠꜅ﾠ跑㉥").intern(), hashMap);
                        }
                        TTBaseVideoActivity.this.F();
                        TTBaseVideoActivity.this.av.set(true);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i2, String str2, String str3) {
                    TTBaseVideoActivity.this.al.set(false);
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    tTBaseVideoActivity.am = i2;
                    tTBaseVideoActivity.an = str2;
                    super.onReceivedError(webView, i2, str2, str3);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
                @TargetApi(21)
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    if (!(webResourceRequest == null || webResourceRequest.getUrl() == null || !TTBaseVideoActivity.this.K.equals(webResourceRequest.getUrl().toString()))) {
                        TTBaseVideoActivity.this.al.set(false);
                        if (webResourceResponse != null) {
                            TTBaseVideoActivity.this.am = webResourceResponse.getStatusCode();
                            TTBaseVideoActivity.this.an = m931("跟㉯ꜻﾚ跓㉤꜀ﾉ跕㉥꜡ﾋ跄㉱Ꜭﾍ跂㉮ꜛ").intern();
                        }
                    }
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                    if (!TTBaseVideoActivity.this.p.l()) {
                        return super.shouldInterceptRequest(webView, str2);
                    }
                    String h2 = TTBaseVideoActivity.this.p.t().h();
                    return com.bytedance.sdk.openadsdk.core.h.a.a().a(TTBaseVideoActivity.this.p.t().i(), h2, str2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
                @TargetApi(23)
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    TTBaseVideoActivity.this.al.set(false);
                    if (!(webResourceError == null || webResourceError.getDescription() == null)) {
                        TTBaseVideoActivity.this.am = webResourceError.getErrorCode();
                        TTBaseVideoActivity.this.an = webResourceError.getDescription().toString();
                    }
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
                @TargetApi(21)
                public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                    try {
                        return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                    } catch (Throwable th) {
                        s.c(m931("跤㉕ꜫﾞ跃㉤ꜿﾖ跔㉤꜆ﾾ跓㉵꜀ﾉ跙㉵꜐").intern(), m931("跃㉩꜆ﾊ跜㉥꜠ﾑ跄㉤ꜛﾜ跕㉱ꜝﾭ跕㉰ꜜﾚ跃㉵ꝉﾚ跂㉳꜆ﾍ趁").intern(), th);
                        return super.shouldInterceptRequest(webView, webResourceRequest);
                    }
                }
            });
            a(this.f1567d);
            if (this.p.c() == 1 && this.p.l()) {
                a(this.f1568e);
                d();
            }
            if (Build.VERSION.SDK_INT >= 19) {
                WebView.setWebContentsDebuggingEnabled(this.ap);
                if (this.ap) {
                    this.f1567d.getSettings().setDomStorageEnabled(true);
                }
            }
            this.f1567d.loadUrl(this.K);
            if (m907("犰\uda87\uf140ﾞ犰\uda86\uf168ﾚ犬\uda86\uf154ﾞ犰\uda86").intern().equals(str)) {
                this.f1567d.setLayerType(1, null);
                this.f1567d.setBackgroundColor(-1);
            }
            this.f1567d.getSettings().setDisplayZoomControls(false);
            this.f1567d.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.webview.b(this.B, this.q));
            this.f1567d.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.9
                /* renamed from: ًًٌٌََُُِِِّٜٖٟٟٖٜٜٕٜٔٚٔٓٓٚٛٓٔ٘ٞٛٓٛ٘ٝٔٝٙ  reason: not valid java name and contains not printable characters */
                private static int m933(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 332201048;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٌٌٌٌٍٍٍَََُّّْٕٜٖٜٟٕٕٖٝٓٓ٘ٞٞٚ٘٘ٓٛ٘ٗٔٙٛٓ  reason: not valid java name and contains not printable characters */
                private static String m934(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 982));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 12646));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 8551));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str2, String str3, String str4, String str5, long j2) {
                    if (TTBaseVideoActivity.this.F.containsKey(str2)) {
                        a aVar = TTBaseVideoActivity.this.F.get(str2);
                        if (aVar != null) {
                            aVar.f();
                        }
                    } else {
                        k kVar = TTBaseVideoActivity.this.p;
                        String str6 = null;
                        if (!(kVar == null || kVar.w() == null)) {
                            str6 = TTBaseVideoActivity.this.p.w().a();
                        }
                        a a2 = com.bytedance.sdk.openadsdk.downloadnew.a.a(TTBaseVideoActivity.this, str2, str6);
                        TTBaseVideoActivity.this.F.put(str2, a2);
                        a2.f();
                    }
                    TTBaseVideoActivity.this.E();
                }
            });
        }
    }

    protected void b(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m907("犴\uda8b\uf152ﾈ犑\uda96\uf156ﾋ犷\uda91").intern(), z ? 1 : 0);
            this.B.a(m907("犴\uda8b\uf152ﾈ犣\uda80\uf15bﾚ犁\uda8a\uf156ﾑ犥\uda87").intern(), jSONObject);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    protected void b(Context context) {
        try {
            this.D.a(null);
            context.unregisterReceiver(this.D);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float b(Activity activity) {
        return ag.b(activity, ag.g(activity));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(boolean z) {
        TopProxyLayout topProxyLayout = this.f1564a;
        if (topProxyLayout != null) {
            topProxyLayout.setSoundMute(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, JSONObject jSONObject) {
        if (this instanceof TTFullScreenVideoActivity) {
            com.bytedance.sdk.openadsdk.c.d.a(this.f1566c, this.p, m907("犤\uda97\uf15bﾓ犱\uda81\uf145ﾚ犧\uda8c\uf168ﾖ犬\uda96\uf152ﾍ犱\uda96\uf15eﾋ犫\uda83\uf15bﾠ犣\uda86").intern(), str, (JSONObject) null);
        }
        if (this instanceof TTRewardVideoActivity) {
            com.bytedance.sdk.openadsdk.c.d.a(this.f1566c, this.p, m907("犰\uda87\uf140ﾞ犰\uda86\uf152ﾛ犝\uda94\uf15eﾛ犧\uda8d").intern(), str, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        if (view != null) {
            if (view.getId() == z.e(this, m907("状\uda96\uf168ﾍ犠\udabd\uf144ﾜ犭\uda90\uf152").intern())) {
                a(m907("犡\uda8e\uf15eﾜ犩\udabd\uf147ﾓ犣\uda9b\uf168ﾌ状\uda83\uf145ﾠ犮\uda87\uf141ﾚ犮").intern(), (JSONObject) null);
            } else if (view.getId() == z.e(this, m907("状\uda96\uf168ﾜ犭\uda8f\uf15aﾚ犬\uda96\uf168ﾉ犧\uda90\uf143ﾖ犡\uda83\uf15b").intern())) {
                a(m907("犡\uda8e\uf15eﾜ犩\udabd\uf147ﾓ犣\uda9b\uf168ﾌ状\uda83\uf145ﾠ犬\uda97\uf15aﾌ").intern(), (JSONObject) null);
            } else if (view.getId() == z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf156ﾛ犝\uda83\uf147ﾏ犬\uda83\uf15aﾚ").intern())) {
                a(m907("犡\uda8e\uf15eﾜ犩\udabd\uf147ﾓ犣\uda9b\uf168ﾌ犭\uda97\uf145ﾜ犧").intern(), (JSONObject) null);
            } else if (view.getId() == z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf156ﾛ犝\uda8b\uf154ﾐ犬").intern())) {
                a(m907("犡\uda8e\uf15eﾜ犩\udabd\uf147ﾓ犣\uda9b\uf168ﾓ犭\uda85\uf158").intern(), (JSONObject) null);
            } else if (view.getId() == z.e(this, m907("状\uda96\uf168ﾉ犫\uda86\uf152ﾐ犝\uda90\uf152ﾈ犣\uda90\uf153ﾠ犠\uda83\uf145").intern()) || view.getId() == z.e(this, m907("状\uda96\uf168ﾜ犮\uda8b\uf154ﾔ犝\uda8e\uf158ﾈ犧\uda90\uf168ﾑ犭\uda8c\uf168ﾜ犭\uda8c\uf143ﾚ犬\uda96\uf168ﾓ犣\uda9b\uf158ﾊ状").intern()) || view.getId() == z.e(this, m907("状\uda96\uf168ﾜ犮\uda8b\uf154ﾔ犝\uda97\uf147ﾏ犧\uda90\uf168ﾑ犭\uda8c\uf168ﾜ犭\uda8c\uf143ﾚ犬\uda96\uf168ﾓ犣\uda9b\uf158ﾊ状").intern())) {
                a(m907("犡\uda8e\uf15eﾜ犩\udabd\uf144ﾋ犣\uda90\uf143ﾠ犲\uda8e\uf156ﾆ犝\uda80\uf156ﾍ").intern(), s());
            } else {
                int id = view.getId();
                int e2 = z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf156ﾛ犝\uda86\uf158ﾈ犬\uda8e\uf158ﾞ犦").intern());
                String intern = m907("犡\uda8e\uf15eﾜ犩\udabd\uf144ﾋ犣\uda90\uf143ﾠ犲\uda8e\uf156ﾆ").intern();
                if (id == e2) {
                    a(intern, s());
                } else if (view.getId() == z.e(this, m907("状\uda96\uf168ﾉ犫\uda86\uf152ﾐ犝\uda90\uf152ﾈ犣\uda90\uf153ﾠ犡\uda8d\uf159ﾋ犣\uda8b\uf159ﾚ犰").intern())) {
                    a(m907("犡\uda8e\uf15eﾜ犩\udabd\uf141ﾖ犦\uda87\uf158").intern(), s());
                } else if (view.getId() == z.e(this, m907("状\uda96\uf168ﾍ犧\uda95\uf156ﾍ犦\udabd\uf156ﾛ犝\uda86\uf158ﾈ犬\uda8e\uf158ﾞ犦\udabd\uf155ﾞ犡\uda89\uf142ﾏ").intern())) {
                    a(intern, s());
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        int i2 = message.what;
        if (i2 == 500) {
            L();
            TopProxyLayout topProxyLayout = this.f1564a;
            if (topProxyLayout != null) {
                topProxyLayout.setShowCountDown(false);
            }
            SSWebView sSWebView = this.f1567d;
            if (sSWebView != null) {
                sSWebView.setAlpha(1.0f);
                this.f1569f.setAlpha(1.0f);
                this.f1570g.setAlpha(1.0f);
            }
            if ((this instanceof TTFullScreenVideoActivity) && this.z != null && o() && this.T.get()) {
                this.z.i();
                this.z.l();
            }
        } else if (i2 == 600) {
            this.f1569f.setVisibility(0);
            this.f1570g.setVisibility(0);
        } else if (i2 == 700 && this.p.c() == 1) {
            int i3 = message.arg1;
            if (i3 > 0) {
                TopProxyLayout topProxyLayout2 = this.f1564a;
                if (topProxyLayout2 != null) {
                    topProxyLayout2.setShowCountDown(true);
                    this.f1564a.a(String.valueOf(i3), (CharSequence) null);
                }
                Message obtain = Message.obtain();
                obtain.what = 700;
                int i4 = i3 - 1;
                obtain.arg1 = i4;
                this.at--;
                this.E.sendMessageDelayed(obtain, 1000L);
                this.as = i4;
            } else {
                TopProxyLayout topProxyLayout3 = this.f1564a;
                if (topProxyLayout3 != null) {
                    topProxyLayout3.setShowCountDown(false);
                }
                if (this instanceof TTRewardVideoActivity) {
                    d(10001);
                } else {
                    d(10002);
                }
            }
            if (this instanceof TTRewardVideoActivity) {
                int i5 = n.h().p(String.valueOf(this.P)).f2221g;
                s.c(m907("犲\uda8e\uf156ﾆ犣\uda80\uf15bﾚ").intern(), m907("犯\udab1\uf15fﾐ犵\udaa1\uf15bﾐ犱\uda87\uf165ﾚ犯\uda83\uf15eﾑ犫\uda8c\uf150ﾫ犫\uda8f\uf152\uffdf狭\udac2\uf11fﾙ犮\uda8d\uf156ﾋ狫\udac2\uf15aﾬ犪\uda8d\uf140ﾼ犮\uda8d\uf144ﾚ犖\uda8d\uf143ﾞ犮\udab6\uf15eﾒ犧\udad8").intern() + (((float) this.at) / ((float) this.au)) + m907("狮\uda95\uf156ﾋ犡\uda8a\uf15eﾑ犥\udadf").intern() + i5);
                long j2 = this.au;
                if (j2 > 0 && (1.0f - (((float) this.at) / ((float) j2))) * 100.0f >= i5) {
                    d(10000);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m907("犧\uda8c\uf153ﾜ犣\uda90\uf153ﾠ犯\uda97\uf143ﾚ").intern(), z);
            this.B.a(m907("犴\uda8d\uf15bﾊ犯\uda87\uf174ﾗ犣\uda8c\uf150ﾚ").intern(), jSONObject);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.e.b
    public void c(int i2) {
        String intern = m907("犭\uda8c\uf161ﾐ犮\uda97\uf15aﾚ犁\uda8a\uf156ﾑ犥\uda87\uf153").intern();
        if (i2 > 0) {
            if (this.aI > 0) {
                this.aI = i2;
                return;
            }
            s.b(intern, m907("犭\uda8c\uf161ﾐ犮\uda97\uf15aﾚ犁\uda8a\uf156ﾑ犥\uda87\uf153\uffdf狼\udadc\uf109\uffc1狢褺뼍梡\ue59b䴑莁\u9ffe\ue2d8괇\uf117ﾗ狷").intern());
            c(false);
            this.aI = i2;
        } else if (this.aI > 0) {
            s.b(intern, m907("犭\uda8c\uf161ﾐ犮\uda97\uf15aﾚ犁\uda8a\uf156ﾑ犥\uda87\uf153\uffdf狼\udadc\uf109\uffc1狢褺뼍梦\ue531ꡔ鄶濥ԧ\udac2\uf15fￊ").intern());
            c(true);
            this.aI = i2;
        } else {
            this.aI = i2;
        }
    }

    void c(String str) {
        if (this.ax) {
            String intern = this instanceof TTRewardVideoActivity ? m907("犰\uda87\uf140ﾞ犰\uda86\uf152ﾛ犝\uda94\uf15eﾛ犧\uda8d").intern() : m907("犤\uda97\uf15bﾓ犱\uda81\uf145ﾚ犧\uda8c\uf168ﾖ犬\uda96\uf152ﾍ犱\uda96\uf15eﾋ犫\uda83\uf15bﾠ犣\uda86").intern();
            HashMap hashMap = new HashMap();
            hashMap.put(m907("犦\uda97\uf145ﾞ状\uda8b\uf158ﾑ").intern(), Long.valueOf(System.currentTimeMillis() - this.ar));
            com.bytedance.sdk.openadsdk.c.d.o(this, this.p, intern, str, hashMap);
            if (m907("犰\uda87\uf143ﾊ犰\uda8c\uf168ﾙ犭\uda90\uf152ﾘ犰\uda8d\uf142ﾑ犦").intern().equals(str)) {
                this.ax = false;
            }
        }
    }

    private void a(final String str, final long j2, final long j3, final String str2, final String str3) {
        y().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.4
            /* renamed from: ًًًٌٌٌٍٍٍٍُُِِِّّٖٜٖٟٖٖٖٜٟٙٚٚ٘ٙٗٓٛٝٞٗٙٛٙ  reason: not valid java name and contains not printable characters */
            private static int m923(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2051730036;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٍٍٍٍٍََََُُُِّّّْْْٜٕ٘٘ٔٔٚٞٗٞٝٚٝٛٗٙٝٓ  reason: not valid java name and contains not printable characters */
            private static String m924(String str4) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str4.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 15571));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 18464));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 8570));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTBaseVideoActivity.this.a(3).executeAppDownloadCallback(TTBaseVideoActivity.this.r, str, j2, j3, str2, str3);
                } catch (Throwable th) {
                    s.c(m924("㲇䡴ℸﾞ㲠䡅ℬﾖ㲷䡅ℕﾾ㲰䡔ℓﾉ㲺䡔℃").intern(), m924("㲶䡘℟ﾜ㲦䡔℟ﾾ㲣䡐ℾﾐ㲤䡎№ﾐ㲲䡄ℹﾞ㲿䡌℘ﾞ㲰䡋⅚ﾚ㲫䡅ℙﾊ㲧䡅⅚ﾋ㲻䡒ℕﾈ㳳䡥ℂﾜ㲶䡐ℎﾖ㲼䡎⅚ￅ㳳").intern(), th);
                }
            }
        });
    }

    protected IListenerManager a(int i2) {
        return IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a()).a(i2));
    }

    protected void a(boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m907("犧\uda8c\uf153ﾜ犣\uda90\uf153ﾠ犯\uda97\uf143ﾚ").intern(), z);
            jSONObject.put(m907("犧\uda8c\uf153ﾜ犣\uda90\uf153ﾠ犱\uda8a\uf158ﾈ").intern(), z2);
            this.B.a(m907("犧\uda8c\uf153ﾜ犣\uda90\uf153ﾠ犡\uda8d\uf159ﾋ犰\uda8d\uf15bﾠ犧\uda94\uf152ﾑ状").intern(), jSONObject);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    protected void a(int i2, int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m907("犵\uda8b\uf153ﾋ犪").intern(), i2);
            jSONObject.put(m907("犪\uda87\uf15eﾘ犪\uda96").intern(), i3);
            this.B.a(m907("犰\uda87\uf144ﾖ犸\uda87").intern(), jSONObject);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(String str, String str2, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        if (cVar != null) {
            Map<String, Object> a2 = af.a(this.p, cVar.n(), this.z.t());
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    a2.put(entry.getKey(), entry.getValue());
                }
            }
            com.bytedance.sdk.openadsdk.c.d.a(this.f1566c, this.p, str, str2, this.z.o(), this.z.q(), a2);
            s.b(m907("犖\udab6\uf175ﾞ犱\uda87\uf161ﾖ犦\uda87\uf158ﾾ犡\uda96\uf15eﾉ犫\uda96\uf14e").intern(), m907("犧\uda94\uf152ﾑ状\udac2\uf143ﾞ犥\udad8").intern() + str + m907("狮\udac2\uf163ﾐ状\uda83\uf15bﾯ犮\uda83\uf14eﾻ犷\uda90\uf156ﾋ犫\uda8d\uf159ￂ").intern() + this.z.o() + m907("狮\uda8f\uf175ﾞ犱\uda87\uf141ﾖ犦\uda87\uf158ﾼ犭\uda8c\uf143ﾍ犭\uda8e\uf15bﾚ犰\udacc\uf150ﾚ状\udab2\uf154ﾋ狪\udacb\uf10a").intern() + this.z.q());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(String str, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        if (cVar != null) {
            Map<String, Object> a2 = af.a(this.p, cVar.n(), this.z.t());
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    a2.put(entry.getKey(), entry.getValue());
                }
            }
            a2.put(m907("犲\uda8e\uf156ﾆ犝\uda96\uf14eﾏ犧").intern(), Integer.valueOf(af.a(this.z, this.w)));
            com.bytedance.sdk.openadsdk.c.d.a(this.f1566c, this.p, str, m907("犧\uda8c\uf153ﾜ犣\uda90\uf153ﾠ犱\uda89\uf15eﾏ").intern(), this.z.o(), this.z.q(), a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Context context) {
        try {
            this.D = new HomeWatcherReceiver();
            this.D.a(this);
            context.registerReceiver(this.D, new IntentFilter(m907("犣\uda8c\uf153ﾍ犭\uda8b\uf153\uffd1犫\uda8c\uf143ﾚ犬\uda96\uf119ﾞ犡\uda96\uf15eﾐ犬\udacc\uf174ﾳ犍\udab1\uf172ﾠ犑\udabb\uf164ﾫ犇\udaaf\uf168ﾻ犋\udaa3\uf17bﾰ犅\udab1").intern()));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float a(Activity activity) {
        return ag.b(activity, ag.f(activity));
    }
}
