package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;

/* loaded from: classes2.dex */
public class GSYVideoADManager extends GSYVideoBaseManager {

    /* renamed from: t */
    public static final int f32905t = C4643R.C4647id.ad_small_id;

    /* renamed from: u */
    public static final int f32906u = C4643R.C4647id.ad_full_id;

    /* renamed from: v */
    public static String f32907v = "GSYVideoADManager";
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: w */
    public static GSYVideoADManager f32908w;

    public GSYVideoADManager() {
        m8439d();
    }

    /* renamed from: b */
    public static boolean m8455b(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(f32906u) == null) {
            return false;
        }
        CommonUtil.hideNavKey(context);
        if (m8454f().lastListener() == null) {
            return true;
        }
        m8454f().lastListener().onBackFullscreen();
        return true;
    }

    /* renamed from: f */
    public static synchronized GSYVideoADManager m8454f() {
        GSYVideoADManager gSYVideoADManager;
        synchronized (GSYVideoADManager.class) {
            if (f32908w == null) {
                f32908w = new GSYVideoADManager();
            }
            gSYVideoADManager = f32908w;
        }
        return gSYVideoADManager;
    }

    /* renamed from: g */
    public static void m8453g() {
        if (m8454f().listener() != null) {
            m8454f().listener().onVideoPause();
        }
    }

    /* renamed from: h */
    public static void m8452h() {
        if (m8454f().listener() != null) {
            m8454f().listener().onVideoResume();
        }
    }

    /* renamed from: i */
    public static void m8451i() {
        if (m8454f().listener() != null) {
            m8454f().listener().onCompletion();
        }
        m8454f().releaseMediaPlayer();
    }
}
