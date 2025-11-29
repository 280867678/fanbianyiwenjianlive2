package com.gg.ssp.net.x;

import android.app.Application;
import com.gg.ssp.net.x.a.a.i;
import com.gg.ssp.net.x.a.j;
import com.gg.ssp.net.x.f.f;
import com.gg.ssp.net.x.f.g;

/* compiled from: Xssp */
public class b {
    private static boolean a;
    private static Application b;
    private static j c;
    private static f d;
    private static g e;

    public static void a(Application application) {
        i.a();
        if (b == null) {
            b = application;
        }
    }

    public static void a(boolean z) {
        a = z;
    }

    public static void a(j jVar) {
        if (c == null) {
            c = jVar;
        }
    }

    public static void a(f fVar) {
        d = fVar;
    }

    public static void a(g gVar) {
        e = gVar;
    }
}
