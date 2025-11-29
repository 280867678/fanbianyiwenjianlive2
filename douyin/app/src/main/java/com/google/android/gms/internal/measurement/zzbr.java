package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.d4;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class zzbr {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class c extends d4<c, a> implements n5 {
        private static final c zzi;
        private static volatile u5<c> zzj;
        private int zzc;
        private l4<e> zzd = d4.m();
        private String zze = "";
        private long zzf;
        private long zzg;
        private int zzh;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<c, a> implements n5 {
            private a() {
                super(c.zzi);
            }

            public final e a(int i) {
                return ((c) this.p0).b(i);
            }

            public final a b(int i) {
                h();
                ((c) this.p0).c(i);
                return this;
            }

            public final int k() {
                return ((c) this.p0).n();
            }

            public final String l() {
                return ((c) this.p0).o();
            }

            public final boolean m() {
                return ((c) this.p0).p();
            }

            public final long n() {
                return ((c) this.p0).q();
            }

            public final long o() {
                return ((c) this.p0).s();
            }

            public final List<e> zza() {
                return Collections.unmodifiableList(((c) this.p0).zza());
            }

            /* synthetic */ a(s0 s0Var) {
                this();
            }

            public final a a(int i, e eVar) {
                h();
                ((c) this.p0).a(i, eVar);
                return this;
            }

            public final a b(long j) {
                h();
                ((c) this.p0).b(j);
                return this;
            }

            public final a a(int i, e.a aVar) {
                h();
                ((c) this.p0).a(i, aVar);
                return this;
            }

            public final a a(e eVar) {
                h();
                ((c) this.p0).a(eVar);
                return this;
            }

            public final a a(e.a aVar) {
                h();
                ((c) this.p0).a(aVar);
                return this;
            }

            public final a a(String str) {
                h();
                ((c) this.p0).a(str);
                return this;
            }

            public final a a(long j) {
                h();
                ((c) this.p0).a(j);
                return this;
            }
        }

        static {
            c cVar = new c();
            zzi = cVar;
            d4.a(c.class, cVar);
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(int i, e eVar) {
            if (eVar != null) {
                z();
                this.zzd.set(i, eVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(int i) {
            z();
            this.zzd.remove(i);
        }

        public static a x() {
            return zzi.i();
        }

        private final void z() {
            if (!this.zzd.zza()) {
                this.zzd = d4.a(this.zzd);
            }
        }

        public final e b(int i) {
            return this.zzd.get(i);
        }

        public final int n() {
            return this.zzd.size();
        }

        public final String o() {
            return this.zze;
        }

        public final boolean p() {
            return (this.zzc & 2) != 0;
        }

        public final long q() {
            return this.zzf;
        }

        public final boolean r() {
            return (this.zzc & 4) != 0;
        }

        public final long s() {
            return this.zzg;
        }

        public final boolean v() {
            return (this.zzc & 8) != 0;
        }

        public final int w() {
            return this.zzh;
        }

        public final List<e> zza() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(long j) {
            this.zzc |= 4;
            this.zzg = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(int i, e.a aVar) {
            z();
            this.zzd.set(i, (e) aVar.u());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(e eVar) {
            if (eVar != null) {
                z();
                this.zzd.add(eVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(e.a aVar) {
            z();
            this.zzd.add((e) aVar.u());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(String str) {
            if (str != null) {
                this.zzc |= 1;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(long j) {
            this.zzc |= 2;
            this.zzf = j;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (s0.f6310a[i - 1]) {
                case 1:
                    return new c();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002\b\u0000\u0003\u0002\u0001\u0004\u0002\u0002\u0005\u0004\u0003", new Object[]{"zzc", "zzd", e.class, "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    u5<c> u5Var = zzj;
                    if (u5Var == null) {
                        synchronized (c.class) {
                            u5Var = zzj;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzi);
                                zzj = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class g extends d4<g, a> implements n5 {
        private static final g zzav;
        private static volatile u5<g> zzaw;
        private int zzaa;
        private boolean zzad;
        private int zzag;
        private int zzah;
        private int zzai;
        private long zzak;
        private long zzal;
        private int zzao;
        private zzh zzaq;
        private long zzas;
        private long zzat;
        private int zzc;
        private int zzd;
        private int zze;
        private long zzh;
        private long zzi;
        private long zzj;
        private long zzk;
        private long zzl;
        private int zzq;
        private long zzu;
        private long zzv;
        private boolean zzx;
        private long zzz;
        private l4<c> zzf = d4.m();
        private l4<j> zzg = d4.m();
        private String zzm = "";
        private String zzn = "";
        private String zzo = "";
        private String zzp = "";
        private String zzr = "";
        private String zzs = "";
        private String zzt = "";
        private String zzw = "";
        private String zzy = "";
        private String zzab = "";
        private String zzac = "";
        private l4<a> zzae = d4.m();
        private String zzaf = "";
        private String zzaj = "";
        private String zzam = "";
        private String zzan = "";
        private String zzap = "";
        private j4 zzar = d4.k();
        private String zzau = "";

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<g, a> implements n5 {
            private a() {
                super(g.zzav);
            }

            public final a a(int i) {
                h();
                ((g) this.p0).d(1);
                return this;
            }

            public final c b(int i) {
                return ((g) this.p0).b(i);
            }

            public final a c(int i) {
                h();
                ((g) this.p0).e(i);
                return this;
            }

            public final j d(int i) {
                return ((g) this.p0).c(i);
            }

            public final a e(int i) {
                h();
                ((g) this.p0).f(i);
                return this;
            }

            public final a f(int i) {
                h();
                ((g) this.p0).g(i);
                return this;
            }

            public final a g(String str) {
                h();
                ((g) this.p0).g(str);
                return this;
            }

            public final a h(String str) {
                h();
                ((g) this.p0).h(str);
                return this;
            }

            public final a i(String str) {
                h();
                ((g) this.p0).i(str);
                return this;
            }

            public final a j(String str) {
                h();
                ((g) this.p0).j(str);
                return this;
            }

            public final int k() {
                return ((g) this.p0).V();
            }

            public final a l() {
                h();
                ((g) this.p0).t0();
                return this;
            }

            public final List<j> m() {
                return Collections.unmodifiableList(((g) this.p0).W());
            }

            public final int n() {
                return ((g) this.p0).X();
            }

            public final long o() {
                return ((g) this.p0).b0();
            }

            public final long p() {
                return ((g) this.p0).d0();
            }

            public final a q() {
                h();
                ((g) this.p0).v0();
                return this;
            }

            public final a r() {
                h();
                ((g) this.p0).w0();
                return this;
            }

            public final String s() {
                return ((g) this.p0).n0();
            }

            public final a v() {
                h();
                ((g) this.p0).x0();
                return this;
            }

            public final String w() {
                return ((g) this.p0).B();
            }

            public final a x() {
                h();
                ((g) this.p0).y0();
                return this;
            }

            public final a y() {
                h();
                ((g) this.p0).z0();
                return this;
            }

            public final List<c> zza() {
                return Collections.unmodifiableList(((g) this.p0).U());
            }

            /* synthetic */ a(s0 s0Var) {
                this();
            }

            public final a b(Iterable<? extends j> iterable) {
                h();
                ((g) this.p0).b(iterable);
                return this;
            }

            public final a d(long j) {
                h();
                ((g) this.p0).d(j);
                return this;
            }

            public final a k(String str) {
                h();
                ((g) this.p0).k(str);
                return this;
            }

            public final a n(String str) {
                h();
                ((g) this.p0).n(null);
                return this;
            }

            public final a o(String str) {
                h();
                ((g) this.p0).o(str);
                return this;
            }

            public final a a(int i, c.a aVar) {
                h();
                ((g) this.p0).a(i, aVar);
                return this;
            }

            public final a c(long j) {
                h();
                ((g) this.p0).c(j);
                return this;
            }

            public final a e(long j) {
                h();
                ((g) this.p0).e(j);
                return this;
            }

            public final a f(String str) {
                h();
                ((g) this.p0).f(str);
                return this;
            }

            public final a g(long j) {
                h();
                ((g) this.p0).g(j);
                return this;
            }

            public final a h(long j) {
                h();
                ((g) this.p0).h(j);
                return this;
            }

            public final a i(long j) {
                h();
                ((g) this.p0).i(j);
                return this;
            }

            public final a j(long j) {
                h();
                ((g) this.p0).j(j);
                return this;
            }

            public final a l(String str) {
                h();
                ((g) this.p0).l(str);
                return this;
            }

            public final a b(long j) {
                h();
                ((g) this.p0).b(j);
                return this;
            }

            public final a d(String str) {
                h();
                ((g) this.p0).d(str);
                return this;
            }

            public final a k(long j) {
                h();
                ((g) this.p0).k(j);
                return this;
            }

            public final a m(String str) {
                h();
                ((g) this.p0).m(str);
                return this;
            }

            public final a a(c.a aVar) {
                h();
                ((g) this.p0).a(aVar);
                return this;
            }

            public final a c(String str) {
                h();
                ((g) this.p0).c(str);
                return this;
            }

            public final a e(String str) {
                h();
                ((g) this.p0).e(str);
                return this;
            }

            public final a f(long j) {
                h();
                ((g) this.p0).f(j);
                return this;
            }

            public final a g(int i) {
                h();
                ((g) this.p0).h(i);
                return this;
            }

            public final a h(int i) {
                h();
                ((g) this.p0).i(i);
                return this;
            }

            public final a i(int i) {
                h();
                ((g) this.p0).j(i);
                return this;
            }

            public final a l(long j) {
                h();
                ((g) this.p0).l(j);
                return this;
            }

            public final a b(String str) {
                h();
                ((g) this.p0).b(str);
                return this;
            }

            public final a d(Iterable<? extends Integer> iterable) {
                h();
                ((g) this.p0).d(iterable);
                return this;
            }

            public final a a(Iterable<? extends c> iterable) {
                h();
                ((g) this.p0).a(iterable);
                return this;
            }

            public final a c(Iterable<? extends a> iterable) {
                h();
                ((g) this.p0).c(iterable);
                return this;
            }

            public final a b(boolean z) {
                h();
                ((g) this.p0).b(z);
                return this;
            }

            public final a a(int i, j jVar) {
                h();
                ((g) this.p0).a(i, jVar);
                return this;
            }

            public final a a(j jVar) {
                h();
                ((g) this.p0).a(jVar);
                return this;
            }

            public final a a(j.a aVar) {
                h();
                ((g) this.p0).a(aVar);
                return this;
            }

            public final a a(long j) {
                h();
                ((g) this.p0).a(j);
                return this;
            }

            public final a a(String str) {
                h();
                ((g) this.p0).a(str);
                return this;
            }

            public final a a(boolean z) {
                h();
                ((g) this.p0).a(z);
                return this;
            }

            public final a a(zzh.a aVar) {
                h();
                ((g) this.p0).a(aVar);
                return this;
            }
        }

        static {
            g gVar = new g();
            zzav = gVar;
            d4.a(g.class, gVar);
        }

        private g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(int i, c.a aVar) {
            s0();
            this.zzf.set(i, (c) aVar.u());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(int i) {
            this.zzc |= 1;
            this.zze = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(int i) {
            s0();
            this.zzf.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(int i) {
            u0();
            this.zzg.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(int i) {
            this.zzc |= 1024;
            this.zzq = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h(String str) {
            if (str != null) {
                this.zzc |= 65536;
                this.zzw = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void i(String str) {
            if (str != null) {
                this.zzc |= 262144;
                this.zzy = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void j(String str) {
            if (str != null) {
                this.zzc |= 2097152;
                this.zzab = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void k(String str) {
            if (str != null) {
                this.zzc |= 4194304;
                this.zzac = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void l(String str) {
            if (str != null) {
                this.zzc |= 16777216;
                this.zzaf = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void m(String str) {
            if (str != null) {
                this.zzc |= 268435456;
                this.zzaj = str;
                return;
            }
            throw new NullPointerException();
        }

        public static a q0() {
            return zzav.i();
        }

        private final void s0() {
            if (!this.zzf.zza()) {
                this.zzf = d4.a(this.zzf);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void t0() {
            this.zzf = d4.m();
        }

        private final void u0() {
            if (!this.zzg.zza()) {
                this.zzg = d4.a(this.zzg);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void v0() {
            this.zzc &= -17;
            this.zzk = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void w0() {
            this.zzc &= -33;
            this.zzl = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void x0() {
            this.zzc &= -2097153;
            this.zzab = zzav.zzab;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void y0() {
            this.zzae = d4.m();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void z0() {
            this.zzc &= Integer.MAX_VALUE;
            this.zzam = zzav.zzam;
        }

        public final String A() {
            return this.zzab;
        }

        public final String B() {
            return this.zzac;
        }

        public final boolean C() {
            return (this.zzc & 8388608) != 0;
        }

        public final boolean D() {
            return this.zzad;
        }

        public final List<a> E() {
            return this.zzae;
        }

        public final String F() {
            return this.zzaf;
        }

        public final boolean G() {
            return (this.zzc & 33554432) != 0;
        }

        public final int H() {
            return this.zzag;
        }

        public final String I() {
            return this.zzaj;
        }

        public final boolean J() {
            return (this.zzc & 536870912) != 0;
        }

        public final long K() {
            return this.zzak;
        }

        public final boolean L() {
            return (this.zzc & 1073741824) != 0;
        }

        public final long M() {
            return this.zzal;
        }

        public final String N() {
            return this.zzam;
        }

        public final boolean O() {
            return (this.zzd & 2) != 0;
        }

        public final int P() {
            return this.zze;
        }

        public final int Q() {
            return this.zzao;
        }

        public final String R() {
            return this.zzap;
        }

        public final boolean S() {
            return (this.zzd & 16) != 0;
        }

        public final long T() {
            return this.zzas;
        }

        public final List<c> U() {
            return this.zzf;
        }

        public final int V() {
            return this.zzf.size();
        }

        public final List<j> W() {
            return this.zzg;
        }

        public final int X() {
            return this.zzg.size();
        }

        public final boolean Y() {
            return (this.zzc & 2) != 0;
        }

        public final long Z() {
            return this.zzh;
        }

        public final boolean a0() {
            return (this.zzc & 4) != 0;
        }

        public final c b(int i) {
            return this.zzf.get(i);
        }

        public final long b0() {
            return this.zzi;
        }

        public final j c(int i) {
            return this.zzg.get(i);
        }

        public final boolean c0() {
            return (this.zzc & 8) != 0;
        }

        public final long d0() {
            return this.zzj;
        }

        public final boolean e0() {
            return (this.zzc & 16) != 0;
        }

        public final long f0() {
            return this.zzk;
        }

        public final boolean g0() {
            return (this.zzc & 32) != 0;
        }

        public final long h0() {
            return this.zzl;
        }

        public final String i0() {
            return this.zzm;
        }

        public final String j0() {
            return this.zzn;
        }

        public final boolean k0() {
            return (this.zzc & 1024) != 0;
        }

        public final int l0() {
            return this.zzq;
        }

        public final String m0() {
            return this.zzr;
        }

        public final long n() {
            return this.zzu;
        }

        public final String n0() {
            return this.zzs;
        }

        public final boolean o() {
            return (this.zzc & 32768) != 0;
        }

        public final String o0() {
            return this.zzt;
        }

        public final long p() {
            return this.zzv;
        }

        public final boolean p0() {
            return (this.zzc & 16384) != 0;
        }

        public final String q() {
            return this.zzw;
        }

        public final boolean r() {
            return (this.zzc & 131072) != 0;
        }

        public final boolean s() {
            return this.zzx;
        }

        public final String t() {
            return this.zzo;
        }

        public final String u() {
            return this.zzp;
        }

        public final String v() {
            return this.zzy;
        }

        public final boolean w() {
            return (this.zzc & 524288) != 0;
        }

        public final long x() {
            return this.zzz;
        }

        public final boolean y() {
            return (this.zzc & 1048576) != 0;
        }

        public final int z() {
            return this.zzaa;
        }

        public final boolean zza() {
            return (this.zzc & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(Iterable<? extends j> iterable) {
            u0();
            m2.a(iterable, this.zzg);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(long j) {
            this.zzc |= 8;
            this.zzj = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void n(String str) {
            if (str != null) {
                this.zzc |= Integer.MIN_VALUE;
                this.zzam = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void o(String str) {
            if (str != null) {
                this.zzd |= 4;
                this.zzap = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(c.a aVar) {
            s0();
            this.zzf.add((c) aVar.u());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(long j) {
            this.zzc |= 16;
            this.zzk = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(long j) {
            this.zzc |= 32;
            this.zzl = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(String str) {
            if (str != null) {
                this.zzc |= 4096;
                this.zzs = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(String str) {
            if (str != null) {
                this.zzc |= 8192;
                this.zzt = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(long j) {
            this.zzc |= 4;
            this.zzi = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(String str) {
            if (str != null) {
                this.zzc |= 256;
                this.zzo = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h(long j) {
            this.zzc |= 524288;
            this.zzz = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void i(int i) {
            this.zzc |= 33554432;
            this.zzag = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void j(long j) {
            this.zzc |= 1073741824;
            this.zzal = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void k(long j) {
            this.zzd |= 16;
            this.zzas = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void l(long j) {
            this.zzd |= 32;
            this.zzat = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(Iterable<? extends c> iterable) {
            s0();
            m2.a(iterable, this.zzf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(String str) {
            if (str != null) {
                this.zzc |= 512;
                this.zzp = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(String str) {
            if (str != null) {
                this.zzc |= 2048;
                this.zzr = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(String str) {
            if (str != null) {
                this.zzc |= 128;
                this.zzn = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(long j) {
            this.zzc |= 16384;
            this.zzu = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(long j) {
            this.zzc |= 32768;
            this.zzv = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h(int i) {
            this.zzc |= 1048576;
            this.zzaa = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void i(long j) {
            this.zzc |= 536870912;
            this.zzak = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void j(int i) {
            this.zzd |= 2;
            this.zzao = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(int i, j jVar) {
            if (jVar != null) {
                u0();
                this.zzg.set(i, jVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(Iterable<? extends a> iterable) {
            if (!this.zzae.zza()) {
                this.zzae = d4.a(this.zzae);
            }
            m2.a(iterable, this.zzae);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(Iterable<? extends Integer> iterable) {
            if (!this.zzar.zza()) {
                j4 j4Var = this.zzar;
                int size = j4Var.size();
                this.zzar = j4Var.h(size == 0 ? 10 : size << 1);
            }
            m2.a(iterable, this.zzar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(boolean z) {
            this.zzc |= 8388608;
            this.zzad = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(j jVar) {
            if (jVar != null) {
                u0();
                this.zzg.add(jVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(j.a aVar) {
            u0();
            this.zzg.add((j) aVar.u());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(long j) {
            this.zzc |= 2;
            this.zzh = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(String str) {
            if (str != null) {
                this.zzc |= 64;
                this.zzm = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(boolean z) {
            this.zzc |= 131072;
            this.zzx = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(zzh.a aVar) {
            this.zzaq = (zzh) aVar.u();
            this.zzd |= 8;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (s0.f6310a[i - 1]) {
                case 1:
                    return new g();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzav, "\u0001+\u0000\u0002\u00012+\u0000\u0004\u0000\u0001\u0004\u0000\u0002\u001b\u0003\u001b\u0004\u0002\u0001\u0005\u0002\u0002\u0006\u0002\u0003\u0007\u0002\u0005\b\b\u0006\t\b\u0007\n\b\b\u000b\b\t\f\u0004\n\r\b\u000b\u000e\b\f\u0010\b\r\u0011\u0002\u000e\u0012\u0002\u000f\u0013\b\u0010\u0014\u0007\u0011\u0015\b\u0012\u0016\u0002\u0013\u0017\u0004\u0014\u0018\b\u0015\u0019\b\u0016\u001a\u0002\u0004\u001c\u0007\u0017\u001d\u001b\u001e\b\u0018\u001f\u0004\u0019 \u0004\u001a!\u0004\u001b\"\b\u001c#\u0002\u001d$\u0002\u001e%\b\u001f&\b '\u0004!)\b\",\t#-\u001d.\u0002$/\u0002%2\b&", new Object[]{"zzc", "zzd", "zze", "zzf", c.class, "zzg", j.class, "zzh", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaa", "zzab", "zzac", "zzk", "zzad", "zzae", a.class, "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau"});
                case 4:
                    return zzav;
                case 5:
                    u5<g> u5Var = zzaw;
                    if (u5Var == null) {
                        synchronized (g.class) {
                            u5Var = zzaw;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzav);
                                zzaw = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class a extends d4<a, C0231a> implements n5 {
        private static final a zzh;
        private static volatile u5<a> zzi;
        private int zzc;
        private int zzd;
        private h zze;
        private h zzf;
        private boolean zzg;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0231a extends d4.b<a, C0231a> implements n5 {
            private C0231a() {
                super(a.zzh);
            }

            public final C0231a a(int i) {
                h();
                ((a) this.p0).b(i);
                return this;
            }

            public final h k() {
                return ((a) this.p0).q();
            }

            public final boolean zza() {
                return ((a) this.p0).p();
            }

            /* synthetic */ C0231a(s0 s0Var) {
                this();
            }

            public final C0231a a(h.a aVar) {
                h();
                ((a) this.p0).a(aVar);
                return this;
            }

            public final C0231a a(h hVar) {
                h();
                ((a) this.p0).a(hVar);
                return this;
            }

            public final C0231a a(boolean z) {
                h();
                ((a) this.p0).a(z);
                return this;
            }
        }

        static {
            a aVar = new a();
            zzh = aVar;
            d4.a(a.class, aVar);
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(h.a aVar) {
            this.zze = (h) aVar.u();
            this.zzc |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        public static C0231a v() {
            return zzh.i();
        }

        public final int n() {
            return this.zzd;
        }

        public final h o() {
            h hVar = this.zze;
            return hVar == null ? h.x() : hVar;
        }

        public final boolean p() {
            return (this.zzc & 4) != 0;
        }

        public final h q() {
            h hVar = this.zzf;
            return hVar == null ? h.x() : hVar;
        }

        public final boolean r() {
            return (this.zzc & 8) != 0;
        }

        public final boolean s() {
            return this.zzg;
        }

        public final boolean zza() {
            return (this.zzc & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(h hVar) {
            if (hVar != null) {
                this.zzf = hVar;
                this.zzc |= 4;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(boolean z) {
            this.zzc |= 8;
            this.zzg = z;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (s0.f6310a[i - 1]) {
                case 1:
                    return new a();
                case 2:
                    return new C0231a(null);
                case 3:
                    return d4.a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0000\u0002\t\u0001\u0003\t\u0002\u0004\u0007\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    u5<a> u5Var = zzi;
                    if (u5Var == null) {
                        synchronized (a.class) {
                            u5Var = zzi;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzh);
                                zzi = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class b extends d4<b, a> implements n5 {
        private static final b zzf;
        private static volatile u5<b> zzg;
        private int zzc;
        private int zzd;
        private long zze;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<b, a> implements n5 {
            private a() {
                super(b.zzf);
            }

            public final a a(int i) {
                h();
                ((b) this.p0).b(i);
                return this;
            }

            /* synthetic */ a(s0 s0Var) {
                this();
            }

            public final a a(long j) {
                h();
                ((b) this.p0).a(j);
                return this;
            }
        }

        static {
            b bVar = new b();
            zzf = bVar;
            d4.a(b.class, bVar);
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(long j) {
            this.zzc |= 2;
            this.zze = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        public static a q() {
            return zzf.i();
        }

        public final int n() {
            return this.zzd;
        }

        public final boolean o() {
            return (this.zzc & 2) != 0;
        }

        public final long p() {
            return this.zze;
        }

        public final boolean zza() {
            return (this.zzc & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (s0.f6310a[i - 1]) {
                case 1:
                    return new b();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0002\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    u5<b> u5Var = zzg;
                    if (u5Var == null) {
                        synchronized (b.class) {
                            u5Var = zzg;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzf);
                                zzg = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class h extends d4<h, a> implements n5 {
        private static final h zzg;
        private static volatile u5<h> zzh;
        private m4 zzc = d4.l();
        private m4 zzd = d4.l();
        private l4<b> zze = d4.m();
        private l4<i> zzf = d4.m();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<h, a> implements n5 {
            private a() {
                super(h.zzg);
            }

            public final a a(Iterable<? extends Long> iterable) {
                h();
                ((h) this.p0).a(iterable);
                return this;
            }

            public final a b(Iterable<? extends Long> iterable) {
                h();
                ((h) this.p0).b(iterable);
                return this;
            }

            public final a c(Iterable<? extends b> iterable) {
                h();
                ((h) this.p0).c(iterable);
                return this;
            }

            public final a d(Iterable<? extends i> iterable) {
                h();
                ((h) this.p0).d(iterable);
                return this;
            }

            public final a k() {
                h();
                ((h) this.p0).A();
                return this;
            }

            public final a zza() {
                h();
                ((h) this.p0).z();
                return this;
            }

            /* synthetic */ a(s0 s0Var) {
                this();
            }

            public final a a(int i) {
                h();
                ((h) this.p0).d(i);
                return this;
            }

            public final a b(int i) {
                h();
                ((h) this.p0).e(i);
                return this;
            }
        }

        static {
            h hVar = new h();
            zzg = hVar;
            d4.a(h.class, hVar);
        }

        private h() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void A() {
            this.zzd = d4.l();
        }

        private final void B() {
            if (!this.zze.zza()) {
                this.zze = d4.a(this.zze);
            }
        }

        private final void C() {
            if (!this.zzf.zza()) {
                this.zzf = d4.a(this.zzf);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(Iterable<? extends Long> iterable) {
            if (!this.zzc.zza()) {
                this.zzc = d4.a(this.zzc);
            }
            m2.a(iterable, this.zzc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(Iterable<? extends Long> iterable) {
            if (!this.zzd.zza()) {
                this.zzd = d4.a(this.zzd);
            }
            m2.a(iterable, this.zzd);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(Iterable<? extends b> iterable) {
            B();
            m2.a(iterable, this.zze);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(int i) {
            B();
            this.zze.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(int i) {
            C();
            this.zzf.remove(i);
        }

        public static a w() {
            return zzg.i();
        }

        public static h x() {
            return zzg;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void z() {
            this.zzc = d4.l();
        }

        public final int n() {
            return this.zzc.size();
        }

        public final List<Long> o() {
            return this.zzd;
        }

        public final int p() {
            return this.zzd.size();
        }

        public final List<b> q() {
            return this.zze;
        }

        public final int r() {
            return this.zze.size();
        }

        public final List<i> s() {
            return this.zzf;
        }

        public final int v() {
            return this.zzf.size();
        }

        public final List<Long> zza() {
            return this.zzc;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(Iterable<? extends i> iterable) {
            C();
            m2.a(iterable, this.zzf);
        }

        public final i c(int i) {
            return this.zzf.get(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (s0.f6310a[i - 1]) {
                case 1:
                    return new h();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzg, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzc", "zzd", "zze", b.class, "zzf", i.class});
                case 4:
                    return zzg;
                case 5:
                    u5<h> u5Var = zzh;
                    if (u5Var == null) {
                        synchronized (h.class) {
                            u5Var = zzh;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzg);
                                zzh = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final b b(int i) {
            return this.zze.get(i);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class i extends d4<i, a> implements n5 {
        private static final i zzf;
        private static volatile u5<i> zzg;
        private int zzc;
        private int zzd;
        private m4 zze = d4.l();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<i, a> implements n5 {
            private a() {
                super(i.zzf);
            }

            public final a a(int i) {
                h();
                ((i) this.p0).c(i);
                return this;
            }

            public final a zza() {
                h();
                ((i) this.p0).v();
                return this;
            }

            /* synthetic */ a(s0 s0Var) {
                this();
            }

            public final a a(long j) {
                h();
                ((i) this.p0).a(j);
                return this;
            }

            public final a a(Iterable<? extends Long> iterable) {
                h();
                ((i) this.p0).a(iterable);
                return this;
            }
        }

        static {
            i iVar = new i();
            zzf = iVar;
            d4.a(i.class, iVar);
        }

        private i() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(long j) {
            s();
            this.zze.m(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        public static a q() {
            return zzf.i();
        }

        private final void s() {
            if (!this.zze.zza()) {
                this.zze = d4.a(this.zze);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void v() {
            this.zze = d4.l();
        }

        public final long b(int i) {
            return this.zze.h(i);
        }

        public final int n() {
            return this.zzd;
        }

        public final List<Long> o() {
            return this.zze;
        }

        public final int p() {
            return this.zze.size();
        }

        public final boolean zza() {
            return (this.zzc & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(Iterable<? extends Long> iterable) {
            s();
            m2.a(iterable, this.zze);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (s0.f6310a[i - 1]) {
                case 1:
                    return new i();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0004\u0000\u0002\u0014", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    u5<i> u5Var = zzg;
                    if (u5Var == null) {
                        synchronized (i.class) {
                            u5Var = zzg;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzf);
                                zzg = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class j extends d4<j, a> implements n5 {
        private static final j zzj;
        private static volatile u5<j> zzk;
        private int zzc;
        private long zzd;
        private String zze = "";
        private String zzf = "";
        private long zzg;
        private float zzh;
        private double zzi;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<j, a> implements n5 {
            private a() {
                super(j.zzj);
            }

            public final a a(long j) {
                h();
                ((j) this.p0).a(j);
                return this;
            }

            public final a b(String str) {
                h();
                ((j) this.p0).b(str);
                return this;
            }

            public final a k() {
                h();
                ((j) this.p0).A();
                return this;
            }

            public final a l() {
                h();
                ((j) this.p0).B();
                return this;
            }

            public final a zza() {
                h();
                ((j) this.p0).z();
                return this;
            }

            /* synthetic */ a(s0 s0Var) {
                this();
            }

            public final a a(String str) {
                h();
                ((j) this.p0).a(str);
                return this;
            }

            public final a b(long j) {
                h();
                ((j) this.p0).b(j);
                return this;
            }

            public final a a(double d2) {
                h();
                ((j) this.p0).a(d2);
                return this;
            }
        }

        static {
            j jVar = new j();
            zzj = jVar;
            d4.a(j.class, jVar);
        }

        private j() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void A() {
            this.zzc &= -9;
            this.zzg = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void B() {
            this.zzc &= -33;
            this.zzi = 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(long j) {
            this.zzc |= 1;
            this.zzd = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(String str) {
            if (str != null) {
                this.zzc |= 4;
                this.zzf = str;
                return;
            }
            throw new NullPointerException();
        }

        public static a x() {
            return zzj.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void z() {
            this.zzc &= -5;
            this.zzf = zzj.zzf;
        }

        public final long n() {
            return this.zzd;
        }

        public final String o() {
            return this.zze;
        }

        public final boolean p() {
            return (this.zzc & 4) != 0;
        }

        public final String q() {
            return this.zzf;
        }

        public final boolean r() {
            return (this.zzc & 8) != 0;
        }

        public final long s() {
            return this.zzg;
        }

        public final boolean v() {
            return (this.zzc & 32) != 0;
        }

        public final double w() {
            return this.zzi;
        }

        public final boolean zza() {
            return (this.zzc & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(String str) {
            if (str != null) {
                this.zzc |= 2;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(long j) {
            this.zzc |= 8;
            this.zzg = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(double d2) {
            this.zzc |= 32;
            this.zzi = d2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (s0.f6310a[i - 1]) {
                case 1:
                    return new j();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0002\u0000\u0002\b\u0001\u0003\b\u0002\u0004\u0002\u0003\u0005\u0001\u0004\u0006\u0000\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    u5<j> u5Var = zzk;
                    if (u5Var == null) {
                        synchronized (j.class) {
                            u5Var = zzk;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzj);
                                zzk = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class d extends d4<d, a> implements n5 {
        private static final d zzf;
        private static volatile u5<d> zzg;
        private int zzc;
        private String zzd = "";
        private long zze;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<d, a> implements n5 {
            private a() {
                super(d.zzf);
            }

            public final a a(String str) {
                h();
                ((d) this.p0).a(str);
                return this;
            }

            /* synthetic */ a(s0 s0Var) {
                this();
            }

            public final a a(long j) {
                h();
                ((d) this.p0).a(j);
                return this;
            }
        }

        static {
            d dVar = new d();
            zzf = dVar;
            d4.a(d.class, dVar);
        }

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(String str) {
            if (str != null) {
                this.zzc |= 1;
                this.zzd = str;
                return;
            }
            throw new NullPointerException();
        }

        public static a zza() {
            return zzf.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(long j) {
            this.zzc |= 2;
            this.zze = j;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (s0.f6310a[i - 1]) {
                case 1:
                    return new d();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\b\u0000\u0002\u0002\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    u5<d> u5Var = zzg;
                    if (u5Var == null) {
                        synchronized (d.class) {
                            u5Var = zzg;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzf);
                                zzg = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class e extends d4<e, a> implements n5 {
        private static final e zzi;
        private static volatile u5<e> zzj;
        private int zzc;
        private String zzd = "";
        private String zze = "";
        private long zzf;
        private float zzg;
        private double zzh;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<e, a> implements n5 {
            private a() {
                super(e.zzi);
            }

            public final a a(String str) {
                h();
                ((e) this.p0).a(str);
                return this;
            }

            public final a b(String str) {
                h();
                ((e) this.p0).b(str);
                return this;
            }

            public final a k() {
                h();
                ((e) this.p0).y();
                return this;
            }

            public final a l() {
                h();
                ((e) this.p0).z();
                return this;
            }

            public final a zza() {
                h();
                ((e) this.p0).x();
                return this;
            }

            /* synthetic */ a(s0 s0Var) {
                this();
            }

            public final a a(long j) {
                h();
                ((e) this.p0).a(j);
                return this;
            }

            public final a a(double d2) {
                h();
                ((e) this.p0).a(d2);
                return this;
            }
        }

        static {
            e eVar = new e();
            zzi = eVar;
            d4.a(e.class, eVar);
        }

        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(String str) {
            if (str != null) {
                this.zzc |= 1;
                this.zzd = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(String str) {
            if (str != null) {
                this.zzc |= 2;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        public static a v() {
            return zzi.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void x() {
            this.zzc &= -3;
            this.zze = zzi.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void y() {
            this.zzc &= -5;
            this.zzf = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void z() {
            this.zzc &= -17;
            this.zzh = 0.0d;
        }

        public final boolean n() {
            return (this.zzc & 2) != 0;
        }

        public final String o() {
            return this.zze;
        }

        public final boolean p() {
            return (this.zzc & 4) != 0;
        }

        public final long q() {
            return this.zzf;
        }

        public final boolean r() {
            return (this.zzc & 16) != 0;
        }

        public final double s() {
            return this.zzh;
        }

        public final String zza() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(long j) {
            this.zzc |= 4;
            this.zzf = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(double d2) {
            this.zzc |= 16;
            this.zzh = d2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (s0.f6310a[i - 1]) {
                case 1:
                    return new e();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0001\u0003\u0005\u0000\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    u5<e> u5Var = zzj;
                    if (u5Var == null) {
                        synchronized (e.class) {
                            u5Var = zzj;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzi);
                                zzj = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class f extends d4<f, a> implements n5 {
        private static final f zzd;
        private static volatile u5<f> zze;
        private l4<g> zzc = d4.m();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<f, a> implements n5 {
            private a() {
                super(f.zzd);
            }

            public final g a(int i) {
                return ((f) this.p0).b(0);
            }

            /* synthetic */ a(s0 s0Var) {
                this();
            }

            public final a a(g.a aVar) {
                h();
                ((f) this.p0).a(aVar);
                return this;
            }
        }

        static {
            f fVar = new f();
            zzd = fVar;
            d4.a(f.class, fVar);
        }

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(g.a aVar) {
            if (!this.zzc.zza()) {
                this.zzc = d4.a(this.zzc);
            }
            this.zzc.add((g) aVar.u());
        }

        public static a n() {
            return zzd.i();
        }

        public final g b(int i) {
            return this.zzc.get(0);
        }

        public final List<g> zza() {
            return this.zzc;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (s0.f6310a[i - 1]) {
                case 1:
                    return new f();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", g.class});
                case 4:
                    return zzd;
                case 5:
                    u5<f> u5Var = zze;
                    if (u5Var == null) {
                        synchronized (f.class) {
                            u5Var = zze;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzd);
                                zze = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class zzh extends d4<zzh, a> implements n5 {
        private static final zzh zzf;
        private static volatile u5<zzh> zzg;
        private int zzc;
        private int zzd = 1;
        private l4<d> zze = d4.m();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<zzh, a> implements n5 {
            private a() {
                super(zzh.zzf);
            }

            public final a a(d.a aVar) {
                h();
                ((zzh) this.p0).a(aVar);
                return this;
            }

            /* synthetic */ a(s0 s0Var) {
                this();
            }
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public enum zza implements i4 {
            RADS(1),
            PROVISIONING(2);
            
            private static final h4<zza> q0 = new u0();
            private final int zzd;

            zza(int i) {
                this.zzd = i;
            }

            public static k4 zzb() {
                return t0.f6321a;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + Typography.greater;
            }

            @Override // com.google.android.gms.internal.measurement.i4
            public final int zza() {
                return this.zzd;
            }

            public static zza zza(int i) {
                if (i == 1) {
                    return RADS;
                }
                if (i != 2) {
                    return null;
                }
                return PROVISIONING;
            }
        }

        static {
            zzh zzhVar = new zzh();
            zzf = zzhVar;
            d4.a(zzh.class, zzhVar);
        }

        private zzh() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(d.a aVar) {
            if (!this.zze.zza()) {
                this.zze = d4.a(this.zze);
            }
            this.zze.add((d) aVar.u());
        }

        public static a zza() {
            return zzf.i();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (s0.f6310a[i - 1]) {
                case 1:
                    return new zzh();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0000\u0002\u001b", new Object[]{"zzc", "zzd", zza.zzb(), "zze", d.class});
                case 4:
                    return zzf;
                case 5:
                    u5<zzh> u5Var = zzg;
                    if (u5Var == null) {
                        synchronized (zzh.class) {
                            u5Var = zzg;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzf);
                                zzg = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }
}
