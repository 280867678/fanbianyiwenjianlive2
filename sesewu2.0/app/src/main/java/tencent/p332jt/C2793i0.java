package tencent.p332jt;

import java.io.Closeable;
import javax.annotation.Nullable;
import tencent.p332jt.C2805v;
import tencent.p425mt.Exchange;
import tencent.p583s1.outline;

/* compiled from: Response.java */
/* renamed from: tencent.jt.i0 */
/* loaded from: classes.dex */
public final class C2793i0 implements Closeable {

    /* renamed from: a */
    public final Request f12171a;

    /* renamed from: b */
    public final Protocol f12172b;

    /* renamed from: c */
    public final int f12173c;

    /* renamed from: d */
    public final String f12174d;
    @Nullable

    /* renamed from: e */
    public final Handshake f12175e;

    /* renamed from: f */
    public final C2805v f12176f;
    @Nullable

    /* renamed from: g */
    public final AbstractC2797k0 f12177g;
    @Nullable

    /* renamed from: h */
    public final C2793i0 f12178h;
    @Nullable

    /* renamed from: i */
    public final C2793i0 f12179i;
    @Nullable

    /* renamed from: j */
    public final C2793i0 f12180j;

    /* renamed from: k */
    public final long f12181k;

    /* renamed from: l */
    public final long f12182l;
    @Nullable

    /* renamed from: m */
    public final Exchange f12183m;
    @Nullable

    /* renamed from: n */
    public volatile CacheControl f12184n;

    public C2793i0(C2794a aVar) {
        this.f12171a = aVar.f12185a;
        this.f12172b = aVar.f12186b;
        this.f12173c = aVar.f12187c;
        this.f12174d = aVar.f12188d;
        this.f12175e = aVar.f12189e;
        this.f12176f = new C2805v(aVar.f12190f);
        this.f12177g = aVar.f12191g;
        this.f12178h = aVar.f12192h;
        this.f12179i = aVar.f12193i;
        this.f12180j = aVar.f12194j;
        this.f12181k = aVar.f12195k;
        this.f12182l = aVar.f12196l;
        this.f12183m = aVar.f12197m;
    }

    /* renamed from: b */
    public CacheControl m7643b() {
        CacheControl hVar = this.f12184n;
        if (hVar != null) {
            return hVar;
        }
        CacheControl a = CacheControl.m7647a(this.f12176f);
        this.f12184n = a;
        return a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC2797k0 k0Var = this.f12177g;
        if (k0Var != null) {
            k0Var.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    /* renamed from: q */
    public boolean m7642q() {
        int i = this.f12173c;
        return i >= 200 && i < 300;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Response{protocol=");
        T.append(this.f12172b);
        T.append(", code=");
        T.append(this.f12173c);
        T.append(", message=");
        T.append(this.f12174d);
        T.append(", url=");
        T.append(this.f12171a.f12098a);
        T.append('}');
        return T.toString();
    }

    /* compiled from: Response.java */
    /* renamed from: tencent.jt.i0$a */
    /* loaded from: classes.dex */
    public static class C2794a {
        @Nullable

        /* renamed from: a */
        public Request f12185a;
        @Nullable

        /* renamed from: b */
        public Protocol f12186b;

        /* renamed from: c */
        public int f12187c;

        /* renamed from: d */
        public String f12188d;
        @Nullable

        /* renamed from: e */
        public Handshake f12189e;

        /* renamed from: f */
        public C2805v.C2806a f12190f;
        @Nullable

        /* renamed from: g */
        public AbstractC2797k0 f12191g;
        @Nullable

        /* renamed from: h */
        public C2793i0 f12192h;
        @Nullable

        /* renamed from: i */
        public C2793i0 f12193i;
        @Nullable

        /* renamed from: j */
        public C2793i0 f12194j;

        /* renamed from: k */
        public long f12195k;

        /* renamed from: l */
        public long f12196l;
        @Nullable

        /* renamed from: m */
        public Exchange f12197m;

        public C2794a() {
            this.f12187c = -1;
            this.f12190f = new C2805v.C2806a();
        }

        /* renamed from: a */
        public C2793i0 m7641a() {
            if (this.f12185a == null) {
                throw new IllegalStateException("request == null");
            } else if (this.f12186b == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.f12187c < 0) {
                StringBuilder T = outline.m3646T("code < 0: ");
                T.append(this.f12187c);
                throw new IllegalStateException(T.toString());
            } else if (this.f12188d != null) {
                return new C2793i0(this);
            } else {
                throw new IllegalStateException("message == null");
            }
        }

        /* renamed from: b */
        public C2794a m7640b(@Nullable C2793i0 i0Var) {
            if (i0Var != null) {
                m7639c("cacheResponse", i0Var);
            }
            this.f12193i = i0Var;
            return this;
        }

        /* renamed from: c */
        public final void m7639c(String str, C2793i0 i0Var) {
            if (i0Var.f12177g != null) {
                throw new IllegalArgumentException(outline.m3662D(str, ".body != null"));
            } else if (i0Var.f12178h != null) {
                throw new IllegalArgumentException(outline.m3662D(str, ".networkResponse != null"));
            } else if (i0Var.f12179i != null) {
                throw new IllegalArgumentException(outline.m3662D(str, ".cacheResponse != null"));
            } else if (i0Var.f12180j != null) {
                throw new IllegalArgumentException(outline.m3662D(str, ".priorResponse != null"));
            }
        }

        /* renamed from: d */
        public C2794a m7638d(C2805v vVar) {
            this.f12190f = vVar.m7603e();
            return this;
        }

        public C2794a(C2793i0 i0Var) {
            this.f12187c = -1;
            this.f12185a = i0Var.f12171a;
            this.f12186b = i0Var.f12172b;
            this.f12187c = i0Var.f12173c;
            this.f12188d = i0Var.f12174d;
            this.f12189e = i0Var.f12175e;
            this.f12190f = i0Var.f12176f.m7603e();
            this.f12191g = i0Var.f12177g;
            this.f12192h = i0Var.f12178h;
            this.f12193i = i0Var.f12179i;
            this.f12194j = i0Var.f12180j;
            this.f12195k = i0Var.f12181k;
            this.f12196l = i0Var.f12182l;
            this.f12197m = i0Var.f12183m;
        }
    }
}
