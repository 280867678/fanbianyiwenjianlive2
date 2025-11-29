package razerdp.blur;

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
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import razerdp.blur.p606a.C21683a;
import razerdp.util.log.PopupLog;

/* loaded from: classes.dex */
public class BlurImageView extends ImageView {

    /* renamed from: a */
    private static final String f67311a = "BlurImageView";

    /* renamed from: b */
    private volatile boolean f67312b;

    /* renamed from: c */
    private WeakReference<C21685c> f67313c;

    /* renamed from: d */
    private AtomicBoolean f67314d;

    /* renamed from: e */
    private volatile boolean f67315e;

    /* renamed from: f */
    private long f67316f;

    /* renamed from: g */
    private C21679a f67317g;

    /* renamed from: h */
    private C21679a f67318h;

    /* renamed from: i */
    private boolean f67319i;

    public BlurImageView(Context context) {
        this(context, null);
    }

    public BlurImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BlurImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f67312b = false;
        this.f67314d = new AtomicBoolean(false);
        this.f67315e = false;
        this.f67319i = false;
        m531c();
    }

    /* renamed from: c */
    private void m531c() {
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
    public void m538a(C21685c cVar) {
        m537a(cVar, false);
    }

    /* renamed from: a */
    private void m537a(C21685c cVar, boolean z) {
        if (cVar != null) {
            this.f67313c = new WeakReference<>(cVar);
            View a = cVar.m507a();
            if (a == null) {
                PopupLog.m434c(f67311a, "模糊锚点View为空，放弃模糊操作...");
                m536b();
            } else if (!cVar.m495f() || z) {
                try {
                    PopupLog.m444a(f67311a, "主线程blur");
                    if (!C21681a.m522a()) {
                        PopupLog.m434c(f67311a, "不支持脚本模糊。。。最低支持api 17(Android 4.2.2)，将采用fastblur");
                    }
                    m543a(C21681a.m517a(getContext(), a, cVar.m498c(), cVar.m502b(), cVar.m494g()), z);
                } catch (Exception e) {
                    PopupLog.m434c(f67311a, "模糊异常", e);
                    e.printStackTrace();
                    m536b();
                }
            } else {
                PopupLog.m444a(f67311a, "子线程blur");
                m542a(a);
            }
        }
    }

    C21685c getOption() {
        WeakReference<C21685c> weakReference = this.f67313c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f67312b = true;
    }

    /* renamed from: a */
    public void m545a() {
        if (getOption() != null) {
            m537a(getOption(), true);
        }
    }

    /* renamed from: a */
    public void m544a(long j) {
        this.f67316f = j;
        if (this.f67314d.get()) {
            C21679a aVar = this.f67317g;
            if (aVar != null) {
                aVar.m523d();
                this.f67317g = null;
            }
            if (!this.f67315e) {
                PopupLog.m444a(f67311a, "开始模糊alpha动画");
                this.f67315e = true;
                if (j > 0) {
                    m530c(j);
                } else if (j == -2) {
                    m530c(getOption() == null ? 500L : getOption().m497d());
                } else {
                    setImageAlpha(255);
                }
            }
        } else if (this.f67317g == null) {
            this.f67317g = new C21679a(new Runnable() { // from class: razerdp.blur.BlurImageView.1
                @Override // java.lang.Runnable
                public void run() {
                    BlurImageView blurImageView = BlurImageView.this;
                    blurImageView.m544a(blurImageView.f67316f);
                }
            }, 0L);
            PopupLog.m434c(f67311a, "缓存模糊动画，等待模糊完成");
        }
    }

    /* renamed from: c */
    private void m530c(long j) {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        ofInt.setDuration(j);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: razerdp.blur.BlurImageView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BlurImageView.this.f67315e = false;
            }
        });
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: razerdp.blur.BlurImageView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BlurImageView.this.setImageAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofInt.start();
    }

    /* renamed from: b */
    public void m535b(long j) {
        this.f67315e = false;
        PopupLog.m444a(f67311a, "dismiss模糊imageview alpha动画");
        if (j > 0) {
            m528d(j);
        } else if (j == -2) {
            m528d(getOption() == null ? 500L : getOption().m496e());
        } else {
            setImageAlpha(0);
        }
    }

    /* renamed from: d */
    private void m528d(long j) {
        ValueAnimator ofInt = ValueAnimator.ofInt(255, 0);
        ofInt.setDuration(j);
        ofInt.setInterpolator(new AccelerateInterpolator());
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: razerdp.blur.BlurImageView.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BlurImageView.this.f67315e = false;
            }
        });
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: razerdp.blur.BlurImageView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BlurImageView.this.setImageAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofInt.start();
    }

    /* renamed from: a */
    private void m542a(View view) {
        C21683a.m509a(new RunnableC21680b(view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m543a(final Bitmap bitmap, final boolean z) {
        if (m529d()) {
            m534b(bitmap, z);
        } else if (!this.f67319i) {
            this.f67318h = new C21679a(new Runnable() { // from class: razerdp.blur.BlurImageView.6
                @Override // java.lang.Runnable
                public void run() {
                    BlurImageView.this.m534b(bitmap, z);
                }
            }, 0L);
        } else {
            post(new Runnable() { // from class: razerdp.blur.BlurImageView.7
                @Override // java.lang.Runnable
                public void run() {
                    BlurImageView.this.m534b(bitmap, z);
                }
            });
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f67319i = true;
        C21679a aVar = this.f67318h;
        if (aVar != null) {
            aVar.m525b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m534b(Bitmap bitmap, boolean z) {
        if (bitmap != null) {
            PopupLog.m446a((Object) ("bitmap: 【" + bitmap.getWidth() + C16737c.f52602r + bitmap.getHeight() + "】"));
        }
        setImageAlpha(z ? 255 : 0);
        setImageBitmap(bitmap);
        C21685c option = getOption();
        if (option != null && !option.m494g()) {
            View a = option.m507a();
            if (a != null) {
                Rect rect = new Rect();
                a.getGlobalVisibleRect(rect);
                Matrix imageMatrix = getImageMatrix();
                imageMatrix.setTranslate(rect.left, rect.top);
                setImageMatrix(imageMatrix);
            } else {
                return;
            }
        }
        this.f67314d.compareAndSet(false, true);
        PopupLog.m444a(f67311a, "设置成功：" + this.f67314d.get());
        if (this.f67317g != null) {
            PopupLog.m444a(f67311a, "恢复缓存动画");
            this.f67317g.m527a();
        }
        C21679a aVar = this.f67318h;
        if (aVar != null) {
            aVar.m523d();
            this.f67318h = null;
        }
    }

    /* renamed from: d */
    private boolean m529d() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    /* renamed from: b */
    public void m536b() {
        setImageBitmap(null);
        this.f67312b = true;
        WeakReference<C21685c> weakReference = this.f67313c;
        if (weakReference != null) {
            weakReference.clear();
            this.f67313c = null;
        }
        C21679a aVar = this.f67317g;
        if (aVar != null) {
            aVar.m523d();
            this.f67317g = null;
        }
        this.f67314d.set(false);
        this.f67315e = false;
        this.f67316f = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: razerdp.blur.BlurImageView$b */
    /* loaded from: classes.dex */
    public class RunnableC21680b implements Runnable {

        /* renamed from: b */
        private int f67337b;

        /* renamed from: c */
        private int f67338c;

        /* renamed from: d */
        private Bitmap f67339d;

        RunnableC21680b(View view) {
            this.f67337b = view.getWidth();
            this.f67338c = view.getHeight();
            this.f67339d = C21681a.m515a(view, BlurImageView.this.getOption().m498c(), BlurImageView.this.getOption().m494g());
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BlurImageView.this.f67312b || BlurImageView.this.getOption() == null) {
                PopupLog.m434c(BlurImageView.f67311a, "放弃模糊，可能是已经移除了布局");
                return;
            }
            PopupLog.m444a(BlurImageView.f67311a, "子线程模糊执行");
            BlurImageView blurImageView = BlurImageView.this;
            blurImageView.m543a(C21681a.m519a(blurImageView.getContext(), this.f67339d, this.f67337b, this.f67338c, BlurImageView.this.getOption().m502b()), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: razerdp.blur.BlurImageView$a */
    /* loaded from: classes.dex */
    public class C21679a {

        /* renamed from: e */
        private static final long f67331e = 1000;

        /* renamed from: a */
        Runnable f67332a;

        /* renamed from: b */
        long f67333b;

        /* renamed from: c */
        final long f67334c = System.currentTimeMillis();

        C21679a(Runnable runnable, long j) {
            this.f67332a = runnable;
            this.f67333b = j;
        }

        /* renamed from: a */
        void m527a() {
            if (m524c()) {
                PopupLog.m434c(BlurImageView.f67311a, "模糊超时");
                m523d();
                return;
            }
            Runnable runnable = this.f67332a;
            if (runnable != null) {
                BlurImageView.this.post(runnable);
            }
        }

        /* renamed from: b */
        void m525b() {
            Runnable runnable = this.f67332a;
            if (runnable != null) {
                BlurImageView.this.post(runnable);
            }
        }

        /* renamed from: c */
        boolean m524c() {
            return System.currentTimeMillis() - this.f67334c > 1000;
        }

        /* renamed from: d */
        public void m523d() {
            Runnable runnable = this.f67332a;
            if (runnable != null) {
                BlurImageView.this.removeCallbacks(runnable);
            }
            this.f67332a = null;
            this.f67333b = 0L;
        }

        /* renamed from: a */
        public boolean m526a(Runnable runnable) {
            Runnable runnable2;
            return (runnable == null && this.f67332a == null) || ((runnable2 = this.f67332a) != null && runnable2.equals(runnable));
        }
    }
}
