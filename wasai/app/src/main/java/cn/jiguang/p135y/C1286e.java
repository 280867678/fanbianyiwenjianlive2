package cn.jiguang.p135y;

import android.content.Context;
import android.text.TextUtils;
import android.util.Patterns;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p132v.C1270a;
import cn.jiguang.p134x.C1273b;
import cn.jiguang.p136z.C1290a;
import cn.jiguang.p136z.C1295c;
import cn.jiguang.p136z.C1298f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.imsdk.BaseConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.HttpCookie;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.y.e */
/* loaded from: classes.dex */
public class C1286e {

    /* renamed from: i */
    private static CookieManager f6433i;

    /* renamed from: c */
    private String f6434c;

    /* renamed from: d */
    private String f6435d;

    /* renamed from: e */
    private String f6436e;

    /* renamed from: f */
    private Context f6437f;

    /* renamed from: g */
    private int f6438g = 0;

    /* renamed from: h */
    private String f6439h;

    /* renamed from: b */
    private static final Object f6432b = new Object();

    /* renamed from: a */
    public static final String f6431a = C1290a.m18826b(new byte[]{96, 98, 101, 64, 26, 54, 39, 39, 41, 2, 14, 32, 58, 56, 35, 0, 14, 40, 48, 47, 43, 9, 16, 32, 49, 57});

    public C1286e(Context context) {
        m18868a(context, C1232d.m19097e(context, this.f6434c), C1285d.m18875c(context, this.f6435d), C1232d.m19101d(context, this.f6436e));
    }

    /* renamed from: a */
    public static int m18867a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (str.startsWith("46000") || str.startsWith("46002") || str.startsWith("46007") || str.startsWith("46008")) {
            return 0;
        }
        if (str.startsWith("46001") || str.startsWith("46006") || str.startsWith("46009")) {
            return 1;
        }
        return (str.startsWith("46003") || str.startsWith("46005") || str.startsWith("46011")) ? 2 : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x02ad, code lost:
        if (r11 != null) goto L_0x02af;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02af, code lost:
        r11.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02df, code lost:
        if (r11 != null) goto L_0x02af;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x030e, code lost:
        if (r11 != null) goto L_0x02af;
     */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0305 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x035d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private cn.jiguang.p134x.C1273b m18869a(android.content.Context r27, java.lang.String r28, int r29, long r30, boolean r32, java.io.File r33, java.lang.String r34) {
        /*
            Method dump skipped, instructions count: 876
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p135y.C1286e.m18869a(android.content.Context, java.lang.String, int, long, boolean, java.io.File, java.lang.String):cn.jiguang.x.b");
    }

    /* renamed from: a */
    private String m18872a(int i) {
        this.f6439h = C1270a.m18959a(this.f6437f, i);
        return this.f6439h;
    }

    /* renamed from: a */
    public static String m18871a(Context context) {
        if (context == null) {
            return "";
        }
        String e = C1232d.m19097e(context, "");
        String c = C1285d.m18875c(context, "");
        String d = C1232d.m19101d(context, "");
        return C1232d.m19104c(e + c + d);
    }

    /* renamed from: a */
    private String m18866a(String str, C1273b bVar) {
        if (m18870a(this.f6437f, bVar)) {
            return m18859d(str);
        }
        return null;
    }

    /* renamed from: a */
    private String m18863a(TreeMap<String, String> treeMap) {
        if (treeMap == null || treeMap.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : treeMap.entrySet()) {
            sb.append((Object) entry.getValue());
        }
        String c = C1270a.m18951c(this.f6437f);
        return C1232d.m19104c(sb.toString() + c).toUpperCase();
    }

    /* renamed from: a */
    private void m18868a(Context context, String str, String str2, String str3) {
        f6433i = new CookieManager();
        f6433i.setCookiePolicy(CookiePolicy.ACCEPT_ALL);
        CookieHandler.setDefault(f6433i);
        this.f6437f = context;
        this.f6434c = str;
        this.f6435d = str2;
        this.f6436e = str3;
    }

    /* renamed from: a */
    private void m18864a(Map<String, List<String>> map) {
        List<String> list = map.get("Set-Cookie");
        if (list != null) {
            for (String str : list) {
                f6433i.getCookieStore().add(null, HttpCookie.parse(str).get(0));
            }
        }
    }

    /* renamed from: a */
    private boolean m18870a(Context context, C1273b bVar) {
        File f;
        if (context == null || bVar == null || (f = C1232d.m19093f(context, "resp.raw")) == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder("");
        if (bVar.f6408c != null && bVar.f6408c.size() > 0) {
            for (Map.Entry<String, List<String>> entry : bVar.f6408c.entrySet()) {
                if (entry.getKey() != null) {
                    sb.append(entry.getKey());
                    sb.append(": ");
                }
                Iterator<String> it2 = entry.getValue().iterator();
                if (it2.hasNext()) {
                    while (true) {
                        sb.append(it2.next());
                        if (it2.hasNext()) {
                            sb.append(", ");
                        }
                    }
                }
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        sb.append("\r\n\r\n");
        if (!TextUtils.isEmpty(bVar.f6407b)) {
            sb.append(bVar.f6407b);
        }
        if (!C1232d.m19119a(f, sb.toString())) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(f);
        File f2 = C1232d.m19093f(context, "resp.zip");
        if (f2 == null) {
            return false;
        }
        C1295c.m18812a(f2);
        try {
            C1295c.m18810a(arrayList, f2);
            return true;
        } catch (IOException e) {
            C0972a.m20675e("JDevicePNWorker", "report phoneNumber exception:" + e.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    private boolean m18865a(String str, String str2, String str3) {
        TreeMap<String, String> treeMap = new TreeMap<>();
        if (!TextUtils.isEmpty(str)) {
            treeMap.put("imei", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            treeMap.put("iccid", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            treeMap.put("imsi", str3);
        }
        treeMap.put("version", C1270a.m18960a(this.f6437f));
        treeMap.put("app_id", C1270a.m18954b(this.f6437f));
        treeMap.put("req_time", m18862b());
        treeMap.put("sign", m18863a(treeMap));
        String str4 = "";
        for (Map.Entry<String, String> entry : treeMap.entrySet()) {
            try {
                str4 = str4 + ContainerUtils.FIELD_DELIMITER + ((Object) entry.getKey()) + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(entry.getValue(), "UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
        }
        try {
            C1273b a = m18869a(this.f6437f, this.f6439h + "statistic/query?" + str4, 10, BaseConstants.DEFAULT_MSG_TIMEOUT, false, null, null);
            if (a.f6406a != 200) {
                return false;
            }
            JSONObject c = m18860c(a.f6407b);
            String str5 = null;
            if (c != null) {
                if (c.optInt(JThirdPlatFormInterface.KEY_CODE, -1) != 200) {
                    return false;
                }
                str5 = m18861b(c.optString("num"));
            } else if (a.f6408c != null || !TextUtils.isEmpty(a.f6407b)) {
                synchronized (f6432b) {
                    this.f6438g = 0;
                    try {
                        str5 = m18866a(str4, a);
                    } catch (Throwable unused2) {
                    }
                    this.f6437f.deleteFile("resp.raw");
                    this.f6437f.deleteFile("resp.zip");
                }
            }
            if (TextUtils.isEmpty(str5)) {
                return false;
            }
            m18858e(str5);
            return true;
        } catch (Throwable unused3) {
            return false;
        }
    }

    /* renamed from: b */
    public static String m18862b() {
        return C1298f.m18799a("yyyyMMddHHmmss").format(new Date());
    }

    /* renamed from: b */
    private String m18861b(String str) {
        String f = m18857f(str);
        if (!TextUtils.isEmpty(f) && Patterns.PHONE.matcher(f).matches()) {
            return f;
        }
        return null;
    }

    /* renamed from: c */
    private JSONObject m18860c(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            C0972a.m20675e("JDevicePNWorker", "report phoneNumber exception:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: d */
    private String m18859d(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Context context = this.f6437f;
            C1273b a = m18869a(context, this.f6439h + "statistic/query?" + str, 10, BaseConstants.DEFAULT_MSG_TIMEOUT, false, C1232d.m19093f(this.f6437f, "resp.zip"), "resp_data");
            if (a.f6406a != 200) {
                return null;
            }
            JSONObject c = m18860c(a.f6407b);
            if (c != null) {
                if (c.optInt(JThirdPlatFormInterface.KEY_CODE, -1) != 200) {
                    return null;
                }
                return m18861b(c.optString("num"));
            } else if ((a.f6408c == null && TextUtils.isEmpty(a.f6407b)) || (i = this.f6438g) > 4) {
                return null;
            } else {
                this.f6438g = i + 1;
                try {
                    return m18866a(str, a);
                } catch (Throwable th) {
                    C0972a.m20675e("JDevicePNWorker", "report phoneNumber throwable:" + th.getMessage());
                    return null;
                }
            }
        } catch (Throwable th2) {
            C0972a.m20675e("JDevicePNWorker", "report phoneNumber throwable:" + th2.getMessage());
            return null;
        }
    }

    /* renamed from: e */
    private void m18858e(String str) {
        String str2;
        StringBuilder sb;
        String str3;
        String g;
        C1270a.m18948d(this.f6437f, str);
        try {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("num", str);
                if (!TextUtils.isEmpty(this.f6434c)) {
                    jSONObject.put("imei", this.f6434c);
                }
                if (!TextUtils.isEmpty(this.f6436e)) {
                    jSONObject.put("imsi", this.f6436e);
                }
                if (!TextUtils.isEmpty(this.f6435d)) {
                    jSONObject.put("iccid", this.f6435d);
                }
                try {
                    g = C1232d.m19089g(jSONObject.toString());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (!TextUtils.isEmpty(g)) {
                    JSONObject jSONObject2 = new JSONObject();
                    C1232d.m19122a(this.f6437f, jSONObject2, "nb");
                    jSONObject2.put("content", g);
                    C0972a.m20678b("JDevicePNWorker", "collect success:" + jSONObject2);
                    C1232d.m19127a(this.f6437f, (Object) jSONObject2);
                    C1270a.m18955a(this.f6437f, false);
                }
            } catch (JSONException e2) {
                str3 = "JDevicePNWorker";
                sb = new StringBuilder();
                sb.append("report phoneNumber exception:");
                str2 = e2.getMessage();
                sb.append(str2);
                C0972a.m20675e(str3, sb.toString());
            }
        } catch (Throwable th) {
            str3 = "JDevicePNWorker";
            sb = new StringBuilder();
            sb.append("report phoneNumber throwable:");
            str2 = th.getMessage();
            sb.append(str2);
            C0972a.m20675e(str3, sb.toString());
        }
    }

    /* renamed from: f */
    private String m18857f(String str) {
        try {
            return C1232d.m19114a(str, C1270a.m18951c(this.f6437f).substring(0, 16));
        } catch (Exception e) {
            C0972a.m20675e("JDevicePNWorker", "report phoneNumber exception:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public void m18873a() {
        try {
            if (!TextUtils.isEmpty(this.f6434c) || !TextUtils.isEmpty(this.f6435d) || !TextUtils.isEmpty(this.f6436e)) {
                String d = C1270a.m18949d(this.f6437f);
                if (!TextUtils.isEmpty(d) && !C1270a.m18947e(this.f6437f)) {
                    m18858e(d);
                    return;
                }
                C1270a.m18946f(this.f6437f);
                int a = m18867a(this.f6436e);
                if (a != -1) {
                    m18872a(a);
                    if (!TextUtils.isEmpty(this.f6439h)) {
                        m18865a(this.f6434c, this.f6435d, this.f6436e);
                        return;
                    }
                    return;
                }
                int i = 0;
                String str = "";
                while (i < 3) {
                    m18872a(i);
                    i++;
                    if (!TextUtils.isEmpty(this.f6439h) && !str.equals(this.f6439h)) {
                        str = this.f6439h;
                        if (m18865a(this.f6434c, this.f6435d, this.f6436e)) {
                            return;
                        }
                    }
                }
            }
        } catch (Exception e) {
            C0972a.m20675e("JDevicePNWorker", "report phoneNumber exception:" + e.getMessage());
        }
    }
}
