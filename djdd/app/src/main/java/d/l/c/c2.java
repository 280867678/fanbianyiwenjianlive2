package d.l.c;

import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
class c2 implements Comparable<c2> {

    /* renamed from: a  reason: collision with root package name */
    private final LinkedList<s1> f10112a;

    /* renamed from: b  reason: collision with root package name */
    String f10113b;

    /* renamed from: c  reason: collision with root package name */
    private long f10114c;

    /* renamed from: d  reason: collision with root package name */
    protected int f10115d;

    public c2() {
        this(null, 0);
    }

    public c2(String str) {
        this(str, 0);
    }

    public c2(String str, int i2) {
        this.f10112a = new LinkedList<>();
        this.f10114c = 0L;
        this.f10113b = str;
        this.f10115d = i2;
    }

    /* renamed from: a */
    public int compareTo(c2 c2Var) {
        if (c2Var == null) {
            return 1;
        }
        return c2Var.f10115d - this.f10115d;
    }

    public synchronized c2 a(JSONObject jSONObject) {
        this.f10114c = jSONObject.getLong("tt");
        this.f10115d = jSONObject.getInt("wt");
        this.f10113b = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("ah");
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            this.f10112a.add(new s1().a(jSONArray.getJSONObject(i2)));
        }
        return this;
    }

    public synchronized JSONObject a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("tt", this.f10114c);
        jSONObject.put("wt", this.f10115d);
        jSONObject.put("host", this.f10113b);
        JSONArray jSONArray = new JSONArray();
        Iterator<s1> it = this.f10112a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m5896a());
        }
        jSONObject.put("ah", jSONArray);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void a(s1 s1Var) {
        if (s1Var != null) {
            this.f10112a.add(s1Var);
            int a2 = s1Var.a();
            if (a2 > 0) {
                this.f10115d += s1Var.a();
            } else {
                int i2 = 0;
                for (int size = this.f10112a.size() - 1; size >= 0 && this.f10112a.get(size).a() < 0; size--) {
                    i2++;
                }
                this.f10115d += a2 * i2;
            }
            if (this.f10112a.size() > 30) {
                this.f10115d -= this.f10112a.remove().a();
            }
        }
    }

    public String toString() {
        return this.f10113b + ":" + this.f10115d;
    }
}
