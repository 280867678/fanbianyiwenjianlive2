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
import androidx.annotation.CallSuper;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.app.p;
import androidx.core.view.ViewCompat;
import com.blankj.utilcode.R;
import com.blankj.utilcode.util.g1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class ToastUtils {
    private static final String l = "TAG_TOAST";
    private static final int m = -16777217;
    private static final String n = "toast null";
    private static final String o = "toast nothing";
    private static final ToastUtils p = f();
    private static WeakReference<e> q;

    /* renamed from: a  reason: collision with root package name */
    private String f3515a;

    /* renamed from: b  reason: collision with root package name */
    private int f3516b = -1;

    /* renamed from: c  reason: collision with root package name */
    private int f3517c = -1;

    /* renamed from: d  reason: collision with root package name */
    private int f3518d = -1;
    private int e = m;
    private int f = -1;
    private int g = m;
    private int h = -1;
    private boolean i = false;
    private Drawable[] j = new Drawable[4];
    private boolean k = false;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface MODE {
        public static final String DARK = "dark";
        public static final String LIGHT = "light";
    }

    /* loaded from: classes.dex */
    public static final class UtilsMaxWidthRelativeLayout extends RelativeLayout {
        private static final int o0 = i1.a(80.0f);

        public UtilsMaxWidthRelativeLayout(Context context) {
            super(context);
        }

        @Override // android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i1.c() - o0, Integer.MIN_VALUE), i2);
        }

        public UtilsMaxWidthRelativeLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public UtilsMaxWidthRelativeLayout(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ToastUtils.q != null) {
                e eVar = (e) ToastUtils.q.get();
                if (eVar != null) {
                    eVar.cancel();
                }
                WeakReference unused = ToastUtils.q = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b implements Runnable {
        final /* synthetic */ View p0;
        final /* synthetic */ CharSequence q0;
        final /* synthetic */ int r0;

        b(View view, CharSequence charSequence, int i) {
            this.p0 = view;
            this.q0 = charSequence;
            this.r0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.c();
            e i = ToastUtils.i(ToastUtils.this);
            WeakReference unused = ToastUtils.q = new WeakReference(i);
            View view = this.p0;
            if (view != null) {
                i.a(view);
            } else {
                i.a(this.q0);
            }
            i.a(this.r0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class d extends c {
        private static int f;

        /* renamed from: d  reason: collision with root package name */
        private g1.a f3522d;
        private e e;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.cancel();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b extends g1.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f3523a;

            b(int i) {
                this.f3523a = i;
            }

            @Override // com.blankj.utilcode.util.g1.a
            public void a(@NonNull Activity activity) {
                if (activity == null) {
                    throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                } else if (d.this.a()) {
                    d.this.a(activity, this.f3523a, false);
                }
            }
        }

        d(ToastUtils toastUtils) {
            super(toastUtils);
        }

        private void b() {
            this.f3522d = new b(f);
            i1.a(this.f3522d);
        }

        private e c(int i) {
            f fVar = new f(this.f3520b);
            fVar.f3519a = this.f3519a;
            fVar.a(i);
            return fVar;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.c, com.blankj.utilcode.util.ToastUtils.e
        public void cancel() {
            Window window;
            if (a()) {
                c();
                for (Activity activity : i1.b()) {
                    if (i1.b(activity) && (window = activity.getWindow()) != null) {
                        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                        StringBuilder sb = new StringBuilder();
                        sb.append(ToastUtils.l);
                        sb.append(f - 1);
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
            e eVar = this.e;
            if (eVar != null) {
                eVar.cancel();
                this.e = null;
            }
            super.cancel();
        }

        @Override // com.blankj.utilcode.util.ToastUtils.e
        public void a(int i) {
            if (this.f3519a != null) {
                if (!i1.m()) {
                    this.e = c(i);
                    return;
                }
                boolean z = false;
                for (Activity activity : i1.b()) {
                    if (i1.b(activity)) {
                        if (!z) {
                            this.e = a(activity, i);
                            z = true;
                        } else {
                            a(activity, f, true);
                        }
                    }
                }
                if (z) {
                    b();
                    i1.a(new a(), i == 0 ? com.google.android.exoplayer2.trackselection.a.x : 3500L);
                    f++;
                    return;
                }
                this.e = c(i);
            }
        }

        private void c() {
            i1.b(this.f3522d);
            this.f3522d = null;
        }

        private e a(Activity activity, int i) {
            g gVar = new g(this.f3520b, activity.getWindowManager(), 99);
            gVar.f3521c = b(-1);
            gVar.f3519a = this.f3519a;
            gVar.a(i);
            return gVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Activity activity, int i, boolean z) {
            Window window = activity.getWindow();
            if (window != null) {
                ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = this.f3519a.getGravity();
                layoutParams.bottomMargin = this.f3519a.getYOffset() + i1.h();
                layoutParams.topMargin = this.f3519a.getYOffset() + i1.j();
                layoutParams.leftMargin = this.f3519a.getXOffset();
                View b2 = b(i);
                if (z) {
                    b2.setAlpha(0.0f);
                    b2.animate().alpha(1.0f).setDuration(200L).start();
                }
                viewGroup.addView(b2, layoutParams);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a() {
            return this.f3522d != null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface e {
        void a(int i);

        void a(View view);

        void a(CharSequence charSequence);

        void cancel();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class f extends c {

        /* loaded from: classes.dex */
        static class a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            private Handler f3525a;

            a(Handler handler) {
                this.f3525a = handler;
            }

            @Override // android.os.Handler
            public void dispatchMessage(@NonNull Message message) {
                if (message != null) {
                    try {
                        this.f3525a.dispatchMessage(message);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    throw new NullPointerException("Argument 'msg' of type Message (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                }
            }

            @Override // android.os.Handler
            public void handleMessage(@NonNull Message message) {
                if (message != null) {
                    this.f3525a.handleMessage(message);
                    return;
                }
                throw new NullPointerException("Argument 'msg' of type Message (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }

        f(ToastUtils toastUtils) {
            super(toastUtils);
            if (Build.VERSION.SDK_INT == 25) {
                try {
                    Field declaredField = Toast.class.getDeclaredField("mTN");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(this.f3519a);
                    Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, new a((Handler) declaredField2.get(obj)));
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.blankj.utilcode.util.ToastUtils.e
        public void a(int i) {
            Toast toast = this.f3519a;
            if (toast != null) {
                toast.setDuration(i);
                this.f3519a.show();
            }
        }
    }

    public static void j(@StringRes int i) {
        a(i1.a(i), 1, p);
    }

    public static void k(@StringRes int i) {
        a(i1.a(i), 0, p);
    }

    public final void i(@StringRes int i) {
        a(i1.a(i), e(), this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class c implements e {

        /* renamed from: a  reason: collision with root package name */
        protected Toast f3519a = new Toast(g1.a());

        /* renamed from: b  reason: collision with root package name */
        protected ToastUtils f3520b;

        /* renamed from: c  reason: collision with root package name */
        protected View f3521c;

        c(ToastUtils toastUtils) {
            this.f3520b = toastUtils;
            if (this.f3520b.f3516b != -1 || this.f3520b.f3517c != -1 || this.f3520b.f3518d != -1) {
                this.f3519a.setGravity(this.f3520b.f3516b, this.f3520b.f3517c, this.f3520b.f3518d);
            }
        }

        @Override // com.blankj.utilcode.util.ToastUtils.e
        public void a(View view) {
            this.f3521c = view;
            this.f3519a.setView(this.f3521c);
        }

        View b(int i) {
            Bitmap a2 = i1.a(this.f3521c);
            ImageView imageView = new ImageView(g1.a());
            imageView.setTag(ToastUtils.l + i);
            imageView.setImageBitmap(a2);
            return imageView;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.e
        @CallSuper
        public void cancel() {
            Toast toast = this.f3519a;
            if (toast != null) {
                toast.cancel();
            }
            this.f3519a = null;
            this.f3521c = null;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.e
        public void a(CharSequence charSequence) {
            View e = this.f3520b.e(charSequence);
            if (e != null) {
                a(e);
                a();
                return;
            }
            this.f3521c = this.f3519a.getView();
            View view = this.f3521c;
            if (view == null || view.findViewById(16908299) == null) {
                a(i1.b(R.layout.utils_toast_view));
            }
            TextView textView = (TextView) this.f3521c.findViewById(16908299);
            textView.setText(charSequence);
            if (this.f3520b.g != ToastUtils.m) {
                textView.setTextColor(this.f3520b.g);
            }
            if (this.f3520b.h != -1) {
                textView.setTextSize(this.f3520b.h);
            }
            a(textView);
            a();
        }

        private void a() {
            if (i1.o()) {
                a(b(-1));
            }
        }

        private void a(TextView textView) {
            if (this.f3520b.f != -1) {
                this.f3521c.setBackgroundResource(this.f3520b.f);
                textView.setBackgroundColor(0);
            } else if (this.f3520b.e != ToastUtils.m) {
                Drawable background = this.f3521c.getBackground();
                Drawable background2 = textView.getBackground();
                if (background != null && background2 != null) {
                    background.mutate().setColorFilter(new PorterDuffColorFilter(this.f3520b.e, PorterDuff.Mode.SRC_IN));
                    textView.setBackgroundColor(0);
                } else if (background != null) {
                    background.mutate().setColorFilter(new PorterDuffColorFilter(this.f3520b.e, PorterDuff.Mode.SRC_IN));
                } else if (background2 != null) {
                    background2.mutate().setColorFilter(new PorterDuffColorFilter(this.f3520b.e, PorterDuff.Mode.SRC_IN));
                } else {
                    this.f3521c.setBackgroundColor(this.f3520b.e);
                }
            }
        }
    }

    @NonNull
    public static ToastUtils f() {
        return new ToastUtils();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static e i(ToastUtils toastUtils) {
        if (!toastUtils.k && p.a(g1.a()).a()) {
            if (Build.VERSION.SDK_INT < 23) {
                return new f(toastUtils);
            }
            if (!i1.n()) {
                return new f(toastUtils);
            }
        }
        if (Build.VERSION.SDK_INT < 25) {
            return new g(toastUtils, 2005);
        }
        if (!i1.n()) {
            return new d(toastUtils);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return new g(toastUtils, 2038);
        }
        return new g(toastUtils, 2002);
    }

    @NonNull
    public final ToastUtils c(@Nullable Drawable drawable) {
        this.j[2] = drawable;
        return this;
    }

    @NonNull
    public final ToastUtils d(@DrawableRes int i) {
        ToastUtils b2 = b(androidx.core.content.c.c(g1.a(), i));
        if (b2 != null) {
            return b2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ToastUtils.setLeftIcon() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public final ToastUtils e(@DrawableRes int i) {
        ToastUtils c2 = c(androidx.core.content.c.c(g1.a(), i));
        if (c2 != null) {
            return c2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ToastUtils.setRightIcon() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public final ToastUtils g(int i) {
        this.h = i;
        return this;
    }

    @NonNull
    public final ToastUtils h(@DrawableRes int i) {
        ToastUtils d2 = d(androidx.core.content.c.c(g1.a(), i));
        if (d2 != null) {
            return d2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ToastUtils.setTopIcon() marked by @androidx.annotation.NonNull");
    }

    private int e() {
        return this.i ? 1 : 0;
    }

    @NonNull
    public final ToastUtils b(@DrawableRes int i) {
        this.f = i;
        return this;
    }

    @NonNull
    public final ToastUtils c(int i) {
        ToastUtils a2 = a(androidx.core.content.c.c(g1.a(), i));
        if (a2 != null) {
            return a2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ToastUtils.setBottomIcon() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public final ToastUtils d(@Nullable Drawable drawable) {
        this.j[1] = drawable;
        return this;
    }

    @NonNull
    public final ToastUtils f(@ColorInt int i) {
        this.g = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class g extends c {

        /* renamed from: d  reason: collision with root package name */
        private WindowManager f3526d;
        private WindowManager.LayoutParams e;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.cancel();
            }
        }

        g(ToastUtils toastUtils, int i) {
            super(toastUtils);
            this.e = new WindowManager.LayoutParams();
            this.f3526d = (WindowManager) g1.a().getSystemService("window");
            this.e.type = i;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.e
        public void a(int i) {
            if (this.f3519a != null) {
                WindowManager.LayoutParams layoutParams = this.e;
                layoutParams.height = -2;
                layoutParams.width = -2;
                layoutParams.format = -3;
                layoutParams.windowAnimations = 16973828;
                layoutParams.setTitle("ToastWithoutNotification");
                WindowManager.LayoutParams layoutParams2 = this.e;
                layoutParams2.flags = 152;
                layoutParams2.packageName = g1.a().getPackageName();
                this.e.gravity = this.f3519a.getGravity();
                WindowManager.LayoutParams layoutParams3 = this.e;
                if ((layoutParams3.gravity & 7) == 7) {
                    layoutParams3.horizontalWeight = 1.0f;
                }
                WindowManager.LayoutParams layoutParams4 = this.e;
                if ((layoutParams4.gravity & 112) == 112) {
                    layoutParams4.verticalWeight = 1.0f;
                }
                this.e.x = this.f3519a.getXOffset();
                this.e.y = this.f3519a.getYOffset();
                this.e.horizontalMargin = this.f3519a.getHorizontalMargin();
                this.e.verticalMargin = this.f3519a.getVerticalMargin();
                try {
                    if (this.f3526d != null) {
                        this.f3526d.addView(this.f3521c, this.e);
                    }
                } catch (Exception unused) {
                }
                i1.a(new a(), i == 0 ? com.google.android.exoplayer2.trackselection.a.x : 3500L);
            }
        }

        @Override // com.blankj.utilcode.util.ToastUtils.c, com.blankj.utilcode.util.ToastUtils.e
        public void cancel() {
            try {
                if (this.f3526d != null) {
                    this.f3526d.removeViewImmediate(this.f3521c);
                    this.f3526d = null;
                }
            } catch (Exception unused) {
            }
            super.cancel();
        }

        g(ToastUtils toastUtils, WindowManager windowManager, int i) {
            super(toastUtils);
            this.e = new WindowManager.LayoutParams();
            this.f3526d = windowManager;
            this.e.type = i;
        }
    }

    public static void c(@StringRes int i, Object... objArr) {
        a(i1.a(i, objArr), 0, p);
    }

    @NonNull
    public static ToastUtils d() {
        ToastUtils toastUtils = p;
        if (toastUtils != null) {
            return toastUtils;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ToastUtils.getDefaultMaker() marked by @androidx.annotation.NonNull");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View e(CharSequence charSequence) {
        if (!MODE.DARK.equals(this.f3515a) && !MODE.LIGHT.equals(this.f3515a)) {
            Drawable[] drawableArr = this.j;
            if (drawableArr[0] == null && drawableArr[1] == null && drawableArr[2] == null && drawableArr[3] == null) {
                return null;
            }
        }
        View b2 = i1.b(R.layout.utils_toast_view);
        TextView textView = (TextView) b2.findViewById(16908299);
        if (MODE.DARK.equals(this.f3515a)) {
            ((GradientDrawable) b2.getBackground().mutate()).setColor(Color.parseColor("#BB000000"));
            textView.setTextColor(-1);
        }
        textView.setText(charSequence);
        if (this.j[0] != null) {
            View findViewById = b2.findViewById(R.id.utvLeftIconView);
            ViewCompat.a(findViewById, this.j[0]);
            findViewById.setVisibility(0);
        }
        if (this.j[1] != null) {
            View findViewById2 = b2.findViewById(R.id.utvTopIconView);
            ViewCompat.a(findViewById2, this.j[1]);
            findViewById2.setVisibility(0);
        }
        if (this.j[2] != null) {
            View findViewById3 = b2.findViewById(R.id.utvRightIconView);
            ViewCompat.a(findViewById3, this.j[2]);
            findViewById3.setVisibility(0);
        }
        if (this.j[3] != null) {
            View findViewById4 = b2.findViewById(R.id.utvBottomIconView);
            ViewCompat.a(findViewById4, this.j[3]);
            findViewById4.setVisibility(0);
        }
        return b2;
    }

    @NonNull
    public final ToastUtils a(String str) {
        this.f3515a = str;
        return this;
    }

    @NonNull
    public final ToastUtils b(@Nullable Drawable drawable) {
        this.j[0] = drawable;
        return this;
    }

    public static void b(@StringRes int i, Object... objArr) {
        a(i1.a(i), 1, p);
    }

    public static void c(@Nullable String str, Object... objArr) {
        a(i1.a(str, objArr), 0, p);
    }

    public static void d(@Nullable CharSequence charSequence) {
        a(charSequence, 0, p);
    }

    @NonNull
    public final ToastUtils a(int i, int i2, int i3) {
        this.f3516b = i;
        this.f3517c = i2;
        this.f3518d = i3;
        return this;
    }

    public static void b(@Nullable String str, Object... objArr) {
        a(i1.a(str, objArr), 1, p);
    }

    public static void c(@Nullable CharSequence charSequence) {
        a(charSequence, 1, p);
    }

    private static CharSequence b(CharSequence charSequence) {
        return charSequence == null ? n : charSequence.length() == 0 ? o : charSequence;
    }

    public static void c() {
        i1.a((Runnable) new a());
    }

    @NonNull
    public final ToastUtils a(@ColorInt int i) {
        this.e = i;
        return this;
    }

    @NonNull
    public final ToastUtils a(boolean z) {
        this.i = z;
        return this;
    }

    @NonNull
    public final ToastUtils a(@Nullable Drawable drawable) {
        this.j[3] = drawable;
        return this;
    }

    @NonNull
    public final ToastUtils a() {
        this.k = true;
        return this;
    }

    public final void a(@Nullable CharSequence charSequence) {
        a(charSequence, e(), this);
    }

    public final void a(@StringRes int i, Object... objArr) {
        a(i1.a(i, objArr), e(), this);
    }

    public final void a(@Nullable String str, Object... objArr) {
        a(i1.a(str, objArr), e(), this);
    }

    public final void a(@NonNull View view) {
        if (view != null) {
            a(view, e(), this);
            return;
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private static void a(@Nullable CharSequence charSequence, int i, ToastUtils toastUtils) {
        a(null, b(charSequence), i, toastUtils);
    }

    private static void a(@NonNull View view, int i, ToastUtils toastUtils) {
        if (view != null) {
            a(view, null, i, toastUtils);
            return;
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private static void a(@Nullable View view, @Nullable CharSequence charSequence, int i, @NonNull ToastUtils toastUtils) {
        if (toastUtils != null) {
            i1.a((Runnable) new b(view, charSequence, i));
            return;
        }
        throw new NullPointerException("Argument 'utils' of type ToastUtils (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }
}
