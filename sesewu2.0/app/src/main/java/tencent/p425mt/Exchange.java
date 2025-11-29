package tencent.p425mt;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.Objects;
import javax.annotation.Nullable;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.C2793i0;
import tencent.p332jt.EventListener;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.Request;
import tencent.p363kt.Internal;
import tencent.p456nt.ExchangeCodec;
import tencent.p518pt.ConnectionShutdownException;
import tencent.p518pt.ErrorCode;
import tencent.p518pt.StreamResetException;
import tencent.p583s1.outline;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.C5969f;
import tencent.p704vt.ForwardingSink;
import tencent.p704vt.ForwardingSource;
import tencent.p704vt.Sink;

/* renamed from: tencent.mt.d */
/* loaded from: classes.dex */
public final class Exchange {

    /* renamed from: a */
    public final Transmitter f14001a;

    /* renamed from: b */
    public final AbstractC2791i f14002b;

    /* renamed from: c */
    public final EventListener f14003c;

    /* renamed from: d */
    public final ExchangeFinder f14004d;

    /* renamed from: e */
    public final ExchangeCodec f14005e;

    /* renamed from: f */
    public boolean f14006f;

    /* compiled from: Exchange.java */
    /* renamed from: tencent.mt.d$a */
    /* loaded from: classes.dex */
    public final class C3319a extends ForwardingSink {

        /* renamed from: b */
        public boolean f14007b;

        /* renamed from: c */
        public long f14008c;

        /* renamed from: d */
        public long f14009d;

        /* renamed from: e */
        public boolean f14010e;

        public C3319a(Sink xVar, long j) {
            super(xVar);
            this.f14008c = j;
        }

        @Nullable
        /* renamed from: b */
        public final IOException m6974b(@Nullable IOException iOException) {
            if (this.f14007b) {
                return iOException;
            }
            this.f14007b = true;
            return Exchange.this.m6979a(this.f14009d, false, true, iOException);
        }

        @Override // tencent.p704vt.ForwardingSink, tencent.p704vt.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f14010e) {
                this.f14010e = true;
                long j = this.f14008c;
                if (j == -1 || this.f14009d == j) {
                    try {
                        super.close();
                        m6974b(null);
                    } catch (IOException e) {
                        throw m6974b(e);
                    }
                } else {
                    throw new ProtocolException("unexpected end of stream");
                }
            }
        }

        @Override // tencent.p704vt.ForwardingSink, tencent.p704vt.Sink, java.io.Flushable
        public void flush() {
            try {
                super.flush();
            } catch (IOException e) {
                throw m6974b(e);
            }
        }

        @Override // tencent.p704vt.ForwardingSink, tencent.p704vt.Sink
        /* renamed from: i */
        public void mo2042i(C5969f fVar, long j) {
            if (!this.f14010e) {
                long j2 = this.f14008c;
                if (j2 == -1 || this.f14009d + j <= j2) {
                    try {
                        super.mo2042i(fVar, j);
                        this.f14009d += j;
                    } catch (IOException e) {
                        throw m6974b(e);
                    }
                } else {
                    StringBuilder T = outline.m3646T("expected ");
                    T.append(this.f14008c);
                    T.append(" bytes but received ");
                    T.append(this.f14009d + j);
                    throw new ProtocolException(T.toString());
                }
            } else {
                throw new IllegalStateException("closed");
            }
        }
    }

    /* compiled from: Exchange.java */
    /* renamed from: tencent.mt.d$b */
    /* loaded from: classes.dex */
    public final class C3320b extends ForwardingSource {

        /* renamed from: b */
        public final long f14011b;

        /* renamed from: c */
        public long f14012c;

        /* renamed from: d */
        public boolean f14013d;

        /* renamed from: e */
        public boolean f14014e;

        public C3320b(AbstractC5977y yVar, long j) {
            super(yVar);
            this.f14011b = j;
            if (j == 0) {
                m6973b(null);
            }
        }

        @Override // tencent.p704vt.ForwardingSource, tencent.p704vt.AbstractC5977y
        /* renamed from: L */
        public long mo2041L(C5969f fVar, long j) {
            if (!this.f14014e) {
                try {
                    long L = this.f22797a.mo2041L(fVar, j);
                    if (L == -1) {
                        m6973b(null);
                        return -1L;
                    }
                    long j2 = this.f14012c + L;
                    long j3 = this.f14011b;
                    if (j3 != -1 && j2 > j3) {
                        throw new ProtocolException("expected " + this.f14011b + " bytes but received " + j2);
                    }
                    this.f14012c = j2;
                    if (j2 == j3) {
                        m6973b(null);
                    }
                    return L;
                } catch (IOException e) {
                    throw m6973b(e);
                }
            } else {
                throw new IllegalStateException("closed");
            }
        }

        @Nullable
        /* renamed from: b */
        public IOException m6973b(@Nullable IOException iOException) {
            if (this.f14013d) {
                return iOException;
            }
            this.f14013d = true;
            return Exchange.this.m6979a(this.f14012c, true, false, iOException);
        }

        @Override // tencent.p704vt.ForwardingSource, tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f14014e) {
                this.f14014e = true;
                try {
                    super.close();
                    m6973b(null);
                } catch (IOException e) {
                    throw m6973b(e);
                }
            }
        }
    }

    public Exchange(Transmitter kVar, AbstractC2791i iVar, EventListener sVar, ExchangeFinder eVar, ExchangeCodec cVar) {
        this.f14001a = kVar;
        this.f14002b = iVar;
        this.f14003c = sVar;
        this.f14004d = eVar;
        this.f14005e = cVar;
    }

    @Nullable
    /* renamed from: a */
    public IOException m6979a(long j, boolean z, boolean z2, @Nullable IOException iOException) {
        if (iOException != null) {
            m6975e(iOException);
        }
        if (z2) {
            if (iOException != null) {
                Objects.requireNonNull(this.f14003c);
            } else {
                Objects.requireNonNull(this.f14003c);
            }
        }
        if (z) {
            if (iOException != null) {
                Objects.requireNonNull(this.f14003c);
            } else {
                Objects.requireNonNull(this.f14003c);
            }
        }
        return this.f14001a.m6945d(this, z2, z, iOException);
    }

    /* renamed from: b */
    public RealConnection m6978b() {
        return this.f14005e.mo4847h();
    }

    /* renamed from: c */
    public Sink m6977c(Request d0Var, boolean z) {
        this.f14006f = z;
        long a = d0Var.f12101d.mo7567a();
        Objects.requireNonNull(this.f14003c);
        return new C3319a(this.f14005e.mo4849f(d0Var, a), a);
    }

    @Nullable
    /* renamed from: d */
    public C2793i0.C2794a m6976d(boolean z) {
        try {
            C2793i0.C2794a g = this.f14005e.mo4848g(z);
            if (g != null) {
                Objects.requireNonNull((OkHttpClient.C2774a) Internal.f12973a);
                g.f12197m = this;
            }
            return g;
        } catch (IOException e) {
            Objects.requireNonNull(this.f14003c);
            m6975e(e);
            throw e;
        }
    }

    /* renamed from: e */
    public void m6975e(IOException iOException) {
        this.f14004d.m6968e();
        RealConnection h = this.f14005e.mo4847h();
        synchronized (h.f14025b) {
            if (iOException instanceof StreamResetException) {
                ErrorCode bVar = ((StreamResetException) iOException).errorCode;
                if (bVar == ErrorCode.REFUSED_STREAM) {
                    int i = h.f14037n + 1;
                    h.f14037n = i;
                    if (i > 1) {
                        h.f14034k = true;
                        h.f14035l++;
                    }
                } else if (bVar != ErrorCode.CANCEL) {
                    h.f14034k = true;
                    h.f14035l++;
                }
            } else if (!h.m6963g() || (iOException instanceof ConnectionShutdownException)) {
                h.f14034k = true;
                if (h.f14036m == 0) {
                    h.f14025b.m6958a(h.f14026c, iOException);
                    h.f14035l++;
                }
            }
        }
    }
}
