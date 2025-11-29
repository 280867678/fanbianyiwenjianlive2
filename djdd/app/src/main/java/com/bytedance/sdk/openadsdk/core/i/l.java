package com.bytedance.sdk.openadsdk.core.i;

import android.text.TextUtils;
import com.ali.auth.third.core.model.Constants;
import com.bytedance.sdk.openadsdk.core.e.p;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.widget.webview.a.a;
import com.bytedance.sdk.openadsdk.downloadnew.a.d;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.u;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TTSdkSettings.java */
/* loaded from: classes.dex */
public class l implements e {
    private String B;
    private String C;
    private int D;
    private int E;

    /* renamed from: c  reason: collision with root package name */
    private String f2275c;

    /* renamed from: e  reason: collision with root package name */
    private String f2277e;

    /* renamed from: h  reason: collision with root package name */
    private String f2280h;
    private String x;
    private String y;

    /* renamed from: a  reason: collision with root package name */
    private Map<String, a> f2273a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private Map<String, m> f2274b = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private Set<String> f2276d = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    private Set<String> f2278f = Collections.synchronizedSet(new HashSet());

    /* renamed from: g  reason: collision with root package name */
    private List<g> f2279g = new CopyOnWriteArrayList();

    /* renamed from: i  reason: collision with root package name */
    private int f2281i = 1;

    /* renamed from: j  reason: collision with root package name */
    private int f2282j = 0;

    /* renamed from: k  reason: collision with root package name */
    private int f2283k = 1;
    private String l = m1434("콸켋헎\uffd1콴켔헓ﾐ켵켉헂ﾍ콰켁헗").intern();
    private int m = 0;
    private String n = m1434("콸켋헎\uffd1콳켑헂ﾈ콾켍햍ﾞ콫켔헎ﾞ콩켏헆ﾋ").intern();
    private int o = 1;
    private int p = 30;
    private int q = 1;
    private int r = 30;
    private int s = 10;
    private int t = 1;
    private int u = 0;
    private int v = 5;
    private int w = 2;
    private int z = 1;
    private int A = 5;
    private int F = 0;
    private long G = 0;
    private Set<String> H = Collections.synchronizedSet(new HashSet());
    private Set<String> I = Collections.synchronizedSet(new HashSet());
    private long J = Constants.mBusyControlThreshold;
    private int K = 50;
    private int L = 30;
    private int M = 5;
    private int N = t.T_HOUR;

    private void K() {
        if (!TextUtils.isEmpty(this.f2277e)) {
            try {
                JSONArray jSONArray = new JSONArray(this.f2277e);
                int length = jSONArray.length();
                if (length > 0) {
                    this.f2278f.clear();
                    for (int i2 = 0; i2 < length; i2++) {
                        this.f2278f.add((String) jSONArray.opt(i2));
                    }
                }
            } catch (Exception unused) {
            }
            try {
                a.a(this.f2278f);
            } catch (Throwable unused2) {
            }
        }
    }

    private void L() {
        if (!TextUtils.isEmpty(this.f2275c)) {
            try {
                JSONArray jSONArray = new JSONArray(this.f2275c);
                int length = jSONArray.length();
                if (length > 0) {
                    this.f2274b.clear();
                    for (int i2 = 0; i2 < length; i2++) {
                        m c2 = c(jSONArray.optJSONObject(i2));
                        if (c2 != null) {
                            this.f2274b.put(c2.f2284a, c2);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    private ab M() {
        return ab.a(m1434("콯켐헼ﾌ콿켏헼ﾌ콾켐헗ﾖ콵켃헐").intern(), n.a());
    }

    private int a(boolean z) {
        return z ? 20 : 5;
    }

    private static a b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString(m1434("콸켋헇ﾚ콄켍헇").intern());
        int optInt = jSONObject.optInt(m1434("콺켑헗ﾐ콄켔헏ﾞ콢").intern(), 1);
        String intern = m1434("콭켋헊ﾜ콾켻헀ﾐ콵켐헑ﾐ콷").intern();
        int optInt2 = jSONObject.optInt(intern, 1);
        int optInt3 = jSONObject.optInt(m1434("콩켒헼ﾏ콩켁헏ﾐ콺케").intern(), 2);
        int optInt4 = jSONObject.optInt(m1434("콵켒헼ﾏ콩켁헏ﾐ콺케").intern(), 1);
        int optInt5 = jSONObject.optInt(m1434("콩켁헂ﾛ콄켒헊ﾛ콾켋헼ﾙ콩켋헎ﾠ콸켅헀ﾗ콾").intern(), 1);
        int optInt6 = jSONObject.optInt(m1434("콫켖헌ﾏ콴켖헗ﾖ콴켊헼ﾈ콺켐헀ﾗ콲켊헄").intern(), 100);
        int optInt7 = jSONObject.optInt(m1434("콨켏헊ﾏ콄켐헊ﾒ콾켻헇ﾖ콨켔헏ﾞ콢켁헇").intern(), 0);
        int optInt8 = jSONObject.optInt(m1434("콭켍헇ﾚ콴켻헐ﾔ콲켔헼ﾍ콾켗헖ﾓ콯").intern(), 2);
        int optInt9 = jSONObject.optInt(m1434("콩켁헄ﾠ콸켖헆ﾞ콯켍헕ﾚ콄켇헌ﾑ콯켖헌ﾓ").intern(), 1);
        int optInt10 = jSONObject.optInt(m1434("콫켈헂ﾆ콄켆헂ﾍ콄켗헋ﾐ콬켻헗ﾖ콶켁").intern(), 3);
        int optInt11 = jSONObject.optInt(m1434("콩켒헼ﾌ콰켍헓ﾠ콯켍헎ﾚ").intern(), -1);
        int optInt12 = jSONObject.optInt(m1434("콾켊헇ﾜ콺켖헇ﾠ콸켈헌ﾌ콾켻헗ﾖ콶켁").intern(), -1);
        int optInt13 = jSONObject.optInt(m1434("콫켈헂ﾆ콺켆헏ﾚ콄켁헍ﾛ콸켅헑ﾛ콄켇헏ﾐ콨켁헼ﾋ콲켉헆").intern(), -1);
        int optInt14 = jSONObject.optInt(intern, 2);
        int optInt15 = jSONObject.optInt(m1434("콲켂헼ﾌ콳켋헔ﾠ콬켍헍").intern(), 1);
        int optInt16 = jSONObject.optInt(m1434("콨켔헼ﾏ콩켁헏ﾐ콺케").intern(), 0);
        int optInt17 = jSONObject.optInt(m1434("콨켐헌ﾏ콄켐헊ﾒ콾").intern(), d.g.a.a.a.DEFAULT_RETRY_SLEEP_TIME_MILLIS);
        int optInt18 = jSONObject.optInt(m1434("콵켅헗ﾖ콭켁헼ﾏ콷켅헚ﾞ콹켈헆ﾠ콿켁헏ﾞ콢").intern(), 2);
        int optInt19 = jSONObject.optInt(m1434("콯켍헎ﾚ콄켋헖ﾋ콄켇헌ﾑ콯켖헌ﾓ").intern(), -1);
        int optInt20 = jSONObject.optInt(m1434("콫켈헂ﾆ콺켆헏ﾚ콄케헖ﾍ콺켐헊ﾐ콵켻헗ﾖ콶켁").intern(), 20);
        int optInt21 = jSONObject.optInt(m1434("콫켈헂ﾆ콺켆헏ﾚ콄켇헏ﾐ콨켁헼ﾋ콲켉헆").intern(), -1);
        return a.a().a(optString).l(optInt).m(optInt2).n(optInt3).o(optInt4).p(optInt5).q(optInt6).r(optInt7).s(optInt8).t(optInt9).k(optInt10).j(optInt11).h(optInt12).g(optInt14).i(optInt13).u(optInt15).d(optInt16).e(optInt17).f(optInt18).c(optInt19).a(optInt21).b(optInt20).a(jSONObject.optJSONArray(m1434("콫켅헑ﾚ콵켐헼ﾋ콫켈헼ﾖ콿켗").intern()));
    }

    private static m c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString(m1434("콯켔헏ﾠ콲케").intern(), "");
        String optString2 = jSONObject.optString(m1434("콶케햖").intern(), "");
        return m.a().a(optString).b(optString2).c(jSONObject.optString(m1434("콮켖헏").intern(), ""));
    }

    private int d(JSONObject jSONObject) {
        this.D = jSONObject.optInt(m1434("콨켔헏ﾞ콨켌헼ﾓ콴켅헇ﾠ콯켝헓ﾚ").intern(), 1);
        int i2 = this.D;
        if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3) {
            return this.D;
        }
        return 1;
    }

    private int e(JSONObject jSONObject) {
        this.E = jSONObject.optInt(m1434("콨켔헏ﾞ콨켌헼ﾜ콳켁헀ﾔ콄켐헚ﾏ콾").intern(), 1);
        int i2 = this.E;
        if (i2 == 0 || i2 == 1) {
            return this.E;
        }
        return 1;
    }

    private void r(String str) {
        if (str != null) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    g gVar = new g();
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    gVar.f2249a = optJSONObject.optString(m1434("콺켇헗ﾖ콴켊").intern());
                    gVar.f2250b = optJSONObject.optString(m1434("콨켁헑ﾉ콲켇헆").intern());
                    gVar.f2251c = optJSONObject.optString(m1434("콫켅헀ﾔ콺켃헆").intern());
                    gVar.f2252d = optJSONObject.optInt(m1434("콬켅허ﾚ콮켔헼ﾖ콵켐헆ﾍ콭켅헏").intern());
                    this.f2279g.add(gVar);
                }
                f.a().b();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: ًًًٌٍَََُُِِِّٜٕٕٜٖٜٙٞٝٔٔٓٞٗٚٙٓٓٙٛٚٗٛٙٔٚ  reason: not valid java name and contains not printable characters */
    private static int m1433(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 187368039;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍَََُِّْْْٜٜٟٕٖٟٜٟٟٟٞٓٚٙٛٝٞٓٝٔٞٙٚٔ٘  reason: not valid java name and contains not printable characters */
    private static String m1434(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 53019));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53092));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54691));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public int A() {
        return this.s;
    }

    public boolean B() {
        return this.t == 1;
    }

    public boolean C() {
        return this.u == 1;
    }

    public int D() {
        return this.v;
    }

    public int E() {
        return this.w;
    }

    public List<String> F() {
        if (this.G + 172800000 < System.currentTimeMillis()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.H) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public List<String> G() {
        if (this.G + 172800000 < System.currentTimeMillis()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.I) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public boolean H() {
        return this.F == 1;
    }

    public int I() {
        return this.M;
    }

    public List<g> J() {
        return this.f2279g;
    }

    @Override // com.bytedance.sdk.openadsdk.core.i.e
    public void a() {
        boolean b2 = b.b();
        String intern = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콳켋헌ﾔ").intern();
        String intern2 = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콫켖헌ﾘ콩켁헐ﾌ콹켅헑").intern();
        String intern3 = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콹켅헀ﾔ콄케헊ﾞ콷켋헄").intern();
        String intern4 = m1434("콶켅헛").intern();
        String intern5 = m1434("콿켑헑ﾞ콯켍헌ﾑ").intern();
        String intern6 = m1434("콣켔헂ﾋ콳").intern();
        int i2 = 0;
        if (b2) {
            String intern7 = m1434("콯켐헼ﾌ콿켏헼ﾌ콾켐헗ﾖ콵켃헐").intern();
            this.f2280h = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, intern6, "");
            this.J = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, intern5, (long) Constants.mBusyControlThreshold);
            this.K = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, intern4, 50);
            this.f2281i = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, intern3, 1);
            this.f2282j = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, intern2, 0);
            this.f2283k = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, intern, 1);
            this.l = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콳켋헌ﾔ콄켋헓ﾏ콴켻헂ﾍ콼콕").intern(), m1434("콸켋헎\uffd1콴켔헓ﾐ켵켉헂ﾍ콰켁헗").intern());
            this.m = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콳켋헌ﾔ콄켋헓ﾏ콴켻헂ﾍ콼콐").intern(), 0);
            this.n = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콳켋헌ﾔ콄켌헖ﾞ콬켁헊ﾠ콺켖헄ￎ").intern(), m1434("콸켋헎\uffd1콳켑헂ﾈ콾켍햍ﾞ콫켔헎ﾞ콩켏헆ﾋ").intern());
            this.o = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콿켈헼ﾑ콾켐헔ﾐ콩켏").intern(), 1);
            this.p = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콿켈헼ﾌ콲켞헆").intern(), 30);
            this.q = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콾켊헂ﾝ콷켁헼ﾖ콵켗헗ﾞ콷켈헼ﾞ콼켅헊ﾑ").intern(), 1);
            this.r = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콲켊헐ﾋ콺켈헏ﾠ콺켃헂ﾖ콵켻헗ﾖ콶켁").intern(), 30);
            this.s = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콲켊헐ﾋ콺켈헏ﾠ콺켃헂ﾖ콵켻헗ﾖ콶켁헼ﾑ콾켜헗").intern(), 10);
            this.t = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콨켐헌ﾍ콺켃헆ﾠ콲켊헗ﾚ콩켊헂ﾓ").intern(), 1);
            this.u = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콩켁헐ﾊ콶켁헼ﾑ콴켐헊ﾙ콢켻헐ﾈ콲켐헀ﾗ").intern(), 0);
            this.v = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콩켁헐ﾊ콶켁헼ﾑ콴켐헊ﾙ콢켻헗ﾖ콶켁").intern(), 5);
            this.w = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콩켁헐ﾊ콶켁헼ﾑ콴켐헊ﾙ콢켻헀ﾐ콮켊헗").intern(), 2);
            this.L = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콫켋헐ﾠ콸켅헀ﾗ콾켻헗ﾖ콶켁").intern(), 30);
            this.M = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콭켆헗ﾋ").intern(), 5);
            this.N = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콽켁헗ﾜ콳켻헗ﾚ콶켔헏ﾞ콯켁").intern(), (int) t.T_HOUR);
            this.f2277e = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, m1434("콯켁헎ﾏ콷켅헗ﾚ콄켍헇ﾌ").intern(), (String) null);
            this.x = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, m1434("콺켆헼ﾋ콾켗헗ﾠ콭켁헑ﾌ콲켋헍").intern(), (String) null);
            this.y = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, m1434("콺켆헼ﾋ콾켗헗ﾠ콫켅헑ﾞ콶").intern(), (String) null);
            this.z = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콬켁헁ﾠ콲켊헅ﾐ콄켓헊ﾙ콲켻헆ﾑ콺켆헏ﾚ").intern(), 1);
            this.A = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콬켁헁ﾠ콲켊헅ﾐ콄켔헂ﾘ콾켻헀ﾐ콮켊헗").intern(), 5);
            this.B = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, m1434("콫켝헏ﾐ콺케헼ﾗ켮").intern(), (String) null);
            this.C = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, m1434("콫켈헂ﾆ콺켆헏ﾚ콗켋헂ﾛ콓콑헶ﾍ콷").intern(), (String) null);
            this.D = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콨켔헏ﾞ콨켌헼ﾓ콴켅헇ﾠ콯켝헓ﾚ").intern(), 1);
            this.E = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콨켔헏ﾞ콨켌헼ﾜ콳켁헀ﾔ콄켐헚ﾏ콾").intern(), 1);
            this.f2275c = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, m1434("콯켔헏ﾠ콲켊헅ﾐ콨").intern(), (String) null);
            this.F = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콺켔헓ﾠ콷켍헐ﾋ콄켇헌ﾑ콯켖헌ﾓ").intern(), 0);
            this.G = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern7, m1434("콳켍헗ﾠ콺켔헓ﾠ콷켍헐ﾋ콄켐헊ﾒ콾").intern(), 0L);
            this.H.clear();
            Set<String> b3 = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, m1434("콳켍헗ﾠ콺켔헓ﾠ콷켍헐ﾋ콄케헂ﾋ콺").intern(), (Set<String>) null);
            if (b3 != null && !b3.isEmpty()) {
                for (String str : b3) {
                    this.H.add(str);
                }
            }
            this.I.clear();
            Set<String> b4 = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, m1434("콨켇헋ﾚ콶켁헼ﾓ콲켗헗ﾠ콿켅헗ﾞ").intern(), (Set<String>) null);
            if (b4 != null && !b4.isEmpty()) {
                for (String str2 : b4) {
                    this.I.add(str2);
                }
            }
            r(com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, m1434("콫켑헐ﾗ콄켇헌ﾑ콽켍헄").intern(), (String) null));
            K();
            L();
            String b5 = com.bytedance.sdk.openadsdk.multipro.d.a.b(intern7, m1434("콺케헼ﾌ콷켋헗ﾠ콸켋헍ﾙ").intern(), (String) null);
            if (!TextUtils.isEmpty(b5)) {
                try {
                    JSONArray jSONArray = new JSONArray(b5);
                    int length = jSONArray.length();
                    if (length > 0) {
                        this.f2273a.clear();
                        while (i2 < length) {
                            a b6 = b(jSONArray.optJSONObject(i2));
                            if (b6 != null) {
                                this.f2273a.put(b6.f2215a, b6);
                            }
                            i2++;
                        }
                    }
                } catch (Exception unused) {
                }
            }
            d.b();
            return;
        }
        ab M = M();
        this.f2280h = M.b(intern6, "");
        this.J = M.b(intern5, Constants.mBusyControlThreshold);
        this.K = M.b(intern4, 50);
        this.f2281i = M.b(intern3, 1);
        this.f2282j = M.b(intern2, 0);
        this.f2283k = M.b(intern, 1);
        this.l = M.b(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콳켋헌ﾔ콄켋헓ﾏ콴켻헂ﾍ콼콕").intern(), m1434("콸켋헎\uffd1콴켔헓ﾐ켵켉헂ﾍ콰켁헗").intern());
        this.m = M.b(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콳켋헌ﾔ콄켋헓ﾏ콴켻헂ﾍ콼콐").intern(), 0);
        this.n = M.b(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콳켋헌ﾔ콄켌헖ﾞ콬켁헊ﾠ콺켖헄ￎ").intern(), m1434("콸켋헎\uffd1콳켑헂ﾈ콾켍햍ﾞ콫켔헎ﾞ콩켏헆ﾋ").intern());
        this.o = M.b(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콿켈헼ﾑ콾켐헔ﾐ콩켏").intern(), 1);
        this.p = M.b(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콿켈헼ﾌ콲켞헆").intern(), 30);
        this.q = M.b(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콾켊헂ﾝ콷켁헼ﾖ콵켗헗ﾞ콷켈헼ﾞ콼켅헊ﾑ").intern(), 1);
        this.r = M.b(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콲켊헐ﾋ콺켈헏ﾠ콺켃헂ﾖ콵켻헗ﾖ콶켁").intern(), 30);
        this.s = M.b(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콲켊헐ﾋ콺켈헏ﾠ콺켃헂ﾖ콵켻헗ﾖ콶켁헼ﾑ콾켜헗").intern(), 10);
        this.t = M.b(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콨켐헌ﾍ콺켃헆ﾠ콲켊헗ﾚ콩켊헂ﾓ").intern(), 1);
        this.u = M.b(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콩켁헐ﾊ콶켁헼ﾑ콴켐헊ﾙ콢켻헐ﾈ콲켐헀ﾗ").intern(), 0);
        this.w = M.b(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콩켁헐ﾊ콶켁헼ﾑ콴켐헊ﾙ콢켻헀ﾐ콮켊헗").intern(), 2);
        this.v = M.b(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콩켁헐ﾊ콶켁헼ﾑ콴켐헊ﾙ콢켻헗ﾖ콶켁").intern(), 5);
        this.L = M.b(m1434("콫켋헐ﾠ콸켅헀ﾗ콾켻헗ﾖ콶켁").intern(), 30);
        this.N = M.b(m1434("콽켁헗ﾜ콳켻헗ﾚ콶켔헏ﾞ콯켁").intern(), t.T_HOUR);
        this.x = M.a(m1434("콺켆헼ﾋ콾켗헗ﾠ콭켁헑ﾌ콲켋헍").intern());
        this.y = M.a(m1434("콺켆헼ﾋ콾켗헗ﾠ콫켅헑ﾞ콶").intern());
        this.M = M.b(m1434("콭켆헗ﾋ").intern(), 5);
        this.f2277e = M.b(m1434("콯켁헎ﾏ콷켅헗ﾚ콄켍헇ﾌ").intern(), (String) null);
        this.z = M.b(m1434("콬켁헁ﾠ콲켊헅ﾐ콄켓헊ﾙ콲켻헆ﾑ콺켆헏ﾚ").intern(), 1);
        this.A = M.b(m1434("콬켁헁ﾠ콲켊헅ﾐ콄켔헂ﾘ콾켻헀ﾐ콮켊헗").intern(), 5);
        this.B = M.b(m1434("콫켝헏ﾐ콺케헼ﾗ켮").intern(), (String) null);
        this.C = M.b(m1434("콫켈헂ﾆ콺켆헏ﾚ콗켋헂ﾛ콓콑헶ﾍ콷").intern(), (String) null);
        this.D = M.b(m1434("콨켔헏ﾞ콨켌헼ﾓ콴켅헇ﾠ콯켝헓ﾚ").intern(), 1);
        this.E = M.b(m1434("콨켔헏ﾞ콨켌헼ﾜ콳켁헀ﾔ콄켐헚ﾏ콾").intern(), 1);
        this.f2275c = M.b(m1434("콯켔헏ﾠ콲켊헅ﾐ콨").intern(), (String) null);
        this.F = M.b(m1434("콺켔헓ﾠ콷켍헐ﾋ콄켇헌ﾑ콯켖헌ﾓ").intern(), 0);
        this.G = M.b(m1434("콳켍헗ﾠ콺켔헓ﾠ콷켍헐ﾋ콄켐헊ﾒ콾").intern(), 0L);
        this.H.clear();
        Set<String> b7 = M.b(m1434("콳켍헗ﾠ콺켔헓ﾠ콷켍헐ﾋ콄케헂ﾋ콺").intern(), (Set<String>) null);
        if (b7 != null && !b7.isEmpty()) {
            for (String str3 : b7) {
                this.H.add(str3);
            }
        }
        this.I.clear();
        Set<String> b8 = M.b(m1434("콨켇헋ﾚ콶켁헼ﾓ콲켗헗ﾠ콿켅헗ﾞ").intern(), (Set<String>) null);
        if (b8 != null && !b8.isEmpty()) {
            for (String str4 : b8) {
                this.I.add(str4);
            }
        }
        r(M.b(m1434("콫켑헐ﾗ콄켇헌ﾑ콽켍헄").intern(), (String) null));
        K();
        L();
        String b9 = M.b(m1434("콺케헼ﾌ콷켋헗ﾠ콸켋헍ﾙ").intern(), (String) null);
        if (!TextUtils.isEmpty(b9)) {
            try {
                JSONArray jSONArray2 = new JSONArray(b9);
                int length2 = jSONArray2.length();
                if (length2 > 0) {
                    this.f2273a.clear();
                    while (i2 < length2) {
                        a b10 = b(jSONArray2.optJSONObject(i2));
                        if (b10 != null) {
                            this.f2273a.put(b10.f2215a, b10);
                        }
                        i2++;
                    }
                }
            } catch (Exception unused2) {
            }
        }
        d.b();
    }

    public String f() {
        return this.f2280h;
    }

    public long g() {
        return this.J;
    }

    public int h() {
        return this.K;
    }

    public int i() {
        return this.L;
    }

    public int j() {
        return this.N;
    }

    public int k() {
        return this.A;
    }

    public String l() {
        return this.B;
    }

    public String m() {
        return this.C;
    }

    public int n() {
        return this.D;
    }

    public int o() {
        return this.E;
    }

    public boolean p() {
        return n() != 0;
    }

    public boolean q() {
        return o() == 1;
    }

    public boolean s() {
        return this.f2281i == 1;
    }

    public boolean t() {
        return this.f2282j == 1;
    }

    public boolean u() {
        return this.f2283k == 1;
    }

    public String v() {
        return this.l;
    }

    public int w() {
        return this.m;
    }

    public String x() {
        return this.n;
    }

    public int y() {
        return this.q;
    }

    public int z() {
        return this.r;
    }

    private a s(String str) {
        return a.a().a(str).l(1).m(!this.f2276d.contains(str) ? 1 : 0).n(2).o(1).p(1).q(100).r(0).t(1).k(3).j(-1).h(-1).g(2).i(-1).u(1).c(-1).a(-1).b(20).a((JSONArray) null);
    }

    public int f(String str) {
        return str == null ? d.g.a.a.a.DEFAULT_RETRY_SLEEP_TIME_MILLIS : n.h().p(String.valueOf(str)).r;
    }

    public int g(String str) {
        return n.h().p(String.valueOf(str)).l;
    }

    public JSONArray h(String str) {
        try {
            a p = n.h().p(String.valueOf(str));
            if (!(p == null || p.w == null)) {
                JSONArray jSONArray = new JSONArray();
                for (String str2 : p.w) {
                    p a2 = a.a(str2);
                    if (a2 != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(m1434("콲케").intern(), a2.b());
                        jSONObject.put(m1434("콶케햖").intern(), a2.c());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public boolean i(String str) {
        try {
            a p = n.h().p(String.valueOf(str));
            if (p != null) {
                return p.w != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public int j(String str) {
        return p(String.valueOf(str)).f2223i;
    }

    public int k(String str) {
        return p(str).f2225k;
    }

    public int l(String str) {
        if (str == null) {
            return -1;
        }
        return n.h().p(String.valueOf(str)).m;
    }

    public int m(String str) {
        if (str == null) {
            return 20;
        }
        return n.h().p(String.valueOf(str)).u;
    }

    public int n(String str) {
        if (str == null) {
            return -1;
        }
        return n.h().p(String.valueOf(str)).n;
    }

    public boolean o(String str) {
        return str == null || n.h().p(String.valueOf(str)).f2220f == 1;
    }

    public a p(String str) {
        a aVar = this.f2273a.get(str);
        return aVar == null ? s(str) : aVar;
    }

    public void q(String str) {
        this.f2276d.add(str);
    }

    public String d() {
        return this.x;
    }

    public String e() {
        return this.y;
    }

    public boolean d(String str) {
        return str == null || n.h().p(String.valueOf(str)).p == 1;
    }

    public boolean e(String str) {
        return str == null || n.h().p(String.valueOf(str)).q == 0;
    }

    public int d(int i2) {
        return p(String.valueOf(i2)).f2224j;
    }

    public int c() {
        return this.p * 1024 * 1024;
    }

    public int c(String str) {
        return p(String.valueOf(str)).t;
    }

    public int c(int i2) {
        return p(String.valueOf(i2)).f2216b;
    }

    public boolean r() {
        return this.z == 1;
    }

    public int b() {
        return this.o;
    }

    public boolean b(String str) {
        return p(String.valueOf(str)).f2222h == 1;
    }

    public boolean b(int i2) {
        return i2 != 0 && n.h().p(String.valueOf(i2)).o == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03f1  */
    @Override // com.bytedance.sdk.openadsdk.core.i.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(@a.b.a.g0 org.json.JSONObject r11) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.i.l.a(org.json.JSONObject):void");
    }

    private void a(m mVar) {
        a.a(mVar);
    }

    private void a(String str, String str2) {
        boolean b2 = b.b();
        String intern = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콲켊헐ﾋ콺켈헏ﾠ콺켃헂ﾖ콵켻헗ﾖ콶켁헼ﾑ콾켜헗").intern();
        String intern2 = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콲켊헐ﾋ콺켈헏ﾠ콺켃헂ﾖ콵켻헗ﾖ콶켁").intern();
        String intern3 = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콾켊헂ﾝ콷켁헼ﾖ콵켗헗ﾞ콷켈헼ﾞ콼켅헊ﾑ").intern();
        String intern4 = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콿켈헼ﾌ콲켞헆").intern();
        String intern5 = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콿켈헼ﾑ콾켐헔ﾐ콩켏").intern();
        String intern6 = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콳켋헌ﾔ콄켌헖ﾞ콬켁헊ﾠ콺켖헄ￎ").intern();
        String intern7 = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콳켋헌ﾔ콄켋헓ﾏ콴켻헂ﾍ콼콐").intern();
        String intern8 = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콳켋헌ﾔ콄켋헓ﾏ콴켻헂ﾍ콼콕").intern();
        String intern9 = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콳켋헌ﾔ").intern();
        String intern10 = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콫켖헌ﾘ콩켁헐ﾌ콹켅헑").intern();
        String intern11 = m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콹켅헀ﾔ콄케헊ﾞ콷켋헄").intern();
        String intern12 = m1434("콶켅헛").intern();
        String intern13 = m1434("콿켑헑ﾞ콯켍헌ﾑ").intern();
        String intern14 = m1434("콣켔헂ﾋ콳").intern();
        if (b2) {
            String str3 = this.f2280h;
            String intern15 = m1434("콯켐헼ﾌ콿켏헼ﾌ콾켐헗ﾖ콵켃헐").intern();
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern14, str3);
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern13, Long.valueOf(this.J));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern12, Integer.valueOf(this.K));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern11, Integer.valueOf(this.f2281i));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern10, Integer.valueOf(this.f2282j));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern9, Integer.valueOf(this.f2283k));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern8, this.l);
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern7, Integer.valueOf(this.m));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern6, this.n);
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern5, Integer.valueOf(this.o));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern4, Integer.valueOf(this.p));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern3, Integer.valueOf(this.q));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern2, Integer.valueOf(this.r));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, intern, Integer.valueOf(this.s));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콨켐헌ﾍ콺켃헆ﾠ콲켊헗ﾚ콩켊헂ﾓ").intern(), Integer.valueOf(this.t));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콩켁헐ﾊ콶켁헼ﾑ콴켐헊ﾙ콢켻헐ﾈ콲켐헀ﾗ").intern(), Integer.valueOf(this.u));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콩켁헐ﾊ콶켁헼ﾑ콴켐헊ﾙ콢켻헗ﾖ콶켁").intern(), Integer.valueOf(this.v));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콩켁헐ﾊ콶켁헼ﾑ콴켐헊ﾙ콢켻헀ﾐ콮켊헗").intern(), Integer.valueOf(this.w));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콫켋헐ﾠ콸켅헀ﾗ콾켻헗ﾖ콶켁").intern(), Integer.valueOf(this.L));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콭켆헗ﾋ").intern(), Integer.valueOf(this.M));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콽켁헗ﾜ콳켻헗ﾚ콶켔헏ﾞ콯켁").intern(), Integer.valueOf(this.N));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콬켁헁ﾠ콲켊헅ﾐ콄켓헊ﾙ콲켻헆ﾑ콺켆헏ﾚ").intern(), Integer.valueOf(this.z));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콬켁헁ﾠ콲켊헅ﾐ콄켔헂ﾘ콾켻헀ﾐ콮켊헗").intern(), Integer.valueOf(this.A));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콨켔헏ﾞ콨켌헼ﾓ콴켅헇ﾠ콯켝헓ﾚ").intern(), Integer.valueOf(this.D));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콨켔헏ﾞ콨켌헼ﾜ콳켁헀ﾔ콄켐헚ﾏ콾").intern(), Integer.valueOf(this.E));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콫켝헏ﾐ콺케헼ﾗ켮").intern(), this.B);
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콫켈헂ﾆ콺켆헏ﾚ콗켋헂ﾛ콓콑헶ﾍ콷").intern(), this.C);
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콺켔헓ﾠ콷켍헐ﾋ콄켇헌ﾑ콯켖헌ﾓ").intern(), Integer.valueOf(this.F));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콳켍헗ﾠ콺켔헓ﾠ콷켍헐ﾋ콄켐헊ﾒ콾").intern(), Long.valueOf(this.G));
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콳켍헗ﾠ콺켔헓ﾠ콷켍헐ﾋ콄케헂ﾋ콺").intern(), this.H);
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콨켇헋ﾚ콶켁헼ﾓ콲켗헗ﾠ콿켅헗ﾞ").intern(), this.I);
            if (!TextUtils.isEmpty(this.x)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콺켆헼ﾋ콾켗헗ﾠ콭켁헑ﾌ콲켋헍").intern(), this.x);
            }
            if (!TextUtils.isEmpty(this.y)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콺켆헼ﾋ콾켗헗ﾠ콫켅헑ﾞ콶").intern(), this.y);
            }
            if (!TextUtils.isEmpty(str2)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콫켑헐ﾗ콄켇헌ﾑ콽켍헄").intern(), str2);
            }
            if (!TextUtils.isEmpty(str)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콺케헼ﾌ콷켋헗ﾠ콸켋헍ﾙ").intern(), str);
            }
            if (!TextUtils.isEmpty(this.f2277e)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콯켁헎ﾏ콷켅헗ﾚ콄켍헇ﾌ").intern(), this.f2277e);
            }
            if (!TextUtils.isEmpty(this.f2275c)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a(intern15, m1434("콯켔헏ﾠ콲켊헅ﾐ콨").intern(), this.f2275c);
                return;
            }
            return;
        }
        ab M = M();
        M.a(intern14, this.f2280h);
        M.a(intern13, this.J);
        M.a(intern12, this.K);
        M.a(intern11, this.f2281i);
        M.a(intern10, this.f2282j);
        M.a(intern9, this.f2283k);
        M.a(intern8, this.l);
        M.a(intern7, this.m);
        M.a(intern6, this.n);
        M.a(intern5, this.o);
        M.a(intern4, this.p);
        M.a(intern3, this.q);
        M.a(intern2, this.r);
        M.a(intern, this.s);
        M.a(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콨켐헌ﾍ콺켃헆ﾠ콲켊헗ﾚ콩켊헂ﾓ").intern(), this.t);
        M.a(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콩켁헐ﾊ콶켁헼ﾑ콴켐헊ﾙ콢켻헐ﾈ콲켐헀ﾗ").intern(), this.u);
        M.a(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콩켁헐ﾊ콶켁헼ﾑ콴켐헊ﾙ콢켻헗ﾖ콶켁").intern(), this.v);
        M.a(m1434("콿켋헔ﾑ콷켋헂ﾛ콄켇헌ﾑ콽켍헄ﾠ콩켁헐ﾊ콶켁헼ﾑ콴켐헊ﾙ콢켻헀ﾐ콮켊헗").intern(), this.w);
        M.a(m1434("콫켋헐ﾠ콸켅헀ﾗ콾켻헗ﾖ콶켁").intern(), this.L);
        M.a(m1434("콽켁헗ﾜ콳켻헗ﾚ콶켔헏ﾞ콯켁").intern(), this.N);
        M.a(m1434("콬켁헁ﾠ콲켊헅ﾐ콄켓헊ﾙ콲켻헆ﾑ콺켆헏ﾚ").intern(), this.z);
        M.a(m1434("콬켁헁ﾠ콲켊헅ﾐ콄켔헂ﾘ콾켻헀ﾐ콮켊헗").intern(), this.A);
        M.a(m1434("콫켝헏ﾐ콺케헼ﾗ켮").intern(), this.B);
        M.a(m1434("콫켈헂ﾆ콺켆헏ﾚ콗켋헂ﾛ콓콑헶ﾍ콷").intern(), this.C);
        M.a(m1434("콨켔헏ﾞ콨켌헼ﾓ콴켅헇ﾠ콯켝헓ﾚ").intern(), this.D);
        M.a(m1434("콨켔헏ﾞ콨켌헼ﾜ콳켁헀ﾔ콄켐헚ﾏ콾").intern(), this.E);
        M.a(m1434("콺켔헓ﾠ콷켍헐ﾋ콄켇헌ﾑ콯켖헌ﾓ").intern(), this.F);
        M.a(m1434("콳켍헗ﾠ콺켔헓ﾠ콷켍헐ﾋ콄켐헊ﾒ콾").intern(), this.G);
        M.a(m1434("콳켍헗ﾠ콺켔헓ﾠ콷켍헐ﾋ콄케헂ﾋ콺").intern(), this.H);
        M.a(m1434("콨켇헋ﾚ콶켁헼ﾓ콲켗헗ﾠ콿켅헗ﾞ").intern(), this.I);
        if (!TextUtils.isEmpty(this.x)) {
            M.a(m1434("콺켆헼ﾋ콾켗헗ﾠ콭켁헑ﾌ콲켋헍").intern(), this.x);
        }
        if (!TextUtils.isEmpty(this.y)) {
            M.a(m1434("콺켆헼ﾋ콾켗헗ﾠ콫켅헑ﾞ콶").intern(), this.y);
        }
        M.a(m1434("콭켆헗ﾋ").intern(), this.M);
        if (!TextUtils.isEmpty(str2)) {
            M.a(m1434("콫켑헐ﾗ콄켇헌ﾑ콽켍헄").intern(), str2);
        }
        if (!TextUtils.isEmpty(str)) {
            M.a(m1434("콺케헼ﾌ콷켋헗ﾠ콸켋헍ﾙ").intern(), str);
        }
        if (!TextUtils.isEmpty(this.f2277e)) {
            M.a(m1434("콯켁헎ﾏ콷켅헗ﾚ콄켍헇ﾌ").intern(), this.f2277e);
        }
        if (!TextUtils.isEmpty(this.f2275c)) {
            M.a(m1434("콯켔헏ﾠ콲켊헅ﾐ콨").intern(), this.f2275c);
        }
    }

    public boolean a(int i2) {
        return p(String.valueOf(i2)).f2217c == 1;
    }

    public boolean a(String str) {
        int i2 = n.h().p(String.valueOf(str)).f2219e;
        if (i2 == 1) {
            return u.d(n.a());
        }
        if (i2 == 2) {
            return u.c(n.a()) != 0;
        }
        if (i2 != 3) {
        }
        return false;
    }

    public int a(String str, boolean z) {
        if (str == null) {
            return a(z);
        }
        int i2 = n.h().p(String.valueOf(str)).v;
        return i2 != -1 ? i2 : a(z);
    }
}
