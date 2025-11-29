package cc.shinichi.library.view.helper;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.davemorrissey.labs.subscaleview.ImageViewState;
import com.davemorrissey.labs.subscaleview.R;
import com.davemorrissey.labs.subscaleview.decoder.CompatDecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.DecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageRegionDecoder;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public class SubsamplingScaleImageViewDragClose extends View {
    public static final int K1 = -1;
    public static final int L1 = 0;
    public static final int M1 = 90;
    public static final int N1 = 180;
    public static final int O1 = 270;
    public static final int P1 = 1;
    public static final int Q1 = 2;
    public static final int R1 = 3;
    public static final int S1 = 1;
    public static final int T1 = 2;
    public static final int U1 = 1;
    public static final int V1 = 2;
    public static final int W1 = 3;
    public static final int X1 = 1;
    public static final int Y1 = 2;
    public static final int Z1 = 3;
    public static final int a2 = 4;
    public static final int b2 = 1;
    public static final int c2 = 2;
    public static final int d2 = 3;
    public static final int e2 = 4;
    public static final int f2 = Integer.MAX_VALUE;
    private static final String g2 = SubsamplingScaleImageViewDragClose.class.getSimpleName();
    private static final List<Integer> h2 = Arrays.asList(0, 90, 180, 270, -1);
    private static final List<Integer> i2 = Arrays.asList(1, 2, 3);
    private static final List<Integer> j2 = Arrays.asList(2, 1);
    private static final List<Integer> k2 = Arrays.asList(1, 2, 3);
    private static final List<Integer> l2 = Arrays.asList(2, 1, 3, 4);
    private static final int m2 = 1;
    private static Bitmap.Config n2;
    private int A0;
    private l A1;
    private Map<Integer, List<n>> B0;
    private View.OnLongClickListener B1;
    private boolean C0;
    private Paint C1;
    private int D0;
    private Paint D1;
    private float E0;
    private Paint E1;
    private int F0;
    private Paint F1;
    private int G0;
    private m G1;
    private int H0;
    private Matrix H1;
    private int I0;
    private RectF I1;
    private int J0;
    private int J1;
    private Executor K0;
    private boolean L0;
    private boolean M0;
    private boolean N0;
    private boolean O0;
    private float P0;
    private int Q0;
    private int R0;
    private float S0;
    private float T0;
    private PointF U0;
    private PointF V0;
    private PointF W0;
    private Float X0;
    private PointF Y0;
    private PointF Z0;
    private int a1;
    private int b1;
    private int c1;
    private float d1;
    private Rect e1;
    private Rect f1;
    private boolean g1;
    private boolean h1;
    private boolean i1;
    private int j1;
    private GestureDetector k1;
    private GestureDetector l1;
    private ImageRegionDecoder m1;
    private DecoderFactory<? extends ImageDecoder> n1;
    private final ReadWriteLock o0;
    private DecoderFactory<? extends ImageRegionDecoder> o1;
    private final float p0;
    private PointF p1;
    private final Handler q0;
    private float q1;
    private final float[] r0;
    private float r1;
    private final float[] s0;
    private boolean s1;
    private final float t0;
    private PointF t1;
    public boolean u0;
    private PointF u1;
    public boolean v0;
    private PointF v1;
    private Bitmap w0;
    private d w1;
    private boolean x0;
    private boolean x1;
    private boolean y0;
    private boolean y1;
    private Uri z0;
    private k z1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1 && SubsamplingScaleImageViewDragClose.this.B1 != null) {
                SubsamplingScaleImageViewDragClose.this.j1 = 0;
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = SubsamplingScaleImageViewDragClose.this;
                SubsamplingScaleImageViewDragClose.super.setOnLongClickListener(subsamplingScaleImageViewDragClose.B1);
                SubsamplingScaleImageViewDragClose.this.performLongClick();
                SubsamplingScaleImageViewDragClose.super.setOnLongClickListener(null);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ Context o0;

        b(Context context) {
            this.o0 = context;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (!SubsamplingScaleImageViewDragClose.this.N0 || !SubsamplingScaleImageViewDragClose.this.x1 || SubsamplingScaleImageViewDragClose.this.U0 == null) {
                return super.onDoubleTapEvent(motionEvent);
            }
            SubsamplingScaleImageViewDragClose.this.setGestureDetector(this.o0);
            if (SubsamplingScaleImageViewDragClose.this.O0) {
                SubsamplingScaleImageViewDragClose.this.p1 = new PointF(motionEvent.getX(), motionEvent.getY());
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = SubsamplingScaleImageViewDragClose.this;
                subsamplingScaleImageViewDragClose.V0 = new PointF(subsamplingScaleImageViewDragClose.U0.x, SubsamplingScaleImageViewDragClose.this.U0.y);
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose2 = SubsamplingScaleImageViewDragClose.this;
                subsamplingScaleImageViewDragClose2.T0 = subsamplingScaleImageViewDragClose2.S0;
                SubsamplingScaleImageViewDragClose.this.i1 = true;
                SubsamplingScaleImageViewDragClose.this.g1 = true;
                SubsamplingScaleImageViewDragClose.this.r1 = -1.0f;
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose3 = SubsamplingScaleImageViewDragClose.this;
                subsamplingScaleImageViewDragClose3.u1 = subsamplingScaleImageViewDragClose3.c(subsamplingScaleImageViewDragClose3.p1);
                SubsamplingScaleImageViewDragClose.this.v1 = new PointF(motionEvent.getX(), motionEvent.getY());
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose4 = SubsamplingScaleImageViewDragClose.this;
                subsamplingScaleImageViewDragClose4.t1 = new PointF(subsamplingScaleImageViewDragClose4.u1.x, SubsamplingScaleImageViewDragClose.this.u1.y);
                SubsamplingScaleImageViewDragClose.this.s1 = false;
                return false;
            }
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose5 = SubsamplingScaleImageViewDragClose.this;
            subsamplingScaleImageViewDragClose5.c(subsamplingScaleImageViewDragClose5.c(new PointF(motionEvent.getX(), motionEvent.getY())), new PointF(motionEvent.getX(), motionEvent.getY()));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (!SubsamplingScaleImageViewDragClose.this.M0 || !SubsamplingScaleImageViewDragClose.this.x1 || SubsamplingScaleImageViewDragClose.this.U0 == null || motionEvent == null || motionEvent2 == null || ((Math.abs(motionEvent.getX() - motionEvent2.getX()) <= 50.0f && Math.abs(motionEvent.getY() - motionEvent2.getY()) <= 50.0f) || ((Math.abs(f) <= 500.0f && Math.abs(f2) <= 500.0f) || SubsamplingScaleImageViewDragClose.this.g1))) {
                return super.onFling(motionEvent, motionEvent2, f, f2);
            }
            PointF pointF = new PointF(SubsamplingScaleImageViewDragClose.this.U0.x + (f * 0.25f), SubsamplingScaleImageViewDragClose.this.U0.y + (f2 * 0.25f));
            new e(SubsamplingScaleImageViewDragClose.this, new PointF(((SubsamplingScaleImageViewDragClose.this.getWidth() / 2) - pointF.x) / SubsamplingScaleImageViewDragClose.this.S0, ((SubsamplingScaleImageViewDragClose.this.getHeight() / 2) - pointF.y) / SubsamplingScaleImageViewDragClose.this.S0), (a) null).a(1).b(false).b(3).a();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            SubsamplingScaleImageViewDragClose.this.performClick();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends GestureDetector.SimpleOnGestureListener {
        c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            SubsamplingScaleImageViewDragClose.this.performClick();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private float f2859a;

        /* renamed from: b  reason: collision with root package name */
        private float f2860b;

        /* renamed from: c  reason: collision with root package name */
        private PointF f2861c;

        /* renamed from: d  reason: collision with root package name */
        private PointF f2862d;
        private PointF e;
        private PointF f;
        private PointF g;
        private long h;
        private boolean i;
        private int j;
        private int k;
        private long l;
        private j m;

        private d() {
            this.h = 500L;
            this.i = true;
            this.j = 2;
            this.k = 1;
            this.l = System.currentTimeMillis();
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public final class e {

        /* renamed from: a  reason: collision with root package name */
        private final float f2863a;

        /* renamed from: b  reason: collision with root package name */
        private final PointF f2864b;

        /* renamed from: c  reason: collision with root package name */
        private final PointF f2865c;

        /* renamed from: d  reason: collision with root package name */
        private long f2866d;
        private int e;
        private int f;
        private boolean g;
        private boolean h;
        private j i;

        /* synthetic */ e(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, float f, PointF pointF, PointF pointF2, a aVar) {
            this(f, pointF, pointF2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        public e b(boolean z) {
            this.h = z;
            return this;
        }

        /* synthetic */ e(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, float f, PointF pointF, a aVar) {
            this(f, pointF);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        public e b(int i) {
            this.f = i;
            return this;
        }

        /* synthetic */ e(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, float f, a aVar) {
            this(f);
        }

        @NonNull
        public e a(long j) {
            this.f2866d = j;
            return this;
        }

        /* synthetic */ e(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, PointF pointF, a aVar) {
            this(pointF);
        }

        @NonNull
        public e a(boolean z) {
            this.g = z;
            return this;
        }

        private e(PointF pointF) {
            this.f2866d = 500L;
            this.e = 2;
            this.f = 1;
            this.g = true;
            this.h = true;
            this.f2863a = SubsamplingScaleImageViewDragClose.this.S0;
            this.f2864b = pointF;
            this.f2865c = null;
        }

        @NonNull
        public e a(int i) {
            if (SubsamplingScaleImageViewDragClose.j2.contains(Integer.valueOf(i))) {
                this.e = i;
                return this;
            }
            throw new IllegalArgumentException("Unknown easing type: " + i);
        }

        @NonNull
        public e a(j jVar) {
            this.i = jVar;
            return this;
        }

        public void a() {
            PointF pointF;
            if (!(SubsamplingScaleImageViewDragClose.this.w1 == null || SubsamplingScaleImageViewDragClose.this.w1.m == null)) {
                try {
                    SubsamplingScaleImageViewDragClose.this.w1.m.onInterruptedByNewAnim();
                } catch (Exception e) {
                    Log.w(SubsamplingScaleImageViewDragClose.g2, "Error thrown by animation listener", e);
                }
            }
            int paddingLeft = SubsamplingScaleImageViewDragClose.this.getPaddingLeft() + (((SubsamplingScaleImageViewDragClose.this.getWidth() - SubsamplingScaleImageViewDragClose.this.getPaddingRight()) - SubsamplingScaleImageViewDragClose.this.getPaddingLeft()) / 2);
            int paddingTop = SubsamplingScaleImageViewDragClose.this.getPaddingTop() + (((SubsamplingScaleImageViewDragClose.this.getHeight() - SubsamplingScaleImageViewDragClose.this.getPaddingBottom()) - SubsamplingScaleImageViewDragClose.this.getPaddingTop()) / 2);
            float c2 = SubsamplingScaleImageViewDragClose.this.c(this.f2863a);
            if (this.h) {
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = SubsamplingScaleImageViewDragClose.this;
                PointF pointF2 = this.f2864b;
                pointF = subsamplingScaleImageViewDragClose.a(pointF2.x, pointF2.y, c2, new PointF());
            } else {
                pointF = this.f2864b;
            }
            SubsamplingScaleImageViewDragClose.this.w1 = new d(null);
            SubsamplingScaleImageViewDragClose.this.w1.f2859a = SubsamplingScaleImageViewDragClose.this.S0;
            SubsamplingScaleImageViewDragClose.this.w1.f2860b = c2;
            SubsamplingScaleImageViewDragClose.this.w1.l = System.currentTimeMillis();
            SubsamplingScaleImageViewDragClose.this.w1.e = pointF;
            SubsamplingScaleImageViewDragClose.this.w1.f2861c = SubsamplingScaleImageViewDragClose.this.getCenter();
            SubsamplingScaleImageViewDragClose.this.w1.f2862d = pointF;
            SubsamplingScaleImageViewDragClose.this.w1.f = SubsamplingScaleImageViewDragClose.this.b(pointF);
            SubsamplingScaleImageViewDragClose.this.w1.g = new PointF(paddingLeft, paddingTop);
            SubsamplingScaleImageViewDragClose.this.w1.h = this.f2866d;
            SubsamplingScaleImageViewDragClose.this.w1.i = this.g;
            SubsamplingScaleImageViewDragClose.this.w1.j = this.e;
            SubsamplingScaleImageViewDragClose.this.w1.k = this.f;
            SubsamplingScaleImageViewDragClose.this.w1.l = System.currentTimeMillis();
            SubsamplingScaleImageViewDragClose.this.w1.m = this.i;
            PointF pointF3 = this.f2865c;
            if (pointF3 != null) {
                float f = pointF3.x - (SubsamplingScaleImageViewDragClose.this.w1.f2861c.x * c2);
                float f2 = this.f2865c.y - (SubsamplingScaleImageViewDragClose.this.w1.f2861c.y * c2);
                m mVar = new m(c2, new PointF(f, f2), null);
                SubsamplingScaleImageViewDragClose.this.a(true, mVar);
                SubsamplingScaleImageViewDragClose.this.w1.g = new PointF(this.f2865c.x + (mVar.f2871a.x - f), this.f2865c.y + (mVar.f2871a.y - f2));
            }
            SubsamplingScaleImageViewDragClose.this.invalidate();
        }

        private e(float f) {
            this.f2866d = 500L;
            this.e = 2;
            this.f = 1;
            this.g = true;
            this.h = true;
            this.f2863a = f;
            this.f2864b = SubsamplingScaleImageViewDragClose.this.getCenter();
            this.f2865c = null;
        }

        private e(float f, PointF pointF) {
            this.f2866d = 500L;
            this.e = 2;
            this.f = 1;
            this.g = true;
            this.h = true;
            this.f2863a = f;
            this.f2864b = pointF;
            this.f2865c = null;
        }

        private e(float f, PointF pointF, PointF pointF2) {
            this.f2866d = 500L;
            this.e = 2;
            this.f = 1;
            this.g = true;
            this.h = true;
            this.f2863a = f;
            this.f2864b = pointF;
            this.f2865c = pointF2;
        }
    }

    /* loaded from: classes.dex */
    public static class g implements j {
        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.j
        public void onComplete() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.j
        public void onInterruptedByNewAnim() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.j
        public void onInterruptedByUser() {
        }
    }

    /* loaded from: classes.dex */
    public static class h implements k {
        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.k
        public void onImageLoadError(Exception exc) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.k
        public void onImageLoaded() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.k
        public void onPreviewLoadError(Exception exc) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.k
        public void onPreviewReleased() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.k
        public void onReady() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.k
        public void onTileLoadError(Exception exc) {
        }
    }

    /* loaded from: classes.dex */
    public static class i implements l {
        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.l
        public void onCenterChanged(PointF pointF, int i) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.l
        public void onScaleChanged(float f, int i) {
        }
    }

    /* loaded from: classes.dex */
    public interface j {
        void onComplete();

        void onInterruptedByNewAnim();

        void onInterruptedByUser();
    }

    /* loaded from: classes.dex */
    public interface k {
        void onImageLoadError(Exception exc);

        void onImageLoaded();

        void onPreviewLoadError(Exception exc);

        void onPreviewReleased();

        void onReady();

        void onTileLoadError(Exception exc);
    }

    /* loaded from: classes.dex */
    public interface l {
        void onCenterChanged(PointF pointF, int i);

        void onScaleChanged(float f, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class m {

        /* renamed from: a  reason: collision with root package name */
        private final PointF f2871a;

        /* renamed from: b  reason: collision with root package name */
        private float f2872b;

        /* synthetic */ m(float f, PointF pointF, a aVar) {
            this(f, pointF);
        }

        private m(float f, PointF pointF) {
            this.f2872b = f;
            this.f2871a = pointF;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class n {

        /* renamed from: a  reason: collision with root package name */
        private Rect f2873a;

        /* renamed from: b  reason: collision with root package name */
        private int f2874b;

        /* renamed from: c  reason: collision with root package name */
        private Bitmap f2875c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f2876d;
        private boolean e;
        private Rect f;
        private Rect g;

        private n() {
        }

        /* synthetic */ n(a aVar) {
            this();
        }
    }

    public SubsamplingScaleImageViewDragClose(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int resourceId;
        String string;
        this.o0 = new ReentrantReadWriteLock(true);
        this.r0 = new float[8];
        this.s0 = new float[8];
        this.D0 = 0;
        this.E0 = 2.0f;
        this.F0 = -1;
        this.G0 = 1;
        this.H0 = 1;
        this.I0 = Integer.MAX_VALUE;
        this.J0 = Integer.MAX_VALUE;
        this.K0 = AsyncTask.THREAD_POOL_EXECUTOR;
        this.L0 = true;
        this.M0 = true;
        this.N0 = true;
        this.O0 = true;
        this.P0 = 1.0f;
        this.Q0 = 1;
        this.R0 = CropImageView.U0;
        this.d1 = r();
        this.n1 = new CompatDecoderFactory(SkiaImageDecoder.class);
        this.o1 = new CompatDecoderFactory(SkiaImageRegionDecoder.class);
        this.t0 = getResources().getDisplayMetrics().density;
        setMinimumDpi(160);
        setDoubleTapZoomDpi(160);
        setMinimumTileDpi(320);
        setGestureDetector(context);
        this.J1 = ViewConfiguration.get(context).getScaledPagingTouchSlop();
        this.q0 = new Handler(new a());
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.SubsamplingScaleImageView);
            if (obtainStyledAttributes.hasValue(R.styleable.SubsamplingScaleImageView_assetName) && (string = obtainStyledAttributes.getString(R.styleable.SubsamplingScaleImageView_assetName)) != null && string.length() > 0) {
                setImage(cc.shinichi.library.view.helper.a.a(string).j());
            }
            if (obtainStyledAttributes.hasValue(R.styleable.SubsamplingScaleImageView_src) && (resourceId = obtainStyledAttributes.getResourceId(R.styleable.SubsamplingScaleImageView_src, 0)) > 0) {
                setImage(cc.shinichi.library.view.helper.a.a(resourceId).j());
            }
            if (obtainStyledAttributes.hasValue(R.styleable.SubsamplingScaleImageView_panEnabled)) {
                setPanEnabled(obtainStyledAttributes.getBoolean(R.styleable.SubsamplingScaleImageView_panEnabled, true));
            }
            if (obtainStyledAttributes.hasValue(R.styleable.SubsamplingScaleImageView_zoomEnabled)) {
                setZoomEnabled(obtainStyledAttributes.getBoolean(R.styleable.SubsamplingScaleImageView_zoomEnabled, true));
            }
            if (obtainStyledAttributes.hasValue(R.styleable.SubsamplingScaleImageView_quickScaleEnabled)) {
                setQuickScaleEnabled(obtainStyledAttributes.getBoolean(R.styleable.SubsamplingScaleImageView_quickScaleEnabled, true));
            }
            if (obtainStyledAttributes.hasValue(R.styleable.SubsamplingScaleImageView_tileBackgroundColor)) {
                setTileBackgroundColor(obtainStyledAttributes.getColor(R.styleable.SubsamplingScaleImageView_tileBackgroundColor, Color.argb(0, 0, 0, 0)));
            }
            obtainStyledAttributes.recycle();
        }
        this.p0 = TypedValue.applyDimension(1, 20.0f, context.getResources().getDisplayMetrics());
    }

    private float a(long j3, float f3, float f4, long j4) {
        float f5;
        float f6 = ((float) j3) / (((float) j4) / 2.0f);
        if (f6 < 1.0f) {
            f5 = (f4 / 2.0f) * f6;
        } else {
            float f7 = f6 - 1.0f;
            f5 = (-f4) / 2.0f;
            f6 = (f7 * (f7 - 2.0f)) - 1.0f;
        }
        return (f5 * f6) + f3;
    }

    private float b(long j3, float f3, float f4, long j4) {
        float f5 = ((float) j3) / ((float) j4);
        return ((-f4) * f5 * (f5 - 2.0f)) + f3;
    }

    public static Bitmap.Config getPreferredBitmapConfig() {
        return n2;
    }

    @AnyThread
    private int getRequiredRotation() {
        int i3 = this.D0;
        return i3 == -1 ? this.c1 : i3;
    }

    private void p() {
        if (this.C1 == null) {
            this.C1 = new Paint();
            this.C1.setAntiAlias(true);
            this.C1.setFilterBitmap(true);
            this.C1.setDither(true);
        }
        if ((this.D1 == null || this.E1 == null) && this.C0) {
            this.D1 = new Paint();
            this.D1.setTextSize(a(12));
            this.D1.setColor(-65281);
            this.D1.setStyle(Paint.Style.FILL);
            this.E1 = new Paint();
            this.E1.setColor(-65281);
            this.E1.setStyle(Paint.Style.STROKE);
            this.E1.setStrokeWidth(a(1));
        }
    }

    private boolean q() {
        boolean z = true;
        if (!(this.w0 == null || this.x0)) {
            return true;
        }
        Map<Integer, List<n>> map = this.B0;
        if (map == null) {
            return false;
        }
        for (Map.Entry<Integer, List<n>> entry : map.entrySet()) {
            if (entry.getKey().intValue() == this.A0) {
                for (n nVar : entry.getValue()) {
                    if (nVar.f2876d || nVar.f2875c == null) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    private float r() {
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i3 = this.H0;
        if (i3 == 2 || i3 == 4) {
            return Math.max((getWidth() - paddingLeft) / v(), (getHeight() - paddingBottom) / u());
        }
        if (i3 == 3) {
            float f3 = this.d1;
            if (f3 > 0.0f) {
                return f3;
            }
        }
        return Math.min((getWidth() - paddingLeft) / v(), (getHeight() - paddingBottom) / u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void s() {
        a("onTileLoaded", new Object[0]);
        o();
        n();
        if (q() && this.w0 != null) {
            if (!this.y0) {
                this.w0.recycle();
            }
            this.w0 = null;
            if (this.z1 != null && this.y0) {
                this.z1.onPreviewReleased();
            }
            this.x0 = false;
            this.y0 = false;
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGestureDetector(Context context) {
        this.k1 = new GestureDetector(context, new b(context));
        this.l1 = new GestureDetector(context, new c());
    }

    public static void setPreferredBitmapConfig(Bitmap.Config config) {
        n2 = config;
    }

    private void t() {
        Float f3;
        if (getWidth() != 0 && getHeight() != 0 && this.a1 > 0 && this.b1 > 0) {
            if (!(this.Y0 == null || (f3 = this.X0) == null)) {
                this.S0 = f3.floatValue();
                if (this.U0 == null) {
                    this.U0 = new PointF();
                }
                this.U0.x = (getWidth() / 2) - (this.S0 * this.Y0.x);
                this.U0.y = (getHeight() / 2) - (this.S0 * this.Y0.y);
                this.Y0 = null;
                this.X0 = null;
                a(true);
                b(true);
            }
            a(false);
        }
    }

    private int u() {
        int requiredRotation = getRequiredRotation();
        if (requiredRotation == 90 || requiredRotation == 270) {
            return this.a1;
        }
        return this.b1;
    }

    private int v() {
        int requiredRotation = getRequiredRotation();
        if (requiredRotation == 90 || requiredRotation == 270) {
            return this.b1;
        }
        return this.a1;
    }

    public final int getAppliedOrientation() {
        return getRequiredRotation();
    }

    @Nullable
    public final PointF getCenter() {
        return b(getWidth() / 2, getHeight() / 2);
    }

    public float getMaxScale() {
        return this.E0;
    }

    public int getMaxTouchCount() {
        return this.j1;
    }

    public final float getMinScale() {
        return r();
    }

    public final int getOrientation() {
        return this.D0;
    }

    public final int getSHeight() {
        return this.b1;
    }

    public final int getSWidth() {
        return this.a1;
    }

    public final float getScale() {
        return this.S0;
    }

    @Nullable
    public final ImageViewState getState() {
        if (this.U0 == null || this.a1 <= 0 || this.b1 <= 0) {
            return null;
        }
        return new ImageViewState(getScale(), getCenter(), getOrientation());
    }

    protected void h() {
    }

    protected void i() {
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i3;
        int i4;
        Bitmap bitmap;
        float f3;
        int i5;
        int i6;
        int i7;
        super.onDraw(canvas);
        p();
        if (!(this.a1 == 0 || this.b1 == 0 || getWidth() == 0 || getHeight() == 0)) {
            if (this.B0 == null && this.m1 != null) {
                a(a(canvas));
            }
            if (o()) {
                t();
                d dVar = this.w1;
                if (!(dVar == null || dVar.f == null)) {
                    float f4 = this.S0;
                    if (this.W0 == null) {
                        this.W0 = new PointF(0.0f, 0.0f);
                    }
                    this.W0.set(this.U0);
                    long currentTimeMillis = System.currentTimeMillis() - this.w1.l;
                    boolean z = currentTimeMillis > this.w1.h;
                    long min = Math.min(currentTimeMillis, this.w1.h);
                    this.S0 = a(this.w1.j, min, this.w1.f2859a, this.w1.f2860b - this.w1.f2859a, this.w1.h);
                    float a3 = a(this.w1.j, min, this.w1.f.x, this.w1.g.x - this.w1.f.x, this.w1.h);
                    float a4 = a(this.w1.j, min, this.w1.f.y, this.w1.g.y - this.w1.f.y, this.w1.h);
                    this.U0.x -= d(this.w1.f2862d.x) - a3;
                    this.U0.y -= e(this.w1.f2862d.y) - a4;
                    a(z || this.w1.f2859a == this.w1.f2860b);
                    a(f4, this.W0, this.w1.k);
                    b(z);
                    if (z) {
                        if (this.w1.m != null) {
                            try {
                                this.w1.m.onComplete();
                            } catch (Exception e3) {
                                Log.w(g2, "Error thrown by animation listener", e3);
                            }
                        }
                        this.w1 = null;
                    }
                    invalidate();
                }
                if (this.B0 == null || !q()) {
                    i4 = 15;
                    i3 = 5;
                    if (this.w0 != null) {
                        float f5 = this.S0;
                        if (this.x0) {
                            f5 *= this.a1 / bitmap.getWidth();
                            f3 = this.S0 * (this.b1 / this.w0.getHeight());
                        } else {
                            f3 = f5;
                        }
                        if (this.H1 == null) {
                            this.H1 = new Matrix();
                        }
                        this.H1.reset();
                        this.H1.postScale(f5, f3);
                        this.H1.postRotate(getRequiredRotation());
                        Matrix matrix = this.H1;
                        PointF pointF = this.U0;
                        matrix.postTranslate(pointF.x, pointF.y);
                        if (getRequiredRotation() == 180) {
                            Matrix matrix2 = this.H1;
                            float f6 = this.S0;
                            matrix2.postTranslate(this.a1 * f6, f6 * this.b1);
                        } else if (getRequiredRotation() == 90) {
                            this.H1.postTranslate(this.S0 * this.b1, 0.0f);
                        } else if (getRequiredRotation() == 270) {
                            this.H1.postTranslate(0.0f, this.S0 * this.a1);
                        }
                        if (this.F1 != null) {
                            if (this.I1 == null) {
                                this.I1 = new RectF();
                            }
                            RectF rectF = this.I1;
                            float width = this.x0 ? this.w0.getWidth() : this.a1;
                            if (this.x0) {
                                i5 = this.w0.getHeight();
                            } else {
                                i5 = this.b1;
                            }
                            rectF.set(0.0f, 0.0f, width, i5);
                            this.H1.mapRect(this.I1);
                            canvas.drawRect(this.I1, this.F1);
                        }
                        canvas.drawBitmap(this.w0, this.H1, this.C1);
                    }
                } else {
                    int min2 = Math.min(this.A0, b(this.S0));
                    boolean z2 = false;
                    for (Map.Entry<Integer, List<n>> entry : this.B0.entrySet()) {
                        if (entry.getKey().intValue() == min2) {
                            for (n nVar : entry.getValue()) {
                                if (nVar.e && (nVar.f2876d || nVar.f2875c == null)) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    for (Map.Entry<Integer, List<n>> entry2 : this.B0.entrySet()) {
                        if (entry2.getKey().intValue() == min2 || z2) {
                            for (n nVar2 : entry2.getValue()) {
                                c(nVar2.f2873a, nVar2.f);
                                if (nVar2.f2876d || nVar2.f2875c == null) {
                                    i7 = 15;
                                    i6 = 5;
                                    if (nVar2.f2876d && this.C0) {
                                        canvas.drawText("LOADING", nVar2.f.left + a(5), nVar2.f.top + a(35), this.D1);
                                    }
                                } else {
                                    if (this.F1 != null) {
                                        canvas.drawRect(nVar2.f, this.F1);
                                    }
                                    if (this.H1 == null) {
                                        this.H1 = new Matrix();
                                    }
                                    this.H1.reset();
                                    i6 = 5;
                                    i7 = 15;
                                    a(this.r0, 0.0f, 0.0f, nVar2.f2875c.getWidth(), 0.0f, nVar2.f2875c.getWidth(), nVar2.f2875c.getHeight(), 0.0f, nVar2.f2875c.getHeight());
                                    if (getRequiredRotation() == 0) {
                                        a(this.s0, nVar2.f.left, nVar2.f.top, nVar2.f.right, nVar2.f.top, nVar2.f.right, nVar2.f.bottom, nVar2.f.left, nVar2.f.bottom);
                                    } else if (getRequiredRotation() == 90) {
                                        a(this.s0, nVar2.f.right, nVar2.f.top, nVar2.f.right, nVar2.f.bottom, nVar2.f.left, nVar2.f.bottom, nVar2.f.left, nVar2.f.top);
                                    } else if (getRequiredRotation() == 180) {
                                        a(this.s0, nVar2.f.right, nVar2.f.bottom, nVar2.f.left, nVar2.f.bottom, nVar2.f.left, nVar2.f.top, nVar2.f.right, nVar2.f.top);
                                    } else if (getRequiredRotation() == 270) {
                                        a(this.s0, nVar2.f.left, nVar2.f.bottom, nVar2.f.left, nVar2.f.top, nVar2.f.right, nVar2.f.top, nVar2.f.right, nVar2.f.bottom);
                                    }
                                    this.H1.setPolyToPoly(this.r0, 0, this.s0, 0, 4);
                                    canvas.drawBitmap(nVar2.f2875c, this.H1, this.C1);
                                    if (this.C0) {
                                        canvas.drawRect(nVar2.f, this.E1);
                                    }
                                }
                                if (nVar2.e && this.C0) {
                                    canvas.drawText("ISS " + nVar2.f2874b + " RECT " + nVar2.f2873a.top + "," + nVar2.f2873a.left + "," + nVar2.f2873a.bottom + "," + nVar2.f2873a.right, nVar2.f.left + a(i6), nVar2.f.top + a(i7), this.D1);
                                }
                            }
                        }
                    }
                    i4 = 15;
                    i3 = 5;
                }
                if (this.C0) {
                    canvas.drawText("Scale: " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.S0)) + " (" + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(r())) + " - " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.E0)) + ")", a(i3), a(i4), this.D1);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Translate: ");
                    sb.append(String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.U0.x)));
                    sb.append(":");
                    sb.append(String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.U0.y)));
                    canvas.drawText(sb.toString(), (float) a(i3), (float) a(30), this.D1);
                    PointF center = getCenter();
                    canvas.drawText("Source center: " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(center.x)) + ":" + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(center.y)), a(i3), a(45), this.D1);
                    d dVar2 = this.w1;
                    if (dVar2 != null) {
                        PointF b3 = b(dVar2.f2861c);
                        PointF b4 = b(this.w1.e);
                        PointF b5 = b(this.w1.f2862d);
                        canvas.drawCircle(b3.x, b3.y, a(10), this.E1);
                        this.E1.setColor(androidx.core.d.b.a.f878c);
                        canvas.drawCircle(b4.x, b4.y, a(20), this.E1);
                        this.E1.setColor(-16776961);
                        canvas.drawCircle(b5.x, b5.y, a(25), this.E1);
                        this.E1.setColor(-16711681);
                        canvas.drawCircle(getWidth() / 2, getHeight() / 2, a(30), this.E1);
                    }
                    if (this.p1 != null) {
                        this.E1.setColor(androidx.core.d.b.a.f878c);
                        PointF pointF2 = this.p1;
                        canvas.drawCircle(pointF2.x, pointF2.y, a(20), this.E1);
                    }
                    if (this.u1 != null) {
                        this.E1.setColor(-16776961);
                        canvas.drawCircle(d(this.u1.x), e(this.u1.y), a(35), this.E1);
                    }
                    if (this.v1 != null && this.i1) {
                        this.E1.setColor(-16711681);
                        PointF pointF3 = this.v1;
                        canvas.drawCircle(pointF3.x, pointF3.y, a(30), this.E1);
                    }
                    this.E1.setColor(-65281);
                }
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        boolean z = true;
        boolean z2 = mode != 1073741824;
        if (mode2 == 1073741824) {
            z = false;
        }
        if (this.a1 > 0 && this.b1 > 0) {
            if (z2 && z) {
                size = v();
                size2 = u();
            } else if (z) {
                size2 = (int) ((u() / v()) * size);
            } else if (z2) {
                size = (int) ((v() / u()) * size2);
            }
        }
        setMeasuredDimension(Math.max(size, getSuggestedMinimumWidth()), Math.max(size2, getSuggestedMinimumHeight()));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        a("onSizeChanged %dx%d -> %dx%d", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i3), Integer.valueOf(i4));
        PointF center = getCenter();
        if (this.x1 && center != null) {
            this.w1 = null;
            this.X0 = Float.valueOf(this.S0);
            this.Y0 = center;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        d dVar = this.w1;
        if (dVar == null || dVar.i) {
            d dVar2 = this.w1;
            if (!(dVar2 == null || dVar2.m == null)) {
                try {
                    this.w1.m.onInterruptedByUser();
                } catch (Exception e3) {
                    Log.w(g2, "Error thrown by animation listener", e3);
                }
            }
            this.w1 = null;
            if (this.U0 == null) {
                GestureDetector gestureDetector2 = this.l1;
                if (gestureDetector2 != null) {
                    gestureDetector2.onTouchEvent(motionEvent);
                }
                return true;
            } else if (this.i1 || ((gestureDetector = this.k1) != null && !gestureDetector.onTouchEvent(motionEvent))) {
                if (this.V0 == null) {
                    this.V0 = new PointF(0.0f, 0.0f);
                }
                if (this.W0 == null) {
                    this.W0 = new PointF(0.0f, 0.0f);
                }
                if (this.p1 == null) {
                    this.p1 = new PointF(0.0f, 0.0f);
                }
                float f3 = this.S0;
                this.W0.set(this.U0);
                boolean a3 = a(motionEvent);
                a(f3, this.W0, 2);
                return a3 || super.onTouchEvent(motionEvent);
            } else {
                this.g1 = false;
                this.h1 = false;
                this.j1 = 0;
                return true;
            }
        } else {
            c(true);
            return true;
        }
    }

    public final void setBitmapDecoderClass(@NonNull Class<? extends ImageDecoder> cls) {
        if (cls != null) {
            this.n1 = new CompatDecoderFactory(cls);
            return;
        }
        throw new IllegalArgumentException("Decoder class cannot be set to null");
    }

    public final void setBitmapDecoderFactory(@NonNull DecoderFactory<? extends ImageDecoder> decoderFactory) {
        if (decoderFactory != null) {
            this.n1 = decoderFactory;
            return;
        }
        throw new IllegalArgumentException("Decoder factory cannot be set to null");
    }

    public final void setDebug(boolean z) {
        this.C0 = z;
    }

    public final void setDoubleTapZoomDpi(int i3) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setDoubleTapZoomScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i3);
    }

    public final void setDoubleTapZoomDuration(int i3) {
        this.R0 = Math.max(0, i3);
    }

    public final void setDoubleTapZoomScale(float f3) {
        this.P0 = f3;
    }

    public final void setDoubleTapZoomStyle(int i3) {
        if (i2.contains(Integer.valueOf(i3))) {
            this.Q0 = i3;
            return;
        }
        throw new IllegalArgumentException("Invalid zoom style: " + i3);
    }

    public void setEagerLoadingEnabled(boolean z) {
        this.L0 = z;
    }

    public void setExecutor(@NonNull Executor executor) {
        if (executor != null) {
            this.K0 = executor;
            return;
        }
        throw new NullPointerException("Executor must not be null");
    }

    public final void setImage(@NonNull cc.shinichi.library.view.helper.a aVar) {
        a(aVar, (cc.shinichi.library.view.helper.a) null, (ImageViewState) null);
    }

    public final void setMaxScale(float f3) {
        this.E0 = f3;
    }

    public void setMaxTileSize(int i3) {
        this.I0 = i3;
        this.J0 = i3;
    }

    public final void setMaximumDpi(int i3) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMinScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i3);
    }

    public final void setMinScale(float f3) {
        this.d1 = f3;
    }

    public final void setMinimumDpi(int i3) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMaxScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i3);
    }

    public final void setMinimumScaleType(int i3) {
        if (l2.contains(Integer.valueOf(i3))) {
            this.H0 = i3;
            if (f()) {
                a(true);
                invalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid scale type: " + i3);
    }

    public void setMinimumTileDpi(int i3) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.F0 = (int) Math.min((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f, i3);
        if (f()) {
            d(false);
            invalidate();
        }
    }

    public void setOnImageEventListener(k kVar) {
        this.z1 = kVar;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.B1 = onLongClickListener;
    }

    public void setOnStateChangedListener(l lVar) {
        this.A1 = lVar;
    }

    public final void setOrientation(int i3) {
        if (h2.contains(Integer.valueOf(i3))) {
            this.D0 = i3;
            d(false);
            invalidate();
            requestLayout();
            return;
        }
        throw new IllegalArgumentException("Invalid orientation: " + i3);
    }

    public final void setPanEnabled(boolean z) {
        PointF pointF;
        this.M0 = z;
        if (!z && (pointF = this.U0) != null) {
            pointF.x = (getWidth() / 2) - (this.S0 * (v() / 2));
            this.U0.y = (getHeight() / 2) - (this.S0 * (u() / 2));
            if (f()) {
                b(true);
                invalidate();
            }
        }
    }

    public final void setPanLimit(int i3) {
        if (k2.contains(Integer.valueOf(i3))) {
            this.G0 = i3;
            if (f()) {
                a(true);
                invalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid pan limit: " + i3);
    }

    public final void setQuickScaleEnabled(boolean z) {
        this.O0 = z;
    }

    public final void setRegionDecoderClass(@NonNull Class<? extends ImageRegionDecoder> cls) {
        if (cls != null) {
            this.o1 = new CompatDecoderFactory(cls);
            return;
        }
        throw new IllegalArgumentException("Decoder class cannot be set to null");
    }

    public final void setRegionDecoderFactory(@NonNull DecoderFactory<? extends ImageRegionDecoder> decoderFactory) {
        if (decoderFactory != null) {
            this.o1 = decoderFactory;
            return;
        }
        throw new IllegalArgumentException("Decoder factory cannot be set to null");
    }

    public final void setTileBackgroundColor(int i3) {
        if (Color.alpha(i3) == 0) {
            this.F1 = null;
        } else {
            this.F1 = new Paint();
            this.F1.setStyle(Paint.Style.FILL);
            this.F1.setColor(i3);
        }
        invalidate();
    }

    public final void setZoomEnabled(boolean z) {
        this.N0 = z;
    }

    private float f(float f3) {
        PointF pointF = this.U0;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f3 - pointF.x) / this.S0;
    }

    private float g(float f3) {
        PointF pointF = this.U0;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f3 - pointF.y) / this.S0;
    }

    private boolean n() {
        boolean q = q();
        if (!this.y1 && q) {
            t();
            this.y1 = true;
            h();
            k kVar = this.z1;
            if (kVar != null) {
                kVar.onImageLoaded();
            }
        }
        return q;
    }

    private boolean o() {
        boolean z = getWidth() > 0 && getHeight() > 0 && this.a1 > 0 && this.b1 > 0 && (this.w0 != null || q());
        if (!this.x1 && z) {
            t();
            this.x1 = true;
            i();
            k kVar = this.z1;
            if (kVar != null) {
                kVar.onReady();
            }
        }
        return z;
    }

    public void j() {
        d(true);
        this.C1 = null;
        this.D1 = null;
        this.E1 = null;
        this.F1 = null;
    }

    public final void k() {
        this.w1 = null;
        this.X0 = Float.valueOf(c(0.0f));
        if (f()) {
            this.Y0 = new PointF(v() / 2, u() / 2);
        } else {
            this.Y0 = new PointF(0.0f, 0.0f);
        }
        invalidate();
    }

    /* JADX WARN: Finally extract failed */
    private void d(boolean z) {
        k kVar;
        a("reset newImage=" + z, new Object[0]);
        this.S0 = 0.0f;
        this.T0 = 0.0f;
        this.U0 = null;
        this.V0 = null;
        this.W0 = null;
        this.X0 = Float.valueOf(0.0f);
        this.Y0 = null;
        this.Z0 = null;
        this.g1 = false;
        this.h1 = false;
        this.i1 = false;
        this.j1 = 0;
        this.A0 = 0;
        this.p1 = null;
        this.q1 = 0.0f;
        this.r1 = 0.0f;
        this.s1 = false;
        this.u1 = null;
        this.t1 = null;
        this.v1 = null;
        this.w1 = null;
        this.G1 = null;
        this.H1 = null;
        this.I1 = null;
        if (z) {
            this.z0 = null;
            this.o0.writeLock().lock();
            try {
                if (this.m1 != null) {
                    this.m1.recycle();
                    this.m1 = null;
                }
                this.o0.writeLock().unlock();
                Bitmap bitmap = this.w0;
                if (bitmap != null && !this.y0) {
                    bitmap.recycle();
                }
                if (!(this.w0 == null || !this.y0 || (kVar = this.z1) == null)) {
                    kVar.onPreviewReleased();
                }
                this.a1 = 0;
                this.b1 = 0;
                this.c1 = 0;
                this.e1 = null;
                this.f1 = null;
                this.x1 = false;
                this.y1 = false;
                this.w0 = null;
                this.x0 = false;
                this.y0 = false;
            } catch (Throwable th) {
                this.o0.writeLock().unlock();
                throw th;
            }
        }
        Map<Integer, List<n>> map = this.B0;
        if (map != null) {
            for (Map.Entry<Integer, List<n>> entry : map.entrySet()) {
                for (n nVar : entry.getValue()) {
                    nVar.e = false;
                    if (nVar.f2875c != null) {
                        nVar.f2875c.recycle();
                        nVar.f2875c = null;
                    }
                }
            }
            this.B0 = null;
        }
        setGestureDetector(getContext());
    }

    private float e(float f3) {
        PointF pointF = this.U0;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f3 * this.S0) + pointF.y;
    }

    public final boolean f() {
        return this.x1;
    }

    public final boolean g() {
        return this.N0;
    }

    private void c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public final boolean e() {
        return this.O0;
    }

    private void b(boolean z) {
        if (!(this.m1 == null || this.B0 == null)) {
            int min = Math.min(this.A0, b(this.S0));
            for (Map.Entry<Integer, List<n>> entry : this.B0.entrySet()) {
                for (n nVar : entry.getValue()) {
                    if (nVar.f2874b < min || (nVar.f2874b > min && nVar.f2874b != this.A0)) {
                        nVar.e = false;
                        if (nVar.f2875c != null) {
                            nVar.f2875c.recycle();
                            nVar.f2875c = null;
                        }
                    }
                    if (nVar.f2874b == min) {
                        if (a(nVar)) {
                            nVar.e = true;
                            if (!nVar.f2876d && nVar.f2875c == null && z) {
                                a(new o(this, this.m1, nVar));
                            }
                        } else if (nVar.f2874b != this.A0) {
                            nVar.e = false;
                            if (nVar.f2875c != null) {
                                nVar.f2875c.recycle();
                                nVar.f2875c = null;
                            }
                        }
                    } else if (nVar.f2874b == this.A0) {
                        nVar.e = true;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(PointF pointF, PointF pointF2) {
        if (!this.M0) {
            PointF pointF3 = this.Z0;
            if (pointF3 != null) {
                pointF.x = pointF3.x;
                pointF.y = pointF3.y;
            } else {
                pointF.x = v() / 2;
                pointF.y = u() / 2;
            }
        }
        float min = Math.min(this.E0, this.P0);
        float f3 = this.S0;
        boolean z = ((double) f3) <= ((double) min) * 0.9d || f3 == this.d1;
        if (!z) {
            min = r();
        }
        int i3 = this.Q0;
        if (i3 == 3) {
            b(min, pointF);
        } else if (i3 == 2 || !z || !this.M0) {
            new e(this, min, pointF, (a) null).a(false).a(this.R0).b(4).a();
        } else if (i3 == 1) {
            new e(this, min, pointF, pointF2, null).a(false).a(this.R0).b(4).a();
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f extends AsyncTask<Void, Void, Integer> {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<SubsamplingScaleImageViewDragClose> f2867a;

        /* renamed from: b  reason: collision with root package name */
        private final WeakReference<Context> f2868b;

        /* renamed from: c  reason: collision with root package name */
        private final WeakReference<DecoderFactory<? extends ImageDecoder>> f2869c;

        /* renamed from: d  reason: collision with root package name */
        private final Uri f2870d;
        private final boolean e;
        private Bitmap f;
        private Exception g;

        f(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, Context context, DecoderFactory<? extends ImageDecoder> decoderFactory, Uri uri, boolean z) {
            this.f2867a = new WeakReference<>(subsamplingScaleImageViewDragClose);
            this.f2868b = new WeakReference<>(context);
            this.f2869c = new WeakReference<>(decoderFactory);
            this.f2870d = uri;
            this.e = z;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Integer doInBackground(Void... voidArr) {
            try {
                String uri = this.f2870d.toString();
                Context context = this.f2868b.get();
                DecoderFactory<? extends ImageDecoder> decoderFactory = this.f2869c.get();
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f2867a.get();
                if (context == null || decoderFactory == null || subsamplingScaleImageViewDragClose == null) {
                    return null;
                }
                subsamplingScaleImageViewDragClose.a("BitmapLoadTask.doInBackground", new Object[0]);
                this.f = ((ImageDecoder) decoderFactory.make()).decode(context, this.f2870d);
                return Integer.valueOf(subsamplingScaleImageViewDragClose.a(context, uri));
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageViewDragClose.g2, "Failed to load bitmap", e);
                this.g = e;
                return null;
            } catch (OutOfMemoryError e2) {
                Log.e(SubsamplingScaleImageViewDragClose.g2, "Failed to load bitmap - OutOfMemoryError", e2);
                this.g = new RuntimeException(e2);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Integer num) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f2867a.get();
            if (subsamplingScaleImageViewDragClose != null) {
                Bitmap bitmap = this.f;
                if (bitmap == null || num == null) {
                    if (this.g != null && subsamplingScaleImageViewDragClose.z1 != null) {
                        if (this.e) {
                            subsamplingScaleImageViewDragClose.z1.onPreviewLoadError(this.g);
                        } else {
                            subsamplingScaleImageViewDragClose.z1.onImageLoadError(this.g);
                        }
                    }
                } else if (this.e) {
                    subsamplingScaleImageViewDragClose.a(bitmap);
                } else {
                    subsamplingScaleImageViewDragClose.a(bitmap, num.intValue(), false);
                }
            }
        }
    }

    public final void a(@NonNull cc.shinichi.library.view.helper.a aVar, ImageViewState imageViewState) {
        a(aVar, (cc.shinichi.library.view.helper.a) null, imageViewState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class p extends AsyncTask<Void, Void, int[]> {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<SubsamplingScaleImageViewDragClose> f2881a;

        /* renamed from: b  reason: collision with root package name */
        private final WeakReference<Context> f2882b;

        /* renamed from: c  reason: collision with root package name */
        private final WeakReference<DecoderFactory<? extends ImageRegionDecoder>> f2883c;

        /* renamed from: d  reason: collision with root package name */
        private final Uri f2884d;
        private ImageRegionDecoder e;
        private Exception f;

        p(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, Context context, DecoderFactory<? extends ImageRegionDecoder> decoderFactory, Uri uri) {
            this.f2881a = new WeakReference<>(subsamplingScaleImageViewDragClose);
            this.f2882b = new WeakReference<>(context);
            this.f2883c = new WeakReference<>(decoderFactory);
            this.f2884d = uri;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public int[] doInBackground(Void... voidArr) {
            try {
                String uri = this.f2884d.toString();
                Context context = this.f2882b.get();
                DecoderFactory<? extends ImageRegionDecoder> decoderFactory = this.f2883c.get();
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f2881a.get();
                if (context == null || decoderFactory == null || subsamplingScaleImageViewDragClose == null) {
                    return null;
                }
                subsamplingScaleImageViewDragClose.a("TilesInitTask.doInBackground", new Object[0]);
                this.e = (ImageRegionDecoder) decoderFactory.make();
                Point init = this.e.init(context, this.f2884d);
                int i = init.x;
                int i2 = init.y;
                int a2 = subsamplingScaleImageViewDragClose.a(context, uri);
                if (subsamplingScaleImageViewDragClose.e1 != null) {
                    subsamplingScaleImageViewDragClose.e1.left = Math.max(0, subsamplingScaleImageViewDragClose.e1.left);
                    subsamplingScaleImageViewDragClose.e1.top = Math.max(0, subsamplingScaleImageViewDragClose.e1.top);
                    subsamplingScaleImageViewDragClose.e1.right = Math.min(i, subsamplingScaleImageViewDragClose.e1.right);
                    subsamplingScaleImageViewDragClose.e1.bottom = Math.min(i2, subsamplingScaleImageViewDragClose.e1.bottom);
                    i = subsamplingScaleImageViewDragClose.e1.width();
                    i2 = subsamplingScaleImageViewDragClose.e1.height();
                }
                return new int[]{i, i2, a2};
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageViewDragClose.g2, "Failed to initialise bitmap decoder", e);
                this.f = e;
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(int[] iArr) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f2881a.get();
            if (subsamplingScaleImageViewDragClose != null) {
                ImageRegionDecoder imageRegionDecoder = this.e;
                if (imageRegionDecoder != null && iArr != null && iArr.length == 3) {
                    subsamplingScaleImageViewDragClose.a(imageRegionDecoder, iArr[0], iArr[1], iArr[2]);
                } else if (this.f != null && subsamplingScaleImageViewDragClose.z1 != null) {
                    subsamplingScaleImageViewDragClose.z1.onImageLoadError(this.f);
                }
            }
        }
    }

    public final void a(@NonNull cc.shinichi.library.view.helper.a aVar, cc.shinichi.library.view.helper.a aVar2) {
        a(aVar, aVar2, (ImageViewState) null);
    }

    public final void a(@NonNull cc.shinichi.library.view.helper.a aVar, cc.shinichi.library.view.helper.a aVar2, ImageViewState imageViewState) {
        if (aVar != null) {
            d(true);
            if (imageViewState != null) {
                a(imageViewState);
            }
            if (aVar2 != null) {
                if (aVar.a() != null) {
                    throw new IllegalArgumentException("Preview image cannot be used when a bitmap is provided for the main image");
                } else if (aVar.e() <= 0 || aVar.c() <= 0) {
                    throw new IllegalArgumentException("Preview image cannot be used unless dimensions are provided for the main image");
                } else {
                    this.a1 = aVar.e();
                    this.b1 = aVar.c();
                    this.f1 = aVar2.d();
                    if (aVar2.a() != null) {
                        this.y0 = aVar2.h();
                        a(aVar2.a());
                    } else {
                        Uri g3 = aVar2.g();
                        if (g3 == null && aVar2.b() != null) {
                            g3 = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + aVar2.b());
                        }
                        a(new f(this, getContext(), this.n1, g3, true));
                    }
                }
            }
            if (aVar.a() != null && aVar.d() != null) {
                a(Bitmap.createBitmap(aVar.a(), aVar.d().left, aVar.d().top, aVar.d().width(), aVar.d().height()), 0, false);
            } else if (aVar.a() != null) {
                a(aVar.a(), 0, aVar.h());
            } else {
                this.e1 = aVar.d();
                this.z0 = aVar.g();
                if (this.z0 == null && aVar.b() != null) {
                    this.z0 = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + aVar.b());
                }
                if (aVar.f() || this.e1 != null) {
                    a(new p(this, getContext(), this.o1, this.z0));
                } else {
                    a(new f(this, getContext(), this.n1, this.z0, false));
                }
            }
        } else {
            throw new NullPointerException("imageSource must not be null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class o extends AsyncTask<Void, Void, Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<SubsamplingScaleImageViewDragClose> f2877a;

        /* renamed from: b  reason: collision with root package name */
        private final WeakReference<ImageRegionDecoder> f2878b;

        /* renamed from: c  reason: collision with root package name */
        private final WeakReference<n> f2879c;

        /* renamed from: d  reason: collision with root package name */
        private Exception f2880d;

        o(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageRegionDecoder imageRegionDecoder, n nVar) {
            this.f2877a = new WeakReference<>(subsamplingScaleImageViewDragClose);
            this.f2878b = new WeakReference<>(imageRegionDecoder);
            this.f2879c = new WeakReference<>(nVar);
            nVar.f2876d = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Bitmap doInBackground(Void... voidArr) {
            try {
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f2877a.get();
                ImageRegionDecoder imageRegionDecoder = this.f2878b.get();
                n nVar = this.f2879c.get();
                if (imageRegionDecoder != null && nVar != null && subsamplingScaleImageViewDragClose != null && imageRegionDecoder.isReady() && nVar.e) {
                    subsamplingScaleImageViewDragClose.a("TileLoadTask.doInBackground, tile.sRect=%s, tile.sampleSize=%d", nVar.f2873a, Integer.valueOf(nVar.f2874b));
                    subsamplingScaleImageViewDragClose.o0.readLock().lock();
                    try {
                        if (imageRegionDecoder.isReady()) {
                            subsamplingScaleImageViewDragClose.b(nVar.f2873a, nVar.g);
                            if (subsamplingScaleImageViewDragClose.e1 != null) {
                                nVar.g.offset(subsamplingScaleImageViewDragClose.e1.left, subsamplingScaleImageViewDragClose.e1.top);
                            }
                            return imageRegionDecoder.decodeRegion(nVar.g, nVar.f2874b);
                        }
                        nVar.f2876d = false;
                        subsamplingScaleImageViewDragClose.o0.readLock().unlock();
                        return null;
                    } finally {
                        subsamplingScaleImageViewDragClose.o0.readLock().unlock();
                    }
                } else if (nVar == null) {
                    return null;
                } else {
                    nVar.f2876d = false;
                    return null;
                }
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageViewDragClose.g2, "Failed to decode tile", e);
                this.f2880d = e;
                return null;
            } catch (OutOfMemoryError e2) {
                Log.e(SubsamplingScaleImageViewDragClose.g2, "Failed to decode tile - OutOfMemoryError", e2);
                this.f2880d = new RuntimeException(e2);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Bitmap bitmap) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f2877a.get();
            n nVar = this.f2879c.get();
            if (subsamplingScaleImageViewDragClose != null && nVar != null) {
                if (bitmap != null) {
                    nVar.f2875c = bitmap;
                    nVar.f2876d = false;
                    subsamplingScaleImageViewDragClose.s();
                } else if (this.f2880d != null && subsamplingScaleImageViewDragClose.z1 != null) {
                    subsamplingScaleImageViewDragClose.z1.onTileLoadError(this.f2880d);
                }
            }
        }
    }

    @Nullable
    public final PointF c(PointF pointF) {
        return b(pointF.x, pointF.y, new PointF());
    }

    private void c(@NonNull Rect rect, @NonNull Rect rect2) {
        rect2.set((int) d(rect.left), (int) e(rect.top), (int) d(rect.right), (int) e(rect.bottom));
    }

    private int b(float f3) {
        int i3;
        if (this.F0 > 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            f3 *= this.F0 / ((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f);
        }
        int v = (int) (v() * f3);
        int u = (int) (u() * f3);
        if (v == 0 || u == 0) {
            return 32;
        }
        int i4 = 1;
        if (u() > u || v() > v) {
            i3 = Math.round(u() / u);
            int round = Math.round(v() / v);
            if (i3 >= round) {
                i3 = round;
            }
        } else {
            i3 = 1;
        }
        while (true) {
            int i5 = i4 * 2;
            if (i5 >= i3) {
                return i4;
            }
            i4 = i5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float c(float f3) {
        return Math.min(this.E0, Math.max(r(), f3));
    }

    public final boolean c() {
        return this.y1;
    }

    private void b(Point point) {
        int i3 = 1;
        a("initialiseTileMap maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        this.B0 = new LinkedHashMap();
        int i4 = this.A0;
        int i5 = 1;
        int i6 = 1;
        while (true) {
            int v = v() / i5;
            int u = u() / i6;
            int i7 = v / i4;
            int i8 = u / i4;
            while (true) {
                if (i7 + i5 + i3 > point.x || (i7 > getWidth() * 1.25d && i4 < this.A0)) {
                    i5++;
                    v = v() / i5;
                    i7 = v / i4;
                    i3 = 1;
                }
            }
            while (true) {
                if (i8 + i6 + i3 > point.y || (i8 > getHeight() * 1.25d && i4 < this.A0)) {
                    i6++;
                    u = u() / i6;
                    i8 = u / i4;
                    i3 = 1;
                }
            }
            ArrayList arrayList = new ArrayList(i5 * i6);
            int i9 = 0;
            while (i9 < i5) {
                int i10 = 0;
                while (i10 < i6) {
                    n nVar = new n(null);
                    nVar.f2874b = i4;
                    nVar.e = i4 == this.A0;
                    nVar.f2873a = new Rect(i9 * v, i10 * u, i9 == i5 + (-1) ? v() : (i9 + 1) * v, i10 == i6 + (-1) ? u() : (i10 + 1) * u);
                    nVar.f = new Rect(0, 0, 0, 0);
                    nVar.g = new Rect(nVar.f2873a);
                    arrayList.add(nVar);
                    i10++;
                }
                i9++;
            }
            this.B0.put(Integer.valueOf(i4), arrayList);
            if (i4 != 1) {
                i4 /= 2;
                i3 = 1;
            } else {
                return;
            }
        }
    }

    public SubsamplingScaleImageViewDragClose(Context context) {
        this(context, null);
    }

    private float d(float f3) {
        PointF pointF = this.U0;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f3 * this.S0) + pointF.x;
    }

    public final boolean d() {
        return this.M0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
        if (r1 != 262) goto L_0x03de;
     */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(@androidx.annotation.NonNull android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 1228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.a(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    public void b(Rect rect, Rect rect2) {
        if (getRequiredRotation() == 0) {
            rect2.set(rect);
        } else if (getRequiredRotation() == 90) {
            int i3 = rect.top;
            int i4 = this.b1;
            rect2.set(i3, i4 - rect.right, rect.bottom, i4 - rect.left);
        } else if (getRequiredRotation() == 180) {
            int i5 = this.a1;
            int i6 = this.b1;
            rect2.set(i5 - rect.right, i6 - rect.bottom, i5 - rect.left, i6 - rect.top);
        } else {
            int i7 = this.a1;
            rect2.set(i7 - rect.bottom, rect.left, i7 - rect.top, rect.right);
        }
    }

    @Nullable
    public final PointF b(float f3, float f4) {
        return b(f3, f4, new PointF());
    }

    @Nullable
    public final PointF b(PointF pointF, @NonNull PointF pointF2) {
        return b(pointF.x, pointF.y, pointF2);
    }

    @Nullable
    public final PointF b(float f3, float f4, @NonNull PointF pointF) {
        if (this.U0 == null) {
            return null;
        }
        pointF.set(f(f3), g(f4));
        return pointF;
    }

    @Nullable
    public final PointF b(PointF pointF) {
        return a(pointF.x, pointF.y, new PointF());
    }

    public final void b(float f3, @Nullable PointF pointF) {
        this.w1 = null;
        this.X0 = Float.valueOf(f3);
        this.Y0 = pointF;
        this.Z0 = pointF;
        invalidate();
    }

    public boolean b() {
        return this.v0;
    }

    private void a(float[] fArr, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        fArr[0] = f3;
        fArr[1] = f4;
        fArr[2] = f5;
        fArr[3] = f6;
        fArr[4] = f7;
        fArr[5] = f8;
        fArr[6] = f9;
        fArr[7] = f10;
    }

    private synchronized void a(@NonNull Point point) {
        a("initialiseBaseLayer maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        this.G1 = new m(0.0f, new PointF(0.0f, 0.0f), null);
        a(true, this.G1);
        this.A0 = b(this.G1.f2872b);
        if (this.A0 > 1) {
            this.A0 /= 2;
        }
        if (this.A0 != 1 || this.e1 != null || v() >= point.x || u() >= point.y) {
            b(point);
            for (n nVar : this.B0.get(Integer.valueOf(this.A0))) {
                a(new o(this, this.m1, nVar));
            }
            b(true);
        } else {
            this.m1.recycle();
            this.m1 = null;
            a(new f(this, getContext(), this.n1, this.z0, false));
        }
    }

    private boolean a(n nVar) {
        return f(0.0f) <= ((float) nVar.f2873a.right) && ((float) nVar.f2873a.left) <= f((float) getWidth()) && g(0.0f) <= ((float) nVar.f2873a.bottom) && ((float) nVar.f2873a.top) <= g((float) getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, m mVar) {
        float f3;
        float f4;
        int i3;
        if (this.G0 == 2 && f()) {
            z = false;
        }
        PointF pointF = mVar.f2871a;
        float c3 = c(mVar.f2872b);
        float v = v() * c3;
        float u = u() * c3;
        if (this.G0 == 3 && f()) {
            pointF.x = Math.max(pointF.x, (getWidth() / 2) - v);
            pointF.y = Math.max(pointF.y, (getHeight() / 2) - u);
        } else if (z) {
            pointF.x = Math.max(pointF.x, getWidth() - v);
            pointF.y = Math.max(pointF.y, getHeight() - u);
        } else {
            pointF.x = Math.max(pointF.x, -v);
            pointF.y = Math.max(pointF.y, -u);
        }
        float f5 = 0.5f;
        float paddingLeft = (getPaddingLeft() > 0 || getPaddingRight() > 0) ? getPaddingLeft() / (getPaddingLeft() + getPaddingRight()) : 0.5f;
        if (getPaddingTop() > 0 || getPaddingBottom() > 0) {
            f5 = getPaddingTop() / (getPaddingTop() + getPaddingBottom());
        }
        if (this.G0 == 3 && f()) {
            f3 = Math.max(0, getWidth() / 2);
            i3 = Math.max(0, getHeight() / 2);
        } else if (z) {
            f3 = Math.max(0.0f, (getWidth() - v) * paddingLeft);
            f4 = Math.max(0.0f, (getHeight() - u) * f5);
            pointF.x = Math.min(pointF.x, f3);
            pointF.y = Math.min(pointF.y, f4);
            mVar.f2872b = c3;
        } else {
            f3 = Math.max(0, getWidth());
            i3 = Math.max(0, getHeight());
        }
        f4 = i3;
        pointF.x = Math.min(pointF.x, f3);
        pointF.y = Math.min(pointF.y, f4);
        mVar.f2872b = c3;
    }

    private void a(boolean z) {
        boolean z2;
        if (this.U0 == null) {
            z2 = true;
            this.U0 = new PointF(0.0f, 0.0f);
        } else {
            z2 = false;
        }
        if (this.G1 == null) {
            this.G1 = new m(0.0f, new PointF(0.0f, 0.0f), null);
        }
        this.G1.f2872b = this.S0;
        this.G1.f2871a.set(this.U0);
        a(z, this.G1);
        this.S0 = this.G1.f2872b;
        this.U0.set(this.G1.f2871a);
        if (z2 && this.H0 != 4) {
            this.U0.set(a(v() / 2, u() / 2, this.S0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(ImageRegionDecoder imageRegionDecoder, int i3, int i4, int i5) {
        a("onTilesInited sWidth=%d, sHeight=%d, sOrientation=%d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(this.D0));
        if (this.a1 > 0 && this.b1 > 0 && !(this.a1 == i3 && this.b1 == i4)) {
            d(false);
            if (this.w0 != null) {
                if (!this.y0) {
                    this.w0.recycle();
                }
                this.w0 = null;
                if (this.z1 != null && this.y0) {
                    this.z1.onPreviewReleased();
                }
                this.x0 = false;
                this.y0 = false;
            }
        }
        this.m1 = imageRegionDecoder;
        this.a1 = i3;
        this.b1 = i4;
        this.c1 = i5;
        o();
        if (!n() && this.I0 > 0 && this.I0 != Integer.MAX_VALUE && this.J0 > 0 && this.J0 != Integer.MAX_VALUE && getWidth() > 0 && getHeight() > 0) {
            a(new Point(this.I0, this.J0));
        }
        invalidate();
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(Bitmap bitmap) {
        a("onPreviewLoaded", new Object[0]);
        if (this.w0 == null && !this.y1) {
            if (this.f1 != null) {
                this.w0 = Bitmap.createBitmap(bitmap, this.f1.left, this.f1.top, this.f1.width(), this.f1.height());
            } else {
                this.w0 = bitmap;
            }
            this.x0 = true;
            if (o()) {
                invalidate();
                requestLayout();
            }
            return;
        }
        bitmap.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(Bitmap bitmap, int i3, boolean z) {
        a("onImageLoaded", new Object[0]);
        if (this.a1 > 0 && this.b1 > 0 && !(this.a1 == bitmap.getWidth() && this.b1 == bitmap.getHeight())) {
            d(false);
        }
        if (this.w0 != null && !this.y0) {
            this.w0.recycle();
        }
        if (!(this.w0 == null || !this.y0 || this.z1 == null)) {
            this.z1.onPreviewReleased();
        }
        this.x0 = false;
        this.y0 = z;
        this.w0 = bitmap;
        this.a1 = bitmap.getWidth();
        this.b1 = bitmap.getHeight();
        this.c1 = i3;
        boolean o2 = o();
        boolean n3 = n();
        if (o2 || n3) {
            invalidate();
            requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    @androidx.annotation.AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(android.content.Context r10, java.lang.String r11) {
        /*
            r9 = this;
            java.lang.String r0 = "content"
            boolean r0 = r11.startsWith(r0)
            r1 = 0
            if (r0 == 0) goto L_0x006f
            r0 = 0
            java.lang.String r2 = "orientation"
            java.lang.String[] r5 = new java.lang.String[]{r2}     // Catch: all -> 0x005a, Exception -> 0x005c
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch: all -> 0x005a, Exception -> 0x005c
            android.net.Uri r4 = android.net.Uri.parse(r11)     // Catch: all -> 0x005a, Exception -> 0x005c
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r0 = r3.query(r4, r5, r6, r7, r8)     // Catch: all -> 0x005a, Exception -> 0x005c
            if (r0 == 0) goto L_0x0051
            boolean r10 = r0.moveToFirst()     // Catch: all -> 0x005a, Exception -> 0x005c
            if (r10 == 0) goto L_0x0051
            int r10 = r0.getInt(r1)     // Catch: all -> 0x005a, Exception -> 0x005c
            java.util.List<java.lang.Integer> r11 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.h2     // Catch: all -> 0x005a, Exception -> 0x005c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch: all -> 0x005a, Exception -> 0x005c
            boolean r11 = r11.contains(r2)     // Catch: all -> 0x005a, Exception -> 0x005c
            if (r11 == 0) goto L_0x003b
            r11 = -1
            if (r10 == r11) goto L_0x003b
            goto L_0x0052
        L_0x003b:
            java.lang.String r11 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.g2     // Catch: all -> 0x005a, Exception -> 0x005c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x005a, Exception -> 0x005c
            r2.<init>()     // Catch: all -> 0x005a, Exception -> 0x005c
            java.lang.String r3 = "Unsupported orientation: "
            r2.append(r3)     // Catch: all -> 0x005a, Exception -> 0x005c
            r2.append(r10)     // Catch: all -> 0x005a, Exception -> 0x005c
            java.lang.String r10 = r2.toString()     // Catch: all -> 0x005a, Exception -> 0x005c
            android.util.Log.w(r11, r10)     // Catch: all -> 0x005a, Exception -> 0x005c
        L_0x0051:
            r10 = 0
        L_0x0052:
            if (r0 == 0) goto L_0x0057
            r0.close()
        L_0x0057:
            r1 = r10
            goto L_0x00cc
        L_0x005a:
            r10 = move-exception
            goto L_0x0069
        L_0x005c:
            java.lang.String r10 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.g2     // Catch: all -> 0x005a
            java.lang.String r11 = "Could not get orientation of image from media store"
            android.util.Log.w(r10, r11)     // Catch: all -> 0x005a
            if (r0 == 0) goto L_0x00cc
            r0.close()
            goto L_0x00cc
        L_0x0069:
            if (r0 == 0) goto L_0x006e
            r0.close()
        L_0x006e:
            throw r10
        L_0x006f:
            java.lang.String r10 = "file:///"
            boolean r10 = r11.startsWith(r10)
            if (r10 == 0) goto L_0x00cc
            java.lang.String r10 = "file:///android_asset/"
            boolean r10 = r11.startsWith(r10)
            if (r10 != 0) goto L_0x00cc
            androidx.exifinterface.media.ExifInterface r10 = new androidx.exifinterface.media.ExifInterface     // Catch: Exception -> 0x00c5
            r0 = 7
            java.lang.String r11 = r11.substring(r0)     // Catch: Exception -> 0x00c5
            r10.<init>(r11)     // Catch: Exception -> 0x00c5
            java.lang.String r11 = "Orientation"
            r0 = 1
            int r10 = r10.a(r11, r0)     // Catch: Exception -> 0x00c5
            if (r10 == r0) goto L_0x00cc
            if (r10 != 0) goto L_0x0095
            goto L_0x00cc
        L_0x0095:
            r11 = 6
            if (r10 != r11) goto L_0x009d
            r10 = 90
            r1 = 90
            goto L_0x00cc
        L_0x009d:
            r11 = 3
            if (r10 != r11) goto L_0x00a5
            r10 = 180(0xb4, float:2.52E-43)
            r1 = 180(0xb4, float:2.52E-43)
            goto L_0x00cc
        L_0x00a5:
            r11 = 8
            if (r10 != r11) goto L_0x00ae
            r10 = 270(0x10e, float:3.78E-43)
            r1 = 270(0x10e, float:3.78E-43)
            goto L_0x00cc
        L_0x00ae:
            java.lang.String r11 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.g2     // Catch: Exception -> 0x00c5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: Exception -> 0x00c5
            r0.<init>()     // Catch: Exception -> 0x00c5
            java.lang.String r2 = "Unsupported EXIF orientation: "
            r0.append(r2)     // Catch: Exception -> 0x00c5
            r0.append(r10)     // Catch: Exception -> 0x00c5
            java.lang.String r10 = r0.toString()     // Catch: Exception -> 0x00c5
            android.util.Log.w(r11, r10)     // Catch: Exception -> 0x00c5
            goto L_0x00cc
        L_0x00c5:
            java.lang.String r10 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.g2
            java.lang.String r11 = "Could not get EXIF orientation of image"
            android.util.Log.w(r10, r11)
        L_0x00cc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.a(android.content.Context, java.lang.String):int");
    }

    private void a(AsyncTask<Void, Void, ?> asyncTask) {
        asyncTask.executeOnExecutor(this.K0, new Void[0]);
    }

    private void a(ImageViewState imageViewState) {
        if (imageViewState != null && h2.contains(Integer.valueOf(imageViewState.getOrientation()))) {
            this.D0 = imageViewState.getOrientation();
            this.X0 = Float.valueOf(imageViewState.getScale());
            this.Y0 = imageViewState.getCenter();
            invalidate();
        }
    }

    public void a(int i3, int i4) {
        this.I0 = i3;
        this.J0 = i4;
    }

    @NonNull
    private Point a(Canvas canvas) {
        return new Point(Math.min(canvas.getMaximumBitmapWidth(), this.I0), Math.min(canvas.getMaximumBitmapHeight(), this.J0));
    }

    private float a(float f3, float f4, float f5, float f6) {
        float f7 = f3 - f4;
        float f8 = f5 - f6;
        return (float) Math.sqrt((f7 * f7) + (f8 * f8));
    }

    public void a(Rect rect, Rect rect2) {
        if (this.U0 != null && this.x1) {
            rect2.set((int) f(rect.left), (int) g(rect.top), (int) f(rect.right), (int) g(rect.bottom));
            b(rect2, rect2);
            rect2.set(Math.max(0, rect2.left), Math.max(0, rect2.top), Math.min(this.a1, rect2.right), Math.min(this.b1, rect2.bottom));
            Rect rect3 = this.e1;
            if (rect3 != null) {
                rect2.offset(rect3.left, rect3.top);
            }
        }
    }

    public void a(Rect rect) {
        if (this.U0 != null && this.x1) {
            rect.set(0, 0, getWidth(), getHeight());
            a(rect, rect);
        }
    }

    @Nullable
    public final PointF a(float f3, float f4) {
        return a(f3, f4, new PointF());
    }

    @Nullable
    public final PointF a(PointF pointF, @NonNull PointF pointF2) {
        return a(pointF.x, pointF.y, pointF2);
    }

    @Nullable
    public final PointF a(float f3, float f4, @NonNull PointF pointF) {
        if (this.U0 == null) {
            return null;
        }
        pointF.set(d(f3), e(f4));
        return pointF;
    }

    @NonNull
    private PointF a(float f3, float f4, float f5) {
        int paddingLeft = getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2);
        int paddingTop = getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
        if (this.G1 == null) {
            this.G1 = new m(0.0f, new PointF(0.0f, 0.0f), null);
        }
        this.G1.f2872b = f5;
        this.G1.f2871a.set(paddingLeft - (f3 * f5), paddingTop - (f4 * f5));
        a(true, this.G1);
        return this.G1.f2871a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public PointF a(float f3, float f4, float f5, @NonNull PointF pointF) {
        PointF a3 = a(f3, f4, f5);
        pointF.set(((getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2)) - a3.x) / f5, ((getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2)) - a3.y) / f5);
        return pointF;
    }

    private float a(int i3, long j3, float f3, float f4, long j4) {
        if (i3 == 1) {
            return b(j3, f3, f4, j4);
        }
        if (i3 == 2) {
            return a(j3, f3, f4, j4);
        }
        throw new IllegalStateException("Unexpected easing type: " + i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    public void a(String str, Object... objArr) {
        if (this.C0) {
            Log.d(g2, String.format(str, objArr));
        }
    }

    private int a(int i3) {
        return (int) (this.t0 * i3);
    }

    public final void a(RectF rectF) {
        if (f()) {
            float v = this.S0 * v();
            float u = this.S0 * u();
            int i3 = this.G0;
            if (i3 == 3) {
                rectF.top = Math.max(0.0f, -(this.U0.y - (getHeight() / 2)));
                rectF.left = Math.max(0.0f, -(this.U0.x - (getWidth() / 2)));
                rectF.bottom = Math.max(0.0f, this.U0.y - ((getHeight() / 2) - u));
                rectF.right = Math.max(0.0f, this.U0.x - ((getWidth() / 2) - v));
            } else if (i3 == 2) {
                rectF.top = Math.max(0.0f, -(this.U0.y - getHeight()));
                rectF.left = Math.max(0.0f, -(this.U0.x - getWidth()));
                rectF.bottom = Math.max(0.0f, this.U0.y + u);
                rectF.right = Math.max(0.0f, this.U0.x + v);
            } else {
                rectF.top = Math.max(0.0f, -this.U0.y);
                rectF.left = Math.max(0.0f, -this.U0.x);
                rectF.bottom = Math.max(0.0f, (u + this.U0.y) - getHeight());
                rectF.right = Math.max(0.0f, (v + this.U0.x) - getWidth());
            }
        }
    }

    public boolean a() {
        return (this.z0 == null && this.w0 == null) ? false : true;
    }

    private void a(float f3, PointF pointF, int i3) {
        l lVar = this.A1;
        if (lVar != null) {
            float f4 = this.S0;
            if (f4 != f3) {
                lVar.onScaleChanged(f4, i3);
            }
        }
        if (this.A1 != null && !this.U0.equals(pointF)) {
            this.A1.onCenterChanged(getCenter(), i3);
        }
    }

    @Nullable
    public e a(PointF pointF) {
        if (!f()) {
            return null;
        }
        return new e(this, pointF, (a) null);
    }

    @Nullable
    public e a(float f3) {
        if (!f()) {
            return null;
        }
        return new e(this, f3, (a) null);
    }

    @Nullable
    public e a(float f3, PointF pointF) {
        if (!f()) {
            return null;
        }
        return new e(this, f3, pointF, (a) null);
    }
}
