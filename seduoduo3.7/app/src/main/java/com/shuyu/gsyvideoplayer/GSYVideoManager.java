package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;

/* loaded from: classes2.dex */
public class GSYVideoManager extends GSYVideoBaseManager {

    /* renamed from: t */
    public static final int f32933t = C4643R.C4647id.small_id;

    /* renamed from: u */
    public static final int f32934u = C4643R.C4647id.full_id;

    /* renamed from: v */
    public static String f32935v = "GSYVideoManager";
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: w */
    public static GSYVideoManager f32936w;

    public GSYVideoManager() {
        m8439d();
    }

    /* renamed from: b */
    public static boolean m8436b(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(f32934u) == null) {
            return false;
        }
        CommonUtil.hideNavKey(context);
        if (m8435f().lastListener() == null) {
            return true;
        }
        m8435f().lastListener().onBackFullscreen();
        return true;
    }

    /* renamed from: f */
    public static synchronized GSYVideoManager m8435f() {
        GSYVideoManager gSYVideoManager;
        synchronized (GSYVideoManager.class) {
            if (f32936w == null) {
                f32936w = new GSYVideoManager();
            }
            gSYVideoManager = f32936w;
        }
        return gSYVideoManager;
    }

    /* renamed from: g */
    public static void m8434g() {
        if (m8435f().listener() != null) {
            m8435f().listener().onCompletion();
        }
        m8435f().releaseMediaPlayer();
    }
}
