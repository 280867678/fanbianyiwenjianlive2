package com.xiaomi.push;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Process;
import android.support.p014f.C0460a;
import android.text.TextUtils;
import com.p117c.p118a.p119a.C3858bk;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.umeng.commonsdk.proguard.C16075n;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17156b;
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

/* renamed from: com.xiaomi.push.by */
/* loaded from: classes5.dex */
public class C16838by {

    /* renamed from: c */
    protected static Context f52853c;

    /* renamed from: l */
    private static C16838by f52855l;

    /* renamed from: m */
    private static AbstractC16839a f52856m;

    /* renamed from: n */
    private static String f52857n;

    /* renamed from: o */
    private static String f52858o;

    /* renamed from: a */
    protected Map<String, C16835bv> f52859a;

    /* renamed from: d */
    protected AbstractC16840b f52860d;

    /* renamed from: f */
    private AbstractC16837bx f52861f;

    /* renamed from: g */
    private String f52862g;

    /* renamed from: h */
    private long f52863h;

    /* renamed from: i */
    private final long f52864i;

    /* renamed from: j */
    private long f52865j;

    /* renamed from: k */
    private String f52866k;

    /* renamed from: b */
    protected static Map<String, C16834bu> f52852b = new HashMap();

    /* renamed from: e */
    protected static boolean f52854e = false;

    /* renamed from: com.xiaomi.push.by$a */
    /* loaded from: classes5.dex */
    public interface AbstractC16839a {
        /* renamed from: a */
        C16838by mo19476a(Context context, AbstractC16837bx bxVar, AbstractC16840b bVar, String str);
    }

    /* renamed from: com.xiaomi.push.by$b */
    /* loaded from: classes5.dex */
    public interface AbstractC16840b {
        /* renamed from: a */
        String mo19474a(String str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C16838by(Context context, AbstractC16837bx bxVar, AbstractC16840b bVar, String str) {
        this(context, bxVar, bVar, str, null, null);
    }

    protected C16838by(Context context, AbstractC16837bx bxVar, AbstractC16840b bVar, String str, String str2, String str3) {
        this.f52859a = new HashMap();
        this.f52862g = "0";
        this.f52863h = 0L;
        this.f52864i = 15L;
        this.f52865j = 0L;
        this.f52866k = "isp_prov_city_country_ip";
        this.f52860d = bVar;
        this.f52861f = bxVar == null ? new C16841bz(this) : bxVar;
        this.f52862g = str;
        f52857n = str2 == null ? context.getPackageName() : str2;
        f52858o = str3 == null ? m21211m() : str3;
    }

    /* renamed from: a */
    public static synchronized C16838by m21236a() {
        C16838by byVar;
        synchronized (C16838by.class) {
            if (f52855l != null) {
                byVar = f52855l;
            } else {
                throw new IllegalStateException("the host manager is not initialized yet.");
            }
        }
        return byVar;
    }

    /* renamed from: a */
    private ArrayList<C16834bu> m21229a(ArrayList<String> arrayList) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        m21213k();
        synchronized (this.f52859a) {
            m21216h();
            for (String str : this.f52859a.keySet()) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        boolean isEmpty = f52852b.isEmpty();
        synchronized (f52852b) {
            for (Object obj : f52852b.values().toArray()) {
                C16834bu buVar = (C16834bu) obj;
                if (!buVar.mo21158b()) {
                    f52852b.remove(buVar.f52835b);
                    isEmpty = true;
                }
            }
        }
        if (!arrayList.contains(m21226c())) {
            arrayList.add(m21226c());
        }
        ArrayList<C16834bu> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(null);
        }
        try {
            String str2 = C16790am.m21395f(f52853c) ? AopConstants.WIFI : "wap";
            String a = mo19473a(arrayList, str2, this.f52862g, isEmpty);
            if (!TextUtils.isEmpty(a)) {
                JSONObject jSONObject3 = new JSONObject(a);
                AbstractC16662c.m22018b(a);
                if ("OK".equalsIgnoreCase(jSONObject3.getString(C0460a.f1900ef))) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("R");
                    String string = jSONObject4.getString(AopConstants.PROVINCE);
                    String string2 = jSONObject4.getString(AopConstants.CITY);
                    String string3 = jSONObject4.getString("isp");
                    String string4 = jSONObject4.getString("ip");
                    String string5 = jSONObject4.getString("country");
                    JSONObject jSONObject5 = jSONObject4.getJSONObject(str2);
                    AbstractC16662c.m22015c("get bucket: net=" + string3 + ", hosts=" + jSONObject5.toString());
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        String str3 = arrayList.get(i2);
                        JSONArray optJSONArray = jSONObject5.optJSONArray(str3);
                        if (optJSONArray == null) {
                            AbstractC16662c.m22023a("no bucket found for " + str3);
                            jSONObject = jSONObject5;
                        } else {
                            C16834bu buVar2 = new C16834bu(str3);
                            int i3 = 0;
                            while (i3 < optJSONArray.length()) {
                                String string6 = optJSONArray.getString(i3);
                                if (!TextUtils.isEmpty(string6)) {
                                    jSONObject2 = jSONObject5;
                                    buVar2.m21263a(new C16848cd(string6, optJSONArray.length() - i3));
                                } else {
                                    jSONObject2 = jSONObject5;
                                }
                                i3++;
                                jSONObject5 = jSONObject2;
                            }
                            jSONObject = jSONObject5;
                            arrayList2.set(i2, buVar2);
                            buVar2.f52840g = string5;
                            buVar2.f52836c = string;
                            buVar2.f52838e = string3;
                            buVar2.f52839f = string4;
                            buVar2.f52837d = string2;
                            if (jSONObject4.has("stat-percent")) {
                                buVar2.m21266a(jSONObject4.getDouble("stat-percent"));
                            }
                            if (jSONObject4.has("stat-domain")) {
                                buVar2.m21252c(jSONObject4.getString("stat-domain"));
                            }
                            if (jSONObject4.has("ttl")) {
                                buVar2.m21265a(jSONObject4.getInt("ttl") * 1000);
                            }
                            m21219f(buVar2.m21249e());
                        }
                        i2++;
                        jSONObject5 = jSONObject;
                    }
                    JSONObject optJSONObject = jSONObject4.optJSONObject("reserved");
                    if (optJSONObject != null) {
                        long j = 604800000;
                        if (jSONObject4.has("reserved-ttl")) {
                            j = jSONObject4.getInt("reserved-ttl") * 1000;
                        }
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray(next);
                            if (optJSONArray2 == null) {
                                AbstractC16662c.m22023a("no bucket found for " + next);
                            } else {
                                C16834bu buVar3 = new C16834bu(next);
                                buVar3.m21265a(j);
                                for (int i4 = 0; i4 < optJSONArray2.length(); i4++) {
                                    String string7 = optJSONArray2.getString(i4);
                                    if (!TextUtils.isEmpty(string7)) {
                                        buVar3.m21263a(new C16848cd(string7, optJSONArray2.length() - i4));
                                    }
                                }
                                synchronized (f52852b) {
                                    if (this.f52861f.mo21210a(next)) {
                                        f52852b.put(next, buVar3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            AbstractC16662c.m22023a("failed to get bucket " + e.getMessage());
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            C16834bu buVar4 = arrayList2.get(i5);
            if (buVar4 != null) {
                m21232a(arrayList.get(i5), buVar4);
            }
        }
        m21215i();
        return arrayList2;
    }

    /* renamed from: a */
    public static synchronized void m21235a(Context context, AbstractC16837bx bxVar, AbstractC16840b bVar, String str, String str2, String str3) {
        synchronized (C16838by.class) {
            f52853c = context.getApplicationContext();
            if (f52853c == null) {
                f52853c = context;
            }
            if (f52855l == null) {
                if (f52856m == null) {
                    f52855l = new C16838by(context, bxVar, bVar, str, str2, str3);
                } else {
                    f52855l = f52856m.mo19476a(context, bxVar, bVar, str);
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m21234a(AbstractC16839a aVar) {
        synchronized (C16838by.class) {
            f52856m = aVar;
            f52855l = null;
        }
    }

    /* renamed from: a */
    public static void m21231a(String str, String str2) {
        C16834bu buVar = f52852b.get(str);
        synchronized (f52852b) {
            if (buVar == null) {
                C16834bu buVar2 = new C16834bu(str);
                buVar2.m21265a(604800000L);
                buVar2.m21256b(str2);
                f52852b.put(str, buVar2);
            } else {
                buVar.m21256b(str2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static String m21228b() {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        Context context = f52853c;
        if (context == null) {
            return "unknown";
        }
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Throwable unused) {
        }
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return "unknown";
        }
        if (activeNetworkInfo.getType() == 1) {
            WifiManager wifiManager = (WifiManager) f52853c.getSystemService(AopConstants.WIFI);
            if (!(wifiManager == null || wifiManager.getConnectionInfo() == null)) {
                return "WIFI-" + wifiManager.getConnectionInfo().getSSID();
            }
            return "unknown";
        }
        return activeNetworkInfo.getTypeName() + C16737c.f52603s + activeNetworkInfo.getSubtypeName();
    }

    /* renamed from: e */
    static String m21221e(String str) {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                byte b = bytes[i];
                int i2 = b & 240;
                if (i2 != 240) {
                    bytes[i] = (byte) (((b & C16075n.f50006m) ^ ((byte) (((b >> 4) + length) & 15))) | i2);
                }
            }
            return new String(bytes);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* renamed from: m */
    private String m21211m() {
        try {
            PackageInfo packageInfo = f52853c.getPackageManager().getPackageInfo(f52853c.getPackageName(), 16384);
            return packageInfo != null ? packageInfo.versionName : "0";
        } catch (Exception unused) {
            return "0";
        }
    }

    /* renamed from: a */
    public C16834bu m21233a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return m21230a(new URL(str).getHost(), true);
        }
        throw new IllegalArgumentException("the url is empty");
    }

    /* renamed from: a */
    public C16834bu m21230a(String str, boolean z) {
        C16834bu d;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        } else if (!this.f52861f.mo21210a(str)) {
            return null;
        } else {
            C16834bu c = m21225c(str);
            return (c == null || !c.mo21158b()) ? (!z || !C16790am.m21398c(f52853c) || (d = m21223d(str)) == null) ? new C16844ca(this, str, c) : d : c;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String mo19473a(ArrayList<String> arrayList, String str, String str2, boolean z) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<AbstractC16789al> arrayList3 = new ArrayList();
        arrayList3.add(new C16787aj("type", str));
        if (str.equals("wap")) {
            arrayList3.add(new C16787aj("conpt", m21221e(C16790am.m21389l(f52853c))));
        }
        if (z) {
            arrayList3.add(new C16787aj("reserved", "1"));
        }
        arrayList3.add(new C16787aj(C3858bk.f11338b, str2));
        arrayList3.add(new C16787aj("list", C16800as.m21352a(arrayList, C16737c.f52602r)));
        arrayList3.add(new C16787aj("countrycode", C17156b.m19375a(f52853c).m19371b()));
        C16834bu c = m21225c(m21226c());
        String format = String.format(Locale.US, "https://%1$s/gslb/?ver=4.0", m21226c());
        if (c == null) {
            arrayList2.add(format);
            synchronized (f52852b) {
                C16834bu buVar = f52852b.get("resolver.msg.xiaomi.net");
                if (buVar != null) {
                    Iterator<String> it2 = buVar.mo21159a(true).iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(String.format(Locale.US, "https://%1$s/gslb/?ver=4.0", it2.next()));
                    }
                }
            }
        } else {
            arrayList2 = c.m21262a(format);
        }
        Iterator<String> it3 = arrayList2.iterator();
        IOException e = null;
        while (it3.hasNext()) {
            Uri.Builder buildUpon = Uri.parse(it3.next()).buildUpon();
            for (AbstractC16789al alVar : arrayList3) {
                buildUpon.appendQueryParameter(alVar.mo21413a(), alVar.mo21412b());
            }
            try {
                return this.f52860d == null ? C16790am.m21408a(f52853c, new URL(buildUpon.toString())) : this.f52860d.mo19474a(buildUpon.toString());
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (e == null) {
            return null;
        }
        AbstractC16662c.m22023a("network exception: " + e.getMessage());
        throw e;
    }

    /* renamed from: a */
    public void m21232a(String str, C16834bu buVar) {
        if (TextUtils.isEmpty(str) || buVar == null) {
            throw new IllegalArgumentException("the argument is invalid " + str + ", " + buVar);
        } else if (this.f52861f.mo21210a(str)) {
            synchronized (this.f52859a) {
                m21216h();
                if (this.f52859a.containsKey(str)) {
                    this.f52859a.get(str).m21246a(buVar);
                } else {
                    C16835bv bvVar = new C16835bv(str);
                    bvVar.m21246a(buVar);
                    this.f52859a.put(str, bvVar);
                }
            }
        }
    }

    /* renamed from: b */
    public C16834bu m21227b(String str) {
        return m21230a(str, true);
    }

    /* renamed from: c */
    protected C16834bu m21225c(String str) {
        C16835bv bvVar;
        C16834bu a;
        synchronized (this.f52859a) {
            m21216h();
            bvVar = this.f52859a.get(str);
        }
        if (bvVar == null || (a = bvVar.m21247a()) == null) {
            return null;
        }
        return a;
    }

    /* renamed from: c */
    protected String m21226c() {
        String a = C17156b.m19375a(f52853c).m19376a();
        return (TextUtils.isEmpty(a) || PushChannelRegion.China.name().equals(a)) ? "resolver.msg.xiaomi.net" : "resolver.msg.global.xiaomi.net";
    }

    /* renamed from: d */
    protected C16834bu m21223d(String str) {
        if (System.currentTimeMillis() - this.f52865j <= this.f52863h * 60 * 1000) {
            return null;
        }
        this.f52865j = System.currentTimeMillis();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        C16834bu buVar = m21229a(arrayList).get(0);
        if (buVar != null) {
            this.f52863h = 0L;
            return buVar;
        }
        long j = this.f52863h;
        if (j >= 15) {
            return null;
        }
        this.f52863h = j + 1;
        return null;
    }

    /* renamed from: d */
    public void m21224d() {
        synchronized (this.f52859a) {
            this.f52859a.clear();
        }
    }

    /* renamed from: e */
    public String m21222e() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f52859a) {
            for (Map.Entry<String, C16835bv> entry : this.f52859a.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":\n");
                sb.append(entry.getValue().toString());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    /* renamed from: f */
    public void m21220f() {
        ArrayList<String> arrayList;
        synchronized (this.f52859a) {
            m21216h();
            arrayList = new ArrayList<>(this.f52859a.keySet());
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C16835bv bvVar = this.f52859a.get(arrayList.get(size));
                if (!(bvVar == null || bvVar.m21247a() == null)) {
                    arrayList.remove(size);
                }
            }
        }
        ArrayList<C16834bu> a = m21229a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            if (a.get(i) != null) {
                m21232a(arrayList.get(i), a.get(i));
            }
        }
    }

    /* renamed from: f */
    public void m21219f(String str) {
        this.f52866k = str;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.Closeable, java.lang.String] */
    /* renamed from: g */
    protected String m21218g() {
        Throwable th;
        File file;
        BufferedReader bufferedReader = 0;
        try {
            file = new File(f52853c.getFilesDir(), m21214j());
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
                AbstractC16662c.m22023a("load host exception " + th.getMessage());
                return bufferedReader;
            } finally {
                C17083jk.m19626a(bufferedReader);
            }
        }
    }

    /* renamed from: g */
    protected void m21217g(String str) {
        synchronized (this.f52859a) {
            this.f52859a.clear();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("ver") == 2) {
                JSONArray optJSONArray = jSONObject.optJSONArray("data");
                for (int i = 0; i < optJSONArray.length(); i++) {
                    C16835bv a = new C16835bv().m21245a(optJSONArray.getJSONObject(i));
                    this.f52859a.put(a.m21242c(), a);
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("reserved");
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    C16834bu a2 = new C16834bu("").m21258a(optJSONArray2.getJSONObject(i2));
                    f52852b.put(a2.f52835b, a2);
                }
            } else {
                throw new JSONException("Bad version");
            }
        }
    }

    /* renamed from: h */
    protected boolean m21216h() {
        synchronized (this.f52859a) {
            if (f52854e) {
                return true;
            }
            f52854e = true;
            this.f52859a.clear();
            String g = m21218g();
            if (TextUtils.isEmpty(g)) {
                return false;
            }
            m21217g(g);
            AbstractC16662c.m22018b("loading the new hosts succeed");
            return true;
        }
    }

    /* renamed from: i */
    public void m21215i() {
        synchronized (this.f52859a) {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(f52853c.openFileOutput(m21214j(), 0)));
                String jSONObject = m21212l().toString();
                if (!TextUtils.isEmpty(jSONObject)) {
                    bufferedWriter.write(jSONObject);
                }
                bufferedWriter.close();
            } catch (Exception e) {
                AbstractC16662c.m22023a("persist bucket failure: " + e.getMessage());
            }
        }
    }

    /* renamed from: j */
    protected String m21214j() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) f52853c.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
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

    /* renamed from: k */
    public void m21213k() {
        String next;
        synchronized (this.f52859a) {
            for (C16835bv bvVar : this.f52859a.values()) {
                bvVar.m21244a(true);
            }
            while (true) {
                for (boolean z = false; !z; z = true) {
                    Iterator<String> it2 = this.f52859a.keySet().iterator();
                    while (it2.hasNext()) {
                        next = it2.next();
                        if (this.f52859a.get(next).m21243b().isEmpty()) {
                            break;
                        }
                    }
                }
                this.f52859a.remove(next);
            }
        }
    }

    /* renamed from: l */
    protected JSONObject m21212l() {
        JSONObject jSONObject;
        synchronized (this.f52859a) {
            jSONObject = new JSONObject();
            jSONObject.put("ver", 2);
            JSONArray jSONArray = new JSONArray();
            for (C16835bv bvVar : this.f52859a.values()) {
                jSONArray.put(bvVar.m21241d());
            }
            jSONObject.put("data", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (C16834bu buVar : f52852b.values()) {
                jSONArray2.put(buVar.m21248f());
            }
            jSONObject.put("reserved", jSONArray2);
        }
        return jSONObject;
    }
}
