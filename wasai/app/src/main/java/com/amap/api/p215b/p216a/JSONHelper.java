package com.amap.api.p215b.p216a;

import android.text.TextUtils;
import com.amap.api.p215b.p219d.LatLonPoint;
import com.amap.api.p215b.p219d.PoiItem;
import com.amap.api.p215b.p219d.SuggestionCity;
import com.amap.api.p215b.p222g.Tip;
import com.amap.api.p215b.p225j.IndoorData;
import com.amap.api.p215b.p225j.Photo;
import com.amap.api.p215b.p225j.PoiItemExtension;
import com.amap.api.p215b.p225j.SubPoiItem;
import com.tencent.open.SocialConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.amap.api.b.a.cq */
/* loaded from: classes.dex */
public class JSONHelper {

    /* renamed from: a */
    private static String[] f11236a = {"010", "021", "022", "023", "1852", "1853"};

    /* renamed from: a */
    public static ArrayList<SuggestionCity> m13309a(JSONObject jSONObject) throws JSONException, NumberFormatException {
        JSONArray optJSONArray;
        ArrayList<SuggestionCity> arrayList = new ArrayList<>();
        if (!jSONObject.has("cities") || (optJSONArray = jSONObject.optJSONArray("cities")) == null) {
            return arrayList;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                arrayList.add(new SuggestionCity(m13308a(optJSONObject, "name"), m13308a(optJSONObject, "citycode"), m13308a(optJSONObject, "adcode"), m13301d(m13308a(optJSONObject, "num"))));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static ArrayList<String> m13306b(JSONObject jSONObject) throws JSONException {
        ArrayList<String> arrayList = new ArrayList<>();
        JSONArray optJSONArray = jSONObject.optJSONArray("keywords");
        if (optJSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            arrayList.add(optJSONArray.optString(i));
        }
        return arrayList;
    }

    /* renamed from: c */
    public static ArrayList<PoiItem> m13303c(JSONObject jSONObject) throws JSONException {
        JSONArray optJSONArray;
        ArrayList<PoiItem> arrayList = new ArrayList<>();
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("pois")) == null || optJSONArray.length() == 0) {
            return arrayList;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                arrayList.add(m13300d(optJSONObject));
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static PoiItem m13300d(JSONObject jSONObject) throws JSONException {
        PoiItem cVar = new PoiItem(m13308a(jSONObject, "id"), m13305b(jSONObject, "location"), m13308a(jSONObject, "name"), m13308a(jSONObject, "address"));
        cVar.m13019g(m13308a(jSONObject, "adcode"));
        cVar.m13022d(m13308a(jSONObject, "pname"));
        cVar.m13023c(m13308a(jSONObject, "cityname"));
        cVar.m13026b(m13308a(jSONObject, "adname"));
        cVar.m13018h(m13308a(jSONObject, "citycode"));
        cVar.m13013m(m13308a(jSONObject, "pcode"));
        cVar.m13014l(m13308a(jSONObject, "direction"));
        if (jSONObject.has("distance")) {
            String a = m13308a(jSONObject, "distance");
            if (!m13304c(a)) {
                try {
                    cVar.m13035a((int) Float.parseFloat(a));
                } catch (NumberFormatException e) {
                    C2325co.m13318a(e, "JSONHelper", "parseBasePoi");
                } catch (Exception e2) {
                    C2325co.m13318a(e2, "JSONHelper", "parseBasePoi");
                }
            }
        }
        cVar.m13020f(m13308a(jSONObject, "tel"));
        cVar.m13021e(m13308a(jSONObject, "type"));
        cVar.m13034a(m13305b(jSONObject, "entr_location"));
        cVar.m13027b(m13305b(jSONObject, "exit_location"));
        cVar.m13017i(m13308a(jSONObject, "website"));
        cVar.m13016j(m13308a(jSONObject, "postcode"));
        cVar.m13031a(m13308a(jSONObject, "business_area"));
        cVar.m13015k(m13308a(jSONObject, "email"));
        if (m13307b(m13308a(jSONObject, "indoor_map"))) {
            cVar.m13029a(false);
        } else {
            cVar.m13029a(true);
        }
        cVar.m13012n(m13308a(jSONObject, "parking_type"));
        ArrayList arrayList = new ArrayList();
        if (jSONObject.has("children")) {
            JSONArray optJSONArray = jSONObject.optJSONArray("children");
            if (optJSONArray == null) {
                cVar.m13030a(arrayList);
            } else {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        arrayList.add(m13297f(optJSONObject));
                    }
                }
                cVar.m13030a(arrayList);
            }
        }
        cVar.m13033a(m13302c(jSONObject, "indoor_data"));
        cVar.m13032a(m13299d(jSONObject, "biz_ext"));
        cVar.m13011o(m13308a(jSONObject, "typecode"));
        cVar.m13010p(m13308a(jSONObject, "shopid"));
        m13311a(cVar, jSONObject);
        return cVar;
    }

    /* renamed from: f */
    private static SubPoiItem m13297f(JSONObject jSONObject) throws JSONException {
        SubPoiItem fVar = new SubPoiItem(m13308a(jSONObject, "id"), m13305b(jSONObject, "location"), m13308a(jSONObject, "name"), m13308a(jSONObject, "address"));
        fVar.m12911a(m13308a(jSONObject, "sname"));
        fVar.m12910b(m13308a(jSONObject, "subtype"));
        if (jSONObject.has("distance")) {
            String a = m13308a(jSONObject, "distance");
            if (!m13304c(a)) {
                try {
                    fVar.m12912a((int) Float.parseFloat(a));
                } catch (NumberFormatException e) {
                    C2325co.m13318a(e, "JSONHelper", "parseSubPoiItem");
                } catch (Exception e2) {
                    C2325co.m13318a(e2, "JSONHelper", "parseSubPoiItem");
                }
            }
        }
        return fVar;
    }

    /* renamed from: e */
    public static ArrayList<Tip> m13298e(JSONObject jSONObject) throws JSONException {
        ArrayList<Tip> arrayList = new ArrayList<>();
        JSONArray optJSONArray = jSONObject.optJSONArray("tips");
        if (optJSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            Tip cVar = new Tip();
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                cVar.m12973b(m13308a(optJSONObject, "name"));
                cVar.m12972c(m13308a(optJSONObject, "district"));
                cVar.m12971d(m13308a(optJSONObject, "adcode"));
                cVar.m12975a(m13308a(optJSONObject, "id"));
                cVar.m12970e(m13308a(optJSONObject, "address"));
                cVar.m12969f(m13308a(optJSONObject, "typecode"));
                String a = m13308a(optJSONObject, "location");
                if (!TextUtils.isEmpty(a)) {
                    String[] split = a.split(",");
                    if (split.length == 2) {
                        cVar.m12976a(new LatLonPoint(Double.parseDouble(split[1]), Double.parseDouble(split[0])));
                    }
                }
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String m13308a(JSONObject jSONObject, String str) throws JSONException {
        return (jSONObject != null && jSONObject.has(str) && !jSONObject.optString(str).equals("[]")) ? jSONObject.optString(str).trim() : "";
    }

    /* renamed from: b */
    public static LatLonPoint m13305b(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject != null && jSONObject.has(str)) {
            return m13310a(jSONObject.optString(str));
        }
        return null;
    }

    /* renamed from: a */
    public static LatLonPoint m13310a(String str) {
        if (str == null || str.equals("") || str.equals("[]")) {
            return null;
        }
        String[] split = str.split(",| ");
        if (split.length != 2) {
            return null;
        }
        return new LatLonPoint(Double.parseDouble(split[1]), Double.parseDouble(split[0]));
    }

    /* renamed from: b */
    public static boolean m13307b(String str) {
        return str == null || str.equals("") || str.equals("0");
    }

    /* renamed from: c */
    public static boolean m13304c(String str) {
        return str == null || str.equals("");
    }

    /* renamed from: d */
    public static int m13301d(String str) {
        if (str == null || str.equals("") || str.equals("[]")) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            C2325co.m13318a(e, "JSONHelper", "str2int");
            return 0;
        }
    }

    /* renamed from: c */
    private static IndoorData m13302c(JSONObject jSONObject, String str) throws JSONException {
        int i;
        JSONObject optJSONObject;
        String str2 = "";
        String str3 = "";
        if (!jSONObject.has(str) || (optJSONObject = jSONObject.optJSONObject(str)) == null || !optJSONObject.has("cpid") || !optJSONObject.has("floor")) {
            i = 0;
        } else {
            str2 = m13308a(optJSONObject, "cpid");
            i = m13301d(m13308a(optJSONObject, "floor"));
            str3 = m13308a(optJSONObject, "truefloor");
        }
        return new IndoorData(str2, i, str3);
    }

    /* renamed from: a */
    public static void m13311a(PoiItem cVar, JSONObject jSONObject) throws JSONException {
        List<Photo> g = m13296g(jSONObject.optJSONObject("deep_info"));
        if (g.size() == 0) {
            g = m13296g(jSONObject);
        }
        cVar.m13025b(g);
    }

    /* renamed from: g */
    private static List<Photo> m13296g(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || !jSONObject.has("photos")) {
            return arrayList;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("photos");
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            Photo bVar = new Photo();
            bVar.m12956a(m13308a(optJSONObject, "title"));
            bVar.m12955b(m13308a(optJSONObject, SocialConstants.PARAM_URL));
            arrayList.add(bVar);
        }
        return arrayList;
    }

    /* renamed from: d */
    private static PoiItemExtension m13299d(JSONObject jSONObject, String str) throws JSONException {
        JSONObject optJSONObject;
        String str2 = "";
        String str3 = "";
        if (jSONObject.has(str) && (optJSONObject = jSONObject.optJSONObject(str)) != null) {
            str2 = m13308a(optJSONObject, "open_time");
            str3 = m13308a(optJSONObject, "rating");
        }
        return new PoiItemExtension(str2, str3);
    }
}
