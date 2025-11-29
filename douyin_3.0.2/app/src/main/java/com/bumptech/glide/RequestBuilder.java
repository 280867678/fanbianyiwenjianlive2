package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.p134d.AndroidResourceSignature;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.ErrorRequestCoordinator;
import com.bumptech.glide.request.FutureTarget;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.RequestFutureTarget;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.SingleRequest;
import com.bumptech.glide.request.ThumbnailRequestCoordinator;
import com.bumptech.glide.request.p148a.PreloadTarget;
import com.bumptech.glide.request.p148a.Target;
import com.bumptech.glide.request.p148a.ViewTarget;
import com.bumptech.glide.util.C1995k;
import com.bumptech.glide.util.C1996l;
import com.bumptech.glide.util.Executors;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.h */
/* loaded from: classes.dex */
public class RequestBuilder<TranscodeType> extends BaseRequestOptions<RequestBuilder<TranscodeType>> implements ModelTypes<RequestBuilder<TranscodeType>>, Cloneable {

    /* renamed from: a */
    protected static final RequestOptions f11411a = new RequestOptions().mo9553a(DiskCacheStrategy.f11956c).mo9559a(Priority.LOW).mo9478d(true);

    /* renamed from: b */
    private final Context f11412b;

    /* renamed from: c */
    private final RequestManager f11413c;

    /* renamed from: d */
    private final Class<TranscodeType> f11414d;

    /* renamed from: e */
    private final Glide f11415e;

    /* renamed from: f */
    private final GlideContext f11416f;
    @NonNull

    /* renamed from: g */
    private TransitionOptions<?, ? super TranscodeType> f11417g;
    @Nullable

    /* renamed from: h */
    private Object f11418h;
    @Nullable

    /* renamed from: i */
    private List<RequestListener<TranscodeType>> f11419i;
    @Nullable

    /* renamed from: j */
    private RequestBuilder<TranscodeType> f11420j;
    @Nullable

    /* renamed from: k */
    private RequestBuilder<TranscodeType> f11421k;
    @Nullable

    /* renamed from: l */
    private Float f11422l;

    /* renamed from: m */
    private boolean f11423m;

    /* renamed from: n */
    private boolean f11424n;

    /* renamed from: o */
    private boolean f11425o;

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: b */
    public /* synthetic */ BaseRequestOptions mo9517b(@NonNull BaseRequestOptions aVar) {
        return mo9550a((BaseRequestOptions<?>) aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"CheckResult"})
    public RequestBuilder(@NonNull Glide cVar, RequestManager iVar, Class<TranscodeType> cls, Context context) {
        this.f11423m = true;
        this.f11415e = cVar;
        this.f11413c = iVar;
        this.f11414d = cls;
        this.f11412b = context;
        this.f11417g = iVar.m25342b((Class) cls);
        this.f11416f = cVar.m25498f();
        m25359a(iVar.m25333p());
        mo9550a((BaseRequestOptions<?>) iVar.m25332q());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"CheckResult"})
    public RequestBuilder(Class<TranscodeType> cls, RequestBuilder<?> hVar) {
        this(hVar.f11415e, hVar.f11413c, cls, hVar.f11412b);
        this.f11418h = hVar.f11418h;
        this.f11424n = hVar.f11424n;
        mo9550a((BaseRequestOptions<?>) hVar);
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: a */
    private void m25359a(List<RequestListener<Object>> list) {
        for (RequestListener<Object> fVar : list) {
            mo9516b((RequestListener) fVar);
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo9550a(@NonNull BaseRequestOptions<?> aVar) {
        C1995k.m24189a(aVar);
        return (RequestBuilder) super.mo9517b(aVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo9557a(@NonNull TransitionOptions<?, ? super TranscodeType> jVar) {
        this.f11417g = (TransitionOptions) C1995k.m24189a(jVar);
        this.f11423m = false;
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo9549a(@Nullable RequestListener<TranscodeType> fVar) {
        this.f11419i = null;
        return mo9516b((RequestListener) fVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo9516b(@Nullable RequestListener<TranscodeType> fVar) {
        if (fVar != null) {
            if (this.f11419i == null) {
                this.f11419i = new ArrayList();
            }
            this.f11419i.add(fVar);
        }
        return this;
    }

    @NonNull
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo9558a(@Nullable RequestBuilder<TranscodeType> hVar) {
        this.f11421k = hVar;
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo9525b(@Nullable RequestBuilder<TranscodeType> hVar) {
        this.f11420j = hVar;
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo9545a(@Nullable RequestBuilder<TranscodeType>... hVarArr) {
        RequestBuilder<TranscodeType> hVar = null;
        if (hVarArr == null || hVarArr.length == 0) {
            return mo9525b((RequestBuilder) null);
        }
        for (int length = hVarArr.length - 1; length >= 0; length--) {
            RequestBuilder<TranscodeType> hVar2 = hVarArr[length];
            if (hVar2 != null) {
                hVar = hVar == null ? hVar2 : hVar2.mo9525b((RequestBuilder) hVar);
            }
        }
        return mo9525b((RequestBuilder) hVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo9564a(float f) {
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f11422l = Float.valueOf(f);
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo9437a(@Nullable Object obj) {
        return m25350c(obj);
    }

    @NonNull
    /* renamed from: c */
    private RequestBuilder<TranscodeType> m25350c(@Nullable Object obj) {
        this.f11418h = obj;
        this.f11424n = true;
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo9445a(@Nullable Bitmap bitmap) {
        return m25350c(bitmap).mo9550a((BaseRequestOptions<?>) RequestOptions.m24304b(DiskCacheStrategy.f11955b));
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo9444a(@Nullable Drawable drawable) {
        return m25350c((Object) drawable).mo9550a((BaseRequestOptions<?>) RequestOptions.m24304b(DiskCacheStrategy.f11955b));
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo9436a(@Nullable String str) {
        return m25350c(str);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo9443a(@Nullable Uri uri) {
        return m25350c(uri);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo9440a(@Nullable File file) {
        return m25350c(file);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo9438a(@Nullable @DrawableRes @RawRes Integer num) {
        return m25350c(num).mo9550a((BaseRequestOptions<?>) RequestOptions.m24306b(AndroidResourceSignature.m25446a(this.f11412b)));
    }

    @CheckResult
    @Deprecated
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo9435a(@Nullable URL url) {
        return m25350c(url);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo9434a(@Nullable byte[] bArr) {
        RequestBuilder<TranscodeType> c = m25350c(bArr);
        if (!c.m24415w()) {
            c = c.mo9550a((BaseRequestOptions<?>) RequestOptions.m24304b(DiskCacheStrategy.f11955b));
        }
        return !c.m24414x() ? c.mo9550a((BaseRequestOptions<?>) RequestOptions.m24298e(true)) : c;
    }

    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo9476e() {
        RequestBuilder<TranscodeType> hVar = (RequestBuilder) super.clone();
        hVar.f11417g = hVar.f11417g.clone();
        return hVar;
    }

    @NonNull
    /* renamed from: a */
    public <Y extends Target<TranscodeType>> Y m25365a(@NonNull Y y) {
        return (Y) m25363a((RequestBuilder<TranscodeType>) y, (RequestListener) null, Executors.m24211a());
    }

    @NonNull
    /* renamed from: a */
    <Y extends Target<TranscodeType>> Y m25363a(@NonNull Y y, @Nullable RequestListener<TranscodeType> fVar, Executor executor) {
        return (Y) m25364a(y, fVar, this, executor);
    }

    /* renamed from: a */
    private <Y extends Target<TranscodeType>> Y m25364a(@NonNull Y y, @Nullable RequestListener<TranscodeType> fVar, BaseRequestOptions<?> aVar, Executor executor) {
        C1995k.m24189a(y);
        if (this.f11424n) {
            Request b = m25354b(y, fVar, aVar, executor);
            Request a = y.mo24330a();
            if (!b.mo24270a(a) || m25362a(aVar, a)) {
                this.f11413c.m25346a((Target<?>) y);
                y.mo24327a(b);
                this.f11413c.m25345a(y, b);
                return y;
            }
            if (!((Request) C1995k.m24189a(a)).mo24264d()) {
                a.mo24271a();
            }
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    /* renamed from: a */
    private boolean m25362a(BaseRequestOptions<?> aVar, Request dVar) {
        return !aVar.m24442K() && dVar.mo24262e();
    }

    @NonNull
    /* renamed from: a */
    public ViewTarget<ImageView, TranscodeType> m25366a(@NonNull ImageView imageView) {
        RequestBuilder<TranscodeType> hVar;
        C1996l.m24184a();
        C1995k.m24189a(imageView);
        if (!m24419g() && m24420f() && imageView.getScaleType() != null) {
            switch (C17541.f11426a[imageView.getScaleType().ordinal()]) {
                case 1:
                    hVar = clone().mo9458j();
                    break;
                case 2:
                    hVar = clone().mo9451n();
                    break;
                case 3:
                case 4:
                case 5:
                    hVar = clone().mo9454l();
                    break;
                case 6:
                    hVar = clone().mo9451n();
                    break;
            }
            return (ViewTarget) m25364a(this.f11416f.m25438a(imageView, this.f11414d), null, hVar, Executors.m24211a());
        }
        hVar = this;
        return (ViewTarget) m25364a(this.f11416f.m25438a(imageView, this.f11414d), null, hVar, Executors.m24211a());
    }

    @Deprecated
    /* renamed from: a */
    public FutureTarget<TranscodeType> m25367a(int i, int i2) {
        return m25357b(i, i2);
    }

    @NonNull
    /* renamed from: b */
    public FutureTarget<TranscodeType> m25358b() {
        return m25357b(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    /* renamed from: b */
    public FutureTarget<TranscodeType> m25357b(int i, int i2) {
        RequestFutureTarget eVar = new RequestFutureTarget(i, i2);
        return (FutureTarget) m25363a((RequestBuilder<TranscodeType>) eVar, eVar, Executors.m24209b());
    }

    @NonNull
    /* renamed from: c */
    public Target<TranscodeType> m25351c(int i, int i2) {
        return m25365a((RequestBuilder<TranscodeType>) PreloadTarget.m24375a(this.f11413c, i, i2));
    }

    @NonNull
    /* renamed from: c */
    public Target<TranscodeType> m25352c() {
        return m25351c(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @CheckResult
    @Deprecated
    /* renamed from: b */
    public <Y extends Target<File>> Y m25355b(@NonNull Y y) {
        return (Y) mo9486d().m25365a((RequestBuilder<File>) y);
    }

    @CheckResult
    @Deprecated
    /* renamed from: d */
    public FutureTarget<File> m25349d(int i, int i2) {
        return mo9486d().m25357b(i, i2);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    protected RequestBuilder<File> mo9486d() {
        return new RequestBuilder(File.class, this).mo9550a((BaseRequestOptions<?>) f11411a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestBuilder.java */
    /* renamed from: com.bumptech.glide.h$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C17541 {

        /* renamed from: a */
        static final /* synthetic */ int[] f11426a;

        static {
            try {
                f11427b[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11427b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11427b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11427b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11426a = new int[ImageView.ScaleType.values().length];
            try {
                f11426a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11426a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11426a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11426a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11426a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11426a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11426a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11426a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @NonNull
    /* renamed from: b */
    private Priority m25356b(@NonNull Priority priority) {
        switch (priority) {
            case LOW:
                return Priority.NORMAL;
            case NORMAL:
                return Priority.HIGH;
            case HIGH:
            case IMMEDIATE:
                return Priority.IMMEDIATE;
            default:
                throw new IllegalArgumentException("unknown priority: " + m24439N());
        }
    }

    /* renamed from: b */
    private Request m25354b(Target<TranscodeType> pVar, @Nullable RequestListener<TranscodeType> fVar, BaseRequestOptions<?> aVar, Executor executor) {
        return m25361a(new Object(), pVar, fVar, (RequestCoordinator) null, this.f11417g, aVar.m24439N(), aVar.m24438O(), aVar.m24436Q(), aVar, executor);
    }

    /* renamed from: a */
    private Request m25361a(Object obj, Target<TranscodeType> pVar, @Nullable RequestListener<TranscodeType> fVar, @Nullable RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> jVar, Priority priority, int i, int i2, BaseRequestOptions<?> aVar, Executor executor) {
        ErrorRequestCoordinator bVar;
        ErrorRequestCoordinator bVar2;
        if (this.f11421k != null) {
            bVar2 = new ErrorRequestCoordinator(obj, requestCoordinator);
            bVar = bVar2;
        } else {
            bVar = null;
            bVar2 = requestCoordinator;
        }
        Request b = m25353b(obj, pVar, fVar, bVar2, jVar, priority, i, i2, aVar, executor);
        if (bVar == null) {
            return b;
        }
        int i3 = this.f11421k.m24438O();
        int i4 = this.f11421k.m24436Q();
        if (C1996l.m24180a(i, i2) && !this.f11421k.m24437P()) {
            i3 = aVar.m24438O();
            i4 = aVar.m24436Q();
        }
        RequestBuilder<TranscodeType> hVar = this.f11421k;
        bVar.m24350a(b, hVar.m25361a(obj, pVar, fVar, bVar, hVar.f11417g, hVar.m24439N(), i3, i4, this.f11421k, executor));
        return bVar;
    }

    /* renamed from: b */
    private Request m25353b(Object obj, Target<TranscodeType> pVar, RequestListener<TranscodeType> fVar, @Nullable RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> jVar, Priority priority, int i, int i2, BaseRequestOptions<?> aVar, Executor executor) {
        Priority priority2;
        RequestBuilder<TranscodeType> hVar = this.f11420j;
        if (hVar != null) {
            if (!this.f11425o) {
                TransitionOptions<?, ? super TranscodeType> jVar2 = hVar.f11423m ? jVar : hVar.f11417g;
                if (this.f11420j.m24440M()) {
                    priority2 = this.f11420j.m24439N();
                } else {
                    priority2 = m25356b(priority);
                }
                int i3 = this.f11420j.m24438O();
                int i4 = this.f11420j.m24436Q();
                if (C1996l.m24180a(i, i2) && !this.f11420j.m24437P()) {
                    i3 = aVar.m24438O();
                    i4 = aVar.m24436Q();
                }
                ThumbnailRequestCoordinator jVar3 = new ThumbnailRequestCoordinator(obj, requestCoordinator);
                Request a = m25360a(obj, pVar, fVar, aVar, jVar3, jVar, priority, i, i2, executor);
                this.f11425o = true;
                RequestBuilder<TranscodeType> hVar2 = this.f11420j;
                Request a2 = hVar2.m25361a(obj, pVar, fVar, jVar3, jVar2, priority2, i3, i4, hVar2, executor);
                this.f11425o = false;
                jVar3.m24269a(a, a2);
                return jVar3;
            }
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        } else if (this.f11422l == null) {
            return m25360a(obj, pVar, fVar, aVar, requestCoordinator, jVar, priority, i, i2, executor);
        } else {
            ThumbnailRequestCoordinator jVar4 = new ThumbnailRequestCoordinator(obj, requestCoordinator);
            jVar4.m24269a(m25360a(obj, pVar, fVar, aVar, jVar4, jVar, priority, i, i2, executor), m25360a(obj, pVar, fVar, aVar.clone().mo9534b(this.f11422l.floatValue()), jVar4, jVar, m25356b(priority), i, i2, executor));
            return jVar4;
        }
    }

    /* renamed from: a */
    private Request m25360a(Object obj, Target<TranscodeType> pVar, RequestListener<TranscodeType> fVar, BaseRequestOptions<?> aVar, RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> jVar, Priority priority, int i, int i2, Executor executor) {
        Context context = this.f11412b;
        GlideContext eVar = this.f11416f;
        return SingleRequest.m24290a(context, eVar, obj, this.f11418h, this.f11414d, aVar, i, i2, priority, pVar, fVar, this.f11419i, requestCoordinator, eVar.m25435c(), jVar.m25325d(), executor);
    }
}
