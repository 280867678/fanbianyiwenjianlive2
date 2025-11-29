package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11644a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.e */
/* loaded from: classes4.dex */
public class C11665e extends AbstractC11652d {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: B */
    private static C11665e f39812B;

    /* renamed from: a */
    public static final int f39813a = C11627R.C11630id.small_id;

    /* renamed from: b */
    public static final int f39814b = C11627R.C11630id.full_id;

    /* renamed from: c */
    public static String f39815c = "GSYVideoManager";

    private C11665e() {
        m33063e();
    }

    /* renamed from: a */
    public static synchronized C11665e m33031a() {
        C11665e eVar;
        synchronized (C11665e.class) {
            if (f39812B == null) {
                f39812B = new C11665e();
            }
            eVar = f39812B;
        }
        return eVar;
    }

    /* renamed from: a */
    public static synchronized C11665e m33028a(AbstractC11644a aVar) {
        C11665e eVar;
        synchronized (C11665e.class) {
            eVar = new C11665e();
            eVar.f39781w = f39812B.f39781w;
            eVar.f39773o = f39812B.f39773o;
            eVar.f39774p = f39812B.f39774p;
            eVar.f39777s = f39812B.f39777s;
            eVar.f39778t = f39812B.f39778t;
            eVar.f39768j = f39812B.f39768j;
            eVar.f39779u = f39812B.f39779u;
            eVar.f39780v = f39812B.f39780v;
            eVar.f39782x = f39812B.f39782x;
            eVar.f39783y = f39812B.f39783y;
            eVar.f39784z = f39812B.f39784z;
            eVar.f39765A = f39812B.f39765A;
            eVar.setListener(aVar);
        }
        return eVar;
    }

    /* renamed from: a */
    public static synchronized void m33027a(C11665e eVar) {
        synchronized (C11665e.class) {
            f39812B = eVar;
        }
    }

    /* renamed from: a */
    public static boolean m33029a(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(f39814b) == null) {
            return false;
        }
        CommonUtil.hideNavKey(context);
        if (m33031a().lastListener() == null) {
            return true;
        }
        m33031a().lastListener().onBackFullscreen();
        return true;
    }

    /* renamed from: b */
    public static void m33025b() {
        if (m33031a().listener() != null) {
            m33031a().listener().onCompletion();
        }
        m33031a().releaseMediaPlayer();
    }

    /* renamed from: c */
    public static void m33024c() {
        if (m33031a().listener() != null) {
            m33031a().listener().onVideoPause();
        }
    }

    /* renamed from: d */
    public static void m33023d() {
        if (m33031a().listener() != null) {
            m33031a().listener().onVideoResume();
        }
    }

    /* renamed from: a */
    public static void m33026a(boolean z) {
        if (m33031a().listener() != null) {
            m33031a().listener().onVideoResume(z);
        }
    }

    /* renamed from: a */
    public static boolean m33030a(Activity activity) {
        View findViewById = ((ViewGroup) CommonUtil.scanForActivity(activity).findViewById(16908290)).findViewById(f39814b);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }
}
