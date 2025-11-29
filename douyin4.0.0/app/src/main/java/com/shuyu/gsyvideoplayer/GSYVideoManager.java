package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.d */
/* loaded from: classes2.dex */
public class GSYVideoManager extends GSYVideoBaseManager {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: A */
    private static GSYVideoManager f33712A;

    /* renamed from: a */
    public static final int f33713a = C6705R.C6707id.small_id;

    /* renamed from: b */
    public static final int f33714b = C6705R.C6707id.full_id;

    /* renamed from: c */
    public static String f33715c = "GSYVideoManager";

    private GSYVideoManager() {
        m5615e();
    }

    /* renamed from: a */
    public static synchronized GSYVideoManager m5587a() {
        GSYVideoManager dVar;
        synchronized (GSYVideoManager.class) {
            if (f33712A == null) {
                f33712A = new GSYVideoManager();
            }
            dVar = f33712A;
        }
        return dVar;
    }

    /* renamed from: c */
    public static synchronized GSYVideoManager m5580c(GSYMediaPlayerListener aVar) {
        GSYVideoManager dVar;
        synchronized (GSYVideoManager.class) {
            dVar = new GSYVideoManager();
            dVar.f33694w = f33712A.f33694w;
            dVar.f33686o = f33712A.f33686o;
            dVar.f33687p = f33712A.f33687p;
            dVar.f33690s = f33712A.f33690s;
            dVar.f33691t = f33712A.f33691t;
            dVar.f33681j = f33712A.f33681j;
            dVar.f33692u = f33712A.f33692u;
            dVar.f33693v = f33712A.f33693v;
            dVar.f33695x = f33712A.f33695x;
            dVar.f33696y = f33712A.f33696y;
            dVar.f33697z = f33712A.f33697z;
            dVar.mo4983a(aVar);
        }
        return dVar;
    }

    /* renamed from: a */
    public static synchronized void m5584a(GSYVideoManager dVar) {
        synchronized (GSYVideoManager.class) {
            f33712A = dVar;
        }
    }

    /* renamed from: a */
    public static boolean m5585a(Context context) {
        if (((ViewGroup) CommonUtil.m5510b(context).findViewById(16908290)).findViewById(f33714b) == null) {
            return false;
        }
        CommonUtil.m5506d(context);
        if (m5587a().mo4971i() == null) {
            return true;
        }
        m5587a().mo4971i().mo5070x();
        return true;
    }

    /* renamed from: b */
    public static void m5582b() {
        if (m5587a().mo4972h() != null) {
            m5587a().mo4972h().mo4996u();
        }
        m5587a().mo4970j();
    }

    /* renamed from: c */
    public static void m5581c() {
        if (m5587a().mo4972h() != null) {
            m5587a().mo4972h().mo4312y();
        }
    }

    /* renamed from: d */
    public static void m5579d() {
        if (m5587a().mo4972h() != null) {
            m5587a().mo4972h().mo4993z();
        }
    }

    /* renamed from: a */
    public static void m5583a(boolean z) {
        if (m5587a().mo4972h() != null) {
            m5587a().mo4972h().mo5001c(z);
        }
    }

    /* renamed from: a */
    public static boolean m5586a(Activity activity) {
        View findViewById = ((ViewGroup) CommonUtil.m5510b((Context) activity).findViewById(16908290)).findViewById(f33714b);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }
}
