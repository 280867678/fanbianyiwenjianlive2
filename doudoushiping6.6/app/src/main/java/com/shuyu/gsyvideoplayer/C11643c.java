package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.c */
/* loaded from: classes4.dex */
public class C11643c extends AbstractC11652d {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: B */
    private static C11643c f39755B;

    /* renamed from: a */
    public static final int f39756a = C11627R.C11630id.ad_small_id;

    /* renamed from: b */
    public static final int f39757b = C11627R.C11630id.ad_full_id;

    /* renamed from: c */
    public static String f39758c = "GSYVideoADManager";

    private C11643c() {
        m33063e();
    }

    /* renamed from: a */
    public static synchronized C11643c m33113a() {
        C11643c cVar;
        synchronized (C11643c.class) {
            if (f39755B == null) {
                f39755B = new C11643c();
            }
            cVar = f39755B;
        }
        return cVar;
    }

    /* renamed from: a */
    public static boolean m33111a(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(f39757b) == null) {
            return false;
        }
        CommonUtil.hideNavKey(context);
        if (m33113a().lastListener() == null) {
            return true;
        }
        m33113a().lastListener().onBackFullscreen();
        return true;
    }

    /* renamed from: b */
    public static void m33109b() {
        if (m33113a().listener() != null) {
            m33113a().listener().onCompletion();
        }
        m33113a().releaseMediaPlayer();
    }

    /* renamed from: c */
    public static void m33108c() {
        if (m33113a().listener() != null) {
            m33113a().listener().onVideoPause();
        }
    }

    /* renamed from: d */
    public static void m33107d() {
        if (m33113a().listener() != null) {
            m33113a().listener().onVideoResume();
        }
    }

    /* renamed from: a */
    public static void m33110a(boolean z) {
        if (C11665e.m33031a().listener() != null) {
            C11665e.m33031a().listener().onVideoResume(z);
        }
    }

    /* renamed from: a */
    public static boolean m33112a(Activity activity) {
        View findViewById = ((ViewGroup) CommonUtil.scanForActivity(activity).findViewById(16908290)).findViewById(f39757b);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }
}
