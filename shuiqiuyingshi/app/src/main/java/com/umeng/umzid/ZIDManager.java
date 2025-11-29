package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.ss.android.download.api.constant.BaseConstants;
import com.umeng.analytics.pro.am;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ZIDManager {
    public static ZIDManager c;

    /* renamed from: a  reason: collision with root package name */
    public boolean f5293a = false;

    /* renamed from: b  reason: collision with root package name */
    public boolean f5294b = false;

    /* loaded from: classes6.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f5295a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ IZIDCompletionCallback f5296b;

        public a(Context context, IZIDCompletionCallback iZIDCompletionCallback) {
            this.f5295a = context;
            this.f5296b = iZIDCompletionCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            String a2 = ZIDManager.a(ZIDManager.this, this.f5295a);
            if (TextUtils.isEmpty(a2)) {
                IZIDCompletionCallback iZIDCompletionCallback = this.f5296b;
                if (iZIDCompletionCallback == null) {
                    return;
                }
                iZIDCompletionCallback.onFailure("1002", "获取zid失败");
                return;
            }
            IZIDCompletionCallback iZIDCompletionCallback2 = this.f5296b;
            if (iZIDCompletionCallback2 == null) {
                return;
            }
            iZIDCompletionCallback2.onSuccess(a2);
        }
    }

    /* loaded from: classes6.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f5297a;

        public b(Context context) {
            this.f5297a = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00b0 A[Catch: all -> 0x0108, TRY_LEAVE, TryCatch #0 {all -> 0x0108, blocks: (B:60:0x001a, B:62:0x0020, B:6:0x0027, B:9:0x0037, B:11:0x003d, B:13:0x0047, B:14:0x004d, B:17:0x005d, B:19:0x0063, B:21:0x006d, B:22:0x0073, B:25:0x008d, B:27:0x0093, B:28:0x0099, B:31:0x00a0, B:33:0x00a6, B:34:0x00aa, B:36:0x00b0, B:38:0x00b5, B:40:0x00c3, B:42:0x00d8, B:44:0x00eb, B:45:0x00ee, B:47:0x00f8, B:48:0x00fb, B:50:0x0105), top: B:59:0x001a }] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00c3 A[Catch: all -> 0x0108, TryCatch #0 {all -> 0x0108, blocks: (B:60:0x001a, B:62:0x0020, B:6:0x0027, B:9:0x0037, B:11:0x003d, B:13:0x0047, B:14:0x004d, B:17:0x005d, B:19:0x0063, B:21:0x006d, B:22:0x0073, B:25:0x008d, B:27:0x0093, B:28:0x0099, B:31:0x00a0, B:33:0x00a6, B:34:0x00aa, B:36:0x00b0, B:38:0x00b5, B:40:0x00c3, B:42:0x00d8, B:44:0x00eb, B:45:0x00ee, B:47:0x00f8, B:48:0x00fb, B:50:0x0105), top: B:59:0x001a }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            SharedPreferences a2;
            String string;
            String str;
            String str2;
            String a3;
            SharedPreferences a4;
            SharedPreferences a5;
            SharedPreferences a6;
            SharedPreferences a7;
            ZIDManager zIDManager = ZIDManager.this;
            Context context = this.f5297a;
            if (zIDManager.f5294b) {
                return;
            }
            zIDManager.f5294b = true;
            JSONObject jSONObject = new JSONObject();
            String str3 = "";
            if (context != null) {
                try {
                    a2 = com.umeng.umzid.a.a(context);
                } catch (Throwable unused) {
                }
                if (a2 != null) {
                    string = a2.getString("zdata", null);
                    String id = Spy.getID();
                    jSONObject.put("zdata", id);
                    jSONObject.put("old_zdata", string);
                    if (context != null || (a7 = com.umeng.umzid.a.a(context)) == null) {
                        str = str3;
                    } else {
                        str = a7.getString("oaid", str3);
                        if (com.umeng.umzid.c.c(str)) {
                            str = com.umeng.umzid.c.a(str);
                        }
                    }
                    String c = com.umeng.umzid.c.c(context);
                    jSONObject.put("old_oaid", str);
                    jSONObject.put("oaid", c);
                    if (context != null || (a6 = com.umeng.umzid.a.a(context)) == null) {
                        str2 = str3;
                    } else {
                        str2 = a6.getString("mac", str3);
                        if (com.umeng.umzid.c.c(str2)) {
                            str2 = com.umeng.umzid.c.a(str2);
                        }
                    }
                    String b2 = com.umeng.umzid.c.b(context);
                    jSONObject.put("mac", b2);
                    jSONObject.put("old_mac", str2);
                    zIDManager.a(context, jSONObject);
                    jSONObject.put("aaid", com.umeng.umzid.c.a(context));
                    jSONObject.put("uabc", (context != null || (a5 = com.umeng.umzid.a.a(context)) == null) ? str3 : a5.getString("uabc", str3));
                    if (context != null && (a4 = com.umeng.umzid.a.a(context)) != null) {
                        str3 = a4.getString("resetToken", str3);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObject.put("resetToken", str3);
                    }
                    a3 = com.umeng.umzid.a.a("https://aaid.umeng.com/api/updateZdata/v3", jSONObject.toString());
                    if (!TextUtils.isEmpty(a3)) {
                        JSONObject jSONObject2 = new JSONObject(a3);
                        if (Boolean.valueOf(jSONObject2.optBoolean("suc")).booleanValue()) {
                            com.umeng.umzid.c.f(context, id);
                            com.umeng.umzid.c.a(context, b2);
                            com.umeng.umzid.c.b(context, c);
                            String optString = jSONObject2.optString("aaid");
                            if (!TextUtils.isEmpty(optString)) {
                                com.umeng.umzid.c.e(context, optString);
                            }
                            String string2 = jSONObject2.getString("uabc");
                            if (!TextUtils.isEmpty(string2)) {
                                com.umeng.umzid.c.d(context, string2);
                            }
                            String string3 = jSONObject2.getString("resetToken");
                            if (!TextUtils.isEmpty(string3)) {
                                com.umeng.umzid.c.c(context, string3);
                            }
                        }
                    }
                    zIDManager.f5294b = false;
                }
            }
            string = str3;
            String id2 = Spy.getID();
            jSONObject.put("zdata", id2);
            jSONObject.put("old_zdata", string);
            if (context != null) {
            }
            str = str3;
            String c2 = com.umeng.umzid.c.c(context);
            jSONObject.put("old_oaid", str);
            jSONObject.put("oaid", c2);
            if (context != null) {
            }
            str2 = str3;
            String b22 = com.umeng.umzid.c.b(context);
            jSONObject.put("mac", b22);
            jSONObject.put("old_mac", str2);
            zIDManager.a(context, jSONObject);
            jSONObject.put("aaid", com.umeng.umzid.c.a(context));
            jSONObject.put("uabc", (context != null || (a5 = com.umeng.umzid.a.a(context)) == null) ? str3 : a5.getString("uabc", str3));
            if (context != null) {
                str3 = a4.getString("resetToken", str3);
            }
            if (!TextUtils.isEmpty(str3)) {
            }
            a3 = com.umeng.umzid.a.a("https://aaid.umeng.com/api/updateZdata/v3", jSONObject.toString());
            if (!TextUtils.isEmpty(a3)) {
            }
            zIDManager.f5294b = false;
        }
    }

    /* loaded from: classes6.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f5299a;

        public c(Context context) {
            this.f5299a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ZIDManager.a(ZIDManager.this, this.f5299a);
        }
    }

    public static /* synthetic */ String a(ZIDManager zIDManager, Context context) {
        String str = null;
        if (!zIDManager.f5293a) {
            zIDManager.f5293a = true;
            JSONObject jSONObject = new JSONObject();
            try {
                String id = Spy.getID();
                jSONObject.put("zdata", id);
                String b2 = com.umeng.umzid.c.b(context);
                jSONObject.put("mac", b2);
                String c2 = com.umeng.umzid.c.c(context);
                jSONObject.put("oaid", c2);
                zIDManager.a(context, jSONObject);
                String a2 = com.umeng.umzid.a.a("https://aaid.umeng.com/api/postZdata/v3", jSONObject.toString());
                if (!TextUtils.isEmpty(a2)) {
                    JSONObject jSONObject2 = new JSONObject(a2);
                    if (Boolean.valueOf(jSONObject2.optBoolean("suc")).booleanValue()) {
                        com.umeng.umzid.c.f(context, id);
                        com.umeng.umzid.c.a(context, b2);
                        com.umeng.umzid.c.b(context, c2);
                        str = jSONObject2.optString("aaid");
                        if (!TextUtils.isEmpty(str)) {
                            com.umeng.umzid.c.e(context, str);
                        }
                        String string = jSONObject2.getString("uabc");
                        if (!TextUtils.isEmpty(string)) {
                            com.umeng.umzid.c.d(context, string);
                        }
                        String string2 = jSONObject2.getString("resetToken");
                        if (!TextUtils.isEmpty(string2)) {
                            com.umeng.umzid.c.c(context, string2);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            zIDManager.f5293a = false;
        }
        return str;
    }

    public static synchronized ZIDManager getInstance() {
        ZIDManager zIDManager;
        synchronized (ZIDManager.class) {
            if (c == null) {
                c = new ZIDManager();
            }
            zIDManager = c;
        }
        return zIDManager;
    }

    public static String getSDKVersion() {
        return "1.5.0";
    }

    public synchronized String getZID(Context context) {
        if (context == null) {
            return "";
        }
        Context applicationContext = context.getApplicationContext();
        String a2 = com.umeng.umzid.c.a(applicationContext);
        if (!TextUtils.isEmpty(a2)) {
            return a2;
        }
        com.umeng.umzid.b.a(new c(applicationContext));
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006d A[Catch: all -> 0x009c, TryCatch #1 {, blocks: (B:5:0x0005, B:9:0x000e, B:12:0x0016, B:15:0x001f, B:18:0x0027, B:20:0x002d, B:22:0x0033, B:24:0x0039, B:25:0x0042, B:27:0x0048, B:30:0x004f, B:32:0x0059, B:33:0x0065, B:35:0x006d, B:36:0x0075, B:38:0x007b, B:42:0x008d, B:47:0x005d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b A[Catch: all -> 0x009c, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0005, B:9:0x000e, B:12:0x0016, B:15:0x001f, B:18:0x0027, B:20:0x002d, B:22:0x0033, B:24:0x0039, B:25:0x0042, B:27:0x0048, B:30:0x004f, B:32:0x0059, B:33:0x0065, B:35:0x006d, B:36:0x0075, B:38:0x007b, B:42:0x008d, B:47:0x005d), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void init(Context context, String str, IZIDCompletionCallback iZIDCompletionCallback) {
        String str2;
        SharedPreferences a2;
        SharedPreferences a3;
        SharedPreferences.Editor edit;
        if (context == null) {
            if (iZIDCompletionCallback != null) {
                iZIDCompletionCallback.onFailure("1001", "传入参数Context为null");
            }
        } else if (TextUtils.isEmpty(str)) {
            if (iZIDCompletionCallback != null) {
                iZIDCompletionCallback.onFailure("1003", "传入参数appkey为空");
            }
        } else {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null && str != null && !TextUtils.isEmpty(str) && (a3 = com.umeng.umzid.a.a(applicationContext)) != null && (edit = a3.edit()) != null) {
                edit.putString("appkey", str).commit();
            }
            String a4 = com.umeng.umzid.c.a(applicationContext);
            if (a4 != null && !TextUtils.isEmpty(a4)) {
                com.umeng.umzid.b.a(new b(applicationContext));
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onSuccess(a4);
                }
                str2 = "";
                a2 = com.umeng.umzid.a.a(context);
                if (a2 != null) {
                    str2 = a2.getString("uuid", "");
                }
                if (TextUtils.isEmpty(str2)) {
                    String str3 = "";
                    SharedPreferences a5 = com.umeng.umzid.a.a(context);
                    try {
                        str3 = UUID.randomUUID().toString();
                    } catch (Throwable unused) {
                    }
                    if (a5 != null) {
                        a5.edit().putString("uuid", str3).commit();
                    }
                }
            }
            com.umeng.umzid.b.a(new a(applicationContext, iZIDCompletionCallback));
            str2 = "";
            a2 = com.umeng.umzid.a.a(context);
            if (a2 != null) {
            }
            if (TextUtils.isEmpty(str2)) {
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(39:1|(2:2|3)|(2:8|(36:12|13|(5:102|103|(2:110|111)|105|(33:107|16|17|18|(2:23|(28:27|28|29|30|31|32|(3:83|84|(5:86|87|(2:90|88)|91|92))|34|(1:36)(1:82)|37|(1:39)(1:81)|40|41|42|43|44|45|46|47|48|49|(1:53)|54|55|56|(2:61|(2:65|66))|68|69))|100|28|29|30|31|32|(0)|34|(0)(0)|37|(0)(0)|40|41|42|43|44|45|46|47|48|49|(2:51|53)|54|55|56|(4:58|59|61|(3:63|65|66))|68|69))|15|16|17|18|(4:20|21|23|(29:25|27|28|29|30|31|32|(0)|34|(0)(0)|37|(0)(0)|40|41|42|43|44|45|46|47|48|49|(0)|54|55|56|(0)|68|69))|100|28|29|30|31|32|(0)|34|(0)(0)|37|(0)(0)|40|41|42|43|44|45|46|47|48|49|(0)|54|55|56|(0)|68|69))|115|13|(0)|15|16|17|18|(0)|100|28|29|30|31|32|(0)|34|(0)(0)|37|(0)(0)|40|41|42|43|44|45|46|47|48|49|(0)|54|55|56|(0)|68|69) */
    /* JADX WARN: Can't wrap try/catch for region: R(40:1|2|3|(2:8|(36:12|13|(5:102|103|(2:110|111)|105|(33:107|16|17|18|(2:23|(28:27|28|29|30|31|32|(3:83|84|(5:86|87|(2:90|88)|91|92))|34|(1:36)(1:82)|37|(1:39)(1:81)|40|41|42|43|44|45|46|47|48|49|(1:53)|54|55|56|(2:61|(2:65|66))|68|69))|100|28|29|30|31|32|(0)|34|(0)(0)|37|(0)(0)|40|41|42|43|44|45|46|47|48|49|(2:51|53)|54|55|56|(4:58|59|61|(3:63|65|66))|68|69))|15|16|17|18|(4:20|21|23|(29:25|27|28|29|30|31|32|(0)|34|(0)(0)|37|(0)(0)|40|41|42|43|44|45|46|47|48|49|(0)|54|55|56|(0)|68|69))|100|28|29|30|31|32|(0)|34|(0)(0)|37|(0)(0)|40|41|42|43|44|45|46|47|48|49|(0)|54|55|56|(0)|68|69))|115|13|(0)|15|16|17|18|(0)|100|28|29|30|31|32|(0)|34|(0)(0)|37|(0)(0)|40|41|42|43|44|45|46|47|48|49|(0)|54|55|56|(0)|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0190, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0191, code lost:
        r5.printStackTrace();
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0177, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0178, code lost:
        r5.printStackTrace();
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0154, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0155, code lost:
        r5.printStackTrace();
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x010c, code lost:
        r5 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject a(Context context, JSONObject jSONObject) {
        Object obj;
        Locale locale;
        int rawOffset;
        Object obj2;
        String str;
        Class<?> cls;
        Method declaredMethod;
        Object invoke;
        SharedPreferences a2;
        Class<?> cls2;
        Method declaredMethod2;
        Object invoke2;
        Class<?> cls3;
        Method declaredMethod3;
        String str2 = "";
        jSONObject.putOpt("zdata_ver", Spy.getVersion());
        try {
            cls3 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
        } catch (Throwable unused) {
        }
        if (cls3 != null && (declaredMethod3 = cls3.getDeclaredMethod("getAndroidId", Context.class)) != null) {
            declaredMethod3.setAccessible(true);
            Object invoke3 = declaredMethod3.invoke(cls3, context);
            if (invoke3 != null && (invoke3 instanceof String)) {
                obj = (String) invoke3;
                jSONObject.putOpt("android_id", obj);
                jSONObject.putOpt(am.y, Build.VERSION.RELEASE);
                Object obj3 = null;
                if (context != null) {
                    try {
                        Configuration configuration = new Configuration();
                        configuration.setToDefaults();
                        Settings.System.getConfiguration(context.getContentResolver(), configuration);
                        locale = configuration.locale;
                    } catch (Throwable unused2) {
                        locale = null;
                    }
                    if (locale == null) {
                        try {
                            locale = Locale.getDefault();
                        } catch (Throwable unused3) {
                        }
                    }
                    Calendar calendar = Calendar.getInstance(locale);
                    if (calendar != null) {
                        rawOffset = calendar.getTimeZone().getRawOffset() / BaseConstants.Time.HOUR;
                        jSONObject.putOpt(am.M, Integer.valueOf(rawOffset));
                        jSONObject.putOpt("model", Build.MODEL);
                        cls2 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
                        if (cls2 != null && (declaredMethod2 = cls2.getDeclaredMethod("getImeiNew", Context.class)) != null) {
                            declaredMethod2.setAccessible(true);
                            invoke2 = declaredMethod2.invoke(cls2, context);
                            if (invoke2 != null && (invoke2 instanceof String)) {
                                obj2 = (String) invoke2;
                                jSONObject.putOpt("imei", obj2);
                                Method declaredMethod4 = Build.class.getDeclaredMethod("getString", String.class);
                                declaredMethod4.setAccessible(true);
                                str = declaredMethod4.invoke(null, "net.hostname").toString();
                                if (str != null) {
                                    try {
                                        if (!str.equalsIgnoreCase(str2)) {
                                            try {
                                                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                                                messageDigest.update(str.getBytes());
                                                byte[] digest = messageDigest.digest();
                                                StringBuffer stringBuffer = new StringBuffer();
                                                for (byte b2 : digest) {
                                                    stringBuffer.append(Integer.toHexString(b2 & 255));
                                                }
                                                str = stringBuffer.toString();
                                            } catch (Throwable unused4) {
                                                str = str2;
                                            }
                                        }
                                    } catch (Exception unused5) {
                                    }
                                }
                                jSONObject.putOpt("hostname", str);
                                jSONObject.putOpt("sdk_version", "1.5.0");
                                jSONObject.putOpt(am.o, context == null ? null : context.getPackageName());
                                jSONObject.putOpt(am.u, "Android");
                                SharedPreferences a3 = com.umeng.umzid.a.a(context);
                                jSONObject.putOpt("uuid", a3 != null ? a3.getString("uuid", str2) : str2);
                                jSONObject.putOpt("source_id", BaseConstants.CATEGORY_UMENG);
                                Object obj4 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                                jSONObject.putOpt("app_version", obj4);
                                Object obj5 = context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
                                jSONObject.putOpt(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, obj5);
                                Object obj6 = context.getResources().getConfiguration().locale.getCountry();
                                jSONObject.putOpt(am.O, obj6);
                                if (context != null && (a2 = com.umeng.umzid.a.a(context)) != null) {
                                    obj3 = a2.getString("appkey", null);
                                }
                                jSONObject.putOpt("appkey", obj3);
                                cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
                                if (cls != null && (declaredMethod = cls.getDeclaredMethod("getIdfa", Context.class)) != null) {
                                    declaredMethod.setAccessible(true);
                                    invoke = declaredMethod.invoke(cls, context);
                                    if (invoke != null && (invoke instanceof String)) {
                                        str2 = (String) invoke;
                                    }
                                }
                                jSONObject.putOpt("gaid", str2);
                                return jSONObject;
                            }
                        }
                        obj2 = str2;
                        jSONObject.putOpt("imei", obj2);
                        Method declaredMethod42 = Build.class.getDeclaredMethod("getString", String.class);
                        declaredMethod42.setAccessible(true);
                        str = declaredMethod42.invoke(null, "net.hostname").toString();
                        if (str != null) {
                        }
                        jSONObject.putOpt("hostname", str);
                        jSONObject.putOpt("sdk_version", "1.5.0");
                        jSONObject.putOpt(am.o, context == null ? null : context.getPackageName());
                        jSONObject.putOpt(am.u, "Android");
                        SharedPreferences a32 = com.umeng.umzid.a.a(context);
                        jSONObject.putOpt("uuid", a32 != null ? a32.getString("uuid", str2) : str2);
                        jSONObject.putOpt("source_id", BaseConstants.CATEGORY_UMENG);
                        Object obj42 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                        jSONObject.putOpt("app_version", obj42);
                        Object obj52 = context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
                        jSONObject.putOpt(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, obj52);
                        Object obj62 = context.getResources().getConfiguration().locale.getCountry();
                        jSONObject.putOpt(am.O, obj62);
                        if (context != null) {
                            obj3 = a2.getString("appkey", null);
                        }
                        jSONObject.putOpt("appkey", obj3);
                        cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
                        if (cls != null) {
                            declaredMethod.setAccessible(true);
                            invoke = declaredMethod.invoke(cls, context);
                            if (invoke != null) {
                                str2 = (String) invoke;
                            }
                        }
                        jSONObject.putOpt("gaid", str2);
                        return jSONObject;
                    }
                }
                rawOffset = 8;
                jSONObject.putOpt(am.M, Integer.valueOf(rawOffset));
                jSONObject.putOpt("model", Build.MODEL);
                cls2 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
                if (cls2 != null) {
                    declaredMethod2.setAccessible(true);
                    invoke2 = declaredMethod2.invoke(cls2, context);
                    if (invoke2 != null) {
                        obj2 = (String) invoke2;
                        jSONObject.putOpt("imei", obj2);
                        Method declaredMethod422 = Build.class.getDeclaredMethod("getString", String.class);
                        declaredMethod422.setAccessible(true);
                        str = declaredMethod422.invoke(null, "net.hostname").toString();
                        if (str != null) {
                        }
                        jSONObject.putOpt("hostname", str);
                        jSONObject.putOpt("sdk_version", "1.5.0");
                        jSONObject.putOpt(am.o, context == null ? null : context.getPackageName());
                        jSONObject.putOpt(am.u, "Android");
                        SharedPreferences a322 = com.umeng.umzid.a.a(context);
                        jSONObject.putOpt("uuid", a322 != null ? a322.getString("uuid", str2) : str2);
                        jSONObject.putOpt("source_id", BaseConstants.CATEGORY_UMENG);
                        Object obj422 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                        jSONObject.putOpt("app_version", obj422);
                        Object obj522 = context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
                        jSONObject.putOpt(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, obj522);
                        Object obj622 = context.getResources().getConfiguration().locale.getCountry();
                        jSONObject.putOpt(am.O, obj622);
                        if (context != null) {
                        }
                        jSONObject.putOpt("appkey", obj3);
                        cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
                        if (cls != null) {
                        }
                        jSONObject.putOpt("gaid", str2);
                        return jSONObject;
                    }
                }
                obj2 = str2;
                jSONObject.putOpt("imei", obj2);
                Method declaredMethod4222 = Build.class.getDeclaredMethod("getString", String.class);
                declaredMethod4222.setAccessible(true);
                str = declaredMethod4222.invoke(null, "net.hostname").toString();
                if (str != null) {
                }
                jSONObject.putOpt("hostname", str);
                jSONObject.putOpt("sdk_version", "1.5.0");
                jSONObject.putOpt(am.o, context == null ? null : context.getPackageName());
                jSONObject.putOpt(am.u, "Android");
                SharedPreferences a3222 = com.umeng.umzid.a.a(context);
                jSONObject.putOpt("uuid", a3222 != null ? a3222.getString("uuid", str2) : str2);
                jSONObject.putOpt("source_id", BaseConstants.CATEGORY_UMENG);
                Object obj4222 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                jSONObject.putOpt("app_version", obj4222);
                Object obj5222 = context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
                jSONObject.putOpt(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, obj5222);
                Object obj6222 = context.getResources().getConfiguration().locale.getCountry();
                jSONObject.putOpt(am.O, obj6222);
                if (context != null) {
                }
                jSONObject.putOpt("appkey", obj3);
                cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
                if (cls != null) {
                }
                jSONObject.putOpt("gaid", str2);
                return jSONObject;
            }
        }
        obj = str2;
        jSONObject.putOpt("android_id", obj);
        jSONObject.putOpt(am.y, Build.VERSION.RELEASE);
        Object obj32 = null;
        if (context != null) {
        }
        rawOffset = 8;
        jSONObject.putOpt(am.M, Integer.valueOf(rawOffset));
        jSONObject.putOpt("model", Build.MODEL);
        cls2 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
        if (cls2 != null) {
        }
        obj2 = str2;
        jSONObject.putOpt("imei", obj2);
        Method declaredMethod42222 = Build.class.getDeclaredMethod("getString", String.class);
        declaredMethod42222.setAccessible(true);
        str = declaredMethod42222.invoke(null, "net.hostname").toString();
        if (str != null) {
        }
        jSONObject.putOpt("hostname", str);
        jSONObject.putOpt("sdk_version", "1.5.0");
        jSONObject.putOpt(am.o, context == null ? null : context.getPackageName());
        jSONObject.putOpt(am.u, "Android");
        SharedPreferences a32222 = com.umeng.umzid.a.a(context);
        jSONObject.putOpt("uuid", a32222 != null ? a32222.getString("uuid", str2) : str2);
        jSONObject.putOpt("source_id", BaseConstants.CATEGORY_UMENG);
        Object obj42222 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        jSONObject.putOpt("app_version", obj42222);
        Object obj52222 = context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
        jSONObject.putOpt(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, obj52222);
        Object obj62222 = context.getResources().getConfiguration().locale.getCountry();
        jSONObject.putOpt(am.O, obj62222);
        if (context != null) {
        }
        jSONObject.putOpt("appkey", obj32);
        cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
        if (cls != null) {
        }
        jSONObject.putOpt("gaid", str2);
        return jSONObject;
    }
}
