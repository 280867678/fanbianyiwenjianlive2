package com.bytedance.embedapplog;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.embed_device_register.b;
import com.bytedance.embedapplog.b.e;
import com.bytedance.embedapplog.c.h;
import com.bytedance.embedapplog.c.i;
import com.bytedance.embedapplog.e.c;
import com.bytedance.embedapplog.e.d;
import com.bytedance.embedapplog.util.a;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AppLog {
    public static final String UMENG_CATEGORY = "umeng";
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static volatile h f1304a = null;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f1305b = true;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f1306c;

    /* renamed from: e  reason: collision with root package name */
    private static volatile IExtraParams f1308e;
    @SuppressLint({"StaticFieldLeak"})
    public static i sDevice;
    public static IAppParam sIAppParam;

    /* renamed from: d  reason: collision with root package name */
    private static a f1307d = new a();
    public static ConcurrentHashMap<String, String> sCustomNetParams = new ConcurrentHashMap<>(4);

    private AppLog() {
        com.bytedance.embedapplog.util.h.a(null);
    }

    private static <T> T a(Object obj, T t) {
        if (obj == null) {
            obj = (T) null;
        }
        return obj == null ? t : (T) obj;
    }

    public static void addDataObserver(IDataObserver iDataObserver) {
        f1307d.a(iDataObserver);
    }

    public static void flush() {
        e.b();
    }

    @Nullable
    public static <T> T getAbConfig(String str, T t) {
        if (f1304a == null) {
            return null;
        }
        JSONObject c2 = f1304a.c(str);
        if (c2 == null) {
            return t;
        }
        String optString = c2.optString(m575("닭\ue4aaᘃ").intern());
        Object opt = c2.opt(m575("닭\ue4a2ᘋ").intern());
        sDevice.d(optString);
        return (T) a(opt, t);
    }

    @Nullable
    public static String getAbConfigVersion() {
        if (f1304a != null) {
            return f1304a.Q();
        }
        return null;
    }

    public static String getAbSDKVersion() {
        i iVar = sDevice;
        if (iVar != null) {
            return iVar.q();
        }
        return null;
    }

    public static String getAid() {
        i iVar = sDevice;
        return iVar != null ? iVar.h() : "";
    }

    public static boolean getAutoActiveState() {
        return f1305b;
    }

    public static String getClientUdid() {
        i iVar = sDevice;
        return iVar != null ? iVar.m() : "";
    }

    public static ConcurrentHashMap<String, String> getCustomNetParams() {
        return sCustomNetParams;
    }

    @g0
    public static IDataObserver getDataObserver() {
        return f1307d;
    }

    public static String getDid() {
        i iVar = sDevice;
        return iVar != null ? iVar.g() : "";
    }

    public static boolean getEncryptAndCompress() {
        return true;
    }

    public static IExtraParams getExtraParams() {
        return f1308e;
    }

    public static <T> T getHeaderValue(String str, T t) {
        i iVar = sDevice;
        if (iVar != null) {
            return (T) iVar.a(str, t);
        }
        return null;
    }

    public static IAppParam getIAppParam() {
        return sIAppParam;
    }

    public static String getIid() {
        i iVar = sDevice;
        return iVar != null ? iVar.j() : "";
    }

    public static String getOpenUdid() {
        i iVar = sDevice;
        return iVar != null ? iVar.n() : "";
    }

    public static String getSsid() {
        i iVar = sDevice;
        return iVar != null ? iVar.k() : "";
    }

    public static int getSuccRate() {
        if (f1304a != null) {
            return f1304a.F();
        }
        return 0;
    }

    public static String getUdid() {
        i iVar = sDevice;
        return iVar != null ? iVar.i() : "";
    }

    public static String getUserUniqueID() {
        i iVar = sDevice;
        return iVar != null ? iVar.l() : "";
    }

    public static void init(@NonNull Context context, @NonNull InitConfig initConfig) {
        if (!com.bytedance.embedapplog.util.h.f1489b && Looper.myLooper() != Looper.getMainLooper()) {
            com.bytedance.embedapplog.util.h.a(new RuntimeException(m575("닌\ue4b1ᘈﾑ닼\ue4e3ᘓﾗ닩\ue4a6ᘆﾛ늺").intern()));
        } else if (f1304a != null) {
            com.bytedance.embedapplog.util.h.a(new RuntimeException(m575("닒\ue4adᘎﾋ늻\ue497ᘐﾖ닸\ue4a6ᙆ").intern()));
            return;
        }
        Application application = (Application) StubApp.getOrigApplicationContext(context.getApplicationContext());
        e c2 = e.c();
        h hVar = new h(application, initConfig);
        i iVar = new i(application, hVar);
        c2.a(application, hVar, iVar, new com.bytedance.embedapplog.collector.a(initConfig.getPicker()));
        f1304a = hVar;
        sDevice = iVar;
        com.bytedance.embedapplog.util.h.d(m575("닒\ue4adᘎﾋ닾\ue4a7").intern(), null);
    }

    public static boolean manualActivate() {
        if (sDevice != null) {
            return e.c().a();
        }
        return false;
    }

    public static void onEvent(@NonNull String str, @NonNull String str2, String str3, long j2, long j3, JSONObject jSONObject) {
        String str4 = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            if (com.bytedance.embedapplog.util.h.f1489b) {
                com.bytedance.embedapplog.util.h.a(m575("닸\ue4a2ᘓﾚ닼\ue4acᘕﾆ늻\ue4acᘕ\uffdf닷\ue4a2ᘅﾚ닷\ue4e3ᘎﾌ늻\ue4a6ᘊﾏ닯\ue4ba").intern(), null);
            }
            e.a(new com.bytedance.embedapplog.e.i("" + str2 + str3, m575("늩").intern(), 1));
            return;
        }
        if (jSONObject != null) {
            str4 = jSONObject.toString();
        }
        e.a(new c(str, str2, str3, j2, j3, str4));
    }

    public static void onEventV3(@NonNull String str, @Nullable JSONObject jSONObject) {
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            com.bytedance.embedapplog.util.h.a(m575("닾\ue4b5ᘂﾑ닯\ue48dᘆﾒ닾\ue4e3ᘎﾌ늻\ue4a6ᘊﾏ닯\ue4ba").intern(), null);
            e.a(new com.bytedance.embedapplog.e.i("", m575("늩").intern(), 1));
        }
        if (jSONObject != null) {
            str2 = jSONObject.toString();
        }
        e.a(new com.bytedance.embedapplog.e.e(str, false, str2));
    }

    public static void onInternalEventV3(@NonNull String str, @Nullable JSONObject jSONObject, @Nullable String str2, @Nullable String str3, @NonNull String str4) {
        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            String str5 = m575("단\ue4a6ᘄﾐ답\ue4a7ᘸﾞ닫\ue4b3ᘸ").intern() + str;
            try {
                jSONObject.put(m575("닫\ue4a2ᘕﾞ닶\ue4b0ᘸﾙ담\ue4b1ᘸﾌ닫\ue4a6ᘄﾖ닺\ue4af").intern(), m575("단\ue4a6ᘄﾐ답\ue4a7ᘸﾞ닫\ue4b3").intern());
                jSONObject.put(m575("단\ue4a6ᘄﾐ답\ue4a7ᘸﾞ닫\ue4b3ᘎﾛ").intern(), str2);
                jSONObject.put(m575("단\ue4a6ᘄﾐ답\ue4a7ᘸﾞ닫\ue4b3ᘉﾞ닶\ue4a6").intern(), str3);
                jSONObject.put(m575("닫\ue4b1ᘈﾛ닮\ue4a0ᘓﾠ닯\ue4baᘗﾚ").intern(), str4);
            } catch (Throwable th) {
                com.bytedance.embedapplog.util.h.a(th);
            }
            e.a(new com.bytedance.embedapplog.e.e(str5, false, jSONObject.toString()));
            return;
        }
        com.bytedance.embedapplog.util.h.b(m575("당\ue4acᘓﾗ늻\ue4b0ᘂﾜ담\ue4adᘃ\uffdf닺\ue4b3ᘗﾖ닿\ue4e3ᘆﾑ닿\ue4e3ᘔﾚ닸\ue4acᘉﾛ늻\ue4a2ᘗﾏ늻\ue4adᘆﾒ닾\ue4e3ᘎﾌ늻\ue4a6ᘊﾏ닯\ue4baᙋ\uffdf닩\ue4a6ᘓﾊ닩\ue4ad").intern(), null);
    }

    public static void onMiscEvent(@NonNull String str, @NonNull JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null || jSONObject.length() <= 0) {
            com.bytedance.embedapplog.util.h.b(m575("닸\ue4a2ᘋﾓ늻\ue4acᘉﾺ닭\ue4a6ᘉﾋ닟\ue4a2ᘓﾞ늻\ue4b4ᘎﾋ닳\ue4e3ᘎﾑ닭\ue4a2ᘋﾖ닿\ue4e3ᘗﾞ닩\ue4a2ᘊﾌ늷\ue4e3ᘕﾚ닯\ue4b6ᘕﾑ").intern(), null);
            return;
        }
        try {
            e.a(new d(str, jSONObject));
        } catch (Exception e2) {
            com.bytedance.embedapplog.util.h.c(m575("닸\ue4a2ᘋﾓ늻\ue4acᘉﾺ닭\ue4a6ᘉﾋ닟\ue4a2ᘓﾞ늻\ue4a4ᘂﾋ늻\ue4a6ᘟﾜ닾\ue4b3ᘓﾖ담\ue4adᙝ\uffdf").intern(), e2);
        }
    }

    public static void removeDataObserver(IDataObserver iDataObserver) {
        f1307d.b(iDataObserver);
    }

    public static void setAbSDKVersion(String str) {
        i iVar = sDevice;
        if (iVar != null) {
            iVar.a(str);
        }
    }

    public static void setAutoActiveState(boolean z) {
        f1305b = z;
    }

    public static void setCustomNetParams(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            sCustomNetParams.remove(str);
        } else {
            sCustomNetParams.put(str, str2);
        }
    }

    public static void setEnableLog(boolean z) {
        com.bytedance.embedapplog.util.h.f1489b = z;
    }

    public static void setEncryptAndCompress(boolean z) {
    }

    public static void setExtraParams(IExtraParams iExtraParams) {
        if (f1308e == null && iExtraParams != null) {
            f1308e = iExtraParams;
        }
    }

    public static void setHeaderInfo(HashMap<String, Object> hashMap) {
        i iVar = sDevice;
        if (iVar != null) {
            iVar.a(hashMap);
        }
    }

    public static void setIAppParam(IAppParam iAppParam) {
        sIAppParam = iAppParam;
    }

    @AnyThread
    public static void setOaidObserver(@Nullable IOaidObserver iOaidObserver) {
        b.a(iOaidObserver);
    }

    public static void setUserUniqueID(String str) {
        i iVar = sDevice;
        if (iVar != null) {
            iVar.c(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] toEncryptByte(java.lang.String r4) {
        /*
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r1 = 8192(0x2000, float:1.14794E-41)
            r0.<init>(r1)
            r1 = 0
            boolean r2 = getEncryptAndCompress()     // Catch: all -> 0x0036
            java.lang.String r3 = "닎\ue497ᘡￒ늣"
            java.lang.String r3 = m575(r3)
            java.lang.String r3 = r3.intern()
            if (r2 == 0) goto L_0x0029
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: all -> 0x0036
            r2.<init>(r0)     // Catch: all -> 0x0036
            byte[] r4 = r4.getBytes(r3)     // Catch: all -> 0x0026
            r2.write(r4)     // Catch: all -> 0x0026
            r1 = r2
            goto L_0x0030
        L_0x0026:
            r4 = move-exception
            r1 = r2
            goto L_0x0037
        L_0x0029:
            byte[] r4 = r4.getBytes(r3)     // Catch: all -> 0x0036
            r0.write(r4)     // Catch: all -> 0x0036
        L_0x0030:
            if (r1 == 0) goto L_0x0044
            r1.close()     // Catch: IOException -> 0x0040
            goto L_0x0044
        L_0x0036:
            r4 = move-exception
        L_0x0037:
            com.bytedance.embedapplog.util.h.a(r4)     // Catch: all -> 0x0054
            if (r1 == 0) goto L_0x0044
            r1.close()     // Catch: IOException -> 0x0040
            goto L_0x0044
        L_0x0040:
            r4 = move-exception
            com.bytedance.embedapplog.util.h.a(r4)
        L_0x0044:
            byte[] r4 = r0.toByteArray()
            boolean r0 = getEncryptAndCompress()
            if (r0 == 0) goto L_0x0053
            int r0 = r4.length
            byte[] r4 = com.bytedance.embedapplog.util.TTEncryptUtils.a(r4, r0)
        L_0x0053:
            return r4
        L_0x0054:
            r4 = move-exception
            if (r1 == 0) goto L_0x005f
            r1.close()     // Catch: IOException -> 0x005b
            goto L_0x005f
        L_0x005b:
            r0 = move-exception
            com.bytedance.embedapplog.util.h.a(r0)
        L_0x005f:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.AppLog.toEncryptByte(java.lang.String):byte[]");
    }

    /* renamed from: ًًٌٌٌٍَُُُِّّّٕٟٕٖٝٗ٘ٛٚ٘ٝٚٔٗٓٔٗٚٔٝٗٓٝٙٔ٘  reason: not valid java name and contains not printable characters */
    private static String m575(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45723));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58563));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5735));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍََّٟٖٕٟٖٟٜٖٟٖٟٜٓٗٙٙٞٔٛٔٛ٘ٛٝٔٓٗٚٝٔ٘ٞٞ  reason: not valid java name and contains not printable characters */
    private static int m576(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1833288711);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void setUserAgent(String str) {
        i iVar = sDevice;
        if (iVar != null) {
            iVar.b(str);
        }
    }

    public static void onEventV3(@NonNull String str, @Nullable Bundle bundle) {
        Throwable th;
        JSONObject jSONObject;
        if (bundle != null) {
            try {
            } catch (Throwable th2) {
                th = th2;
                jSONObject = null;
            }
            if (!bundle.isEmpty()) {
                jSONObject = new JSONObject();
                try {
                    for (String str2 : bundle.keySet()) {
                        jSONObject.put(str2, bundle.get(str2));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    com.bytedance.embedapplog.util.h.a(th);
                    onEventV3(str, jSONObject);
                }
                onEventV3(str, jSONObject);
            }
        }
        jSONObject = null;
        onEventV3(str, jSONObject);
    }

    public static void onEvent(String str, String str2, String str3, long j2, long j3) {
        onEvent(str, str2, str3, j2, j3, null);
    }

    @Nullable
    public static JSONObject getAbConfig() {
        if (f1304a != null) {
            return f1304a.R();
        }
        return null;
    }

    public static void onEvent(String str, String str2) {
        onEvent(m575("닮\ue4aeᘂﾑ닼").intern(), str, str2, 0L, 0L, null);
    }

    public static void onEvent(String str) {
        onEvent(m575("닮\ue4aeᘂﾑ닼").intern(), str, null, 0L, 0L, null);
    }

    public static void onInternalEventV3(@NonNull String str, @Nullable Bundle bundle, @Nullable String str2, @Nullable String str3, @NonNull String str4) {
        Throwable th;
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
            String str5 = m575("단\ue4a6ᘄﾐ답\ue4a7ᘸﾞ닫\ue4b3ᘸ").intern() + str;
            if (bundle != null) {
                try {
                } catch (Throwable th2) {
                    th = th2;
                    jSONObject = null;
                }
                if (!bundle.isEmpty()) {
                    jSONObject = new JSONObject();
                    try {
                        for (String str6 : bundle.keySet()) {
                            jSONObject.put(str6, bundle.get(str6));
                        }
                        jSONObject.put(m575("닫\ue4a2ᘕﾞ닶\ue4b0ᘸﾙ담\ue4b1ᘸﾌ닫\ue4a6ᘄﾖ닺\ue4af").intern(), m575("단\ue4a6ᘄﾐ답\ue4a7ᘸﾞ닫\ue4b3").intern());
                        jSONObject.put(m575("단\ue4a6ᘄﾐ답\ue4a7ᘸﾞ닫\ue4b3ᘎﾛ").intern(), str2);
                        jSONObject.put(m575("단\ue4a6ᘄﾐ답\ue4a7ᘸﾞ닫\ue4b3ᘉﾞ닶\ue4a6").intern(), str3);
                        jSONObject.put(m575("닫\ue4b1ᘈﾛ닮\ue4a0ᘓﾠ닯\ue4baᘗﾚ").intern(), str4);
                    } catch (Throwable th3) {
                        th = th3;
                        com.bytedance.embedapplog.util.h.a(th);
                        onEventV3(str5, jSONObject);
                        return;
                    }
                    onEventV3(str5, jSONObject);
                    return;
                }
            }
            jSONObject = null;
            onEventV3(str5, jSONObject);
            return;
        }
        com.bytedance.embedapplog.util.h.b(m575("당\ue4acᘓﾗ늻\ue4b0ᘂﾜ담\ue4adᘃ\uffdf닺\ue4b3ᘗﾖ닿\ue4e3ᘆﾑ닿\ue4e3ᘔﾚ닸\ue4acᘉﾛ늻\ue4a2ᘗﾏ늻\ue4adᘆﾒ닾\ue4e3ᘎﾌ늻\ue4a6ᘊﾏ닯\ue4baᙋ\uffdf닩\ue4a6ᘓﾊ닩\ue4ad").intern(), null);
    }
}
