package tencent.p081bu;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import tencent.p081bu.RequestBuilder;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.AbstractC2795j;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.C2805v;
import tencent.p332jt.FormBody;
import tencent.p332jt.HttpUrl;
import tencent.p332jt.MediaType;
import tencent.p332jt.MultipartBody;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p583s1.outline;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.BufferedSource;
import tencent.p704vt.C5969f;
import tencent.p704vt.ForwardingSource;
import tencent.p704vt.Okio;
import tencent.p704vt.RealBufferedSource;

/* renamed from: tencent.bu.s */
/* loaded from: classes.dex */
public final class OkHttpCall<T> implements Call<T> {

    /* renamed from: a */
    public final RequestFactory f6295a;

    /* renamed from: b */
    public final Object[] f6296b;

    /* renamed from: c */
    public final AbstractC2791i.AbstractC2792a f6297c;

    /* renamed from: d */
    public final Converter<AbstractC2797k0, T> f6298d;

    /* renamed from: e */
    public volatile boolean f6299e;
    @GuardedBy("this")
    @Nullable

    /* renamed from: f */
    public AbstractC2791i f6300f;
    @GuardedBy("this")
    @Nullable

    /* renamed from: g */
    public Throwable f6301g;
    @GuardedBy("this")

    /* renamed from: h */
    public boolean f6302h;

    /* compiled from: OkHttpCall.java */
    /* renamed from: tencent.bu.s$a */
    /* loaded from: classes.dex */
    public class C1195a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ Callback f6303a;

        public C1195a(Callback fVar) {
            this.f6303a = fVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            try {
                try {
                    this.f6303a.mo9582a(OkHttpCall.this, OkHttpCall.this.m9574c(i0Var));
                } catch (Throwable th) {
                    Utils.m9587o(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                Utils.m9587o(th2);
                try {
                    this.f6303a.mo9581b(OkHttpCall.this, th2);
                } catch (Throwable th3) {
                    Utils.m9587o(th3);
                    th3.printStackTrace();
                }
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            try {
                this.f6303a.mo9581b(OkHttpCall.this, iOException);
            } catch (Throwable th) {
                Utils.m9587o(th);
                th.printStackTrace();
            }
        }
    }

    /* compiled from: OkHttpCall.java */
    /* renamed from: tencent.bu.s$b */
    /* loaded from: classes.dex */
    public static final class C1196b extends AbstractC2797k0 {

        /* renamed from: b */
        public final AbstractC2797k0 f6304b;

        /* renamed from: c */
        public final BufferedSource f6305c;
        @Nullable

        /* renamed from: d */
        public IOException f6306d;

        /* compiled from: OkHttpCall.java */
        /* renamed from: tencent.bu.s$b$a */
        /* loaded from: classes.dex */
        public class C1197a extends ForwardingSource {
            public C1197a(AbstractC5977y yVar) {
                super(yVar);
            }

            @Override // tencent.p704vt.ForwardingSource, tencent.p704vt.AbstractC5977y
            /* renamed from: L */
            public long mo2041L(C5969f fVar, long j) {
                try {
                    return super.mo2041L(fVar, j);
                } catch (IOException e) {
                    C1196b.this.f6306d = e;
                    throw e;
                }
            }
        }

        public C1196b(AbstractC2797k0 k0Var) {
            this.f6304b = k0Var;
            C1197a aVar = new C1197a(k0Var.mo5350T());
            Logger logger = Okio.f22808a;
            this.f6305c = new RealBufferedSource(aVar);
        }

        @Override // tencent.p332jt.AbstractC2797k0
        /* renamed from: Q */
        public MediaType mo5351Q() {
            return this.f6304b.mo5351Q();
        }

        @Override // tencent.p332jt.AbstractC2797k0
        /* renamed from: T */
        public BufferedSource mo5350T() {
            return this.f6305c;
        }

        @Override // tencent.p332jt.AbstractC2797k0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f6304b.close();
        }

        @Override // tencent.p332jt.AbstractC2797k0
        /* renamed from: s */
        public long mo5349s() {
            return this.f6304b.mo5349s();
        }
    }

    /* compiled from: OkHttpCall.java */
    /* renamed from: tencent.bu.s$c */
    /* loaded from: classes.dex */
    public static final class C1198c extends AbstractC2797k0 {
        @Nullable

        /* renamed from: b */
        public final MediaType f6307b;

        /* renamed from: c */
        public final long f6308c;

        public C1198c(@Nullable MediaType yVar, long j) {
            this.f6307b = yVar;
            this.f6308c = j;
        }

        @Override // tencent.p332jt.AbstractC2797k0
        /* renamed from: Q */
        public MediaType mo5351Q() {
            return this.f6307b;
        }

        @Override // tencent.p332jt.AbstractC2797k0
        /* renamed from: T */
        public BufferedSource mo5350T() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }

        @Override // tencent.p332jt.AbstractC2797k0
        /* renamed from: s */
        public long mo5349s() {
            return this.f6308c;
        }
    }

    public OkHttpCall(RequestFactory zVar, Object[] objArr, AbstractC2791i.AbstractC2792a aVar, Converter<AbstractC2797k0, T> hVar) {
        this.f6295a = zVar;
        this.f6296b = objArr;
        this.f6297c = aVar;
        this.f6298d = hVar;
    }

    @Override // tencent.p081bu.Call
    /* renamed from: S */
    public Response<T> mo9580S() {
        AbstractC2791i b;
        synchronized (this) {
            if (!this.f6302h) {
                this.f6302h = true;
                b = m9575b();
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.f6299e) {
            ((RealCall) b).f12091b.m6947b();
        }
        return m9574c(((RealCall) b).m7667b());
    }

    @Override // tencent.p081bu.Call
    /* renamed from: T */
    public Call mo9579T() {
        return new OkHttpCall(this.f6295a, this.f6296b, this.f6297c, this.f6298d);
    }

    @Override // tencent.p081bu.Call
    /* renamed from: W */
    public synchronized Request mo9578W() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return ((RealCall) m9575b()).f12092c;
    }

    /* renamed from: a */
    public final AbstractC2791i m9577a() {
        HttpUrl wVar;
        AbstractC2791i.AbstractC2792a aVar = this.f6297c;
        RequestFactory zVar = this.f6295a;
        Object[] objArr = this.f6296b;
        AbstractC1201w<?>[] wVarArr = zVar.f6378j;
        int length = objArr.length;
        if (length == wVarArr.length) {
            RequestBuilder yVar = new RequestBuilder(zVar.f6371c, zVar.f6370b, zVar.f6372d, zVar.f6373e, zVar.f6374f, zVar.f6375g, zVar.f6376h, zVar.f6377i);
            if (zVar.f6379k) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(objArr[i]);
                wVarArr[i].mo9572a(yVar, objArr[i]);
            }
            HttpUrl.C2807a aVar2 = yVar.f6359d;
            if (aVar2 != null) {
                wVar = aVar2.m7573a();
            } else {
                HttpUrl.C2807a m = yVar.f6357b.m7581m(yVar.f6358c);
                wVar = m != null ? m.m7573a() : null;
                if (wVar == null) {
                    StringBuilder T = outline.m3646T("Malformed URL. Base: ");
                    T.append(yVar.f6357b);
                    T.append(", Relative: ");
                    T.append(yVar.f6358c);
                    throw new IllegalArgumentException(T.toString());
                }
            }
            RequestBuilder.C1220a aVar3 = yVar.f6366k;
            if (aVar3 == null) {
                FormBody.C2804a aVar4 = yVar.f6365j;
                if (aVar4 != null) {
                    aVar3 = new FormBody(aVar4.f12281a, aVar4.f12282b);
                } else {
                    MultipartBody.C2809a aVar5 = yVar.f6364i;
                    if (aVar5 != null) {
                        if (!aVar5.f12323c.isEmpty()) {
                            aVar3 = new MultipartBody(aVar5.f12321a, aVar5.f12322b, aVar5.f12323c);
                        } else {
                            throw new IllegalStateException("Multipart body must have at least one part.");
                        }
                    } else if (yVar.f6363h) {
                        aVar3 = AbstractC2790h0.m7645d(null, new byte[0]);
                    }
                }
            }
            MediaType yVar2 = yVar.f6362g;
            if (yVar2 != null) {
                if (aVar3 != null) {
                    aVar3 = new RequestBuilder.C1220a(aVar3, yVar2);
                } else {
                    yVar.f6361f.m7598a("Content-Type", yVar2.f12309a);
                }
            }
            Request.C2780a aVar6 = yVar.f6360e;
            aVar6.m7656g(wVar);
            List<String> list = yVar.f6361f.f12288a;
            C2805v.C2806a aVar7 = new C2805v.C2806a();
            Collections.addAll(aVar7.f12288a, (String[]) list.toArray(new String[list.size()]));
            aVar6.f12106c = aVar7;
            aVar6.m7659d(yVar.f6356a, aVar3);
            aVar6.m7658e(Invocation.class, new Invocation(zVar.f6369a, arrayList));
            AbstractC2791i a = aVar.mo7644a(aVar6.m7662a());
            Objects.requireNonNull(a, "Call.Factory returned null.");
            return a;
        }
        throw new IllegalArgumentException(outline.m3656J(outline.m3645U("Argument count (", length, ") doesn't match expected count ("), wVarArr.length, ")"));
    }

    @Override // tencent.p081bu.Call
    /* renamed from: a0 */
    public void mo9576a0(Callback<T> fVar) {
        AbstractC2791i iVar;
        Throwable th;
        synchronized (this) {
            if (!this.f6302h) {
                this.f6302h = true;
                iVar = this.f6300f;
                th = this.f6301g;
                if (iVar == null && th == null) {
                    AbstractC2791i a = m9577a();
                    this.f6300f = a;
                    iVar = a;
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th != null) {
            fVar.mo9581b(this, th);
            return;
        }
        if (this.f6299e) {
            ((RealCall) iVar).f12091b.m6947b();
        }
        ((RealCall) iVar).m7668a(new C1195a(fVar));
    }

    @GuardedBy("this")
    /* renamed from: b */
    public final AbstractC2791i m9575b() {
        AbstractC2791i iVar = this.f6300f;
        if (iVar != null) {
            return iVar;
        }
        Throwable th = this.f6301g;
        if (th == null) {
            try {
                AbstractC2791i a = m9577a();
                this.f6300f = a;
                return a;
            } catch (IOException | Error | RuntimeException e) {
                Utils.m9587o(e);
                this.f6301g = e;
                throw e;
            }
        } else if (th instanceof IOException) {
            throw ((IOException) th);
        } else if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        } else {
            throw ((Error) th);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: c */
    public Response<T> m9574c(C2793i0 i0Var) {
        AbstractC2797k0 k0Var = i0Var.f12177g;
        C2793i0.C2794a aVar = new C2793i0.C2794a(i0Var);
        aVar.f12191g = new C1198c(k0Var.mo5351Q(), k0Var.mo5349s());
        C2793i0 a = aVar.m7641a();
        int i = a.f12173c;
        if (i < 200 || i >= 300) {
            try {
                AbstractC2797k0 a2 = Utils.m9601a(k0Var);
                if (!a.m7642q()) {
                    Response<T> a0Var = new Response<>(a, null, a2);
                    k0Var.close();
                    return a0Var;
                }
                throw new IllegalArgumentException("rawResponse should not be successful response");
            } catch (Throwable th) {
                k0Var.close();
                throw th;
            }
        } else if (i == 204 || i == 205) {
            k0Var.close();
            return Response.m9612b(null, a);
        } else {
            C1196b bVar = new C1196b(k0Var);
            try {
                return Response.m9612b(this.f6298d.mo2205a(bVar), a);
            } catch (RuntimeException e) {
                IOException iOException = bVar.f6306d;
                if (iOException == null) {
                    throw e;
                }
                throw iOException;
            }
        }
    }

    @Override // tencent.p081bu.Call
    public void cancel() {
        AbstractC2791i iVar;
        this.f6299e = true;
        synchronized (this) {
            iVar = this.f6300f;
        }
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    public Object clone() {
        return new OkHttpCall(this.f6295a, this.f6296b, this.f6297c, this.f6298d);
    }

    @Override // tencent.p081bu.Call
    /* renamed from: d0 */
    public boolean mo9573d0() {
        boolean z = true;
        if (this.f6299e) {
            return true;
        }
        synchronized (this) {
            AbstractC2791i iVar = this.f6300f;
            if (iVar == null || !((RealCall) iVar).f12091b.m6944e()) {
                z = false;
            }
        }
        return z;
    }
}
