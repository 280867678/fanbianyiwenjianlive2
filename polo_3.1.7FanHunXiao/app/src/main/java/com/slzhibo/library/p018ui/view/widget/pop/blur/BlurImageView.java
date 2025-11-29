package com.slzhibo.library.p018ui.view.widget.pop.blur;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import com.slzhibo.library.p018ui.view.widget.pop.util.log.PopupLog;
import java.util.concurrent.atomic.AtomicBoolean;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p425b.BlurHelper;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p425b.PopupBlurOption;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p425b.p426d.ThreadPoolManager;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView */
/* loaded from: classes2.dex */
public class BlurImageView extends ImageView {

    /* renamed from: b */
    public volatile boolean f9134b;

    /* renamed from: c */
    public PopupBlurOption f9135c;

    /* renamed from: d */
    public AtomicBoolean f9136d;

    /* renamed from: e */
    public volatile boolean f9137e;

    /* renamed from: f */
    public long f9138f;

    /* renamed from: g */
    public C2962h f9139g;

    /* renamed from: h */
    public C2962h f9140h;

    /* renamed from: i */
    public boolean f9141i;

    /* renamed from: j */
    public int f9142j;

    /* renamed from: k */
    public int f9143k;

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView$a */
    /* loaded from: classes2.dex */
    public class RunnableC2955a implements Runnable {
        public RunnableC2955a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BlurImageView blurImageView = BlurImageView.this;
            blurImageView.m13503b(blurImageView.f9138f);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView$b */
    /* loaded from: classes2.dex */
    public class C2956b extends AnimatorListenerAdapter {
        public C2956b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BlurImageView.this.f9137e = false;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView$c */
    /* loaded from: classes2.dex */
    public class C2957c implements ValueAnimator.AnimatorUpdateListener {
        public C2957c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BlurImageView.this.setImageAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView$d */
    /* loaded from: classes2.dex */
    public class C2958d extends AnimatorListenerAdapter {
        public C2958d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BlurImageView.this.f9137e = false;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView$e */
    /* loaded from: classes2.dex */
    public class C2959e implements ValueAnimator.AnimatorUpdateListener {
        public C2959e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BlurImageView.this.setImageAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView$f */
    /* loaded from: classes2.dex */
    public class RunnableC2960f implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Bitmap f9149b;

        /* renamed from: c */
        public final /* synthetic */ boolean f9150c;

        public RunnableC2960f(Bitmap bitmap, boolean z) {
            this.f9149b = bitmap;
            this.f9150c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            BlurImageView.this.m13512a(this.f9149b, this.f9150c);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView$g */
    /* loaded from: classes2.dex */
    public class RunnableC2961g implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Bitmap f9152b;

        /* renamed from: c */
        public final /* synthetic */ boolean f9153c;

        public RunnableC2961g(Bitmap bitmap, boolean z) {
            this.f9152b = bitmap;
            this.f9153c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            BlurImageView.this.m13512a(this.f9152b, this.f9153c);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView$h */
    /* loaded from: classes2.dex */
    public class C2962h {

        /* renamed from: a */
        public Runnable f9155a;

        /* renamed from: b */
        public final long f9156b = System.currentTimeMillis();

        public C2962h(Runnable runnable, long j) {
            this.f9155a = runnable;
        }

        /* renamed from: a */
        public void m13492a() {
            Runnable runnable = this.f9155a;
            if (runnable != null) {
                BlurImageView.this.removeCallbacks(runnable);
            }
            this.f9155a = null;
        }

        /* renamed from: b */
        public void m13491b() {
            Runnable runnable = this.f9155a;
            if (runnable != null) {
                BlurImageView.this.post(runnable);
            }
        }

        /* renamed from: c */
        public boolean m13490c() {
            return System.currentTimeMillis() - this.f9156b > 1000;
        }

        /* renamed from: d */
        public void m13489d() {
            if (m13490c()) {
                PopupLog.m13478b("BlurImageView", "模糊超时");
                m13492a();
                return;
            }
            Runnable runnable = this.f9155a;
            if (runnable != null) {
                BlurImageView.this.post(runnable);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView$i */
    /* loaded from: classes2.dex */
    public class RunnableC2963i implements Runnable {

        /* renamed from: b */
        public int f9158b;

        /* renamed from: c */
        public int f9159c;

        /* renamed from: d */
        public Bitmap f9160d;

        public RunnableC2963i(View view) {
            this.f9158b = view.getWidth();
            this.f9159c = view.getHeight();
            this.f9160d = BlurHelper.m1717a(view, BlurImageView.this.f9135c.m1705d(), BlurImageView.this.f9135c.m1700i(), BlurImageView.this.f9142j, BlurImageView.this.f9143k);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BlurImageView.this.f9134b || BlurImageView.this.f9135c == null) {
                PopupLog.m13478b("BlurImageView", "放弃模糊，可能是已经移除了布局");
                return;
            }
            PopupLog.m13476c("BlurImageView", "子线程模糊执行");
            BlurImageView blurImageView = BlurImageView.this;
            blurImageView.m13502b(BlurHelper.m1720a(blurImageView.getContext(), this.f9160d, this.f9158b, this.f9159c, BlurImageView.this.f9135c.m1704e()), false);
        }
    }

    public BlurImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9141i = true;
        C2962h hVar = this.f9140h;
        if (hVar != null) {
            hVar.m13491b();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f9134b = true;
    }

    public BlurImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public final void m13498c(long j) {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        ofInt.setDuration(j);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addListener(new C2956b());
        ofInt.addUpdateListener(new C2957c());
        ofInt.start();
    }

    /* renamed from: d */
    public void m13496d() {
        PopupBlurOption cVar = this.f9135c;
        if (cVar != null) {
            m13506a(cVar, true);
        }
    }

    public BlurImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9134b = false;
        this.f9136d = new AtomicBoolean(false);
        this.f9137e = false;
        this.f9141i = false;
        m13505b();
    }

    /* renamed from: b */
    public final void m13505b() {
        setFocusable(false);
        setFocusableInTouchMode(false);
        setScaleType(ImageView.ScaleType.MATRIX);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(null);
        } else {
            setBackgroundDrawable(null);
        }
    }

    /* renamed from: a */
    public BlurImageView m13514a(int i) {
        this.f9142j = i;
        return this;
    }

    /* renamed from: d */
    public final void m13495d(long j) {
        ValueAnimator ofInt = ValueAnimator.ofInt(255, 0);
        ofInt.setDuration(j);
        ofInt.setInterpolator(new AccelerateInterpolator());
        ofInt.addListener(new C2958d());
        ofInt.addUpdateListener(new C2959e());
        ofInt.start();
    }

    /* renamed from: a */
    public void m13507a(PopupBlurOption cVar) {
        m13506a(cVar, false);
    }

    /* renamed from: a */
    public final void m13506a(PopupBlurOption cVar, boolean z) {
        if (cVar != null) {
            this.f9135c = cVar;
            View f = cVar.m1703f();
            if (f == null) {
                PopupLog.m13478b("BlurImageView", "模糊锚点View为空，放弃模糊操作...");
                m13515a();
            } else if (!cVar.m1701h() || z) {
                try {
                    PopupLog.m13476c("BlurImageView", "主线程blur");
                    if (!BlurHelper.m1722a()) {
                        PopupLog.m13478b("BlurImageView", "不支持脚本模糊。。。最低支持api 17(Android 4.2.2)，将采用fastblur");
                    }
                    m13502b(BlurHelper.m1719a(getContext(), f, cVar.m1705d(), cVar.m1704e(), cVar.m1700i(), this.f9142j, this.f9143k), z);
                } catch (Exception e) {
                    PopupLog.m13478b("BlurImageView", "模糊异常", e);
                    e.printStackTrace();
                    m13515a();
                }
            } else {
                PopupLog.m13476c("BlurImageView", "子线程blur");
                m13511a(f);
            }
        }
    }

    /* renamed from: c */
    public final boolean m13499c() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    /* renamed from: b */
    public BlurImageView m13504b(int i) {
        this.f9143k = i;
        return this;
    }

    /* renamed from: b */
    public void m13503b(long j) {
        this.f9138f = j;
        if (this.f9136d.get()) {
            C2962h hVar = this.f9139g;
            if (hVar != null) {
                hVar.m13492a();
                this.f9139g = null;
            }
            if (!this.f9137e) {
                PopupLog.m13476c("BlurImageView", "开始模糊alpha动画");
                this.f9137e = true;
                if (j > 0) {
                    m13498c(j);
                } else if (j == -2) {
                    PopupBlurOption cVar = this.f9135c;
                    m13498c(cVar == null ? 500L : cVar.m1708b());
                } else {
                    setImageAlpha(255);
                }
            }
        } else if (this.f9139g == null) {
            this.f9139g = new C2962h(new RunnableC2955a(), 0L);
            PopupLog.m13478b("BlurImageView", "缓存模糊动画，等待模糊完成");
        }
    }

    /* renamed from: a */
    public void m13513a(long j) {
        this.f9137e = false;
        PopupLog.m13476c("BlurImageView", "dismiss模糊imageview alpha动画");
        if (j > 0) {
            m13495d(j);
        } else if (j == -2) {
            PopupBlurOption cVar = this.f9135c;
            m13495d(cVar == null ? 500L : cVar.m1706c());
        } else {
            setImageAlpha(0);
        }
    }

    /* renamed from: b */
    public final void m13502b(Bitmap bitmap, boolean z) {
        if (m13499c()) {
            m13512a(bitmap, z);
        } else if (!this.f9141i) {
            this.f9140h = new C2962h(new RunnableC2960f(bitmap, z), 0L);
        } else {
            post(new RunnableC2961g(bitmap, z));
        }
    }

    /* renamed from: a */
    public final void m13511a(View view) {
        ThreadPoolManager.m1699a(new RunnableC2963i(view));
    }

    /* renamed from: a */
    public final void m13512a(Bitmap bitmap, boolean z) {
        if (bitmap != null) {
            PopupLog.m13485a((Object) ("bitmap: 【" + bitmap.getWidth() + "," + bitmap.getHeight() + "】"));
        }
        setImageAlpha(z ? 255 : 0);
        setImageBitmap(bitmap);
        PopupBlurOption cVar = this.f9135c;
        if (cVar != null && !cVar.m1700i()) {
            View f = cVar.m1703f();
            if (f != null) {
                Rect rect = new Rect();
                f.getGlobalVisibleRect(rect);
                Matrix imageMatrix = getImageMatrix();
                imageMatrix.setTranslate(rect.left, rect.top);
                setImageMatrix(imageMatrix);
            } else {
                return;
            }
        }
        this.f9136d.compareAndSet(false, true);
        PopupLog.m13476c("BlurImageView", "设置成功：" + this.f9136d.get());
        if (this.f9139g != null) {
            PopupLog.m13476c("BlurImageView", "恢复缓存动画");
            this.f9139g.m13489d();
        }
        C2962h hVar = this.f9140h;
        if (hVar != null) {
            hVar.m13492a();
            this.f9140h = null;
        }
    }

    /* renamed from: a */
    public void m13515a() {
        setImageBitmap(null);
        this.f9134b = true;
        if (this.f9135c != null) {
            this.f9135c = null;
        }
        C2962h hVar = this.f9139g;
        if (hVar != null) {
            hVar.m13492a();
            this.f9139g = null;
        }
        this.f9136d.set(false);
        this.f9137e = false;
        this.f9138f = 0L;
    }
}
