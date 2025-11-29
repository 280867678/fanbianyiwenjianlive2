package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.ErrorRequestCoordinator;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.SingleRequest;
import com.bumptech.glide.request.ThumbnailRequestCoordinator;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.target.ViewTarget;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class RequestBuilder<TranscodeType> extends BaseRequestOptions<RequestBuilder<TranscodeType>> implements Cloneable, ModelTypes<RequestBuilder<TranscodeType>> {

    /* renamed from: A */
    public static final RequestOptions f11254A = new RequestOptions().mo14616a(DiskCacheStrategy.f11561c).mo14620a(Priority.LOW).mo14609a(true);

    /* renamed from: B */
    public final Context f11255B;

    /* renamed from: C */
    public final RequestManager f11256C;

    /* renamed from: D */
    public final Class<TranscodeType> f11257D;

    /* renamed from: E */
    public final Glide f11258E;

    /* renamed from: F */
    public final GlideContext f11259F;
    @NonNull

    /* renamed from: G */
    public TransitionOptions<?, ? super TranscodeType> f11260G;
    @Nullable

    /* renamed from: H */
    public Object f11261H;
    @Nullable

    /* renamed from: I */
    public List<RequestListener<TranscodeType>> f11262I;
    @Nullable

    /* renamed from: J */
    public RequestBuilder<TranscodeType> f11263J;
    @Nullable

    /* renamed from: K */
    public RequestBuilder<TranscodeType> f11264K;
    @Nullable

    /* renamed from: L */
    public Float f11265L;

    /* renamed from: M */
    public boolean f11266M = true;

    /* renamed from: N */
    public boolean f11267N;

    /* renamed from: O */
    public boolean f11268O;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.RequestBuilder$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C28151 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f11269a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f11270b = new int[Priority.values().length];

        static {
            try {
                f11270b[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11270b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11270b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11270b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11269a = new int[ImageView.ScaleType.values().length];
            try {
                f11269a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11269a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11269a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11269a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11269a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11269a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11269a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11269a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public RequestBuilder(@NonNull Glide glide, RequestManager requestManager, Class<TranscodeType> cls, Context context) {
        this.f11258E = glide;
        this.f11256C = requestManager;
        this.f11257D = cls;
        this.f11255B = context;
        this.f11260G = requestManager.m33139b(cls);
        this.f11259F = glide.m33199f();
        m33147a(requestManager.m33137f());
        mo14614a((BaseRequestOptions<?>) requestManager.m33136g());
    }

    @NonNull
    /* renamed from: b */
    public final RequestBuilder<TranscodeType> m33144b(@Nullable Object obj) {
        if (m32237x()) {
            return clone().m33144b(obj);
        }
        this.f11261H = obj;
        this.f11267N = true;
        return m32266O();
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: a */
    public final void m33147a(List<RequestListener<Object>> list) {
        for (RequestListener<Object> requestListener : list) {
            mo14613a((RequestListener) requestListener);
        }
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    public RequestBuilder<TranscodeType> clone() {
        RequestBuilder<TranscodeType> requestBuilder = (RequestBuilder) super.clone();
        requestBuilder.f11260G = (TransitionOptions<?, ? super TranscodeType>) requestBuilder.f11260G.clone();
        List<RequestListener<TranscodeType>> list = requestBuilder.f11262I;
        if (list != null) {
            requestBuilder.f11262I = new ArrayList(list);
        }
        RequestBuilder<TranscodeType> requestBuilder2 = requestBuilder.f11263J;
        if (requestBuilder2 != null) {
            requestBuilder.f11263J = requestBuilder2.clone();
        }
        RequestBuilder<TranscodeType> requestBuilder3 = requestBuilder.f11264K;
        if (requestBuilder3 != null) {
            requestBuilder.f11264K = requestBuilder3.clone();
        }
        return requestBuilder;
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo14614a(@NonNull BaseRequestOptions<?> baseRequestOptions) {
        Preconditions.m32081a(baseRequestOptions);
        return (RequestBuilder) super.mo14614a(baseRequestOptions);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo14613a(@Nullable RequestListener<TranscodeType> requestListener) {
        if (m32237x()) {
            return clone().mo14613a((RequestListener) requestListener);
        }
        if (requestListener != null) {
            if (this.f11262I == null) {
                this.f11262I = new ArrayList();
            }
            this.f11262I.add(requestListener);
        }
        return m32266O();
    }

    /* renamed from: b */
    public final <Y extends Target<TranscodeType>> Y m33145b(@NonNull Y y, @Nullable RequestListener<TranscodeType> requestListener, BaseRequestOptions<?> baseRequestOptions, Executor executor) {
        Preconditions.m32081a(y);
        if (this.f11267N) {
            Request a = m33151a(y, requestListener, baseRequestOptions, executor);
            Request c = y.mo32144c();
            if (!a.mo32200a(c) || m33153a(baseRequestOptions, c)) {
                this.f11256C.m33142a((Target<?>) y);
                y.mo32149a(a);
                this.f11256C.m33141a(y, a);
                return y;
            }
            Preconditions.m32081a(c);
            if (!c.isRunning()) {
                c.mo32192e();
            }
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo14611a(@Nullable Object obj) {
        return m33144b(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public RequestBuilder<TranscodeType> mo14610a(@Nullable String str) {
        return m33144b(str);
    }

    @NonNull
    /* renamed from: a */
    public <Y extends Target<TranscodeType>> Y m33152a(@NonNull Y y) {
        return (Y) m33150a((RequestBuilder<TranscodeType>) y, (RequestListener) null, Executors.m32097b());
    }

    @NonNull
    /* renamed from: a */
    public <Y extends Target<TranscodeType>> Y m33150a(@NonNull Y y, @Nullable RequestListener<TranscodeType> requestListener, Executor executor) {
        m33145b(y, requestListener, this, executor);
        return y;
    }

    /* renamed from: a */
    public final boolean m33153a(BaseRequestOptions<?> baseRequestOptions, Request request) {
        return !baseRequestOptions.m32274A() && request.mo32198b();
    }

    @NonNull
    /* renamed from: a */
    public ViewTarget<ImageView, TranscodeType> m33154a(@NonNull ImageView imageView) {
        BaseRequestOptions<?> baseRequestOptions;
        Util.m32061b();
        Preconditions.m32081a(imageView);
        if (!m32269H() && m32271F() && imageView.getScaleType() != null) {
            switch (C28151.f11269a[imageView.getScaleType().ordinal()]) {
                case 1:
                    baseRequestOptions = clone().mo14624K();
                    break;
                case 2:
                    baseRequestOptions = clone().mo14623L();
                    break;
                case 3:
                case 4:
                case 5:
                    baseRequestOptions = clone().mo14622M();
                    break;
                case 6:
                    baseRequestOptions = clone().mo14623L();
                    break;
            }
            ViewTarget<ImageView, TranscodeType> a = this.f11259F.m33193a(imageView, this.f11257D);
            m33145b(a, null, baseRequestOptions, Executors.m32097b());
            return a;
        }
        baseRequestOptions = this;
        ViewTarget<ImageView, TranscodeType> a2 = this.f11259F.m33193a(imageView, this.f11257D);
        m33145b(a2, null, baseRequestOptions, Executors.m32097b());
        return a2;
    }

    @NonNull
    /* renamed from: b */
    public final Priority m33146b(@NonNull Priority priority) {
        int i = C28151.f11270b[priority.ordinal()];
        if (i == 1) {
            return Priority.NORMAL;
        }
        if (i == 2) {
            return Priority.HIGH;
        }
        if (i == 3 || i == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + m32245p());
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.bumptech.glide.request.BaseRequestOptions] */
    /* renamed from: b */
    public final Request m33143b(Object obj, Target<TranscodeType> target, RequestListener<TranscodeType> requestListener, @Nullable RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> transitionOptions, Priority priority, int i, int i2, BaseRequestOptions<?> baseRequestOptions, Executor executor) {
        Priority priority2;
        RequestBuilder<TranscodeType> requestBuilder = this.f11263J;
        if (requestBuilder != null) {
            if (!this.f11268O) {
                TransitionOptions<?, ? super TranscodeType> transitionOptions2 = requestBuilder.f11266M ? transitionOptions : requestBuilder.f11260G;
                if (this.f11263J.m32273D()) {
                    priority2 = this.f11263J.m32245p();
                } else {
                    priority2 = m33146b(priority);
                }
                Priority priority3 = priority2;
                int m = this.f11263J.m32248m();
                int l = this.f11263J.m32249l();
                if (Util.m32059b(i, i2) && !this.f11263J.m32268I()) {
                    m = baseRequestOptions.m32248m();
                    l = baseRequestOptions.m32249l();
                }
                ThumbnailRequestCoordinator thumbnailRequestCoordinator = new ThumbnailRequestCoordinator(obj, requestCoordinator);
                Request a = m33149a(obj, target, requestListener, baseRequestOptions, thumbnailRequestCoordinator, transitionOptions, priority, i, i2, executor);
                this.f11268O = true;
                RequestBuilder<TranscodeType> requestBuilder2 = this.f11263J;
                Request a2 = requestBuilder2.m33148a(obj, target, requestListener, thumbnailRequestCoordinator, transitionOptions2, priority3, m, l, requestBuilder2, executor);
                this.f11268O = false;
                thumbnailRequestCoordinator.m32199a(a, a2);
                return thumbnailRequestCoordinator;
            }
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        } else if (this.f11265L == null) {
            return m33149a(obj, target, requestListener, baseRequestOptions, requestCoordinator, transitionOptions, priority, i, i2, executor);
        } else {
            ThumbnailRequestCoordinator thumbnailRequestCoordinator2 = new ThumbnailRequestCoordinator(obj, requestCoordinator);
            thumbnailRequestCoordinator2.m32199a(m33149a(obj, target, requestListener, baseRequestOptions, thumbnailRequestCoordinator2, transitionOptions, priority, i, i2, executor), m33149a(obj, target, requestListener, baseRequestOptions.clone().mo14621a(this.f11265L.floatValue()), thumbnailRequestCoordinator2, transitionOptions, m33146b(priority), i, i2, executor));
            return thumbnailRequestCoordinator2;
        }
    }

    /* renamed from: a */
    public final Request m33151a(Target<TranscodeType> target, @Nullable RequestListener<TranscodeType> requestListener, BaseRequestOptions<?> baseRequestOptions, Executor executor) {
        return m33148a(new Object(), target, requestListener, (RequestCoordinator) null, this.f11260G, baseRequestOptions.m32245p(), baseRequestOptions.m32248m(), baseRequestOptions.m32249l(), baseRequestOptions, executor);
    }

    /* renamed from: a */
    public final Request m33148a(Object obj, Target<TranscodeType> target, @Nullable RequestListener<TranscodeType> requestListener, @Nullable RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> transitionOptions, Priority priority, int i, int i2, BaseRequestOptions<?> baseRequestOptions, Executor executor) {
        ErrorRequestCoordinator errorRequestCoordinator;
        ErrorRequestCoordinator errorRequestCoordinator2;
        if (this.f11264K != null) {
            errorRequestCoordinator2 = new ErrorRequestCoordinator(obj, requestCoordinator);
            errorRequestCoordinator = errorRequestCoordinator2;
        } else {
            errorRequestCoordinator = null;
            errorRequestCoordinator2 = requestCoordinator;
        }
        Request b = m33143b(obj, target, requestListener, errorRequestCoordinator2, transitionOptions, priority, i, i2, baseRequestOptions, executor);
        if (errorRequestCoordinator == null) {
            return b;
        }
        int m = this.f11264K.m32248m();
        int l = this.f11264K.m32249l();
        if (Util.m32059b(i, i2) && !this.f11264K.m32268I()) {
            m = baseRequestOptions.m32248m();
            l = baseRequestOptions.m32249l();
        }
        RequestBuilder<TranscodeType> requestBuilder = this.f11264K;
        ErrorRequestCoordinator errorRequestCoordinator3 = errorRequestCoordinator;
        errorRequestCoordinator3.m32235a(b, requestBuilder.m33148a(obj, target, requestListener, errorRequestCoordinator3, requestBuilder.f11260G, requestBuilder.m32245p(), m, l, this.f11264K, executor));
        return errorRequestCoordinator3;
    }

    /* renamed from: a */
    public final Request m33149a(Object obj, Target<TranscodeType> target, RequestListener<TranscodeType> requestListener, BaseRequestOptions<?> baseRequestOptions, RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> transitionOptions, Priority priority, int i, int i2, Executor executor) {
        Context context = this.f11255B;
        GlideContext glideContext = this.f11259F;
        return SingleRequest.m32219a(context, glideContext, obj, this.f11261H, this.f11257D, baseRequestOptions, i, i2, priority, target, requestListener, this.f11262I, requestCoordinator, glideContext.m33189d(), transitionOptions.m33131a(), executor);
    }
}
