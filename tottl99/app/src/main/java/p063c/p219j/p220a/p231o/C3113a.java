package p063c.p219j.p220a.p231o;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;
import p063c.p219j.p220a.p232p.C3114a;

/* renamed from: c.j.a.o.a */
/* loaded from: classes.dex */
public class C3113a {

    /* renamed from: a */
    public static ArrayList<C3106c> f13108a = new ArrayList<>();

    /* renamed from: a */
    public static int m14749a(C3106c c3106c) {
        if (C3114a.f13115f != -1 || C3114a.f13114e != -1) {
            int m14757i = m14757i();
            if (c3106c.f13090d.contains("video") && m14757i >= C3114a.f13115f) {
                return -2;
            }
            int size = f13108a.size() - m14757i;
            if (!c3106c.f13090d.contains("video") && size >= C3114a.f13114e) {
                return -1;
            }
        }
        c3106c.f13096j = true;
        f13108a.add(c3106c);
        return 0;
    }

    /* renamed from: b */
    public static void m14750b() {
        f13108a.clear();
    }

    /* renamed from: c */
    public static int m14751c() {
        return f13108a.size();
    }

    /* renamed from: d */
    public static long m14752d(int i) {
        return f13108a.get(i).f13094h;
    }

    /* renamed from: e */
    public static String m14753e(int i) {
        return f13108a.get(i).f13089c;
    }

    /* renamed from: f */
    public static String m14754f(int i) {
        return f13108a.get(i).f13090d;
    }

    /* renamed from: g */
    public static Uri m14755g(int i) {
        return f13108a.get(i).f13087a;
    }

    /* renamed from: h */
    public static String m14756h(C3106c c3106c) {
        return String.valueOf(f13108a.indexOf(c3106c) + 1);
    }

    /* renamed from: i */
    private static int m14757i() {
        Iterator<C3106c> it = f13108a.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().f13090d.contains("video")) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: j */
    public static boolean m14758j() {
        return f13108a.isEmpty();
    }

    /* renamed from: k */
    public static void m14759k() {
        boolean z = Build.VERSION.SDK_INT == 15;
        if (!C3114a.f13121l || !C3114a.f13122m) {
            return;
        }
        Iterator<C3106c> it = f13108a.iterator();
        while (it.hasNext()) {
            C3106c next = it.next();
            next.f13097k = C3114a.f13124o;
            if (z && next.f13091e == 0) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(next.f13089c, options);
                next.f13091e = options.outWidth;
                next.f13092f = options.outHeight;
            }
        }
    }

    /* renamed from: l */
    public static void m14760l() {
        int size = f13108a.size();
        for (int i = 0; i < size; i++) {
            m14761m(0);
        }
    }

    /* renamed from: m */
    public static void m14761m(int i) {
        m14762n(f13108a.get(i));
    }

    /* renamed from: n */
    public static void m14762n(C3106c c3106c) {
        c3106c.f13096j = false;
        f13108a.remove(c3106c);
    }
}
