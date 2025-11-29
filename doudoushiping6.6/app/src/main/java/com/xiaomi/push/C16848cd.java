package com.xiaomi.push;

import com.google.android.exoplayer2.text.p214f.C6639b;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.xiaomi.push.cd */
/* loaded from: classes5.dex */
class C16848cd implements Comparable<C16848cd> {

    /* renamed from: a */
    String f52876a;

    /* renamed from: b */
    protected int f52877b;

    /* renamed from: c */
    private final LinkedList<C16833bt> f52878c;

    /* renamed from: d */
    private long f52879d;

    public C16848cd() {
        this(null, 0);
    }

    public C16848cd(String str) {
        this(str, 0);
    }

    public C16848cd(String str, int i) {
        this.f52878c = new LinkedList<>();
        this.f52879d = 0L;
        this.f52876a = str;
        this.f52877b = i;
    }

    /* renamed from: a */
    public int compareTo(C16848cd cdVar) {
        if (cdVar == null) {
            return 1;
        }
        return cdVar.f52877b - this.f52877b;
    }

    /* renamed from: a */
    public synchronized C16848cd m21144a(JSONObject jSONObject) {
        this.f52879d = jSONObject.getLong(C6639b.f21505a);
        this.f52877b = jSONObject.getInt("wt");
        this.f52876a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("ah");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f52878c.add(new C16833bt().m21269a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* renamed from: a */
    public synchronized JSONObject m21147a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put(C6639b.f21505a, this.f52879d);
        jSONObject.put("wt", this.f52877b);
        jSONObject.put("host", this.f52876a);
        JSONArray jSONArray = new JSONArray();
        Iterator<C16833bt> it2 = this.f52878c.iterator();
        while (it2.hasNext()) {
            jSONArray.put(it2.next().m21268b());
        }
        jSONObject.put("ah", jSONArray);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public synchronized void m21146a(C16833bt btVar) {
        if (btVar != null) {
            this.f52878c.add(btVar);
            int a = btVar.m21270a();
            if (a > 0) {
                this.f52877b += btVar.m21270a();
            } else {
                int i = 0;
                for (int size = this.f52878c.size() - 1; size >= 0 && this.f52878c.get(size).m21270a() < 0; size--) {
                    i++;
                }
                this.f52877b += a * i;
            }
            if (this.f52878c.size() > 30) {
                this.f52877b -= this.f52878c.remove().m21270a();
            }
        }
    }

    public String toString() {
        return this.f52876a + C16737c.f52579I + this.f52877b;
    }
}
