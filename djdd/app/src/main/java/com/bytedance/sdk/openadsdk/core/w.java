package com.bytedance.sdk.openadsdk.core;

import a.b.a.g0;
import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.e;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.d.b;
import com.bytedance.sdk.openadsdk.d.c;
import com.bytedance.sdk.openadsdk.d.d;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.p;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TTAndroidObject.java */
/* loaded from: classes.dex */
public class w implements b, ai.a {

    /* renamed from: e  reason: collision with root package name */
    private static final Map<String, Boolean> f2699e = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    protected Map<String, Object> f2700a;

    /* renamed from: b  reason: collision with root package name */
    boolean f2701b;

    /* renamed from: c  reason: collision with root package name */
    private WeakReference<WebView> f2702c;

    /* renamed from: f  reason: collision with root package name */
    private WeakReference<Context> f2704f;

    /* renamed from: g  reason: collision with root package name */
    private c f2705g;

    /* renamed from: h  reason: collision with root package name */
    private String f2706h;

    /* renamed from: i  reason: collision with root package name */
    private String f2707i;

    /* renamed from: j  reason: collision with root package name */
    private int f2708j;

    /* renamed from: k  reason: collision with root package name */
    private String f2709k;
    private k l;
    private f n;
    private e o;
    private JSONObject p;
    private d q;
    private com.bytedance.sdk.openadsdk.e.a r;
    private JSONObject s;
    private com.bytedance.sdk.openadsdk.core.a.d t;
    private boolean m = true;
    private boolean u = true;
    private boolean v = false;

    /* renamed from: d  reason: collision with root package name */
    private ai f2703d = new ai(Looper.getMainLooper(), this);

    /* compiled from: TTAndroidObject.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f2710a;

        /* renamed from: b  reason: collision with root package name */
        public String f2711b;

        /* renamed from: c  reason: collision with root package name */
        public String f2712c;

        /* renamed from: d  reason: collision with root package name */
        public JSONObject f2713d;

        /* renamed from: e  reason: collision with root package name */
        public int f2714e;

        /* renamed from: ًًٌٌٌٌَََِِِٖٖٟٕٜٜٟ٘ٗٓٗ٘ٞٙٙٙٔٗٝٝٙٝٔٔٞٗ٘ٓ  reason: not valid java name and contains not printable characters */
        private static String m1809(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1638));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59684));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 37198));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍَََُُِّّّْْْٖٜٕٕٜٜٝٔٔٙٔٙٙٔٛٗٚٙٓٓ٘ٝٚٞ  reason: not valid java name and contains not printable characters */
        private static int m1810(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1633779696;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    static {
        f2699e.put(m1808("蕚䉱隇ﾠ蕓䉨隅ﾑ蕂").intern(), Boolean.TRUE);
        f2699e.put(m1808("蕆䉬隉ﾉ蕗䉪隅").intern(), Boolean.TRUE);
        f2699e.put(m1808("蕒䉷隓ﾏ蕗䉪隃ﾗ蕩䉳隅ﾌ蕅䉿隇ﾚ").intern(), Boolean.TRUE);
        f2699e.put(m1808("蕕䉫隓ﾋ蕙䉳隿ﾚ蕀䉻階ﾋ").intern(), Boolean.TRUE);
        f2699e.put(m1808("蕚䉱隇ﾠ蕓䉨隅ﾑ蕂䉁隖ￌ").intern(), Boolean.TRUE);
    }

    public w(Context context) {
        this.f2704f = new WeakReference<>(context);
    }

    private void d(JSONObject jSONObject) {
        if (!(this.o == null || jSONObject == null)) {
            try {
                this.o.d(jSONObject.optBoolean(m1808("蕛䉫隔ﾚ").intern(), false));
            } catch (Exception unused) {
            }
        }
    }

    private WebView e() {
        WeakReference<WebView> weakReference = this.f2702c;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private List<String> f() {
        return Arrays.asList(m1808("蕗䉮隐ﾶ蕘䉸随").intern(), m1808("蕗䉺隩ﾑ蕐䉱").intern(), m1808("蕑䉻隔ﾫ蕓䉳隐ﾓ蕗䉪隅ﾶ蕘䉸随").intern(), m1808("蕑䉻隔ﾫ蕓䉓隁ﾖ蕷䉺隓").intern());
    }

    private void g() {
        e eVar = this.o;
        if (eVar != null) {
            eVar.H();
        }
    }

    private JSONObject h() {
        JSONObject jSONObject = new JSONObject();
        if (n.h() != null) {
            try {
                int d2 = af.d(this.f2707i);
                int g2 = n.h().g(String.valueOf(d2));
                boolean b2 = n.h().b(String.valueOf(d2));
                jSONObject.put(m1808("蕀䉱隉ﾜ蕓䉁隃ﾐ蕘䉪隒ﾐ蕚").intern(), n.h().b(d2));
                jSONObject.put(m1808("蕄䉨隿ﾌ蕝䉷隐ﾠ蕂䉷隍ﾚ").intern(), g2);
                jSONObject.put(m1808("蕐䉨隿ﾌ蕝䉷隐ﾠ蕅䉶随ﾈ").intern(), b2);
                jSONObject.put(m1808("蕅䉶随ﾈ蕩䉺隉ﾌ蕚䉷隋ﾚ").intern(), this.l != null && this.l.V());
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    private void i(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                Uri parse = Uri.parse(jSONObject.optString(m1808("蕂䉬隁ﾜ蕝䉚隁ﾋ蕗").intern()));
                if (m1808("蕔䉧隔ﾚ蕒䉿階ﾜ蕓").intern().equals(parse.getScheme().toLowerCase())) {
                    p.a(parse, this);
                }
            } catch (Exception unused) {
            }
        }
    }

    private void j(JSONObject jSONObject) {
        if (jSONObject != null && this.q != null) {
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray(m1808("蕂䉻隍ﾞ蕟䉎隒ﾐ蕒䉫隃ﾋ蕿䉺隓").intern());
                if (optJSONArray == null || optJSONArray.length() <= 0) {
                    this.q.a(false, null);
                } else {
                    this.q.a(true, optJSONArray);
                }
            } catch (Exception unused) {
                this.q.a(false, null);
            }
        }
    }

    private void k(JSONObject jSONObject) {
        WebView e2;
        if (jSONObject != null && (e2 = e()) != null) {
            String str = m1808("蕜䉿隖ﾞ蕅䉽隒ﾖ蕆䉪雚ﾫ蕙䉫隔ﾖ蕗䉱險ﾬ蕴䉬隉ﾛ蕑䉻雎ﾠ蕞䉿階ﾛ蕚䉻隭ﾚ蕅䉭隁ﾘ蕓䉘隒ﾐ蕛䉊随ﾊ蕂䉷隁ﾐ蔞").intern() + jSONObject.toString() + m1808("蔟").intern();
            r.a(e2, str);
            if (s.a()) {
                s.a(m1808("蕢䉊隡ﾑ蕒䉬随ﾖ蕒䉑隂ﾕ蕓䉽隔").intern(), m1808("蕜䉭隿ﾒ蕅䉹雀").intern() + str);
            }
        }
    }

    private JSONObject l(JSONObject jSONObject) {
        String intern = m1808("蕗䉺隿ﾚ蕎䉪隒ﾞ蕩䉺隁ﾋ蕗").intern();
        if (this.f2700a != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String optString = jSONObject.optString(intern, null);
                if (optString != null) {
                    jSONObject2 = new JSONObject(optString);
                }
                for (Map.Entry<String, Object> entry : this.f2700a.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put(intern, jSONObject2.toString());
            } catch (Exception e2) {
                s.b(e2.toString());
            }
        }
        return jSONObject;
    }

    /* renamed from: ًٌٌٍَََِِِّْْٟٖٜٕٖٜٜٜٖٜ٘ٛٙٚٔ٘ٙٔ٘ٙٗٓٗٓٝ٘ٗ  reason: not valid java name and contains not printable characters */
    private static int m1807(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1869008677);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍَََُِِّّّّْْْٕٖٜٕٖٕٕٔٓٞٚٔ٘ٗٛٗٗ٘ٚٝٔ  reason: not valid java name and contains not printable characters */
    private static String m1808(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34102));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16926));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38624));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public w a(WebView webView) {
        this.f2702c = new WeakReference<>(webView);
        return this;
    }

    public w b(boolean z) {
        this.v = z;
        return this;
    }

    public w c(String str) {
        this.f2709k = str;
        return this;
    }

    private void e(JSONObject jSONObject) {
        if (!(this.o == null || jSONObject == null)) {
            try {
                this.o.e(jSONObject.optInt(m1808("蕅䉪隁ﾋ蕓䉊隙ﾏ蕓").intern(), -1));
            } catch (Exception unused) {
            }
        }
    }

    private boolean f(JSONObject jSONObject) {
        e eVar = this.o;
        if (!(eVar == null || jSONObject == null)) {
            double I = eVar.I();
            int J = this.o.J();
            try {
                String intern = m1808("蕕䉫隒ﾍ蕓䉰隔ﾫ蕟䉳隅").intern();
                Double.isNaN(I);
                jSONObject.put(intern, I / 1000.0d);
                jSONObject.put(m1808("蕅䉪隁ﾋ蕓").intern(), J);
                s.b(m1808("蕢䉊隡ﾑ蕒䉬随ﾖ蕒䉑隂ﾕ蕓䉽隔").intern(), m1808("蕕䉫隒ﾍ蕓䉰隔ﾫ蕟䉳隅ￓ蕅䉪隁ﾋ蕓䈤").intern() + J);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public w a(boolean z) {
        this.f2701b = z;
        return this;
    }

    public w b(String str) {
        this.f2707i = str;
        return this;
    }

    public w c(boolean z) {
        this.u = z;
        return this;
    }

    private void c(JSONObject jSONObject) throws Exception {
        if (!TextUtils.isEmpty(this.f2706h)) {
            jSONObject.put(m1808("蕕䉷隄").intern(), this.f2706h);
        }
        if (!TextUtils.isEmpty(this.f2707i)) {
            jSONObject.put(m1808("蕚䉱隇ﾠ蕓䉦隔ﾍ蕗").intern(), this.f2707i);
        }
        if (!TextUtils.isEmpty(this.f2709k)) {
            jSONObject.put(m1808("蕒䉱隗ﾑ蕚䉱隁ﾛ蕩䉫隒ﾓ").intern(), this.f2709k);
        }
    }

    private void g(JSONObject jSONObject) {
        int i2;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        if (this.n != null && jSONObject != null) {
            try {
                int optInt = jSONObject.optInt(m1808("蕗䉬隅ﾞ蕢䉧隐ﾚ").intern(), 1);
                JSONObject optJSONObject = jSONObject.optJSONObject(m1808("蕕䉲隉ﾜ蕝䉗階ﾙ蕙").intern());
                double d11 = 0.0d;
                if (optJSONObject != null) {
                    double optDouble = optJSONObject.optDouble(m1808("蕒䉱隗ﾑ蕩䉦").intern(), 0.0d);
                    d8 = optJSONObject.optDouble(m1808("蕒䉱隗ﾑ蕩䉧").intern(), 0.0d);
                    d7 = optJSONObject.optDouble(m1808("蕃䉮隿ﾇ").intern(), 0.0d);
                    d6 = optJSONObject.optDouble(m1808("蕃䉮隿ﾆ").intern(), 0.0d);
                    d5 = optJSONObject.optDouble(m1808("蕒䉱隗ﾑ蕩䉪隉ﾒ蕓").intern(), 0.0d);
                    double optDouble2 = optJSONObject.optDouble(m1808("蕃䉮隿ﾋ蕟䉳隅").intern(), 0.0d);
                    double optDouble3 = optJSONObject.optDouble(m1808("蕔䉫隔ﾋ蕙䉰隿ﾇ").intern(), 0.0d);
                    double optDouble4 = optJSONObject.optDouble(m1808("蕔䉫隔ﾋ蕙䉰隿ﾆ").intern(), 0.0d);
                    double optDouble5 = optJSONObject.optDouble(m1808("蕔䉫隔ﾋ蕙䉰隿ﾈ蕟䉺隔ﾗ").intern(), 0.0d);
                    i2 = optInt;
                    d2 = optJSONObject.optDouble(m1808("蕔䉫隔ﾋ蕙䉰隿ﾗ蕓䉷隇ﾗ蕂").intern(), 0.0d);
                    d9 = optDouble2;
                    d11 = optDouble;
                    d10 = optDouble3;
                    d4 = optDouble4;
                    d3 = optDouble5;
                } else {
                    i2 = optInt;
                    d10 = 0.0d;
                    d9 = 0.0d;
                    d8 = 0.0d;
                    d7 = 0.0d;
                    d6 = 0.0d;
                    d5 = 0.0d;
                    d4 = 0.0d;
                    d3 = 0.0d;
                    d2 = 0.0d;
                }
                this.n.a(i2, new i.a().d((int) d11).c((int) d8).b((int) d7).a((int) d6).b((long) d5).a((long) d9).e((int) d10).f((int) d4).g((int) d3).h((int) d2).a());
            } catch (Exception unused) {
                this.n.a(-1, null);
            }
        }
    }

    public w a(String str) {
        this.f2706h = str;
        return this;
    }

    public w b(JSONObject jSONObject) {
        this.s = jSONObject;
        return this;
    }

    private void b(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(m1808("蕩䉁隍ﾌ蕑䉁隔ﾆ蕆䉻").intern(), m1808("蕕䉿隌ﾓ蕔䉿隃ﾔ").intern());
            jSONObject2.put(m1808("蕩䉁隃ﾞ蕚䉲隂ﾞ蕕䉵隿ﾖ蕒").intern(), str);
            if (jSONObject != null) {
                jSONObject2.put(m1808("蕩䉁隐ﾞ蕄䉿隍ﾌ").intern(), jSONObject);
            }
            k(jSONObject2);
        } catch (Exception unused) {
        }
    }

    private void d(String str) {
        String intern = m1808("蕢䉊隡ﾑ蕒䉬随ﾖ蕒䉑隂ﾕ蕓䉽隔").intern();
        try {
            String str2 = new String(Base64.decode(str, 2));
            s.b(intern, str2);
            JSONArray jSONArray = new JSONArray(str2);
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                a aVar = new a();
                try {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    if (optJSONObject != null) {
                        aVar.f2710a = optJSONObject.optString(m1808("蕩䉁隍ﾌ蕑䉁隔ﾆ蕆䉻").intern(), null);
                        aVar.f2711b = optJSONObject.optString(m1808("蕩䉁隃ﾞ蕚䉲隂ﾞ蕕䉵隿ﾖ蕒").intern(), null);
                        aVar.f2712c = optJSONObject.optString(m1808("蕐䉫階ﾜ").intern());
                        aVar.f2713d = optJSONObject.optJSONObject(m1808("蕆䉿隒ﾞ蕛䉭").intern());
                        aVar.f2714e = optJSONObject.optInt(m1808("蕼䉍隳ﾻ蕽").intern());
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(aVar.f2710a) && !TextUtils.isEmpty(aVar.f2712c)) {
                    Message obtainMessage = this.f2703d.obtainMessage(11);
                    obtainMessage.obj = aVar;
                    this.f2703d.sendMessage(obtainMessage);
                }
            }
        } catch (Exception unused2) {
            if (s.a()) {
                s.d(intern, m1808("蕐䉿隉ﾓ蕓䉺雀ﾋ蕙䈾隐ﾞ蕄䉭隅\uffdf蕜䉭隂ﾍ蕟䉺隇ﾚ蔖䉳隓ﾘ蔖䉯隕ﾚ蕃䉻雀").intern() + str);
                return;
            }
            s.d(intern, m1808("蕐䉿隉ﾓ蕓䉺雀ﾋ蕙䈾隐ﾞ蕄䉭隅\uffdf蕜䉭隂ﾍ蕟䉺隇ﾚ蔖䉳隓ﾘ蔖䉯隕ﾚ蕃䉻").intern());
        }
    }

    public w a(k kVar) {
        this.l = kVar;
        return this;
    }

    private String e(String str) {
        return this.n == null ? af.a(this.f2708j) : str;
    }

    public boolean a() {
        k kVar = this.l;
        return kVar != null && kVar.b();
    }

    private void i() {
        if (this.f2705g == null) {
            this.f2705g = com.bytedance.sdk.openadsdk.d.a.a(this, this.l);
        }
    }

    public w a(int i2) {
        this.f2708j = i2;
        return this;
    }

    public w a(f fVar) {
        this.n = fVar;
        return this;
    }

    private void f(String str) {
        if (str != null && str.startsWith(m1808("蕔䉧隔ﾚ蕒䉿階ﾜ蕓䈤雏\uffd0").intern())) {
            String intern = m1808("蕔䉧隔ﾚ蕒䉿階ﾜ蕓䈤雏\uffd0蕒䉷隓ﾏ蕗䉪隃ﾗ蕩䉳隅ﾌ蕅䉿隇ﾚ蔙").intern();
            String intern2 = m1808("蕔䉧隔ﾚ蕒䉿階ﾜ蕓䈤雏\uffd0蕆䉬隉ﾉ蕗䉪隅\uffd0蕅䉻隔ﾍ蕓䉭隕ﾓ蕂䈱").intern();
            try {
                if (str.equals(intern)) {
                    WebView e2 = e();
                    if (e2 != null) {
                        r.a(e2, m1808("蕜䉿隖ﾞ蕅䉽隒ﾖ蕆䉪雚ﾫ蕙䉫隔ﾖ蕗䉱險ﾬ蕴䉬隉ﾛ蕑䉻雎ﾠ蕐䉻隔ﾜ蕞䉏隕ﾚ蕃䉻雈ￖ").intern());
                    }
                } else if (str.startsWith(intern2)) {
                    int indexOf = str.indexOf(38, 30);
                    if (indexOf > 0) {
                        String substring = str.substring(30, indexOf);
                        String substring2 = str.substring(indexOf + 1);
                        if (substring.equals(m1808("蕥䉝隥ﾱ蕳䉁隦ﾺ蕢䉝隨ﾮ蕣䉛隵ﾺ").intern()) && substring2.length() > 0) {
                            d(substring2);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public w a(e eVar) {
        this.o = eVar;
        return this;
    }

    private void c(String str, JSONObject jSONObject) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(m1808("蕩䉁隍ﾌ蕑䉁隔ﾆ蕆䉻").intern(), m1808("蕓䉨隅ﾑ蕂").intern());
                jSONObject2.put(m1808("蕩䉁隅ﾉ蕓䉰隔ﾠ蕟䉺").intern(), str);
                if (jSONObject != null) {
                    jSONObject2.put(m1808("蕩䉁隐ﾞ蕄䉿隍ﾌ").intern(), jSONObject);
                }
                k(jSONObject2);
            }
        } catch (Exception unused) {
        }
    }

    public w a(d dVar) {
        this.q = dVar;
        return this;
    }

    public void b(@g0 Uri uri) {
        long j2;
        String intern = m1808("蕢䉊隡ﾑ蕒䉬随ﾖ蕒䉑隂ﾕ蕓䉽隔").intern();
        try {
            String host = uri.getHost();
            if (!m1808("蕚䉱隇ﾠ蕓䉨隅ﾑ蕂").intern().equals(host) && !m1808("蕕䉫隓ﾋ蕙䉳隿ﾚ蕀䉻階ﾋ").intern().equals(host) && !m1808("蕚䉱隇ﾠ蕓䉨隅ﾑ蕂䉁隖ￌ").intern().equals(host)) {
                if (!m1808("蕆䉬隉ﾉ蕗䉪隅").intern().equals(host) && !m1808("蕒䉷隓ﾏ蕗䉪隃ﾗ蕩䉳隅ﾌ蕅䉿隇ﾚ").intern().equals(host)) {
                    s.d(intern, m1808("蕞䉿階ﾛ蕚䉬隵ﾖ蕄䈤雀ﾑ蕙䉪雀ﾒ蕗䉪隃ﾗ蔖䉭隃ﾗ蕓䉳隁\uffdf蕞䉱隓ﾋ").intern());
                    return;
                }
                f(uri.toString());
                return;
            }
            String queryParameter = uri.getQueryParameter(m1808("蕕䉿隔ﾚ蕑䉱隒ﾆ").intern());
            String queryParameter2 = uri.getQueryParameter(m1808("蕂䉿隇").intern());
            String queryParameter3 = uri.getQueryParameter(m1808("蕚䉿隂ﾚ蕚").intern());
            long j3 = 0;
            try {
                j2 = Long.parseLong(uri.getQueryParameter(m1808("蕀䉿隌ﾊ蕓").intern()));
            } catch (Exception unused) {
                j2 = 0;
            }
            try {
                j3 = Long.parseLong(uri.getQueryParameter(m1808("蕓䉦隔ﾠ蕀䉿隌ﾊ蕓").intern()));
            } catch (Exception unused2) {
            }
            JSONObject jSONObject = null;
            String queryParameter4 = uri.getQueryParameter(m1808("蕓䉦隔ﾍ蕗").intern());
            if (!TextUtils.isEmpty(queryParameter4)) {
                try {
                    jSONObject = new JSONObject(queryParameter4);
                } catch (Exception unused3) {
                }
            }
            com.bytedance.sdk.openadsdk.c.d.a(queryParameter, e(queryParameter2), queryParameter3, j2, j3, m1808("蕕䉲隉ﾜ蕝").intern().equals(queryParameter3) ? l(jSONObject) : jSONObject);
        } catch (Exception e2) {
            s.b(intern, m1808("蕞䉿階ﾛ蕚䉻隵ﾍ蕟䈾隅ﾇ蕕䉻隐ﾋ蕟䉱階ￅ蔖").intern(), e2);
        }
    }

    public w a(com.bytedance.sdk.openadsdk.core.a.d dVar) {
        this.t = dVar;
        return this;
    }

    private void h(JSONObject jSONObject) {
        double d2;
        boolean z;
        if (this.n != null && jSONObject != null) {
            m mVar = new m();
            try {
                boolean optBoolean = jSONObject.optBoolean(m1808("蕟䉭隲ﾚ蕘䉺隅ﾍ蕥䉫隃").intern());
                JSONObject optJSONObject = jSONObject.optJSONObject(m1808("蕷䉺隳ﾖ蕌䉻").intern());
                String intern = m1808("蕞䉻隉ﾘ蕞䉪").intern();
                String intern2 = m1808("蕁䉷隄ﾋ蕞").intern();
                double d3 = 0.0d;
                if (optJSONObject != null) {
                    d3 = optJSONObject.optDouble(intern2);
                    d2 = optJSONObject.optDouble(intern);
                } else {
                    d2 = 0.0d;
                }
                JSONObject optJSONObject2 = jSONObject.optJSONObject(m1808("蕀䉷隄ﾚ蕙䉗階ﾙ蕙").intern());
                if (optJSONObject2 != null) {
                    double optDouble = optJSONObject2.optDouble(m1808("蕎").intern());
                    double optDouble2 = optJSONObject2.optDouble(m1808("蕏").intern());
                    z = optBoolean;
                    double optDouble3 = optJSONObject2.optDouble(intern2);
                    double optDouble4 = optJSONObject2.optDouble(intern);
                    mVar.c(optDouble);
                    mVar.d(optDouble2);
                    mVar.e(optDouble3);
                    mVar.f(optDouble4);
                } else {
                    z = optBoolean;
                }
                String optString = jSONObject.optString(m1808("蕛䉻隓ﾌ蕗䉹隅").intern(), g.a(101));
                int optInt = jSONObject.optInt(m1808("蕕䉱隄ﾚ").intern(), 101);
                mVar.a(z);
                mVar.a(d3);
                mVar.b(d2);
                mVar.a(optString);
                mVar.a(optInt);
                this.n.a(mVar);
            } catch (Exception unused) {
                mVar.a(101);
                mVar.a(g.a(101));
                this.n.a(mVar);
            }
        }
    }

    public w a(JSONObject jSONObject) {
        this.p = jSONObject;
        return this;
    }

    public w a(Map<String, Object> map) {
        this.f2700a = map;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.e.a aVar) {
        this.r = aVar;
        return this;
    }

    private void a(JSONObject jSONObject, int i2) throws Exception {
        JSONArray jSONArray = new JSONArray();
        for (String str : f()) {
            jSONArray.put(str);
        }
        jSONObject.put(m1808("蕗䉮隐ﾱ蕗䉳隅").intern(), com.bytedance.sdk.openadsdk.a.a.a());
        jSONObject.put(m1808("蕟䉰階ﾚ蕄䉟隐ﾏ蕸䉿隍ﾚ").intern(), com.bytedance.sdk.openadsdk.a.a.e());
        jSONObject.put(m1808("蕗䉷隄").intern(), com.bytedance.sdk.openadsdk.a.a.b());
        jSONObject.put(m1808("蕅䉺隋ﾺ蕒䉷隔ﾖ蕙䉰").intern(), com.bytedance.sdk.openadsdk.a.a.c());
        jSONObject.put(m1808("蕗䉮隐ﾩ蕓䉬隓ﾖ蕙䉰").intern(), com.bytedance.sdk.openadsdk.a.a.d());
        jSONObject.put(m1808("蕘䉻隔ﾫ蕏䉮隅").intern(), com.bytedance.sdk.openadsdk.a.a.f());
        jSONObject.put(m1808("蕅䉫隐ﾏ蕙䉬隔ﾳ蕟䉭隔").intern(), jSONArray);
        jSONObject.put(m1808("蕒䉻隖ﾖ蕕䉻隩ﾛ").intern(), com.bytedance.sdk.openadsdk.a.a.a(n.a()));
    }

    public void c() {
        c cVar = this.f2705g;
        if (cVar != null) {
            cVar.b();
        }
    }

    public void d() {
        c cVar = this.f2705g;
        if (cVar != null) {
            cVar.c();
        }
    }

    private void a(a aVar) throws Exception {
        com.bytedance.sdk.openadsdk.e.a aVar2;
        JSONObject jSONObject;
        if (m1808("蕕䉿隌ﾓ").intern().equals(aVar.f2710a)) {
            JSONObject jSONObject2 = new JSONObject();
            if (m1808("蕗䉮隐ﾶ蕘䉸随").intern().equals(aVar.f2712c)) {
                if (!TextUtils.isEmpty(aVar.f2711b)) {
                    a(jSONObject2, aVar.f2714e);
                    b(aVar.f2711b, jSONObject2);
                }
            } else if (m1808("蕗䉺隩ﾑ蕐䉱").intern().equals(aVar.f2712c)) {
                if (!TextUtils.isEmpty(aVar.f2711b)) {
                    c(jSONObject2);
                    b(aVar.f2711b, jSONObject2);
                }
            } else if (!m1808("蕑䉻隔ﾫ蕓䉳隐ﾓ蕗䉪隅ﾶ蕘䉸随").intern().equals(aVar.f2712c)) {
                if (m1808("蕑䉻隔ﾫ蕓䉓隁ﾖ蕷䉺隓").intern().equals(aVar.f2712c) && !TextUtils.isEmpty(aVar.f2711b) && (jSONObject = this.s) != null) {
                    b(aVar.f2711b, jSONObject);
                }
                if (m1808("蕟䉭隶ﾖ蕓䉩隁ﾝ蕚䉻").intern().equals(aVar.f2712c)) {
                    if (!TextUtils.isEmpty(aVar.f2711b)) {
                        jSONObject2.put(m1808("蕀䉷隅ﾈ蕥䉪隁ﾋ蕃䉭").intern(), this.v ? 1 : 0);
                        b(aVar.f2711b, jSONObject2);
                    }
                } else if (m1808("蕑䉻隔ﾬ蕕䉬隅ﾚ蕘䉍隉ﾅ蕓").intern().equals(aVar.f2712c)) {
                    if (!TextUtils.isEmpty(aVar.f2711b) && (aVar2 = this.r) != null) {
                        int b2 = aVar2.b();
                        int a2 = this.r.a();
                        jSONObject2.put(m1808("蕁䉷隄ﾋ蕞").intern(), b2);
                        jSONObject2.put(m1808("蕞䉻隉ﾘ蕞䉪").intern(), a2);
                        b(aVar.f2711b, jSONObject2);
                    }
                } else if (m1808("蕑䉻隔ﾩ蕙䉲隕ﾒ蕓").intern().equals(aVar.f2712c)) {
                    AudioManager audioManager = (AudioManager) n.a().getSystemService(m1808("蕗䉫隄ﾖ蕙").intern());
                    int i2 = -1;
                    if (audioManager != null) {
                        i2 = audioManager.getStreamVolume(3);
                        s.b(m1808("蕢䉊隡ﾑ蕒䉬随ﾖ蕒䉑隂ﾕ蕓䉽隔").intern(), m1808("ዅ\u0c4eē渰蔖䈠雞\uffc1蔈䈾隡ﾊ蕒䉷随ﾲ蕗䉰隁ﾘ蕓䉬雍ￒ蔈䉽隕ﾍ蕄䉻階ﾋ蕠䉱隌ﾊ蕛䉻雝").intern() + i2);
                    }
                    if (!TextUtils.isEmpty(aVar.f2711b)) {
                        jSONObject2.put(m1808("蕓䉰隄ﾜ蕗䉬隄ﾠ蕛䉫隔ﾚ").intern(), i2 <= 0);
                        b(aVar.f2711b, jSONObject2);
                    }
                } else {
                    boolean a3 = a(aVar, jSONObject2);
                    if (!TextUtils.isEmpty(aVar.f2711b) && a3) {
                        b(aVar.f2711b, jSONObject2);
                    }
                }
            } else if (!TextUtils.isEmpty(aVar.f2711b)) {
                JSONObject jSONObject3 = this.p;
                if (jSONObject3 != null) {
                    jSONObject3.put(m1808("蕅䉻隔ﾋ蕟䉰隇").intern(), h());
                }
                b(aVar.f2711b, this.p);
            }
        }
    }

    public void b() {
        c cVar = this.f2705g;
        if (cVar != null) {
            cVar.a();
        }
    }

    private boolean a(a aVar, JSONObject jSONObject) {
        Context context;
        WeakReference<Context> weakReference;
        Context context2;
        Context context3;
        boolean z = this.f2701b;
        String intern = m1808("蕒䉱隗ﾑ蕚䉱隁ﾛ蕩䉿隐ﾏ蕩䉿隄").intern();
        if (z) {
            try {
                JSONObject optJSONObject = aVar.f2713d.optJSONObject(m1808("蕒䉿隔ﾞ").intern());
                if (optJSONObject != null) {
                    s.b(intern, m1808("\ue3c9ⅼ雀ﾛ蕙䉩階ﾓ蕙䉿隄ﾠ蕃䉬隌\uffdf흻䈾隁ﾏ蕆䉟隄ﾵ蕅䉱階ￅ").intern() + optJSONObject.toString());
                    optJSONObject.put(m1808("蕒䉱隗ﾑ蕚䉱隁ﾛ蕩䉫隒ﾓ").intern(), this.l.H().b());
                    s.c(intern, m1808("\ue3c9ⅼ雀ﾛ蕙䉩階ﾓ蕙䉿隄ﾠ蕃䉬隌\uffdf털䈾隁ﾏ蕆䉟隄ﾵ蕅䉱階ￅ蔌").intern() + optJSONObject.toString());
                }
            } catch (Throwable unused) {
            }
        }
        String str = aVar.f2712c;
        char c2 = 65535;
        switch (str.hashCode()) {
            case -2036781162:
                if (str.equals(m1808("蕅䉫隂ﾌ蕕䉬隉ﾝ蕓䉁隁ﾏ蕆䉁隁ﾛ").intern())) {
                    c2 = 0;
                    break;
                }
                break;
            case -1169135450:
                if (str.equals(m1808("蕕䉶隁ﾑ蕑䉻隶ﾖ蕒䉻随ﾬ蕂䉿隔ﾚ").intern())) {
                    c2 = '\n';
                    break;
                }
                break;
            case -800853518:
                if (str.equals(m1808("蕕䉲隉ﾜ蕝䉛隖ﾚ蕘䉪").intern())) {
                    c2 = 5;
                    break;
                }
                break;
            case -278382602:
                if (str.equals(m1808("蕅䉻階ﾛ蕩䉪隅ﾒ蕗䉷隿ﾏ蕄䉱隄ﾊ蕕䉪隿ﾖ蕒䉭").intern())) {
                    c2 = '\f';
                    break;
                }
                break;
            case 27837080:
                if (str.equals(intern)) {
                    c2 = 1;
                    break;
                }
                break;
            case 105049135:
                if (str.equals(m1808("蕃䉰隓ﾊ蕔䉭隃ﾍ蕟䉼隅ﾠ蕗䉮隐ﾠ蕗䉺").intern())) {
                    c2 = 3;
                    break;
                }
                break;
            case 571273292:
                if (str.equals(m1808("蕒䉧階ﾞ蕛䉷隃ﾫ蕄䉿隃ﾔ").intern())) {
                    c2 = 7;
                    break;
                }
                break;
            case 672928467:
                if (str.equals(m1808("蕕䉿階ﾜ蕓䉲隿ﾛ蕙䉩階ﾓ蕙䉿隄ﾠ蕗䉮隐ﾠ蕗䉺").intern())) {
                    c2 = 2;
                    break;
                }
                break;
            case 711635577:
                if (str.equals(m1808("蕑䉻隔ﾼ蕃䉬隒ﾚ蕘䉪隶ﾖ蕒䉻随ﾬ蕂䉿隔ﾚ").intern())) {
                    c2 = 11;
                    break;
                }
                break;
            case 1151744482:
                if (str.equals(m1808("蕛䉫隔ﾚ蕠䉷隄ﾚ蕙").intern())) {
                    c2 = '\t';
                    break;
                }
                break;
            case 1237100796:
                if (str.equals(m1808("蕄䉻階ﾛ蕓䉬隤ﾖ蕒䉘隉ﾑ蕟䉭隈").intern())) {
                    c2 = 6;
                    break;
                }
                break;
            case 2086000188:
                if (str.equals(m1808("蕅䉵隉ﾏ蕠䉷隄ﾚ蕙").intern())) {
                    c2 = '\b';
                    break;
                }
                break;
            case 2105008900:
                if (str.equals(m1808("蕚䉿階ﾛ蕅䉽隁ﾏ蕓䉁隃ﾓ蕟䉽隋").intern())) {
                    c2 = 4;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                i();
                WeakReference<Context> weakReference2 = this.f2704f;
                if (!(weakReference2 == null || (context = weakReference2.get()) == null)) {
                    this.f2705g.a(context, aVar.f2713d, this.f2707i, this.f2708j, this.m);
                    break;
                }
                break;
            case 1:
                com.bytedance.sdk.openadsdk.core.a.d dVar = this.t;
                if (dVar == null) {
                    if (!(this.f2705g == null || (weakReference = this.f2704f) == null || (context2 = weakReference.get()) == null)) {
                        this.f2705g.a(context2, aVar.f2713d);
                        break;
                    }
                } else {
                    dVar.a(this.u);
                    return false;
                }
                break;
            case 2:
                c cVar = this.f2705g;
                if (cVar != null) {
                    cVar.b(aVar.f2713d);
                    break;
                } else {
                    return false;
                }
            case 3:
                c cVar2 = this.f2705g;
                if (cVar2 != null) {
                    cVar2.a(aVar.f2713d);
                    break;
                } else {
                    return false;
                }
            case 4:
                WeakReference<Context> weakReference3 = this.f2704f;
                if (!(weakReference3 == null || (context3 = weakReference3.get()) == null || !(context3 instanceof TTBaseVideoActivity))) {
                    ((TTBaseVideoActivity) context3).E();
                    break;
                }
                break;
            case 5:
                g(aVar.f2713d);
                break;
            case 6:
                h(aVar.f2713d);
                break;
            case 7:
                i(aVar.f2713d);
                break;
            case '\b':
                g();
                break;
            case '\t':
                d(aVar.f2713d);
                break;
            case '\n':
                e(aVar.f2713d);
                break;
            case 11:
                return f(jSONObject);
            case '\f':
                j(aVar.f2713d);
                break;
        }
        return false;
    }

    public boolean a(Uri uri) {
        if (uri == null) {
            return false;
        }
        if (!m1808("蕔䉧隔ﾚ蕒䉿階ﾜ蕓").intern().equals(uri.getScheme())) {
            return false;
        }
        return f2699e.containsKey(uri.getHost());
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        if (message != null && message.what == 11) {
            Object obj = message.obj;
            if (obj instanceof a) {
                try {
                    a((a) obj);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.d.b
    public void a(String str, JSONObject jSONObject) {
        c(str, jSONObject);
    }
}
