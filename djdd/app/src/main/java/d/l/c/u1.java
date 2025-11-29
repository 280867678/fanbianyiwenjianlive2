package d.l.c;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class u1 {

    /* renamed from: a  reason: collision with root package name */
    private String f10907a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<t1> f10908b = new ArrayList<>();

    public u1() {
    }

    public u1(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f10907a = str;
            return;
        }
        throw new IllegalArgumentException("the host is empty");
    }

    public synchronized t1 a() {
        for (int size = this.f10908b.size() - 1; size >= 0; size--) {
            t1 t1Var = this.f10908b.get(size);
            if (t1Var.m5937a()) {
                x1.a().m5972a(t1Var.a());
                return t1Var;
            }
        }
        return null;
    }

    public synchronized u1 a(JSONObject jSONObject) {
        this.f10907a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            this.f10908b.add(new t1(this.f10907a).a(jSONArray.getJSONObject(i2)));
        }
        return this;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5944a() {
        return this.f10907a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public ArrayList<t1> m5945a() {
        return this.f10908b;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized JSONObject m5946a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("host", this.f10907a);
        JSONArray jSONArray = new JSONArray();
        Iterator<t1> it = this.f10908b.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m5935a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public synchronized void a(t1 t1Var) {
        int i2 = 0;
        while (true) {
            if (i2 >= this.f10908b.size()) {
                break;
            } else if (this.f10908b.get(i2).a(t1Var)) {
                this.f10908b.set(i2, t1Var);
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= this.f10908b.size()) {
            this.f10908b.add(t1Var);
        }
    }

    public synchronized void a(boolean z) {
        ArrayList<t1> arrayList;
        for (int size = this.f10908b.size() - 1; size >= 0; size--) {
            t1 t1Var = this.f10908b.get(size);
            if (z) {
                if (t1Var.c()) {
                    arrayList = this.f10908b;
                    arrayList.remove(size);
                }
            } else if (!t1Var.b()) {
                arrayList = this.f10908b;
                arrayList.remove(size);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10907a);
        sb.append("\n");
        Iterator<t1> it = this.f10908b.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }
}
