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
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0230d;
import android.support.p019v4.internal.view.SupportMenu;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.davemorrissey.labs.subscaleview.C4483R;
import com.davemorrissey.labs.subscaleview.ImageViewState;
import com.davemorrissey.labs.subscaleview.decoder.CompatDecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.DecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageRegionDecoder;
import com.xiaomi.mipush.sdk.C16737c;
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

/* loaded from: classes2.dex */
public class SubsamplingScaleImageViewDragClose extends View {

    /* renamed from: E */
    private static final int f3163E = 1;

    /* renamed from: F */
    private static Bitmap.Config f3164F = null;

    /* renamed from: a */
    public static final int f3165a = -1;

    /* renamed from: b */
    public static final int f3166b = 0;

    /* renamed from: c */
    public static final int f3167c = 90;

    /* renamed from: d */
    public static final int f3168d = 180;

    /* renamed from: e */
    public static final int f3169e = 270;

    /* renamed from: f */
    public static final int f3170f = 1;

    /* renamed from: g */
    public static final int f3171g = 2;

    /* renamed from: h */
    public static final int f3172h = 3;

    /* renamed from: i */
    public static final int f3173i = 1;

    /* renamed from: j */
    public static final int f3174j = 2;

    /* renamed from: k */
    public static final int f3175k = 1;

    /* renamed from: l */
    public static final int f3176l = 2;

    /* renamed from: m */
    public static final int f3177m = 3;

    /* renamed from: n */
    public static final int f3178n = 1;

    /* renamed from: o */
    public static final int f3179o = 2;

    /* renamed from: p */
    public static final int f3180p = 3;

    /* renamed from: q */
    public static final int f3181q = 4;

    /* renamed from: r */
    public static final int f3182r = 1;

    /* renamed from: s */
    public static final int f3183s = 2;

    /* renamed from: t */
    public static final int f3184t = 3;

    /* renamed from: u */
    public static final int f3185u = 4;

    /* renamed from: v */
    public static final int f3186v = Integer.MAX_VALUE;

    /* renamed from: y */
    private static final String f3187y = "SubsamplingScaleImageViewDragClose";

    /* renamed from: G */
    private final ReadWriteLock f3189G;

    /* renamed from: H */
    private final float f3190H;

    /* renamed from: I */
    private final Handler f3191I;

    /* renamed from: J */
    private final float[] f3192J;

    /* renamed from: K */
    private final float[] f3193K;

    /* renamed from: L */
    private final float f3194L;

    /* renamed from: M */
    private Bitmap f3195M;

    /* renamed from: N */
    private boolean f3196N;

    /* renamed from: O */
    private boolean f3197O;

    /* renamed from: P */
    private Uri f3198P;

    /* renamed from: Q */
    private int f3199Q;

    /* renamed from: R */
    private Map<Integer, List<C1083k>> f3200R;

    /* renamed from: S */
    private boolean f3201S;

    /* renamed from: T */
    private int f3202T;

    /* renamed from: U */
    private float f3203U;

    /* renamed from: V */
    private int f3204V;

    /* renamed from: W */
    private int f3205W;

    /* renamed from: aA */
    private boolean f3206aA;

    /* renamed from: aB */
    private boolean f3207aB;

    /* renamed from: aC */
    private int f3208aC;

    /* renamed from: aD */
    private GestureDetector f3209aD;

    /* renamed from: aE */
    private GestureDetector f3210aE;

    /* renamed from: aF */
    private ImageRegionDecoder f3211aF;

    /* renamed from: aG */
    private DecoderFactory<? extends ImageDecoder> f3212aG;

    /* renamed from: aH */
    private DecoderFactory<? extends ImageRegionDecoder> f3213aH;

    /* renamed from: aI */
    private PointF f3214aI;

    /* renamed from: aJ */
    private float f3215aJ;

    /* renamed from: aK */
    private float f3216aK;

    /* renamed from: aL */
    private boolean f3217aL;

    /* renamed from: aM */
    private PointF f3218aM;

    /* renamed from: aN */
    private PointF f3219aN;

    /* renamed from: aO */
    private PointF f3220aO;

    /* renamed from: aP */
    private C1073a f3221aP;

    /* renamed from: aQ */
    private boolean f3222aQ;

    /* renamed from: aR */
    private boolean f3223aR;

    /* renamed from: aS */
    private AbstractC1080h f3224aS;

    /* renamed from: aT */
    private AbstractC1081i f3225aT;

    /* renamed from: aU */
    private View.OnLongClickListener f3226aU;

    /* renamed from: aV */
    private Paint f3227aV;

    /* renamed from: aW */
    private Paint f3228aW;

    /* renamed from: aX */
    private Paint f3229aX;

    /* renamed from: aY */
    private Paint f3230aY;

    /* renamed from: aZ */
    private C1082j f3231aZ;

    /* renamed from: aa */
    private int f3232aa;

    /* renamed from: ab */
    private int f3233ab;

    /* renamed from: ac */
    private int f3234ac;

    /* renamed from: ad */
    private Executor f3235ad;

    /* renamed from: ae */
    private boolean f3236ae;

    /* renamed from: af */
    private boolean f3237af;

    /* renamed from: ag */
    private boolean f3238ag;

    /* renamed from: ah */
    private boolean f3239ah;

    /* renamed from: ai */
    private float f3240ai;

    /* renamed from: aj */
    private int f3241aj;

    /* renamed from: ak */
    private int f3242ak;

    /* renamed from: al */
    private float f3243al;

    /* renamed from: am */
    private float f3244am;

    /* renamed from: an */
    private PointF f3245an;

    /* renamed from: ao */
    private PointF f3246ao;

    /* renamed from: ap */
    private PointF f3247ap;

    /* renamed from: aq */
    private Float f3248aq;

    /* renamed from: ar */
    private PointF f3249ar;

    /* renamed from: as */
    private PointF f3250as;

    /* renamed from: at */
    private int f3251at;

    /* renamed from: au */
    private int f3252au;

    /* renamed from: av */
    private int f3253av;

    /* renamed from: aw */
    private float f3254aw;

    /* renamed from: ax */
    private Rect f3255ax;

    /* renamed from: ay */
    private Rect f3256ay;

    /* renamed from: az */
    private boolean f3257az;

    /* renamed from: ba */
    private Matrix f3258ba;

    /* renamed from: bb */
    private RectF f3259bb;

    /* renamed from: bc */
    private int f3260bc;

    /* renamed from: w */
    public boolean f3261w;

    /* renamed from: x */
    public boolean f3262x;

    /* renamed from: z */
    private static final List<Integer> f3188z = Arrays.asList(0, 90, 180, 270, -1);

    /* renamed from: A */
    private static final List<Integer> f3159A = Arrays.asList(1, 2, 3);

    /* renamed from: B */
    private static final List<Integer> f3160B = Arrays.asList(2, 1);

    /* renamed from: C */
    private static final List<Integer> f3161C = Arrays.asList(1, 2, 3);

    /* renamed from: D */
    private static final List<Integer> f3162D = Arrays.asList(2, 1, 3, 4);

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$d */
    /* loaded from: classes2.dex */
    public static class C1076d implements AbstractC1079g {
        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1079g
        /* renamed from: a */
        public void mo69816a() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1079g
        /* renamed from: b */
        public void mo69815b() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1079g
        /* renamed from: c */
        public void mo69814c() {
        }
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$e */
    /* loaded from: classes2.dex */
    public static class C1077e implements AbstractC1080h {
        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1080h
        /* renamed from: a */
        public void mo69813a() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1080h
        /* renamed from: a */
        public void mo69812a(Exception exc) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1080h
        /* renamed from: b */
        public void mo69811b() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1080h
        /* renamed from: b */
        public void mo69810b(Exception exc) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1080h
        /* renamed from: c */
        public void mo69809c() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1080h
        /* renamed from: c */
        public void mo69808c(Exception exc) {
        }
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$f */
    /* loaded from: classes2.dex */
    public static class C1078f implements AbstractC1081i {
        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1081i
        /* renamed from: a */
        public void mo69807a(float f, int i) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1081i
        /* renamed from: a */
        public void mo69806a(PointF pointF, int i) {
        }
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$g */
    /* loaded from: classes2.dex */
    public interface AbstractC1079g {
        /* renamed from: a */
        void mo69816a();

        /* renamed from: b */
        void mo69815b();

        /* renamed from: c */
        void mo69814c();
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$h */
    /* loaded from: classes2.dex */
    public interface AbstractC1080h {
        /* renamed from: a */
        void mo69813a();

        /* renamed from: a */
        void mo69812a(Exception exc);

        /* renamed from: b */
        void mo69811b();

        /* renamed from: b */
        void mo69810b(Exception exc);

        /* renamed from: c */
        void mo69809c();

        /* renamed from: c */
        void mo69808c(Exception exc);
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$i */
    /* loaded from: classes2.dex */
    public interface AbstractC1081i {
        /* renamed from: a */
        void mo69807a(float f, int i);

        /* renamed from: a */
        void mo69806a(PointF pointF, int i);
    }

    /* renamed from: a */
    private float m69953a(long j, float f, float f2, long j2) {
        float f3 = ((float) j) / ((float) j2);
        return ((-f2) * f3 * (f3 - 2.0f)) + f;
    }

    /* renamed from: b */
    private float m69912b(long j, float f, float f2, long j2) {
        float f3;
        float f4 = ((float) j) / (((float) j2) / 2.0f);
        if (f4 < 1.0f) {
            f3 = (f2 / 2.0f) * f4;
        } else {
            float f5 = f4 - 1.0f;
            f3 = (-f2) / 2.0f;
            f4 = (f5 * (f5 - 2.0f)) - 1.0f;
        }
        return (f3 * f4) + f;
    }

    /* renamed from: d */
    protected void m69891d() {
    }

    /* renamed from: f */
    protected void m69882f() {
    }

    public SubsamplingScaleImageViewDragClose(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int resourceId;
        String string;
        this.f3189G = new ReentrantReadWriteLock(true);
        this.f3192J = new float[8];
        this.f3193K = new float[8];
        this.f3202T = 0;
        this.f3203U = 2.0f;
        this.f3204V = -1;
        this.f3205W = 1;
        this.f3232aa = 1;
        this.f3233ab = Integer.MAX_VALUE;
        this.f3234ac = Integer.MAX_VALUE;
        this.f3235ad = AsyncTask.THREAD_POOL_EXECUTOR;
        this.f3236ae = true;
        this.f3237af = true;
        this.f3238ag = true;
        this.f3239ah = true;
        this.f3240ai = 1.0f;
        this.f3241aj = 1;
        this.f3242ak = 500;
        this.f3254aw = m69854v();
        this.f3212aG = new CompatDecoderFactory(SkiaImageDecoder.class);
        this.f3213aH = new CompatDecoderFactory(SkiaImageRegionDecoder.class);
        this.f3194L = getResources().getDisplayMetrics().density;
        setMinimumDpi(160);
        setDoubleTapZoomDpi(160);
        setMinimumTileDpi(320);
        setGestureDetector(context);
        this.f3260bc = ViewConfiguration.get(context).getScaledPagingTouchSlop();
        this.f3191I = new Handler(new Handler.Callback() { // from class: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == 1 && SubsamplingScaleImageViewDragClose.this.f3226aU != null) {
                    SubsamplingScaleImageViewDragClose.this.f3208aC = 0;
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = SubsamplingScaleImageViewDragClose.this;
                    SubsamplingScaleImageViewDragClose.super.setOnLongClickListener(subsamplingScaleImageViewDragClose.f3226aU);
                    SubsamplingScaleImageViewDragClose.this.performLongClick();
                    SubsamplingScaleImageViewDragClose.super.setOnLongClickListener(null);
                }
                return true;
            }
        });
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4483R.styleable.SubsamplingScaleImageView);
            if (obtainStyledAttributes.hasValue(C4483R.styleable.SubsamplingScaleImageView_assetName) && (string = obtainStyledAttributes.getString(C4483R.styleable.SubsamplingScaleImageView_assetName)) != null && string.length() > 0) {
                setImage(C1086a.m69778a(string).m69784a());
            }
            if (obtainStyledAttributes.hasValue(C4483R.styleable.SubsamplingScaleImageView_src) && (resourceId = obtainStyledAttributes.getResourceId(C4483R.styleable.SubsamplingScaleImageView_src, 0)) > 0) {
                setImage(C1086a.m69783a(resourceId).m69784a());
            }
            if (obtainStyledAttributes.hasValue(C4483R.styleable.SubsamplingScaleImageView_panEnabled)) {
                setPanEnabled(obtainStyledAttributes.getBoolean(C4483R.styleable.SubsamplingScaleImageView_panEnabled, true));
            }
            if (obtainStyledAttributes.hasValue(C4483R.styleable.SubsamplingScaleImageView_zoomEnabled)) {
                setZoomEnabled(obtainStyledAttributes.getBoolean(C4483R.styleable.SubsamplingScaleImageView_zoomEnabled, true));
            }
            if (obtainStyledAttributes.hasValue(C4483R.styleable.SubsamplingScaleImageView_quickScaleEnabled)) {
                setQuickScaleEnabled(obtainStyledAttributes.getBoolean(C4483R.styleable.SubsamplingScaleImageView_quickScaleEnabled, true));
            }
            if (obtainStyledAttributes.hasValue(C4483R.styleable.SubsamplingScaleImageView_tileBackgroundColor)) {
                setTileBackgroundColor(obtainStyledAttributes.getColor(C4483R.styleable.SubsamplingScaleImageView_tileBackgroundColor, Color.argb(0, 0, 0, 0)));
            }
            obtainStyledAttributes.recycle();
        }
        this.f3190H = TypedValue.applyDimension(1, 20.0f, context.getResources().getDisplayMetrics());
    }

    public SubsamplingScaleImageViewDragClose(Context context) {
        this(context, null);
    }

    public static Bitmap.Config getPreferredBitmapConfig() {
        return f3164F;
    }

    public static void setPreferredBitmapConfig(Bitmap.Config config) {
        f3164F = config;
    }

    public final void setImage(@AbstractC0208af C1086a aVar) {
        setImage(aVar, null, null);
    }

    public final void setImage(@AbstractC0208af C1086a aVar, ImageViewState imageViewState) {
        setImage(aVar, null, imageViewState);
    }

    public final void setImage(@AbstractC0208af C1086a aVar, C1086a aVar2) {
        setImage(aVar, aVar2, null);
    }

    public final void setImage(@AbstractC0208af C1086a aVar, C1086a aVar2, ImageViewState imageViewState) {
        if (aVar != null) {
            m69919a(true);
            if (imageViewState != null) {
                m69922a(imageViewState);
            }
            if (aVar2 != null) {
                if (aVar.m69772d() != null) {
                    throw new IllegalArgumentException("Preview image cannot be used when a bitmap is provided for the main image");
                } else if (aVar.m69769g() <= 0 || aVar.m69768h() <= 0) {
                    throw new IllegalArgumentException("Preview image cannot be used unless dimensions are provided for the main image");
                } else {
                    this.f3251at = aVar.m69769g();
                    this.f3252au = aVar.m69768h();
                    this.f3256ay = aVar2.m69767i();
                    if (aVar2.m69772d() != null) {
                        this.f3197O = aVar2.m69766j();
                        m69951a(aVar2.m69772d());
                    } else {
                        Uri c = aVar2.m69773c();
                        if (c == null && aVar2.m69771e() != null) {
                            c = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + aVar2.m69771e());
                        }
                        m69942a(new AsyncTaskC1075c(this, getContext(), this.f3212aG, c, true));
                    }
                }
            }
            if (aVar.m69772d() != null && aVar.m69767i() != null) {
                m69950a(Bitmap.createBitmap(aVar.m69772d(), aVar.m69767i().left, aVar.m69767i().top, aVar.m69767i().width(), aVar.m69767i().height()), 0, false);
            } else if (aVar.m69772d() != null) {
                m69950a(aVar.m69772d(), 0, aVar.m69766j());
            } else {
                this.f3255ax = aVar.m69767i();
                this.f3198P = aVar.m69773c();
                if (this.f3198P == null && aVar.m69771e() != null) {
                    this.f3198P = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + aVar.m69771e());
                }
                if (aVar.m69770f() || this.f3255ax != null) {
                    m69942a(new AsyncTaskC1085m(this, getContext(), this.f3213aH, this.f3198P));
                } else {
                    m69942a(new AsyncTaskC1075c(this, getContext(), this.f3212aG, this.f3198P, false));
                }
            }
        } else {
            throw new NullPointerException("imageSource must not be null");
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private void m69919a(boolean z) {
        AbstractC1080h hVar;
        m69920a("reset newImage=" + z, new Object[0]);
        this.f3243al = 0.0f;
        this.f3244am = 0.0f;
        this.f3245an = null;
        this.f3246ao = null;
        this.f3247ap = null;
        this.f3248aq = Float.valueOf(0.0f);
        this.f3249ar = null;
        this.f3250as = null;
        this.f3257az = false;
        this.f3206aA = false;
        this.f3207aB = false;
        this.f3208aC = 0;
        this.f3199Q = 0;
        this.f3214aI = null;
        this.f3215aJ = 0.0f;
        this.f3216aK = 0.0f;
        this.f3217aL = false;
        this.f3219aN = null;
        this.f3218aM = null;
        this.f3220aO = null;
        this.f3221aP = null;
        this.f3231aZ = null;
        this.f3258ba = null;
        this.f3259bb = null;
        if (z) {
            this.f3198P = null;
            this.f3189G.writeLock().lock();
            try {
                if (this.f3211aF != null) {
                    this.f3211aF.recycle();
                    this.f3211aF = null;
                }
                this.f3189G.writeLock().unlock();
                Bitmap bitmap = this.f3195M;
                if (bitmap != null && !this.f3197O) {
                    bitmap.recycle();
                }
                if (!(this.f3195M == null || !this.f3197O || (hVar = this.f3224aS) == null)) {
                    hVar.mo69809c();
                }
                this.f3251at = 0;
                this.f3252au = 0;
                this.f3253av = 0;
                this.f3255ax = null;
                this.f3256ay = null;
                this.f3222aQ = false;
                this.f3223aR = false;
                this.f3195M = null;
                this.f3196N = false;
                this.f3197O = false;
            } catch (Throwable th) {
                this.f3189G.writeLock().unlock();
                throw th;
            }
        }
        Map<Integer, List<C1083k>> map = this.f3200R;
        if (map != null) {
            for (Map.Entry<Integer, List<C1083k>> entry : map.entrySet()) {
                for (C1083k kVar : entry.getValue()) {
                    kVar.f3303e = false;
                    if (kVar.f3301c != null) {
                        kVar.f3301c.recycle();
                        kVar.f3301c = null;
                    }
                }
            }
            this.f3200R = null;
        }
        setGestureDetector(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGestureDetector(final Context context) {
        this.f3209aD = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.2
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (!SubsamplingScaleImageViewDragClose.this.f3237af || !SubsamplingScaleImageViewDragClose.this.f3222aQ || SubsamplingScaleImageViewDragClose.this.f3245an == null || motionEvent == null || motionEvent2 == null || ((Math.abs(motionEvent.getX() - motionEvent2.getX()) <= 50.0f && Math.abs(motionEvent.getY() - motionEvent2.getY()) <= 50.0f) || ((Math.abs(f) <= 500.0f && Math.abs(f2) <= 500.0f) || SubsamplingScaleImageViewDragClose.this.f3257az))) {
                    return super.onFling(motionEvent, motionEvent2, f, f2);
                }
                PointF pointF = new PointF(SubsamplingScaleImageViewDragClose.this.f3245an.x + (f * 0.25f), SubsamplingScaleImageViewDragClose.this.f3245an.y + (f2 * 0.25f));
                new C1074b(new PointF(((SubsamplingScaleImageViewDragClose.this.getWidth() / 2) - pointF.x) / SubsamplingScaleImageViewDragClose.this.f3243al, ((SubsamplingScaleImageViewDragClose.this.getHeight() / 2) - pointF.y) / SubsamplingScaleImageViewDragClose.this.f3243al)).m69826a(1).m69819b(false).m69820b(3).m69827a();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                SubsamplingScaleImageViewDragClose.this.performClick();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (!SubsamplingScaleImageViewDragClose.this.f3238ag || !SubsamplingScaleImageViewDragClose.this.f3222aQ || SubsamplingScaleImageViewDragClose.this.f3245an == null) {
                    return super.onDoubleTapEvent(motionEvent);
                }
                SubsamplingScaleImageViewDragClose.this.setGestureDetector(context);
                if (SubsamplingScaleImageViewDragClose.this.f3239ah) {
                    SubsamplingScaleImageViewDragClose.this.f3214aI = new PointF(motionEvent.getX(), motionEvent.getY());
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = SubsamplingScaleImageViewDragClose.this;
                    subsamplingScaleImageViewDragClose.f3246ao = new PointF(subsamplingScaleImageViewDragClose.f3245an.x, SubsamplingScaleImageViewDragClose.this.f3245an.y);
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose2 = SubsamplingScaleImageViewDragClose.this;
                    subsamplingScaleImageViewDragClose2.f3244am = subsamplingScaleImageViewDragClose2.f3243al;
                    SubsamplingScaleImageViewDragClose.this.f3207aB = true;
                    SubsamplingScaleImageViewDragClose.this.f3257az = true;
                    SubsamplingScaleImageViewDragClose.this.f3216aK = -1.0f;
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose3 = SubsamplingScaleImageViewDragClose.this;
                    subsamplingScaleImageViewDragClose3.f3219aN = subsamplingScaleImageViewDragClose3.m69947a(subsamplingScaleImageViewDragClose3.f3214aI);
                    SubsamplingScaleImageViewDragClose.this.f3220aO = new PointF(motionEvent.getX(), motionEvent.getY());
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose4 = SubsamplingScaleImageViewDragClose.this;
                    subsamplingScaleImageViewDragClose4.f3218aM = new PointF(subsamplingScaleImageViewDragClose4.f3219aN.x, SubsamplingScaleImageViewDragClose.this.f3219aN.y);
                    SubsamplingScaleImageViewDragClose.this.f3217aL = false;
                    return false;
                }
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose5 = SubsamplingScaleImageViewDragClose.this;
                subsamplingScaleImageViewDragClose5.m69898c(subsamplingScaleImageViewDragClose5.m69947a(new PointF(motionEvent.getX(), motionEvent.getY())), new PointF(motionEvent.getX(), motionEvent.getY()));
                return true;
            }
        });
        this.f3210aE = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                SubsamplingScaleImageViewDragClose.this.performClick();
                return true;
            }
        });
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        m69920a("onSizeChanged %dx%d -> %dx%d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i2));
        PointF center = getCenter();
        if (this.f3222aQ && center != null) {
            this.f3221aP = null;
            this.f3248aq = Float.valueOf(this.f3243al);
            this.f3249ar = center;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = true;
        boolean z2 = mode != 1073741824;
        if (mode2 == 1073741824) {
            z = false;
        }
        if (this.f3251at > 0 && this.f3252au > 0) {
            if (z2 && z) {
                size = m69856t();
                size2 = m69855u();
            } else if (z) {
                double u = m69855u();
                double t = m69856t();
                Double.isNaN(u);
                Double.isNaN(t);
                double d = u / t;
                double d2 = size;
                Double.isNaN(d2);
                size2 = (int) (d * d2);
            } else if (z2) {
                double t2 = m69856t();
                double u2 = m69855u();
                Double.isNaN(t2);
                Double.isNaN(u2);
                double d3 = t2 / u2;
                double d4 = size2;
                Double.isNaN(d4);
                size = (int) (d3 * d4);
            }
        }
        setMeasuredDimension(Math.max(size, getSuggestedMinimumWidth()), Math.max(size2, getSuggestedMinimumHeight()));
    }

    @Override // android.view.View
    public boolean onTouchEvent(@AbstractC0208af MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        C1073a aVar = this.f3221aP;
        if (aVar == null || aVar.f3275i) {
            C1073a aVar2 = this.f3221aP;
            if (!(aVar2 == null || aVar2.f3279m == null)) {
                try {
                    this.f3221aP.f3279m.mo69815b();
                } catch (Exception e) {
                    Log.w(f3187y, "Error thrown by animation listener", e);
                }
            }
            this.f3221aP = null;
            if (this.f3245an == null) {
                GestureDetector gestureDetector2 = this.f3210aE;
                if (gestureDetector2 != null) {
                    gestureDetector2.onTouchEvent(motionEvent);
                }
                return true;
            } else if (this.f3207aB || ((gestureDetector = this.f3209aD) != null && !gestureDetector.onTouchEvent(motionEvent))) {
                if (this.f3246ao == null) {
                    this.f3246ao = new PointF(0.0f, 0.0f);
                }
                if (this.f3247ap == null) {
                    this.f3247ap = new PointF(0.0f, 0.0f);
                }
                if (this.f3214aI == null) {
                    this.f3214aI = new PointF(0.0f, 0.0f);
                }
                float f = this.f3243al;
                this.f3247ap.set(this.f3245an);
                boolean a = m69941a(motionEvent);
                m69956a(f, this.f3247ap, 2);
                return a || super.onTouchEvent(motionEvent);
            } else {
                this.f3257az = false;
                this.f3206aA = false;
                this.f3208aC = 0;
                return true;
            }
        } else {
            m69902b(true);
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
        if (r1 != 262) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0127, code lost:
        if ((r12.f3243al * m69856t()) >= getWidth()) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0298, code lost:
        if ((r12.f3243al * m69856t()) >= getWidth()) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0407  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m69941a(@android.support.annotation.AbstractC0208af android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 1284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.m69941a(android.view.MotionEvent):boolean");
    }

    /* renamed from: b */
    private void m69902b(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m69898c(PointF pointF, PointF pointF2) {
        if (!this.f3237af) {
            PointF pointF3 = this.f3250as;
            if (pointF3 != null) {
                pointF.x = pointF3.x;
                pointF.y = this.f3250as.y;
            } else {
                pointF.x = m69856t() / 2;
                pointF.y = m69855u() / 2;
            }
        }
        float min = Math.min(this.f3203U, this.f3240ai);
        float f = this.f3243al;
        double d = min;
        Double.isNaN(d);
        boolean z = ((double) f) <= d * 0.9d || f == this.f3254aw;
        if (!z) {
            min = m69854v();
        }
        float f2 = min;
        int i = this.f3241aj;
        if (i == 3) {
            setScaleAndCenter(f2, pointF);
        } else if (i == 2 || !z || !this.f3237af) {
            new C1074b(f2, pointF).m69821a(false).m69825a(this.f3242ak).m69820b(4).m69827a();
        } else if (i == 1) {
            new C1074b(f2, pointF, pointF2).m69821a(false).m69825a(this.f3242ak).m69820b(4).m69827a();
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        int i2;
        Bitmap bitmap;
        float f;
        int i3;
        int i4;
        int i5;
        super.onDraw(canvas);
        m69859q();
        if (!(this.f3251at == 0 || this.f3252au == 0 || getWidth() == 0 || getHeight() == 0)) {
            if (this.f3200R == null && this.f3211aF != null) {
                m69948a(m69949a(canvas));
            }
            if (m69862o()) {
                m69858r();
                C1073a aVar = this.f3221aP;
                if (!(aVar == null || aVar.f3272f == null)) {
                    float f2 = this.f3243al;
                    if (this.f3247ap == null) {
                        this.f3247ap = new PointF(0.0f, 0.0f);
                    }
                    this.f3247ap.set(this.f3245an);
                    long currentTimeMillis = System.currentTimeMillis() - this.f3221aP.f3278l;
                    boolean z = currentTimeMillis > this.f3221aP.f3274h;
                    long min = Math.min(currentTimeMillis, this.f3221aP.f3274h);
                    this.f3243al = m69954a(this.f3221aP.f3276j, min, this.f3221aP.f3267a, this.f3221aP.f3268b - this.f3221aP.f3267a, this.f3221aP.f3274h);
                    float a = m69954a(this.f3221aP.f3276j, min, this.f3221aP.f3272f.x, this.f3221aP.f3273g.x - this.f3221aP.f3272f.x, this.f3221aP.f3274h);
                    float a2 = m69954a(this.f3221aP.f3276j, min, this.f3221aP.f3272f.y, this.f3221aP.f3273g.y - this.f3221aP.f3272f.y, this.f3221aP.f3274h);
                    this.f3245an.x -= m69885e(this.f3221aP.f3270d.x) - a;
                    this.f3245an.y -= m69881f(this.f3221aP.f3270d.y) - a2;
                    m69887d(z || this.f3221aP.f3267a == this.f3221aP.f3268b);
                    m69956a(f2, this.f3247ap, this.f3221aP.f3277k);
                    m69892c(z);
                    if (z) {
                        if (this.f3221aP.f3279m != null) {
                            try {
                                this.f3221aP.f3279m.mo69816a();
                            } catch (Exception e) {
                                Log.w(f3187y, "Error thrown by animation listener", e);
                            }
                        }
                        this.f3221aP = null;
                    }
                    invalidate();
                }
                if (this.f3200R == null || !m69864n()) {
                    i2 = 15;
                    i = 5;
                    if (this.f3195M != null) {
                        float f3 = this.f3243al;
                        if (this.f3196N) {
                            f3 *= this.f3251at / bitmap.getWidth();
                            f = this.f3243al * (this.f3252au / this.f3195M.getHeight());
                        } else {
                            f = f3;
                        }
                        if (this.f3258ba == null) {
                            this.f3258ba = new Matrix();
                        }
                        this.f3258ba.reset();
                        this.f3258ba.postScale(f3, f);
                        this.f3258ba.postRotate(getRequiredRotation());
                        this.f3258ba.postTranslate(this.f3245an.x, this.f3245an.y);
                        if (getRequiredRotation() == 180) {
                            Matrix matrix = this.f3258ba;
                            float f4 = this.f3243al;
                            matrix.postTranslate(this.f3251at * f4, f4 * this.f3252au);
                        } else if (getRequiredRotation() == 90) {
                            this.f3258ba.postTranslate(this.f3243al * this.f3252au, 0.0f);
                        } else if (getRequiredRotation() == 270) {
                            this.f3258ba.postTranslate(0.0f, this.f3243al * this.f3251at);
                        }
                        if (this.f3230aY != null) {
                            if (this.f3259bb == null) {
                                this.f3259bb = new RectF();
                            }
                            RectF rectF = this.f3259bb;
                            float width = this.f3196N ? this.f3195M.getWidth() : this.f3251at;
                            if (this.f3196N) {
                                i3 = this.f3195M.getHeight();
                            } else {
                                i3 = this.f3252au;
                            }
                            rectF.set(0.0f, 0.0f, width, i3);
                            this.f3258ba.mapRect(this.f3259bb);
                            canvas.drawRect(this.f3259bb, this.f3230aY);
                        }
                        canvas.drawBitmap(this.f3195M, this.f3258ba, this.f3227aV);
                    }
                } else {
                    int min2 = Math.min(this.f3199Q, m69915b(this.f3243al));
                    boolean z2 = false;
                    for (Map.Entry<Integer, List<C1083k>> entry : this.f3200R.entrySet()) {
                        if (entry.getKey().intValue() == min2) {
                            for (C1083k kVar : entry.getValue()) {
                                if (kVar.f3303e && (kVar.f3302d || kVar.f3301c == null)) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    for (Map.Entry<Integer, List<C1083k>> entry2 : this.f3200R.entrySet()) {
                        if (entry2.getKey().intValue() == min2 || z2) {
                            for (C1083k kVar2 : entry2.getValue()) {
                                m69897c(kVar2.f3299a, kVar2.f3304f);
                                if (kVar2.f3302d || kVar2.f3301c == null) {
                                    i5 = 15;
                                    i4 = 5;
                                    if (kVar2.f3302d && this.f3201S) {
                                        canvas.drawText("LOADING", kVar2.f3304f.left + m69955a(5), kVar2.f3304f.top + m69955a(35), this.f3228aW);
                                    }
                                } else {
                                    if (this.f3230aY != null) {
                                        canvas.drawRect(kVar2.f3304f, this.f3230aY);
                                    }
                                    if (this.f3258ba == null) {
                                        this.f3258ba = new Matrix();
                                    }
                                    this.f3258ba.reset();
                                    i4 = 5;
                                    i5 = 15;
                                    m69917a(this.f3192J, 0.0f, 0.0f, kVar2.f3301c.getWidth(), 0.0f, kVar2.f3301c.getWidth(), kVar2.f3301c.getHeight(), 0.0f, kVar2.f3301c.getHeight());
                                    if (getRequiredRotation() == 0) {
                                        m69917a(this.f3193K, kVar2.f3304f.left, kVar2.f3304f.top, kVar2.f3304f.right, kVar2.f3304f.top, kVar2.f3304f.right, kVar2.f3304f.bottom, kVar2.f3304f.left, kVar2.f3304f.bottom);
                                    } else if (getRequiredRotation() == 90) {
                                        m69917a(this.f3193K, kVar2.f3304f.right, kVar2.f3304f.top, kVar2.f3304f.right, kVar2.f3304f.bottom, kVar2.f3304f.left, kVar2.f3304f.bottom, kVar2.f3304f.left, kVar2.f3304f.top);
                                    } else if (getRequiredRotation() == 180) {
                                        m69917a(this.f3193K, kVar2.f3304f.right, kVar2.f3304f.bottom, kVar2.f3304f.left, kVar2.f3304f.bottom, kVar2.f3304f.left, kVar2.f3304f.top, kVar2.f3304f.right, kVar2.f3304f.top);
                                    } else if (getRequiredRotation() == 270) {
                                        m69917a(this.f3193K, kVar2.f3304f.left, kVar2.f3304f.bottom, kVar2.f3304f.left, kVar2.f3304f.top, kVar2.f3304f.right, kVar2.f3304f.top, kVar2.f3304f.right, kVar2.f3304f.bottom);
                                    }
                                    this.f3258ba.setPolyToPoly(this.f3192J, 0, this.f3193K, 0, 4);
                                    canvas.drawBitmap(kVar2.f3301c, this.f3258ba, this.f3227aV);
                                    if (this.f3201S) {
                                        canvas.drawRect(kVar2.f3304f, this.f3229aX);
                                    }
                                }
                                if (kVar2.f3303e && this.f3201S) {
                                    canvas.drawText("ISS " + kVar2.f3300b + " RECT " + kVar2.f3299a.top + C16737c.f52602r + kVar2.f3299a.left + C16737c.f52602r + kVar2.f3299a.bottom + C16737c.f52602r + kVar2.f3299a.right, kVar2.f3304f.left + m69955a(i4), kVar2.f3304f.top + m69955a(i5), this.f3228aW);
                                }
                            }
                        }
                    }
                    i2 = 15;
                    i = 5;
                }
                if (this.f3201S) {
                    canvas.drawText("Scale: " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.f3243al)) + " (" + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(m69854v())) + " - " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.f3203U)) + ")", m69955a(i), m69955a(i2), this.f3228aW);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Translate: ");
                    sb.append(String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.f3245an.x)));
                    sb.append(C16737c.f52579I);
                    sb.append(String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.f3245an.y)));
                    canvas.drawText(sb.toString(), (float) m69955a(i), (float) m69955a(30), this.f3228aW);
                    PointF center = getCenter();
                    canvas.drawText("Source center: " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(center.x)) + C16737c.f52579I + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(center.y)), m69955a(i), m69955a(45), this.f3228aW);
                    C1073a aVar2 = this.f3221aP;
                    if (aVar2 != null) {
                        PointF b = m69910b(aVar2.f3269c);
                        PointF b2 = m69910b(this.f3221aP.f3271e);
                        PointF b3 = m69910b(this.f3221aP.f3270d);
                        canvas.drawCircle(b.x, b.y, m69955a(10), this.f3229aX);
                        this.f3229aX.setColor(SupportMenu.CATEGORY_MASK);
                        canvas.drawCircle(b2.x, b2.y, m69955a(20), this.f3229aX);
                        this.f3229aX.setColor(-16776961);
                        canvas.drawCircle(b3.x, b3.y, m69955a(25), this.f3229aX);
                        this.f3229aX.setColor(-16711681);
                        canvas.drawCircle(getWidth() / 2, getHeight() / 2, m69955a(30), this.f3229aX);
                    }
                    if (this.f3214aI != null) {
                        this.f3229aX.setColor(SupportMenu.CATEGORY_MASK);
                        canvas.drawCircle(this.f3214aI.x, this.f3214aI.y, m69955a(20), this.f3229aX);
                    }
                    if (this.f3219aN != null) {
                        this.f3229aX.setColor(-16776961);
                        canvas.drawCircle(m69885e(this.f3219aN.x), m69881f(this.f3219aN.y), m69955a(35), this.f3229aX);
                    }
                    if (this.f3220aO != null && this.f3207aB) {
                        this.f3229aX.setColor(-16711681);
                        canvas.drawCircle(this.f3220aO.x, this.f3220aO.y, m69955a(30), this.f3229aX);
                    }
                    this.f3229aX.setColor(-65281);
                }
            }
        }
    }

    /* renamed from: a */
    private void m69917a(float[] fArr, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        fArr[4] = f5;
        fArr[5] = f6;
        fArr[6] = f7;
        fArr[7] = f8;
    }

    /* renamed from: n */
    private boolean m69864n() {
        boolean z = true;
        if (!(this.f3195M == null || this.f3196N)) {
            return true;
        }
        Map<Integer, List<C1083k>> map = this.f3200R;
        if (map == null) {
            return false;
        }
        for (Map.Entry<Integer, List<C1083k>> entry : map.entrySet()) {
            if (entry.getKey().intValue() == this.f3199Q) {
                for (C1083k kVar : entry.getValue()) {
                    if (kVar.f3302d || kVar.f3301c == null) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    /* renamed from: o */
    private boolean m69862o() {
        boolean z = getWidth() > 0 && getHeight() > 0 && this.f3251at > 0 && this.f3252au > 0 && (this.f3195M != null || m69864n());
        if (!this.f3222aQ && z) {
            m69858r();
            this.f3222aQ = true;
            m69891d();
            AbstractC1080h hVar = this.f3224aS;
            if (hVar != null) {
                hVar.mo69813a();
            }
        }
        return z;
    }

    /* renamed from: p */
    private boolean m69860p() {
        boolean n = m69864n();
        if (!this.f3223aR && n) {
            m69858r();
            this.f3223aR = true;
            m69882f();
            AbstractC1080h hVar = this.f3224aS;
            if (hVar != null) {
                hVar.mo69811b();
            }
        }
        return n;
    }

    /* renamed from: q */
    private void m69859q() {
        if (this.f3227aV == null) {
            this.f3227aV = new Paint();
            this.f3227aV.setAntiAlias(true);
            this.f3227aV.setFilterBitmap(true);
            this.f3227aV.setDither(true);
        }
        if ((this.f3228aW == null || this.f3229aX == null) && this.f3201S) {
            this.f3228aW = new Paint();
            this.f3228aW.setTextSize(m69955a(12));
            this.f3228aW.setColor(-65281);
            this.f3228aW.setStyle(Paint.Style.FILL);
            this.f3229aX = new Paint();
            this.f3229aX.setColor(-65281);
            this.f3229aX.setStyle(Paint.Style.STROKE);
            this.f3229aX.setStrokeWidth(m69955a(1));
        }
    }

    /* renamed from: a */
    private synchronized void m69948a(@AbstractC0208af Point point) {
        m69920a("initialiseBaseLayer maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        this.f3231aZ = new C1082j(0.0f, new PointF(0.0f, 0.0f));
        m69918a(true, this.f3231aZ);
        this.f3199Q = m69915b(this.f3231aZ.f3298b);
        if (this.f3199Q > 1) {
            this.f3199Q /= 2;
        }
        if (this.f3199Q != 1 || this.f3255ax != null || m69856t() >= point.x || m69855u() >= point.y) {
            m69911b(point);
            for (C1083k kVar : this.f3200R.get(Integer.valueOf(this.f3199Q))) {
                m69942a(new AsyncTaskC1084l(this, this.f3211aF, kVar));
            }
            m69892c(true);
        } else {
            this.f3211aF.recycle();
            this.f3211aF = null;
            m69942a(new AsyncTaskC1075c(this, getContext(), this.f3212aG, this.f3198P, false));
        }
    }

    /* renamed from: c */
    private void m69892c(boolean z) {
        if (!(this.f3211aF == null || this.f3200R == null)) {
            int min = Math.min(this.f3199Q, m69915b(this.f3243al));
            for (Map.Entry<Integer, List<C1083k>> entry : this.f3200R.entrySet()) {
                for (C1083k kVar : entry.getValue()) {
                    if (kVar.f3300b < min || (kVar.f3300b > min && kVar.f3300b != this.f3199Q)) {
                        kVar.f3303e = false;
                        if (kVar.f3301c != null) {
                            kVar.f3301c.recycle();
                            kVar.f3301c = null;
                        }
                    }
                    if (kVar.f3300b == min) {
                        if (m69940a(kVar)) {
                            kVar.f3303e = true;
                            if (!kVar.f3302d && kVar.f3301c == null && z) {
                                m69942a(new AsyncTaskC1084l(this, this.f3211aF, kVar));
                            }
                        } else if (kVar.f3300b != this.f3199Q) {
                            kVar.f3303e = false;
                            if (kVar.f3301c != null) {
                                kVar.f3301c.recycle();
                                kVar.f3301c = null;
                            }
                        }
                    } else if (kVar.f3300b == this.f3199Q) {
                        kVar.f3303e = true;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m69940a(C1083k kVar) {
        return m69900c(0.0f) <= ((float) kVar.f3299a.right) && ((float) kVar.f3299a.left) <= m69900c((float) getWidth()) && m69890d(0.0f) <= ((float) kVar.f3299a.bottom) && ((float) kVar.f3299a.top) <= m69890d((float) getHeight());
    }

    /* renamed from: r */
    private void m69858r() {
        Float f;
        if (getWidth() != 0 && getHeight() != 0 && this.f3251at > 0 && this.f3252au > 0) {
            if (!(this.f3249ar == null || (f = this.f3248aq) == null)) {
                this.f3243al = f.floatValue();
                if (this.f3245an == null) {
                    this.f3245an = new PointF();
                }
                this.f3245an.x = (getWidth() / 2) - (this.f3243al * this.f3249ar.x);
                this.f3245an.y = (getHeight() / 2) - (this.f3243al * this.f3249ar.y);
                this.f3249ar = null;
                this.f3248aq = null;
                m69887d(true);
                m69892c(true);
            }
            m69887d(false);
        }
    }

    /* renamed from: b */
    private int m69915b(float f) {
        int i;
        if (this.f3204V > 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            f *= this.f3204V / ((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f);
        }
        int t = (int) (m69856t() * f);
        int u = (int) (m69855u() * f);
        if (t == 0 || u == 0) {
            return 32;
        }
        int i2 = 1;
        if (m69855u() > u || m69856t() > t) {
            i = Math.round(m69855u() / u);
            int round = Math.round(m69856t() / t);
            if (i >= round) {
                i = round;
            }
        } else {
            i = 1;
        }
        while (true) {
            int i3 = i2 * 2;
            if (i3 >= i) {
                return i2;
            }
            i2 = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m69918a(boolean z, C1082j jVar) {
        float f;
        float f2;
        int i;
        if (this.f3205W == 2 && m69901c()) {
            z = false;
        }
        PointF pointF = jVar.f3297a;
        float g = m69878g(jVar.f3298b);
        float t = m69856t() * g;
        float u = m69855u() * g;
        if (this.f3205W == 3 && m69901c()) {
            pointF.x = Math.max(pointF.x, (getWidth() / 2) - t);
            pointF.y = Math.max(pointF.y, (getHeight() / 2) - u);
        } else if (z) {
            pointF.x = Math.max(pointF.x, getWidth() - t);
            pointF.y = Math.max(pointF.y, getHeight() - u);
        } else {
            pointF.x = Math.max(pointF.x, -t);
            pointF.y = Math.max(pointF.y, -u);
        }
        float f3 = 0.5f;
        float paddingLeft = (getPaddingLeft() > 0 || getPaddingRight() > 0) ? getPaddingLeft() / (getPaddingLeft() + getPaddingRight()) : 0.5f;
        if (getPaddingTop() > 0 || getPaddingBottom() > 0) {
            f3 = getPaddingTop() / (getPaddingTop() + getPaddingBottom());
        }
        if (this.f3205W == 3 && m69901c()) {
            f = Math.max(0, getWidth() / 2);
            i = Math.max(0, getHeight() / 2);
        } else if (z) {
            f = Math.max(0.0f, (getWidth() - t) * paddingLeft);
            f2 = Math.max(0.0f, (getHeight() - u) * f3);
            pointF.x = Math.min(pointF.x, f);
            pointF.y = Math.min(pointF.y, f2);
            jVar.f3298b = g;
        } else {
            f = Math.max(0, getWidth());
            i = Math.max(0, getHeight());
        }
        f2 = i;
        pointF.x = Math.min(pointF.x, f);
        pointF.y = Math.min(pointF.y, f2);
        jVar.f3298b = g;
    }

    /* renamed from: d */
    private void m69887d(boolean z) {
        boolean z2;
        if (this.f3245an == null) {
            z2 = true;
            this.f3245an = new PointF(0.0f, 0.0f);
        } else {
            z2 = false;
        }
        if (this.f3231aZ == null) {
            this.f3231aZ = new C1082j(0.0f, new PointF(0.0f, 0.0f));
        }
        this.f3231aZ.f3298b = this.f3243al;
        this.f3231aZ.f3297a.set(this.f3245an);
        m69918a(z, this.f3231aZ);
        this.f3243al = this.f3231aZ.f3298b;
        this.f3245an.set(this.f3231aZ.f3297a);
        if (z2 && this.f3232aa != 4) {
            this.f3245an.set(m69961a(m69856t() / 2, m69855u() / 2, this.f3243al));
        }
    }

    /* renamed from: b */
    private void m69911b(Point point) {
        int i = 1;
        m69920a("initialiseTileMap maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        this.f3200R = new LinkedHashMap();
        int i2 = this.f3199Q;
        int i3 = 1;
        int i4 = 1;
        while (true) {
            int t = m69856t() / i3;
            int u = m69855u() / i4;
            int i5 = t / i2;
            int i6 = u / i2;
            while (true) {
                if (i5 + i3 + i <= point.x) {
                    double d = i5;
                    double width = getWidth();
                    Double.isNaN(width);
                    if (d <= width * 1.25d || i2 >= this.f3199Q) {
                        break;
                    }
                }
                i3++;
                t = m69856t() / i3;
                i5 = t / i2;
                i = 1;
            }
            while (true) {
                if (i6 + i4 + i <= point.y) {
                    double height = getHeight();
                    Double.isNaN(height);
                    if (i6 <= height * 1.25d || i2 >= this.f3199Q) {
                        break;
                    }
                }
                i4++;
                u = m69855u() / i4;
                i6 = u / i2;
                i = 1;
            }
            ArrayList arrayList = new ArrayList(i3 * i4);
            int i7 = 0;
            while (i7 < i3) {
                int i8 = 0;
                while (i8 < i4) {
                    C1083k kVar = new C1083k();
                    kVar.f3300b = i2;
                    kVar.f3303e = i2 == this.f3199Q;
                    kVar.f3299a = new Rect(i7 * t, i8 * u, i7 == i3 + (-1) ? m69856t() : (i7 + 1) * t, i8 == i4 + (-1) ? m69855u() : (i8 + 1) * u);
                    kVar.f3304f = new Rect(0, 0, 0, 0);
                    kVar.f3305g = new Rect(kVar.f3299a);
                    arrayList.add(kVar);
                    i8++;
                }
                i7++;
            }
            this.f3200R.put(Integer.valueOf(i2), arrayList);
            if (i2 != 1) {
                i2 /= 2;
                i = 1;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m69921a(ImageRegionDecoder imageRegionDecoder, int i, int i2, int i3) {
        m69920a("onTilesInited sWidth=%d, sHeight=%d, sOrientation=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.f3202T));
        if (this.f3251at > 0 && this.f3252au > 0 && !(this.f3251at == i && this.f3252au == i2)) {
            m69919a(false);
            if (this.f3195M != null) {
                if (!this.f3197O) {
                    this.f3195M.recycle();
                }
                this.f3195M = null;
                if (this.f3224aS != null && this.f3197O) {
                    this.f3224aS.mo69809c();
                }
                this.f3196N = false;
                this.f3197O = false;
            }
        }
        this.f3211aF = imageRegionDecoder;
        this.f3251at = i;
        this.f3252au = i2;
        this.f3253av = i3;
        m69862o();
        if (!m69860p() && this.f3233ab > 0 && this.f3233ab != Integer.MAX_VALUE && this.f3234ac > 0 && this.f3234ac != Integer.MAX_VALUE && getWidth() > 0 && getHeight() > 0) {
            m69948a(new Point(this.f3233ab, this.f3234ac));
        }
        invalidate();
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public synchronized void m69857s() {
        m69920a("onTileLoaded", new Object[0]);
        m69862o();
        m69860p();
        if (m69864n() && this.f3195M != null) {
            if (!this.f3197O) {
                this.f3195M.recycle();
            }
            this.f3195M = null;
            if (this.f3224aS != null && this.f3197O) {
                this.f3224aS.mo69809c();
            }
            this.f3196N = false;
            this.f3197O = false;
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m69951a(Bitmap bitmap) {
        m69920a("onPreviewLoaded", new Object[0]);
        if (this.f3195M == null && !this.f3223aR) {
            if (this.f3256ay != null) {
                this.f3195M = Bitmap.createBitmap(bitmap, this.f3256ay.left, this.f3256ay.top, this.f3256ay.width(), this.f3256ay.height());
            } else {
                this.f3195M = bitmap;
            }
            this.f3196N = true;
            if (m69862o()) {
                invalidate();
                requestLayout();
            }
            return;
        }
        bitmap.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m69950a(Bitmap bitmap, int i, boolean z) {
        m69920a("onImageLoaded", new Object[0]);
        if (this.f3251at > 0 && this.f3252au > 0 && !(this.f3251at == bitmap.getWidth() && this.f3252au == bitmap.getHeight())) {
            m69919a(false);
        }
        if (this.f3195M != null && !this.f3197O) {
            this.f3195M.recycle();
        }
        if (!(this.f3195M == null || !this.f3197O || this.f3224aS == null)) {
            this.f3224aS.mo69809c();
        }
        this.f3196N = false;
        this.f3197O = z;
        this.f3195M = bitmap;
        this.f3251at = bitmap.getWidth();
        this.f3252au = bitmap.getHeight();
        this.f3253av = i;
        boolean o = m69862o();
        boolean p = m69860p();
        if (o || p) {
            invalidate();
            requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    @android.support.annotation.AbstractC0230d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m69952a(android.content.Context r10, java.lang.String r11) {
        /*
            r9 = this;
            java.lang.String r0 = "content"
            boolean r0 = r11.startsWith(r0)
            r1 = 0
            if (r0 == 0) goto L6f
            r0 = 0
            java.lang.String r2 = "orientation"
            java.lang.String[] r5 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            android.net.Uri r4 = android.net.Uri.parse(r11)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r0 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            if (r0 == 0) goto L51
            boolean r10 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            if (r10 == 0) goto L51
            int r10 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.util.List<java.lang.Integer> r11 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f3188z     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            boolean r11 = r11.contains(r2)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            if (r11 == 0) goto L3b
            r11 = -1
            if (r10 == r11) goto L3b
            goto L52
        L3b:
            java.lang.String r11 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f3187y     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            r2.<init>()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.lang.String r3 = "Unsupported orientation: "
            r2.append(r3)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            r2.append(r10)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.lang.String r10 = r2.toString()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            android.util.Log.w(r11, r10)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
        L51:
            r10 = 0
        L52:
            if (r0 == 0) goto L57
            r0.close()
        L57:
            r1 = r10
            goto Lcc
        L5a:
            r10 = move-exception
            goto L69
        L5c:
            java.lang.String r10 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f3187y     // Catch: java.lang.Throwable -> L5a
            java.lang.String r11 = "Could not get orientation of image from media store"
            android.util.Log.w(r10, r11)     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto Lcc
            r0.close()
            goto Lcc
        L69:
            if (r0 == 0) goto L6e
            r0.close()
        L6e:
            throw r10
        L6f:
            java.lang.String r10 = "file:///"
            boolean r10 = r11.startsWith(r10)
            if (r10 == 0) goto Lcc
            java.lang.String r10 = "file:///android_asset/"
            boolean r10 = r11.startsWith(r10)
            if (r10 != 0) goto Lcc
            android.support.f.a r10 = new android.support.f.a     // Catch: java.lang.Exception -> Lc5
            r0 = 7
            java.lang.String r11 = r11.substring(r0)     // Catch: java.lang.Exception -> Lc5
            r10.<init>(r11)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r11 = "Orientation"
            r0 = 1
            int r10 = r10.m71110a(r11, r0)     // Catch: java.lang.Exception -> Lc5
            if (r10 == r0) goto Lcc
            if (r10 != 0) goto L95
            goto Lcc
        L95:
            r11 = 6
            if (r10 != r11) goto L9d
            r10 = 90
            r1 = 90
            goto Lcc
        L9d:
            r11 = 3
            if (r10 != r11) goto La5
            r10 = 180(0xb4, float:2.52E-43)
            r1 = 180(0xb4, float:2.52E-43)
            goto Lcc
        La5:
            r11 = 8
            if (r10 != r11) goto Lae
            r10 = 270(0x10e, float:3.78E-43)
            r1 = 270(0x10e, float:3.78E-43)
            goto Lcc
        Lae:
            java.lang.String r11 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f3187y     // Catch: java.lang.Exception -> Lc5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc5
            r0.<init>()     // Catch: java.lang.Exception -> Lc5
            java.lang.String r2 = "Unsupported EXIF orientation: "
            r0.append(r2)     // Catch: java.lang.Exception -> Lc5
            r0.append(r10)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r10 = r0.toString()     // Catch: java.lang.Exception -> Lc5
            android.util.Log.w(r11, r10)     // Catch: java.lang.Exception -> Lc5
            goto Lcc
        Lc5:
            java.lang.String r10 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f3187y
            java.lang.String r11 = "Could not get EXIF orientation of image"
            android.util.Log.w(r10, r11)
        Lcc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.m69952a(android.content.Context, java.lang.String):int");
    }

    /* renamed from: a */
    private void m69942a(AsyncTask<Void, Void, ?> asyncTask) {
        asyncTask.executeOnExecutor(this.f3235ad, new Void[0]);
    }

    /* renamed from: a */
    private void m69922a(ImageViewState imageViewState) {
        if (imageViewState != null && f3188z.contains(Integer.valueOf(imageViewState.getOrientation()))) {
            this.f3202T = imageViewState.getOrientation();
            this.f3248aq = Float.valueOf(imageViewState.getScale());
            this.f3249ar = imageViewState.getCenter();
            invalidate();
        }
    }

    public void setMaxTileSize(int i) {
        this.f3233ab = i;
        this.f3234ac = i;
    }

    public void setMaxTileSize(int i, int i2) {
        this.f3233ab = i;
        this.f3234ac = i2;
    }

    @AbstractC0208af
    /* renamed from: a */
    private Point m69949a(Canvas canvas) {
        return new Point(Math.min(canvas.getMaximumBitmapWidth(), this.f3233ab), Math.min(canvas.getMaximumBitmapHeight(), this.f3234ac));
    }

    /* renamed from: t */
    private int m69856t() {
        int requiredRotation = getRequiredRotation();
        if (requiredRotation == 90 || requiredRotation == 270) {
            return this.f3252au;
        }
        return this.f3251at;
    }

    /* renamed from: u */
    private int m69855u() {
        int requiredRotation = getRequiredRotation();
        if (requiredRotation == 90 || requiredRotation == 270) {
            return this.f3251at;
        }
        return this.f3252au;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC0230d
    /* renamed from: b */
    public void m69908b(Rect rect, Rect rect2) {
        if (getRequiredRotation() == 0) {
            rect2.set(rect);
        } else if (getRequiredRotation() == 90) {
            rect2.set(rect.top, this.f3252au - rect.right, rect.bottom, this.f3252au - rect.left);
        } else if (getRequiredRotation() == 180) {
            rect2.set(this.f3251at - rect.right, this.f3252au - rect.bottom, this.f3251at - rect.left, this.f3252au - rect.top);
        } else {
            rect2.set(this.f3251at - rect.bottom, rect.left, this.f3251at - rect.top, rect.right);
        }
    }

    @AbstractC0230d
    private int getRequiredRotation() {
        int i = this.f3202T;
        return i == -1 ? this.f3253av : i;
    }

    /* renamed from: a */
    private float m69960a(float f, float f2, float f3, float f4) {
        float f5 = f - f2;
        float f6 = f3 - f4;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    /* renamed from: a */
    public void m69964a() {
        m69919a(true);
        this.f3227aV = null;
        this.f3228aW = null;
        this.f3229aX = null;
        this.f3230aY = null;
    }

    /* renamed from: c */
    private float m69900c(float f) {
        PointF pointF = this.f3245an;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f - pointF.x) / this.f3243al;
    }

    /* renamed from: d */
    private float m69890d(float f) {
        PointF pointF = this.f3245an;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f - pointF.y) / this.f3243al;
    }

    /* renamed from: a */
    public void m69944a(Rect rect, Rect rect2) {
        if (this.f3245an != null && this.f3222aQ) {
            rect2.set((int) m69900c(rect.left), (int) m69890d(rect.top), (int) m69900c(rect.right), (int) m69890d(rect.bottom));
            m69908b(rect2, rect2);
            rect2.set(Math.max(0, rect2.left), Math.max(0, rect2.top), Math.min(this.f3251at, rect2.right), Math.min(this.f3252au, rect2.bottom));
            Rect rect3 = this.f3255ax;
            if (rect3 != null) {
                rect2.offset(rect3.left, this.f3255ax.top);
            }
        }
    }

    /* renamed from: a */
    public void m69945a(Rect rect) {
        if (this.f3245an != null && this.f3222aQ) {
            rect.set(0, 0, getWidth(), getHeight());
            m69944a(rect, rect);
        }
    }

    @AbstractC0209ag
    /* renamed from: a */
    public final PointF m69947a(PointF pointF) {
        return m69958a(pointF.x, pointF.y, new PointF());
    }

    @AbstractC0209ag
    /* renamed from: a */
    public final PointF m69962a(float f, float f2) {
        return m69958a(f, f2, new PointF());
    }

    @AbstractC0209ag
    /* renamed from: a */
    public final PointF m69946a(PointF pointF, @AbstractC0208af PointF pointF2) {
        return m69958a(pointF.x, pointF.y, pointF2);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public final PointF m69958a(float f, float f2, @AbstractC0208af PointF pointF) {
        if (this.f3245an == null) {
            return null;
        }
        pointF.set(m69900c(f), m69890d(f2));
        return pointF;
    }

    /* renamed from: e */
    private float m69885e(float f) {
        PointF pointF = this.f3245an;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f * this.f3243al) + pointF.x;
    }

    /* renamed from: f */
    private float m69881f(float f) {
        PointF pointF = this.f3245an;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f * this.f3243al) + pointF.y;
    }

    @AbstractC0209ag
    /* renamed from: b */
    public final PointF m69910b(PointF pointF) {
        return m69913b(pointF.x, pointF.y, new PointF());
    }

    @AbstractC0209ag
    /* renamed from: b */
    public final PointF m69914b(float f, float f2) {
        return m69913b(f, f2, new PointF());
    }

    @AbstractC0209ag
    /* renamed from: b */
    public final PointF m69909b(PointF pointF, @AbstractC0208af PointF pointF2) {
        return m69913b(pointF.x, pointF.y, pointF2);
    }

    @AbstractC0209ag
    /* renamed from: b */
    public final PointF m69913b(float f, float f2, @AbstractC0208af PointF pointF) {
        if (this.f3245an == null) {
            return null;
        }
        pointF.set(m69885e(f), m69881f(f2));
        return pointF;
    }

    /* renamed from: c */
    private void m69897c(@AbstractC0208af Rect rect, @AbstractC0208af Rect rect2) {
        rect2.set((int) m69885e(rect.left), (int) m69881f(rect.top), (int) m69885e(rect.right), (int) m69881f(rect.bottom));
    }

    @AbstractC0208af
    /* renamed from: a */
    private PointF m69961a(float f, float f2, float f3) {
        int paddingLeft = getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2);
        int paddingTop = getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
        if (this.f3231aZ == null) {
            this.f3231aZ = new C1082j(0.0f, new PointF(0.0f, 0.0f));
        }
        this.f3231aZ.f3298b = f3;
        this.f3231aZ.f3297a.set(paddingLeft - (f * f3), paddingTop - (f2 * f3));
        m69918a(true, this.f3231aZ);
        return this.f3231aZ.f3297a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC0208af
    /* renamed from: a */
    public PointF m69959a(float f, float f2, float f3, @AbstractC0208af PointF pointF) {
        PointF a = m69961a(f, f2, f3);
        pointF.set(((getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2)) - a.x) / f3, ((getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2)) - a.y) / f3);
        return pointF;
    }

    /* renamed from: v */
    private float m69854v() {
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i = this.f3232aa;
        if (i == 2 || i == 4) {
            return Math.max((getWidth() - paddingLeft) / m69856t(), (getHeight() - paddingBottom) / m69855u());
        }
        if (i == 3) {
            float f = this.f3254aw;
            if (f > 0.0f) {
                return f;
            }
        }
        return Math.min((getWidth() - paddingLeft) / m69856t(), (getHeight() - paddingBottom) / m69855u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public float m69878g(float f) {
        return Math.min(this.f3203U, Math.max(m69854v(), f));
    }

    /* renamed from: a */
    private float m69954a(int i, long j, float f, float f2, long j2) {
        if (i == 1) {
            return m69953a(j, f, f2, j2);
        }
        if (i == 2) {
            return m69912b(j, f, f2, j2);
        }
        throw new IllegalStateException("Unexpected easing type: " + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC0230d
    /* renamed from: a */
    public void m69920a(String str, Object... objArr) {
        if (this.f3201S) {
            Log.d(f3187y, String.format(str, objArr));
        }
    }

    /* renamed from: a */
    private int m69955a(int i) {
        return (int) (this.f3194L * i);
    }

    public final void setRegionDecoderClass(@AbstractC0208af Class<? extends ImageRegionDecoder> cls) {
        if (cls != null) {
            this.f3213aH = new CompatDecoderFactory(cls);
            return;
        }
        throw new IllegalArgumentException("Decoder class cannot be set to null");
    }

    public final void setRegionDecoderFactory(@AbstractC0208af DecoderFactory<? extends ImageRegionDecoder> decoderFactory) {
        if (decoderFactory != null) {
            this.f3213aH = decoderFactory;
            return;
        }
        throw new IllegalArgumentException("Decoder factory cannot be set to null");
    }

    public final void setBitmapDecoderClass(@AbstractC0208af Class<? extends ImageDecoder> cls) {
        if (cls != null) {
            this.f3212aG = new CompatDecoderFactory(cls);
            return;
        }
        throw new IllegalArgumentException("Decoder class cannot be set to null");
    }

    public final void setBitmapDecoderFactory(@AbstractC0208af DecoderFactory<? extends ImageDecoder> decoderFactory) {
        if (decoderFactory != null) {
            this.f3212aG = decoderFactory;
            return;
        }
        throw new IllegalArgumentException("Decoder factory cannot be set to null");
    }

    /* renamed from: a */
    public final void m69943a(RectF rectF) {
        if (m69901c()) {
            float t = this.f3243al * m69856t();
            float u = this.f3243al * m69855u();
            int i = this.f3205W;
            if (i == 3) {
                rectF.top = Math.max(0.0f, -(this.f3245an.y - (getHeight() / 2)));
                rectF.left = Math.max(0.0f, -(this.f3245an.x - (getWidth() / 2)));
                rectF.bottom = Math.max(0.0f, this.f3245an.y - ((getHeight() / 2) - u));
                rectF.right = Math.max(0.0f, this.f3245an.x - ((getWidth() / 2) - t));
            } else if (i == 2) {
                rectF.top = Math.max(0.0f, -(this.f3245an.y - getHeight()));
                rectF.left = Math.max(0.0f, -(this.f3245an.x - getWidth()));
                rectF.bottom = Math.max(0.0f, this.f3245an.y + u);
                rectF.right = Math.max(0.0f, this.f3245an.x + t);
            } else {
                rectF.top = Math.max(0.0f, -this.f3245an.y);
                rectF.left = Math.max(0.0f, -this.f3245an.x);
                rectF.bottom = Math.max(0.0f, (u + this.f3245an.y) - getHeight());
                rectF.right = Math.max(0.0f, (t + this.f3245an.x) - getWidth());
            }
        }
    }

    public final void setPanLimit(int i) {
        if (f3161C.contains(Integer.valueOf(i))) {
            this.f3205W = i;
            if (m69901c()) {
                m69887d(true);
                invalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid pan limit: " + i);
    }

    public final void setMinimumScaleType(int i) {
        if (f3162D.contains(Integer.valueOf(i))) {
            this.f3232aa = i;
            if (m69901c()) {
                m69887d(true);
                invalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid scale type: " + i);
    }

    public final void setMinimumDpi(int i) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMaxScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i);
    }

    public final void setMaximumDpi(int i) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMinScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i);
    }

    public float getMaxScale() {
        return this.f3203U;
    }

    public final void setMaxScale(float f) {
        this.f3203U = f;
    }

    public final float getMinScale() {
        return m69854v();
    }

    public final void setMinScale(float f) {
        this.f3254aw = f;
    }

    public void setMinimumTileDpi(int i) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f3204V = (int) Math.min((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f, i);
        if (m69901c()) {
            m69919a(false);
            invalidate();
        }
    }

    @AbstractC0209ag
    public final PointF getCenter() {
        return m69962a(getWidth() / 2, getHeight() / 2);
    }

    public final float getScale() {
        return this.f3243al;
    }

    public final void setScaleAndCenter(float f, @AbstractC0209ag PointF pointF) {
        this.f3221aP = null;
        this.f3248aq = Float.valueOf(f);
        this.f3249ar = pointF;
        this.f3250as = pointF;
        invalidate();
    }

    /* renamed from: b */
    public final void m69916b() {
        this.f3221aP = null;
        this.f3248aq = Float.valueOf(m69878g(0.0f));
        if (m69901c()) {
            this.f3249ar = new PointF(m69856t() / 2, m69855u() / 2);
        } else {
            this.f3249ar = new PointF(0.0f, 0.0f);
        }
        invalidate();
    }

    /* renamed from: c */
    public final boolean m69901c() {
        return this.f3222aQ;
    }

    /* renamed from: e */
    public final boolean m69886e() {
        return this.f3223aR;
    }

    public final int getSWidth() {
        return this.f3251at;
    }

    public final int getSHeight() {
        return this.f3252au;
    }

    public final int getOrientation() {
        return this.f3202T;
    }

    public final void setOrientation(int i) {
        if (f3188z.contains(Integer.valueOf(i))) {
            this.f3202T = i;
            m69919a(false);
            invalidate();
            requestLayout();
            return;
        }
        throw new IllegalArgumentException("Invalid orientation: " + i);
    }

    public final int getAppliedOrientation() {
        return getRequiredRotation();
    }

    @AbstractC0209ag
    public final ImageViewState getState() {
        if (this.f3245an == null || this.f3251at <= 0 || this.f3252au <= 0) {
            return null;
        }
        return new ImageViewState(getScale(), getCenter(), getOrientation());
    }

    /* renamed from: g */
    public final boolean m69879g() {
        return this.f3238ag;
    }

    public final void setZoomEnabled(boolean z) {
        this.f3238ag = z;
    }

    /* renamed from: h */
    public final boolean m69876h() {
        return this.f3239ah;
    }

    public final void setQuickScaleEnabled(boolean z) {
        this.f3239ah = z;
    }

    /* renamed from: i */
    public final boolean m69874i() {
        return this.f3237af;
    }

    public final void setPanEnabled(boolean z) {
        PointF pointF;
        this.f3237af = z;
        if (!z && (pointF = this.f3245an) != null) {
            pointF.x = (getWidth() / 2) - (this.f3243al * (m69856t() / 2));
            this.f3245an.y = (getHeight() / 2) - (this.f3243al * (m69855u() / 2));
            if (m69901c()) {
                m69892c(true);
                invalidate();
            }
        }
    }

    public final void setTileBackgroundColor(int i) {
        if (Color.alpha(i) == 0) {
            this.f3230aY = null;
        } else {
            this.f3230aY = new Paint();
            this.f3230aY.setStyle(Paint.Style.FILL);
            this.f3230aY.setColor(i);
        }
        invalidate();
    }

    public final void setDoubleTapZoomScale(float f) {
        this.f3240ai = f;
    }

    public final void setDoubleTapZoomDpi(int i) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setDoubleTapZoomScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i);
    }

    public final void setDoubleTapZoomStyle(int i) {
        if (f3159A.contains(Integer.valueOf(i))) {
            this.f3241aj = i;
            return;
        }
        throw new IllegalArgumentException("Invalid zoom style: " + i);
    }

    public final void setDoubleTapZoomDuration(int i) {
        this.f3242ak = Math.max(0, i);
    }

    public void setExecutor(@AbstractC0208af Executor executor) {
        if (executor != null) {
            this.f3235ad = executor;
            return;
        }
        throw new NullPointerException("Executor must not be null");
    }

    public void setEagerLoadingEnabled(boolean z) {
        this.f3236ae = z;
    }

    public final void setDebug(boolean z) {
        this.f3201S = z;
    }

    /* renamed from: j */
    public boolean m69872j() {
        return (this.f3198P == null && this.f3195M == null) ? false : true;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f3226aU = onLongClickListener;
    }

    public void setOnImageEventListener(AbstractC1080h hVar) {
        this.f3224aS = hVar;
    }

    public void setOnStateChangedListener(AbstractC1081i iVar) {
        this.f3225aT = iVar;
    }

    /* renamed from: a */
    private void m69956a(float f, PointF pointF, int i) {
        AbstractC1081i iVar = this.f3225aT;
        if (iVar != null) {
            float f2 = this.f3243al;
            if (f2 != f) {
                iVar.mo69807a(f2, i);
            }
        }
        if (this.f3225aT != null && !this.f3245an.equals(pointF)) {
            this.f3225aT.mo69806a(getCenter(), i);
        }
    }

    @AbstractC0209ag
    /* renamed from: c */
    public C1074b m69899c(PointF pointF) {
        if (!m69901c()) {
            return null;
        }
        return new C1074b(pointF);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public C1074b m69963a(float f) {
        if (!m69901c()) {
            return null;
        }
        return new C1074b(f);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public C1074b m69957a(float f, PointF pointF) {
        if (!m69901c()) {
            return null;
        }
        return new C1074b(f, pointF);
    }

    public int getMaxTouchCount() {
        return this.f3208aC;
    }

    /* renamed from: k */
    public boolean m69870k() {
        return this.f3262x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$m */
    /* loaded from: classes2.dex */
    public static class AsyncTaskC1085m extends AsyncTask<Void, Void, int[]> {

        /* renamed from: a */
        private final WeakReference<SubsamplingScaleImageViewDragClose> f3310a;

        /* renamed from: b */
        private final WeakReference<Context> f3311b;

        /* renamed from: c */
        private final WeakReference<DecoderFactory<? extends ImageRegionDecoder>> f3312c;

        /* renamed from: d */
        private final Uri f3313d;

        /* renamed from: e */
        private ImageRegionDecoder f3314e;

        /* renamed from: f */
        private Exception f3315f;

        AsyncTaskC1085m(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, Context context, DecoderFactory<? extends ImageRegionDecoder> decoderFactory, Uri uri) {
            this.f3310a = new WeakReference<>(subsamplingScaleImageViewDragClose);
            this.f3311b = new WeakReference<>(context);
            this.f3312c = new WeakReference<>(decoderFactory);
            this.f3313d = uri;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public int[] doInBackground(Void... voidArr) {
            try {
                String uri = this.f3313d.toString();
                Context context = this.f3311b.get();
                DecoderFactory<? extends ImageRegionDecoder> decoderFactory = this.f3312c.get();
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f3310a.get();
                if (context == null || decoderFactory == null || subsamplingScaleImageViewDragClose == null) {
                    return null;
                }
                subsamplingScaleImageViewDragClose.m69920a("TilesInitTask.doInBackground", new Object[0]);
                this.f3314e = decoderFactory.make();
                Point init = this.f3314e.init(context, this.f3313d);
                int i = init.x;
                int i2 = init.y;
                int a = subsamplingScaleImageViewDragClose.m69952a(context, uri);
                if (subsamplingScaleImageViewDragClose.f3255ax != null) {
                    subsamplingScaleImageViewDragClose.f3255ax.left = Math.max(0, subsamplingScaleImageViewDragClose.f3255ax.left);
                    subsamplingScaleImageViewDragClose.f3255ax.top = Math.max(0, subsamplingScaleImageViewDragClose.f3255ax.top);
                    subsamplingScaleImageViewDragClose.f3255ax.right = Math.min(i, subsamplingScaleImageViewDragClose.f3255ax.right);
                    subsamplingScaleImageViewDragClose.f3255ax.bottom = Math.min(i2, subsamplingScaleImageViewDragClose.f3255ax.bottom);
                    i = subsamplingScaleImageViewDragClose.f3255ax.width();
                    i2 = subsamplingScaleImageViewDragClose.f3255ax.height();
                }
                return new int[]{i, i2, a};
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageViewDragClose.f3187y, "Failed to initialise bitmap decoder", e);
                this.f3315f = e;
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(int[] iArr) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f3310a.get();
            if (subsamplingScaleImageViewDragClose != null) {
                ImageRegionDecoder imageRegionDecoder = this.f3314e;
                if (imageRegionDecoder != null && iArr != null && iArr.length == 3) {
                    subsamplingScaleImageViewDragClose.m69921a(imageRegionDecoder, iArr[0], iArr[1], iArr[2]);
                } else if (this.f3315f != null && subsamplingScaleImageViewDragClose.f3224aS != null) {
                    subsamplingScaleImageViewDragClose.f3224aS.mo69810b(this.f3315f);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$l */
    /* loaded from: classes2.dex */
    public static class AsyncTaskC1084l extends AsyncTask<Void, Void, Bitmap> {

        /* renamed from: a */
        private final WeakReference<SubsamplingScaleImageViewDragClose> f3306a;

        /* renamed from: b */
        private final WeakReference<ImageRegionDecoder> f3307b;

        /* renamed from: c */
        private final WeakReference<C1083k> f3308c;

        /* renamed from: d */
        private Exception f3309d;

        AsyncTaskC1084l(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageRegionDecoder imageRegionDecoder, C1083k kVar) {
            this.f3306a = new WeakReference<>(subsamplingScaleImageViewDragClose);
            this.f3307b = new WeakReference<>(imageRegionDecoder);
            this.f3308c = new WeakReference<>(kVar);
            kVar.f3302d = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Bitmap doInBackground(Void... voidArr) {
            try {
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f3306a.get();
                ImageRegionDecoder imageRegionDecoder = this.f3307b.get();
                C1083k kVar = this.f3308c.get();
                if (imageRegionDecoder != null && kVar != null && subsamplingScaleImageViewDragClose != null && imageRegionDecoder.isReady() && kVar.f3303e) {
                    subsamplingScaleImageViewDragClose.m69920a("TileLoadTask.doInBackground, tile.sRect=%s, tile.sampleSize=%d", kVar.f3299a, Integer.valueOf(kVar.f3300b));
                    subsamplingScaleImageViewDragClose.f3189G.readLock().lock();
                    try {
                        if (imageRegionDecoder.isReady()) {
                            subsamplingScaleImageViewDragClose.m69908b(kVar.f3299a, kVar.f3305g);
                            if (subsamplingScaleImageViewDragClose.f3255ax != null) {
                                kVar.f3305g.offset(subsamplingScaleImageViewDragClose.f3255ax.left, subsamplingScaleImageViewDragClose.f3255ax.top);
                            }
                            return imageRegionDecoder.decodeRegion(kVar.f3305g, kVar.f3300b);
                        }
                        kVar.f3302d = false;
                        subsamplingScaleImageViewDragClose.f3189G.readLock().unlock();
                        return null;
                    } finally {
                        subsamplingScaleImageViewDragClose.f3189G.readLock().unlock();
                    }
                } else if (kVar == null) {
                    return null;
                } else {
                    kVar.f3302d = false;
                    return null;
                }
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageViewDragClose.f3187y, "Failed to decode tile", e);
                this.f3309d = e;
                return null;
            } catch (OutOfMemoryError e2) {
                Log.e(SubsamplingScaleImageViewDragClose.f3187y, "Failed to decode tile - OutOfMemoryError", e2);
                this.f3309d = new RuntimeException(e2);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Bitmap bitmap) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f3306a.get();
            C1083k kVar = this.f3308c.get();
            if (subsamplingScaleImageViewDragClose != null && kVar != null) {
                if (bitmap != null) {
                    kVar.f3301c = bitmap;
                    kVar.f3302d = false;
                    subsamplingScaleImageViewDragClose.m69857s();
                } else if (this.f3309d != null && subsamplingScaleImageViewDragClose.f3224aS != null) {
                    subsamplingScaleImageViewDragClose.f3224aS.mo69808c(this.f3309d);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$c */
    /* loaded from: classes2.dex */
    public static class AsyncTaskC1075c extends AsyncTask<Void, Void, Integer> {

        /* renamed from: a */
        private final WeakReference<SubsamplingScaleImageViewDragClose> f3290a;

        /* renamed from: b */
        private final WeakReference<Context> f3291b;

        /* renamed from: c */
        private final WeakReference<DecoderFactory<? extends ImageDecoder>> f3292c;

        /* renamed from: d */
        private final Uri f3293d;

        /* renamed from: e */
        private final boolean f3294e;

        /* renamed from: f */
        private Bitmap f3295f;

        /* renamed from: g */
        private Exception f3296g;

        AsyncTaskC1075c(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, Context context, DecoderFactory<? extends ImageDecoder> decoderFactory, Uri uri, boolean z) {
            this.f3290a = new WeakReference<>(subsamplingScaleImageViewDragClose);
            this.f3291b = new WeakReference<>(context);
            this.f3292c = new WeakReference<>(decoderFactory);
            this.f3293d = uri;
            this.f3294e = z;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Integer doInBackground(Void... voidArr) {
            try {
                String uri = this.f3293d.toString();
                Context context = this.f3291b.get();
                DecoderFactory<? extends ImageDecoder> decoderFactory = this.f3292c.get();
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f3290a.get();
                if (context == null || decoderFactory == null || subsamplingScaleImageViewDragClose == null) {
                    return null;
                }
                subsamplingScaleImageViewDragClose.m69920a("BitmapLoadTask.doInBackground", new Object[0]);
                this.f3295f = decoderFactory.make().decode(context, this.f3293d);
                return Integer.valueOf(subsamplingScaleImageViewDragClose.m69952a(context, uri));
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageViewDragClose.f3187y, "Failed to load bitmap", e);
                this.f3296g = e;
                return null;
            } catch (OutOfMemoryError e2) {
                Log.e(SubsamplingScaleImageViewDragClose.f3187y, "Failed to load bitmap - OutOfMemoryError", e2);
                this.f3296g = new RuntimeException(e2);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Integer num) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f3290a.get();
            if (subsamplingScaleImageViewDragClose != null) {
                Bitmap bitmap = this.f3295f;
                if (bitmap == null || num == null) {
                    if (this.f3296g != null && subsamplingScaleImageViewDragClose.f3224aS != null) {
                        if (this.f3294e) {
                            subsamplingScaleImageViewDragClose.f3224aS.mo69812a(this.f3296g);
                        } else {
                            subsamplingScaleImageViewDragClose.f3224aS.mo69810b(this.f3296g);
                        }
                    }
                } else if (this.f3294e) {
                    subsamplingScaleImageViewDragClose.m69951a(bitmap);
                } else {
                    subsamplingScaleImageViewDragClose.m69950a(bitmap, num.intValue(), false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$k */
    /* loaded from: classes2.dex */
    public static class C1083k {

        /* renamed from: a */
        private Rect f3299a;

        /* renamed from: b */
        private int f3300b;

        /* renamed from: c */
        private Bitmap f3301c;

        /* renamed from: d */
        private boolean f3302d;

        /* renamed from: e */
        private boolean f3303e;

        /* renamed from: f */
        private Rect f3304f;

        /* renamed from: g */
        private Rect f3305g;

        private C1083k() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$a */
    /* loaded from: classes2.dex */
    public static class C1073a {

        /* renamed from: a */
        private float f3267a;

        /* renamed from: b */
        private float f3268b;

        /* renamed from: c */
        private PointF f3269c;

        /* renamed from: d */
        private PointF f3270d;

        /* renamed from: e */
        private PointF f3271e;

        /* renamed from: f */
        private PointF f3272f;

        /* renamed from: g */
        private PointF f3273g;

        /* renamed from: h */
        private long f3274h;

        /* renamed from: i */
        private boolean f3275i;

        /* renamed from: j */
        private int f3276j;

        /* renamed from: k */
        private int f3277k;

        /* renamed from: l */
        private long f3278l;

        /* renamed from: m */
        private AbstractC1079g f3279m;

        private C1073a() {
            this.f3274h = 500L;
            this.f3275i = true;
            this.f3276j = 2;
            this.f3277k = 1;
            this.f3278l = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$j */
    /* loaded from: classes2.dex */
    public static class C1082j {

        /* renamed from: a */
        private final PointF f3297a;

        /* renamed from: b */
        private float f3298b;

        private C1082j(float f, PointF pointF) {
            this.f3298b = f;
            this.f3297a = pointF;
        }
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$b */
    /* loaded from: classes2.dex */
    public final class C1074b {

        /* renamed from: b */
        private final float f3281b;

        /* renamed from: c */
        private final PointF f3282c;

        /* renamed from: d */
        private final PointF f3283d;

        /* renamed from: e */
        private long f3284e;

        /* renamed from: f */
        private int f3285f;

        /* renamed from: g */
        private int f3286g;

        /* renamed from: h */
        private boolean f3287h;

        /* renamed from: i */
        private boolean f3288i;

        /* renamed from: j */
        private AbstractC1079g f3289j;

        private C1074b(PointF pointF) {
            this.f3284e = 500L;
            this.f3285f = 2;
            this.f3286g = 1;
            this.f3287h = true;
            this.f3288i = true;
            this.f3281b = SubsamplingScaleImageViewDragClose.this.f3243al;
            this.f3282c = pointF;
            this.f3283d = null;
        }

        private C1074b(float f) {
            this.f3284e = 500L;
            this.f3285f = 2;
            this.f3286g = 1;
            this.f3287h = true;
            this.f3288i = true;
            this.f3281b = f;
            this.f3282c = SubsamplingScaleImageViewDragClose.this.getCenter();
            this.f3283d = null;
        }

        private C1074b(float f, PointF pointF) {
            this.f3284e = 500L;
            this.f3285f = 2;
            this.f3286g = 1;
            this.f3287h = true;
            this.f3288i = true;
            this.f3281b = f;
            this.f3282c = pointF;
            this.f3283d = null;
        }

        private C1074b(float f, PointF pointF, PointF pointF2) {
            this.f3284e = 500L;
            this.f3285f = 2;
            this.f3286g = 1;
            this.f3287h = true;
            this.f3288i = true;
            this.f3281b = f;
            this.f3282c = pointF;
            this.f3283d = pointF2;
        }

        @AbstractC0208af
        /* renamed from: a */
        public C1074b m69825a(long j) {
            this.f3284e = j;
            return this;
        }

        @AbstractC0208af
        /* renamed from: a */
        public C1074b m69821a(boolean z) {
            this.f3287h = z;
            return this;
        }

        @AbstractC0208af
        /* renamed from: a */
        public C1074b m69826a(int i) {
            if (SubsamplingScaleImageViewDragClose.f3160B.contains(Integer.valueOf(i))) {
                this.f3285f = i;
                return this;
            }
            throw new IllegalArgumentException("Unknown easing type: " + i);
        }

        @AbstractC0208af
        /* renamed from: a */
        public C1074b m69822a(AbstractC1079g gVar) {
            this.f3289j = gVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @AbstractC0208af
        /* renamed from: b */
        public C1074b m69819b(boolean z) {
            this.f3288i = z;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @AbstractC0208af
        /* renamed from: b */
        public C1074b m69820b(int i) {
            this.f3286g = i;
            return this;
        }

        /* renamed from: a */
        public void m69827a() {
            if (!(SubsamplingScaleImageViewDragClose.this.f3221aP == null || SubsamplingScaleImageViewDragClose.this.f3221aP.f3279m == null)) {
                try {
                    SubsamplingScaleImageViewDragClose.this.f3221aP.f3279m.mo69814c();
                } catch (Exception e) {
                    Log.w(SubsamplingScaleImageViewDragClose.f3187y, "Error thrown by animation listener", e);
                }
            }
            int paddingLeft = SubsamplingScaleImageViewDragClose.this.getPaddingLeft() + (((SubsamplingScaleImageViewDragClose.this.getWidth() - SubsamplingScaleImageViewDragClose.this.getPaddingRight()) - SubsamplingScaleImageViewDragClose.this.getPaddingLeft()) / 2);
            int paddingTop = SubsamplingScaleImageViewDragClose.this.getPaddingTop() + (((SubsamplingScaleImageViewDragClose.this.getHeight() - SubsamplingScaleImageViewDragClose.this.getPaddingBottom()) - SubsamplingScaleImageViewDragClose.this.getPaddingTop()) / 2);
            float g = SubsamplingScaleImageViewDragClose.this.m69878g(this.f3281b);
            PointF a = this.f3288i ? SubsamplingScaleImageViewDragClose.this.m69959a(this.f3282c.x, this.f3282c.y, g, new PointF()) : this.f3282c;
            SubsamplingScaleImageViewDragClose.this.f3221aP = new C1073a();
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3267a = SubsamplingScaleImageViewDragClose.this.f3243al;
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3268b = g;
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3278l = System.currentTimeMillis();
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3271e = a;
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3269c = SubsamplingScaleImageViewDragClose.this.getCenter();
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3270d = a;
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3272f = SubsamplingScaleImageViewDragClose.this.m69910b(a);
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3273g = new PointF(paddingLeft, paddingTop);
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3274h = this.f3284e;
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3275i = this.f3287h;
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3276j = this.f3285f;
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3277k = this.f3286g;
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3278l = System.currentTimeMillis();
            SubsamplingScaleImageViewDragClose.this.f3221aP.f3279m = this.f3289j;
            PointF pointF = this.f3283d;
            if (pointF != null) {
                float f = pointF.x - (SubsamplingScaleImageViewDragClose.this.f3221aP.f3269c.x * g);
                float f2 = this.f3283d.y - (SubsamplingScaleImageViewDragClose.this.f3221aP.f3269c.y * g);
                C1082j jVar = new C1082j(g, new PointF(f, f2));
                SubsamplingScaleImageViewDragClose.this.m69918a(true, jVar);
                SubsamplingScaleImageViewDragClose.this.f3221aP.f3273g = new PointF(this.f3283d.x + (jVar.f3297a.x - f), this.f3283d.y + (jVar.f3297a.y - f2));
            }
            SubsamplingScaleImageViewDragClose.this.invalidate();
        }
    }
}
