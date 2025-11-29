package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationManagerCompat;
import com.blankj.utilcode.util.C1973bg;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.lang.reflect.Field;

/* renamed from: com.blankj.utilcode.util.bd */
/* loaded from: classes.dex */
public final class ToastUtils {

    /* renamed from: a */
    private static final int f12755a = -16777217;

    /* renamed from: b */
    private static final String f12756b = "null";

    /* renamed from: c */
    private static AbstractC1961b f12757c = null;

    /* renamed from: d */
    private static int f12758d = -1;

    /* renamed from: e */
    private static int f12759e = -1;

    /* renamed from: f */
    private static int f12760f = -1;

    /* renamed from: g */
    private static int f12761g = -16777217;

    /* renamed from: h */
    private static int f12762h = -1;

    /* renamed from: i */
    private static int f12763i = -16777217;

    /* renamed from: j */
    private static int f12764j = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToastUtils.java */
    /* renamed from: com.blankj.utilcode.util.bd$b */
    /* loaded from: classes.dex */
    public interface AbstractC1961b {
        /* renamed from: a */
        View mo30030a();

        /* renamed from: a */
        void mo30029a(int i);

        /* renamed from: a */
        void mo30028a(int i, int i2, int i3);

        /* renamed from: a */
        void mo30027a(View view);

        /* renamed from: a */
        void mo30026a(CharSequence charSequence);

        /* renamed from: b */
        void mo30020b();

        /* renamed from: b */
        void mo30025b(@StringRes int i);

        /* renamed from: c */
        void mo30019c();
    }

    private ToastUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m30062a(int i, int i2, int i3) {
        f12758d = i;
        f12759e = i2;
        f12760f = i3;
    }

    /* renamed from: a */
    public static void m30064a(@ColorInt int i) {
        f12761g = i;
    }

    /* renamed from: b */
    public static void m30050b(@DrawableRes int i) {
        f12762h = i;
    }

    /* renamed from: c */
    public static void m30043c(@ColorInt int i) {
        f12763i = i;
    }

    /* renamed from: d */
    public static void m30041d(int i) {
        f12764j = i;
    }

    /* renamed from: a */
    public static void m30055a(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = f12756b;
        }
        m30054a(charSequence, 0);
    }

    /* renamed from: e */
    public static void m30039e(@StringRes int i) {
        m30063a(i, 0);
    }

    /* renamed from: a */
    public static void m30060a(@StringRes int i, Object... objArr) {
        m30061a(i, 0, objArr);
    }

    /* renamed from: a */
    public static void m30052a(String str, Object... objArr) {
        m30053a(str, 0, objArr);
    }

    /* renamed from: b */
    public static void m30046b(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = f12756b;
        }
        m30054a(charSequence, 1);
    }

    /* renamed from: f */
    public static void m30037f(@StringRes int i) {
        m30063a(i, 1);
    }

    /* renamed from: b */
    public static void m30049b(@StringRes int i, Object... objArr) {
        m30061a(i, 1, objArr);
    }

    /* renamed from: b */
    public static void m30045b(String str, Object... objArr) {
        m30053a(str, 1, objArr);
    }

    /* renamed from: g */
    public static View m30035g(@LayoutRes int i) {
        return m30059a(m30031i(i));
    }

    /* renamed from: a */
    public static View m30059a(View view) {
        m30058a(view, 0);
        return view;
    }

    /* renamed from: h */
    public static View m30033h(@LayoutRes int i) {
        return m30048b(m30031i(i));
    }

    /* renamed from: b */
    public static View m30048b(View view) {
        m30058a(view, 1);
        return view;
    }

    /* renamed from: a */
    public static void m30065a() {
        AbstractC1961b bVar = f12757c;
        if (bVar != null) {
            bVar.mo30019c();
        }
    }

    /* renamed from: a */
    private static void m30063a(int i, int i2) {
        m30061a(i, i2, null);
    }

    /* renamed from: a */
    private static void m30061a(int i, int i2, Object... objArr) {
        try {
            CharSequence text = C1973bg.m29992a().getResources().getText(i);
            if (objArr != null && objArr.length > 0) {
                text = String.format(text.toString(), objArr);
            }
            m30054a(text, i2);
        } catch (Exception unused) {
            m30054a(String.valueOf(i), i2);
        }
    }

    /* renamed from: a */
    private static void m30053a(String str, int i, Object... objArr) {
        if (str == null) {
            str = f12756b;
        } else if (objArr != null && objArr.length > 0) {
            str = String.format(str, objArr);
        }
        m30054a(str, i);
    }

    /* renamed from: a */
    private static void m30054a(final CharSequence charSequence, final int i) {
        UtilsBridge.m29926a(new Runnable() { // from class: com.blankj.utilcode.util.bd.1
            @Override // java.lang.Runnable
            @SuppressLint({"ShowToast"})
            public void run() {
                ToastUtils.m30065a();
                AbstractC1961b unused = ToastUtils.f12757c = C1964d.m30023a(C1973bg.m29992a(), charSequence, i);
                View a = ToastUtils.f12757c.mo30030a();
                if (a != null) {
                    TextView textView = (TextView) a.findViewById(16908299);
                    if (ToastUtils.f12763i != ToastUtils.f12755a) {
                        textView.setTextColor(ToastUtils.f12763i);
                    }
                    if (ToastUtils.f12764j != -1) {
                        textView.setTextSize(ToastUtils.f12764j);
                    }
                    if (!(ToastUtils.f12758d == -1 && ToastUtils.f12759e == -1 && ToastUtils.f12760f == -1)) {
                        ToastUtils.f12757c.mo30028a(ToastUtils.f12758d, ToastUtils.f12759e, ToastUtils.f12760f);
                    }
                    ToastUtils.m30047b(textView);
                    ToastUtils.f12757c.mo30020b();
                }
            }
        });
    }

    /* renamed from: a */
    private static void m30058a(final View view, final int i) {
        UtilsBridge.m29926a(new Runnable() { // from class: com.blankj.utilcode.util.bd.2
            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.m30065a();
                AbstractC1961b unused = ToastUtils.f12757c = C1964d.m30024a(C1973bg.m29992a());
                ToastUtils.f12757c.mo30027a(view);
                ToastUtils.f12757c.mo30029a(i);
                if (!(ToastUtils.f12758d == -1 && ToastUtils.f12759e == -1 && ToastUtils.f12760f == -1)) {
                    ToastUtils.f12757c.mo30028a(ToastUtils.f12758d, ToastUtils.f12759e, ToastUtils.f12760f);
                }
                ToastUtils.m30032i();
                ToastUtils.f12757c.mo30020b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static void m30032i() {
        if (f12762h != -1) {
            f12757c.mo30030a().setBackgroundResource(f12762h);
        } else if (f12761g != f12755a) {
            View a = f12757c.mo30030a();
            Drawable background = a.getBackground();
            if (background != null) {
                background.setColorFilter(new PorterDuffColorFilter(f12761g, PorterDuff.Mode.SRC_IN));
            } else if (Build.VERSION.SDK_INT >= 16) {
                a.setBackground(new ColorDrawable(f12761g));
            } else {
                a.setBackgroundDrawable(new ColorDrawable(f12761g));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m30047b(TextView textView) {
        if (f12762h != -1) {
            f12757c.mo30030a().setBackgroundResource(f12762h);
            textView.setBackgroundColor(0);
        } else if (f12761g != f12755a) {
            View a = f12757c.mo30030a();
            Drawable background = a.getBackground();
            Drawable background2 = textView.getBackground();
            if (background != null && background2 != null) {
                background.setColorFilter(new PorterDuffColorFilter(f12761g, PorterDuff.Mode.SRC_IN));
                textView.setBackgroundColor(0);
            } else if (background != null) {
                background.setColorFilter(new PorterDuffColorFilter(f12761g, PorterDuff.Mode.SRC_IN));
            } else if (background2 != null) {
                background2.setColorFilter(new PorterDuffColorFilter(f12761g, PorterDuff.Mode.SRC_IN));
            } else {
                a.setBackgroundColor(f12761g);
            }
        }
    }

    /* renamed from: i */
    private static View m30031i(@LayoutRes int i) {
        return ((LayoutInflater) C1973bg.m29992a().getSystemService("layout_inflater")).inflate(i, (ViewGroup) null);
    }

    /* compiled from: ToastUtils.java */
    /* renamed from: com.blankj.utilcode.util.bd$d */
    /* loaded from: classes.dex */
    static class C1964d {
        C1964d() {
        }

        /* renamed from: a */
        static AbstractC1961b m30023a(Context context, CharSequence charSequence, int i) {
            if (!NotificationManagerCompat.m39900a(context).m39894b() || Build.VERSION.SDK_INT < 23 || UtilsBridge.m29854o()) {
                return new C1965e(m30022b(context, charSequence, i));
            }
            return new C1962c(m30022b(context, charSequence, i));
        }

        /* renamed from: a */
        static AbstractC1961b m30024a(Context context) {
            if (!NotificationManagerCompat.m39900a(context).m39894b() || Build.VERSION.SDK_INT < 23 || UtilsBridge.m29854o()) {
                return new C1965e(new Toast(context));
            }
            return new C1962c(new Toast(context));
        }

        /* renamed from: b */
        private static Toast m30022b(Context context, CharSequence charSequence, int i) {
            Toast makeText = Toast.makeText(context, "", i);
            makeText.setText(charSequence);
            return makeText;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToastUtils.java */
    /* renamed from: com.blankj.utilcode.util.bd$c */
    /* loaded from: classes.dex */
    public static class C1962c extends AbstractC1960a {
        C1962c(Toast toast) {
            super(toast);
            if (Build.VERSION.SDK_INT == 25) {
                try {
                    Field declaredField = Toast.class.getDeclaredField("mTN");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(toast);
                    Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, new HandlerC1963a((Handler) declaredField2.get(obj)));
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1961b
        /* renamed from: b */
        public void mo30020b() {
            this.f12769a.show();
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1961b
        /* renamed from: c */
        public void mo30019c() {
            this.f12769a.cancel();
        }

        /* compiled from: ToastUtils.java */
        /* renamed from: com.blankj.utilcode.util.bd$c$a */
        /* loaded from: classes.dex */
        static class HandlerC1963a extends Handler {

            /* renamed from: a */
            private Handler f12770a;

            HandlerC1963a(Handler handler) {
                this.f12770a = handler;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                this.f12770a.handleMessage(message);
            }

            @Override // android.os.Handler
            public void dispatchMessage(Message message) {
                try {
                    this.f12770a.dispatchMessage(message);
                } catch (Exception e) {
                    Log.e("ToastUtils", e.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToastUtils.java */
    /* renamed from: com.blankj.utilcode.util.bd$e */
    /* loaded from: classes.dex */
    public static class C1965e extends AbstractC1960a {

        /* renamed from: b */
        private View f12771b;

        /* renamed from: c */
        private WindowManager f12772c;

        /* renamed from: d */
        private WindowManager.LayoutParams f12773d = new WindowManager.LayoutParams();

        C1965e(Toast toast) {
            super(toast);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1961b
        /* renamed from: b */
        public void mo30020b() {
            UtilsBridge.m29925a(new Runnable() { // from class: com.blankj.utilcode.util.bd.e.1
                @Override // java.lang.Runnable
                public void run() {
                    C1965e.this.m30018d();
                }
            }, 300L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m30018d() {
            if (this.f12769a != null) {
                this.f12771b = this.f12769a.getView();
                if (this.f12771b != null) {
                    Context context = this.f12769a.getView().getContext();
                    if (Build.VERSION.SDK_INT < 25) {
                        this.f12772c = (WindowManager) context.getSystemService("window");
                        this.f12773d.type = 2005;
                    } else if (UtilsBridge.m29854o()) {
                        this.f12772c = (WindowManager) context.getSystemService("window");
                        if (Build.VERSION.SDK_INT >= 26) {
                            this.f12773d.type = 2038;
                        } else {
                            this.f12773d.type = 2002;
                        }
                    } else {
                        Context h = UtilsBridge.m29872h();
                        if (!(h instanceof Activity)) {
                            Log.w("ToastUtils", "Couldn't get top Activity.");
                            new C1962c(this.f12769a).mo30020b();
                            return;
                        }
                        Activity activity = (Activity) h;
                        if (activity.isFinishing() || activity.isDestroyed()) {
                            Log.w("ToastUtils", activity + " is useless");
                            new C1962c(this.f12769a).mo30020b();
                            return;
                        }
                        this.f12772c = activity.getWindowManager();
                        this.f12773d.type = 99;
                        UtilsBridge.m29947a(activity, m30016f());
                    }
                    m30017e();
                    try {
                        if (this.f12772c != null) {
                            this.f12772c.addView(this.f12771b, this.f12773d);
                        }
                    } catch (Exception unused) {
                    }
                    UtilsBridge.m29925a(new Runnable() { // from class: com.blankj.utilcode.util.bd.e.2
                        @Override // java.lang.Runnable
                        public void run() {
                            C1965e.this.mo30019c();
                        }
                    }, this.f12769a.getDuration() == 0 ? AdaptiveTrackSelection.f19676f : 3500L);
                }
            }
        }

        /* renamed from: e */
        private void m30017e() {
            WindowManager.LayoutParams layoutParams = this.f12773d;
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = 16973828;
            layoutParams.setTitle("ToastWithoutNotification");
            WindowManager.LayoutParams layoutParams2 = this.f12773d;
            layoutParams2.flags = 152;
            layoutParams2.packageName = C1973bg.m29992a().getPackageName();
            this.f12773d.gravity = this.f12769a.getGravity();
            if ((this.f12773d.gravity & 7) == 7) {
                this.f12773d.horizontalWeight = 1.0f;
            }
            if ((this.f12773d.gravity & 112) == 112) {
                this.f12773d.verticalWeight = 1.0f;
            }
            this.f12773d.x = this.f12769a.getXOffset();
            this.f12773d.y = this.f12769a.getYOffset();
            this.f12773d.horizontalMargin = this.f12769a.getHorizontalMargin();
            this.f12773d.verticalMargin = this.f12769a.getVerticalMargin();
        }

        /* renamed from: f */
        private C1973bg.C1974a m30016f() {
            return new C1973bg.C1974a() { // from class: com.blankj.utilcode.util.bd.e.3
                @Override // com.blankj.utilcode.util.C1973bg.C1974a
                /* renamed from: a */
                public void mo29990a(@NonNull Activity activity) {
                    if (activity == null) {
                        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
                    } else if (ToastUtils.f12757c != null) {
                        activity.getWindow().getDecorView().setVisibility(8);
                        ToastUtils.f12757c.mo30019c();
                    }
                }
            };
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1961b
        /* renamed from: c */
        public void mo30019c() {
            try {
                if (this.f12772c != null) {
                    this.f12772c.removeViewImmediate(this.f12771b);
                }
            } catch (Exception unused) {
            }
            this.f12771b = null;
            this.f12772c = null;
            this.f12769a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToastUtils.java */
    /* renamed from: com.blankj.utilcode.util.bd$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1960a implements AbstractC1961b {

        /* renamed from: a */
        Toast f12769a;

        AbstractC1960a(Toast toast) {
            this.f12769a = toast;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1961b
        /* renamed from: a */
        public void mo30027a(View view) {
            this.f12769a.setView(view);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1961b
        /* renamed from: a */
        public View mo30030a() {
            return this.f12769a.getView();
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1961b
        /* renamed from: a */
        public void mo30029a(int i) {
            this.f12769a.setDuration(i);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1961b
        /* renamed from: a */
        public void mo30028a(int i, int i2, int i3) {
            this.f12769a.setGravity(i, i2, i3);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1961b
        /* renamed from: b */
        public void mo30025b(int i) {
            this.f12769a.setText(i);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC1961b
        /* renamed from: a */
        public void mo30026a(CharSequence charSequence) {
            this.f12769a.setText(charSequence);
        }
    }
}
