package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.load.p245b.DiskCacheStrategy;
import com.bumptech.glide.p237e.AbstractC2707d;
import com.bumptech.glide.p237e.BaseRequestOptions;
import com.bumptech.glide.p237e.ErrorRequestCoordinator;
import com.bumptech.glide.p237e.FutureTarget;
import com.bumptech.glide.p237e.RequestCoordinator;
import com.bumptech.glide.p237e.RequestFutureTarget;
import com.bumptech.glide.p237e.RequestListener;
import com.bumptech.glide.p237e.RequestOptions;
import com.bumptech.glide.p237e.SingleRequest;
import com.bumptech.glide.p237e.ThumbnailRequestCoordinator;
import com.bumptech.glide.p237e.p238a.Target;
import com.bumptech.glide.p237e.p238a.ViewTarget;
import com.bumptech.glide.p240f.ApplicationVersionSignature;
import com.bumptech.glide.p241g.C2725j;
import com.bumptech.glide.p241g.C2726k;
import com.bumptech.glide.p241g.Executors;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.i */
/* loaded from: classes.dex */
public class RequestBuilder<TranscodeType> extends BaseRequestOptions<RequestBuilder<TranscodeType>> implements Cloneable {

    /* renamed from: a */
    protected static final RequestOptions f13674a = new RequestOptions().m11402a(DiskCacheStrategy.f13962c).m11403a(Priority.LOW).m11387b(true);

    /* renamed from: b */
    private final Context f13675b;

    /* renamed from: c */
    private final RequestManager f13676c;

    /* renamed from: d */
    private final Class<TranscodeType> f13677d;

    /* renamed from: e */
    private final Glide f13678e;

    /* renamed from: f */
    private final GlideContext f13679f;

    /* renamed from: g */
    private TransitionOptions<?, ? super TranscodeType> f13680g;

    /* renamed from: h */
    private Object f13681h;

    /* renamed from: i */
    private List<RequestListener<TranscodeType>> f13682i;

    /* renamed from: j */
    private RequestBuilder<TranscodeType> f13683j;

    /* renamed from: k */
    private RequestBuilder<TranscodeType> f13684k;

    /* renamed from: l */
    private Float f13685l;

    /* renamed from: m */
    private boolean f13686m = true;

    /* renamed from: n */
    private boolean f13687n;

    /* renamed from: o */
    private boolean f13688o;

    @Override // com.bumptech.glide.p237e.BaseRequestOptions
    /* renamed from: b */
    public /* synthetic */ BaseRequestOptions mo11147b(BaseRequestOptions aVar) {
        return m11161a((BaseRequestOptions<?>) aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"CheckResult"})
    public RequestBuilder(Glide cVar, RequestManager jVar, Class<TranscodeType> cls, Context context) {
        this.f13678e = cVar;
        this.f13676c = jVar;
        this.f13677d = cls;
        this.f13675b = context;
        this.f13680g = jVar.m11129b(cls);
        this.f13679f = cVar.m11464e();
        m11153a(jVar.m11123j());
        m11161a((BaseRequestOptions<?>) jVar.m11122k());
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: a */
    private void m11153a(List<RequestListener<Object>> list) {
        for (RequestListener<Object> gVar : list) {
            m11146b((RequestListener) gVar);
        }
    }

    /* renamed from: a */
    public RequestBuilder<TranscodeType> m11161a(BaseRequestOptions<?> aVar) {
        C2725j.m11214a(aVar);
        return (RequestBuilder) super.mo11147b(aVar);
    }

    /* renamed from: a */
    public RequestBuilder<TranscodeType> m11158a(TransitionOptions<?, ? super TranscodeType> kVar) {
        this.f13680g = (TransitionOptions) C2725j.m11214a(kVar);
        this.f13686m = false;
        return this;
    }

    /* renamed from: a */
    public RequestBuilder<TranscodeType> m11159a(RequestListener<TranscodeType> gVar) {
        this.f13682i = null;
        return m11146b((RequestListener) gVar);
    }

    /* renamed from: b */
    public RequestBuilder<TranscodeType> m11146b(RequestListener<TranscodeType> gVar) {
        if (gVar != null) {
            if (this.f13682i == null) {
                this.f13682i = new ArrayList();
            }
            this.f13682i.add(gVar);
        }
        return this;
    }

    /* renamed from: a */
    public RequestBuilder<TranscodeType> m11155a(Object obj) {
        return m11144b(obj);
    }

    /* renamed from: b */
    private RequestBuilder<TranscodeType> m11144b(Object obj) {
        this.f13681h = obj;
        this.f13687n = true;
        return this;
    }

    /* renamed from: a */
    public RequestBuilder<TranscodeType> m11154a(String str) {
        return m11144b(str);
    }

    /* renamed from: a */
    public RequestBuilder<TranscodeType> m11168a(Uri uri) {
        return m11144b(uri);
    }

    /* renamed from: a */
    public RequestBuilder<TranscodeType> m11157a(File file) {
        return m11144b(file);
    }

    /* renamed from: a */
    public RequestBuilder<TranscodeType> m11156a(Integer num) {
        return m11144b(num).m11161a((BaseRequestOptions<?>) RequestOptions.m11313b(ApplicationVersionSignature.m11265a(this.f13675b)));
    }

    /* renamed from: a */
    public RequestBuilder<TranscodeType> m11152a(byte[] bArr) {
        RequestBuilder<TranscodeType> b = m11144b(bArr);
        if (!b.m11372n()) {
            b = b.m11161a((BaseRequestOptions<?>) RequestOptions.m11314b(DiskCacheStrategy.f13961b));
        }
        return !b.m11371o() ? b.m11161a((BaseRequestOptions<?>) RequestOptions.m11311c(true)) : b;
    }

    /* renamed from: a */
    public RequestBuilder<TranscodeType> clone() {
        RequestBuilder<TranscodeType> iVar = (RequestBuilder) super.clone();
        iVar.f13680g = iVar.f13680g.clone();
        return iVar;
    }

    /* renamed from: a */
    public <Y extends Target<TranscodeType>> Y m11166a(Y y) {
        return (Y) m11162a((RequestBuilder<TranscodeType>) y, (RequestListener) null, Executors.m11228a());
    }

    /* renamed from: a */
    <Y extends Target<TranscodeType>> Y m11162a(Y y, RequestListener<TranscodeType> gVar, Executor executor) {
        return (Y) m11164a(y, gVar, this, executor);
    }

    /* renamed from: a */
    private <Y extends Target<TranscodeType>> Y m11164a(Y y, RequestListener<TranscodeType> gVar, BaseRequestOptions<?> aVar, Executor executor) {
        C2725j.m11214a(y);
        if (this.f13687n) {
            AbstractC2707d b = m11149b(y, gVar, aVar, executor);
            AbstractC2707d a = y.mo11323a();
            if (!b.mo11284a(a) || m11160a(aVar, a)) {
                this.f13676c.m11139a((Target<?>) y);
                y.mo11320a(b);
                this.f13676c.m11138a(y, b);
                return y;
            }
            b.mo11271h();
            if (!((AbstractC2707d) C2725j.m11214a(a)).mo11280c()) {
                a.mo11285a();
            }
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    /* renamed from: a */
    private boolean m11160a(BaseRequestOptions<?> aVar, AbstractC2707d dVar) {
        return !aVar.m11420B() && dVar.mo11278d();
    }

    /* renamed from: a */
    public ViewTarget<ImageView, TranscodeType> m11167a(ImageView imageView) {
        RequestBuilder<TranscodeType> iVar;
        C2726k.m11209a();
        C2725j.m11214a(imageView);
        if (!m11381e() && m11383d() && imageView.getScaleType() != null) {
            switch (C27331.f13689a[imageView.getScaleType().ordinal()]) {
                case 1:
                    iVar = clone().m11380f();
                    break;
                case 2:
                    iVar = clone().m11376j();
                    break;
                case 3:
                case 4:
                case 5:
                    iVar = clone().m11378h();
                    break;
                case 6:
                    iVar = clone().m11376j();
                    break;
            }
            return (ViewTarget) m11164a(this.f13679f.m11429a(imageView, this.f13677d), null, iVar, Executors.m11228a());
        }
        iVar = this;
        return (ViewTarget) m11164a(this.f13679f.m11429a(imageView, this.f13677d), null, iVar, Executors.m11228a());
    }

    @Deprecated
    /* renamed from: a */
    public FutureTarget<TranscodeType> m11169a(int i, int i2) {
        return m11150b(i, i2);
    }

    /* renamed from: b */
    public FutureTarget<TranscodeType> m11151b() {
        return m11150b(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* renamed from: b */
    public FutureTarget<TranscodeType> m11150b(int i, int i2) {
        RequestFutureTarget fVar = new RequestFutureTarget(i, i2);
        return (FutureTarget) m11162a((RequestBuilder<TranscodeType>) fVar, fVar, Executors.m11227b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestBuilder.java */
    /* renamed from: com.bumptech.glide.i$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C27331 {

        /* renamed from: a */
        static final /* synthetic */ int[] f13689a;

        static {
            try {
                f13690b[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13690b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13690b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13690b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f13689a = new int[ImageView.ScaleType.values().length];
            try {
                f13689a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13689a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13689a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13689a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13689a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13689a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13689a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13689a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: b */
    private Priority m11145b(Priority gVar) {
        switch (gVar) {
            case LOW:
                return Priority.NORMAL;
            case NORMAL:
                return Priority.HIGH;
            case HIGH:
            case IMMEDIATE:
                return Priority.IMMEDIATE;
            default:
                throw new IllegalArgumentException("unknown priority: " + m11417E());
        }
    }

    /* renamed from: b */
    private AbstractC2707d m11149b(Target<TranscodeType> hVar, RequestListener<TranscodeType> gVar, BaseRequestOptions<?> aVar, Executor executor) {
        return m11163a(hVar, gVar, (RequestCoordinator) null, this.f13680g, aVar.m11417E(), aVar.m11416F(), aVar.m11414H(), aVar, executor);
    }

    /* renamed from: a */
    private AbstractC2707d m11163a(Target<TranscodeType> hVar, RequestListener<TranscodeType> gVar, RequestCoordinator eVar, TransitionOptions<?, ? super TranscodeType> kVar, Priority gVar2, int i, int i2, BaseRequestOptions<?> aVar, Executor executor) {
        ErrorRequestCoordinator bVar;
        ErrorRequestCoordinator bVar2;
        if (this.f13684k != null) {
            bVar2 = new ErrorRequestCoordinator(eVar);
            bVar = bVar2;
        } else {
            bVar = null;
            bVar2 = eVar;
        }
        AbstractC2707d b = m11148b(hVar, gVar, bVar2, kVar, gVar2, i, i2, aVar, executor);
        if (bVar == null) {
            return b;
        }
        int i3 = this.f13684k.m11416F();
        int i4 = this.f13684k.m11414H();
        if (C2726k.m11205a(i, i2) && !this.f13684k.m11415G()) {
            i3 = aVar.m11416F();
            i4 = aVar.m11414H();
        }
        RequestBuilder<TranscodeType> iVar = this.f13684k;
        bVar.m11338a(b, iVar.m11163a(hVar, gVar, bVar, iVar.f13680g, iVar.m11417E(), i3, i4, this.f13684k, executor));
        return bVar;
    }

    /* renamed from: b */
    private AbstractC2707d m11148b(Target<TranscodeType> hVar, RequestListener<TranscodeType> gVar, RequestCoordinator eVar, TransitionOptions<?, ? super TranscodeType> kVar, Priority gVar2, int i, int i2, BaseRequestOptions<?> aVar, Executor executor) {
        Priority gVar3;
        RequestBuilder<TranscodeType> iVar = this.f13683j;
        if (iVar != null) {
            if (!this.f13688o) {
                TransitionOptions<?, ? super TranscodeType> kVar2 = iVar.f13686m ? kVar : iVar.f13680g;
                if (this.f13683j.m11418D()) {
                    gVar3 = this.f13683j.m11417E();
                } else {
                    gVar3 = m11145b(gVar2);
                }
                int i3 = this.f13683j.m11416F();
                int i4 = this.f13683j.m11414H();
                if (C2726k.m11205a(i, i2) && !this.f13683j.m11415G()) {
                    i3 = aVar.m11416F();
                    i4 = aVar.m11414H();
                }
                ThumbnailRequestCoordinator kVar3 = new ThumbnailRequestCoordinator(eVar);
                AbstractC2707d a = m11165a(hVar, gVar, aVar, kVar3, kVar, gVar2, i, i2, executor);
                this.f13688o = true;
                RequestBuilder<TranscodeType> iVar2 = this.f13683j;
                AbstractC2707d a2 = iVar2.m11163a(hVar, gVar, kVar3, kVar2, gVar3, i3, i4, iVar2, executor);
                this.f13688o = false;
                kVar3.m11283a(a, a2);
                return kVar3;
            }
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        } else if (this.f13685l == null) {
            return m11165a(hVar, gVar, aVar, eVar, kVar, gVar2, i, i2, executor);
        } else {
            ThumbnailRequestCoordinator kVar4 = new ThumbnailRequestCoordinator(eVar);
            kVar4.m11283a(m11165a(hVar, gVar, aVar, kVar4, kVar, gVar2, i, i2, executor), m11165a(hVar, gVar, aVar.clone().m11407a(this.f13685l.floatValue()), kVar4, kVar, m11145b(gVar2), i, i2, executor));
            return kVar4;
        }
    }

    /* renamed from: a */
    private AbstractC2707d m11165a(Target<TranscodeType> hVar, RequestListener<TranscodeType> gVar, BaseRequestOptions<?> aVar, RequestCoordinator eVar, TransitionOptions<?, ? super TranscodeType> kVar, Priority gVar2, int i, int i2, Executor executor) {
        Context context = this.f13675b;
        GlideContext eVar2 = this.f13679f;
        return SingleRequest.m11307a(context, eVar2, this.f13681h, this.f13677d, aVar, i, i2, gVar2, hVar, gVar, this.f13682i, eVar, eVar2.m11426c(), kVar.m11119b(), executor);
    }
}
