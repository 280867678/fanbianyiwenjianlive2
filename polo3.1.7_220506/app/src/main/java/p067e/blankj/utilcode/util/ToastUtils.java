package p067e.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.StringRes;
import android.support.p001v4.app.NotificationManagerCompat;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import com.blankj.utilcode.util.Utils;
import io.agora.rtc.Constants;
import java.lang.reflect.Field;

/* renamed from: e.b.a.b.s */
/* loaded from: classes.dex */
public final class ToastUtils {

    /* renamed from: a */
    public static AbstractC3974c f12161a = null;

    /* renamed from: b */
    public static int f12162b = -1;

    /* renamed from: c */
    public static int f12163c = -1;

    /* renamed from: d */
    public static int f12164d = -1;

    /* renamed from: e */
    public static int f12165e = -16777217;

    /* renamed from: f */
    public static int f12166f = -1;

    /* renamed from: g */
    public static int f12167g = -16777217;

    /* renamed from: h */
    public static int f12168h = -1;

    /* compiled from: ToastUtils.java */
    /* renamed from: e.b.a.b.s$a */
    /* loaded from: classes.dex */
    public static class RunnableC3972a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ CharSequence f12169b;

        /* renamed from: c */
        public final /* synthetic */ int f12170c;

        public RunnableC3972a(CharSequence charSequence, int i) {
            this.f12169b = charSequence;
            this.f12170c = i;
        }

        @Override // java.lang.Runnable
        @SuppressLint({"ShowToast"})
        public void run() {
            ToastUtils.m10200g();
            AbstractC3974c unused = ToastUtils.f12161a = C3977e.m10197b(Utils.m21318c(), this.f12169b, this.f12170c);
            View view = ToastUtils.f12161a.getView();
            if (view != null) {
                TextView textView = (TextView) view.findViewById(16908299);
                if (ToastUtils.f12167g != -16777217) {
                    textView.setTextColor(ToastUtils.f12167g);
                }
                if (ToastUtils.f12168h != -1) {
                    textView.setTextSize(ToastUtils.f12168h);
                }
                if (!(ToastUtils.f12162b == -1 && ToastUtils.f12163c == -1 && ToastUtils.f12164d == -1)) {
                    ToastUtils.f12161a.mo10199a(ToastUtils.f12162b, ToastUtils.f12163c, ToastUtils.f12164d);
                }
                ToastUtils.m10205b(textView);
                ToastUtils.f12161a.show();
            }
        }
    }

    /* compiled from: ToastUtils.java */
    /* renamed from: e.b.a.b.s$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3973b implements AbstractC3974c {

        /* renamed from: a */
        public Toast f12171a;

        public AbstractC3973b(Toast toast) {
            this.f12171a = toast;
        }

        @Override // p067e.p099b.p100a.p102b.ToastUtils.AbstractC3974c
        /* renamed from: a */
        public void mo10199a(int i, int i2, int i3) {
            this.f12171a.setGravity(i, i2, i3);
        }

        @Override // p067e.p099b.p100a.p102b.ToastUtils.AbstractC3974c
        public View getView() {
            return this.f12171a.getView();
        }
    }

    /* compiled from: ToastUtils.java */
    /* renamed from: e.b.a.b.s$c */
    /* loaded from: classes.dex */
    public interface AbstractC3974c {
        /* renamed from: a */
        void mo10199a(int i, int i2, int i3);

        void cancel();

        View getView();

        void show();
    }

    /* compiled from: ToastUtils.java */
    /* renamed from: e.b.a.b.s$d */
    /* loaded from: classes.dex */
    public static class C3975d extends AbstractC3973b {

        /* compiled from: ToastUtils.java */
        /* renamed from: e.b.a.b.s$d$a */
        /* loaded from: classes.dex */
        public static class HandlerC3976a extends Handler {

            /* renamed from: a */
            public Handler f12172a;

            public HandlerC3976a(Handler handler) {
                this.f12172a = handler;
            }

            @Override // android.os.Handler
            public void dispatchMessage(Message message) {
                try {
                    this.f12172a.dispatchMessage(message);
                } catch (Exception e) {
                    Log.e("ToastUtils", e.toString());
                }
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                this.f12172a.handleMessage(message);
            }
        }

        public C3975d(Toast toast) {
            super(toast);
            if (Build.VERSION.SDK_INT == 25) {
                try {
                    Field declaredField = Toast.class.getDeclaredField("mTN");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(toast);
                    Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, new HandlerC3976a((Handler) declaredField2.get(obj)));
                } catch (Exception unused) {
                }
            }
        }

        @Override // p067e.p099b.p100a.p102b.ToastUtils.AbstractC3974c
        public void cancel() {
            this.f12171a.cancel();
        }

        @Override // p067e.p099b.p100a.p102b.ToastUtils.AbstractC3974c
        public void show() {
            this.f12171a.show();
        }
    }

    /* compiled from: ToastUtils.java */
    /* renamed from: e.b.a.b.s$e */
    /* loaded from: classes.dex */
    public static class C3977e {
        /* renamed from: a */
        public static Toast m10198a(Context context, CharSequence charSequence, int i) {
            Toast makeText = Toast.makeText(context, "", i);
            makeText.setText(charSequence);
            return makeText;
        }

        /* renamed from: b */
        public static AbstractC3974c m10197b(Context context, CharSequence charSequence, int i) {
            if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                return new C3975d(m10198a(context, charSequence, i));
            }
            return new C3978f(m10198a(context, charSequence, i));
        }
    }

    /* compiled from: ToastUtils.java */
    /* renamed from: e.b.a.b.s$f */
    /* loaded from: classes.dex */
    public static class C3978f extends AbstractC3973b {

        /* renamed from: e */
        public static final Utils.AbstractC0587b f12173e = new C3979a();

        /* renamed from: b */
        public View f12174b;

        /* renamed from: c */
        public WindowManager f12175c;

        /* renamed from: d */
        public WindowManager.LayoutParams f12176d = new WindowManager.LayoutParams();

        /* compiled from: ToastUtils.java */
        /* renamed from: e.b.a.b.s$f$a */
        /* loaded from: classes.dex */
        public static class C3979a implements Utils.AbstractC0587b {
            @Override // com.blankj.utilcode.util.Utils.AbstractC0587b
            public void onActivityDestroyed(Activity activity) {
                if (ToastUtils.f12161a != null) {
                    activity.getWindow().getDecorView().setVisibility(8);
                    ToastUtils.f12161a.cancel();
                }
            }
        }

        /* compiled from: ToastUtils.java */
        /* renamed from: e.b.a.b.s$f$b */
        /* loaded from: classes.dex */
        public class RunnableC3980b implements Runnable {
            public RunnableC3980b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3978f.this.m10196a();
            }
        }

        /* compiled from: ToastUtils.java */
        /* renamed from: e.b.a.b.s$f$c */
        /* loaded from: classes.dex */
        public class RunnableC3981c implements Runnable {
            public RunnableC3981c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3978f.this.cancel();
            }
        }

        public C3978f(Toast toast) {
            super(toast);
        }

        @Override // p067e.p099b.p100a.p102b.ToastUtils.AbstractC3974c
        public void cancel() {
            try {
                if (this.f12175c != null) {
                    this.f12175c.removeViewImmediate(this.f12174b);
                }
            } catch (Exception unused) {
            }
            this.f12174b = null;
            this.f12175c = null;
            this.f12171a = null;
        }

        @Override // p067e.p099b.p100a.p102b.ToastUtils.AbstractC3974c
        public void show() {
            Utils.m21320a(new RunnableC3980b(), 300L);
        }

        /* renamed from: a */
        public final void m10196a() {
            Toast toast = this.f12171a;
            if (toast != null) {
                this.f12174b = toast.getView();
                if (this.f12174b != null) {
                    Context context = this.f12171a.getView().getContext();
                    if (Build.VERSION.SDK_INT < 25) {
                        this.f12175c = (WindowManager) context.getSystemService("window");
                        this.f12176d.type = 2005;
                    } else {
                        Context j = Utils.m21311j();
                        if (!(j instanceof Activity)) {
                            Log.e("ToastUtils", "Couldn't get top Activity.");
                            return;
                        }
                        Activity activity = (Activity) j;
                        if (activity.isFinishing() || activity.isDestroyed()) {
                            Log.e("ToastUtils", activity + " is useless");
                            return;
                        }
                        this.f12175c = activity.getWindowManager();
                        this.f12176d.type = 99;
                        Utils.m21319b().m21306a(activity, f12173e);
                    }
                    WindowManager.LayoutParams layoutParams = this.f12176d;
                    layoutParams.height = -2;
                    layoutParams.width = -2;
                    layoutParams.format = -3;
                    layoutParams.windowAnimations = 16973828;
                    layoutParams.setTitle("ToastWithoutNotification");
                    WindowManager.LayoutParams layoutParams2 = this.f12176d;
                    layoutParams2.flags = Constants.ERR_PUBLISH_STREAM_NUM_REACH_LIMIT;
                    layoutParams2.packageName = Utils.m21318c().getPackageName();
                    this.f12176d.gravity = this.f12171a.getGravity();
                    WindowManager.LayoutParams layoutParams3 = this.f12176d;
                    if ((layoutParams3.gravity & 7) == 7) {
                        layoutParams3.horizontalWeight = 1.0f;
                    }
                    WindowManager.LayoutParams layoutParams4 = this.f12176d;
                    if ((layoutParams4.gravity & 112) == 112) {
                        layoutParams4.verticalWeight = 1.0f;
                    }
                    this.f12176d.x = this.f12171a.getXOffset();
                    this.f12176d.y = this.f12171a.getYOffset();
                    this.f12176d.horizontalMargin = this.f12171a.getHorizontalMargin();
                    this.f12176d.verticalMargin = this.f12171a.getVerticalMargin();
                    try {
                        if (this.f12175c != null) {
                            this.f12175c.addView(this.f12174b, this.f12176d);
                        }
                    } catch (Exception unused) {
                    }
                    Utils.m21320a(new RunnableC3981c(), this.f12171a.getDuration() == 0 ? 2000L : 3500L);
                }
            }
        }
    }

    /* renamed from: g */
    public static void m10200g() {
        AbstractC3974c cVar = f12161a;
        if (cVar != null) {
            cVar.cancel();
        }
    }

    /* renamed from: b */
    public static void m10205b(TextView textView) {
        if (f12166f != -1) {
            f12161a.getView().setBackgroundResource(f12166f);
            textView.setBackgroundColor(0);
        } else if (f12165e != -16777217) {
            View view = f12161a.getView();
            Drawable background = view.getBackground();
            Drawable background2 = textView.getBackground();
            if (background != null && background2 != null) {
                background.setColorFilter(new PorterDuffColorFilter(f12165e, PorterDuff.Mode.SRC_IN));
                textView.setBackgroundColor(0);
            } else if (background != null) {
                background.setColorFilter(new PorterDuffColorFilter(f12165e, PorterDuff.Mode.SRC_IN));
            } else if (background2 != null) {
                background2.setColorFilter(new PorterDuffColorFilter(f12165e, PorterDuff.Mode.SRC_IN));
            } else {
                view.setBackgroundColor(f12165e);
            }
        }
    }

    /* renamed from: a */
    public static void m10208a(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "null";
        }
        m10207a(charSequence, 0);
    }

    /* renamed from: a */
    public static void m10212a(@StringRes int i) {
        m10211a(i, 0);
    }

    /* renamed from: a */
    public static void m10211a(int i, int i2) {
        try {
            m10207a(Utils.m21318c().getResources().getText(i), i2);
        } catch (Exception unused) {
            m10207a(String.valueOf(i), i2);
        }
    }

    /* renamed from: a */
    public static void m10207a(CharSequence charSequence, int i) {
        Utils.m21321a(new RunnableC3972a(charSequence, i));
    }
}
