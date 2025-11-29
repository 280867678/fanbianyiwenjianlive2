package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.b */
/* loaded from: classes2.dex */
public class GSYVideoADManager extends GSYVideoBaseManager {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: A */
    private static GSYVideoADManager f30029A;

    /* renamed from: a */
    public static final int f30030a = C5633R.C5635id.ad_small_id;

    /* renamed from: b */
    public static final int f30031b = C5633R.C5635id.ad_full_id;

    /* renamed from: c */
    public static String f30032c = "GSYVideoADManager";

    private GSYVideoADManager() {
        m5694e();
    }

    /* renamed from: a */
    public static synchronized GSYVideoADManager m5733a() {
        GSYVideoADManager bVar;
        synchronized (GSYVideoADManager.class) {
            if (f30029A == null) {
                f30029A = new GSYVideoADManager();
            }
            bVar = f30029A;
        }
        return bVar;
    }

    /* renamed from: a */
    public static boolean m5731a(Context context) {
        if (((ViewGroup) CommonUtil.m5589b(context).findViewById(16908290)).findViewById(f30031b) == null) {
            return false;
        }
        CommonUtil.m5585d(context);
        if (m5733a().mo5055i() == null) {
            return true;
        }
        m5733a().mo5055i().mo5150w();
        return true;
    }

    /* renamed from: b */
    public static void m5729b() {
        if (m5733a().mo5056h() != null) {
            m5733a().mo5056h().mo5080t();
        }
        m5733a().mo5054j();
    }

    /* renamed from: c */
    public static void m5728c() {
        if (m5733a().mo5056h() != null) {
            m5733a().mo5056h().mo4386x();
        }
    }

    /* renamed from: d */
    public static void m5727d() {
        if (m5733a().mo5056h() != null) {
            m5733a().mo5056h().mo5077y();
        }
    }

    /* renamed from: a */
    public static void m5730a(boolean z) {
        if (GSYVideoManager.m5666a().mo5056h() != null) {
            GSYVideoManager.m5666a().mo5056h().mo5086c(z);
        }
    }

    /* renamed from: a */
    public static boolean m5732a(Activity activity) {
        View findViewById = ((ViewGroup) CommonUtil.m5589b((Context) activity).findViewById(16908290)).findViewById(f30031b);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }
}
