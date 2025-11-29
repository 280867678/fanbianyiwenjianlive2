package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;

/* renamed from: com.shuyu.gsyvideoplayer.a */
/* loaded from: classes.dex */
public class C6212a extends AbstractC6213b {

    /* renamed from: t */
    public static final int f25136t = C6226f.f25191b;

    /* renamed from: u */
    public static final int f25137u = C6226f.f25190a;

    /* renamed from: v */
    public static String f25138v = "GSYVideoADManager";
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: w */
    private static C6212a f25139w;

    private C6212a() {
        m5030h();
    }

    /* renamed from: p */
    public static boolean m5041p(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(f25137u) != null) {
            CommonUtil.hideNavKey(context);
            if (m5040q().lastListener() == null) {
                return true;
            }
            m5040q().lastListener().onBackFullscreen();
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public static synchronized C6212a m5040q() {
        C6212a c6212a;
        synchronized (C6212a.class) {
            if (f25139w == null) {
                f25139w = new C6212a();
            }
            c6212a = f25139w;
        }
        return c6212a;
    }

    /* renamed from: r */
    public static void m5039r() {
        if (m5040q().listener() != null) {
            m5040q().listener().onVideoPause();
        }
    }

    /* renamed from: s */
    public static void m5038s() {
        if (m5040q().listener() != null) {
            m5040q().listener().onVideoResume();
        }
    }

    /* renamed from: t */
    public static void m5037t() {
        if (m5040q().listener() != null) {
            m5040q().listener().onCompletion();
        }
        m5040q().releaseMediaPlayer();
    }
}
