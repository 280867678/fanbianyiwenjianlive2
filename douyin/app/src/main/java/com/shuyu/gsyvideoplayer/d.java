package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.g.a;
import com.shuyu.gsyvideoplayer.k.b;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* compiled from: GSYVideoManager.java */
/* loaded from: classes2.dex */
public class d extends c {
    public static String A = "GSYVideoManager";
    @SuppressLint({"StaticFieldLeak"})
    private static d B;
    public static final int y = R.id.small_id;
    public static final int z = R.id.full_id;

    private d() {
        v();
    }

    public static void A() {
        if (z().i() != null) {
            z().i().b();
        }
    }

    public static void B() {
        if (z().i() != null) {
            z().i().f();
        }
    }

    public static void C() {
        if (z().i() != null) {
            z().i().d();
        }
        z().j();
    }

    public static synchronized void a(d dVar) {
        synchronized (d.class) {
            B = dVar;
        }
    }

    public static void b(boolean z2) {
        if (z().i() != null) {
            z().i().a(z2);
        }
    }

    public static synchronized d c(a aVar) {
        d dVar;
        synchronized (d.class) {
            dVar = new d();
            dVar.n = B.n;
            dVar.f = B.f;
            dVar.g = B.g;
            dVar.j = B.j;
            dVar.k = B.k;
            dVar.f9448a = B.f9448a;
            dVar.l = B.l;
            dVar.m = B.m;
            dVar.o = B.o;
            dVar.p = B.p;
            dVar.q = B.q;
            dVar.b(aVar);
        }
        return dVar;
    }

    public static boolean d(Context context) {
        if (((ViewGroup) b.h(context).findViewById(16908290)).findViewById(z) == null) {
            return false;
        }
        b.f(context);
        if (z().n() == null) {
            return true;
        }
        z().n().e();
        return true;
    }

    public static synchronized d z() {
        d dVar;
        synchronized (d.class) {
            if (B == null) {
                B = new d();
            }
            dVar = B;
        }
        return dVar;
    }

    public static boolean a(Activity activity) {
        View findViewById = ((ViewGroup) b.h(activity).findViewById(16908290)).findViewById(z);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }
}
