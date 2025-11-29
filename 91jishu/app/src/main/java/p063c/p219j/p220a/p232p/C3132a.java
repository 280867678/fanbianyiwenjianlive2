package p063c.p219j.p220a.p232p;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p063c.p219j.p220a.p223m.AbstractC3116a;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;

/* renamed from: c.j.a.p.a */
/* loaded from: classes.dex */
public class C3132a {

    /* renamed from: a */
    public static int f13116a = 1;

    /* renamed from: b */
    public static int f13117b = 1;

    /* renamed from: c */
    public static long f13118c = 1;

    /* renamed from: d */
    public static int f13119d = 1;

    /* renamed from: e */
    public static int f13120e = -1;

    /* renamed from: f */
    public static int f13121f = -1;

    /* renamed from: g */
    public static WeakReference<View> f13122g = null;

    /* renamed from: h */
    public static WeakReference<View> f13123h = null;

    /* renamed from: i */
    public static boolean f13124i = false;

    /* renamed from: j */
    public static boolean f13125j = false;

    /* renamed from: k */
    public static ArrayList<C3124c> f13126k = new ArrayList<>();

    /* renamed from: l */
    public static boolean f13127l = false;

    /* renamed from: m */
    public static boolean f13128m = false;

    /* renamed from: n */
    public static String f13129n = "";

    /* renamed from: o */
    public static boolean f13130o = false;

    /* renamed from: p */
    public static String f13131p = null;

    /* renamed from: q */
    public static boolean f13132q = false;

    /* renamed from: r */
    public static int f13133r = 1;

    /* renamed from: s */
    public static boolean f13134s = false;

    /* renamed from: t */
    public static boolean f13135t = true;

    /* renamed from: u */
    public static List<String> f13136u = new ArrayList();

    /* renamed from: v */
    public static boolean f13137v = false;

    /* renamed from: w */
    public static boolean f13138w = false;

    /* renamed from: x */
    public static boolean f13139x = true;

    /* renamed from: y */
    public static long f13140y = 0;

    /* renamed from: z */
    public static long f13141z = Long.MAX_VALUE;

    /* renamed from: A */
    public static AbstractC3116a f13115A = null;

    /* renamed from: a */
    public static void m15001a() {
        f13116a = 1;
        f13117b = 1;
        f13118c = 1L;
        f13119d = 1;
        f13120e = -1;
        f13121f = -1;
        f13122g = null;
        f13123h = null;
        f13124i = false;
        f13125j = false;
        f13126k.clear();
        f13127l = false;
        f13128m = false;
        f13129n = "";
        f13130o = false;
        f13133r = 1;
        f13132q = false;
        f13134s = false;
        f13135t = true;
        f13136u = new ArrayList();
        f13137v = false;
        f13138w = false;
        f13139x = true;
        f13140y = 0L;
        f13141z = Long.MAX_VALUE;
    }

    /* renamed from: b */
    public static boolean m15000b() {
        WeakReference<View> weakReference = f13123h;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* renamed from: c */
    public static boolean m14999c() {
        WeakReference<View> weakReference = f13122g;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* renamed from: d */
    public static boolean m14998d() {
        return f13133r == 1;
    }

    /* renamed from: e */
    public static boolean m14997e(String str) {
        String lowerCase = str.toLowerCase();
        for (String str2 : f13136u) {
            if (lowerCase.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m14996f() {
        return f13136u.size() == 1 && f13136u.get(0).equals("video");
    }
}
