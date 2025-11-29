package com.gg.ssp.net.x;

import android.app.Application;
import android.content.Context;
import com.gg.ssp.net.x.a.j;
import com.gg.ssp.net.x.d.e;
import com.gg.ssp.net.x.e.k;
import com.gg.ssp.net.x.f.b;
import com.gg.ssp.net.x.f.f;
import com.gg.ssp.net.x.f.g;
import com.gg.ssp.net.x.n.db.DbManagerImpl;

/* compiled from: Xssp */
public final class a {
    public static boolean a() {
        return b.a;
    }

    public static Application b() {
        if (b.b == null) {
            try {
                Application unused = b.b = new c((Context) Class.forName("com.android.layoutlib.bridge.impl.RenderAction").getDeclaredMethod("getCurrentContext", new Class[0]).invoke(null, new Object[0]));
            } catch (Throwable unused2) {
                throw new RuntimeException("please invoke Xssp.Ext.init(app) on Application#onCreate() and register your Application in manifest.");
            }
        }
        return b.b;
    }

    public static j c() {
        return b.c;
    }

    public static f d() {
        if (b.d == null) {
            e.a();
        }
        return b.d;
    }

    public static g e() {
        if (b.e == null) {
            k.a();
        }
        return b.e;
    }

    public static com.gg.ssp.net.x.f.a a(b bVar) {
        return DbManagerImpl.getInstance(bVar);
    }
}
