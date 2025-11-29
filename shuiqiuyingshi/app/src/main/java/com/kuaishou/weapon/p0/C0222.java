package com.kuaishou.weapon.p0;

import android.app.KeyguardManager;
import android.content.Context;
import android.database.Cursor;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import com.umeng.analytics.pro.am;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ﹳﹳ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0222 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public int f689 = -1;

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
        if (r7 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0066, code lost:
        if (r7 != null) goto L31;
     */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m2317(Context context, String str) {
        Cursor cursor;
        JSONObject jSONObject = new JSONObject();
        try {
            cursor = context.getContentResolver().query(Uri.parse("content://settings/" + str), null, null, null, null);
            while (cursor.moveToNext()) {
                try {
                    String string = cursor.getString(cursor.getColumnIndex("name"));
                    String string2 = cursor.getString(cursor.getColumnIndex("value"));
                    if (!TextUtils.isEmpty(string) && !string.equals("android_id") && !TextUtils.isEmpty(string2) && string2.length() < 20) {
                        jSONObject.put(string, string2);
                    }
                } catch (Throwable unused) {
                }
            }
            cursor.close();
        } catch (Throwable unused2) {
            cursor = null;
        }
        return jSONObject;
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public static int m2318(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness", 255);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ˈ  reason: contains not printable characters */
    public static JSONObject m2319(Context context) {
        String[] strArr = {"system", "global", "secure"};
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < 3; i++) {
            try {
                String str = strArr[i];
                JSONObject m2317 = m2317(context, str);
                if (m2317 != null && m2317.length() > 0) {
                    jSONObject.put(str, m2317);
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    /* renamed from: ˉ  reason: contains not printable characters */
    private boolean m2320(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.internal.widget.LockPatternUtils");
            return ((Boolean) cls.getMethod("isSecure", new Class[0]).invoke(cls.getConstructor(Context.class).newInstance(context), new Object[0])).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public int m2321() {
        return this.f689;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean m2322(Context context) {
        return Build.VERSION.SDK_INT >= 16 ? ((KeyguardManager) context.getSystemService("keyguard")).isKeyguardSecure() : m2320(context);
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public String m2323(Context context) {
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return C0224.f692;
            }
            int streamMaxVolume = audioManager.getStreamMaxVolume(0);
            int streamVolume = audioManager.getStreamVolume(0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", streamMaxVolume + ":" + streamVolume);
            int streamMaxVolume2 = audioManager.getStreamMaxVolume(1);
            int streamVolume2 = audioManager.getStreamVolume(1);
            jSONObject.put("1", streamMaxVolume2 + ":" + streamVolume2);
            int streamMaxVolume3 = audioManager.getStreamMaxVolume(2);
            int streamVolume3 = audioManager.getStreamVolume(2);
            jSONObject.put("2", streamMaxVolume3 + ":" + streamVolume3);
            int streamMaxVolume4 = audioManager.getStreamMaxVolume(3);
            int streamVolume4 = audioManager.getStreamVolume(3);
            jSONObject.put("3", streamMaxVolume4 + ":" + streamVolume4);
            int streamMaxVolume5 = audioManager.getStreamMaxVolume(4);
            int streamVolume5 = audioManager.getStreamVolume(4);
            jSONObject.put("4", streamMaxVolume5 + ":" + streamVolume5);
            String jSONObject2 = jSONObject.toString();
            return TextUtils.isEmpty(jSONObject2) ? C0224.f694 : jSONObject2;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public boolean m2324() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public JSONObject m2325(Context context) {
        List<Sensor> sensorList;
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService(am.ac);
            if (sensorManager == null || (sensorList = sensorManager.getSensorList(-1)) == null || sensorList.size() <= 0) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            for (Sensor sensor : sensorList) {
                jSONObject.put(sensor.getName(), sensor.getVendor());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public boolean m2326(Context context) {
        return ((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public boolean m2327(Context context) {
        try {
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            return Build.VERSION.SDK_INT >= 28 ? keyguardManager.isKeyguardLocked() : keyguardManager.inKeyguardRestrictedInputMode();
        } catch (Exception unused) {
            return false;
        }
    }
}
