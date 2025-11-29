package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* compiled from: GSYVideoADManager.java */
/* loaded from: classes2.dex */
public class b extends c {
    public static String A = "GSYVideoADManager";
    @SuppressLint({"StaticFieldLeak"})
    private static b B;
    public static final int y = R.id.ad_small_id;
    public static final int z = R.id.ad_full_id;

    private b() {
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

    public static boolean a(Activity activity) {
        View findViewById = ((ViewGroup) com.shuyu.gsyvideoplayer.k.b.h(activity).findViewById(16908290)).findViewById(z);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }

    public static void b(boolean z2) {
        if (d.z().i() != null) {
            d.z().i().a(z2);
        }
    }

    public static boolean d(Context context) {
        if (((ViewGroup) com.shuyu.gsyvideoplayer.k.b.h(context).findViewById(16908290)).findViewById(z) == null) {
            return false;
        }
        com.shuyu.gsyvideoplayer.k.b.f(context);
        if (z().n() == null) {
            return true;
        }
        z().n().e();
        return true;
    }

    public static synchronized b z() {
        b bVar;
        synchronized (b.class) {
            if (B == null) {
                B = new b();
            }
            bVar = B;
        }
        return bVar;
    }
}
