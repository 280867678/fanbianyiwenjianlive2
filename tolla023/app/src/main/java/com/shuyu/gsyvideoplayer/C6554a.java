package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;

/* renamed from: com.shuyu.gsyvideoplayer.a */
/* loaded from: classes.dex */
public class C6554a extends AbstractC6555b {

    /* renamed from: t */
    public static final int f25894t = C6568f.f25949b;

    /* renamed from: u */
    public static final int f25895u = C6568f.f25948a;

    /* renamed from: v */
    public static String f25896v = "GSYVideoADManager";
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: w */
    private static C6554a f25897w;

    private C6554a() {
        m5157h();
    }

    /* renamed from: p */
    public static boolean m5168p(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(f25895u) != null) {
            CommonUtil.hideNavKey(context);
            if (m5167q().lastListener() == null) {
                return true;
            }
            m5167q().lastListener().onBackFullscreen();
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public static synchronized C6554a m5167q() {
        C6554a c6554a;
        synchronized (C6554a.class) {
            if (f25897w == null) {
                f25897w = new C6554a();
            }
            c6554a = f25897w;
        }
        return c6554a;
    }

    /* renamed from: r */
    public static void m5166r() {
        if (m5167q().listener() != null) {
            m5167q().listener().onVideoPause();
        }
    }

    /* renamed from: s */
    public static void m5165s() {
        if (m5167q().listener() != null) {
            m5167q().listener().onVideoResume();
        }
    }

    /* renamed from: t */
    public static void m5164t() {
        if (m5167q().listener() != null) {
            m5167q().listener().onCompletion();
        }
        m5167q().releaseMediaPlayer();
    }
}
