package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3550ed;
import java.util.List;
import kotlin.text.Typography;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class zzbj {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbj$a */
    /* loaded from: classes.dex */
    public static final class C3801a extends AbstractC3550ed<C3801a, C3802a> implements AbstractC3593fn {
        private static final C3801a zzi;
        private static volatile AbstractC3600fu<C3801a> zzj;
        private int zzc;
        private int zzd;
        private AbstractC3564el<C3807d> zze = m20570ap();
        private AbstractC3564el<C3803b> zzf = m20570ap();
        private boolean zzg;
        private boolean zzh;

        private C3801a() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbj$a$a */
        /* loaded from: classes.dex */
        public static final class C3802a extends AbstractC3550ed.AbstractC3552b<C3801a, C3802a> implements AbstractC3593fn {
            private C3802a() {
                super(C3801a.zzi);
            }

            /* renamed from: a */
            public final int m19815a() {
                return ((C3801a) this.f22134a).m19819d();
            }

            /* renamed from: a */
            public final C3807d m19814a(int i) {
                return ((C3801a) this.f22134a).m19827a(i);
            }

            /* renamed from: a */
            public final C3802a m19812a(int i, C3807d.C3808a aVar) {
                m20559p();
                ((C3801a) this.f22134a).m19825a(i, aVar);
                return this;
            }

            /* renamed from: b */
            public final int m19811b() {
                return ((C3801a) this.f22134a).m19817f();
            }

            /* renamed from: b */
            public final C3803b m19810b(int i) {
                return ((C3801a) this.f22134a).m19821b(i);
            }

            /* renamed from: a */
            public final C3802a m19813a(int i, C3803b.C3804a aVar) {
                m20559p();
                ((C3801a) this.f22134a).m19826a(i, aVar);
                return this;
            }

            /* synthetic */ C3802a(C3442al alVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m19828a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m19822b() {
            return this.zzd;
        }

        /* renamed from: c */
        public final List<C3807d> m19820c() {
            return this.zze;
        }

        /* renamed from: d */
        public final int m19819d() {
            return this.zze.size();
        }

        /* renamed from: a */
        public final C3807d m19827a(int i) {
            return this.zze.get(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19825a(int i, C3807d.C3808a aVar) {
            if (!this.zze.mo20522a()) {
                this.zze = AbstractC3550ed.m20581a(this.zze);
            }
            this.zze.set(i, (C3807d) ((AbstractC3550ed) aVar.mo20484t()));
        }

        /* renamed from: e */
        public final List<C3803b> m19818e() {
            return this.zzf;
        }

        /* renamed from: f */
        public final int m19817f() {
            return this.zzf.size();
        }

        /* renamed from: b */
        public final C3803b m19821b(int i) {
            return this.zzf.get(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19826a(int i, C3803b.C3804a aVar) {
            if (!this.zzf.mo20522a()) {
                this.zzf = AbstractC3550ed.m20581a(this.zzf);
            }
            this.zzf.set(i, (C3803b) ((AbstractC3550ed) aVar.mo20484t()));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3442al.f21969a[i - 1]) {
                case 1:
                    return new C3801a();
                case 2:
                    return new C3802a(null);
                case 3:
                    return m20579a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001\u0004\u0000\u0002\u001b\u0003\u001b\u0004\u0007\u0001\u0005\u0007\u0002", new Object[]{"zzc", "zzd", "zze", C3807d.class, "zzf", C3803b.class, "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    AbstractC3600fu<C3801a> fuVar = zzj;
                    if (fuVar == null) {
                        synchronized (C3801a.class) {
                            fuVar = zzj;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzi);
                                zzj = fuVar;
                            }
                        }
                    }
                    return fuVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            C3801a aVar = new C3801a();
            zzi = aVar;
            AbstractC3550ed.m20577a(C3801a.class, aVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbj$b */
    /* loaded from: classes.dex */
    public static final class C3803b extends AbstractC3550ed<C3803b, C3804a> implements AbstractC3593fn {
        private static final C3803b zzl;
        private static volatile AbstractC3600fu<C3803b> zzm;
        private int zzc;
        private int zzd;
        private String zze = "";
        private AbstractC3564el<C3805c> zzf = m20570ap();
        private boolean zzg;
        private zzd zzh;
        private boolean zzi;
        private boolean zzj;
        private boolean zzk;

        private C3803b() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbj$b$a */
        /* loaded from: classes.dex */
        public static final class C3804a extends AbstractC3550ed.AbstractC3552b<C3803b, C3804a> implements AbstractC3593fn {
            private C3804a() {
                super(C3803b.zzl);
            }

            /* renamed from: a */
            public final String m19791a() {
                return ((C3803b) this.f22134a).m19802c();
            }

            /* renamed from: a */
            public final C3804a m19788a(String str) {
                m20559p();
                ((C3803b) this.f22134a).m19804a(str);
                return this;
            }

            /* renamed from: b */
            public final int m19787b() {
                return ((C3803b) this.f22134a).m19800e();
            }

            /* renamed from: a */
            public final C3805c m19790a(int i) {
                return ((C3803b) this.f22134a).m19808a(i);
            }

            /* renamed from: a */
            public final C3804a m19789a(int i, C3805c cVar) {
                m20559p();
                ((C3803b) this.f22134a).m19807a(i, cVar);
                return this;
            }

            /* synthetic */ C3804a(C3442al alVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m19809a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m19803b() {
            return this.zzd;
        }

        /* renamed from: c */
        public final String m19802c() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19804a(String str) {
            if (str != null) {
                this.zzc |= 2;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: d */
        public final List<C3805c> m19801d() {
            return this.zzf;
        }

        /* renamed from: e */
        public final int m19800e() {
            return this.zzf.size();
        }

        /* renamed from: a */
        public final C3805c m19808a(int i) {
            return this.zzf.get(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19807a(int i, C3805c cVar) {
            if (cVar != null) {
                if (!this.zzf.mo20522a()) {
                    this.zzf = AbstractC3550ed.m20581a(this.zzf);
                }
                this.zzf.set(i, cVar);
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: f */
        public final boolean m19799f() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: g */
        public final zzd m19798g() {
            zzd zzdVar = this.zzh;
            return zzdVar == null ? zzd.m19751k() : zzdVar;
        }

        /* renamed from: h */
        public final boolean m19797h() {
            return this.zzi;
        }

        /* renamed from: i */
        public final boolean m19796i() {
            return this.zzj;
        }

        /* renamed from: j */
        public final boolean m19795j() {
            return (this.zzc & 64) != 0;
        }

        /* renamed from: k */
        public final boolean m19794k() {
            return this.zzk;
        }

        /* renamed from: l */
        public static C3804a m19793l() {
            return zzl.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3442al.f21969a[i - 1]) {
                case 1:
                    return new C3803b();
                case 2:
                    return new C3804a(null);
                case 3:
                    return m20579a(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u001b\u0004\u0007\u0002\u0005\t\u0003\u0006\u0007\u0004\u0007\u0007\u0005\b\u0007\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", C3805c.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
                case 4:
                    return zzl;
                case 5:
                    AbstractC3600fu<C3803b> fuVar = zzm;
                    if (fuVar == null) {
                        synchronized (C3803b.class) {
                            fuVar = zzm;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzl);
                                zzm = fuVar;
                            }
                        }
                    }
                    return fuVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            C3803b bVar = new C3803b();
            zzl = bVar;
            AbstractC3550ed.m20577a(C3803b.class, bVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbj$c */
    /* loaded from: classes.dex */
    public static final class C3805c extends AbstractC3550ed<C3805c, C3806a> implements AbstractC3593fn {
        private static final C3805c zzh;
        private static volatile AbstractC3600fu<C3805c> zzi;
        private int zzc;
        private zzf zzd;
        private zzd zze;
        private boolean zzf;
        private String zzg = "";

        private C3805c() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbj$c$a */
        /* loaded from: classes.dex */
        public static final class C3806a extends AbstractC3550ed.AbstractC3552b<C3805c, C3806a> implements AbstractC3593fn {
            private C3806a() {
                super(C3805c.zzh);
            }

            /* renamed from: a */
            public final C3806a m19775a(String str) {
                m20559p();
                ((C3805c) this.f22134a).m19784a(str);
                return this;
            }

            /* synthetic */ C3806a(C3442al alVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m19786a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final zzf m19783b() {
            zzf zzfVar = this.zzd;
            return zzfVar == null ? zzf.m19741i() : zzfVar;
        }

        /* renamed from: c */
        public final boolean m19782c() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: d */
        public final zzd m19781d() {
            zzd zzdVar = this.zze;
            return zzdVar == null ? zzd.m19751k() : zzdVar;
        }

        /* renamed from: e */
        public final boolean m19780e() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: f */
        public final boolean m19779f() {
            return this.zzf;
        }

        /* renamed from: g */
        public final String m19778g() {
            return this.zzg;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19784a(String str) {
            if (str != null) {
                this.zzc |= 8;
                this.zzg = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3442al.f21969a[i - 1]) {
                case 1:
                    return new C3805c();
                case 2:
                    return new C3806a(null);
                case 3:
                    return m20579a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0000\u0002\t\u0001\u0003\u0007\u0002\u0004\b\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    AbstractC3600fu<C3805c> fuVar = zzi;
                    if (fuVar == null) {
                        synchronized (C3805c.class) {
                            fuVar = zzi;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzh);
                                zzi = fuVar;
                            }
                        }
                    }
                    return fuVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* renamed from: h */
        public static C3805c m19777h() {
            return zzh;
        }

        static {
            C3805c cVar = new C3805c();
            zzh = cVar;
            AbstractC3550ed.m20577a(C3805c.class, cVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbj$d */
    /* loaded from: classes.dex */
    public static final class C3807d extends AbstractC3550ed<C3807d, C3808a> implements AbstractC3593fn {
        private static final C3807d zzj;
        private static volatile AbstractC3600fu<C3807d> zzk;
        private int zzc;
        private int zzd;
        private String zze = "";
        private C3805c zzf;
        private boolean zzg;
        private boolean zzh;
        private boolean zzi;

        private C3807d() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbj$d$a */
        /* loaded from: classes.dex */
        public static final class C3808a extends AbstractC3550ed.AbstractC3552b<C3807d, C3808a> implements AbstractC3593fn {
            private C3808a() {
                super(C3807d.zzj);
            }

            /* renamed from: a */
            public final C3808a m19762a(String str) {
                m20559p();
                ((C3807d) this.f22134a).m19772a(str);
                return this;
            }

            /* synthetic */ C3808a(C3442al alVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m19774a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m19771b() {
            return this.zzd;
        }

        /* renamed from: c */
        public final String m19770c() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19772a(String str) {
            if (str != null) {
                this.zzc |= 2;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: d */
        public final C3805c m19769d() {
            C3805c cVar = this.zzf;
            return cVar == null ? C3805c.m19777h() : cVar;
        }

        /* renamed from: e */
        public final boolean m19768e() {
            return this.zzg;
        }

        /* renamed from: f */
        public final boolean m19767f() {
            return this.zzh;
        }

        /* renamed from: g */
        public final boolean m19766g() {
            return (this.zzc & 32) != 0;
        }

        /* renamed from: h */
        public final boolean m19765h() {
            return this.zzi;
        }

        /* renamed from: i */
        public static C3808a m19764i() {
            return zzj.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3442al.f21969a[i - 1]) {
                case 1:
                    return new C3807d();
                case 2:
                    return new C3808a(null);
                case 3:
                    return m20579a(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\t\u0002\u0004\u0007\u0003\u0005\u0007\u0004\u0006\u0007\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    AbstractC3600fu<C3807d> fuVar = zzk;
                    if (fuVar == null) {
                        synchronized (C3807d.class) {
                            fuVar = zzk;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzj);
                                zzk = fuVar;
                            }
                        }
                    }
                    return fuVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            C3807d dVar = new C3807d();
            zzj = dVar;
            AbstractC3550ed.m20577a(C3807d.class, dVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class zzd extends AbstractC3550ed<zzd, C3809a> implements AbstractC3593fn {
        private static final zzd zzi;
        private static volatile AbstractC3600fu<zzd> zzj;
        private int zzc;
        private int zzd;
        private boolean zze;
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public enum zza implements AbstractC3561ei {
            UNKNOWN_COMPARISON_TYPE(0),
            LESS_THAN(1),
            GREATER_THAN(2),
            EQUAL(3),
            BETWEEN(4);
            

            /* renamed from: a */
            private static final AbstractC3560eh<zza> f22551a = new C3444an();
            private final int zzg;

            @Override // com.google.android.gms.internal.measurement.AbstractC3561ei
            public final int zza() {
                return this.zzg;
            }

            public static zza zza(int i) {
                switch (i) {
                    case 0:
                        return UNKNOWN_COMPARISON_TYPE;
                    case 1:
                        return LESS_THAN;
                    case 2:
                        return GREATER_THAN;
                    case 3:
                        return EQUAL;
                    case 4:
                        return BETWEEN;
                    default:
                        return null;
                }
            }

            public static AbstractC3563ek zzb() {
                return C3443am.f21970a;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + Typography.greater;
            }

            zza(int i) {
                this.zzg = i;
            }
        }

        private zzd() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbj$zzd$a */
        /* loaded from: classes.dex */
        public static final class C3809a extends AbstractC3550ed.AbstractC3552b<zzd, C3809a> implements AbstractC3593fn {
            private C3809a() {
                super(zzd.zzi);
            }

            /* synthetic */ C3809a(C3442al alVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m19761a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final zza m19760b() {
            zza zza2 = zza.zza(this.zzd);
            return zza2 == null ? zza.UNKNOWN_COMPARISON_TYPE : zza2;
        }

        /* renamed from: c */
        public final boolean m19759c() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: d */
        public final boolean m19758d() {
            return this.zze;
        }

        /* renamed from: e */
        public final boolean m19757e() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: f */
        public final String m19756f() {
            return this.zzf;
        }

        /* renamed from: g */
        public final boolean m19755g() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: h */
        public final String m19754h() {
            return this.zzg;
        }

        /* renamed from: i */
        public final boolean m19753i() {
            return (this.zzc & 16) != 0;
        }

        /* renamed from: j */
        public final String m19752j() {
            return this.zzh;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3442al.f21969a[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new C3809a(null);
                case 3:
                    return m20579a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\f\u0000\u0002\u0007\u0001\u0003\b\u0002\u0004\b\u0003\u0005\b\u0004", new Object[]{"zzc", "zzd", zza.zzb(), "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    AbstractC3600fu<zzd> fuVar = zzj;
                    if (fuVar == null) {
                        synchronized (zzd.class) {
                            fuVar = zzj;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzi);
                                zzj = fuVar;
                            }
                        }
                    }
                    return fuVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* renamed from: k */
        public static zzd m19751k() {
            return zzi;
        }

        static {
            zzd zzdVar = new zzd();
            zzi = zzdVar;
            AbstractC3550ed.m20577a(zzd.class, zzdVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class zzf extends AbstractC3550ed<zzf, C3810a> implements AbstractC3593fn {
        private static final zzf zzh;
        private static volatile AbstractC3600fu<zzf> zzi;
        private int zzc;
        private int zzd;
        private boolean zzf;
        private String zze = "";
        private AbstractC3564el<String> zzg = AbstractC3550ed.m20570ap();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public enum zzb implements AbstractC3561ei {
            UNKNOWN_MATCH_TYPE(0),
            REGEXP(1),
            BEGINS_WITH(2),
            ENDS_WITH(3),
            PARTIAL(4),
            EXACT(5),
            IN_LIST(6);
            

            /* renamed from: a */
            private static final AbstractC3560eh<zzb> f22553a = new C3445ao();
            private final int zzi;

            @Override // com.google.android.gms.internal.measurement.AbstractC3561ei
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

            public static AbstractC3563ek zzb() {
                return C3453aq.f21971a;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzi + " name=" + name() + Typography.greater;
            }

            zzb(int i) {
                this.zzi = i;
            }
        }

        private zzf() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbj$zzf$a */
        /* loaded from: classes.dex */
        public static final class C3810a extends AbstractC3550ed.AbstractC3552b<zzf, C3810a> implements AbstractC3593fn {
            private C3810a() {
                super(zzf.zzh);
            }

            /* synthetic */ C3810a(C3442al alVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m19749a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final zzb m19748b() {
            zzb zza = zzb.zza(this.zzd);
            return zza == null ? zzb.UNKNOWN_MATCH_TYPE : zza;
        }

        /* renamed from: c */
        public final boolean m19747c() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: d */
        public final String m19746d() {
            return this.zze;
        }

        /* renamed from: e */
        public final boolean m19745e() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: f */
        public final boolean m19744f() {
            return this.zzf;
        }

        /* renamed from: g */
        public final List<String> m19743g() {
            return this.zzg;
        }

        /* renamed from: h */
        public final int m19742h() {
            return this.zzg.size();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3442al.f21969a[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new C3810a(null);
                case 3:
                    return m20579a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\f\u0000\u0002\b\u0001\u0003\u0007\u0002\u0004\u001a", new Object[]{"zzc", "zzd", zzb.zzb(), "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    AbstractC3600fu<zzf> fuVar = zzi;
                    if (fuVar == null) {
                        synchronized (zzf.class) {
                            fuVar = zzi;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzh);
                                zzi = fuVar;
                            }
                        }
                    }
                    return fuVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* renamed from: i */
        public static zzf m19741i() {
            return zzh;
        }

        static {
            zzf zzfVar = new zzf();
            zzh = zzfVar;
            AbstractC3550ed.m20577a(zzf.class, zzfVar);
        }
    }
}
