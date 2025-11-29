package com.tencent.liteav.network;

import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TXPlayInfoResponse.java */
/* loaded from: classes3.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    protected JSONObject f1347a;

    /* compiled from: TXPlayInfoResponse.java */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f1348a;

        /* renamed from: b  reason: collision with root package name */
        public String f1349b;
        public List<Integer> c;
    }

    public i(JSONObject jSONObject) {
        this.f1347a = jSONObject;
    }

    public String a() {
        if (e() != null) {
            return e().f1350a;
        }
        if (c().size() != 0) {
            List<Integer> j = j();
            if (j != null) {
                for (j jVar : c()) {
                    if (j.contains(Integer.valueOf(jVar.a()))) {
                        return jVar.f1350a;
                    }
                }
            }
            return c().get(0).f1350a;
        } else if (d() != null) {
            return d().f1350a;
        } else {
            return null;
        }
    }

    public String b() {
        try {
            JSONObject jSONObject = this.f1347a.getJSONObject("coverInfo");
            if (jSONObject != null) {
                return jSONObject.getString("coverUrl");
            }
            return null;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<j> c() {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = this.f1347a.getJSONObject("videoInfo").getJSONArray("transcodeList");
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    j jVar = new j();
                    jVar.f1350a = jSONObject.getString("url");
                    jVar.e = jSONObject.getInt("duration");
                    jVar.c = jSONObject.getInt("width");
                    jVar.f1351b = jSONObject.getInt("height");
                    jVar.d = Math.max(jSONObject.getInt("totalSize"), jSONObject.getInt("size"));
                    jVar.f = jSONObject.getInt("bitrate");
                    jVar.h = jSONObject.getInt("definition");
                    jVar.g = jSONObject.getString("container");
                    arrayList.add(jVar);
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public j d() {
        try {
            JSONObject jSONObject = this.f1347a.getJSONObject("videoInfo").getJSONObject("sourceVideo");
            j jVar = new j();
            jVar.f1350a = jSONObject.getString("url");
            jVar.e = jSONObject.getInt("duration");
            jVar.c = jSONObject.getInt("width");
            jVar.f1351b = jSONObject.getInt("height");
            jVar.d = Math.max(jSONObject.getInt("size"), jSONObject.getInt("totalSize"));
            jVar.f = jSONObject.getInt("bitrate");
            return jVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public j e() {
        try {
            JSONObject jSONObject = this.f1347a.getJSONObject("videoInfo").getJSONObject("masterPlayList");
            j jVar = new j();
            jVar.f1350a = jSONObject.getString("url");
            return jVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String f() {
        try {
            JSONObject jSONObject = this.f1347a.getJSONObject("videoInfo").getJSONObject("basicInfo");
            if (jSONObject != null) {
                return jSONObject.getString("name");
            }
            return null;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String g() {
        try {
            JSONObject jSONObject = this.f1347a.getJSONObject("videoInfo").getJSONObject("basicInfo");
            if (jSONObject != null) {
                return jSONObject.getString("description");
            }
            return null;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String h() {
        try {
            return this.f1347a.getJSONObject("playerInfo").getString("defaultVideoClassification");
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<a> i() {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = this.f1347a.getJSONObject("playerInfo").getJSONArray("videoClassification");
            for (int i = 0; i < jSONArray.length(); i++) {
                a aVar = new a();
                aVar.f1348a = jSONArray.getJSONObject(i).getString(DatabaseFieldConfigLoader.FIELD_NAME_ID);
                aVar.f1349b = jSONArray.getJSONObject(i).getString("name");
                aVar.c = new ArrayList();
                JSONArray jSONArray2 = jSONArray.getJSONObject(i).getJSONArray("definitionList");
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    aVar.c.add(Integer.valueOf(jSONArray2.getInt(i2)));
                }
                arrayList.add(aVar);
            }
            return arrayList;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Integer> j() {
        List<a> i = i();
        String h = h();
        if (h == null || i == null) {
            return null;
        }
        for (a aVar : i) {
            if (aVar.f1348a.equals(h)) {
                return aVar.c;
            }
        }
        return null;
    }

    public j a(String str, String str2) {
        List<Integer> list;
        List<a> i = i();
        if (!(str == null || i == null)) {
            for (a aVar : i) {
                if (aVar.f1348a.equals(str)) {
                    list = aVar.c;
                    break;
                }
            }
        }
        list = null;
        if (list != null) {
            for (j jVar : c()) {
                if (list.contains(Integer.valueOf(jVar.h)) && (jVar.e() == null || jVar.e().contains(str2))) {
                    return jVar;
                }
            }
        }
        return null;
    }
}
