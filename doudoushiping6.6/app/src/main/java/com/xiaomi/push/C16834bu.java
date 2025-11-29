package com.xiaomi.push;

import android.text.TextUtils;
import com.alipay.sdk.app.p079a.C2734c;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.xiaomi.push.bu */
/* loaded from: classes5.dex */
public class C16834bu {

    /* renamed from: a */
    public String f52834a;

    /* renamed from: b */
    public String f52835b;

    /* renamed from: c */
    public String f52836c;

    /* renamed from: d */
    public String f52837d;

    /* renamed from: e */
    public String f52838e;

    /* renamed from: f */
    public String f52839f;

    /* renamed from: g */
    public String f52840g;

    /* renamed from: h */
    protected String f52841h;

    /* renamed from: i */
    private long f52842i;

    /* renamed from: k */
    private String f52844k;

    /* renamed from: j */
    private ArrayList<C16848cd> f52843j = new ArrayList<>();

    /* renamed from: l */
    private double f52845l = 0.1d;

    /* renamed from: m */
    private String f52846m = "s.mi1.cc";

    /* renamed from: n */
    private long f52847n = 86400000;

    public C16834bu(String str) {
        this.f52834a = "";
        if (!TextUtils.isEmpty(str)) {
            this.f52842i = System.currentTimeMillis();
            this.f52843j.add(new C16848cd(str, -1));
            this.f52834a = C16838by.m21228b();
            this.f52835b = str;
            return;
        }
        throw new IllegalArgumentException("the host is empty");
    }

    /* renamed from: d */
    private synchronized void m21250d(String str) {
        Iterator<C16848cd> it2 = this.f52843j.iterator();
        while (it2.hasNext()) {
            if (TextUtils.equals(it2.next().f52876a, str)) {
                it2.remove();
            }
        }
    }

    /* renamed from: a */
    public synchronized C16834bu m21258a(JSONObject jSONObject) {
        this.f52834a = jSONObject.optString(C2734c.f5474a);
        this.f52847n = jSONObject.getLong("ttl");
        this.f52845l = jSONObject.getDouble("pct");
        this.f52842i = jSONObject.getLong("ts");
        this.f52837d = jSONObject.optString(AopConstants.CITY);
        this.f52836c = jSONObject.optString("prv");
        this.f52840g = jSONObject.optString("cty");
        this.f52838e = jSONObject.optString("isp");
        this.f52839f = jSONObject.optString("ip");
        this.f52835b = jSONObject.optString("host");
        this.f52841h = jSONObject.optString("xf");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            m21263a(new C16848cd().m21144a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* renamed from: a */
    public ArrayList<String> m21262a(String str) {
        if (!TextUtils.isEmpty(str)) {
            URL url = new URL(str);
            if (TextUtils.equals(url.getHost(), this.f52835b)) {
                ArrayList<String> arrayList = new ArrayList<>();
                Iterator<String> it2 = mo21159a(true).iterator();
                while (it2.hasNext()) {
                    C16836bw a = C16836bw.m21239a(it2.next(), url.getPort());
                    arrayList.add(new URL(url.getProtocol(), a.m21238b(), a.m21240a(), url.getFile()).toString());
                }
                return arrayList;
            }
            throw new IllegalArgumentException("the url is not supported by the fallback");
        }
        throw new IllegalArgumentException("the url is empty.");
    }

    /* renamed from: a */
    public synchronized ArrayList<String> mo21159a(boolean z) {
        ArrayList<String> arrayList;
        String substring;
        C16848cd[] cdVarArr = new C16848cd[this.f52843j.size()];
        this.f52843j.toArray(cdVarArr);
        Arrays.sort(cdVarArr);
        arrayList = new ArrayList<>();
        for (C16848cd cdVar : cdVarArr) {
            if (z) {
                substring = cdVar.f52876a;
            } else {
                int indexOf = cdVar.f52876a.indexOf(C16737c.f52579I);
                substring = indexOf != -1 ? cdVar.f52876a.substring(0, indexOf) : cdVar.f52876a;
            }
            arrayList.add(substring);
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m21266a(double d) {
        this.f52845l = d;
    }

    /* renamed from: a */
    public void m21265a(long j) {
        if (j > 0) {
            this.f52847n = j;
            return;
        }
        throw new IllegalArgumentException("the duration is invalid " + j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m21263a(C16848cd cdVar) {
        m21250d(cdVar.f52876a);
        this.f52843j.add(cdVar);
    }

    /* renamed from: a */
    public void m21261a(String str, int i, long j, long j2, Exception exc) {
        mo21160a(str, new C16833bt(i, j, j2, exc));
    }

    /* renamed from: a */
    public void m21260a(String str, long j, long j2) {
        try {
            m21255b(new URL(str).getHost(), j, j2);
        } catch (MalformedURLException unused) {
        }
    }

    /* renamed from: a */
    public void m21259a(String str, long j, long j2, Exception exc) {
        try {
            m21254b(new URL(str).getHost(), j, j2, exc);
        } catch (MalformedURLException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
        r1.m21146a(r5);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void mo21160a(java.lang.String r4, com.xiaomi.push.C16833bt r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.ArrayList<com.xiaomi.push.cd> r0 = r3.f52843j     // Catch: java.lang.Throwable -> L20
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L20
        L7:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L20
            com.xiaomi.push.cd r1 = (com.xiaomi.push.C16848cd) r1     // Catch: java.lang.Throwable -> L20
            java.lang.String r2 = r1.f52876a     // Catch: java.lang.Throwable -> L20
            boolean r2 = android.text.TextUtils.equals(r4, r2)     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto L7
            r1.m21146a(r5)     // Catch: java.lang.Throwable -> L20
        L1e:
            monitor-exit(r3)
            return
        L20:
            r4 = move-exception
            monitor-exit(r3)
            goto L24
        L23:
            throw r4
        L24:
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C16834bu.mo21160a(java.lang.String, com.xiaomi.push.bt):void");
    }

    /* renamed from: a */
    public synchronized void m21257a(String[] strArr) {
        int i;
        int size = this.f52843j.size() - 1;
        while (true) {
            i = 0;
            if (size < 0) {
                break;
            }
            int length = strArr.length;
            while (true) {
                if (i < length) {
                    if (TextUtils.equals(this.f52843j.get(size).f52876a, strArr[i])) {
                        this.f52843j.remove(size);
                        break;
                    }
                    i++;
                }
            }
            size--;
        }
        Iterator<C16848cd> it2 = this.f52843j.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            C16848cd next = it2.next();
            if (next.f52877b > i2) {
                i2 = next.f52877b;
            }
        }
        while (i < strArr.length) {
            m21263a(new C16848cd(strArr[i], (strArr.length + i2) - i));
            i++;
        }
    }

    /* renamed from: a */
    public boolean m21267a() {
        return TextUtils.equals(this.f52834a, C16838by.m21228b());
    }

    /* renamed from: a */
    public boolean m21264a(C16834bu buVar) {
        return TextUtils.equals(this.f52834a, buVar.f52834a);
    }

    /* renamed from: b */
    public synchronized void m21256b(String str) {
        m21263a(new C16848cd(str));
    }

    /* renamed from: b */
    public void m21255b(String str, long j, long j2) {
        m21261a(str, 0, j, j2, null);
    }

    /* renamed from: b */
    public void m21254b(String str, long j, long j2, Exception exc) {
        m21261a(str, -1, j, j2, exc);
    }

    /* renamed from: b */
    public boolean mo21158b() {
        return System.currentTimeMillis() - this.f52842i < this.f52847n;
    }

    /* renamed from: c */
    public void m21252c(String str) {
        this.f52846m = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m21253c() {
        long j = this.f52847n;
        if (864000000 >= j) {
            j = 864000000;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = this.f52842i;
        return currentTimeMillis - j2 > j || (currentTimeMillis - j2 > this.f52847n && this.f52834a.startsWith("WIFI-"));
    }

    /* renamed from: d */
    public synchronized ArrayList<String> m21251d() {
        return mo21159a(false);
    }

    /* renamed from: e */
    public synchronized String m21249e() {
        if (!TextUtils.isEmpty(this.f52844k)) {
            return this.f52844k;
        } else if (TextUtils.isEmpty(this.f52838e)) {
            return "hardcode_isp";
        } else {
            this.f52844k = C16800as.m21349a(new String[]{this.f52838e, this.f52836c, this.f52837d, this.f52840g, this.f52839f}, AbstractC17582d.f55805a);
            return this.f52844k;
        }
    }

    /* renamed from: f */
    public synchronized JSONObject m21248f() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put(C2734c.f5474a, this.f52834a);
        jSONObject.put("ttl", this.f52847n);
        jSONObject.put("pct", this.f52845l);
        jSONObject.put("ts", this.f52842i);
        jSONObject.put(AopConstants.CITY, this.f52837d);
        jSONObject.put("prv", this.f52836c);
        jSONObject.put("cty", this.f52840g);
        jSONObject.put("isp", this.f52838e);
        jSONObject.put("ip", this.f52839f);
        jSONObject.put("host", this.f52835b);
        jSONObject.put("xf", this.f52841h);
        JSONArray jSONArray = new JSONArray();
        Iterator<C16848cd> it2 = this.f52843j.iterator();
        while (it2.hasNext()) {
            jSONArray.put(it2.next().m21147a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f52834a);
        sb.append("\n");
        sb.append(m21249e());
        Iterator<C16848cd> it2 = this.f52843j.iterator();
        while (it2.hasNext()) {
            sb.append("\n");
            sb.append(it2.next().toString());
        }
        sb.append("\n");
        return sb.toString();
    }
}
