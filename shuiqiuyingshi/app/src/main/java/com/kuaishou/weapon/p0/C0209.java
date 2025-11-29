package com.kuaishou.weapon.p0;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.hardware.Camera;
import android.location.Location;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ᴵᴵ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0209 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static final String f611 = "de.robv.android.xposed.XposedHelpers";

    /* renamed from: ʼ  reason: contains not printable characters */
    public static final String f612 = "de.robv.android.xposed.XposedBridge";

    /* renamed from: ʽ  reason: contains not printable characters */
    public static final String f613 = "com.elderdrivers.riru.edxp.config.EdXpConfigGlobal";

    /* renamed from: ʻ  reason: contains not printable characters */
    private boolean m2237(Context context, String str, Set set) {
        TelephonyManager telephonyManager;
        try {
            if (set.size() <= 0 || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                return false;
            }
            return m2238(telephonyManager.getClass(), str, set);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    private boolean m2238(Class cls, String str, Set set) {
        if (str != null) {
            try {
                if (set.size() > 0 && set.toString().contains(str)) {
                    if (set.toString().contains(cls.getName())) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    private boolean m2239(Method method) {
        return method != null && Modifier.isNative(method.getModifiers());
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public int m2240(Context context, int i, Set set) {
        String str;
        boolean m2237;
        Class cls;
        String str2;
        try {
            if (ClassLoader.getSystemClassLoader() == null) {
                return 0;
            }
            switch (i) {
                case 13:
                    str = "getDeviceId";
                    m2237 = m2237(context, str, set);
                    return m2237 ? 1 : 0;
                case 14:
                    str = "getSubscriberId";
                    m2237 = m2237(context, str, set);
                    return m2237 ? 1 : 0;
                case 15:
                    str = "getSimSerialNumber";
                    m2237 = m2237(context, str, set);
                    return m2237 ? 1 : 0;
                case 16:
                    cls = Settings.Secure.class;
                    str2 = "getString";
                    m2237 = m2238(cls, str2, set);
                    return m2237 ? 1 : 0;
                case 17:
                    cls = StringBuilder.class;
                    str2 = "toString";
                    m2237 = m2238(cls, str2, set);
                    return m2237 ? 1 : 0;
                case 18:
                    cls = Method.class;
                    str2 = "invoke";
                    m2237 = m2238(cls, str2, set);
                    return m2237 ? 1 : 0;
                case 19:
                    cls = WifiInfo.class;
                    str2 = "getMacAddress";
                    m2237 = m2238(cls, str2, set);
                    return m2237 ? 1 : 0;
                case 20:
                    cls = WifiInfo.class;
                    str2 = "getSSID";
                    m2237 = m2238(cls, str2, set);
                    return m2237 ? 1 : 0;
                case 21:
                    cls = WifiInfo.class;
                    str2 = "getBSSID";
                    m2237 = m2238(cls, str2, set);
                    return m2237 ? 1 : 0;
                default:
                    return 0;
            }
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m2241() {
        JSONObject jSONObject;
        boolean z;
        try {
            jSONObject = new JSONObject();
            z = true;
            boolean m2243 = m2243(Cipher.class, "doFinal", byte[].class);
            int i = m2243 ? 1 : 0;
            int i2 = m2243 ? 1 : 0;
            jSONObject.put("0", i);
            boolean m22432 = m2243(SecureRandom.class, "setSeed", byte[].class);
            jSONObject.put("1", m22432 ? 1 : 0);
            if (m22432) {
                m2243 = true;
            }
            boolean m22433 = m2243(MessageDigest.class, "update", byte[].class);
            jSONObject.put("2", m22433 ? 1 : 0);
            if (m22433) {
                m2243 = true;
            }
            boolean m22434 = m2243(MessageDigest.class, "getInstance", String.class);
            jSONObject.put("3", m22434 ? 1 : 0);
            if (m22434) {
                m2243 = true;
            }
            boolean m22435 = m2243(Uri.class, "parse", String.class);
            jSONObject.put("4", m22435 ? 1 : 0);
            if (m22435) {
                m2243 = true;
            }
            boolean m22436 = m2243(SQLiteDatabase.class, "execSQL", String.class);
            jSONObject.put("5", m22436 ? 1 : 0);
            if (m22436) {
                m2243 = true;
            }
            boolean m22437 = m2243(Activity.class, "finish", new Class[0]);
            jSONObject.put("6", m22437 ? 1 : 0);
            if (!m22437) {
                boolean z2 = m2243 ? 1 : 0;
                Object[] objArr = m2243 ? 1 : 0;
                Object[] objArr2 = m2243 ? 1 : 0;
                z = z2;
            }
        } catch (Exception unused) {
        }
        if (z) {
            return jSONObject;
        }
        return null;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m2242(Set set) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (ClassLoader.getSystemClassLoader() != null && set.size() > 0) {
                jSONObject.put("0", m2238(Class.class, "forName", set) ? 1 : 0);
                jSONObject.put("1", m2238(ClassLoader.class, "loadClass", set) ? 1 : 0);
                jSONObject.put("2", m2238(Throwable.class, "getStackTrace", set) ? 1 : 0);
                jSONObject.put("3", m2238(PackageManager.class, C0217.m2290("Z2V0SW5zdGFsbGVkUGFja2FnZXM=", 2), set) ? 1 : 0);
                jSONObject.put("4", m2238(PackageManager.class, C0217.m2290("Z2V0SW5zdGFsbGVkQXBwbGljYXRpb25z", 2), set) ? 1 : 0);
                jSONObject.put("5", m2238(ActivityManager.class, "getRunningServices", set) ? 1 : 0);
                jSONObject.put("6", m2238(JSONObject.class, "toString", set) ? 1 : 0);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean m2243(Class cls, String str, Class<?>... clsArr) {
        try {
            return m2239(C0204.m2176(cls, str, clsArr));
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public Set m2244(Set set) {
        HashSet hashSet = new HashSet();
        for (Object obj : set) {
            if (obj instanceof String) {
                if (obj != null) {
                    String str = (String) obj;
                    if (!str.startsWith("android.app.ResourcesManager#") && !str.startsWith("android.view.LayoutInflater#")) {
                    }
                }
                hashSet.add(obj);
            } else if (obj instanceof Method) {
                obj = ((Method) obj).getName();
                hashSet.add(obj);
            }
        }
        return hashSet;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public JSONObject m2245() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", m2243(TelephonyManager.class, "getDeviceId", new Class[0]) ? 1 : 0);
            jSONObject.put("1", m2243(TelephonyManager.class, "getSubscriberId", new Class[0]) ? 1 : 0);
            jSONObject.put("2", m2243(TelephonyManager.class, "getSimSerialNumber", new Class[0]) ? 1 : 0);
            jSONObject.put("3", m2243(Location.class, "getLatitude", new Class[0]) ? 1 : 0);
            jSONObject.put("4", m2243(Location.class, "getLongitude", new Class[0]) ? 1 : 0);
            if (Build.VERSION.SDK_INT >= 26) {
                jSONObject.put("5", m2243(Build.class, "getSerial", new Class[0]) ? 1 : 0);
            } else {
                jSONObject.put("5", 0);
            }
            jSONObject.put("6", m2243(WifiInfo.class, "getMacAddress", new Class[0]) ? 1 : 0);
            jSONObject.put("7", m2243(WifiInfo.class, "getBSSID", new Class[0]) ? 1 : 0);
            jSONObject.put("8", m2243(WifiInfo.class, "getRssi", new Class[0]) ? 1 : 0);
            jSONObject.put("9", m2243(Class.class, "forName", String.class) ? 1 : 0);
            jSONObject.put("10", m2243(ActivityManager.class, "getRunningServices", Integer.TYPE) ? 1 : 0);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public JSONObject m2246() {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean m2243 = m2243(MediaRecorder.class, "setOutputFile", String.class);
            if (m2243) {
                jSONObject.put("0", m2243 ? 1 : 0);
            }
            boolean m22432 = m2243(Camera.class, "takePicture", Camera.ShutterCallback.class, Camera.PictureCallback.class, Camera.PictureCallback.class);
            if (m22432) {
                jSONObject.put("1", m22432 ? 1 : 0);
            }
            boolean m22433 = m2243(MediaPlayer.class, "setDataSource", Context.class, Uri.class);
            if (m22433) {
                jSONObject.put("2", m22433 ? 1 : 0);
            }
            if (jSONObject.length() <= 0) {
                return null;
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public JSONObject m2247() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            boolean m2243 = m2243(JSONObject.class, "toString", new Class[0]);
            if (m2243) {
                jSONObject.put("0", m2243 ? 1 : 0);
            }
            boolean m22432 = m2243(TextUtils.class, "isEmpty", CharSequence.class);
            if (m22432) {
                jSONObject.put("1", m22432 ? 1 : 0);
            }
            boolean m22433 = m2243(JSONArray.class, "toString", new Class[0]);
            if (m22433) {
                jSONObject.put("2", m22433 ? 1 : 0);
            }
            boolean m22434 = m2243(Cipher.class, "doFinal", byte[].class);
            if (m22434) {
                jSONObject.put("3", m22434 ? 1 : 0);
            }
            boolean m22435 = m2243(ByteArrayOutputStream.class, "toByteArray", new Class[0]);
            if (m22435) {
                jSONObject.put("4", m22435 ? 1 : 0);
            }
            boolean m22436 = m2243(FileOutputStream.class, "write", byte[].class);
            if (m22436) {
                jSONObject.put("5", m22436 ? 1 : 0);
            }
            boolean m22437 = m2243(HttpURLConnection.class, "setRequestProperty", String.class, String.class);
            if (m22437) {
                jSONObject.put("6", m22437 ? 1 : 0);
            }
        } catch (Exception unused) {
        }
        if (jSONObject.length() > 0) {
            return jSONObject;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0087, code lost:
        if (r4 != null) goto L31;
     */
    /* renamed from: ʿ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Set<String> m2248() {
        BufferedReader bufferedReader;
        HashSet hashSet = new HashSet();
        BufferedReader bufferedReader2 = null;
        try {
            HashSet<String> hashSet2 = new HashSet();
            bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/maps"));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    } else if (readLine.endsWith(".so") || readLine.endsWith(".jar")) {
                        hashSet2.add(readLine.substring(readLine.lastIndexOf(" ") + 1));
                    }
                } catch (Exception unused) {
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            }
            bufferedReader.close();
            for (String str : hashSet2) {
                if (str.contains("com.saurik.substrate") || str.contains("XposedBridge.jar")) {
                    hashSet.add(str);
                }
            }
        } catch (Exception unused3) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedReader.close();
        } catch (Exception unused4) {
        }
        if (hashSet.size() > 0) {
            return hashSet;
        }
        return null;
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public Set<String> m2249() {
        Set keySet;
        try {
            Class<?> loadClass = ClassLoader.getSystemClassLoader().loadClass(f612);
            if (loadClass == null) {
                return null;
            }
            Field declaredField = loadClass.getDeclaredField("sHookedMethodCallbacks");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(loadClass);
            if (map != null && (keySet = map.keySet()) != null && keySet.size() > 0) {
                return m2244(keySet);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ˈ  reason: contains not printable characters */
    public Set<String> m2250() {
        Set keySet;
        try {
            Class<?> loadClass = ClassLoader.getSystemClassLoader().loadClass(f611);
            if (loadClass == null) {
                return null;
            }
            Field declaredField = loadClass.getDeclaredField("methodCache");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(loadClass);
            if (map != null && (keySet = map.keySet()) != null && keySet.size() > 0) {
                return m2244(keySet);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
