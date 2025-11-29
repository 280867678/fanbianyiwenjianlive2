package p063c.p219j.p220a.p231o;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;
import p063c.p219j.p220a.p232p.C3132a;

/* renamed from: c.j.a.o.a */
/* loaded from: classes.dex */
public class C3131a {

    /* renamed from: a */
    public static ArrayList<C3124c> f13114a = new ArrayList<>();

    /* renamed from: a */
    public static int m15015a(C3124c c3124c) {
        if (C3132a.f13121f != -1 || C3132a.f13120e != -1) {
            int m15007i = m15007i();
            if (c3124c.f13096d.contains("video") && m15007i >= C3132a.f13121f) {
                return -2;
            }
            int size = f13114a.size() - m15007i;
            if (!c3124c.f13096d.contains("video") && size >= C3132a.f13120e) {
                return -1;
            }
        }
        c3124c.f13102j = true;
        f13114a.add(c3124c);
        return 0;
    }

    /* renamed from: b */
    public static void m15014b() {
        f13114a.clear();
    }

    /* renamed from: c */
    public static int m15013c() {
        return f13114a.size();
    }

    /* renamed from: d */
    public static long m15012d(int i) {
        return f13114a.get(i).f13100h;
    }

    /* renamed from: e */
    public static String m15011e(int i) {
        return f13114a.get(i).f13095c;
    }

    /* renamed from: f */
    public static String m15010f(int i) {
        return f13114a.get(i).f13096d;
    }

    /* renamed from: g */
    public static Uri m15009g(int i) {
        return f13114a.get(i).f13093a;
    }

    /* renamed from: h */
    public static String m15008h(C3124c c3124c) {
        return String.valueOf(f13114a.indexOf(c3124c) + 1);
    }

    /* renamed from: i */
    private static int m15007i() {
        Iterator<C3124c> it = f13114a.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().f13096d.contains("video")) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: j */
    public static boolean m15006j() {
        return f13114a.isEmpty();
    }

    /* renamed from: k */
    public static void m15005k() {
        boolean z = Build.VERSION.SDK_INT == 15;
        if (!C3132a.f13127l || !C3132a.f13128m) {
            return;
        }
        Iterator<C3124c> it = f13114a.iterator();
        while (it.hasNext()) {
            C3124c next = it.next();
            next.f13103k = C3132a.f13130o;
            if (z && next.f13097e == 0) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(next.f13095c, options);
                next.f13097e = options.outWidth;
                next.f13098f = options.outHeight;
            }
        }
    }

    /* renamed from: l */
    public static void m15004l() {
        int size = f13114a.size();
        for (int i = 0; i < size; i++) {
            m15003m(0);
        }
    }

    /* renamed from: m */
    public static void m15003m(int i) {
        m15002n(f13114a.get(i));
    }

    /* renamed from: n */
    public static void m15002n(C3124c c3124c) {
        c3124c.f13102j = false;
        f13114a.remove(c3124c);
    }
}
