package p063c.p219j.p220a.p233q.p240g;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.p380uc.crashsdk.export.LogType;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.q.g.b */
/* loaded from: classes.dex */
public class C3150b {

    /* renamed from: a */
    private static C3150b f13163a;

    /* renamed from: b */
    private Boolean f13164b = null;

    private C3150b() {
    }

    /* renamed from: a */
    public static C3150b m14970a() {
        if (f13163a == null) {
            synchronized (C3150b.class) {
                if (f13163a == null) {
                    f13163a = new C3150b();
                }
            }
        }
        return f13163a;
    }

    /* renamed from: c */
    private String m14968c(String str) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                String readLine = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return readLine;
            } catch (IOException unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: e */
    private void m14966e(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.flags |= 1024;
        activity.getWindow().setAttributes(attributes);
    }

    /* renamed from: f */
    private boolean m14965f() {
        String str = Build.DISPLAY;
        if (!TextUtils.isEmpty(str) && str.contains("Flyme")) {
            for (String str2 : str.split(" ")) {
                if (str2.matches("^[4-9]\\.(\\d+\\.)+\\S*")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    private boolean m14964g() {
        String m14968c = m14968c("ro.miui.ui.version.code");
        if (!TextUtils.isEmpty(m14968c)) {
            try {
                return Integer.parseInt(m14968c) >= 4;
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: i */
    private void m14962i(Activity activity, boolean z) {
        int systemUiVisibility;
        View decorView;
        if (Build.VERSION.SDK_INT >= 23) {
            Window window = activity.getWindow();
            if (z) {
                window.addFlags(Integer.MIN_VALUE);
                window.clearFlags(67108864);
                decorView = window.getDecorView();
                systemUiVisibility = 8192;
            } else {
                systemUiVisibility = window.getDecorView().getSystemUiVisibility() & (-8193);
                decorView = window.getDecorView();
            }
            decorView.setSystemUiVisibility(systemUiVisibility);
        }
    }

    /* renamed from: j */
    private void m14961j(Activity activity, boolean z) {
        Class<?> cls = activity.getWindow().getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Class<?> cls3 = Integer.TYPE;
            Method method = cls.getMethod("setExtraFlags", cls3, cls3);
            Window window = activity.getWindow();
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(z ? i : 0);
            objArr[1] = Integer.valueOf(i);
            method.invoke(window, objArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
        m14962i(activity, z);
    }

    /* renamed from: k */
    private void m14960k(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.flags &= -1025;
        activity.getWindow().setAttributes(attributes);
    }

    /* renamed from: b */
    public int m14969b(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : (int) ((context.getResources().getDisplayMetrics().density * 23.0f) + 0.5f);
    }

    /* renamed from: d */
    public boolean m14967d(Activity activity) {
        Boolean bool;
        if (this.f13164b == null) {
            if (Build.VERSION.SDK_INT >= 17) {
                int i = activity.getResources().getDisplayMetrics().heightPixels;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                bool = Boolean.valueOf(displayMetrics.heightPixels - i > 0);
            } else {
                bool = Boolean.TRUE;
            }
            this.f13164b = bool;
        }
        return this.f13164b.booleanValue();
    }

    /* renamed from: h */
    public void m14963h(Activity activity, boolean z) {
        if (m14965f()) {
            C3149a.m14974c(activity, z);
        } else if (m14964g()) {
            m14961j(activity, z);
        } else {
            m14962i(activity, z);
        }
    }

    /* renamed from: l */
    public void m14959l(Activity activity, View view) {
        if (!m14967d(activity)) {
            m14966e(activity);
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            view.setSystemUiVisibility(4871);
        } else if (i < 16) {
        } else {
            view.setSystemUiVisibility(775);
        }
    }

    /* renamed from: m */
    public void m14958m(Activity activity, View view) {
        if (!m14967d(activity)) {
            activity.getWindow().addFlags(LogType.UNEXP);
            activity.getWindow().addFlags(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        } else if (Build.VERSION.SDK_INT < 16) {
        } else {
            view.setSystemUiVisibility(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        }
    }

    /* renamed from: n */
    public void m14957n(Activity activity, View view) {
        if (!m14967d(activity)) {
            m14960k(activity);
        } else if (Build.VERSION.SDK_INT < 16) {
        } else {
            view.setSystemUiVisibility(1536);
        }
    }
}
