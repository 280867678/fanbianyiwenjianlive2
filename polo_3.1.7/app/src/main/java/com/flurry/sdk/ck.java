package com.flurry.sdk;

import android.support.transition.Transition;
import android.util.SparseArray;
import com.flurry.sdk.by;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ck {

    /* renamed from: a  reason: collision with root package name */
    public Map<cg, SparseArray<cj>> f1804a;

    /* renamed from: b  reason: collision with root package name */
    public Map<cg, Map<String, by>> f1805b;

    /* renamed from: c  reason: collision with root package name */
    public Map<cg, Map<String, by>> f1806c;

    /* renamed from: d  reason: collision with root package name */
    public long f1807d;

    public ck() {
        a();
    }

    private synchronized void c(List<cj> list) {
        for (cj cjVar : list) {
            cg cgVar = cjVar.f1799a;
            Map<String, by> map = this.f1805b.get(cgVar);
            if (map == null) {
                map = new HashMap<>();
                this.f1805b.put(cgVar, map);
            }
            Map<String, by> map2 = this.f1806c.get(cgVar);
            if (map2 == null) {
                map2 = new HashMap<>();
                this.f1806c.put(cgVar, map2);
            }
            for (Map.Entry<String, by> entry : cjVar.a()) {
                String key = entry.getKey();
                by value = entry.getValue();
                map.put(key, value);
                map2.put(key, value);
            }
        }
    }

    private synchronized void f() {
        this.f1804a = new HashMap();
        this.f1806c = new HashMap();
        for (cg cgVar : cg.b()) {
            this.f1804a.put(cgVar, new SparseArray<>());
            this.f1806c.put(cgVar, new HashMap());
        }
    }

    public final synchronized void a(List<cj> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                a(list, this.f1804a);
                c(list);
            }
        }
    }

    public final synchronized boolean b(List<cj> list) {
        if (list == null) {
            return false;
        }
        if (list.size() != e()) {
            return true;
        }
        for (cj cjVar : list) {
            SparseArray<cj> sparseArray = this.f1804a.get(cjVar.f1799a);
            if (sparseArray == null) {
                return true;
            }
            cj cjVar2 = sparseArray.get(cjVar.f1800b);
            if (cjVar2 == null) {
                return true;
            }
            if (cjVar.f1801c != cjVar2.f1801c) {
                return true;
            }
        }
        return false;
    }

    public final synchronized List<cg> d() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (Map.Entry<cg, SparseArray<cj>> entry : this.f1804a.entrySet()) {
            if (entry.getValue().size() > 0) {
                arrayList.add(entry.getKey());
            }
        }
        return arrayList;
    }

    public final synchronized int e() {
        int i2;
        i2 = 0;
        for (SparseArray<cj> sparseArray : this.f1804a.values()) {
            i2 += sparseArray.size();
        }
        return i2;
    }

    public final synchronized boolean a(List<cj> list, boolean z) {
        if (list == null) {
            return true;
        }
        if (list.isEmpty()) {
            f();
            return true;
        } else if (z) {
            f();
            a(list, this.f1804a);
            b(list, this.f1806c);
            return true;
        } else {
            HashMap hashMap = new HashMap();
            a(this.f1804a, (Map<cg, SparseArray<cj>>) hashMap, true, true);
            HashMap hashMap2 = new HashMap();
            a(this.f1806c, (Map<cg, Map<String, by>>) hashMap2, (cg) null, true);
            a(list, hashMap, hashMap2);
            a(list, hashMap);
            b(list, hashMap2);
            cy.a("VariantsManager", "Verify ETag merged JSON: ".concat(String.valueOf(a((Map<cg, SparseArray<cj>>) hashMap, (Map<cg, Map<String, by>>) hashMap2, true))));
            a((Map<cg, SparseArray<cj>>) hashMap, this.f1804a, false, false);
            a((Map<cg, Map<String, by>>) hashMap2, this.f1806c, (cg) null, false);
            return true;
        }
    }

    private synchronized void b(List<cj> list, Map<cg, Map<String, by>> map) {
        for (cj cjVar : list) {
            cg cgVar = cjVar.f1799a;
            Map<String, by> map2 = map.get(cgVar);
            if (map2 == null) {
                map2 = new HashMap<>();
                map.put(cgVar, map2);
            }
            for (Map.Entry<String, by> entry : cjVar.a()) {
                String key = entry.getKey();
                by value = entry.getValue();
                if (value.f1730a == by.a.Tombstone) {
                    map2.remove(key);
                } else {
                    map2.put(key, value);
                }
            }
        }
    }

    public final synchronized String c() {
        StringBuilder sb;
        sb = new StringBuilder();
        int i2 = 0;
        for (SparseArray<cj> sparseArray : this.f1804a.values()) {
            i2 += sparseArray.size();
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                cj valueAt = sparseArray.valueAt(i3);
                sb.append("," + valueAt.f1800b);
                sb.append("," + valueAt.f1801c);
            }
        }
        sb.insert(0, i2);
        return sb.toString();
    }

    public static void a(Map<cg, SparseArray<cj>> map, Map<cg, SparseArray<cj>> map2, boolean z, boolean z2) {
        SparseArray<cj> sparseArray;
        for (Map.Entry<cg, SparseArray<cj>> entry : map.entrySet()) {
            cg key = entry.getKey();
            if (z) {
                SparseArray<cj> value = entry.getValue();
                sparseArray = new SparseArray<>(value.size());
                for (int i2 = 0; i2 < value.size(); i2++) {
                    cj valueAt = value.valueAt(i2);
                    int i3 = valueAt.f1800b;
                    if (z2) {
                        valueAt = new cj(valueAt);
                    }
                    sparseArray.put(i3, valueAt);
                }
            } else {
                sparseArray = entry.getValue();
            }
            map2.put(key, sparseArray);
        }
    }

    public final synchronized List<cj> b() {
        return a(this.f1804a);
    }

    private synchronized void a(List<cj> list, Map<cg, SparseArray<cj>> map, Map<cg, Map<String, by>> map2) {
        HashMap hashMap = new HashMap();
        a(map, (Map<cg, SparseArray<cj>>) hashMap, true, false);
        for (cj cjVar : list) {
            SparseArray sparseArray = (SparseArray) hashMap.get(cjVar.f1799a);
            if (sparseArray != null) {
                sparseArray.remove(cjVar.f1800b);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            cg cgVar = (cg) entry.getKey();
            SparseArray sparseArray2 = (SparseArray) entry.getValue();
            SparseArray<cj> sparseArray3 = map.get(cgVar);
            Map<String, by> map3 = map2.get(cgVar);
            for (int i2 = 0; i2 < sparseArray2.size(); i2++) {
                cj cjVar2 = (cj) sparseArray2.valueAt(i2);
                sparseArray3.remove(cjVar2.f1800b);
                for (String str : cjVar2.f1803e.keySet()) {
                    map3.remove(str);
                }
            }
        }
    }

    private synchronized void a(List<cj> list, Map<cg, SparseArray<cj>> map) {
        for (cj cjVar : list) {
            int i2 = cjVar.f1800b;
            cg cgVar = cjVar.f1799a;
            SparseArray<cj> sparseArray = map.get(cgVar);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                map.put(cgVar, sparseArray);
            } else {
                cj cjVar2 = sparseArray.get(i2);
                if (cjVar2 != null) {
                    cjVar.a(cjVar2);
                }
            }
            sparseArray.put(i2, cjVar);
        }
    }

    public static void a(Map<cg, Map<String, by>> map, Map<cg, Map<String, by>> map2, cg cgVar, boolean z) {
        for (Map.Entry<cg, Map<String, by>> entry : map.entrySet()) {
            cg key = entry.getKey();
            if (cgVar == null || cgVar == key) {
                Map<String, by> value = entry.getValue();
                if (z) {
                    value = new HashMap(value);
                }
                map2.put(key, value);
            }
        }
    }

    public final synchronized void a(cg cgVar) {
        cy.a(3, "VariantsManager", "original Variants properties:" + this.f1805b.keySet().toString() + " with: " + this.f1804a.values().toString());
        a(this.f1806c, this.f1805b, cgVar, true);
        StringBuilder sb = new StringBuilder("new Variants properties:");
        sb.append(this.f1805b.keySet().toString());
        cy.a(3, "VariantsManager", sb.toString());
    }

    public final by a(String str, cg cgVar) {
        if (cgVar == null) {
            for (Map<String, by> map : this.f1805b.values()) {
                by byVar = map.get(str);
                if (byVar != null) {
                    return byVar;
                }
            }
            return null;
        }
        Map<String, by> map2 = this.f1805b.get(cgVar);
        if (map2 != null) {
            return map2.get(str);
        }
        return null;
    }

    public final synchronized void a() {
        f();
        this.f1805b = new HashMap();
        for (cg cgVar : cg.b()) {
            this.f1805b.put(cgVar, new HashMap());
        }
    }

    private synchronized List<cj> a(Map<cg, SparseArray<cj>> map) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (SparseArray<cj> sparseArray : map.values()) {
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                arrayList.add(sparseArray.valueAt(i2));
            }
        }
        return arrayList;
    }

    public final JSONObject a(Map<cg, SparseArray<cj>> map, Map<cg, Map<String, by>> map2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            List<cj> a2 = a(map);
            if (z) {
                Collections.sort(a2);
            }
            for (cj cjVar : a2) {
                Map<String, by> map3 = map2.get(cjVar.f1799a);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Transition.MATCH_ID_STR, cjVar.f1800b);
                jSONObject2.put(LitePalParser.NODE_VERSION, cjVar.f1801c);
                jSONObject2.put("document", cjVar.f1799a.toString());
                JSONArray jSONArray2 = new JSONArray();
                for (Map.Entry<String, by> entry : z ? new TreeMap(cjVar.f1803e).entrySet() : cjVar.a()) {
                    String key = entry.getKey();
                    by byVar = map3.get(key);
                    if (byVar != null) {
                        jSONArray2.put(byVar.a(key));
                    }
                }
                jSONObject2.put("items", jSONArray2);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("variants", jSONArray);
            jSONObject.put("refreshInSeconds", this.f1807d);
            return jSONObject;
        } catch (JSONException e2) {
            cy.a("VariantsManager", "Error to create JSON object.", e2);
            return null;
        }
    }
}
