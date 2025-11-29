package cn.jiguang.p092ay;

import android.text.TextUtils;
import cn.jiguang.p093az.C1001b;
import cn.jiguang.p095ba.C1025j;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.ay.c */
/* loaded from: classes.dex */
public class C0999c {

    /* renamed from: a */
    public static final String f5479a = C1025j.m20424a("cGx1Z2luSWQ=");

    /* renamed from: b */
    public static final String f5480b = C1025j.m20424a("cGx1Z2luTmFtZQ==");

    /* renamed from: c */
    public static final String f5481c = C1025j.m20424a("dmVyc2lvbg==");

    /* renamed from: d */
    public static final String f5482d = C1025j.m20424a("dmVyc2lvbk5hbWU=");

    /* renamed from: e */
    public static final String f5483e = C1025j.m20424a("bWQ1");

    /* renamed from: f */
    public static final String f5484f = C1025j.m20424a("ZG93bmxvYWRVcmw=");

    /* renamed from: g */
    public static final String f5485g = C1025j.m20424a("ZmlsZU5hbWU=");

    /* renamed from: h */
    public static final String f5486h = C1025j.m20424a("ZmlsZVNpemU=");

    /* renamed from: i */
    public static final String f5487i = C1025j.m20424a("ZGVzYw==");

    /* renamed from: j */
    public static final String f5488j = C1025j.m20424a("c3RhdHVz");

    /* renamed from: k */
    public static final String f5489k = C1025j.m20424a("cmVwb3J0U3dpdGNo");

    /* renamed from: l */
    public static final String f5490l = C1025j.m20424a("bXVsdHlTd2l0Y2g=");

    /* renamed from: o */
    public int f5493o;

    /* renamed from: q */
    public int f5495q;

    /* renamed from: v */
    public int f5500v;

    /* renamed from: x */
    public String f5502x;

    /* renamed from: m */
    public int f5491m = 0;

    /* renamed from: n */
    public String f5492n = "";

    /* renamed from: p */
    public String f5494p = "";

    /* renamed from: r */
    public String f5496r = "";

    /* renamed from: s */
    public String f5497s = "";

    /* renamed from: t */
    public String f5498t = "";

    /* renamed from: u */
    public String f5499u = "";

    /* renamed from: w */
    public String f5501w = "";

    /* renamed from: y */
    public boolean f5503y = false;

    /* renamed from: z */
    public boolean f5504z = false;

    public C0999c(String str) {
        this.f5502x = "";
        this.f5502x = str;
    }

    /* renamed from: a */
    public static C0999c m20553a(String str) {
        if (TextUtils.isEmpty(str)) {
            C1001b.m20544e("pif", "p i is empty.");
            return null;
        }
        try {
            return m20552a(new JSONObject(str));
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static C0999c m20552a(JSONObject jSONObject) {
        if (jSONObject == null) {
            C1001b.m20542g("pif", "p j i is empty.");
            return null;
        }
        C0999c cVar = new C0999c(jSONObject.toString());
        cVar.f5491m = jSONObject.optInt(f5479a);
        cVar.f5492n = jSONObject.optString(f5480b);
        cVar.f5499u = jSONObject.optString(f5485g);
        cVar.f5497s = jSONObject.optString(f5483e);
        cVar.f5493o = jSONObject.optInt(f5481c, 0);
        cVar.f5494p = jSONObject.optString(f5482d, "");
        cVar.f5495q = jSONObject.optInt(f5488j);
        cVar.f5496r = jSONObject.optString(f5484f);
        cVar.f5498t = jSONObject.optString(f5487i);
        cVar.f5500v = jSONObject.optInt(f5486h);
        cVar.f5503y = jSONObject.optBoolean(f5489k);
        cVar.f5504z = jSONObject.optBoolean(f5490l);
        return cVar;
    }

    public String toString() {
        return "P{pid=" + this.f5491m + ", pName='" + this.f5492n + "', vcode=" + this.f5493o + ", vname='" + this.f5494p + "', status=" + this.f5495q + ", dU='" + this.f5496r + "', m='" + this.f5497s + "', desc='" + this.f5498t + "', fileName='" + this.f5499u + "', fileSize=" + this.f5500v + ", pkgname='" + this.f5501w + "', reportSwitch='" + this.f5503y + "', multySwitch='" + this.f5504z + "'}";
    }
}
