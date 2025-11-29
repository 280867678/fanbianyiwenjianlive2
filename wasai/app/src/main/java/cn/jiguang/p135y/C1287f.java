package cn.jiguang.p135y;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p134x.C1274c;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: cn.jiguang.y.f */
/* loaded from: classes.dex */
public class C1287f {
    /* renamed from: a */
    private static C1274c m18852a(String str, int i, List<C1274c> list) {
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            for (C1274c cVar : list) {
                if (m18853a(str, i, cVar)) {
                    return cVar;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m18856a(Context context) {
        String e = C1232d.m19097e(context, "");
        if (m18854a(e)) {
            return e;
        }
        String c = Build.VERSION.SDK_INT < 26 ? m18849c(context) : m18848d(context);
        if (!TextUtils.isEmpty(c)) {
            return c;
        }
        String c2 = C1285d.m18876c(context);
        return m18854a(c2) ? c2 : "";
    }

    /* renamed from: a */
    public static String m18855a(Context context, String str) {
        String e = C1232d.m19097e(context, "");
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        ArrayList<C1274c> b = C1285d.m18879b(context);
        if (b != null && !b.isEmpty()) {
            Iterator<C1274c> it2 = b.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C1274c next = it2.next();
                if (!TextUtils.isEmpty(next.f6409a)) {
                    str = next.f6409a;
                    break;
                }
            }
        }
        return str;
    }

    /* renamed from: a */
    private static List<C1274c> m18851a(String str, int i, List<C1274c> list, C1274c cVar) {
        if (list == null || list.isEmpty() || TextUtils.isEmpty(str) || cVar == null) {
            return null;
        }
        Iterator<C1274c> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C1274c next = it2.next();
            if (m18853a(str, i, next)) {
                next.f6410b = cVar.f6410b;
                next.f6411c = cVar.f6411c;
                break;
            }
        }
        return list;
    }

    /* renamed from: a */
    private static boolean m18854a(String str) {
        return !TextUtils.isEmpty(str) && str.trim().length() != 0 && str.length() == 14;
    }

    /* renamed from: a */
    private static boolean m18853a(String str, int i, C1274c cVar) {
        switch (i) {
            case 0:
                return str.equals(cVar.f6409a);
            case 1:
                return str.equals(cVar.f6410b);
            case 2:
                return str.equals(cVar.f6411c);
            default:
                return false;
        }
    }

    /* renamed from: b */
    public static List<C1274c> m18850b(Context context) {
        C1274c a;
        C1274c a2 = C1285d.m18883a(context);
        ArrayList<C1274c> a3 = C1288g.m18845a(context);
        ArrayList<C1274c> b = C1285d.m18879b(context);
        if (a3 != null && !a3.isEmpty()) {
            for (int size = a3.size() - 1; size >= 0; size--) {
                if (a3.get(size).m18923b()) {
                    a3.remove(size);
                }
            }
        }
        if (a3 != null && !a3.isEmpty()) {
            for (C1274c cVar : a3) {
                if (TextUtils.isEmpty(cVar.f6409a) && !TextUtils.isEmpty(cVar.f6410b)) {
                    C1274c a4 = m18852a(cVar.f6410b, 1, b);
                    if (a4 != null) {
                        cVar.f6409a = a4.f6409a;
                    }
                } else if (TextUtils.isEmpty(cVar.f6410b) && !TextUtils.isEmpty(cVar.f6409a) && (a = m18852a(cVar.f6409a, 1, b)) != null) {
                    cVar.f6410b = a.f6410b;
                    cVar.f6411c = a.f6411c;
                }
            }
            return a3;
        } else if (a2 == null || a2.m18923b()) {
            return b;
        } else {
            if (b == null || b.size() != 1) {
                C1274c a5 = m18852a(a2.f6409a, 0, b);
                return (a5 != null && TextUtils.isEmpty(a5.f6410b) && m18852a(a2.f6410b, 1, b) == null) ? m18851a(a2.f6409a, 0, b, a2) : b;
            }
            if (TextUtils.isEmpty(a2.f6409a) || !a2.f6409a.equals(b.get(0).f6409a)) {
                if (!TextUtils.isEmpty(a2.f6410b) && a2.f6410b.equals(b.get(0).f6410b)) {
                    a2.f6410b = "";
                    a2.f6411c = "";
                    if (a2.m18923b()) {
                        return b;
                    }
                }
            } else if (TextUtils.isEmpty(a2.f6410b) || a2.f6410b.equals(b.get(0).f6410b)) {
                return b;
            }
            b.add(a2);
            return b;
        }
    }

    @TargetApi(23)
    /* renamed from: c */
    private static String m18849c(Context context) {
        try {
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceSimHelper", "[getMeidForM] failed:" + th.getMessage());
        }
        if (JConstants.isAndroidQ(context, false, "do not getMeidForM") || !C1232d.m19125a(context, "android.permission.READ_PHONE_STATE")) {
            return null;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
        String str = (String) method.invoke(null, "ril.cdma.meid", "");
        if (!TextUtils.isEmpty(str) && str.trim().length() != 0) {
            return str;
        }
        String str2 = (String) method.invoke(null, "ril.gsm.imei", "");
        if (!TextUtils.isEmpty(str2)) {
            String[] split = str2.split(",");
            if (split == null || split.length <= 0) {
                String deviceId = telephonyManager.getDeviceId(0);
                if (m18854a(deviceId)) {
                    return deviceId;
                }
                String deviceId2 = telephonyManager.getDeviceId(1);
                if (m18854a(deviceId2)) {
                    return deviceId2;
                }
            } else if (m18854a(split[0])) {
                return split[0];
            } else {
                if (split.length <= 1) {
                    String deviceId3 = telephonyManager.getDeviceId(1);
                    if (m18854a(deviceId3)) {
                        return deviceId3;
                    }
                } else if (m18854a(split[1])) {
                    return split[1];
                }
            }
        } else {
            String deviceId4 = telephonyManager.getDeviceId(0);
            if (m18854a(deviceId4)) {
                return deviceId4;
            }
            String deviceId5 = telephonyManager.getDeviceId(1);
            if (m18854a(deviceId5)) {
                return deviceId5;
            }
        }
        return null;
    }

    @TargetApi(26)
    /* renamed from: d */
    private static String m18848d(Context context) {
        try {
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceSimHelper", "[getIMEIforO] failed:" + th.getMessage());
        }
        if (JConstants.isAndroidQ(context, false, "do not getIMEIforO") || !C1232d.m19125a(context, "android.permission.READ_PHONE_STATE")) {
            return null;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        String meid = telephonyManager.getMeid();
        if (!TextUtils.isEmpty(meid) && meid.trim().length() != 0) {
            return meid;
        }
        String meid2 = telephonyManager.getMeid(0);
        if (!TextUtils.isEmpty(meid2) && meid2.trim().length() != 0) {
            return meid2;
        }
        String meid3 = telephonyManager.getMeid(1);
        if (!TextUtils.isEmpty(meid3) && meid3.trim().length() != 0) {
            return meid3;
        }
        String imei = telephonyManager.getImei(0);
        if (m18854a(imei)) {
            return imei;
        }
        String imei2 = telephonyManager.getImei(1);
        if (m18854a(imei2)) {
            return imei2;
        }
        return null;
    }
}
