package tencent.p670uq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;

/* renamed from: tencent.uq.c */
/* loaded from: classes.dex */
public class GSYVideoManager extends GSYVideoBaseManager {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: p */
    public static GSYVideoManager f21569p;

    public GSYVideoManager() {
        this.f21550b = new GSYVideoBaseManager.HandlerC5658i(Looper.getMainLooper());
        this.f21551c = new Handler();
    }

    /* renamed from: b */
    public static boolean m3005b(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(R.id.full_id) == null) {
            return false;
        }
        CommonUtil.hideNavKey(context);
        if (m3004c().lastListener() == null) {
            return true;
        }
        m3004c().lastListener().onBackFullscreen();
        return true;
    }

    /* renamed from: c */
    public static synchronized GSYVideoManager m3004c() {
        GSYVideoManager cVar;
        synchronized (GSYVideoManager.class) {
            if (f21569p == null) {
                f21569p = new GSYVideoManager();
            }
            cVar = f21569p;
        }
        return cVar;
    }
}
