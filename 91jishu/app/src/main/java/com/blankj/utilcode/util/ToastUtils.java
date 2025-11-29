package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.C0456j;
import com.blankj.utilcode.util.C3365a0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Objects;
import p006b.p028g.p038l.C1150w;
import p063c.p094e.p095a.C1484a;
import p063c.p094e.p095a.C1485b;

/* loaded from: classes.dex */
public final class ToastUtils {

    /* renamed from: a */
    private static final ToastUtils f13676a = m14506n();

    /* renamed from: b */
    private static WeakReference<AbstractC3358e> f13677b;

    /* renamed from: c */
    private String f13678c;

    /* renamed from: d */
    private int f13679d = -1;

    /* renamed from: e */
    private int f13680e = -1;

    /* renamed from: f */
    private int f13681f = -1;

    /* renamed from: g */
    private int f13682g = -16777217;

    /* renamed from: h */
    private int f13683h = -1;

    /* renamed from: i */
    private int f13684i = -16777217;

    /* renamed from: j */
    private int f13685j = -1;

    /* renamed from: k */
    private boolean f13686k = false;

    /* renamed from: l */
    private Drawable[] f13687l = new Drawable[4];

    /* renamed from: m */
    private boolean f13688m = false;

    /* loaded from: classes.dex */
    public static final class UtilsMaxWidthRelativeLayout extends RelativeLayout {

        /* renamed from: a */
        private static final int f13689a = C3376c0.m14422d(80.0f);

        public UtilsMaxWidthRelativeLayout(Context context) {
            super(context);
        }

        public UtilsMaxWidthRelativeLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public UtilsMaxWidthRelativeLayout(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
        }

        @Override // android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(C3376c0.m14417i() - f13689a, Integer.MIN_VALUE), i2);
        }
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$a */
    /* loaded from: classes.dex */
    public static class RunnableC3352a implements Runnable {
        RunnableC3352a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ToastUtils.f13677b != null) {
                AbstractC3358e abstractC3358e = (AbstractC3358e) ToastUtils.f13677b.get();
                if (abstractC3358e != null) {
                    abstractC3358e.cancel();
                }
                WeakReference unused = ToastUtils.f13677b = null;
            }
        }
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$b */
    /* loaded from: classes.dex */
    public static class RunnableC3353b implements Runnable {

        /* renamed from: b */
        final /* synthetic */ View f13691b;

        /* renamed from: c */
        final /* synthetic */ CharSequence f13692c;

        /* renamed from: d */
        final /* synthetic */ int f13693d;

        RunnableC3353b(View view, CharSequence charSequence, int i) {
            ToastUtils.this = r1;
            this.f13691b = view;
            this.f13692c = charSequence;
            this.f13693d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.m14508l();
            AbstractC3358e m14505o = ToastUtils.m14505o(ToastUtils.this);
            WeakReference unused = ToastUtils.f13677b = new WeakReference(m14505o);
            View view = this.f13691b;
            if (view != null) {
                m14505o.mo14487c(view);
            } else {
                m14505o.mo14488b(this.f13692c);
            }
            m14505o.mo14486a(this.f13693d);
        }
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3354c implements AbstractC3358e {

        /* renamed from: a */
        protected Toast f13694a = new Toast(C3365a0.m14476a());

        /* renamed from: b */
        protected ToastUtils f13695b;

        /* renamed from: c */
        protected View f13696c;

        AbstractC3354c(ToastUtils toastUtils) {
            this.f13695b = toastUtils;
            if (toastUtils.f13679d == -1 && this.f13695b.f13680e == -1 && this.f13695b.f13681f == -1) {
                return;
            }
            this.f13694a.setGravity(this.f13695b.f13679d, this.f13695b.f13680e, this.f13695b.f13681f);
        }

        /* renamed from: e */
        private void m14498e() {
            if (C3376c0.m14401y()) {
                mo14487c(m14499d(-1));
            }
        }

        /* renamed from: f */
        private void m14497f(TextView textView) {
            Drawable mutate;
            PorterDuffColorFilter porterDuffColorFilter;
            if (this.f13695b.f13683h != -1) {
                this.f13696c.setBackgroundResource(this.f13695b.f13683h);
            } else if (this.f13695b.f13682g == -16777217) {
                return;
            } else {
                Drawable background = this.f13696c.getBackground();
                Drawable background2 = textView.getBackground();
                if (background == null || background2 == null) {
                    if (background != null) {
                        mutate = background.mutate();
                        porterDuffColorFilter = new PorterDuffColorFilter(this.f13695b.f13682g, PorterDuff.Mode.SRC_IN);
                    } else if (background2 == null) {
                        this.f13696c.setBackgroundColor(this.f13695b.f13682g);
                        return;
                    } else {
                        mutate = background2.mutate();
                        porterDuffColorFilter = new PorterDuffColorFilter(this.f13695b.f13682g, PorterDuff.Mode.SRC_IN);
                    }
                    mutate.setColorFilter(porterDuffColorFilter);
                    return;
                }
                background.mutate().setColorFilter(new PorterDuffColorFilter(this.f13695b.f13682g, PorterDuff.Mode.SRC_IN));
            }
            textView.setBackgroundColor(0);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3358e
        /* renamed from: b */
        public void mo14488b(CharSequence charSequence) {
            View m14500t = this.f13695b.m14500t(charSequence);
            if (m14500t != null) {
                mo14487c(m14500t);
            } else {
                View view = this.f13694a.getView();
                this.f13696c = view;
                if (view == null || view.findViewById(16908299) == null) {
                    mo14487c(C3376c0.m14434B(C1485b.f6887a));
                }
                TextView textView = (TextView) this.f13696c.findViewById(16908299);
                textView.setText(charSequence);
                if (this.f13695b.f13684i != -16777217) {
                    textView.setTextColor(this.f13695b.f13684i);
                }
                if (this.f13695b.f13685j != -1) {
                    textView.setTextSize(this.f13695b.f13685j);
                }
                m14497f(textView);
            }
            m14498e();
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3358e
        /* renamed from: c */
        public void mo14487c(View view) {
            this.f13696c = view;
            this.f13694a.setView(view);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3358e
        public void cancel() {
            Toast toast = this.f13694a;
            if (toast != null) {
                toast.cancel();
            }
            this.f13694a = null;
            this.f13696c = null;
        }

        /* renamed from: d */
        View m14499d(int i) {
            Bitmap m14427I = C3376c0.m14427I(this.f13696c);
            ImageView imageView = new ImageView(C3365a0.m14476a());
            imageView.setTag("TAG_TOAST" + i);
            imageView.setImageBitmap(m14427I);
            return imageView;
        }
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$d */
    /* loaded from: classes.dex */
    public static final class C3355d extends AbstractC3354c {

        /* renamed from: d */
        private static int f13697d;

        /* renamed from: e */
        private C3365a0.C3366a f13698e;

        /* renamed from: f */
        private AbstractC3358e f13699f;

        /* renamed from: com.blankj.utilcode.util.ToastUtils$d$a */
        /* loaded from: classes.dex */
        class RunnableC3356a implements Runnable {
            RunnableC3356a() {
                C3355d.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3355d.this.cancel();
            }
        }

        /* renamed from: com.blankj.utilcode.util.ToastUtils$d$b */
        /* loaded from: classes.dex */
        public class C3357b extends C3365a0.C3366a {

            /* renamed from: a */
            final /* synthetic */ int f13701a;

            C3357b(int i) {
                C3355d.this = r1;
                this.f13701a = i;
            }

            @Override // com.blankj.utilcode.util.C3365a0.C3366a
            /* renamed from: a */
            public void mo14474a(Activity activity) {
                Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                if (C3355d.this.m14494i()) {
                    C3355d.this.m14491l(activity, this.f13701a, false);
                }
            }
        }

        C3355d(ToastUtils toastUtils) {
            super(toastUtils);
        }

        /* renamed from: i */
        public boolean m14494i() {
            return this.f13698e != null;
        }

        /* renamed from: j */
        private void m14493j() {
            C3357b c3357b = new C3357b(f13697d);
            this.f13698e = c3357b;
            C3376c0.m14425a(c3357b);
        }

        /* renamed from: k */
        private AbstractC3358e m14492k(int i) {
            C3359f c3359f = new C3359f(this.f13695b);
            c3359f.f13694a = this.f13694a;
            c3359f.mo14486a(i);
            return c3359f;
        }

        /* renamed from: l */
        public void m14491l(Activity activity, int i, boolean z) {
            Window window = activity.getWindow();
            if (window != null) {
                ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = this.f13694a.getGravity();
                layoutParams.bottomMargin = this.f13694a.getYOffset() + C3376c0.m14410p();
                layoutParams.topMargin = this.f13694a.getYOffset() + C3376c0.m14407s();
                layoutParams.leftMargin = this.f13694a.getXOffset();
                View m14499d = m14499d(i);
                if (z) {
                    m14499d.setAlpha(0.0f);
                    m14499d.animate().alpha(1.0f).setDuration(200L).start();
                }
                viewGroup.addView(m14499d, layoutParams);
            }
        }

        /* renamed from: m */
        private AbstractC3358e m14490m(Activity activity, int i) {
            C3361g c3361g = new C3361g(this.f13695b, activity.getWindowManager(), 99);
            c3361g.f13696c = m14499d(-1);
            c3361g.f13694a = this.f13694a;
            c3361g.mo14486a(i);
            return c3361g;
        }

        /* renamed from: n */
        private void m14489n() {
            C3376c0.m14431E(this.f13698e);
            this.f13698e = null;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3358e
        /* renamed from: a */
        public void mo14486a(int i) {
            if (this.f13694a == null) {
                return;
            }
            if (!C3376c0.m14404v()) {
                this.f13699f = m14492k(i);
                return;
            }
            boolean z = false;
            for (Activity activity : C3376c0.m14418h()) {
                if (C3376c0.m14405u(activity)) {
                    if (!z) {
                        this.f13699f = m14490m(activity, i);
                        z = true;
                    } else {
                        m14491l(activity, f13697d, true);
                    }
                }
            }
            if (!z) {
                this.f13699f = m14492k(i);
                return;
            }
            m14493j();
            C3376c0.m14429G(new RunnableC3356a(), i == 0 ? 2000L : 3500L);
            f13697d++;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3354c, com.blankj.utilcode.util.ToastUtils.AbstractC3358e
        public void cancel() {
            Window window;
            if (m14494i()) {
                m14489n();
                for (Activity activity : C3376c0.m14418h()) {
                    if (C3376c0.m14405u(activity) && (window = activity.getWindow()) != null) {
                        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                        StringBuilder sb = new StringBuilder();
                        sb.append("TAG_TOAST");
                        sb.append(f13697d - 1);
                        View findViewWithTag = viewGroup.findViewWithTag(sb.toString());
                        if (findViewWithTag != null) {
                            try {
                                viewGroup.removeView(findViewWithTag);
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            AbstractC3358e abstractC3358e = this.f13699f;
            if (abstractC3358e != null) {
                abstractC3358e.cancel();
                this.f13699f = null;
            }
            super.cancel();
        }
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$e */
    /* loaded from: classes.dex */
    public interface AbstractC3358e {
        /* renamed from: a */
        void mo14486a(int i);

        /* renamed from: b */
        void mo14488b(CharSequence charSequence);

        /* renamed from: c */
        void mo14487c(View view);

        void cancel();
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$f */
    /* loaded from: classes.dex */
    public static final class C3359f extends AbstractC3354c {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.blankj.utilcode.util.ToastUtils$f$a */
        /* loaded from: classes.dex */
        public static class HandlerC3360a extends Handler {

            /* renamed from: a */
            private Handler f13703a;

            HandlerC3360a(Handler handler) {
                this.f13703a = handler;
            }

            @Override // android.os.Handler
            public void dispatchMessage(Message message) {
                Objects.requireNonNull(message, "Argument 'msg' of type Message (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                try {
                    this.f13703a.dispatchMessage(message);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Objects.requireNonNull(message, "Argument 'msg' of type Message (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                this.f13703a.handleMessage(message);
            }
        }

        C3359f(ToastUtils toastUtils) {
            super(toastUtils);
            if (Build.VERSION.SDK_INT == 25) {
                try {
                    Field declaredField = Toast.class.getDeclaredField("mTN");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(this.f13694a);
                    Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, new HandlerC3360a((Handler) declaredField2.get(obj)));
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3358e
        /* renamed from: a */
        public void mo14486a(int i) {
            Toast toast = this.f13694a;
            if (toast == null) {
                return;
            }
            toast.setDuration(i);
            this.f13694a.show();
        }
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$g */
    /* loaded from: classes.dex */
    public static final class C3361g extends AbstractC3354c {

        /* renamed from: d */
        private WindowManager f13704d;

        /* renamed from: e */
        private WindowManager.LayoutParams f13705e;

        /* renamed from: com.blankj.utilcode.util.ToastUtils$g$a */
        /* loaded from: classes.dex */
        public class RunnableC3362a implements Runnable {
            RunnableC3362a() {
                C3361g.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3361g.this.cancel();
            }
        }

        C3361g(ToastUtils toastUtils, int i) {
            super(toastUtils);
            this.f13705e = new WindowManager.LayoutParams();
            this.f13704d = (WindowManager) C3365a0.m14476a().getSystemService("window");
            this.f13705e.type = i;
        }

        C3361g(ToastUtils toastUtils, WindowManager windowManager, int i) {
            super(toastUtils);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.f13705e = layoutParams;
            this.f13704d = windowManager;
            layoutParams.type = i;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3358e
        /* renamed from: a */
        public void mo14486a(int i) {
            if (this.f13694a == null) {
                return;
            }
            WindowManager.LayoutParams layoutParams = this.f13705e;
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = 16973828;
            layoutParams.setTitle("ToastWithoutNotification");
            WindowManager.LayoutParams layoutParams2 = this.f13705e;
            layoutParams2.flags = 152;
            layoutParams2.packageName = C3365a0.m14476a().getPackageName();
            this.f13705e.gravity = this.f13694a.getGravity();
            WindowManager.LayoutParams layoutParams3 = this.f13705e;
            int i2 = layoutParams3.gravity;
            if ((i2 & 7) == 7) {
                layoutParams3.horizontalWeight = 1.0f;
            }
            if ((i2 & 112) == 112) {
                layoutParams3.verticalWeight = 1.0f;
            }
            layoutParams3.x = this.f13694a.getXOffset();
            this.f13705e.y = this.f13694a.getYOffset();
            this.f13705e.horizontalMargin = this.f13694a.getHorizontalMargin();
            this.f13705e.verticalMargin = this.f13694a.getVerticalMargin();
            try {
                WindowManager windowManager = this.f13704d;
                if (windowManager != null) {
                    windowManager.addView(this.f13696c, this.f13705e);
                }
            } catch (Exception unused) {
            }
            C3376c0.m14429G(new RunnableC3362a(), i == 0 ? 2000L : 3500L);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3354c, com.blankj.utilcode.util.ToastUtils.AbstractC3358e
        public void cancel() {
            try {
                WindowManager windowManager = this.f13704d;
                if (windowManager != null) {
                    windowManager.removeViewImmediate(this.f13696c);
                    this.f13704d = null;
                }
            } catch (Exception unused) {
            }
            super.cancel();
        }
    }

    /* renamed from: l */
    public static void m14508l() {
        C3376c0.m14430F(new RunnableC3352a());
    }

    /* renamed from: m */
    private static CharSequence m14507m(CharSequence charSequence) {
        return charSequence == null ? "toast null" : charSequence.length() == 0 ? "toast nothing" : charSequence;
    }

    /* renamed from: n */
    public static ToastUtils m14506n() {
        return new ToastUtils();
    }

    /* renamed from: o */
    public static AbstractC3358e m14505o(ToastUtils toastUtils) {
        if (toastUtils.f13688m || !C0456j.m24662b(C3365a0.m14476a()).m24663a() || (Build.VERSION.SDK_INT >= 23 && C3376c0.m14403w())) {
            int i = Build.VERSION.SDK_INT;
            return i < 25 ? new C3361g(toastUtils, 2005) : C3376c0.m14403w() ? i >= 26 ? new C3361g(toastUtils, 2038) : new C3361g(toastUtils, 2002) : new C3355d(toastUtils);
        }
        return new C3359f(toastUtils);
    }

    /* renamed from: p */
    private static void m14504p(View view, CharSequence charSequence, int i, ToastUtils toastUtils) {
        Objects.requireNonNull(toastUtils, "Argument 'utils' of type ToastUtils (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        C3376c0.m14430F(new RunnableC3353b(view, charSequence, i));
    }

    /* renamed from: q */
    private static void m14503q(CharSequence charSequence, int i, ToastUtils toastUtils) {
        m14504p(null, m14507m(charSequence), i, toastUtils);
    }

    /* renamed from: r */
    public static void m14502r(CharSequence charSequence) {
        m14503q(charSequence, 0, f13676a);
    }

    /* renamed from: s */
    public static void m14501s(String str, Object... objArr) {
        m14503q(C3376c0.m14420f(str, objArr), 0, f13676a);
    }

    /* renamed from: t */
    public View m14500t(CharSequence charSequence) {
        if (!"dark".equals(this.f13678c) && !"light".equals(this.f13678c)) {
            Drawable[] drawableArr = this.f13687l;
            if (drawableArr[0] == null && drawableArr[1] == null && drawableArr[2] == null && drawableArr[3] == null) {
                return null;
            }
        }
        View m14434B = C3376c0.m14434B(C1485b.f6887a);
        TextView textView = (TextView) m14434B.findViewById(16908299);
        if ("dark".equals(this.f13678c)) {
            ((GradientDrawable) m14434B.getBackground().mutate()).setColor(Color.parseColor("#BB000000"));
            textView.setTextColor(-1);
        }
        textView.setText(charSequence);
        if (this.f13687l[0] != null) {
            View findViewById = m14434B.findViewById(C1484a.f6884b);
            C1150w.m21521r0(findViewById, this.f13687l[0]);
            findViewById.setVisibility(0);
        }
        if (this.f13687l[1] != null) {
            View findViewById2 = m14434B.findViewById(C1484a.f6886d);
            C1150w.m21521r0(findViewById2, this.f13687l[1]);
            findViewById2.setVisibility(0);
        }
        if (this.f13687l[2] != null) {
            View findViewById3 = m14434B.findViewById(C1484a.f6885c);
            C1150w.m21521r0(findViewById3, this.f13687l[2]);
            findViewById3.setVisibility(0);
        }
        if (this.f13687l[3] != null) {
            View findViewById4 = m14434B.findViewById(C1484a.f6883a);
            C1150w.m21521r0(findViewById4, this.f13687l[3]);
            findViewById4.setVisibility(0);
        }
        return m14434B;
    }
}
