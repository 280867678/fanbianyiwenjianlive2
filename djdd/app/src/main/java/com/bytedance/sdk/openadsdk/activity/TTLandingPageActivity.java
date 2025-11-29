package com.bytedance.sdk.openadsdk.activity;

import a.b.a.h0;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.c.j;
import com.bytedance.sdk.openadsdk.core.ac;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.core.widget.webview.b;
import com.bytedance.sdk.openadsdk.core.widget.webview.c;
import com.bytedance.sdk.openadsdk.d.d;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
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
public class TTLandingPageActivity extends Activity implements d {

    /* renamed from: b  reason: collision with root package name */
    private static final String f1619b = TTLandingPageActivity.class.getSimpleName();

    /* renamed from: a  reason: collision with root package name */
    j f1620a;

    /* renamed from: c  reason: collision with root package name */
    private SSWebView f1621c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f1622d;

    /* renamed from: e  reason: collision with root package name */
    private ImageView f1623e;

    /* renamed from: f  reason: collision with root package name */
    private TextView f1624f;

    /* renamed from: g  reason: collision with root package name */
    private Context f1625g;

    /* renamed from: h  reason: collision with root package name */
    private int f1626h;

    /* renamed from: i  reason: collision with root package name */
    private ViewStub f1627i;

    /* renamed from: j  reason: collision with root package name */
    private ViewStub f1628j;

    /* renamed from: k  reason: collision with root package name */
    private ViewStub f1629k;
    private Button l;
    private ProgressBar m;
    private String n;
    private String o;
    private w p;
    private int q;
    private String r;
    private k s;
    private String t;
    private a w;
    private AtomicBoolean u = new AtomicBoolean(true);
    private JSONArray v = null;
    private final Map<String, a> x = Collections.synchronizedMap(new HashMap());
    private String y = m977("뵹쯎␊炂").intern();
    private TTAppDownloadListener z = new TTAppDownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.4
        /* renamed from: ًًٌٌَُُِِِّّّْٜٕٕٜٜٜٟٕٖٕٖ٘ٛٓٝٗٝٞٚٔٚٔ٘ٞٛٛ  reason: not valid java name and contains not printable characters */
        private static String m985(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15985));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36549));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 13906));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍٍَََُُّْْٜٜٖٕٞٓٓٞٔٙٗٔ٘ٚٛٗٗٗٚٙٛٚٔٔٗ  reason: not valid java name and contains not printable characters */
        private static int m986(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2023792127);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadActive(long j2, long j3, String str, String str2) {
            TTLandingPageActivity.this.a(m985("灺Ƹ硿\uffd1㹟軫").intern());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFailed(long j2, long j3, String str, String str2) {
            TTLandingPageActivity.this.a(m985("灺Ƹ潣狚").intern());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFinished(long j2, String str, String str2) {
            TTLandingPageActivity.this.a(m985("仈\udf3e淛眺").intern());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadPaused(long j2, long j3, String str, String str2) {
            TTLandingPageActivity.this.a(m985("壳\ude99").intern());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onIdle() {
            TTLandingPageActivity tTLandingPageActivity = TTLandingPageActivity.this;
            tTLandingPageActivity.a(tTLandingPageActivity.b());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onInstalled(String str, String str2) {
            TTLandingPageActivity.this.a(m985("仈\udf3e吁ꃿ").intern());
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 extends c {
        AnonymousClass1(Context context, w wVar, String str, j jVar) {
            super(context, wVar, str, jVar);
        }

        /* renamed from: ٌٌٍٍََُِِّّّْْْْٕٕٜٕٟٖٜٜٟٔ٘ٞٚٔٙٛٞ٘ٙٚٝٙٓ٘  reason: not valid java name and contains not printable characters */
        private static int m979(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2051975040);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٍٍَُُُِْٟٖٜٖٕٗٗ٘ٛٓٙٞٓٗٔٛٗٓ٘ٝ٘ٓٝٔٙٗٞٞٙ٘  reason: not valid java name and contains not printable characters */
        private static String m980(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 2260));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 45256));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 41911));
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
                if (TTLandingPageActivity.this.m != null && !TTLandingPageActivity.this.isFinishing()) {
                    TTLandingPageActivity.this.m.setVisibility(8);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity$2  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass2 extends b {
        AnonymousClass2(w wVar, j jVar) {
            super(wVar, jVar);
        }

        /* renamed from: ًًًًٌٍٍٍَُِِّّْٖٖٕٟٟٗٞٚٞٙٚٛٚٝٙٓٙٙٚٗٞٛٓٗٚ  reason: not valid java name and contains not printable characters */
        private static String m981(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3902));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42308));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23651));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍٍََُُُُُُِِْٟٕٖٟٕٟٔٓٝٔٙٛٛٔٚٓ٘ٛ٘ٙٗٛ  reason: not valid java name and contains not printable characters */
        private static int m982(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-978101607);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.webview.b, android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i2) {
            super.onProgressChanged(webView, i2);
            if (TTLandingPageActivity.this.m != null && !TTLandingPageActivity.this.isFinishing()) {
                if (i2 != 100 || !TTLandingPageActivity.this.m.isShown()) {
                    TTLandingPageActivity.this.m.setProgress(i2);
                } else {
                    TTLandingPageActivity.this.m.setVisibility(8);
                }
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity$3  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass3 implements DownloadListener {
        AnonymousClass3() {
        }

        /* renamed from: ًًٍَُُُُّْٜٖٜٕٕٜٖٕٜٜٚٔٓٗٗٞٞٙٛٗٛ٘ٚٔٛٙ٘ٚٔٝ  reason: not valid java name and contains not printable characters */
        private static String m983(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 8926));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23805));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 34621));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٍٍَُِِِِّّْٜٕٜٜٕٜٙٔ٘ٔٗ٘ٞٚ٘ٝٝٔٓٗٚٛ٘ٝٓٝ  reason: not valid java name and contains not printable characters */
        private static int m984(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1164892738);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
            if (TTLandingPageActivity.this.x.containsKey(str)) {
                a aVar = (a) TTLandingPageActivity.this.x.get(str);
                if (aVar != null) {
                    aVar.f();
                    return;
                }
                return;
            }
            String str5 = null;
            if (!(TTLandingPageActivity.this.s == null || TTLandingPageActivity.this.s.w() == null)) {
                str5 = TTLandingPageActivity.this.s.w().a();
            }
            a a2 = com.bytedance.sdk.openadsdk.downloadnew.a.a(TTLandingPageActivity.this, str, str5);
            TTLandingPageActivity.this.x.put(str, a2);
            a2.f();
        }
    }

    static {
        StubApp.interface11(com.shoujiduoduo.dj.a.VERSION_CODE);
    }

    /* renamed from: ًًًٌٍٍَََُُِِّٜٟٖٖٜٖٖٜٖٖٝٚ٘٘ٔٞٓٚ٘ٚٚٞٙٞٓٞ  reason: not valid java name and contains not printable characters */
    private static String m977(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51122));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39101));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27137));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌُُِِّّْْٜٜٕٕٖٟٔٚٙٙٚٓٝٙٛٞٓٙ٘ٚٝٗٗٞٓٓٔٔٛ  reason: not valid java name and contains not printable characters */
    private static int m978(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-839080532);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (!e() || this.u.getAndSet(true)) {
            super.onBackPressed();
            return;
        }
        a(true);
        a(0);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a();
    }

    @Override // android.app.Activity
    protected native void onCreate(@h0 Bundle bundle);

    @Override // android.app.Activity
    protected void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        try {
            if (!(getWindow() == null || (viewGroup = (ViewGroup) getWindow().getDecorView()) == null)) {
                viewGroup.removeAllViews();
            }
        } catch (Throwable unused) {
        }
        ac.a(this.f1625g, this.f1621c);
        ac.a(this.f1621c);
        this.f1621c = null;
        w wVar = this.p;
        if (wVar != null) {
            wVar.d();
        }
        a aVar = this.w;
        if (aVar != null) {
            aVar.d();
        }
        Map<String, a> map = this.x;
        if (map != null) {
            for (Map.Entry<String, a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().d();
                }
            }
            this.x.clear();
        }
        j jVar = this.f1620a;
        if (jVar != null) {
            jVar.c();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        t.a().b(true);
        w wVar = this.p;
        if (wVar != null) {
            wVar.c();
        }
        a aVar = this.w;
        if (aVar != null) {
            aVar.c();
        }
        Map<String, a> map = this.x;
        if (map != null) {
            for (Map.Entry<String, a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().c();
                }
            }
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        w wVar = this.p;
        if (wVar != null) {
            wVar.b();
        }
        a aVar = this.w;
        if (aVar != null) {
            aVar.b();
        }
        Map<String, a> map = this.x;
        if (map != null) {
            for (Map.Entry<String, a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().b();
                }
            }
        }
        j jVar = this.f1620a;
        if (jVar != null) {
            jVar.a();
        }
        f();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        j jVar = this.f1620a;
        if (jVar != null) {
            jVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b() {
        k kVar = this.s;
        if (kVar != null && !TextUtils.isEmpty(kVar.F())) {
            this.y = this.s.F();
        }
        return this.y;
    }

    private void c() {
        this.f1621c = (SSWebView) findViewById(z.e(this, m977("쟆飉橞ﾝ쟀飒橶ﾌ쟗飏橞ﾈ쟗食橷ﾖ쟗飊").intern()));
        this.f1629k = (ViewStub) findViewById(z.e(this, m977("쟆飉橞ﾝ쟀飒橶ﾌ쟗飏橞ﾛ쟝飊橯ﾓ쟝飜橥ﾠ쟐飉橯ﾠ쟁飉橴ﾝ").intern()));
        this.f1627i = (ViewStub) findViewById(z.e(this, m977("쟆飉橞ﾝ쟀飒橶ﾌ쟗飏橞ﾋ쟛飉橭ﾚ쟐飜橳ﾠ쟄飔橤ﾈ쟭风橵ﾊ쟐").intern()));
        this.f1628j = (ViewStub) findViewById(z.e(this, m977("쟆飉橞ﾝ쟀飒橶ﾌ쟗飏橞ﾋ쟛飉橭ﾚ쟐飜橳ﾠ쟖飜橳ﾔ쟭飋橨ﾚ쟅飢橲ﾋ쟇食").intern()));
        int i2 = h.b().i();
        if (i2 == 0) {
            this.f1627i.setVisibility(0);
        } else if (i2 == 1) {
            this.f1628j.setVisibility(0);
        }
        this.f1622d = (ImageView) findViewById(z.e(this, m977("쟆飉橞ﾋ쟛飉橭ﾚ쟐飜橳ﾠ쟐飜橢ﾔ").intern()));
        ImageView imageView = this.f1622d;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.6
                /* renamed from: ًًًٌٌٍٍِِْْٕٖٕٖٕٜٖٜٟٖٚٗٛ٘ٝٝٔٚٗٝٞٛ٘ٛٞٞٓ٘ٗ  reason: not valid java name and contains not printable characters */
                private static String m989(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 47062));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 5566));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 55009));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًًًٌٌٍَُِِِِّّْٖٜٖٖٖٕٜٕٖٗٓٙٔٞٙٙٞٛٞٓٛٞٗ  reason: not valid java name and contains not printable characters */
                private static int m990(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ 1570426937;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTLandingPageActivity.this.f1621c == null) {
                        return;
                    }
                    if (TTLandingPageActivity.this.f1621c.canGoBack()) {
                        TTLandingPageActivity.this.f1621c.goBack();
                    } else if (TTLandingPageActivity.this.e()) {
                        TTLandingPageActivity.this.onBackPressed();
                    } else {
                        TTLandingPageActivity.this.finish();
                    }
                }
            });
        }
        this.f1623e = (ImageView) findViewById(z.e(this, m977("쟆飉橞ﾋ쟛飉橭ﾚ쟐飜橳ﾠ쟑飑橮ﾌ쟗").intern()));
        ImageView imageView2 = this.f1623e;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.7
                /* renamed from: ًًًٌٌٍٍَُُُِِّّْْْٜٕٜٟٖٟٖٜٜٕٙٓٞٚ٘ٗٔٚٓٙ٘ٙ  reason: not valid java name and contains not printable characters */
                private static String m991(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 56087));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 47395));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 9945));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًٌٍَُُُِّّّْْْٜٜٖٜٟٟٕٖٓٔٙٓٙٛٛٞٚٓ٘ٚٓٙ٘ٗ  reason: not valid java name and contains not printable characters */
                private static int m992(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ (-930944093);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
        }
        this.f1624f = (TextView) findViewById(z.e(this, m977("쟆飉橞ﾋ쟛飉橭ﾚ쟐飜橳ﾠ쟆飔橵ﾓ쟗").intern()));
        this.m = (ProgressBar) findViewById(z.e(this, m977("쟆飉橞ﾝ쟀飒橶ﾌ쟗飏橞ﾏ쟀飒橦ﾍ쟗风橲").intern()));
    }

    private void d() {
        this.p = new w(this);
        this.p.a(this.f1621c).a(this.s).a(this.n).b(this.o).a(this.q).c(af.g(this.s)).a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        return !TextUtils.isEmpty(this.t) && this.t.contains(m977("쟭飢橭ﾊ쟐飜橯ﾠ쟁飙橪").intern());
    }

    private void f() {
        if (this.s != null) {
            JSONArray b2 = b(this.t);
            int d2 = af.d(this.o);
            int c2 = af.c(this.o);
            o<com.bytedance.sdk.openadsdk.c.a> f2 = n.f();
            if (b2 != null && f2 != null && d2 > 0 && c2 > 0) {
                l lVar = new l();
                lVar.f2091d = b2;
                AdSlot g2 = this.s.g();
                if (g2 != null) {
                    g2.setAdCount(6);
                    f2.a(g2, lVar, c2, new o.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.8
                        /* renamed from: ًًًٌٌٌٌٍٍَُّْْْْْٖٜٖٕٖٕٗٝٚٞٚٝ٘ٓ٘ٚٗ٘ٗ٘ٛٞٝ  reason: not valid java name and contains not printable characters */
                        private static int m993(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ (-1217555348);
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        /* renamed from: ًًٌٌٍٍٍَُِّّّّْْْٟٕٜٖٜٖٛٝٝ٘ٚ٘ٝٝٞٚٗٛٙٚٔٔٞ  reason: not valid java name and contains not printable characters */
                        private static String m994(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 32637));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 37274));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 25551));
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
                            TTLandingPageActivity.this.a(0);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.o.b
                        public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                            if (aVar != null) {
                                try {
                                    TTLandingPageActivity.this.u.set(false);
                                    TTLandingPageActivity.this.p.b(new JSONObject(aVar.d()));
                                } catch (Exception unused) {
                                    TTLandingPageActivity.this.a(0);
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    private void a() {
        k kVar = this.s;
        if (kVar != null && kVar.v() == 4) {
            this.f1629k.setVisibility(0);
            this.l = (Button) findViewById(z.e(this, m977("쟆飉橞ﾝ쟀飒橶ﾌ쟗飏橞ﾛ쟝飊橯ﾓ쟝飜橥ﾠ쟐飉橯").intern()));
            if (this.l != null) {
                a(b());
                if (this.w == null) {
                    this.w = com.bytedance.sdk.openadsdk.downloadnew.a.a(this, this.s, TextUtils.isEmpty(this.r) ? af.a(this.q) : this.r);
                    this.w.a(this.z, false);
                }
                this.w.a(this);
                com.bytedance.sdk.openadsdk.core.a.a aVar = new com.bytedance.sdk.openadsdk.core.a.a(this, this.s, this.r, this.q);
                aVar.a(false);
                this.l.setOnClickListener(aVar);
                this.l.setOnTouchListener(aVar);
                aVar.a(this.w);
            }
        }
    }

    private JSONArray b(String str) {
        int i2;
        JSONArray jSONArray = this.v;
        if (jSONArray != null && jSONArray.length() > 0) {
            return this.v;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int indexOf = str.indexOf(m977("잍飔橥ￂ").intern());
        int indexOf2 = str.indexOf(m977("잔").intern());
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
        if (!TextUtils.isEmpty(str) && (button = this.l) != null) {
            button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.5
                /* renamed from: ًٌٌٌٌٌٍَُُُُُِِِّْْٕٟٕٙٓٙٞٓٓٔ٘ٓٚٝٛ٘ٔٗ٘ٚٓ  reason: not valid java name and contains not printable characters */
                private static String m987(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 36891));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 36350));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 36097));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًًٌٌٌٍٍَََُِْٕٜٜٕٜٖٛٓٚٚ٘ٞٔٔٞٓٛ٘ٗٛٓٙٚٙٝ  reason: not valid java name and contains not printable characters */
                private static int m988(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-113046364);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (TTLandingPageActivity.this.l != null && !TTLandingPageActivity.this.isFinishing()) {
                        TTLandingPageActivity.this.l.setText(str);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        if (this.f1623e != null && e()) {
            ag.a(this.f1623e, i2);
        }
    }

    private void a(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m977("쟛风橃ﾞ쟑飖橈ﾑ쟆飘橳ﾜ쟗飍橵").intern(), z);
            this.p.a(m977("쟆飘橬ﾞ쟛飢橣ﾞ쟑飖橞ﾚ쟄飘橯ﾋ").intern(), jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.d.d
    public void a(boolean z, JSONArray jSONArray) {
        if (z && jSONArray != null && jSONArray.length() > 0) {
            this.v = jSONArray;
            f();
        }
    }
}
