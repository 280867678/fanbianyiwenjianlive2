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
import com.bumptech.glide.p141d.AndroidResourceSignature;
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
import com.bumptech.glide.request.p155a.PreloadTarget;
import com.bumptech.glide.request.p155a.Target;
import com.bumptech.glide.request.p155a.ViewTarget;
import com.bumptech.glide.util.C2280k;
import com.bumptech.glide.util.C2281l;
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
    protected static final RequestOptions f13155a = new RequestOptions().mo11933a(DiskCacheStrategy.f13700c).mo11939a(Priority.LOW).mo11858d(true);

    /* renamed from: b */
    private final Context f13156b;

    /* renamed from: c */
    private final RequestManager f13157c;

    /* renamed from: d */
    private final Class<TranscodeType> f13158d;

    /* renamed from: e */
    private final Glide f13159e;

    /* renamed from: f */
    private final GlideContext f13160f;
    @NonNull

    /* renamed from: g */
    private TransitionOptions<?, ? super TranscodeType> f13161g;
    @Nullable

    /* renamed from: h */
    private Object f13162h;
    @Nullable

    /* renamed from: i */
    private List<RequestListener<TranscodeType>> f13163i;
    @Nullable

    /* renamed from: j */
    private RequestBuilder<TranscodeType> f13164j;
    @Nullable

    /* renamed from: k */
    private RequestBuilder<TranscodeType> f13165k;
    @Nullable

    /* renamed from: l */
    private Float f13166l;

    /* renamed from: m */
    private boolean f13167m;

    /* renamed from: n */
    private boolean f13168n;

    /* renamed from: o */
    private boolean f13169o;

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: b */
    public /* synthetic */ BaseRequestOptions mo11897b(@NonNull BaseRequestOptions aVar) {
        return mo11930a((BaseRequestOptions<?>) aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"CheckResult"})
    public RequestBuilder(@NonNull Glide cVar, RequestManager iVar, Class<TranscodeType> cls, Context context) {
        this.f13167m = true;
        this.f13159e = cVar;
        this.f13157c = iVar;
        this.f13158d = cls;
        this.f13156b = context;
        this.f13161g = iVar.m28475b((Class) cls);
        this.f13160f = cVar.m28631f();
        m28492a(iVar.m28466p());
        mo11930a((BaseRequestOptions<?>) iVar.m28465q());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"CheckResult"})
    public RequestBuilder(Class<TranscodeType> cls, RequestBuilder<?> hVar) {
        this(hVar.f13159e, hVar.f13157c, cls, hVar.f13156b);
        this.f13162h = hVar.f13162h;
        this.f13168n = hVar.f13168n;
        mo11930a((BaseRequestOptions<?>) hVar);
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: a */
    private void m28492a(List<RequestListener<Object>> list) {
        for (RequestListener<Object> fVar : list) {
            mo11896b((RequestListener) fVar);
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo11930a(@NonNull BaseRequestOptions<?> aVar) {
        C2280k.m27322a(aVar);
        return (RequestBuilder) super.mo11897b(aVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo11937a(@NonNull TransitionOptions<?, ? super TranscodeType> jVar) {
        this.f13161g = (TransitionOptions) C2280k.m27322a(jVar);
        this.f13167m = false;
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo11929a(@Nullable RequestListener<TranscodeType> fVar) {
        this.f13163i = null;
        return mo11896b((RequestListener) fVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo11896b(@Nullable RequestListener<TranscodeType> fVar) {
        if (fVar != null) {
            if (this.f13163i == null) {
                this.f13163i = new ArrayList();
            }
            this.f13163i.add(fVar);
        }
        return this;
    }

    @NonNull
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo11938a(@Nullable RequestBuilder<TranscodeType> hVar) {
        this.f13165k = hVar;
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo11905b(@Nullable RequestBuilder<TranscodeType> hVar) {
        this.f13164j = hVar;
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo11925a(@Nullable RequestBuilder<TranscodeType>... hVarArr) {
        RequestBuilder<TranscodeType> hVar = null;
        if (hVarArr == null || hVarArr.length == 0) {
            return mo11905b((RequestBuilder) null);
        }
        for (int length = hVarArr.length - 1; length >= 0; length--) {
            RequestBuilder<TranscodeType> hVar2 = hVarArr[length];
            if (hVar2 != null) {
                hVar = hVar == null ? hVar2 : hVar2.mo11905b((RequestBuilder) hVar);
            }
        }
        return mo11905b((RequestBuilder) hVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo11944a(float f) {
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f13166l = Float.valueOf(f);
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo11817a(@Nullable Object obj) {
        return m28483c(obj);
    }

    @NonNull
    /* renamed from: c */
    private RequestBuilder<TranscodeType> m28483c(@Nullable Object obj) {
        this.f13162h = obj;
        this.f13168n = true;
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo11825a(@Nullable Bitmap bitmap) {
        return m28483c(bitmap).mo11930a((BaseRequestOptions<?>) RequestOptions.m27437b(DiskCacheStrategy.f13699b));
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo11824a(@Nullable Drawable drawable) {
        return m28483c((Object) drawable).mo11930a((BaseRequestOptions<?>) RequestOptions.m27437b(DiskCacheStrategy.f13699b));
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo11816a(@Nullable String str) {
        return m28483c(str);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo11823a(@Nullable Uri uri) {
        return m28483c(uri);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo11820a(@Nullable File file) {
        return m28483c(file);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo11818a(@Nullable @DrawableRes @RawRes Integer num) {
        return m28483c(num).mo11930a((BaseRequestOptions<?>) RequestOptions.m27439b(AndroidResourceSignature.m28579a(this.f13156b)));
    }

    @CheckResult
    @Deprecated
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo11815a(@Nullable URL url) {
        return m28483c(url);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public RequestBuilder<TranscodeType> mo11814a(@Nullable byte[] bArr) {
        RequestBuilder<TranscodeType> c = m28483c(bArr);
        if (!c.m27548w()) {
            c = c.mo11930a((BaseRequestOptions<?>) RequestOptions.m27437b(DiskCacheStrategy.f13699b));
        }
        return !c.m27547x() ? c.mo11930a((BaseRequestOptions<?>) RequestOptions.m27431e(true)) : c;
    }

    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo11856e() {
        RequestBuilder<TranscodeType> hVar = (RequestBuilder) super.clone();
        hVar.f13161g = hVar.f13161g.clone();
        return hVar;
    }

    @NonNull
    /* renamed from: a */
    public <Y extends Target<TranscodeType>> Y m28498a(@NonNull Y y) {
        return (Y) m28496a((RequestBuilder<TranscodeType>) y, (RequestListener) null, Executors.m27344a());
    }

    @NonNull
    /* renamed from: a */
    <Y extends Target<TranscodeType>> Y m28496a(@NonNull Y y, @Nullable RequestListener<TranscodeType> fVar, Executor executor) {
        return (Y) m28497a(y, fVar, this, executor);
    }

    /* renamed from: a */
    private <Y extends Target<TranscodeType>> Y m28497a(@NonNull Y y, @Nullable RequestListener<TranscodeType> fVar, BaseRequestOptions<?> aVar, Executor executor) {
        C2280k.m27322a(y);
        if (this.f13168n) {
            Request b = m28487b(y, fVar, aVar, executor);
            Request a = y.mo27463a();
            if (!b.mo27403a(a) || m28495a(aVar, a)) {
                this.f13157c.m28479a((Target<?>) y);
                y.mo27460a(b);
                this.f13157c.m28478a(y, b);
                return y;
            }
            if (!((Request) C2280k.m27322a(a)).mo27397d()) {
                a.mo27404a();
            }
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    /* renamed from: a */
    private boolean m28495a(BaseRequestOptions<?> aVar, Request dVar) {
        return !aVar.m27575K() && dVar.mo27395e();
    }

    @NonNull
    /* renamed from: a */
    public ViewTarget<ImageView, TranscodeType> m28499a(@NonNull ImageView imageView) {
        RequestBuilder<TranscodeType> hVar;
        C2281l.m27317a();
        C2280k.m27322a(imageView);
        if (!m27552g() && m27553f() && imageView.getScaleType() != null) {
            switch (C20381.f13170a[imageView.getScaleType().ordinal()]) {
                case 1:
                    hVar = clone().mo11838j();
                    break;
                case 2:
                    hVar = clone().mo11831n();
                    break;
                case 3:
                case 4:
                case 5:
                    hVar = clone().mo11834l();
                    break;
                case 6:
                    hVar = clone().mo11831n();
                    break;
            }
            return (ViewTarget) m28497a(this.f13160f.m28571a(imageView, this.f13158d), null, hVar, Executors.m27344a());
        }
        hVar = this;
        return (ViewTarget) m28497a(this.f13160f.m28571a(imageView, this.f13158d), null, hVar, Executors.m27344a());
    }

    @Deprecated
    /* renamed from: a */
    public FutureTarget<TranscodeType> m28500a(int i, int i2) {
        return m28490b(i, i2);
    }

    @NonNull
    /* renamed from: b */
    public FutureTarget<TranscodeType> m28491b() {
        return m28490b(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    /* renamed from: b */
    public FutureTarget<TranscodeType> m28490b(int i, int i2) {
        RequestFutureTarget eVar = new RequestFutureTarget(i, i2);
        return (FutureTarget) m28496a((RequestBuilder<TranscodeType>) eVar, eVar, Executors.m27342b());
    }

    @NonNull
    /* renamed from: c */
    public Target<TranscodeType> m28484c(int i, int i2) {
        return m28498a((RequestBuilder<TranscodeType>) PreloadTarget.m27508a(this.f13157c, i, i2));
    }

    @NonNull
    /* renamed from: c */
    public Target<TranscodeType> m28485c() {
        return m28484c(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @CheckResult
    @Deprecated
    /* renamed from: b */
    public <Y extends Target<File>> Y m28488b(@NonNull Y y) {
        return (Y) mo11866d().m28498a((RequestBuilder<File>) y);
    }

    @CheckResult
    @Deprecated
    /* renamed from: d */
    public FutureTarget<File> m28482d(int i, int i2) {
        return mo11866d().m28490b(i, i2);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    protected RequestBuilder<File> mo11866d() {
        return new RequestBuilder(File.class, this).mo11930a((BaseRequestOptions<?>) f13155a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestBuilder.java */
    /* renamed from: com.bumptech.glide.h$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C20381 {

        /* renamed from: a */
        static final /* synthetic */ int[] f13170a;

        static {
            try {
                f13171b[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13171b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13171b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13171b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f13170a = new int[ImageView.ScaleType.values().length];
            try {
                f13170a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13170a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13170a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13170a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13170a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13170a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13170a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13170a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @NonNull
    /* renamed from: b */
    private Priority m28489b(@NonNull Priority priority) {
        switch (priority) {
            case LOW:
                return Priority.NORMAL;
            case NORMAL:
                return Priority.HIGH;
            case HIGH:
            case IMMEDIATE:
                return Priority.IMMEDIATE;
            default:
                throw new IllegalArgumentException("unknown priority: " + m27572N());
        }
    }

    /* renamed from: b */
    private Request m28487b(Target<TranscodeType> pVar, @Nullable RequestListener<TranscodeType> fVar, BaseRequestOptions<?> aVar, Executor executor) {
        return m28494a(new Object(), pVar, fVar, (RequestCoordinator) null, this.f13161g, aVar.m27572N(), aVar.m27571O(), aVar.m27569Q(), aVar, executor);
    }

    /* renamed from: a */
    private Request m28494a(Object obj, Target<TranscodeType> pVar, @Nullable RequestListener<TranscodeType> fVar, @Nullable RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> jVar, Priority priority, int i, int i2, BaseRequestOptions<?> aVar, Executor executor) {
        ErrorRequestCoordinator bVar;
        ErrorRequestCoordinator bVar2;
        if (this.f13165k != null) {
            bVar2 = new ErrorRequestCoordinator(obj, requestCoordinator);
            bVar = bVar2;
        } else {
            bVar = null;
            bVar2 = requestCoordinator;
        }
        Request b = m28486b(obj, pVar, fVar, bVar2, jVar, priority, i, i2, aVar, executor);
        if (bVar == null) {
            return b;
        }
        int i3 = this.f13165k.m27571O();
        int i4 = this.f13165k.m27569Q();
        if (C2281l.m27313a(i, i2) && !this.f13165k.m27570P()) {
            i3 = aVar.m27571O();
            i4 = aVar.m27569Q();
        }
        RequestBuilder<TranscodeType> hVar = this.f13165k;
        bVar.m27483a(b, hVar.m28494a(obj, pVar, fVar, bVar, hVar.f13161g, hVar.m27572N(), i3, i4, this.f13165k, executor));
        return bVar;
    }

    /* renamed from: b */
    private Request m28486b(Object obj, Target<TranscodeType> pVar, RequestListener<TranscodeType> fVar, @Nullable RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> jVar, Priority priority, int i, int i2, BaseRequestOptions<?> aVar, Executor executor) {
        Priority priority2;
        RequestBuilder<TranscodeType> hVar = this.f13164j;
        if (hVar != null) {
            if (!this.f13169o) {
                TransitionOptions<?, ? super TranscodeType> jVar2 = hVar.f13167m ? jVar : hVar.f13161g;
                if (this.f13164j.m27573M()) {
                    priority2 = this.f13164j.m27572N();
                } else {
                    priority2 = m28489b(priority);
                }
                int i3 = this.f13164j.m27571O();
                int i4 = this.f13164j.m27569Q();
                if (C2281l.m27313a(i, i2) && !this.f13164j.m27570P()) {
                    i3 = aVar.m27571O();
                    i4 = aVar.m27569Q();
                }
                ThumbnailRequestCoordinator jVar3 = new ThumbnailRequestCoordinator(obj, requestCoordinator);
                Request a = m28493a(obj, pVar, fVar, aVar, jVar3, jVar, priority, i, i2, executor);
                this.f13169o = true;
                RequestBuilder<TranscodeType> hVar2 = this.f13164j;
                Request a2 = hVar2.m28494a(obj, pVar, fVar, jVar3, jVar2, priority2, i3, i4, hVar2, executor);
                this.f13169o = false;
                jVar3.m27402a(a, a2);
                return jVar3;
            }
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        } else if (this.f13166l == null) {
            return m28493a(obj, pVar, fVar, aVar, requestCoordinator, jVar, priority, i, i2, executor);
        } else {
            ThumbnailRequestCoordinator jVar4 = new ThumbnailRequestCoordinator(obj, requestCoordinator);
            jVar4.m27402a(m28493a(obj, pVar, fVar, aVar, jVar4, jVar, priority, i, i2, executor), m28493a(obj, pVar, fVar, aVar.clone().mo11914b(this.f13166l.floatValue()), jVar4, jVar, m28489b(priority), i, i2, executor));
            return jVar4;
        }
    }

    /* renamed from: a */
    private Request m28493a(Object obj, Target<TranscodeType> pVar, RequestListener<TranscodeType> fVar, BaseRequestOptions<?> aVar, RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> jVar, Priority priority, int i, int i2, Executor executor) {
        Context context = this.f13156b;
        GlideContext eVar = this.f13160f;
        return SingleRequest.m27423a(context, eVar, obj, this.f13162h, this.f13158d, aVar, i, i2, priority, pVar, fVar, this.f13163i, requestCoordinator, eVar.m28568c(), jVar.m28458d(), executor);
    }
}
