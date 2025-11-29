package com.huawei.updatesdk.p353a.p354a.p359c.p361b.p362a;

import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p354a.p359c.p361b.p362a.AbstractC3493a;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.huawei.updatesdk.a.a.c.b.a.b */
/* loaded from: classes.dex */
public class C3495b {

    /* renamed from: a */
    private static AbstractC3493a.EnumC3494a f16434a = AbstractC3493a.EnumC3494a.MODE_SUPPORT_UNKNOWN;

    /* renamed from: b */
    private static AbstractC3493a f16435b;

    /* renamed from: a */
    public static AbstractC3493a m7729a() {
        m7728b();
        f16435b = f16434a == AbstractC3493a.EnumC3494a.MODE_SUPPORT_MTK_GEMINI ? C3497d.m7722b() : C3496c.m7725b();
        return f16435b;
    }

    /* renamed from: b */
    public static boolean m7728b() {
        AbstractC3493a.EnumC3494a aVar;
        if (f16434a == AbstractC3493a.EnumC3494a.MODE_SUPPORT_UNKNOWN) {
            if (m7726d()) {
                aVar = AbstractC3493a.EnumC3494a.MODE_SUPPORT_MTK_GEMINI;
            } else if (m7727c()) {
                aVar = AbstractC3493a.EnumC3494a.MODE_SUPPORT_HW_GEMINI;
            } else {
                f16434a = AbstractC3493a.EnumC3494a.MODE_NOT_SUPPORT_GEMINI;
            }
            f16434a = aVar;
            return true;
        } else if (f16434a == AbstractC3493a.EnumC3494a.MODE_SUPPORT_HW_GEMINI || f16434a == AbstractC3493a.EnumC3494a.MODE_SUPPORT_MTK_GEMINI) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m7727c() {
        StringBuilder sb;
        String str;
        String str2;
        boolean z = false;
        try {
            Object c = C3496c.m7724c();
            if (c != null) {
                Object invoke = c.getClass().getMethod("isMultiSimEnabled", new Class[0]).invoke(c, new Object[0]);
                if (invoke instanceof Boolean) {
                    z = ((Boolean) invoke).booleanValue();
                }
            }
        } catch (IllegalAccessException e) {
            str = "mutiCardFactory";
            sb = new StringBuilder();
            sb.append("MSimTelephonyManager.getDefault().isMultiSimEnabled()");
            str2 = e.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            C3484a.m7781a("mutiCardFactory", "isHwGeminiSupport1 " + z);
            return z;
        } catch (NoSuchMethodException e2) {
            str = "mutiCardFactory";
            sb = new StringBuilder();
            sb.append("MSimTelephonyManager.getDefault().isMultiSimEnabled()?");
            str2 = e2.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            C3484a.m7781a("mutiCardFactory", "isHwGeminiSupport1 " + z);
            return z;
        } catch (InvocationTargetException e3) {
            str = "mutiCardFactory";
            sb = new StringBuilder();
            sb.append("MSimTelephonyManager.getDefault().isMultiSimEnabled()");
            str2 = e3.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            C3484a.m7781a("mutiCardFactory", "isHwGeminiSupport1 " + z);
            return z;
        }
        C3484a.m7781a("mutiCardFactory", "isHwGeminiSupport1 " + z);
        return z;
    }

    /* renamed from: d */
    private static boolean m7726d() {
        boolean z;
        StringBuilder sb;
        String str;
        String str2;
        try {
            Field declaredField = Class.forName("com.mediatek.common.featureoption.FeatureOption").getDeclaredField("MTK_GEMINI_SUPPORT");
            declaredField.setAccessible(true);
            z = declaredField.getBoolean(null);
        } catch (ClassNotFoundException e) {
            str = "mutiCardFactory";
            sb = new StringBuilder();
            sb.append("FeatureOption.MTK_GEMINI_SUPPORT");
            str2 = e.toString();
            sb.append(str2);
            C3484a.m7779b(str, sb.toString());
            z = false;
            C3484a.m7781a("mutiCardFactory", "isMtkGeminiSupport " + z);
            return z;
        } catch (IllegalAccessException e2) {
            str = "mutiCardFactory";
            sb = new StringBuilder();
            sb.append("FeatureOption.MTK_GEMINI_SUPPORT");
            str2 = e2.toString();
            sb.append(str2);
            C3484a.m7779b(str, sb.toString());
            z = false;
            C3484a.m7781a("mutiCardFactory", "isMtkGeminiSupport " + z);
            return z;
        } catch (NoSuchFieldException e3) {
            str = "mutiCardFactory";
            sb = new StringBuilder();
            sb.append("FeatureOption.MTK_GEMINI_SUPPORT");
            str2 = e3.toString();
            sb.append(str2);
            C3484a.m7779b(str, sb.toString());
            z = false;
            C3484a.m7781a("mutiCardFactory", "isMtkGeminiSupport " + z);
            return z;
        } catch (Exception e4) {
            str = "mutiCardFactory";
            sb = new StringBuilder();
            sb.append("FeatureOption.MTK_GEMINI_SUPPORT");
            str2 = e4.toString();
            sb.append(str2);
            C3484a.m7779b(str, sb.toString());
            z = false;
            C3484a.m7781a("mutiCardFactory", "isMtkGeminiSupport " + z);
            return z;
        }
        C3484a.m7781a("mutiCardFactory", "isMtkGeminiSupport " + z);
        return z;
    }
}
