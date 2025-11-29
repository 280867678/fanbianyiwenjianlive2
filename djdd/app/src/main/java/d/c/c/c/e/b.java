package d.c.c.c.e;

import a.b.a.h0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import d.c.c.c.m.c;
import d.c.c.c.m.i;
import d.c.c.c.m.j;
import d.c.c.c.m.l;
import d.c.c.c.o;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Header.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f7543c = {"version_code", "manifest_version_code", "aid", "update_version_code"};

    /* renamed from: a  reason: collision with root package name */
    private Context f7544a;

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f7545b = new JSONObject();

    public b(Context context) {
        this.f7544a = context;
    }

    public static b a(Context context) {
        b bVar = new b(context);
        JSONObject a2 = bVar.a();
        bVar.a(a2);
        bVar.c(a2);
        bVar.d(a2);
        bVar.e(a2);
        bVar.f(a2);
        bVar.g(a2);
        bVar.b(a2);
        return bVar;
    }

    private String b() {
        try {
            StringBuilder sb = new StringBuilder();
            if (Build.VERSION.SDK_INT < 21 || Build.SUPPORTED_ABIS.length <= 0) {
                sb = new StringBuilder(Build.CPU_ABI);
            } else {
                for (int i2 = 0; i2 < Build.SUPPORTED_ABIS.length; i2++) {
                    sb.append(Build.SUPPORTED_ABIS[i2]);
                    if (i2 != Build.SUPPORTED_ABIS.length - 1) {
                        sb.append(", ");
                    }
                }
            }
            if (TextUtils.isEmpty(sb.toString())) {
                return "unknown";
            }
            return sb.toString();
        } catch (Exception e2) {
            j.b(e2);
            return "unknown";
        }
    }

    private String c() {
        String str = Build.VERSION.RELEASE;
        if (str.contains(".")) {
            return str;
        }
        return str + ".0";
    }

    private void d(JSONObject jSONObject) {
        try {
            String language = this.f7544a.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put("language", language);
            }
            String country = Locale.getDefault().getCountry();
            if (!TextUtils.isEmpty(country)) {
                jSONObject.put("region", country);
            }
            int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
            if (rawOffset < -12) {
                rawOffset = -12;
            }
            if (rawOffset > 12) {
                rawOffset = 12;
            }
            jSONObject.put("timezone", rawOffset);
        } catch (Exception unused) {
        }
    }

    private void e(JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder();
        try {
            if (c.c()) {
                sb.append("MIUI-");
            } else if (c.d()) {
                sb.append("FLYME-");
            } else {
                String a2 = c.a();
                if (c.a(a2)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(a2)) {
                    sb.append(a2);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
            if (sb.length() > 0) {
                jSONObject.put("rom", sb.toString());
            }
            jSONObject.put("rom_version", l.a());
        } catch (Throwable unused) {
        }
    }

    private void f(JSONObject jSONObject) {
        try {
            jSONObject.put("access", i.a(this.f7544a));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void g(JSONObject jSONObject) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f7544a.getSystemService("phone");
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (!TextUtils.isEmpty(networkOperatorName)) {
                    jSONObject.put("carrier", networkOperatorName);
                }
                String networkOperator = telephonyManager.getNetworkOperator();
                if (!TextUtils.isEmpty(networkOperator)) {
                    jSONObject.put("mcc_mnc", networkOperator);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void c(JSONObject jSONObject) {
        try {
            DisplayMetrics displayMetrics = this.f7544a.getResources().getDisplayMetrics();
            int i2 = displayMetrics.densityDpi;
            String str = i2 != 120 ? i2 != 240 ? i2 != 320 ? "mdpi" : "xhdpi" : "hdpi" : "ldpi";
            jSONObject.put("density_dpi", i2);
            jSONObject.put("display_density", str);
            jSONObject.put("resolution", displayMetrics.heightPixels + "x" + displayMetrics.widthPixels);
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"MissingPermission"})
    private void a(JSONObject jSONObject) {
        int i2;
        try {
            PackageInfo packageInfo = this.f7544a.getPackageManager().getPackageInfo(this.f7544a.getPackageName(), 0);
            if (packageInfo.applicationInfo != null && (i2 = packageInfo.applicationInfo.labelRes) > 0) {
                jSONObject.put("display_name", this.f7544a.getString(i2));
            }
            jSONObject.put("sdk_version", 21036);
            jSONObject.put("sdk_version_name", "2.1.0-alpha.36");
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", c());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("cpu_abi", b());
        } catch (Exception unused) {
        }
    }

    private void b(JSONObject jSONObject) {
        Map<String, Object> b2;
        Object obj;
        d.c.c.c.i.b a2 = o.a();
        if (a2 != null && jSONObject != null && (b2 = a2.b()) != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (String str : b2.keySet()) {
                    if (!TextUtils.isEmpty(str) && (obj = b2.get(str)) != null) {
                        jSONObject2.put(str, obj);
                    }
                }
                jSONObject.put("custom", jSONObject2);
            } catch (Exception e2) {
                j.b(e2);
            }
        }
    }

    public JSONObject b(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.f7545b.put("user_id", str);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this.f7545b;
    }

    public JSONObject a(@h0 Map<String, Object> map) {
        String[] strArr;
        if (map == null) {
            return this.f7545b;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!this.f7545b.has(entry.getKey())) {
                this.f7545b.put(entry.getKey(), entry.getValue());
            }
        }
        for (String str : f7543c) {
            if (map.containsKey(str)) {
                try {
                    this.f7545b.put(str, Integer.parseInt((String) map.get(str)));
                } catch (Exception unused) {
                    this.f7545b.put(str, map.get(str));
                }
            }
        }
        if (map.containsKey("version_code") && !map.containsKey("manifest_version_code")) {
            this.f7545b.put("manifest_version_code", Integer.parseInt((String) map.get("version_code")));
        }
        if (map.containsKey("iid")) {
            this.f7545b.put("udid", map.get("iid"));
            this.f7545b.remove("iid");
        }
        if (map.containsKey("version_name")) {
            this.f7545b.put("app_version", map.get("version_name"));
            this.f7545b.remove("version_name");
        }
        return this.f7545b;
    }

    public JSONObject a(String str) {
        try {
            this.f7545b.put("device_id", str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this.f7545b;
    }

    public JSONObject a() {
        return this.f7545b;
    }
}
