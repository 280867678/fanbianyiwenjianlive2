package com.umeng.analytics.process;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.InternalConfig;
import com.umeng.analytics.pro.DefconProcesser;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class UMProcessDBDatasSender implements UMLogDataProtocol {

    /* renamed from: a */
    public static UMProcessDBDatasSender f34265a;

    /* renamed from: b */
    public static ScheduledThreadPoolExecutor f34266b = new ScheduledThreadPoolExecutor(1);

    /* renamed from: c */
    public FileLockUtil f34267c = new FileLockUtil();

    /* renamed from: d */
    public Context f34268d;

    /* renamed from: e */
    public List<Integer> f34269e;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ConstructMessageCallback implements FileLockCallback {
        public ConstructMessageCallback() {
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        /* renamed from: a */
        public boolean mo6341a(File file, int i) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        /* renamed from: a */
        public boolean mo6340a(String str) {
            JSONObject a;
            UMProcessDBDatasSender uMProcessDBDatasSender = UMProcessDBDatasSender.this;
            JSONObject a2 = uMProcessDBDatasSender.mo7020a(UMEnvelopeBuild.m7096d(uMProcessDBDatasSender.f34268d));
            if (a2 != null && a2.length() >= 1) {
                JSONObject jSONObject = (JSONObject) a2.opt(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                JSONObject jSONObject2 = (JSONObject) a2.opt("content");
                if (!(UMProcessDBDatasSender.this.f34268d == null || jSONObject == null || jSONObject2 == null || (a = UMEnvelopeBuild.m7099a(UMProcessDBDatasSender.this.f34268d, jSONObject, jSONObject2)) == null)) {
                    UMProcessDBDatasSender.this.mo7019a(a);
                }
            }
            return true;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        /* renamed from: a */
        public boolean mo6339a(String str, Object obj) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ReplaceCallback implements FileLockCallback {
        public ReplaceCallback() {
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        /* renamed from: a */
        public boolean mo6341a(File file, int i) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        /* renamed from: a */
        public boolean mo6340a(String str) {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (str.startsWith("ua_")) {
                str = str.replaceFirst("ua_", "");
            }
            UMProcessDBHelper.m7163a(UMProcessDBDatasSender.this.f34268d).m7158a(str.replace(".db", ""), null, null);
            return true;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        /* renamed from: a */
        public boolean mo6339a(String str, Object obj) {
            return false;
        }
    }

    /* renamed from: b */
    public final int m7168b() {
        int a = DefconProcesser.m7242a().m7241a(this.f34268d);
        if (a != 0) {
            try {
                DBFileTraversalUtil.m7172a(UMProcessDBCreater.m7148a(this.f34268d), new ReplaceCallback(), null);
            } catch (Exception unused) {
            }
            UMProcessDBHelper.m7163a(this.f34268d).m7158a("_main_", null, null);
        }
        return a;
    }

    /* renamed from: c */
    public final JSONObject m7167c() {
        JSONObject jSONObject = null;
        try {
            if (this.f34269e == null) {
                this.f34269e = new ArrayList();
            }
            jSONObject = UMProcessDBHelper.m7163a(this.f34268d).m7164a(UMEnvelopeBuild.m7096d(this.f34268d) - 2000, this.f34269e);
            SharedPreferences a = PreferenceWrapper.m6519a(this.f34268d);
            if (a != null) {
                String string = a.getString("userlevel", "");
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put("userlevel", string);
                }
            }
            String[] a2 = InternalConfig.m7367a(this.f34268d);
            if (a2 != null && !TextUtils.isEmpty(a2[0]) && !TextUtils.isEmpty(a2[1])) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("provider", a2[0]);
                jSONObject2.put("puid", a2[1]);
                if (jSONObject2.length() > 0) {
                    jSONObject.put("active_user", jSONObject2);
                }
            }
            if (ABTest.m6489a(this.f34268d).m6482d()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(ABTest.m6489a(this.f34268d).m6486b(), ABTest.m6489a(this.f34268d).m6490a());
                jSONObject.put("group_info", jSONObject3);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: d */
    public final JSONObject m7166d() {
        String str;
        JSONObject a;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!(AnalyticsConfig.f34016b == null || AnalyticsConfig.f34017c == null)) {
                jSONObject.put("wrapper_version", AnalyticsConfig.f34017c);
                jSONObject.put("wrapper_type", AnalyticsConfig.f34016b);
            }
            jSONObject.put("vertical_type", AnalyticsConfig.m7388b(this.f34268d));
            jSONObject.put("sdk_version", "8.1.3");
            String str2 = "";
            if (this.f34269e.size() <= 0 || (a = UMProcessDBHelper.m7163a(this.f34268d).m7160a(this.f34269e.get(0))) == null) {
                str = str2;
            } else {
                str2 = a.optString("__av");
                str = a.optString("__vc");
            }
            if (TextUtils.isEmpty(str2)) {
                jSONObject.put("app_version", UMUtils.m6327b(this.f34268d));
            } else {
                jSONObject.put("app_version", str2);
            }
            if (TextUtils.isEmpty(str)) {
                jSONObject.put("version_code", UMUtils.m6331a(this.f34268d));
            } else {
                jSONObject.put("version_code", str);
            }
            String a2 = HelperUtils.m6639a(AnalyticsConfig.m7389a(this.f34268d));
            if (!TextUtils.isEmpty(a2)) {
                jSONObject.put("secret", a2);
            }
            String a3 = UMEnvelopeBuild.m7100a(this.f34268d, "pr_ve", (String) null);
            SharedPreferences a4 = PreferenceWrapper.m6519a(this.f34268d);
            jSONObject.put("$pr_ve", UMEnvelopeBuild.m7100a(this.f34268d, "pr_ve", (String) null));
            jSONObject.put("$ud_da", UMEnvelopeBuild.m7100a(this.f34268d, "ud_da", (String) null));
            jSONObject.put("pro_ver", "1.0.0");
            if (TextUtils.isEmpty(a3)) {
                jSONObject.put("$pr_ve", a4.getString("vers_pre_version", "0"));
                jSONObject.put("$ud_da", a4.getString("vers_date", new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()))));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static UMProcessDBDatasSender m7170a(Context context) {
        if (f34265a == null) {
            synchronized (UMProcessDBDatasSender.class) {
                if (f34265a == null) {
                    f34265a = new UMProcessDBDatasSender();
                }
            }
        }
        UMProcessDBDatasSender uMProcessDBDatasSender = f34265a;
        uMProcessDBDatasSender.f34268d = context;
        return uMProcessDBDatasSender;
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public void mo7018a(Object obj, int i) {
        if (UMGlobalContext.m6794b().m6793b(this.f34268d)) {
            switch (i) {
                case 36945:
                    f34266b.schedule(new Runnable() { // from class: com.umeng.analytics.process.UMProcessDBDatasSender.1
                        @Override // java.lang.Runnable
                        public void run() {
                            UMRTLog.m7104c("MobclickRT", "--->>> call processDBToMain start.");
                            UMProcessDBHelper.m7163a(UMProcessDBDatasSender.this.f34268d).m7154b();
                        }
                    }, 5L, TimeUnit.SECONDS);
                    return;
                case 36946:
                    UMRTLog.m7104c("MobclickRT", "--->>> recv UM_PROCESS_CONSTRUCTMESSAGE msg.");
                    m7171a();
                    return;
                default:
                    return;
            }
        }
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public void mo7019a(Object obj) {
        List<Integer> list;
        JSONObject optJSONObject;
        if (obj != null && (list = this.f34269e) != null && list.size() != 0) {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject.has("analytics") && (optJSONObject = jSONObject.optJSONObject("analytics")) != null && optJSONObject.length() > 0 && optJSONObject.has("ekv")) {
                UMProcessDBHelper.m7163a(this.f34268d).m7155a(this.f34269e);
                this.f34269e.clear();
            }
        }
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public JSONObject mo7020a(long j) {
        int a = DefconProcesser.m7242a().m7241a(this.f34268d);
        JSONObject c = m7167c();
        if (c.length() <= 0) {
            return null;
        }
        JSONObject d = m7166d();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (a == 3) {
                jSONObject2.put("analytics", new JSONObject());
            } else if (c != null && c.length() > 0) {
                jSONObject2.put("analytics", c);
            }
            if (d != null && d.length() > 0) {
                jSONObject.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, d);
            }
            if (jSONObject2.length() > 0) {
                if (jSONObject2.has("analytics")) {
                    JSONObject optJSONObject = jSONObject2.optJSONObject("analytics");
                    if (optJSONObject.length() == 1 && (optJSONObject.optJSONObject("active_user") != null || !TextUtils.isEmpty(optJSONObject.optString("userlevel")))) {
                        return null;
                    }
                    if (optJSONObject.length() == 2 && optJSONObject.optJSONObject("active_user") != null && !TextUtils.isEmpty(optJSONObject.optString("userlevel"))) {
                        return null;
                    }
                }
                jSONObject.put("content", jSONObject2);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    public final void m7171a() {
        if (m7168b() == 0) {
            this.f34267c.m6334a(UMProcessDBCreater.m7145b(this.f34268d, ""), new ConstructMessageCallback());
        }
    }
}
