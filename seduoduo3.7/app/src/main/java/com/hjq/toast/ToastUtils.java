package com.hjq.toast;

import android.app.AppOpsManager;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.hjq.toast.style.ToastBlackStyle;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public final class ToastUtils {

    /* renamed from: a */
    public static IToastInterceptor f32471a;

    /* renamed from: b */
    public static IToastStrategy f32472b;

    /* renamed from: c */
    public static IToastStyle f32473c;

    /* renamed from: d */
    public static Toast f32474d;

    /* renamed from: a */
    public static void m8725a(Application application) {
        m8717a((Object) application);
        if (f32471a == null) {
            m8721a((IToastInterceptor) new ToastInterceptor());
        }
        if (f32472b == null) {
            m8720a((IToastStrategy) new ToastStrategy());
        }
        if (f32473c == null) {
            m8719a((IToastStyle) new ToastBlackStyle(application));
        }
        if (!m8716b(application)) {
            m8722a((Toast) new SupportToast(application));
        } else if (Build.VERSION.SDK_INT == 25) {
            m8722a((Toast) new SafeToast(application));
        } else {
            m8722a((Toast) new BaseToast(application));
        }
        m8723a((View) m8724a(application.getApplicationContext()));
        m8726a(f32473c.mo8705h(), f32473c.mo8706j(), f32473c.mo8704k());
    }

    /* renamed from: b */
    public static boolean m8716b(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return ((NotificationManager) context.getSystemService(ServiceManagerNative.NOTIFICATION)).areNotificationsEnabled();
        }
        if (i < 19) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i2 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            return ((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i2), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    /* renamed from: a */
    public static synchronized void m8718a(CharSequence charSequence) {
        synchronized (ToastUtils.class) {
            m8727a();
            if (!f32471a.mo8732a(f32474d, charSequence)) {
                f32472b.mo8729a(charSequence);
            }
        }
    }

    /* renamed from: a */
    public static void m8726a(int i, int i2, int i3) {
        m8727a();
        if (Build.VERSION.SDK_INT >= 17) {
            i = Gravity.getAbsoluteGravity(i, f32474d.getView().getResources().getConfiguration().getLayoutDirection());
        }
        f32474d.setGravity(i, i2, i3);
    }

    /* renamed from: a */
    public static void m8723a(View view) {
        m8727a();
        m8717a((Object) view);
        if (view.getContext() instanceof Application) {
            Toast toast = f32474d;
            if (toast != null) {
                toast.cancel();
                f32474d.setView(view);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The view must be initialized using the context of the application");
    }

    /* renamed from: a */
    public static void m8719a(IToastStyle iToastStyle) {
        m8717a((Object) iToastStyle);
        f32473c = iToastStyle;
        Toast toast = f32474d;
        if (toast != null) {
            toast.cancel();
            Toast toast2 = f32474d;
            toast2.setView(m8724a(toast2.getView().getContext().getApplicationContext()));
            f32474d.setGravity(f32473c.mo8705h(), f32473c.mo8706j(), f32473c.mo8704k());
        }
    }

    /* renamed from: a */
    public static void m8722a(Toast toast) {
        m8717a((Object) toast);
        f32474d = toast;
        IToastStrategy iToastStrategy = f32472b;
        if (iToastStrategy != null) {
            iToastStrategy.mo8730a(f32474d);
        }
    }

    /* renamed from: a */
    public static void m8720a(IToastStrategy iToastStrategy) {
        m8717a((Object) iToastStrategy);
        f32472b = iToastStrategy;
        Toast toast = f32474d;
        if (toast != null) {
            f32472b.mo8730a(toast);
        }
    }

    /* renamed from: a */
    public static void m8721a(IToastInterceptor iToastInterceptor) {
        m8717a((Object) iToastInterceptor);
        f32471a = iToastInterceptor;
    }

    /* renamed from: a */
    public static void m8727a() {
        if (f32474d == null) {
            throw new IllegalStateException("ToastUtils has not been initialized");
        }
    }

    /* renamed from: a */
    public static void m8717a(Object obj) {
        if (obj == null) {
            throw new NullPointerException("are you ok?");
        }
    }

    /* renamed from: a */
    public static TextView m8724a(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(f32473c.mo8698l());
        gradientDrawable.setCornerRadius(f32473c.mo8700i());
        TextView textView = new TextView(context);
        textView.setId(16908299);
        textView.setTextColor(f32473c.mo8699d());
        textView.setTextSize(0, f32473c.getTextSize());
        if (Build.VERSION.SDK_INT >= 16) {
            textView.setPaddingRelative(f32473c.mo8703b(), f32473c.mo8701g(), f32473c.mo8711a(), f32473c.mo8708c());
        } else {
            textView.setPadding(f32473c.mo8703b(), f32473c.mo8701g(), f32473c.mo8711a(), f32473c.mo8708c());
        }
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        if (Build.VERSION.SDK_INT >= 16) {
            textView.setBackground(gradientDrawable);
        } else {
            textView.setBackgroundDrawable(gradientDrawable);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            textView.setZ(f32473c.mo8702f());
        }
        if (f32473c.mo8707e() > 0) {
            textView.setMaxLines(f32473c.mo8707e());
        }
        return textView;
    }
}
