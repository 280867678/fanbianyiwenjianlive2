package p063c.p221k.p222a.p233o;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p063c.p221k.p222a.p234p.C3156a;

/* renamed from: c.k.a.o.a */
/* loaded from: classes.dex */
public class C3155a {

    /* renamed from: a */
    public static ArrayList<C3148c> f13142a = new ArrayList<>();

    /* renamed from: a */
    public static int m16016a(C3148c c3148c) {
        if (C3156a.f13149f != -1 || C3156a.f13148e != -1) {
            int m16008i = m16008i();
            if (c3148c.f13124d.contains("video") && m16008i >= C3156a.f13149f) {
                return -2;
            }
            int size = f13142a.size() - m16008i;
            if (!c3148c.f13124d.contains("video") && size >= C3156a.f13148e) {
                return -1;
            }
        }
        c3148c.f13130j = true;
        f13142a.add(c3148c);
        return 0;
    }

    /* renamed from: b */
    public static void m16015b() {
        f13142a.clear();
    }

    /* renamed from: c */
    public static int m16014c() {
        return f13142a.size();
    }

    /* renamed from: d */
    public static long m16013d(int i) {
        return f13142a.get(i).f13128h;
    }

    /* renamed from: e */
    public static String m16012e(int i) {
        return f13142a.get(i).f13123c;
    }

    /* renamed from: f */
    public static String m16011f(int i) {
        return f13142a.get(i).f13124d;
    }

    /* renamed from: g */
    public static Uri m16010g(int i) {
        return f13142a.get(i).f13121a;
    }

    /* renamed from: h */
    public static String m16009h(C3148c c3148c) {
        return String.valueOf(f13142a.indexOf(c3148c) + 1);
    }

    /* renamed from: i */
    private static int m16008i() {
        Iterator<C3148c> it = f13142a.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().f13124d.contains("video")) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: j */
    public static boolean m16007j() {
        return f13142a.isEmpty();
    }

    /* renamed from: k */
    public static void m16006k() {
        boolean z = Build.VERSION.SDK_INT == 15;
        if (!C3156a.f13155l || !C3156a.f13156m) {
            return;
        }
        Iterator<C3148c> it = f13142a.iterator();
        while (it.hasNext()) {
            C3148c next = it.next();
            next.f13131k = C3156a.f13158o;
            if (z && next.f13125e == 0) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(next.f13123c, options);
                next.f13125e = options.outWidth;
                next.f13126f = options.outHeight;
            }
        }
    }

    /* renamed from: l */
    public static void m16005l() {
        int size = f13142a.size();
        for (int i = 0; i < size; i++) {
            m16004m(0);
        }
    }

    /* renamed from: m */
    public static void m16004m(int i) {
        m16003n(f13142a.get(i));
    }

    /* renamed from: n */
    public static void m16003n(C3148c c3148c) {
        c3148c.f13130j = false;
        f13142a.remove(c3148c);
    }
}
