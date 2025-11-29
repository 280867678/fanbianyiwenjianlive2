package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6448am;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ZIDManager {

    /* renamed from: c */
    public static ZIDManager f25425c;

    /* renamed from: a */
    public boolean f25426a = false;

    /* renamed from: b */
    public boolean f25427b = false;

    /* renamed from: com.umeng.umzid.ZIDManager$a */
    /* loaded from: classes.dex */
    public class RunnableC6783a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f25428a;

        /* renamed from: b */
        public final /* synthetic */ IZIDCompletionCallback f25429b;

        public RunnableC6783a(Context context, IZIDCompletionCallback iZIDCompletionCallback) {
            this.f25428a = context;
            this.f25429b = iZIDCompletionCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            String m29520a = ZIDManager.m29520a(ZIDManager.this, this.f25428a);
            if (TextUtils.isEmpty(m29520a)) {
                IZIDCompletionCallback iZIDCompletionCallback = this.f25429b;
                if (iZIDCompletionCallback == null) {
                    return;
                }
                iZIDCompletionCallback.onFailure("1002", "获取zid失败");
                return;
            }
            IZIDCompletionCallback iZIDCompletionCallback2 = this.f25429b;
            if (iZIDCompletionCallback2 == null) {
                return;
            }
            iZIDCompletionCallback2.onSuccess(m29520a);
        }
    }

    /* renamed from: com.umeng.umzid.ZIDManager$b */
    /* loaded from: classes.dex */
    public class RunnableC6784b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f25431a;

        public RunnableC6784b(Context context) {
            this.f25431a = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00b0 A[Catch: all -> 0x0108, TRY_LEAVE, TryCatch #0 {all -> 0x0108, blocks: (B:60:0x001a, B:62:0x0020, B:6:0x0027, B:9:0x0037, B:11:0x003d, B:13:0x0047, B:14:0x004d, B:17:0x005d, B:19:0x0063, B:21:0x006d, B:22:0x0073, B:25:0x008d, B:27:0x0093, B:28:0x0099, B:31:0x00a0, B:33:0x00a6, B:34:0x00aa, B:36:0x00b0, B:38:0x00b5, B:40:0x00c3, B:42:0x00d8, B:44:0x00eb, B:45:0x00ee, B:47:0x00f8, B:48:0x00fb, B:50:0x0105), top: B:59:0x001a }] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00c3 A[Catch: all -> 0x0108, TryCatch #0 {all -> 0x0108, blocks: (B:60:0x001a, B:62:0x0020, B:6:0x0027, B:9:0x0037, B:11:0x003d, B:13:0x0047, B:14:0x004d, B:17:0x005d, B:19:0x0063, B:21:0x006d, B:22:0x0073, B:25:0x008d, B:27:0x0093, B:28:0x0099, B:31:0x00a0, B:33:0x00a6, B:34:0x00aa, B:36:0x00b0, B:38:0x00b5, B:40:0x00c3, B:42:0x00d8, B:44:0x00eb, B:45:0x00ee, B:47:0x00f8, B:48:0x00fb, B:50:0x0105), top: B:59:0x001a }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            SharedPreferences m29522a;
            String string;
            String str;
            String str2;
            String m29523a;
            SharedPreferences m29522a2;
            SharedPreferences m29522a3;
            SharedPreferences m29522a4;
            SharedPreferences m29522a5;
            ZIDManager zIDManager = ZIDManager.this;
            Context context = this.f25431a;
            if (zIDManager.f25427b) {
                return;
            }
            zIDManager.f25427b = true;
            JSONObject jSONObject = new JSONObject();
            String str3 = "";
            if (context != null) {
                try {
                    m29522a = C6786a.m29522a(context);
                } catch (Throwable unused) {
                }
                if (m29522a != null) {
                    string = m29522a.getString("zdata", null);
                    String id = Spy.getID();
                    jSONObject.put("zdata", id);
                    jSONObject.put("old_zdata", string);
                    if (context != null || (m29522a5 = C6786a.m29522a(context)) == null) {
                        str = str3;
                    } else {
                        str = m29522a5.getString("oaid", str3);
                        if (C6790c.m29534c(str)) {
                            str = C6790c.m29527a(str);
                        }
                    }
                    String m29532c = C6790c.m29532c(context);
                    jSONObject.put("old_oaid", str);
                    jSONObject.put("oaid", m29532c);
                    if (context != null || (m29522a4 = C6786a.m29522a(context)) == null) {
                        str2 = str3;
                    } else {
                        str2 = m29522a4.getString("mac", str3);
                        if (C6790c.m29534c(str2)) {
                            str2 = C6790c.m29527a(str2);
                        }
                    }
                    String m29529b = C6790c.m29529b(context);
                    jSONObject.put("mac", m29529b);
                    jSONObject.put("old_mac", str2);
                    zIDManager.mo24310a(context, jSONObject);
                    jSONObject.put("aaid", C6790c.m29526a(context));
                    jSONObject.put("uabc", (context != null || (m29522a3 = C6786a.m29522a(context)) == null) ? str3 : m29522a3.getString("uabc", str3));
                    if (context != null && (m29522a2 = C6786a.m29522a(context)) != null) {
                        str3 = m29522a2.getString("resetToken", str3);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObject.put("resetToken", str3);
                    }
                    m29523a = C6786a.m29523a("https://aaid.umeng.com/api/updateZdata", jSONObject.toString());
                    if (!TextUtils.isEmpty(m29523a)) {
                        JSONObject jSONObject2 = new JSONObject(m29523a);
                        if (Boolean.valueOf(jSONObject2.optBoolean("suc")).booleanValue()) {
                            C6790c.m29537f(context, id);
                            C6790c.m29528a(context, m29529b);
                            C6790c.m29531b(context, m29532c);
                            String optString = jSONObject2.optString("aaid");
                            if (!TextUtils.isEmpty(optString)) {
                                C6790c.m29536e(context, optString);
                            }
                            String string2 = jSONObject2.getString("uabc");
                            if (!TextUtils.isEmpty(string2)) {
                                C6790c.m29535d(context, string2);
                            }
                            String string3 = jSONObject2.getString("resetToken");
                            if (!TextUtils.isEmpty(string3)) {
                                C6790c.m29533c(context, string3);
                            }
                        }
                    }
                    zIDManager.f25427b = false;
                }
            }
            string = str3;
            String id2 = Spy.getID();
            jSONObject.put("zdata", id2);
            jSONObject.put("old_zdata", string);
            if (context != null) {
            }
            str = str3;
            String m29532c2 = C6790c.m29532c(context);
            jSONObject.put("old_oaid", str);
            jSONObject.put("oaid", m29532c2);
            if (context != null) {
            }
            str2 = str3;
            String m29529b2 = C6790c.m29529b(context);
            jSONObject.put("mac", m29529b2);
            jSONObject.put("old_mac", str2);
            zIDManager.mo24310a(context, jSONObject);
            jSONObject.put("aaid", C6790c.m29526a(context));
            jSONObject.put("uabc", (context != null || (m29522a3 = C6786a.m29522a(context)) == null) ? str3 : m29522a3.getString("uabc", str3));
            if (context != null) {
                str3 = m29522a2.getString("resetToken", str3);
            }
            if (!TextUtils.isEmpty(str3)) {
            }
            m29523a = C6786a.m29523a("https://aaid.umeng.com/api/updateZdata", jSONObject.toString());
            if (!TextUtils.isEmpty(m29523a)) {
            }
            zIDManager.f25427b = false;
        }
    }

    /* renamed from: com.umeng.umzid.ZIDManager$c */
    /* loaded from: classes.dex */
    public class RunnableC6785c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f25433a;

        public RunnableC6785c(Context context) {
            this.f25433a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ZIDManager.m29520a(ZIDManager.this, this.f25433a);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ String m29520a(ZIDManager zIDManager, Context context) {
        String str = null;
        if (!zIDManager.f25426a) {
            zIDManager.f25426a = true;
            JSONObject jSONObject = new JSONObject();
            try {
                String id = Spy.getID();
                jSONObject.put("zdata", id);
                String m29529b = C6790c.m29529b(context);
                jSONObject.put("mac", m29529b);
                String m29532c = C6790c.m29532c(context);
                jSONObject.put("oaid", m29532c);
                zIDManager.mo24310a(context, jSONObject);
                String m29523a = C6786a.m29523a("https://aaid.umeng.com/api/postZdata", jSONObject.toString());
                if (!TextUtils.isEmpty(m29523a)) {
                    JSONObject jSONObject2 = new JSONObject(m29523a);
                    if (Boolean.valueOf(jSONObject2.optBoolean("suc")).booleanValue()) {
                        C6790c.m29537f(context, id);
                        C6790c.m29528a(context, m29529b);
                        C6790c.m29531b(context, m29532c);
                        str = jSONObject2.optString("aaid");
                        if (!TextUtils.isEmpty(str)) {
                            C6790c.m29536e(context, str);
                        }
                        String string = jSONObject2.getString("uabc");
                        if (!TextUtils.isEmpty(string)) {
                            C6790c.m29535d(context, string);
                        }
                        String string2 = jSONObject2.getString("resetToken");
                        if (!TextUtils.isEmpty(string2)) {
                            C6790c.m29533c(context, string2);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            zIDManager.f25426a = false;
        }
        return str;
    }

    public static synchronized ZIDManager getInstance() {
        ZIDManager zIDManager;
        synchronized (ZIDManager.class) {
            if (f25425c == null) {
                f25425c = new ZIDManager();
            }
            zIDManager = f25425c;
        }
        return zIDManager;
    }

    public static String getSDKVersion() {
        return "1.4.1";
    }

    /* JADX WARN: Can't wrap try/catch for region: R(47:1|(4:2|3|4|5)|(2:7|(43:11|12|(1:120)(1:16)|(1:20)|21|(5:108|109|(2:116|117)|111|(37:113|24|25|26|27|28|(2:30|(30:34|35|36|37|38|39|(3:89|90|(5:92|93|(2:96|94)|97|98))|41|(1:43)(1:88)|44|(1:46)(1:87)|47|48|49|50|51|52|53|54|55|56|(1:60)|61|62|63|64|65|(2:67|(2:71|72))|74|75))|106|35|36|37|38|39|(0)|41|(0)(0)|44|(0)(0)|47|48|49|50|51|52|53|54|55|56|(2:58|60)|61|62|63|64|65|(0)|74|75))|23|24|25|26|27|28|(0)|106|35|36|37|38|39|(0)|41|(0)(0)|44|(0)(0)|47|48|49|50|51|52|53|54|55|56|(0)|61|62|63|64|65|(0)|74|75))|122|12|(1:14)|120|(2:18|20)|21|(0)|23|24|25|26|27|28|(0)|106|35|36|37|38|39|(0)|41|(0)(0)|44|(0)(0)|47|48|49|50|51|52|53|54|55|56|(0)|61|62|63|64|65|(0)|74|75) */
    /* JADX WARN: Can't wrap try/catch for region: R(50:1|2|3|4|5|(2:7|(43:11|12|(1:120)(1:16)|(1:20)|21|(5:108|109|(2:116|117)|111|(37:113|24|25|26|27|28|(2:30|(30:34|35|36|37|38|39|(3:89|90|(5:92|93|(2:96|94)|97|98))|41|(1:43)(1:88)|44|(1:46)(1:87)|47|48|49|50|51|52|53|54|55|56|(1:60)|61|62|63|64|65|(2:67|(2:71|72))|74|75))|106|35|36|37|38|39|(0)|41|(0)(0)|44|(0)(0)|47|48|49|50|51|52|53|54|55|56|(2:58|60)|61|62|63|64|65|(0)|74|75))|23|24|25|26|27|28|(0)|106|35|36|37|38|39|(0)|41|(0)(0)|44|(0)(0)|47|48|49|50|51|52|53|54|55|56|(0)|61|62|63|64|65|(0)|74|75))|122|12|(1:14)|120|(2:18|20)|21|(0)|23|24|25|26|27|28|(0)|106|35|36|37|38|39|(0)|41|(0)(0)|44|(0)(0)|47|48|49|50|51|52|53|54|55|56|(0)|61|62|63|64|65|(0)|74|75) */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x013b, code lost:
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01bf, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01c0, code lost:
        r5.printStackTrace();
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a6, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a7, code lost:
        r5.printStackTrace();
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0183, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0184, code lost:
        r5.printStackTrace();
        r5 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9 A[Catch: all -> 0x00dd, TryCatch #10 {all -> 0x00dd, blocks: (B:26:0x00b7, B:28:0x00bd, B:30:0x00c9, B:32:0x00d6, B:34:0x00da), top: B:25:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ec A[Catch: all -> 0x0200, TryCatch #0 {all -> 0x0200, blocks: (B:63:0x01da, B:65:0x01e0, B:67:0x01ec, B:69:0x01f9, B:71:0x01fd), top: B:62:0x01da }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject mo24310a(Context context, JSONObject jSONObject) {
        Object obj;
        long j;
        String externalStorageState;
        Locale locale;
        int rawOffset;
        Object obj2;
        String str;
        Method declaredMethod;
        SharedPreferences m29522a;
        Method declaredMethod2;
        Class<?> cls;
        Method declaredMethod3;
        String str2 = "";
        jSONObject.putOpt("zdata_ver", Spy.getVersion());
        try {
            cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
            declaredMethod3 = cls.getDeclaredMethod("getAndroidId", Context.class);
        } catch (Throwable unused) {
        }
        if (declaredMethod3 != null) {
            declaredMethod3.setAccessible(true);
            Object invoke = declaredMethod3.invoke(cls, context);
            if (invoke != null && (invoke instanceof String)) {
                obj = (String) invoke;
                jSONObject.putOpt("android_id", obj);
                j = 0;
                externalStorageState = Environment.getExternalStorageState();
                if ((!"mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState)) && Build.VERSION.SDK_INT >= 9) {
                    j = Environment.getExternalStorageDirectory().getFreeSpace();
                }
                jSONObject.putOpt("storage", Long.valueOf(j));
                jSONObject.putOpt(C6448am.f24062y, Build.VERSION.RELEASE);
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
                        rawOffset = calendar.getTimeZone().getRawOffset() / 3600000;
                        jSONObject.putOpt(C6448am.f23957M, Integer.valueOf(rawOffset));
                        jSONObject.putOpt("model", Build.MODEL);
                        Class<?> cls2 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
                        declaredMethod2 = cls2.getDeclaredMethod("getImeiNew", Context.class);
                        if (declaredMethod2 != null) {
                            declaredMethod2.setAccessible(true);
                            Object invoke2 = declaredMethod2.invoke(cls2, context);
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
                                                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                                                messageDigest.update(str.getBytes());
                                                byte[] digest = messageDigest.digest();
                                                StringBuffer stringBuffer = new StringBuffer();
                                                for (byte b : digest) {
                                                    stringBuffer.append(Integer.toHexString(b & 255));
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
                                jSONObject.putOpt("sdk_version", "1.4.1");
                                jSONObject.putOpt(C6448am.f24052o, context != null ? null : context.getPackageName());
                                jSONObject.putOpt(C6448am.f24058u, "Android");
                                SharedPreferences m29522a2 = C6786a.m29522a(context);
                                jSONObject.putOpt("uuid", m29522a2 == null ? m29522a2.getString("uuid", str2) : str2);
                                jSONObject.putOpt("source_id", "umeng");
                                Object obj4 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                                jSONObject.putOpt("app_version", obj4);
                                Object obj5 = context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
                                jSONObject.putOpt("app_name", obj5);
                                Object obj6 = context.getResources().getConfiguration().locale.getCountry();
                                jSONObject.putOpt(C6448am.f23959O, obj6);
                                if (context != null && (m29522a = C6786a.m29522a(context)) != null) {
                                    obj3 = m29522a.getString("appkey", null);
                                }
                                jSONObject.putOpt("appkey", obj3);
                                Class<?> cls3 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
                                declaredMethod = cls3.getDeclaredMethod("getIdfa", Context.class);
                                if (declaredMethod != null) {
                                    declaredMethod.setAccessible(true);
                                    Object invoke3 = declaredMethod.invoke(cls3, context);
                                    if (invoke3 != null && (invoke3 instanceof String)) {
                                        str2 = (String) invoke3;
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
                        jSONObject.putOpt("sdk_version", "1.4.1");
                        jSONObject.putOpt(C6448am.f24052o, context != null ? null : context.getPackageName());
                        jSONObject.putOpt(C6448am.f24058u, "Android");
                        SharedPreferences m29522a22 = C6786a.m29522a(context);
                        jSONObject.putOpt("uuid", m29522a22 == null ? m29522a22.getString("uuid", str2) : str2);
                        jSONObject.putOpt("source_id", "umeng");
                        Object obj42 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                        jSONObject.putOpt("app_version", obj42);
                        Object obj52 = context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
                        jSONObject.putOpt("app_name", obj52);
                        Object obj62 = context.getResources().getConfiguration().locale.getCountry();
                        jSONObject.putOpt(C6448am.f23959O, obj62);
                        if (context != null) {
                            obj3 = m29522a.getString("appkey", null);
                        }
                        jSONObject.putOpt("appkey", obj3);
                        Class<?> cls32 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
                        declaredMethod = cls32.getDeclaredMethod("getIdfa", Context.class);
                        if (declaredMethod != null) {
                        }
                        jSONObject.putOpt("gaid", str2);
                        return jSONObject;
                    }
                }
                rawOffset = 8;
                jSONObject.putOpt(C6448am.f23957M, Integer.valueOf(rawOffset));
                jSONObject.putOpt("model", Build.MODEL);
                Class<?> cls22 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
                declaredMethod2 = cls22.getDeclaredMethod("getImeiNew", Context.class);
                if (declaredMethod2 != null) {
                }
                obj2 = str2;
                jSONObject.putOpt("imei", obj2);
                Method declaredMethod422 = Build.class.getDeclaredMethod("getString", String.class);
                declaredMethod422.setAccessible(true);
                str = declaredMethod422.invoke(null, "net.hostname").toString();
                if (str != null) {
                }
                jSONObject.putOpt("hostname", str);
                jSONObject.putOpt("sdk_version", "1.4.1");
                jSONObject.putOpt(C6448am.f24052o, context != null ? null : context.getPackageName());
                jSONObject.putOpt(C6448am.f24058u, "Android");
                SharedPreferences m29522a222 = C6786a.m29522a(context);
                jSONObject.putOpt("uuid", m29522a222 == null ? m29522a222.getString("uuid", str2) : str2);
                jSONObject.putOpt("source_id", "umeng");
                Object obj422 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                jSONObject.putOpt("app_version", obj422);
                Object obj522 = context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
                jSONObject.putOpt("app_name", obj522);
                Object obj622 = context.getResources().getConfiguration().locale.getCountry();
                jSONObject.putOpt(C6448am.f23959O, obj622);
                if (context != null) {
                }
                jSONObject.putOpt("appkey", obj3);
                Class<?> cls322 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
                declaredMethod = cls322.getDeclaredMethod("getIdfa", Context.class);
                if (declaredMethod != null) {
                }
                jSONObject.putOpt("gaid", str2);
                return jSONObject;
            }
        }
        obj = str2;
        jSONObject.putOpt("android_id", obj);
        j = 0;
        externalStorageState = Environment.getExternalStorageState();
        if (!"mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState)) {
            j = Environment.getExternalStorageDirectory().getFreeSpace();
        }
        jSONObject.putOpt("storage", Long.valueOf(j));
        jSONObject.putOpt(C6448am.f24062y, Build.VERSION.RELEASE);
        Object obj32 = null;
        if (context != null) {
        }
        rawOffset = 8;
        jSONObject.putOpt(C6448am.f23957M, Integer.valueOf(rawOffset));
        jSONObject.putOpt("model", Build.MODEL);
        Class<?> cls222 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
        declaredMethod2 = cls222.getDeclaredMethod("getImeiNew", Context.class);
        if (declaredMethod2 != null) {
        }
        obj2 = str2;
        jSONObject.putOpt("imei", obj2);
        Method declaredMethod4222 = Build.class.getDeclaredMethod("getString", String.class);
        declaredMethod4222.setAccessible(true);
        str = declaredMethod4222.invoke(null, "net.hostname").toString();
        if (str != null) {
        }
        jSONObject.putOpt("hostname", str);
        jSONObject.putOpt("sdk_version", "1.4.1");
        jSONObject.putOpt(C6448am.f24052o, context != null ? null : context.getPackageName());
        jSONObject.putOpt(C6448am.f24058u, "Android");
        SharedPreferences m29522a2222 = C6786a.m29522a(context);
        jSONObject.putOpt("uuid", m29522a2222 == null ? m29522a2222.getString("uuid", str2) : str2);
        jSONObject.putOpt("source_id", "umeng");
        Object obj4222 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        jSONObject.putOpt("app_version", obj4222);
        Object obj5222 = context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
        jSONObject.putOpt("app_name", obj5222);
        Object obj6222 = context.getResources().getConfiguration().locale.getCountry();
        jSONObject.putOpt(C6448am.f23959O, obj6222);
        if (context != null) {
        }
        jSONObject.putOpt("appkey", obj32);
        Class<?> cls3222 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
        declaredMethod = cls3222.getDeclaredMethod("getIdfa", Context.class);
        if (declaredMethod != null) {
        }
        jSONObject.putOpt("gaid", str2);
        return jSONObject;
    }

    public synchronized String getZID(Context context) {
        if (context == null) {
            return "";
        }
        Context applicationContext = context.getApplicationContext();
        String m29526a = C6790c.m29526a(applicationContext);
        if (!TextUtils.isEmpty(m29526a)) {
            return m29526a;
        }
        C6788b.m29525a(new RunnableC6785c(applicationContext));
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006d A[Catch: all -> 0x009c, TryCatch #1 {, blocks: (B:5:0x0005, B:9:0x000e, B:12:0x0016, B:15:0x001f, B:18:0x0027, B:20:0x002d, B:22:0x0033, B:24:0x0039, B:25:0x0042, B:27:0x0048, B:30:0x004f, B:32:0x0059, B:33:0x0065, B:35:0x006d, B:36:0x0075, B:38:0x007b, B:42:0x008d, B:47:0x005d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b A[Catch: all -> 0x009c, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0005, B:9:0x000e, B:12:0x0016, B:15:0x001f, B:18:0x0027, B:20:0x002d, B:22:0x0033, B:24:0x0039, B:25:0x0042, B:27:0x0048, B:30:0x004f, B:32:0x0059, B:33:0x0065, B:35:0x006d, B:36:0x0075, B:38:0x007b, B:42:0x008d, B:47:0x005d), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void init(Context context, String str, IZIDCompletionCallback iZIDCompletionCallback) {
        String str2;
        SharedPreferences m29522a;
        SharedPreferences m29522a2;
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
            if (applicationContext != null && str != null && !TextUtils.isEmpty(str) && (m29522a2 = C6786a.m29522a(applicationContext)) != null && (edit = m29522a2.edit()) != null) {
                edit.putString("appkey", str).commit();
            }
            String m29526a = C6790c.m29526a(applicationContext);
            if (m29526a != null && !TextUtils.isEmpty(m29526a)) {
                C6788b.m29525a(new RunnableC6784b(applicationContext));
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onSuccess(m29526a);
                }
                str2 = "";
                m29522a = C6786a.m29522a(context);
                if (m29522a != null) {
                    str2 = m29522a.getString("uuid", "");
                }
                if (TextUtils.isEmpty(str2)) {
                    String str3 = "";
                    SharedPreferences m29522a3 = C6786a.m29522a(context);
                    try {
                        str3 = UUID.randomUUID().toString();
                    } catch (Throwable unused) {
                    }
                    if (m29522a3 != null) {
                        m29522a3.edit().putString("uuid", str3).commit();
                    }
                }
            }
            C6788b.m29525a(new RunnableC6783a(applicationContext, iZIDCompletionCallback));
            str2 = "";
            m29522a = C6786a.m29522a(context);
            if (m29522a != null) {
            }
            if (TextUtils.isEmpty(str2)) {
            }
        }
    }
}
