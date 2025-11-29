package com.huawei.updatesdk.p353a.p354a.p359c.p361b.p362a;

import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.huawei.updatesdk.a.a.c.b.a.c */
/* loaded from: classes.dex */
public class C3496c implements AbstractC3493a {

    /* renamed from: a */
    private static final Object f16436a = new Object();

    /* renamed from: b */
    private static C3496c f16437b;

    /* renamed from: b */
    public static C3496c m7725b() {
        C3496c cVar;
        synchronized (f16436a) {
            if (f16437b == null) {
                f16437b = new C3496c();
            }
            cVar = f16437b;
        }
        return cVar;
    }

    /* renamed from: c */
    public static Object m7724c() {
        StringBuilder sb;
        String str;
        String str2;
        try {
            Class<?> cls = Class.forName("android.telephony.MSimTelephonyManager");
            return cls.getDeclaredMethod("getDefault", new Class[0]).invoke(cls, new Object[0]);
        } catch (ClassNotFoundException e) {
            str = "MutiCardHwImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultMSimTelephonyManager wrong ");
            str2 = e.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return null;
        } catch (IllegalAccessException e2) {
            str = "MutiCardHwImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultMSimTelephonyManager wrong ");
            str2 = e2.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return null;
        } catch (IllegalArgumentException e3) {
            str = "MutiCardHwImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultMSimTelephonyManager wrong ");
            str2 = e3.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return null;
        } catch (NoSuchMethodException e4) {
            str = "MutiCardHwImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultMSimTelephonyManager wrong ");
            str2 = e4.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return null;
        } catch (InvocationTargetException e5) {
            str = "MutiCardHwImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultMSimTelephonyManager wrong ");
            str2 = e5.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return null;
        } catch (Exception e6) {
            str = "MutiCardHwImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultMSimTelephonyManager wrong ");
            str2 = e6.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return null;
        }
    }

    @Override // com.huawei.updatesdk.p353a.p354a.p359c.p361b.p362a.AbstractC3493a
    /* renamed from: a */
    public int mo7723a() {
        StringBuilder sb;
        String str;
        String str2;
        try {
            Object c = m7724c();
            if (c != null) {
                Object invoke = c.getClass().getMethod("getPreferredDataSubscription", new Class[0]).invoke(c, new Object[0]);
                if (invoke instanceof Integer) {
                    return ((Integer) invoke).intValue();
                }
            }
            return 0;
        } catch (IllegalAccessException e) {
            str = "MutiCardHwImpl";
            sb = new StringBuilder();
            sb.append(" getPreferredDataSubscription wrong ");
            str2 = e.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return -1;
        } catch (NoSuchMethodException e2) {
            str = "MutiCardHwImpl";
            sb = new StringBuilder();
            sb.append(" getPreferredDataSubscription wrong ");
            str2 = e2.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return -1;
        } catch (InvocationTargetException e3) {
            str = "MutiCardHwImpl";
            sb = new StringBuilder();
            sb.append(" getPreferredDataSubscription wrong ");
            str2 = e3.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return -1;
        }
    }
}
