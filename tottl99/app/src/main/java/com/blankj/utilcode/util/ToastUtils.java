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
import androidx.core.app.C0445j;
import com.blankj.utilcode.util.C3347a0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Objects;
import p006b.p028g.p038l.C1132w;
import p063c.p094e.p095a.C1466a;
import p063c.p094e.p095a.C1467b;

/* loaded from: classes.dex */
public final class ToastUtils {

    /* renamed from: a */
    private static final ToastUtils f13670a = m15306n();

    /* renamed from: b */
    private static WeakReference<AbstractC3340e> f13671b;

    /* renamed from: c */
    private String f13672c;

    /* renamed from: d */
    private int f13673d = -1;

    /* renamed from: e */
    private int f13674e = -1;

    /* renamed from: f */
    private int f13675f = -1;

    /* renamed from: g */
    private int f13676g = -16777217;

    /* renamed from: h */
    private int f13677h = -1;

    /* renamed from: i */
    private int f13678i = -16777217;

    /* renamed from: j */
    private int f13679j = -1;

    /* renamed from: k */
    private boolean f13680k = false;

    /* renamed from: l */
    private Drawable[] f13681l = new Drawable[4];

    /* renamed from: m */
    private boolean f13682m = false;

    /* loaded from: classes.dex */
    public static final class UtilsMaxWidthRelativeLayout extends RelativeLayout {

        /* renamed from: a */
        private static final int f13683a = C3358c0.m15402d(80.0f);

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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(C3358c0.m15407i() - f13683a, Integer.MIN_VALUE), i2);
        }
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$a */
    /* loaded from: classes.dex */
    public static class RunnableC3334a implements Runnable {
        RunnableC3334a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ToastUtils.f13671b != null) {
                AbstractC3340e abstractC3340e = (AbstractC3340e) ToastUtils.f13671b.get();
                if (abstractC3340e != null) {
                    abstractC3340e.cancel();
                }
                WeakReference unused = ToastUtils.f13671b = null;
            }
        }
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$b */
    /* loaded from: classes.dex */
    public static class RunnableC3335b implements Runnable {

        /* renamed from: b */
        final /* synthetic */ View f13685b;

        /* renamed from: c */
        final /* synthetic */ CharSequence f13686c;

        /* renamed from: d */
        final /* synthetic */ int f13687d;

        RunnableC3335b(View view, CharSequence charSequence, int i) {
            ToastUtils.this = r1;
            this.f13685b = view;
            this.f13686c = charSequence;
            this.f13687d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.m15304l();
            AbstractC3340e m15307o = ToastUtils.m15307o(ToastUtils.this);
            WeakReference unused = ToastUtils.f13671b = new WeakReference(m15307o);
            View view = this.f13685b;
            if (view != null) {
                m15307o.mo12587c(view);
            } else {
                m15307o.mo12586b(this.f13686c);
            }
            m15307o.mo12590a(this.f13687d);
        }
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3336c implements AbstractC3340e {

        /* renamed from: a */
        protected Toast f13688a = new Toast(C3347a0.m15347a());

        /* renamed from: b */
        protected ToastUtils f13689b;

        /* renamed from: c */
        protected View f13690c;

        AbstractC3336c(ToastUtils toastUtils) {
            this.f13689b = toastUtils;
            if (toastUtils.f13673d == -1 && this.f13689b.f13674e == -1 && this.f13689b.f13675f == -1) {
                return;
            }
            this.f13688a.setGravity(this.f13689b.f13673d, this.f13689b.f13674e, this.f13689b.f13675f);
        }

        /* renamed from: e */
        private void m15313e() {
            if (C3358c0.m15423y()) {
                mo12587c(mo12589d(-1));
            }
        }

        /* renamed from: f */
        private void m15314f(TextView textView) {
            Drawable mutate;
            PorterDuffColorFilter porterDuffColorFilter;
            if (this.f13689b.f13677h != -1) {
                this.f13690c.setBackgroundResource(this.f13689b.f13677h);
            } else if (this.f13689b.f13676g == -16777217) {
                return;
            } else {
                Drawable background = this.f13690c.getBackground();
                Drawable background2 = textView.getBackground();
                if (background == null || background2 == null) {
                    if (background != null) {
                        mutate = background.mutate();
                        porterDuffColorFilter = new PorterDuffColorFilter(this.f13689b.f13676g, PorterDuff.Mode.SRC_IN);
                    } else if (background2 == null) {
                        this.f13690c.setBackgroundColor(this.f13689b.f13676g);
                        return;
                    } else {
                        mutate = background2.mutate();
                        porterDuffColorFilter = new PorterDuffColorFilter(this.f13689b.f13676g, PorterDuff.Mode.SRC_IN);
                    }
                    mutate.setColorFilter(porterDuffColorFilter);
                    return;
                }
                background.mutate().setColorFilter(new PorterDuffColorFilter(this.f13689b.f13676g, PorterDuff.Mode.SRC_IN));
            }
            textView.setBackgroundColor(0);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3340e
        /* renamed from: b */
        public void mo12586b(CharSequence charSequence) {
            View m15312t = this.f13689b.m15312t(charSequence);
            if (m15312t != null) {
                mo12587c(m15312t);
            } else {
                View view = this.f13688a.getView();
                this.f13690c = view;
                if (view == null || view.findViewById(16908299) == null) {
                    mo12587c(C3358c0.m15390B(C1467b.f6881a));
                }
                TextView textView = (TextView) this.f13690c.findViewById(16908299);
                textView.setText(charSequence);
                if (this.f13689b.f13678i != -16777217) {
                    textView.setTextColor(this.f13689b.f13678i);
                }
                if (this.f13689b.f13679j != -1) {
                    textView.setTextSize(this.f13689b.f13679j);
                }
                m15314f(textView);
            }
            m15313e();
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3340e
        /* renamed from: c */
        public void mo12587c(View view) {
            this.f13690c = view;
            this.f13688a.setView(view);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3340e
        public void cancel() {
            Toast toast = this.f13688a;
            if (toast != null) {
                toast.cancel();
            }
            this.f13688a = null;
            this.f13690c = null;
        }

        /* renamed from: d */
        View mo12589d(int i) {
            Bitmap m15397I = C3358c0.m15397I(this.f13690c);
            ImageView imageView = new ImageView(C3347a0.m15347a());
            imageView.setTag("TAG_TOAST" + i);
            imageView.setImageBitmap(m15397I);
            return imageView;
        }
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$d */
    /* loaded from: classes.dex */
    public static final class C3337d extends AbstractC3336c {

        /* renamed from: d */
        private static int f13691d;

        /* renamed from: e */
        private C3347a0.C3348a f13692e;

        /* renamed from: f */
        private AbstractC3340e f13693f;

        /* renamed from: com.blankj.utilcode.util.ToastUtils$d$a */
        /* loaded from: classes.dex */
        class RunnableC3338a implements Runnable {
            RunnableC3338a() {
                C3337d.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3337d.this.cancel();
            }
        }

        /* renamed from: com.blankj.utilcode.util.ToastUtils$d$b */
        /* loaded from: classes.dex */
        public class C3339b extends C3347a0.C3348a {

            /* renamed from: a */
            final /* synthetic */ int f13695a;

            C3339b(int i) {
                C3337d.this = r1;
                this.f13695a = i;
            }

            @Override // com.blankj.utilcode.util.C3347a0.C3348a
            /* renamed from: a */
            public void mo12592a(Activity activity) {
                Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                if (C3337d.this.m15320i()) {
                    C3337d.this.m15323l(activity, this.f13695a, false);
                }
            }
        }

        C3337d(ToastUtils toastUtils) {
            super(toastUtils);
        }

        /* renamed from: i */
        public boolean m15320i() {
            return this.f13692e != null;
        }

        /* renamed from: j */
        private void m15321j() {
            C3339b c3339b = new C3339b(f13691d);
            this.f13692e = c3339b;
            C3358c0.m15399a(c3339b);
        }

        /* renamed from: k */
        private AbstractC3340e m15322k(int i) {
            C3341f c3341f = new C3341f(this.f13689b);
            c3341f.f13688a = this.f13688a;
            c3341f.mo12590a(i);
            return c3341f;
        }

        /* renamed from: l */
        public void m15323l(Activity activity, int i, boolean z) {
            Window window = activity.getWindow();
            if (window != null) {
                ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = this.f13688a.getGravity();
                layoutParams.bottomMargin = this.f13688a.getYOffset() + C3358c0.m15414p();
                layoutParams.topMargin = this.f13688a.getYOffset() + C3358c0.m15417s();
                layoutParams.leftMargin = this.f13688a.getXOffset();
                View mo12589d = mo12589d(i);
                if (z) {
                    mo12589d.setAlpha(0.0f);
                    mo12589d.animate().alpha(1.0f).setDuration(200L).start();
                }
                viewGroup.addView(mo12589d, layoutParams);
            }
        }

        /* renamed from: m */
        private AbstractC3340e m15324m(Activity activity, int i) {
            C3343g c3343g = new C3343g(this.f13689b, activity.getWindowManager(), 99);
            c3343g.f13690c = mo12589d(-1);
            c3343g.f13688a = this.f13688a;
            c3343g.mo12590a(i);
            return c3343g;
        }

        /* renamed from: n */
        private void m15325n() {
            C3358c0.m15393E(this.f13692e);
            this.f13692e = null;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3340e
        /* renamed from: a */
        public void mo12590a(int i) {
            if (this.f13688a == null) {
                return;
            }
            if (!C3358c0.m15420v()) {
                this.f13693f = m15322k(i);
                return;
            }
            boolean z = false;
            for (Activity activity : C3358c0.m15406h()) {
                if (C3358c0.m15419u(activity)) {
                    if (!z) {
                        this.f13693f = m15324m(activity, i);
                        z = true;
                    } else {
                        m15323l(activity, f13691d, true);
                    }
                }
            }
            if (!z) {
                this.f13693f = m15322k(i);
                return;
            }
            m15321j();
            C3358c0.m15395G(new RunnableC3338a(), i == 0 ? 2000L : 3500L);
            f13691d++;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3336c, com.blankj.utilcode.util.ToastUtils.AbstractC3340e
        public void cancel() {
            Window window;
            if (m15320i()) {
                m15325n();
                for (Activity activity : C3358c0.m15406h()) {
                    if (C3358c0.m15419u(activity) && (window = activity.getWindow()) != null) {
                        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                        StringBuilder sb = new StringBuilder();
                        sb.append("TAG_TOAST");
                        sb.append(f13691d - 1);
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
            AbstractC3340e abstractC3340e = this.f13693f;
            if (abstractC3340e != null) {
                abstractC3340e.cancel();
                this.f13693f = null;
            }
            super.cancel();
        }
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$e */
    /* loaded from: classes.dex */
    public interface AbstractC3340e {
        /* renamed from: a */
        void mo12590a(int i);

        /* renamed from: b */
        void mo12586b(CharSequence charSequence);

        /* renamed from: c */
        void mo12587c(View view);

        void cancel();
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$f */
    /* loaded from: classes.dex */
    public static final class C3341f extends AbstractC3336c {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.blankj.utilcode.util.ToastUtils$f$a */
        /* loaded from: classes.dex */
        public static class HandlerC3342a extends Handler {

            /* renamed from: a */
            private Handler f13697a;

            HandlerC3342a(Handler handler) {
                this.f13697a = handler;
            }

            @Override // android.os.Handler
            public void dispatchMessage(Message message) {
                Objects.requireNonNull(message, "Argument 'msg' of type Message (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                try {
                    this.f13697a.dispatchMessage(message);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Objects.requireNonNull(message, "Argument 'msg' of type Message (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                this.f13697a.handleMessage(message);
            }
        }

        C3341f(ToastUtils toastUtils) {
            super(toastUtils);
            if (Build.VERSION.SDK_INT == 25) {
                try {
                    Field declaredField = Toast.class.getDeclaredField("mTN");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(this.f13688a);
                    Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, new HandlerC3342a((Handler) declaredField2.get(obj)));
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3340e
        /* renamed from: a */
        public void mo12590a(int i) {
            Toast toast = this.f13688a;
            if (toast == null) {
                return;
            }
            toast.setDuration(i);
            this.f13688a.show();
        }
    }

    /* renamed from: com.blankj.utilcode.util.ToastUtils$g */
    /* loaded from: classes.dex */
    public static final class C3343g extends AbstractC3336c {

        /* renamed from: d */
        private WindowManager f13698d;

        /* renamed from: e */
        private WindowManager.LayoutParams f13699e;

        /* renamed from: com.blankj.utilcode.util.ToastUtils$g$a */
        /* loaded from: classes.dex */
        public class RunnableC3344a implements Runnable {
            RunnableC3344a() {
                C3343g.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3343g.this.cancel();
            }
        }

        C3343g(ToastUtils toastUtils, int i) {
            super(toastUtils);
            this.f13699e = new WindowManager.LayoutParams();
            this.f13698d = (WindowManager) C3347a0.m15347a().getSystemService("window");
            this.f13699e.type = i;
        }

        C3343g(ToastUtils toastUtils, WindowManager windowManager, int i) {
            super(toastUtils);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.f13699e = layoutParams;
            this.f13698d = windowManager;
            layoutParams.type = i;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3340e
        /* renamed from: a */
        public void mo12590a(int i) {
            if (this.f13688a == null) {
                return;
            }
            WindowManager.LayoutParams layoutParams = this.f13699e;
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = 16973828;
            layoutParams.setTitle("ToastWithoutNotification");
            WindowManager.LayoutParams layoutParams2 = this.f13699e;
            layoutParams2.flags = 152;
            layoutParams2.packageName = C3347a0.m15347a().getPackageName();
            this.f13699e.gravity = this.f13688a.getGravity();
            WindowManager.LayoutParams layoutParams3 = this.f13699e;
            int i2 = layoutParams3.gravity;
            if ((i2 & 7) == 7) {
                layoutParams3.horizontalWeight = 1.0f;
            }
            if ((i2 & 112) == 112) {
                layoutParams3.verticalWeight = 1.0f;
            }
            layoutParams3.x = this.f13688a.getXOffset();
            this.f13699e.y = this.f13688a.getYOffset();
            this.f13699e.horizontalMargin = this.f13688a.getHorizontalMargin();
            this.f13699e.verticalMargin = this.f13688a.getVerticalMargin();
            try {
                WindowManager windowManager = this.f13698d;
                if (windowManager != null) {
                    windowManager.addView(this.f13690c, this.f13699e);
                }
            } catch (Exception unused) {
            }
            C3358c0.m15395G(new RunnableC3344a(), i == 0 ? 2000L : 3500L);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3336c, com.blankj.utilcode.util.ToastUtils.AbstractC3340e
        public void cancel() {
            try {
                WindowManager windowManager = this.f13698d;
                if (windowManager != null) {
                    windowManager.removeViewImmediate(this.f13690c);
                    this.f13698d = null;
                }
            } catch (Exception unused) {
            }
            super.cancel();
        }
    }

    /* renamed from: l */
    public static void m15304l() {
        C3358c0.m15394F(new RunnableC3334a());
    }

    /* renamed from: m */
    private static CharSequence m15305m(CharSequence charSequence) {
        return charSequence == null ? "toast null" : charSequence.length() == 0 ? "toast nothing" : charSequence;
    }

    /* renamed from: n */
    public static ToastUtils m15306n() {
        return new ToastUtils();
    }

    /* renamed from: o */
    public static AbstractC3340e m15307o(ToastUtils toastUtils) {
        if (toastUtils.f13682m || !C0445j.m2448b(C3347a0.m15347a()).mo2661a() || (Build.VERSION.SDK_INT >= 23 && C3358c0.m15421w())) {
            int i = Build.VERSION.SDK_INT;
            return i < 25 ? new C3343g(toastUtils, 2005) : C3358c0.m15421w() ? i >= 26 ? new C3343g(toastUtils, 2038) : new C3343g(toastUtils, 2002) : new C3337d(toastUtils);
        }
        return new C3341f(toastUtils);
    }

    /* renamed from: p */
    private static void m15308p(View view, CharSequence charSequence, int i, ToastUtils toastUtils) {
        Objects.requireNonNull(toastUtils, "Argument 'utils' of type ToastUtils (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        C3358c0.m15394F(new RunnableC3335b(view, charSequence, i));
    }

    /* renamed from: q */
    private static void m15309q(CharSequence charSequence, int i, ToastUtils toastUtils) {
        m15308p(null, m15305m(charSequence), i, toastUtils);
    }

    /* renamed from: r */
    public static void m15310r(CharSequence charSequence) {
        m15309q(charSequence, 0, f13670a);
    }

    /* renamed from: s */
    public static void m15311s(String str, Object... objArr) {
        m15309q(C3358c0.m15404f(str, objArr), 0, f13670a);
    }

    /* renamed from: t */
    public View m15312t(CharSequence charSequence) {
        if (!"dark".equals(this.f13672c) && !"light".equals(this.f13672c)) {
            Drawable[] drawableArr = this.f13681l;
            if (drawableArr[0] == null && drawableArr[1] == null && drawableArr[2] == null && drawableArr[3] == null) {
                return null;
            }
        }
        View m15390B = C3358c0.m15390B(C1467b.f6881a);
        TextView textView = (TextView) m15390B.findViewById(16908299);
        if ("dark".equals(this.f13672c)) {
            ((GradientDrawable) m15390B.getBackground().mutate()).setColor(Color.parseColor("#BB000000"));
            textView.setTextColor(-1);
        }
        textView.setText(charSequence);
        if (this.f13681l[0] != null) {
            View findViewById = m15390B.findViewById(C1466a.f6878b);
            C1132w.m6327r0(findViewById, this.f13681l[0]);
            findViewById.setVisibility(0);
        }
        if (this.f13681l[1] != null) {
            View findViewById2 = m15390B.findViewById(C1466a.f6880d);
            C1132w.m6327r0(findViewById2, this.f13681l[1]);
            findViewById2.setVisibility(0);
        }
        if (this.f13681l[2] != null) {
            View findViewById3 = m15390B.findViewById(C1466a.f6879c);
            C1132w.m6327r0(findViewById3, this.f13681l[2]);
            findViewById3.setVisibility(0);
        }
        if (this.f13681l[3] != null) {
            View findViewById4 = m15390B.findViewById(C1466a.f6877a);
            C1132w.m6327r0(findViewById4, this.f13681l[3]);
            findViewById4.setVisibility(0);
        }
        return m15390B;
    }
}
