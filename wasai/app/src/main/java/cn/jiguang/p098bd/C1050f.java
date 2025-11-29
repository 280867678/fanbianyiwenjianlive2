package cn.jiguang.p098bd;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1109i;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p111bq.C1147a;
import cn.jiguang.p111bq.C1150d;
import cn.jiguang.p112c.C1152b;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1184c;
import cn.jiguang.p116f.C1186d;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p116f.C1191i;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import cn.jiguang.p125o.AbstractC1230c;
import cn.jiguang.p136z.C1290a;
import com.huawei.hms.aaid.HmsInstanceId;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bd.f */
/* loaded from: classes.dex */
public class C1050f {

    /* renamed from: d */
    private static final String f5632d = C1290a.m18826b(new byte[]{62, 82, 38, 113, 19, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_ID_NOT_CONFIRMED, 73, 85, 84, 2, 23, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD, 58, 34, 40, 115, 19, 47, 78, 84, 32, 3, 19, 40, 57, 83, 32, 114, 23, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_ID_NOT_CONFIRMED, 49, 82});

    /* renamed from: e */
    private static String f5633e = "";

    /* renamed from: f */
    private static String f5634f = "/v3/report";

    /* renamed from: a */
    public static JSONObject f5629a = null;

    /* renamed from: b */
    public static boolean f5630b = true;

    /* renamed from: g */
    private static String f5635g = "";

    /* renamed from: c */
    public static boolean f5631c = true;

    /* renamed from: a */
    public static int m20279a(Context context, Set<String> set, JSONObject jSONObject, File file, ReportCallBack reportCallBack) {
        int i = 0;
        if (jSONObject != null) {
            try {
                if (jSONObject.length() != 0) {
                    if (!C1180a.m19486d(context)) {
                        C1037c.m20337g("ReportUtils", "no network, give up upload");
                        C1041d.m20311a(file);
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-2);
                        }
                        return -2;
                    }
                    Pair<byte[], Integer> a = m20273a(jSONObject.toString(), true, 2);
                    if (!(a == null || a.first == null || ((byte[]) a.first).length == 0)) {
                        byte[] bArr = (byte[]) a.first;
                        int intValue = ((Integer) a.second).intValue();
                        C1037c.m20344c("ReportUtils", "will upload length=" + bArr.length);
                        if (m20272a(set, bArr.length)) {
                            C1109i.m19917a().m19910a(context, C1109i.m19917a().m19906a(context, jSONObject, bArr, intValue, file, set, reportCallBack));
                            return 1;
                        }
                        i = m20276a(context, bArr, intValue, set);
                        if (i == 0) {
                            C1037c.m20344c("ReportUtils", "http upload success json=" + C1186d.m19444a(jSONObject));
                            C1184c.m19458a(file);
                        }
                        return i;
                    }
                    C1037c.m20337g("ReportUtils", "package body failed, give up upload");
                    C1041d.m20311a(file);
                    if (reportCallBack != null) {
                        reportCallBack.onFinish(-1);
                    }
                    return -1;
                }
            } catch (Throwable th) {
                try {
                    C1037c.m20337g("ReportUtils", "upload failed, error:" + th);
                    C1041d.m20311a(file);
                    if (reportCallBack != null) {
                        reportCallBack.onFinish(-1);
                    }
                    return -1;
                } finally {
                    if (i != 1) {
                        C1041d.m20311a(file);
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(i);
                        }
                    }
                }
            }
        }
        C1037c.m20337g("ReportUtils", "upload content is empty, do nothing");
        C1041d.m20311a(file);
        if (reportCallBack != null) {
            reportCallBack.onFinish(-1);
        }
        return -1;
    }

    /* renamed from: a */
    private static int m20276a(Context context, byte[] bArr, int i, Set<String> set) {
        String str;
        String str2;
        C1052g a;
        LinkedHashSet<String> a2 = m20280a(context, set);
        if (a2 == null || a2.isEmpty()) {
            C1037c.m20337g("ReportUtils", "can't get url, give up upload");
            return -2;
        }
        String str3 = " type=" + set;
        for (String str4 : a2) {
            if (TextUtils.isEmpty(str4)) {
                str = "ReportUtils";
                str2 = "can't get url, give up upload";
            } else if (Build.VERSION.SDK_INT < 28 || str4.startsWith(AbstractC1230c.C1231a.f6273d)) {
                if (!str4.endsWith(f5634f)) {
                    str4 = str4 + f5634f;
                }
                C1037c.m20344c("ReportUtils", "upload" + str3 + " to url:" + str4);
                int a3 = C1039b.m20325a(context, str4, bArr, i, 3, 1).m20259a();
                if (a3 != -3) {
                    switch (a3) {
                        case -1:
                            C1037c.m20344c("ReportUtils", "upload" + str3 + " error:" + a.m20258b());
                            continue;
                        case 0:
                            return 0;
                        default:
                            C1037c.m20344c("ReportUtils", "upload" + str3 + " failed");
                            continue;
                    }
                } else {
                    C1041d.m20312a(context, C1170a.m19588e(context));
                    return -2;
                }
            } else {
                str = "ReportUtils";
                str2 = "won't use http at device since 28";
            }
            C1037c.m20337g(str, str2);
        }
        return -1;
    }

    /* renamed from: a */
    private static Pair<byte[], Integer> m20273a(String str, boolean z, int i) {
        String str2;
        try {
            byte[] bytes = str.getBytes("UTF-8");
            if (z) {
                try {
                    bytes = C1191i.m19394a(bytes);
                } catch (IOException unused) {
                    return null;
                }
            }
            int a = C1150d.m19739a();
            String a2 = C1150d.m19738a(a);
            switch (i) {
                case 1:
                    str2 = "0102030405060708";
                    break;
                case 2:
                    str2 = "iop203040506aPk!";
                    break;
                default:
                    return null;
            }
            return new Pair<>(C1150d.m19729a(bytes, a2, str2, true), Integer.valueOf(a));
        } catch (UnsupportedEncodingException | Exception unused2) {
            return null;
        }
    }

    /* renamed from: a */
    private static String m20288a() {
        return (!JCoreManager.isTestEnv() || TextUtils.isEmpty(f5635g)) ? "stats.jpush.cn" : f5635g;
    }

    /* renamed from: a */
    public static String m20283a(Context context, String str, String str2) {
        return m20282a(context, str, str2, false);
    }

    /* renamed from: a */
    public static String m20282a(Context context, String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long longValue = ((Long) C1193b.m19325a(context, C1192a.m19351f())).longValue();
        if (longValue == 0) {
            C1037c.m20344c("ReportUtils", " miss uid,generate report token failed");
            return null;
        }
        String e = z ? f5632d : C1189g.m19414e((String) C1193b.m19325a(context, C1192a.m19347h()));
        String l = C1189g.m19407l(longValue + e + str);
        if (C1189g.m19424a(l)) {
            return null;
        }
        try {
            return Base64.encodeToString((longValue + ":" + l + ":" + str2).getBytes(), 10);
        } catch (Exception unused) {
            C1037c.m20335i("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    /* renamed from: a */
    public static String m20274a(String str) {
        try {
            return C1150d.m19726b(str, C1147a.m19763a(), C1147a.f5988a);
        } catch (Throwable unused) {
            C1037c.m20335i("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    /* renamed from: a */
    private static ArrayList<JSONArray> m20270a(JSONArray jSONArray, int i, int i2) {
        Throwable th;
        ArrayList<JSONArray> arrayList = new ArrayList<>();
        if (!(jSONArray == null || jSONArray.length() == 0)) {
            if (jSONArray.length() == 1) {
                arrayList.add(jSONArray);
                return arrayList;
            }
            JSONArray jSONArray2 = new JSONArray();
            int i3 = 0;
            int i4 = 0;
            for (int length = jSONArray.length() - 1; length >= 0; length--) {
                JSONObject optJSONObject = jSONArray.optJSONObject(length);
                try {
                    i4 = C1186d.m19441b(optJSONObject);
                    if (i4 != 0) {
                        int i5 = i3 + i4;
                        if (i5 > i2) {
                            break;
                        }
                        int i6 = i4 + i4;
                        if (i6 > i) {
                            if (jSONArray2.length() > 0) {
                                arrayList.add(jSONArray2);
                            }
                            JSONArray jSONArray3 = new JSONArray();
                            try {
                                jSONArray3.put(optJSONObject);
                                jSONArray2 = jSONArray3;
                            } catch (Throwable th2) {
                                th = th2;
                                jSONArray2 = jSONArray3;
                                C1037c.m20337g("ReportUtils", "partition exception:" + th);
                            }
                        } else {
                            jSONArray2.put(optJSONObject);
                            i4 = i6;
                        }
                        i3 = i5;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (jSONArray2.length() > 0) {
                arrayList.add(jSONArray2);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static LinkedHashSet<String> m20280a(Context context, Set<String> set) {
        String[] split;
        StringBuilder sb;
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        String a = m20288a();
        if (!"stats.jpush.cn".equals(a)) {
            linkedHashSet.add(a);
            return linkedHashSet;
        }
        Set<String> b = C1038a.m20333a().m20327b(context).m20326b(set);
        if (b != null) {
            for (String str : b) {
                if (!TextUtils.isEmpty(str)) {
                    linkedHashSet.add(str);
                }
            }
        }
        String str2 = AbstractC1230c.C1231a.f6273d;
        if (!TextUtils.isEmpty(a)) {
            linkedHashSet.add(str2 + a);
        }
        String str3 = (String) C1193b.m19325a(context, C1192a.m19363a(true));
        if (!TextUtils.isEmpty(str3)) {
            for (String str4 : str3.split(",")) {
                if (!C1189g.m19413f(str4)) {
                    if (!C1189g.m19412g(str4)) {
                        sb = new StringBuilder();
                    } else if (!f5631c) {
                        sb = new StringBuilder();
                    }
                    sb.append(str2);
                    sb.append(str4);
                    linkedHashSet.add(sb.toString());
                } else if (f5631c) {
                    sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(str4);
                    linkedHashSet.add(sb.toString());
                }
            }
        }
        C1037c.m20344c("ReportUtils", "types=" + set + " find urls=" + linkedHashSet);
        return linkedHashSet;
    }

    /* renamed from: a */
    public static Set<String> m20268a(JSONObject jSONObject) {
        return jSONObject == null ? new HashSet() : m20260c(jSONObject.optJSONArray("content"));
    }

    /* renamed from: a */
    public static JSONObject m20287a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("platform", HmsInstanceId.f15345a);
            long longValue = ((Long) C1193b.m19325a(context, C1192a.m19351f())).longValue();
            if (longValue == 0) {
                C1037c.m20337g("ReportUtils", "miss uid when wrap container info");
                return null;
            }
            jSONObject.put("uid", longValue);
            String e = C1170a.m19588e(context);
            if (C1189g.m19424a(e)) {
                C1037c.m20335i("ReportUtils", "miss app_key when wrap container info");
                return null;
            }
            jSONObject.put("app_key", e);
            ActionManager.getInstance().wrapSdkVersionInfo(jSONObject);
            jSONObject.put("core_sdk_ver", C0909a.f5192b);
            String g = C1170a.m19586g(context);
            if (!C1189g.m19424a(g)) {
                jSONObject.put("channel", g);
            } else {
                C1037c.m20336h("ReportUtils", "miss channel when wrap container info,but continue report...");
            }
            Pair<String, Integer> c = C1152b.m19705c(context);
            if (c == null || C1189g.m19424a((String) c.first)) {
                C1037c.m20336h("ReportUtils", "miss app version when wrap container info,but continue report...");
            } else {
                jSONObject.put("app_version", c.first);
            }
            return jSONObject;
        } catch (Throwable th) {
            C1037c.m20337g("ReportUtils", "wrapContainerInfo exception:" + th);
            return null;
        }
    }

    /* renamed from: a */
    private static JSONObject m20269a(JSONArray jSONArray, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("content", jSONArray);
        } catch (JSONException unused) {
        }
        C1186d.m19442a(jSONObject2, jSONObject);
        return jSONObject2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
        if (r10 != null) goto L_0x008f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008d, code lost:
        if (r10 == null) goto L_0x0092;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008f, code lost:
        r10.onFinish(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0092, code lost:
        cn.jiguang.p098bd.C1041d.m20311a(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0095, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m20286a(android.content.Context r3, int r4, org.json.JSONObject r5, byte[] r6, int r7, java.io.File r8, java.util.Set<java.lang.String> r9, cn.jiguang.api.ReportCallBack r10) {
        /*
            java.lang.String r0 = "ReportUtils"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: Throwable -> 0x008c
            r1.<init>()     // Catch: Throwable -> 0x008c
            java.lang.String r2 = "onTcpReportResult, types="
            r1.append(r2)     // Catch: Throwable -> 0x008c
            r1.append(r9)     // Catch: Throwable -> 0x008c
            java.lang.String r2 = " code="
            r1.append(r2)     // Catch: Throwable -> 0x008c
            r1.append(r4)     // Catch: Throwable -> 0x008c
            java.lang.String r1 = r1.toString()     // Catch: Throwable -> 0x008c
            cn.jiguang.p097bc.C1037c.m20344c(r0, r1)     // Catch: Throwable -> 0x008c
            r0 = -3
            if (r4 == r0) goto L_0x0072
            if (r4 == 0) goto L_0x004f
            int r4 = m20276a(r3, r6, r7, r9)     // Catch: Throwable -> 0x008c
            if (r4 != 0) goto L_0x007f
            boolean r3 = cn.jiguang.internal.JConstants.DEBUG_MODE     // Catch: Throwable -> 0x008c
            if (r3 == 0) goto L_0x004b
            boolean r3 = cn.jiguang.internal.JConstants.INTERNAL_USE     // Catch: Throwable -> 0x008c
            if (r3 == 0) goto L_0x004b
            java.lang.String r3 = "ReportUtils"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Throwable -> 0x008c
            r6.<init>()     // Catch: Throwable -> 0x008c
            java.lang.String r7 = "http upload success, json="
            r6.append(r7)     // Catch: Throwable -> 0x008c
            java.lang.String r5 = cn.jiguang.p116f.C1186d.m19444a(r5)     // Catch: Throwable -> 0x008c
            r6.append(r5)     // Catch: Throwable -> 0x008c
            java.lang.String r5 = r6.toString()     // Catch: Throwable -> 0x008c
            cn.jiguang.p097bc.C1037c.m20344c(r3, r5)     // Catch: Throwable -> 0x008c
        L_0x004b:
            cn.jiguang.p116f.C1184c.m19458a(r8)     // Catch: Throwable -> 0x008c
            goto L_0x007f
        L_0x004f:
            boolean r3 = cn.jiguang.internal.JConstants.DEBUG_MODE     // Catch: Throwable -> 0x008c
            if (r3 == 0) goto L_0x004b
            boolean r3 = cn.jiguang.internal.JConstants.INTERNAL_USE     // Catch: Throwable -> 0x008c
            if (r3 == 0) goto L_0x004b
            java.lang.String r3 = "ReportUtils"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Throwable -> 0x008c
            r6.<init>()     // Catch: Throwable -> 0x008c
            java.lang.String r7 = "tcp upload success, json="
            r6.append(r7)     // Catch: Throwable -> 0x008c
            java.lang.String r5 = cn.jiguang.p116f.C1186d.m19444a(r5)     // Catch: Throwable -> 0x008c
            r6.append(r5)     // Catch: Throwable -> 0x008c
            java.lang.String r5 = r6.toString()     // Catch: Throwable -> 0x008c
            cn.jiguang.p097bc.C1037c.m20344c(r3, r5)     // Catch: Throwable -> 0x008c
            goto L_0x004b
        L_0x0072:
            r5 = 1
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: Throwable -> 0x008c
            r6 = 0
            java.lang.String r7 = cn.jiguang.p113d.C1170a.m19588e(r3)     // Catch: Throwable -> 0x008c
            r5[r6] = r7     // Catch: Throwable -> 0x008c
            cn.jiguang.p098bd.C1041d.m20312a(r3, r5)     // Catch: Throwable -> 0x008c
        L_0x007f:
            if (r10 == 0) goto L_0x0092
            goto L_0x008f
        L_0x0082:
            r3 = move-exception
            if (r10 == 0) goto L_0x0088
            r10.onFinish(r4)
        L_0x0088:
            cn.jiguang.p098bd.C1041d.m20311a(r8)
            throw r3
        L_0x008c:
            if (r10 == 0) goto L_0x0092
        L_0x008f:
            r10.onFinish(r4)
        L_0x0092:
            cn.jiguang.p098bd.C1041d.m20311a(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p098bd.C1050f.m20286a(android.content.Context, int, org.json.JSONObject, byte[], int, java.io.File, java.util.Set, cn.jiguang.api.ReportCallBack):void");
    }

    /* renamed from: a */
    public static void m20285a(final Context context, final Object obj) {
        try {
            if (m20265b(obj)) {
                C1146d.m19769a("UPLOAD_REPORT", new AbstractRunnableC1142b("ReportUtils#report") { // from class: cn.jiguang.bd.f.1
                    @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                    /* renamed from: a */
                    public void mo19294a() {
                        try {
                            JSONArray c = C1050f.m20261c(obj);
                            if (c != null) {
                                C1050f.m20267b(context, c, C1050f.m20260c(c));
                            } else {
                                C1037c.m20344c("ReportUtils", "data" + obj + " is empty");
                            }
                        } catch (Throwable unused) {
                        }
                    }
                });
            } else {
                C1037c.m20344c("ReportUtils", "data is invalid or empty");
            }
            C1041d.m20309b(context);
        } catch (Throwable th) {
            C1037c.m20337g("ReportUtils", "report e:" + th);
        }
    }

    /* renamed from: a */
    public static void m20284a(Context context, String str, Object obj) {
        try {
            C1037c.m20344c("ReportUtils", "going to report data at push service");
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("sdk_type", str);
            }
            if (m20265b(obj)) {
                bundle.putString("report_data", obj.toString());
            }
            C0909a.m20887a(context, "a1", bundle);
        } catch (Throwable th) {
            try {
                C1037c.m20343c("ReportUtils", "reportAtPushService", th);
            } catch (Throwable th2) {
                C1037c.m20343c("ReportUtils", "reportAtPushService", th2);
            }
        }
    }

    /* renamed from: a */
    public static void m20277a(Context context, JSONObject jSONObject, ReportCallBack reportCallBack) {
        m20266b(context, jSONObject, reportCallBack);
    }

    /* renamed from: a */
    public static boolean m20281a(Context context, String str, JSONObject jSONObject) {
        try {
            if (C1189g.m19424a(str)) {
                C1037c.m20344c("ReportUtils", "file_name is null , give up save ");
                return false;
            } else if (context == null) {
                C1037c.m20344c("ReportUtils", "context is null , give up save " + str);
                return false;
            } else {
                return C1184c.m19450b(C1184c.m19460a(context, str), jSONObject != null ? jSONObject.toString() : "");
            }
        } catch (Throwable th) {
            C1037c.m20344c("ReportUtils", "writeLogFile e:" + th);
            return false;
        }
    }

    /* renamed from: a */
    private static boolean m20272a(Set<String> set, int i) {
        return f5630b && i < 30680 && set != null && !set.contains("crash_log");
    }

    /* renamed from: b */
    public static String m20264b(String str) {
        try {
            return C1150d.m19726b(str, C1147a.m19762b(), C1147a.f5989b);
        } catch (Throwable unused) {
            C1037c.m20335i("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    /* renamed from: b */
    private static String m20262b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("type");
        }
        return null;
    }

    /* renamed from: b */
    private static JSONArray m20263b(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return jSONArray;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null && optJSONObject.length() > 0) {
                jSONArray2.put(optJSONObject);
            }
        }
        return jSONArray2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m20267b(Context context, JSONArray jSONArray, Set<String> set) {
        try {
            String a = C1038a.m20333a().m20332a(context).m20329a(set);
            JSONObject a2 = m20287a(context);
            boolean z = a2 != null;
            StringBuilder sb = new StringBuilder();
            sb.append(File.separator);
            sb.append(a);
            sb.append(File.separator);
            sb.append(z ? "tmp" : "nowrap");
            String sb2 = sb.toString();
            Iterator<JSONArray> it2 = m20270a(jSONArray, 40960, 204800).iterator();
            while (it2.hasNext()) {
                JSONObject a3 = m20269a(it2.next(), a2);
                File a4 = C1041d.m20313a(context, sb2, a3, z);
                C1037c.m20344c("ReportUtils", "save report types=" + set + " at " + sb2 + File.separator + a4.getName());
                if (z) {
                    m20279a(context, set, a3, a4, null);
                }
            }
        } catch (Throwable th) {
            C1037c.m20335i("ReportUtils", "report exception:" + th);
        }
    }

    /* renamed from: b */
    private static void m20266b(Context context, JSONObject jSONObject, ReportCallBack reportCallBack) {
        if (jSONObject != null) {
            try {
                if (jSONObject.length() > 0) {
                    JSONObject a = m20287a(context);
                    if (a == null) {
                        C1037c.m20335i("ReportUtils", "wrap data failed");
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-1);
                        }
                    } else {
                        String b = m20262b(jSONObject);
                        JSONObject a2 = m20269a(new JSONArray().put(jSONObject), a);
                        HashSet hashSet = new HashSet();
                        hashSet.add(b);
                        C1037c.m20344c("ReportUtils", "reportWithoutStore type=" + b);
                        m20279a(context, hashSet, a2, null, reportCallBack);
                    }
                }
            } catch (Throwable th) {
                C1037c.m20335i("ReportUtils", "reportWithoutStore exception:" + th);
            }
        }
        C1041d.m20309b(context);
    }

    /* renamed from: b */
    private static boolean m20265b(Object obj) {
        return obj instanceof String ? ((String) obj).length() > 2 : obj instanceof JSONObject ? ((JSONObject) obj).length() > 0 : (obj instanceof JSONArray) && m20263b((JSONArray) obj).length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static Set<String> m20260c(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String b = m20262b(jSONArray.optJSONObject(i));
                if (b == null) {
                    b = "";
                }
                hashSet.add(b);
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c A[Catch: Throwable -> 0x0043, TRY_LEAVE, TryCatch #1 {Throwable -> 0x0043, blocks: (B:3:0x0001, B:8:0x0020, B:10:0x0024, B:11:0x002e, B:13:0x0032, B:15:0x0036, B:17:0x003c), top: B:26:0x0001 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONArray m20261c(java.lang.Object r4) {
        /*
            r0 = 0
            boolean r1 = r4 instanceof java.lang.String     // Catch: Throwable -> 0x0043
            if (r1 == 0) goto L_0x0020
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: Throwable -> 0x000f
            r2 = r4
            java.lang.String r2 = (java.lang.String) r2     // Catch: Throwable -> 0x000f
            r1.<init>(r2)     // Catch: Throwable -> 0x000f
            r4 = r1
            goto L_0x0036
        L_0x000f:
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: Throwable -> 0x0035
            r1.<init>()     // Catch: Throwable -> 0x0035
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: Throwable -> 0x0035
            java.lang.String r4 = (java.lang.String) r4     // Catch: Throwable -> 0x0035
            r2.<init>(r4)     // Catch: Throwable -> 0x0035
            org.json.JSONArray r4 = r1.put(r2)     // Catch: Throwable -> 0x0035
            goto L_0x0036
        L_0x0020:
            boolean r1 = r4 instanceof org.json.JSONObject     // Catch: Throwable -> 0x0043
            if (r1 == 0) goto L_0x002e
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: Throwable -> 0x0043
            r1.<init>()     // Catch: Throwable -> 0x0043
            org.json.JSONArray r4 = r1.put(r4)     // Catch: Throwable -> 0x0043
            goto L_0x0036
        L_0x002e:
            boolean r1 = r4 instanceof org.json.JSONArray     // Catch: Throwable -> 0x0043
            if (r1 == 0) goto L_0x0035
            org.json.JSONArray r4 = (org.json.JSONArray) r4     // Catch: Throwable -> 0x0043
            goto L_0x0036
        L_0x0035:
            r4 = r0
        L_0x0036:
            org.json.JSONArray r4 = m20263b(r4)     // Catch: Throwable -> 0x0043
            if (r4 == 0) goto L_0x005a
            int r1 = r4.length()     // Catch: Throwable -> 0x0043
            if (r1 <= 0) goto L_0x005a
            return r4
        L_0x0043:
            r4 = move-exception
            java.lang.String r1 = "ReportUtils"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "adapt JSONArray e:"
            r2.append(r3)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            cn.jiguang.p097bc.C1037c.m20337g(r1, r4)
        L_0x005a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p098bd.C1050f.m20261c(java.lang.Object):org.json.JSONArray");
    }
}
