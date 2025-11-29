package com.amap.api.p215b.p216a;

import android.content.Context;
import com.amap.api.p215b.p219d.C2384a;
import com.amap.api.p215b.p219d.LatLonPoint;
import com.amap.api.p215b.p219d.PoiItem;
import com.amap.api.p215b.p219d.SuggestionCity;
import com.amap.api.p215b.p225j.PoiResult;
import com.zhihu.matisse.internal.loader.AlbumLoader;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.amap.api.b.a.cv */
/* loaded from: classes.dex */
public class PoiSearchKeywordsHandler extends PoiHandler<QueryInternal, PoiResult> {

    /* renamed from: i */
    private int f11272i = 0;

    /* renamed from: j */
    private List<String> f11273j = new ArrayList();

    /* renamed from: k */
    private List<SuggestionCity> f11274k = new ArrayList();

    /* renamed from: a */
    private String m13271a(boolean z) {
        return z ? "distance" : "weight";
    }

    public PoiSearchKeywordsHandler(Context context, QueryInternal bVar) {
        super(context, bVar);
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: d_ */
    public String mo13213d_() {
        String str = C2324cn.m13323a() + "/place";
        if (((QueryInternal) this.f10946a).f11081b == null) {
            return str + "/text?";
        } else if (((QueryInternal) this.f10946a).f11081b.m12916e().equals("Bound")) {
            return str + "/around?";
        } else if (!((QueryInternal) this.f10946a).f11081b.m12916e().equals("Rectangle") && !((QueryInternal) this.f10946a).f11081b.m12916e().equals("Polygon")) {
            return str;
        } else {
            return str + "/polygon?";
        }
    }

    /* renamed from: f */
    public PoiResult mo13272a(String str) throws C2384a {
        ArrayList<PoiItem> arrayList;
        JSONException e;
        Exception e2;
        JSONObject jSONObject;
        ArrayList<PoiItem> arrayList2 = new ArrayList<>();
        if (str == null) {
            return PoiResult.m12948a(((QueryInternal) this.f10946a).f11080a, ((QueryInternal) this.f10946a).f11081b, this.f11273j, this.f11274k, ((QueryInternal) this.f10946a).f11080a.m12927f(), this.f11272i, arrayList2);
        }
        try {
            jSONObject = new JSONObject(str);
            this.f11272i = jSONObject.optInt(AlbumLoader.COLUMN_COUNT);
            arrayList = JSONHelper.m13303c(jSONObject);
        } catch (JSONException e3) {
            e = e3;
            arrayList = arrayList2;
        } catch (Exception e4) {
            e2 = e4;
            arrayList = arrayList2;
        }
        try {
        } catch (JSONException e5) {
            e = e5;
            C2325co.m13318a(e, "PoiSearchKeywordHandler", "paseJSONJSONException");
            return PoiResult.m12948a(((QueryInternal) this.f10946a).f11080a, ((QueryInternal) this.f10946a).f11081b, this.f11273j, this.f11274k, ((QueryInternal) this.f10946a).f11080a.m12927f(), this.f11272i, arrayList);
        } catch (Exception e6) {
            e2 = e6;
            C2325co.m13318a(e2, "PoiSearchKeywordHandler", "paseJSONException");
            return PoiResult.m12948a(((QueryInternal) this.f10946a).f11080a, ((QueryInternal) this.f10946a).f11081b, this.f11273j, this.f11274k, ((QueryInternal) this.f10946a).f11080a.m12927f(), this.f11272i, arrayList);
        }
        if (!jSONObject.has("suggestion")) {
            return PoiResult.m12948a(((QueryInternal) this.f10946a).f11080a, ((QueryInternal) this.f10946a).f11081b, this.f11273j, this.f11274k, ((QueryInternal) this.f10946a).f11080a.m12927f(), this.f11272i, arrayList);
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("suggestion");
        if (optJSONObject == null) {
            return PoiResult.m12948a(((QueryInternal) this.f10946a).f11080a, ((QueryInternal) this.f10946a).f11081b, this.f11273j, this.f11274k, ((QueryInternal) this.f10946a).f11080a.m12927f(), this.f11272i, arrayList);
        }
        this.f11274k = JSONHelper.m13309a(optJSONObject);
        this.f11273j = JSONHelper.m13306b(optJSONObject);
        return PoiResult.m12948a(((QueryInternal) this.f10946a).f11080a, ((QueryInternal) this.f10946a).f11081b, this.f11273j, this.f11274k, ((QueryInternal) this.f10946a).f11080a.m12927f(), this.f11272i, arrayList);
    }

    @Override // com.amap.api.p215b.p216a.BasicLBSRestHandler
    /* renamed from: g */
    protected String mo13246g() {
        List<LatLonPoint> g;
        StringBuilder sb = new StringBuilder();
        sb.append("output=json");
        if (((QueryInternal) this.f10946a).f11081b != null) {
            if (((QueryInternal) this.f10946a).f11081b.m12916e().equals("Bound")) {
                double a = C2325co.m13321a(((QueryInternal) this.f10946a).f11081b.m12918c().m13040a());
                double a2 = C2325co.m13321a(((QueryInternal) this.f10946a).f11081b.m12918c().m13039b());
                sb.append("&location=");
                sb.append(a + "," + a2);
                sb.append("&radius=");
                sb.append(((QueryInternal) this.f10946a).f11081b.m12917d());
                sb.append("&sortrule=");
                sb.append(m13271a(((QueryInternal) this.f10946a).f11081b.m12915f()));
            } else if (((QueryInternal) this.f10946a).f11081b.m12916e().equals("Rectangle")) {
                LatLonPoint a3 = ((QueryInternal) this.f10946a).f11081b.m12920a();
                LatLonPoint b = ((QueryInternal) this.f10946a).f11081b.m12919b();
                double a4 = C2325co.m13321a(a3.m13039b());
                double a5 = C2325co.m13321a(a3.m13040a());
                double a6 = C2325co.m13321a(b.m13039b());
                double a7 = C2325co.m13321a(b.m13040a());
                sb.append("&polygon=" + a5 + "," + a4 + ";" + a7 + "," + a6);
            } else if (((QueryInternal) this.f10946a).f11081b.m12916e().equals("Polygon") && (g = ((QueryInternal) this.f10946a).f11081b.m12914g()) != null && g.size() > 0) {
                sb.append("&polygon=" + C2325co.m13316a(g));
            }
        }
        String d = ((QueryInternal) this.f10946a).f11080a.m12929d();
        if (!m13273e(d)) {
            String c = m13250c(d);
            sb.append("&city=");
            sb.append(c);
        }
        String c2 = m13250c(((QueryInternal) this.f10946a).f11080a.m12935b());
        if (!m13273e(c2)) {
            sb.append("&keywords=" + c2);
        }
        sb.append("&offset=" + ((QueryInternal) this.f10946a).f11080a.m12927f());
        sb.append("&page=" + ((QueryInternal) this.f10946a).f11080a.m12928e());
        String a8 = ((QueryInternal) this.f10946a).f11080a.m12941a();
        if (a8 != null && a8.trim().length() > 0) {
            sb.append("&building=" + ((QueryInternal) this.f10946a).f11080a.m12941a());
        }
        String c3 = m13250c(((QueryInternal) this.f10946a).f11080a.m12931c());
        if (!m13273e(c3)) {
            sb.append("&types=" + c3);
        }
        sb.append("&extensions=all");
        sb.append("&key=" + C2344j.m13229f(this.f10949d));
        if (((QueryInternal) this.f10946a).f11080a.m12926g()) {
            sb.append("&citylimit=true");
        } else {
            sb.append("&citylimit=false");
        }
        if (((QueryInternal) this.f10946a).f11080a.m12925h()) {
            sb.append("&children=1");
        } else {
            sb.append("&children=0");
        }
        if (((QueryInternal) this.f10946a).f11081b == null && ((QueryInternal) this.f10946a).f11080a.m12923j() != null) {
            sb.append("&sortrule=");
            sb.append(m13271a(((QueryInternal) this.f10946a).f11080a.m12924i()));
            double a9 = C2325co.m13321a(((QueryInternal) this.f10946a).f11080a.m12923j().m13040a());
            double a10 = C2325co.m13321a(((QueryInternal) this.f10946a).f11080a.m12923j().m13039b());
            sb.append("&location=");
            sb.append(a9 + "," + a10);
        }
        sb.append("&special=false");
        return sb.toString();
    }
}
