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
import androidx.core.p026d.p027a.SupportMenu;
import com.davemorrissey.labs.subscaleview.C2383R;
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
    private static final int f10255E = 1;

    /* renamed from: F */
    private static Bitmap.Config f10256F = null;

    /* renamed from: a */
    public static final int f10257a = -1;

    /* renamed from: b */
    public static final int f10258b = 0;

    /* renamed from: c */
    public static final int f10259c = 90;

    /* renamed from: d */
    public static final int f10260d = 180;

    /* renamed from: e */
    public static final int f10261e = 270;

    /* renamed from: f */
    public static final int f10262f = 1;

    /* renamed from: g */
    public static final int f10263g = 2;

    /* renamed from: h */
    public static final int f10264h = 3;

    /* renamed from: i */
    public static final int f10265i = 1;

    /* renamed from: j */
    public static final int f10266j = 2;

    /* renamed from: k */
    public static final int f10267k = 1;

    /* renamed from: l */
    public static final int f10268l = 2;

    /* renamed from: m */
    public static final int f10269m = 3;

    /* renamed from: n */
    public static final int f10270n = 1;

    /* renamed from: o */
    public static final int f10271o = 2;

    /* renamed from: p */
    public static final int f10272p = 3;

    /* renamed from: q */
    public static final int f10273q = 4;

    /* renamed from: r */
    public static final int f10274r = 1;

    /* renamed from: s */
    public static final int f10275s = 2;

    /* renamed from: t */
    public static final int f10276t = 3;

    /* renamed from: u */
    public static final int f10277u = 4;

    /* renamed from: v */
    public static final int f10278v = Integer.MAX_VALUE;

    /* renamed from: y */
    private static final String f10279y = "SubsamplingScaleImageViewDragClose";

    /* renamed from: G */
    private final ReadWriteLock f10281G;

    /* renamed from: H */
    private final float f10282H;

    /* renamed from: I */
    private final Handler f10283I;

    /* renamed from: J */
    private final float[] f10284J;

    /* renamed from: K */
    private final float[] f10285K;

    /* renamed from: L */
    private final float f10286L;

    /* renamed from: M */
    private Bitmap f10287M;

    /* renamed from: N */
    private boolean f10288N;

    /* renamed from: O */
    private boolean f10289O;

    /* renamed from: P */
    private Uri f10290P;

    /* renamed from: Q */
    private int f10291Q;

    /* renamed from: R */
    private Map<Integer, List<C1490k>> f10292R;

    /* renamed from: S */
    private boolean f10293S;

    /* renamed from: T */
    private int f10294T;

    /* renamed from: U */
    private float f10295U;

    /* renamed from: V */
    private int f10296V;

    /* renamed from: W */
    private int f10297W;

    /* renamed from: aA */
    private boolean f10298aA;

    /* renamed from: aB */
    private boolean f10299aB;

    /* renamed from: aC */
    private int f10300aC;

    /* renamed from: aD */
    private GestureDetector f10301aD;

    /* renamed from: aE */
    private GestureDetector f10302aE;

    /* renamed from: aF */
    private ImageRegionDecoder f10303aF;

    /* renamed from: aG */
    private DecoderFactory<? extends ImageDecoder> f10304aG;

    /* renamed from: aH */
    private DecoderFactory<? extends ImageRegionDecoder> f10305aH;

    /* renamed from: aI */
    private PointF f10306aI;

    /* renamed from: aJ */
    private float f10307aJ;

    /* renamed from: aK */
    private float f10308aK;

    /* renamed from: aL */
    private boolean f10309aL;

    /* renamed from: aM */
    private PointF f10310aM;

    /* renamed from: aN */
    private PointF f10311aN;

    /* renamed from: aO */
    private PointF f10312aO;

    /* renamed from: aP */
    private C1480a f10313aP;

    /* renamed from: aQ */
    private boolean f10314aQ;

    /* renamed from: aR */
    private boolean f10315aR;

    /* renamed from: aS */
    private AbstractC1487h f10316aS;

    /* renamed from: aT */
    private AbstractC1488i f10317aT;

    /* renamed from: aU */
    private View.OnLongClickListener f10318aU;

    /* renamed from: aV */
    private Paint f10319aV;

    /* renamed from: aW */
    private Paint f10320aW;

    /* renamed from: aX */
    private Paint f10321aX;

    /* renamed from: aY */
    private Paint f10322aY;

    /* renamed from: aZ */
    private C1489j f10323aZ;

    /* renamed from: aa */
    private int f10324aa;

    /* renamed from: ab */
    private int f10325ab;

    /* renamed from: ac */
    private int f10326ac;

    /* renamed from: ad */
    private Executor f10327ad;

    /* renamed from: ae */
    private boolean f10328ae;

    /* renamed from: af */
    private boolean f10329af;

    /* renamed from: ag */
    private boolean f10330ag;

    /* renamed from: ah */
    private boolean f10331ah;

    /* renamed from: ai */
    private float f10332ai;

    /* renamed from: aj */
    private int f10333aj;

    /* renamed from: ak */
    private int f10334ak;

    /* renamed from: al */
    private float f10335al;

    /* renamed from: am */
    private float f10336am;

    /* renamed from: an */
    private PointF f10337an;

    /* renamed from: ao */
    private PointF f10338ao;

    /* renamed from: ap */
    private PointF f10339ap;

    /* renamed from: aq */
    private Float f10340aq;

    /* renamed from: ar */
    private PointF f10341ar;

    /* renamed from: as */
    private PointF f10342as;

    /* renamed from: at */
    private int f10343at;

    /* renamed from: au */
    private int f10344au;

    /* renamed from: av */
    private int f10345av;

    /* renamed from: aw */
    private float f10346aw;

    /* renamed from: ax */
    private Rect f10347ax;

    /* renamed from: ay */
    private Rect f10348ay;

    /* renamed from: az */
    private boolean f10349az;

    /* renamed from: ba */
    private Matrix f10350ba;

    /* renamed from: bb */
    private RectF f10351bb;

    /* renamed from: bc */
    private int f10352bc;

    /* renamed from: w */
    public boolean f10353w;

    /* renamed from: x */
    public boolean f10354x;

    /* renamed from: z */
    private static final List<Integer> f10280z = Arrays.asList(0, 90, 180, 270, -1);

    /* renamed from: A */
    private static final List<Integer> f10251A = Arrays.asList(1, 2, 3);

    /* renamed from: B */
    private static final List<Integer> f10252B = Arrays.asList(2, 1);

    /* renamed from: C */
    private static final List<Integer> f10253C = Arrays.asList(1, 2, 3);

    /* renamed from: D */
    private static final List<Integer> f10254D = Arrays.asList(2, 1, 3, 4);

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$d */
    /* loaded from: classes.dex */
    public static class C1483d implements AbstractC1486g {
        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1486g
        /* renamed from: a */
        public void mo33755a() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1486g
        /* renamed from: b */
        public void mo33754b() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1486g
        /* renamed from: c */
        public void mo33753c() {
        }
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$e */
    /* loaded from: classes.dex */
    public static class C1484e implements AbstractC1487h {
        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1487h
        /* renamed from: a */
        public void mo33752a() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1487h
        /* renamed from: a */
        public void mo33751a(Exception exc) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1487h
        /* renamed from: b */
        public void mo33750b() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1487h
        /* renamed from: b */
        public void mo33749b(Exception exc) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1487h
        /* renamed from: c */
        public void mo33748c() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1487h
        /* renamed from: c */
        public void mo33747c(Exception exc) {
        }
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$f */
    /* loaded from: classes.dex */
    public static class C1485f implements AbstractC1488i {
        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1488i
        /* renamed from: a */
        public void mo33746a(float f, int i) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1488i
        /* renamed from: a */
        public void mo33745a(PointF pointF, int i) {
        }
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$g */
    /* loaded from: classes.dex */
    public interface AbstractC1486g {
        /* renamed from: a */
        void mo33755a();

        /* renamed from: b */
        void mo33754b();

        /* renamed from: c */
        void mo33753c();
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$h */
    /* loaded from: classes.dex */
    public interface AbstractC1487h {
        /* renamed from: a */
        void mo33752a();

        /* renamed from: a */
        void mo33751a(Exception exc);

        /* renamed from: b */
        void mo33750b();

        /* renamed from: b */
        void mo33749b(Exception exc);

        /* renamed from: c */
        void mo33748c();

        /* renamed from: c */
        void mo33747c(Exception exc);
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$i */
    /* loaded from: classes.dex */
    public interface AbstractC1488i {
        /* renamed from: a */
        void mo33746a(float f, int i);

        /* renamed from: a */
        void mo33745a(PointF pointF, int i);
    }

    /* renamed from: a */
    private float m33896a(long j, float f, float f2, long j2) {
        float f3 = ((float) j) / ((float) j2);
        return ((-f2) * f3 * (f3 - 2.0f)) + f;
    }

    /* renamed from: b */
    private float m33851b(long j, float f, float f2, long j2) {
        float f3 = ((float) j) / (((float) j2) / 2.0f);
        if (f3 < 1.0f) {
            return ((f2 / 2.0f) * f3 * f3) + f;
        }
        float f4 = f3 - 1.0f;
        return (((-f2) / 2.0f) * ((f4 * (f4 - 2.0f)) - 1.0f)) + f;
    }

    /* renamed from: d */
    protected void m33830d() {
    }

    /* renamed from: f */
    protected void m33821f() {
    }

    public SubsamplingScaleImageViewDragClose(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int resourceId;
        String string;
        this.f10281G = new ReentrantReadWriteLock(true);
        this.f10284J = new float[8];
        this.f10285K = new float[8];
        this.f10294T = 0;
        this.f10295U = 2.0f;
        this.f10296V = -1;
        this.f10297W = 1;
        this.f10324aa = 1;
        this.f10325ab = Integer.MAX_VALUE;
        this.f10326ac = Integer.MAX_VALUE;
        this.f10327ad = AsyncTask.THREAD_POOL_EXECUTOR;
        this.f10328ae = true;
        this.f10329af = true;
        this.f10330ag = true;
        this.f10331ah = true;
        this.f10332ai = 1.0f;
        this.f10333aj = 1;
        this.f10334ak = CropImageView.f35066b;
        this.f10346aw = m33793v();
        this.f10304aG = new CompatDecoderFactory(SkiaImageDecoder.class);
        this.f10305aH = new CompatDecoderFactory(SkiaImageRegionDecoder.class);
        this.f10286L = getResources().getDisplayMetrics().density;
        setMinimumDpi(160);
        setDoubleTapZoomDpi(160);
        setMinimumTileDpi(320);
        setGestureDetector(context);
        this.f10352bc = ViewConfiguration.get(context).getScaledPagingTouchSlop();
        this.f10283I = new Handler(new Handler.Callback() { // from class: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == 1 && SubsamplingScaleImageViewDragClose.this.f10318aU != null) {
                    SubsamplingScaleImageViewDragClose.this.f10300aC = 0;
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = SubsamplingScaleImageViewDragClose.this;
                    SubsamplingScaleImageViewDragClose.super.setOnLongClickListener(subsamplingScaleImageViewDragClose.f10318aU);
                    SubsamplingScaleImageViewDragClose.this.performLongClick();
                    SubsamplingScaleImageViewDragClose.super.setOnLongClickListener(null);
                }
                return true;
            }
        });
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C2383R.styleable.SubsamplingScaleImageView);
            if (obtainStyledAttributes.hasValue(C2383R.styleable.SubsamplingScaleImageView_assetName) && (string = obtainStyledAttributes.getString(C2383R.styleable.SubsamplingScaleImageView_assetName)) != null && string.length() > 0) {
                setImage(ImageSource.m33717a(string).m33723a());
            }
            if (obtainStyledAttributes.hasValue(C2383R.styleable.SubsamplingScaleImageView_src) && (resourceId = obtainStyledAttributes.getResourceId(C2383R.styleable.SubsamplingScaleImageView_src, 0)) > 0) {
                setImage(ImageSource.m33722a(resourceId).m33723a());
            }
            if (obtainStyledAttributes.hasValue(C2383R.styleable.SubsamplingScaleImageView_panEnabled)) {
                setPanEnabled(obtainStyledAttributes.getBoolean(C2383R.styleable.SubsamplingScaleImageView_panEnabled, true));
            }
            if (obtainStyledAttributes.hasValue(C2383R.styleable.SubsamplingScaleImageView_zoomEnabled)) {
                setZoomEnabled(obtainStyledAttributes.getBoolean(C2383R.styleable.SubsamplingScaleImageView_zoomEnabled, true));
            }
            if (obtainStyledAttributes.hasValue(C2383R.styleable.SubsamplingScaleImageView_quickScaleEnabled)) {
                setQuickScaleEnabled(obtainStyledAttributes.getBoolean(C2383R.styleable.SubsamplingScaleImageView_quickScaleEnabled, true));
            }
            if (obtainStyledAttributes.hasValue(C2383R.styleable.SubsamplingScaleImageView_tileBackgroundColor)) {
                setTileBackgroundColor(obtainStyledAttributes.getColor(C2383R.styleable.SubsamplingScaleImageView_tileBackgroundColor, Color.argb(0, 0, 0, 0)));
            }
            obtainStyledAttributes.recycle();
        }
        this.f10282H = TypedValue.applyDimension(1, 20.0f, context.getResources().getDisplayMetrics());
    }

    public SubsamplingScaleImageViewDragClose(Context context) {
        this(context, null);
    }

    public static Bitmap.Config getPreferredBitmapConfig() {
        return f10256F;
    }

    public static void setPreferredBitmapConfig(Bitmap.Config config) {
        f10256F = config;
    }

    public final void setImage(@NonNull ImageSource aVar) {
        m33864a(aVar, (ImageSource) null, (ImageViewState) null);
    }

    /* renamed from: a */
    public final void m33863a(@NonNull ImageSource aVar, ImageViewState imageViewState) {
        m33864a(aVar, (ImageSource) null, imageViewState);
    }

    /* renamed from: a */
    public final void m33865a(@NonNull ImageSource aVar, ImageSource aVar2) {
        m33864a(aVar, aVar2, (ImageViewState) null);
    }

    /* renamed from: a */
    public final void m33864a(@NonNull ImageSource aVar, ImageSource aVar2, ImageViewState imageViewState) {
        Uri uri;
        if (aVar != null) {
            m33859a(true);
            if (imageViewState != null) {
                m33862a(imageViewState);
            }
            if (aVar2 != null) {
                if (aVar.m33711d() != null) {
                    throw new IllegalArgumentException("Preview image cannot be used when a bitmap is provided for the main image");
                } else if (aVar.m33708g() <= 0 || aVar.m33707h() <= 0) {
                    throw new IllegalArgumentException("Preview image cannot be used unless dimensions are provided for the main image");
                } else {
                    this.f10343at = aVar.m33708g();
                    this.f10344au = aVar.m33707h();
                    this.f10348ay = aVar2.m33706i();
                    if (aVar2.m33711d() != null) {
                        this.f10289O = aVar2.m33705j();
                        m33894a(aVar2.m33711d());
                    } else {
                        Uri c = aVar2.m33712c();
                        if (c != null || aVar2.m33710e() == null) {
                            uri = c;
                        } else {
                            uri = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + aVar2.m33710e());
                        }
                        m33885a(new AsyncTaskC1482c(this, getContext(), this.f10304aG, uri, true));
                    }
                }
            }
            if (aVar.m33711d() != null && aVar.m33706i() != null) {
                m33893a(Bitmap.createBitmap(aVar.m33711d(), aVar.m33706i().left, aVar.m33706i().top, aVar.m33706i().width(), aVar.m33706i().height()), 0, false);
            } else if (aVar.m33711d() != null) {
                m33893a(aVar.m33711d(), 0, aVar.m33705j());
            } else {
                this.f10347ax = aVar.m33706i();
                this.f10290P = aVar.m33712c();
                if (this.f10290P == null && aVar.m33710e() != null) {
                    this.f10290P = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + aVar.m33710e());
                }
                if (aVar.m33709f() || this.f10347ax != null) {
                    m33885a(new AsyncTaskC1492m(this, getContext(), this.f10305aH, this.f10290P));
                } else {
                    m33885a(new AsyncTaskC1482c(this, getContext(), this.f10304aG, this.f10290P, false));
                }
            }
        } else {
            throw new NullPointerException("imageSource must not be null");
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private void m33859a(boolean z) {
        AbstractC1487h hVar;
        m33860a("reset newImage=" + z, new Object[0]);
        this.f10335al = 0.0f;
        this.f10336am = 0.0f;
        this.f10337an = null;
        this.f10338ao = null;
        this.f10339ap = null;
        this.f10340aq = Float.valueOf(0.0f);
        this.f10341ar = null;
        this.f10342as = null;
        this.f10349az = false;
        this.f10298aA = false;
        this.f10299aB = false;
        this.f10300aC = 0;
        this.f10291Q = 0;
        this.f10306aI = null;
        this.f10307aJ = 0.0f;
        this.f10308aK = 0.0f;
        this.f10309aL = false;
        this.f10311aN = null;
        this.f10310aM = null;
        this.f10312aO = null;
        this.f10313aP = null;
        this.f10323aZ = null;
        this.f10350ba = null;
        this.f10351bb = null;
        if (z) {
            this.f10290P = null;
            this.f10281G.writeLock().lock();
            try {
                if (this.f10303aF != null) {
                    this.f10303aF.recycle();
                    this.f10303aF = null;
                }
                this.f10281G.writeLock().unlock();
                Bitmap bitmap = this.f10287M;
                if (bitmap != null && !this.f10289O) {
                    bitmap.recycle();
                }
                if (!(this.f10287M == null || !this.f10289O || (hVar = this.f10316aS) == null)) {
                    hVar.mo33748c();
                }
                this.f10343at = 0;
                this.f10344au = 0;
                this.f10345av = 0;
                this.f10347ax = null;
                this.f10348ay = null;
                this.f10314aQ = false;
                this.f10315aR = false;
                this.f10287M = null;
                this.f10288N = false;
                this.f10289O = false;
            } catch (Throwable th) {
                this.f10281G.writeLock().unlock();
                throw th;
            }
        }
        Map<Integer, List<C1490k>> map = this.f10292R;
        if (map != null) {
            for (Map.Entry<Integer, List<C1490k>> entry : map.entrySet()) {
                for (C1490k kVar : entry.getValue()) {
                    kVar.f10395e = false;
                    if (kVar.f10393c != null) {
                        kVar.f10393c.recycle();
                        kVar.f10393c = null;
                    }
                }
            }
            this.f10292R = null;
        }
        setGestureDetector(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGestureDetector(final Context context) {
        this.f10301aD = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.2
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (!SubsamplingScaleImageViewDragClose.this.f10329af || !SubsamplingScaleImageViewDragClose.this.f10314aQ || SubsamplingScaleImageViewDragClose.this.f10337an == null || motionEvent == null || motionEvent2 == null || ((Math.abs(motionEvent.getX() - motionEvent2.getX()) <= 50.0f && Math.abs(motionEvent.getY() - motionEvent2.getY()) <= 50.0f) || ((Math.abs(f) <= 500.0f && Math.abs(f2) <= 500.0f) || SubsamplingScaleImageViewDragClose.this.f10349az))) {
                    return super.onFling(motionEvent, motionEvent2, f, f2);
                }
                PointF pointF = new PointF(SubsamplingScaleImageViewDragClose.this.f10337an.x + (f * 0.25f), SubsamplingScaleImageViewDragClose.this.f10337an.y + (f2 * 0.25f));
                new C1481b(new PointF(((SubsamplingScaleImageViewDragClose.this.getWidth() / 2) - pointF.x) / SubsamplingScaleImageViewDragClose.this.f10335al, ((SubsamplingScaleImageViewDragClose.this.getHeight() / 2) - pointF.y) / SubsamplingScaleImageViewDragClose.this.f10335al)).m33765a(1).m33758b(false).m33759b(3).m33766a();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                SubsamplingScaleImageViewDragClose.this.performClick();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (!SubsamplingScaleImageViewDragClose.this.f10330ag || !SubsamplingScaleImageViewDragClose.this.f10314aQ || SubsamplingScaleImageViewDragClose.this.f10337an == null) {
                    return super.onDoubleTapEvent(motionEvent);
                }
                SubsamplingScaleImageViewDragClose.this.setGestureDetector(context);
                if (SubsamplingScaleImageViewDragClose.this.f10331ah) {
                    SubsamplingScaleImageViewDragClose.this.f10306aI = new PointF(motionEvent.getX(), motionEvent.getY());
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = SubsamplingScaleImageViewDragClose.this;
                    subsamplingScaleImageViewDragClose.f10338ao = new PointF(subsamplingScaleImageViewDragClose.f10337an.x, SubsamplingScaleImageViewDragClose.this.f10337an.y);
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose2 = SubsamplingScaleImageViewDragClose.this;
                    subsamplingScaleImageViewDragClose2.f10336am = subsamplingScaleImageViewDragClose2.f10335al;
                    SubsamplingScaleImageViewDragClose.this.f10299aB = true;
                    SubsamplingScaleImageViewDragClose.this.f10349az = true;
                    SubsamplingScaleImageViewDragClose.this.f10308aK = -1.0f;
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose3 = SubsamplingScaleImageViewDragClose.this;
                    subsamplingScaleImageViewDragClose3.f10311aN = subsamplingScaleImageViewDragClose3.m33890a(subsamplingScaleImageViewDragClose3.f10306aI);
                    SubsamplingScaleImageViewDragClose.this.f10312aO = new PointF(motionEvent.getX(), motionEvent.getY());
                    SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose4 = SubsamplingScaleImageViewDragClose.this;
                    subsamplingScaleImageViewDragClose4.f10310aM = new PointF(subsamplingScaleImageViewDragClose4.f10311aN.x, SubsamplingScaleImageViewDragClose.this.f10311aN.y);
                    SubsamplingScaleImageViewDragClose.this.f10309aL = false;
                    return false;
                }
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose5 = SubsamplingScaleImageViewDragClose.this;
                subsamplingScaleImageViewDragClose5.m33837c(subsamplingScaleImageViewDragClose5.m33890a(new PointF(motionEvent.getX(), motionEvent.getY())), new PointF(motionEvent.getX(), motionEvent.getY()));
                return true;
            }
        });
        this.f10302aE = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                SubsamplingScaleImageViewDragClose.this.performClick();
                return true;
            }
        });
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        m33860a("onSizeChanged %dx%d -> %dx%d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i2));
        PointF center = getCenter();
        if (this.f10314aQ && center != null) {
            this.f10313aP = null;
            this.f10340aq = Float.valueOf(this.f10335al);
            this.f10341ar = center;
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
        if (this.f10343at > 0 && this.f10344au > 0) {
            if (z2 && z) {
                size = m33795t();
                size2 = m33794u();
            } else if (z) {
                size2 = (int) ((m33794u() / m33795t()) * size);
            } else if (z2) {
                size = (int) ((m33795t() / m33794u()) * size2);
            }
        }
        setMeasuredDimension(Math.max(size, getSuggestedMinimumWidth()), Math.max(size2, getSuggestedMinimumHeight()));
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        C1480a aVar = this.f10313aP;
        if (aVar == null || aVar.f10367i) {
            C1480a aVar2 = this.f10313aP;
            if (!(aVar2 == null || aVar2.f10371m == null)) {
                try {
                    this.f10313aP.f10371m.mo33754b();
                } catch (Exception e) {
                    Log.w(f10279y, "Error thrown by animation listener", e);
                }
            }
            this.f10313aP = null;
            if (this.f10337an == null) {
                GestureDetector gestureDetector2 = this.f10302aE;
                if (gestureDetector2 != null) {
                    gestureDetector2.onTouchEvent(motionEvent);
                }
                return true;
            } else if (this.f10299aB || ((gestureDetector = this.f10301aD) != null && !gestureDetector.onTouchEvent(motionEvent))) {
                if (this.f10338ao == null) {
                    this.f10338ao = new PointF(0.0f, 0.0f);
                }
                if (this.f10339ap == null) {
                    this.f10339ap = new PointF(0.0f, 0.0f);
                }
                if (this.f10306aI == null) {
                    this.f10306aI = new PointF(0.0f, 0.0f);
                }
                float f = this.f10335al;
                this.f10339ap.set(this.f10337an);
                boolean a = m33884a(motionEvent);
                m33900a(f, this.f10339ap, 2);
                return a || super.onTouchEvent(motionEvent);
            } else {
                this.f10349az = false;
                this.f10298aA = false;
                this.f10300aC = 0;
                return true;
            }
        } else {
            m33841b(true);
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
    private boolean m33884a(@androidx.annotation.NonNull android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 1276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.m33884a(android.view.MotionEvent):boolean");
    }

    /* renamed from: b */
    private void m33841b(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m33837c(PointF pointF, PointF pointF2) {
        if (!this.f10329af) {
            PointF pointF3 = this.f10342as;
            if (pointF3 != null) {
                pointF.x = pointF3.x;
                pointF.y = this.f10342as.y;
            } else {
                pointF.x = m33795t() / 2;
                pointF.y = m33794u() / 2;
            }
        }
        float min = Math.min(this.f10295U, this.f10332ai);
        float f = this.f10335al;
        boolean z = ((double) f) <= ((double) min) * 0.9d || f == this.f10346aw;
        if (!z) {
            min = m33793v();
        }
        int i = this.f10333aj;
        if (i == 3) {
            m33901a(min, pointF);
        } else if (i == 2 || !z || !this.f10329af) {
            new C1481b(min, pointF).m33760a(false).m33764a(this.f10334ak).m33759b(4).m33766a();
        } else if (i == 1) {
            new C1481b(min, pointF, pointF2).m33760a(false).m33764a(this.f10334ak).m33759b(4).m33766a();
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
        m33798q();
        if (!(this.f10343at == 0 || this.f10344au == 0 || getWidth() == 0 || getHeight() == 0)) {
            if (this.f10292R == null && this.f10303aF != null) {
                m33891a(m33892a(canvas));
            }
            if (m33801o()) {
                m33797r();
                C1480a aVar = this.f10313aP;
                if (!(aVar == null || aVar.f10364f == null)) {
                    float f2 = this.f10335al;
                    if (this.f10339ap == null) {
                        this.f10339ap = new PointF(0.0f, 0.0f);
                    }
                    this.f10339ap.set(this.f10337an);
                    long currentTimeMillis = System.currentTimeMillis() - this.f10313aP.f10370l;
                    boolean z = currentTimeMillis > this.f10313aP.f10366h;
                    long min = Math.min(currentTimeMillis, this.f10313aP.f10366h);
                    this.f10335al = m33897a(this.f10313aP.f10368j, min, this.f10313aP.f10359a, this.f10313aP.f10360b - this.f10313aP.f10359a, this.f10313aP.f10366h);
                    float a = m33897a(this.f10313aP.f10368j, min, this.f10313aP.f10364f.x, this.f10313aP.f10365g.x - this.f10313aP.f10364f.x, this.f10313aP.f10366h);
                    float a2 = m33897a(this.f10313aP.f10368j, min, this.f10313aP.f10364f.y, this.f10313aP.f10365g.y - this.f10313aP.f10364f.y, this.f10313aP.f10366h);
                    this.f10337an.x -= m33824e(this.f10313aP.f10362d.x) - a;
                    this.f10337an.y -= m33820f(this.f10313aP.f10362d.y) - a2;
                    m33826d(z || this.f10313aP.f10359a == this.f10313aP.f10360b);
                    m33900a(f2, this.f10339ap, this.f10313aP.f10369k);
                    m33831c(z);
                    if (z) {
                        if (this.f10313aP.f10371m != null) {
                            try {
                                this.f10313aP.f10371m.mo33755a();
                            } catch (Exception e) {
                                Log.w(f10279y, "Error thrown by animation listener", e);
                            }
                        }
                        this.f10313aP = null;
                    }
                    invalidate();
                }
                if (this.f10292R == null || !m33803n()) {
                    i2 = 35;
                    i = 15;
                    if (this.f10287M != null) {
                        float f3 = this.f10335al;
                        if (this.f10288N) {
                            f3 *= this.f10343at / bitmap.getWidth();
                            f = this.f10335al * (this.f10344au / this.f10287M.getHeight());
                        } else {
                            f = f3;
                        }
                        if (this.f10350ba == null) {
                            this.f10350ba = new Matrix();
                        }
                        this.f10350ba.reset();
                        this.f10350ba.postScale(f3, f);
                        this.f10350ba.postRotate(getRequiredRotation());
                        this.f10350ba.postTranslate(this.f10337an.x, this.f10337an.y);
                        if (getRequiredRotation() == 180) {
                            Matrix matrix = this.f10350ba;
                            float f4 = this.f10335al;
                            matrix.postTranslate(this.f10343at * f4, f4 * this.f10344au);
                        } else if (getRequiredRotation() == 90) {
                            this.f10350ba.postTranslate(this.f10335al * this.f10344au, 0.0f);
                        } else if (getRequiredRotation() == 270) {
                            this.f10350ba.postTranslate(0.0f, this.f10335al * this.f10343at);
                        }
                        if (this.f10322aY != null) {
                            if (this.f10351bb == null) {
                                this.f10351bb = new RectF();
                            }
                            RectF rectF = this.f10351bb;
                            float width = this.f10288N ? this.f10287M.getWidth() : this.f10343at;
                            if (this.f10288N) {
                                i3 = this.f10287M.getHeight();
                            } else {
                                i3 = this.f10344au;
                            }
                            rectF.set(0.0f, 0.0f, width, i3);
                            this.f10350ba.mapRect(this.f10351bb);
                            canvas.drawRect(this.f10351bb, this.f10322aY);
                        }
                        canvas.drawBitmap(this.f10287M, this.f10350ba, this.f10319aV);
                    }
                } else {
                    int min2 = Math.min(this.f10291Q, m33855b(this.f10335al));
                    boolean z2 = false;
                    for (Map.Entry<Integer, List<C1490k>> entry : this.f10292R.entrySet()) {
                        if (entry.getKey().intValue() == min2) {
                            for (C1490k kVar : entry.getValue()) {
                                if (kVar.f10395e && (kVar.f10394d || kVar.f10393c == null)) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    for (Map.Entry<Integer, List<C1490k>> entry2 : this.f10292R.entrySet()) {
                        if (entry2.getKey().intValue() == min2 || z2) {
                            for (C1490k kVar2 : entry2.getValue()) {
                                m33836c(kVar2.f10391a, kVar2.f10396f);
                                if (!kVar2.f10394d && kVar2.f10393c != null) {
                                    if (this.f10322aY != null) {
                                        canvas.drawRect(kVar2.f10396f, this.f10322aY);
                                    }
                                    if (this.f10350ba == null) {
                                        this.f10350ba = new Matrix();
                                    }
                                    this.f10350ba.reset();
                                    m33857a(this.f10284J, 0.0f, 0.0f, kVar2.f10393c.getWidth(), 0.0f, kVar2.f10393c.getWidth(), kVar2.f10393c.getHeight(), 0.0f, kVar2.f10393c.getHeight());
                                    if (getRequiredRotation() == 0) {
                                        m33857a(this.f10285K, kVar2.f10396f.left, kVar2.f10396f.top, kVar2.f10396f.right, kVar2.f10396f.top, kVar2.f10396f.right, kVar2.f10396f.bottom, kVar2.f10396f.left, kVar2.f10396f.bottom);
                                    } else if (getRequiredRotation() == 90) {
                                        m33857a(this.f10285K, kVar2.f10396f.right, kVar2.f10396f.top, kVar2.f10396f.right, kVar2.f10396f.bottom, kVar2.f10396f.left, kVar2.f10396f.bottom, kVar2.f10396f.left, kVar2.f10396f.top);
                                    } else if (getRequiredRotation() == 180) {
                                        m33857a(this.f10285K, kVar2.f10396f.right, kVar2.f10396f.bottom, kVar2.f10396f.left, kVar2.f10396f.bottom, kVar2.f10396f.left, kVar2.f10396f.top, kVar2.f10396f.right, kVar2.f10396f.top);
                                    } else if (getRequiredRotation() == 270) {
                                        m33857a(this.f10285K, kVar2.f10396f.left, kVar2.f10396f.bottom, kVar2.f10396f.left, kVar2.f10396f.top, kVar2.f10396f.right, kVar2.f10396f.top, kVar2.f10396f.right, kVar2.f10396f.bottom);
                                    }
                                    this.f10350ba.setPolyToPoly(this.f10284J, 0, this.f10285K, 0, 4);
                                    canvas.drawBitmap(kVar2.f10393c, this.f10350ba, this.f10319aV);
                                    if (this.f10293S) {
                                        canvas.drawRect(kVar2.f10396f, this.f10321aX);
                                    }
                                } else if (kVar2.f10394d && this.f10293S) {
                                    canvas.drawText("LOADING", kVar2.f10396f.left + m33899a(5), kVar2.f10396f.top + m33899a(35), this.f10320aW);
                                }
                                if (kVar2.f10395e && this.f10293S) {
                                    canvas.drawText("ISS " + kVar2.f10392b + " RECT " + kVar2.f10391a.top + "," + kVar2.f10391a.left + "," + kVar2.f10391a.bottom + "," + kVar2.f10391a.right, kVar2.f10396f.left + m33899a(5), kVar2.f10396f.top + m33899a(15), this.f10320aW);
                                }
                            }
                        }
                    }
                    i2 = 35;
                    i = 15;
                }
                if (this.f10293S) {
                    canvas.drawText("Scale: " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.f10335al)) + " (" + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(m33793v())) + " - " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.f10295U)) + ")", m33899a(5), m33899a(i), this.f10320aW);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Translate: ");
                    sb.append(String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.f10337an.x)));
                    sb.append(":");
                    sb.append(String.format(Locale.ENGLISH, "%.2f", Float.valueOf(this.f10337an.y)));
                    canvas.drawText(sb.toString(), (float) m33899a(5), (float) m33899a(30), this.f10320aW);
                    PointF center = getCenter();
                    canvas.drawText("Source center: " + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(center.x)) + ":" + String.format(Locale.ENGLISH, "%.2f", Float.valueOf(center.y)), m33899a(5), m33899a(45), this.f10320aW);
                    C1480a aVar2 = this.f10313aP;
                    if (aVar2 != null) {
                        PointF b = m33849b(aVar2.f10361c);
                        PointF b2 = m33849b(this.f10313aP.f10363e);
                        PointF b3 = m33849b(this.f10313aP.f10362d);
                        canvas.drawCircle(b.x, b.y, m33899a(10), this.f10321aX);
                        this.f10321aX.setColor(SupportMenu.f4723f);
                        canvas.drawCircle(b2.x, b2.y, m33899a(20), this.f10321aX);
                        this.f10321aX.setColor(-16776961);
                        canvas.drawCircle(b3.x, b3.y, m33899a(25), this.f10321aX);
                        this.f10321aX.setColor(-16711681);
                        canvas.drawCircle(getWidth() / 2, getHeight() / 2, m33899a(30), this.f10321aX);
                    }
                    if (this.f10306aI != null) {
                        this.f10321aX.setColor(SupportMenu.f4723f);
                        canvas.drawCircle(this.f10306aI.x, this.f10306aI.y, m33899a(20), this.f10321aX);
                    }
                    if (this.f10311aN != null) {
                        this.f10321aX.setColor(-16776961);
                        canvas.drawCircle(m33824e(this.f10311aN.x), m33820f(this.f10311aN.y), m33899a(i2), this.f10321aX);
                    }
                    if (this.f10312aO != null && this.f10299aB) {
                        this.f10321aX.setColor(-16711681);
                        canvas.drawCircle(this.f10312aO.x, this.f10312aO.y, m33899a(30), this.f10321aX);
                    }
                    this.f10321aX.setColor(-65281);
                }
            }
        }
    }

    /* renamed from: a */
    private void m33857a(float[] fArr, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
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
    private boolean m33803n() {
        boolean z = true;
        if (!(this.f10287M == null || this.f10288N)) {
            return true;
        }
        Map<Integer, List<C1490k>> map = this.f10292R;
        if (map == null) {
            return false;
        }
        for (Map.Entry<Integer, List<C1490k>> entry : map.entrySet()) {
            if (entry.getKey().intValue() == this.f10291Q) {
                for (C1490k kVar : entry.getValue()) {
                    if (kVar.f10394d || kVar.f10393c == null) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    /* renamed from: o */
    private boolean m33801o() {
        boolean z = getWidth() > 0 && getHeight() > 0 && this.f10343at > 0 && this.f10344au > 0 && (this.f10287M != null || m33803n());
        if (!this.f10314aQ && z) {
            m33797r();
            this.f10314aQ = true;
            m33830d();
            AbstractC1487h hVar = this.f10316aS;
            if (hVar != null) {
                hVar.mo33752a();
            }
        }
        return z;
    }

    /* renamed from: p */
    private boolean m33799p() {
        boolean n = m33803n();
        if (!this.f10315aR && n) {
            m33797r();
            this.f10315aR = true;
            m33821f();
            AbstractC1487h hVar = this.f10316aS;
            if (hVar != null) {
                hVar.mo33750b();
            }
        }
        return n;
    }

    /* renamed from: q */
    private void m33798q() {
        if (this.f10319aV == null) {
            this.f10319aV = new Paint();
            this.f10319aV.setAntiAlias(true);
            this.f10319aV.setFilterBitmap(true);
            this.f10319aV.setDither(true);
        }
        if ((this.f10320aW == null || this.f10321aX == null) && this.f10293S) {
            this.f10320aW = new Paint();
            this.f10320aW.setTextSize(m33899a(12));
            this.f10320aW.setColor(-65281);
            this.f10320aW.setStyle(Paint.Style.FILL);
            this.f10321aX = new Paint();
            this.f10321aX.setColor(-65281);
            this.f10321aX.setStyle(Paint.Style.STROKE);
            this.f10321aX.setStrokeWidth(m33899a(1));
        }
    }

    /* renamed from: a */
    private synchronized void m33891a(@NonNull Point point) {
        m33860a("initialiseBaseLayer maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        this.f10323aZ = new C1489j(0.0f, new PointF(0.0f, 0.0f));
        m33858a(true, this.f10323aZ);
        this.f10291Q = m33855b(this.f10323aZ.f10390b);
        if (this.f10291Q > 1) {
            this.f10291Q /= 2;
        }
        if (this.f10291Q != 1 || this.f10347ax != null || m33795t() >= point.x || m33794u() >= point.y) {
            m33850b(point);
            for (C1490k kVar : this.f10292R.get(Integer.valueOf(this.f10291Q))) {
                m33885a(new AsyncTaskC1491l(this, this.f10303aF, kVar));
            }
            m33831c(true);
        } else {
            this.f10303aF.recycle();
            this.f10303aF = null;
            m33885a(new AsyncTaskC1482c(this, getContext(), this.f10304aG, this.f10290P, false));
        }
    }

    /* renamed from: c */
    private void m33831c(boolean z) {
        if (!(this.f10303aF == null || this.f10292R == null)) {
            int min = Math.min(this.f10291Q, m33855b(this.f10335al));
            for (Map.Entry<Integer, List<C1490k>> entry : this.f10292R.entrySet()) {
                for (C1490k kVar : entry.getValue()) {
                    if (kVar.f10392b < min || (kVar.f10392b > min && kVar.f10392b != this.f10291Q)) {
                        kVar.f10395e = false;
                        if (kVar.f10393c != null) {
                            kVar.f10393c.recycle();
                            kVar.f10393c = null;
                        }
                    }
                    if (kVar.f10392b == min) {
                        if (m33883a(kVar)) {
                            kVar.f10395e = true;
                            if (!kVar.f10394d && kVar.f10393c == null && z) {
                                m33885a(new AsyncTaskC1491l(this, this.f10303aF, kVar));
                            }
                        } else if (kVar.f10392b != this.f10291Q) {
                            kVar.f10395e = false;
                            if (kVar.f10393c != null) {
                                kVar.f10393c.recycle();
                                kVar.f10393c = null;
                            }
                        }
                    } else if (kVar.f10392b == this.f10291Q) {
                        kVar.f10395e = true;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m33883a(C1490k kVar) {
        return m33839c(0.0f) <= ((float) kVar.f10391a.right) && ((float) kVar.f10391a.left) <= m33839c((float) getWidth()) && m33829d(0.0f) <= ((float) kVar.f10391a.bottom) && ((float) kVar.f10391a.top) <= m33829d((float) getHeight());
    }

    /* renamed from: r */
    private void m33797r() {
        Float f;
        if (getWidth() != 0 && getHeight() != 0 && this.f10343at > 0 && this.f10344au > 0) {
            if (!(this.f10341ar == null || (f = this.f10340aq) == null)) {
                this.f10335al = f.floatValue();
                if (this.f10337an == null) {
                    this.f10337an = new PointF();
                }
                this.f10337an.x = (getWidth() / 2) - (this.f10335al * this.f10341ar.x);
                this.f10337an.y = (getHeight() / 2) - (this.f10335al * this.f10341ar.y);
                this.f10341ar = null;
                this.f10340aq = null;
                m33826d(true);
                m33831c(true);
            }
            m33826d(false);
        }
    }

    /* renamed from: b */
    private int m33855b(float f) {
        int i;
        if (this.f10296V > 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            f *= this.f10296V / ((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f);
        }
        int t = (int) (m33795t() * f);
        int u = (int) (m33794u() * f);
        if (t == 0 || u == 0) {
            return 32;
        }
        int i2 = 1;
        if (m33794u() > u || m33795t() > t) {
            i = Math.round(m33794u() / u);
            int round = Math.round(m33795t() / t);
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
    public void m33858a(boolean z, C1489j jVar) {
        float f;
        float f2;
        if (this.f10297W == 2 && m33840c()) {
            z = false;
        }
        PointF pointF = jVar.f10389a;
        float g = m33817g(jVar.f10390b);
        float t = m33795t() * g;
        float u = m33794u() * g;
        if (this.f10297W == 3 && m33840c()) {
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
        if (this.f10297W == 3 && m33840c()) {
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
        jVar.f10390b = g;
    }

    /* renamed from: d */
    private void m33826d(boolean z) {
        boolean z2;
        if (this.f10337an == null) {
            z2 = true;
            this.f10337an = new PointF(0.0f, 0.0f);
        } else {
            z2 = false;
        }
        if (this.f10323aZ == null) {
            this.f10323aZ = new C1489j(0.0f, new PointF(0.0f, 0.0f));
        }
        this.f10323aZ.f10390b = this.f10335al;
        this.f10323aZ.f10389a.set(this.f10337an);
        m33858a(z, this.f10323aZ);
        this.f10335al = this.f10323aZ.f10390b;
        this.f10337an.set(this.f10323aZ.f10389a);
        if (z2 && this.f10324aa != 4) {
            this.f10337an.set(m33905a(m33795t() / 2, m33794u() / 2, this.f10335al));
        }
    }

    /* renamed from: b */
    private void m33850b(Point point) {
        int i = 1;
        m33860a("initialiseTileMap maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        this.f10292R = new LinkedHashMap();
        int i2 = this.f10291Q;
        int i3 = 1;
        int i4 = 1;
        while (true) {
            int t = m33795t() / i3;
            int u = m33794u() / i4;
            int i5 = t / i2;
            int i6 = u / i2;
            while (true) {
                if (i5 + i3 + i > point.x || (i5 > getWidth() * 1.25d && i2 < this.f10291Q)) {
                    i3++;
                    t = m33795t() / i3;
                    i5 = t / i2;
                    i = 1;
                }
            }
            while (true) {
                if (i6 + i4 + i > point.y || (i6 > getHeight() * 1.25d && i2 < this.f10291Q)) {
                    i4++;
                    u = m33794u() / i4;
                    i6 = u / i2;
                    i = 1;
                }
            }
            ArrayList arrayList = new ArrayList(i3 * i4);
            int i7 = 0;
            while (i7 < i3) {
                int i8 = 0;
                while (i8 < i4) {
                    C1490k kVar = new C1490k();
                    kVar.f10392b = i2;
                    kVar.f10395e = i2 == this.f10291Q;
                    kVar.f10391a = new Rect(i7 * t, i8 * u, i7 == i3 + (-1) ? m33795t() : (i7 + 1) * t, i8 == i4 + (-1) ? m33794u() : (i8 + 1) * u);
                    kVar.f10396f = new Rect(0, 0, 0, 0);
                    kVar.f10397g = new Rect(kVar.f10391a);
                    arrayList.add(kVar);
                    i8++;
                }
                i7++;
            }
            this.f10292R.put(Integer.valueOf(i2), arrayList);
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
    public synchronized void m33861a(ImageRegionDecoder imageRegionDecoder, int i, int i2, int i3) {
        m33860a("onTilesInited sWidth=%d, sHeight=%d, sOrientation=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.f10294T));
        if (this.f10343at > 0 && this.f10344au > 0 && !(this.f10343at == i && this.f10344au == i2)) {
            m33859a(false);
            if (this.f10287M != null) {
                if (!this.f10289O) {
                    this.f10287M.recycle();
                }
                this.f10287M = null;
                if (this.f10316aS != null && this.f10289O) {
                    this.f10316aS.mo33748c();
                }
                this.f10288N = false;
                this.f10289O = false;
            }
        }
        this.f10303aF = imageRegionDecoder;
        this.f10343at = i;
        this.f10344au = i2;
        this.f10345av = i3;
        m33801o();
        if (!m33799p() && this.f10325ab > 0 && this.f10325ab != Integer.MAX_VALUE && this.f10326ac > 0 && this.f10326ac != Integer.MAX_VALUE && getWidth() > 0 && getHeight() > 0) {
            m33891a(new Point(this.f10325ab, this.f10326ac));
        }
        invalidate();
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public synchronized void m33796s() {
        m33860a("onTileLoaded", new Object[0]);
        m33801o();
        m33799p();
        if (m33803n() && this.f10287M != null) {
            if (!this.f10289O) {
                this.f10287M.recycle();
            }
            this.f10287M = null;
            if (this.f10316aS != null && this.f10289O) {
                this.f10316aS.mo33748c();
            }
            this.f10288N = false;
            this.f10289O = false;
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m33894a(Bitmap bitmap) {
        m33860a("onPreviewLoaded", new Object[0]);
        if (this.f10287M == null && !this.f10315aR) {
            if (this.f10348ay != null) {
                this.f10287M = Bitmap.createBitmap(bitmap, this.f10348ay.left, this.f10348ay.top, this.f10348ay.width(), this.f10348ay.height());
            } else {
                this.f10287M = bitmap;
            }
            this.f10288N = true;
            if (m33801o()) {
                invalidate();
                requestLayout();
            }
            return;
        }
        bitmap.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m33893a(Bitmap bitmap, int i, boolean z) {
        m33860a("onImageLoaded", new Object[0]);
        if (this.f10343at > 0 && this.f10344au > 0 && !(this.f10343at == bitmap.getWidth() && this.f10344au == bitmap.getHeight())) {
            m33859a(false);
        }
        if (this.f10287M != null && !this.f10289O) {
            this.f10287M.recycle();
        }
        if (!(this.f10287M == null || !this.f10289O || this.f10316aS == null)) {
            this.f10316aS.mo33748c();
        }
        this.f10288N = false;
        this.f10289O = z;
        this.f10287M = bitmap;
        this.f10343at = bitmap.getWidth();
        this.f10344au = bitmap.getHeight();
        this.f10345av = i;
        boolean o = m33801o();
        boolean p = m33799p();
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
    public int m33895a(android.content.Context r10, java.lang.String r11) {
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
            java.util.List<java.lang.Integer> r11 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f10280z     // Catch: all -> 0x005a, Exception -> 0x005c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch: all -> 0x005a, Exception -> 0x005c
            boolean r11 = r11.contains(r2)     // Catch: all -> 0x005a, Exception -> 0x005c
            if (r11 == 0) goto L_0x003b
            r11 = -1
            if (r10 == r11) goto L_0x003b
            goto L_0x0052
        L_0x003b:
            java.lang.String r11 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f10279y     // Catch: all -> 0x005a, Exception -> 0x005c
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
            java.lang.String r10 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f10279y     // Catch: all -> 0x005a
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
            int r10 = r10.m37904a(r11, r0)     // Catch: Exception -> 0x00c5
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
            java.lang.String r11 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f10279y     // Catch: Exception -> 0x00c5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: Exception -> 0x00c5
            r0.<init>()     // Catch: Exception -> 0x00c5
            java.lang.String r2 = "Unsupported EXIF orientation: "
            r0.append(r2)     // Catch: Exception -> 0x00c5
            r0.append(r10)     // Catch: Exception -> 0x00c5
            java.lang.String r10 = r0.toString()     // Catch: Exception -> 0x00c5
            android.util.Log.w(r11, r10)     // Catch: Exception -> 0x00c5
            goto L_0x00cc
        L_0x00c5:
            java.lang.String r10 = cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.f10279y
            java.lang.String r11 = "Could not get EXIF orientation of image"
            android.util.Log.w(r10, r11)
        L_0x00cc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.m33895a(android.content.Context, java.lang.String):int");
    }

    /* renamed from: a */
    private void m33885a(AsyncTask<Void, Void, ?> asyncTask) {
        asyncTask.executeOnExecutor(this.f10327ad, new Void[0]);
    }

    /* renamed from: a */
    private void m33862a(ImageViewState imageViewState) {
        if (imageViewState != null && f10280z.contains(Integer.valueOf(imageViewState.getOrientation()))) {
            this.f10294T = imageViewState.getOrientation();
            this.f10340aq = Float.valueOf(imageViewState.getScale());
            this.f10341ar = imageViewState.getCenter();
            invalidate();
        }
    }

    public void setMaxTileSize(int i) {
        this.f10325ab = i;
        this.f10326ac = i;
    }

    /* renamed from: a */
    public void m33898a(int i, int i2) {
        this.f10325ab = i;
        this.f10326ac = i2;
    }

    @NonNull
    /* renamed from: a */
    private Point m33892a(Canvas canvas) {
        return new Point(Math.min(canvas.getMaximumBitmapWidth(), this.f10325ab), Math.min(canvas.getMaximumBitmapHeight(), this.f10326ac));
    }

    /* renamed from: t */
    private int m33795t() {
        int requiredRotation = getRequiredRotation();
        if (requiredRotation == 90 || requiredRotation == 270) {
            return this.f10344au;
        }
        return this.f10343at;
    }

    /* renamed from: u */
    private int m33794u() {
        int requiredRotation = getRequiredRotation();
        if (requiredRotation == 90 || requiredRotation == 270) {
            return this.f10343at;
        }
        return this.f10344au;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    /* renamed from: b */
    public void m33847b(Rect rect, Rect rect2) {
        if (getRequiredRotation() == 0) {
            rect2.set(rect);
        } else if (getRequiredRotation() == 90) {
            rect2.set(rect.top, this.f10344au - rect.right, rect.bottom, this.f10344au - rect.left);
        } else if (getRequiredRotation() == 180) {
            rect2.set(this.f10343at - rect.right, this.f10344au - rect.bottom, this.f10343at - rect.left, this.f10344au - rect.top);
        } else {
            rect2.set(this.f10343at - rect.bottom, rect.left, this.f10343at - rect.top, rect.right);
        }
    }

    @AnyThread
    private int getRequiredRotation() {
        int i = this.f10294T;
        return i == -1 ? this.f10345av : i;
    }

    /* renamed from: a */
    private float m33904a(float f, float f2, float f3, float f4) {
        float f5 = f - f2;
        float f6 = f3 - f4;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    /* renamed from: a */
    public void m33908a() {
        m33859a(true);
        this.f10319aV = null;
        this.f10320aW = null;
        this.f10321aX = null;
        this.f10322aY = null;
    }

    /* renamed from: c */
    private float m33839c(float f) {
        PointF pointF = this.f10337an;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f - pointF.x) / this.f10335al;
    }

    /* renamed from: d */
    private float m33829d(float f) {
        PointF pointF = this.f10337an;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f - pointF.y) / this.f10335al;
    }

    /* renamed from: a */
    public void m33887a(Rect rect, Rect rect2) {
        if (this.f10337an != null && this.f10314aQ) {
            rect2.set((int) m33839c(rect.left), (int) m33829d(rect.top), (int) m33839c(rect.right), (int) m33829d(rect.bottom));
            m33847b(rect2, rect2);
            rect2.set(Math.max(0, rect2.left), Math.max(0, rect2.top), Math.min(this.f10343at, rect2.right), Math.min(this.f10344au, rect2.bottom));
            Rect rect3 = this.f10347ax;
            if (rect3 != null) {
                rect2.offset(rect3.left, this.f10347ax.top);
            }
        }
    }

    /* renamed from: a */
    public void m33888a(Rect rect) {
        if (this.f10337an != null && this.f10314aQ) {
            rect.set(0, 0, getWidth(), getHeight());
            m33887a(rect, rect);
        }
    }

    @Nullable
    /* renamed from: a */
    public final PointF m33890a(PointF pointF) {
        return m33902a(pointF.x, pointF.y, new PointF());
    }

    @Nullable
    /* renamed from: a */
    public final PointF m33906a(float f, float f2) {
        return m33902a(f, f2, new PointF());
    }

    @Nullable
    /* renamed from: a */
    public final PointF m33889a(PointF pointF, @NonNull PointF pointF2) {
        return m33902a(pointF.x, pointF.y, pointF2);
    }

    @Nullable
    /* renamed from: a */
    public final PointF m33902a(float f, float f2, @NonNull PointF pointF) {
        if (this.f10337an == null) {
            return null;
        }
        pointF.set(m33839c(f), m33829d(f2));
        return pointF;
    }

    /* renamed from: e */
    private float m33824e(float f) {
        PointF pointF = this.f10337an;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f * this.f10335al) + pointF.x;
    }

    /* renamed from: f */
    private float m33820f(float f) {
        PointF pointF = this.f10337an;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f * this.f10335al) + pointF.y;
    }

    @Nullable
    /* renamed from: b */
    public final PointF m33849b(PointF pointF) {
        return m33853b(pointF.x, pointF.y, new PointF());
    }

    @Nullable
    /* renamed from: b */
    public final PointF m33854b(float f, float f2) {
        return m33853b(f, f2, new PointF());
    }

    @Nullable
    /* renamed from: b */
    public final PointF m33848b(PointF pointF, @NonNull PointF pointF2) {
        return m33853b(pointF.x, pointF.y, pointF2);
    }

    @Nullable
    /* renamed from: b */
    public final PointF m33853b(float f, float f2, @NonNull PointF pointF) {
        if (this.f10337an == null) {
            return null;
        }
        pointF.set(m33824e(f), m33820f(f2));
        return pointF;
    }

    /* renamed from: c */
    private void m33836c(@NonNull Rect rect, @NonNull Rect rect2) {
        rect2.set((int) m33824e(rect.left), (int) m33820f(rect.top), (int) m33824e(rect.right), (int) m33820f(rect.bottom));
    }

    @NonNull
    /* renamed from: a */
    private PointF m33905a(float f, float f2, float f3) {
        int paddingLeft = getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2);
        int paddingTop = getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
        if (this.f10323aZ == null) {
            this.f10323aZ = new C1489j(0.0f, new PointF(0.0f, 0.0f));
        }
        this.f10323aZ.f10390b = f3;
        this.f10323aZ.f10389a.set(paddingLeft - (f * f3), paddingTop - (f2 * f3));
        m33858a(true, this.f10323aZ);
        return this.f10323aZ.f10389a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    /* renamed from: a */
    public PointF m33903a(float f, float f2, float f3, @NonNull PointF pointF) {
        PointF a = m33905a(f, f2, f3);
        pointF.set(((getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2)) - a.x) / f3, ((getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2)) - a.y) / f3);
        return pointF;
    }

    /* renamed from: v */
    private float m33793v() {
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i = this.f10324aa;
        if (i == 2 || i == 4) {
            return Math.max((getWidth() - paddingLeft) / m33795t(), (getHeight() - paddingBottom) / m33794u());
        }
        if (i == 3) {
            float f = this.f10346aw;
            if (f > 0.0f) {
                return f;
            }
        }
        return Math.min((getWidth() - paddingLeft) / m33795t(), (getHeight() - paddingBottom) / m33794u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public float m33817g(float f) {
        return Math.min(this.f10295U, Math.max(m33793v(), f));
    }

    /* renamed from: a */
    private float m33897a(int i, long j, float f, float f2, long j2) {
        switch (i) {
            case 1:
                return m33896a(j, f, f2, j2);
            case 2:
                return m33851b(j, f, f2, j2);
            default:
                throw new IllegalStateException("Unexpected easing type: " + i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    /* renamed from: a */
    public void m33860a(String str, Object... objArr) {
        if (this.f10293S) {
            Log.d(f10279y, String.format(str, objArr));
        }
    }

    /* renamed from: a */
    private int m33899a(int i) {
        return (int) (this.f10286L * i);
    }

    public final void setRegionDecoderClass(@NonNull Class<? extends ImageRegionDecoder> cls) {
        if (cls != null) {
            this.f10305aH = new CompatDecoderFactory(cls);
            return;
        }
        throw new IllegalArgumentException("Decoder class cannot be set to null");
    }

    public final void setRegionDecoderFactory(@NonNull DecoderFactory<? extends ImageRegionDecoder> decoderFactory) {
        if (decoderFactory != null) {
            this.f10305aH = decoderFactory;
            return;
        }
        throw new IllegalArgumentException("Decoder factory cannot be set to null");
    }

    public final void setBitmapDecoderClass(@NonNull Class<? extends ImageDecoder> cls) {
        if (cls != null) {
            this.f10304aG = new CompatDecoderFactory(cls);
            return;
        }
        throw new IllegalArgumentException("Decoder class cannot be set to null");
    }

    public final void setBitmapDecoderFactory(@NonNull DecoderFactory<? extends ImageDecoder> decoderFactory) {
        if (decoderFactory != null) {
            this.f10304aG = decoderFactory;
            return;
        }
        throw new IllegalArgumentException("Decoder factory cannot be set to null");
    }

    /* renamed from: a */
    public final void m33886a(RectF rectF) {
        if (m33840c()) {
            float t = this.f10335al * m33795t();
            float u = this.f10335al * m33794u();
            int i = this.f10297W;
            if (i == 3) {
                rectF.top = Math.max(0.0f, -(this.f10337an.y - (getHeight() / 2)));
                rectF.left = Math.max(0.0f, -(this.f10337an.x - (getWidth() / 2)));
                rectF.bottom = Math.max(0.0f, this.f10337an.y - ((getHeight() / 2) - u));
                rectF.right = Math.max(0.0f, this.f10337an.x - ((getWidth() / 2) - t));
            } else if (i == 2) {
                rectF.top = Math.max(0.0f, -(this.f10337an.y - getHeight()));
                rectF.left = Math.max(0.0f, -(this.f10337an.x - getWidth()));
                rectF.bottom = Math.max(0.0f, this.f10337an.y + u);
                rectF.right = Math.max(0.0f, this.f10337an.x + t);
            } else {
                rectF.top = Math.max(0.0f, -this.f10337an.y);
                rectF.left = Math.max(0.0f, -this.f10337an.x);
                rectF.bottom = Math.max(0.0f, (u + this.f10337an.y) - getHeight());
                rectF.right = Math.max(0.0f, (t + this.f10337an.x) - getWidth());
            }
        }
    }

    public final void setPanLimit(int i) {
        if (f10253C.contains(Integer.valueOf(i))) {
            this.f10297W = i;
            if (m33840c()) {
                m33826d(true);
                invalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid pan limit: " + i);
    }

    public final void setMinimumScaleType(int i) {
        if (f10254D.contains(Integer.valueOf(i))) {
            this.f10324aa = i;
            if (m33840c()) {
                m33826d(true);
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
        return this.f10295U;
    }

    public final void setMaxScale(float f) {
        this.f10295U = f;
    }

    public final float getMinScale() {
        return m33793v();
    }

    public final void setMinScale(float f) {
        this.f10346aw = f;
    }

    public void setMinimumTileDpi(int i) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f10296V = (int) Math.min((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f, i);
        if (m33840c()) {
            m33859a(false);
            invalidate();
        }
    }

    @Nullable
    public final PointF getCenter() {
        return m33906a(getWidth() / 2, getHeight() / 2);
    }

    public final float getScale() {
        return this.f10335al;
    }

    /* renamed from: a */
    public final void m33901a(float f, @Nullable PointF pointF) {
        this.f10313aP = null;
        this.f10340aq = Float.valueOf(f);
        this.f10341ar = pointF;
        this.f10342as = pointF;
        invalidate();
    }

    /* renamed from: b */
    public final void m33856b() {
        this.f10313aP = null;
        this.f10340aq = Float.valueOf(m33817g(0.0f));
        if (m33840c()) {
            this.f10341ar = new PointF(m33795t() / 2, m33794u() / 2);
        } else {
            this.f10341ar = new PointF(0.0f, 0.0f);
        }
        invalidate();
    }

    /* renamed from: c */
    public final boolean m33840c() {
        return this.f10314aQ;
    }

    /* renamed from: e */
    public final boolean m33825e() {
        return this.f10315aR;
    }

    public final int getSWidth() {
        return this.f10343at;
    }

    public final int getSHeight() {
        return this.f10344au;
    }

    public final int getOrientation() {
        return this.f10294T;
    }

    public final void setOrientation(int i) {
        if (f10280z.contains(Integer.valueOf(i))) {
            this.f10294T = i;
            m33859a(false);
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
        if (this.f10337an == null || this.f10343at <= 0 || this.f10344au <= 0) {
            return null;
        }
        return new ImageViewState(getScale(), getCenter(), getOrientation());
    }

    /* renamed from: g */
    public final boolean m33818g() {
        return this.f10330ag;
    }

    public final void setZoomEnabled(boolean z) {
        this.f10330ag = z;
    }

    /* renamed from: h */
    public final boolean m33815h() {
        return this.f10331ah;
    }

    public final void setQuickScaleEnabled(boolean z) {
        this.f10331ah = z;
    }

    /* renamed from: i */
    public final boolean m33813i() {
        return this.f10329af;
    }

    public final void setPanEnabled(boolean z) {
        PointF pointF;
        this.f10329af = z;
        if (!z && (pointF = this.f10337an) != null) {
            pointF.x = (getWidth() / 2) - (this.f10335al * (m33795t() / 2));
            this.f10337an.y = (getHeight() / 2) - (this.f10335al * (m33794u() / 2));
            if (m33840c()) {
                m33831c(true);
                invalidate();
            }
        }
    }

    public final void setTileBackgroundColor(int i) {
        if (Color.alpha(i) == 0) {
            this.f10322aY = null;
        } else {
            this.f10322aY = new Paint();
            this.f10322aY.setStyle(Paint.Style.FILL);
            this.f10322aY.setColor(i);
        }
        invalidate();
    }

    public final void setDoubleTapZoomScale(float f) {
        this.f10332ai = f;
    }

    public final void setDoubleTapZoomDpi(int i) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setDoubleTapZoomScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i);
    }

    public final void setDoubleTapZoomStyle(int i) {
        if (f10251A.contains(Integer.valueOf(i))) {
            this.f10333aj = i;
            return;
        }
        throw new IllegalArgumentException("Invalid zoom style: " + i);
    }

    public final void setDoubleTapZoomDuration(int i) {
        this.f10334ak = Math.max(0, i);
    }

    public void setExecutor(@NonNull Executor executor) {
        if (executor != null) {
            this.f10327ad = executor;
            return;
        }
        throw new NullPointerException("Executor must not be null");
    }

    public void setEagerLoadingEnabled(boolean z) {
        this.f10328ae = z;
    }

    public final void setDebug(boolean z) {
        this.f10293S = z;
    }

    /* renamed from: j */
    public boolean m33811j() {
        return (this.f10290P == null && this.f10287M == null) ? false : true;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f10318aU = onLongClickListener;
    }

    public void setOnImageEventListener(AbstractC1487h hVar) {
        this.f10316aS = hVar;
    }

    public void setOnStateChangedListener(AbstractC1488i iVar) {
        this.f10317aT = iVar;
    }

    /* renamed from: a */
    private void m33900a(float f, PointF pointF, int i) {
        AbstractC1488i iVar = this.f10317aT;
        if (iVar != null) {
            float f2 = this.f10335al;
            if (f2 != f) {
                iVar.mo33746a(f2, i);
            }
        }
        if (this.f10317aT != null && !this.f10337an.equals(pointF)) {
            this.f10317aT.mo33745a(getCenter(), i);
        }
    }

    @Nullable
    /* renamed from: c */
    public C1481b m33838c(PointF pointF) {
        if (!m33840c()) {
            return null;
        }
        return new C1481b(pointF);
    }

    @Nullable
    /* renamed from: a */
    public C1481b m33907a(float f) {
        if (!m33840c()) {
            return null;
        }
        return new C1481b(f);
    }

    @Nullable
    /* renamed from: b */
    public C1481b m33852b(float f, PointF pointF) {
        if (!m33840c()) {
            return null;
        }
        return new C1481b(f, pointF);
    }

    public int getMaxTouchCount() {
        return this.f10300aC;
    }

    /* renamed from: k */
    public boolean m33809k() {
        return this.f10354x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$m */
    /* loaded from: classes.dex */
    public static class AsyncTaskC1492m extends AsyncTask<Void, Void, int[]> {

        /* renamed from: a */
        private final WeakReference<SubsamplingScaleImageViewDragClose> f10402a;

        /* renamed from: b */
        private final WeakReference<Context> f10403b;

        /* renamed from: c */
        private final WeakReference<DecoderFactory<? extends ImageRegionDecoder>> f10404c;

        /* renamed from: d */
        private final Uri f10405d;

        /* renamed from: e */
        private ImageRegionDecoder f10406e;

        /* renamed from: f */
        private Exception f10407f;

        AsyncTaskC1492m(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, Context context, DecoderFactory<? extends ImageRegionDecoder> decoderFactory, Uri uri) {
            this.f10402a = new WeakReference<>(subsamplingScaleImageViewDragClose);
            this.f10403b = new WeakReference<>(context);
            this.f10404c = new WeakReference<>(decoderFactory);
            this.f10405d = uri;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public int[] doInBackground(Void... voidArr) {
            try {
                String uri = this.f10405d.toString();
                Context context = this.f10403b.get();
                DecoderFactory<? extends ImageRegionDecoder> decoderFactory = this.f10404c.get();
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f10402a.get();
                if (context == null || decoderFactory == null || subsamplingScaleImageViewDragClose == null) {
                    return null;
                }
                subsamplingScaleImageViewDragClose.m33860a("TilesInitTask.doInBackground", new Object[0]);
                this.f10406e = (ImageRegionDecoder) decoderFactory.make();
                Point init = this.f10406e.init(context, this.f10405d);
                int i = init.x;
                int i2 = init.y;
                int a = subsamplingScaleImageViewDragClose.m33895a(context, uri);
                if (subsamplingScaleImageViewDragClose.f10347ax != null) {
                    subsamplingScaleImageViewDragClose.f10347ax.left = Math.max(0, subsamplingScaleImageViewDragClose.f10347ax.left);
                    subsamplingScaleImageViewDragClose.f10347ax.top = Math.max(0, subsamplingScaleImageViewDragClose.f10347ax.top);
                    subsamplingScaleImageViewDragClose.f10347ax.right = Math.min(i, subsamplingScaleImageViewDragClose.f10347ax.right);
                    subsamplingScaleImageViewDragClose.f10347ax.bottom = Math.min(i2, subsamplingScaleImageViewDragClose.f10347ax.bottom);
                    i = subsamplingScaleImageViewDragClose.f10347ax.width();
                    i2 = subsamplingScaleImageViewDragClose.f10347ax.height();
                }
                return new int[]{i, i2, a};
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageViewDragClose.f10279y, "Failed to initialise bitmap decoder", e);
                this.f10407f = e;
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(int[] iArr) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f10402a.get();
            if (subsamplingScaleImageViewDragClose != null) {
                ImageRegionDecoder imageRegionDecoder = this.f10406e;
                if (imageRegionDecoder != null && iArr != null && iArr.length == 3) {
                    subsamplingScaleImageViewDragClose.m33861a(imageRegionDecoder, iArr[0], iArr[1], iArr[2]);
                } else if (this.f10407f != null && subsamplingScaleImageViewDragClose.f10316aS != null) {
                    subsamplingScaleImageViewDragClose.f10316aS.mo33749b(this.f10407f);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$l */
    /* loaded from: classes.dex */
    public static class AsyncTaskC1491l extends AsyncTask<Void, Void, Bitmap> {

        /* renamed from: a */
        private final WeakReference<SubsamplingScaleImageViewDragClose> f10398a;

        /* renamed from: b */
        private final WeakReference<ImageRegionDecoder> f10399b;

        /* renamed from: c */
        private final WeakReference<C1490k> f10400c;

        /* renamed from: d */
        private Exception f10401d;

        AsyncTaskC1491l(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageRegionDecoder imageRegionDecoder, C1490k kVar) {
            this.f10398a = new WeakReference<>(subsamplingScaleImageViewDragClose);
            this.f10399b = new WeakReference<>(imageRegionDecoder);
            this.f10400c = new WeakReference<>(kVar);
            kVar.f10394d = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Bitmap doInBackground(Void... voidArr) {
            try {
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f10398a.get();
                ImageRegionDecoder imageRegionDecoder = this.f10399b.get();
                C1490k kVar = this.f10400c.get();
                if (imageRegionDecoder != null && kVar != null && subsamplingScaleImageViewDragClose != null && imageRegionDecoder.isReady() && kVar.f10395e) {
                    subsamplingScaleImageViewDragClose.m33860a("TileLoadTask.doInBackground, tile.sRect=%s, tile.sampleSize=%d", kVar.f10391a, Integer.valueOf(kVar.f10392b));
                    subsamplingScaleImageViewDragClose.f10281G.readLock().lock();
                    try {
                        if (imageRegionDecoder.isReady()) {
                            subsamplingScaleImageViewDragClose.m33847b(kVar.f10391a, kVar.f10397g);
                            if (subsamplingScaleImageViewDragClose.f10347ax != null) {
                                kVar.f10397g.offset(subsamplingScaleImageViewDragClose.f10347ax.left, subsamplingScaleImageViewDragClose.f10347ax.top);
                            }
                            return imageRegionDecoder.decodeRegion(kVar.f10397g, kVar.f10392b);
                        }
                        kVar.f10394d = false;
                        subsamplingScaleImageViewDragClose.f10281G.readLock().unlock();
                        return null;
                    } finally {
                        subsamplingScaleImageViewDragClose.f10281G.readLock().unlock();
                    }
                } else if (kVar == null) {
                    return null;
                } else {
                    kVar.f10394d = false;
                    return null;
                }
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageViewDragClose.f10279y, "Failed to decode tile", e);
                this.f10401d = e;
                return null;
            } catch (OutOfMemoryError e2) {
                Log.e(SubsamplingScaleImageViewDragClose.f10279y, "Failed to decode tile - OutOfMemoryError", e2);
                this.f10401d = new RuntimeException(e2);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Bitmap bitmap) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f10398a.get();
            C1490k kVar = this.f10400c.get();
            if (subsamplingScaleImageViewDragClose != null && kVar != null) {
                if (bitmap != null) {
                    kVar.f10393c = bitmap;
                    kVar.f10394d = false;
                    subsamplingScaleImageViewDragClose.m33796s();
                } else if (this.f10401d != null && subsamplingScaleImageViewDragClose.f10316aS != null) {
                    subsamplingScaleImageViewDragClose.f10316aS.mo33747c(this.f10401d);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$c */
    /* loaded from: classes.dex */
    public static class AsyncTaskC1482c extends AsyncTask<Void, Void, Integer> {

        /* renamed from: a */
        private final WeakReference<SubsamplingScaleImageViewDragClose> f10382a;

        /* renamed from: b */
        private final WeakReference<Context> f10383b;

        /* renamed from: c */
        private final WeakReference<DecoderFactory<? extends ImageDecoder>> f10384c;

        /* renamed from: d */
        private final Uri f10385d;

        /* renamed from: e */
        private final boolean f10386e;

        /* renamed from: f */
        private Bitmap f10387f;

        /* renamed from: g */
        private Exception f10388g;

        AsyncTaskC1482c(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, Context context, DecoderFactory<? extends ImageDecoder> decoderFactory, Uri uri, boolean z) {
            this.f10382a = new WeakReference<>(subsamplingScaleImageViewDragClose);
            this.f10383b = new WeakReference<>(context);
            this.f10384c = new WeakReference<>(decoderFactory);
            this.f10385d = uri;
            this.f10386e = z;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Integer doInBackground(Void... voidArr) {
            try {
                String uri = this.f10385d.toString();
                Context context = this.f10383b.get();
                DecoderFactory<? extends ImageDecoder> decoderFactory = this.f10384c.get();
                SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f10382a.get();
                if (context == null || decoderFactory == null || subsamplingScaleImageViewDragClose == null) {
                    return null;
                }
                subsamplingScaleImageViewDragClose.m33860a("BitmapLoadTask.doInBackground", new Object[0]);
                this.f10387f = ((ImageDecoder) decoderFactory.make()).decode(context, this.f10385d);
                return Integer.valueOf(subsamplingScaleImageViewDragClose.m33895a(context, uri));
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageViewDragClose.f10279y, "Failed to load bitmap", e);
                this.f10388g = e;
                return null;
            } catch (OutOfMemoryError e2) {
                Log.e(SubsamplingScaleImageViewDragClose.f10279y, "Failed to load bitmap - OutOfMemoryError", e2);
                this.f10388g = new RuntimeException(e2);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Integer num) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f10382a.get();
            if (subsamplingScaleImageViewDragClose != null) {
                Bitmap bitmap = this.f10387f;
                if (bitmap == null || num == null) {
                    if (this.f10388g != null && subsamplingScaleImageViewDragClose.f10316aS != null) {
                        if (this.f10386e) {
                            subsamplingScaleImageViewDragClose.f10316aS.mo33751a(this.f10388g);
                        } else {
                            subsamplingScaleImageViewDragClose.f10316aS.mo33749b(this.f10388g);
                        }
                    }
                } else if (this.f10386e) {
                    subsamplingScaleImageViewDragClose.m33894a(bitmap);
                } else {
                    subsamplingScaleImageViewDragClose.m33893a(bitmap, num.intValue(), false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$k */
    /* loaded from: classes.dex */
    public static class C1490k {

        /* renamed from: a */
        private Rect f10391a;

        /* renamed from: b */
        private int f10392b;

        /* renamed from: c */
        private Bitmap f10393c;

        /* renamed from: d */
        private boolean f10394d;

        /* renamed from: e */
        private boolean f10395e;

        /* renamed from: f */
        private Rect f10396f;

        /* renamed from: g */
        private Rect f10397g;

        private C1490k() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$a */
    /* loaded from: classes.dex */
    public static class C1480a {

        /* renamed from: a */
        private float f10359a;

        /* renamed from: b */
        private float f10360b;

        /* renamed from: c */
        private PointF f10361c;

        /* renamed from: d */
        private PointF f10362d;

        /* renamed from: e */
        private PointF f10363e;

        /* renamed from: f */
        private PointF f10364f;

        /* renamed from: g */
        private PointF f10365g;

        /* renamed from: h */
        private long f10366h;

        /* renamed from: i */
        private boolean f10367i;

        /* renamed from: j */
        private int f10368j;

        /* renamed from: k */
        private int f10369k;

        /* renamed from: l */
        private long f10370l;

        /* renamed from: m */
        private AbstractC1486g f10371m;

        private C1480a() {
            this.f10366h = 500L;
            this.f10367i = true;
            this.f10368j = 2;
            this.f10369k = 1;
            this.f10370l = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$j */
    /* loaded from: classes.dex */
    public static class C1489j {

        /* renamed from: a */
        private final PointF f10389a;

        /* renamed from: b */
        private float f10390b;

        private C1489j(float f, PointF pointF) {
            this.f10390b = f;
            this.f10389a = pointF;
        }
    }

    /* renamed from: cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose$b */
    /* loaded from: classes.dex */
    public final class C1481b {

        /* renamed from: b */
        private final float f10373b;

        /* renamed from: c */
        private final PointF f10374c;

        /* renamed from: d */
        private final PointF f10375d;

        /* renamed from: e */
        private long f10376e;

        /* renamed from: f */
        private int f10377f;

        /* renamed from: g */
        private int f10378g;

        /* renamed from: h */
        private boolean f10379h;

        /* renamed from: i */
        private boolean f10380i;

        /* renamed from: j */
        private AbstractC1486g f10381j;

        private C1481b(PointF pointF) {
            this.f10376e = 500L;
            this.f10377f = 2;
            this.f10378g = 1;
            this.f10379h = true;
            this.f10380i = true;
            this.f10373b = SubsamplingScaleImageViewDragClose.this.f10335al;
            this.f10374c = pointF;
            this.f10375d = null;
        }

        private C1481b(float f) {
            this.f10376e = 500L;
            this.f10377f = 2;
            this.f10378g = 1;
            this.f10379h = true;
            this.f10380i = true;
            this.f10373b = f;
            this.f10374c = SubsamplingScaleImageViewDragClose.this.getCenter();
            this.f10375d = null;
        }

        private C1481b(float f, PointF pointF) {
            this.f10376e = 500L;
            this.f10377f = 2;
            this.f10378g = 1;
            this.f10379h = true;
            this.f10380i = true;
            this.f10373b = f;
            this.f10374c = pointF;
            this.f10375d = null;
        }

        private C1481b(float f, PointF pointF, PointF pointF2) {
            this.f10376e = 500L;
            this.f10377f = 2;
            this.f10378g = 1;
            this.f10379h = true;
            this.f10380i = true;
            this.f10373b = f;
            this.f10374c = pointF;
            this.f10375d = pointF2;
        }

        @NonNull
        /* renamed from: a */
        public C1481b m33764a(long j) {
            this.f10376e = j;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1481b m33760a(boolean z) {
            this.f10379h = z;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1481b m33765a(int i) {
            if (SubsamplingScaleImageViewDragClose.f10252B.contains(Integer.valueOf(i))) {
                this.f10377f = i;
                return this;
            }
            throw new IllegalArgumentException("Unknown easing type: " + i);
        }

        @NonNull
        /* renamed from: a */
        public C1481b m33761a(AbstractC1486g gVar) {
            this.f10381j = gVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        /* renamed from: b */
        public C1481b m33758b(boolean z) {
            this.f10380i = z;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        /* renamed from: b */
        public C1481b m33759b(int i) {
            this.f10378g = i;
            return this;
        }

        /* renamed from: a */
        public void m33766a() {
            if (!(SubsamplingScaleImageViewDragClose.this.f10313aP == null || SubsamplingScaleImageViewDragClose.this.f10313aP.f10371m == null)) {
                try {
                    SubsamplingScaleImageViewDragClose.this.f10313aP.f10371m.mo33753c();
                } catch (Exception e) {
                    Log.w(SubsamplingScaleImageViewDragClose.f10279y, "Error thrown by animation listener", e);
                }
            }
            int paddingLeft = SubsamplingScaleImageViewDragClose.this.getPaddingLeft() + (((SubsamplingScaleImageViewDragClose.this.getWidth() - SubsamplingScaleImageViewDragClose.this.getPaddingRight()) - SubsamplingScaleImageViewDragClose.this.getPaddingLeft()) / 2);
            int paddingTop = SubsamplingScaleImageViewDragClose.this.getPaddingTop() + (((SubsamplingScaleImageViewDragClose.this.getHeight() - SubsamplingScaleImageViewDragClose.this.getPaddingBottom()) - SubsamplingScaleImageViewDragClose.this.getPaddingTop()) / 2);
            float g = SubsamplingScaleImageViewDragClose.this.m33817g(this.f10373b);
            PointF a = this.f10380i ? SubsamplingScaleImageViewDragClose.this.m33903a(this.f10374c.x, this.f10374c.y, g, new PointF()) : this.f10374c;
            SubsamplingScaleImageViewDragClose.this.f10313aP = new C1480a();
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10359a = SubsamplingScaleImageViewDragClose.this.f10335al;
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10360b = g;
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10370l = System.currentTimeMillis();
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10363e = a;
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10361c = SubsamplingScaleImageViewDragClose.this.getCenter();
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10362d = a;
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10364f = SubsamplingScaleImageViewDragClose.this.m33849b(a);
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10365g = new PointF(paddingLeft, paddingTop);
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10366h = this.f10376e;
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10367i = this.f10379h;
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10368j = this.f10377f;
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10369k = this.f10378g;
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10370l = System.currentTimeMillis();
            SubsamplingScaleImageViewDragClose.this.f10313aP.f10371m = this.f10381j;
            PointF pointF = this.f10375d;
            if (pointF != null) {
                float f = pointF.x - (SubsamplingScaleImageViewDragClose.this.f10313aP.f10361c.x * g);
                float f2 = this.f10375d.y - (SubsamplingScaleImageViewDragClose.this.f10313aP.f10361c.y * g);
                C1489j jVar = new C1489j(g, new PointF(f, f2));
                SubsamplingScaleImageViewDragClose.this.m33858a(true, jVar);
                SubsamplingScaleImageViewDragClose.this.f10313aP.f10365g = new PointF(this.f10375d.x + (jVar.f10389a.x - f), this.f10375d.y + (jVar.f10389a.y - f2));
            }
            SubsamplingScaleImageViewDragClose.this.invalidate();
        }
    }
}
