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
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.app.NotificationManagerCompat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import com.blankj.utilcode.util.Utils;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.reflect.Field;

/* renamed from: com.blankj.utilcode.util.ba */
/* loaded from: classes3.dex */
public final class C3654ba {

    /* renamed from: a */
    private static final int f10995a = -16777217;

    /* renamed from: b */
    private static final String f10996b = "null";

    /* renamed from: c */
    private static AbstractC3658b f10997c = null;

    /* renamed from: d */
    private static int f10998d = -1;

    /* renamed from: e */
    private static int f10999e = -1;

    /* renamed from: f */
    private static int f11000f = -1;

    /* renamed from: g */
    private static int f11001g = -16777217;

    /* renamed from: h */
    private static int f11002h = -1;

    /* renamed from: i */
    private static int f11003i = -16777217;

    /* renamed from: j */
    private static int f11004j = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.ba$b */
    /* loaded from: classes2.dex */
    public interface AbstractC3658b {
        /* renamed from: a */
        View mo58832a();

        /* renamed from: a */
        void mo58831a(int i);

        /* renamed from: a */
        void mo58830a(int i, int i2, int i3);

        /* renamed from: a */
        void mo58829a(View view);

        /* renamed from: a */
        void mo58828a(CharSequence charSequence);

        /* renamed from: b */
        void mo58823b();

        /* renamed from: b */
        void mo58827b(@AbstractC0220ap int i);

        /* renamed from: c */
        void mo58822c();
    }

    private C3654ba() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m58864a(int i, int i2, int i3) {
        f10998d = i;
        f10999e = i2;
        f11000f = i3;
    }

    /* renamed from: a */
    public static void m58866a(@AbstractC0237k int i) {
        f11001g = i;
    }

    /* renamed from: b */
    public static void m58852b(@AbstractC0242p int i) {
        f11002h = i;
    }

    /* renamed from: c */
    public static void m58845c(@AbstractC0237k int i) {
        f11003i = i;
    }

    /* renamed from: d */
    public static void m58843d(int i) {
        f11004j = i;
    }

    /* renamed from: a */
    public static void m58857a(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "null";
        }
        m58856a(charSequence, 0);
    }

    /* renamed from: e */
    public static void m58841e(@AbstractC0220ap int i) {
        m58865a(i, 0);
    }

    /* renamed from: a */
    public static void m58862a(@AbstractC0220ap int i, Object... objArr) {
        m58863a(i, 0, objArr);
    }

    /* renamed from: a */
    public static void m58854a(String str, Object... objArr) {
        m58855a(str, 0, objArr);
    }

    /* renamed from: b */
    public static void m58848b(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "null";
        }
        m58856a(charSequence, 1);
    }

    /* renamed from: f */
    public static void m58839f(@AbstractC0220ap int i) {
        m58865a(i, 1);
    }

    /* renamed from: b */
    public static void m58851b(@AbstractC0220ap int i, Object... objArr) {
        m58863a(i, 1, objArr);
    }

    /* renamed from: b */
    public static void m58847b(String str, Object... objArr) {
        m58855a(str, 1, objArr);
    }

    /* renamed from: g */
    public static View m58837g(@AbstractC0203aa int i) {
        return m58861a(m58833i(i));
    }

    /* renamed from: a */
    public static View m58861a(View view) {
        m58860a(view, 0);
        return view;
    }

    /* renamed from: h */
    public static View m58835h(@AbstractC0203aa int i) {
        return m58850b(m58833i(i));
    }

    /* renamed from: b */
    public static View m58850b(View view) {
        m58860a(view, 1);
        return view;
    }

    /* renamed from: a */
    public static void m58867a() {
        AbstractC3658b bVar = f10997c;
        if (bVar != null) {
            bVar.mo58822c();
        }
    }

    /* renamed from: a */
    private static void m58865a(int i, int i2) {
        try {
            m58856a(Utils.m59791a().getResources().getText(i), i2);
        } catch (Exception unused) {
            m58856a(String.valueOf(i), i2);
        }
    }

    /* renamed from: a */
    private static void m58863a(int i, int i2, Object... objArr) {
        try {
            m58856a(String.format(Utils.m59791a().getResources().getText(i).toString(), objArr), i2);
        } catch (Exception unused) {
            m58856a(String.valueOf(i), i2);
        }
    }

    /* renamed from: a */
    private static void m58855a(String str, int i, Object... objArr) {
        String format;
        String str2 = "null";
        if (!(str == null || (format = String.format(str, objArr)) == null)) {
            str2 = format;
        }
        m58856a(str2, i);
    }

    /* renamed from: a */
    private static void m58856a(final CharSequence charSequence, final int i) {
        Utils.m59787a(new Runnable() { // from class: com.blankj.utilcode.util.ba.1
            @Override // java.lang.Runnable
            @SuppressLint({"ShowToast"})
            public void run() {
                C3654ba.m58867a();
                AbstractC3658b unused = C3654ba.f10997c = C3661d.m58825a(Utils.m59791a(), charSequence, i);
                View a = C3654ba.f10997c.mo58832a();
                if (a != null) {
                    TextView textView = (TextView) a.findViewById(16908299);
                    if (C3654ba.f11003i != C3654ba.f10995a) {
                        textView.setTextColor(C3654ba.f11003i);
                    }
                    if (C3654ba.f11004j != -1) {
                        textView.setTextSize(C3654ba.f11004j);
                    }
                    if (!(C3654ba.f10998d == -1 && C3654ba.f10999e == -1 && C3654ba.f11000f == -1)) {
                        C3654ba.f10997c.mo58830a(C3654ba.f10998d, C3654ba.f10999e, C3654ba.f11000f);
                    }
                    C3654ba.m58849b(textView);
                    C3654ba.f10997c.mo58823b();
                }
            }
        });
    }

    /* renamed from: a */
    private static void m58860a(final View view, final int i) {
        Utils.m59787a(new Runnable() { // from class: com.blankj.utilcode.util.ba.2
            @Override // java.lang.Runnable
            public void run() {
                C3654ba.m58867a();
                AbstractC3658b unused = C3654ba.f10997c = C3661d.m58826a(Utils.m59791a());
                C3654ba.f10997c.mo58829a(view);
                C3654ba.f10997c.mo58831a(i);
                if (!(C3654ba.f10998d == -1 && C3654ba.f10999e == -1 && C3654ba.f11000f == -1)) {
                    C3654ba.f10997c.mo58830a(C3654ba.f10998d, C3654ba.f10999e, C3654ba.f11000f);
                }
                C3654ba.m58834i();
                C3654ba.f10997c.mo58823b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static void m58834i() {
        if (f11002h != -1) {
            f10997c.mo58832a().setBackgroundResource(f11002h);
        } else if (f11001g != f10995a) {
            View a = f10997c.mo58832a();
            Drawable background = a.getBackground();
            if (background != null) {
                background.setColorFilter(new PorterDuffColorFilter(f11001g, PorterDuff.Mode.SRC_IN));
            } else if (Build.VERSION.SDK_INT >= 16) {
                a.setBackground(new ColorDrawable(f11001g));
            } else {
                a.setBackgroundDrawable(new ColorDrawable(f11001g));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m58849b(TextView textView) {
        if (f11002h != -1) {
            f10997c.mo58832a().setBackgroundResource(f11002h);
            textView.setBackgroundColor(0);
        } else if (f11001g != f10995a) {
            View a = f10997c.mo58832a();
            Drawable background = a.getBackground();
            Drawable background2 = textView.getBackground();
            if (background != null && background2 != null) {
                background.setColorFilter(new PorterDuffColorFilter(f11001g, PorterDuff.Mode.SRC_IN));
                textView.setBackgroundColor(0);
            } else if (background != null) {
                background.setColorFilter(new PorterDuffColorFilter(f11001g, PorterDuff.Mode.SRC_IN));
            } else if (background2 != null) {
                background2.setColorFilter(new PorterDuffColorFilter(f11001g, PorterDuff.Mode.SRC_IN));
            } else {
                a.setBackgroundColor(f11001g);
            }
        }
    }

    /* renamed from: i */
    private static View m58833i(@AbstractC0203aa int i) {
        return ((LayoutInflater) Utils.m59791a().getSystemService("layout_inflater")).inflate(i, (ViewGroup) null);
    }

    /* renamed from: com.blankj.utilcode.util.ba$d */
    /* loaded from: classes2.dex */
    static class C3661d {
        C3661d() {
        }

        /* renamed from: a */
        static AbstractC3658b m58825a(Context context, CharSequence charSequence, int i) {
            if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                return new C3659c(m58824b(context, charSequence, i));
            }
            return new C3662e(m58824b(context, charSequence, i));
        }

        /* renamed from: a */
        static AbstractC3658b m58826a(Context context) {
            if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                return new C3659c(new Toast(context));
            }
            return new C3662e(new Toast(context));
        }

        /* renamed from: b */
        private static Toast m58824b(Context context, CharSequence charSequence, int i) {
            Toast makeText = Toast.makeText(context, "", i);
            makeText.setText(charSequence);
            return makeText;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.ba$c */
    /* loaded from: classes2.dex */
    public static class C3659c extends AbstractC3657a {
        C3659c(Toast toast) {
            super(toast);
            if (Build.VERSION.SDK_INT == 25) {
                try {
                    Field declaredField = Toast.class.getDeclaredField("mTN");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(toast);
                    Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, new HandlerC3660a((Handler) declaredField2.get(obj)));
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.blankj.utilcode.util.C3654ba.AbstractC3658b
        /* renamed from: b */
        public void mo58823b() {
            this.f11009a.show();
        }

        @Override // com.blankj.utilcode.util.C3654ba.AbstractC3658b
        /* renamed from: c */
        public void mo58822c() {
            this.f11009a.cancel();
        }

        /* renamed from: com.blankj.utilcode.util.ba$c$a */
        /* loaded from: classes2.dex */
        static class HandlerC3660a extends Handler {

            /* renamed from: a */
            private Handler f11010a;

            HandlerC3660a(Handler handler) {
                this.f11010a = handler;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                this.f11010a.handleMessage(message);
            }

            @Override // android.os.Handler
            public void dispatchMessage(Message message) {
                try {
                    this.f11010a.dispatchMessage(message);
                } catch (Exception e) {
                    Log.e("ToastUtils", e.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.ba$e */
    /* loaded from: classes2.dex */
    public static class C3662e extends AbstractC3657a {

        /* renamed from: e */
        private static final Utils.AbstractC3603c f11011e = new Utils.AbstractC3603c() { // from class: com.blankj.utilcode.util.ba.e.1
            @Override // com.blankj.utilcode.util.Utils.AbstractC3603c
            /* renamed from: a */
            public void mo58821a(Activity activity) {
                if (C3654ba.f10997c != null) {
                    activity.getWindow().getDecorView().setVisibility(8);
                    C3654ba.f10997c.mo58822c();
                }
            }
        };

        /* renamed from: b */
        private View f11012b;

        /* renamed from: c */
        private WindowManager f11013c;

        /* renamed from: d */
        private WindowManager.LayoutParams f11014d = new WindowManager.LayoutParams();

        C3662e(Toast toast) {
            super(toast);
        }

        @Override // com.blankj.utilcode.util.C3654ba.AbstractC3658b
        /* renamed from: b */
        public void mo58823b() {
            this.f11012b = this.f11009a.getView();
            if (this.f11012b != null) {
                Context context = this.f11009a.getView().getContext();
                if (Build.VERSION.SDK_INT < 25) {
                    this.f11013c = (WindowManager) context.getSystemService("window");
                    this.f11014d.type = TXLiveConstants.PLAY_EVT_PLAY_PROGRESS;
                } else {
                    Context d = Utils.m59783d();
                    if (!(d instanceof Activity)) {
                        Log.e("ToastUtils", "Couldn't get top Activity.");
                        return;
                    }
                    Activity activity = (Activity) d;
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        Log.e("ToastUtils", activity + " is useless");
                        return;
                    }
                    this.f11013c = activity.getWindowManager();
                    this.f11014d.type = 99;
                    Utils.m59785b().m59772a(activity, f11011e);
                }
                WindowManager.LayoutParams layoutParams = this.f11014d;
                layoutParams.height = -2;
                layoutParams.width = -2;
                layoutParams.format = -3;
                layoutParams.windowAnimations = 16973828;
                layoutParams.setTitle("ToastWithoutNotification");
                WindowManager.LayoutParams layoutParams2 = this.f11014d;
                layoutParams2.flags = 152;
                layoutParams2.packageName = Utils.m59791a().getPackageName();
                this.f11014d.gravity = this.f11009a.getGravity();
                if ((this.f11014d.gravity & 7) == 7) {
                    this.f11014d.horizontalWeight = 1.0f;
                }
                if ((this.f11014d.gravity & 112) == 112) {
                    this.f11014d.verticalWeight = 1.0f;
                }
                this.f11014d.x = this.f11009a.getXOffset();
                this.f11014d.y = this.f11009a.getYOffset();
                this.f11014d.horizontalMargin = this.f11009a.getHorizontalMargin();
                this.f11014d.verticalMargin = this.f11009a.getVerticalMargin();
                try {
                    if (this.f11013c != null) {
                        this.f11013c.addView(this.f11012b, this.f11014d);
                    }
                } catch (Exception unused) {
                }
                Utils.m59786a(new Runnable() { // from class: com.blankj.utilcode.util.ba.e.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C3662e.this.mo58822c();
                    }
                }, this.f11009a.getDuration() == 0 ? C6676a.f21793f : 3500L);
            }
        }

        @Override // com.blankj.utilcode.util.C3654ba.AbstractC3658b
        /* renamed from: c */
        public void mo58822c() {
            try {
                if (this.f11013c != null) {
                    this.f11013c.removeViewImmediate(this.f11012b);
                }
            } catch (Exception unused) {
            }
            this.f11012b = null;
            this.f11013c = null;
            this.f11009a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.ba$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC3657a implements AbstractC3658b {

        /* renamed from: a */
        Toast f11009a;

        AbstractC3657a(Toast toast) {
            this.f11009a = toast;
        }

        @Override // com.blankj.utilcode.util.C3654ba.AbstractC3658b
        /* renamed from: a */
        public void mo58829a(View view) {
            this.f11009a.setView(view);
        }

        @Override // com.blankj.utilcode.util.C3654ba.AbstractC3658b
        /* renamed from: a */
        public View mo58832a() {
            return this.f11009a.getView();
        }

        @Override // com.blankj.utilcode.util.C3654ba.AbstractC3658b
        /* renamed from: a */
        public void mo58831a(int i) {
            this.f11009a.setDuration(i);
        }

        @Override // com.blankj.utilcode.util.C3654ba.AbstractC3658b
        /* renamed from: a */
        public void mo58830a(int i, int i2, int i3) {
            this.f11009a.setGravity(i, i2, i3);
        }

        @Override // com.blankj.utilcode.util.C3654ba.AbstractC3658b
        /* renamed from: b */
        public void mo58827b(int i) {
            this.f11009a.setText(i);
        }

        @Override // com.blankj.utilcode.util.C3654ba.AbstractC3658b
        /* renamed from: a */
        public void mo58828a(CharSequence charSequence) {
            this.f11009a.setText(charSequence);
        }
    }
}
