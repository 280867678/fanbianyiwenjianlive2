package com.tencent.liteav.network;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.liteav.network.i */
/* loaded from: classes5.dex */
public class C12875i {

    /* renamed from: a */
    protected JSONObject f44859a;

    /* renamed from: com.tencent.liteav.network.i$a */
    /* loaded from: classes5.dex */
    public static class C12876a {

        /* renamed from: a */
        public String f44860a;

        /* renamed from: b */
        public String f44861b;

        /* renamed from: c */
        public List<Integer> f44862c;
    }

    public C12875i(JSONObject jSONObject) {
        this.f44859a = jSONObject;
    }

    /* renamed from: a */
    public String m28130a() {
        if (m28125e() != null) {
            return m28125e().f44863a;
        }
        if (m28127c().size() != 0) {
            List<Integer> j = m28120j();
            if (j != null) {
                for (C12877j jVar : m28127c()) {
                    if (j.contains(Integer.valueOf(jVar.m28119a()))) {
                        return jVar.f44863a;
                    }
                }
            }
            return m28127c().get(0).f44863a;
        } else if (m28126d() != null) {
            return m28126d().f44863a;
        } else {
            return null;
        }
    }

    /* renamed from: b */
    public String m28128b() {
        try {
            JSONObject jSONObject = this.f44859a.getJSONObject("coverInfo");
            if (jSONObject != null) {
                return jSONObject.getString("coverUrl");
            }
            return null;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public List<C12877j> m28127c() {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = this.f44859a.getJSONObject("videoInfo").getJSONArray("transcodeList");
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    C12877j jVar = new C12877j();
                    jVar.f44863a = jSONObject.getString("url");
                    jVar.f44867e = jSONObject.getInt("duration");
                    jVar.f44865c = jSONObject.getInt("width");
                    jVar.f44864b = jSONObject.getInt("height");
                    jVar.f44866d = Math.max(jSONObject.getInt("totalSize"), jSONObject.getInt("size"));
                    jVar.f44868f = jSONObject.getInt("bitrate");
                    jVar.f44870h = jSONObject.getInt("definition");
                    jVar.f44869g = jSONObject.getString("container");
                    arrayList.add(jVar);
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    /* renamed from: d */
    public C12877j m28126d() {
        try {
            JSONObject jSONObject = this.f44859a.getJSONObject("videoInfo").getJSONObject("sourceVideo");
            C12877j jVar = new C12877j();
            jVar.f44863a = jSONObject.getString("url");
            jVar.f44867e = jSONObject.getInt("duration");
            jVar.f44865c = jSONObject.getInt("width");
            jVar.f44864b = jSONObject.getInt("height");
            jVar.f44866d = Math.max(jSONObject.getInt("size"), jSONObject.getInt("totalSize"));
            jVar.f44868f = jSONObject.getInt("bitrate");
            return jVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public C12877j m28125e() {
        try {
            JSONObject jSONObject = this.f44859a.getJSONObject("videoInfo").getJSONObject("masterPlayList");
            C12877j jVar = new C12877j();
            jVar.f44863a = jSONObject.getString("url");
            return jVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public String m28124f() {
        try {
            JSONObject jSONObject = this.f44859a.getJSONObject("videoInfo").getJSONObject("basicInfo");
            if (jSONObject != null) {
                return jSONObject.getString("name");
            }
            return null;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public String m28123g() {
        try {
            JSONObject jSONObject = this.f44859a.getJSONObject("videoInfo").getJSONObject("basicInfo");
            if (jSONObject != null) {
                return jSONObject.getString("description");
            }
            return null;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: h */
    public String m28122h() {
        try {
            return this.f44859a.getJSONObject("playerInfo").getString("defaultVideoClassification");
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: i */
    public List<C12876a> m28121i() {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = this.f44859a.getJSONObject("playerInfo").getJSONArray("videoClassification");
            for (int i = 0; i < jSONArray.length(); i++) {
                C12876a aVar = new C12876a();
                aVar.f44860a = jSONArray.getJSONObject(i).getString("id");
                aVar.f44861b = jSONArray.getJSONObject(i).getString("name");
                aVar.f44862c = new ArrayList();
                JSONArray jSONArray2 = jSONArray.getJSONObject(i).getJSONArray("definitionList");
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    aVar.f44862c.add(Integer.valueOf(jSONArray2.getInt(i2)));
                }
                arrayList.add(aVar);
            }
            return arrayList;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: j */
    public List<Integer> m28120j() {
        List<C12876a> i = m28121i();
        String h = m28122h();
        if (h == null || i == null) {
            return null;
        }
        for (C12876a aVar : i) {
            if (aVar.f44860a.equals(h)) {
                return aVar.f44862c;
            }
        }
        return null;
    }

    /* renamed from: a */
    public C12877j m28129a(String str, String str2) {
        List<Integer> list;
        List<C12876a> i = m28121i();
        if (!(str == null || i == null)) {
            for (C12876a aVar : i) {
                if (aVar.f44860a.equals(str)) {
                    list = aVar.f44862c;
                    break;
                }
            }
        }
        list = null;
        if (list != null) {
            for (C12877j jVar : m28127c()) {
                if (list.contains(Integer.valueOf(jVar.f44870h)) && (jVar.m28115e() == null || jVar.m28115e().contains(str2))) {
                    return jVar;
                }
            }
        }
        return null;
    }
}
