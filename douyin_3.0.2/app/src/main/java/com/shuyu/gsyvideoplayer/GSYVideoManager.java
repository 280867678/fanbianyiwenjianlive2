package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.d */
/* loaded from: classes2.dex */
public class GSYVideoManager extends GSYVideoBaseManager {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: A */
    private static GSYVideoManager f30079A;

    /* renamed from: a */
    public static final int f30080a = C5633R.C5635id.small_id;

    /* renamed from: b */
    public static final int f30081b = C5633R.C5635id.full_id;

    /* renamed from: c */
    public static String f30082c = "GSYVideoManager";

    private GSYVideoManager() {
        m5694e();
    }

    /* renamed from: a */
    public static synchronized GSYVideoManager m5666a() {
        GSYVideoManager dVar;
        synchronized (GSYVideoManager.class) {
            if (f30079A == null) {
                f30079A = new GSYVideoManager();
            }
            dVar = f30079A;
        }
        return dVar;
    }

    /* renamed from: c */
    public static synchronized GSYVideoManager m5659c(GSYMediaPlayerListener aVar) {
        GSYVideoManager dVar;
        synchronized (GSYVideoManager.class) {
            dVar = new GSYVideoManager();
            dVar.f30061w = f30079A.f30061w;
            dVar.f30053o = f30079A.f30053o;
            dVar.f30054p = f30079A.f30054p;
            dVar.f30057s = f30079A.f30057s;
            dVar.f30058t = f30079A.f30058t;
            dVar.f30048j = f30079A.f30048j;
            dVar.f30059u = f30079A.f30059u;
            dVar.f30060v = f30079A.f30060v;
            dVar.f30062x = f30079A.f30062x;
            dVar.f30063y = f30079A.f30063y;
            dVar.f30064z = f30079A.f30064z;
            dVar.mo5067a(aVar);
        }
        return dVar;
    }

    /* renamed from: a */
    public static synchronized void m5663a(GSYVideoManager dVar) {
        synchronized (GSYVideoManager.class) {
            f30079A = dVar;
        }
    }

    /* renamed from: a */
    public static boolean m5664a(Context context) {
        if (((ViewGroup) CommonUtil.m5589b(context).findViewById(16908290)).findViewById(f30081b) == null) {
            return false;
        }
        CommonUtil.m5585d(context);
        if (m5666a().mo5055i() == null) {
            return true;
        }
        m5666a().mo5055i().mo5150w();
        return true;
    }

    /* renamed from: b */
    public static void m5661b() {
        if (m5666a().mo5056h() != null) {
            m5666a().mo5056h().mo5080t();
        }
        m5666a().mo5054j();
    }

    /* renamed from: c */
    public static void m5660c() {
        if (m5666a().mo5056h() != null) {
            m5666a().mo5056h().mo4386x();
        }
    }

    /* renamed from: d */
    public static void m5658d() {
        if (m5666a().mo5056h() != null) {
            m5666a().mo5056h().mo5077y();
        }
    }

    /* renamed from: a */
    public static void m5662a(boolean z) {
        if (m5666a().mo5056h() != null) {
            m5666a().mo5056h().mo5086c(z);
        }
    }

    /* renamed from: a */
    public static boolean m5665a(Activity activity) {
        View findViewById = ((ViewGroup) CommonUtil.m5589b((Context) activity).findViewById(16908290)).findViewById(f30081b);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }
}
