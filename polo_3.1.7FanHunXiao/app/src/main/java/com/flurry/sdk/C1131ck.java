package com.flurry.sdk;

import android.support.transition.Transition;
import android.util.SparseArray;
import com.flurry.sdk.C1107by;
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

/* renamed from: com.flurry.sdk.ck */
/* loaded from: classes.dex */
public final class C1131ck {

    /* renamed from: a */
    public Map<C1125cg, SparseArray<C1130cj>> f2583a;

    /* renamed from: b */
    public Map<C1125cg, Map<String, C1107by>> f2584b;

    /* renamed from: c */
    public Map<C1125cg, Map<String, C1107by>> f2585c;

    /* renamed from: d */
    public long f2586d;

    public C1131ck() {
        m19667a();
    }

    /* renamed from: c */
    private synchronized void m19652c(List<C1130cj> list) {
        for (C1130cj cjVar : list) {
            C1125cg cgVar = cjVar.f2578a;
            Map<String, C1107by> map = this.f2584b.get(cgVar);
            if (map == null) {
                map = new HashMap<>();
                this.f2584b.put(cgVar, map);
            }
            Map<String, C1107by> map2 = this.f2585c.get(cgVar);
            if (map2 == null) {
                map2 = new HashMap<>();
                this.f2585c.put(cgVar, map2);
            }
            for (Map.Entry<String, C1107by> entry : cjVar.m19670a()) {
                String key = entry.getKey();
                C1107by value = entry.getValue();
                map.put(key, value);
                map2.put(key, value);
            }
        }
    }

    /* renamed from: f */
    private synchronized void m19649f() {
        this.f2583a = new HashMap();
        this.f2585c = new HashMap();
        for (C1125cg cgVar : C1125cg.m19677b()) {
            this.f2583a.put(cgVar, new SparseArray<>());
            this.f2585c.put(cgVar, new HashMap());
        }
    }

    /* renamed from: a */
    public final synchronized void m19664a(List<C1130cj> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                m19663a(list, this.f2583a);
                m19652c(list);
            }
        }
    }

    /* renamed from: b */
    public final synchronized boolean m19655b(List<C1130cj> list) {
        if (list == null) {
            return false;
        }
        if (list.size() != m19650e()) {
            return true;
        }
        for (C1130cj cjVar : list) {
            SparseArray<C1130cj> sparseArray = this.f2583a.get(cjVar.f2578a);
            if (sparseArray == null) {
                return true;
            }
            C1130cj cjVar2 = sparseArray.get(cjVar.f2579b);
            if (cjVar2 == null) {
                return true;
            }
            if (cjVar.f2580c != cjVar2.f2580c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final synchronized List<C1125cg> m19651d() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (Map.Entry<C1125cg, SparseArray<C1130cj>> entry : this.f2583a.entrySet()) {
            if (entry.getValue().size() > 0) {
                arrayList.add(entry.getKey());
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public final synchronized int m19650e() {
        int i;
        i = 0;
        for (SparseArray<C1130cj> sparseArray : this.f2583a.values()) {
            i += sparseArray.size();
        }
        return i;
    }

    /* renamed from: a */
    public final synchronized boolean m19661a(List<C1130cj> list, boolean z) {
        if (list == null) {
            return true;
        }
        if (list.isEmpty()) {
            m19649f();
            return true;
        } else if (z) {
            m19649f();
            m19663a(list, this.f2583a);
            m19654b(list, this.f2585c);
            return true;
        } else {
            HashMap hashMap = new HashMap();
            m19657a(this.f2583a, (Map<C1125cg, SparseArray<C1130cj>>) hashMap, true, true);
            HashMap hashMap2 = new HashMap();
            m19659a(this.f2585c, (Map<C1125cg, Map<String, C1107by>>) hashMap2, (C1125cg) null, true);
            m19662a(list, hashMap, hashMap2);
            m19663a(list, hashMap);
            m19654b(list, hashMap2);
            C1150cy.m19607a("VariantsManager", "Verify ETag merged JSON: ".concat(String.valueOf(m19658a((Map<C1125cg, SparseArray<C1130cj>>) hashMap, (Map<C1125cg, Map<String, C1107by>>) hashMap2, true))));
            m19657a((Map<C1125cg, SparseArray<C1130cj>>) hashMap, this.f2583a, false, false);
            m19659a((Map<C1125cg, Map<String, C1107by>>) hashMap2, this.f2585c, (C1125cg) null, false);
            return true;
        }
    }

    /* renamed from: b */
    private synchronized void m19654b(List<C1130cj> list, Map<C1125cg, Map<String, C1107by>> map) {
        for (C1130cj cjVar : list) {
            C1125cg cgVar = cjVar.f2578a;
            Map<String, C1107by> map2 = map.get(cgVar);
            if (map2 == null) {
                map2 = new HashMap<>();
                map.put(cgVar, map2);
            }
            for (Map.Entry<String, C1107by> entry : cjVar.m19670a()) {
                String key = entry.getKey();
                C1107by value = entry.getValue();
                if (value.f2502a == C1107by.EnumC1108a.Tombstone) {
                    map2.remove(key);
                } else {
                    map2.put(key, value);
                }
            }
        }
    }

    /* renamed from: c */
    public final synchronized String m19653c() {
        StringBuilder sb;
        sb = new StringBuilder();
        int i = 0;
        for (SparseArray<C1130cj> sparseArray : this.f2583a.values()) {
            i += sparseArray.size();
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                C1130cj valueAt = sparseArray.valueAt(i2);
                sb.append("," + valueAt.f2579b);
                sb.append("," + valueAt.f2580c);
            }
        }
        sb.insert(0, i);
        return sb.toString();
    }

    /* renamed from: a */
    public static void m19657a(Map<C1125cg, SparseArray<C1130cj>> map, Map<C1125cg, SparseArray<C1130cj>> map2, boolean z, boolean z2) {
        SparseArray<C1130cj> sparseArray;
        for (Map.Entry<C1125cg, SparseArray<C1130cj>> entry : map.entrySet()) {
            C1125cg key = entry.getKey();
            if (z) {
                SparseArray<C1130cj> value = entry.getValue();
                sparseArray = new SparseArray<>(value.size());
                for (int i = 0; i < value.size(); i++) {
                    C1130cj valueAt = value.valueAt(i);
                    int i2 = valueAt.f2579b;
                    if (z2) {
                        valueAt = new C1130cj(valueAt);
                    }
                    sparseArray.put(i2, valueAt);
                }
            } else {
                sparseArray = entry.getValue();
            }
            map2.put(key, sparseArray);
        }
    }

    /* renamed from: b */
    public final synchronized List<C1130cj> m19656b() {
        return m19660a(this.f2583a);
    }

    /* renamed from: a */
    private synchronized void m19662a(List<C1130cj> list, Map<C1125cg, SparseArray<C1130cj>> map, Map<C1125cg, Map<String, C1107by>> map2) {
        HashMap hashMap = new HashMap();
        m19657a(map, (Map<C1125cg, SparseArray<C1130cj>>) hashMap, true, false);
        for (C1130cj cjVar : list) {
            SparseArray sparseArray = (SparseArray) hashMap.get(cjVar.f2578a);
            if (sparseArray != null) {
                sparseArray.remove(cjVar.f2579b);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            C1125cg cgVar = (C1125cg) entry.getKey();
            SparseArray sparseArray2 = (SparseArray) entry.getValue();
            SparseArray<C1130cj> sparseArray3 = map.get(cgVar);
            Map<String, C1107by> map3 = map2.get(cgVar);
            for (int i = 0; i < sparseArray2.size(); i++) {
                C1130cj cjVar2 = (C1130cj) sparseArray2.valueAt(i);
                sparseArray3.remove(cjVar2.f2579b);
                for (String str : cjVar2.f2582e.keySet()) {
                    map3.remove(str);
                }
            }
        }
    }

    /* renamed from: a */
    private synchronized void m19663a(List<C1130cj> list, Map<C1125cg, SparseArray<C1130cj>> map) {
        for (C1130cj cjVar : list) {
            int i = cjVar.f2579b;
            C1125cg cgVar = cjVar.f2578a;
            SparseArray<C1130cj> sparseArray = map.get(cgVar);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                map.put(cgVar, sparseArray);
            } else {
                C1130cj cjVar2 = sparseArray.get(i);
                if (cjVar2 != null) {
                    cjVar.m19669a(cjVar2);
                }
            }
            sparseArray.put(i, cjVar);
        }
    }

    /* renamed from: a */
    public static void m19659a(Map<C1125cg, Map<String, C1107by>> map, Map<C1125cg, Map<String, C1107by>> map2, C1125cg cgVar, boolean z) {
        for (Map.Entry<C1125cg, Map<String, C1107by>> entry : map.entrySet()) {
            C1125cg key = entry.getKey();
            if (cgVar == null || cgVar == key) {
                Map<String, C1107by> value = entry.getValue();
                if (z) {
                    value = new HashMap(value);
                }
                map2.put(key, value);
            }
        }
    }

    /* renamed from: a */
    public final synchronized void m19666a(C1125cg cgVar) {
        C1150cy.m19609a(3, "VariantsManager", "original Variants properties:" + this.f2584b.keySet().toString() + " with: " + this.f2583a.values().toString());
        m19659a(this.f2585c, this.f2584b, cgVar, true);
        StringBuilder sb = new StringBuilder("new Variants properties:");
        sb.append(this.f2584b.keySet().toString());
        C1150cy.m19609a(3, "VariantsManager", sb.toString());
    }

    /* renamed from: a */
    public final C1107by m19665a(String str, C1125cg cgVar) {
        if (cgVar == null) {
            for (Map<String, C1107by> map : this.f2584b.values()) {
                C1107by byVar = map.get(str);
                if (byVar != null) {
                    return byVar;
                }
            }
            return null;
        }
        Map<String, C1107by> map2 = this.f2584b.get(cgVar);
        if (map2 != null) {
            return map2.get(str);
        }
        return null;
    }

    /* renamed from: a */
    public final synchronized void m19667a() {
        m19649f();
        this.f2584b = new HashMap();
        for (C1125cg cgVar : C1125cg.m19677b()) {
            this.f2584b.put(cgVar, new HashMap());
        }
    }

    /* renamed from: a */
    private synchronized List<C1130cj> m19660a(Map<C1125cg, SparseArray<C1130cj>> map) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (SparseArray<C1130cj> sparseArray : map.values()) {
            for (int i = 0; i < sparseArray.size(); i++) {
                arrayList.add(sparseArray.valueAt(i));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final JSONObject m19658a(Map<C1125cg, SparseArray<C1130cj>> map, Map<C1125cg, Map<String, C1107by>> map2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            List<C1130cj> a = m19660a(map);
            if (z) {
                Collections.sort(a);
            }
            for (C1130cj cjVar : a) {
                Map<String, C1107by> map3 = map2.get(cjVar.f2578a);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Transition.MATCH_ID_STR, cjVar.f2579b);
                jSONObject2.put(LitePalParser.NODE_VERSION, cjVar.f2580c);
                jSONObject2.put("document", cjVar.f2578a.toString());
                JSONArray jSONArray2 = new JSONArray();
                for (Map.Entry<String, C1107by> entry : z ? new TreeMap(cjVar.f2582e).entrySet() : cjVar.m19670a()) {
                    String key = entry.getKey();
                    C1107by byVar = map3.get(key);
                    if (byVar != null) {
                        jSONArray2.put(byVar.m19726a(key));
                    }
                }
                jSONObject2.put("items", jSONArray2);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("variants", jSONArray);
            jSONObject.put("refreshInSeconds", this.f2586d);
            return jSONObject;
        } catch (JSONException e) {
            C1150cy.m19606a("VariantsManager", "Error to create JSON object.", e);
            return null;
        }
    }
}
