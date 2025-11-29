package com.gg.ssp.net.x.d;

import android.text.TextUtils;
import com.gg.ssp.net.x.a.b.e;
import com.gg.ssp.net.x.d.c.b;
import com.gg.ssp.net.x.d.c.c;
import com.gg.ssp.net.x.d.c.f;
import com.gg.ssp.net.x.d.c.g;
import com.gg.ssp.net.x.d.c.h;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BaseParams */
public abstract class a {
    private String a = "UTF-8";
    private g b;
    private String c;
    private String d;
    private boolean e = false;
    private boolean f = false;
    private f g;
    private final List<d> h = new ArrayList();
    private final List<e> i = new ArrayList();
    private final List<e> j = new ArrayList();

    public String a() {
        return this.a;
    }

    public void a(g gVar) {
        this.b = gVar;
    }

    public g b() {
        return this.b;
    }

    public void a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            d dVar = new d(str, str2, true);
            Iterator<d> it2 = this.h.iterator();
            while (it2.hasNext()) {
                if (str.equals(it2.next().a)) {
                    it2.remove();
                }
            }
            this.h.add(dVar);
        }
    }

    public void a(String str, Object obj) {
        if (g.c(this.b)) {
            a(str, obj, null, null);
        } else {
            b(str, obj);
        }
    }

    public void b(String str, Object obj) {
        if (!TextUtils.isEmpty(str)) {
            if (obj instanceof Iterable) {
                for (Object obj2 : (Iterable) obj) {
                    this.i.add(new b(str, obj2));
                }
                return;
            }
            int i2 = 0;
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                while (i2 < length) {
                    this.i.add(new b(str, jSONArray.opt(i2)));
                    i2++;
                }
            } else if (obj == null || !obj.getClass().isArray()) {
                this.i.add(new e(str, obj));
            } else {
                int length2 = Array.getLength(obj);
                while (i2 < length2) {
                    this.i.add(new b(str, Array.get(obj, i2)));
                    i2++;
                }
            }
        }
    }

    public void a(String str, Object obj, String str2, String str3) {
        if (TextUtils.isEmpty(str) && obj == null) {
            return;
        }
        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
            this.j.add(new c(this, str, obj, str2, str3));
        } else if (obj instanceof Iterable) {
            for (Object obj2 : (Iterable) obj) {
                this.j.add(new b(str, obj2));
            }
        } else {
            int i2 = 0;
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                while (i2 < length) {
                    this.j.add(new b(str, jSONArray.opt(i2)));
                    i2++;
                }
            } else if (obj instanceof byte[]) {
                this.j.add(new e(str, obj));
            } else if (obj == null || !obj.getClass().isArray()) {
                this.j.add(new e(str, obj));
            } else {
                int length2 = Array.getLength(obj);
                while (i2 < length2) {
                    this.j.add(new b(str, Array.get(obj, i2)));
                    i2++;
                }
            }
        }
    }

    public void a(String str) {
        this.c = str;
    }

    public List<d> c() {
        return new ArrayList(this.h);
    }

    public List<e> d() {
        g();
        return new ArrayList(this.i);
    }

    public List<e> b(String str) {
        ArrayList arrayList = new ArrayList();
        for (e eVar : this.i) {
            if (str != null && str.equals(eVar.a)) {
                arrayList.add(eVar);
            }
        }
        for (e eVar2 : this.j) {
            if (str == null && eVar2.a == null) {
                arrayList.add(eVar2);
            } else if (str != null && str.equals(eVar2.a)) {
                arrayList.add(eVar2);
            }
        }
        return arrayList;
    }

    public void e() {
        this.i.clear();
        this.j.clear();
        this.c = null;
        this.d = null;
        this.g = null;
    }

    public f f() {
        g();
        f fVar = this.g;
        if (fVar != null) {
            return fVar;
        }
        if (!TextUtils.isEmpty(this.c)) {
            g gVar = new g(this.c, this.a);
            gVar.a(this.d);
            return gVar;
        } else if (this.e) {
            c cVar = new c(this.j, this.a);
            cVar.a(this.d);
            return cVar;
        } else if (this.j.size() == 1) {
            e eVar = this.j.get(0);
            String str = eVar.a;
            Object obj = eVar.b;
            String str2 = null;
            if (eVar instanceof c) {
                str2 = ((c) eVar).d;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = this.d;
            }
            if (obj instanceof File) {
                return new com.gg.ssp.net.x.d.c.a((File) obj, str2);
            }
            if (obj instanceof InputStream) {
                return new b((InputStream) obj, str2);
            }
            if (obj instanceof byte[]) {
                return new b(new ByteArrayInputStream((byte[]) obj), str2);
            }
            if (TextUtils.isEmpty(str)) {
                g gVar2 = new g(eVar.a(), this.a);
                gVar2.a(str2);
                return gVar2;
            }
            h hVar = new h(this.j, this.a);
            hVar.a(str2);
            return hVar;
        } else {
            h hVar2 = new h(this.j, this.a);
            hVar2.a(this.d);
            return hVar2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.i.isEmpty()) {
            for (e eVar : this.i) {
                sb.append(eVar.a);
                sb.append("=");
                sb.append(eVar.b);
                sb.append("&");
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        if (!TextUtils.isEmpty(this.c)) {
            sb.append("<");
            sb.append(this.c);
            sb.append(">");
        } else if (!this.j.isEmpty()) {
            sb.append("<");
            for (e eVar2 : this.j) {
                sb.append(eVar2.a);
                sb.append("=");
                sb.append(eVar2.b);
                sb.append("&");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(">");
        }
        return sb.toString();
    }

    private synchronized void g() {
        JSONObject jSONObject;
        if (!this.j.isEmpty()) {
            if (this.g != null || !g.c(this.b)) {
                this.i.addAll(this.j);
                this.j.clear();
                return;
            }
            if (this.f) {
                try {
                    if (!TextUtils.isEmpty(this.c)) {
                        jSONObject = new JSONObject(this.c);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    a(jSONObject, this.j);
                    this.c = jSONObject.toString();
                    this.j.clear();
                } catch (JSONException e2) {
                    throw new IllegalArgumentException(e2.getMessage(), e2);
                }
            } else if (!TextUtils.isEmpty(this.c)) {
                this.i.addAll(this.j);
                this.j.clear();
            }
        }
    }

    private void a(JSONObject jSONObject, List<e> list) {
        JSONArray jSONArray;
        HashSet hashSet = new HashSet(list.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            e eVar = list.get(i2);
            String str = eVar.a;
            if (!TextUtils.isEmpty(str)) {
                if (linkedHashMap.containsKey(str)) {
                    jSONArray = (JSONArray) linkedHashMap.get(str);
                } else {
                    jSONArray = new JSONArray();
                    linkedHashMap.put(str, jSONArray);
                }
                jSONArray.put(o.a(eVar.b));
                if (eVar instanceof b) {
                    hashSet.add(str);
                }
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            JSONArray jSONArray2 = (JSONArray) entry.getValue();
            if (jSONArray2.length() > 1 || hashSet.contains(str2)) {
                jSONObject.put(str2, jSONArray2);
            } else {
                jSONObject.put(str2, jSONArray2.get(0));
            }
        }
    }
}
