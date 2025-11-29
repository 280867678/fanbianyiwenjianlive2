package p063c.p221k.p222a.p234p;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p063c.p221k.p222a.p225m.AbstractC3140a;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;

/* renamed from: c.k.a.p.a */
/* loaded from: classes.dex */
public class C3156a {

    /* renamed from: a */
    public static int f13144a = 1;

    /* renamed from: b */
    public static int f13145b = 1;

    /* renamed from: c */
    public static long f13146c = 1;

    /* renamed from: d */
    public static int f13147d = 1;

    /* renamed from: e */
    public static int f13148e = -1;

    /* renamed from: f */
    public static int f13149f = -1;

    /* renamed from: g */
    public static WeakReference<View> f13150g = null;

    /* renamed from: h */
    public static WeakReference<View> f13151h = null;

    /* renamed from: i */
    public static boolean f13152i = false;

    /* renamed from: j */
    public static boolean f13153j = false;

    /* renamed from: k */
    public static ArrayList<C3148c> f13154k = new ArrayList<>();

    /* renamed from: l */
    public static boolean f13155l = false;

    /* renamed from: m */
    public static boolean f13156m = false;

    /* renamed from: n */
    public static String f13157n = "";

    /* renamed from: o */
    public static boolean f13158o = false;

    /* renamed from: p */
    public static String f13159p = null;

    /* renamed from: q */
    public static boolean f13160q = false;

    /* renamed from: r */
    public static int f13161r = 1;

    /* renamed from: s */
    public static boolean f13162s = false;

    /* renamed from: t */
    public static boolean f13163t = true;

    /* renamed from: u */
    public static List<String> f13164u = new ArrayList();

    /* renamed from: v */
    public static boolean f13165v = false;

    /* renamed from: w */
    public static boolean f13166w = false;

    /* renamed from: x */
    public static boolean f13167x = true;

    /* renamed from: y */
    public static long f13168y = 0;

    /* renamed from: z */
    public static long f13169z = Long.MAX_VALUE;

    /* renamed from: A */
    public static AbstractC3140a f13143A = null;

    /* renamed from: a */
    public static void m16002a() {
        f13144a = 1;
        f13145b = 1;
        f13146c = 1L;
        f13147d = 1;
        f13148e = -1;
        f13149f = -1;
        f13150g = null;
        f13151h = null;
        f13152i = false;
        f13153j = false;
        f13154k.clear();
        f13155l = false;
        f13156m = false;
        f13157n = "";
        f13158o = false;
        f13161r = 1;
        f13160q = false;
        f13162s = false;
        f13163t = true;
        f13164u = new ArrayList();
        f13165v = false;
        f13166w = false;
        f13167x = true;
        f13168y = 0L;
        f13169z = Long.MAX_VALUE;
    }

    /* renamed from: b */
    public static boolean m16001b() {
        WeakReference<View> weakReference = f13151h;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* renamed from: c */
    public static boolean m16000c() {
        WeakReference<View> weakReference = f13150g;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* renamed from: d */
    public static boolean m15999d() {
        return f13161r == 1;
    }

    /* renamed from: e */
    public static boolean m15998e(String str) {
        String lowerCase = str.toLowerCase();
        for (String str2 : f13164u) {
            if (lowerCase.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m15997f() {
        return f13164u.size() == 1 && f13164u.get(0).equals("video");
    }
}
