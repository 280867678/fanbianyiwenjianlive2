package com.xsl.exvideolib.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.c;
import com.shuyu.gsyvideoplayer.k.b;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.xsl.video.exvideolib.R;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CustomManager.java */
/* loaded from: classes2.dex */
public class a extends c {
    public static String A = "GSYVideoManager";
    public static final int y = R.id.custom_small_id;
    public static final int z = R.id.custom_full_id;
    private static Map<String, a> B = new HashMap();

    public a() {
        v();
    }

    public static synchronized Map<String, a> A() {
        Map<String, a> map;
        synchronized (a.class) {
            map = B;
        }
        return map;
    }

    public static void B() {
        if (B.size() > 0) {
            for (Map.Entry<String, a> entry : B.entrySet()) {
                entry.getValue().b(entry.getKey());
            }
        }
    }

    public static void C() {
        if (B.size() > 0) {
            for (Map.Entry<String, a> entry : B.entrySet()) {
                entry.getValue().c(entry.getKey());
            }
        }
    }

    public static boolean a(Context context, String str) {
        if (((ViewGroup) b.h(context).findViewById(16908290)).findViewById(z) == null) {
            return false;
        }
        b.f(context);
        if (d(str).n() == null) {
            return true;
        }
        d(str).n().e();
        return true;
    }

    public static synchronized a d(String str) {
        a aVar;
        synchronized (a.class) {
            if (!TextUtils.isEmpty(str)) {
                aVar = B.get(str);
                if (aVar == null) {
                    aVar = new a();
                    B.put(str, aVar);
                }
            } else {
                throw new IllegalStateException("key not be empty");
            }
        }
        return aVar;
    }

    public static void e(String str) {
        if (d(str).i() != null) {
            d(str).i().d();
        }
        d(str).j();
    }

    public static void f(String str) {
        B.remove(str);
    }

    public static void z() {
        if (B.size() > 0) {
            for (Map.Entry<String, a> entry : B.entrySet()) {
                e(entry.getKey());
            }
        }
        B.clear();
    }

    public void b(String str) {
        if (d(str).i() != null) {
            d(str).i().b();
        }
    }

    public void c(String str) {
        if (d(str).i() != null) {
            d(str).i().f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.c
    protected com.shuyu.gsyvideoplayer.i.a t() {
        return new com.shuyu.gsyvideoplayer.i.b();
    }

    public static void b(boolean z2) {
        if (B.size() > 0) {
            for (Map.Entry<String, a> entry : B.entrySet()) {
                entry.getValue().a(entry.getKey(), z2);
            }
        }
    }

    public void a(String str, boolean z2) {
        if (d(str).i() != null) {
            d(str).i().a(z2);
        }
    }

    public static boolean a(Activity activity) {
        View findViewById = ((ViewGroup) b.h(activity).findViewById(16908290)).findViewById(z);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }
}
