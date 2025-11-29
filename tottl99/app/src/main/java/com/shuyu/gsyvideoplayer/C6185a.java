package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;

/* renamed from: com.shuyu.gsyvideoplayer.a */
/* loaded from: classes.dex */
public class C6185a extends AbstractC6186b {

    /* renamed from: t */
    public static final int f22984t = C6199f.f23039b;

    /* renamed from: u */
    public static final int f22985u = C6199f.f23038a;

    /* renamed from: v */
    public static String f22986v = "GSYVideoADManager";
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: w */
    private static C6185a f22987w;

    private C6185a() {
        mo22484h();
    }

    /* renamed from: p */
    public static boolean m26973p(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(f22985u) != null) {
            CommonUtil.hideNavKey(context);
            if (m26974q().lastListener() == null) {
                return true;
            }
            m26974q().lastListener().onBackFullscreen();
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public static synchronized C6185a m26974q() {
        C6185a c6185a;
        synchronized (C6185a.class) {
            if (f22987w == null) {
                f22987w = new C6185a();
            }
            c6185a = f22987w;
        }
        return c6185a;
    }

    /* renamed from: r */
    public static void m26975r() {
        if (m26974q().listener() != null) {
            m26974q().listener().onVideoPause();
        }
    }

    /* renamed from: s */
    public static void m26976s() {
        if (m26974q().listener() != null) {
            m26974q().listener().onVideoResume();
        }
    }

    /* renamed from: t */
    public static void m26977t() {
        if (m26974q().listener() != null) {
            m26974q().listener().onCompletion();
        }
        m26974q().releaseMediaPlayer();
    }
}
