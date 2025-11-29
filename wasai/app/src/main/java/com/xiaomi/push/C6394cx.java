package com.xiaomi.push;

import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.xiaomi.push.cx */
/* loaded from: classes2.dex */
class C6394cx implements Comparable<C6394cx> {

    /* renamed from: a */
    protected int f24215a;

    /* renamed from: a */
    private long f24216a;

    /* renamed from: a */
    String f24217a;

    /* renamed from: a */
    private final LinkedList<C6381cn> f24218a;

    public C6394cx() {
        this(null, 0);
    }

    public C6394cx(String str) {
        this(str, 0);
    }

    public C6394cx(String str, int i) {
        this.f24218a = new LinkedList<>();
        this.f24216a = 0L;
        this.f24217a = str;
        this.f24215a = i;
    }

    /* renamed from: a */
    public int compareTo(C6394cx cxVar) {
        if (cxVar == null) {
            return 1;
        }
        return cxVar.f24215a - this.f24215a;
    }

    /* renamed from: a */
    public synchronized C6394cx m2317a(JSONObject jSONObject) {
        this.f24216a = jSONObject.getLong("tt");
        this.f24215a = jSONObject.getInt("wt");
        this.f24217a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("ah");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f24218a.add(new C6381cn().m2392a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* renamed from: a */
    public synchronized JSONObject m2320a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("tt", this.f24216a);
        jSONObject.put("wt", this.f24215a);
        jSONObject.put("host", this.f24217a);
        JSONArray jSONArray = new JSONArray();
        Iterator<C6381cn> it2 = this.f24218a.iterator();
        while (it2.hasNext()) {
            jSONArray.put(it2.next().m2393a());
        }
        jSONObject.put("ah", jSONArray);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public synchronized void m2319a(C6381cn cnVar) {
        if (cnVar != null) {
            this.f24218a.add(cnVar);
            int a = cnVar.m2394a();
            if (a > 0) {
                this.f24215a += cnVar.m2394a();
            } else {
                int i = 0;
                for (int size = this.f24218a.size() - 1; size >= 0 && this.f24218a.get(size).m2394a() < 0; size--) {
                    i++;
                }
                this.f24215a += a * i;
            }
            if (this.f24218a.size() > 30) {
                this.f24215a -= this.f24218a.remove().m2394a();
            }
        }
    }

    public String toString() {
        return this.f24217a + ":" + this.f24215a;
    }
}
