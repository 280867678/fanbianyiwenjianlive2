package e.b.a.b;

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
import android.support.v4.app.NotificationManagerCompat;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import com.blankj.utilcode.util.Utils;
import io.agora.rtc.Constants;
import java.lang.reflect.Field;

/* compiled from: ToastUtils.java */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public static c f7909a = null;

    /* renamed from: b  reason: collision with root package name */
    public static int f7910b = -1;

    /* renamed from: c  reason: collision with root package name */
    public static int f7911c = -1;

    /* renamed from: d  reason: collision with root package name */
    public static int f7912d = -1;

    /* renamed from: e  reason: collision with root package name */
    public static int f7913e = -16777217;

    /* renamed from: f  reason: collision with root package name */
    public static int f7914f = -1;

    /* renamed from: g  reason: collision with root package name */
    public static int f7915g = -16777217;

    /* renamed from: h  reason: collision with root package name */
    public static int f7916h = -1;

    /* compiled from: ToastUtils.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ CharSequence f7917b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f7918c;

        public a(CharSequence charSequence, int i2) {
            this.f7917b = charSequence;
            this.f7918c = i2;
        }

        @Override // java.lang.Runnable
        @SuppressLint({"ShowToast"})
        public void run() {
            s.g();
            c unused = s.f7909a = e.b(Utils.c(), this.f7917b, this.f7918c);
            View view = s.f7909a.getView();
            if (view != null) {
                TextView textView = (TextView) view.findViewById(16908299);
                if (s.f7915g != -16777217) {
                    textView.setTextColor(s.f7915g);
                }
                if (s.f7916h != -1) {
                    textView.setTextSize(s.f7916h);
                }
                if (!(s.f7910b == -1 && s.f7911c == -1 && s.f7912d == -1)) {
                    s.f7909a.a(s.f7910b, s.f7911c, s.f7912d);
                }
                s.b(textView);
                s.f7909a.show();
            }
        }
    }

    /* compiled from: ToastUtils.java */
    /* loaded from: classes.dex */
    public static abstract class b implements c {

        /* renamed from: a  reason: collision with root package name */
        public Toast f7919a;

        public b(Toast toast) {
            this.f7919a = toast;
        }

        @Override // e.b.a.b.s.c
        public void a(int i2, int i3, int i4) {
            this.f7919a.setGravity(i2, i3, i4);
        }

        @Override // e.b.a.b.s.c
        public View getView() {
            return this.f7919a.getView();
        }
    }

    /* compiled from: ToastUtils.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(int i2, int i3, int i4);

        void cancel();

        View getView();

        void show();
    }

    /* compiled from: ToastUtils.java */
    /* loaded from: classes.dex */
    public static class d extends b {

        /* compiled from: ToastUtils.java */
        /* loaded from: classes.dex */
        public static class a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public Handler f7920a;

            public a(Handler handler) {
                this.f7920a = handler;
            }

            @Override // android.os.Handler
            public void dispatchMessage(Message message) {
                try {
                    this.f7920a.dispatchMessage(message);
                } catch (Exception e2) {
                    Log.e("ToastUtils", e2.toString());
                }
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                this.f7920a.handleMessage(message);
            }
        }

        public d(Toast toast) {
            super(toast);
            if (Build.VERSION.SDK_INT == 25) {
                try {
                    Field declaredField = Toast.class.getDeclaredField("mTN");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(toast);
                    Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, new a((Handler) declaredField2.get(obj)));
                } catch (Exception unused) {
                }
            }
        }

        @Override // e.b.a.b.s.c
        public void cancel() {
            this.f7919a.cancel();
        }

        @Override // e.b.a.b.s.c
        public void show() {
            this.f7919a.show();
        }
    }

    /* compiled from: ToastUtils.java */
    /* loaded from: classes.dex */
    public static class e {
        public static Toast a(Context context, CharSequence charSequence, int i2) {
            Toast makeText = Toast.makeText(context, "", i2);
            makeText.setText(charSequence);
            return makeText;
        }

        public static c b(Context context, CharSequence charSequence, int i2) {
            if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                return new d(a(context, charSequence, i2));
            }
            return new f(a(context, charSequence, i2));
        }
    }

    /* compiled from: ToastUtils.java */
    /* loaded from: classes.dex */
    public static class f extends b {

        /* renamed from: e  reason: collision with root package name */
        public static final Utils.b f7921e = new a();

        /* renamed from: b  reason: collision with root package name */
        public View f7922b;

        /* renamed from: c  reason: collision with root package name */
        public WindowManager f7923c;

        /* renamed from: d  reason: collision with root package name */
        public WindowManager.LayoutParams f7924d = new WindowManager.LayoutParams();

        /* compiled from: ToastUtils.java */
        /* loaded from: classes.dex */
        public static class a implements Utils.b {
            @Override // com.blankj.utilcode.util.Utils.b
            public void onActivityDestroyed(Activity activity) {
                if (s.f7909a != null) {
                    activity.getWindow().getDecorView().setVisibility(8);
                    s.f7909a.cancel();
                }
            }
        }

        /* compiled from: ToastUtils.java */
        /* loaded from: classes.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.a();
            }
        }

        /* compiled from: ToastUtils.java */
        /* loaded from: classes.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.cancel();
            }
        }

        public f(Toast toast) {
            super(toast);
        }

        @Override // e.b.a.b.s.c
        public void cancel() {
            try {
                if (this.f7923c != null) {
                    this.f7923c.removeViewImmediate(this.f7922b);
                }
            } catch (Exception unused) {
            }
            this.f7922b = null;
            this.f7923c = null;
            this.f7919a = null;
        }

        @Override // e.b.a.b.s.c
        public void show() {
            Utils.a(new b(), 300L);
        }

        public final void a() {
            Toast toast = this.f7919a;
            if (toast != null) {
                this.f7922b = toast.getView();
                if (this.f7922b != null) {
                    Context context = this.f7919a.getView().getContext();
                    if (Build.VERSION.SDK_INT < 25) {
                        this.f7923c = (WindowManager) context.getSystemService("window");
                        this.f7924d.type = 2005;
                    } else {
                        Context j = Utils.j();
                        if (!(j instanceof Activity)) {
                            Log.e("ToastUtils", "Couldn't get top Activity.");
                            return;
                        }
                        Activity activity = (Activity) j;
                        if (activity.isFinishing() || activity.isDestroyed()) {
                            Log.e("ToastUtils", activity + " is useless");
                            return;
                        }
                        this.f7923c = activity.getWindowManager();
                        this.f7924d.type = 99;
                        Utils.b().a(activity, f7921e);
                    }
                    WindowManager.LayoutParams layoutParams = this.f7924d;
                    layoutParams.height = -2;
                    layoutParams.width = -2;
                    layoutParams.format = -3;
                    layoutParams.windowAnimations = 16973828;
                    layoutParams.setTitle("ToastWithoutNotification");
                    WindowManager.LayoutParams layoutParams2 = this.f7924d;
                    layoutParams2.flags = Constants.ERR_PUBLISH_STREAM_NUM_REACH_LIMIT;
                    layoutParams2.packageName = Utils.c().getPackageName();
                    this.f7924d.gravity = this.f7919a.getGravity();
                    WindowManager.LayoutParams layoutParams3 = this.f7924d;
                    if ((layoutParams3.gravity & 7) == 7) {
                        layoutParams3.horizontalWeight = 1.0f;
                    }
                    WindowManager.LayoutParams layoutParams4 = this.f7924d;
                    if ((layoutParams4.gravity & 112) == 112) {
                        layoutParams4.verticalWeight = 1.0f;
                    }
                    this.f7924d.x = this.f7919a.getXOffset();
                    this.f7924d.y = this.f7919a.getYOffset();
                    this.f7924d.horizontalMargin = this.f7919a.getHorizontalMargin();
                    this.f7924d.verticalMargin = this.f7919a.getVerticalMargin();
                    try {
                        if (this.f7923c != null) {
                            this.f7923c.addView(this.f7922b, this.f7924d);
                        }
                    } catch (Exception unused) {
                    }
                    Utils.a(new c(), this.f7919a.getDuration() == 0 ? 2000L : 3500L);
                }
            }
        }
    }

    public static void g() {
        c cVar = f7909a;
        if (cVar != null) {
            cVar.cancel();
        }
    }

    public static void b(TextView textView) {
        if (f7914f != -1) {
            f7909a.getView().setBackgroundResource(f7914f);
            textView.setBackgroundColor(0);
        } else if (f7913e != -16777217) {
            View view = f7909a.getView();
            Drawable background = view.getBackground();
            Drawable background2 = textView.getBackground();
            if (background != null && background2 != null) {
                background.setColorFilter(new PorterDuffColorFilter(f7913e, PorterDuff.Mode.SRC_IN));
                textView.setBackgroundColor(0);
            } else if (background != null) {
                background.setColorFilter(new PorterDuffColorFilter(f7913e, PorterDuff.Mode.SRC_IN));
            } else if (background2 != null) {
                background2.setColorFilter(new PorterDuffColorFilter(f7913e, PorterDuff.Mode.SRC_IN));
            } else {
                view.setBackgroundColor(f7913e);
            }
        }
    }

    public static void a(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "null";
        }
        a(charSequence, 0);
    }

    public static void a(@StringRes int i2) {
        a(i2, 0);
    }

    public static void a(int i2, int i3) {
        try {
            a(Utils.c().getResources().getText(i2), i3);
        } catch (Exception unused) {
            a(String.valueOf(i2), i3);
        }
    }

    public static void a(CharSequence charSequence, int i2) {
        Utils.a(new a(charSequence, i2));
    }
}
