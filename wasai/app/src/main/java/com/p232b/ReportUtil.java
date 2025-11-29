package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.autonavi.aps.amapapi.model.AMapLocationServer;
import com.zhihu.matisse.filter.Filter;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.b.cr */
/* loaded from: classes.dex */
public final class ReportUtil {

    /* renamed from: a */
    public SparseArray<Long> f12983a = new SparseArray<>();

    /* renamed from: b */
    public int f12984b = -1;

    /* renamed from: c */
    public long f12985c = 0;

    /* renamed from: d */
    String[] f12986d = {"ol", "cl", "gl", "ha", "bs", "ds"};

    /* renamed from: e */
    public int f12987e = -1;

    /* renamed from: f */
    public long f12988f = -1;

    /* renamed from: h */
    private static List<C2557az> f12981h = new ArrayList();

    /* renamed from: i */
    private static JSONArray f12982i = null;

    /* renamed from: g */
    static AMapLocation f12980g = null;

    /* renamed from: a */
    public static void m12055a(Context context) {
        if (context != null) {
            try {
                if (C2605cl.m12116o()) {
                    if (f12981h != null && f12981h.size() > 0) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(f12981h);
                        C2559ba.m12420a(arrayList, context);
                        f12981h.clear();
                    }
                    m12031f(context);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ReportUtil", "destroy");
            }
        }
    }

    /* renamed from: a */
    public static void m12053a(Context context, int i, int i2, long j, long j2) {
        if (i != -1 && i2 != -1 && context != null) {
            try {
                if (C2605cl.m12116o()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("param_int_first", i);
                    jSONObject.put("param_int_second", i2);
                    jSONObject.put("param_long_first", j);
                    jSONObject.put("param_long_second", j2);
                    m12044a(context, "O012", jSONObject);
                }
            } catch (Throwable th) {
                try {
                    C2607cm.m12093a(th, "ReportUtil", "applyStatisticsEx");
                } catch (Throwable th2) {
                    C2607cm.m12093a(th2, "ReportUtil", "reportServiceAliveTime");
                }
            }
        }
    }

    /* renamed from: a */
    public static void m12052a(Context context, long j, boolean z) {
        if (context != null) {
            try {
                if (C2605cl.m12116o()) {
                    int intValue = Long.valueOf(j).intValue();
                    String str = "domestic";
                    if (!z) {
                        str = "abroad";
                    }
                    m12045a(context, "O015", str, null, intValue, Filter.MAX);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ReportUtil", "reportGPSLocUseTime");
            }
        }
    }

    /* renamed from: a */
    public static void m12051a(Context context, AMapLocation aMapLocation) {
        int i;
        String str;
        if (aMapLocation != null) {
            try {
                if (!"gps".equalsIgnoreCase(aMapLocation.getProvider()) && aMapLocation.getLocationType() != 1) {
                    String str2 = "domestic";
                    if (m12043a(aMapLocation)) {
                        str2 = "abroad";
                    }
                    if (aMapLocation.getErrorCode() != 0) {
                        int errorCode = aMapLocation.getErrorCode();
                        if (errorCode != 11) {
                            switch (errorCode) {
                                case 4:
                                case 5:
                                case 6:
                                    break;
                                default:
                                    str = "cache";
                                    break;
                            }
                            i = 0;
                        }
                        str = "net";
                        i = 0;
                    } else {
                        switch (aMapLocation.getLocationType()) {
                            case 5:
                            case 6:
                                str = "net";
                                break;
                            default:
                                str = "cache";
                                break;
                        }
                        i = 1;
                    }
                    m12045a(context, "O016", str, str2, i, Filter.MAX);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ReportUtil", "reportBatting");
            }
        }
    }

    /* renamed from: a */
    public static void m12049a(Context context, ReportEntity cqVar) {
        String str;
        if (context != null) {
            try {
                if (C2605cl.m12116o()) {
                    AMapLocationServer c = cqVar.m12056c();
                    if (C2613cu.m11995a(c) && !"gps".equalsIgnoreCase(c.getProvider()) && c.getLocationType() != 1) {
                        int intValue = Long.valueOf(cqVar.m12058b() - cqVar.m12061a()).intValue();
                        boolean z = false;
                        int intValue2 = Long.valueOf(c.m12630k()).intValue();
                        switch (c.getLocationType()) {
                            case 5:
                            case 6:
                                str = "net";
                                break;
                            default:
                                str = "cache";
                                z = true;
                                break;
                        }
                        String str2 = "domestic";
                        if (m12043a(c)) {
                            str2 = "abroad";
                        }
                        if (!z) {
                            m12045a(context, "O014", str2, null, intValue2, intValue);
                        }
                        m12045a(context, "O013", str, str2, intValue, Filter.MAX);
                    }
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ReportUtil", "reportLBSLocUseTime");
            }
        }
    }

    /* renamed from: a */
    public static void m12047a(Context context, String str, int i) {
        try {
            m12046a(context, "O009", i, str);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ReportUtil", "reportDexLoadDexClass");
        }
    }

    /* renamed from: a */
    private static void m12046a(Context context, String str, int i, String str2) {
        if (context != null) {
            try {
                if (C2605cl.m12116o()) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("param_string_first", str2);
                    }
                    if (i != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_first", i);
                    }
                    m12044a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    /* renamed from: a */
    private static void m12045a(Context context, String str, String str2, String str3, int i, int i2) {
        if (context != null) {
            try {
                if (C2605cl.m12116o()) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("param_string_first", str2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObject.put("param_string_second", str3);
                    }
                    if (i != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_first", i);
                    }
                    if (i2 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_second", i2);
                    }
                    m12044a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    /* renamed from: a */
    private static void m12044a(Context context, String str, JSONObject jSONObject) {
        if (context != null) {
            try {
                if (C2605cl.m12116o()) {
                    C2557az azVar = new C2557az(context, "loc", "4.3.0", str);
                    azVar.m12426a(jSONObject.toString());
                    f12981h.add(azVar);
                    if (f12981h.size() >= 100) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(f12981h);
                        C2559ba.m12420a(arrayList, context);
                        f12981h.clear();
                    }
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ReportUtil", "applyStatistics");
            }
        }
    }

    /* renamed from: a */
    public static void m12042a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        try {
            if (f12980g == null) {
                if (!C2613cu.m11998a(aMapLocation)) {
                    f12980g = aMapLocation2;
                    return;
                }
                f12980g = aMapLocation.clone();
            }
            if (C2613cu.m11998a(f12980g) && C2613cu.m11998a(aMapLocation2)) {
                AMapLocation clone = aMapLocation2.clone();
                if (!(f12980g.getLocationType() == 1 || f12980g.getLocationType() == 9 || "gps".equalsIgnoreCase(f12980g.getProvider()) || f12980g.getLocationType() == 7 || clone.getLocationType() == 1 || clone.getLocationType() == 9 || "gps".equalsIgnoreCase(clone.getProvider()) || clone.getLocationType() == 7)) {
                    long abs = Math.abs(clone.getTime() - f12980g.getTime()) / 1000;
                    if (abs <= 0) {
                        abs = 1;
                    }
                    if (abs <= 1800) {
                        float a = C2613cu.m11997a(f12980g, clone);
                        float f = a / ((float) abs);
                        if (a > 30000.0f && f > 1000.0f) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(f12980g.getLatitude());
                            sb.append(",");
                            sb.append(f12980g.getLongitude());
                            sb.append(",");
                            sb.append(f12980g.getAccuracy());
                            sb.append(",");
                            sb.append(f12980g.getLocationType());
                            sb.append(",");
                            if (aMapLocation.getTime() != 0) {
                                sb.append(C2613cu.m12005a(f12980g.getTime(), "yyyyMMdd_HH:mm:ss:SS"));
                            } else {
                                sb.append(f12980g.getTime());
                            }
                            sb.append("#");
                            sb.append(clone.getLatitude());
                            sb.append(",");
                            sb.append(clone.getLongitude());
                            sb.append(",");
                            sb.append(clone.getAccuracy());
                            sb.append(",");
                            sb.append(clone.getLocationType());
                            sb.append(",");
                            if (clone.getTime() != 0) {
                                sb.append(C2613cu.m12005a(clone.getTime(), "yyyyMMdd_HH:mm:ss:SS"));
                            } else {
                                sb.append(clone.getTime());
                            }
                            m12040a("bigshiftstatistics", sb.toString());
                            sb.delete(0, sb.length());
                        }
                    }
                }
                f12980g = clone;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m12041a(String str, int i) {
        String valueOf = String.valueOf(i);
        String str2 = "";
        switch (i) {
            case GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE /* 2011 */:
                str2 = "ContextIsNull";
                break;
            case 2021:
                str2 = "OnlyMainWifi";
                break;
            case GLMapStaticValue.MAP_PARAMETERNAME_CLEAR_INDOORBUILDING_LAST /* 2022 */:
                str2 = "OnlyOneWifiButNotMain";
                break;
            case 2031:
                str2 = "CreateApsReqException";
                break;
            case 2041:
                str2 = "ResponseResultIsNull";
                break;
            case 2051:
                str2 = "NeedLoginNetWork\t";
                break;
            case 2052:
                str2 = "MaybeIntercepted";
                break;
            case 2053:
                str2 = "DecryptResponseException";
                break;
            case 2054:
                str2 = "ParserDataException";
                break;
            case 2061:
                str2 = "ServerRetypeError";
                break;
            case 2062:
                str2 = "ServerLocFail";
                break;
            case 2081:
                str2 = "LocalLocException";
                break;
            case 2091:
                str2 = "InitException";
                break;
            case 2101:
                str2 = "BindAPSServiceException";
                break;
            case 2102:
                str2 = "AuthClientScodeFail";
                break;
            case 2103:
                str2 = "NotConfigAPSService";
                break;
            case 2111:
                str2 = "ErrorCgiInfo";
                break;
            case 2121:
                str2 = "NotLocPermission";
                break;
            case 2131:
                str2 = "NoCgiOAndWifiInfo";
                break;
            case 2132:
                str2 = "AirPlaneModeAndWifiOff";
                break;
            case 2133:
                str2 = "NoCgiAndWifiOff";
                break;
            case 2141:
                str2 = "NoEnoughStatellites";
                break;
            case 2151:
                str2 = "MaybeMockNetLoc";
                break;
            case 2152:
                str2 = "MaybeMockGPSLoc";
                break;
        }
        m12039a(str, valueOf, str2);
    }

    /* renamed from: a */
    public static void m12040a(String str, String str2) {
        try {
            C2664k.m11673b(C2607cm.m12092b(), str2, str);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ReportUtil", "reportLog");
        }
    }

    /* renamed from: a */
    public static void m12039a(String str, String str2, String str3) {
        try {
            C2664k.m11677a(C2607cm.m12092b(), "/mobile/binary", str3, str, str2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m12038a(String str, Throwable th) {
        try {
            if (th instanceof C2626dc) {
                C2664k.m11679a(C2607cm.m12092b(), str, (C2626dc) th);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static boolean m12048a(Context context, C2651dn dnVar) {
        try {
            return C2684x.m11586b(context, dnVar);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static boolean m12043a(AMapLocation aMapLocation) {
        return C2613cu.m11998a(aMapLocation) ? !C2607cm.m12103a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) : "http://abroad.apilocate.amap.com/mobile/binary".equals(C2607cm.f12953a);
    }

    /* renamed from: b */
    public static void m12036b(Context context, AMapLocation aMapLocation) {
        int i;
        try {
            if (C2613cu.m11998a(aMapLocation)) {
                boolean z = false;
                switch (aMapLocation.getLocationType()) {
                    case 1:
                        i = 0;
                        z = true;
                        break;
                    case 2:
                    case 4:
                        i = 1;
                        z = true;
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    default:
                        i = 0;
                        break;
                    case 8:
                        i = 3;
                        z = true;
                        break;
                    case 9:
                        i = 2;
                        z = true;
                        break;
                }
                if (z) {
                    if (f12982i == null) {
                        f12982i = new JSONArray();
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("lon", C2613cu.m11977c(aMapLocation.getLongitude()));
                    jSONObject.put("lat", C2613cu.m11977c(aMapLocation.getLatitude()));
                    jSONObject.put("type", i);
                    jSONObject.put("timestamp", C2613cu.m12012a());
                    if (aMapLocation.getCoordType().equalsIgnoreCase(AMapLocation.COORD_TYPE_WGS84)) {
                        jSONObject.put("coordType", 1);
                    } else {
                        jSONObject.put("coordType", 2);
                    }
                    if (i == 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("accuracy", C2613cu.m11988b(aMapLocation.getAccuracy()));
                        jSONObject2.put("altitude", C2613cu.m11988b(aMapLocation.getAltitude()));
                        jSONObject2.put("bearing", C2613cu.m11988b(aMapLocation.getBearing()));
                        jSONObject2.put("speed", C2613cu.m11988b(aMapLocation.getSpeed()));
                        jSONObject.put("extension", jSONObject2);
                    }
                    JSONArray put = f12982i.put(jSONObject);
                    f12982i = put;
                    if (put.length() >= C2605cl.m12115p()) {
                        m12031f(context);
                    }
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ReportUtil", "recordOfflineLocLog");
        }
    }

    /* renamed from: b */
    public static void m12035b(Context context, String str, int i) {
        try {
            m12046a(context, "O010", i, str);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ReportUtil", "reportDexFunction");
        }
    }

    /* renamed from: f */
    private static void m12031f(Context context) {
        try {
            if (f12982i != null && f12982i.length() > 0) {
                C2554ay.m12429a(new C2553ax(context, C2607cm.m12092b(), f12982i.toString()), context);
                f12982i = null;
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ReportUtil", "writeOfflineLocLog");
        }
    }

    /* renamed from: a */
    public final void m12054a(Context context, int i) {
        try {
            if (this.f12984b != i) {
                if (!(this.f12984b == -1 || this.f12984b == i)) {
                    this.f12983a.append(this.f12984b, Long.valueOf((C2613cu.m11989b() - this.f12985c) + this.f12983a.get(this.f12984b, 0L).longValue()));
                }
                this.f12985c = C2613cu.m11989b() - C2611ct.m12016b(context, "pref", this.f12986d[i], 0L);
                this.f12984b = i;
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ReportUtil", "setLocationType");
        }
    }

    /* renamed from: a */
    public final void m12050a(Context context, AMapLocationClientOption aMapLocationClientOption) {
        int i;
        try {
            switch (aMapLocationClientOption.getLocationMode()) {
                case Battery_Saving:
                    i = 4;
                    break;
                case Device_Sensors:
                    i = 5;
                    break;
                case Hight_Accuracy:
                    i = 3;
                    break;
                default:
                    i = -1;
                    break;
            }
            if (this.f12987e != i) {
                if (!(this.f12987e == -1 || this.f12987e == i)) {
                    this.f12983a.append(this.f12987e, Long.valueOf((C2613cu.m11989b() - this.f12988f) + this.f12983a.get(this.f12987e, 0L).longValue()));
                }
                this.f12988f = C2613cu.m11989b() - C2611ct.m12016b(context, "pref", this.f12986d[i], 0L);
                this.f12987e = i;
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ReportUtil", "setLocationMode");
        }
    }

    /* renamed from: b */
    public final void m12037b(Context context) {
        try {
            long b = C2613cu.m11989b() - this.f12985c;
            if (this.f12984b != -1) {
                this.f12983a.append(this.f12984b, Long.valueOf(b + this.f12983a.get(this.f12984b, 0L).longValue()));
            }
            long b2 = C2613cu.m11989b() - this.f12988f;
            if (this.f12987e != -1) {
                this.f12983a.append(this.f12987e, Long.valueOf(b2 + this.f12983a.get(this.f12987e, 0L).longValue()));
            }
            for (int i = 0; i < this.f12986d.length; i++) {
                long longValue = this.f12983a.get(i, 0L).longValue();
                if (longValue > 0 && longValue > C2611ct.m12016b(context, "pref", this.f12986d[i], 0L)) {
                    C2611ct.m12021a(context, "pref", this.f12986d[i], longValue);
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ReportUtil", "saveLocationTypeAndMode");
        }
    }

    /* renamed from: c */
    public final int m12034c(Context context) {
        try {
            long b = C2611ct.m12016b(context, "pref", this.f12986d[2], 0L);
            long b2 = C2611ct.m12016b(context, "pref", this.f12986d[0], 0L);
            long b3 = C2611ct.m12016b(context, "pref", this.f12986d[1], 0L);
            if (b == 0 && b2 == 0 && b3 == 0) {
                return -1;
            }
            long j = b2 - b;
            long j2 = b3 - b;
            return b > j ? b > j2 ? 2 : 1 : j > j2 ? 0 : 1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: d */
    public final int m12033d(Context context) {
        try {
            long b = C2611ct.m12016b(context, "pref", this.f12986d[3], 0L);
            long b2 = C2611ct.m12016b(context, "pref", this.f12986d[4], 0L);
            long b3 = C2611ct.m12016b(context, "pref", this.f12986d[5], 0L);
            if (b == 0 && b2 == 0 && b3 == 0) {
                return -1;
            }
            return b > b2 ? b > b3 ? 3 : 5 : b2 > b3 ? 4 : 5;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: e */
    public final void m12032e(Context context) {
        for (int i = 0; i < this.f12986d.length; i++) {
            try {
                C2611ct.m12021a(context, "pref", this.f12986d[i], 0L);
            } catch (Throwable unused) {
                return;
            }
        }
    }
}
