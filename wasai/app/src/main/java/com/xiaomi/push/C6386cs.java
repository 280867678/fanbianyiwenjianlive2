package com.xiaomi.push;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.C6641a;
import com.xiaomi.push.service.module.PushChannelRegion;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.xiaomi.push.cs */
/* loaded from: classes2.dex */
public class C6386cs {

    /* renamed from: a */
    protected static Context f24195a;

    /* renamed from: a */
    private static AbstractC6387a f24196a;

    /* renamed from: a */
    private static C6386cs f24197a;

    /* renamed from: c */
    private static String f24200c;

    /* renamed from: d */
    private static String f24201d;

    /* renamed from: a */
    private long f24202a;

    /* renamed from: a */
    private AbstractC6385cr f24203a;

    /* renamed from: a */
    protected AbstractC6388b f24204a;

    /* renamed from: a */
    private String f24205a;

    /* renamed from: a */
    protected Map<String, C6383cp> f24206a;

    /* renamed from: b */
    private final long f24207b;

    /* renamed from: b */
    private String f24208b;

    /* renamed from: c */
    private long f24209c;

    /* renamed from: b */
    protected static Map<String, C6382co> f24199b = new HashMap();

    /* renamed from: a */
    protected static boolean f24198a = false;

    /* renamed from: com.xiaomi.push.cs$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6387a {
        /* renamed from: a */
        C6386cs mo622a(Context context, AbstractC6385cr crVar, AbstractC6388b bVar, String str);
    }

    /* renamed from: com.xiaomi.push.cs$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6388b {
        /* renamed from: a */
        String mo620a(String str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C6386cs(Context context, AbstractC6385cr crVar, AbstractC6388b bVar, String str) {
        this(context, crVar, bVar, str, null, null);
    }

    protected C6386cs(Context context, AbstractC6385cr crVar, AbstractC6388b bVar, String str, String str2, String str3) {
        this.f24206a = new HashMap();
        this.f24205a = "0";
        this.f24202a = 0L;
        this.f24207b = 15L;
        this.f24209c = 0L;
        this.f24208b = "isp_prov_city_country_ip";
        this.f24204a = bVar;
        this.f24203a = crVar == null ? new C6389ct(this) : crVar;
        this.f24205a = str;
        f24200c = str2 == null ? context.getPackageName() : str2;
        f24201d = str3 == null ? m2335f() : str3;
    }

    /* renamed from: a */
    public static synchronized C6386cs m2360a() {
        C6386cs csVar;
        synchronized (C6386cs.class) {
            if (f24197a != null) {
                csVar = f24197a;
            } else {
                throw new IllegalStateException("the host manager is not initialized yet.");
            }
        }
        return csVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m2359a() {
        NetworkInfo activeNetworkInfo;
        Context context = f24195a;
        if (context == null) {
            return "unknown";
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return "unknown";
            }
            if (activeNetworkInfo.getType() == 1) {
                WifiManager wifiManager = (WifiManager) f24195a.getSystemService("wifi");
                if (wifiManager == null || wifiManager.getConnectionInfo() == null) {
                    return "unknown";
                }
                return "WIFI-" + wifiManager.getConnectionInfo().getSSID();
            }
            return activeNetworkInfo.getTypeName() + "-" + activeNetworkInfo.getSubtypeName();
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: a */
    static String m2352a(String str) {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                byte b = bytes[i];
                int i2 = b & 240;
                if (i2 != 240) {
                    bytes[i] = (byte) (((b & 15) ^ ((byte) (((b >> 4) + length) & 15))) | i2);
                }
            }
            return new String(bytes);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* renamed from: a */
    private ArrayList<C6382co> m2347a(ArrayList<String> arrayList) {
        m2338d();
        synchronized (this.f24206a) {
            m2356a();
            for (String str : this.f24206a.keySet()) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        boolean isEmpty = f24199b.isEmpty();
        synchronized (f24199b) {
            for (Object obj : f24199b.values().toArray()) {
                C6382co coVar = (C6382co) obj;
                if (!coVar.mo2331b()) {
                    f24199b.remove(coVar.f24182b);
                    isEmpty = true;
                }
            }
        }
        if (!arrayList.contains(m2346b())) {
            arrayList.add(m2346b());
        }
        ArrayList<C6382co> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(null);
        }
        try {
            String str2 = C6337bg.m2560e(f24195a) ? "wifi" : "wap";
            String a = mo619a(arrayList, str2, this.f24205a, isEmpty);
            if (!TextUtils.isEmpty(a)) {
                JSONObject jSONObject = new JSONObject(a);
                AbstractC6188c.m3168b(a);
                if ("OK".equalsIgnoreCase(jSONObject.getString("S"))) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("R");
                    String string = jSONObject2.getString("province");
                    String string2 = jSONObject2.getString("city");
                    String string3 = jSONObject2.getString("isp");
                    String string4 = jSONObject2.getString("ip");
                    String string5 = jSONObject2.getString("country");
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(str2);
                    AbstractC6188c.m3165c("get bucket: net=" + string3 + ", hosts=" + jSONObject3.toString());
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        String str3 = arrayList.get(i2);
                        JSONArray optJSONArray = jSONObject3.optJSONArray(str3);
                        if (optJSONArray == null) {
                            AbstractC6188c.m3173a("no bucket found for " + str3);
                            jSONObject3 = jSONObject3;
                        } else {
                            C6382co coVar2 = new C6382co(str3);
                            for (int i3 = 0; i3 < optJSONArray.length(); i3++) {
                                String string6 = optJSONArray.getString(i3);
                                if (!TextUtils.isEmpty(string6)) {
                                    jSONObject3 = jSONObject3;
                                    coVar2.m2384a(new C6394cx(string6, optJSONArray.length() - i3));
                                } else {
                                    jSONObject3 = jSONObject3;
                                }
                            }
                            jSONObject3 = jSONObject3;
                            arrayList2.set(i2, coVar2);
                            coVar2.f24187g = string5;
                            coVar2.f24183c = string;
                            coVar2.f24185e = string3;
                            coVar2.f24186f = string4;
                            coVar2.f24184d = string2;
                            if (jSONObject2.has("stat-percent")) {
                                coVar2.m2387a(jSONObject2.getDouble("stat-percent"));
                            }
                            if (jSONObject2.has("stat-domain")) {
                                coVar2.m2376b(jSONObject2.getString("stat-domain"));
                            }
                            if (jSONObject2.has("ttl")) {
                                coVar2.m2386a(jSONObject2.getInt("ttl") * 1000);
                            }
                            m2351a(coVar2.m2391a());
                        }
                    }
                    JSONObject optJSONObject = jSONObject2.optJSONObject("reserved");
                    if (optJSONObject != null) {
                        long j = 604800000;
                        if (jSONObject2.has("reserved-ttl")) {
                            j = jSONObject2.getInt("reserved-ttl") * 1000;
                        }
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray(next);
                            if (optJSONArray2 == null) {
                                AbstractC6188c.m3173a("no bucket found for " + next);
                            } else {
                                C6382co coVar3 = new C6382co(next);
                                coVar3.m2386a(j);
                                for (int i4 = 0; i4 < optJSONArray2.length(); i4++) {
                                    String string7 = optJSONArray2.getString(i4);
                                    if (!TextUtils.isEmpty(string7)) {
                                        coVar3.m2384a(new C6394cx(string7, optJSONArray2.length() - i4));
                                    }
                                }
                                synchronized (f24199b) {
                                    if (this.f24203a.mo2334a(next)) {
                                        f24199b.put(next, coVar3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            AbstractC6188c.m3173a("failed to get bucket " + e.getMessage());
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            C6382co coVar4 = arrayList2.get(i5);
            if (coVar4 != null) {
                m2350a(arrayList.get(i5), coVar4);
            }
        }
        m2341c();
        return arrayList2;
    }

    /* renamed from: a */
    public static synchronized void m2355a(Context context, AbstractC6385cr crVar, AbstractC6388b bVar, String str, String str2, String str3) {
        synchronized (C6386cs.class) {
            f24195a = context.getApplicationContext();
            if (f24195a == null) {
                f24195a = context;
            }
            if (f24197a == null) {
                if (f24196a == null) {
                    f24197a = new C6386cs(context, crVar, bVar, str, str2, str3);
                } else {
                    f24197a = f24196a.mo622a(context, crVar, bVar, str);
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m2354a(AbstractC6387a aVar) {
        synchronized (C6386cs.class) {
            f24196a = aVar;
            f24197a = null;
        }
    }

    /* renamed from: a */
    public static void m2349a(String str, String str2) {
        C6382co coVar = f24199b.get(str);
        synchronized (f24199b) {
            if (coVar == null) {
                C6382co coVar2 = new C6382co(str);
                coVar2.m2386a(604800000L);
                coVar2.m2382a(str2);
                f24199b.put(str, coVar2);
            } else {
                coVar.m2382a(str2);
            }
        }
    }

    /* renamed from: f */
    private String m2335f() {
        try {
            PackageInfo packageInfo = f24195a.getPackageManager().getPackageInfo(f24195a.getPackageName(), 16384);
            return packageInfo != null ? packageInfo.versionName : "0";
        } catch (Exception unused) {
            return "0";
        }
    }

    /* renamed from: a */
    public C6382co m2353a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return m2348a(new URL(str).getHost(), true);
        }
        throw new IllegalArgumentException("the url is empty");
    }

    /* renamed from: a */
    public C6382co m2348a(String str, boolean z) {
        C6382co d;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        } else if (!this.f24203a.mo2334a(str)) {
            return null;
        } else {
            C6382co c = m2340c(str);
            return (c == null || !c.mo2331b()) ? (!z || !C6337bg.m2563b(f24195a) || (d = m2337d(str)) == null) ? new C6390cu(this, str, c) : d : c;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String mo619a(ArrayList<String> arrayList, String str, String str2, boolean z) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<AbstractC6336bf> arrayList3 = new ArrayList();
        arrayList3.add(new C6334bd("type", str));
        if (str.equals("wap")) {
            arrayList3.add(new C6334bd("conpt", m2352a(C6337bg.m2576a(f24195a))));
        }
        if (z) {
            arrayList3.add(new C6334bd("reserved", "1"));
        }
        arrayList3.add(new C6334bd("uuid", str2));
        arrayList3.add(new C6334bd(TUIKitConstants.Selection.LIST, C6347bm.m2517a(arrayList, ",")));
        arrayList3.add(new C6334bd("countrycode", C6641a.m823a(f24195a).m819b()));
        C6382co c = m2340c(m2346b());
        String format = String.format(Locale.US, "https://%1$s/gslb/?ver=4.0", m2346b());
        if (c == null) {
            arrayList2.add(format);
            synchronized (f24199b) {
                C6382co coVar = f24199b.get("resolver.msg.xiaomi.net");
                if (coVar != null) {
                    Iterator<String> it2 = coVar.mo2332a(true).iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(String.format(Locale.US, "https://%1$s/gslb/?ver=4.0", it2.next()));
                    }
                }
            }
        } else {
            arrayList2 = c.m2383a(format);
        }
        Iterator<String> it3 = arrayList2.iterator();
        IOException e = null;
        while (it3.hasNext()) {
            Uri.Builder buildUpon = Uri.parse(it3.next()).buildUpon();
            for (AbstractC6336bf bfVar : arrayList3) {
                buildUpon.appendQueryParameter(bfVar.mo2580a(), bfVar.mo2579b());
            }
            try {
                return this.f24204a == null ? C6337bg.m2572a(f24195a, new URL(buildUpon.toString())) : this.f24204a.mo620a(buildUpon.toString());
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (e == null) {
            return null;
        }
        AbstractC6188c.m3173a("network exception: " + e.getMessage());
        throw e;
    }

    /* renamed from: a */
    protected JSONObject m2358a() {
        JSONObject jSONObject;
        synchronized (this.f24206a) {
            jSONObject = new JSONObject();
            jSONObject.put("ver", 2);
            JSONArray jSONArray = new JSONArray();
            for (C6383cp cpVar : this.f24206a.values()) {
                jSONArray.put(cpVar.m2368a());
            }
            jSONObject.put("data", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (C6382co coVar : f24199b.values()) {
                jSONArray2.put(coVar.m2389a());
            }
            jSONObject.put("reserved", jSONArray2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public void m2357a() {
        synchronized (this.f24206a) {
            this.f24206a.clear();
        }
    }

    /* renamed from: a */
    public void m2351a(String str) {
        this.f24208b = str;
    }

    /* renamed from: a */
    public void m2350a(String str, C6382co coVar) {
        if (TextUtils.isEmpty(str) || coVar == null) {
            throw new IllegalArgumentException("the argument is invalid " + str + ", " + coVar);
        } else if (this.f24203a.mo2334a(str)) {
            synchronized (this.f24206a) {
                m2356a();
                if (this.f24206a.containsKey(str)) {
                    this.f24206a.get(str).m2367a(coVar);
                } else {
                    C6383cp cpVar = new C6383cp(str);
                    cpVar.m2367a(coVar);
                    this.f24206a.put(str, cpVar);
                }
            }
        }
    }

    /* renamed from: a */
    protected boolean m2356a() {
        synchronized (this.f24206a) {
            if (f24198a) {
                return true;
            }
            f24198a = true;
            this.f24206a.clear();
            String d = m2339d();
            if (TextUtils.isEmpty(d)) {
                return false;
            }
            m2343b(d);
            AbstractC6188c.m3168b("loading the new hosts succeed");
            return true;
        }
    }

    /* renamed from: b */
    public C6382co m2344b(String str) {
        return m2348a(str, true);
    }

    /* renamed from: b */
    protected String m2346b() {
        String a = C6641a.m823a(f24195a).m824a();
        return (TextUtils.isEmpty(a) || PushChannelRegion.China.name().equals(a)) ? "resolver.msg.xiaomi.net" : "resolver.msg.global.xiaomi.net";
    }

    /* renamed from: b */
    public void m2345b() {
        ArrayList<String> arrayList;
        synchronized (this.f24206a) {
            m2356a();
            arrayList = new ArrayList<>(this.f24206a.keySet());
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C6383cp cpVar = this.f24206a.get(arrayList.get(size));
                if (!(cpVar == null || cpVar.m2371a() == null)) {
                    arrayList.remove(size);
                }
            }
        }
        ArrayList<C6382co> a = m2347a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            if (a.get(i) != null) {
                m2350a(arrayList.get(i), a.get(i));
            }
        }
    }

    /* renamed from: b */
    protected void m2343b(String str) {
        synchronized (this.f24206a) {
            this.f24206a.clear();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("ver") == 2) {
                JSONArray optJSONArray = jSONObject.optJSONArray("data");
                for (int i = 0; i < optJSONArray.length(); i++) {
                    C6383cp a = new C6383cp().m2366a(optJSONArray.getJSONObject(i));
                    this.f24206a.put(a.m2370a(), a);
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("reserved");
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    C6382co a2 = new C6382co("").m2378a(optJSONArray2.getJSONObject(i2));
                    f24199b.put(a2.f24182b, a2);
                }
            } else {
                throw new JSONException("Bad version");
            }
        }
    }

    /* renamed from: c */
    protected C6382co m2340c(String str) {
        C6383cp cpVar;
        C6382co a;
        synchronized (this.f24206a) {
            m2356a();
            cpVar = this.f24206a.get(str);
        }
        if (cpVar == null || (a = cpVar.m2371a()) == null) {
            return null;
        }
        return a;
    }

    /* renamed from: c */
    public String m2342c() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f24206a) {
            for (Map.Entry<String, C6383cp> entry : this.f24206a.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":\n");
                sb.append(entry.getValue().toString());
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    public void m2341c() {
        synchronized (this.f24206a) {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(f24195a.openFileOutput(m2336e(), 0)));
                String jSONObject = m2358a().toString();
                if (!TextUtils.isEmpty(jSONObject)) {
                    bufferedWriter.write(jSONObject);
                }
                bufferedWriter.close();
            } catch (Exception e) {
                AbstractC6188c.m3173a("persist bucket failure: " + e.getMessage());
            }
        }
    }

    /* renamed from: d */
    protected C6382co m2337d(String str) {
        if (System.currentTimeMillis() - this.f24209c <= this.f24202a * 60 * 1000) {
            return null;
        }
        this.f24209c = System.currentTimeMillis();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        C6382co coVar = m2347a(arrayList).get(0);
        if (coVar != null) {
            this.f24202a = 0L;
            return coVar;
        }
        long j = this.f24202a;
        if (j >= 15) {
            return null;
        }
        this.f24202a = j + 1;
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.Closeable, java.lang.String] */
    /* renamed from: d */
    protected String m2339d() {
        Throwable th;
        File file;
        BufferedReader bufferedReader = 0;
        try {
            file = new File(f24195a.getFilesDir(), m2336e());
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = bufferedReader;
        }
        if (!file.isFile()) {
            return bufferedReader;
        }
        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return sb.toString();
                }
                sb.append(readLine);
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                AbstractC6188c.m3173a("load host exception " + th.getMessage());
                return bufferedReader;
            } finally {
                C6754y.m407a(bufferedReader);
            }
        }
    }

    /* renamed from: d */
    public void m2338d() {
        String next;
        synchronized (this.f24206a) {
            for (C6383cp cpVar : this.f24206a.values()) {
                cpVar.m2365a(true);
            }
            while (true) {
                for (boolean z = false; !z; z = true) {
                    Iterator<String> it2 = this.f24206a.keySet().iterator();
                    while (it2.hasNext()) {
                        next = it2.next();
                        if (this.f24206a.get(next).m2369a().isEmpty()) {
                            break;
                        }
                    }
                }
                this.f24206a.remove(next);
            }
        }
    }

    /* renamed from: e */
    protected String m2336e() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) f24195a.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return "com.xiaomi";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == Process.myPid()) {
                return runningAppProcessInfo.processName;
            }
        }
        return "com.xiaomi";
    }
}
