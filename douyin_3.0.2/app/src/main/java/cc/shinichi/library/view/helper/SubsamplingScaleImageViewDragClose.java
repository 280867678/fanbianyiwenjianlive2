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
import androidx.core.p023d.p024a.SupportMenu;
import com.davemorrissey.labs.subscaleview.C2035R;
import com.davemorrissey.labs.subscaleview.ImageViewState;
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

    /* renamed from: E */
    private static final int f8731E = 1;

    /* renamed from: F */
    private static Bitmap.Config f8732F = null;

    /* renamed from: a */
    public static final int f8733a = -1;

    /* renamed from: b */
    public static final int f8734b = 0;

    /* renamed from: c */
    public static final int f8735c = 90;

    /* renamed from: d */
    public static final int f8736d = 180;

    /* renamed from: e */
    public static final int f8737e = 270;

    /* renamed from: f */
    public static final int f8738f = 1;

    /* renamed from: g */
    public static final int f8739g = 2;

    /* renamed from: h */
    public static final int f8740h = 3;

    /* renamed from: i */
    public static final int f8741i = 1;

    /* renamed from: j */
    public static final int f8742j = 2;

    /* renamed from: k */
    public static final int f8743k = 1;

    /* renamed from: l */
    public static final int f8744l = 2;

    /* renamed from: m */
    public static final int f8745m = 3;

    /* renamed from: n */
    public static final int f8746n = 1;

    /* renamed from: o */
    public static final int f8747o = 2;

    /* renamed from: p */
    public static final int f8748p = 3;

    /* renamed from: q */
    public static final int f8749q = 4;

    /* renamed from: r */
    public static final int f8750r = 1;

    /* renamed from: s */
    public static final int f8751s = 2;

    /* renamed from: t */
    public static final int f8752t = 3;

    /* renamed from: u */
    public static final int f8753u = 4;

    /* renamed from: v */
    public static final int f8754v = Integer.MAX_VALUE;

    /* renamed from: y */
    private static final String f8755y = "SubsamplingScaleImageViewDragClose";

    /* renamed from: G */
    private final ReadWriteLock f8757G;

    /* renamed from: H */
    private final float f8758H;

    /* renamed from: I */
    private final Handler f8759I;

    /* renamed from: J */
    private final float[] f8760J;

    /* renamed from: K */
    private final float[] f8761K;

    /* renamed from: L */
    private final float f8762L;

    /* renamed from: M */
    private Bitmap f8763M;

    /* renamed from: N */
    private boolean f8764N;

    /* renamed from: O */
    private boolean f8765O;

    /* renamed from: P */
    private Uri f8766P;

    /* renamed from: Q */
    private int f8767Q;

    /* renamed from: R */
    private Map<Integer, List<C1284k>> f8768R;

    /* renamed from: S */
    private boolean f8769S;

    /* renamed from: T */
    private int f8770T;

    /* renamed from: U */
    private float f8771U;

    /* renamed from: V */
    private int f8772V;

    /* renamed from: W */
    private int f8773W;

    /* renamed from: aA */
    private boolean f8774aA;

    /* renamed from: aB */
    private boolean f8775aB;

    /* renamed from: aC */
    private int f8776aC;

    /* renamed from: aD */
    private GestureDetector f8777aD;

    /* renamed from: aE */
    private GestureDetector f8778aE;

    /* renamed from: aF */
    private ImageRegionDecoder f8779aF;

    /* renamed from: aG */
    private DecoderFactory<? extends ImageDecoder> f8780aG;

    /* renamed from: aH */
    private DecoderFactory<? extends ImageRegionDecoder> f8781aH;

    /* renamed from: aI */
    private PointF f8782aI;

    /* renamed from: aJ */
    private float f8783aJ;

    /* renamed from: aK */
    private float f8784aK;

    /* renamed from: aL */
    private boolean f8785aL;

    /* renamed from: aM */
    private PointF f8786aM;

    /* renamed from: aN */
    private PointF f8787aN;

    /* renamed from: aO */
    private PointF f8788aO;

    /* renamed from: aP */
    private C1274a f8789aP;

    /* renamed from: aQ */
    private boolean f8790aQ;

    /* renamed from: aR */
    private boolean f8791aR;

    /* renamed from: aS */
    private AbstractC1281h f8792aS;

    /* renamed from: aT */
    private AbstractC1282i f8793aT;

    /* renamed from: aU */
    private View.OnLongClickListener f8794aU;

    /* renamed from: aV */
    private Paint f8795aV;

    /* renamed from: aW */
    private Paint f8796aW;

    /* renamed from: aX */
    private Paint f8797aX;

    /* renamed from: aY */
    private Paint f8798aY;

    /* renamed from: aZ */
    private C1283j f8799aZ;

    /* renamed from: aa */
    private int f8800aa;

    /* renamed from: ab */
    private int f8801ab;

    /* renamed from: ac */
    private int f8802ac;

    /* renamed from: ad */
    private Executor f8803ad;

    /* renamed from: ae */
    private boolean f8804ae;

    /* renamed from: af */
    private boolean f8805af;

    /* renamed from: ag */
    private boolean f8806ag;

    /* renamed from: ah */
    private boolean f8807ah;

    /* renamed from: ai */
    private float f8808ai;

    /* renamed from: aj */
    private int f8809aj;

    /* renamed from: ak */
    private int f8810ak;

    /* renamed from: al */
    private float f8811al;

    /* renamed from: am */
    private float f8812am;

    /* renamed from: an */
    private PointF f8813an;

    /* renamed from: ao */
    private PointF f8814ao;

    /* renamed from: ap */
    private PointF f8815ap;

    /* renamed from: aq */
    private Float f8816aq;

    /* renamed from: ar */
    private PointF f8817ar;

    /* renamed from: as */
    private PointF f8818as;

    /* renamed from: at */
    private int f8819at;

    /* renamed from: au */
    private int f8820au;

    /* renamed from: av */
    private int f8821av;

    /* renamed from: aw */
    private float f8822aw;

    /* renamed from: ax */
    private Rect f8823ax;

    /* renamed from: ay */
    private Rect f8824ay;

    /* renamed from: az */
    private boolean f8825az;

    /* renamed from: ba */
    private Matrix f8826ba;

    /* renamed from: bb */
    private RectF f8827bb;

    /* renamed from: bc */
    private int f8828bc;

    /* renamed from: w */
    public boolean f8829w;

    /* renamed from: x */
    public boolean f8830x;

    /* renamed from: z */
    private static final List<Integer> f8756z = Arrays.asList(0, 90, 180, 270, -1);

    /* renamed from: A */
    private static final List<Integer> f8727A = Arrays.asList(1, 2, 3);

    /* renamed from: B */
    private static final List<Integer> f8728B = Arrays.asList(2, 1);

    /* renamed from: C */
    private static final List<Integer> f8729C = Arrays.asList(1, 2, 3);

    /* renamed from: D */
    private static final List<Integer> f8730D = Arrays.asList(2, 1, 3, 4);

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$d */
    /* loaded from: classes.dex */
    public static class C1277d implements AbstractC1280g {
        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1280g
        /* renamed from: a */
        public void mo29898a() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1280g
        /* renamed from: b */
        public void mo29897b() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1280g
        /* renamed from: c */
        public void mo29896c() {
        }
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$e */
    /* loaded from: classes.dex */
    public static class C1278e implements AbstractC1281h {
        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1281h
        /* renamed from: a */
        public void mo29895a() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1281h
        /* renamed from: a */
        public void mo29894a(Exception exc) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1281h
        /* renamed from: b */
        public void mo29893b() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1281h
        /* renamed from: b */
        public void mo29892b(Exception exc) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1281h
        /* renamed from: c */
        public void mo29891c() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1281h
        /* renamed from: c */
        public void mo29890c(Exception exc) {
        }
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$f */
    /* loaded from: classes.dex */
    public static class C1279f implements AbstractC1282i {
        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1282i
        /* renamed from: a */
        public void mo29889a(float f, int i) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1282i
        /* renamed from: a */
        public void mo29888a(PointF pointF, int i) {
        }
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$g */
    /* loaded from: classes.dex */
    public interface AbstractC1280g {
        /* renamed from: a */
        void mo29898a();

        /* renamed from: b */
        void mo29897b();

        /* renamed from: c */
        void mo29896c();
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$h */
    /* loaded from: classes.dex */
    public interface AbstractC1281h {
        /* renamed from: a */
        void mo29895a();

        /* renamed from: a */
        void mo29894a(Exception exc);

        /* renamed from: b */
        void mo29893b();

        /* renamed from: b */
        void mo29892b(Exception exc);

        /* renamed from: c */
        void mo29891c();

        /* renamed from: c */
        void mo29890c(Exception exc);
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$i */
    /* loaded from: classes.dex */
    public interface AbstractC1282i {
        /* renamed from: a */
        void mo29889a(float f, int i);

        /* renamed from: a */
        void mo29888a(PointF pointF, int i);
    }

    /* renamed from: a */
    private float m30039a(long j, float f, float f2, long j2) {
        float f3 = ((float) j) / ((float) j2);
        return ((-f2) * f3 * (f3 - 2.0f)) + f;
    }

    /* renamed from: b */
    private float m29994b(long j, float f, float f2, long j2) {
        float f3 = ((float) j) / (((float) j2) / 2.0f);
        if (f3 < 1.0f) {
            return ((f2 / 2.0f) * f3 * f3) + f;
        }
        float f4 = f3 - 1.0f;
        return (((-f2) / 2.0f) * ((f4 * (f4 - 2.0f)) - 1.0f)) + f;
    }

    /* renamed from: d */
    protected void m29973d() {
    }

    /* renamed from: f */
    protected void m29964f() {
    }

    public SubsamplingScaleImageViewDragClose(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int resourceId;
        String string;
        this.f8757G = new ReentrantReadWriteLock(true);
        this.f8760J = new float[8];
        this.f8761K = new float[8];
        this.f8770T = 0;
        this.f8771U = 2.0f;
        this.f8772V = -1;
        this.f8773W = 1;
        this.f8800aa = 1;
        this.f8801ab = Integer.MAX_VALUE;
        this.f8802ac = Integer.MAX_VALUE;
        this.f8803ad = AsyncTask.THREAD_POOL_EXECUTOR;
        this.f8804ae = true;
        this.f8805af = true;
        this.f8806ag = true;
        this.f8807ah = true;
        this.f8808ai = 1.0f;
        this.f8809aj = 1;
        this.f8810ak = CropImageView.f31440b;
        this.f8822aw = m29936v();
        this.f8780aG = new CompatDecoderFactory(SkiaImageDecoder.class);
        this.f8781aH = new CompatDecoderFactory(SkiaImageRegionDecoder.class);
        this.f8762L = getResources().getDisplayMetrics().density;
        setMinimumDpi(160);
        setDoubleTapZoomDpi(160);
        setMinimumTileDpi(320);
        setGestureDetector(context);
        this.f8828bc = ViewConfiguration.get(context).getScaledPagingTouchSlop();
        this.f8759I = new Handler(new Handler.Callback() { // from class: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == 1 && SubsamplingScaleImageViewDragClose.this.f8794aU != null) {
                    SubsamplingScaleImageViewDragClose.this.f8776aC = 0;
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = SubsamplingScaleImageViewDragClose.this;
                    SubsamplingScaleImageViewDragClose.super.setOnLongClickListener(subsamplingScaleImageViewDragClose.f8794aU);
                    SubsamplingScaleImageViewDragClose.this.performLongClick();
                    SubsamplingScaleImageViewDragClose.super.setOnLongClickListener(null);
                }
                return true;
            }
        });
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C2035R.styleable.SubsamplingScaleImageView);
            if (obtainStyledAttributes.hasValue(C2035R.styleable.SubsamplingScaleImageView_assetName) && (string = obtainStyledAttributes.getString(C2035R.styleable.SubsamplingScaleImageView_assetName)) != null && string.length() > 0) {
                setImage(ImageSource.m29860a(string).m29866a());
            }
            if (obtainStyledAttributes.hasValue(C2035R.styleable.SubsamplingScaleImageView_src) && (resourceId = obtainStyledAttributes.getResourceId(C2035R.styleable.SubsamplingScaleImageView_src, 0)) > 0) {
                setImage(ImageSource.m29865a(resourceId).m29866a());
            }
            if (obtainStyledAttributes.hasValue(C2035R.styleable.SubsamplingScaleImageView_panEnabled)) {
                setPanEnabled(obtainStyledAttributes.getBoolean(C2035R.styleable.SubsamplingScaleImageView_panEnabled, true));
            }
            if (obtainStyledAttributes.hasValue(C2035R.styleable.SubsamplingScaleImageView_zoomEnabled)) {
                setZoomEnabled(obtainStyledAttributes.getBoolean(C2035R.styleable.SubsamplingScaleImageView_zoomEnabled, true));
            }
            if (obtainStyledAttributes.hasValue(C2035R.styleable.SubsamplingScaleImageView_quickScaleEnabled)) {
                setQuickScaleEnabled(obtainStyledAttributes.getBoolean(C2035R.styleable.SubsamplingScaleImageView_quickScaleEnabled, true));
            }
            if (obtainStyledAttributes.hasValue(C2035R.styleable.SubsamplingScaleImageView_tileBackgroundColor)) {
                setTileBackgroundColor(obtainStyledAttributes.getColor(C2035R.styleable.SubsamplingScaleImageView_tileBackgroundColor, Color.argb(0, 0, 0, 0)));
            }
            obtainStyledAttributes.recycle();
        }
        this.f8758H = TypedValue.applyDimension(1, 20.0f, context.getResources().getDisplayMetrics());
    }

    public SubsamplingScaleImageViewDragClose(Context context) {
        this(context, null);
    }

    public static Bitmap.Config getPreferredBitmapConfig() {
        return f8732F;
    }

    public static void setPreferredBitmapConfig(Bitmap.Config config) {
        f8732F = config;
    }

    public final void setImage(@NonNull ImageSource aVar) {
        m30007a(aVar, (ImageSource) null, (ImageViewState) null);
    }

    /* renamed from: a */
    public final void m30006a(@NonNull ImageSource aVar, ImageViewState imageViewState) {
        m30007a(aVar, (ImageSource) null, imageViewState);
    }

    /* renamed from: a */
    public final void m30008a(@NonNull ImageSource aVar, ImageSource aVar2) {
        m30007a(aVar, aVar2, (ImageViewState) null);
    }

    /* renamed from: a */
    public final void m30007a(@NonNull ImageSource aVar, ImageSource aVar2, ImageViewState imageViewState) {
        Uri uri;
        if (aVar != null) {
            m30002a(true);
            if (imageViewState != null) {
                m30005a(imageViewState);
            }
            if (aVar2 != null) {
                if (aVar.m29854d() != null) {
                    throw new IllegalArgumentException("Preview image cannot be used when a bitmap is provided for the main image");
                } else if (aVar.m29851g() <= 0 || aVar.m29850h() <= 0) {
                    throw new IllegalArgumentException("Preview image cannot be used unless dimensions are provided for the main image");
                } else {
                    this.f8819at = aVar.m29851g();
                    this.f8820au = aVar.m29850h();
                    this.f8824ay = aVar2.m29849i();
                    if (aVar2.m29854d() != null) {
                        this.f8765O = aVar2.m29848j();
                        m30037a(aVar2.m29854d());
                    } else {
                        Uri c = aVar2.m29855c();
                        if (c != null || aVar2.m29853e() == null) {
                            uri = c;
                        } else {
                            uri = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + aVar2.m29853e());
                        }
                        m30028a(new AsyncTaskC1276c(this, getContext(), this.f8780aG, uri, true));
                    }
                }
            }
            if (aVar.m29854d() != null && aVar.m29849i() != null) {
                m30036a(Bitmap.createBitmap(aVar.m29854d(), aVar.m29849i().left, aVar.m29849i().top, aVar.m29849i().width(), aVar.m29849i().height()), 0, false);
            } else if (aVar.m29854d() != null) {
                m30036a(aVar.m29854d(), 0, aVar.m29848j());
            } else {
                this.f8823ax = aVar.m29849i();
                this.f8766P = aVar.m29855c();
                if (this.f8766P == null && aVar.m29853e() != null) {
                    this.f8766P = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + aVar.m29853e());
                }
                if (aVar.m29852f() || this.f8823ax != null) {
                    m30028a(new AsyncTaskC1286m(this, getContext(), this.f8781aH, this.f8766P));
                } else {
                    m30028a(new AsyncTaskC1276c(this, getContext(), this.f8780aG, this.f8766P, false));
                }
            }
        } else {
            throw new NullPointerException("imageSource must not be null");
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private void m30002a(boolean z) {
        AbstractC1281h hVar;
        m30003a("reset newImage=" + z, new Object[0]);
        this.f8811al = 0.0f;
        this.f8812am = 0.0f;
        this.f8813an = null;
        this.f8814ao = null;
        this.f8815ap = null;
        this.f8816aq = Float.valueOf(0.0f);
        this.f8817ar = null;
        this.f8818as = null;
        this.f8825az = false;
        this.f8774aA = false;
        this.f8775aB = false;
        this.f8776aC = 0;
        this.f8767Q = 0;
        this.f8782aI = null;
        this.f8783aJ = 0.0f;
        this.f8784aK = 0.0f;
        this.f8785aL = false;
        this.f8787aN = null;
        this.f8786aM = null;
        this.f8788aO = null;
        this.f8789aP = null;
        this.f8799aZ = null;
        this.f8826ba = null;
        this.f8827bb = null;
        if (z) {
            this.f8766P = null;
            this.f8757G.writeLock().lock();
            try {
                if (this.f8779aF != null) {
                    this.f8779aF.recycle();
                    this.f8779aF = null;
                }
                this.f8757G.writeLock().unlock();
                Bitmap bitmap = this.f8763M;
                if (bitmap != null && !this.f8765O) {
                    bitmap.recycle();
                }
                if (!(this.f8763M == null || !this.f8765O || (hVar = this.f8792aS) == null)) {
                    hVar.mo29891c();
                }
                this.f8819at = 0;
                this.f8820au = 0;
                this.f8821av = 0;
                this.f8823ax = null;
                this.f8824ay = null;
                this.f8790aQ = false;
                this.f8791aR = false;
                this.f8763M = null;
                this.f8764N = false;
                this.f8765O = false;
            } catch (Throwable th) {
                this.f8757G.writeLock().unlock();
                throw th;
            }
        }
        Map<Integer, List<C1284k>> map = this.f8768R;
        if (map != null) {
            for (Map.Entry<Integer, List<C1284k>> entry : map.entrySet()) {
                for (C1284k kVar : entry.getValue()) {
                    kVar.f8871e = false;
                    if (kVar.f8869c != null) {
                        kVar.f8869c.recycle();
                        kVar.f8869c = null;
                    }
                }
            }
            this.f8768R = null;
        }
        setGestureDetector(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGestureDetector(final Context context) {
        this.f8777aD = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.2
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (!SubsamplingScaleImageViewDragClose.this.f8805af || !SubsamplingScaleImageViewDragClose.this.f8790aQ || SubsamplingScaleImageViewDragClose.this.f8813an == null || motionEvent == null || motionEvent2 == null || ((Math.abs(motionEvent.getX() - motionEvent2.getX()) <= 50.0f && Math.abs(motionEvent.getY() - motionEvent2.getY()) <= 50.0f) || ((Math.abs(f) <= 500.0f && Math.abs(f2) <= 500.0f) || SubsamplingScaleImageViewDragClose.this.f8825az))) {
                    return super.onFling(motionEvent, motionEvent2, f, f2);
                }
                PointF pointF = new PointF(SubsamplingScaleImageViewDragClose.this.f8813an.x + (f * 0.25f), SubsamplingScaleImageViewDragClose.this.f8813an.y + (f2 * 0.25f));
                new C1275b(new PointF(((SubsamplingScaleImageViewDragClose.this.getWidth() / 2) - pointF.x) / SubsamplingScaleImageViewDragClose.this.f8811al, ((SubsamplingScaleImageViewDragClose.this.getHeight() / 2) - pointF.y) / SubsamplingScaleImageViewDragClose.this.f8811al)).m29908a(1).m29901b(false).m29902b(3).m29909a();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                SubsamplingScaleImageViewDragClose.this.performClick();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (!SubsamplingScaleImageViewDragClose.this.f8806ag || !SubsamplingScaleImageViewDragClose.this.f8790aQ || SubsamplingScaleImageViewDragClose.this.f8813an == null) {
                    return super.onDoubleTapEvent(motionEvent);
                }
                SubsamplingScaleImageViewDragClose.this.setGestureDetector(context);
                if (SubsamplingScaleImageViewDragClose.this.f8807ah) {
                    SubsamplingScaleImageViewDragClose.this.f8782aI = new PointF(motionEvent.getX(), motionEvent.getY());
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = SubsamplingScaleImageViewDragClose.this;
                    subsamplingScaleImageViewDragClose.f8814ao = new PointF(subsamplingScaleImageViewDragClose.f8813an.x, SubsamplingScaleImageViewDragClose.this.f8813an.y);
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose2 = SubsamplingScaleImageViewDragClose.this;
                    subsamplingScaleImageViewDragClose2.f8812am = subsamplingScaleImageViewDragClose2.f8811al;
                    SubsamplingScaleImageViewDragClose.this.f8775aB = true;
                    SubsamplingScaleImageViewDragClose.this.f8825az = true;
                    SubsamplingScaleImageViewDragClose.this.f8784aK = -1.0f;
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose3 = SubsamplingScaleImageViewDragClose.this;
                    subsamplingScaleImageViewDragClose3.f8787aN = subsamplingScaleImageViewDragClose3.m30033a(subsamplingScaleImageViewDragClose3.f8782aI);
                    SubsamplingScaleImageViewDragClose.this.f8788aO = new PointF(motionEvent.getX(), motionEvent.getY());
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose4 = SubsamplingScaleImageViewDragClose.this;
                    subsamplingScaleImageViewDragClose4.f8786aM = new PointF(subsamplingScaleImageViewDragClose4.f8787aN.x, SubsamplingScaleImageViewDragClose.this.f8787aN.y);
                    SubsamplingScaleImageViewDragClose.this.f8785aL = false;
                    return false;
                }
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose5 = SubsamplingScaleImageViewDragClose.this;
                subsamplingScaleImageViewDragClose5.m29980c(subsamplingScaleImageViewDragClose5.m30033a(new PointF(motionEvent.getX(), motionEvent.getY())), new PointF(motionEvent.getX(), motionEvent.getY()));
                return true;
            }
        });
        this.f8778aE = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                SubsamplingScaleImageViewDragClose.this.performClick();
                return true;
            }
        });
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        m30003a("onSizeChanged %dx%d -> %dx%d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i2));
        PointF center = getCenter();
        if (this.f8790aQ && center != null) {
            this.f8789aP = null;
            this.f8816aq = Float.valueOf(this.f8811al);
            this.f8817ar = center;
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
        if (this.f8819at > 0 && this.f8820au > 0) {
            if (z2 && z) {
                size = m29938t();
                size2 = m29937u();
            } else if (z) {
                size2 = (int) ((m29937u() / m29938t()) * size);
            } else if (z2) {
                size = (int) ((m29938t() / m29937u()) * size2);
            }
        }
        setMeasuredDimension(Math.max(size, getSuggestedMinimumWidth()), Math.max(size2, getSuggestedMinimumHeight()));
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        C1274a aVar = this.f8789aP;
        if (aVar == null || aVar.f8843i) {
            C1274a aVar2 = this.f8789aP;
            if (!(aVar2 == null || aVar2.f8847m == null)) {
                try {
                    this.f8789aP.f8847m.mo29897b();
                } catch (Exception e) {
                    Log.w(f8755y, "Error thrown by animation listener", e);
                }
            }
            this.f8789aP = null;
            if (this.f8813an == null) {
                GestureDetector gestureDetector2 = this.f8778aE;
                if (gestureDetector2 != null) {
                    gestureDetector2.onTouchEvent(motionEvent);
                }
                return true;
            } else if (this.f8775aB || ((gestureDetector = this.f8777aD) != null && !gestureDetector.onTouchEvent(motionEvent))) {
                if (this.f8814ao == null) {
                    this.f8814ao = new PointF(0.0f, 0.0f);
                }
                if (this.f8815ap == null) {
                    this.f8815ap = new PointF(0.0f, 0.0f);
                }
                if (this.f8782aI == null) {
                    this.f8782aI = new PointF(0.0f, 0.0f);
                }
                float f = this.f8811al;
                this.f8815ap.set(this.f8813an);
                boolean a = m30027a(motionEvent);
                m30043a(f, this.f8815ap, 2);
                return a || super.onTouchEvent(motionEvent);
            } else {
                this.f8825az = false;
                this.f8774aA = false;
                this.f8776aC = 0;
                return true;
            }
        } else {
            m29984b(true);
            return true;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03e0  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m30027a(@androidx.annotation.NonNull android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 1276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.m30027a(android.view.MotionEvent):boolean");
    }

    /* renamed from: b */
    private void m29984b(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m29980c(PointF pointF, PointF pointF2) {
        if (!this.f8805af) {
            PointF pointF3 = this.f8818as;
            if (pointF3 != null) {
                pointF.x = pointF3.x;
                pointF.y = this.f8818as.y;
            } else {
                pointF.x = m29938t() / 2;
                pointF.y = m29937u() / 2;
            }
        }
        float min = Math.min(this.f8771U, this.f8808ai);
        float f = this.f8811al;
        boolean z = ((double) f) <= ((double) min) * 0.9d || f == this.f8822aw;
        if (!z) {
            min = m29936v();
        }
        int i = this.f8809aj;
        if (i == 3) {
            m30044a(min, pointF);
        } else if (i == 2 || !z || !this.f8805af) {
            new C1275b(min, pointF).m29903a(false).m29907a(this.f8810ak).m29902b(4).m29909a();
        } else if (i == 1) {
            new C1275b(min, pointF, pointF2).m29903a(false).m29907a(this.f8810ak).m29902b(4).m29909a();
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
        super.onDraw(canvas);
        m29941q();
        if (!(this.f8819at == 0 || this.f8820au == 0 || getWidth() == 0 || getHeight() == 0)) {
            if (this.f8768R == null && this.f8779aF != null) {
                m30034a(m30035a(canvas));
            }
            if (m29944o()) {
                m29940r();
                C1274a aVar = this.f8789aP;
                if (!(aVar == null || aVar.f8840f == null)) {
                    float f2 = this.f8811al;
                    if (this.f8815ap == null) {
                        this.f8815ap = new PointF(0.0f, 0.0f);
                    }
                    this.f8815ap.set(this.f8813an);
                    long currentTimeMillis = System.currentTimeMillis() - this.f8789aP.f8846l;
                    boolean z = currentTimeMillis > this.f8789aP.f8842h;
                    long min = Math.min(currentTimeMillis, this.f8789aP.f8842h);
                    this.f8811al = m30040a(this.f8789aP.f8844j, min, this.f8789aP.f8835a, this.f8789aP.f8836b - this.f8789aP.f8835a, this.f8789aP.f8842h);
                    float a = m30040a(this.f8789aP.f8844j, min, this.f8789aP.f8840f.x, this.f8789aP.f8841g.x - this.f8789aP.f8840f.x, this.f8789aP.f8842h);
                    float a2 = m30040a(this.f8789aP.f8844j, min, this.f8789aP.f8840f.y, this.f8789aP.f8841g.y - this.f8789aP.f8840f.y, this.f8789aP.f8842h);
                    this.f8813an.x -= m29967e(this.f8789aP.f8838d.x) - a;
                    this.f8813an.y -= m29963f(this.f8789aP.f8838d.y) - a2;
                    m29969d(z || this.f8789aP.f8835a == this.f8789aP.f8836b);
                    m30043a(f2, this.f8815ap, this.f8789aP.f8845k);
                    m29974c(z);
                    if (z) {
                        if (this.f8789aP.f8847m != null) {
                            try {
                                this.f8789aP.f8847m.mo29898a();
                            } catch (Exception e) {
                                Log.w(f8755y, "Error thrown by animation listener", e);
                            }
                        }
                        this.f8789aP = null;
                    }
                    invalidate();
                }
                if (this.f8768R == null || !m29946n()) {
                    i2 = 35;
                    i = 15;
                    if (this.f8763M != null) {
                        float f3 = this.f8811al;
                        if (this.f8764N) {
                            f3 *= this.f8819at / bitmap.getWidth();
                            f = this.f8811al * (this.f8820au / this.f8763M.getHeight());
                        } else {
                            f = f3;
                        }
                        if (this.f8826ba == null) {
                            this.f8826ba = new Matrix();
                        }
                        this.f8826ba.reset();
                        this.f8826ba.postScale(f3, f);
                        this.f8826ba.postRotate(getRequiredRotation());
                        this.f8826ba.postTranslate(this.f8813an.x, this.f8813an.y);
                        if (getRequiredRotation() == 180) {
                            Matrix matrix = this.f8826ba;
                            float f4 = this.f8811al;
                            matrix.postTranslate(this.f8819at * f4, f4 * this.f8820au);
                        } else if (getRequiredRotation() == 90) {
                            this.f8826ba.postTranslate(this.f8811al * this.f8820au, 0.0f);
                        } else if (getRequiredRotation() == 270) {
                            this.f8826ba.postTranslate(0.0f, this.f8811al * this.f8819at);
                        }
                        if (this.f8798aY != null) {
                            if (this.f8827bb == null) {
                                this.f8827bb = new RectF();
                            }
                            RectF rectF = this.f8827bb;
                            float width = this.f8764N ? this.f8763M.getWidth() : this.f8819at;
                            if (this.f8764N) {
                                i3 = this.f8763M.getHeight();
                            } else {
                                i3 = this.f8820au;
                            }
                            rectF.set(0.0f, 0.0f, width, i3);
                            this.f8826ba.mapRect(this.f8827bb);
                            canvas.drawRect(this.f8827bb, this.f8798aY);
                        }
                        canvas.drawBitmap(this.f8763M, this.f8826ba, this.f8795aV);
                    }
                } else {
                    int min2 = Math.min(this.f8767Q, m29998b(this.f8811al));
                    boolean z2 = false;
                    for (Map.Entry<Integer, List<C1284k>> entry : this.f8768R.entrySet()) {
                        if (entry.getKey().intValue() == min2) {
                            for (C1284k kVar : entry.getValue()) {
                                if (kVar.f8871e && (kVar.f8870d || kVar.f8869c == null)) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    for (Map.Entry<Integer, List<C1284k>> entry2 : this.f8768R.entrySet()) {
                        if (entry2.getKey().intValue() == min2 || z2) {
                            for (C1284k kVar2 : entry2.getValue()) {
                                m29979c(kVar2.f8867a, kVar2.f8872f);
                                if (!kVar2.f8870d && kVar2.f8869c != null) {
                                    if (this.f8798aY != null) {
                                        canvas.drawRect(kVar2.f8872f, this.f8798aY);
                                    }
                                    if (this.f8826ba == null) {
                                        this.f8826ba = new Matrix();
                                    }
                                    this.f8826ba.reset();
                                    m30000a(this.f8760J, 0.0f, 0.0f, kVar2.f8869c.getWidth(), 0.0f, kVar2.f8869c.getWidth(), kVar2.f8869c.getHeight(), 0.0f, kVar2.f8869c.getHeight());
                                    if (getRequiredRotation() == 0) {
                                        m30000a(this.f8761K, kVar2.f8872f.left, kVar2.f8872f.top, kVar2.f8872f.right, kVar2.f8872f.top, kVar2.f8872f.right, kVar2.f8872f.bottom, kVar2.f8872f.left, kVar2.f8872f.bottom);
                                    } else if (getRequiredRotation() == 90) {
                                        m30000a(this.f8761K, kVar2.f8872f.right, kVar2.f8872f.top, kVar2.f8872f.right, kVar2.f8872f.bottom, kVar2.f8872f.left, kVar2.f8872f.bottom, kVar2.f8872f.left, kVar2.f8872f.top);
                                    } else if (getRequiredRotation() == 180) {
                                        m30000a(this.f8761K, kVar2.f8872f.right, kVar2.f8872f.bottom, kVar2.f8872f.left, kVar2.f8872f.bottom, kVar2.f8872f.left, kVar2.f8872f.top, kVar2.f8872f.right, kVar2.f8872f.top);
                                    } else if (getRequiredRotation() == 270) {
                                        m30000a(this.f8761K, kVar2.f8872f.left, kVar2.f8872f.bottom, kVar2.f8872f.left, kVar2.f8872f.top, kVar2.f8872f.right, kVar2.f8872f.top, kVar2.f8872f.right, kVar2.f8872f.bottom);
                                    }
                                    this.f8826ba.setPolyToPoly(this.f8760J, 0, this.f8761K, 0, 4);
                                    canvas.drawBitmap(kVar2.f8869c, this.f8826ba, this.f8795aV);
                                    if (this.f8769S) {
                                        canvas.drawRect(kVar2.f8872f, this.f8797aX);
                                    }
                                } else if (kVar2.f8870d && this.f8769S) {
                                    canvas.drawText("LOADING", kVar2.f8872f.left + m30042a(5), kVar2.f8872f.top + m30042a(35), this.f8796aW);
                                }
                                if (kVar2.f8871e && this.f8769S) {
                                    canvas.drawText("ISS " + kVar2.f8868b + " RECT " + kVar2.f8867a.top + "," + kVar2.f8867a.left + "," + kVar2.f8867a.bottom + "," + kVar2.f8867a.right, kVar2.f8872f.left + m30042a(5), kVar2.f8872f.top + m30042a(15), this.f8796aW);
                                }
                            }
                        }
                    }
                    i2 = 35;
                    i = 15;
                }
                if (this.f8769S) {
                    canvas.drawText("Scale: " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.f8811al)) + " (" + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(m29936v())) + " - " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.f8771U)) + ")", m30042a(5), m30042a(i), this.f8796aW);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Translate: ");
                    sb.append(String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.f8813an.x)));
                    sb.append(":");
                    sb.append(String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.f8813an.y)));
                    canvas.drawText(sb.toString(), (float) m30042a(5), (float) m30042a(30), this.f8796aW);
                    PointF center = getCenter();
                    canvas.drawText("Source center: " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(center.x)) + ":" + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(center.y)), m30042a(5), m30042a(45), this.f8796aW);
                    C1274a aVar2 = this.f8789aP;
                    if (aVar2 != null) {
                        PointF b = m29992b(aVar2.f8837c);
                        PointF b2 = m29992b(this.f8789aP.f8839e);
                        PointF b3 = m29992b(this.f8789aP.f8838d);
                        canvas.drawCircle(b.x, b.y, m30042a(10), this.f8797aX);
                        this.f8797aX.setColor(SupportMenu.f3362f);
                        canvas.drawCircle(b2.x, b2.y, m30042a(20), this.f8797aX);
                        this.f8797aX.setColor(-16776961);
                        canvas.drawCircle(b3.x, b3.y, m30042a(25), this.f8797aX);
                        this.f8797aX.setColor(-16711681);
                        canvas.drawCircle(getWidth() / 2, getHeight() / 2, m30042a(30), this.f8797aX);
                    }
                    if (this.f8782aI != null) {
                        this.f8797aX.setColor(SupportMenu.f3362f);
                        canvas.drawCircle(this.f8782aI.x, this.f8782aI.y, m30042a(20), this.f8797aX);
                    }
                    if (this.f8787aN != null) {
                        this.f8797aX.setColor(-16776961);
                        canvas.drawCircle(m29967e(this.f8787aN.x), m29963f(this.f8787aN.y), m30042a(i2), this.f8797aX);
                    }
                    if (this.f8788aO != null && this.f8775aB) {
                        this.f8797aX.setColor(-16711681);
                        canvas.drawCircle(this.f8788aO.x, this.f8788aO.y, m30042a(30), this.f8797aX);
                    }
                    this.f8797aX.setColor(-65281);
                }
            }
        }
    }

    /* renamed from: a */
    private void m30000a(float[] fArr, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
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
    private boolean m29946n() {
        boolean z = true;
        if (!(this.f8763M == null || this.f8764N)) {
            return true;
        }
        Map<Integer, List<C1284k>> map = this.f8768R;
        if (map == null) {
            return false;
        }
        for (Map.Entry<Integer, List<C1284k>> entry : map.entrySet()) {
            if (entry.getKey().intValue() == this.f8767Q) {
                for (C1284k kVar : entry.getValue()) {
                    if (kVar.f8870d || kVar.f8869c == null) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    /* renamed from: o */
    private boolean m29944o() {
        boolean z = getWidth() > 0 && getHeight() > 0 && this.f8819at > 0 && this.f8820au > 0 && (this.f8763M != null || m29946n());
        if (!this.f8790aQ && z) {
            m29940r();
            this.f8790aQ = true;
            m29973d();
            AbstractC1281h hVar = this.f8792aS;
            if (hVar != null) {
                hVar.mo29895a();
            }
        }
        return z;
    }

    /* renamed from: p */
    private boolean m29942p() {
        boolean n = m29946n();
        if (!this.f8791aR && n) {
            m29940r();
            this.f8791aR = true;
            m29964f();
            AbstractC1281h hVar = this.f8792aS;
            if (hVar != null) {
                hVar.mo29893b();
            }
        }
        return n;
    }

    /* renamed from: q */
    private void m29941q() {
        if (this.f8795aV == null) {
            this.f8795aV = new Paint();
            this.f8795aV.setAntiAlias(true);
            this.f8795aV.setFilterBitmap(true);
            this.f8795aV.setDither(true);
        }
        if ((this.f8796aW == null || this.f8797aX == null) && this.f8769S) {
            this.f8796aW = new Paint();
            this.f8796aW.setTextSize(m30042a(12));
            this.f8796aW.setColor(-65281);
            this.f8796aW.setStyle(Paint.Style.FILL);
            this.f8797aX = new Paint();
            this.f8797aX.setColor(-65281);
            this.f8797aX.setStyle(Paint.Style.STROKE);
            this.f8797aX.setStrokeWidth(m30042a(1));
        }
    }

    /* renamed from: a */
    private synchronized void m30034a(@NonNull Point point) {
        m30003a("initialiseBaseLayer maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        this.f8799aZ = new C1283j(0.0f, new PointF(0.0f, 0.0f));
        m30001a(true, this.f8799aZ);
        this.f8767Q = m29998b(this.f8799aZ.f8866b);
        if (this.f8767Q > 1) {
            this.f8767Q /= 2;
        }
        if (this.f8767Q != 1 || this.f8823ax != null || m29938t() >= point.x || m29937u() >= point.y) {
            m29993b(point);
            for (C1284k kVar : this.f8768R.get(Integer.valueOf(this.f8767Q))) {
                m30028a(new AsyncTaskC1285l(this, this.f8779aF, kVar));
            }
            m29974c(true);
        } else {
            this.f8779aF.recycle();
            this.f8779aF = null;
            m30028a(new AsyncTaskC1276c(this, getContext(), this.f8780aG, this.f8766P, false));
        }
    }

    /* renamed from: c */
    private void m29974c(boolean z) {
        if (!(this.f8779aF == null || this.f8768R == null)) {
            int min = Math.min(this.f8767Q, m29998b(this.f8811al));
            for (Map.Entry<Integer, List<C1284k>> entry : this.f8768R.entrySet()) {
                for (C1284k kVar : entry.getValue()) {
                    if (kVar.f8868b < min || (kVar.f8868b > min && kVar.f8868b != this.f8767Q)) {
                        kVar.f8871e = false;
                        if (kVar.f8869c != null) {
                            kVar.f8869c.recycle();
                            kVar.f8869c = null;
                        }
                    }
                    if (kVar.f8868b == min) {
                        if (m30026a(kVar)) {
                            kVar.f8871e = true;
                            if (!kVar.f8870d && kVar.f8869c == null && z) {
                                m30028a(new AsyncTaskC1285l(this, this.f8779aF, kVar));
                            }
                        } else if (kVar.f8868b != this.f8767Q) {
                            kVar.f8871e = false;
                            if (kVar.f8869c != null) {
                                kVar.f8869c.recycle();
                                kVar.f8869c = null;
                            }
                        }
                    } else if (kVar.f8868b == this.f8767Q) {
                        kVar.f8871e = true;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m30026a(C1284k kVar) {
        return m29982c(0.0f) <= ((float) kVar.f8867a.right) && ((float) kVar.f8867a.left) <= m29982c((float) getWidth()) && m29972d(0.0f) <= ((float) kVar.f8867a.bottom) && ((float) kVar.f8867a.top) <= m29972d((float) getHeight());
    }

    /* renamed from: r */
    private void m29940r() {
        Float f;
        if (getWidth() != 0 && getHeight() != 0 && this.f8819at > 0 && this.f8820au > 0) {
            if (!(this.f8817ar == null || (f = this.f8816aq) == null)) {
                this.f8811al = f.floatValue();
                if (this.f8813an == null) {
                    this.f8813an = new PointF();
                }
                this.f8813an.x = (getWidth() / 2) - (this.f8811al * this.f8817ar.x);
                this.f8813an.y = (getHeight() / 2) - (this.f8811al * this.f8817ar.y);
                this.f8817ar = null;
                this.f8816aq = null;
                m29969d(true);
                m29974c(true);
            }
            m29969d(false);
        }
    }

    /* renamed from: b */
    private int m29998b(float f) {
        int i;
        if (this.f8772V > 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            f *= this.f8772V / ((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f);
        }
        int t = (int) (m29938t() * f);
        int u = (int) (m29937u() * f);
        if (t == 0 || u == 0) {
            return 32;
        }
        int i2 = 1;
        if (m29937u() > u || m29938t() > t) {
            i = Math.round(m29937u() / u);
            int round = Math.round(m29938t() / t);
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
    public void m30001a(boolean z, C1283j jVar) {
        float f;
        float f2;
        if (this.f8773W == 2 && m29983c()) {
            z = false;
        }
        PointF pointF = jVar.f8865a;
        float g = m29960g(jVar.f8866b);
        float t = m29938t() * g;
        float u = m29937u() * g;
        if (this.f8773W == 3 && m29983c()) {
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
        if (this.f8773W == 3 && m29983c()) {
            f = Math.max(0, getWidth() / 2);
            f2 = Math.max(0, getHeight() / 2);
        } else if (z) {
            f = Math.max(0.0f, (getWidth() - t) * paddingLeft);
            f2 = Math.max(0.0f, (getHeight() - u) * f3);
        } else {
            f = Math.max(0, getWidth());
            f2 = Math.max(0, getHeight());
        }
        pointF.x = Math.min(pointF.x, f);
        pointF.y = Math.min(pointF.y, f2);
        jVar.f8866b = g;
    }

    /* renamed from: d */
    private void m29969d(boolean z) {
        boolean z2;
        if (this.f8813an == null) {
            z2 = true;
            this.f8813an = new PointF(0.0f, 0.0f);
        } else {
            z2 = false;
        }
        if (this.f8799aZ == null) {
            this.f8799aZ = new C1283j(0.0f, new PointF(0.0f, 0.0f));
        }
        this.f8799aZ.f8866b = this.f8811al;
        this.f8799aZ.f8865a.set(this.f8813an);
        m30001a(z, this.f8799aZ);
        this.f8811al = this.f8799aZ.f8866b;
        this.f8813an.set(this.f8799aZ.f8865a);
        if (z2 && this.f8800aa != 4) {
            this.f8813an.set(m30048a(m29938t() / 2, m29937u() / 2, this.f8811al));
        }
    }

    /* renamed from: b */
    private void m29993b(Point point) {
        int i = 1;
        m30003a("initialiseTileMap maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        this.f8768R = new LinkedHashMap();
        int i2 = this.f8767Q;
        int i3 = 1;
        int i4 = 1;
        while (true) {
            int t = m29938t() / i3;
            int u = m29937u() / i4;
            int i5 = t / i2;
            int i6 = u / i2;
            while (true) {
                if (i5 + i3 + i > point.x || (i5 > getWidth() * 1.25d && i2 < this.f8767Q)) {
                    i3++;
                    t = m29938t() / i3;
                    i5 = t / i2;
                    i = 1;
                }
            }
            while (true) {
                if (i6 + i4 + i > point.y || (i6 > getHeight() * 1.25d && i2 < this.f8767Q)) {
                    i4++;
                    u = m29937u() / i4;
                    i6 = u / i2;
                    i = 1;
                }
            }
            ArrayList arrayList = new ArrayList(i3 * i4);
            int i7 = 0;
            while (i7 < i3) {
                int i8 = 0;
                while (i8 < i4) {
                    C1284k kVar = new C1284k();
                    kVar.f8868b = i2;
                    kVar.f8871e = i2 == this.f8767Q;
                    kVar.f8867a = new Rect(i7 * t, i8 * u, i7 == i3 + (-1) ? m29938t() : (i7 + 1) * t, i8 == i4 + (-1) ? m29937u() : (i8 + 1) * u);
                    kVar.f8872f = new Rect(0, 0, 0, 0);
                    kVar.f8873g = new Rect(kVar.f8867a);
                    arrayList.add(kVar);
                    i8++;
                }
                i7++;
            }
            this.f8768R.put(Integer.valueOf(i2), arrayList);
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
    public synchronized void m30004a(ImageRegionDecoder imageRegionDecoder, int i, int i2, int i3) {
        m30003a("onTilesInited sWidth=%d, sHeight=%d, sOrientation=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.f8770T));
        if (this.f8819at > 0 && this.f8820au > 0 && !(this.f8819at == i && this.f8820au == i2)) {
            m30002a(false);
            if (this.f8763M != null) {
                if (!this.f8765O) {
                    this.f8763M.recycle();
                }
                this.f8763M = null;
                if (this.f8792aS != null && this.f8765O) {
                    this.f8792aS.mo29891c();
                }
                this.f8764N = false;
                this.f8765O = false;
            }
        }
        this.f8779aF = imageRegionDecoder;
        this.f8819at = i;
        this.f8820au = i2;
        this.f8821av = i3;
        m29944o();
        if (!m29942p() && this.f8801ab > 0 && this.f8801ab != Integer.MAX_VALUE && this.f8802ac > 0 && this.f8802ac != Integer.MAX_VALUE && getWidth() > 0 && getHeight() > 0) {
            m30034a(new Point(this.f8801ab, this.f8802ac));
        }
        invalidate();
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public synchronized void m29939s() {
        m30003a("onTileLoaded", new Object[0]);
        m29944o();
        m29942p();
        if (m29946n() && this.f8763M != null) {
            if (!this.f8765O) {
                this.f8763M.recycle();
            }
            this.f8763M = null;
            if (this.f8792aS != null && this.f8765O) {
                this.f8792aS.mo29891c();
            }
            this.f8764N = false;
            this.f8765O = false;
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m30037a(Bitmap bitmap) {
        m30003a("onPreviewLoaded", new Object[0]);
        if (this.f8763M == null && !this.f8791aR) {
            if (this.f8824ay != null) {
                this.f8763M = Bitmap.createBitmap(bitmap, this.f8824ay.left, this.f8824ay.top, this.f8824ay.width(), this.f8824ay.height());
            } else {
                this.f8763M = bitmap;
            }
            this.f8764N = true;
            if (m29944o()) {
                invalidate();
                requestLayout();
            }
            return;
        }
        bitmap.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m30036a(Bitmap bitmap, int i, boolean z) {
        m30003a("onImageLoaded", new Object[0]);
        if (this.f8819at > 0 && this.f8820au > 0 && !(this.f8819at == bitmap.getWidth() && this.f8820au == bitmap.getHeight())) {
            m30002a(false);
        }
        if (this.f8763M != null && !this.f8765O) {
            this.f8763M.recycle();
        }
        if (!(this.f8763M == null || !this.f8765O || this.f8792aS == null)) {
            this.f8792aS.mo29891c();
        }
        this.f8764N = false;
        this.f8765O = z;
        this.f8763M = bitmap;
        this.f8819at = bitmap.getWidth();
        this.f8820au = bitmap.getHeight();
        this.f8821av = i;
        boolean o = m29944o();
        boolean p = m29942p();
        if (o || p) {
            invalidate();
            requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    @androidx.annotation.AnyThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m30038a(android.content.Context r10, java.lang.String r11) {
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
            java.util.List<java.lang.Integer> r11 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f8756z     // Catch: all -> 0x005a, Exception -> 0x005c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch: all -> 0x005a, Exception -> 0x005c
            boolean r11 = r11.contains(r2)     // Catch: all -> 0x005a, Exception -> 0x005c
            if (r11 == 0) goto L_0x003b
            r11 = -1
            if (r10 == r11) goto L_0x003b
            goto L_0x0052
        L_0x003b:
            java.lang.String r11 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f8755y     // Catch: all -> 0x005a, Exception -> 0x005c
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
            java.lang.String r10 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f8755y     // Catch: all -> 0x005a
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
            int r10 = r10.m34204a(r11, r0)     // Catch: Exception -> 0x00c5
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
            java.lang.String r11 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f8755y     // Catch: Exception -> 0x00c5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: Exception -> 0x00c5
            r0.<init>()     // Catch: Exception -> 0x00c5
            java.lang.String r2 = "Unsupported EXIF orientation: "
            r0.append(r2)     // Catch: Exception -> 0x00c5
            r0.append(r10)     // Catch: Exception -> 0x00c5
            java.lang.String r10 = r0.toString()     // Catch: Exception -> 0x00c5
            android.util.Log.w(r11, r10)     // Catch: Exception -> 0x00c5
            goto L_0x00cc
        L_0x00c5:
            java.lang.String r10 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f8755y
            java.lang.String r11 = "Could not get EXIF orientation of image"
            android.util.Log.w(r10, r11)
        L_0x00cc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.m30038a(android.content.Context, java.lang.String):int");
    }

    /* renamed from: a */
    private void m30028a(AsyncTask<Void, Void, ?> asyncTask) {
        asyncTask.executeOnExecutor(this.f8803ad, new Void[0]);
    }

    /* renamed from: a */
    private void m30005a(ImageViewState imageViewState) {
        if (imageViewState != null && f8756z.contains(Integer.valueOf(imageViewState.getOrientation()))) {
            this.f8770T = imageViewState.getOrientation();
            this.f8816aq = Float.valueOf(imageViewState.getScale());
            this.f8817ar = imageViewState.getCenter();
            invalidate();
        }
    }

    public void setMaxTileSize(int i) {
        this.f8801ab = i;
        this.f8802ac = i;
    }

    /* renamed from: a */
    public void m30041a(int i, int i2) {
        this.f8801ab = i;
        this.f8802ac = i2;
    }

    @NonNull
    /* renamed from: a */
    private Point m30035a(Canvas canvas) {
        return new Point(Math.min(canvas.getMaximumBitmapWidth(), this.f8801ab), Math.min(canvas.getMaximumBitmapHeight(), this.f8802ac));
    }

    /* renamed from: t */
    private int m29938t() {
        int requiredRotation = getRequiredRotation();
        if (requiredRotation == 90 || requiredRotation == 270) {
            return this.f8820au;
        }
        return this.f8819at;
    }

    /* renamed from: u */
    private int m29937u() {
        int requiredRotation = getRequiredRotation();
        if (requiredRotation == 90 || requiredRotation == 270) {
            return this.f8819at;
        }
        return this.f8820au;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    /* renamed from: b */
    public void m29990b(Rect rect, Rect rect2) {
        if (getRequiredRotation() == 0) {
            rect2.set(rect);
        } else if (getRequiredRotation() == 90) {
            rect2.set(rect.top, this.f8820au - rect.right, rect.bottom, this.f8820au - rect.left);
        } else if (getRequiredRotation() == 180) {
            rect2.set(this.f8819at - rect.right, this.f8820au - rect.bottom, this.f8819at - rect.left, this.f8820au - rect.top);
        } else {
            rect2.set(this.f8819at - rect.bottom, rect.left, this.f8819at - rect.top, rect.right);
        }
    }

    @AnyThread
    private int getRequiredRotation() {
        int i = this.f8770T;
        return i == -1 ? this.f8821av : i;
    }

    /* renamed from: a */
    private float m30047a(float f, float f2, float f3, float f4) {
        float f5 = f - f2;
        float f6 = f3 - f4;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    /* renamed from: a */
    public void m30051a() {
        m30002a(true);
        this.f8795aV = null;
        this.f8796aW = null;
        this.f8797aX = null;
        this.f8798aY = null;
    }

    /* renamed from: c */
    private float m29982c(float f) {
        PointF pointF = this.f8813an;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f - pointF.x) / this.f8811al;
    }

    /* renamed from: d */
    private float m29972d(float f) {
        PointF pointF = this.f8813an;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f - pointF.y) / this.f8811al;
    }

    /* renamed from: a */
    public void m30030a(Rect rect, Rect rect2) {
        if (this.f8813an != null && this.f8790aQ) {
            rect2.set((int) m29982c(rect.left), (int) m29972d(rect.top), (int) m29982c(rect.right), (int) m29972d(rect.bottom));
            m29990b(rect2, rect2);
            rect2.set(Math.max(0, rect2.left), Math.max(0, rect2.top), Math.min(this.f8819at, rect2.right), Math.min(this.f8820au, rect2.bottom));
            Rect rect3 = this.f8823ax;
            if (rect3 != null) {
                rect2.offset(rect3.left, this.f8823ax.top);
            }
        }
    }

    /* renamed from: a */
    public void m30031a(Rect rect) {
        if (this.f8813an != null && this.f8790aQ) {
            rect.set(0, 0, getWidth(), getHeight());
            m30030a(rect, rect);
        }
    }

    @Nullable
    /* renamed from: a */
    public final PointF m30033a(PointF pointF) {
        return m30045a(pointF.x, pointF.y, new PointF());
    }

    @Nullable
    /* renamed from: a */
    public final PointF m30049a(float f, float f2) {
        return m30045a(f, f2, new PointF());
    }

    @Nullable
    /* renamed from: a */
    public final PointF m30032a(PointF pointF, @NonNull PointF pointF2) {
        return m30045a(pointF.x, pointF.y, pointF2);
    }

    @Nullable
    /* renamed from: a */
    public final PointF m30045a(float f, float f2, @NonNull PointF pointF) {
        if (this.f8813an == null) {
            return null;
        }
        pointF.set(m29982c(f), m29972d(f2));
        return pointF;
    }

    /* renamed from: e */
    private float m29967e(float f) {
        PointF pointF = this.f8813an;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f * this.f8811al) + pointF.x;
    }

    /* renamed from: f */
    private float m29963f(float f) {
        PointF pointF = this.f8813an;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f * this.f8811al) + pointF.y;
    }

    @Nullable
    /* renamed from: b */
    public final PointF m29992b(PointF pointF) {
        return m29996b(pointF.x, pointF.y, new PointF());
    }

    @Nullable
    /* renamed from: b */
    public final PointF m29997b(float f, float f2) {
        return m29996b(f, f2, new PointF());
    }

    @Nullable
    /* renamed from: b */
    public final PointF m29991b(PointF pointF, @NonNull PointF pointF2) {
        return m29996b(pointF.x, pointF.y, pointF2);
    }

    @Nullable
    /* renamed from: b */
    public final PointF m29996b(float f, float f2, @NonNull PointF pointF) {
        if (this.f8813an == null) {
            return null;
        }
        pointF.set(m29967e(f), m29963f(f2));
        return pointF;
    }

    /* renamed from: c */
    private void m29979c(@NonNull Rect rect, @NonNull Rect rect2) {
        rect2.set((int) m29967e(rect.left), (int) m29963f(rect.top), (int) m29967e(rect.right), (int) m29963f(rect.bottom));
    }

    @NonNull
    /* renamed from: a */
    private PointF m30048a(float f, float f2, float f3) {
        int paddingLeft = getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2);
        int paddingTop = getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
        if (this.f8799aZ == null) {
            this.f8799aZ = new C1283j(0.0f, new PointF(0.0f, 0.0f));
        }
        this.f8799aZ.f8866b = f3;
        this.f8799aZ.f8865a.set(paddingLeft - (f * f3), paddingTop - (f2 * f3));
        m30001a(true, this.f8799aZ);
        return this.f8799aZ.f8865a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    /* renamed from: a */
    public PointF m30046a(float f, float f2, float f3, @NonNull PointF pointF) {
        PointF a = m30048a(f, f2, f3);
        pointF.set(((getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2)) - a.x) / f3, ((getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2)) - a.y) / f3);
        return pointF;
    }

    /* renamed from: v */
    private float m29936v() {
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i = this.f8800aa;
        if (i == 2 || i == 4) {
            return Math.max((getWidth() - paddingLeft) / m29938t(), (getHeight() - paddingBottom) / m29937u());
        }
        if (i == 3) {
            float f = this.f8822aw;
            if (f > 0.0f) {
                return f;
            }
        }
        return Math.min((getWidth() - paddingLeft) / m29938t(), (getHeight() - paddingBottom) / m29937u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public float m29960g(float f) {
        return Math.min(this.f8771U, Math.max(m29936v(), f));
    }

    /* renamed from: a */
    private float m30040a(int i, long j, float f, float f2, long j2) {
        switch (i) {
            case 1:
                return m30039a(j, f, f2, j2);
            case 2:
                return m29994b(j, f, f2, j2);
            default:
                throw new IllegalStateException("Unexpected easing type: " + i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    /* renamed from: a */
    public void m30003a(String str, Object... objArr) {
        if (this.f8769S) {
            Log.d(f8755y, String.format(str, objArr));
        }
    }

    /* renamed from: a */
    private int m30042a(int i) {
        return (int) (this.f8762L * i);
    }

    public final void setRegionDecoderClass(@NonNull Class<? extends ImageRegionDecoder> cls) {
        if (cls != null) {
            this.f8781aH = new CompatDecoderFactory(cls);
            return;
        }
        throw new IllegalArgumentException("Decoder class cannot be set to null");
    }

    public final void setRegionDecoderFactory(@NonNull DecoderFactory<? extends ImageRegionDecoder> decoderFactory) {
        if (decoderFactory != null) {
            this.f8781aH = decoderFactory;
            return;
        }
        throw new IllegalArgumentException("Decoder factory cannot be set to null");
    }

    public final void setBitmapDecoderClass(@NonNull Class<? extends ImageDecoder> cls) {
        if (cls != null) {
            this.f8780aG = new CompatDecoderFactory(cls);
            return;
        }
        throw new IllegalArgumentException("Decoder class cannot be set to null");
    }

    public final void setBitmapDecoderFactory(@NonNull DecoderFactory<? extends ImageDecoder> decoderFactory) {
        if (decoderFactory != null) {
            this.f8780aG = decoderFactory;
            return;
        }
        throw new IllegalArgumentException("Decoder factory cannot be set to null");
    }

    /* renamed from: a */
    public final void m30029a(RectF rectF) {
        if (m29983c()) {
            float t = this.f8811al * m29938t();
            float u = this.f8811al * m29937u();
            int i = this.f8773W;
            if (i == 3) {
                rectF.top = Math.max(0.0f, -(this.f8813an.y - (getHeight() / 2)));
                rectF.left = Math.max(0.0f, -(this.f8813an.x - (getWidth() / 2)));
                rectF.bottom = Math.max(0.0f, this.f8813an.y - ((getHeight() / 2) - u));
                rectF.right = Math.max(0.0f, this.f8813an.x - ((getWidth() / 2) - t));
            } else if (i == 2) {
                rectF.top = Math.max(0.0f, -(this.f8813an.y - getHeight()));
                rectF.left = Math.max(0.0f, -(this.f8813an.x - getWidth()));
                rectF.bottom = Math.max(0.0f, this.f8813an.y + u);
                rectF.right = Math.max(0.0f, this.f8813an.x + t);
            } else {
                rectF.top = Math.max(0.0f, -this.f8813an.y);
                rectF.left = Math.max(0.0f, -this.f8813an.x);
                rectF.bottom = Math.max(0.0f, (u + this.f8813an.y) - getHeight());
                rectF.right = Math.max(0.0f, (t + this.f8813an.x) - getWidth());
            }
        }
    }

    public final void setPanLimit(int i) {
        if (f8729C.contains(Integer.valueOf(i))) {
            this.f8773W = i;
            if (m29983c()) {
                m29969d(true);
                invalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid pan limit: " + i);
    }

    public final void setMinimumScaleType(int i) {
        if (f8730D.contains(Integer.valueOf(i))) {
            this.f8800aa = i;
            if (m29983c()) {
                m29969d(true);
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
        return this.f8771U;
    }

    public final void setMaxScale(float f) {
        this.f8771U = f;
    }

    public final float getMinScale() {
        return m29936v();
    }

    public final void setMinScale(float f) {
        this.f8822aw = f;
    }

    public void setMinimumTileDpi(int i) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f8772V = (int) Math.min((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f, i);
        if (m29983c()) {
            m30002a(false);
            invalidate();
        }
    }

    @Nullable
    public final PointF getCenter() {
        return m30049a(getWidth() / 2, getHeight() / 2);
    }

    public final float getScale() {
        return this.f8811al;
    }

    /* renamed from: a */
    public final void m30044a(float f, @Nullable PointF pointF) {
        this.f8789aP = null;
        this.f8816aq = Float.valueOf(f);
        this.f8817ar = pointF;
        this.f8818as = pointF;
        invalidate();
    }

    /* renamed from: b */
    public final void m29999b() {
        this.f8789aP = null;
        this.f8816aq = Float.valueOf(m29960g(0.0f));
        if (m29983c()) {
            this.f8817ar = new PointF(m29938t() / 2, m29937u() / 2);
        } else {
            this.f8817ar = new PointF(0.0f, 0.0f);
        }
        invalidate();
    }

    /* renamed from: c */
    public final boolean m29983c() {
        return this.f8790aQ;
    }

    /* renamed from: e */
    public final boolean m29968e() {
        return this.f8791aR;
    }

    public final int getSWidth() {
        return this.f8819at;
    }

    public final int getSHeight() {
        return this.f8820au;
    }

    public final int getOrientation() {
        return this.f8770T;
    }

    public final void setOrientation(int i) {
        if (f8756z.contains(Integer.valueOf(i))) {
            this.f8770T = i;
            m30002a(false);
            invalidate();
            requestLayout();
            return;
        }
        throw new IllegalArgumentException("Invalid orientation: " + i);
    }

    public final int getAppliedOrientation() {
        return getRequiredRotation();
    }

    @Nullable
    public final ImageViewState getState() {
        if (this.f8813an == null || this.f8819at <= 0 || this.f8820au <= 0) {
            return null;
        }
        return new ImageViewState(getScale(), getCenter(), getOrientation());
    }

    /* renamed from: g */
    public final boolean m29961g() {
        return this.f8806ag;
    }

    public final void setZoomEnabled(boolean z) {
        this.f8806ag = z;
    }

    /* renamed from: h */
    public final boolean m29958h() {
        return this.f8807ah;
    }

    public final void setQuickScaleEnabled(boolean z) {
        this.f8807ah = z;
    }

    /* renamed from: i */
    public final boolean m29956i() {
        return this.f8805af;
    }

    public final void setPanEnabled(boolean z) {
        PointF pointF;
        this.f8805af = z;
        if (!z && (pointF = this.f8813an) != null) {
            pointF.x = (getWidth() / 2) - (this.f8811al * (m29938t() / 2));
            this.f8813an.y = (getHeight() / 2) - (this.f8811al * (m29937u() / 2));
            if (m29983c()) {
                m29974c(true);
                invalidate();
            }
        }
    }

    public final void setTileBackgroundColor(int i) {
        if (Color.alpha(i) == 0) {
            this.f8798aY = null;
        } else {
            this.f8798aY = new Paint();
            this.f8798aY.setStyle(Paint.Style.FILL);
            this.f8798aY.setColor(i);
        }
        invalidate();
    }

    public final void setDoubleTapZoomScale(float f) {
        this.f8808ai = f;
    }

    public final void setDoubleTapZoomDpi(int i) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setDoubleTapZoomScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i);
    }

    public final void setDoubleTapZoomStyle(int i) {
        if (f8727A.contains(Integer.valueOf(i))) {
            this.f8809aj = i;
            return;
        }
        throw new IllegalArgumentException("Invalid zoom style: " + i);
    }

    public final void setDoubleTapZoomDuration(int i) {
        this.f8810ak = Math.max(0, i);
    }

    public void setExecutor(@NonNull Executor executor) {
        if (executor != null) {
            this.f8803ad = executor;
            return;
        }
        throw new NullPointerException("Executor must not be null");
    }

    public void setEagerLoadingEnabled(boolean z) {
        this.f8804ae = z;
    }

    public final void setDebug(boolean z) {
        this.f8769S = z;
    }

    /* renamed from: j */
    public boolean m29954j() {
        return (this.f8766P == null && this.f8763M == null) ? false : true;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f8794aU = onLongClickListener;
    }

    public void setOnImageEventListener(AbstractC1281h hVar) {
        this.f8792aS = hVar;
    }

    public void setOnStateChangedListener(AbstractC1282i iVar) {
        this.f8793aT = iVar;
    }

    /* renamed from: a */
    private void m30043a(float f, PointF pointF, int i) {
        AbstractC1282i iVar = this.f8793aT;
        if (iVar != null) {
            float f2 = this.f8811al;
            if (f2 != f) {
                iVar.mo29889a(f2, i);
            }
        }
        if (this.f8793aT != null && !this.f8813an.equals(pointF)) {
            this.f8793aT.mo29888a(getCenter(), i);
        }
    }

    @Nullable
    /* renamed from: c */
    public C1275b m29981c(PointF pointF) {
        if (!m29983c()) {
            return null;
        }
        return new C1275b(pointF);
    }

    @Nullable
    /* renamed from: a */
    public C1275b m30050a(float f) {
        if (!m29983c()) {
            return null;
        }
        return new C1275b(f);
    }

    @Nullable
    /* renamed from: b */
    public C1275b m29995b(float f, PointF pointF) {
        if (!m29983c()) {
            return null;
        }
        return new C1275b(f, pointF);
    }

    public int getMaxTouchCount() {
        return this.f8776aC;
    }

    /* renamed from: k */
    public boolean m29952k() {
        return this.f8830x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$m */
    /* loaded from: classes.dex */
    public static class AsyncTaskC1286m extends AsyncTask<Void, Void, int[]> {

        /* renamed from: a */
        private final WeakReference<SubsamplingScaleImageViewDragClose> f8878a;

        /* renamed from: b */
        private final WeakReference<Context> f8879b;

        /* renamed from: c */
        private final WeakReference<DecoderFactory<? extends ImageRegionDecoder>> f8880c;

        /* renamed from: d */
        private final Uri f8881d;

        /* renamed from: e */
        private ImageRegionDecoder f8882e;

        /* renamed from: f */
        private Exception f8883f;

        AsyncTaskC1286m(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, Context context, DecoderFactory<? extends ImageRegionDecoder> decoderFactory, Uri uri) {
            this.f8878a = new WeakReference<>(subsamplingScaleImageViewDragClose);
            this.f8879b = new WeakReference<>(context);
            this.f8880c = new WeakReference<>(decoderFactory);
            this.f8881d = uri;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public int[] doInBackground(Void... voidArr) {
            try {
                String uri = this.f8881d.toString();
                Context context = this.f8879b.get();
                DecoderFactory<? extends ImageRegionDecoder> decoderFactory = this.f8880c.get();
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f8878a.get();
                if (context == null || decoderFactory == null || subsamplingScaleImageViewDragClose == null) {
                    return null;
                }
                subsamplingScaleImageViewDragClose.m30003a("TilesInitTask.doInBackground", new Object[0]);
                this.f8882e = (ImageRegionDecoder) decoderFactory.make();
                Point init = this.f8882e.init(context, this.f8881d);
                int i = init.x;
                int i2 = init.y;
                int a = subsamplingScaleImageViewDragClose.m30038a(context, uri);
                if (subsamplingScaleImageViewDragClose.f8823ax != null) {
                    subsamplingScaleImageViewDragClose.f8823ax.left = Math.max(0, subsamplingScaleImageViewDragClose.f8823ax.left);
                    subsamplingScaleImageViewDragClose.f8823ax.top = Math.max(0, subsamplingScaleImageViewDragClose.f8823ax.top);
                    subsamplingScaleImageViewDragClose.f8823ax.right = Math.min(i, subsamplingScaleImageViewDragClose.f8823ax.right);
                    subsamplingScaleImageViewDragClose.f8823ax.bottom = Math.min(i2, subsamplingScaleImageViewDragClose.f8823ax.bottom);
                    i = subsamplingScaleImageViewDragClose.f8823ax.width();
                    i2 = subsamplingScaleImageViewDragClose.f8823ax.height();
                }
                return new int[]{i, i2, a};
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageViewDragClose.f8755y, "Failed to initialise bitmap decoder", e);
                this.f8883f = e;
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(int[] iArr) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f8878a.get();
            if (subsamplingScaleImageViewDragClose != null) {
                ImageRegionDecoder imageRegionDecoder = this.f8882e;
                if (imageRegionDecoder != null && iArr != null && iArr.length == 3) {
                    subsamplingScaleImageViewDragClose.m30004a(imageRegionDecoder, iArr[0], iArr[1], iArr[2]);
                } else if (this.f8883f != null && subsamplingScaleImageViewDragClose.f8792aS != null) {
                    subsamplingScaleImageViewDragClose.f8792aS.mo29892b(this.f8883f);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$l */
    /* loaded from: classes.dex */
    public static class AsyncTaskC1285l extends AsyncTask<Void, Void, Bitmap> {

        /* renamed from: a */
        private final WeakReference<SubsamplingScaleImageViewDragClose> f8874a;

        /* renamed from: b */
        private final WeakReference<ImageRegionDecoder> f8875b;

        /* renamed from: c */
        private final WeakReference<C1284k> f8876c;

        /* renamed from: d */
        private Exception f8877d;

        AsyncTaskC1285l(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageRegionDecoder imageRegionDecoder, C1284k kVar) {
            this.f8874a = new WeakReference<>(subsamplingScaleImageViewDragClose);
            this.f8875b = new WeakReference<>(imageRegionDecoder);
            this.f8876c = new WeakReference<>(kVar);
            kVar.f8870d = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Bitmap doInBackground(Void... voidArr) {
            try {
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f8874a.get();
                ImageRegionDecoder imageRegionDecoder = this.f8875b.get();
                C1284k kVar = this.f8876c.get();
                if (imageRegionDecoder != null && kVar != null && subsamplingScaleImageViewDragClose != null && imageRegionDecoder.isReady() && kVar.f8871e) {
                    subsamplingScaleImageViewDragClose.m30003a("TileLoadTask.doInBackground, tile.sRect=%s, tile.sampleSize=%d", kVar.f8867a, Integer.valueOf(kVar.f8868b));
                    subsamplingScaleImageViewDragClose.f8757G.readLock().lock();
                    try {
                        if (imageRegionDecoder.isReady()) {
                            subsamplingScaleImageViewDragClose.m29990b(kVar.f8867a, kVar.f8873g);
                            if (subsamplingScaleImageViewDragClose.f8823ax != null) {
                                kVar.f8873g.offset(subsamplingScaleImageViewDragClose.f8823ax.left, subsamplingScaleImageViewDragClose.f8823ax.top);
                            }
                            return imageRegionDecoder.decodeRegion(kVar.f8873g, kVar.f8868b);
                        }
                        kVar.f8870d = false;
                        subsamplingScaleImageViewDragClose.f8757G.readLock().unlock();
                        return null;
                    } finally {
                        subsamplingScaleImageViewDragClose.f8757G.readLock().unlock();
                    }
                } else if (kVar == null) {
                    return null;
                } else {
                    kVar.f8870d = false;
                    return null;
                }
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageViewDragClose.f8755y, "Failed to decode tile", e);
                this.f8877d = e;
                return null;
            } catch (OutOfMemoryError e2) {
                Log.e(SubsamplingScaleImageViewDragClose.f8755y, "Failed to decode tile - OutOfMemoryError", e2);
                this.f8877d = new RuntimeException(e2);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Bitmap bitmap) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f8874a.get();
            C1284k kVar = this.f8876c.get();
            if (subsamplingScaleImageViewDragClose != null && kVar != null) {
                if (bitmap != null) {
                    kVar.f8869c = bitmap;
                    kVar.f8870d = false;
                    subsamplingScaleImageViewDragClose.m29939s();
                } else if (this.f8877d != null && subsamplingScaleImageViewDragClose.f8792aS != null) {
                    subsamplingScaleImageViewDragClose.f8792aS.mo29890c(this.f8877d);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$c */
    /* loaded from: classes.dex */
    public static class AsyncTaskC1276c extends AsyncTask<Void, Void, Integer> {

        /* renamed from: a */
        private final WeakReference<SubsamplingScaleImageViewDragClose> f8858a;

        /* renamed from: b */
        private final WeakReference<Context> f8859b;

        /* renamed from: c */
        private final WeakReference<DecoderFactory<? extends ImageDecoder>> f8860c;

        /* renamed from: d */
        private final Uri f8861d;

        /* renamed from: e */
        private final boolean f8862e;

        /* renamed from: f */
        private Bitmap f8863f;

        /* renamed from: g */
        private Exception f8864g;

        AsyncTaskC1276c(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, Context context, DecoderFactory<? extends ImageDecoder> decoderFactory, Uri uri, boolean z) {
            this.f8858a = new WeakReference<>(subsamplingScaleImageViewDragClose);
            this.f8859b = new WeakReference<>(context);
            this.f8860c = new WeakReference<>(decoderFactory);
            this.f8861d = uri;
            this.f8862e = z;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Integer doInBackground(Void... voidArr) {
            try {
                String uri = this.f8861d.toString();
                Context context = this.f8859b.get();
                DecoderFactory<? extends ImageDecoder> decoderFactory = this.f8860c.get();
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f8858a.get();
                if (context == null || decoderFactory == null || subsamplingScaleImageViewDragClose == null) {
                    return null;
                }
                subsamplingScaleImageViewDragClose.m30003a("BitmapLoadTask.doInBackground", new Object[0]);
                this.f8863f = ((ImageDecoder) decoderFactory.make()).decode(context, this.f8861d);
                return Integer.valueOf(subsamplingScaleImageViewDragClose.m30038a(context, uri));
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageViewDragClose.f8755y, "Failed to load bitmap", e);
                this.f8864g = e;
                return null;
            } catch (OutOfMemoryError e2) {
                Log.e(SubsamplingScaleImageViewDragClose.f8755y, "Failed to load bitmap - OutOfMemoryError", e2);
                this.f8864g = new RuntimeException(e2);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Integer num) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f8858a.get();
            if (subsamplingScaleImageViewDragClose != null) {
                Bitmap bitmap = this.f8863f;
                if (bitmap == null || num == null) {
                    if (this.f8864g != null && subsamplingScaleImageViewDragClose.f8792aS != null) {
                        if (this.f8862e) {
                            subsamplingScaleImageViewDragClose.f8792aS.mo29894a(this.f8864g);
                        } else {
                            subsamplingScaleImageViewDragClose.f8792aS.mo29892b(this.f8864g);
                        }
                    }
                } else if (this.f8862e) {
                    subsamplingScaleImageViewDragClose.m30037a(bitmap);
                } else {
                    subsamplingScaleImageViewDragClose.m30036a(bitmap, num.intValue(), false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$k */
    /* loaded from: classes.dex */
    public static class C1284k {

        /* renamed from: a */
        private Rect f8867a;

        /* renamed from: b */
        private int f8868b;

        /* renamed from: c */
        private Bitmap f8869c;

        /* renamed from: d */
        private boolean f8870d;

        /* renamed from: e */
        private boolean f8871e;

        /* renamed from: f */
        private Rect f8872f;

        /* renamed from: g */
        private Rect f8873g;

        private C1284k() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$a */
    /* loaded from: classes.dex */
    public static class C1274a {

        /* renamed from: a */
        private float f8835a;

        /* renamed from: b */
        private float f8836b;

        /* renamed from: c */
        private PointF f8837c;

        /* renamed from: d */
        private PointF f8838d;

        /* renamed from: e */
        private PointF f8839e;

        /* renamed from: f */
        private PointF f8840f;

        /* renamed from: g */
        private PointF f8841g;

        /* renamed from: h */
        private long f8842h;

        /* renamed from: i */
        private boolean f8843i;

        /* renamed from: j */
        private int f8844j;

        /* renamed from: k */
        private int f8845k;

        /* renamed from: l */
        private long f8846l;

        /* renamed from: m */
        private AbstractC1280g f8847m;

        private C1274a() {
            this.f8842h = 500L;
            this.f8843i = true;
            this.f8844j = 2;
            this.f8845k = 1;
            this.f8846l = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$j */
    /* loaded from: classes.dex */
    public static class C1283j {

        /* renamed from: a */
        private final PointF f8865a;

        /* renamed from: b */
        private float f8866b;

        private C1283j(float f, PointF pointF) {
            this.f8866b = f;
            this.f8865a = pointF;
        }
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$b */
    /* loaded from: classes.dex */
    public final class C1275b {

        /* renamed from: b */
        private final float f8849b;

        /* renamed from: c */
        private final PointF f8850c;

        /* renamed from: d */
        private final PointF f8851d;

        /* renamed from: e */
        private long f8852e;

        /* renamed from: f */
        private int f8853f;

        /* renamed from: g */
        private int f8854g;

        /* renamed from: h */
        private boolean f8855h;

        /* renamed from: i */
        private boolean f8856i;

        /* renamed from: j */
        private AbstractC1280g f8857j;

        private C1275b(PointF pointF) {
            this.f8852e = 500L;
            this.f8853f = 2;
            this.f8854g = 1;
            this.f8855h = true;
            this.f8856i = true;
            this.f8849b = SubsamplingScaleImageViewDragClose.this.f8811al;
            this.f8850c = pointF;
            this.f8851d = null;
        }

        private C1275b(float f) {
            this.f8852e = 500L;
            this.f8853f = 2;
            this.f8854g = 1;
            this.f8855h = true;
            this.f8856i = true;
            this.f8849b = f;
            this.f8850c = SubsamplingScaleImageViewDragClose.this.getCenter();
            this.f8851d = null;
        }

        private C1275b(float f, PointF pointF) {
            this.f8852e = 500L;
            this.f8853f = 2;
            this.f8854g = 1;
            this.f8855h = true;
            this.f8856i = true;
            this.f8849b = f;
            this.f8850c = pointF;
            this.f8851d = null;
        }

        private C1275b(float f, PointF pointF, PointF pointF2) {
            this.f8852e = 500L;
            this.f8853f = 2;
            this.f8854g = 1;
            this.f8855h = true;
            this.f8856i = true;
            this.f8849b = f;
            this.f8850c = pointF;
            this.f8851d = pointF2;
        }

        @NonNull
        /* renamed from: a */
        public C1275b m29907a(long j) {
            this.f8852e = j;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1275b m29903a(boolean z) {
            this.f8855h = z;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1275b m29908a(int i) {
            if (SubsamplingScaleImageViewDragClose.f8728B.contains(Integer.valueOf(i))) {
                this.f8853f = i;
                return this;
            }
            throw new IllegalArgumentException("Unknown easing type: " + i);
        }

        @NonNull
        /* renamed from: a */
        public C1275b m29904a(AbstractC1280g gVar) {
            this.f8857j = gVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        /* renamed from: b */
        public C1275b m29901b(boolean z) {
            this.f8856i = z;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        /* renamed from: b */
        public C1275b m29902b(int i) {
            this.f8854g = i;
            return this;
        }

        /* renamed from: a */
        public void m29909a() {
            if (!(SubsamplingScaleImageViewDragClose.this.f8789aP == null || SubsamplingScaleImageViewDragClose.this.f8789aP.f8847m == null)) {
                try {
                    SubsamplingScaleImageViewDragClose.this.f8789aP.f8847m.mo29896c();
                } catch (Exception e) {
                    Log.w(SubsamplingScaleImageViewDragClose.f8755y, "Error thrown by animation listener", e);
                }
            }
            int paddingLeft = SubsamplingScaleImageViewDragClose.this.getPaddingLeft() + (((SubsamplingScaleImageViewDragClose.this.getWidth() - SubsamplingScaleImageViewDragClose.this.getPaddingRight()) - SubsamplingScaleImageViewDragClose.this.getPaddingLeft()) / 2);
            int paddingTop = SubsamplingScaleImageViewDragClose.this.getPaddingTop() + (((SubsamplingScaleImageViewDragClose.this.getHeight() - SubsamplingScaleImageViewDragClose.this.getPaddingBottom()) - SubsamplingScaleImageViewDragClose.this.getPaddingTop()) / 2);
            float g = SubsamplingScaleImageViewDragClose.this.m29960g(this.f8849b);
            PointF a = this.f8856i ? SubsamplingScaleImageViewDragClose.this.m30046a(this.f8850c.x, this.f8850c.y, g, new PointF()) : this.f8850c;
            SubsamplingScaleImageViewDragClose.this.f8789aP = new C1274a();
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8835a = SubsamplingScaleImageViewDragClose.this.f8811al;
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8836b = g;
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8846l = System.currentTimeMillis();
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8839e = a;
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8837c = SubsamplingScaleImageViewDragClose.this.getCenter();
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8838d = a;
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8840f = SubsamplingScaleImageViewDragClose.this.m29992b(a);
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8841g = new PointF(paddingLeft, paddingTop);
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8842h = this.f8852e;
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8843i = this.f8855h;
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8844j = this.f8853f;
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8845k = this.f8854g;
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8846l = System.currentTimeMillis();
            SubsamplingScaleImageViewDragClose.this.f8789aP.f8847m = this.f8857j;
            PointF pointF = this.f8851d;
            if (pointF != null) {
                float f = pointF.x - (SubsamplingScaleImageViewDragClose.this.f8789aP.f8837c.x * g);
                float f2 = this.f8851d.y - (SubsamplingScaleImageViewDragClose.this.f8789aP.f8837c.y * g);
                C1283j jVar = new C1283j(g, new PointF(f, f2));
                SubsamplingScaleImageViewDragClose.this.m30001a(true, jVar);
                SubsamplingScaleImageViewDragClose.this.f8789aP.f8841g = new PointF(this.f8851d.x + (jVar.f8865a.x - f), this.f8851d.y + (jVar.f8865a.y - f2));
            }
            SubsamplingScaleImageViewDragClose.this.invalidate();
        }
    }
}
