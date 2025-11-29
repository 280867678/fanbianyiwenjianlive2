package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6579a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.c */
/* loaded from: classes.dex */
public class C6565c extends AbstractC6555b {

    /* renamed from: t */
    public static final int f25931t = C6568f.f25966s;

    /* renamed from: u */
    public static final int f25932u = C6568f.f25957j;

    /* renamed from: v */
    public static String f25933v = "GSYVideoManager";
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: w */
    private static C6565c f25934w;

    private C6565c() {
        m5157h();
    }

    /* renamed from: p */
    public static boolean m5149p(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(f25932u) != null) {
            CommonUtil.hideNavKey(context);
            if (m5147r().lastListener() == null) {
                return true;
            }
            m5147r().lastListener().onBackFullscreen();
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public static synchronized void m5148q(C6565c c6565c) {
        synchronized (C6565c.class) {
            f25934w = c6565c;
        }
    }

    /* renamed from: r */
    public static synchronized C6565c m5147r() {
        C6565c c6565c;
        synchronized (C6565c.class) {
            if (f25934w == null) {
                f25934w = new C6565c();
            }
            c6565c = f25934w;
        }
        return c6565c;
    }

    /* renamed from: s */
    public static boolean m5146s(Activity activity) {
        View findViewById = ((ViewGroup) CommonUtil.scanForActivity(activity).findViewById(16908290)).findViewById(f25932u);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }

    /* renamed from: t */
    public static void m5145t() {
        if (m5147r().listener() != null) {
            m5147r().listener().onVideoPause();
        }
    }

    /* renamed from: u */
    public static void m5144u() {
        if (m5147r().listener() != null) {
            m5147r().listener().onVideoResume();
        }
    }

    /* renamed from: v */
    public static void m5143v() {
        if (m5147r().listener() != null) {
            m5147r().listener().onCompletion();
        }
        m5147r().releaseMediaPlayer();
    }

    /* renamed from: w */
    public static synchronized C6565c m5142w(AbstractC6579a abstractC6579a) {
        C6565c c6565c;
        synchronized (C6565c.class) {
            c6565c = new C6565c();
            C6565c c6565c2 = f25934w;
            c6565c.f25912o = c6565c2.f25912o;
            c6565c.f25904g = c6565c2.f25904g;
            c6565c.f25905h = c6565c2.f25905h;
            c6565c.f25908k = c6565c2.f25908k;
            c6565c.f25909l = c6565c2.f25909l;
            c6565c.f25898a = c6565c2.f25898a;
            c6565c.f25910m = c6565c2.f25910m;
            c6565c.f25911n = c6565c2.f25911n;
            c6565c.f25913p = c6565c2.f25913p;
            c6565c.f25914q = c6565c2.f25914q;
            c6565c.f25915r = c6565c2.f25915r;
            c6565c.setListener(abstractC6579a);
        }
        return c6565c;
    }
}
