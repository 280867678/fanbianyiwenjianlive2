package d.l.c;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Process;
import android.text.TextUtils;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.util.t;
import com.heytap.mcssdk.n.d;
import com.jg.bh.BH;
import com.stub.StubApp;
import d.l.a.a.a.c;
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

/* loaded from: classes.dex */
public class x1 {

    /* renamed from: j  reason: collision with root package name */
    protected static Context f10989j;

    /* renamed from: k  reason: collision with root package name */
    private static x1 f10990k;
    private static a l;
    private static String m;
    private static String n;

    /* renamed from: a  reason: collision with root package name */
    protected Map<String, u1> f10991a;

    /* renamed from: b  reason: collision with root package name */
    private w1 f10992b;

    /* renamed from: c  reason: collision with root package name */
    protected b f10993c;

    /* renamed from: d  reason: collision with root package name */
    private String f10994d;

    /* renamed from: e  reason: collision with root package name */
    private long f10995e;

    /* renamed from: f  reason: collision with root package name */
    private final long f10996f;

    /* renamed from: g  reason: collision with root package name */
    private long f10997g;

    /* renamed from: h  reason: collision with root package name */
    private String f10998h;

    /* renamed from: i  reason: collision with root package name */
    protected static Map<String, t1> f10988i = new HashMap();
    protected static boolean o = false;

    /* loaded from: classes.dex */
    public interface a {
        x1 a(Context context, w1 w1Var, b bVar, String str);
    }

    /* loaded from: classes.dex */
    public interface b {
        String a(String str);
    }

    protected x1(Context context, w1 w1Var, b bVar, String str) {
        this(context, w1Var, bVar, str, null, null);
    }

    protected x1(Context context, w1 w1Var, b bVar, String str, String str2, String str3) {
        this.f10991a = new HashMap();
        this.f10994d = "0";
        this.f10995e = 0L;
        this.f10996f = 15L;
        this.f10997g = 0L;
        this.f10998h = "isp_prov_city_country_ip";
        this.f10993c = bVar;
        this.f10992b = w1Var == null ? new y1(this) : w1Var;
        this.f10994d = str;
        m = str2 == null ? context.getPackageName() : str2;
        n = str3 == null ? f() : str3;
    }

    public static synchronized x1 a() {
        x1 x1Var;
        synchronized (x1.class) {
            if (f10990k != null) {
                x1Var = f10990k;
            } else {
                throw new IllegalStateException("the host manager is not initialized yet.");
            }
        }
        return x1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public static String m5968a() {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        Context context = f10989j;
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
            WifiManager wifiManager = (WifiManager) f10989j.getSystemService("wifi");
            if (!(wifiManager == null || wifiManager.getConnectionInfo() == null)) {
                return "WIFI-" + wifiManager.getConnectionInfo().getSSID();
            }
            return "unknown";
        }
        return activeNetworkInfo.getTypeName() + "-" + activeNetworkInfo.getSubtypeName();
    }

    static String a(String str) {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes("UTF-8");
            for (int i2 = 0; i2 < bytes.length; i2++) {
                byte b2 = bytes[i2];
                int i3 = b2 & 240;
                if (i3 != 240) {
                    bytes[i2] = (byte) (((b2 & 15) ^ ((byte) (((b2 >> 4) + length) & 15))) | i3);
                }
            }
            return new String(bytes);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    private ArrayList<t1> a(ArrayList<String> arrayList) {
        m5977d();
        synchronized (this.f10991a) {
            m5973a();
            for (String str : this.f10991a.keySet()) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        boolean isEmpty = f10988i.isEmpty();
        synchronized (f10988i) {
            for (Object obj : f10988i.values().toArray()) {
                t1 t1Var = (t1) obj;
                if (!t1Var.b()) {
                    f10988i.remove(t1Var.f10861d);
                    isEmpty = true;
                }
            }
        }
        if (!arrayList.contains(b())) {
            arrayList.add(b());
        }
        ArrayList<t1> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(null);
        }
        try {
            String str2 = t.d(f10989j) ? "wifi" : "wap";
            String a2 = a(arrayList, str2, this.f10994d, isEmpty);
            if (!TextUtils.isEmpty(a2)) {
                JSONObject jSONObject = new JSONObject(a2);
                c.b(a2);
                if ("OK".equalsIgnoreCase(jSONObject.getString("S"))) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("R");
                    String string = jSONObject2.getString("province");
                    String string2 = jSONObject2.getString("city");
                    String string3 = jSONObject2.getString("isp");
                    String string4 = jSONObject2.getString(LoginConstants.IP);
                    String string5 = jSONObject2.getString("country");
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(str2);
                    c.c("get bucket: ip = " + string4 + " net = " + string3 + " hosts = " + jSONObject3.toString());
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        String str3 = arrayList.get(i3);
                        JSONArray optJSONArray = jSONObject3.optJSONArray(str3);
                        if (optJSONArray == null) {
                            c.m5604a("no bucket found for " + str3);
                            jSONObject3 = jSONObject3;
                        } else {
                            t1 t1Var2 = new t1(str3);
                            for (int i4 = 0; i4 < optJSONArray.length(); i4++) {
                                String string6 = optJSONArray.getString(i4);
                                if (!TextUtils.isEmpty(string6)) {
                                    jSONObject3 = jSONObject3;
                                    t1Var2.a(new c2(string6, optJSONArray.length() - i4));
                                } else {
                                    jSONObject3 = jSONObject3;
                                }
                            }
                            jSONObject3 = jSONObject3;
                            arrayList2.set(i3, t1Var2);
                            t1Var2.f10866i = string5;
                            t1Var2.f10862e = string;
                            t1Var2.f10864g = string3;
                            t1Var2.f10865h = string4;
                            t1Var2.f10863f = string2;
                            if (jSONObject2.has("stat-percent")) {
                                t1Var2.a(jSONObject2.getDouble("stat-percent"));
                            }
                            if (jSONObject2.has("stat-domain")) {
                                t1Var2.b(jSONObject2.getString("stat-domain"));
                            }
                            if (jSONObject2.has("ttl")) {
                                t1Var2.a(jSONObject2.getInt("ttl") * 1000);
                            }
                            m5972a(t1Var2.a());
                        }
                    }
                    JSONObject optJSONObject = jSONObject2.optJSONObject("reserved");
                    if (optJSONObject != null) {
                        long j2 = t.T_MS_WEEK;
                        if (jSONObject2.has("reserved-ttl")) {
                            j2 = jSONObject2.getInt("reserved-ttl") * 1000;
                        }
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray(next);
                            if (optJSONArray2 == null) {
                                c.m5604a("no bucket found for " + next);
                            } else {
                                t1 t1Var3 = new t1(next);
                                t1Var3.a(j2);
                                for (int i5 = 0; i5 < optJSONArray2.length(); i5++) {
                                    String string7 = optJSONArray2.getString(i5);
                                    if (!TextUtils.isEmpty(string7)) {
                                        t1Var3.a(new c2(string7, optJSONArray2.length() - i5));
                                    }
                                }
                                synchronized (f10988i) {
                                    if (this.f10992b.a(next)) {
                                        f10988i.put(next, t1Var3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            c.m5604a("failed to get bucket " + e2.getMessage());
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            t1 t1Var4 = arrayList2.get(i6);
            if (t1Var4 != null) {
                a(arrayList.get(i6), t1Var4);
            }
        }
        m5976c();
        return arrayList2;
    }

    public static synchronized void a(Context context, w1 w1Var, b bVar, String str, String str2, String str3) {
        synchronized (x1.class) {
            f10989j = StubApp.getOrigApplicationContext(context.getApplicationContext());
            if (f10989j == null) {
                f10989j = context;
            }
            if (f10990k == null) {
                if (l == null) {
                    f10990k = new x1(context, w1Var, bVar, str, str2, str3);
                } else {
                    f10990k = l.a(context, w1Var, bVar, str);
                }
            }
        }
    }

    public static synchronized void a(a aVar) {
        synchronized (x1.class) {
            l = aVar;
            f10990k = null;
        }
    }

    public static void a(String str, String str2) {
        t1 t1Var = f10988i.get(str);
        synchronized (f10988i) {
            if (t1Var == null) {
                t1 t1Var2 = new t1(str);
                t1Var2.a(t.T_MS_WEEK);
                t1Var2.m5936a(str2);
                f10988i.put(str, t1Var2);
            } else {
                t1Var.m5936a(str2);
            }
        }
    }

    private String f() {
        try {
            PackageInfo packageInfo = f10989j.getPackageManager().getPackageInfo(f10989j.getPackageName(), 16384);
            return packageInfo != null ? packageInfo.versionName : "0";
        } catch (Exception unused) {
            return "0";
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public t1 m5969a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return a(new URL(str).getHost(), true);
        }
        throw new IllegalArgumentException("the url is empty");
    }

    public t1 a(String str, boolean z) {
        t1 d2;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        } else if (!this.f10992b.a(str)) {
            return null;
        } else {
            t1 c2 = c(str);
            return (c2 == null || !c2.b()) ? (!z || !t.b(f10989j) || (d2 = d(str)) == null) ? new z1(this, str, c2) : d2 : c2;
        }
    }

    protected String a(ArrayList<String> arrayList, String str, String str2, boolean z) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<s> arrayList3 = new ArrayList();
        arrayList3.add(new q(d.TYPE, str));
        if (str.equals("wap")) {
            arrayList3.add(new q("conpt", a(t.m5930a(f10989j))));
        }
        if (z) {
            arrayList3.add(new q("reserved", BH.BH_TAG));
        }
        arrayList3.add(new q("uuid", str2));
        arrayList3.add(new q("list", z.a(arrayList, ",")));
        arrayList3.add(new q("countrycode", com.xiaomi.push.service.a.a(f10989j).b()));
        t1 c2 = c(b());
        String format = String.format(Locale.US, "http://%1$s/gslb/?ver=4.0", b());
        if (c2 == null) {
            arrayList2.add(format);
            synchronized (f10988i) {
                t1 t1Var = f10988i.get("resolver.msg.xiaomi.net");
                if (t1Var != null) {
                    Iterator<String> it = t1Var.a(true).iterator();
                    while (it.hasNext()) {
                        arrayList2.add(String.format(Locale.US, "http://%1$s/gslb/?ver=4.0", it.next()));
                    }
                }
            }
        } else {
            arrayList2 = c2.a(format);
        }
        Iterator<String> it2 = arrayList2.iterator();
        IOException e2 = null;
        while (it2.hasNext()) {
            Uri.Builder buildUpon = Uri.parse(it2.next()).buildUpon();
            for (s sVar : arrayList3) {
                buildUpon.appendQueryParameter(sVar.a(), sVar.b());
            }
            try {
                return this.f10993c == null ? t.a(f10989j, new URL(buildUpon.toString())) : this.f10993c.a(buildUpon.toString());
            } catch (IOException e3) {
                e2 = e3;
            }
        }
        if (e2 == null) {
            return null;
        }
        c.m5604a("network exception: " + e2.getMessage());
        throw e2;
    }

    /* renamed from: a  reason: collision with other method in class */
    protected JSONObject m5970a() {
        JSONObject jSONObject;
        synchronized (this.f10991a) {
            jSONObject = new JSONObject();
            jSONObject.put("ver", 2);
            JSONArray jSONArray = new JSONArray();
            for (u1 u1Var : this.f10991a.values()) {
                jSONArray.put(u1Var.m5946a());
            }
            jSONObject.put("data", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (t1 t1Var : f10988i.values()) {
                jSONArray2.put(t1Var.m5935a());
            }
            jSONObject.put("reserved", jSONArray2);
        }
        return jSONObject;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5971a() {
        synchronized (this.f10991a) {
            this.f10991a.clear();
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5972a(String str) {
        this.f10998h = str;
    }

    public void a(String str, t1 t1Var) {
        if (TextUtils.isEmpty(str) || t1Var == null) {
            throw new IllegalArgumentException("the argument is invalid " + str + ", " + t1Var);
        } else if (this.f10992b.a(str)) {
            synchronized (this.f10991a) {
                m5973a();
                if (this.f10991a.containsKey(str)) {
                    this.f10991a.get(str).a(t1Var);
                } else {
                    u1 u1Var = new u1(str);
                    u1Var.a(t1Var);
                    this.f10991a.put(str, u1Var);
                }
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    protected boolean m5973a() {
        synchronized (this.f10991a) {
            if (o) {
                return true;
            }
            o = true;
            this.f10991a.clear();
            String d2 = d();
            if (TextUtils.isEmpty(d2)) {
                return false;
            }
            m5975b(d2);
            c.b("loading the new hosts succeed");
            return true;
        }
    }

    public t1 b(String str) {
        return a(str, true);
    }

    protected String b() {
        String a2 = com.xiaomi.push.service.a.a(f10989j).a();
        return (TextUtils.isEmpty(a2) || com.xiaomi.push.service.g1.a.China.name().equals(a2)) ? "resolver.msg.xiaomi.net" : "resolver.msg.global.xiaomi.net";
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m5974b() {
        ArrayList<String> arrayList;
        synchronized (this.f10991a) {
            m5973a();
            arrayList = new ArrayList<>(this.f10991a.keySet());
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                u1 u1Var = this.f10991a.get(arrayList.get(size));
                if (!(u1Var == null || u1Var.a() == null)) {
                    arrayList.remove(size);
                }
            }
        }
        ArrayList<t1> a2 = a(arrayList);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (a2.get(i2) != null) {
                a(arrayList.get(i2), a2.get(i2));
            }
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    protected void m5975b(String str) {
        synchronized (this.f10991a) {
            this.f10991a.clear();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("ver") == 2) {
                JSONArray optJSONArray = jSONObject.optJSONArray("data");
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    u1 a2 = new u1().a(optJSONArray.getJSONObject(i2));
                    this.f10991a.put(a2.m5944a(), a2);
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("reserved");
                for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                    t1 a3 = new t1("").a(optJSONArray2.getJSONObject(i3));
                    f10988i.put(a3.f10861d, a3);
                }
            } else {
                throw new JSONException("Bad version");
            }
        }
    }

    protected t1 c(String str) {
        u1 u1Var;
        t1 a2;
        synchronized (this.f10991a) {
            m5973a();
            u1Var = this.f10991a.get(str);
        }
        if (u1Var == null || (a2 = u1Var.a()) == null) {
            return null;
        }
        return a2;
    }

    public String c() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f10991a) {
            for (Map.Entry<String, u1> entry : this.f10991a.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":\n");
                sb.append(entry.getValue().toString());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    /* renamed from: c  reason: collision with other method in class */
    public void m5976c() {
        synchronized (this.f10991a) {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(f10989j.openFileOutput(e(), 0)));
                String jSONObject = m5970a().toString();
                if (!TextUtils.isEmpty(jSONObject)) {
                    bufferedWriter.write(jSONObject);
                }
                bufferedWriter.close();
            } catch (Exception e2) {
                c.m5604a("persist bucket failure: " + e2.getMessage());
            }
        }
    }

    protected t1 d(String str) {
        if (System.currentTimeMillis() - this.f10997g <= this.f10995e * 60 * 1000) {
            return null;
        }
        this.f10997g = System.currentTimeMillis();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        t1 t1Var = a(arrayList).get(0);
        if (t1Var != null) {
            this.f10995e = 0L;
            return t1Var;
        }
        long j2 = this.f10995e;
        if (j2 >= 15) {
            return null;
        }
        this.f10995e = j2 + 1;
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.Closeable, java.lang.String] */
    protected String d() {
        Throwable th;
        File file;
        BufferedReader bufferedReader = 0;
        try {
            file = new File(f10989j.getFilesDir(), e());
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
                c.m5604a("load host exception " + th.getMessage());
                return bufferedReader;
            } finally {
                m9.a(bufferedReader);
            }
        }
    }

    /* renamed from: d  reason: collision with other method in class */
    public void m5977d() {
        String next;
        synchronized (this.f10991a) {
            for (u1 u1Var : this.f10991a.values()) {
                u1Var.a(true);
            }
            while (true) {
                for (boolean z = false; !z; z = true) {
                    Iterator<String> it = this.f10991a.keySet().iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (this.f10991a.get(next).m5945a().isEmpty()) {
                            break;
                        }
                    }
                }
                this.f10991a.remove(next);
            }
        }
    }

    protected String e() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) f10989j.getSystemService("activity")).getRunningAppProcesses();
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
