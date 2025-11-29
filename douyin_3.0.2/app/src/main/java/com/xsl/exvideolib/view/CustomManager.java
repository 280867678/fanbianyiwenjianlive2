package com.xsl.exvideolib.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.GSYVideoBaseManager;
import com.shuyu.gsyvideoplayer.p295e.IPlayerManager;
import com.shuyu.gsyvideoplayer.p295e.IjkPlayerManager;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.xsl.video.exvideolib.C5852R;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xsl.exvideolib.view.a */
/* loaded from: classes2.dex */
public class CustomManager extends GSYVideoBaseManager {

    /* renamed from: a */
    public static final int f31202a = C5852R.C5854id.custom_small_id;

    /* renamed from: b */
    public static final int f31203b = C5852R.C5854id.custom_full_id;

    /* renamed from: c */
    public static String f31204c = "GSYVideoManager";

    /* renamed from: A */
    private static Map<String, CustomManager> f31201A = new HashMap();

    public CustomManager() {
        m5694e();
    }

    @Override // com.shuyu.gsyvideoplayer.GSYVideoBaseManager
    /* renamed from: f */
    protected IPlayerManager mo4371f() {
        return new IjkPlayerManager();
    }

    /* renamed from: a */
    public static boolean m4381a(Context context, String str) {
        if (((ViewGroup) CommonUtil.m5589b(context).findViewById(16908290)).findViewById(f31203b) == null) {
            return false;
        }
        CommonUtil.m5585d(context);
        if (m4372e(str).mo5055i() == null) {
            return true;
        }
        m4372e(str).mo5055i().mo5150w();
        return true;
    }

    /* renamed from: b */
    public static void m4377b(String str) {
        if (m4372e(str).mo5056h() != null) {
            m4372e(str).mo5056h().mo5080t();
        }
        m4372e(str).mo5054j();
    }

    /* renamed from: c */
    public void m4375c(String str) {
        if (m4372e(str).mo5056h() != null) {
            m4372e(str).mo5056h().mo4386x();
        }
    }

    /* renamed from: d */
    public void m4373d(String str) {
        if (m4372e(str).mo5056h() != null) {
            m4372e(str).mo5056h().mo5077y();
        }
    }

    /* renamed from: a */
    public void m4380a(String str, boolean z) {
        if (m4372e(str).mo5056h() != null) {
            m4372e(str).mo5056h().mo5086c(z);
        }
    }

    /* renamed from: a */
    public static synchronized Map<String, CustomManager> m4383a() {
        Map<String, CustomManager> map;
        synchronized (CustomManager.class) {
            map = f31201A;
        }
        return map;
    }

    /* renamed from: e */
    public static synchronized CustomManager m4372e(String str) {
        CustomManager aVar;
        synchronized (CustomManager.class) {
            if (!TextUtils.isEmpty(str)) {
                aVar = f31201A.get(str);
                if (aVar == null) {
                    aVar = new CustomManager();
                    f31201A.put(str, aVar);
                }
            } else {
                throw new IllegalStateException("key not be empty");
            }
        }
        return aVar;
    }

    /* renamed from: b */
    public static void m4378b() {
        if (f31201A.size() > 0) {
            for (Map.Entry<String, CustomManager> entry : f31201A.entrySet()) {
                entry.getValue().m4375c(entry.getKey());
            }
        }
    }

    /* renamed from: c */
    public static void m4376c() {
        if (f31201A.size() > 0) {
            for (Map.Entry<String, CustomManager> entry : f31201A.entrySet()) {
                entry.getValue().m4373d(entry.getKey());
            }
        }
    }

    /* renamed from: a */
    public static void m4379a(boolean z) {
        if (f31201A.size() > 0) {
            for (Map.Entry<String, CustomManager> entry : f31201A.entrySet()) {
                entry.getValue().m4380a(entry.getKey(), z);
            }
        }
    }

    /* renamed from: d */
    public static void m4374d() {
        if (f31201A.size() > 0) {
            for (Map.Entry<String, CustomManager> entry : f31201A.entrySet()) {
                m4377b(entry.getKey());
            }
        }
        f31201A.clear();
    }

    /* renamed from: f */
    public static void m4370f(String str) {
        f31201A.remove(str);
    }

    /* renamed from: a */
    public static boolean m4382a(Activity activity) {
        View findViewById = ((ViewGroup) CommonUtil.m5589b((Context) activity).findViewById(16908290)).findViewById(f31203b);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }
}
