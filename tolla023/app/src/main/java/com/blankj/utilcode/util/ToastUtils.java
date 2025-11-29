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
import com.blankj.utilcode.util.C3438a0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Objects;
import p006b.p028g.p038l.C1158w;
import p063c.p094e.p095a.C1499a;
import p063c.p094e.p095a.C1500b;

/* loaded from: classes.dex */
public final class ToastUtils {

    /* renamed from: a */
    private static final ToastUtils f13849a = m15417n();

    /* renamed from: b */
    private static WeakReference<AbstractC3431e> f13850b;

    /* renamed from: c */
    private String f13851c;

    /* renamed from: d */
    private int f13852d = -1;

    /* renamed from: e */
    private int f13853e = -1;

    /* renamed from: f */
    private int f13854f = -1;

    /* renamed from: g */
    private int f13855g = -16777217;

    /* renamed from: h */
    private int f13856h = -1;

    /* renamed from: i */
    private int f13857i = -16777217;

    /* renamed from: j */
    private int f13858j = -1;

    /* renamed from: k */
    private boolean f13859k = false;

    /* renamed from: l */
    private Drawable[] f13860l = new Drawable[4];

    /* renamed from: m */
    private boolean f13861m = false;

    /* loaded from: classes.dex */
    public static final class UtilsMaxWidthRelativeLayout extends RelativeLayout {

        /* renamed from: a */
        private static final int f13862a = C3449c0.m15331d(80.0f);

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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(C3449c0.m15326i() - f13862a, Integer.MIN_VALUE), i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.ToastUtils$a */
    /* loaded from: classes.dex */
    public static class RunnableC3425a implements Runnable {
        RunnableC3425a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ToastUtils.f13850b != null) {
                AbstractC3431e abstractC3431e = (AbstractC3431e) ToastUtils.f13850b.get();
                if (abstractC3431e != null) {
                    abstractC3431e.cancel();
                }
                WeakReference unused = ToastUtils.f13850b = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.ToastUtils$b */
    /* loaded from: classes.dex */
    public static class RunnableC3426b implements Runnable {

        /* renamed from: b */
        final /* synthetic */ View f13864b;

        /* renamed from: c */
        final /* synthetic */ CharSequence f13865c;

        /* renamed from: d */
        final /* synthetic */ int f13866d;

        RunnableC3426b(View view, CharSequence charSequence, int i) {
            this.f13864b = view;
            this.f13865c = charSequence;
            this.f13866d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.m15419l();
            AbstractC3431e m15416o = ToastUtils.m15416o(ToastUtils.this);
            WeakReference unused = ToastUtils.f13850b = new WeakReference(m15416o);
            View view = this.f13864b;
            if (view != null) {
                m15416o.mo15397c(view);
            } else {
                m15416o.mo15398b(this.f13865c);
            }
            m15416o.mo15396a(this.f13866d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.ToastUtils$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3427c implements AbstractC3431e {

        /* renamed from: a */
        protected Toast f13867a = new Toast(C3438a0.m15386a());

        /* renamed from: b */
        protected ToastUtils f13868b;

        /* renamed from: c */
        protected View f13869c;

        AbstractC3427c(ToastUtils toastUtils) {
            this.f13868b = toastUtils;
            if (toastUtils.f13852d == -1 && this.f13868b.f13853e == -1 && this.f13868b.f13854f == -1) {
                return;
            }
            this.f13867a.setGravity(this.f13868b.f13852d, this.f13868b.f13853e, this.f13868b.f13854f);
        }

        /* renamed from: e */
        private void m15408e() {
            if (C3449c0.m15309z()) {
                mo15397c(m15409d(-1));
            }
        }

        /* renamed from: f */
        private void m15407f(TextView textView) {
            Drawable mutate;
            PorterDuffColorFilter porterDuffColorFilter;
            if (this.f13868b.f13856h != -1) {
                this.f13869c.setBackgroundResource(this.f13868b.f13856h);
            } else if (this.f13868b.f13855g == -16777217) {
                return;
            } else {
                Drawable background = this.f13869c.getBackground();
                Drawable background2 = textView.getBackground();
                if (background == null || background2 == null) {
                    if (background != null) {
                        mutate = background.mutate();
                        porterDuffColorFilter = new PorterDuffColorFilter(this.f13868b.f13855g, PorterDuff.Mode.SRC_IN);
                    } else if (background2 == null) {
                        this.f13869c.setBackgroundColor(this.f13868b.f13855g);
                        return;
                    } else {
                        mutate = background2.mutate();
                        porterDuffColorFilter = new PorterDuffColorFilter(this.f13868b.f13855g, PorterDuff.Mode.SRC_IN);
                    }
                    mutate.setColorFilter(porterDuffColorFilter);
                    return;
                }
                background.mutate().setColorFilter(new PorterDuffColorFilter(this.f13868b.f13855g, PorterDuff.Mode.SRC_IN));
            }
            textView.setBackgroundColor(0);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3431e
        /* renamed from: b */
        public void mo15398b(CharSequence charSequence) {
            View m15410u = this.f13868b.m15410u(charSequence);
            if (m15410u != null) {
                mo15397c(m15410u);
            } else {
                View view = this.f13867a.getView();
                this.f13869c = view;
                if (view == null || view.findViewById(16908299) == null) {
                    mo15397c(C3449c0.m15343C(C1500b.f6892a));
                }
                TextView textView = (TextView) this.f13869c.findViewById(16908299);
                textView.setText(charSequence);
                if (this.f13868b.f13857i != -16777217) {
                    textView.setTextColor(this.f13868b.f13857i);
                }
                if (this.f13868b.f13858j != -1) {
                    textView.setTextSize(this.f13868b.f13858j);
                }
                m15407f(textView);
            }
            m15408e();
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3431e
        /* renamed from: c */
        public void mo15397c(View view) {
            this.f13869c = view;
            this.f13867a.setView(view);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3431e
        public void cancel() {
            Toast toast = this.f13867a;
            if (toast != null) {
                toast.cancel();
            }
            this.f13867a = null;
            this.f13869c = null;
        }

        /* renamed from: d */
        View m15409d(int i) {
            Bitmap m15336J = C3449c0.m15336J(this.f13869c);
            ImageView imageView = new ImageView(C3438a0.m15386a());
            imageView.setTag("TAG_TOAST" + i);
            imageView.setImageBitmap(m15336J);
            return imageView;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.ToastUtils$d */
    /* loaded from: classes.dex */
    public static final class C3428d extends AbstractC3427c {

        /* renamed from: d */
        private static int f13870d;

        /* renamed from: e */
        private C3438a0.C3439a f13871e;

        /* renamed from: f */
        private AbstractC3431e f13872f;

        /* renamed from: com.blankj.utilcode.util.ToastUtils$d$a */
        /* loaded from: classes.dex */
        class RunnableC3429a implements Runnable {
            RunnableC3429a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3428d.this.cancel();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.blankj.utilcode.util.ToastUtils$d$b */
        /* loaded from: classes.dex */
        public class C3430b extends C3438a0.C3439a {

            /* renamed from: a */
            final /* synthetic */ int f13874a;

            C3430b(int i) {
                this.f13874a = i;
            }

            @Override // com.blankj.utilcode.util.C3438a0.C3439a
            /* renamed from: a */
            public void mo15384a(Activity activity) {
                Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                if (C3428d.this.m15404i()) {
                    C3428d.this.m15401l(activity, this.f13874a, false);
                }
            }
        }

        C3428d(ToastUtils toastUtils) {
            super(toastUtils);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public boolean m15404i() {
            return this.f13871e != null;
        }

        /* renamed from: j */
        private void m15403j() {
            C3430b c3430b = new C3430b(f13870d);
            this.f13871e = c3430b;
            C3449c0.m15334a(c3430b);
        }

        /* renamed from: k */
        private AbstractC3431e m15402k(int i) {
            C3432f c3432f = new C3432f(this.f13868b);
            c3432f.f13867a = this.f13867a;
            c3432f.mo15396a(i);
            return c3432f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public void m15401l(Activity activity, int i, boolean z) {
            Window window = activity.getWindow();
            if (window != null) {
                ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = this.f13867a.getGravity();
                layoutParams.bottomMargin = this.f13867a.getYOffset() + C3449c0.m15319p();
                layoutParams.topMargin = this.f13867a.getYOffset() + C3449c0.m15316s();
                layoutParams.leftMargin = this.f13867a.getXOffset();
                View m15409d = m15409d(i);
                if (z) {
                    m15409d.setAlpha(0.0f);
                    m15409d.animate().alpha(1.0f).setDuration(200L).start();
                }
                viewGroup.addView(m15409d, layoutParams);
            }
        }

        /* renamed from: m */
        private AbstractC3431e m15400m(Activity activity, int i) {
            C3434g c3434g = new C3434g(this.f13868b, activity.getWindowManager(), 99);
            c3434g.f13869c = m15409d(-1);
            c3434g.f13867a = this.f13867a;
            c3434g.mo15396a(i);
            return c3434g;
        }

        /* renamed from: n */
        private void m15399n() {
            C3449c0.m15340F(this.f13871e);
            this.f13871e = null;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3431e
        /* renamed from: a */
        public void mo15396a(int i) {
            if (this.f13867a == null) {
                return;
            }
            if (!C3449c0.m15312w()) {
                this.f13872f = m15402k(i);
                return;
            }
            boolean z = false;
            for (Activity activity : C3449c0.m15327h()) {
                if (C3449c0.m15313v(activity)) {
                    if (!z) {
                        this.f13872f = m15400m(activity, i);
                        z = true;
                    } else {
                        m15401l(activity, f13870d, true);
                    }
                }
            }
            if (!z) {
                this.f13872f = m15402k(i);
                return;
            }
            m15403j();
            C3449c0.m15338H(new RunnableC3429a(), i == 0 ? 2000L : 3500L);
            f13870d++;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3427c, com.blankj.utilcode.util.ToastUtils.AbstractC3431e
        public void cancel() {
            Window window;
            if (m15404i()) {
                m15399n();
                for (Activity activity : C3449c0.m15327h()) {
                    if (C3449c0.m15313v(activity) && (window = activity.getWindow()) != null) {
                        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                        StringBuilder sb = new StringBuilder();
                        sb.append("TAG_TOAST");
                        sb.append(f13870d - 1);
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
            AbstractC3431e abstractC3431e = this.f13872f;
            if (abstractC3431e != null) {
                abstractC3431e.cancel();
                this.f13872f = null;
            }
            super.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.ToastUtils$e */
    /* loaded from: classes.dex */
    public interface AbstractC3431e {
        /* renamed from: a */
        void mo15396a(int i);

        /* renamed from: b */
        void mo15398b(CharSequence charSequence);

        /* renamed from: c */
        void mo15397c(View view);

        void cancel();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.ToastUtils$f */
    /* loaded from: classes.dex */
    public static final class C3432f extends AbstractC3427c {

        /* renamed from: com.blankj.utilcode.util.ToastUtils$f$a */
        /* loaded from: classes.dex */
        static class HandlerC3433a extends Handler {

            /* renamed from: a */
            private Handler f13876a;

            HandlerC3433a(Handler handler) {
                this.f13876a = handler;
            }

            @Override // android.os.Handler
            public void dispatchMessage(Message message) {
                Objects.requireNonNull(message, "Argument 'msg' of type Message (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                try {
                    this.f13876a.dispatchMessage(message);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Objects.requireNonNull(message, "Argument 'msg' of type Message (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                this.f13876a.handleMessage(message);
            }
        }

        C3432f(ToastUtils toastUtils) {
            super(toastUtils);
            if (Build.VERSION.SDK_INT == 25) {
                try {
                    Field declaredField = Toast.class.getDeclaredField("mTN");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(this.f13867a);
                    Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, new HandlerC3433a((Handler) declaredField2.get(obj)));
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3431e
        /* renamed from: a */
        public void mo15396a(int i) {
            Toast toast = this.f13867a;
            if (toast == null) {
                return;
            }
            toast.setDuration(i);
            this.f13867a.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.ToastUtils$g */
    /* loaded from: classes.dex */
    public static final class C3434g extends AbstractC3427c {

        /* renamed from: d */
        private WindowManager f13877d;

        /* renamed from: e */
        private WindowManager.LayoutParams f13878e;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.blankj.utilcode.util.ToastUtils$g$a */
        /* loaded from: classes.dex */
        public class RunnableC3435a implements Runnable {
            RunnableC3435a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3434g.this.cancel();
            }
        }

        C3434g(ToastUtils toastUtils, int i) {
            super(toastUtils);
            this.f13878e = new WindowManager.LayoutParams();
            this.f13877d = (WindowManager) C3438a0.m15386a().getSystemService("window");
            this.f13878e.type = i;
        }

        C3434g(ToastUtils toastUtils, WindowManager windowManager, int i) {
            super(toastUtils);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.f13878e = layoutParams;
            this.f13877d = windowManager;
            layoutParams.type = i;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3431e
        /* renamed from: a */
        public void mo15396a(int i) {
            if (this.f13867a == null) {
                return;
            }
            WindowManager.LayoutParams layoutParams = this.f13878e;
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = 16973828;
            layoutParams.setTitle("ToastWithoutNotification");
            WindowManager.LayoutParams layoutParams2 = this.f13878e;
            layoutParams2.flags = 152;
            layoutParams2.packageName = C3438a0.m15386a().getPackageName();
            this.f13878e.gravity = this.f13867a.getGravity();
            WindowManager.LayoutParams layoutParams3 = this.f13878e;
            int i2 = layoutParams3.gravity;
            if ((i2 & 7) == 7) {
                layoutParams3.horizontalWeight = 1.0f;
            }
            if ((i2 & 112) == 112) {
                layoutParams3.verticalWeight = 1.0f;
            }
            layoutParams3.x = this.f13867a.getXOffset();
            this.f13878e.y = this.f13867a.getYOffset();
            this.f13878e.horizontalMargin = this.f13867a.getHorizontalMargin();
            this.f13878e.verticalMargin = this.f13867a.getVerticalMargin();
            try {
                WindowManager windowManager = this.f13877d;
                if (windowManager != null) {
                    windowManager.addView(this.f13869c, this.f13878e);
                }
            } catch (Exception unused) {
            }
            C3449c0.m15338H(new RunnableC3435a(), i == 0 ? 2000L : 3500L);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC3427c, com.blankj.utilcode.util.ToastUtils.AbstractC3431e
        public void cancel() {
            try {
                WindowManager windowManager = this.f13877d;
                if (windowManager != null) {
                    windowManager.removeViewImmediate(this.f13869c);
                    this.f13877d = null;
                }
            } catch (Exception unused) {
            }
            super.cancel();
        }
    }

    /* renamed from: l */
    public static void m15419l() {
        C3449c0.m15339G(new RunnableC3425a());
    }

    /* renamed from: m */
    private static CharSequence m15418m(CharSequence charSequence) {
        return charSequence == null ? "toast null" : charSequence.length() == 0 ? "toast nothing" : charSequence;
    }

    /* renamed from: n */
    public static ToastUtils m15417n() {
        return new ToastUtils();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static AbstractC3431e m15416o(ToastUtils toastUtils) {
        if (toastUtils.f13861m || !C0456j.m25697b(C3438a0.m15386a()).m25698a() || (Build.VERSION.SDK_INT >= 23 && C3449c0.m15311x())) {
            int i = Build.VERSION.SDK_INT;
            return i < 25 ? new C3434g(toastUtils, 2005) : C3449c0.m15311x() ? i >= 26 ? new C3434g(toastUtils, 2038) : new C3434g(toastUtils, 2002) : new C3428d(toastUtils);
        }
        return new C3432f(toastUtils);
    }

    /* renamed from: p */
    private static void m15415p(View view, CharSequence charSequence, int i, ToastUtils toastUtils) {
        Objects.requireNonNull(toastUtils, "Argument 'utils' of type ToastUtils (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        C3449c0.m15339G(new RunnableC3426b(view, charSequence, i));
    }

    /* renamed from: q */
    private static void m15414q(CharSequence charSequence, int i, ToastUtils toastUtils) {
        m15415p(null, m15418m(charSequence), i, toastUtils);
    }

    /* renamed from: r */
    public static void m15413r(int i) {
        m15414q(C3449c0.m15315t(i), 1, f13849a);
    }

    /* renamed from: s */
    public static void m15412s(CharSequence charSequence) {
        m15414q(charSequence, 0, f13849a);
    }

    /* renamed from: t */
    public static void m15411t(String str, Object... objArr) {
        m15414q(C3449c0.m15329f(str, objArr), 0, f13849a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public View m15410u(CharSequence charSequence) {
        if (!"dark".equals(this.f13851c) && !"light".equals(this.f13851c)) {
            Drawable[] drawableArr = this.f13860l;
            if (drawableArr[0] == null && drawableArr[1] == null && drawableArr[2] == null && drawableArr[3] == null) {
                return null;
            }
        }
        View m15343C = C3449c0.m15343C(C1500b.f6892a);
        TextView textView = (TextView) m15343C.findViewById(16908299);
        if ("dark".equals(this.f13851c)) {
            ((GradientDrawable) m15343C.getBackground().mutate()).setColor(Color.parseColor("#BB000000"));
            textView.setTextColor(-1);
        }
        textView.setText(charSequence);
        if (this.f13860l[0] != null) {
            View findViewById = m15343C.findViewById(C1499a.f6889b);
            C1158w.m22566r0(findViewById, this.f13860l[0]);
            findViewById.setVisibility(0);
        }
        if (this.f13860l[1] != null) {
            View findViewById2 = m15343C.findViewById(C1499a.f6891d);
            C1158w.m22566r0(findViewById2, this.f13860l[1]);
            findViewById2.setVisibility(0);
        }
        if (this.f13860l[2] != null) {
            View findViewById3 = m15343C.findViewById(C1499a.f6890c);
            C1158w.m22566r0(findViewById3, this.f13860l[2]);
            findViewById3.setVisibility(0);
        }
        if (this.f13860l[3] != null) {
            View findViewById4 = m15343C.findViewById(C1499a.f6888a);
            C1158w.m22566r0(findViewById4, this.f13860l[3]);
            findViewById4.setVisibility(0);
        }
        return m15343C;
    }
}
