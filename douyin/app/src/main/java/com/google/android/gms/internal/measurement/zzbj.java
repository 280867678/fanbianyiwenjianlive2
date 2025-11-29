package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.d4;
import java.util.List;
import kotlin.text.Typography;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class zzbj {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class zzd extends d4<zzd, a> implements n5 {
        private static final zzd zzi;
        private static volatile u5<zzd> zzj;
        private int zzc;
        private int zzd;
        private boolean zze;
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<zzd, a> implements n5 {
            private a() {
                super(zzd.zzi);
            }

            /* synthetic */ a(l0 l0Var) {
                this();
            }
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public enum zza implements i4 {
            UNKNOWN_COMPARISON_TYPE(0),
            LESS_THAN(1),
            GREATER_THAN(2),
            EQUAL(3),
            BETWEEN(4);
            
            private static final h4<zza> o0 = new n0();
            private final int zzg;

            zza(int i) {
                this.zzg = i;
            }

            public static k4 zzb() {
                return m0.f6264a;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + Typography.greater;
            }

            @Override // com.google.android.gms.internal.measurement.i4
            public final int zza() {
                return this.zzg;
            }

            public static zza zza(int i) {
                if (i == 0) {
                    return UNKNOWN_COMPARISON_TYPE;
                }
                if (i == 1) {
                    return LESS_THAN;
                }
                if (i == 2) {
                    return GREATER_THAN;
                }
                if (i == 3) {
                    return EQUAL;
                }
                if (i != 4) {
                    return null;
                }
                return BETWEEN;
            }
        }

        static {
            zzd zzdVar = new zzd();
            zzi = zzdVar;
            d4.a(zzd.class, zzdVar);
        }

        private zzd() {
        }

        public static zzd y() {
            return zzi;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (l0.f6256a[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\f\u0000\u0002\u0007\u0001\u0003\b\u0002\u0004\b\u0003\u0005\b\u0004", new Object[]{"zzc", "zzd", zza.zzb(), "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    u5<zzd> u5Var = zzj;
                    if (u5Var == null) {
                        synchronized (zzd.class) {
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

        public final zza n() {
            zza zza2 = zza.zza(this.zzd);
            return zza2 == null ? zza.UNKNOWN_COMPARISON_TYPE : zza2;
        }

        public final boolean o() {
            return (this.zzc & 2) != 0;
        }

        public final boolean p() {
            return this.zze;
        }

        public final boolean q() {
            return (this.zzc & 4) != 0;
        }

        public final String r() {
            return this.zzf;
        }

        public final boolean s() {
            return (this.zzc & 8) != 0;
        }

        public final String v() {
            return this.zzg;
        }

        public final boolean w() {
            return (this.zzc & 16) != 0;
        }

        public final String x() {
            return this.zzh;
        }

        public final boolean zza() {
            return (this.zzc & 1) != 0;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class zzf extends d4<zzf, a> implements n5 {
        private static final zzf zzh;
        private static volatile u5<zzf> zzi;
        private int zzc;
        private int zzd;
        private boolean zzf;
        private String zze = "";
        private l4<String> zzg = d4.m();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<zzf, a> implements n5 {
            private a() {
                super(zzf.zzh);
            }

            /* synthetic */ a(l0 l0Var) {
                this();
            }
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public enum zzb implements i4 {
            UNKNOWN_MATCH_TYPE(0),
            REGEXP(1),
            BEGINS_WITH(2),
            ENDS_WITH(3),
            PARTIAL(4),
            EXACT(5),
            IN_LIST(6);
            
            private static final h4<zzb> o0 = new o0();
            private final int zzi;

            zzb(int i) {
                this.zzi = i;
            }

            public static k4 zzb() {
                return q0.f6287a;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzi + " name=" + name() + Typography.greater;
            }

            @Override // com.google.android.gms.internal.measurement.i4
            public final int zza() {
                return this.zzi;
            }

            public static zzb zza(int i) {
                switch (i) {
                    case 0:
                        return UNKNOWN_MATCH_TYPE;
                    case 1:
                        return REGEXP;
                    case 2:
                        return BEGINS_WITH;
                    case 3:
                        return ENDS_WITH;
                    case 4:
                        return PARTIAL;
                    case 5:
                        return EXACT;
                    case 6:
                        return IN_LIST;
                    default:
                        return null;
                }
            }
        }

        static {
            zzf zzfVar = new zzf();
            zzh = zzfVar;
            d4.a(zzf.class, zzfVar);
        }

        private zzf() {
        }

        public static zzf w() {
            return zzh;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (l0.f6256a[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\f\u0000\u0002\b\u0001\u0003\u0007\u0002\u0004\u001a", new Object[]{"zzc", "zzd", zzb.zzb(), "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    u5<zzf> u5Var = zzi;
                    if (u5Var == null) {
                        synchronized (zzf.class) {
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

        public final zzb n() {
            zzb zza = zzb.zza(this.zzd);
            return zza == null ? zzb.UNKNOWN_MATCH_TYPE : zza;
        }

        public final boolean o() {
            return (this.zzc & 2) != 0;
        }

        public final String p() {
            return this.zze;
        }

        public final boolean q() {
            return (this.zzc & 4) != 0;
        }

        public final boolean r() {
            return this.zzf;
        }

        public final List<String> s() {
            return this.zzg;
        }

        public final int v() {
            return this.zzg.size();
        }

        public final boolean zza() {
            return (this.zzc & 1) != 0;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class b extends d4<b, a> implements n5 {
        private static final b zzl;
        private static volatile u5<b> zzm;
        private int zzc;
        private int zzd;
        private String zze = "";
        private l4<c> zzf = d4.m();
        private boolean zzg;
        private zzd zzh;
        private boolean zzi;
        private boolean zzj;
        private boolean zzk;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<b, a> implements n5 {
            private a() {
                super(b.zzl);
            }

            public final a a(String str) {
                h();
                ((b) this.p0).a(str);
                return this;
            }

            public final int k() {
                return ((b) this.p0).q();
            }

            public final String zza() {
                return ((b) this.p0).o();
            }

            /* synthetic */ a(l0 l0Var) {
                this();
            }

            public final c a(int i) {
                return ((b) this.p0).b(i);
            }

            public final a a(int i, c cVar) {
                h();
                ((b) this.p0).a(i, cVar);
                return this;
            }
        }

        static {
            b bVar = new b();
            zzl = bVar;
            d4.a(b.class, bVar);
        }

        private b() {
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

        public static a z() {
            return zzl.i();
        }

        public final c b(int i) {
            return this.zzf.get(i);
        }

        public final int n() {
            return this.zzd;
        }

        public final String o() {
            return this.zze;
        }

        public final List<c> p() {
            return this.zzf;
        }

        public final int q() {
            return this.zzf.size();
        }

        public final boolean r() {
            return (this.zzc & 8) != 0;
        }

        public final zzd s() {
            zzd zzdVar = this.zzh;
            return zzdVar == null ? zzd.y() : zzdVar;
        }

        public final boolean v() {
            return this.zzi;
        }

        public final boolean w() {
            return this.zzj;
        }

        public final boolean x() {
            return (this.zzc & 64) != 0;
        }

        public final boolean y() {
            return this.zzk;
        }

        public final boolean zza() {
            return (this.zzc & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(int i, c cVar) {
            if (cVar != null) {
                if (!this.zzf.zza()) {
                    this.zzf = d4.a(this.zzf);
                }
                this.zzf.set(i, cVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (l0.f6256a[i - 1]) {
                case 1:
                    return new b();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u001b\u0004\u0007\u0002\u0005\t\u0003\u0006\u0007\u0004\u0007\u0007\u0005\b\u0007\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", c.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
                case 4:
                    return zzl;
                case 5:
                    u5<b> u5Var = zzm;
                    if (u5Var == null) {
                        synchronized (b.class) {
                            u5Var = zzm;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzl);
                                zzm = u5Var;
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
    public static final class c extends d4<c, a> implements n5 {
        private static final c zzh;
        private static volatile u5<c> zzi;
        private int zzc;
        private zzf zzd;
        private zzd zze;
        private boolean zzf;
        private String zzg = "";

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<c, a> implements n5 {
            private a() {
                super(c.zzh);
            }

            public final a a(String str) {
                h();
                ((c) this.p0).a(str);
                return this;
            }

            /* synthetic */ a(l0 l0Var) {
                this();
            }
        }

        static {
            c cVar = new c();
            zzh = cVar;
            d4.a(c.class, cVar);
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(String str) {
            if (str != null) {
                this.zzc |= 8;
                this.zzg = str;
                return;
            }
            throw new NullPointerException();
        }

        public static c v() {
            return zzh;
        }

        public final zzf n() {
            zzf zzfVar = this.zzd;
            return zzfVar == null ? zzf.w() : zzfVar;
        }

        public final boolean o() {
            return (this.zzc & 2) != 0;
        }

        public final zzd p() {
            zzd zzdVar = this.zze;
            return zzdVar == null ? zzd.y() : zzdVar;
        }

        public final boolean q() {
            return (this.zzc & 4) != 0;
        }

        public final boolean r() {
            return this.zzf;
        }

        public final String s() {
            return this.zzg;
        }

        public final boolean zza() {
            return (this.zzc & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (l0.f6256a[i - 1]) {
                case 1:
                    return new c();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0000\u0002\t\u0001\u0003\u0007\u0002\u0004\b\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    u5<c> u5Var = zzi;
                    if (u5Var == null) {
                        synchronized (c.class) {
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
    public static final class d extends d4<d, a> implements n5 {
        private static final d zzj;
        private static volatile u5<d> zzk;
        private int zzc;
        private int zzd;
        private String zze = "";
        private c zzf;
        private boolean zzg;
        private boolean zzh;
        private boolean zzi;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<d, a> implements n5 {
            private a() {
                super(d.zzj);
            }

            public final a a(String str) {
                h();
                ((d) this.p0).a(str);
                return this;
            }

            /* synthetic */ a(l0 l0Var) {
                this();
            }
        }

        static {
            d dVar = new d();
            zzj = dVar;
            d4.a(d.class, dVar);
        }

        private d() {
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

        public static a w() {
            return zzj.i();
        }

        public final int n() {
            return this.zzd;
        }

        public final String o() {
            return this.zze;
        }

        public final c p() {
            c cVar = this.zzf;
            return cVar == null ? c.v() : cVar;
        }

        public final boolean q() {
            return this.zzg;
        }

        public final boolean r() {
            return this.zzh;
        }

        public final boolean s() {
            return (this.zzc & 32) != 0;
        }

        public final boolean v() {
            return this.zzi;
        }

        public final boolean zza() {
            return (this.zzc & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (l0.f6256a[i - 1]) {
                case 1:
                    return new d();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\t\u0002\u0004\u0007\u0003\u0005\u0007\u0004\u0006\u0007\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    u5<d> u5Var = zzk;
                    if (u5Var == null) {
                        synchronized (d.class) {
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
    public static final class a extends d4<a, C0230a> implements n5 {
        private static final a zzi;
        private static volatile u5<a> zzj;
        private int zzc;
        private int zzd;
        private l4<d> zze = d4.m();
        private l4<b> zzf = d4.m();
        private boolean zzg;
        private boolean zzh;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbj$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0230a extends d4.b<a, C0230a> implements n5 {
            private C0230a() {
                super(a.zzi);
            }

            public final d a(int i) {
                return ((a) this.p0).b(i);
            }

            public final b b(int i) {
                return ((a) this.p0).c(i);
            }

            public final int k() {
                return ((a) this.p0).r();
            }

            public final int zza() {
                return ((a) this.p0).p();
            }

            /* synthetic */ C0230a(l0 l0Var) {
                this();
            }

            public final C0230a a(int i, d.a aVar) {
                h();
                ((a) this.p0).a(i, aVar);
                return this;
            }

            public final C0230a a(int i, b.a aVar) {
                h();
                ((a) this.p0).a(i, aVar);
                return this;
            }
        }

        static {
            a aVar = new a();
            zzi = aVar;
            d4.a(a.class, aVar);
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(int i, d.a aVar) {
            if (!this.zze.zza()) {
                this.zze = d4.a(this.zze);
            }
            this.zze.set(i, (d) aVar.u());
        }

        public final d b(int i) {
            return this.zze.get(i);
        }

        public final b c(int i) {
            return this.zzf.get(i);
        }

        public final int n() {
            return this.zzd;
        }

        public final List<d> o() {
            return this.zze;
        }

        public final int p() {
            return this.zze.size();
        }

        public final List<b> q() {
            return this.zzf;
        }

        public final int r() {
            return this.zzf.size();
        }

        public final boolean zza() {
            return (this.zzc & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(int i, b.a aVar) {
            if (!this.zzf.zza()) {
                this.zzf = d4.a(this.zzf);
            }
            this.zzf.set(i, (b) aVar.u());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (l0.f6256a[i - 1]) {
                case 1:
                    return new a();
                case 2:
                    return new C0230a(null);
                case 3:
                    return d4.a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001\u0004\u0000\u0002\u001b\u0003\u001b\u0004\u0007\u0001\u0005\u0007\u0002", new Object[]{"zzc", "zzd", "zze", d.class, "zzf", b.class, "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    u5<a> u5Var = zzj;
                    if (u5Var == null) {
                        synchronized (a.class) {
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
}
