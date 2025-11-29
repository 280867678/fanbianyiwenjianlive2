package com.shuyu.gsyvideoplayer.p325f;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.WindowManager;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.TintContextWrapper;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.constant.CacheConstants;
import java.io.File;
import java.util.Formatter;
import java.util.Locale;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.shuyu.gsyvideoplayer.f.b */
/* loaded from: classes2.dex */
public class CommonUtil {
    /* renamed from: a */
    public static String m5519a(int i) {
        if (i <= 0 || i >= 86400000) {
            return "00:00";
        }
        int i2 = i / 1000;
        int i3 = i2 % 60;
        int i4 = (i2 / 60) % 60;
        int i5 = i2 / CacheConstants.f12259c;
        Formatter formatter = new Formatter(new StringBuilder(), Locale.getDefault());
        return i5 > 0 ? formatter.format("%d:%02d:%02d", Integer.valueOf(i5), Integer.valueOf(i4), Integer.valueOf(i3)).toString() : formatter.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3)).toString();
    }

    /* renamed from: a */
    public static boolean m5516a(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1).isConnected();
    }

    /* renamed from: b */
    public static Activity m5510b(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof TintContextWrapper) {
            return m5510b(((TintContextWrapper) context).getBaseContext());
        }
        if (context instanceof ContextWrapper) {
            return m5510b(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: c */
    public static int m5507c(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: a */
    public static int m5517a(Activity activity) {
        TypedValue typedValue = new TypedValue();
        if (activity.getTheme().resolveAttribute(16843499, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics());
        }
        return 0;
    }

    /* renamed from: a */
    public static void m5513a(Context context, boolean z, boolean z2) {
        AppCompatActivity e;
        ActionBar supportActionBar;
        if (!(!z || (e = m5505e(context)) == null || (supportActionBar = e.getSupportActionBar()) == null)) {
            supportActionBar.mo43493i(false);
            supportActionBar.mo43481n();
        }
        if (!z2) {
            return;
        }
        if (context instanceof FragmentActivity) {
            ((FragmentActivity) context).getWindow().setFlags(1024, 1024);
        } else {
            m5505e(context).getWindow().setFlags(1024, 1024);
        }
    }

    /* renamed from: b */
    public static void m5508b(Context context, boolean z, boolean z2) {
        AppCompatActivity e;
        ActionBar supportActionBar;
        if (!(!z || (e = m5505e(context)) == null || (supportActionBar = e.getSupportActionBar()) == null)) {
            supportActionBar.mo43493i(false);
            supportActionBar.mo43484m();
        }
        if (!z2) {
            return;
        }
        if (context instanceof FragmentActivity) {
            ((FragmentActivity) context).getWindow().clearFlags(1024);
        } else {
            m5505e(context).getWindow().clearFlags(1024);
        }
    }

    /* renamed from: d */
    public static void m5506d(Context context) {
        if (Build.VERSION.SDK_INT >= 19) {
            ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(2562);
        } else {
            ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(514);
        }
    }

    /* renamed from: a */
    public static void m5514a(Context context, int i) {
        ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(i);
    }

    /* renamed from: e */
    public static AppCompatActivity m5505e(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof AppCompatActivity) {
            return (AppCompatActivity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            return m5505e(((ContextThemeWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: a */
    public static int m5515a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public static int m5509b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: f */
    public static int m5504f(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* renamed from: g */
    public static int m5503g(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: a */
    public static String m5518a(long j) {
        if (j >= 0 && j < 1024) {
            return j + " KB/s";
        } else if (j >= 1024 && j < 1048576) {
            return Long.toString(j / 1024) + " KB/s";
        } else if (j < 1048576 || j >= IjkMediaMeta.f37937X) {
            return "";
        } else {
            return Long.toString(j / 1048576) + " MB/s";
        }
    }

    /* renamed from: a */
    public static void m5512a(String str) {
        String[] list;
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
            return;
        }
        for (String str2 : file.list()) {
            m5512a(str + File.separator + str2);
        }
        file.delete();
    }

    /* renamed from: h */
    public static Activity m5502h(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof TintContextWrapper) {
            return m5510b(((TintContextWrapper) context).getBaseContext());
        }
        if (context instanceof ContextWrapper) {
            return m5510b(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m5511b(Activity activity) {
        return activity.getWindowManager().getDefaultDisplay().getRotation() == 1 || activity.getWindowManager().getDefaultDisplay().getRotation() == 3;
    }
}
