package com.xsl.exvideolib.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.GSYVideoBaseManager;
import com.shuyu.gsyvideoplayer.p324e.IPlayerManager;
import com.shuyu.gsyvideoplayer.p324e.IjkPlayerManager;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.xsl.video.exvideolib.C6922R;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xsl.exvideolib.view.a */
/* loaded from: classes2.dex */
public class CustomManager extends GSYVideoBaseManager {

    /* renamed from: a */
    public static final int f34828a = C6922R.C6924id.custom_small_id;

    /* renamed from: b */
    public static final int f34829b = C6922R.C6924id.custom_full_id;

    /* renamed from: c */
    public static String f34830c = "GSYVideoManager";

    /* renamed from: A */
    private static Map<String, CustomManager> f34827A = new HashMap();

    public CustomManager() {
        m5615e();
    }

    @Override // com.shuyu.gsyvideoplayer.GSYVideoBaseManager
    /* renamed from: f */
    protected IPlayerManager mo4298f() {
        return new IjkPlayerManager();
    }

    /* renamed from: a */
    public static boolean m4308a(Context context, String str) {
        if (((ViewGroup) CommonUtil.m5510b(context).findViewById(16908290)).findViewById(f34829b) == null) {
            return false;
        }
        CommonUtil.m5506d(context);
        if (m4299e(str).mo4971i() == null) {
            return true;
        }
        m4299e(str).mo4971i().mo5070x();
        return true;
    }

    /* renamed from: b */
    public static void m4304b(String str) {
        if (m4299e(str).mo4972h() != null) {
            m4299e(str).mo4972h().mo4996u();
        }
        m4299e(str).mo4970j();
    }

    /* renamed from: c */
    public void m4302c(String str) {
        if (m4299e(str).mo4972h() != null) {
            m4299e(str).mo4972h().mo4312y();
        }
    }

    /* renamed from: d */
    public void m4300d(String str) {
        if (m4299e(str).mo4972h() != null) {
            m4299e(str).mo4972h().mo4993z();
        }
    }

    /* renamed from: a */
    public void m4307a(String str, boolean z) {
        if (m4299e(str).mo4972h() != null) {
            m4299e(str).mo4972h().mo5001c(z);
        }
    }

    /* renamed from: a */
    public static synchronized Map<String, CustomManager> m4310a() {
        Map<String, CustomManager> map;
        synchronized (CustomManager.class) {
            map = f34827A;
        }
        return map;
    }

    /* renamed from: e */
    public static synchronized CustomManager m4299e(String str) {
        CustomManager aVar;
        synchronized (CustomManager.class) {
            if (!TextUtils.isEmpty(str)) {
                aVar = f34827A.get(str);
                if (aVar == null) {
                    aVar = new CustomManager();
                    f34827A.put(str, aVar);
                }
            } else {
                throw new IllegalStateException("key not be empty");
            }
        }
        return aVar;
    }

    /* renamed from: b */
    public static void m4305b() {
        if (f34827A.size() > 0) {
            for (Map.Entry<String, CustomManager> entry : f34827A.entrySet()) {
                entry.getValue().m4302c(entry.getKey());
            }
        }
    }

    /* renamed from: c */
    public static void m4303c() {
        if (f34827A.size() > 0) {
            for (Map.Entry<String, CustomManager> entry : f34827A.entrySet()) {
                entry.getValue().m4300d(entry.getKey());
            }
        }
    }

    /* renamed from: a */
    public static void m4306a(boolean z) {
        if (f34827A.size() > 0) {
            for (Map.Entry<String, CustomManager> entry : f34827A.entrySet()) {
                entry.getValue().m4307a(entry.getKey(), z);
            }
        }
    }

    /* renamed from: d */
    public static void m4301d() {
        if (f34827A.size() > 0) {
            for (Map.Entry<String, CustomManager> entry : f34827A.entrySet()) {
                m4304b(entry.getKey());
            }
        }
        f34827A.clear();
    }

    /* renamed from: f */
    public static void m4297f(String str) {
        f34827A.remove(str);
    }

    /* renamed from: a */
    public static boolean m4309a(Activity activity) {
        View findViewById = ((ViewGroup) CommonUtil.m5510b((Context) activity).findViewById(16908290)).findViewById(f34829b);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }
}
