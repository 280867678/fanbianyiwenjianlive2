package p067e.p291s.p292a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.R$id;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;

/* renamed from: e.s.a.c */
/* loaded from: classes.dex */
public class GSYVideoManager extends GSYVideoBaseManager {

    /* renamed from: s */
    public static final int f17447s = R$id.small_id;

    /* renamed from: t */
    public static final int f17448t = R$id.full_id;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: u */
    public static GSYVideoManager f17449u;

    public GSYVideoManager() {
        m4690d();
    }

    /* renamed from: b */
    public static boolean m4687b(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(f17448t) == null) {
            return false;
        }
        CommonUtil.hideNavKey(context);
        if (m4686f().lastListener() == null) {
            return true;
        }
        m4686f().lastListener().onBackFullscreen();
        return true;
    }

    /* renamed from: f */
    public static synchronized GSYVideoManager m4686f() {
        GSYVideoManager cVar;
        synchronized (GSYVideoManager.class) {
            if (f17449u == null) {
                f17449u = new GSYVideoManager();
            }
            cVar = f17449u;
        }
        return cVar;
    }

    /* renamed from: g */
    public static void m4685g() {
        if (m4686f().listener() != null) {
            m4686f().listener().onCompletion();
        }
        m4686f().releaseMediaPlayer();
    }
}
