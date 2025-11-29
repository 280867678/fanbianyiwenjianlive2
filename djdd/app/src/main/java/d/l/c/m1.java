package d.l.c;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class m1 implements r1 {

    /* renamed from: k  reason: collision with root package name */
    private static m1 f10604k;

    /* renamed from: a  reason: collision with root package name */
    private l1 f10605a;

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, k1> f10606b;

    /* renamed from: c  reason: collision with root package name */
    private String f10607c;

    /* renamed from: d  reason: collision with root package name */
    private Context f10608d;

    /* renamed from: e  reason: collision with root package name */
    private String f10609e;

    /* renamed from: f  reason: collision with root package name */
    private String f10610f;

    /* renamed from: g  reason: collision with root package name */
    private int f10611g;

    /* renamed from: h  reason: collision with root package name */
    private int f10612h;

    /* renamed from: i  reason: collision with root package name */
    private int f10613i;

    /* renamed from: j  reason: collision with root package name */
    private int f10614j;

    public static synchronized m1 a() {
        m1 m1Var;
        synchronized (m1.class) {
            m1Var = f10604k;
        }
        return m1Var;
    }

    private String a(ArrayList<j1> arrayList, String str) {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.f10607c)) {
            jSONObject.put("imei", p1.a(this.f10607c));
        }
        jSONObject.put("actionType", str);
        jSONObject.put("actionTime", System.currentTimeMillis());
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            JSONObject jSONObject2 = null;
            if (TextUtils.isEmpty(arrayList.get(i2).f10386c)) {
                jSONObject2 = new JSONObject();
            } else {
                try {
                    jSONObject2 = new JSONObject(arrayList.get(i2).f10386c);
                } catch (Exception unused) {
                    Log.e("com.xiaomi.miui.ads.pushsdk", "content 不是json串");
                }
            }
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put("adId", arrayList.get(i2).f10384a);
            arrayList2.add(jSONObject2);
        }
        jSONObject.put("adList", new JSONArray((Collection) arrayList2));
        return Base64.encodeToString(jSONObject.toString().getBytes(), 2);
    }

    private void a(k1 k1Var) {
        if (!this.f10606b.containsKey(k1Var.f10521c)) {
            this.f10612h++;
            p1.m5871a("send: " + this.f10612h);
            n1 n1Var = new n1(this, this.f10609e, this.f10610f, k1Var);
            this.f10606b.put(k1Var.f10521c, k1Var);
            n1Var.execute(new String[0]);
        }
    }

    private void a(ArrayList<j1> arrayList, String str, int i2) {
        try {
            String a2 = a(arrayList, str);
            String a3 = p1.a(a2);
            if (b(new k1(i2, a2, a3))) {
                a(new k1(i2, a2, a3));
            }
        } catch (JSONException unused) {
        }
    }

    private boolean b(k1 k1Var) {
        if (o1.a(this.f10608d)) {
            return true;
        }
        c(k1Var);
        return false;
    }

    private void c(k1 k1Var) {
        this.f10614j++;
        p1.m5871a("cacheCount: " + this.f10614j);
        this.f10605a.a(k1Var);
        this.f10605a.a();
    }

    public void a(j1 j1Var) {
        if (j1Var.f10384a > 0) {
            ArrayList<j1> arrayList = new ArrayList<>();
            arrayList.add(j1Var);
            a(arrayList, "click", j1Var.f10385b);
        }
    }

    @Override // d.l.c.r1
    public void a(Integer num, k1 k1Var) {
        if (this.f10606b.containsKey(k1Var.f10521c)) {
            if (num.intValue() != 0) {
                this.f10613i++;
                p1.m5871a("faild: " + this.f10613i + " " + k1Var.f10521c + "  " + this.f10606b.size());
                c(k1Var);
            } else {
                this.f10611g++;
                p1.m5871a("success: " + this.f10611g);
            }
            this.f10606b.remove(k1Var.f10521c);
        }
    }

    public void b(j1 j1Var) {
        if (j1Var.f10384a > 0) {
            ArrayList<j1> arrayList = new ArrayList<>();
            arrayList.add(j1Var);
            a(arrayList, "remove", j1Var.f10385b);
        }
    }

    public void c(j1 j1Var) {
        if (j1Var.f10384a > 0) {
            ArrayList<j1> arrayList = new ArrayList<>();
            arrayList.add(j1Var);
            a(arrayList, "received", j1Var.f10385b);
        }
    }
}
