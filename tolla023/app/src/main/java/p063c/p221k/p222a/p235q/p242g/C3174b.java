package p063c.p221k.p222a.p235q.p242g;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.p385uc.crashsdk.export.LogType;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.k.a.q.g.b */
/* loaded from: classes.dex */
public class C3174b {

    /* renamed from: a */
    private static C3174b f13191a;

    /* renamed from: b */
    private Boolean f13192b = null;

    private C3174b() {
    }

    /* renamed from: a */
    public static C3174b m15971a() {
        if (f13191a == null) {
            synchronized (C3174b.class) {
                if (f13191a == null) {
                    f13191a = new C3174b();
                }
            }
        }
        return f13191a;
    }

    /* renamed from: c */
    private String m15969c(String str) {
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
    private void m15967e(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.flags |= 1024;
        activity.getWindow().setAttributes(attributes);
    }

    /* renamed from: f */
    private boolean m15966f() {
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
    private boolean m15965g() {
        String m15969c = m15969c("ro.miui.ui.version.code");
        if (!TextUtils.isEmpty(m15969c)) {
            try {
                return Integer.parseInt(m15969c) >= 4;
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: i */
    private void m15963i(Activity activity, boolean z) {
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
    private void m15962j(Activity activity, boolean z) {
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
        m15963i(activity, z);
    }

    /* renamed from: k */
    private void m15961k(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.flags &= -1025;
        activity.getWindow().setAttributes(attributes);
    }

    /* renamed from: b */
    public int m15970b(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : (int) ((context.getResources().getDisplayMetrics().density * 23.0f) + 0.5f);
    }

    /* renamed from: d */
    public boolean m15968d(Activity activity) {
        Boolean bool;
        if (this.f13192b == null) {
            if (Build.VERSION.SDK_INT >= 17) {
                int i = activity.getResources().getDisplayMetrics().heightPixels;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                bool = Boolean.valueOf(displayMetrics.heightPixels - i > 0);
            } else {
                bool = Boolean.TRUE;
            }
            this.f13192b = bool;
        }
        return this.f13192b.booleanValue();
    }

    /* renamed from: h */
    public void m15964h(Activity activity, boolean z) {
        if (m15966f()) {
            C3173a.m15975c(activity, z);
        } else if (m15965g()) {
            m15962j(activity, z);
        } else {
            m15963i(activity, z);
        }
    }

    /* renamed from: l */
    public void m15960l(Activity activity, View view) {
        if (!m15968d(activity)) {
            m15967e(activity);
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
    public void m15959m(Activity activity, View view) {
        if (!m15968d(activity)) {
            activity.getWindow().addFlags(LogType.UNEXP);
            activity.getWindow().addFlags(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        } else if (Build.VERSION.SDK_INT < 16) {
        } else {
            view.setSystemUiVisibility(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        }
    }

    /* renamed from: n */
    public void m15958n(Activity activity, View view) {
        if (!m15968d(activity)) {
            m15961k(activity);
        } else if (Build.VERSION.SDK_INT < 16) {
        } else {
            view.setSystemUiVisibility(1536);
        }
    }
}
