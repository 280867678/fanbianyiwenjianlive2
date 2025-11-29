package d.l.c;

import android.text.TextUtils;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.util.t;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class t1 {

    /* renamed from: a  reason: collision with root package name */
    public String f10858a;

    /* renamed from: b  reason: collision with root package name */
    private long f10859b;

    /* renamed from: d  reason: collision with root package name */
    public String f10861d;

    /* renamed from: e  reason: collision with root package name */
    public String f10862e;

    /* renamed from: f  reason: collision with root package name */
    public String f10863f;

    /* renamed from: g  reason: collision with root package name */
    public String f10864g;

    /* renamed from: h  reason: collision with root package name */
    public String f10865h;

    /* renamed from: i  reason: collision with root package name */
    public String f10866i;

    /* renamed from: j  reason: collision with root package name */
    protected String f10867j;

    /* renamed from: k  reason: collision with root package name */
    private String f10868k;

    /* renamed from: c  reason: collision with root package name */
    private ArrayList<c2> f10860c = new ArrayList<>();
    private double l = 0.1d;
    private String m = "s.mi1.cc";
    private long n = t.T_MS_DAY;

    public t1(String str) {
        this.f10858a = "";
        if (!TextUtils.isEmpty(str)) {
            this.f10859b = System.currentTimeMillis();
            this.f10860c.add(new c2(str, -1));
            this.f10858a = x1.m5968a();
            this.f10861d = str;
            return;
        }
        throw new IllegalArgumentException("the host is empty");
    }

    private synchronized void c(String str) {
        Iterator<c2> it = this.f10860c.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().f10113b, str)) {
                it.remove();
            }
        }
    }

    public synchronized t1 a(JSONObject jSONObject) {
        this.f10858a = jSONObject.optString("net");
        this.n = jSONObject.getLong("ttl");
        this.l = jSONObject.getDouble("pct");
        this.f10859b = jSONObject.getLong("ts");
        this.f10863f = jSONObject.optString("city");
        this.f10862e = jSONObject.optString("prv");
        this.f10866i = jSONObject.optString("cty");
        this.f10864g = jSONObject.optString("isp");
        this.f10865h = jSONObject.optString(LoginConstants.IP);
        this.f10861d = jSONObject.optString("host");
        this.f10867j = jSONObject.optString("xf");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            a(new c2().a(jSONArray.getJSONObject(i2)));
        }
        return this;
    }

    public synchronized String a() {
        if (!TextUtils.isEmpty(this.f10868k)) {
            return this.f10868k;
        } else if (TextUtils.isEmpty(this.f10864g)) {
            return "hardcode_isp";
        } else {
            this.f10868k = z.a(new String[]{this.f10864g, this.f10862e, this.f10863f, this.f10866i, this.f10865h}, LoginConstants.UNDER_LINE);
            return this.f10868k;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized ArrayList<String> m5934a() {
        return a(false);
    }

    public ArrayList<String> a(String str) {
        if (!TextUtils.isEmpty(str)) {
            URL url = new URL(str);
            if (TextUtils.equals(url.getHost(), this.f10861d)) {
                ArrayList<String> arrayList = new ArrayList<>();
                Iterator<String> it = a(true).iterator();
                while (it.hasNext()) {
                    v1 a2 = v1.a(it.next(), url.getPort());
                    arrayList.add(new URL(url.getProtocol(), a2.m5956a(), a2.a(), url.getFile()).toString());
                }
                return arrayList;
            }
            throw new IllegalArgumentException("the url is not supported by the fallback");
        }
        throw new IllegalArgumentException("the url is empty.");
    }

    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        String substring;
        c2[] c2VarArr = new c2[this.f10860c.size()];
        this.f10860c.toArray(c2VarArr);
        Arrays.sort(c2VarArr);
        arrayList = new ArrayList<>();
        for (c2 c2Var : c2VarArr) {
            if (z) {
                substring = c2Var.f10113b;
            } else {
                int indexOf = c2Var.f10113b.indexOf(":");
                substring = indexOf != -1 ? c2Var.f10113b.substring(0, indexOf) : c2Var.f10113b;
            }
            arrayList.add(substring);
        }
        return arrayList;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized JSONObject m5935a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("net", this.f10858a);
        jSONObject.put("ttl", this.n);
        jSONObject.put("pct", this.l);
        jSONObject.put("ts", this.f10859b);
        jSONObject.put("city", this.f10863f);
        jSONObject.put("prv", this.f10862e);
        jSONObject.put("cty", this.f10866i);
        jSONObject.put("isp", this.f10864g);
        jSONObject.put(LoginConstants.IP, this.f10865h);
        jSONObject.put("host", this.f10861d);
        jSONObject.put("xf", this.f10867j);
        JSONArray jSONArray = new JSONArray();
        Iterator<c2> it = this.f10860c.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public void a(double d2) {
        this.l = d2;
    }

    public void a(long j2) {
        if (j2 > 0) {
            this.n = j2;
            return;
        }
        throw new IllegalArgumentException("the duration is invalid " + j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(c2 c2Var) {
        c(c2Var.f10113b);
        this.f10860c.add(c2Var);
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m5936a(String str) {
        a(new c2(str));
    }

    public void a(String str, int i2, long j2, long j3, Exception exc) {
        a(str, new s1(i2, j2, j3, exc));
    }

    public void a(String str, long j2, long j3) {
        try {
            b(new URL(str).getHost(), j2, j3);
        } catch (MalformedURLException unused) {
        }
    }

    public void a(String str, long j2, long j3, Exception exc) {
        try {
            b(new URL(str).getHost(), j2, j3, exc);
        } catch (MalformedURLException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
        r1.a(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(java.lang.String r4, d.l.c.s1 r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.ArrayList<d.l.c.c2> r0 = r3.f10860c     // Catch: all -> 0x0020
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0020
        L_0x0007:
            boolean r1 = r0.hasNext()     // Catch: all -> 0x0020
            if (r1 == 0) goto L_0x001e
            java.lang.Object r1 = r0.next()     // Catch: all -> 0x0020
            d.l.c.c2 r1 = (d.l.c.c2) r1     // Catch: all -> 0x0020
            java.lang.String r2 = r1.f10113b     // Catch: all -> 0x0020
            boolean r2 = android.text.TextUtils.equals(r4, r2)     // Catch: all -> 0x0020
            if (r2 == 0) goto L_0x0007
            r1.a(r5)     // Catch: all -> 0x0020
        L_0x001e:
            monitor-exit(r3)
            return
        L_0x0020:
            r4 = move-exception
            monitor-exit(r3)
            goto L_0x0024
        L_0x0023:
            throw r4
        L_0x0024:
            goto L_0x0023
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.c.t1.a(java.lang.String, d.l.c.s1):void");
    }

    public synchronized void a(String[] strArr) {
        int i2;
        int size = this.f10860c.size() - 1;
        while (true) {
            i2 = 0;
            if (size < 0) {
                break;
            }
            int length = strArr.length;
            while (true) {
                if (i2 < length) {
                    if (TextUtils.equals(this.f10860c.get(size).f10113b, strArr[i2])) {
                        this.f10860c.remove(size);
                        break;
                    }
                    i2++;
                }
            }
            size--;
        }
        Iterator<c2> it = this.f10860c.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            c2 next = it.next();
            if (next.f10115d > i3) {
                i3 = next.f10115d;
            }
        }
        while (i2 < strArr.length) {
            a(new c2(strArr[i2], (strArr.length + i3) - i2));
            i2++;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5937a() {
        return TextUtils.equals(this.f10858a, x1.m5968a());
    }

    public boolean a(t1 t1Var) {
        return TextUtils.equals(this.f10858a, t1Var.f10858a);
    }

    public void b(String str) {
        this.m = str;
    }

    public void b(String str, long j2, long j3) {
        a(str, 0, j2, j3, null);
    }

    public void b(String str, long j2, long j3, Exception exc) {
        a(str, -1, j2, j3, exc);
    }

    public boolean b() {
        return System.currentTimeMillis() - this.f10859b < this.n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        long j2 = this.n;
        if (864000000 >= j2) {
            j2 = 864000000;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j3 = this.f10859b;
        return currentTimeMillis - j3 > j2 || (currentTimeMillis - j3 > this.n && this.f10858a.startsWith("WIFI-"));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10858a);
        sb.append("\n");
        sb.append(a());
        Iterator<c2> it = this.f10860c.iterator();
        while (it.hasNext()) {
            sb.append("\n");
            sb.append(it.next().toString());
        }
        sb.append("\n");
        return sb.toString();
    }
}
