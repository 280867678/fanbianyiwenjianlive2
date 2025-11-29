package com.bytedance.sdk.openadsdk.core.nativeexpress;

import a.b.a.g0;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.core.ac;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.e.j;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.m;
import com.bytedance.sdk.openadsdk.core.e.p;
import com.bytedance.sdk.openadsdk.core.fullrewardexpress.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.core.widget.webview.a.f;
import com.bytedance.sdk.openadsdk.core.widget.webview.b;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.f.a.d;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class NativeExpressView extends FrameLayout implements f, ai.a {

    /* renamed from: a  reason: collision with root package name */
    private ai f2319a;

    /* renamed from: b  reason: collision with root package name */
    private TTAdDislike f2320b;

    /* renamed from: c  reason: collision with root package name */
    private TTDislikeDialogAbstract f2321c;

    /* renamed from: d  reason: collision with root package name */
    private String f2322d;

    /* renamed from: f  reason: collision with root package name */
    protected final Context f2324f;

    /* renamed from: g  reason: collision with root package name */
    protected SSWebView f2325g;

    /* renamed from: h  reason: collision with root package name */
    protected w f2326h;

    /* renamed from: i  reason: collision with root package name */
    protected String f2327i;

    /* renamed from: j  reason: collision with root package name */
    protected AdSlot f2328j;

    /* renamed from: k  reason: collision with root package name */
    protected k f2329k;
    protected TTNativeExpressAd.ExpressVideoAdListener l;
    protected FrameLayout m;
    private String n;
    private int o;
    private int p;
    private TTNativeExpressAd.ExpressAdInteractionListener q;
    private b r;
    private c s;

    /* renamed from: e  reason: collision with root package name */
    protected final AtomicBoolean f2323e = new AtomicBoolean(false);
    private final Map<String, a> t = Collections.synchronizedMap(new HashMap());
    private final AtomicBoolean u = new AtomicBoolean(true);
    private String v = null;
    private String w = m1470("ₘﭥቔﾛ\u20c1ﭽልￓ\u20c1דּቍﾓ₪ﬣሟￅ⃓ﭫሟﾋ₊דּቑﾚ\u20c1ﭽሟ\uffdd\u20cfﭥ\u1259ﾞₗﬦሟￅₘﭥቔﾛ\u20c1ﭽሟﾍ₌ﬨ\u1249\uffdd\u20cfﭥ\u1249ﾆₓﬢሟￅ\u20c1בּቘﾌₐﬢቑ\uffdd\u20cfﭥቋﾞ\u208fגּቘﾌ\u20c1ﭽቆ\uffddₔאַ\u1259ﾋ₋\ufb0aቒﾛ₆ﭥሇ\uffdd₅אַቅﾚ₇ﭥሑ\uffddₔאַ\u1259ﾋ₋ﭥሇￌ⃑ﭷሑ\uffdd₋ﬢቔﾘ₋דּሟￅ⃐ﭵልﾂ\u20cfﭥ\u125eﾗ₊שׂ\u1259ﾍ₆﬩ሟￅ₸\ufb1cቆ\uffddₗמּቍﾚ\u20c1ﭽሟﾋ₆\ufb3f\u1249\uffdd\u20cfﭥቋﾞ\u208fגּቘﾌ\u20c1ﭽቆ\uffdd₅ﬨቓﾋ₰אַቇﾚ\u20c1ﭽሌￆ\u20cfﭥቛﾐ₍דּቪﾚ₊ﬠቕﾋ\u20c1ﭽለￏ⃓ﭫሟﾜ₌שׂቒﾍ\u20c1ﭽሟￜ⃑ﭵሏￍ⃑ﭵሟￓ\u20c1שׂቔﾑ₆\ufb0fቘﾖ₄אָ\u1249\uffdd⃙ﭶሓￌ\u20cfﭥ\u1259ﾞₗﬦሟￅ\u20c1דּቔﾋ\u208fﬢሟﾂ\u209e\ufb1aሑﾤₘﭥ\u1249ﾆₓﬢሟￅ\u20c1דּቘﾇₗﭥሑ\uffddₕﬦቑﾊ₆הּሟￅₘﭥቛﾐ₍דּቮﾖₙﬢሟￅ⃒ﭲሑ\uffdd₅ﬨቓﾋ₴ﬢቔﾘ₋דּሟￅ⃖ﭷልￓ\u20c1ﬤቒﾓ₌וּሟￅ\u20c1ﭤሄￆ⃚ﭾሄￆ\u20c1ﭫሟﾓ₊﬩ቘﾷ₆אַቚﾗₗﭥሇￎ\u20cfﭥ\u1259ﾞₗﬦሟￅ\u20c1הּቈﾝₗאַ\u1249ﾓ₆ﭥቀﾂ\u20beﭫቦﾄ\u20c1דּቄﾏ₆ﭥሇ\uffdd₊שׁቜﾘ₆ﭥሑ\uffddₕﬦቑﾊ₆הּሟￅₘךּሑ\uffdd₀אָቔﾓ₇וּቘﾑ\u20c1ﭽቦﾢ\u209e\ufb1aሑﾤₘﭥ\u1249ﾆₓﬢሟￅ\u20c1בּቘﾌₐﬢቑ\uffdd\u20cfﭥቋﾞ\u208fגּቘﾌ\u20c1ﭽቆ\uffdd₋ﬢቔﾘ₋דּሟￅ⃗ﭷሑ\uffddₓﬦ\u1259ﾛ₊﬩ቚﾫ₌\ufb37ሟￅ⃒ﭷሑ\uffddₓﬦ\u1259ﾛ₊﬩ቚﾭ₊ﬠቕﾋ\u20c1ﭽሌￊ\u20cfﭥቍﾞ₇ﬣቔﾑ₄ﬅቒﾋₗﬨቐ\uffdd⃙ﭶልￓ\u20c1\ufb37ቜﾛ₇אַቓﾘ₯ﬢቛﾋ\u20c1ﭽሌￊ\u209eﭫሟﾜ₋אַቑﾛₑﬢቓ\uffdd⃙\ufb1cቦﾄ\u20c1דּቄﾏ₆ﭥሇ\uffdd\u208fﬨቚﾐ\u20c1ﭫሟﾉ₂שׂቈﾚₐﭥሇﾄ\u209eךּሑﾄ\u20c1דּቄﾏ₆ﭥሇ\uffddₗﬢቅﾋ\u20c1ﭫሟﾉ₂שׂቈﾚₐﭥሇﾄ\u20c1אּቔﾛₗאָተﾐ₇ﬢሟￅ\u20c1ﬦቈﾋ₌ﭥሑ\uffddₓﬦ\u1259ﾛ₊﬩ቚﾫ₌\ufb37ሟￅ⃐ﭫሟﾏ₂ﬣ\u1259ﾖ₍ﬠቯﾖ₄אָ\u1249\uffdd⃙ﭷሑ\uffddₓﬦ\u1259ﾛ₊﬩ቚﾽ₌דּ\u1249ﾐ₎ﭥሇￌ\u20cfﭥቍﾞ₇ﬣቔﾑ₄\ufb0bቘﾙₗﭥሇ\uffc9\u20cfﭥቛﾐ₍דּቮﾖₙﬢሟￅ⃒ﭵሑ\uffdd₀ﬨቑﾐₑﭥሇ\uffdd\u20c0ﭾሄￆ⃚ﭾሄ\uffdd\u20cfﭥቑﾖ₍ﬢትﾚ₊ﬠቕﾋ\u20c1ﭽሌￓ\u20c1ﬣቜﾋ₂ﭥሇ\uffddₐﬨቈﾍ₀ﬢሟﾂ\u209eﭫቆ\uffddₗמּቍﾚ\u20c1ﭽሟﾋ₆\ufb3f\u1249\uffdd\u20cfﭥቋﾞ\u208fגּቘﾌ\u20c1ﭽቆ\uffddₔאַ\u1259ﾋ₋\ufb0aቒﾛ₆ﭥሇ\uffdd₂גּ\u1249ﾐ\u20c1ﭫሟﾏ₂ﬣ\u1259ﾖ₍ﬠቩﾐₓﭥሇￌ\u20cfﭥቍﾞ₇ﬣቔﾑ₄ﬕቔﾘ₋דּሟￅ⃓ﭫሟﾏ₂ﬣ\u1259ﾖ₍ﬠቿﾐₗדּቒﾒ\u20c1ﭽሎￓ\u20c1\ufb37ቜﾛ₇אַቓﾘ₯ﬢቛﾋ\u20c1ﭽሌￏ\u20cfﭥቛﾐ₍דּቮﾖₙﬢሟￅ⃒ﭵሑ\uffdd₀ﬨቑﾐₑﭥሇ\uffdd\u20c0ﭾሄￆ⃚ﭾሄ\uffdd\u20cfﭥቑﾖ₍ﬢትﾚ₊ﬠቕﾋ\u20c1ﭽሌￓ\u20c1ﬣቜﾋ₂ﭥሇ\uffddₗאַቐﾚ\u20c1ךּቀￓₘﭥ\u1249ﾆₓﬢሟￅ\u20c1ﬢቐﾏₗמּሟￓ\u20c1בּቜﾓₖﬢ\u124e\uffdd⃙לּሟﾗ₆אַቚﾗₗﭥሇￎ⃛ךּቀￓₘﭥ\u1249ﾆₓﬢሟￅ\u20c1ﬣቔﾌ\u208fאַቖﾚ\u20c1ﭫሟﾉ₂שׂቈﾚₐﭥሇﾄ\u209eךּበﾢ\u209e\ufb1aበﾂ\u209e").intern();

    public NativeExpressView(@g0 Context context, k kVar, AdSlot adSlot, String str) {
        super(context);
        this.f2327i = m1470("₆שׁ\u125fﾚ₇ﬢ\u1259ﾠ₂ﬣ").intern();
        this.f2327i = str;
        this.f2324f = context;
        this.f2329k = kVar;
        this.f2328j = adSlot;
        a();
    }

    private void c() {
        this.f2322d = this.f2329k.G();
        this.n = this.f2329k.J();
        this.p = 2754;
        this.o = af.a(this.f2327i);
        this.v = this.f2328j.getCodeId();
    }

    private void d() {
        a(this.f2325g);
        this.f2325g.setWebViewClient(new d(this.f2324f, this.f2326h, this.f2329k));
        this.f2325g.setWebChromeClient(new b(this.f2326h, null));
        this.f2325g.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.1
            /* renamed from: ًََُُُِِّّْْْْْٟٟٖٖٜٜٜٜٚٛٛٛٗٙٞٚٛٗٗ٘٘ٞٛ٘ٙ  reason: not valid java name and contains not printable characters */
            private static int m1471(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-355310450);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٍََِِّّّّْٜٕٟٕٖٖٜٖٟٕٝٔٗٙٝٓٙٙٝٔٛٛٗٛٓ٘  reason: not valid java name and contains not printable characters */
            private static String m1472(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 11530));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 23621));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 11827));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                if (NativeExpressView.this.t.containsKey(str)) {
                    a aVar = (a) NativeExpressView.this.t.get(str);
                    if (aVar != null) {
                        aVar.f();
                        return;
                    }
                    return;
                }
                k kVar = NativeExpressView.this.f2329k;
                String str5 = null;
                if (!(kVar == null || kVar.w() == null)) {
                    str5 = NativeExpressView.this.f2329k.w().a();
                }
                a a2 = com.bytedance.sdk.openadsdk.downloadnew.a.a(NativeExpressView.this.f2324f, str, str5);
                NativeExpressView.this.t.put(str, a2);
                a2.f();
            }
        });
    }

    private boolean e() {
        k kVar = this.f2329k;
        return (kVar == null || kVar.r() == null || TextUtils.isEmpty(this.f2329k.r().e())) ? false : true;
    }

    private void f() {
        this.u.getAndSet(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int getAdSlotType() {
        char c2;
        String str = this.f2327i;
        switch (str.hashCode()) {
            case -1364000502:
                if (str.equals(m1470("ₑﬢቊﾞₑﬣቘﾛ\u20bcבּቔﾛ₆ﬨ").intern())) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -764631662:
                if (str.equals(m1470("₅גּቑﾓₐﬤ\u124fﾚ₆﬩ቢﾖ₍דּቘﾍₐדּቔﾋ₊ﬦቑﾠ₂ﬣ").intern())) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -712491894:
                if (str.equals(m1470("₆שׁ\u125fﾚ₇ﬢ\u1259ﾠ₂ﬣ").intern())) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 1912999166:
                if (str.equals(m1470("₇וּቜﾈ\u20bcﬦ\u1259").intern())) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            return 5;
        }
        if (c2 == 1) {
            return 9;
        }
        if (c2 != 2) {
            return c2 != 3 ? 5 : 8;
        }
        return 7;
    }

    private JSONObject getCreativeJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1470("₁גּ\u1249ﾋ₌﬩ቢﾋ₆\ufb3f\u1249").intern(), this.f2329k.F());
            if (this.f2329k.w() != null) {
                jSONObject.put(m1470("₊ﬤቒﾑ").intern(), this.f2329k.w().a());
            }
            JSONArray jSONArray = new JSONArray();
            if (this.f2329k.z() != null) {
                for (int i2 = 0; i2 < this.f2329k.z().size(); i2++) {
                    j jVar = this.f2329k.z().get(i2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(m1470("₋ﬢቔﾘ₋דּ").intern(), jVar.c());
                    jSONObject2.put(m1470("ₔאַ\u1259ﾋ₋").intern(), jVar.b());
                    jSONObject2.put(m1470("ₖוּቑ").intern(), jVar.a());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put(m1470("₊שׁቜﾘ₆").intern(), jSONArray);
            jSONObject.put(m1470("₊שׁቜﾘ₆\ufb18ቐﾐ₇ﬢ").intern(), this.f2329k.K());
            jSONObject.put(m1470("₊﬩\u1249ﾚₑﬦ\u125eﾋ₊ﬨቓﾠₗמּቍﾚ").intern(), this.f2329k.v());
            jSONObject.put(m1470("ₗאַ\u1249ﾓ₆").intern(), this.f2329k.D());
            jSONObject.put(m1470("₇ﬢ\u124eﾜₑאַቍﾋ₊ﬨቓ").intern(), this.f2329k.E());
            jSONObject.put(m1470("ₐﬨቈﾍ₀ﬢ").intern(), this.f2329k.u());
            if (this.f2329k.H() != null) {
                jSONObject.put(m1470("₀ﬨቐﾒ₆﬩\u1249ﾠ₍גּቐ").intern(), this.f2329k.H().f());
                jSONObject.put(m1470("ₐﬤቒﾍ₆").intern(), this.f2329k.H().e());
                jSONObject.put(m1470("₂\ufb37ቍﾠₐאַቇﾚ").intern(), this.f2329k.H().g());
                jSONObject.put(m1470("₂\ufb37ቍ").intern(), this.f2329k.H().h());
            }
            if (this.f2329k.t() != null) {
                jSONObject.put(m1470("ₕאַ\u1259ﾚ₌").intern(), this.f2329k.t().k());
            }
            if (this.f2329k.r() != null) {
                jSONObject.put(m1470("₇מּቓﾞ₎אַ\u125eﾠ₀וּቘﾞₗאַቋﾚ").intern(), this.f2329k.r().g());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONObject getTemplateInfo() {
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1470("ₓשׂቜﾋ₅ﬨ\u124fﾒ").intern(), m1470("₂﬩\u1259ﾍ₌אַ\u1259").intern());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(m1470("ₔאַ\u1259ﾋ₋").intern(), this.f2328j.getExpressViewAcceptedWidth());
            jSONObject2.put(m1470("₋ﬢቔﾘ₋דּ").intern(), this.f2328j.getExpressViewAcceptedHeight());
            if (this instanceof FullRewardExpressView) {
                jSONObject2.put(m1470("₊הּቱﾞ₍ﬣ\u124eﾜ₂\ufb37ቘ").intern(), true);
            }
            jSONObject.put(m1470("₢ﬣቮﾖₙﬢ").intern(), jSONObject2);
            jSONObject.put(m1470("₀וּቘﾞₗאַቋﾚ").intern(), getCreativeJson());
            if (this.f2329k.r() != null) {
                str2 = this.f2329k.r().e();
                str = this.f2329k.r().f();
            } else {
                str2 = null;
                str = null;
            }
            if (!TextUtils.isEmpty(str2)) {
                this.w = str2;
            } else if (com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b(this.f2329k) != null) {
                this.w = com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b(this.f2329k).e();
            }
            jSONObject.put(m1470("ₗﬢቐﾏ\u208fﬦ\u1249ﾚ\u20bcﬗቑﾊ₄אַቓ").intern(), this.w);
            jSONObject.put(m1470("₇אַቛﾙ\u20bcדּቘﾒₓשׂቜﾋ₆\ufb18ቭﾓₖﬠቔﾑ").intern(), str);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private void j() {
    }

    private void k() {
        String intern = m1470("₭ﬦ\u1249ﾖₕﬢቸﾇₓוּቘﾌₐ\ufb11ቔﾚₔ").intern();
        ai aiVar = this.f2319a;
        if (aiVar != null && aiVar.getLooper() != null && this.f2319a.getLooper() != Looper.getMainLooper()) {
            try {
                s.b(intern, m1470("₎ﬕቘﾑ₇ﬢ\u124fﾫ₊שׁቘﾰₖדּትﾞ₍ﬣቑﾚₑﭧቒﾑ₯ﬨቒﾏ₆וּቬﾊ₊דּሓ\uffd1\u20cdﭩሓ\uffd1\u20cdﭩሓ\uffd1\u20cdﭩ").intern());
                this.f2319a.getLooper().quit();
            } catch (Throwable th) {
                s.a(intern, m1470("₎ﬕቘﾑ₇ﬢ\u124fﾫ₊שׁቘﾰₖדּትﾞ₍ﬣቑﾚₑﭧቒﾑ₯ﬨቒﾏ₆וּቬﾊ₊דּምﾚₑוּቒﾍ⃙ﭧ").intern(), th);
            }
        }
    }

    /* renamed from: ًٌٍٍٍَََُِِِّّْٟٜٟٜٓٝٙٓٔٙٝٔٗٚٔٓٚٓ٘ٔٗٚٗٛٝ  reason: not valid java name and contains not printable characters */
    private static int m1469(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 797149332;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍٍََُّّْْْٟٜٟٟٕٕٖٟٟٗٔٛٝٞٓٓٛٗٓٙٙٞٞ٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m1470(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8419));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64327));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4669));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
        this.f2326h = new w(this.f2324f);
        this.f2326h.a(this.f2325g).a(this.f2329k).a(this.f2322d).b(this.n).a(this.o).c(af.g(this.f2329k)).a(this).a(getTemplateInfo());
    }

    public void g() {
        this.f2319a.sendEmptyMessageDelayed(1, 5000L);
        if (!com.bytedance.sdk.openadsdk.core.widget.webview.a.a.f()) {
            a(false, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 102);
            return;
        }
        p b2 = com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b(this.f2329k);
        if (b2 != null || e()) {
            String str = null;
            if (b2 != null) {
                str = b2.f();
            }
            if (e() && !TextUtils.isEmpty(this.f2329k.r().a())) {
                str = this.f2329k.r().a();
            }
            if (f.b(str)) {
                a(false, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 103);
                return;
            }
            if (this.f2325g == null) {
                this.f2325g = new SSWebView(this.f2324f);
                this.f2325g.setBackgroundColor(0);
                addView(this.f2325g, new FrameLayout.LayoutParams(-1, -1));
                b();
                d();
            }
            this.f2325g.loadUrl(com.bytedance.sdk.openadsdk.core.widget.webview.a.a.e().c());
            return;
        }
        a(false, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 103);
    }

    public WebView getWebView() {
        return this.f2325g;
    }

    public void h() {
        SSWebView sSWebView = this.f2325g;
        if (sSWebView != null) {
            sSWebView.resumeTimers();
        }
    }

    public void i() {
        try {
            if (this.f2325g != null) {
                ac.a(this.f2324f, this.f2325g);
                ac.a(this.f2325g);
                this.f2325g = null;
            }
            this.f2326h = null;
            this.f2320b = null;
            this.f2321c = null;
            this.f2328j = null;
            this.f2329k = null;
            this.q = null;
            this.r = null;
            this.s = null;
            this.t.clear();
            this.l = null;
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            k();
        } catch (Throwable th) {
            s.c(m1470("₭ﬦ\u1249ﾖₕﬢቸﾇₓוּቘﾌₐ\ufb11ቔﾚₔ").intern(), m1470("₇ﬢ\u1249ﾞ₀אָምﾚₑוּቒﾍ").intern(), th);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        f();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        f();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        j();
    }

    public void setClickCreativeListener(b bVar) {
        this.r = bVar;
    }

    public void setClickListener(c cVar) {
        this.s = cVar;
    }

    public void setDislike(TTAdDislike tTAdDislike) {
        this.f2320b = tTAdDislike;
    }

    public void setExpressInteractionListener(TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener) {
        this.q = expressAdInteractionListener;
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        this.f2321c = tTDislikeDialogAbstract;
    }

    public void setVideoAdListener(TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener) {
        this.l = expressVideoAdListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
        try {
            HandlerThread handlerThread = new HandlerThread(m1470("ₗדּሐﾚₛ\ufb37\u124fﾚₐהּሐﾍ₆﬩\u1259ﾚₑ").intern());
            handlerThread.start();
            this.f2319a = new ai(handlerThread.getLooper(), this);
        } catch (Throwable unused) {
            this.f2319a = new ai(Looper.getMainLooper(), this);
        }
        setBackgroundColor(0);
        this.f2325g = new SSWebView(this.f2324f);
        this.f2325g.setBackgroundColor(0);
        addView(this.f2325g, new FrameLayout.LayoutParams(-1, -1));
        c();
        b();
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z, float f2, float f3, int i2) {
        if (z) {
            TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener = this.q;
            if (expressAdInteractionListener != null) {
                expressAdInteractionListener.onRenderSuccess(this, f2, f3);
                return;
            }
            return;
        }
        TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener2 = this.q;
        if (expressAdInteractionListener2 != null) {
            expressAdInteractionListener2.onRenderFail(this, g.a(i2), i2);
        }
        a(i2);
    }

    private void a(SSWebView sSWebView) {
        if (sSWebView != null) {
            try {
                com.bytedance.sdk.openadsdk.core.widget.webview.a.a(this.f2324f).a(true).a(sSWebView);
                sSWebView.setVerticalScrollBarEnabled(false);
                sSWebView.setHorizontalScrollBarEnabled(false);
                sSWebView.clearCache(true);
                sSWebView.clearHistory();
                WebSettings settings = sSWebView.getSettings();
                settings.setUserAgentString(com.bytedance.sdk.openadsdk.utils.p.a(sSWebView, this.p));
                if (Build.VERSION.SDK_INT >= 21) {
                    settings.setMixedContentMode(0);
                }
                settings.setJavaScriptEnabled(true);
                settings.setJavaScriptCanOpenWindowsAutomatically(true);
                settings.setCacheMode(2);
                settings.setDomStorageEnabled(true);
                settings.setDatabaseEnabled(true);
                settings.setAppCacheEnabled(true);
                settings.setAllowFileAccess(true);
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
                settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
                settings.setUseWideViewPort(true);
            } catch (Exception e2) {
                s.e(m1470("₭ﬦ\u1249ﾖₕﬢቸﾇₓוּቘﾌₐ\ufb11ቔﾚₔ").intern(), e2.toString());
            }
        }
    }

    public void a(m mVar) {
        if (mVar == null) {
            a(false, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 105);
        } else if (mVar.a()) {
            double b2 = mVar.b();
            double c2 = mVar.c();
            float f2 = (float) b2;
            int a2 = (int) ag.a(this.f2324f, f2);
            float f3 = (float) c2;
            int a3 = (int) ag.a(this.f2324f, f3);
            String intern = m1470("₦\ufb3fቍﾍ₆הּ\u124eﾩ₊ﬢቊ").intern();
            s.e(intern, m1470("ₔאַ\u1259ﾋ₋ﭽ").intern() + a2);
            s.e(intern, m1470("₋ﬢቔﾘ₋דּሇ").intern() + a3);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f2325g.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(a2, a3);
            }
            layoutParams.width = a2;
            layoutParams.height = a3;
            this.f2325g.setLayoutParams(layoutParams);
            a(true, f2, f3, 0);
        } else {
            a(false, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, mVar.h());
        }
    }

    public void a(int i2, i iVar) {
        if (i2 != -1 && iVar != null) {
            int i3 = iVar.f2047a;
            int i4 = iVar.f2048b;
            int i5 = iVar.f2049c;
            int i6 = iVar.f2050d;
            if (i2 == 1) {
                FrameLayout frameLayout = this.m;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0));
                }
                c cVar = this.s;
                if (cVar != null) {
                    cVar.a(iVar);
                    this.s.a(this, i3, i4, i5, i6);
                }
                TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener = this.q;
                if (expressAdInteractionListener != null) {
                    expressAdInteractionListener.onAdClicked(this, this.f2329k.v());
                }
            } else if (i2 == 2) {
                b bVar = this.r;
                if (bVar != null) {
                    bVar.a(iVar);
                    this.r.a(this, i3, i4, i5, i6);
                }
                TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener2 = this.q;
                if (expressAdInteractionListener2 != null) {
                    expressAdInteractionListener2.onAdClicked(this, this.f2329k.v());
                }
            } else if (i2 == 3) {
                TTDislikeDialogAbstract tTDislikeDialogAbstract = this.f2321c;
                if (tTDislikeDialogAbstract != null) {
                    tTDislikeDialogAbstract.show();
                    return;
                }
                TTAdDislike tTAdDislike = this.f2320b;
                if (tTAdDislike != null) {
                    tTAdDislike.showDislikeDialog();
                }
            } else if (i2 == 4) {
                FrameLayout frameLayout2 = this.m;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0));
                }
                c cVar2 = this.s;
                if (cVar2 != null) {
                    cVar2.a(iVar);
                    this.s.a(this, i3, i4, i5, i6);
                }
                TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener3 = this.q;
                if (expressAdInteractionListener3 != null) {
                    expressAdInteractionListener3.onAdClicked(this, this.f2329k.v());
                }
            }
        }
    }

    private void a(int i2) {
        com.bytedance.sdk.openadsdk.f.a.a().h(d.b().a(getAdSlotType()).c(this.v).f(af.h(this.n)).b(i2).g(g.a(i2)));
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        if (message.what == 1) {
            this.f2319a.removeCallbacksAndMessages(null);
            a(false, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 107);
        }
    }

    protected void a(final boolean z, final float f2, final float f3, final int i2) {
        if (!this.f2323e.getAndSet(true)) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                b(z, f2, f3, i2);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.2
                    /* renamed from: ًًٌٍٍٍٍٍََُُِِِِّّّْْٖٕٕٟٕٕٟ٘٘ٗٚٓٙٔٞٝٚ٘ٚ  reason: not valid java name and contains not printable characters */
                    private static String m1473(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i3 = 0; i3 < charArray.length; i3++) {
                            switch (i3 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i3] ^ 58576));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i3] ^ 859));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i3] ^ 1541));
                                    break;
                                default:
                                    sb.append((char) (charArray[i3] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًًًًٌٍٍََِّّّْْْْْٟٖٜٜٖٕٜٜٓٞٔٛ٘ٔٝٞٛٝٛٚ٘  reason: not valid java name and contains not printable characters */
                    private static int m1474(int i3) {
                        int[] iArr = new int[4];
                        iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i3 & ISdkLite.REGION_UNSET;
                        for (int i4 = 0; i4 < iArr.length; i4++) {
                            iArr[i4] = iArr[i4] ^ (-1446164599);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        NativeExpressView.this.b(z, f2, f3, i2);
                    }
                });
            }
            k();
        }
    }
}
