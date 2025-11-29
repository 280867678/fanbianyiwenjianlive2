package p063c.p219j.p220a.p232p;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p063c.p219j.p220a.p223m.AbstractC3098a;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;

/* renamed from: c.j.a.p.a */
/* loaded from: classes.dex */
public class C3114a {

    /* renamed from: a */
    public static int f13110a = 1;

    /* renamed from: b */
    public static int f13111b = 1;

    /* renamed from: c */
    public static long f13112c = 1;

    /* renamed from: d */
    public static int f13113d = 1;

    /* renamed from: e */
    public static int f13114e = -1;

    /* renamed from: f */
    public static int f13115f = -1;

    /* renamed from: g */
    public static WeakReference<View> f13116g = null;

    /* renamed from: h */
    public static WeakReference<View> f13117h = null;

    /* renamed from: i */
    public static boolean f13118i = false;

    /* renamed from: j */
    public static boolean f13119j = false;

    /* renamed from: k */
    public static ArrayList<C3106c> f13120k = new ArrayList<>();

    /* renamed from: l */
    public static boolean f13121l = false;

    /* renamed from: m */
    public static boolean f13122m = false;

    /* renamed from: n */
    public static String f13123n = "";

    /* renamed from: o */
    public static boolean f13124o = false;

    /* renamed from: p */
    public static String f13125p = null;

    /* renamed from: q */
    public static boolean f13126q = false;

    /* renamed from: r */
    public static int f13127r = 1;

    /* renamed from: s */
    public static boolean f13128s = false;

    /* renamed from: t */
    public static boolean f13129t = true;

    /* renamed from: u */
    public static List<String> f13130u = new ArrayList();

    /* renamed from: v */
    public static boolean f13131v = false;

    /* renamed from: w */
    public static boolean f13132w = false;

    /* renamed from: x */
    public static boolean f13133x = true;

    /* renamed from: y */
    public static long f13134y = 0;

    /* renamed from: z */
    public static long f13135z = Long.MAX_VALUE;

    /* renamed from: A */
    public static AbstractC3098a f13109A = null;

    /* renamed from: a */
    public static void m14763a() {
        f13110a = 1;
        f13111b = 1;
        f13112c = 1L;
        f13113d = 1;
        f13114e = -1;
        f13115f = -1;
        f13116g = null;
        f13117h = null;
        f13118i = false;
        f13119j = false;
        f13120k.clear();
        f13121l = false;
        f13122m = false;
        f13123n = "";
        f13124o = false;
        f13127r = 1;
        f13126q = false;
        f13128s = false;
        f13129t = true;
        f13130u = new ArrayList();
        f13131v = false;
        f13132w = false;
        f13133x = true;
        f13134y = 0L;
        f13135z = Long.MAX_VALUE;
    }

    /* renamed from: b */
    public static boolean m14764b() {
        WeakReference<View> weakReference = f13117h;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* renamed from: c */
    public static boolean m14765c() {
        WeakReference<View> weakReference = f13116g;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* renamed from: d */
    public static boolean m14766d() {
        return f13127r == 1;
    }

    /* renamed from: e */
    public static boolean m14767e(String str) {
        String lowerCase = str.toLowerCase();
        for (String str2 : f13130u) {
            if (lowerCase.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m14768f() {
        return f13130u.size() == 1 && f13130u.get(0).equals("video");
    }
}
