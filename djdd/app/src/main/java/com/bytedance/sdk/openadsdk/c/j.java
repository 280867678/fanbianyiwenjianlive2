package com.bytedance.sdk.openadsdk.c;

import a.b.a.l0;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.e.c;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.i.l;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.widget.webview.a.e;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LandingPageLog.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: f  reason: collision with root package name */
    private String f1733f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f1734g;

    /* renamed from: h  reason: collision with root package name */
    private final k f1735h;
    private WebView p;

    /* renamed from: a  reason: collision with root package name */
    private int f1728a = 1;

    /* renamed from: b  reason: collision with root package name */
    private boolean f1729b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f1730c = false;

    /* renamed from: d  reason: collision with root package name */
    private boolean f1731d = false;

    /* renamed from: e  reason: collision with root package name */
    private int f1732e = -1;

    /* renamed from: i  reason: collision with root package name */
    private String f1736i = m1114("荭蹢嵮ﾛ荨蹭嵧ﾏ荠蹤嵥").intern();

    /* renamed from: j  reason: collision with root package name */
    private long f1737j = 0;

    /* renamed from: k  reason: collision with root package name */
    private long f1738k = 0;
    private long l = 0;
    private long m = 0;
    private boolean n = false;
    private AtomicInteger o = new AtomicInteger(0);
    private boolean q = false;
    private AtomicInteger r = new AtomicInteger(0);
    private String u = "";
    private List<c> s = new ArrayList();
    private ConcurrentHashMap<String, c> t = new ConcurrentHashMap<>();

    /* compiled from: LandingPageLog.java */
    /* renamed from: com.bytedance.sdk.openadsdk.c.j$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ًًٌٌٍَُُِِِّّٕٕٜٖٟٜٖٕٟٙٓٛٓٞٗ٘ٞٗٝٝٓٔٞٚٛٝٚ  reason: not valid java name and contains not printable characters */
        private static String m1115(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 43259));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60483));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 50863));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍَُُِِّّّٕٜٕٟٜٖٖٝٚٓٛٛٓٗٗ٘ٙ٘ٞ٘ٞٗ٘ٛٛٞٛٙٙ  reason: not valid java name and contains not printable characters */
        private static int m1116(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-6845805);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: LandingPageLog.java */
    /* loaded from: classes.dex */
    private class a {
        private a() {
        }

        /* renamed from: ًًًًٌٌٌََِِّّْْٖٕٕٟٕٕٖٖٟٟٚٞٚٓٛٝٗٔٝٙ٘ٙٚ٘ٗ  reason: not valid java name and contains not printable characters */
        private static int m1117(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1895526683;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍَََِّّّْٟٟٟٕٖٖٖٟٜٟٚٔٝٞٚٞٛٛٓٛٛٗٙٞٛٞ  reason: not valid java name and contains not printable characters */
        private static String m1118(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35146));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47496));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61697));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @JavascriptInterface
        public String getUrl() {
            return j.this.u;
        }

        @JavascriptInterface
        public void readHtml(String str, String str2) {
            c cVar;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (j.this.t == null) {
                    j.this.t = new ConcurrentHashMap();
                }
                if (j.this.t.containsKey(str)) {
                    cVar = (c) j.this.t.get(str);
                } else {
                    c cVar2 = new c();
                    j.this.t.put(str, cVar2);
                    cVar2.a(str);
                    cVar = cVar2;
                }
                cVar.b(str2);
                if (j.this.s == null) {
                    j.this.s = new ArrayList();
                }
                j.this.s.add(cVar);
            }
        }

        @JavascriptInterface
        public void readPercent(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(m1118("褧맭\uf160ﾌ褿맺\uf164\uffdf褢맭\uf168ﾘ褢맼\uf13b\uffdf").intern());
            int i2 = 0;
            sb.append(j.this.p == null ? 0 : j.this.p.getMeasuredHeight());
            String sb2 = sb.toString();
            String intern = m1118("褆맩\uf16fﾛ褣맦\uf166ﾯ褫맯\uf164ﾳ褥맯").intern();
            s.b(intern, sb2);
            s.b(intern, m1118("褸맭\uf160ﾛ襪맸\uf164ﾍ褩맭\uf16fﾋ襰릨").intern() + String.valueOf(str));
            try {
                int intValue = Float.valueOf(str).intValue();
                if (intValue > 100) {
                    i2 = 100;
                } else if (intValue >= 0) {
                    i2 = intValue;
                }
            } catch (Throwable unused) {
            }
            j.this.o.set(i2);
        }

        /* synthetic */ a(j jVar, AnonymousClass1 r2) {
            this();
        }
    }

    public j(Context context, k kVar, WebView webView) {
        this.f1734g = context;
        this.f1735h = kVar;
        this.p = webView;
        if (Build.VERSION.SDK_INT >= 19) {
            this.p.addJavascriptInterface(new a(this, null), m1114("荋蹐嵟ﾳ荀蹍嵄ﾶ荏蹄嵟ﾯ荀蹄嵅ﾠ荍蹌嵇ﾠ荎蹁嵊").intern());
        }
    }

    /* renamed from: ٌٌٌٍَََََُِِّّّّّْْٟٜٕٜٖٞٔٗٛٔٓ٘ٙٓٗٔٚٛٞ٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m1113(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-758625785);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًََِِِّّّّْٖٖٖٕٖٕٕٜ٘ٚٔٓ٘ٙٔٙٝٞٙٙ٘ٝٝٓٚٚٚٞٞ  reason: not valid java name and contains not printable characters */
    private static String m1114(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33537));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36355));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23808));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private void d() {
        List<c> list = this.s;
        if (list != null && list.size() != 0) {
            if (!n.h().r() || u.c(n.a()) == 4) {
                com.bytedance.sdk.openadsdk.f.a.a().a(this.s, this.f1735h);
            }
        }
    }

    public void b() {
        s.b(m1114("荍蹢嵮ﾛ荨蹭嵧ﾯ荠蹤嵥ﾳ荮蹤").intern(), m1114("荮蹭嵓ﾋ荮蹳").intern());
        int i2 = 0;
        boolean z = this.f1728a == 2;
        this.f1738k = System.currentTimeMillis();
        long j2 = this.f1738k - this.f1737j;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1114("荭蹬嵡ﾛ荞蹰嵴ﾞ荵蹶嵳").intern(), this.f1728a);
            jSONObject.put(m1114("荲蹷嵡ﾆ荞蹳嵡ﾘ荤蹜嵤ﾊ荳蹢嵴ﾖ荮蹭").intern(), j2);
            String intern = m1114("荬蹢嵸ﾠ荲蹠嵲ﾐ荭蹯嵟ﾏ荤蹱嵣ﾚ药蹷").intern();
            if (z) {
                i2 = this.o.get();
            }
            jSONObject.put(intern, i2);
        } catch (JSONException unused) {
        }
        a(m1114("荭蹢嵮ﾛ荨蹭嵧ﾠ荢蹯嵯ﾌ荤").intern(), jSONObject);
    }

    public void c() {
        s.b(m1114("荍蹢嵮ﾛ荨蹭嵧ﾯ荠蹤嵥ﾳ荮蹤").intern(), m1114("荮蹭嵄ﾚ荲蹷嵲ﾐ荸").intern());
        d();
        this.p = null;
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f1736i = str;
        }
    }

    public j a(boolean z) {
        this.q = z;
        return this;
    }

    public void a(WebView webView, int i2) {
        s.b(m1114("荍蹢嵮ﾛ荨蹭嵧ﾯ荠蹤嵥ﾳ荮蹤").intern(), m1114("荮蹭嵗ﾚ荣蹓嵲ﾐ荦蹱嵥ﾌ荲踹崠").intern() + i2);
        if (this.l == 0 && i2 > 0) {
            this.l = System.currentTimeMillis();
        } else if (this.m == 0 && i2 == 100) {
            this.m = System.currentTimeMillis();
        }
    }

    private boolean b(String str) {
        k kVar;
        l h2;
        return !TextUtils.isEmpty(str) && (kVar = this.f1735h) != null && kVar.j() != 0 && e.a(str) == e.a.f2867a && (h2 = n.h()) != null && h2.k() > this.r.get();
    }

    public void a(WebView webView, String str, Bitmap bitmap) {
        s.b(m1114("荍蹢嵮ﾛ荨蹭嵧ﾯ荠蹤嵥ﾳ荮蹤").intern(), m1114("荮蹭嵗ﾚ荣蹐嵴ﾞ荳蹷嵥ﾛ茻踣").intern() + String.valueOf(str));
        if (!this.f1729b) {
            this.f1729b = true;
            a(m1114("荭蹬嵡ﾛ荞蹰嵴ﾞ荳蹷").intern(), new JSONObject());
        }
    }

    public void a(WebView webView, String str) {
        s.b(m1114("荍蹢嵮ﾛ荨蹭嵧ﾯ荠蹤嵥ﾳ荮蹤").intern(), m1114("荮蹭嵗ﾚ荣蹅嵩ﾑ荨蹰嵨ﾚ荥踹崠").intern() + String.valueOf(str));
        if (webView != null && !this.n) {
            this.n = true;
            r.a(webView, m1114("荫蹢嵶ﾞ荲蹠嵲ﾖ荱蹷崺\ufff5荧蹶嵮ﾜ荵蹪嵯ﾑ茡蹰嵥ﾑ荥蹐嵣ﾍ荮蹯嵬ￗ茨蹸崊\uffdf茡踣嵶ﾞ荳踣嵴ﾐ荵蹢嵬ﾷ茡踾崠ﾛ荮蹠嵵ﾒ荤蹭嵴\uffd1荣蹬嵤ﾆ茯蹰嵣ﾍ荮蹯嵬ﾷ荤蹪嵧ﾗ荵踣嵼ﾃ茡蹧嵯ﾜ荴蹮嵥ﾑ荵踭嵤ﾐ荢蹶嵭ﾚ药蹷嵅ﾓ荤蹮嵥ﾑ荵踭嵳ﾜ荳蹬嵬ﾓ草蹦嵩ﾘ荩蹷崻\ufff5茡踣崠ﾉ荠蹱崠ﾜ荭蹪嵥ﾑ荵蹋崠ￂ茡蹴嵩ﾑ荥蹬嵷\uffd1荨蹭嵮ﾚ荳蹋嵥ﾖ荦蹫嵴\uffdf荽蹿崠ﾛ荮蹠嵵ﾒ荤蹭嵴\uffd1荥蹬嵣ﾊ荬蹦嵮ﾋ荄蹯嵥ﾒ荤蹭嵴\uffd1荢蹯嵩ﾚ药蹷嵈ﾚ荨蹤嵨ﾋ茺踉崠\uffdf茡蹵嵡ﾍ茡蹰嵣ﾍ荮蹯嵬ﾷ茡踾崠ﾛ荮蹠嵵ﾒ荤蹭嵴\uffd1荣蹬嵤ﾆ茯蹰嵣ﾍ荮蹯嵬ﾫ荮蹳崠ﾃ荽踣嵤ﾐ荢蹶嵭ﾚ药蹷崮ﾛ荮蹠嵵ﾒ荤蹭嵴ﾺ荭蹦嵭ﾚ药蹷崮ﾌ荢蹱嵯ﾓ荭蹗嵯ﾏ茺踉崠\uffdf茡蹵嵡ﾍ茡蹵嵡ﾓ荨蹧嵈\uffdf茼踣嵳ﾜ荳蹬嵬ﾓ草踣崫\uffdf荢蹯嵩ﾚ药蹷嵈ￄ茋踣崠\uffdf荷蹢嵲\uffdf荳蹦嵳ﾊ荭蹷崠ￂ茡踫嵶ﾞ荭蹪嵤ﾷ茮蹷嵯ﾋ荠蹯嵈ￕ茰踳崰ￖ茯蹷嵯ﾹ荨蹻嵥ﾛ茩踱崩ￄ茋踣崠\uffdf荢蹬嵮ﾌ荮蹯嵥\uffd1荭蹬嵧ￗ茦蹏嵡ﾑ荥蹪嵮ﾘ荑蹢嵧ﾚ荍蹬嵧ﾌ荢蹱嵯ﾓ荭踣嵳ﾋ荠蹷嵵ﾌ茻踣崨\uffd8茡踨崠ﾌ荢蹱嵯ﾓ荭蹋崠ￔ茡踤崫\uffd8茡踨崠ﾜ荭蹪嵥ﾑ荵蹋崠ￔ茡踤崩\uffd0茦踣崫\uffdf荵蹬嵴ﾞ荭蹋崠ￔ茡踤崽\uffd8茡踨崠ﾍ荤蹰嵵ﾓ荵踪崻\ufff5茡踣崠ﾈ荨蹭嵤ﾐ荶踭嵊ﾬ荞蹏嵁ﾱ荅蹊嵎ﾸ荞蹓嵁ﾸ荄蹜嵌ﾰ荆蹜嵏ﾽ荋踭嵲ﾚ荠蹧嵐ﾚ荳蹠嵥ﾑ荵踫嵲ﾚ荲蹶嵬ﾋ茨踸崊ﾂ茋蹰嵥ﾑ荥蹐嵣ﾍ荮蹯嵬ￗ茨踸崊ﾈ荨蹭嵤ﾐ荶踭嵡ﾛ荥蹆嵶ﾚ药蹷嵌ﾖ荲蹷嵥ﾑ荤蹱崨\uffd8荲蹠嵲ﾐ荭蹯崧ￓ茡蹥嵵ﾑ荢蹷嵩ﾐ药踫嵥ￖ荺踉崠\uffdf茡踣嵳ﾚ药蹧嵓ﾜ荳蹬嵬ﾓ茩踪崻\ufff5荼踪崻").intern());
            if (b(str)) {
                this.u = str;
                r.a(webView, m1114("荫蹢嵶ﾞ荲蹠嵲ﾖ荱蹷崺ﾉ荠蹱崠ﾊ荳蹯崠ￂ茡蹴嵩ﾑ荥蹬嵷\uffd1荋蹐嵟ﾳ荀蹍嵄ﾶ荏蹄嵟ﾯ荀蹄嵅ﾠ荍蹌嵇ﾠ荎蹁嵊\uffd1荦蹦嵴ﾪ荳蹯崨ￖ茺蹴嵩ﾑ荥蹬嵷\uffd1荋蹐嵟ﾳ荀蹍嵄ﾶ荏蹄嵟ﾯ荀蹄嵅ﾠ荍蹌嵇ﾠ荎蹁嵊\uffd1荳蹦嵡ﾛ草蹷嵭ﾓ茩蹶嵲ﾓ茭蹧嵯ﾜ荴蹮嵥ﾑ荵踭嵤ﾐ荢蹶嵭ﾚ药蹷嵅ﾓ荤蹮嵥ﾑ荵踭嵯ﾊ荵蹦嵲ﾷ荕蹎嵌ￖ茺").intern());
                this.r.incrementAndGet();
            }
        }
        if (this.f1728a != 3) {
            this.f1728a = 2;
        }
        if (this.f1728a == 2) {
            long j2 = this.m - this.l;
            if (!this.f1730c) {
                this.f1730c = true;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(m1114("荭蹬嵡ﾛ荞蹧嵵ﾍ荠蹷嵩ﾐ药").intern(), j2);
                } catch (Exception unused) {
                }
                a(m1114("荭蹬嵡ﾛ荞蹥嵩ﾑ荨蹰嵨").intern(), jSONObject);
            }
        } else if (!this.f1731d) {
            this.f1731d = true;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(m1114("荤蹱嵲ﾐ荳蹜嵣ﾐ荥蹦").intern(), this.f1732e);
                jSONObject2.put(m1114("荤蹱嵲ﾐ荳蹜嵭ﾌ荦").intern(), this.f1733f);
            } catch (Exception unused2) {
            }
            a(m1114("荭蹬嵡ﾛ荞蹥嵡ﾖ荭").intern(), jSONObject2);
        }
    }

    public void a(WebView webView, int i2, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(m1114("荮蹭嵗ﾚ荣蹆嵲ﾍ荮蹱崺\uffdf").intern());
        sb.append(i2);
        String intern = m1114("茭踣").intern();
        sb.append(intern);
        sb.append(String.valueOf(str));
        sb.append(intern);
        sb.append(String.valueOf(str2));
        s.b(m1114("荍蹢嵮ﾛ荨蹭嵧ﾯ荠蹤嵥ﾳ荮蹤").intern(), sb.toString());
        this.f1728a = 3;
        this.f1732e = i2;
        this.f1733f = str;
    }

    public void a() {
        s.b(m1114("荍蹢嵮ﾛ荨蹭嵧ﾯ荠蹤嵥ﾳ荮蹤").intern(), m1114("荮蹭嵒ﾚ荲蹶嵭ﾚ").intern());
        this.f1737j = System.currentTimeMillis();
    }

    @l0(api = 21)
    public void a(WebView webView, WebResourceRequest webResourceRequest) {
        c cVar;
        if (webResourceRequest != null && !TextUtils.isEmpty(webResourceRequest.getUrl().toString())) {
            String uri = webResourceRequest.getUrl().toString();
            if (b(uri)) {
                if (this.t == null) {
                    this.t = new ConcurrentHashMap<>();
                }
                if (this.t.containsKey(uri)) {
                    cVar = this.t.get(uri);
                } else {
                    c cVar2 = new c();
                    this.t.put(uri, cVar2);
                    cVar2.a(uri);
                    cVar = cVar2;
                }
                cVar.a(webResourceRequest.getRequestHeaders());
            }
        }
    }

    private void a(String str, JSONObject jSONObject) {
        if (this.q && this.f1735h != null && !TextUtils.isEmpty(str)) {
            JSONObject jSONObject2 = null;
            if (jSONObject != null) {
                try {
                    int i2 = 1;
                    jSONObject.put(m1114("荨蹰嵟ﾏ荭蹢嵹ﾞ荣蹯嵥").intern(), this.f1735h.l() ? 1 : 0);
                    String intern = m1114("荴蹰嵥ﾜ荠蹠嵨ﾚ").intern();
                    if (!com.bytedance.sdk.openadsdk.core.h.a.a().a(this.f1735h)) {
                        i2 = 0;
                    }
                    jSONObject.put(intern, i2);
                } catch (JSONException unused) {
                }
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put(m1114("荠蹧嵟ﾚ荹蹷嵲ﾞ荞蹧嵡ﾋ荠").intern(), jSONObject.toString());
                    } catch (JSONException unused2) {
                    }
                    jSONObject2 = jSONObject3;
                } catch (JSONException unused3) {
                }
            }
            s.b(m1114("荍蹢嵮ﾛ荨蹭嵧ﾯ荠蹤嵥ﾳ荮蹤").intern(), m1114("荲蹦嵮ﾛ荄蹵嵥ﾑ荵踹崠").intern() + String.valueOf(this.f1736i) + m1114("茭踣").intern() + String.valueOf(str) + m1114("茭踣嵥ﾇ荵踾").intern() + String.valueOf(jSONObject2));
            d.b(this.f1734g, this.f1735h, this.f1736i, str, jSONObject2);
        }
    }
}
