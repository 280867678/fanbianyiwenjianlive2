package tencent.p740x3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import tencent.p676v1.C5708a;

/* renamed from: tencent.x3.w3 */
/* loaded from: classes.dex */
public final class C6639w3 extends AbstractC6601t6 {

    /* renamed from: b */
    public final int f24798b;

    /* renamed from: c */
    public final String f24799c;

    /* renamed from: d */
    public final long f24800d;

    /* renamed from: e */
    public final String f24801e;

    /* renamed from: f */
    public final String f24802f;

    /* renamed from: g */
    public final String f24803g;

    /* renamed from: h */
    public final int f24804h;

    /* renamed from: i */
    public final int f24805i;

    /* renamed from: j */
    public final String f24806j;

    /* renamed from: k */
    public final String f24807k;

    /* renamed from: l */
    public final Map<String, String> f24808l;

    /* renamed from: m */
    public final Map<String, String> f24809m;

    /* renamed from: n */
    public int f24810n;

    /* renamed from: o */
    public List<C6578r7> f24811o;

    public C6639w3(int i, String str, long j, String str2, String str3, String str4, int i2, int i3, Map<String, String> map, Map<String, String> map2, int i4, List<C6578r7> list, String str5, String str6) {
        this.f24798b = i;
        this.f24799c = str;
        this.f24800d = j;
        this.f24801e = str2 == null ? "" : str2;
        this.f24802f = str3 == null ? "" : str3;
        this.f24803g = str4 == null ? "" : str4;
        this.f24804h = i2;
        this.f24805i = i3;
        this.f24808l = map == null ? new HashMap<>() : map;
        this.f24809m = map2 == null ? new HashMap<>() : map2;
        this.f24810n = i4;
        this.f24811o = list == null ? new ArrayList<>() : list;
        this.f24806j = str5 != null ? C5708a.m2863w(str5) : "";
        this.f24807k = str6 == null ? "" : str6;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.error.id", this.f24798b);
        a.put("fl.error.name", this.f24799c);
        a.put("fl.error.timestamp", this.f24800d);
        a.put("fl.error.message", this.f24801e);
        a.put("fl.error.class", this.f24802f);
        a.put("fl.error.type", this.f24804h);
        a.put("fl.crash.report", this.f24803g);
        a.put("fl.crash.platform", this.f24805i);
        a.put("fl.error.user.crash.parameter", C5708a.m2897f(this.f24809m));
        a.put("fl.error.sdk.crash.parameter", C5708a.m2897f(this.f24808l));
        a.put("fl.breadcrumb.version", this.f24810n);
        JSONArray jSONArray = new JSONArray();
        List<C6578r7> list = this.f24811o;
        if (list != null) {
            for (C6578r7 r7Var : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fl.breadcrumb.message", r7Var.f24611a);
                jSONObject.put("fl.breadcrumb.timestamp", r7Var.f24612b);
                jSONArray.put(jSONObject);
            }
        }
        a.put("fl.breadcrumb", jSONArray);
        a.put("fl.nativecrash.minidump", this.f24806j);
        a.put("fl.nativecrash.logcat", this.f24807k);
        return a;
    }
}
