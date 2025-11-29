package com.lahm.library;

import android.content.Context;
import java.net.UnknownHostException;

/* compiled from: EasyProtectorLib.java */
/* loaded from: classes2.dex */
public class d {
    public static boolean a(Context context) {
        return i.g().a(context) || i.g().a();
    }

    public static String b(Context context) {
        return i.g().c(context);
    }

    public static boolean c() {
        return i.g().b();
    }

    public static boolean d() {
        return i.g().c();
    }

    public static boolean e() {
        return i.g().f();
    }

    public static boolean b() {
        return i.g().e();
    }

    public static boolean a(String str, int i) {
        try {
            return i.g().a(str, i);
        } catch (UnknownHostException e) {
            e.printStackTrace();
            return true;
        }
    }

    public static boolean a(String str) {
        return i.g().a(str);
    }

    public static void a() {
        h.b(null);
    }

    public static boolean a(Context context, e eVar) {
        return f.a().a(context, eVar);
    }

    public static boolean a(String str, k kVar) {
        return j.a().a(str, kVar);
    }
}
