package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationManagerCompat;
import com.blankj.utilcode.util.Utils;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.lang.reflect.Field;

/* renamed from: com.blankj.utilcode.util.ay */
/* loaded from: classes.dex */
public final class ToastUtils {

    /* renamed from: c */
    private static final String f11056c = "null";

    /* renamed from: d */
    private static AbstractC1703b f11057d;

    /* renamed from: b */
    private static final Handler f11055b = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    private static int f11058e = -1;

    /* renamed from: f */
    private static int f11059f = -1;

    /* renamed from: g */
    private static int f11060g = -1;

    /* renamed from: a */
    private static final int f11054a = -16777217;

    /* renamed from: h */
    private static int f11061h = f11054a;

    /* renamed from: i */
    private static int f11062i = -1;

    /* renamed from: j */
    private static int f11063j = f11054a;

    /* renamed from: k */
    private static int f11064k = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToastUtils.java */
    /* renamed from: com.blankj.utilcode.util.ay$b */
    /* loaded from: classes.dex */
    public interface AbstractC1703b {
        /* renamed from: a */
        View mo26572a();

        /* renamed from: a */
        void mo26571a(int i);

        /* renamed from: a */
        void mo26570a(int i, int i2, int i3);

        /* renamed from: a */
        void mo26569a(View view);

        /* renamed from: a */
        void mo26568a(CharSequence charSequence);

        /* renamed from: b */
        void mo26563b();

        /* renamed from: b */
        void mo26567b(@StringRes int i);

        /* renamed from: c */
        void mo26562c();
    }

    private ToastUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m26603a(int i, int i2, int i3) {
        f11058e = i;
        f11059f = i2;
        f11060g = i3;
    }

    /* renamed from: a */
    public static void m26605a(@ColorInt int i) {
        f11061h = i;
    }

    /* renamed from: b */
    public static void m26592b(@DrawableRes int i) {
        f11062i = i;
    }

    /* renamed from: c */
    public static void m26586c(@ColorInt int i) {
        f11063j = i;
    }

    /* renamed from: d */
    public static void m26584d(int i) {
        f11064k = i;
    }

    /* renamed from: a */
    public static void m26597a(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = f11056c;
        }
        m26596a(charSequence, 0);
    }

    /* renamed from: e */
    public static void m26582e(@StringRes int i) {
        m26604a(i, 0);
    }

    /* renamed from: a */
    public static void m26601a(@StringRes int i, Object... objArr) {
        m26602a(i, 0, objArr);
    }

    /* renamed from: a */
    public static void m26594a(String str, Object... objArr) {
        m26595a(str, 0, objArr);
    }

    /* renamed from: b */
    public static void m26589b(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = f11056c;
        }
        m26596a(charSequence, 1);
    }

    /* renamed from: f */
    public static void m26580f(@StringRes int i) {
        m26604a(i, 1);
    }

    /* renamed from: b */
    public static void m26591b(@StringRes int i, Object... objArr) {
        m26602a(i, 1, objArr);
    }

    /* renamed from: b */
    public static void m26588b(String str, Object... objArr) {
        m26595a(str, 1, objArr);
    }

    /* renamed from: g */
    public static View m26578g(@LayoutRes int i) {
        View i2 = m26574i(i);
        m26600a(i2, 0);
        return i2;
    }

    /* renamed from: h */
    public static View m26576h(@LayoutRes int i) {
        View i2 = m26574i(i);
        m26600a(i2, 1);
        return i2;
    }

    /* renamed from: a */
    public static void m26606a() {
        AbstractC1703b bVar = f11057d;
        if (bVar != null) {
            bVar.mo26562c();
        }
    }

    /* renamed from: a */
    private static void m26604a(int i, int i2) {
        try {
            m26596a(Utils.m27424a().getResources().getText(i), i2);
        } catch (Exception unused) {
            m26596a(String.valueOf(i), i2);
        }
    }

    /* renamed from: a */
    private static void m26602a(int i, int i2, Object... objArr) {
        try {
            m26596a(String.format(Utils.m27424a().getResources().getText(i).toString(), objArr), i2);
        } catch (Exception unused) {
            m26596a(String.valueOf(i), i2);
        }
    }

    /* renamed from: a */
    private static void m26595a(String str, int i, Object... objArr) {
        String str2;
        if (str == null) {
            str2 = f11056c;
        } else {
            str2 = String.format(str, objArr);
            if (str2 == null) {
                str2 = f11056c;
            }
        }
        m26596a(str2, i);
    }

    /* renamed from: a */
    private static void m26596a(final CharSequence charSequence, final int i) {
        f11055b.post(new Runnable() { // from class: com.blankj.utilcode.util.ay.1
            @Override // java.lang.Runnable
            @SuppressLint({"ShowToast"})
            public void run() {
                ToastUtils.m26606a();
                AbstractC1703b unused = ToastUtils.f11057d = C1706d.m26565a(Utils.m27424a(), charSequence, i);
                TextView textView = (TextView) ToastUtils.f11057d.mo26572a().findViewById(16908299);
                if (ToastUtils.f11063j != ToastUtils.f11054a) {
                    textView.setTextColor(ToastUtils.f11063j);
                }
                if (ToastUtils.f11064k != -1) {
                    textView.setTextSize(ToastUtils.f11064k);
                }
                if (!(ToastUtils.f11058e == -1 && ToastUtils.f11059f == -1 && ToastUtils.f11060g == -1)) {
                    ToastUtils.f11057d.mo26570a(ToastUtils.f11058e, ToastUtils.f11059f, ToastUtils.f11060g);
                }
                ToastUtils.m26590b(textView);
                ToastUtils.f11057d.mo26563b();
            }
        });
    }

    /* renamed from: a */
    private static void m26600a(final View view, final int i) {
        f11055b.post(new Runnable() { // from class: com.blankj.utilcode.util.ay.2
            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.m26606a();
                AbstractC1703b unused = ToastUtils.f11057d = C1706d.m26566a(Utils.m27424a());
                ToastUtils.f11057d.mo26569a(view);
                ToastUtils.f11057d.mo26571a(i);
                if (!(ToastUtils.f11058e == -1 && ToastUtils.f11059f == -1 && ToastUtils.f11060g == -1)) {
                    ToastUtils.f11057d.mo26570a(ToastUtils.f11058e, ToastUtils.f11059f, ToastUtils.f11060g);
                }
                ToastUtils.m26573j();
                ToastUtils.f11057d.mo26563b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static void m26573j() {
        if (f11062i != -1) {
            f11057d.mo26572a().setBackgroundResource(f11062i);
        } else if (f11061h != f11054a) {
            View a = f11057d.mo26572a();
            Drawable background = a.getBackground();
            if (background != null) {
                background.setColorFilter(new PorterDuffColorFilter(f11061h, PorterDuff.Mode.SRC_IN));
            } else if (Build.VERSION.SDK_INT >= 16) {
                a.setBackground(new ColorDrawable(f11061h));
            } else {
                a.setBackgroundDrawable(new ColorDrawable(f11061h));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m26590b(TextView textView) {
        if (f11062i != -1) {
            f11057d.mo26572a().setBackgroundResource(f11062i);
            textView.setBackgroundColor(0);
        } else if (f11061h != f11054a) {
            View a = f11057d.mo26572a();
            Drawable background = a.getBackground();
            Drawable background2 = textView.getBackground();
            if (background != null && background2 != null) {
                background.setColorFilter(new PorterDuffColorFilter(f11061h, PorterDuff.Mode.SRC_IN));
                textView.setBackgroundColor(0);
            } else if (background != null) {
                background.setColorFilter(new PorterDuffColorFilter(f11061h, PorterDuff.Mode.SRC_IN));
            } else if (background2 != null) {
                background2.setColorFilter(new PorterDuffColorFilter(f11061h, PorterDuff.Mode.SRC_IN));
            } else {
                a.setBackgroundColor(f11061h);
            }
        }
    }

    /* renamed from: i */
    private static View m26574i(@LayoutRes int i) {
        return ((LayoutInflater) Utils.m27424a().getSystemService("layout_inflater")).inflate(i, (ViewGroup) null);
    }

    /* compiled from: ToastUtils.java */
    /* renamed from: com.blankj.utilcode.util.ay$d */
    /* loaded from: classes.dex */
    static class C1706d {
        C1706d() {
        }

        /* renamed from: a */
        static AbstractC1703b m26565a(Context context, CharSequence charSequence, int i) {
            if (NotificationManagerCompat.m36099a(context).m36093b()) {
                return new C1704c(m26564b(context, charSequence, i));
            }
            return new C1707e(m26564b(context, charSequence, i));
        }

        /* renamed from: a */
        static AbstractC1703b m26566a(Context context) {
            if (NotificationManagerCompat.m36099a(context).m36093b()) {
                return new C1704c(new Toast(context));
            }
            return new C1707e(new Toast(context));
        }

        /* renamed from: b */
        private static Toast m26564b(Context context, CharSequence charSequence, int i) {
            Toast makeText = Toast.makeText(context, "", i);
            makeText.setText(charSequence);
            return makeText;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToastUtils.java */
    /* renamed from: com.blankj.utilcode.util.ay$c */
    /* loaded from: classes.dex */
    public static class C1704c extends AbstractC1702a {
        C1704c(Toast toast) {
            super(toast);
            if (Build.VERSION.SDK_INT == 25) {
                try {
                    Field declaredField = Toast.class.getDeclaredField("mTN");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(toast);
                    Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, new HandlerC1705a((Handler) declaredField2.get(obj)));
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1703b
        /* renamed from: b */
        public void mo26563b() {
            this.f11069a.show();
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1703b
        /* renamed from: c */
        public void mo26562c() {
            this.f11069a.cancel();
        }

        /* compiled from: ToastUtils.java */
        /* renamed from: com.blankj.utilcode.util.ay$c$a */
        /* loaded from: classes.dex */
        static class HandlerC1705a extends Handler {

            /* renamed from: a */
            private Handler f11070a;

            HandlerC1705a(Handler handler) {
                this.f11070a = handler;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                this.f11070a.handleMessage(message);
            }

            @Override // android.os.Handler
            public void dispatchMessage(Message message) {
                try {
                    this.f11070a.dispatchMessage(message);
                } catch (Exception e) {
                    Log.e("ToastUtils", e.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToastUtils.java */
    /* renamed from: com.blankj.utilcode.util.ay$e */
    /* loaded from: classes.dex */
    public static class C1707e extends AbstractC1702a {

        /* renamed from: e */
        private static final Utils.AbstractC1676b f11071e = new Utils.AbstractC1676b() { // from class: com.blankj.utilcode.util.ay.e.1
            @Override // com.blankj.utilcode.util.Utils.AbstractC1676b
            /* renamed from: a */
            public void mo26561a(Activity activity) {
                if (ToastUtils.f11057d != null) {
                    ToastUtils.f11057d.mo26562c();
                }
            }
        };

        /* renamed from: b */
        private View f11072b;

        /* renamed from: c */
        private WindowManager f11073c;

        /* renamed from: d */
        private WindowManager.LayoutParams f11074d = new WindowManager.LayoutParams();

        C1707e(Toast toast) {
            super(toast);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1703b
        /* renamed from: b */
        public void mo26563b() {
            int i;
            this.f11072b = this.f11069a.getView();
            if (this.f11072b != null) {
                Context context = this.f11069a.getView().getContext();
                if (Build.VERSION.SDK_INT < 25) {
                    this.f11073c = (WindowManager) context.getSystemService("window");
                    this.f11074d.type = 2005;
                } else if (Build.VERSION.SDK_INT == 25) {
                    Context d = Utils.m27419d();
                    if (!(d instanceof Activity)) {
                        Log.e("ToastUtils", "Couldn't get top Activity.");
                        return;
                    }
                    Activity activity = (Activity) d;
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        Log.e("ToastUtils", activity + " is useless");
                        return;
                    }
                    this.f11073c = activity.getWindowManager();
                    this.f11074d.type = 99;
                    Utils.m27421b().m27414a(activity, f11071e);
                } else {
                    this.f11073c = (WindowManager) context.getSystemService("window");
                    this.f11074d.type = 2037;
                }
                Configuration configuration = context.getResources().getConfiguration();
                if (Build.VERSION.SDK_INT >= 17) {
                    i = Gravity.getAbsoluteGravity(this.f11069a.getGravity(), configuration.getLayoutDirection());
                } else {
                    i = this.f11069a.getGravity();
                }
                this.f11074d.y = this.f11069a.getYOffset();
                WindowManager.LayoutParams layoutParams = this.f11074d;
                layoutParams.height = -2;
                layoutParams.width = -2;
                layoutParams.format = -3;
                layoutParams.windowAnimations = 16973828;
                layoutParams.setTitle("ToastWithoutNotification");
                WindowManager.LayoutParams layoutParams2 = this.f11074d;
                layoutParams2.flags = 152;
                layoutParams2.gravity = i;
                if ((i & 7) == 7) {
                    layoutParams2.horizontalWeight = 1.0f;
                }
                if ((i & 112) == 112) {
                    this.f11074d.verticalWeight = 1.0f;
                }
                this.f11074d.x = this.f11069a.getXOffset();
                this.f11074d.packageName = Utils.m27424a().getPackageName();
                try {
                    if (this.f11073c != null) {
                        this.f11073c.addView(this.f11072b, this.f11074d);
                    }
                } catch (Exception unused) {
                }
                ToastUtils.f11055b.postDelayed(new Runnable() { // from class: com.blankj.utilcode.util.ay.e.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C1707e.this.mo26562c();
                    }
                }, this.f11069a.getDuration() == 0 ? AdaptiveTrackSelection.f17650f : 3500L);
            }
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1703b
        /* renamed from: c */
        public void mo26562c() {
            try {
                if (this.f11073c != null) {
                    this.f11073c.removeViewImmediate(this.f11072b);
                }
            } catch (Exception unused) {
            }
            this.f11072b = null;
            this.f11073c = null;
            this.f11069a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToastUtils.java */
    /* renamed from: com.blankj.utilcode.util.ay$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1702a implements AbstractC1703b {

        /* renamed from: a */
        Toast f11069a;

        AbstractC1702a(Toast toast) {
            this.f11069a = toast;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1703b
        /* renamed from: a */
        public void mo26569a(View view) {
            this.f11069a.setView(view);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1703b
        /* renamed from: a */
        public View mo26572a() {
            return this.f11069a.getView();
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1703b
        /* renamed from: a */
        public void mo26571a(int i) {
            this.f11069a.setDuration(i);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1703b
        /* renamed from: a */
        public void mo26570a(int i, int i2, int i3) {
            this.f11069a.setGravity(i, i2, i3);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1703b
        /* renamed from: b */
        public void mo26567b(int i) {
            this.f11069a.setText(i);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1703b
        /* renamed from: a */
        public void mo26568a(CharSequence charSequence) {
            this.f11069a.setText(charSequence);
        }
    }
}
