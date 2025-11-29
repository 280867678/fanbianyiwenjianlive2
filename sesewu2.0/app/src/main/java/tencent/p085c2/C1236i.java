package tencent.p085c2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import tencent.p023a3.Target;
import tencent.p054b3.NoTransition;
import tencent.p118d3.C1479j;
import tencent.p305j2.DiskCacheStrategy;
import tencent.p305j2.Engine;
import tencent.p583s1.outline;
import tencent.p708w2.RequestTracker;
import tencent.p801z2.AbstractC7120c;
import tencent.p801z2.BaseRequestOptions;
import tencent.p801z2.ErrorRequestCoordinator;
import tencent.p801z2.RequestCoordinator;
import tencent.p801z2.RequestListener;
import tencent.p801z2.RequestOptions;
import tencent.p801z2.SingleRequest;
import tencent.p801z2.ThumbnailRequestCoordinator;

/* compiled from: RequestBuilder.java */
/* renamed from: tencent.c2.i */
/* loaded from: classes.dex */
public class C1236i<TranscodeType> extends BaseRequestOptions<C1236i<TranscodeType>> implements Cloneable {

    /* renamed from: A */
    public final Context f6469A;

    /* renamed from: B */
    public final RequestManager f6470B;

    /* renamed from: C */
    public final Class<TranscodeType> f6471C;

    /* renamed from: D */
    public final GlideContext f6472D;

    /* renamed from: O */
    public TransitionOptions<?, ? super TranscodeType> f6473O;

    /* renamed from: P */
    public Object f6474P;

    /* renamed from: Q */
    public List<RequestListener<TranscodeType>> f6475Q;

    /* renamed from: R */
    public C1236i<TranscodeType> f6476R;

    /* renamed from: S */
    public C1236i<TranscodeType> f6477S;

    /* renamed from: T */
    public boolean f6478T = true;

    /* renamed from: U */
    public boolean f6479U;

    /* renamed from: V */
    public boolean f6480V;

    /* compiled from: RequestBuilder.java */
    /* renamed from: tencent.c2.i$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1237a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f6481a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f6482b;

        static {
            Priority.values();
            int[] iArr = new int[4];
            f6482b = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6482b[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6482b[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6482b[0] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f6481a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6481a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6481a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6481a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6481a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6481a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6481a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6481a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        new RequestOptions().mo432e(DiskCacheStrategy.f11257c).mo420q(Priority.LOW).mo416u(true);
    }

    @SuppressLint({"CheckResult"})
    public C1236i(Glide cVar, RequestManager jVar, Class<TranscodeType> cls, Context context) {
        RequestOptions fVar;
        this.f6470B = jVar;
        this.f6471C = cls;
        this.f6469A = context;
        GlideContext eVar = jVar.f6484a.f6419c;
        TransitionOptions<?, ?> kVar = eVar.f6447f.get(cls);
        if (kVar == null) {
            for (Map.Entry<Class<?>, TransitionOptions<?, ?>> entry : eVar.f6447f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    kVar = (TransitionOptions<?, ? super TranscodeType>) entry.getValue();
                }
            }
        }
        this.f6473O = (TransitionOptions<?, ? super TranscodeType>) (kVar == null ? (TransitionOptions<?, ? super TranscodeType>) GlideContext.f6441k : kVar);
        this.f6472D = cVar.f6419c;
        for (RequestListener<Object> eVar2 : jVar.f6492i) {
            mo8295A(eVar2);
        }
        synchronized (jVar) {
            fVar = jVar.f6493j;
        }
        mo436a(fVar);
    }

    /* renamed from: A */
    public C1236i<TranscodeType> mo8295A(RequestListener<TranscodeType> eVar) {
        if (this.f26864v) {
            return clone().mo8295A(eVar);
        }
        if (eVar != null) {
            if (this.f6475Q == null) {
                this.f6475Q = new ArrayList();
            }
            this.f6475Q.add(eVar);
        }
        m419r();
        return this;
    }

    /* renamed from: B */
    public C1236i<TranscodeType> mo436a(BaseRequestOptions<?> aVar) {
        Objects.requireNonNull(aVar, "Argument must not be null");
        return (C1236i) super.mo436a(aVar);
    }

    /* renamed from: C */
    public final AbstractC7120c m9538C(Object obj, Target<TranscodeType> hVar, RequestListener<TranscodeType> eVar, RequestCoordinator dVar, TransitionOptions<?, ? super TranscodeType> kVar, Priority gVar, int i, int i2, BaseRequestOptions<?> aVar, Executor executor) {
        ErrorRequestCoordinator bVar;
        ErrorRequestCoordinator bVar2;
        ThumbnailRequestCoordinator iVar;
        int i3;
        int i4;
        Priority gVar2;
        int i5;
        int i6;
        if (this.f6477S != null) {
            ErrorRequestCoordinator bVar3 = new ErrorRequestCoordinator(obj, dVar);
            bVar = bVar3;
            bVar2 = bVar3;
        } else {
            bVar = null;
            bVar2 = dVar;
        }
        C1236i<TranscodeType> iVar2 = this.f6476R;
        if (iVar2 == null) {
            iVar = m9533K(obj, hVar, eVar, aVar, bVar2, kVar, gVar, i, i2, executor);
        } else if (!this.f6480V) {
            TransitionOptions<?, ? super TranscodeType> kVar2 = iVar2.f6478T ? kVar : iVar2.f6473O;
            if (BaseRequestOptions.m428i(iVar2.f26843a, 8)) {
                gVar2 = this.f6476R.f26846d;
            } else {
                gVar2 = m9537E(gVar);
            }
            Priority gVar3 = gVar2;
            C1236i<TranscodeType> iVar3 = this.f6476R;
            int i7 = iVar3.f26853k;
            int i8 = iVar3.f26852j;
            if (C1479j.m9247j(i, i2)) {
                C1236i<TranscodeType> iVar4 = this.f6476R;
                if (!C1479j.m9247j(iVar4.f26853k, iVar4.f26852j)) {
                    i6 = aVar.f26853k;
                    i5 = aVar.f26852j;
                    ThumbnailRequestCoordinator iVar5 = new ThumbnailRequestCoordinator(obj, bVar2);
                    AbstractC7120c K = m9533K(obj, hVar, eVar, aVar, iVar5, kVar, gVar, i, i2, executor);
                    this.f6480V = true;
                    C1236i<TranscodeType> iVar6 = this.f6476R;
                    AbstractC7120c C = iVar6.m9538C(obj, hVar, eVar, iVar5, kVar2, gVar3, i6, i5, iVar6, executor);
                    this.f6480V = false;
                    iVar5.f26920c = K;
                    iVar5.f26921d = C;
                    iVar = iVar5;
                }
            }
            i5 = i8;
            i6 = i7;
            ThumbnailRequestCoordinator iVar52 = new ThumbnailRequestCoordinator(obj, bVar2);
            AbstractC7120c K2 = m9533K(obj, hVar, eVar, aVar, iVar52, kVar, gVar, i, i2, executor);
            this.f6480V = true;
            C1236i<TranscodeType> iVar62 = this.f6476R;
            AbstractC7120c C2 = iVar62.m9538C(obj, hVar, eVar, iVar52, kVar2, gVar3, i6, i5, iVar62, executor);
            this.f6480V = false;
            iVar52.f26920c = K2;
            iVar52.f26921d = C2;
            iVar = iVar52;
        } else {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        if (bVar == null) {
            return iVar;
        }
        C1236i<TranscodeType> iVar7 = this.f6477S;
        int i9 = iVar7.f26853k;
        int i10 = iVar7.f26852j;
        if (C1479j.m9247j(i, i2)) {
            C1236i<TranscodeType> iVar8 = this.f6477S;
            if (!C1479j.m9247j(iVar8.f26853k, iVar8.f26852j)) {
                i4 = aVar.f26853k;
                i3 = aVar.f26852j;
                C1236i<TranscodeType> iVar9 = this.f6477S;
                AbstractC7120c C3 = iVar9.m9538C(obj, hVar, eVar, bVar, iVar9.f6473O, iVar9.f26846d, i4, i3, iVar9, executor);
                bVar.f26871c = iVar;
                bVar.f26872d = C3;
                return bVar;
            }
        }
        i3 = i10;
        i4 = i9;
        C1236i<TranscodeType> iVar92 = this.f6477S;
        AbstractC7120c C32 = iVar92.m9538C(obj, hVar, eVar, bVar, iVar92.f6473O, iVar92.f26846d, i4, i3, iVar92, executor);
        bVar.f26871c = iVar;
        bVar.f26872d = C32;
        return bVar;
    }

    /* renamed from: D */
    public C1236i<TranscodeType> clone() {
        C1236i<TranscodeType> iVar = (C1236i) super.clone();
        iVar.f6473O = (TransitionOptions<?, ? super TranscodeType>) iVar.f6473O.m9528a();
        if (iVar.f6475Q != null) {
            iVar.f6475Q = new ArrayList(iVar.f6475Q);
        }
        C1236i<TranscodeType> iVar2 = iVar.f6476R;
        if (iVar2 != null) {
            iVar.f6476R = iVar2.clone();
        }
        C1236i<TranscodeType> iVar3 = iVar.f6477S;
        if (iVar3 != null) {
            iVar.f6477S = iVar3.clone();
        }
        return iVar;
    }

    /* renamed from: E */
    public final Priority m9537E(Priority gVar) {
        int ordinal = gVar.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            return Priority.IMMEDIATE;
        }
        if (ordinal == 2) {
            return Priority.HIGH;
        }
        if (ordinal == 3) {
            return Priority.NORMAL;
        }
        StringBuilder T = outline.m3646T("unknown priority: ");
        T.append(this.f26846d);
        throw new IllegalArgumentException(T.toString());
    }

    /* renamed from: F */
    public final <Y extends Target<TranscodeType>> Y m9536F(Y y, RequestListener<TranscodeType> eVar, BaseRequestOptions<?> aVar, Executor executor) {
        Objects.requireNonNull(y, "Argument must not be null");
        if (this.f6479U) {
            AbstractC7120c C = m9538C(new Object(), y, eVar, null, this.f6473O, aVar.f26846d, aVar.f26853k, aVar.f26852j, aVar, executor);
            AbstractC7120c f = y.mo9920f();
            if (C.mo392c(f)) {
                if (!(!aVar.f26851i && f.mo385j())) {
                    Objects.requireNonNull(f, "Argument must not be null");
                    if (!f.isRunning()) {
                        f.mo387h();
                    }
                    return y;
                }
            }
            this.f6470B.m9532o(y);
            y.mo9918j(C);
            RequestManager jVar = this.f6470B;
            synchronized (jVar) {
                jVar.f6489f.f23237a.add(y);
                RequestTracker rVar = jVar.f6487d;
                rVar.f23228a.add(C);
                if (!rVar.f23230c) {
                    C.mo387h();
                } else {
                    C.clear();
                    if (Log.isLoggable("RequestTracker", 2)) {
                        Log.v("RequestTracker", "Paused, delaying request");
                    }
                    rVar.f23229b.add(C);
                }
            }
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p023a3.ViewTarget<android.widget.ImageView, TranscodeType> m9535G(android.widget.ImageView r4) {
        /*
            r3 = this;
            tencent.p118d3.C1479j.m9256a()
            java.lang.String r0 = "Argument must not be null"
            java.util.Objects.requireNonNull(r4, r0)
            int r0 = r3.f26843a
            r1 = 2048(0x800, float:2.87E-42)
            boolean r0 = tencent.p801z2.BaseRequestOptions.m428i(r0, r1)
            if (r0 != 0) goto L50
            boolean r0 = r3.f26856n
            if (r0 == 0) goto L50
            android.widget.ImageView$ScaleType r0 = r4.getScaleType()
            if (r0 == 0) goto L50
            int[] r0 = tencent.p085c2.C1236i.C1237a.f6481a
            android.widget.ImageView$ScaleType r1 = r4.getScaleType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L47;
                case 2: goto L3e;
                case 3: goto L35;
                case 4: goto L35;
                case 5: goto L35;
                case 6: goto L2c;
                default: goto L2b;
            }
        L2b:
            goto L50
        L2c:
            tencent.z2.a r0 = r3.mo434c()
            tencent.z2.a r0 = r0.mo425l()
            goto L51
        L35:
            tencent.z2.a r0 = r3.mo434c()
            tencent.z2.a r0 = r0.mo424m()
            goto L51
        L3e:
            tencent.z2.a r0 = r3.mo434c()
            tencent.z2.a r0 = r0.mo425l()
            goto L51
        L47:
            tencent.z2.a r0 = r3.mo434c()
            tencent.z2.a r0 = r0.mo426k()
            goto L51
        L50:
            r0 = r3
        L51:
            tencent.c2.e r1 = r3.f6472D
            java.lang.Class<TranscodeType> r2 = r3.f6471C
            tencent.a3.f r1 = r1.f6444c
            java.util.Objects.requireNonNull(r1)
            java.lang.Class<android.graphics.Bitmap> r1 = android.graphics.Bitmap.class
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L68
            tencent.a3.b r1 = new tencent.a3.b
            r1.<init>(r4)
            goto L75
        L68:
            java.lang.Class<android.graphics.drawable.Drawable> r1 = android.graphics.drawable.Drawable.class
            boolean r1 = r1.isAssignableFrom(r2)
            if (r1 == 0) goto L7e
            tencent.a3.d r1 = new tencent.a3.d
            r1.<init>(r4)
        L75:
            r4 = 0
            java.util.concurrent.Executor r2 = tencent.p118d3.Executors.f7199a
            r3.m9536F(r1, r4, r0, r2)
            tencent.a3.i r1 = (tencent.p023a3.ViewTarget) r1
            return r1
        L7e:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unhandled class: "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = ", try .as*(Class).transcode(ResourceTranscoder)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p085c2.C1236i.m9535G(android.widget.ImageView):tencent.a3.i");
    }

    /* renamed from: H */
    public C1236i<TranscodeType> mo8292H(Object obj) {
        return m9534J(obj);
    }

    /* renamed from: I */
    public C1236i<TranscodeType> mo8291I(String str) {
        return m9534J(str);
    }

    /* renamed from: J */
    public final C1236i<TranscodeType> m9534J(Object obj) {
        if (this.f26864v) {
            return clone().m9534J(obj);
        }
        this.f6474P = obj;
        this.f6479U = true;
        m419r();
        return this;
    }

    /* renamed from: K */
    public final AbstractC7120c m9533K(Object obj, Target<TranscodeType> hVar, RequestListener<TranscodeType> eVar, BaseRequestOptions<?> aVar, RequestCoordinator dVar, TransitionOptions<?, ? super TranscodeType> kVar, Priority gVar, int i, int i2, Executor executor) {
        Context context = this.f6469A;
        GlideContext eVar2 = this.f6472D;
        Object obj2 = this.f6474P;
        Class<TranscodeType> cls = this.f6471C;
        List<RequestListener<TranscodeType>> list = this.f6475Q;
        Engine lVar = eVar2.f6448g;
        Objects.requireNonNull(kVar);
        return new SingleRequest(context, eVar2, obj, obj2, cls, aVar, i, i2, gVar, hVar, eVar, list, dVar, lVar, NoTransition.f5719b, executor);
    }
}
