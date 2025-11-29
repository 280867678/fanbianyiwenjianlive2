package com.huawei.hms.aaid.p311e;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.huawei.agconnect.p300a.AbstractC3177a;
import com.huawei.hms.p312b.HwBuildEx;
import com.huawei.hms.p312b.SystemUtils;
import com.huawei.hms.p321f.AaidUtils;
import com.huawei.hms.p321f.CommFun;
import com.huawei.hms.p321f.HttpClient;
import com.huawei.hms.p321f.PushPreferences;
import com.huawei.hms.p321f.QueryGrs;
import com.huawei.hms.p321f.SHACoder;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.p331i.PackageManagerHelper;
import com.huawei.hms.support.p344d.HMSLog;
import com.tencent.connect.common.Constants;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.aaid.e.a */
/* loaded from: classes.dex */
public class ReportAaidToken {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.huawei.hms.aaid.e.a$1] */
    /* renamed from: a */
    public static void m9301a(final Context context, final String str) {
        new Thread() { // from class: com.huawei.hms.aaid.e.a.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (!CommFun.m8975a()) {
                    HMSLog.m7979a("ReportAaidToken", "Not HW Phone.");
                } else if (!ReportAaidToken.m9298b(context)) {
                    String c = AaidUtils.m8978c(context);
                    if (TextUtils.isEmpty(c)) {
                        HMSLog.m7976c("ReportAaidToken", "AAID is empty.");
                    } else if (!ReportAaidToken.m9294d(context, c, str)) {
                        HMSLog.m7979a("ReportAaidToken", "This time need not report.");
                    } else {
                        String a = QueryGrs.m8996a(context);
                        if (!TextUtils.isEmpty(a)) {
                            String c2 = ReportAaidToken.m9295c(context, c, str);
                            Context context2 = context;
                            ReportAaidToken.m9296b(context, HttpClient.m9000a(context2, a + "/rest/appdata/v1/aaid/report", c2, (Map<String, String>) null), c, str);
                        }
                    }
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static String m9295c(Context context, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("timezone", TimeZone.getDefault().getID());
            jSONObject2.put("country", SystemUtils.m9281b());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("agent_version", new PackageManagerHelper(context).m8245c("com.huawei.android.pushagent"));
            jSONObject3.put("hms_version", String.valueOf(C3419n.m8219b(context)));
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("dev_type", EnumC3228a.MOBILE.m9293a());
            jSONObject4.put("dev_sub_type", "phone");
            jSONObject4.put("os_type", EnumC3229b.ANDROID.m9292a());
            jSONObject4.put("os_version", String.valueOf(HwBuildEx.C3230a.f15394a));
            jSONObject.put("id", UUID.randomUUID().toString());
            jSONObject.put("global", jSONObject2);
            jSONObject.put("push_agent", jSONObject3);
            jSONObject.put("hardware", jSONObject4);
            jSONObject.put("aaid", str);
            jSONObject.put(JThirdPlatFormInterface.KEY_TOKEN, str2);
            jSONObject.put("app_id", AbstractC3177a.m9483a(context).mo9478a("client/app_id"));
            jSONObject.put("region", AbstractC3177a.m9483a(context).mo9478a("region"));
            return jSONObject.toString();
        } catch (JSONException unused) {
            HMSLog.m7975d("ReportAaidToken", "Catch JSONException.");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m9298b(Context context) {
        int b = new PackageManagerHelper(context).m8246b("com.huawei.android.pushagent");
        HMSLog.m7979a("ReportAaidToken", "NC version code: " + b);
        return (90101400 <= b && b < 100000000) || b >= 100001301;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static boolean m9294d(Context context, String str, String str2) {
        PushPreferences pVar = new PushPreferences(context, "push_client_self_info");
        if (!pVar.m8966c("reportAaidAndToken")) {
            HMSLog.m7979a("ReportAaidToken", "It hasn't been reported, this time needs report.");
            return true;
        }
        String b = pVar.m8967b("reportAaidAndToken");
        if (TextUtils.isEmpty(b)) {
            HMSLog.m7975d("ReportAaidToken", "It has been reported, but sp file is empty, this time needs report.");
            return true;
        }
        return !b.equals(SHACoder.m8965a(str2 + str, "SHA-256"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m9296b(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            HMSLog.m7975d("ReportAaidToken", "Https response is empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("ret", 256);
            if (optInt == 0) {
                boolean a = new PushPreferences(context, "push_client_self_info").m8968a("reportAaidAndToken", SHACoder.m8965a(str3 + str2, "SHA-256"));
                StringBuilder sb = new StringBuilder();
                sb.append("Report success ");
                sb.append(a ? "and save success." : "but save failure.");
                HMSLog.m7979a("ReportAaidToken", sb.toString());
                return;
            }
            HMSLog.m7975d("ReportAaidToken", "Https response body's ret code: " + optInt + ", error message: " + jSONObject.optInt("msg"));
        } catch (JSONException unused) {
            HMSLog.m7975d("ReportAaidToken", "Has JSONException.");
        } catch (Exception unused2) {
            HMSLog.m7975d("ReportAaidToken", "Exception occur.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReportAaidToken.java */
    /* renamed from: com.huawei.hms.aaid.e.a$a */
    /* loaded from: classes.dex */
    public enum EnumC3228a {
        MOBILE("1"),
        PC("2"),
        TABLET("3"),
        TV("4"),
        SOUNDBOX("5"),
        GLASS(Constants.VIA_SHARE_TYPE_INFO),
        WATCH("7"),
        VEHICLE(Constants.VIA_SHARE_TYPE_PUBLISHVIDEO),
        OFFICE_DEVICE("9"),
        IOT_DEVICES(Constants.VIA_REPORT_TYPE_SHARE_TO_QQ),
        HEALTHY(Constants.VIA_REPORT_TYPE_SHARE_TO_QZONE),
        ENTERTAINMENT(Constants.VIA_REPORT_TYPE_SET_AVATAR),
        TRANSPORT_DEVICES(Constants.VIA_REPORT_TYPE_JOININ_GROUP);
        

        /* renamed from: n */
        private String f15383n;

        EnumC3228a(String str) {
            this.f15383n = str;
        }

        /* renamed from: a */
        public String m9293a() {
            return this.f15383n;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReportAaidToken.java */
    /* renamed from: com.huawei.hms.aaid.e.a$b */
    /* loaded from: classes.dex */
    public enum EnumC3229b {
        IOS("ios"),
        ANDROID("android"),
        HARMONY("harmony"),
        WINDOWS("windows"),
        EMBED("embed"),
        OTHERS("others");
        

        /* renamed from: g */
        private String f15391g;

        EnumC3229b(String str) {
            this.f15391g = str;
        }

        /* renamed from: a */
        public String m9292a() {
            return this.f15391g;
        }
    }
}
