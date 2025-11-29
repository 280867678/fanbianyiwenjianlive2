package com.bytedance.sdk.openadsdk.activity;

import a.b.a.h0;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.c.j;
import com.bytedance.sdk.openadsdk.core.ac;
import com.bytedance.sdk.openadsdk.core.e.h;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.e;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.f;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.RoundImageView;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.core.widget.webview.b;
import com.bytedance.sdk.openadsdk.core.widget.webview.c;
import com.bytedance.sdk.openadsdk.d.d;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class TTVideoLandingPageActivity extends Activity implements d {
    private Button A;
    private ProgressBar B;
    private a C;
    private h F;
    private String G;
    private int L;
    private com.bytedance.sdk.openadsdk.multipro.b.a M;
    private j N;

    /* renamed from: a  reason: collision with root package name */
    private SSWebView f1669a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f1670b;

    /* renamed from: c  reason: collision with root package name */
    private ImageView f1671c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f1672d;

    /* renamed from: e  reason: collision with root package name */
    private Context f1673e;

    /* renamed from: f  reason: collision with root package name */
    private int f1674f;

    /* renamed from: g  reason: collision with root package name */
    private String f1675g;

    /* renamed from: h  reason: collision with root package name */
    private String f1676h;

    /* renamed from: i  reason: collision with root package name */
    private w f1677i;

    /* renamed from: j  reason: collision with root package name */
    private int f1678j;

    /* renamed from: k  reason: collision with root package name */
    private RelativeLayout f1679k;
    private FrameLayout l;
    private NativeVideoTsView n;
    private long o;
    private k p;
    private RelativeLayout u;
    private TextView v;
    private RoundImageView w;
    private TextView x;
    private TextView y;
    private ViewStub z;
    private int m = -1;
    private int q = 0;
    private int r = 0;
    private int s = 0;
    private int t = 0;
    private final Map<String, a> D = Collections.synchronizedMap(new HashMap());
    private boolean E = false;
    private boolean H = false;
    private boolean I = true;
    private boolean J = false;
    private String K = null;
    private AtomicBoolean O = new AtomicBoolean(true);
    private JSONArray P = null;
    private String Q = m1031("\u2b72๑\u31ef炂").intern();
    private TTAppDownloadListener R = new TTAppDownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
        /* renamed from: ًًٌَُُُُِّّّْْٜٜٜٖٟٕٖٟٟٗٗٚٙٗٗ٘٘٘ٞٙٔ٘ٞٗ٘٘  reason: not valid java name and contains not printable characters */
        private static String m1043(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14265));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 45324));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 40124));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍٍٍٍَُِِّْْْٕٜٖٜٖٟٖٖٟٟٝٗٝٛ٘ٓٙٓٙٚٙٝٗ  reason: not valid java name and contains not printable characters */
        private static int m1044(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-66343833);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadActive(long j2, long j3, String str, String str2) {
            TTVideoLandingPageActivity.this.a(m1043("禲㹱튑\uffd1㞗넢").intern());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFailed(long j2, long j3, String str, String str2) {
            TTVideoLandingPageActivity.this.a(m1043("禲㹱얍狚").intern());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFinished(long j2, String str, String str2) {
            TTVideoLandingPageActivity.this.a(m1043("䜀\ue0f7융眺").intern());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadPaused(long j2, long j3, String str, String str2) {
            TTVideoLandingPageActivity.this.a(m1043("儻\ue150").intern());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onIdle() {
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity.a(tTVideoLandingPageActivity.d());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onInstalled(String str, String str2) {
            TTVideoLandingPageActivity.this.a(m1043("䜀\ue0f7ﻯꃿ").intern());
        }
    };
    private com.bytedance.sdk.openadsdk.core.a.a S = null;
    private final e T = new e() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
        /* renamed from: ًًٌٌٍٍٍََِِّّّٕٟٕٜٙٛٙ٘ٛٛٓٞٝٚٛٔٔٛ٘ٛ٘ٗٗٝٙٙ  reason: not valid java name and contains not printable characters */
        private static String m1051(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15847));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21281));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 774));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌََُِِّّْْٖٜٟٖٕٕٖٜٕٟٖٕٜ٘ٓٔٗٝٛٓ٘ٙٔٓ٘ٞٔٚ  reason: not valid java name and contains not printable characters */
        private static int m1052(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1887843718;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.e
        public void a(boolean z) {
            TTVideoLandingPageActivity.this.E = z;
            if (TTVideoLandingPageActivity.this.isFinishing()) {
                return;
            }
            if (z) {
                ag.a(TTVideoLandingPageActivity.this.f1669a, 8);
                ag.a(TTVideoLandingPageActivity.this.f1679k, 8);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.l.getLayoutParams();
                TTVideoLandingPageActivity.this.r = marginLayoutParams.leftMargin;
                TTVideoLandingPageActivity.this.q = marginLayoutParams.topMargin;
                TTVideoLandingPageActivity.this.s = marginLayoutParams.width;
                TTVideoLandingPageActivity.this.t = marginLayoutParams.height;
                marginLayoutParams.width = -1;
                marginLayoutParams.height = -1;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.leftMargin = 0;
                TTVideoLandingPageActivity.this.l.setLayoutParams(marginLayoutParams);
                return;
            }
            ag.a(TTVideoLandingPageActivity.this.f1669a, 0);
            ag.a(TTVideoLandingPageActivity.this.f1679k, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.l.getLayoutParams();
            marginLayoutParams2.width = TTVideoLandingPageActivity.this.s;
            marginLayoutParams2.height = TTVideoLandingPageActivity.this.t;
            marginLayoutParams2.leftMargin = TTVideoLandingPageActivity.this.r;
            marginLayoutParams2.topMargin = TTVideoLandingPageActivity.this.q;
            TTVideoLandingPageActivity.this.l.setLayoutParams(marginLayoutParams2);
        }
    };
    private boolean U = false;
    private final BroadcastReceiver V = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.10
        /* renamed from: ًًٌٍٍٍٍٍَُُُِِِّْٕٜٜٟٖٜٕٟٜٔٙٙٓٞٞٚٚٝ٘ٙٙٙٔ  reason: not valid java name and contains not printable characters */
        private static String m1035(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21856));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42080));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 12531));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍَُِّْْٖٟٖٖٖٕٕٟٖٖٟٝ٘ٓٓٙٞٗٝٔٗٝٞٚٔٚٚٝٞٓ  reason: not valid java name and contains not printable characters */
        private static int m1036(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1952610737);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (m1035("唁ꐎ\u3097ﾍ唏ꐉ\u3097\uffd1唎ꐅょ\uffd1唃ꐏゝﾑ啎ꐣゼﾱ售ꐥグﾫ唩ꐶズﾫ唹ꐿグﾷ唡ꐮゴﾺ").intern().equals(intent.getAction())) {
                int c2 = u.c(StubApp.getOrigApplicationContext(TTVideoLandingPageActivity.this.getApplicationContext()));
                if (!(TTVideoLandingPageActivity.this.L != 0 || c2 == 0 || TTVideoLandingPageActivity.this.f1669a == null || TTVideoLandingPageActivity.this.K == null)) {
                    TTVideoLandingPageActivity.this.f1669a.loadUrl(TTVideoLandingPageActivity.this.K);
                }
                if (!(TTVideoLandingPageActivity.this.n == null || TTVideoLandingPageActivity.this.n.getNativeVideoController() == null || TTVideoLandingPageActivity.this.H || TTVideoLandingPageActivity.this.L == c2)) {
                    ((f) TTVideoLandingPageActivity.this.n.getNativeVideoController()).a(context);
                }
                TTVideoLandingPageActivity.this.L = c2;
            }
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 extends c {
        AnonymousClass1(Context context, w wVar, String str, j jVar) {
            super(context, wVar, str, jVar);
        }

        /* renamed from: ٌٌٌٍٍٍُِِّّْْٖٕٜٜٖٜٟٜٜٕٓٓٗٓٓٞ٘ٛٗٔٞٞٗٞٞٔٝ  reason: not valid java name and contains not printable characters */
        private static int m1033(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 800007315;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍٍَََََُُِِِْْْٕٟٖٟٕٟٖٜٖٜٞٝٔٝٝ٘ٔ٘ٝ٘ٞٞٙ  reason: not valid java name and contains not printable characters */
        private static String m1034(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41257));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 55073));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20929));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            try {
                if (TTVideoLandingPageActivity.this.B != null && !TTVideoLandingPageActivity.this.isFinishing()) {
                    TTVideoLandingPageActivity.this.B.setVisibility(8);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$3  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass3 extends b {
        AnonymousClass3(w wVar, j jVar) {
            super(wVar, jVar);
        }

        /* renamed from: ًٌٌٍٍٍٍَُُِِِِِّّّّْٟٖٖٟٜٜٕٕٔٗٝٞٞٓٓ٘ٓٚٙٓ  reason: not valid java name and contains not printable characters */
        private static int m1039(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1658085047;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍٍٍََُُِّّْْْٕٟٜٕٖٕٕ٘ٔ٘ٞ٘ٝٔٞٗٗٚٙٞٛ٘  reason: not valid java name and contains not printable characters */
        private static String m1040(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 16492));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48029));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 22658));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.webview.b, android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i2) {
            super.onProgressChanged(webView, i2);
            if (TTVideoLandingPageActivity.this.B != null && !TTVideoLandingPageActivity.this.isFinishing()) {
                if (i2 != 100 || !TTVideoLandingPageActivity.this.B.isShown()) {
                    TTVideoLandingPageActivity.this.B.setProgress(i2);
                } else {
                    TTVideoLandingPageActivity.this.B.setVisibility(8);
                }
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$4  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass4 implements DownloadListener {
        AnonymousClass4() {
        }

        /* renamed from: ًًًٍَُِّّّّْْٖٟٜٕٜٕٜٜٖٟٝٚٔٞٙٙٙٞ٘ٗٝٓٞٙٙٙٔ  reason: not valid java name and contains not printable characters */
        private static String m1041(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 64992));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32156));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36510));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌَُِِِّْْْٟٕٜٜٕٟٖٜٕٟٗ٘ٛٔٔ٘ٛٞٙٝٝٞٙٗٔٗ  reason: not valid java name and contains not printable characters */
        private static int m1042(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1882246947;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
            if (TTVideoLandingPageActivity.this.D.containsKey(str)) {
                a aVar = (a) TTVideoLandingPageActivity.this.D.get(str);
                if (aVar != null) {
                    aVar.f();
                    return;
                }
                return;
            }
            String str5 = null;
            if (!(TTVideoLandingPageActivity.this.p == null || TTVideoLandingPageActivity.this.p.w() == null)) {
                str5 = TTVideoLandingPageActivity.this.p.w().a();
            }
            a a2 = com.bytedance.sdk.openadsdk.downloadnew.a.a(TTVideoLandingPageActivity.this, str, str5);
            TTVideoLandingPageActivity.this.D.put(str, a2);
            a2.f();
        }
    }

    static {
        StubApp.interface11(4035);
    }

    /* renamed from: ًًََُُِِِْْٖٜٟٕٕٕٟٕٖٔٝٚٗٞٛٚٓٗٛٛٗٔٛٓٚٙٗٗٚ  reason: not valid java name and contains not printable characters */
    private static String m1031(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20921));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 23842));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32740));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٍٍٍٍَََُِِِْٕٜٜٜٖٜٓٚٚٞٛٞٞٙٚ٘ٔ٘ٓٚٓٞٔ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m1032(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1936488375);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        NativeVideoTsView nativeVideoTsView;
        if (this.E && (nativeVideoTsView = this.n) != null && nativeVideoTsView.getNativeVideoController() != null) {
            ((com.bytedance.sdk.openadsdk.core.video.nativevideo.a) this.n.getNativeVideoController()).e(null, null);
            this.E = false;
        } else if (!n() || this.O.getAndSet(true)) {
            super.onBackPressed();
        } else {
            a(true);
            a(0);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c();
    }

    @Override // android.app.Activity
    protected native void onCreate(@h0 Bundle bundle);

    @Override // android.app.Activity
    protected void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        b();
        try {
            if (!(getWindow() == null || (viewGroup = (ViewGroup) getWindow().getDecorView()) == null)) {
                viewGroup.removeAllViews();
            }
        } catch (Throwable unused) {
        }
        ac.a(this.f1673e, this.f1669a);
        ac.a(this.f1669a);
        this.f1669a = null;
        a aVar = this.C;
        if (aVar != null) {
            aVar.d();
        }
        Map<String, a> map = this.D;
        if (map != null) {
            for (Map.Entry<String, a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().d();
                }
            }
            this.D.clear();
        }
        w wVar = this.f1677i;
        if (wVar != null) {
            wVar.d();
        }
        NativeVideoTsView nativeVideoTsView = this.n;
        if (!(nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null)) {
            this.n.getNativeVideoController().l();
        }
        this.n = null;
        this.p = null;
        j jVar = this.N;
        if (jVar != null) {
            jVar.c();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        NativeVideoTsView nativeVideoTsView;
        NativeVideoTsView nativeVideoTsView2;
        super.onPause();
        w wVar = this.f1677i;
        if (wVar != null) {
            wVar.c();
        }
        m();
        a aVar = this.C;
        if (aVar != null) {
            aVar.c();
        }
        Map<String, a> map = this.D;
        if (map != null) {
            for (Map.Entry<String, a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().c();
                }
            }
        }
        if (this.H || !((nativeVideoTsView2 = this.n) == null || nativeVideoTsView2.getNativeVideoController() == null || !this.n.getNativeVideoController().v())) {
            this.H = true;
            String intern = m1031("凊嵒羻ﾒ凌嵎羐ﾖ処嵌羅ﾋ凐嵔羁ﾠ减嵋羀ﾚ凖嵽羀ﾞ凍嵃").intern();
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1031("凒嵇羝ﾠ减嵋羀ﾚ凖嵽羍ﾌ処嵗羔ﾛ凘嵖羁ﾠ凟嵎羅ﾘ").intern(), (Boolean) true);
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1031("凒嵇羝ﾠ凗嵃羐ﾖ减嵇羻ﾉ凐嵆羁ﾐ処嵁羋ﾒ凉嵎羁ﾋ凜").intern(), (Boolean) true);
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1031("凒嵇羝ﾠ减嵋羀ﾚ凖嵽羍ﾌ凟嵐羋ﾒ减嵋羀ﾚ凖嵆羁ﾋ凘嵋羈ﾏ凘嵅羁").intern(), (Boolean) true);
        }
        if (!(this.H || (nativeVideoTsView = this.n) == null || nativeVideoTsView.getNativeVideoController() == null)) {
            a(this.n.getNativeVideoController());
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.I = false;
        w wVar = this.f1677i;
        if (wVar != null) {
            wVar.b();
        }
        l();
        a aVar = this.C;
        if (aVar != null) {
            aVar.b();
        }
        Map<String, a> map = this.D;
        if (map != null) {
            for (Map.Entry<String, a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().b();
                }
            }
        }
        j jVar = this.N;
        if (jVar != null) {
            jVar.a();
        }
        o();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        k kVar = this.p;
        bundle.putString(m1031("凔嵃羐ﾚ凋嵋羅ﾓ処嵏羁ﾋ凘").intern(), kVar != null ? kVar.X().toString() : null);
        long j2 = this.o;
        String intern = m1031("减嵋羀ﾚ凖嵽羔ﾓ凘嵛羻ﾏ凖嵑羍ﾋ凐嵍羊").intern();
        bundle.putLong(intern, j2);
        bundle.putBoolean(m1031("凐嵑羻ﾜ凖嵏羔ﾓ凜嵖羁").intern(), this.H);
        long j3 = this.o;
        NativeVideoTsView nativeVideoTsView = this.n;
        if (!(nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null)) {
            j3 = this.n.getNativeVideoController().m();
        }
        bundle.putLong(intern, j3);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        j jVar = this.N;
        if (jVar != null) {
            jVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long g() {
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0L;
        }
        return this.n.getNativeVideoController().o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int h() {
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0;
        }
        return this.n.getNativeVideoController().q();
    }

    private void i() {
        String str;
        k kVar = this.p;
        if (kVar != null && kVar.v() == 4) {
            ag.a(this.u, 0);
            if (!TextUtils.isEmpty(this.p.D())) {
                str = this.p.D();
            } else if (!TextUtils.isEmpty(this.p.E())) {
                str = this.p.E();
            } else {
                str = !TextUtils.isEmpty(this.p.u()) ? this.p.u() : "";
            }
            if (this.p.w() != null && this.p.w().a() != null) {
                ag.a(this.w, 0);
                ag.a(this.v, 4);
                com.bytedance.sdk.openadsdk.g.e.a(this.f1673e).a(this.p.w().a(), this.w);
            } else if (!TextUtils.isEmpty(str)) {
                ag.a(this.w, 4);
                ag.a(this.v, 0);
                this.v.setText(str.substring(0, 1));
            }
            if (!TextUtils.isEmpty(str)) {
                this.x.setText(str);
            }
            ag.a(this.x, 0);
            ag.a(this.y, 0);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void j() {
        k kVar = this.p;
        if (kVar != null && kVar.v() == 4) {
            this.C = com.bytedance.sdk.openadsdk.downloadnew.a.a(this, this.p, this.G);
            this.C.a(this);
            this.S = new com.bytedance.sdk.openadsdk.core.a.a(this, this.p, this.G, this.f1678j);
            this.S.a(false);
            this.y.setOnClickListener(this.S);
            this.y.setOnTouchListener(this.S);
            this.S.a(this.C);
        }
    }

    private void k() {
        this.f1677i = new w(this);
        this.f1677i.a(this.f1669a).a(this.p).a(this.f1675g).b(this.f1676h).a(this.f1678j).c(af.g(this.p));
    }

    private void l() {
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            this.n.setIsQuiet(false);
            com.bytedance.sdk.openadsdk.core.video.b.d t = this.n.getNativeVideoController().t();
            if (t != null && t.i()) {
                this.n.a(this.o, this.I, this.H);
            } else if ((t == null && this.U) || (t != null && t.j())) {
                this.U = false;
                this.n.a(this.o, this.I, this.H);
            }
        }
    }

    private void m() {
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView != null) {
            com.bytedance.sdk.openadsdk.core.video.b.d t = nativeVideoTsView.getNativeVideoController().t();
            if (t != null && t.h()) {
                this.U = true;
                ((f) this.n.getNativeVideoController()).e(this.n.getNativeVideoController().o());
                this.n.getNativeVideoController().a(false);
            } else if (t != null && !t.l()) {
                ((f) this.n.getNativeVideoController()).e(this.n.getNativeVideoController().o());
                this.n.getNativeVideoController().a(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        return !TextUtils.isEmpty(this.K) && this.K.contains(m1031("処嵽羈ﾊ凛嵃羊ﾠ凊嵆羏").intern());
    }

    private void o() {
        if (this.p != null) {
            JSONArray b2 = b(this.K);
            int d2 = af.d(this.f1676h);
            int c2 = af.c(this.f1676h);
            o<com.bytedance.sdk.openadsdk.c.a> f2 = n.f();
            if (b2 != null && f2 != null && d2 > 0 && c2 > 0) {
                l lVar = new l();
                lVar.f2091d = b2;
                AdSlot g2 = this.p.g();
                if (g2 != null) {
                    g2.setAdCount(6);
                    f2.a(g2, lVar, c2, new o.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
                        /* renamed from: ًٌٌٍٍٍُُِِِّْْٖٜٜٕٕٖٕٗٝٙٔٞٓٛٗٓ٘ٝٚٔ٘ٓٛٝٝٗ  reason: not valid java name and contains not printable characters */
                        private static String m1037(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 29846));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 15389));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 40747));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًًٌٍٍٍَُِّّْْْْْٕٖٕٖٕٛٚٓٔٔ٘٘ٞٔٚٛٔٛٞٔٔٞٚ  reason: not valid java name and contains not printable characters */
                        private static int m1038(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ (-33061334);
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.o.b
                        public void a(int i2, String str) {
                            TTVideoLandingPageActivity.this.a(0);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.o.b
                        public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                            if (aVar != null) {
                                try {
                                    TTVideoLandingPageActivity.this.O.set(false);
                                    TTVideoLandingPageActivity.this.f1677i.b(new JSONObject(aVar.d()));
                                } catch (Exception unused) {
                                    TTVideoLandingPageActivity.this.a(0);
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    private void c() {
        k kVar = this.p;
        if (kVar != null && kVar.v() == 4) {
            this.z.setVisibility(0);
            this.A = (Button) findViewById(z.e(this, m1031("凍嵖羻ﾝ凋嵍羓ﾌ凜嵐羻ﾛ凖嵕羊ﾓ凖嵃羀ﾠ凛嵖羊").intern()));
            if (this.A != null) {
                a(d());
                if (this.C != null) {
                    if (TextUtils.isEmpty(this.G)) {
                        af.a(this.f1678j);
                    }
                    this.C.a(this.R, false);
                }
                this.A.setOnClickListener(this.S);
                this.A.setOnTouchListener(this.S);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d() {
        k kVar = this.p;
        if (kVar != null && !TextUtils.isEmpty(kVar.F())) {
            this.Q = this.p.F();
        }
        return this.Q;
    }

    private void e() {
        this.B = (ProgressBar) findViewById(z.e(this, m1031("凍嵖羻ﾝ凋嵍羓ﾌ凜嵐羻ﾏ凋嵍羃ﾍ凜嵑羗").intern()));
        this.z = (ViewStub) findViewById(z.e(this, m1031("凍嵖羻ﾝ凋嵍羓ﾌ凜嵐羻ﾛ凖嵕羊ﾓ凖嵃羀ﾠ凛嵖羊ﾠ凊嵖羑ﾝ").intern()));
        this.f1669a = (SSWebView) findViewById(z.e(this, m1031("凍嵖羻ﾝ凋嵍羓ﾌ凜嵐羻ﾈ凜嵀羒ﾖ凜嵕").intern()));
        this.f1670b = (ImageView) findViewById(z.e(this, m1031("凍嵖羻ﾋ凐嵖羈ﾚ凛嵃羖ﾠ凛嵃羇ﾔ").intern()));
        ImageView imageView = this.f1670b;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.7
                /* renamed from: ٌٍَََََََُِِّْْٜٜٜٗ٘ٔٛٓٙٗٔٗٗٗٝٞٙٚٔٚٓٚٓ٘ٔ  reason: not valid java name and contains not printable characters */
                private static int m1047(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 226643981;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٌٍٍٍُُِِّّْٜٟٕٕٜٜٞ٘ٛٓٗٚٔٚٔ٘ٚٔٓٛٗ٘ٝٔ٘ٛ  reason: not valid java name and contains not printable characters */
                private static String m1048(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 6458));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 35268));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 59486));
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
                    if (TTVideoLandingPageActivity.this.f1669a == null) {
                        return;
                    }
                    if (TTVideoLandingPageActivity.this.f1669a.canGoBack()) {
                        TTVideoLandingPageActivity.this.f1669a.goBack();
                    } else if (TTVideoLandingPageActivity.this.n()) {
                        TTVideoLandingPageActivity.this.onBackPressed();
                    } else {
                        Map<String, Object> map = null;
                        if (!(TTVideoLandingPageActivity.this.n == null || TTVideoLandingPageActivity.this.n.getNativeVideoController() == null)) {
                            map = af.a(TTVideoLandingPageActivity.this.p, TTVideoLandingPageActivity.this.n.getNativeVideoController().n(), TTVideoLandingPageActivity.this.n.getNativeVideoController().t());
                        }
                        TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.c.d.a(tTVideoLandingPageActivity, tTVideoLandingPageActivity.p, m1048("ᥟ覩\ue83cﾚᥞ覡\ue83aﾠᥛ覠").intern(), m1048("ᥞ覡\ue82aﾞᥓ覨\ue801ﾝᥛ覧\ue835").intern(), TTVideoLandingPageActivity.this.g(), TTVideoLandingPageActivity.this.h(), map);
                        TTVideoLandingPageActivity.this.finish();
                    }
                }
            });
        }
        this.f1671c = (ImageView) findViewById(z.e(this, m1031("凍嵖羻ﾋ凐嵖羈ﾚ凛嵃羖ﾠ凚嵎羋ﾌ凜").intern()));
        ImageView imageView2 = this.f1671c;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.8
                /* renamed from: ًٌٍٍََُِّّْٕٖٕٖٖٕٜٕٕٓٞ٘ٓٝٞٞٝٔٛٛٚٓٔٓٙٗٚٝ٘  reason: not valid java name and contains not printable characters */
                private static int m1049(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-924265017);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًٌٌٍَََُُُِّّّْْْْْٟٕٟٖٟٖٙٓٛٔٛٙٚٗٝٞٛٗٗ  reason: not valid java name and contains not printable characters */
                private static String m1050(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 27595));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 57245));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 28930));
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
                    if (TTVideoLandingPageActivity.this.n != null) {
                        Map<String, Object> map = null;
                        if (TTVideoLandingPageActivity.this.n.getNativeVideoController() != null) {
                            map = af.a(TTVideoLandingPageActivity.this.p, TTVideoLandingPageActivity.this.n.getNativeVideoController().n(), TTVideoLandingPageActivity.this.n.getNativeVideoController().t());
                        }
                        TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.c.d.a(tTVideoLandingPageActivity, tTVideoLandingPageActivity.p, m1050("殮\udff0煠ﾚ殯\udff8煦ﾠ殪\udff9").intern(), m1050("殯\udff8煶ﾞ殢\udff1煝ﾌ殠\udff4煲").intern(), TTVideoLandingPageActivity.this.g(), TTVideoLandingPageActivity.this.h(), map);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.f1672d = (TextView) findViewById(z.e(this, m1031("凍嵖羻ﾋ凐嵖羈ﾚ凛嵃羖ﾠ凍嵋羐ﾓ凜").intern()));
        this.l = (FrameLayout) findViewById(z.e(this, m1031("凍嵖羻ﾑ凘嵖羍ﾉ凜嵽羒ﾖ凝嵇羋ﾠ凚嵍羊ﾋ凘嵋羊ﾚ凋").intern()));
        this.f1679k = (RelativeLayout) findViewById(z.e(this, m1031("凍嵖羻ﾑ凘嵖羍ﾉ凜嵽羒ﾖ凝嵇羋ﾠ凍嵋羐ﾓ凜嵀羅ﾍ").intern()));
        this.u = (RelativeLayout) findViewById(z.e(this, m1031("凍嵖羻ﾍ凕嵽羀ﾐ凎嵌羈ﾐ凘嵆").intern()));
        this.v = (TextView) findViewById(z.e(this, m1031("凍嵖羻ﾉ凐嵆羁ﾐ処嵀羐ﾑ処嵃羀ﾠ凐嵏羅ﾘ凜嵽羐ﾉ").intern()));
        this.x = (TextView) findViewById(z.e(this, m1031("凍嵖羻ﾉ凐嵆羁ﾐ処嵃羀ﾠ凗嵃羉ﾚ").intern()));
        this.y = (TextView) findViewById(z.e(this, m1031("凍嵖羻ﾉ凐嵆羁ﾐ処嵃羀ﾠ凛嵗羐ﾋ凖嵌").intern()));
        this.w = (RoundImageView) findViewById(z.e(this, m1031("凍嵖羻ﾉ凐嵆羁ﾐ処嵃羀ﾠ凕嵍羃ﾐ処嵋羉ﾞ凞嵇").intern()));
        i();
    }

    private void f() {
        if (this.m == 5) {
            try {
                this.n = new NativeVideoTsView(this.f1673e, this.p, true);
                if (this.n.getNativeVideoController() != null) {
                    this.n.getNativeVideoController().b(false);
                }
                if (this.H) {
                    this.l.setVisibility(0);
                    this.l.removeAllViews();
                    this.l.addView(this.n);
                    this.n.b(true);
                } else {
                    if (!this.J) {
                        this.o = 0L;
                    }
                    if (!(this.M == null || this.n.getNativeVideoController() == null)) {
                        this.n.getNativeVideoController().b(this.M.f3447g);
                        this.n.getNativeVideoController().c(this.M.f3445e);
                    }
                    if (this.n.a(this.o, this.I, this.H)) {
                        this.l.setVisibility(0);
                        this.l.removeAllViews();
                        this.l.addView(this.n);
                    }
                    if (this.n.getNativeVideoController() != null) {
                        this.n.getNativeVideoController().b(false);
                        this.n.getNativeVideoController().a(this.T);
                        this.n.setIsQuiet(false);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (u.c(this) == 0) {
                Toast.makeText(this, z.b(this, m1031("凍嵖羻ﾑ凖嵽羊ﾚ凍嵕羋ﾍ凒").intern()), 0).show();
            }
        }
    }

    protected void b() {
        try {
            this.f1673e.unregisterReceiver(this.V);
        } catch (Exception unused) {
        }
    }

    private JSONArray b(String str) {
        int i2;
        JSONArray jSONArray = this.P;
        if (jSONArray != null && jSONArray.length() > 0) {
            return this.P;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int indexOf = str.indexOf(m1031("円嵋羀ￂ").intern());
        int indexOf2 = str.indexOf(m1031("冟").intern());
        if (indexOf == -1 || indexOf2 == -1 || (i2 = indexOf + 4) >= indexOf2) {
            return null;
        }
        String substring = str.substring(i2, indexOf2);
        if (TextUtils.isEmpty(substring)) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(substring);
        return jSONArray2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str) {
        Button button;
        if (!TextUtils.isEmpty(str) && (button = this.A) != null) {
            button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
                /* renamed from: ًًًٍََُُِْٖٕٖٕٜٜٕٖٖٝٞٓٓٓٔ٘ٚ٘ٗٔٔٛٗٛٚٝٞٚٔٚ  reason: not valid java name and contains not printable characters */
                private static int m1045(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-35778233);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٍٍَََِِّّْْٜٟٖٜٜٜٟٜٖٖٝٗٝٛٚٚٙٗٛٝٔٞٙٛٙ٘ٞٓ  reason: not valid java name and contains not printable characters */
                private static String m1046(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 56264));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 24806));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 29388));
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
                    if (TTVideoLandingPageActivity.this.A != null && !TTVideoLandingPageActivity.this.isFinishing()) {
                        TTVideoLandingPageActivity.this.A.setText(str);
                    }
                }
            });
        }
    }

    private void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar) {
        s.e(m1031("凔嵗羐ﾖ凕嵒羖ﾐ凚嵇羗").intern(), m1031("凐嵌羍ﾋ凿嵇羁ﾛ凷嵃羍ﾋ凐嵔羁ﾼ凖嵌羐ﾍ凖嵎羈ﾚ凋嵦羅ﾋ凘崏羍ﾌ出嵍羉ﾏ凕嵇羐ﾚ冄").intern() + cVar.v() + m1031("冕嵒羋ﾌ凐嵖羍ﾐ凗崟").intern() + cVar.m() + m1031("冕嵖羋ﾋ凘嵎羴ﾓ凘嵛羠ﾊ凋嵃羐ﾖ凖嵌翙").intern() + cVar.o() + m1031("冕嵆羑ﾍ凘嵖羍ﾐ凗崟").intern() + cVar.r());
        String intern = m1031("凊嵒羻ﾒ凌嵎羐ﾖ処嵌羅ﾋ凐嵔羁ﾠ减嵋羀ﾚ凖嵽羀ﾞ凍嵃").intern();
        com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1031("凒嵇羝ﾠ减嵋羀ﾚ凖嵽羍ﾌ処嵗羔ﾛ凘嵖羁ﾠ凟嵎羅ﾘ").intern(), (Boolean) true);
        com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1031("凒嵇羝ﾠ减嵋羀ﾚ凖嵽羍ﾌ凟嵐羋ﾒ减嵋羀ﾚ凖嵆羁ﾋ凘嵋羈ﾏ凘嵅羁").intern(), (Boolean) true);
        com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1031("凒嵇羝ﾠ凗嵃羐ﾖ减嵇羻ﾉ凐嵆羁ﾐ処嵁羋ﾒ凉嵎羁ﾋ凜").intern(), Boolean.valueOf(cVar.v()));
        com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1031("凒嵇羝ﾠ减嵋羀ﾚ凖嵽羇ﾊ凋嵐羁ﾑ凍嵽羔ﾓ凘嵛羻ﾏ凖嵑羍ﾋ凐嵍羊").intern(), Long.valueOf(cVar.m()));
        com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1031("凒嵇羝ﾠ减嵋羀ﾚ凖嵽羐ﾐ凍嵃羈ﾠ凉嵎羅ﾆ処嵆羑ﾍ凘嵖羍ﾐ凗").intern(), Long.valueOf(cVar.o()));
        com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1031("凒嵇羝ﾠ减嵋羀ﾚ凖嵽羀ﾊ凋嵃羐ﾖ凖嵌").intern(), Long.valueOf(cVar.r()));
    }

    protected void a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(m1031("凘嵌羀ﾍ凖嵋羀\uffd1凗嵇羐\uffd1凚嵍羊ﾑ冗嵡羫ﾱ凷嵧羧ﾫ凰嵴羭ﾫ几嵽羧ﾷ凸嵬羣ﾺ").intern());
        try {
            this.f1673e.registerReceiver(this.V, intentFilter);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        if (this.f1671c != null && n()) {
            ag.a(this.f1671c, i2);
        }
    }

    private void a(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m1031("凐嵑羦ﾞ凚嵉羭ﾑ凍嵇羖ﾜ凜嵒羐").intern(), z);
            this.f1677i.a(m1031("凍嵇羉ﾞ凐嵽羆ﾞ凚嵉羻ﾚ减嵇羊ﾋ").intern(), jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.d.d
    public void a(boolean z, JSONArray jSONArray) {
        if (z && jSONArray != null && jSONArray.length() > 0) {
            this.P = jSONArray;
            o();
        }
    }
}
