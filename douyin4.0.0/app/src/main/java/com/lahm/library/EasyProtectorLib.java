package com.lahm.library;

import android.content.Context;
import java.net.UnknownHostException;

/* renamed from: com.lahm.library.d */
/* loaded from: classes2.dex */
public class EasyProtectorLib {
    /* renamed from: a */
    public static String m14556a(Context context) {
        return SecurityCheckUtil.m14535a().m14533a(context);
    }

    /* renamed from: b */
    public static boolean m14550b(Context context) {
        return SecurityCheckUtil.m14535a().m14528b(context) || SecurityCheckUtil.m14535a().m14529b();
    }

    /* renamed from: a */
    public static boolean m14553a(String str, int i) {
        try {
            return SecurityCheckUtil.m14535a().m14530a(str, i);
        } catch (UnknownHostException e) {
            e.printStackTrace();
            return true;
        }
    }

    /* renamed from: a */
    public static boolean m14557a() {
        return SecurityCheckUtil.m14535a().m14527c();
    }

    /* renamed from: b */
    public static boolean m14551b() {
        return SecurityCheckUtil.m14535a().m14524e();
    }

    /* renamed from: c */
    public static boolean m14549c() {
        return SecurityCheckUtil.m14535a().m14523f();
    }

    /* renamed from: a */
    public static boolean m14554a(String str) {
        return SecurityCheckUtil.m14535a().m14531a(str);
    }

    /* renamed from: d */
    public static boolean m14548d() {
        return SecurityCheckUtil.m14535a().m14522g();
    }

    /* renamed from: e */
    public static void m14547e() {
        NDKUtil.m14539a((LibLoader) null);
    }

    /* renamed from: a */
    public static boolean m14555a(Context context, EmulatorCheckCallback eVar) {
        return EmulatorCheckUtil.m14545a().m14544a(context, eVar);
    }

    /* renamed from: a */
    public static boolean m14552a(String str, VirtualCheckCallback kVar) {
        return VirtualApkCheckUtil.m14517a().m14504b(str, kVar);
    }
}
