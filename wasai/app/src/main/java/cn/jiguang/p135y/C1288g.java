package cn.jiguang.p135y;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p134x.C1274c;
import cn.jiguang.p136z.C1290a;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

@SuppressLint({"MissingPermission"})
/* renamed from: cn.jiguang.y.g */
/* loaded from: classes.dex */
public class C1288g {

    /* renamed from: a */
    public static final byte[] f6440a = {113, 116, 68, 115, 108, 106, 101, 114, 66, 73, 123, 109, 100, 88, 84};

    /* renamed from: b */
    private static int f6441b;

    /* renamed from: a */
    private static int m18846a(int i) {
        try {
            Method declaredMethod = Class.forName("android.telephony.SubscriptionManager").getDeclaredMethod("getSubId", Integer.TYPE);
            declaredMethod.setAccessible(true);
            int[] iArr = (int[]) declaredMethod.invoke(null, Integer.valueOf(i));
            return iArr.length > 0 ? iArr[0] : i;
        } catch (Throwable unused) {
            return i;
        }
    }

    /* renamed from: a */
    private static int m18844a(TelephonyManager telephonyManager) {
        try {
            return ((Integer) telephonyManager.getClass().getMethod("getSimCount", new Class[0]).invoke(telephonyManager, new Object[0])).intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public static ArrayList<C1274c> m18845a(Context context) {
        if (!C1199a.m19304a().m19303a(1022) || C1232d.m19121a(context, false, "do not get sim info")) {
            return null;
        }
        int i = f6441b;
        if ((i == 0 || i == 1) && m18847a()) {
            f6441b = 1;
            return m18843b(context);
        }
        int i2 = f6441b;
        if ((i2 == 0 || i2 == 2) && m18841c(context)) {
            f6441b = 2;
            return m18840d(context);
        }
        int i3 = f6441b;
        if ((i3 == 0 || i3 == 3) && m18839e(context)) {
            f6441b = 3;
            return m18838f(context);
        }
        int i4 = f6441b;
        if ((i4 == 0 || i4 == 4) && m18837g(context)) {
            f6441b = 4;
            return m18836h(context);
        }
        f6441b = 1;
        return m18843b(context);
    }

    /* renamed from: a */
    private static boolean m18847a() {
        try {
            return TelephonyManager.class.getMethod("getSimCount", new Class[0]) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    private static ArrayList<C1274c> m18843b(Context context) {
        Method method;
        Method method2;
        ArrayList<C1274c> arrayList = new ArrayList<>();
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            int a = m18844a(telephonyManager);
            if (a > 0) {
                Method method3 = null;
                if (C1199a.m19304a().m19303a(1024)) {
                    method = telephonyManager.getClass().getDeclaredMethod("getImei", Integer.TYPE);
                    method.setAccessible(true);
                } else {
                    method = null;
                }
                if (C1199a.m19304a().m19303a(1023)) {
                    method2 = telephonyManager.getClass().getDeclaredMethod("getSimSerialNumber", Integer.TYPE);
                    method2.setAccessible(true);
                } else {
                    method2 = null;
                }
                if (C1199a.m19304a().m19303a(1025)) {
                    method3 = telephonyManager.getClass().getDeclaredMethod(C1290a.m18826b(f6440a), Integer.TYPE);
                    method3.setAccessible(true);
                }
                for (int i = 0; i < a; i++) {
                    int a2 = m18846a(i);
                    C1274c cVar = new C1274c();
                    if (method != null) {
                        try {
                            if (C1199a.m19304a().m19303a(1024)) {
                                cVar.f6409a = C1285d.m18880a((String) method.invoke(telephonyManager, Integer.valueOf(i)));
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (method2 != null && C1199a.m19304a().m19303a(1023)) {
                        cVar.f6411c = (String) method2.invoke(telephonyManager, Integer.valueOf(a2));
                    }
                    if (method3 != null && C1199a.m19304a().m19303a(1025)) {
                        cVar.f6410b = (String) method3.invoke(telephonyManager, Integer.valueOf(a2));
                    }
                    arrayList.add(cVar);
                }
            }
        } catch (Throwable unused2) {
            arrayList.clear();
        }
        return arrayList;
    }

    /* renamed from: b */
    private static ArrayList<Integer> m18842b(TelephonyManager telephonyManager) {
        Field[] declaredFields;
        ArrayList<Integer> arrayList = new ArrayList<>();
        try {
            int i = 0;
            for (Field field : TelephonyManager.class.getDeclaredFields()) {
                field.setAccessible(true);
                if (TextUtils.equals(field.getType().getName(), "com.android.internal.telephony.ITelephonyRegistry") && field.get(telephonyManager) != null) {
                    arrayList.add(Integer.valueOf(i));
                    i++;
                }
            }
        } catch (Throwable unused) {
            arrayList.clear();
            arrayList.add(0);
            arrayList.add(1);
        }
        return arrayList;
    }

    /* renamed from: c */
    private static boolean m18841c(Context context) {
        try {
            m18842b((TelephonyManager) context.getSystemService("phone"));
            Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getSubscriberIdGemini", Integer.TYPE);
            Method declaredMethod2 = TelephonyManager.class.getDeclaredMethod("getDeviceIdGemini", Integer.TYPE);
            Method declaredMethod3 = TelephonyManager.class.getDeclaredMethod("getPhoneTypeGemini", Integer.TYPE);
            Field declaredField = TelephonyManager.class.getDeclaredField("mtkGeminiSupport");
            if (!(declaredMethod == null || declaredMethod2 == null || declaredMethod3 == null || declaredField == null)) {
                declaredField.setAccessible(true);
                if (((Boolean) declaredField.get(null)).booleanValue()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: d */
    private static ArrayList<C1274c> m18840d(Context context) {
        ArrayList<C1274c> arrayList = new ArrayList<>();
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            Method declaredMethod = C1199a.m19304a().m19303a(1025) ? TelephonyManager.class.getDeclaredMethod("getSubscriberIdGemini", Integer.TYPE) : null;
            Method declaredMethod2 = C1199a.m19304a().m19303a(1024) ? TelephonyManager.class.getDeclaredMethod("getDeviceIdGemini", Integer.TYPE) : null;
            Method declaredMethod3 = C1199a.m19304a().m19303a(1023) ? TelephonyManager.class.getDeclaredMethod("getSimSerialNumberGemini", Integer.TYPE) : null;
            ArrayList<Integer> b = m18842b(telephonyManager);
            for (int i = 0; i < b.size(); i++) {
                C1274c cVar = new C1274c();
                try {
                    int intValue = b.get(i).intValue();
                    if (declaredMethod != null && C1199a.m19304a().m19303a(1025)) {
                        cVar.f6410b = (String) declaredMethod.invoke(telephonyManager, Integer.valueOf(intValue));
                    }
                    if (declaredMethod2 != null && C1199a.m19304a().m19303a(1024)) {
                        cVar.f6409a = C1285d.m18880a((String) declaredMethod2.invoke(telephonyManager, Integer.valueOf(intValue)));
                    }
                    if (declaredMethod3 != null && C1199a.m19304a().m19303a(1023)) {
                        cVar.f6411c = (String) declaredMethod3.invoke(telephonyManager, Integer.valueOf(intValue));
                    }
                } catch (Throwable unused) {
                }
                arrayList.add(cVar);
            }
            return arrayList;
        } catch (Throwable unused2) {
            return null;
        }
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: e */
    private static boolean m18839e(Context context) {
        Class<?> cls;
        try {
            cls = Class.forName("android.telephony.MSimTelephonyManager");
        } catch (Throwable unused) {
        }
        return (context.getSystemService("phone_msim") == null || cls.getMethod("getDeviceId", Integer.TYPE) == null || cls.getMethod("getSubscriberId", Integer.TYPE) == null) ? false : true;
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: f */
    private static ArrayList<C1274c> m18838f(Context context) {
        ArrayList<C1274c> arrayList = new ArrayList<>();
        try {
            Class<?> cls = Class.forName("android.telephony.MSimTelephonyManager");
            Object systemService = context.getSystemService("phone_msim");
            Method method = C1199a.m19304a().m19303a(1024) ? cls.getMethod("getDeviceId", Integer.TYPE) : null;
            Method method2 = C1199a.m19304a().m19303a(1025) ? cls.getMethod("getSubscriberId", Integer.TYPE) : null;
            C1274c cVar = new C1274c();
            if (method != null) {
                try {
                    if (C1199a.m19304a().m19303a(1024)) {
                        cVar.f6409a = C1285d.m18880a((String) method.invoke(systemService, 0));
                    }
                } catch (Throwable unused) {
                }
            }
            if (method2 != null && C1199a.m19304a().m19303a(1025)) {
                cVar.f6410b = (String) method2.invoke(systemService, 0);
            }
            arrayList.add(cVar);
            C1274c cVar2 = new C1274c();
            if (method != null) {
                try {
                    if (C1199a.m19304a().m19303a(1024)) {
                        cVar2.f6409a = C1285d.m18880a((String) method.invoke(systemService, 1));
                    }
                } catch (Throwable unused2) {
                }
            }
            if (method2 != null && C1199a.m19304a().m19303a(1025)) {
                cVar2.f6410b = (String) method2.invoke(systemService, 1);
            }
            arrayList.add(cVar2);
            return arrayList;
        } catch (Throwable unused3) {
            return null;
        }
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: g */
    private static boolean m18837g(Context context) {
        Method method;
        String str;
        try {
            Class<?> cls = Class.forName("com.android.internal.telephony.PhoneFactory");
            method = cls.getMethod("getServiceName", String.class, Integer.TYPE);
            str = (String) method.invoke(cls, "phone", 1);
        } catch (Throwable unused) {
        }
        return (method == null || str == null || ((TelephonyManager) context.getSystemService(str)) == null) ? false : true;
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: h */
    private static ArrayList<C1274c> m18836h(Context context) {
        ArrayList<C1274c> arrayList = new ArrayList<>();
        try {
            Class<?> cls = Class.forName("com.android.internal.telephony.PhoneFactory");
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService((String) cls.getMethod("getServiceName", String.class, Integer.TYPE).invoke(cls, "phone", 1));
            TelephonyManager telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
            C1274c cVar = new C1274c();
            try {
                if (C1199a.m19304a().m19303a(1025)) {
                    cVar.f6410b = telephonyManager2.getSubscriberId();
                }
                if (C1199a.m19304a().m19303a(1024)) {
                    cVar.f6409a = telephonyManager2.getDeviceId();
                }
                if (C1199a.m19304a().m19303a(1023)) {
                    cVar.f6411c = telephonyManager2.getSimSerialNumber();
                }
            } catch (Throwable unused) {
            }
            arrayList.add(cVar);
            C1274c cVar2 = new C1274c();
            try {
                if (C1199a.m19304a().m19303a(1025)) {
                    cVar2.f6410b = telephonyManager.getSubscriberId();
                }
                if (C1199a.m19304a().m19303a(1024)) {
                    cVar2.f6409a = telephonyManager.getDeviceId();
                }
                if (C1199a.m19304a().m19303a(1023)) {
                    cVar2.f6411c = telephonyManager.getSimSerialNumber();
                }
            } catch (Throwable unused2) {
            }
            arrayList.add(cVar2);
            return arrayList;
        } catch (Throwable unused3) {
            return null;
        }
    }
}
