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
import android.util.Log;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.blankj.utilcode.util.ShadowUtils;

/* renamed from: com.blankj.utilcode.util.n */
/* loaded from: classes.dex */
public class ClickUtils {

    /* renamed from: a */
    private static final int f12860a = -1;

    /* renamed from: b */
    private static final float f12861b = -0.06f;

    /* renamed from: c */
    private static final int f12862c = -2;

    /* renamed from: d */
    private static final int f12863d = -3;

    /* renamed from: e */
    private static final float f12864e = 0.8f;

    /* renamed from: f */
    private static final int f12865f = 4;

    /* renamed from: g */
    private static final float f12866g = 0.9f;

    /* renamed from: h */
    private static final int f12867h = 5;

    /* renamed from: i */
    private static final float f12868i = 0.9f;

    /* renamed from: j */
    private static final int f12869j = -7;

    /* renamed from: k */
    private static final long f12870k = 200;

    /* renamed from: l */
    private static final long f12871l = 2000;

    /* renamed from: m */
    private static long f12872m;

    /* renamed from: n */
    private static int f12873n;

    /* compiled from: ClickUtils.java */
    /* renamed from: com.blankj.utilcode.util.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC1996a {

        /* renamed from: a */
        public static final AbstractC1996a f12881a = new AbstractC1996a() { // from class: com.blankj.utilcode.util.n.a.1
            @Override // com.blankj.utilcode.util.ClickUtils.AbstractC1996a
            /* renamed from: a */
            public void mo29169a(CharSequence charSequence, long j) {
                UtilsBridge.m29929a(charSequence);
            }

            @Override // com.blankj.utilcode.util.ClickUtils.AbstractC1996a
            /* renamed from: a */
            public void mo29170a() {
                UtilsBridge.m29846v();
            }
        };

        /* renamed from: a */
        void mo29170a();

        /* renamed from: a */
        void mo29169a(CharSequence charSequence, long j);
    }

    private ClickUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m29186a(View... viewArr) {
        m29182a(viewArr, (float[]) null);
    }

    /* renamed from: a */
    public static void m29182a(View[] viewArr, float[] fArr) {
        if (!(viewArr == null || viewArr.length == 0)) {
            for (int i = 0; i < viewArr.length; i++) {
                if (fArr == null || i >= fArr.length) {
                    m29194a(viewArr[i], (float) f12861b);
                } else {
                    m29194a(viewArr[i], fArr[i]);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m29194a(View view, float f) {
        if (view != null) {
            view.setTag(-1, Float.valueOf(f));
            view.setClickable(true);
            view.setOnTouchListener(View$OnTouchListenerC2002e.m29161a());
        }
    }

    /* renamed from: b */
    public static void m29176b(View... viewArr) {
        m29173b(viewArr, (float[]) null);
    }

    /* renamed from: b */
    public static void m29173b(View[] viewArr, float[] fArr) {
        if (!(viewArr == null || viewArr.length == 0)) {
            for (int i = 0; i < viewArr.length; i++) {
                if (fArr == null || i >= fArr.length) {
                    m29179b(viewArr[i], (float) f12864e);
                } else {
                    m29179b(viewArr[i], fArr[i]);
                }
            }
        }
    }

    /* renamed from: b */
    public static void m29179b(View view, float f) {
        if (view != null) {
            view.setTag(-2, Float.valueOf(f));
            view.setTag(-3, Float.valueOf(view.getAlpha()));
            view.setClickable(true);
            view.setOnTouchListener(View$OnTouchListenerC2002e.m29161a());
        }
    }

    /* renamed from: a */
    public static void m29195a(View view) {
        m29172c(view, 0.9f);
    }

    /* renamed from: c */
    public static void m29172c(View view, float f) {
        m29192a(view, 4, f);
    }

    /* renamed from: b */
    public static void m29180b(View view) {
        m29171d(view, 0.9f);
    }

    /* renamed from: d */
    public static void m29171d(View view, float f) {
        m29192a(view, 5, f);
    }

    /* renamed from: a */
    private static void m29192a(View view, int i, float f) {
        if (view != null) {
            Drawable background = view.getBackground();
            int i2 = -i;
            Object tag = view.getTag(i2);
            if (tag instanceof Drawable) {
                ViewCompat.m39067a(view, (Drawable) tag);
                return;
            }
            Drawable a = m29196a(background, i, f);
            ViewCompat.m39067a(view, a);
            view.setTag(i2, a);
        }
    }

    /* renamed from: a */
    private static Drawable m29196a(Drawable drawable, int i, float f) {
        if (drawable == null) {
            drawable = new ColorDrawable(0);
        }
        if (drawable.getConstantState() == null) {
            return drawable;
        }
        Drawable mutate = drawable.getConstantState().newDrawable().mutate();
        if (i == 4) {
            mutate = m29197a(mutate, f);
        } else if (i == 5) {
            mutate = m29181b(mutate, f);
        }
        Drawable a = m29197a(drawable.getConstantState().newDrawable().mutate(), 0.5f);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, mutate);
        stateListDrawable.addState(new int[]{-16842910}, a);
        stateListDrawable.addState(StateSet.WILD_CARD, drawable);
        return stateListDrawable;
    }

    /* renamed from: a */
    private static Drawable m29197a(Drawable drawable, float f) {
        C1998b bVar = new C1998b(drawable);
        bVar.m29168a((int) (f * 255.0f));
        return bVar;
    }

    /* renamed from: b */
    private static Drawable m29181b(Drawable drawable, float f) {
        C1998b bVar = new C1998b(drawable);
        bVar.m29167a(m29198a(f));
        return bVar;
    }

    /* renamed from: a */
    private static ColorMatrixColorFilter m29198a(float f) {
        return new ColorMatrixColorFilter(new ColorMatrix(new float[]{f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.0f, 0.0f}));
    }

    /* renamed from: a */
    public static void m29189a(View view, View.OnClickListener onClickListener) {
        m29184a(new View[]{view}, onClickListener);
    }

    /* renamed from: a */
    public static void m29190a(View view, @IntRange(from = 0) long j, View.OnClickListener onClickListener) {
        m29185a(new View[]{view}, j, onClickListener);
    }

    /* renamed from: a */
    public static void m29184a(View[] viewArr, View.OnClickListener onClickListener) {
        m29185a(viewArr, (long) f12870k, onClickListener);
    }

    /* renamed from: a */
    public static void m29185a(View[] viewArr, @IntRange(from = 0) long j, View.OnClickListener onClickListener) {
        m29183a(viewArr, false, j, onClickListener);
    }

    /* renamed from: b */
    public static void m29177b(View view, View.OnClickListener onClickListener) {
        m29174b(new View[]{view}, onClickListener);
    }

    /* renamed from: b */
    public static void m29178b(View view, @IntRange(from = 0) long j, View.OnClickListener onClickListener) {
        m29175b(new View[]{view}, j, onClickListener);
    }

    /* renamed from: b */
    public static void m29174b(View[] viewArr, View.OnClickListener onClickListener) {
        m29175b(viewArr, (long) f12870k, onClickListener);
    }

    /* renamed from: b */
    public static void m29175b(View[] viewArr, @IntRange(from = 0) long j, View.OnClickListener onClickListener) {
        m29183a(viewArr, true, j, onClickListener);
    }

    /* renamed from: a */
    private static void m29183a(View[] viewArr, boolean z, @IntRange(from = 0) long j, final View.OnClickListener onClickListener) {
        if (!(viewArr == null || viewArr.length == 0 || onClickListener == null)) {
            for (View view : viewArr) {
                if (view != null) {
                    view.setOnClickListener(new AbstractView$OnClickListenerC1999c(z, j) { // from class: com.blankj.utilcode.util.n.1
                        @Override // com.blankj.utilcode.util.ClickUtils.AbstractView$OnClickListenerC1999c
                        /* renamed from: a */
                        public void mo29166a(View view2) {
                            onClickListener.onClick(view2);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: a */
    public static void m29193a(@NonNull View view, int i) {
        if (view != null) {
            m29191a(view, i, i, i, i);
            return;
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29191a(@NonNull final View view, final int i, final int i2, final int i3, final int i4) {
        if (view != null) {
            final View view2 = (View) view.getParent();
            if (view2 == null) {
                Log.e("ClickUtils", "expandClickArea must have parent view.");
            } else {
                view2.post(new Runnable() { // from class: com.blankj.utilcode.util.n.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Rect rect = new Rect();
                        view.getHitRect(rect);
                        rect.top -= i;
                        rect.bottom += i4;
                        rect.left -= i2;
                        rect.right += i3;
                        view2.setTouchDelegate(new TouchDelegate(rect, view));
                    }
                });
            }
        } else {
            throw new NullPointerException("Argument 'view' of type View (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29188a(CharSequence charSequence) {
        m29187a(charSequence, 2000L, AbstractC1996a.f12881a);
    }

    /* renamed from: a */
    public static void m29187a(@NonNull CharSequence charSequence, long j, @NonNull AbstractC1996a aVar) {
        if (charSequence == null) {
            throw new NullPointerException("Argument 'tip' of type CharSequence (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (aVar != null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - f12872m < j) {
                f12873n++;
                if (f12873n == 2) {
                    UtilsBridge.m29880f();
                    aVar.mo29170a();
                    f12872m = 0L;
                    return;
                }
                return;
            }
            f12873n = 1;
            aVar.mo29169a(charSequence, j);
            f12872m = currentTimeMillis;
        } else {
            throw new NullPointerException("Argument 'listener' of type Back2HomeFriendlyListener (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* compiled from: ClickUtils.java */
    /* renamed from: com.blankj.utilcode.util.n$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractView$OnClickListenerC1999c implements View.OnClickListener {

        /* renamed from: a */
        private static boolean f12884a = true;

        /* renamed from: b */
        private static final Runnable f12885b = new Runnable() { // from class: com.blankj.utilcode.util.n.c.1
            @Override // java.lang.Runnable
            public void run() {
                boolean unused = AbstractView$OnClickListenerC1999c.f12884a = true;
            }
        };

        /* renamed from: c */
        private long f12886c;

        /* renamed from: d */
        private boolean f12887d;

        /* renamed from: a */
        public abstract void mo29166a(View view);

        /* renamed from: a */
        private static boolean m29165a(@NonNull View view, long j) {
            if (view != null) {
                long currentTimeMillis = System.currentTimeMillis();
                Object tag = view.getTag(ClickUtils.f12869j);
                if (!(tag instanceof Long)) {
                    view.setTag(ClickUtils.f12869j, Long.valueOf(currentTimeMillis));
                    return true;
                }
                long longValue = currentTimeMillis - ((Long) tag).longValue();
                if (longValue < 0) {
                    view.setTag(ClickUtils.f12869j, Long.valueOf(currentTimeMillis));
                    return false;
                } else if (longValue <= j) {
                    return false;
                } else {
                    view.setTag(ClickUtils.f12869j, Long.valueOf(currentTimeMillis));
                    return true;
                }
            } else {
                throw new NullPointerException("Argument 'view' of type View (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }

        public AbstractView$OnClickListenerC1999c() {
            this(true, ClickUtils.f12870k);
        }

        public AbstractView$OnClickListenerC1999c(boolean z) {
            this(z, ClickUtils.f12870k);
        }

        public AbstractView$OnClickListenerC1999c(long j) {
            this(true, j);
        }

        public AbstractView$OnClickListenerC1999c(boolean z, long j) {
            this.f12887d = z;
            this.f12886c = j;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.f12887d) {
                if (f12884a) {
                    f12884a = false;
                    view.postDelayed(f12885b, this.f12886c);
                    mo29166a(view);
                }
            } else if (m29165a(view, this.f12886c)) {
                mo29166a(view);
            }
        }
    }

    /* compiled from: ClickUtils.java */
    /* renamed from: com.blankj.utilcode.util.n$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractView$OnClickListenerC2001d implements View.OnClickListener {

        /* renamed from: a */
        private static final long f12888a = 666;

        /* renamed from: b */
        private final int f12889b;

        /* renamed from: c */
        private final long f12890c;

        /* renamed from: d */
        private long f12891d;

        /* renamed from: e */
        private int f12892e;

        /* renamed from: a */
        public abstract void m29163a(View view);

        /* renamed from: a */
        public abstract void m29162a(View view, int i);

        public AbstractView$OnClickListenerC2001d(int i) {
            this(i, f12888a);
        }

        public AbstractView$OnClickListenerC2001d(int i, long j) {
            this.f12889b = i;
            this.f12890c = j;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f12889b <= 1) {
                m29163a(view);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f12891d < this.f12890c) {
                this.f12892e++;
                int i = this.f12892e;
                int i2 = this.f12889b;
                if (i == i2) {
                    m29163a(view);
                } else if (i < i2) {
                    m29162a(view, i);
                } else {
                    this.f12892e = 1;
                    m29162a(view, this.f12892e);
                }
            } else {
                this.f12892e = 1;
                m29162a(view, this.f12892e);
            }
            this.f12891d = currentTimeMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ClickUtils.java */
    /* renamed from: com.blankj.utilcode.util.n$e */
    /* loaded from: classes.dex */
    public static class View$OnTouchListenerC2002e implements View.OnTouchListener {
        /* renamed from: a */
        public static View$OnTouchListenerC2002e m29161a() {
            return C2003a.f12893a;
        }

        private View$OnTouchListenerC2002e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                m29160a(view, true);
                m29159b(view, true);
            } else if (action == 1 || action == 3) {
                m29160a(view, false);
                m29159b(view, false);
            }
            return false;
        }

        /* renamed from: a */
        private void m29160a(View view, boolean z) {
            Object tag = view.getTag(-1);
            if (tag instanceof Float) {
                float f = 1.0f;
                if (z) {
                    f = 1.0f + ((Float) tag).floatValue();
                }
                view.animate().scaleX(f).scaleY(f).setDuration(ClickUtils.f12870k).start();
            }
        }

        /* renamed from: b */
        private void m29159b(View view, boolean z) {
            Object tag = view.getTag(z ? -2 : -3);
            if (tag instanceof Float) {
                view.setAlpha(((Float) tag).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ClickUtils.java */
        /* renamed from: com.blankj.utilcode.util.n$e$a */
        /* loaded from: classes.dex */
        public static class C2003a {

            /* renamed from: a */
            private static final View$OnTouchListenerC2002e f12893a = new View$OnTouchListenerC2002e();

            private C2003a() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClickUtils.java */
    /* renamed from: com.blankj.utilcode.util.n$b */
    /* loaded from: classes.dex */
    public static class C1998b extends ShadowUtils.C1932b {

        /* renamed from: a */
        private BitmapDrawable f12882a = null;

        /* renamed from: b */
        private Paint f12883b;

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        public C1998b(Drawable drawable) {
            super(drawable);
            this.f12883b = null;
            if (drawable instanceof ColorDrawable) {
                this.f12883b = new Paint(5);
                this.f12883b.setColor(((ColorDrawable) drawable).getColor());
            }
        }

        /* renamed from: a */
        public void m29167a(ColorFilter colorFilter) {
            super.setColorFilter(colorFilter);
            Paint paint = this.f12883b;
            if (paint != null) {
                paint.setColorFilter(colorFilter);
            }
        }

        /* renamed from: a */
        public void m29168a(int i) {
            super.setAlpha(i);
            Paint paint = this.f12883b;
            if (paint != null) {
                paint.setColor(((ColorDrawable) mo30341a()).getColor());
            }
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f12882a == null) {
                Bitmap createBitmap = Bitmap.createBitmap(getBounds().width(), getBounds().height(), Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap);
                if (this.f12883b != null) {
                    canvas2.drawRect(getBounds(), this.f12883b);
                } else {
                    super.draw(canvas2);
                }
                this.f12882a = new BitmapDrawable(Resources.getSystem(), createBitmap);
                this.f12882a.setBounds(getBounds());
            }
            this.f12882a.draw(canvas);
        }
    }
}
