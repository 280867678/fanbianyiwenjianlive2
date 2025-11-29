package com.xiaomi.push;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.xiaomi.push.bv */
/* loaded from: classes5.dex */
class C16835bv {

    /* renamed from: a */
    private String f52848a;

    /* renamed from: b */
    private final ArrayList<C16834bu> f52849b = new ArrayList<>();

    public C16835bv() {
    }

    public C16835bv(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f52848a = str;
            return;
        }
        throw new IllegalArgumentException("the host is empty");
    }

    /* renamed from: a */
    public synchronized C16834bu m21247a() {
        for (int size = this.f52849b.size() - 1; size >= 0; size--) {
            C16834bu buVar = this.f52849b.get(size);
            if (buVar.m21267a()) {
                C16838by.m21236a().m21219f(buVar.m21249e());
                return buVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public synchronized C16835bv m21245a(JSONObject jSONObject) {
        this.f52848a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f52849b.add(new C16834bu(this.f52848a).m21258a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* renamed from: a */
    public synchronized void m21246a(C16834bu buVar) {
        int i = 0;
        while (true) {
            if (i >= this.f52849b.size()) {
                break;
            } else if (this.f52849b.get(i).m21264a(buVar)) {
                this.f52849b.set(i, buVar);
                break;
            } else {
                i++;
            }
        }
        if (i >= this.f52849b.size()) {
            this.f52849b.add(buVar);
        }
    }

    /* renamed from: a */
    public synchronized void m21244a(boolean z) {
        ArrayList<C16834bu> arrayList;
        for (int size = this.f52849b.size() - 1; size >= 0; size--) {
            C16834bu buVar = this.f52849b.get(size);
            if (z) {
                if (buVar.m21253c()) {
                    arrayList = this.f52849b;
                    arrayList.remove(size);
                }
            } else if (!buVar.mo21158b()) {
                arrayList = this.f52849b;
                arrayList.remove(size);
            }
        }
    }

    /* renamed from: b */
    public ArrayList<C16834bu> m21243b() {
        return this.f52849b;
    }

    /* renamed from: c */
    public String m21242c() {
        return this.f52848a;
    }

    /* renamed from: d */
    public synchronized JSONObject m21241d() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("host", this.f52848a);
        JSONArray jSONArray = new JSONArray();
        Iterator<C16834bu> it2 = this.f52849b.iterator();
        while (it2.hasNext()) {
            jSONArray.put(it2.next().m21248f());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f52848a);
        sb.append("\n");
        Iterator<C16834bu> it2 = this.f52849b.iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
        }
        return sb.toString();
    }
}
