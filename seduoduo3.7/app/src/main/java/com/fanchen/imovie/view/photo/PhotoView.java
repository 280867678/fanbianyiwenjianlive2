package com.fanchen.imovie.view.photo;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.support.p004v4.media.session.MediaSessionCompat;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import android.widget.Scroller;
import com.fanchen.imovie.view.photo.RotateGestureDetector;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes.dex */
public class PhotoView extends ImageView {

    /* renamed from: A */
    public float f13098A;

    /* renamed from: B */
    public float f13099B;

    /* renamed from: C */
    public int f13100C;

    /* renamed from: D */
    public int f13101D;

    /* renamed from: E */
    public float f13102E;

    /* renamed from: F */
    public float f13103F;

    /* renamed from: G */
    public RectF f13104G;

    /* renamed from: H */
    public RectF f13105H;

    /* renamed from: I */
    public RectF f13106I;

    /* renamed from: J */
    public RectF f13107J;

    /* renamed from: K */
    public RectF f13108K;

    /* renamed from: L */
    public PointF f13109L;

    /* renamed from: M */
    public PointF f13110M;

    /* renamed from: N */
    public PointF f13111N;

    /* renamed from: O */
    public Transform f13112O;

    /* renamed from: P */
    public RectF f13113P;

    /* renamed from: Q */
    public ImageInfo f13114Q;

    /* renamed from: R */
    public long f13115R;

    /* renamed from: S */
    public Runnable f13116S;

    /* renamed from: T */
    public float[] f13117T;

    /* renamed from: U */
    public RotateGestureDetector.OnRotateListener f13118U;

    /* renamed from: V */
    public ScaleGestureDetector.OnScaleGestureListener f13119V;

    /* renamed from: W */
    public Runnable f13120W;

    /* renamed from: a */
    public int f13121a;

    /* renamed from: aa */
    public GestureDetector.OnGestureListener f13122aa;

    /* renamed from: b */
    public int f13123b;

    /* renamed from: c */
    public int f13124c;

    /* renamed from: d */
    public int f13125d;

    /* renamed from: e */
    public Matrix f13126e;

    /* renamed from: f */
    public Matrix f13127f;

    /* renamed from: g */
    public Matrix f13128g;

    /* renamed from: h */
    public Matrix f13129h;

    /* renamed from: i */
    public RotateGestureDetector f13130i;

    /* renamed from: j */
    public GestureDetector f13131j;

    /* renamed from: k */
    public ScaleGestureDetector f13132k;

    /* renamed from: l */
    public View.OnClickListener f13133l;

    /* renamed from: m */
    public OnViewTapListener f13134m;

    /* renamed from: n */
    public ImageView.ScaleType f13135n;

    /* renamed from: o */
    public boolean f13136o;

    /* renamed from: p */
    public boolean f13137p;

    /* renamed from: q */
    public boolean f13138q;

    /* renamed from: r */
    public boolean f13139r;

    /* renamed from: s */
    public boolean f13140s;

    /* renamed from: t */
    public boolean f13141t;

    /* renamed from: u */
    public boolean f13142u;

    /* renamed from: v */
    public boolean f13143v;

    /* renamed from: w */
    public boolean f13144w;

    /* renamed from: x */
    public boolean f13145x;

    /* renamed from: y */
    public boolean f13146y;

    /* renamed from: z */
    public float f13147z;

    /* renamed from: com.fanchen.imovie.view.photo.PhotoView$5 */
    /* loaded from: classes.dex */
    public class RunnableC29465 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ float f13148a;

        /* renamed from: b */
        public final /* synthetic */ float f13149b;

        /* renamed from: c */
        public final /* synthetic */ ClipCalculate f13150c;
        public final /* synthetic */ PhotoView this$0;

        @Override // java.lang.Runnable
        public void run() {
            this.this$0.f13112O.m31362a(1.0f, 1.0f, this.f13148a - 1.0f, this.f13149b - 1.0f, TbsListener.ErrorCode.STARTDOWNLOAD_1, this.f13150c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fanchen.imovie.view.photo.PhotoView$6 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C29476 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13151a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f13151a[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13151a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13151a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13151a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13151a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13151a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13151a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes.dex */
    public interface ClipCalculate {
        /* renamed from: a */
        float mo31365a();
    }

    /* loaded from: classes.dex */
    public class END implements ClipCalculate {
        public END() {
        }

        @Override // com.fanchen.imovie.view.photo.PhotoView.ClipCalculate
        /* renamed from: a */
        public float mo31365a() {
            return PhotoView.this.f13106I.bottom;
        }
    }

    /* loaded from: classes.dex */
    public class OTHER implements ClipCalculate {
        public OTHER() {
        }

        @Override // com.fanchen.imovie.view.photo.PhotoView.ClipCalculate
        /* renamed from: a */
        public float mo31365a() {
            return (PhotoView.this.f13106I.top + PhotoView.this.f13106I.bottom) / 2.0f;
        }
    }

    /* loaded from: classes.dex */
    public interface OnViewTapListener {
        /* renamed from: a */
        void m31366a(View view, float f, float f2);
    }

    /* loaded from: classes.dex */
    public class START implements ClipCalculate {
        public START() {
        }

        @Override // com.fanchen.imovie.view.photo.PhotoView.ClipCalculate
        /* renamed from: a */
        public float mo31365a() {
            return PhotoView.this.f13106I.top;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class Transform implements Runnable {

        /* renamed from: a */
        public boolean f13152a;

        /* renamed from: b */
        public OverScroller f13153b;

        /* renamed from: c */
        public OverScroller f13154c;

        /* renamed from: d */
        public Scroller f13155d;

        /* renamed from: e */
        public Scroller f13156e;

        /* renamed from: f */
        public Scroller f13157f;

        /* renamed from: g */
        public ClipCalculate f13158g;

        /* renamed from: h */
        public int f13159h;

        /* renamed from: i */
        public int f13160i;

        /* renamed from: j */
        public int f13161j;

        /* renamed from: k */
        public int f13162k;

        /* renamed from: l */
        public RectF f13163l = new RectF();

        public Transform() {
            Context context = PhotoView.this.getContext();
            DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
            this.f13153b = new OverScroller(context, decelerateInterpolator);
            this.f13155d = new Scroller(context, decelerateInterpolator);
            this.f13154c = new OverScroller(context, decelerateInterpolator);
            this.f13156e = new Scroller(context, decelerateInterpolator);
            this.f13157f = new Scroller(context, decelerateInterpolator);
        }

        /* renamed from: a */
        public void m31360a(int i, int i2, int i3, int i4) {
            this.f13161j = 0;
            this.f13162k = 0;
            this.f13153b.startScroll(0, 0, i3, i4, MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP);
        }

        /* renamed from: b */
        public void m31358b(float f, float f2) {
            this.f13155d.startScroll((int) (f * 10000.0f), 0, (int) ((f2 - f) * 10000.0f), 0, MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP);
        }

        /* renamed from: c */
        public void m31357c() {
            PhotoView.this.removeCallbacks(this);
            this.f13153b.abortAnimation();
            this.f13155d.abortAnimation();
            this.f13154c.abortAnimation();
            this.f13157f.abortAnimation();
            this.f13152a = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f13152a) {
                boolean z = true;
                if (this.f13155d.computeScrollOffset()) {
                    PhotoView.this.f13099B = this.f13155d.getCurrX() / 10000.0f;
                    z = false;
                }
                if (this.f13153b.computeScrollOffset()) {
                    int currX = this.f13153b.getCurrX() - this.f13161j;
                    int currY = this.f13153b.getCurrY() - this.f13162k;
                    PhotoView.this.f13100C += currX;
                    PhotoView.this.f13101D += currY;
                    this.f13161j = this.f13153b.getCurrX();
                    this.f13162k = this.f13153b.getCurrY();
                    z = false;
                }
                if (this.f13154c.computeScrollOffset()) {
                    int currX2 = this.f13154c.getCurrX() - this.f13159h;
                    int currY2 = this.f13154c.getCurrY() - this.f13160i;
                    this.f13159h = this.f13154c.getCurrX();
                    this.f13160i = this.f13154c.getCurrY();
                    PhotoView.this.f13100C += currX2;
                    PhotoView.this.f13101D += currY2;
                    z = false;
                }
                if (this.f13157f.computeScrollOffset()) {
                    PhotoView.this.f13098A = this.f13157f.getCurrX();
                    z = false;
                }
                if (this.f13156e.computeScrollOffset() || PhotoView.this.f13113P != null) {
                    float currX3 = this.f13156e.getCurrX() / 10000.0f;
                    float currY3 = this.f13156e.getCurrY() / 10000.0f;
                    PhotoView.this.f13129h.setScale(currX3, currY3, (PhotoView.this.f13106I.left + PhotoView.this.f13106I.right) / 2.0f, this.f13158g.mo31365a());
                    PhotoView.this.f13129h.mapRect(this.f13163l, PhotoView.this.f13106I);
                    if (currX3 == 1.0f) {
                        this.f13163l.left = PhotoView.this.f13104G.left;
                        this.f13163l.right = PhotoView.this.f13104G.right;
                    }
                    if (currY3 == 1.0f) {
                        this.f13163l.top = PhotoView.this.f13104G.top;
                        this.f13163l.bottom = PhotoView.this.f13104G.bottom;
                    }
                    PhotoView.this.f13113P = this.f13163l;
                }
                if (!z) {
                    PhotoView.this.f13127f.reset();
                    PhotoView.this.f13127f.postTranslate(-PhotoView.this.f13105H.left, -PhotoView.this.f13105H.top);
                    PhotoView.this.f13127f.postTranslate(PhotoView.this.f13111N.x, PhotoView.this.f13111N.y);
                    PhotoView.this.f13127f.postTranslate(-PhotoView.this.f13102E, -PhotoView.this.f13103F);
                    PhotoView.this.f13127f.postRotate(PhotoView.this.f13098A, PhotoView.this.f13111N.x, PhotoView.this.f13111N.y);
                    PhotoView.this.f13127f.postScale(PhotoView.this.f13099B, PhotoView.this.f13099B, PhotoView.this.f13110M.x, PhotoView.this.f13110M.y);
                    PhotoView.this.f13127f.postTranslate(PhotoView.this.f13100C, PhotoView.this.f13101D);
                    PhotoView.this.m31417b();
                    m31364a();
                    return;
                }
                this.f13152a = false;
                PhotoView.this.invalidate();
                if (PhotoView.this.f13116S != null) {
                    PhotoView.this.f13116S.run();
                    PhotoView.this.f13116S = null;
                }
            }
        }

        /* renamed from: b */
        public void m31359b() {
            this.f13152a = true;
            m31364a();
        }

        /* renamed from: a */
        public void m31362a(float f, float f2, float f3, float f4, int i, ClipCalculate clipCalculate) {
            this.f13156e.startScroll((int) (f * 10000.0f), (int) (f2 * 10000.0f), (int) (f3 * 10000.0f), (int) (f4 * 10000.0f), i);
            this.f13158g = clipCalculate;
        }

        /* renamed from: a */
        public void m31361a(int i, int i2) {
            this.f13157f.startScroll(i, 0, i2 - i, 0, MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP);
        }

        /* renamed from: a */
        public void m31363a(float f, float f2) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            this.f13159h = i5 < 0 ? Integer.MAX_VALUE : 0;
            int i6 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            int abs = (int) (i6 > 0 ? Math.abs(PhotoView.this.f13106I.left) : PhotoView.this.f13106I.right - PhotoView.this.f13104G.right);
            if (i5 < 0) {
                abs = Integer.MAX_VALUE - abs;
            }
            int i7 = i5 < 0 ? abs : 0;
            int i8 = i5 < 0 ? Integer.MAX_VALUE : abs;
            if (i5 < 0) {
                abs = Integer.MAX_VALUE - i7;
            }
            int i9 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            this.f13160i = i9 < 0 ? Integer.MAX_VALUE : 0;
            int i10 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            int abs2 = (int) (i10 > 0 ? Math.abs(PhotoView.this.f13106I.top) : PhotoView.this.f13106I.bottom - PhotoView.this.f13104G.bottom);
            if (i9 < 0) {
                abs2 = Integer.MAX_VALUE - abs2;
            }
            int i11 = i9 < 0 ? abs2 : 0;
            int i12 = i9 < 0 ? Integer.MAX_VALUE : abs2;
            if (i9 < 0) {
                abs2 = Integer.MAX_VALUE - i11;
            }
            if (i6 == 0) {
                i2 = 0;
                i = 0;
            } else {
                i2 = i7;
                i = i8;
            }
            if (i10 == 0) {
                i4 = 0;
                i3 = 0;
            } else {
                i4 = i11;
                i3 = i12;
            }
            this.f13154c.fling(this.f13159h, this.f13160i, (int) f, (int) f2, i2, i, i4, i3, Math.abs(abs) < PhotoView.this.f13123b * 2 ? 0 : PhotoView.this.f13123b, Math.abs(abs2) < PhotoView.this.f13123b * 2 ? 0 : PhotoView.this.f13123b);
        }

        /* renamed from: a */
        public final void m31364a() {
            if (this.f13152a) {
                PhotoView.this.post(this);
            }
        }
    }

    public PhotoView(Context context) {
        super(context);
        this.f13121a = 0;
        this.f13123b = 0;
        this.f13124c = 0;
        this.f13125d = TbsListener.ErrorCode.INFO_CODE_MINIQB;
        this.f13126e = new Matrix();
        this.f13127f = new Matrix();
        this.f13128g = new Matrix();
        this.f13129h = new Matrix();
        this.f13140s = false;
        this.f13099B = 1.0f;
        this.f13104G = new RectF();
        this.f13105H = new RectF();
        this.f13106I = new RectF();
        this.f13107J = new RectF();
        this.f13108K = new RectF();
        this.f13109L = new PointF();
        this.f13110M = new PointF();
        this.f13111N = new PointF();
        this.f13112O = new Transform();
        this.f13117T = new float[16];
        this.f13118U = new RotateGestureDetector.OnRotateListener() { // from class: com.fanchen.imovie.view.photo.PhotoView.1
            @Override // com.fanchen.imovie.view.photo.RotateGestureDetector.OnRotateListener
            /* renamed from: a */
            public void mo31354a(float f, float f2, float f3) {
                PhotoView.this.f13147z += f;
                if (PhotoView.this.f13144w) {
                    PhotoView.this.f13098A += f;
                    PhotoView.this.f13127f.postRotate(f, f2, f3);
                } else if (Math.abs(PhotoView.this.f13147z) >= 35.0f) {
                    PhotoView.this.f13144w = true;
                    PhotoView.this.f13147z = 0.0f;
                }
            }
        };
        this.f13119V = new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.fanchen.imovie.view.photo.PhotoView.2
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                PhotoView.this.f13099B *= scaleFactor;
                PhotoView.this.f13127f.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                PhotoView.this.m31417b();
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }
        };
        this.f13120W = new Runnable() { // from class: com.fanchen.imovie.view.photo.PhotoView.3
            @Override // java.lang.Runnable
            public void run() {
                if (PhotoView.this.f13133l != null) {
                    PhotoView.this.f13133l.onClick(PhotoView.this);
                }
            }
        };
        this.f13122aa = new GestureDetector.SimpleOnGestureListener() { // from class: com.fanchen.imovie.view.photo.PhotoView.4
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                float f;
                float f2;
                PhotoView.this.f13112O.m31357c();
                float width = PhotoView.this.f13106I.left + (PhotoView.this.f13106I.width() / 2.0f);
                float height = PhotoView.this.f13106I.top + (PhotoView.this.f13106I.height() / 2.0f);
                PhotoView.this.f13110M.set(width, height);
                PhotoView.this.f13111N.set(width, height);
                PhotoView.this.f13100C = 0;
                PhotoView.this.f13101D = 0;
                if (PhotoView.this.f13143v) {
                    f = PhotoView.this.f13099B;
                    f2 = 1.0f;
                } else {
                    f = PhotoView.this.f13099B;
                    PhotoView.this.f13110M.set(motionEvent.getX(), motionEvent.getY());
                    f2 = 2.5f;
                }
                PhotoView.this.f13129h.reset();
                PhotoView.this.f13129h.postTranslate(-PhotoView.this.f13105H.left, -PhotoView.this.f13105H.top);
                PhotoView.this.f13129h.postTranslate(PhotoView.this.f13111N.x, PhotoView.this.f13111N.y);
                PhotoView.this.f13129h.postTranslate(-PhotoView.this.f13102E, -PhotoView.this.f13103F);
                PhotoView.this.f13129h.postRotate(PhotoView.this.f13098A, PhotoView.this.f13111N.x, PhotoView.this.f13111N.y);
                PhotoView.this.f13129h.postScale(f2, f2, PhotoView.this.f13110M.x, PhotoView.this.f13110M.y);
                PhotoView.this.f13129h.postTranslate(PhotoView.this.f13100C, PhotoView.this.f13101D);
                PhotoView.this.f13129h.mapRect(PhotoView.this.f13107J, PhotoView.this.f13105H);
                PhotoView photoView = PhotoView.this;
                photoView.m31431a(photoView.f13107J);
                PhotoView photoView2 = PhotoView.this;
                photoView2.f13143v = !photoView2.f13143v;
                PhotoView.this.f13112O.m31358b(f, f2);
                PhotoView.this.f13112O.m31359b();
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                PhotoView.this.f13139r = false;
                PhotoView.this.f13136o = false;
                PhotoView.this.f13144w = false;
                PhotoView photoView = PhotoView.this;
                photoView.removeCallbacks(photoView.f13120W);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (PhotoView.this.f13136o) {
                    return false;
                }
                if ((!PhotoView.this.f13145x && !PhotoView.this.f13146y) || PhotoView.this.f13112O.f13152a) {
                    return false;
                }
                float f3 = (((float) Math.round(PhotoView.this.f13106I.left)) >= PhotoView.this.f13104G.left || ((float) Math.round(PhotoView.this.f13106I.right)) <= PhotoView.this.f13104G.right) ? 0.0f : f;
                float f4 = (((float) Math.round(PhotoView.this.f13106I.top)) >= PhotoView.this.f13104G.top || ((float) Math.round(PhotoView.this.f13106I.bottom)) <= PhotoView.this.f13104G.bottom) ? 0.0f : f2;
                if (PhotoView.this.f13144w || PhotoView.this.f13098A % 90.0f != 0.0f) {
                    float f5 = ((int) (PhotoView.this.f13098A / 90.0f)) * 90;
                    float f6 = PhotoView.this.f13098A % 90.0f;
                    if (f6 > 45.0f) {
                        f5 += 90.0f;
                    } else if (f6 < -45.0f) {
                        f5 -= 90.0f;
                    }
                    PhotoView.this.f13112O.m31361a((int) PhotoView.this.f13098A, (int) f5);
                    PhotoView.this.f13098A = f5;
                }
                PhotoView photoView = PhotoView.this;
                photoView.m31431a(photoView.f13106I);
                PhotoView.this.f13112O.m31363a(f3, f4);
                PhotoView.this.m31428a(motionEvent2);
                PhotoView.this.f13112O.m31359b();
                return super.onFling(motionEvent, motionEvent2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (PhotoView.this.f13112O.f13152a) {
                    PhotoView.this.f13112O.m31357c();
                }
                if (PhotoView.this.m31433a(f)) {
                    if (f < 0.0f && PhotoView.this.f13106I.left - f > PhotoView.this.f13104G.left) {
                        f = PhotoView.this.f13106I.left;
                    }
                    if (f > 0.0f && PhotoView.this.f13106I.right - f < PhotoView.this.f13104G.right) {
                        f = PhotoView.this.f13106I.right - PhotoView.this.f13104G.right;
                    }
                    PhotoView.this.f13127f.postTranslate(-f, 0.0f);
                    PhotoView photoView = PhotoView.this;
                    photoView.f13100C = (int) (photoView.f13100C - f);
                } else if (PhotoView.this.f13145x || PhotoView.this.f13136o || PhotoView.this.f13139r) {
                    PhotoView.this.m31434a();
                    if (!PhotoView.this.f13136o) {
                        if (f < 0.0f && PhotoView.this.f13106I.left - f > PhotoView.this.f13108K.left) {
                            PhotoView photoView2 = PhotoView.this;
                            f = photoView2.m31432a(photoView2.f13106I.left - PhotoView.this.f13108K.left, f);
                        }
                        if (f > 0.0f && PhotoView.this.f13106I.right - f < PhotoView.this.f13108K.right) {
                            PhotoView photoView3 = PhotoView.this;
                            f = photoView3.m31432a(photoView3.f13106I.right - PhotoView.this.f13108K.right, f);
                        }
                    }
                    PhotoView photoView4 = PhotoView.this;
                    photoView4.f13100C = (int) (photoView4.f13100C - f);
                    PhotoView.this.f13127f.postTranslate(-f, 0.0f);
                    PhotoView.this.f13139r = true;
                }
                if (PhotoView.this.m31416b(f2)) {
                    if (f2 < 0.0f && PhotoView.this.f13106I.top - f2 > PhotoView.this.f13104G.top) {
                        f2 = PhotoView.this.f13106I.top;
                    }
                    if (f2 > 0.0f && PhotoView.this.f13106I.bottom - f2 < PhotoView.this.f13104G.bottom) {
                        f2 = PhotoView.this.f13106I.bottom - PhotoView.this.f13104G.bottom;
                    }
                    PhotoView.this.f13127f.postTranslate(0.0f, -f2);
                    PhotoView photoView5 = PhotoView.this;
                    photoView5.f13101D = (int) (photoView5.f13101D - f2);
                } else if (PhotoView.this.f13146y || PhotoView.this.f13139r || PhotoView.this.f13136o) {
                    PhotoView.this.m31434a();
                    if (!PhotoView.this.f13136o) {
                        if (f2 < 0.0f && PhotoView.this.f13106I.top - f2 > PhotoView.this.f13108K.top) {
                            PhotoView photoView6 = PhotoView.this;
                            f2 = photoView6.m31415b(photoView6.f13106I.top - PhotoView.this.f13108K.top, f2);
                        }
                        if (f2 > 0.0f && PhotoView.this.f13106I.bottom - f2 < PhotoView.this.f13108K.bottom) {
                            PhotoView photoView7 = PhotoView.this;
                            f2 = photoView7.m31415b(photoView7.f13106I.bottom - PhotoView.this.f13108K.bottom, f2);
                        }
                    }
                    PhotoView.this.f13127f.postTranslate(0.0f, -f2);
                    PhotoView photoView8 = PhotoView.this;
                    photoView8.f13101D = (int) (photoView8.f13101D - f2);
                    PhotoView.this.f13139r = true;
                }
                PhotoView.this.m31417b();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                if (PhotoView.this.f13133l != null) {
                    PhotoView photoView = PhotoView.this;
                    photoView.postDelayed(photoView.f13120W, 250L);
                }
                if (PhotoView.this.f13134m == null) {
                    return false;
                }
                PhotoView.this.f13134m.m31366a(PhotoView.this, motionEvent.getX(), motionEvent.getY());
                return false;
            }
        };
        m31406c();
    }

    public static int getDefaultAnimaDuring() {
        return MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f13136o) {
            return true;
        }
        return m31433a(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (this.f13136o) {
            return true;
        }
        return m31416b(i);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return true;
        }
        if (!this.f13140s || this.f13131j == null || this.f13130i == null || this.f13132k == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (motionEvent.getPointerCount() >= 2) {
            this.f13136o = true;
        }
        this.f13131j.onTouchEvent(motionEvent);
        this.f13130i.m31355b(motionEvent);
        this.f13132k.onTouchEvent(motionEvent);
        if (actionMasked == 1 || actionMasked == 3) {
            m31428a(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        RectF rectF = this.f13113P;
        if (rectF != null) {
            canvas.clipRect(rectF);
            this.f13113P = null;
        }
        super.draw(canvas);
    }

    public ImageInfo getInfo() {
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        int[] iArr = new int[2];
        m31418a(iArr);
        RectF rectF3 = this.f13106I;
        rectF.set(iArr[0] + rectF3.left, iArr[1] + rectF3.top, iArr[0] + rectF3.right, iArr[1] + rectF3.bottom);
        rectF2.set(iArr[0], iArr[1], iArr[0] + this.f13106I.width(), iArr[1] + this.f13106I.height());
        return new ImageInfo(rectF, rectF2, this.f13106I, this.f13104G, this.f13099B, this.f13098A, this.f13135n);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.f13137p) {
            super.onMeasure(i, i2);
            return;
        }
        Drawable drawable = getDrawable();
        int b = m31413b(drawable);
        int a = m31429a(drawable);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        if (layoutParams.width != -1 ? mode != 1073741824 && (mode != Integer.MIN_VALUE || b <= size) : mode == 0) {
            size = b;
        }
        if (layoutParams.height != -1 ? mode2 != 1073741824 && (mode2 != Integer.MIN_VALUE || a <= size2) : mode2 == 0) {
            size2 = a;
        }
        if (this.f13142u) {
            float f = b;
            float f2 = a;
            float f3 = size;
            float f4 = size2;
            if (f / f2 != f3 / f4) {
                float f5 = f4 / f2;
                float f6 = f3 / f;
                if (f5 < f6) {
                    f6 = f5;
                }
                if (layoutParams.width != -1) {
                    size = (int) (f * f6);
                }
                if (layoutParams.height != -1) {
                    size2 = (int) (f2 * f6);
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f13104G.set(0.0f, 0.0f, i, i2);
        this.f13109L.set(i / 2, i2 / 2);
        if (!this.f13138q) {
            this.f13138q = true;
            m31400d();
        }
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        super.setAdjustViewBounds(z);
        this.f13142u = z;
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        if (drawable == null) {
            this.f13137p = false;
        } else if (m31404c(drawable)) {
            if (!this.f13137p) {
                this.f13137p = true;
            }
            m31400d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        Drawable drawable;
        try {
            drawable = getResources().getDrawable(i);
        } catch (Exception unused) {
            drawable = null;
        }
        setImageDrawable(drawable);
    }

    public void setMaxAnimFromWaiteTime(int i) {
        this.f13125d = i;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.f13133l = onClickListener;
    }

    public void setOnViewTapListener(OnViewTapListener onViewTapListener) {
        this.f13134m = onViewTapListener;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ImageView.ScaleType scaleType2 = this.f13135n;
        this.f13135n = scaleType;
        if (scaleType2 != scaleType) {
            m31400d();
        }
    }

    /* renamed from: e */
    public final void m31397e() {
        if (this.f13137p && this.f13138q) {
            Drawable drawable = getDrawable();
            int b = m31413b(drawable);
            int a = m31429a(drawable);
            float f = b;
            if (f > this.f13104G.width() || a > this.f13104G.height()) {
                float width = f / this.f13106I.width();
                float height = a / this.f13106I.height();
                if (width > height) {
                    height = width;
                }
                this.f13099B = height;
                Matrix matrix = this.f13127f;
                float f2 = this.f13099B;
                PointF pointF = this.f13109L;
                matrix.postScale(f2, f2, pointF.x, pointF.y);
                m31417b();
                m31381m();
            }
        }
    }

    /* renamed from: f */
    public final void m31395f() {
        if (this.f13106I.width() < this.f13104G.width() || this.f13106I.height() < this.f13104G.height()) {
            float width = this.f13104G.width() / this.f13106I.width();
            float height = this.f13104G.height() / this.f13106I.height();
            if (width <= height) {
                width = height;
            }
            this.f13099B = width;
            Matrix matrix = this.f13127f;
            float f = this.f13099B;
            PointF pointF = this.f13109L;
            matrix.postScale(f, f, pointF.x, pointF.y);
            m31417b();
            m31381m();
        }
    }

    /* renamed from: g */
    public final void m31393g() {
        if (this.f13106I.width() > this.f13104G.width() || this.f13106I.height() > this.f13104G.height()) {
            float width = this.f13104G.width() / this.f13106I.width();
            float height = this.f13104G.height() / this.f13106I.height();
            if (width >= height) {
                width = height;
            }
            this.f13099B = width;
            Matrix matrix = this.f13127f;
            float f = this.f13099B;
            PointF pointF = this.f13109L;
            matrix.postScale(f, f, pointF.x, pointF.y);
            m31417b();
            m31381m();
        }
    }

    /* renamed from: h */
    public final void m31391h() {
        if (this.f13106I.width() < this.f13104G.width()) {
            this.f13099B = this.f13104G.width() / this.f13106I.width();
            Matrix matrix = this.f13127f;
            float f = this.f13099B;
            PointF pointF = this.f13109L;
            matrix.postScale(f, f, pointF.x, pointF.y);
            m31417b();
            m31381m();
        }
    }

    /* renamed from: i */
    public final void m31389i() {
        m31391h();
        float f = this.f13104G.bottom - this.f13106I.bottom;
        this.f13101D = (int) (this.f13101D + f);
        this.f13127f.postTranslate(0.0f, f);
        m31417b();
        m31381m();
    }

    /* renamed from: j */
    public final void m31387j() {
        m31391h();
        float f = -this.f13106I.top;
        this.f13101D = (int) (this.f13101D + f);
        this.f13127f.postTranslate(0.0f, f);
        m31417b();
        m31381m();
    }

    /* renamed from: k */
    public final void m31385k() {
        float width = this.f13104G.width() / this.f13106I.width();
        float height = this.f13104G.height() / this.f13106I.height();
        Matrix matrix = this.f13127f;
        PointF pointF = this.f13109L;
        matrix.postScale(width, height, pointF.x, pointF.y);
        m31417b();
        m31381m();
    }

    /* renamed from: l */
    public final void m31383l() {
        this.f13127f.reset();
        m31417b();
        this.f13099B = 1.0f;
        this.f13100C = 0;
        this.f13101D = 0;
    }

    /* renamed from: m */
    public final void m31381m() {
        Drawable drawable = getDrawable();
        this.f13105H.set(0.0f, 0.0f, m31413b(drawable), m31429a(drawable));
        this.f13126e.set(this.f13128g);
        this.f13126e.mapRect(this.f13105H);
        this.f13102E = this.f13105H.width() / 2.0f;
        this.f13103F = this.f13105H.height() / 2.0f;
        this.f13099B = 1.0f;
        this.f13100C = 0;
        this.f13101D = 0;
        this.f13127f.reset();
    }

    /* renamed from: d */
    public final void m31400d() {
        if (this.f13137p && this.f13138q) {
            this.f13126e.reset();
            this.f13127f.reset();
            this.f13143v = false;
            Drawable drawable = getDrawable();
            int width = getWidth();
            int height = getHeight();
            int b = m31413b(drawable);
            int a = m31429a(drawable);
            float f = b;
            float f2 = a;
            this.f13105H.set(0.0f, 0.0f, f, f2);
            int i = (width - b) / 2;
            int i2 = (height - a) / 2;
            float f3 = 1.0f;
            float f4 = b > width ? width / f : 1.0f;
            if (a > height) {
                f3 = height / f2;
            }
            if (f4 >= f3) {
                f4 = f3;
            }
            this.f13126e.reset();
            this.f13126e.postTranslate(i, i2);
            Matrix matrix = this.f13126e;
            PointF pointF = this.f13109L;
            matrix.postScale(f4, f4, pointF.x, pointF.y);
            this.f13126e.mapRect(this.f13105H);
            this.f13102E = this.f13105H.width() / 2.0f;
            this.f13103F = this.f13105H.height() / 2.0f;
            this.f13110M.set(this.f13109L);
            this.f13111N.set(this.f13110M);
            m31417b();
            switch (C29476.f13151a[this.f13135n.ordinal()]) {
                case 1:
                    m31397e();
                    break;
                case 2:
                    m31395f();
                    break;
                case 3:
                    m31393g();
                    break;
                case 4:
                    m31391h();
                    break;
                case 5:
                    m31387j();
                    break;
                case 6:
                    m31389i();
                    break;
                case 7:
                    m31385k();
                    break;
            }
            this.f13141t = true;
            if (this.f13114Q != null && System.currentTimeMillis() - this.f13115R < this.f13125d) {
                m31427a(this.f13114Q);
            }
            this.f13114Q = null;
        }
    }

    /* renamed from: c */
    public final void m31406c() {
        super.setScaleType(ImageView.ScaleType.MATRIX);
        if (this.f13135n == null) {
            this.f13135n = ImageView.ScaleType.CENTER_INSIDE;
        }
        this.f13130i = new RotateGestureDetector(this.f13118U);
        this.f13131j = new GestureDetector(getContext(), this.f13122aa);
        this.f13132k = new ScaleGestureDetector(getContext(), this.f13119V);
        float f = getResources().getDisplayMetrics().density;
        int i = (int) (30.0f * f);
        this.f13121a = i;
        this.f13123b = i;
        this.f13124c = (int) (f * 140.0f);
    }

    /* renamed from: b */
    public final int m31413b(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = drawable.getMinimumWidth();
        }
        return intrinsicWidth <= 0 ? drawable.getBounds().width() : intrinsicWidth;
    }

    /* renamed from: a */
    public final int m31429a(Drawable drawable) {
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicHeight <= 0) {
            intrinsicHeight = drawable.getMinimumHeight();
        }
        return intrinsicHeight <= 0 ? drawable.getBounds().height() : intrinsicHeight;
    }

    /* renamed from: b */
    public final void m31417b() {
        this.f13128g.set(this.f13126e);
        this.f13128g.postConcat(this.f13127f);
        setImageMatrix(this.f13128g);
        this.f13127f.mapRect(this.f13106I, this.f13105H);
        boolean z = true;
        this.f13145x = this.f13106I.width() > this.f13104G.width();
        if (this.f13106I.height() <= this.f13104G.height()) {
            z = false;
        }
        this.f13146y = z;
    }

    /* renamed from: a */
    public final void m31428a(MotionEvent motionEvent) {
        if (!this.f13112O.f13152a) {
            if (this.f13144w || this.f13098A % 90.0f != 0.0f) {
                float f = this.f13098A;
                float f2 = ((int) (f / 90.0f)) * 90;
                float f3 = f % 90.0f;
                if (f3 > 45.0f) {
                    f2 += 90.0f;
                } else if (f3 < -45.0f) {
                    f2 -= 90.0f;
                }
                this.f13112O.m31361a((int) this.f13098A, (int) f2);
                this.f13098A = f2;
            }
            float f4 = this.f13099B;
            if (f4 < 1.0f) {
                this.f13112O.m31358b(f4, 1.0f);
                f4 = 1.0f;
            } else if (f4 > 2.5f) {
                this.f13112O.m31358b(f4, 2.5f);
                f4 = 2.5f;
            }
            RectF rectF = this.f13106I;
            float width = rectF.left + (rectF.width() / 2.0f);
            RectF rectF2 = this.f13106I;
            float height = rectF2.top + (rectF2.height() / 2.0f);
            this.f13110M.set(width, height);
            this.f13111N.set(width, height);
            this.f13100C = 0;
            this.f13101D = 0;
            this.f13129h.reset();
            Matrix matrix = this.f13129h;
            RectF rectF3 = this.f13105H;
            matrix.postTranslate(-rectF3.left, -rectF3.top);
            this.f13129h.postTranslate(width - this.f13102E, height - this.f13103F);
            this.f13129h.postScale(f4, f4, width, height);
            this.f13129h.postRotate(this.f13098A, width, height);
            this.f13129h.mapRect(this.f13107J, this.f13105H);
            m31431a(this.f13107J);
            this.f13112O.m31359b();
        }
    }

    /* renamed from: c */
    public final boolean m31404c(Drawable drawable) {
        if (drawable.getIntrinsicHeight() > 0 && drawable.getIntrinsicWidth() > 0) {
            return true;
        }
        if (drawable.getMinimumWidth() <= 0 || drawable.getMinimumHeight() <= 0) {
            return drawable.getBounds().width() > 0 && drawable.getBounds().height() > 0;
        }
        return true;
    }

    /* renamed from: b */
    public final boolean m31414b(RectF rectF) {
        return Math.abs(((float) Math.round(rectF.top)) - ((this.f13104G.height() - rectF.height()) / 2.0f)) < 1.0f;
    }

    /* renamed from: c */
    public final boolean m31405c(RectF rectF) {
        return Math.abs(((float) Math.round(rectF.left)) - ((this.f13104G.width() - rectF.width()) / 2.0f)) < 1.0f;
    }

    /* renamed from: b */
    public final float m31415b(float f, float f2) {
        return f2 * (Math.abs(Math.abs(f) - this.f13124c) / this.f13124c);
    }

    /* renamed from: b */
    public boolean m31416b(float f) {
        if (this.f13106I.height() <= this.f13104G.height()) {
            return false;
        }
        if (f >= 0.0f || Math.round(this.f13106I.top) - f < this.f13104G.top) {
            return f <= 0.0f || ((float) Math.round(this.f13106I.bottom)) - f > this.f13104G.bottom;
        }
        return false;
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13121a = 0;
        this.f13123b = 0;
        this.f13124c = 0;
        this.f13125d = TbsListener.ErrorCode.INFO_CODE_MINIQB;
        this.f13126e = new Matrix();
        this.f13127f = new Matrix();
        this.f13128g = new Matrix();
        this.f13129h = new Matrix();
        this.f13140s = false;
        this.f13099B = 1.0f;
        this.f13104G = new RectF();
        this.f13105H = new RectF();
        this.f13106I = new RectF();
        this.f13107J = new RectF();
        this.f13108K = new RectF();
        this.f13109L = new PointF();
        this.f13110M = new PointF();
        this.f13111N = new PointF();
        this.f13112O = new Transform();
        this.f13117T = new float[16];
        this.f13118U = new RotateGestureDetector.OnRotateListener() { // from class: com.fanchen.imovie.view.photo.PhotoView.1
            @Override // com.fanchen.imovie.view.photo.RotateGestureDetector.OnRotateListener
            /* renamed from: a */
            public void mo31354a(float f, float f2, float f3) {
                PhotoView.this.f13147z += f;
                if (PhotoView.this.f13144w) {
                    PhotoView.this.f13098A += f;
                    PhotoView.this.f13127f.postRotate(f, f2, f3);
                } else if (Math.abs(PhotoView.this.f13147z) >= 35.0f) {
                    PhotoView.this.f13144w = true;
                    PhotoView.this.f13147z = 0.0f;
                }
            }
        };
        this.f13119V = new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.fanchen.imovie.view.photo.PhotoView.2
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                PhotoView.this.f13099B *= scaleFactor;
                PhotoView.this.f13127f.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                PhotoView.this.m31417b();
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }
        };
        this.f13120W = new Runnable() { // from class: com.fanchen.imovie.view.photo.PhotoView.3
            @Override // java.lang.Runnable
            public void run() {
                if (PhotoView.this.f13133l != null) {
                    PhotoView.this.f13133l.onClick(PhotoView.this);
                }
            }
        };
        this.f13122aa = new GestureDetector.SimpleOnGestureListener() { // from class: com.fanchen.imovie.view.photo.PhotoView.4
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                float f;
                float f2;
                PhotoView.this.f13112O.m31357c();
                float width = PhotoView.this.f13106I.left + (PhotoView.this.f13106I.width() / 2.0f);
                float height = PhotoView.this.f13106I.top + (PhotoView.this.f13106I.height() / 2.0f);
                PhotoView.this.f13110M.set(width, height);
                PhotoView.this.f13111N.set(width, height);
                PhotoView.this.f13100C = 0;
                PhotoView.this.f13101D = 0;
                if (PhotoView.this.f13143v) {
                    f = PhotoView.this.f13099B;
                    f2 = 1.0f;
                } else {
                    f = PhotoView.this.f13099B;
                    PhotoView.this.f13110M.set(motionEvent.getX(), motionEvent.getY());
                    f2 = 2.5f;
                }
                PhotoView.this.f13129h.reset();
                PhotoView.this.f13129h.postTranslate(-PhotoView.this.f13105H.left, -PhotoView.this.f13105H.top);
                PhotoView.this.f13129h.postTranslate(PhotoView.this.f13111N.x, PhotoView.this.f13111N.y);
                PhotoView.this.f13129h.postTranslate(-PhotoView.this.f13102E, -PhotoView.this.f13103F);
                PhotoView.this.f13129h.postRotate(PhotoView.this.f13098A, PhotoView.this.f13111N.x, PhotoView.this.f13111N.y);
                PhotoView.this.f13129h.postScale(f2, f2, PhotoView.this.f13110M.x, PhotoView.this.f13110M.y);
                PhotoView.this.f13129h.postTranslate(PhotoView.this.f13100C, PhotoView.this.f13101D);
                PhotoView.this.f13129h.mapRect(PhotoView.this.f13107J, PhotoView.this.f13105H);
                PhotoView photoView = PhotoView.this;
                photoView.m31431a(photoView.f13107J);
                PhotoView photoView2 = PhotoView.this;
                photoView2.f13143v = !photoView2.f13143v;
                PhotoView.this.f13112O.m31358b(f, f2);
                PhotoView.this.f13112O.m31359b();
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                PhotoView.this.f13139r = false;
                PhotoView.this.f13136o = false;
                PhotoView.this.f13144w = false;
                PhotoView photoView = PhotoView.this;
                photoView.removeCallbacks(photoView.f13120W);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (PhotoView.this.f13136o) {
                    return false;
                }
                if ((!PhotoView.this.f13145x && !PhotoView.this.f13146y) || PhotoView.this.f13112O.f13152a) {
                    return false;
                }
                float f3 = (((float) Math.round(PhotoView.this.f13106I.left)) >= PhotoView.this.f13104G.left || ((float) Math.round(PhotoView.this.f13106I.right)) <= PhotoView.this.f13104G.right) ? 0.0f : f;
                float f4 = (((float) Math.round(PhotoView.this.f13106I.top)) >= PhotoView.this.f13104G.top || ((float) Math.round(PhotoView.this.f13106I.bottom)) <= PhotoView.this.f13104G.bottom) ? 0.0f : f2;
                if (PhotoView.this.f13144w || PhotoView.this.f13098A % 90.0f != 0.0f) {
                    float f5 = ((int) (PhotoView.this.f13098A / 90.0f)) * 90;
                    float f6 = PhotoView.this.f13098A % 90.0f;
                    if (f6 > 45.0f) {
                        f5 += 90.0f;
                    } else if (f6 < -45.0f) {
                        f5 -= 90.0f;
                    }
                    PhotoView.this.f13112O.m31361a((int) PhotoView.this.f13098A, (int) f5);
                    PhotoView.this.f13098A = f5;
                }
                PhotoView photoView = PhotoView.this;
                photoView.m31431a(photoView.f13106I);
                PhotoView.this.f13112O.m31363a(f3, f4);
                PhotoView.this.m31428a(motionEvent2);
                PhotoView.this.f13112O.m31359b();
                return super.onFling(motionEvent, motionEvent2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (PhotoView.this.f13112O.f13152a) {
                    PhotoView.this.f13112O.m31357c();
                }
                if (PhotoView.this.m31433a(f)) {
                    if (f < 0.0f && PhotoView.this.f13106I.left - f > PhotoView.this.f13104G.left) {
                        f = PhotoView.this.f13106I.left;
                    }
                    if (f > 0.0f && PhotoView.this.f13106I.right - f < PhotoView.this.f13104G.right) {
                        f = PhotoView.this.f13106I.right - PhotoView.this.f13104G.right;
                    }
                    PhotoView.this.f13127f.postTranslate(-f, 0.0f);
                    PhotoView photoView = PhotoView.this;
                    photoView.f13100C = (int) (photoView.f13100C - f);
                } else if (PhotoView.this.f13145x || PhotoView.this.f13136o || PhotoView.this.f13139r) {
                    PhotoView.this.m31434a();
                    if (!PhotoView.this.f13136o) {
                        if (f < 0.0f && PhotoView.this.f13106I.left - f > PhotoView.this.f13108K.left) {
                            PhotoView photoView2 = PhotoView.this;
                            f = photoView2.m31432a(photoView2.f13106I.left - PhotoView.this.f13108K.left, f);
                        }
                        if (f > 0.0f && PhotoView.this.f13106I.right - f < PhotoView.this.f13108K.right) {
                            PhotoView photoView3 = PhotoView.this;
                            f = photoView3.m31432a(photoView3.f13106I.right - PhotoView.this.f13108K.right, f);
                        }
                    }
                    PhotoView photoView4 = PhotoView.this;
                    photoView4.f13100C = (int) (photoView4.f13100C - f);
                    PhotoView.this.f13127f.postTranslate(-f, 0.0f);
                    PhotoView.this.f13139r = true;
                }
                if (PhotoView.this.m31416b(f2)) {
                    if (f2 < 0.0f && PhotoView.this.f13106I.top - f2 > PhotoView.this.f13104G.top) {
                        f2 = PhotoView.this.f13106I.top;
                    }
                    if (f2 > 0.0f && PhotoView.this.f13106I.bottom - f2 < PhotoView.this.f13104G.bottom) {
                        f2 = PhotoView.this.f13106I.bottom - PhotoView.this.f13104G.bottom;
                    }
                    PhotoView.this.f13127f.postTranslate(0.0f, -f2);
                    PhotoView photoView5 = PhotoView.this;
                    photoView5.f13101D = (int) (photoView5.f13101D - f2);
                } else if (PhotoView.this.f13146y || PhotoView.this.f13139r || PhotoView.this.f13136o) {
                    PhotoView.this.m31434a();
                    if (!PhotoView.this.f13136o) {
                        if (f2 < 0.0f && PhotoView.this.f13106I.top - f2 > PhotoView.this.f13108K.top) {
                            PhotoView photoView6 = PhotoView.this;
                            f2 = photoView6.m31415b(photoView6.f13106I.top - PhotoView.this.f13108K.top, f2);
                        }
                        if (f2 > 0.0f && PhotoView.this.f13106I.bottom - f2 < PhotoView.this.f13108K.bottom) {
                            PhotoView photoView7 = PhotoView.this;
                            f2 = photoView7.m31415b(photoView7.f13106I.bottom - PhotoView.this.f13108K.bottom, f2);
                        }
                    }
                    PhotoView.this.f13127f.postTranslate(0.0f, -f2);
                    PhotoView photoView8 = PhotoView.this;
                    photoView8.f13101D = (int) (photoView8.f13101D - f2);
                    PhotoView.this.f13139r = true;
                }
                PhotoView.this.m31417b();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                if (PhotoView.this.f13133l != null) {
                    PhotoView photoView = PhotoView.this;
                    photoView.postDelayed(photoView.f13120W, 250L);
                }
                if (PhotoView.this.f13134m == null) {
                    return false;
                }
                PhotoView.this.f13134m.m31366a(PhotoView.this, motionEvent.getX(), motionEvent.getY());
                return false;
            }
        };
        m31406c();
    }

    /* renamed from: a */
    public final void m31431a(RectF rectF) {
        int i;
        float f;
        int i2 = 0;
        if (rectF.width() <= this.f13104G.width()) {
            if (!m31405c(rectF)) {
                i = -((int) (((this.f13104G.width() - rectF.width()) / 2.0f) - rectF.left));
            }
            i = 0;
        } else {
            float f2 = rectF.left;
            RectF rectF2 = this.f13104G;
            float f3 = rectF2.left;
            if (f2 > f3) {
                f = f2 - f3;
            } else {
                float f4 = rectF.right;
                float f5 = rectF2.right;
                if (f4 < f5) {
                    f = f4 - f5;
                }
                i = 0;
            }
            i = (int) f;
        }
        if (rectF.height() > this.f13104G.height()) {
            float f6 = rectF.top;
            RectF rectF3 = this.f13104G;
            float f7 = rectF3.top;
            if (f6 > f7) {
                i2 = (int) (f6 - f7);
            } else {
                float f8 = rectF.bottom;
                float f9 = rectF3.bottom;
                if (f8 < f9) {
                    i2 = (int) (f8 - f9);
                }
            }
        } else if (!m31414b(rectF)) {
            i2 = -((int) (((this.f13104G.height() - rectF.height()) / 2.0f) - rectF.top));
        }
        if (i != 0 || i2 != 0) {
            if (!this.f13112O.f13154c.isFinished()) {
                this.f13112O.f13154c.abortAnimation();
            }
            this.f13112O.m31360a(this.f13100C, this.f13101D, -i, -i2);
        }
    }

    /* renamed from: a */
    public final float m31432a(float f, float f2) {
        return f2 * (Math.abs(Math.abs(f) - this.f13124c) / this.f13124c);
    }

    /* renamed from: a */
    public final void m31430a(RectF rectF, RectF rectF2, RectF rectF3) {
        float f = rectF.left;
        float f2 = rectF2.left;
        if (f <= f2) {
            f = f2;
        }
        float f3 = rectF.right;
        float f4 = rectF2.right;
        if (f3 >= f4) {
            f3 = f4;
        }
        if (f > f3) {
            rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        float f5 = rectF.top;
        float f6 = rectF2.top;
        if (f5 <= f6) {
            f5 = f6;
        }
        float f7 = rectF.bottom;
        float f8 = rectF2.bottom;
        if (f7 >= f8) {
            f7 = f8;
        }
        if (f5 > f7) {
            rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            rectF3.set(f, f5, f3, f7);
        }
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13121a = 0;
        this.f13123b = 0;
        this.f13124c = 0;
        this.f13125d = TbsListener.ErrorCode.INFO_CODE_MINIQB;
        this.f13126e = new Matrix();
        this.f13127f = new Matrix();
        this.f13128g = new Matrix();
        this.f13129h = new Matrix();
        this.f13140s = false;
        this.f13099B = 1.0f;
        this.f13104G = new RectF();
        this.f13105H = new RectF();
        this.f13106I = new RectF();
        this.f13107J = new RectF();
        this.f13108K = new RectF();
        this.f13109L = new PointF();
        this.f13110M = new PointF();
        this.f13111N = new PointF();
        this.f13112O = new Transform();
        this.f13117T = new float[16];
        this.f13118U = new RotateGestureDetector.OnRotateListener() { // from class: com.fanchen.imovie.view.photo.PhotoView.1
            @Override // com.fanchen.imovie.view.photo.RotateGestureDetector.OnRotateListener
            /* renamed from: a */
            public void mo31354a(float f, float f2, float f3) {
                PhotoView.this.f13147z += f;
                if (PhotoView.this.f13144w) {
                    PhotoView.this.f13098A += f;
                    PhotoView.this.f13127f.postRotate(f, f2, f3);
                } else if (Math.abs(PhotoView.this.f13147z) >= 35.0f) {
                    PhotoView.this.f13144w = true;
                    PhotoView.this.f13147z = 0.0f;
                }
            }
        };
        this.f13119V = new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.fanchen.imovie.view.photo.PhotoView.2
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                PhotoView.this.f13099B *= scaleFactor;
                PhotoView.this.f13127f.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                PhotoView.this.m31417b();
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }
        };
        this.f13120W = new Runnable() { // from class: com.fanchen.imovie.view.photo.PhotoView.3
            @Override // java.lang.Runnable
            public void run() {
                if (PhotoView.this.f13133l != null) {
                    PhotoView.this.f13133l.onClick(PhotoView.this);
                }
            }
        };
        this.f13122aa = new GestureDetector.SimpleOnGestureListener() { // from class: com.fanchen.imovie.view.photo.PhotoView.4
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                float f;
                float f2;
                PhotoView.this.f13112O.m31357c();
                float width = PhotoView.this.f13106I.left + (PhotoView.this.f13106I.width() / 2.0f);
                float height = PhotoView.this.f13106I.top + (PhotoView.this.f13106I.height() / 2.0f);
                PhotoView.this.f13110M.set(width, height);
                PhotoView.this.f13111N.set(width, height);
                PhotoView.this.f13100C = 0;
                PhotoView.this.f13101D = 0;
                if (PhotoView.this.f13143v) {
                    f = PhotoView.this.f13099B;
                    f2 = 1.0f;
                } else {
                    f = PhotoView.this.f13099B;
                    PhotoView.this.f13110M.set(motionEvent.getX(), motionEvent.getY());
                    f2 = 2.5f;
                }
                PhotoView.this.f13129h.reset();
                PhotoView.this.f13129h.postTranslate(-PhotoView.this.f13105H.left, -PhotoView.this.f13105H.top);
                PhotoView.this.f13129h.postTranslate(PhotoView.this.f13111N.x, PhotoView.this.f13111N.y);
                PhotoView.this.f13129h.postTranslate(-PhotoView.this.f13102E, -PhotoView.this.f13103F);
                PhotoView.this.f13129h.postRotate(PhotoView.this.f13098A, PhotoView.this.f13111N.x, PhotoView.this.f13111N.y);
                PhotoView.this.f13129h.postScale(f2, f2, PhotoView.this.f13110M.x, PhotoView.this.f13110M.y);
                PhotoView.this.f13129h.postTranslate(PhotoView.this.f13100C, PhotoView.this.f13101D);
                PhotoView.this.f13129h.mapRect(PhotoView.this.f13107J, PhotoView.this.f13105H);
                PhotoView photoView = PhotoView.this;
                photoView.m31431a(photoView.f13107J);
                PhotoView photoView2 = PhotoView.this;
                photoView2.f13143v = !photoView2.f13143v;
                PhotoView.this.f13112O.m31358b(f, f2);
                PhotoView.this.f13112O.m31359b();
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                PhotoView.this.f13139r = false;
                PhotoView.this.f13136o = false;
                PhotoView.this.f13144w = false;
                PhotoView photoView = PhotoView.this;
                photoView.removeCallbacks(photoView.f13120W);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (PhotoView.this.f13136o) {
                    return false;
                }
                if ((!PhotoView.this.f13145x && !PhotoView.this.f13146y) || PhotoView.this.f13112O.f13152a) {
                    return false;
                }
                float f3 = (((float) Math.round(PhotoView.this.f13106I.left)) >= PhotoView.this.f13104G.left || ((float) Math.round(PhotoView.this.f13106I.right)) <= PhotoView.this.f13104G.right) ? 0.0f : f;
                float f4 = (((float) Math.round(PhotoView.this.f13106I.top)) >= PhotoView.this.f13104G.top || ((float) Math.round(PhotoView.this.f13106I.bottom)) <= PhotoView.this.f13104G.bottom) ? 0.0f : f2;
                if (PhotoView.this.f13144w || PhotoView.this.f13098A % 90.0f != 0.0f) {
                    float f5 = ((int) (PhotoView.this.f13098A / 90.0f)) * 90;
                    float f6 = PhotoView.this.f13098A % 90.0f;
                    if (f6 > 45.0f) {
                        f5 += 90.0f;
                    } else if (f6 < -45.0f) {
                        f5 -= 90.0f;
                    }
                    PhotoView.this.f13112O.m31361a((int) PhotoView.this.f13098A, (int) f5);
                    PhotoView.this.f13098A = f5;
                }
                PhotoView photoView = PhotoView.this;
                photoView.m31431a(photoView.f13106I);
                PhotoView.this.f13112O.m31363a(f3, f4);
                PhotoView.this.m31428a(motionEvent2);
                PhotoView.this.f13112O.m31359b();
                return super.onFling(motionEvent, motionEvent2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (PhotoView.this.f13112O.f13152a) {
                    PhotoView.this.f13112O.m31357c();
                }
                if (PhotoView.this.m31433a(f)) {
                    if (f < 0.0f && PhotoView.this.f13106I.left - f > PhotoView.this.f13104G.left) {
                        f = PhotoView.this.f13106I.left;
                    }
                    if (f > 0.0f && PhotoView.this.f13106I.right - f < PhotoView.this.f13104G.right) {
                        f = PhotoView.this.f13106I.right - PhotoView.this.f13104G.right;
                    }
                    PhotoView.this.f13127f.postTranslate(-f, 0.0f);
                    PhotoView photoView = PhotoView.this;
                    photoView.f13100C = (int) (photoView.f13100C - f);
                } else if (PhotoView.this.f13145x || PhotoView.this.f13136o || PhotoView.this.f13139r) {
                    PhotoView.this.m31434a();
                    if (!PhotoView.this.f13136o) {
                        if (f < 0.0f && PhotoView.this.f13106I.left - f > PhotoView.this.f13108K.left) {
                            PhotoView photoView2 = PhotoView.this;
                            f = photoView2.m31432a(photoView2.f13106I.left - PhotoView.this.f13108K.left, f);
                        }
                        if (f > 0.0f && PhotoView.this.f13106I.right - f < PhotoView.this.f13108K.right) {
                            PhotoView photoView3 = PhotoView.this;
                            f = photoView3.m31432a(photoView3.f13106I.right - PhotoView.this.f13108K.right, f);
                        }
                    }
                    PhotoView photoView4 = PhotoView.this;
                    photoView4.f13100C = (int) (photoView4.f13100C - f);
                    PhotoView.this.f13127f.postTranslate(-f, 0.0f);
                    PhotoView.this.f13139r = true;
                }
                if (PhotoView.this.m31416b(f2)) {
                    if (f2 < 0.0f && PhotoView.this.f13106I.top - f2 > PhotoView.this.f13104G.top) {
                        f2 = PhotoView.this.f13106I.top;
                    }
                    if (f2 > 0.0f && PhotoView.this.f13106I.bottom - f2 < PhotoView.this.f13104G.bottom) {
                        f2 = PhotoView.this.f13106I.bottom - PhotoView.this.f13104G.bottom;
                    }
                    PhotoView.this.f13127f.postTranslate(0.0f, -f2);
                    PhotoView photoView5 = PhotoView.this;
                    photoView5.f13101D = (int) (photoView5.f13101D - f2);
                } else if (PhotoView.this.f13146y || PhotoView.this.f13139r || PhotoView.this.f13136o) {
                    PhotoView.this.m31434a();
                    if (!PhotoView.this.f13136o) {
                        if (f2 < 0.0f && PhotoView.this.f13106I.top - f2 > PhotoView.this.f13108K.top) {
                            PhotoView photoView6 = PhotoView.this;
                            f2 = photoView6.m31415b(photoView6.f13106I.top - PhotoView.this.f13108K.top, f2);
                        }
                        if (f2 > 0.0f && PhotoView.this.f13106I.bottom - f2 < PhotoView.this.f13108K.bottom) {
                            PhotoView photoView7 = PhotoView.this;
                            f2 = photoView7.m31415b(photoView7.f13106I.bottom - PhotoView.this.f13108K.bottom, f2);
                        }
                    }
                    PhotoView.this.f13127f.postTranslate(0.0f, -f2);
                    PhotoView photoView8 = PhotoView.this;
                    photoView8.f13101D = (int) (photoView8.f13101D - f2);
                    PhotoView.this.f13139r = true;
                }
                PhotoView.this.m31417b();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                if (PhotoView.this.f13133l != null) {
                    PhotoView photoView = PhotoView.this;
                    photoView.postDelayed(photoView.f13120W, 250L);
                }
                if (PhotoView.this.f13134m == null) {
                    return false;
                }
                PhotoView.this.f13134m.m31366a(PhotoView.this, motionEvent.getX(), motionEvent.getY());
                return false;
            }
        };
        m31406c();
    }

    /* renamed from: a */
    public final void m31434a() {
        if (!this.f13139r) {
            m31430a(this.f13104G, this.f13106I, this.f13108K);
        }
    }

    /* renamed from: a */
    public boolean m31433a(float f) {
        if (this.f13106I.width() <= this.f13104G.width()) {
            return false;
        }
        if (f >= 0.0f || Math.round(this.f13106I.left) - f < this.f13104G.left) {
            return f <= 0.0f || ((float) Math.round(this.f13106I.right)) - f > this.f13104G.right;
        }
        return false;
    }

    /* renamed from: a */
    public final void m31418a(int[] iArr) {
        iArr[0] = iArr[0] + getLeft();
        iArr[1] = iArr[1] + getTop();
        ViewParent parent = getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getId() != 16908290) {
                iArr[0] = iArr[0] - view.getScrollX();
                iArr[1] = iArr[1] - view.getScrollY();
                iArr[0] = iArr[0] + view.getLeft();
                iArr[1] = iArr[1] + view.getTop();
                parent = view.getParent();
            } else {
                return;
            }
        }
        iArr[0] = (int) (iArr[0] + 0.5f);
        iArr[1] = (int) (iArr[1] + 0.5f);
    }

    /* renamed from: a */
    public void m31427a(ImageInfo imageInfo) {
        if (this.f13141t) {
            m31383l();
            ImageInfo info = getInfo();
            float width = imageInfo.f13093c.width() / info.f13093c.width();
            float height = imageInfo.f13093c.height() / info.f13093c.height();
            if (width < height) {
                height = width;
            }
            ViewGroup viewGroup = (ViewGroup) getParent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            RectF rectF = imageInfo.f13091a;
            float width2 = ((rectF.left + (rectF.width() / 2.0f)) - marginLayoutParams.leftMargin) - viewGroup.getPaddingLeft();
            RectF rectF2 = imageInfo.f13091a;
            float height2 = ((rectF2.top + (rectF2.height() / 2.0f)) - marginLayoutParams.topMargin) - viewGroup.getPaddingTop();
            this.f13127f.reset();
            this.f13127f.postTranslate((-this.f13105H.left) + marginLayoutParams.leftMargin + viewGroup.getPaddingLeft(), (-this.f13105H.top) + marginLayoutParams.topMargin + viewGroup.getPaddingTop());
            this.f13127f.postTranslate(((width2 - (this.f13105H.width() / 2.0f)) - marginLayoutParams.leftMargin) - viewGroup.getPaddingLeft(), ((height2 - (this.f13105H.height() / 2.0f)) - marginLayoutParams.topMargin) - viewGroup.getPaddingTop());
            this.f13127f.postScale(height, height, width2, height2);
            this.f13127f.postRotate(imageInfo.f13096f, width2, height2);
            m31417b();
            this.f13110M.set(width2, height2);
            this.f13111N.set(width2, height2);
            Transform transform = this.f13112O;
            PointF pointF = this.f13109L;
            transform.m31360a(0, 0, (int) (pointF.x - width2), (int) (pointF.y - height2));
            this.f13112O.m31358b(height, 1.0f);
            this.f13112O.m31361a((int) imageInfo.f13096f, 0);
            if (imageInfo.f13094d.width() < imageInfo.f13093c.width() || imageInfo.f13094d.height() < imageInfo.f13093c.height()) {
                float width3 = imageInfo.f13094d.width() / imageInfo.f13093c.width();
                float height3 = imageInfo.f13094d.height() / imageInfo.f13093c.height();
                if (width3 > 1.0f) {
                    width3 = 1.0f;
                }
                if (height3 > 1.0f) {
                    height3 = 1.0f;
                }
                ImageView.ScaleType scaleType = imageInfo.f13097g;
                ClipCalculate start = scaleType == ImageView.ScaleType.FIT_START ? new START() : scaleType == ImageView.ScaleType.FIT_END ? new END() : new OTHER();
                this.f13112O.m31362a(width3, height3, 1.0f - width3, 1.0f - height3, 106, start);
                Matrix matrix = this.f13129h;
                RectF rectF3 = this.f13106I;
                matrix.setScale(width3, height3, (rectF3.left + rectF3.right) / 2.0f, start.mo31365a());
                this.f13129h.mapRect(this.f13112O.f13163l, this.f13106I);
                this.f13113P = this.f13112O.f13163l;
            }
            this.f13112O.m31359b();
            return;
        }
        this.f13114Q = imageInfo;
        this.f13115R = System.currentTimeMillis();
    }
}
