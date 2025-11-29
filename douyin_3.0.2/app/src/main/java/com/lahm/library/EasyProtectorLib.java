package com.lahm.library;

import android.content.Context;
import java.net.UnknownHostException;

/* renamed from: com.lahm.library.d */
/* loaded from: classes.dex */
public class EasyProtectorLib {
    /* renamed from: a */
    public static String m12180a(Context context) {
        return SecurityCheckUtil.m12159a().m12157a(context);
    }

    /* renamed from: b */
    public static boolean m12174b(Context context) {
        return SecurityCheckUtil.m12159a().m12152b(context) || SecurityCheckUtil.m12159a().m12153b();
    }

    /* renamed from: a */
    public static boolean m12177a(String str, int i) {
        try {
            return SecurityCheckUtil.m12159a().m12154a(str, i);
        } catch (UnknownHostException e) {
            e.printStackTrace();
            return true;
        }
    }

    /* renamed from: a */
    public static boolean m12181a() {
        return SecurityCheckUtil.m12159a().m12151c();
    }

    /* renamed from: b */
    public static boolean m12175b() {
        return SecurityCheckUtil.m12159a().m12148e();
    }

    /* renamed from: c */
    public static boolean m12173c() {
        return SecurityCheckUtil.m12159a().m12147f();
    }

    /* renamed from: a */
    public static boolean m12178a(String str) {
        return SecurityCheckUtil.m12159a().m12155a(str);
    }

    /* renamed from: d */
    public static boolean m12172d() {
        return SecurityCheckUtil.m12159a().m12146g();
    }

    /* renamed from: e */
    public static void m12171e() {
        NDKUtil.m12163a((LibLoader) null);
    }

    /* renamed from: a */
    public static boolean m12179a(Context context, EmulatorCheckCallback eVar) {
        return EmulatorCheckUtil.m12169a().m12168a(context, eVar);
    }

    /* renamed from: a */
    public static boolean m12176a(String str, VirtualCheckCallback kVar) {
        return VirtualApkCheckUtil.m12141a().m12128b(str, kVar);
    }
}
