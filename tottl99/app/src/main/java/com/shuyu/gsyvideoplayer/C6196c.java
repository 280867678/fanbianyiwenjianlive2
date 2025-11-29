package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6210a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.c */
/* loaded from: classes.dex */
public class C6196c extends AbstractC6186b {

    /* renamed from: t */
    public static final int f23021t = C6199f.f23056s;

    /* renamed from: u */
    public static final int f23022u = C6199f.f23047j;

    /* renamed from: v */
    public static String f23023v = "GSYVideoManager";
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: w */
    private static C6196c f23024w;

    private C6196c() {
        mo22484h();
    }

    /* renamed from: p */
    public static boolean m26993p(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(f23022u) != null) {
            CommonUtil.hideNavKey(context);
            if (m26995r().lastListener() == null) {
                return true;
            }
            m26995r().lastListener().onBackFullscreen();
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public static synchronized void m26994q(C6196c c6196c) {
        synchronized (C6196c.class) {
            f23024w = c6196c;
        }
    }

    /* renamed from: r */
    public static synchronized C6196c m26995r() {
        C6196c c6196c;
        synchronized (C6196c.class) {
            if (f23024w == null) {
                f23024w = new C6196c();
            }
            c6196c = f23024w;
        }
        return c6196c;
    }

    /* renamed from: s */
    public static boolean m26996s(Activity activity) {
        View findViewById = ((ViewGroup) CommonUtil.scanForActivity(activity).findViewById(16908290)).findViewById(f23022u);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }

    /* renamed from: t */
    public static void m26997t() {
        if (m26995r().listener() != null) {
            m26995r().listener().onVideoPause();
        }
    }

    /* renamed from: u */
    public static void m26998u() {
        if (m26995r().listener() != null) {
            m26995r().listener().onVideoResume();
        }
    }

    /* renamed from: v */
    public static void m26999v() {
        if (m26995r().listener() != null) {
            m26995r().listener().onCompletion();
        }
        m26995r().releaseMediaPlayer();
    }

    /* renamed from: w */
    public static synchronized C6196c m27000w(AbstractC6210a abstractC6210a) {
        C6196c c6196c;
        synchronized (C6196c.class) {
            c6196c = new C6196c();
            C6196c c6196c2 = f23024w;
            c6196c.f23002o = c6196c2.f23002o;
            c6196c.f22994g = c6196c2.f22994g;
            c6196c.f22995h = c6196c2.f22995h;
            c6196c.f22998k = c6196c2.f22998k;
            c6196c.f22999l = c6196c2.f22999l;
            c6196c.f22988a = c6196c2.f22988a;
            c6196c.f23000m = c6196c2.f23000m;
            c6196c.f23001n = c6196c2.f23001n;
            c6196c.f23003p = c6196c2.f23003p;
            c6196c.f23004q = c6196c2.f23004q;
            c6196c.f23005r = c6196c2.f23005r;
            c6196c.setListener(abstractC6210a);
        }
        return c6196c;
    }
}
