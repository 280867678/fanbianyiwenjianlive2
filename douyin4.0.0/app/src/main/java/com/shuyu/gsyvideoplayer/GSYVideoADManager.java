package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.b */
/* loaded from: classes2.dex */
public class GSYVideoADManager extends GSYVideoBaseManager {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: A */
    private static GSYVideoADManager f33662A;

    /* renamed from: a */
    public static final int f33663a = C6705R.C6707id.ad_small_id;

    /* renamed from: b */
    public static final int f33664b = C6705R.C6707id.ad_full_id;

    /* renamed from: c */
    public static String f33665c = "GSYVideoADManager";

    private GSYVideoADManager() {
        m5615e();
    }

    /* renamed from: a */
    public static synchronized GSYVideoADManager m5654a() {
        GSYVideoADManager bVar;
        synchronized (GSYVideoADManager.class) {
            if (f33662A == null) {
                f33662A = new GSYVideoADManager();
            }
            bVar = f33662A;
        }
        return bVar;
    }

    /* renamed from: a */
    public static boolean m5652a(Context context) {
        if (((ViewGroup) CommonUtil.m5510b(context).findViewById(16908290)).findViewById(f33664b) == null) {
            return false;
        }
        CommonUtil.m5506d(context);
        if (m5654a().mo4971i() == null) {
            return true;
        }
        m5654a().mo4971i().mo5070x();
        return true;
    }

    /* renamed from: b */
    public static void m5650b() {
        if (m5654a().mo4972h() != null) {
            m5654a().mo4972h().mo4996u();
        }
        m5654a().mo4970j();
    }

    /* renamed from: c */
    public static void m5649c() {
        if (m5654a().mo4972h() != null) {
            m5654a().mo4972h().mo4312y();
        }
    }

    /* renamed from: d */
    public static void m5648d() {
        if (m5654a().mo4972h() != null) {
            m5654a().mo4972h().mo4993z();
        }
    }

    /* renamed from: a */
    public static void m5651a(boolean z) {
        if (GSYVideoManager.m5587a().mo4972h() != null) {
            GSYVideoManager.m5587a().mo4972h().mo5001c(z);
        }
    }

    /* renamed from: a */
    public static boolean m5653a(Activity activity) {
        View findViewById = ((ViewGroup) CommonUtil.m5510b((Context) activity).findViewById(16908290)).findViewById(f33664b);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }
}
