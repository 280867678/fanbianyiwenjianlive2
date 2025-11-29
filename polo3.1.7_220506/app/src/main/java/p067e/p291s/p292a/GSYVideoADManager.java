package p067e.p291s.p292a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.R$id;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;

/* renamed from: e.s.a.a */
/* loaded from: classes.dex */
public class GSYVideoADManager extends GSYVideoBaseManager {

    /* renamed from: s */
    public static final int f17412s = R$id.ad_small_id;

    /* renamed from: t */
    public static final int f17413t = R$id.ad_full_id;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: u */
    public static GSYVideoADManager f17414u;

    public GSYVideoADManager() {
        m4690d();
    }

    /* renamed from: b */
    public static boolean m4706b(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(f17413t) == null) {
            return false;
        }
        CommonUtil.hideNavKey(context);
        if (m4705f().lastListener() == null) {
            return true;
        }
        m4705f().lastListener().onBackFullscreen();
        return true;
    }

    /* renamed from: f */
    public static synchronized GSYVideoADManager m4705f() {
        GSYVideoADManager aVar;
        synchronized (GSYVideoADManager.class) {
            if (f17414u == null) {
                f17414u = new GSYVideoADManager();
            }
            aVar = f17414u;
        }
        return aVar;
    }

    /* renamed from: g */
    public static void m4704g() {
        if (m4705f().listener() != null) {
            m4705f().listener().onVideoPause();
        }
    }

    /* renamed from: h */
    public static void m4703h() {
        if (m4705f().listener() != null) {
            m4705f().listener().onVideoResume();
        }
    }

    /* renamed from: i */
    public static void m4702i() {
        if (m4705f().listener() != null) {
            m4705f().listener().onCompletion();
        }
        m4705f().releaseMediaPlayer();
    }
}
