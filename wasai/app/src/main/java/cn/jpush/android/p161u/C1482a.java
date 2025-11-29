package cn.jpush.android.p161u;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.cache.C1351Sp;
import cn.jpush.android.cache.Key;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p141ad.C1324c;
import cn.jpush.android.p141ad.C1326d;
import cn.jpush.android.p141ad.C1332h;
import cn.jpush.android.p156p.C1406b;
import cn.jpush.android.p165x.C1522a;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.File;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.u.a */
/* loaded from: classes.dex */
public class C1482a {

    /* renamed from: a */
    private static final String f7121a = C1326d.m18600b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 79, 119, 110, Byte.MAX_VALUE, 118, 29, 74, 108, 102, Byte.MAX_VALUE, 126, 94, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 103, 1, 15, 115, 107, 121, Byte.MAX_VALUE, 86, 73, 126, 39, 112, 118, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD});

    /* renamed from: b */
    private static String f7122b = "";

    /* renamed from: c */
    private static List<String> f7123c = new LinkedList();

    /* renamed from: d */
    private static List<String> f7124d = new LinkedList();

    /* renamed from: e */
    private static AtomicBoolean f7125e = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jpush.android.u.a$a */
    /* loaded from: classes.dex */
    public static class C1483a extends AbstractRunnableC1327e {

        /* renamed from: a */
        Context f7126a;

        public C1483a(Context context) {
            this.f7126a = context;
        }

        /* renamed from: a */
        private synchronized void m17798a(Context context) {
            if (context == null) {
                Logger.m18388w("InAppBlackLstConfigHelper", "unexcept error context is null");
            } else if (!m17796b(context)) {
                Logger.m18398d("InAppBlackLstConfigHelper", "need not black config request");
            } else {
                String d = m17794d(this.f7126a);
                if (!TextUtils.isEmpty(d)) {
                    m17797a(context, d);
                }
            }
        }

        /* renamed from: a */
        private void m17797a(Context context, String str) {
            try {
                String b = C1332h.m18584b(str);
                JSONObject jSONObject = new JSONObject(b);
                long optLong = jSONObject.optLong("next_time", 21600L);
                C1482a.m17802b(jSONObject.optString("black_list", ""), jSONObject.optString("white_list", ""));
                C1351Sp.set(context, Key.BlackPagesInternalTime().set(Long.valueOf(optLong)));
                C1351Sp.set(context, Key.BlackPagesLastReqTime().set(Long.valueOf(System.currentTimeMillis())));
                C1482a.m17806a(context, str);
                C1406b.m18214a(context, str);
                C1482a.f7125e.set(true);
                Logger.m18398d("InAppBlackLstConfigHelper", "recv config decData, " + b);
            } catch (JSONException e) {
                Logger.m18388w("InAppBlackLstConfigHelper", "update config data parse json failed, e: " + e.getMessage());
            }
        }

        /* renamed from: b */
        private boolean m17796b(Context context) {
            String str;
            String str2;
            if (JCoreHelper.checkSdkBanned(context).booleanValue()) {
                str = "InAppBlackLstConfigHelper";
                str2 = "sdk is banned not request config";
            } else {
                if (System.currentTimeMillis() - ((Long) C1351Sp.get(context, Key.BlackPagesLastReqTime())).longValue() >= ((Long) C1351Sp.get(context, Key.BlackPagesInternalTime())).longValue() * 1000) {
                    return true;
                }
                str = "InAppBlackLstConfigHelper";
                str2 = "not config request internal time";
            }
            Logger.m18398d(str, str2);
            return false;
        }

        /* renamed from: c */
        private JSONObject m17795c(Context context) {
            try {
                String appKey = JCoreHelper.getAppKey(context);
                if (TextUtils.isEmpty(appKey)) {
                    Logger.m18388w("InAppBlackLstConfigHelper", "request black page list config failed because can't get appKey");
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appkey", appKey);
                jSONObject.put("uid", JCoreHelper.getUid(context));
                jSONObject.put("platform", HmsInstanceId.f15345a);
                return jSONObject;
            } catch (Throwable th) {
                Logger.m18388w("InAppBlackLstConfigHelper", "package app list probe req data failed, " + th.getMessage());
                return null;
            }
        }

        /* renamed from: d */
        private String m17794d(Context context) {
            JSONObject c = m17795c(context);
            if (c == null) {
                Logger.m18388w("InAppBlackLstConfigHelper", "package request data failed.");
                return null;
            }
            String str = C1482a.f7121a;
            String a = C1332h.m18590a(c.toString());
            Logger.m18398d("InAppBlackLstConfigHelper", "url:" + str + ", param json:" + c.toString() + ", encryptStr: " + a);
            String a2 = C1522a.m17632a(context, str, a);
            if (!TextUtils.isEmpty(a2)) {
                return a2;
            }
            Logger.m18398d("InAppBlackLstConfigHelper", "request black pages config failed");
            return null;
        }

        @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
        /* renamed from: a */
        public void mo17533a() {
            m17798a(this.f7126a);
        }
    }

    /* renamed from: a */
    public static void m17806a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            synchronized ("pcf.cat") {
                C1324c.m18614a(new File(context.getFilesDir(), "pcf.cat"), str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m17802b(String str, String str2) {
        f7123c.clear();
        if (!TextUtils.isEmpty(str)) {
            f7123c.addAll(Arrays.asList(str.split(ContainerUtils.FIELD_DELIMITER)));
        }
        f7124d.clear();
        if (!TextUtils.isEmpty(str2)) {
            f7124d.addAll(Arrays.asList(str2.split(ContainerUtils.FIELD_DELIMITER)));
        }
        Logger.m18398d("InAppBlackLstConfigHelper", "blacklist: " + str + ", whitelist: " + str2);
    }

    /* renamed from: b */
    public static boolean m17803b(Context context) {
        m17799e(context);
        return f7125e.get();
    }

    /* renamed from: c */
    public static List<String> m17801c(Context context) {
        if (!f7124d.isEmpty()) {
            return f7124d;
        }
        m17799e(context);
        return f7124d;
    }

    /* renamed from: d */
    public static List<String> m17800d(Context context) {
        if (!f7123c.isEmpty()) {
            return f7123c;
        }
        m17799e(context);
        return f7123c;
    }

    /* renamed from: e */
    private static void m17799e(Context context) {
        if (!f7125e.get()) {
            synchronized ("pcf.cat") {
                File file = new File(context.getFilesDir(), "pcf.cat");
                if (file.exists()) {
                    String str = (String) C1324c.m18615a(file);
                    if (!TextUtils.isEmpty(str)) {
                        String b = C1332h.m18584b(str);
                        Logger.m18398d("InAppBlackLstConfigHelper", "get black list config from cache file: " + b);
                        JSONObject jSONObject = new JSONObject(b);
                        m17802b(jSONObject.optString("black_list", ""), jSONObject.optString("white_list", ""));
                        f7125e.set(true);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m17807a(Context context) {
        JCoreHelper.futureExecutor(context, new C1483a(context));
    }
}
