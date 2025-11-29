package cn.jiguang.p115e;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p096bb.C1029c;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p099be.C1054b;
import cn.jiguang.p103bi.C1099b;
import cn.jiguang.p103bi.C1102e;
import cn.jiguang.p103bi.C1106h;
import cn.jiguang.p103bi.C1112j;
import cn.jiguang.p105bk.C1119a;
import cn.jiguang.p105bk.C1120b;
import cn.jiguang.p105bk.C1121c;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p111bq.C1148b;
import cn.jiguang.p111bq.C1150d;
import cn.jiguang.p112c.C1152b;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1184c;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import cn.jpush.android.service.DownloadProvider;
import com.tencent.open.SocialConstants;
import java.io.File;
import java.io.LineNumberReader;
import java.io.StringReader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.e.a */
/* loaded from: classes.dex */
public class C1177a extends AbstractRunnableC1142b {

    /* renamed from: b */
    private static final String f6094b = ".jpush" + File.separator + ".shareinfo" + File.separator;

    /* renamed from: f */
    private static final Object f6095f = new Object();

    /* renamed from: g */
    private static Boolean f6096g;

    /* renamed from: i */
    private static Boolean f6097i;

    /* renamed from: k */
    private static C1177a f6098k;

    /* renamed from: a */
    Context f6099a;

    /* renamed from: c */
    private int f6100c;

    /* renamed from: d */
    private long[] f6101d;

    /* renamed from: e */
    private String f6102e;

    /* renamed from: j */
    private volatile boolean f6103j;

    /* renamed from: l */
    private boolean f6104l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.e.a$a */
    /* loaded from: classes.dex */
    public class C1179a {

        /* renamed from: b */
        private int f6108b = -1;

        /* renamed from: c */
        private String f6109c;

        /* renamed from: d */
        private long f6110d;

        /* renamed from: e */
        private String f6111e;

        /* renamed from: f */
        private String f6112f;

        /* renamed from: g */
        private int f6113g;

        /* renamed from: h */
        private long f6114h;

        /* renamed from: i */
        private String f6115i;

        C1179a() {
        }

        public String toString() {
            return "ShareProcessBean{idc=" + this.f6108b + ", uuid='" + this.f6109c + "', uid=" + this.f6110d + ", pkgname='" + this.f6111e + "', appkey='" + this.f6112f + "', sdkVersion=" + this.f6113g + ", uuidCreateTime=" + this.f6114h + ", deviceId=" + this.f6115i + '}';
        }
    }

    private C1177a() {
        C1054b.m20243a("share_process_executor");
        this.f5980h = "ShareProcessManager";
    }

    /* renamed from: a */
    private static ActivityInfo m19535a(String str, Context context) {
        String str2;
        String str3;
        try {
            Intent intent = new Intent();
            intent.setAction("cn.jpush.android.intent.DownloadActivity");
            intent.addCategory(str);
            intent.setPackage(str);
            ActivityInfo activityInfo = context.getPackageManager().resolveActivity(intent, 0).activityInfo;
            if ((activityInfo instanceof ActivityInfo) && ((ComponentInfo) activityInfo).exported && ((ComponentInfo) activityInfo).enabled) {
                if (!"jpush.custom".equals(activityInfo.taskAffinity)) {
                    str2 = "ShareProcessManager";
                    str3 = "download activity need config taskAffinity is jpush.custom";
                } else if (activityInfo.theme == 16973840) {
                    return activityInfo;
                } else {
                    str2 = "ShareProcessManager";
                    str3 = "download activity theme must config as @android:style/Theme.Translucent.NoTitleBar";
                }
                C1037c.m20344c(str2, str3);
            }
        } catch (Throwable th) {
            C1037c.m20337g("ShareProcessManager", "check downloadActivity error:" + th.getMessage());
        }
        C1037c.m20344c("ShareProcessManager", "DownloadActivity is invalid in " + str);
        return null;
    }

    /* renamed from: a */
    private C1179a m19536a(String str) {
        C1179a aVar;
        Throwable th;
        try {
        } catch (Throwable th2) {
            th = th2;
            aVar = null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        aVar = new C1179a();
        try {
            long optLong = jSONObject.optLong("u");
            String optString = jSONObject.optString("ak");
            String optString2 = jSONObject.optString("pn");
            String optString3 = jSONObject.optString("ud");
            int optInt = jSONObject.optInt("idc", -1);
            int optInt2 = jSONObject.optInt("sv");
            long optLong2 = jSONObject.optLong("uct", -1L);
            String optString4 = jSONObject.optString("di");
            aVar.f6110d = optLong;
            aVar.f6109c = optString3;
            aVar.f6112f = optString;
            aVar.f6108b = optInt;
            aVar.f6111e = optString2;
            aVar.f6113g = optInt2;
            aVar.f6114h = optLong2;
            aVar.f6115i = optString4;
        } catch (Throwable th3) {
            th = th3;
            C1037c.m20337g("ShareProcessManager", "parse json to shareBean failed:" + th.getMessage());
            return aVar;
        }
        return aVar;
    }

    /* renamed from: a */
    public static String m19540a(Context context, Uri uri) {
        try {
        } catch (Throwable th) {
            C1037c.m20337g("ShareProcessManager", "parseUriFromProvider failed:" + th.getMessage());
        }
        if (uri == null) {
            return C0909a.f5192b;
        }
        String queryParameter = uri.getQueryParameter("kpgt");
        if (TextUtils.isEmpty(queryParameter)) {
            return C0909a.f5192b;
        }
        String b = C1150d.m19727b(queryParameter);
        if (TextUtils.isEmpty(b)) {
            return "-6";
        }
        JSONObject jSONObject = new JSONObject(b);
        String optString = jSONObject.optString("kta");
        C1037c.m20344c("ShareProcessManager", "action:" + optString);
        if (!TextUtils.isEmpty(optString)) {
            if (optString.equals("asai")) {
                return m19523e(context);
            }
            if (optString.equals("asm")) {
                C1037c.m20344c("ShareProcessManager", "recv msg:" + jSONObject.toString());
                if (m19521g(context) && ((Integer) C1193b.m19325a(context, C1192a.m19339n())).intValue() != 1) {
                    Bundle bundle = new Bundle();
                    bundle.putString("data", jSONObject.toString());
                    C1152b.m19713a(context, JConstants.SDK_TYPE, "asm", bundle);
                    return "0";
                }
                C1037c.m20344c("ShareProcessManager", "share process is closed!");
                return "-4";
            } else if (optString.equals("asmr")) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("data", jSONObject.toString());
                C1152b.m19713a(context, JConstants.SDK_TYPE, "asmr", bundle2);
            }
        }
        return C0909a.f5192b;
    }

    /* renamed from: a */
    private String m19537a(Context context, String str, String str2, HashMap<String, String> hashMap) {
        try {
            ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
            String str3 = str + ".DownloadProvider";
            if (!str3.startsWith("content://")) {
                str3 = "content://" + str3;
            }
            Uri parse = Uri.parse(str3);
            JSONObject jSONObject = new JSONObject();
            Uri.Builder buildUpon = parse.buildUpon();
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("kta", str2);
            }
            if (hashMap != null && !hashMap.isEmpty()) {
                for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            buildUpon.appendQueryParameter("kpgt", C1150d.m19736a(jSONObject.toString()));
            return contentResolver.getType(buildUpon.build());
        } catch (Throwable th) {
            C1037c.m20337g("ShareProcessManager", "callUriToDownloadProvider error:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static JSONObject m19533a(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            } catch (Throwable th) {
                C1037c.m20337g("ShareProcessManager", "mapToJSONObject error:" + th.getMessage());
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m19538a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            C1037c.m20337g("ShareProcessManager", "deletFileIfUninstall failed ,context is null or pkgname is empty");
            return;
        }
        try {
            if (C1180a.m19487c(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                File b = m19528b(str);
                if (b.exists()) {
                    b.delete();
                } else {
                    C1037c.m20344c("ShareProcessManager", "not found file in sdcard,filepath:" + b.getAbsolutePath());
                }
            } else {
                C1037c.m20344c("ShareProcessManager", "no write sdcard permission when deletFileIfUninstall");
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private boolean m19534a(String str, ComponentInfo componentInfo) {
        if (componentInfo == null || !(componentInfo instanceof ProviderInfo)) {
            return false;
        }
        ProviderInfo providerInfo = (ProviderInfo) componentInfo;
        C1037c.m20348a("ShareProcessManager", "scan exported:" + providerInfo.exported + ",enable:" + providerInfo.enabled + ",authority:" + providerInfo.authority + ",process:" + providerInfo.processName);
        if (providerInfo.exported && providerInfo.enabled && !TextUtils.isEmpty(providerInfo.authority)) {
            if (TextUtils.equals(str + ".DownloadProvider", providerInfo.authority)) {
                return true;
            }
        }
        C1037c.m20344c("ShareProcessManager", "downloadprovider config error,exported:" + providerInfo.exported + ",enable:" + providerInfo.enabled + ",authority:" + providerInfo.authority + ",process:" + providerInfo.processName);
        return false;
    }

    /* renamed from: b */
    private C1179a m19529b(Context context, String str) {
        C1179a aVar;
        try {
            String a = m19537a(context, str, "asai", null);
            C1037c.m20344c("ShareProcessManager", "get type from:" + str + ",info:" + a);
            if (a != null) {
                if (TextUtils.isEmpty(a) || a.length() <= 10) {
                    C1037c.m20344c("ShareProcessManager", "is not shareprocessbean info");
                    return null;
                }
                String b = C1150d.m19727b(a);
                if (TextUtils.isEmpty(b)) {
                    C1037c.m20344c("ShareProcessManager", "decrypt error");
                    return null;
                }
                C1037c.m20344c("ShareProcessManager", "parse success:" + b);
                aVar = m19536a(b);
            } else if (!m19522f(context)) {
                return null;
            } else {
                aVar = m19525c(context, str);
            }
            return aVar;
        } catch (Throwable th) {
            C1037c.m20336h("ShareProcessManager", "scanShareProcessBean error:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public static C1177a m19532b() {
        if (f6098k == null) {
            synchronized (f6095f) {
                if (f6098k == null) {
                    f6098k = new C1177a();
                }
            }
        }
        return f6098k;
    }

    /* renamed from: b */
    private static File m19528b(String str) {
        String d = C1189g.m19415d(str);
        if (!TextUtils.isEmpty(d)) {
            str = d;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        return new File(externalStorageDirectory, f6094b + str);
    }

    /* renamed from: c */
    private C1179a m19525c(Context context, String str) {
        String str2;
        String str3;
        StringBuilder sb;
        String str4;
        if (JConstants.isAndroidQ(context, false, "do not get share info from SD")) {
            return null;
        }
        if (C1180a.m19487c(context, "android.permission.READ_EXTERNAL_STORAGE")) {
            File b = m19528b(str);
            String d = C1184c.m19447d(b);
            if (TextUtils.isEmpty(d)) {
                C1037c.m20344c("ShareProcessManager", "read info is empty from :" + b.getAbsolutePath());
                return null;
            }
            C1179a a = m19536a(C1150d.m19727b(d));
            if (a == null) {
                str3 = "ShareProcessManager";
                sb = new StringBuilder();
                str4 = "parse share process bean with target app:";
            } else if (!C1180a.m19477h(context, a.f6111e)) {
                C1037c.m20344c("ShareProcessManager", "found target app is uninsatll when scan sdcard,pkgname:" + a.f6111e);
                m19538a(context, a.f6111e);
                return null;
            } else if (m19535a(a.f6111e, context) != null) {
                C1037c.m20344c("ShareProcessManager", "get share bean info from sdcard:" + a.toString());
                return a;
            } else {
                str3 = "ShareProcessManager";
                sb = new StringBuilder();
                str4 = "not config DownloadActivity in target app:";
            }
            sb.append(str4);
            sb.append(str);
            str2 = sb.toString();
        } else {
            str3 = "ShareProcessManager";
            str2 = "no read sdcard permission";
        }
        C1037c.m20344c(str3, str2);
        return null;
    }

    /* renamed from: c */
    private static String m19527c() {
        return "cn.jpush.android.intent.DaemonService";
    }

    /* renamed from: c */
    private Set<C1179a> m19526c(Context context) {
        int i;
        List<ResolveInfo> queryIntentServices;
        HashSet hashSet = new HashSet();
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent();
            intent.setAction(m19527c());
            queryIntentServices = packageManager.queryIntentServices(intent, 0);
        } catch (Throwable th) {
            C1037c.m20337g("ShareProcessManager", "scanOtherApp error:" + th.getMessage());
        }
        if (!(queryIntentServices == null || queryIntentServices.size() == 0)) {
            List<String> arrayList = new ArrayList();
            for (i = 0; i < queryIntentServices.size(); i++) {
                ServiceInfo serviceInfo = queryIntentServices.get(i).serviceInfo;
                String str = serviceInfo.name;
                String str2 = serviceInfo.packageName;
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !context.getPackageName().equals(str2) && m19534a(str2, C1180a.m19491b(context, str2, DownloadProvider.class))) {
                    arrayList.add(str2);
                }
            }
            C1037c.m20344c("ShareProcessManager", "valid size:" + arrayList.size());
            Object a = C1102e.m19972a(context, "filter_pkg_list", arrayList);
            if (a instanceof List) {
                arrayList = (List) a;
            }
            C1037c.m20344c("ShareProcessManager", "valid end size:" + arrayList.size());
            for (String str3 : arrayList) {
                C1179a b = m19529b(context, str3);
                C1037c.m20344c("ShareProcessManager", "scan share bean from:" + str3);
                if (b != null) {
                    hashSet.add(b);
                }
            }
            C1037c.m20344c("ShareProcessManager", "end share bean list size:" + hashSet.size());
            return hashSet;
        }
        C1037c.m20344c("ShareProcessManager", "query service size is empty");
        return hashSet;
    }

    /* renamed from: d */
    private void m19524d(Context context) {
        try {
            if (!JConstants.isAndroidQ(context, false, "do not save ShareInfo to SD")) {
                if (C1180a.m19487c(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    File b = m19528b(context.getPackageName());
                    if (m19522f(context)) {
                        String e = m19523e(context);
                        C1037c.m20344c("ShareProcessManager", "save info to sdcard:" + b.getAbsolutePath());
                        if (!TextUtils.isEmpty(e) && e.length() > 10) {
                            C1184c.m19458a(b);
                            C1184c.m19450b(b, e);
                        }
                    } else {
                        C1184c.m19458a(b);
                    }
                } else {
                    C1037c.m20344c("ShareProcessManager", "no write sdcard permission");
                }
            }
        } catch (Throwable th) {
            C1037c.m20337g("ShareProcessManager", "saveShareInfoToSdCard failed:" + th.getMessage());
        }
    }

    /* renamed from: e */
    private static String m19523e(Context context) {
        if (context == null) {
            return "-1";
        }
        if (!m19521g(context) || C1170a.m19580m(context) != 0) {
            C1037c.m20344c("ShareProcessManager", "[getTypeJson]share process is close by action");
            return "-4";
        } else if (!C1029c.m20392a().m20391a(context)) {
            C1037c.m20344c("ShareProcessManager", "getAttachJson,is not support jpush or jmessage ");
            return "-7";
        } else {
            int k = C1170a.m19582k(context);
            if (k < 0) {
                C1037c.m20344c("ShareProcessManager", "[getTypeJson]idc<0,need login to get it");
                return "-3";
            }
            long f = C1170a.m19587f(context);
            if (f <= 0) {
                C1037c.m20344c("ShareProcessManager", "[getTypeJson]uid<=0,need login to get it");
                return "-2";
            }
            Map map = (Map) C1170a.m19583j(context);
            long j = -1;
            String str = "";
            if (map != null) {
                str = (String) map.get("uuid");
                j = ((Long) map.get("ct")).longValue();
            }
            String e = C1170a.m19588e(context);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("u", f);
                jSONObject.put("p", C1170a.m19584i(context));
                jSONObject.put("ud", str);
                jSONObject.put("ak", e);
                jSONObject.put("idc", k);
                jSONObject.put("pn", context.getPackageName());
                jSONObject.put("sv", C0909a.f5193c);
                jSONObject.put("uct", j);
                jSONObject.put("di", C1148b.m19761a(context));
                return C1150d.m19736a(jSONObject.toString());
            } catch (JSONException unused) {
                C1037c.m20344c("ShareProcessManager", "[getTypeJson] to json error");
                return C0909a.f5192b;
            }
        }
    }

    /* renamed from: f */
    private static boolean m19522f(Context context) {
        Boolean bool = f6097i;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            String str = Build.MANUFACTURER;
            String lowerCase = "Xiaomi".toLowerCase();
            if (!TextUtils.isEmpty(str) && TextUtils.equals(lowerCase, str.toLowerCase())) {
                C1037c.m20344c("ShareProcessManager", "xiaomi not use activity and sdcard");
                f6097i = false;
                return f6097i.booleanValue();
            }
        } catch (Throwable th) {
            C1037c.m20337g("ShareProcessManager", "get MANUFACTURER failed - error:" + th.getMessage());
        }
        f6097i = m19535a(context.getPackageName(), context) != null;
        return f6097i.booleanValue();
    }

    /* renamed from: g */
    private static boolean m19521g(Context context) {
        Boolean bool = f6096g;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            C1037c.m20337g("ShareProcessManager", "context is null");
            return true;
        }
        try {
            ProviderInfo b = C1180a.m19491b(context, context.getPackageName(), DownloadProvider.class);
            if (b == null) {
                C1037c.m20344c("ShareProcessManager", "not found download provider in manifest");
                f6096g = false;
                return f6096g.booleanValue();
            }
            if (((ComponentInfo) b).enabled && ((ComponentInfo) b).exported && !TextUtils.isEmpty(b.authority)) {
                Intent intent = new Intent();
                intent.setPackage(context.getPackageName());
                intent.setAction("cn.jiguang.android.share.close");
                List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                f6096g = queryIntentServices == null || queryIntentServices.isEmpty();
                return f6096g.booleanValue();
            }
            C1037c.m20344c("ShareProcessManager", "download provider config error,enable" + ((ComponentInfo) b).enabled + ",exported:" + ((ComponentInfo) b).exported + ",authority:" + b.authority);
            f6096g = false;
            return f6096g.booleanValue();
        } catch (Throwable th) {
            C1037c.m20344c("ShareProcessManager", "Get isShareProcessModeOpen error#:" + th.getMessage());
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00cd A[Catch: Throwable -> 0x02d2, TryCatch #1 {Throwable -> 0x02d2, blocks: (B:3:0x0003, B:5:0x000b, B:7:0x0024, B:13:0x0055, B:14:0x0092, B:16:0x009a, B:19:0x00a2, B:20:0x00c7, B:22:0x00cd, B:24:0x00d9, B:26:0x00e1, B:29:0x00f2, B:30:0x00f6, B:32:0x00fc, B:35:0x010b, B:37:0x0121, B:39:0x0127, B:41:0x017d, B:43:0x018b, B:49:0x01a2, B:51:0x01db, B:53:0x01e7, B:54:0x01f4, B:55:0x01f8, B:60:0x023e, B:61:0x0245, B:64:0x0253, B:65:0x0262, B:67:0x026a, B:68:0x027c, B:69:0x027f, B:70:0x0286, B:71:0x02c6), top: B:84:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fc A[Catch: Throwable -> 0x02d2, TRY_LEAVE, TryCatch #1 {Throwable -> 0x02d2, blocks: (B:3:0x0003, B:5:0x000b, B:7:0x0024, B:13:0x0055, B:14:0x0092, B:16:0x009a, B:19:0x00a2, B:20:0x00c7, B:22:0x00cd, B:24:0x00d9, B:26:0x00e1, B:29:0x00f2, B:30:0x00f6, B:32:0x00fc, B:35:0x010b, B:37:0x0121, B:39:0x0127, B:41:0x017d, B:43:0x018b, B:49:0x01a2, B:51:0x01db, B:53:0x01e7, B:54:0x01f4, B:55:0x01f8, B:60:0x023e, B:61:0x0245, B:64:0x0253, B:65:0x0262, B:67:0x026a, B:68:0x027c, B:69:0x027f, B:70:0x0286, B:71:0x02c6), top: B:84:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010b A[Catch: Throwable -> 0x02d2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Throwable -> 0x02d2, blocks: (B:3:0x0003, B:5:0x000b, B:7:0x0024, B:13:0x0055, B:14:0x0092, B:16:0x009a, B:19:0x00a2, B:20:0x00c7, B:22:0x00cd, B:24:0x00d9, B:26:0x00e1, B:29:0x00f2, B:30:0x00f6, B:32:0x00fc, B:35:0x010b, B:37:0x0121, B:39:0x0127, B:41:0x017d, B:43:0x018b, B:49:0x01a2, B:51:0x01db, B:53:0x01e7, B:54:0x01f4, B:55:0x01f8, B:60:0x023e, B:61:0x0245, B:64:0x0253, B:65:0x0262, B:67:0x026a, B:68:0x027c, B:69:0x027f, B:70:0x0286, B:71:0x02c6), top: B:84:0x0003 }] */
    @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo19294a() {
        /*
            Method dump skipped, instructions count: 764
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p115e.C1177a.mo19294a():void");
    }

    /* renamed from: a */
    public synchronized void m19545a(Context context) {
        if (m19521g(context) && C1054b.m20238c(context) == 0) {
            if (!C1029c.m20392a().m20391a(context)) {
                C1037c.m20344c("ShareProcessManager", "is not support jpush or jmessage ");
                return;
            }
            Object a = C1102e.m19972a(context, "getwakeenable", null);
            if ((a instanceof Boolean) && !((Boolean) a).booleanValue()) {
                C1037c.m20344c("ShareProcessManager", "wake disable,not scan share app");
                return;
            } else if (this.f6103j) {
                C1037c.m20344c("ShareProcessManager", "isAttaching");
                return;
            } else {
                this.f6099a = context;
                this.f6103j = true;
                C1037c.m20344c("ShareProcessManager", "scanOtherApp...");
                this.f6100c = 0;
                C1054b.m20237c(this, new int[0]);
                return;
            }
        }
        C1037c.m20344c("ShareProcessManager", "share process is close by action");
        m19538a(context, context.getPackageName());
    }

    /* renamed from: a */
    public void m19544a(Context context, int i) {
        C1037c.m20344c("ShareProcessManager", "requestTimeOut,cmd:" + i + ",isAttaching:" + this.f6103j);
        if (i == 30 && !this.f6103j) {
            this.f6100c++;
            C1037c.m20344c("ShareProcessManager", "attachTimeoutTimes:" + this.f6100c + ",requestUIDS:" + this.f6101d + ",shareProcessUUID:" + this.f6102e);
            if (this.f6100c > 2) {
                C1037c.m20344c("ShareProcessManager", "attach too many times by once scan");
                return;
            }
            long[] jArr = this.f6101d;
            if (jArr != null && jArr.length > 0 && !TextUtils.isEmpty(this.f6102e)) {
                C1037c.m20344c("ShareProcessManager", "will retry attach");
                C1054b.m20248a(context, JConstants.SDK_TYPE, 30, 0, C1112j.m19885b(), 0L, C1120b.m19851a(C1170a.m19587f(context), this.f6102e, this.f6101d));
            }
        }
    }

    /* renamed from: a */
    public void m19543a(Context context, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(SocialConstants.TYPE_REQUEST);
        sb.append(i == 0 ? "success" : "failed");
        sb.append(",cmd:");
        sb.append(i2);
        sb.append(",code:");
        sb.append(i);
        C1037c.m20344c("ShareProcessManager", sb.toString());
        if (i2 == 30 && i == 0) {
            this.f6100c = 0;
        }
    }

    /* renamed from: a */
    public void m19542a(Context context, long j) {
        try {
            if (TextUtils.isEmpty(this.f6102e)) {
                C1037c.m20344c("ShareProcessManager", "dettachUid error,shareUUID is empty");
                return;
            }
            C1037c.m20344c("ShareProcessManager", "dettach uid:" + j);
            C1054b.m20248a(context, JConstants.SDK_TYPE, 32, 0, C1112j.m19885b(), 0L, C1120b.m19847a(this.f6102e, new long[]{j}));
        } catch (Throwable th) {
            C1037c.m20344c("ShareProcessManager", "dettach uid error:" + th.getMessage());
        }
    }

    /* renamed from: a */
    public void m19541a(Context context, long j, byte[] bArr) {
        String str;
        String str2;
        long j2;
        if (j != 0 && bArr != null) {
            try {
                Pair<C1121c, ByteBuffer> a = C1119a.m19857a(context, bArr, "");
                if (a != null && ((C1121c) a.first).f5892c == 3) {
                    ByteBuffer byteBuffer = (ByteBuffer) a.second;
                    byteBuffer.get();
                    long j3 = byteBuffer.getLong();
                    String a2 = C1120b.m19846a(byteBuffer);
                    if (TextUtils.isEmpty(a2)) {
                        C1037c.m20337g("ShareProcessManager", "msgContent is empty");
                        return;
                    }
                    LineNumberReader lineNumberReader = new LineNumberReader(new StringReader(a2));
                    String readLine = lineNumberReader.readLine();
                    if (TextUtils.isEmpty(readLine)) {
                        C1037c.m20335i("ShareProcessManager", "appid is empty");
                        return;
                    }
                    String readLine2 = lineNumberReader.readLine();
                    if (TextUtils.isEmpty(readLine2)) {
                        C1037c.m20335i("ShareProcessManager", "senderId is empty");
                        return;
                    }
                    if (m19521g(context) && C1054b.m20238c(context) == 0) {
                        if (!C1180a.m19477h(context, readLine)) {
                            m19542a(context, ((C1121c) a.first).f5896g);
                            C1037c.m20344c("ShareProcessManager", "app not installed:" + readLine);
                            m19538a(context, readLine);
                            return;
                        }
                        String encodeToString = Base64.encodeToString(bArr, 10);
                        Long valueOf = Long.valueOf(((C1121c) a.first).f5894e);
                        HashMap<String, String> hashMap = new HashMap<>();
                        hashMap.put("ktm", encodeToString);
                        hashMap.put("ktp", C1150d.m19738a(C1170a.m19587f(context)));
                        hashMap.put("ktma", readLine2);
                        hashMap.put("mtmmi", j3 + "");
                        hashMap.put("ktmfp", context.getPackageName());
                        hashMap.put("ktmr", valueOf + "");
                        C1037c.m20344c("ShareProcessManager", "dispatch share msg,appkey:" + readLine2 + ",msgid:" + j3 + ",rid:" + valueOf);
                        String a3 = m19537a(context, readLine, "asm", hashMap);
                        StringBuilder sb = new StringBuilder();
                        sb.append("dispatch result:");
                        sb.append(a3);
                        C1037c.m20344c("ShareProcessManager", sb.toString());
                        if (TextUtils.isEmpty(a3)) {
                            if (!m19522f(context)) {
                                C1037c.m20344c("ShareProcessManager", "app can not use downloadActivity dispatch msg");
                                j2 = ((C1121c) a.first).f5896g;
                            } else if (C1054b.f5641a || !JConstants.isAndroidQ(context, false, "do not startActivity in BackGround")) {
                                ActivityInfo a4 = m19535a(readLine, context);
                                if (a4 != null) {
                                    C1037c.m20344c("ShareProcessManager", "will try use downloadActivity");
                                    JSONObject a5 = m19533a(hashMap);
                                    Intent intent = new Intent("asm");
                                    intent.setComponent(new ComponentName(a4.packageName, a4.name));
                                    intent.setFlags(268435456);
                                    intent.addCategory(readLine);
                                    intent.putExtra("data", a5.toString());
                                    context.startActivity(intent);
                                    lineNumberReader.close();
                                    return;
                                }
                                j2 = ((C1121c) a.first).f5896g;
                            } else {
                                this.f6104l = true;
                                m19542a(context, C1170a.m19587f(context));
                                return;
                            }
                            m19542a(context, j2);
                            lineNumberReader.close();
                            return;
                        } else if (a3.equals("-4")) {
                            j2 = ((C1121c) a.first).f5896g;
                            m19542a(context, j2);
                            lineNumberReader.close();
                            return;
                        } else {
                            if (a3.equals("0")) {
                                str = "ShareProcessManager";
                                str2 = "wait the msg reponse";
                            } else {
                                str = "ShareProcessManager";
                                str2 = "provider is :" + a3 + ",app is less than jcore_v125";
                            }
                            C1037c.m20344c(str, str2);
                            lineNumberReader.close();
                            return;
                        }
                    }
                    m19542a(context, C1170a.m19587f(context));
                    C1037c.m20344c("ShareProcessManager", " share process is close,will not dispatch the msg and dettach mine uid");
                    return;
                }
                C1037c.m20344c("ShareProcessManager", "share msg cmd is not 3");
            } catch (Throwable th) {
                C1037c.m20337g("ShareProcessManager", "dispatchMsg error:" + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public void m19539a(Context context, Bundle bundle) {
        String str;
        String str2;
        try {
            C1037c.m20344c("ShareProcessManager", "doMsg");
            if (bundle != null) {
                String string = bundle.getString("data");
                if (!TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    C1037c.m20344c("ShareProcessManager", "doMsg json:" + jSONObject.toString());
                    String optString = jSONObject.optString("ktm");
                    String optString2 = jSONObject.optString("ktp");
                    String optString3 = jSONObject.optString("mtmmi");
                    String optString4 = jSONObject.optString("ktmfp");
                    String optString5 = jSONObject.optString("ktma");
                    String optString6 = jSONObject.optString("ktmr");
                    if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString3) && !TextUtils.isEmpty(optString4) && !TextUtils.isEmpty(optString5)) {
                        HashMap<String, String> hashMap = new HashMap<>();
                        hashMap.put("mtmmi", optString3);
                        hashMap.put("ktmfp", optString4);
                        hashMap.put("ktma", optString5);
                        hashMap.put("ktmr", optString6);
                        Pair<C1121c, ByteBuffer> a = C1119a.m19857a(context, Base64.decode(optString, 10), optString2);
                        if (a != null) {
                            hashMap.put("ktmu", ((C1121c) a.first).f5896g + "");
                            if (m19521g(context) && C1054b.m20238c(context) == 0) {
                                if (((C1121c) a.first).f5896g != C1170a.m19587f(context)) {
                                    C1037c.m20344c("ShareProcessManager", "this msg uid is :" + ((C1121c) a.first).f5896g + ",is not this app msg");
                                    str = "asmrc";
                                    str2 = "1";
                                    hashMap.put(str, str2);
                                } else {
                                    hashMap.put("asmrc", "0");
                                    C1099b.m19994a().m19990a(context, (C1121c) a.first, (ByteBuffer) a.second);
                                }
                            }
                            C1037c.m20344c("ShareProcessManager", "share process is closed");
                            str = "asmrc";
                            str2 = "3";
                            hashMap.put(str, str2);
                        }
                        m19537a(context, optString4, "asmr", hashMap);
                    }
                }
            }
        } catch (Throwable th) {
            C1037c.m20344c("ShareProcessManager", "doMsg error:" + th.getMessage());
        }
    }

    /* renamed from: b */
    public void m19531b(Context context) {
        if (this.f6104l) {
            this.f6104l = false;
            if (C1106h.m19962a().m19940d()) {
                C1037c.m20344c("ShareProcessManager", "attach mine while app in foreground from background");
                C1054b.m20248a(context, JConstants.SDK_TYPE, 30, 0, C1112j.m19885b(), 0L, C1120b.m19851a(C1170a.m19587f(context), this.f6102e, new long[]{C1170a.m19587f(context)}));
            }
        }
    }

    /* renamed from: b */
    public void m19530b(Context context, Bundle bundle) {
        try {
            String string = bundle.getString("data");
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                String optString = jSONObject.optString("mtmmi");
                String optString2 = jSONObject.optString("ktmfp");
                String optString3 = jSONObject.optString("ktma");
                String optString4 = jSONObject.optString("ktmr");
                String optString5 = jSONObject.optString("ktmu");
                String optString6 = jSONObject.optString("asmrc", "0");
                C1037c.m20344c("ShareProcessManager", "msg response,msgId:" + optString + ",fromPkg:" + optString2 + ",appKey:" + optString3 + ",rid:" + optString4 + ",uid:" + optString5 + ",responseCode:" + optString6);
                if (optString6.equals("0") && !TextUtils.isEmpty(optString5) && !TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString3) && !TextUtils.isEmpty(optString4)) {
                    C1037c.m20344c("ShareProcessManager", "response success,will send msg response to server");
                    C1054b.m20240b(context, JConstants.SDK_TYPE, 4, 2, C1112j.m19885b(), Long.parseLong(optString5), C1120b.m19855a(0, (byte) 0, Long.parseLong(optString), optString3));
                } else if (optString6.equals("1") && !TextUtils.isEmpty(optString5)) {
                    m19542a(context, Long.parseLong(optString5));
                } else if (!optString6.equals("3") || TextUtils.isEmpty(optString5)) {
                    C1037c.m20344c("ShareProcessManager", "invalid msg response");
                } else {
                    m19542a(context, Long.parseLong(optString5));
                    m19538a(context, optString2);
                }
            }
        } catch (Throwable th) {
            C1037c.m20337g("ShareProcessManager", "doMsgResponse failed:" + th.getMessage());
        }
    }
}
