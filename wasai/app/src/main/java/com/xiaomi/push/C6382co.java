package com.xiaomi.push;

import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.xiaomi.push.co */
/* loaded from: classes2.dex */
public class C6382co {

    /* renamed from: a */
    private long f24178a;

    /* renamed from: a */
    public String f24179a;

    /* renamed from: b */
    public String f24182b;

    /* renamed from: c */
    public String f24183c;

    /* renamed from: d */
    public String f24184d;

    /* renamed from: e */
    public String f24185e;

    /* renamed from: f */
    public String f24186f;

    /* renamed from: g */
    public String f24187g;

    /* renamed from: h */
    protected String f24188h;

    /* renamed from: i */
    private String f24189i;

    /* renamed from: a */
    private ArrayList<C6394cx> f24180a = new ArrayList<>();

    /* renamed from: a */
    private double f24177a = 0.1d;

    /* renamed from: j */
    private String f24190j = "s.mi1.cc";

    /* renamed from: b */
    private long f24181b = JConstants.DAY;

    public C6382co(String str) {
        this.f24179a = "";
        if (!TextUtils.isEmpty(str)) {
            this.f24178a = System.currentTimeMillis();
            this.f24180a.add(new C6394cx(str, -1));
            this.f24179a = C6386cs.m2359a();
            this.f24182b = str;
            return;
        }
        throw new IllegalArgumentException("the host is empty");
    }

    /* renamed from: c */
    private synchronized void m2372c(String str) {
        Iterator<C6394cx> it2 = this.f24180a.iterator();
        while (it2.hasNext()) {
            if (TextUtils.equals(it2.next().f24217a, str)) {
                it2.remove();
            }
        }
    }

    /* renamed from: a */
    public synchronized C6382co m2378a(JSONObject jSONObject) {
        this.f24179a = jSONObject.optString("net");
        this.f24181b = jSONObject.getLong("ttl");
        this.f24177a = jSONObject.getDouble("pct");
        this.f24178a = jSONObject.getLong("ts");
        this.f24184d = jSONObject.optString("city");
        this.f24183c = jSONObject.optString("prv");
        this.f24187g = jSONObject.optString("cty");
        this.f24185e = jSONObject.optString("isp");
        this.f24186f = jSONObject.optString("ip");
        this.f24182b = jSONObject.optString("host");
        this.f24188h = jSONObject.optString("xf");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            m2384a(new C6394cx().m2317a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* renamed from: a */
    public synchronized String m2391a() {
        if (!TextUtils.isEmpty(this.f24189i)) {
            return this.f24189i;
        } else if (TextUtils.isEmpty(this.f24185e)) {
            return "hardcode_isp";
        } else {
            this.f24189i = C6347bm.m2514a(new String[]{this.f24185e, this.f24183c, this.f24184d, this.f24187g, this.f24186f}, "_");
            return this.f24189i;
        }
    }

    /* renamed from: a */
    public synchronized ArrayList<String> m2390a() {
        return mo2332a(false);
    }

    /* renamed from: a */
    public ArrayList<String> m2383a(String str) {
        if (!TextUtils.isEmpty(str)) {
            URL url = new URL(str);
            if (TextUtils.equals(url.getHost(), this.f24182b)) {
                ArrayList<String> arrayList = new ArrayList<>();
                Iterator<String> it2 = mo2332a(true).iterator();
                while (it2.hasNext()) {
                    C6384cq a = C6384cq.m2362a(it2.next(), url.getPort());
                    arrayList.add(new URL(url.getProtocol(), a.m2363a(), a.m2364a(), url.getFile()).toString());
                }
                return arrayList;
            }
            throw new IllegalArgumentException("the url is not supported by the fallback");
        }
        throw new IllegalArgumentException("the url is empty.");
    }

    /* renamed from: a */
    public synchronized ArrayList<String> mo2332a(boolean z) {
        ArrayList<String> arrayList;
        String substring;
        C6394cx[] cxVarArr = new C6394cx[this.f24180a.size()];
        this.f24180a.toArray(cxVarArr);
        Arrays.sort(cxVarArr);
        arrayList = new ArrayList<>();
        for (C6394cx cxVar : cxVarArr) {
            if (z) {
                substring = cxVar.f24217a;
            } else {
                int indexOf = cxVar.f24217a.indexOf(":");
                substring = indexOf != -1 ? cxVar.f24217a.substring(0, indexOf) : cxVar.f24217a;
            }
            arrayList.add(substring);
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized JSONObject m2389a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("net", this.f24179a);
        jSONObject.put("ttl", this.f24181b);
        jSONObject.put("pct", this.f24177a);
        jSONObject.put("ts", this.f24178a);
        jSONObject.put("city", this.f24184d);
        jSONObject.put("prv", this.f24183c);
        jSONObject.put("cty", this.f24187g);
        jSONObject.put("isp", this.f24185e);
        jSONObject.put("ip", this.f24186f);
        jSONObject.put("host", this.f24182b);
        jSONObject.put("xf", this.f24188h);
        JSONArray jSONArray = new JSONArray();
        Iterator<C6394cx> it2 = this.f24180a.iterator();
        while (it2.hasNext()) {
            jSONArray.put(it2.next().m2320a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    /* renamed from: a */
    public void m2387a(double d) {
        this.f24177a = d;
    }

    /* renamed from: a */
    public void m2386a(long j) {
        if (j > 0) {
            this.f24181b = j;
            return;
        }
        throw new IllegalArgumentException("the duration is invalid " + j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m2384a(C6394cx cxVar) {
        m2372c(cxVar.f24217a);
        this.f24180a.add(cxVar);
    }

    /* renamed from: a */
    public synchronized void m2382a(String str) {
        m2384a(new C6394cx(str));
    }

    /* renamed from: a */
    public void m2381a(String str, int i, long j, long j2, Exception exc) {
        mo2333a(str, new C6381cn(i, j, j2, exc));
    }

    /* renamed from: a */
    public void m2380a(String str, long j, long j2) {
        try {
            m2375b(new URL(str).getHost(), j, j2);
        } catch (MalformedURLException unused) {
        }
    }

    /* renamed from: a */
    public void m2379a(String str, long j, long j2, Exception exc) {
        try {
            m2374b(new URL(str).getHost(), j, j2, exc);
        } catch (MalformedURLException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
        r1.m2319a(r5);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void mo2333a(java.lang.String r4, com.xiaomi.push.C6381cn r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.ArrayList<com.xiaomi.push.cx> r0 = r3.f24180a     // Catch: all -> 0x0020
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0020
        L_0x0007:
            boolean r1 = r0.hasNext()     // Catch: all -> 0x0020
            if (r1 == 0) goto L_0x001e
            java.lang.Object r1 = r0.next()     // Catch: all -> 0x0020
            com.xiaomi.push.cx r1 = (com.xiaomi.push.C6394cx) r1     // Catch: all -> 0x0020
            java.lang.String r2 = r1.f24217a     // Catch: all -> 0x0020
            boolean r2 = android.text.TextUtils.equals(r4, r2)     // Catch: all -> 0x0020
            if (r2 == 0) goto L_0x0007
            r1.m2319a(r5)     // Catch: all -> 0x0020
        L_0x001e:
            monitor-exit(r3)
            return
        L_0x0020:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C6382co.mo2333a(java.lang.String, com.xiaomi.push.cn):void");
    }

    /* renamed from: a */
    public synchronized void m2377a(String[] strArr) {
        int i;
        int size = this.f24180a.size() - 1;
        while (true) {
            i = 0;
            if (size < 0) {
                break;
            }
            int length = strArr.length;
            while (true) {
                if (i < length) {
                    if (TextUtils.equals(this.f24180a.get(size).f24217a, strArr[i])) {
                        this.f24180a.remove(size);
                        break;
                    }
                    i++;
                }
            }
            size--;
        }
        Iterator<C6394cx> it2 = this.f24180a.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            C6394cx next = it2.next();
            if (next.f24215a > i2) {
                i2 = next.f24215a;
            }
        }
        while (i < strArr.length) {
            m2384a(new C6394cx(strArr[i], (strArr.length + i2) - i));
            i++;
        }
    }

    /* renamed from: a */
    public boolean m2388a() {
        return TextUtils.equals(this.f24179a, C6386cs.m2359a());
    }

    /* renamed from: a */
    public boolean m2385a(C6382co coVar) {
        return TextUtils.equals(this.f24179a, coVar.f24179a);
    }

    /* renamed from: b */
    public void m2376b(String str) {
        this.f24190j = str;
    }

    /* renamed from: b */
    public void m2375b(String str, long j, long j2) {
        m2381a(str, 0, j, j2, null);
    }

    /* renamed from: b */
    public void m2374b(String str, long j, long j2, Exception exc) {
        m2381a(str, -1, j, j2, exc);
    }

    /* renamed from: b */
    public boolean mo2331b() {
        return System.currentTimeMillis() - this.f24178a < this.f24181b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m2373c() {
        long j = this.f24181b;
        if (864000000 >= j) {
            j = 864000000;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = this.f24178a;
        return currentTimeMillis - j2 > j || (currentTimeMillis - j2 > this.f24181b && this.f24179a.startsWith("WIFI-"));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f24179a);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(m2391a());
        Iterator<C6394cx> it2 = this.f24180a.iterator();
        while (it2.hasNext()) {
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            sb.append(it2.next().toString());
        }
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        return sb.toString();
    }
}
