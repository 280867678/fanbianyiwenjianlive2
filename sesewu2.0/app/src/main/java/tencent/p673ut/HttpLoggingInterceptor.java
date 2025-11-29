package tencent.p673ut;

import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.C2805v;
import tencent.p332jt.Interceptor;
import tencent.p332jt.MediaType;
import tencent.p332jt.Request;
import tencent.p425mt.Exchange;
import tencent.p425mt.RealConnection;
import tencent.p456nt.HttpHeaders;
import tencent.p456nt.RealInterceptorChain;
import tencent.p583s1.outline;
import tencent.p704vt.BufferedSource;
import tencent.p704vt.C5969f;
import tencent.p704vt.GzipSource;

/* renamed from: tencent.ut.a */
/* loaded from: classes.dex */
public final class HttpLoggingInterceptor implements Interceptor {

    /* renamed from: c */
    public static final Charset f21576c = Charset.forName("UTF-8");

    /* renamed from: a */
    public final AbstractC5688b f21577a;

    /* renamed from: b */
    public volatile EnumC5687a f21578b = EnumC5687a.NONE;

    /* compiled from: HttpLoggingInterceptor.java */
    /* renamed from: tencent.ut.a$a */
    /* loaded from: classes.dex */
    public enum EnumC5687a {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* compiled from: HttpLoggingInterceptor.java */
    /* renamed from: tencent.ut.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC5688b {
        /* renamed from: a */
        void mo2985a(String str);
    }

    public HttpLoggingInterceptor(AbstractC5688b bVar) {
        this.f21577a = bVar;
    }

    /* renamed from: c */
    public static boolean m2987c(C5969f fVar) {
        try {
            C5969f fVar2 = new C5969f();
            long j = fVar.f22791b;
            fVar.m2130Q(fVar2, 0L, j < 64 ? j : 64L);
            for (int i = 0; i < 16; i++) {
                if (fVar2.mo2084A()) {
                    return true;
                }
                int r0 = fVar2.m2120r0();
                if (Character.isISOControl(r0) && !Character.isWhitespace(r0)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        String str;
        String str2;
        Long l;
        GzipSource mVar;
        Throwable th;
        int i;
        EnumC5687a aVar2 = this.f21578b;
        Request d0Var = ((RealInterceptorChain) aVar).f15039e;
        if (aVar2 == EnumC5687a.NONE) {
            return ((RealInterceptorChain) aVar).m6688a(d0Var);
        }
        boolean z = true;
        boolean z2 = aVar2 == EnumC5687a.BODY;
        boolean z3 = z2 || aVar2 == EnumC5687a.HEADERS;
        AbstractC2790h0 h0Var = d0Var.f12101d;
        if (h0Var == null) {
            z = false;
        }
        Exchange dVar = ((RealInterceptorChain) aVar).f15037c;
        RealConnection b = dVar != null ? dVar.m6978b() : null;
        StringBuilder T = outline.m3646T("--> ");
        T.append(d0Var.f12099b);
        T.append(' ');
        T.append(d0Var.f12098a);
        if (b != null) {
            StringBuilder T2 = outline.m3646T(" ");
            T2.append(b.f14030g);
            str = T2.toString();
        } else {
            str = "";
        }
        T.append(str);
        String sb = T.toString();
        if (!z3 && z) {
            StringBuilder V = outline.m3644V(sb, " (");
            V.append(h0Var.mo7567a());
            V.append("-byte body)");
            sb = V.toString();
        }
        this.f21577a.mo2985a(sb);
        if (z3) {
            if (z) {
                if (h0Var.mo7566b() != null) {
                    AbstractC5688b bVar = this.f21577a;
                    StringBuilder T3 = outline.m3646T("Content-Type: ");
                    T3.append(h0Var.mo7566b());
                    bVar.mo2985a(T3.toString());
                }
                if (h0Var.mo7567a() != -1) {
                    AbstractC5688b bVar2 = this.f21577a;
                    StringBuilder T4 = outline.m3646T("Content-Length: ");
                    T4.append(h0Var.mo7567a());
                    bVar2.mo2985a(T4.toString());
                }
            }
            C2805v vVar = d0Var.f12100c;
            int g = vVar.m7601g();
            int i2 = 0;
            while (i2 < g) {
                String d = vVar.m7604d(i2);
                if ("Content-Type".equalsIgnoreCase(d) || "Content-Length".equalsIgnoreCase(d)) {
                    i = g;
                } else {
                    AbstractC5688b bVar3 = this.f21577a;
                    StringBuilder V2 = outline.m3644V(d, ": ");
                    i = g;
                    V2.append(vVar.m7600h(i2));
                    bVar3.mo2985a(V2.toString());
                }
                i2++;
                g = i;
            }
            if (!z2 || !z) {
                AbstractC5688b bVar4 = this.f21577a;
                StringBuilder T5 = outline.m3646T("--> END ");
                T5.append(d0Var.f12099b);
                bVar4.mo2985a(T5.toString());
            } else if (m2988b(d0Var.f12100c)) {
                AbstractC5688b bVar5 = this.f21577a;
                StringBuilder T6 = outline.m3646T("--> END ");
                T6.append(d0Var.f12099b);
                T6.append(" (encoded body omitted)");
                bVar5.mo2985a(T6.toString());
            } else {
                C5969f fVar = new C5969f();
                h0Var.mo7565e(fVar);
                Charset charset = f21576c;
                MediaType b2 = h0Var.mo7566b();
                if (b2 != null) {
                    charset = b2.m7570a(charset);
                }
                this.f21577a.mo2985a("");
                if (m2987c(fVar)) {
                    this.f21577a.mo2985a(fVar.mo2071h0(charset));
                    AbstractC5688b bVar6 = this.f21577a;
                    StringBuilder T7 = outline.m3646T("--> END ");
                    T7.append(d0Var.f12099b);
                    T7.append(" (");
                    T7.append(h0Var.mo7567a());
                    T7.append("-byte body)");
                    bVar6.mo2985a(T7.toString());
                } else {
                    AbstractC5688b bVar7 = this.f21577a;
                    StringBuilder T8 = outline.m3646T("--> END ");
                    T8.append(d0Var.f12099b);
                    T8.append(" (binary ");
                    T8.append(h0Var.mo7567a());
                    T8.append("-byte body omitted)");
                    bVar7.mo2985a(T8.toString());
                }
            }
        }
        long nanoTime = System.nanoTime();
        try {
            C2793i0 a = ((RealInterceptorChain) aVar).m6688a(d0Var);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
            AbstractC2797k0 k0Var = a.f12177g;
            long s = k0Var.mo5349s();
            String str3 = s != -1 ? s + "-byte" : "unknown-length";
            AbstractC5688b bVar8 = this.f21577a;
            StringBuilder T9 = outline.m3646T("<-- ");
            T9.append(a.f12173c);
            if (a.f12174d.isEmpty()) {
                str2 = "";
            } else {
                StringBuilder P = outline.m3650P(' ');
                P.append(a.f12174d);
                str2 = P.toString();
            }
            T9.append(str2);
            T9.append(' ');
            T9.append(a.f12171a.f12098a);
            T9.append(" (");
            T9.append(millis);
            T9.append("ms");
            T9.append(!z3 ? outline.m3661E(", ", str3, " body") : "");
            T9.append(')');
            bVar8.mo2985a(T9.toString());
            if (z3) {
                C2805v vVar2 = a.f12176f;
                int g2 = vVar2.m7601g();
                for (int i3 = 0; i3 < g2; i3++) {
                    this.f21577a.mo2985a(vVar2.m7604d(i3) + ": " + vVar2.m7600h(i3));
                }
                if (!z2 || !HttpHeaders.m6693b(a)) {
                    this.f21577a.mo2985a("<-- END HTTP");
                } else if (m2988b(a.f12176f)) {
                    this.f21577a.mo2985a("<-- END HTTP (encoded body omitted)");
                } else {
                    BufferedSource T10 = k0Var.mo5350T();
                    T10.mo2074f(RecyclerView.FOREVER_NS);
                    C5969f c = T10.mo2075c();
                    if ("gzip".equalsIgnoreCase(vVar2.m7605c("Content-Encoding"))) {
                        l = Long.valueOf(c.f22791b);
                        try {
                            mVar = new GzipSource(c.clone());
                            try {
                                c = new C5969f();
                                c.mo2086k(mVar);
                                mVar.f22802d.close();
                            } catch (Throwable th2) {
                                th = th2;
                                if (mVar != null) {
                                    mVar.f22802d.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            mVar = null;
                        }
                    } else {
                        l = null;
                    }
                    Charset charset2 = f21576c;
                    MediaType Q = k0Var.mo5351Q();
                    if (Q != null) {
                        charset2 = Q.m7570a(charset2);
                    }
                    if (!m2987c(c)) {
                        this.f21577a.mo2985a("");
                        AbstractC5688b bVar9 = this.f21577a;
                        StringBuilder T11 = outline.m3646T("<-- END HTTP (binary ");
                        T11.append(c.f22791b);
                        T11.append("-byte body omitted)");
                        bVar9.mo2985a(T11.toString());
                        return a;
                    }
                    if (s != 0) {
                        this.f21577a.mo2985a("");
                        this.f21577a.mo2985a(c.clone().mo2071h0(charset2));
                    }
                    if (l != null) {
                        AbstractC5688b bVar10 = this.f21577a;
                        StringBuilder T12 = outline.m3646T("<-- END HTTP (");
                        T12.append(c.f22791b);
                        T12.append("-byte, ");
                        T12.append(l);
                        T12.append("-gzipped-byte body)");
                        bVar10.mo2985a(T12.toString());
                    } else {
                        AbstractC5688b bVar11 = this.f21577a;
                        StringBuilder T13 = outline.m3646T("<-- END HTTP (");
                        T13.append(c.f22791b);
                        T13.append("-byte body)");
                        bVar11.mo2985a(T13.toString());
                    }
                }
            }
            return a;
        } catch (Exception e) {
            this.f21577a.mo2985a("<-- HTTP FAILED: " + e);
            throw e;
        }
    }

    /* renamed from: b */
    public final boolean m2988b(C2805v vVar) {
        String c = vVar.m7605c("Content-Encoding");
        return c != null && !c.equalsIgnoreCase("identity") && !c.equalsIgnoreCase("gzip");
    }

    /* renamed from: d */
    public HttpLoggingInterceptor m2986d(EnumC5687a aVar) {
        this.f21578b = aVar;
        return this;
    }
}
