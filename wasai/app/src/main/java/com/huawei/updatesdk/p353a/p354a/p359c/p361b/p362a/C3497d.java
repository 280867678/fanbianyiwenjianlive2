package com.huawei.updatesdk.p353a.p354a.p359c.p361b.p362a;

import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.huawei.updatesdk.a.a.c.b.a.d */
/* loaded from: classes.dex */
public final class C3497d implements AbstractC3493a {

    /* renamed from: a */
    private static final Object f16438a = new Object();

    /* renamed from: b */
    private static C3497d f16439b;

    private C3497d() {
    }

    /* renamed from: b */
    public static C3497d m7722b() {
        C3497d dVar;
        synchronized (f16438a) {
            if (f16439b == null) {
                f16439b = new C3497d();
            }
            dVar = f16439b;
        }
        return dVar;
    }

    /* renamed from: c */
    private static Object m7721c() {
        StringBuilder sb;
        String str;
        String str2;
        try {
            Class<?> cls = Class.forName("com.mediatek.telephony.TelephonyManagerEx");
            return cls.getDeclaredMethod("getDefault", new Class[0]).invoke(cls, new Object[0]);
        } catch (ClassNotFoundException e) {
            str = "mutiCardMTKImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            str2 = e.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return null;
        } catch (IllegalAccessException e2) {
            str = "mutiCardMTKImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            str2 = e2.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return null;
        } catch (IllegalArgumentException e3) {
            str = "mutiCardMTKImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            str2 = e3.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return null;
        } catch (NoSuchMethodException e4) {
            str = "mutiCardMTKImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            str2 = e4.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return null;
        } catch (SecurityException e5) {
            str = "mutiCardMTKImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            str2 = e5.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return null;
        } catch (InvocationTargetException e6) {
            str = "mutiCardMTKImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            str2 = e6.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return null;
        } catch (Exception e7) {
            str = "mutiCardMTKImpl";
            sb = new StringBuilder();
            sb.append(" getDefaultTelephonyManagerEx wrong ");
            str2 = e7.toString();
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
        Object c = m7721c();
        if (c != null) {
            try {
                Object invoke = c.getClass().getMethod("getPreferredDataSubscription", new Class[0]).invoke(c, new Object[0]);
                if (invoke instanceof Integer) {
                    return ((Integer) invoke).intValue();
                }
            } catch (IllegalAccessException e) {
                str = "mutiCardMTKImpl";
                sb = new StringBuilder();
                sb.append(" getPreferredDataSubscription wrong ");
                str2 = e.toString();
                sb.append(str2);
                C3484a.m7777d(str, sb.toString());
                return -1;
            } catch (NoSuchMethodException e2) {
                str = "mutiCardMTKImpl";
                sb = new StringBuilder();
                sb.append(" getPreferredDataSubscription wrong ");
                str2 = e2.toString();
                sb.append(str2);
                C3484a.m7777d(str, sb.toString());
                return -1;
            } catch (InvocationTargetException e3) {
                str = "mutiCardMTKImpl";
                sb = new StringBuilder();
                sb.append(" getPreferredDataSubscription wrong ");
                str2 = e3.toString();
                sb.append(str2);
                C3484a.m7777d(str, sb.toString());
                return -1;
            }
        }
        return 0;
    }
}
