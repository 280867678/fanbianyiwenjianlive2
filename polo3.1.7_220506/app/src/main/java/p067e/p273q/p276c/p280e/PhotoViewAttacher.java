package p067e.p273q.p276c.p280e;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* renamed from: e.q.c.e.k */
/* loaded from: classes.dex */
public class PhotoViewAttacher implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* renamed from: P */
    public static float f17283P = 4.0f;

    /* renamed from: Q */
    public static float f17284Q = 2.5f;

    /* renamed from: R */
    public static float f17285R = 1.0f;

    /* renamed from: S */
    public static int f17286S = 200;

    /* renamed from: T */
    public static int f17287T = 1;

    /* renamed from: C */
    public float f17290C;

    /* renamed from: D */
    public boolean f17291D;

    /* renamed from: E */
    public boolean f17292E;

    /* renamed from: F */
    public boolean f17293F;

    /* renamed from: G */
    public boolean f17294G;

    /* renamed from: H */
    public boolean f17295H;

    /* renamed from: I */
    public boolean f17296I;

    /* renamed from: N */
    public float f17301N;

    /* renamed from: O */
    public float f17302O;

    /* renamed from: i */
    public ImageView f17310i;

    /* renamed from: j */
    public GestureDetector f17311j;

    /* renamed from: k */
    public CustomGestureDetector f17312k;

    /* renamed from: q */
    public OnMatrixChangedListener f17318q;

    /* renamed from: r */
    public OnPhotoTapListener f17319r;

    /* renamed from: s */
    public OnOutsidePhotoTapListener f17320s;

    /* renamed from: t */
    public OnViewTapListener f17321t;

    /* renamed from: u */
    public View.OnClickListener f17322u;

    /* renamed from: v */
    public View.OnLongClickListener f17323v;

    /* renamed from: w */
    public OnScaleChangedListener f17324w;

    /* renamed from: x */
    public OnSingleFlingListener f17325x;

    /* renamed from: y */
    public OnViewDragListener f17326y;

    /* renamed from: z */
    public RunnableC4752f f17327z;

    /* renamed from: b */
    public Interpolator f17303b = new AccelerateDecelerateInterpolator();

    /* renamed from: c */
    public int f17304c = f17286S;

    /* renamed from: d */
    public float f17305d = f17285R;

    /* renamed from: e */
    public float f17306e = f17284Q;

    /* renamed from: f */
    public float f17307f = f17283P;

    /* renamed from: g */
    public boolean f17308g = true;

    /* renamed from: h */
    public boolean f17309h = false;

    /* renamed from: l */
    public final Matrix f17313l = new Matrix();

    /* renamed from: m */
    public final Matrix f17314m = new Matrix();

    /* renamed from: n */
    public final Matrix f17315n = new Matrix();

    /* renamed from: o */
    public final RectF f17316o = new RectF();

    /* renamed from: p */
    public final float[] f17317p = new float[9];

    /* renamed from: A */
    public int f17288A = 2;

    /* renamed from: B */
    public int f17289B = 2;

    /* renamed from: J */
    public boolean f17297J = true;

    /* renamed from: K */
    public boolean f17298K = false;

    /* renamed from: L */
    public ImageView.ScaleType f17299L = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: M */
    public OnGestureListener f17300M = new C4747a();

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: e.q.c.e.k$a */
    /* loaded from: classes.dex */
    public class C4747a implements OnGestureListener {
        public C4747a() {
        }

        @Override // p067e.p273q.p276c.p280e.OnGestureListener
        public void onDrag(float f, float f2) {
            if (!PhotoViewAttacher.this.f17312k.m4861b()) {
                if (PhotoViewAttacher.this.f17326y != null) {
                    PhotoViewAttacher.this.f17326y.onDrag(f, f2);
                }
                PhotoViewAttacher.this.f17315n.postTranslate(f, f2);
                PhotoViewAttacher.this.m4842b();
                PhotoViewAttacher kVar = PhotoViewAttacher.this;
                kVar.f17291D = kVar.f17289B == 0 && PhotoViewAttacher.this.m4815j() != 1.0f;
                PhotoViewAttacher kVar2 = PhotoViewAttacher.this;
                kVar2.f17292E = kVar2.f17289B == 1 && PhotoViewAttacher.this.m4815j() != 1.0f;
                PhotoViewAttacher kVar3 = PhotoViewAttacher.this;
                kVar3.f17293F = kVar3.f17288A == 0 && PhotoViewAttacher.this.m4815j() != 1.0f;
                PhotoViewAttacher kVar4 = PhotoViewAttacher.this;
                kVar4.f17294G = kVar4.f17288A == 1 && PhotoViewAttacher.this.m4815j() != 1.0f;
                ViewParent parent = PhotoViewAttacher.this.f17310i.getParent();
                if (parent != null) {
                    if (!PhotoViewAttacher.this.f17308g || PhotoViewAttacher.this.f17312k.m4861b() || PhotoViewAttacher.this.f17309h) {
                        if (PhotoViewAttacher.this.f17288A != 2 || !PhotoViewAttacher.this.f17298K || !PhotoViewAttacher.this.f17296I) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        } else {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                    } else if ((PhotoViewAttacher.this.f17288A != 2 || PhotoViewAttacher.this.f17298K) && ((PhotoViewAttacher.this.f17288A != 0 || f < 0.0f || !PhotoViewAttacher.this.f17296I) && (PhotoViewAttacher.this.f17288A != 1 || f > -0.0f || !PhotoViewAttacher.this.f17296I))) {
                        if (PhotoViewAttacher.this.f17289B != 2 || !PhotoViewAttacher.this.f17295H) {
                            PhotoViewAttacher kVar5 = PhotoViewAttacher.this;
                            if (!kVar5.f17291D || f2 <= 0.0f || !kVar5.f17295H) {
                                PhotoViewAttacher kVar6 = PhotoViewAttacher.this;
                                if (!kVar6.f17292E || f2 >= 0.0f || !kVar6.f17295H) {
                                    if (!PhotoViewAttacher.this.f17298K) {
                                        return;
                                    }
                                    if ((PhotoViewAttacher.this.f17289B == 0 && f2 > 0.0f && PhotoViewAttacher.this.f17295H) || (PhotoViewAttacher.this.f17289B == 1 && f2 < 0.0f && PhotoViewAttacher.this.f17295H)) {
                                        parent.requestDisallowInterceptTouchEvent(false);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        parent.requestDisallowInterceptTouchEvent(false);
                    } else {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                }
            }
        }

        @Override // p067e.p273q.p276c.p280e.OnGestureListener
        public void onFling(float f, float f2, float f3, float f4) {
            PhotoViewAttacher kVar = PhotoViewAttacher.this;
            kVar.f17327z = new RunnableC4752f(kVar.f17310i.getContext());
            RunnableC4752f fVar = PhotoViewAttacher.this.f17327z;
            PhotoViewAttacher kVar2 = PhotoViewAttacher.this;
            int b = kVar2.m4839b(kVar2.f17310i);
            PhotoViewAttacher kVar3 = PhotoViewAttacher.this;
            fVar.m4794a(b, kVar3.m4847a(kVar3.f17310i), (int) f3, (int) f4);
            PhotoViewAttacher.this.f17310i.post(PhotoViewAttacher.this.f17327z);
        }

        @Override // p067e.p273q.p276c.p280e.OnGestureListener
        public void onScale(float f, float f2, float f3) {
            if (PhotoViewAttacher.this.m4815j() < PhotoViewAttacher.this.f17307f || f < 1.0f) {
                if (PhotoViewAttacher.this.f17324w != null) {
                    PhotoViewAttacher.this.f17324w.onScaleChange(f, f2, f3);
                }
                PhotoViewAttacher.this.f17315n.postScale(f, f, f2, f3);
                PhotoViewAttacher.this.m4842b();
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: e.q.c.e.k$b */
    /* loaded from: classes.dex */
    public class C4748b extends GestureDetector.SimpleOnGestureListener {
        public C4748b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (PhotoViewAttacher.this.f17325x == null || PhotoViewAttacher.this.m4815j() > PhotoViewAttacher.f17285R || motionEvent.getPointerCount() > PhotoViewAttacher.f17287T || motionEvent2.getPointerCount() > PhotoViewAttacher.f17287T) {
                return false;
            }
            return PhotoViewAttacher.this.f17325x.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (PhotoViewAttacher.this.f17323v != null) {
                PhotoViewAttacher.this.f17323v.onLongClick(PhotoViewAttacher.this.f17310i);
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: e.q.c.e.k$c */
    /* loaded from: classes.dex */
    public class GestureDetector$OnDoubleTapListenerC4749c implements GestureDetector.OnDoubleTapListener {
        public GestureDetector$OnDoubleTapListenerC4749c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float j = PhotoViewAttacher.this.m4815j();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (j < PhotoViewAttacher.this.m4819h()) {
                    PhotoViewAttacher.this.m4854a(PhotoViewAttacher.this.m4819h(), x, y, true);
                } else if (j < PhotoViewAttacher.this.m4819h() || j >= PhotoViewAttacher.this.m4821g()) {
                    PhotoViewAttacher.this.m4854a(PhotoViewAttacher.this.m4817i(), x, y, true);
                } else {
                    PhotoViewAttacher.this.m4854a(PhotoViewAttacher.this.m4821g(), x, y, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (PhotoViewAttacher.this.f17322u != null) {
                PhotoViewAttacher.this.f17322u.onClick(PhotoViewAttacher.this.f17310i);
            }
            RectF d = PhotoViewAttacher.this.m4831d();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (PhotoViewAttacher.this.f17321t != null) {
                PhotoViewAttacher.this.f17321t.onViewTap(PhotoViewAttacher.this.f17310i, x, y);
            }
            if (d == null) {
                return false;
            }
            if (d.contains(x, y)) {
                float width = (x - d.left) / d.width();
                float height = (y - d.top) / d.height();
                if (PhotoViewAttacher.this.f17319r == null) {
                    return true;
                }
                PhotoViewAttacher.this.f17319r.onPhotoTap(PhotoViewAttacher.this.f17310i, width, height);
                return true;
            } else if (PhotoViewAttacher.this.f17320s == null) {
                return false;
            } else {
                PhotoViewAttacher.this.f17320s.onOutsidePhotoTap(PhotoViewAttacher.this.f17310i);
                return false;
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: e.q.c.e.k$d */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4750d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17331a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f17331a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17331a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17331a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17331a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: e.q.c.e.k$e */
    /* loaded from: classes.dex */
    public class RunnableC4751e implements Runnable {

        /* renamed from: b */
        public final float f17332b;

        /* renamed from: c */
        public final float f17333c;

        /* renamed from: d */
        public final long f17334d = System.currentTimeMillis();

        /* renamed from: e */
        public final float f17335e;

        /* renamed from: f */
        public final float f17336f;

        public RunnableC4751e(float f, float f2, float f3, float f4) {
            this.f17332b = f3;
            this.f17333c = f4;
            this.f17335e = f;
            this.f17336f = f2;
        }

        /* renamed from: a */
        public final float m4796a() {
            return PhotoViewAttacher.this.f17303b.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f17334d)) * 1.0f) / PhotoViewAttacher.this.f17304c));
        }

        @Override // java.lang.Runnable
        public void run() {
            float a = m4796a();
            float f = this.f17335e;
            PhotoViewAttacher.this.f17300M.onScale((f + ((this.f17336f - f) * a)) / PhotoViewAttacher.this.m4815j(), this.f17332b, this.f17333c);
            if (a < 1.0f) {
                Compat.m4866a(PhotoViewAttacher.this.f17310i, this);
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: e.q.c.e.k$f */
    /* loaded from: classes.dex */
    public class RunnableC4752f implements Runnable {

        /* renamed from: b */
        public final OverScroller f17338b;

        /* renamed from: c */
        public int f17339c;

        /* renamed from: d */
        public int f17340d;

        public RunnableC4752f(Context context) {
            this.f17338b = new OverScroller(context);
        }

        /* renamed from: a */
        public void m4795a() {
            this.f17338b.forceFinished(true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f17338b.isFinished() && this.f17338b.computeScrollOffset()) {
                int currX = this.f17338b.getCurrX();
                int currY = this.f17338b.getCurrY();
                PhotoViewAttacher.this.f17315n.postTranslate(this.f17339c - currX, this.f17340d - currY);
                PhotoViewAttacher.this.m4842b();
                this.f17339c = currX;
                this.f17340d = currY;
                Compat.m4866a(PhotoViewAttacher.this.f17310i, this);
            }
        }

        /* renamed from: a */
        public void m4794a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF d = PhotoViewAttacher.this.m4831d();
            if (d != null) {
                int round = Math.round(-d.left);
                float f = i;
                if (f < d.width()) {
                    i5 = Math.round(d.width() - f);
                    i6 = 0;
                } else {
                    i6 = round;
                    i5 = i6;
                }
                int round2 = Math.round(-d.top);
                float f2 = i2;
                if (f2 < d.height()) {
                    i7 = Math.round(d.height() - f2);
                    i8 = 0;
                } else {
                    i8 = round2;
                    i7 = i8;
                }
                this.f17339c = round;
                this.f17340d = round2;
                if (round != i5 || round2 != i7) {
                    this.f17338b.fling(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }
    }

    public PhotoViewAttacher(ImageView imageView) {
        this.f17310i = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (!imageView.isInEditMode()) {
            this.f17290C = 0.0f;
            this.f17312k = new CustomGestureDetector(imageView.getContext(), this.f17300M);
            this.f17311j = new GestureDetector(imageView.getContext(), new C4748b());
            this.f17311j.setOnDoubleTapListener(new GestureDetector$OnDoubleTapListenerC4749c());
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            m4849a(this.f17310i.getDrawable());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
        if (r0 != 3) goto L_0x00e8;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0120  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        CustomGestureDetector bVar;
        boolean z;
        GestureDetector gestureDetector;
        RectF d;
        boolean z2 = false;
        if (!this.f17297J || !C4753l.m4790a((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float abs = Math.abs(motionEvent.getX() - this.f17301N);
                    float abs2 = Math.abs(motionEvent.getY() - this.f17302O);
                    if (this.f17298K) {
                        this.f17295H = abs2 > abs;
                        this.f17296I = abs > abs2 * 2.0f;
                    } else {
                        this.f17295H = ((double) m4815j()) != 1.0d && abs2 > abs;
                        this.f17296I = ((double) m4815j()) != 1.0d && abs > abs2 * 2.0f;
                    }
                }
            }
            this.f17291D = false;
            if (m4815j() < this.f17305d) {
                RectF d2 = m4831d();
                if (d2 != null) {
                    view.post(new RunnableC4751e(m4815j(), this.f17305d, d2.centerX(), d2.centerY()));
                    z = true;
                }
            } else if (m4815j() > this.f17307f && (d = m4831d()) != null) {
                view.post(new RunnableC4751e(m4815j(), this.f17307f, d.centerX(), d.centerY()));
                z = true;
            }
            bVar = this.f17312k;
            if (bVar == null) {
                boolean b = bVar.m4861b();
                boolean a = this.f17312k.m4864a();
                z = this.f17312k.m4859c(motionEvent);
                boolean z3 = !b && !this.f17312k.m4861b();
                boolean z4 = !a && !this.f17312k.m4864a();
                if (z3 && z4) {
                    z2 = true;
                }
                this.f17309h = z2;
            }
            gestureDetector = this.f17311j;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
        } else {
            this.f17301N = motionEvent.getX();
            this.f17302O = motionEvent.getY();
            ViewParent parent = view.getParent();
            m4857a();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
        z = false;
        bVar = this.f17312k;
        if (bVar == null) {
        }
        gestureDetector = this.f17311j;
        return gestureDetector == null ? z : z;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f17322u = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f17311j.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f17323v = onLongClickListener;
    }

    public void setOnMatrixChangeListener(OnMatrixChangedListener dVar) {
        this.f17318q = dVar;
    }

    public void setOnOutsidePhotoTapListener(OnOutsidePhotoTapListener eVar) {
        this.f17320s = eVar;
    }

    public void setOnPhotoTapListener(OnPhotoTapListener fVar) {
        this.f17319r = fVar;
    }

    public void setOnScaleChangeListener(OnScaleChangedListener gVar) {
        this.f17324w = gVar;
    }

    public void setOnSingleFlingListener(OnSingleFlingListener hVar) {
        this.f17325x = hVar;
    }

    public void setOnViewDragListener(OnViewDragListener iVar) {
        this.f17326y = iVar;
    }

    public void setOnViewTapListener(OnViewTapListener jVar) {
        this.f17321t = jVar;
    }

    /* renamed from: c */
    public boolean m4833c(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        } else if (this.f17310i.getDrawable() == null) {
            return false;
        } else {
            this.f17315n.set(matrix);
            m4842b();
            return true;
        }
    }

    /* renamed from: d */
    public RectF m4831d() {
        m4835c();
        return m4851a(m4827e());
    }

    /* renamed from: e */
    public void m4826e(float f) {
        this.f17315n.setRotate(f % 360.0f);
        m4842b();
    }

    /* renamed from: f */
    public void m4823f(float f) {
        m4853a(f, false);
    }

    /* renamed from: g */
    public float m4821g() {
        return this.f17307f;
    }

    /* renamed from: h */
    public float m4819h() {
        return this.f17306e;
    }

    /* renamed from: i */
    public float m4817i() {
        return this.f17305d;
    }

    /* renamed from: j */
    public float m4815j() {
        return (float) Math.sqrt(((float) Math.pow(m4850a(this.f17315n, 0), 2.0d)) + ((float) Math.pow(m4850a(this.f17315n, 3), 2.0d)));
    }

    /* renamed from: k */
    public ImageView.ScaleType m4813k() {
        return this.f17299L;
    }

    /* renamed from: l */
    public final void m4811l() {
        this.f17315n.reset();
        m4830d(this.f17290C);
        m4829d(m4827e());
        m4835c();
    }

    /* renamed from: m */
    public void m4809m() {
        if (this.f17297J) {
            m4849a(this.f17310i.getDrawable());
        } else {
            m4811l();
        }
    }

    /* renamed from: b */
    public void m4841b(float f) {
        C4753l.m4793a(this.f17305d, f, this.f17307f);
        this.f17306e = f;
    }

    /* renamed from: f */
    public Matrix m4824f() {
        return this.f17314m;
    }

    /* renamed from: a */
    public void m4843a(boolean z) {
        this.f17308g = z;
    }

    /* renamed from: d */
    public void m4830d(float f) {
        this.f17315n.postRotate(f % 360.0f);
        m4842b();
    }

    /* renamed from: e */
    public final Matrix m4827e() {
        this.f17314m.set(this.f17313l);
        this.f17314m.postConcat(this.f17315n);
        return this.f17314m;
    }

    /* renamed from: a */
    public void m4856a(float f) {
        C4753l.m4793a(this.f17305d, this.f17306e, f);
        this.f17307f = f;
    }

    /* renamed from: b */
    public void m4836b(boolean z) {
        this.f17297J = z;
        m4809m();
    }

    /* renamed from: c */
    public void m4834c(float f) {
        C4753l.m4793a(f, this.f17306e, this.f17307f);
        this.f17305d = f;
    }

    /* renamed from: d */
    public final void m4829d(Matrix matrix) {
        RectF a;
        this.f17310i.setImageMatrix(matrix);
        if (this.f17318q != null && (a = m4851a(matrix)) != null) {
            this.f17318q.onMatrixChanged(a);
        }
    }

    /* renamed from: a */
    public void m4855a(float f, float f2, float f3) {
        C4753l.m4793a(f, f2, f3);
        this.f17305d = f;
        this.f17306e = f2;
        this.f17307f = f3;
    }

    /* renamed from: b */
    public void m4840b(Matrix matrix) {
        matrix.set(this.f17315n);
    }

    /* renamed from: b */
    public final void m4842b() {
        if (m4835c()) {
            m4829d(m4827e());
        }
    }

    /* renamed from: c */
    public final boolean m4835c() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        RectF a = m4851a(m4827e());
        if (a == null) {
            return false;
        }
        float height = a.height();
        float width = a.width();
        float a2 = m4847a(this.f17310i);
        float f6 = 0.0f;
        if (height > a2 || a.top < 0.0f) {
            float f7 = a.top;
            if (f7 >= 0.0f) {
                this.f17289B = 0;
                f = -f7;
            } else {
                float f8 = a.bottom;
                if (f8 <= a2) {
                    this.f17289B = 1;
                    f = a2 - f8;
                } else {
                    this.f17289B = -1;
                    f = 0.0f;
                }
            }
        } else {
            int i = C4750d.f17331a[this.f17299L.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f4 = (a2 - height) / 2.0f;
                    f5 = a.top;
                } else {
                    f4 = a2 - height;
                    f5 = a.top;
                }
                f = f4 - f5;
            } else {
                f = -a.top;
            }
            this.f17289B = 2;
        }
        float b = m4839b(this.f17310i);
        if (width > b || a.left < 0.0f) {
            float f9 = a.left;
            if (f9 >= 0.0f) {
                this.f17288A = 0;
                f6 = -f9;
            } else {
                float f10 = a.right;
                if (f10 <= b) {
                    f6 = b - f10;
                    this.f17288A = 1;
                } else {
                    this.f17288A = -1;
                }
            }
        } else {
            int i2 = C4750d.f17331a[this.f17299L.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f2 = (b - width) / 2.0f;
                    f3 = a.left;
                } else {
                    f2 = b - width;
                    f3 = a.left;
                }
                f6 = f2 - f3;
            } else {
                f6 = -a.left;
            }
            this.f17288A = 2;
        }
        this.f17315n.postTranslate(f6, f);
        return true;
    }

    /* renamed from: b */
    public final int m4839b(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* renamed from: a */
    public void m4853a(float f, boolean z) {
        m4854a(f, this.f17310i.getRight() / 2, this.f17310i.getBottom() / 2, z);
    }

    /* renamed from: a */
    public void m4854a(float f, float f2, float f3, boolean z) {
        if (z) {
            this.f17310i.post(new RunnableC4751e(m4815j(), f, f2, f3));
            return;
        }
        this.f17315n.setScale(f, f, f2, f3);
        m4842b();
    }

    /* renamed from: a */
    public void m4848a(ImageView.ScaleType scaleType) {
        if (C4753l.m4791a(scaleType) && scaleType != this.f17299L) {
            this.f17299L = scaleType;
            m4809m();
        }
    }

    /* renamed from: a */
    public void m4852a(int i) {
        this.f17304c = i;
    }

    /* renamed from: a */
    public float m4850a(Matrix matrix, int i) {
        matrix.getValues(this.f17317p);
        return this.f17317p[i];
    }

    /* renamed from: a */
    public final RectF m4851a(Matrix matrix) {
        Drawable drawable = this.f17310i.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.f17316o.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f17316o);
        return this.f17316o;
    }

    /* renamed from: a */
    public final void m4849a(Drawable drawable) {
        if (drawable != null) {
            float b = m4839b(this.f17310i);
            float a = m4847a(this.f17310i);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f17313l.reset();
            float f = intrinsicWidth;
            float f2 = b / f;
            float f3 = intrinsicHeight;
            float f4 = a / f3;
            ImageView.ScaleType scaleType = this.f17299L;
            if (scaleType == ImageView.ScaleType.CENTER) {
                this.f17313l.postTranslate((b - f) / 2.0f, (a - f3) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                float max = Math.max(f2, f4);
                this.f17313l.postScale(max, max);
                this.f17313l.postTranslate((b - (f * max)) / 2.0f, (a - (f3 * max)) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float min = Math.min(1.0f, Math.min(f2, f4));
                this.f17313l.postScale(min, min);
                this.f17313l.postTranslate((b - (f * min)) / 2.0f, (a - (f3 * min)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                RectF rectF2 = new RectF(0.0f, 0.0f, b, a);
                if (((int) this.f17290C) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f3, f);
                }
                int i = C4750d.f17331a[this.f17299L.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.f17313l.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                    } else if (i == 3) {
                        this.f17313l.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    } else if (i == 4) {
                        this.f17313l.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                    }
                } else if (f3 <= a || (f3 * 1.0f) / f <= (a * 1.0f) / b) {
                    this.f17313l.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                } else {
                    this.f17298K = true;
                    this.f17313l.setRectToRect(rectF, new RectF(0.0f, 0.0f, b, f3 * f2), Matrix.ScaleToFit.START);
                }
            }
            m4811l();
        }
    }

    /* renamed from: a */
    public final int m4847a(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: a */
    public final void m4857a() {
        RunnableC4752f fVar = this.f17327z;
        if (fVar != null) {
            fVar.m4795a();
            this.f17327z = null;
        }
    }
}
