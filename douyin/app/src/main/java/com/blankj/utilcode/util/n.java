package com.blankj.utilcode.util;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.blankj.utilcode.util.x0;

/* compiled from: ClickUtils.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private static final int f3611a = -1;

    /* renamed from: b  reason: collision with root package name */
    private static final float f3612b = -0.06f;

    /* renamed from: c  reason: collision with root package name */
    private static final int f3613c = -2;

    /* renamed from: d  reason: collision with root package name */
    private static final int f3614d = -3;
    private static final float e = 0.8f;
    private static final int f = 4;
    private static final float g = 0.9f;
    private static final int h = 5;
    private static final float i = 0.9f;
    private static final long j = 1000;
    private static final long k = 2000;
    private static long l;
    private static int m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClickUtils.java */
    /* loaded from: classes.dex */
    public static class a extends e {
        final /* synthetic */ View.OnClickListener s0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z, long j, View.OnClickListener onClickListener) {
            super(z, j);
            this.s0 = onClickListener;
        }

        @Override // com.blankj.utilcode.util.n.e
        public void a(View view) {
            this.s0.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClickUtils.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {
        final /* synthetic */ View o0;
        final /* synthetic */ int p0;
        final /* synthetic */ int q0;
        final /* synthetic */ int r0;
        final /* synthetic */ int s0;
        final /* synthetic */ View t0;

        b(View view, int i, int i2, int i3, int i4, View view2) {
            this.o0 = view;
            this.p0 = i;
            this.q0 = i2;
            this.r0 = i3;
            this.s0 = i4;
            this.t0 = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect rect = new Rect();
            this.o0.getHitRect(rect);
            rect.top -= this.p0;
            rect.bottom += this.q0;
            rect.left -= this.r0;
            rect.right += this.s0;
            this.t0.setTouchDelegate(new TouchDelegate(rect, this.o0));
        }
    }

    /* compiled from: ClickUtils.java */
    /* loaded from: classes.dex */
    public interface c {

        /* renamed from: a  reason: collision with root package name */
        public static final c f3615a = new a();

        /* compiled from: ClickUtils.java */
        /* loaded from: classes.dex */
        static class a implements c {
            a() {
            }

            @Override // com.blankj.utilcode.util.n.c
            public void a(CharSequence charSequence, long j) {
                i1.a(charSequence);
            }

            @Override // com.blankj.utilcode.util.n.c
            public void dismiss() {
                i1.v();
            }
        }

        void a(CharSequence charSequence, long j);

        void dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClickUtils.java */
    /* loaded from: classes.dex */
    public static class d extends x0.b {
        private BitmapDrawable p0 = null;
        private Paint q0;

        public d(Drawable drawable) {
            super(drawable);
            this.q0 = null;
            if (drawable instanceof ColorDrawable) {
                this.q0 = new Paint(5);
                this.q0.setColor(((ColorDrawable) drawable).getColor());
            }
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.p0 == null) {
                Bitmap createBitmap = Bitmap.createBitmap(getBounds().width(), getBounds().height(), Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap);
                if (this.q0 != null) {
                    canvas2.drawRect(getBounds(), this.q0);
                } else {
                    super.draw(canvas2);
                }
                this.p0 = new BitmapDrawable(Resources.getSystem(), createBitmap);
                this.p0.setBounds(getBounds());
            }
            this.p0.draw(canvas);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            Paint paint;
            super.setAlpha(i);
            if (Build.VERSION.SDK_INT < 21 && (paint = this.q0) != null) {
                paint.setColor(((ColorDrawable) a()).getColor());
            }
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            Paint paint;
            super.setColorFilter(colorFilter);
            if (Build.VERSION.SDK_INT < 21 && (paint = this.q0) != null) {
                paint.setColorFilter(colorFilter);
            }
        }
    }

    /* compiled from: ClickUtils.java */
    /* loaded from: classes.dex */
    public static abstract class e implements View.OnClickListener {
        private static boolean q0 = true;
        private static final Runnable r0 = new a();
        private long o0;
        private boolean p0;

        /* compiled from: ClickUtils.java */
        /* loaded from: classes.dex */
        static class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean unused = e.q0 = true;
            }
        }

        public e() {
            this(true, 1000L);
        }

        public abstract void a(View view);

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.p0) {
                if (q0) {
                    q0 = false;
                    view.postDelayed(r0, this.o0);
                    a(view);
                }
            } else if (a(view, this.o0)) {
                a(view);
            }
        }

        public e(boolean z) {
            this(z, 1000L);
        }

        private static boolean a(@NonNull View view, long j) {
            if (view != null) {
                return i1.a(view, j);
            }
            throw new NullPointerException("Argument 'view' of type View (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        public e(long j) {
            this(true, j);
        }

        public e(boolean z, long j) {
            this.p0 = z;
            this.o0 = j;
        }
    }

    /* compiled from: ClickUtils.java */
    /* loaded from: classes.dex */
    public static abstract class f implements View.OnClickListener {
        private static final long s0 = 666;
        private final int o0;
        private final long p0;
        private long q0;
        private int r0;

        public f(int i) {
            this(i, s0);
        }

        public abstract void a(View view);

        public abstract void a(View view, int i);

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.o0 <= 1) {
                a(view);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.q0 < this.p0) {
                this.r0++;
                int i = this.r0;
                int i2 = this.o0;
                if (i == i2) {
                    a(view);
                } else if (i < i2) {
                    a(view, i);
                } else {
                    this.r0 = 1;
                    a(view, this.r0);
                }
            } else {
                this.r0 = 1;
                a(view, this.r0);
            }
            this.q0 = currentTimeMillis;
        }

        public f(int i, long j) {
            this.o0 = i;
            this.p0 = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ClickUtils.java */
    /* loaded from: classes.dex */
    public static class g implements View.OnTouchListener {

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ClickUtils.java */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private static final g f3616a = new g(null);

            private a() {
            }
        }

        /* synthetic */ g(a aVar) {
            this();
        }

        public static g a() {
            return a.f3616a;
        }

        private void b(View view, boolean z) {
            Object tag = view.getTag(-1);
            if (tag instanceof Float) {
                float f = 1.0f;
                if (z) {
                    f = 1.0f + ((Float) tag).floatValue();
                }
                view.animate().scaleX(f).scaleY(f).setDuration(200L).start();
            }
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                b(view, true);
                a(view, true);
            } else if (action == 1 || action == 3) {
                b(view, false);
                a(view, false);
            }
            return false;
        }

        private g() {
        }

        private void a(View view, boolean z) {
            Object tag = view.getTag(z ? -2 : -3);
            if (tag instanceof Float) {
                view.setAlpha(((Float) tag).floatValue());
            }
        }
    }

    private n() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void a(View... viewArr) {
        a(viewArr, (float[]) null);
    }

    public static void b(View... viewArr) {
        b(viewArr, (float[]) null);
    }

    public static void c(View view, float f2) {
        if (view != null) {
            view.setTag(-2, Float.valueOf(f2));
            view.setTag(-3, Float.valueOf(view.getAlpha()));
            view.setClickable(true);
            view.setOnTouchListener(g.a());
        }
    }

    public static void d(View view, float f2) {
        if (view != null) {
            view.setTag(-1, Float.valueOf(f2));
            view.setClickable(true);
            view.setOnTouchListener(g.a());
        }
    }

    public static void a(View[] viewArr, float[] fArr) {
        if (!(viewArr == null || viewArr.length == 0)) {
            for (int i2 = 0; i2 < viewArr.length; i2++) {
                if (fArr == null || i2 >= fArr.length) {
                    c(viewArr[i2], e);
                } else {
                    c(viewArr[i2], fArr[i2]);
                }
            }
        }
    }

    public static void b(View[] viewArr, float[] fArr) {
        if (!(viewArr == null || viewArr.length == 0)) {
            for (int i2 = 0; i2 < viewArr.length; i2++) {
                if (fArr == null || i2 >= fArr.length) {
                    d(viewArr[i2], f3612b);
                } else {
                    d(viewArr[i2], fArr[i2]);
                }
            }
        }
    }

    public static void a(View view) {
        a(view, 0.9f);
    }

    public static void b(View view) {
        b(view, 0.9f);
    }

    public static void a(View view, float f2) {
        a(view, 4, f2);
    }

    public static void b(View view, float f2) {
        a(view, 5, f2);
    }

    private static void a(View view, int i2, float f2) {
        if (view != null) {
            Drawable background = view.getBackground();
            int i3 = -i2;
            Object tag = view.getTag(i3);
            if (tag instanceof Drawable) {
                ViewCompat.a(view, (Drawable) tag);
                return;
            }
            Drawable a2 = a(background, i2, f2);
            ViewCompat.a(view, a2);
            view.setTag(i3, a2);
        }
    }

    private static Drawable b(Drawable drawable, float f2) {
        d dVar = new d(drawable);
        dVar.setColorFilter(a(f2));
        return dVar;
    }

    public static void b(View view, View.OnClickListener onClickListener) {
        b(new View[]{view}, onClickListener);
    }

    public static void b(View view, @IntRange(from = 0) long j2, View.OnClickListener onClickListener) {
        b(new View[]{view}, j2, onClickListener);
    }

    public static void b(View[] viewArr, View.OnClickListener onClickListener) {
        b(viewArr, 1000L, onClickListener);
    }

    public static void b(View[] viewArr, @IntRange(from = 0) long j2, View.OnClickListener onClickListener) {
        a(viewArr, false, j2, onClickListener);
    }

    private static Drawable a(Drawable drawable, int i2, float f2) {
        if (drawable == null) {
            drawable = new ColorDrawable(0);
        }
        if (drawable.getConstantState() == null) {
            return drawable;
        }
        Drawable mutate = drawable.getConstantState().newDrawable().mutate();
        if (i2 == 4) {
            mutate = a(mutate, f2);
        } else if (i2 == 5) {
            mutate = b(mutate, f2);
        }
        Drawable a2 = a(drawable.getConstantState().newDrawable().mutate(), 0.5f);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, mutate);
        stateListDrawable.addState(new int[]{-16842910}, a2);
        stateListDrawable.addState(StateSet.WILD_CARD, drawable);
        return stateListDrawable;
    }

    private static Drawable a(Drawable drawable, float f2) {
        d dVar = new d(drawable);
        dVar.setAlpha((int) (f2 * 255.0f));
        return dVar;
    }

    private static ColorMatrixColorFilter a(float f2) {
        return new ColorMatrixColorFilter(new ColorMatrix(new float[]{f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.0f, 0.0f}));
    }

    public static void a(View view, View.OnClickListener onClickListener) {
        a(new View[]{view}, onClickListener);
    }

    public static void a(View view, @IntRange(from = 0) long j2, View.OnClickListener onClickListener) {
        a(new View[]{view}, j2, onClickListener);
    }

    public static void a(View[] viewArr, View.OnClickListener onClickListener) {
        a(viewArr, 1000L, onClickListener);
    }

    public static void a(View[] viewArr, @IntRange(from = 0) long j2, View.OnClickListener onClickListener) {
        a(viewArr, true, j2, onClickListener);
    }

    private static void a(View[] viewArr, boolean z, @IntRange(from = 0) long j2, View.OnClickListener onClickListener) {
        if (!(viewArr == null || viewArr.length == 0 || onClickListener == null)) {
            for (View view : viewArr) {
                if (view != null) {
                    view.setOnClickListener(new a(z, j2, onClickListener));
                }
            }
        }
    }

    public static void a(@NonNull View view, int i2) {
        if (view != null) {
            a(view, i2, i2, i2, i2);
            return;
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(@NonNull View view, int i2, int i3, int i4, int i5) {
        if (view != null) {
            View view2 = (View) view.getParent();
            if (view2 == null) {
                Log.e("ClickUtils", "expandClickArea must have parent view.");
            } else {
                view2.post(new b(view, i2, i5, i3, i4, view2));
            }
        } else {
            throw new NullPointerException("Argument 'view' of type View (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(CharSequence charSequence) {
        a(charSequence, 2000L, c.f3615a);
    }

    public static void a(@NonNull CharSequence charSequence, long j2, @NonNull c cVar) {
        if (charSequence == null) {
            throw new NullPointerException("Argument 'tip' of type CharSequence (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (cVar != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - l) < j2) {
                m++;
                if (m == 2) {
                    i1.u();
                    cVar.dismiss();
                    l = 0L;
                    return;
                }
                return;
            }
            m = 1;
            cVar.a(charSequence, j2);
            l = elapsedRealtime;
        } else {
            throw new NullPointerException("Argument 'listener' of type Back2HomeFriendlyListener (#2 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }
}
