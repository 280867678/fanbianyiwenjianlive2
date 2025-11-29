package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6237a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.c */
/* loaded from: classes.dex */
public class C6223c extends AbstractC6213b {

    /* renamed from: t */
    public static final int f25173t = C6226f.f25208s;

    /* renamed from: u */
    public static final int f25174u = C6226f.f25199j;

    /* renamed from: v */
    public static String f25175v = "GSYVideoManager";
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: w */
    private static C6223c f25176w;

    private C6223c() {
        m5030h();
    }

    /* renamed from: p */
    public static boolean m5022p(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(f25174u) != null) {
            CommonUtil.hideNavKey(context);
            if (m5020r().lastListener() == null) {
                return true;
            }
            m5020r().lastListener().onBackFullscreen();
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public static synchronized void m5021q(C6223c c6223c) {
        synchronized (C6223c.class) {
            f25176w = c6223c;
        }
    }

    /* renamed from: r */
    public static synchronized C6223c m5020r() {
        C6223c c6223c;
        synchronized (C6223c.class) {
            if (f25176w == null) {
                f25176w = new C6223c();
            }
            c6223c = f25176w;
        }
        return c6223c;
    }

    /* renamed from: s */
    public static boolean m5019s(Activity activity) {
        View findViewById = ((ViewGroup) CommonUtil.scanForActivity(activity).findViewById(16908290)).findViewById(f25174u);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }

    /* renamed from: t */
    public static void m5018t() {
        if (m5020r().listener() != null) {
            m5020r().listener().onVideoPause();
        }
    }

    /* renamed from: u */
    public static void m5017u() {
        if (m5020r().listener() != null) {
            m5020r().listener().onVideoResume();
        }
    }

    /* renamed from: v */
    public static void m5016v() {
        if (m5020r().listener() != null) {
            m5020r().listener().onCompletion();
        }
        m5020r().releaseMediaPlayer();
    }

    /* renamed from: w */
    public static synchronized C6223c m5015w(AbstractC6237a abstractC6237a) {
        C6223c c6223c;
        synchronized (C6223c.class) {
            c6223c = new C6223c();
            C6223c c6223c2 = f25176w;
            c6223c.f25154o = c6223c2.f25154o;
            c6223c.f25146g = c6223c2.f25146g;
            c6223c.f25147h = c6223c2.f25147h;
            c6223c.f25150k = c6223c2.f25150k;
            c6223c.f25151l = c6223c2.f25151l;
            c6223c.f25140a = c6223c2.f25140a;
            c6223c.f25152m = c6223c2.f25152m;
            c6223c.f25153n = c6223c2.f25153n;
            c6223c.f25155p = c6223c2.f25155p;
            c6223c.f25156q = c6223c2.f25156q;
            c6223c.f25157r = c6223c2.f25157r;
            c6223c.setListener(abstractC6237a);
        }
        return c6223c;
    }
}
