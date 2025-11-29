package com.bytedance.sdk.openadsdk.component.splash;

import a.b.a.g0;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.TTSplashAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.a.b;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.widget.TTCountdownView;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.m;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: TTSplashAdImpl.java */
/* loaded from: classes.dex */
public class e implements TTSplashAd {

    /* renamed from: a  reason: collision with root package name */
    public AtomicBoolean f1885a;

    /* renamed from: b  reason: collision with root package name */
    private int f1886b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f1887c;

    /* renamed from: d  reason: collision with root package name */
    private final k f1888d;

    /* renamed from: e  reason: collision with root package name */
    private TsView f1889e;

    /* renamed from: f  reason: collision with root package name */
    private TTSplashAd.AdInteractionListener f1890f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1891g;

    /* renamed from: h  reason: collision with root package name */
    private long f1892h;

    /* renamed from: i  reason: collision with root package name */
    private a f1893i;

    /* renamed from: j  reason: collision with root package name */
    private d f1894j;

    /* renamed from: k  reason: collision with root package name */
    private String f1895k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private int p;
    private NativeExpressView q;
    private String r;
    private AdSlot s;
    private TTNativeExpressAd.ExpressAdInteractionListener t;
    private AtomicBoolean u;
    private AtomicBoolean v;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(@g0 Context context, @g0 k kVar, AdSlot adSlot, String str) {
        this.f1886b = 3;
        this.f1892h = 0L;
        this.f1895k = null;
        this.l = false;
        this.m = false;
        this.o = true;
        this.p = -1;
        this.u = new AtomicBoolean(false);
        this.v = new AtomicBoolean(false);
        this.f1885a = new AtomicBoolean(false);
        this.f1887c = context;
        this.f1888d = kVar;
        this.m = kVar.Q();
        this.s = adSlot;
        this.r = str;
        b();
    }

    /* renamed from: ًٌٍُِّْْْٖٖٟٜٟٜٜٟٕٖٗٛ٘ٝٔٝٔ٘ٓ٘ٔٝٛٓ٘ٝ٘٘ٔٓٝ  reason: not valid java name and contains not printable characters */
    private static String m1215(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19375));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 50014));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41093));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًًٌٌٍَََُِْْٜٖٟٟٟٝٛٞٞٙٙٙٚٞٗ٘ٝٝٞٔٓٝٛٛ  reason: not valid java name and contains not printable characters */
    private static int m1216(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 739110800;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public int getInteractionType() {
        k kVar = this.f1888d;
        if (kVar == null) {
            return -1;
        }
        return kVar.v();
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public Map<String, Object> getMediaExtraInfo() {
        k kVar = this.f1888d;
        if (kVar != null) {
            return kVar.R();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    @g0
    public View getSplashView() {
        k kVar = this.f1888d;
        if (kVar == null || kVar.t() == null || this.f1889e.getVideoContainer() == null || this.f1895k == null || c()) {
            return this.f1889e;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public void renderExpressAd(TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener) {
        NativeExpressView nativeExpressView;
        if (expressAdInteractionListener != null && (nativeExpressView = this.q) != null) {
            this.t = expressAdInteractionListener;
            nativeExpressView.g();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        a aVar = this.f1893i;
        if (aVar != null) {
            aVar.a(tTAppDownloadListener);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public void setNotAllowSdkCountdown() {
        this.f1891g = true;
        TsView tsView = this.f1889e;
        if (tsView != null) {
            tsView.setSkipIconVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTSplashAd
    public void setSplashInteractionListener(TTSplashAd.AdInteractionListener adInteractionListener) {
        this.f1890f = adInteractionListener;
    }

    private void b() {
        this.f1889e = new TsView(this.f1887c);
        d.a(this.f1888d);
        if (this.f1888d.t() != null && this.m) {
            this.f1889e.setVideoViewVisibility(0);
            this.f1889e.setImageViewVisibility(8);
            this.f1889e.setVoiceViewListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.1
                /* renamed from: ًٌٌٌٌٌٍٍٍَََََُُّّّّْٟٕٟٕٖٟٝٙٓٓٝٔٓٔٛ٘ٞٓٔ  reason: not valid java name and contains not printable characters */
                private static String m1217(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 736));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 55298));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 39235));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٌٍٍََُُِِْْٖٜٕٕٜٟٜٖٕٟٖٞٚٔٔٔٙٛٝٛٓٞٞٔ٘ٚ  reason: not valid java name and contains not printable characters */
                private static int m1218(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 606878378;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    e.this.f1889e.setVoiceViewImageResource(e.this.o ? z.d(e.this.f1887c, m1217("ʔ\ud876餜ﾌʐ\ud86e餢ﾌʈ\ud85d餶ﾑʍ\ud877餷ﾚ").intern()) : z.d(e.this.f1887c, m1217("ʔ\ud876餜ﾌʐ\ud86e餢ﾌʈ\ud85d餮ﾊʔ\ud867").intern()));
                    e eVar = e.this;
                    eVar.o = !eVar.o;
                    if (e.this.f1894j != null) {
                        e.this.f1894j.c(e.this.o);
                    }
                }
            });
        }
        if (!this.m) {
            this.f1889e.setVideoViewVisibility(8);
            this.f1889e.setImageViewVisibility(0);
        }
        if (this.f1888d.d() == 0) {
            TsView tsView = this.f1889e;
            if (tsView != null) {
                tsView.setAdlogoViewVisibility(8);
            }
        } else {
            TsView tsView2 = this.f1889e;
            if (tsView2 != null) {
                tsView2.setAdlogoViewVisibility(0);
            }
        }
        if (this.f1888d.N() <= 0) {
            a(3);
        } else {
            this.f1886b = this.f1888d.N();
            a(this.f1886b);
        }
        e();
        d();
    }

    private boolean c() {
        this.f1894j = new d(this.f1887c, this.f1889e.getVideoContainer(), this.f1888d);
        s.e(m1215("䯘쌤ꃯ").intern(), m1215("䯂쌈ꃬﾛ䯊쌱ꃆﾞ䯌쌶ꃠﾯ䯎쌪ꃭￅ").intern() + this.f1895k);
        this.f1894j.a(new c.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.2
            /* renamed from: ًٍٍٍََََُُُِِِْْٖٜٜٕٜٜٖٖٖٓٚٔٝ٘ٚٝٙٗٗٙٞٝٛٞ  reason: not valid java name and contains not printable characters */
            private static String m1219(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 34702));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 40414));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 35741));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٌٌٌٌٍٍَِِّّْْْٟٜٟٖٟٟٕٕٖٟٖٞٞٚٝٞٝٞٛٛ٘ٛٙٛ  reason: not valid java name and contains not printable characters */
            private static int m1220(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 597274436;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a() {
                if (e.this.f1894j != null) {
                    e.this.f1894j.l();
                }
                if (e.this.f1890f != null) {
                    e.this.f1890f.onAdTimeOver();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, long j3) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void b(long j2, int i2) {
            }
        });
        boolean a2 = this.f1894j.a(this.f1895k, this.f1888d.G(), this.f1889e.getVideoContainer().getWidth(), this.f1889e.getVideoContainer().getHeight(), null, this.f1888d.J(), 0L, this.o);
        this.n = a2;
        return a2;
    }

    private void d() {
        k kVar = this.f1888d;
        if (kVar != null && kVar.r() != null) {
            if (this.f1888d.t() == null) {
                this.q = new NativeExpressView(this.f1887c, this.f1888d, this.s, this.r);
            } else if (!TextUtils.isEmpty(this.f1895k)) {
                this.q = new NativeExpressVideoView(this.f1887c, this.f1888d, this.s, this.r);
            }
            NativeExpressView nativeExpressView = this.q;
            if (nativeExpressView != null) {
                a(nativeExpressView, this.f1888d);
                this.q.setExpressInteractionListener(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.3
                    /* renamed from: ٌٌٌٌٍٍٍََُِّّّّْٕٖٕٖٟٕٖٙٝٛٚٝٙٓٚٔٔٙٚٙٙٛٚ٘  reason: not valid java name and contains not printable characters */
                    private static int m1221(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ 446461391;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ًًًٌٌٍٍَِّّْْٕٟٜٖٕٟٖٕٖٟٖٟٓ٘ٛٞٔٝٛٝٗٝٓٝٞٔٙ  reason: not valid java name and contains not printable characters */
                    private static String m1222(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 64391));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 62253));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 57010));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                    public void onAdClicked(View view, int i2) {
                        if (e.this.t != null) {
                            e.this.t.onAdClicked(view, i2);
                        }
                        if (e.this.f1890f != null) {
                            e.this.f1890f.onAdClicked(view, i2);
                        }
                        if (i2 != 4 && i2 != -1) {
                            TTCountdownView countDownView = e.this.f1889e.getCountDownView();
                            if (countDownView != null) {
                                countDownView.setCountdownListener(null);
                                if (!e.this.o) {
                                    e.this.f1889e.setVoiceViewImageResource(z.d(e.this.f1887c, m1222("ﯳ\uf359\udeedﾌﯷ\uf341\uded3ﾌﯯ\uf372\udedfﾊﯳ\uf348").intern()));
                                    e eVar = e.this;
                                    eVar.o = !eVar.o;
                                }
                            }
                            e.this.f1886b = 0;
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                    public void onAdShow(View view, int i2) {
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                    public void onRenderFail(View view, String str, int i2) {
                        s.e(m1222("ﯴ\uf35d\udedeﾞﯴ\uf345").intern(), m1222("ﯨ\uf343\udee0ﾚﯩ\uf349\uded7ﾍ﯁\uf34c\udedbﾓ﮽").intern() + str);
                        if (e.this.t != null) {
                            e.this.t.onRenderFail(view, str, i2);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                    public void onRenderSuccess(View view, float f2, float f3) {
                        if (view != null && f2 > CropImageView.DEFAULT_ASPECT_RATIO && f3 > CropImageView.DEFAULT_ASPECT_RATIO && !e.this.u.get()) {
                            e.this.f1889e.setExpressView(e.this.q);
                            if (e.this.t != null) {
                                e.this.t.onRenderSuccess(view, f2, f3);
                            }
                            e.this.v.set(true);
                        }
                    }
                });
            }
        }
    }

    private void e() {
        if (this.f1888d.t() == null) {
            this.p = 0;
        } else if (this.f1895k != null) {
            this.p = 1;
        } else {
            this.p = 2;
        }
        this.f1893i = a(this.f1888d);
        EmptyView emptyView = new EmptyView(this.f1887c, this.f1889e);
        emptyView.setAdType(3);
        this.f1889e.addView(emptyView);
        a aVar = this.f1893i;
        if (aVar != null) {
            aVar.a(emptyView);
        }
        emptyView.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.5
            /* renamed from: ًََُُُُُِِِّّّْْٟٜٜٕٕٖٖٖٖ٘٘٘ٞٗ٘ٔٓٓٞٚٝٝٔٝ  reason: not valid java name and contains not printable characters */
            private static int m1225(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-319535958);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٍٍَُُّّْْٟٕٟٖٕٟٕٖٖٙٓٚٚٓ٘ٗ٘ٝٚٚٙٚ٘ٔٙ٘  reason: not valid java name and contains not printable characters */
            private static String m1226(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 29655));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 4657));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 47211));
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
                if (e.this.f1893i == null) {
                    return;
                }
                if (z) {
                    e.this.f1893i.b();
                } else {
                    e.this.f1893i.c();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void b() {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.5.1
                    /* renamed from: ًٌٌٍٍٍَُِِّّٖٖٜٖٟٟٜٜٖٜٕٟٖٖٜٚٗ٘ٝٔٓٛٗ٘ٔٛ٘ٛ  reason: not valid java name and contains not printable characters */
                    private static String m1227(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 4021));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 23051));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 31245));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًٌٌٌٍٍَُُُّْٜٟٕٜٕٖٜٛٛ٘ٙٞٚٓٔٝٓ٘ٝٗ٘ٙٙٚ٘٘ٗ  reason: not valid java name and contains not printable characters */
                    private static int m1228(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ (-404923226);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (e.this.f1893i != null) {
                            e.this.f1893i.d();
                        }
                    }
                }, 1000L);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a() {
                e.this.u.set(true);
                if (e.this.f1893i != null) {
                    e.this.f1893i.a();
                }
                if (e.this.f1893i != null && e.this.f1889e != null && e.this.f1889e.getParent() != null) {
                    Context context = null;
                    try {
                        context = ((View) e.this.f1889e.getParent()).getContext();
                    } catch (Exception unused) {
                    }
                    if (context != null && (context instanceof Activity)) {
                        e.this.f1893i.a((Activity) context);
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(View view) {
                TTCountdownView countDownView;
                e.this.u.set(true);
                e.this.f1892h = System.currentTimeMillis();
                HashMap hashMap = new HashMap();
                k kVar = e.this.f1888d;
                String intern = m1226("玤ቁ렇ﾞ玤\u1259렴ﾌ玿\u125e렜ﾠ玣ቈ렛ﾚ").intern();
                if (kVar != null) {
                    if (e.this.f1888d.t() == null) {
                        hashMap.put(intern, 0);
                    } else if (e.this.f1895k != null) {
                        hashMap.put(intern, 1);
                    } else {
                        hashMap.put(intern, 2);
                    }
                }
                if (e.this.v.get()) {
                    hashMap.put(intern, 3);
                    if (!e.this.f1885a.getAndSet(true) && e.this.q != null) {
                        ag.a(e.this.f1887c, e.this.f1888d, e.this.r, e.this.q.getWebView());
                    }
                }
                d.a(e.this.f1887c, e.this.f1888d, e.this.r, hashMap);
                if (!(e.this.f1891g || e.this.f1889e == null || (countDownView = e.this.f1889e.getCountDownView()) == null)) {
                    countDownView.setCountdownListener(new TTCountdownView.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.5.2
                        /* renamed from: ًًًٌٍََُُُِِّّّْْْٜٖٕٟٕٟٟٗٓ٘٘ٙٚٞٚٙٛٝٙٞٝٝ  reason: not valid java name and contains not printable characters */
                        private static int m1229(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ (-813222798);
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        /* renamed from: ًٍٍٍَُِِِّْْْْٕٕٖٖٖٕٜٜٛٝٝٗ٘ٔٛ٘ٗٔٔٝٙٝ٘ٔٔٗ  reason: not valid java name and contains not printable characters */
                        private static String m1230(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 39871));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 1215));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 176));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.widget.TTCountdownView.a
                        public void a() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.widget.TTCountdownView.a
                        public void b() {
                            if (e.this.f1890f != null) {
                                e.this.f1890f.onAdTimeOver();
                            }
                            try {
                                if (e.this.f1894j != null) {
                                    if (e.this.f1894j.z()) {
                                        e.this.f1894j.c(true);
                                    }
                                    if (!e.this.v.get()) {
                                        e.this.f1894j.b();
                                    }
                                    e.this.f1894j.l();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    });
                    countDownView.a();
                }
                if (e.this.f1890f != null) {
                    e.this.f1890f.onAdShow(e.this.f1889e, e.this.f1888d.v());
                }
                if (e.this.f1888d.O()) {
                    af.a(e.this.f1888d, view);
                }
                s.b(m1226("玃ብ렸ﾏ玻ቐ렘ﾗ玖ቕ렢ﾒ玧ቝ").intern(), m1226("玵ቘ렅ﾛ玁ቘ렎ﾈ玞\u125f렟ﾚ玥ቐ레ﾋ玾\u125e렅\uffdfⳗ乾\ue614\uabb5⾂欋").intern());
            }
        });
        emptyView.setNeedCheckingShow(true);
        HashMap hashMap = new HashMap();
        hashMap.put(m1215("䯜쌮ꃩﾞ䯜쌶ꃚﾌ䯇쌱ꃲﾠ䯛쌧ꃵﾚ").intern(), Integer.valueOf(this.p));
        com.bytedance.sdk.openadsdk.core.a.a aVar2 = new com.bytedance.sdk.openadsdk.core.a.a(this.f1887c, this.f1888d, this.r, 4);
        aVar2.a(hashMap);
        aVar2.a(this.f1889e);
        aVar2.b(this.f1889e.getDislikeView());
        aVar2.a(this.f1893i);
        aVar2.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.6
            /* renamed from: ًٌٌٌٌٍٍٍٍَََّّّّْٕٜٟٕٜٜٜ٘ٞٝٓٙٓٗ٘٘ٙٞٞ٘ٞٓٓ  reason: not valid java name and contains not printable characters */
            private static int m1231(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 408348151;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌٌََِِّّّّّّْْٖٖٟٜٟٕٖٝٓٗٔٔ٘ٔٓ٘ٙٛٔٔٓٔ  reason: not valid java name and contains not printable characters */
            private static String m1232(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 25015));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 64870));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 43529));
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
                if (e.this.f1890f != null) {
                    e.this.f1890f.onAdClicked(view, i2);
                }
                if (i2 != 4 && i2 != -1) {
                    TTCountdownView countDownView = e.this.f1889e.getCountDownView();
                    if (countDownView != null) {
                        countDownView.setCountdownListener(null);
                        if (e.this.f1894j != null && !e.this.o) {
                            e.this.f1889e.setVoiceViewImageResource(z.d(e.this.f1887c, m1232("懃ﴒ꩖ﾌ懇ﴊꩨﾌ懟ﴹꩤﾊ懃ﴃ").intern()));
                            e eVar = e.this;
                            eVar.o = !eVar.o;
                            e.this.f1894j.c(true);
                        }
                    }
                    e.this.f1886b = 0;
                }
            }
        });
        this.f1889e.setOnClickListenerInternal(aVar2);
        this.f1889e.setOnTouchListenerInternal(aVar2);
        this.f1889e.setSkipListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.7
            /* renamed from: ًٌٌٍَََُِّّّْْٟٟٕٜٟٖٕٟٜٟٚٛ٘ٛٓٓٛٔٔٞٔٔٝٛٗٛ  reason: not valid java name and contains not printable characters */
            private static String m1233(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 35890));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 33442));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 14432));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًًٌٌٌٍٍَُِّٜٜٖٖٜٜٕٜٔٛٝ٘٘ٙٙٙٔٙٓٗٚٗٛٙٔٔ  reason: not valid java name and contains not printable characters */
            private static int m1234(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 323865489;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!(e.this.f1888d == null || e.this.f1888d.t() == null || !e.this.n || e.this.f1894j == null)) {
                    e.this.f1894j.l();
                    if (!e.this.v.get()) {
                        e eVar = e.this;
                        eVar.a(eVar.r, m1233("豔苇㠅ﾛ豭苀㠒ﾚ豓苉").intern());
                    }
                }
                if (!TextUtils.isEmpty(e.this.f1888d.J())) {
                    long j2 = 0;
                    if (e.this.f1892h > 0) {
                        j2 = System.currentTimeMillis() - e.this.f1892h;
                    }
                    d.a(e.this.f1887c, j2, e.this.f1888d);
                }
                if (e.this.f1890f != null) {
                    e.this.f1886b = 0;
                    e.this.f1890f.onAdSkip();
                }
            }
        });
    }

    private void a(@g0 NativeExpressView nativeExpressView, @g0 k kVar) {
        this.f1893i = a(kVar);
        a aVar = this.f1893i;
        if (aVar != null) {
            aVar.b();
            if (nativeExpressView.getContext() != null && (nativeExpressView.getContext() instanceof Activity)) {
                this.f1893i.a((Activity) nativeExpressView.getContext());
            }
        }
        d.a(kVar);
        EmptyView emptyView = new EmptyView(this.f1887c, nativeExpressView);
        a aVar2 = this.f1893i;
        if (aVar2 != null) {
            aVar2.a(emptyView);
        }
        emptyView.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.e.4
            /* renamed from: ًًٌٌٌٌٍِّّٜٟٟٖٜٕٟٕٜٖٟٟٟٕٟٖٚٞٞٓٞٔٔٙ٘ٚٓٗٓٝ  reason: not valid java name and contains not printable characters */
            private static String m1223(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 43607));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 43240));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 58521));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٌٌٍَُُِِّّْٖٕٜٕٜٟٕٝ٘ٓٙٔٗٙٛٙٙٔٙٞٛٓٛٓ  reason: not valid java name and contains not printable characters */
            private static int m1224(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 609648015;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(boolean z) {
                if (e.this.f1893i == null) {
                    return;
                }
                if (z) {
                    if (e.this.f1893i != null) {
                        e.this.f1893i.b();
                    }
                } else if (e.this.f1893i != null) {
                    e.this.f1893i.c();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void b() {
                if (e.this.f1893i != null) {
                    e.this.f1893i.d();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a() {
                if (e.this.f1893i != null) {
                    e.this.f1893i.a();
                }
            }
        });
        HashMap hashMap = new HashMap();
        hashMap.put(m1215("䯜쌮ꃩﾞ䯜쌶ꃚﾌ䯇쌱ꃲﾠ䯛쌧ꃵﾚ").intern(), 3);
        Context context = this.f1887c;
        String str = this.r;
        com.bytedance.sdk.openadsdk.core.nativeexpress.c cVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.c(context, kVar, str, af.a(str));
        cVar.a(nativeExpressView);
        cVar.a(this.f1893i);
        cVar.a(hashMap);
        this.q.setClickListener(cVar);
        Context context2 = this.f1887c;
        String str2 = this.r;
        com.bytedance.sdk.openadsdk.core.nativeexpress.b bVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.b(context2, kVar, str2, af.a(str2));
        bVar.a(nativeExpressView);
        bVar.a(this.f1893i);
        bVar.a(hashMap);
        this.q.setClickCreativeListener(bVar);
        emptyView.setNeedCheckingShow(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(@g0 Context context, @g0 k kVar, String str, AdSlot adSlot, String str2) {
        this.f1886b = 3;
        this.f1892h = 0L;
        this.f1895k = null;
        this.l = false;
        this.m = false;
        this.o = true;
        this.p = -1;
        this.u = new AtomicBoolean(false);
        this.v = new AtomicBoolean(false);
        this.f1885a = new AtomicBoolean(false);
        this.f1887c = context;
        this.f1888d = kVar;
        this.m = kVar.Q();
        this.f1895k = str;
        this.s = adSlot;
        this.r = str2;
        b();
    }

    private boolean b(byte[] bArr) {
        return bArr != null && bArr.length >= 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(byte[] bArr) {
        if (b(bArr)) {
            this.f1889e.setGifView(bArr);
        } else if (this.f1888d.z() != null && this.f1888d.z().get(0) != null) {
            this.f1889e.setDrawable(m.a(bArr, this.f1888d.z().get(0).b()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        d dVar = this.f1894j;
        if (dVar != null) {
            d.a(this.f1887c, this.f1888d, str, str2, this.f1894j.o(), this.f1894j.q(), af.a(this.f1888d, dVar.n(), this.f1894j.t()));
        }
    }

    private a a(k kVar) {
        if (kVar.v() == 4) {
            return com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f1887c, kVar, this.r);
        }
        return null;
    }

    public boolean a() {
        k kVar = this.f1888d;
        return (kVar == null || kVar.r() == null) ? false : true;
    }

    private void a(int i2) {
        TsView tsView = this.f1889e;
        if (tsView != null) {
            tsView.setCountDownTime(i2);
        }
    }
}
