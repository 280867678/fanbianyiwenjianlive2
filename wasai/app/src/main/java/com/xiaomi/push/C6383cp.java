package com.xiaomi.push;

import android.text.TextUtils;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.cp */
/* loaded from: classes2.dex */
public class C6383cp {

    /* renamed from: a */
    private String f24191a;

    /* renamed from: a */
    private final ArrayList<C6382co> f24192a = new ArrayList<>();

    public C6383cp() {
    }

    public C6383cp(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f24191a = str;
            return;
        }
        throw new IllegalArgumentException("the host is empty");
    }

    /* renamed from: a */
    public synchronized C6382co m2371a() {
        for (int size = this.f24192a.size() - 1; size >= 0; size--) {
            C6382co coVar = this.f24192a.get(size);
            if (coVar.m2388a()) {
                C6386cs.m2360a().m2351a(coVar.m2391a());
                return coVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public synchronized C6383cp m2366a(JSONObject jSONObject) {
        this.f24191a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f24192a.add(new C6382co(this.f24191a).m2378a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* renamed from: a */
    public String m2370a() {
        return this.f24191a;
    }

    /* renamed from: a */
    public ArrayList<C6382co> m2369a() {
        return this.f24192a;
    }

    /* renamed from: a */
    public synchronized JSONObject m2368a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("host", this.f24191a);
        JSONArray jSONArray = new JSONArray();
        Iterator<C6382co> it2 = this.f24192a.iterator();
        while (it2.hasNext()) {
            jSONArray.put(it2.next().m2389a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    /* renamed from: a */
    public synchronized void m2367a(C6382co coVar) {
        int i = 0;
        while (true) {
            if (i >= this.f24192a.size()) {
                break;
            } else if (this.f24192a.get(i).m2385a(coVar)) {
                this.f24192a.set(i, coVar);
                break;
            } else {
                i++;
            }
        }
        if (i >= this.f24192a.size()) {
            this.f24192a.add(coVar);
        }
    }

    /* renamed from: a */
    public synchronized void m2365a(boolean z) {
        ArrayList<C6382co> arrayList;
        for (int size = this.f24192a.size() - 1; size >= 0; size--) {
            C6382co coVar = this.f24192a.get(size);
            if (z) {
                if (coVar.m2373c()) {
                    arrayList = this.f24192a;
                    arrayList.remove(size);
                }
            } else if (!coVar.mo2331b()) {
                arrayList = this.f24192a;
                arrayList.remove(size);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f24191a);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        Iterator<C6382co> it2 = this.f24192a.iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
        }
        return sb.toString();
    }
}
