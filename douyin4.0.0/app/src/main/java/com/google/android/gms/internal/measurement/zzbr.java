package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3550ed;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class zzbr {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$a */
    /* loaded from: classes.dex */
    public static final class C3811a extends AbstractC3550ed<C3811a, C3812a> implements AbstractC3593fn {
        private static final C3811a zzh;
        private static volatile AbstractC3600fu<C3811a> zzi;
        private int zzc;
        private int zzd;
        private C3825h zze;
        private C3825h zzf;
        private boolean zzg;

        private C3811a() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$a$a */
        /* loaded from: classes.dex */
        public static final class C3812a extends AbstractC3550ed.AbstractC3552b<C3811a, C3812a> implements AbstractC3593fn {
            private C3812a() {
                super(C3811a.zzh);
            }

            /* renamed from: a */
            public final C3812a m19721a(int i) {
                m20559p();
                ((C3811a) this.f22134a).m19738a(i);
                return this;
            }

            /* renamed from: a */
            public final C3812a m19720a(C3825h.C3826a aVar) {
                m20559p();
                ((C3811a) this.f22134a).m19733a(aVar);
                return this;
            }

            /* renamed from: a */
            public final boolean m19722a() {
                return ((C3811a) this.f22134a).m19728d();
            }

            /* renamed from: b */
            public final C3825h m19717b() {
                return ((C3811a) this.f22134a).m19727e();
            }

            /* renamed from: a */
            public final C3812a m19719a(C3825h hVar) {
                m20559p();
                ((C3811a) this.f22134a).m19732a(hVar);
                return this;
            }

            /* renamed from: a */
            public final C3812a m19718a(boolean z) {
                m20559p();
                ((C3811a) this.f22134a).m19731a(z);
                return this;
            }

            /* synthetic */ C3812a(C3455as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m19739a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m19730b() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19738a(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        /* renamed from: c */
        public final C3825h m19729c() {
            C3825h hVar = this.zze;
            return hVar == null ? C3825h.m19361j() : hVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19733a(C3825h.C3826a aVar) {
            this.zze = (C3825h) ((AbstractC3550ed) aVar.mo20484t());
            this.zzc |= 2;
        }

        /* renamed from: d */
        public final boolean m19728d() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: e */
        public final C3825h m19727e() {
            C3825h hVar = this.zzf;
            return hVar == null ? C3825h.m19361j() : hVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19732a(C3825h hVar) {
            if (hVar != null) {
                this.zzf = hVar;
                this.zzc |= 4;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: f */
        public final boolean m19726f() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: g */
        public final boolean m19725g() {
            return this.zzg;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19731a(boolean z) {
            this.zzc |= 8;
            this.zzg = z;
        }

        /* renamed from: h */
        public static C3812a m19724h() {
            return zzh.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3455as.f21973a[i - 1]) {
                case 1:
                    return new C3811a();
                case 2:
                    return new C3812a(null);
                case 3:
                    return m20579a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0000\u0002\t\u0001\u0003\t\u0002\u0004\u0007\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    AbstractC3600fu<C3811a> fuVar = zzi;
                    if (fuVar == null) {
                        synchronized (C3811a.class) {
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

        static {
            C3811a aVar = new C3811a();
            zzh = aVar;
            AbstractC3550ed.m20577a(C3811a.class, aVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$b */
    /* loaded from: classes.dex */
    public static final class C3813b extends AbstractC3550ed<C3813b, C3814a> implements AbstractC3593fn {
        private static final C3813b zzf;
        private static volatile AbstractC3600fu<C3813b> zzg;
        private int zzc;
        private int zzd;
        private long zze;

        private C3813b() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$b$a */
        /* loaded from: classes.dex */
        public static final class C3814a extends AbstractC3550ed.AbstractC3552b<C3813b, C3814a> implements AbstractC3593fn {
            private C3814a() {
                super(C3813b.zzf);
            }

            /* renamed from: a */
            public final C3814a m19706a(int i) {
                m20559p();
                ((C3813b) this.f22134a).m19715a(i);
                return this;
            }

            /* renamed from: a */
            public final C3814a m19705a(long j) {
                m20559p();
                ((C3813b) this.f22134a).m19714a(j);
                return this;
            }

            /* synthetic */ C3814a(C3455as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m19716a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m19711b() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19715a(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        /* renamed from: c */
        public final boolean m19710c() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: d */
        public final long m19709d() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19714a(long j) {
            this.zzc |= 2;
            this.zze = j;
        }

        /* renamed from: e */
        public static C3814a m19708e() {
            return zzf.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3455as.f21973a[i - 1]) {
                case 1:
                    return new C3813b();
                case 2:
                    return new C3814a(null);
                case 3:
                    return m20579a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0002\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    AbstractC3600fu<C3813b> fuVar = zzg;
                    if (fuVar == null) {
                        synchronized (C3813b.class) {
                            fuVar = zzg;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzf);
                                zzg = fuVar;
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
            C3813b bVar = new C3813b();
            zzf = bVar;
            AbstractC3550ed.m20577a(C3813b.class, bVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$c */
    /* loaded from: classes.dex */
    public static final class C3815c extends AbstractC3550ed<C3815c, C3816a> implements AbstractC3593fn {
        private static final C3815c zzi;
        private static volatile AbstractC3600fu<C3815c> zzj;
        private int zzc;
        private AbstractC3564el<C3819e> zzd = m20570ap();
        private String zze = "";
        private long zzf;
        private long zzg;
        private int zzh;

        private C3815c() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$c$a */
        /* loaded from: classes.dex */
        public static final class C3816a extends AbstractC3550ed.AbstractC3552b<C3815c, C3816a> implements AbstractC3593fn {
            private C3816a() {
                super(C3815c.zzi);
            }

            /* renamed from: a */
            public final List<C3819e> m19675a() {
                return Collections.unmodifiableList(((C3815c) this.f22134a).m19704a());
            }

            /* renamed from: b */
            public final int m19667b() {
                return ((C3815c) this.f22134a).m19689b();
            }

            /* renamed from: a */
            public final C3819e m19674a(int i) {
                return ((C3815c) this.f22134a).m19703a(i);
            }

            /* renamed from: a */
            public final C3816a m19672a(int i, C3819e eVar) {
                m20559p();
                ((C3815c) this.f22134a).m19701a(i, eVar);
                return this;
            }

            /* renamed from: a */
            public final C3816a m19673a(int i, C3819e.C3820a aVar) {
                m20559p();
                ((C3815c) this.f22134a).m19702a(i, aVar);
                return this;
            }

            /* renamed from: a */
            public final C3816a m19669a(C3819e eVar) {
                m20559p();
                ((C3815c) this.f22134a).m19691a(eVar);
                return this;
            }

            /* renamed from: a */
            public final C3816a m19670a(C3819e.C3820a aVar) {
                m20559p();
                ((C3815c) this.f22134a).m19692a(aVar);
                return this;
            }

            /* renamed from: b */
            public final C3816a m19666b(int i) {
                m20559p();
                ((C3815c) this.f22134a).m19688b(i);
                return this;
            }

            /* renamed from: c */
            public final String m19664c() {
                return ((C3815c) this.f22134a).m19685c();
            }

            /* renamed from: a */
            public final C3816a m19668a(String str) {
                m20559p();
                ((C3815c) this.f22134a).m19690a(str);
                return this;
            }

            /* renamed from: d */
            public final boolean m19663d() {
                return ((C3815c) this.f22134a).m19684d();
            }

            /* renamed from: e */
            public final long m19662e() {
                return ((C3815c) this.f22134a).m19683e();
            }

            /* renamed from: a */
            public final C3816a m19671a(long j) {
                m20559p();
                ((C3815c) this.f22134a).m19700a(j);
                return this;
            }

            /* renamed from: f */
            public final long m19661f() {
                return ((C3815c) this.f22134a).m19681g();
            }

            /* renamed from: b */
            public final C3816a m19665b(long j) {
                m20559p();
                ((C3815c) this.f22134a).m19687b(j);
                return this;
            }

            /* synthetic */ C3816a(C3455as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final List<C3819e> m19704a() {
            return this.zzd;
        }

        /* renamed from: b */
        public final int m19689b() {
            return this.zzd.size();
        }

        /* renamed from: a */
        public final C3819e m19703a(int i) {
            return this.zzd.get(i);
        }

        /* renamed from: l */
        private final void m19676l() {
            if (!this.zzd.mo20522a()) {
                this.zzd = AbstractC3550ed.m20581a(this.zzd);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19701a(int i, C3819e eVar) {
            if (eVar != null) {
                m19676l();
                this.zzd.set(i, eVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19702a(int i, C3819e.C3820a aVar) {
            m19676l();
            this.zzd.set(i, (C3819e) ((AbstractC3550ed) aVar.mo20484t()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19691a(C3819e eVar) {
            if (eVar != null) {
                m19676l();
                this.zzd.add(eVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19692a(C3819e.C3820a aVar) {
            m19676l();
            this.zzd.add((C3819e) ((AbstractC3550ed) aVar.mo20484t()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m19688b(int i) {
            m19676l();
            this.zzd.remove(i);
        }

        /* renamed from: c */
        public final String m19685c() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19690a(String str) {
            if (str != null) {
                this.zzc |= 1;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: d */
        public final boolean m19684d() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: e */
        public final long m19683e() {
            return this.zzf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19700a(long j) {
            this.zzc |= 2;
            this.zzf = j;
        }

        /* renamed from: f */
        public final boolean m19682f() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: g */
        public final long m19681g() {
            return this.zzg;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m19687b(long j) {
            this.zzc |= 4;
            this.zzg = j;
        }

        /* renamed from: h */
        public final boolean m19680h() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: i */
        public final int m19679i() {
            return this.zzh;
        }

        /* renamed from: j */
        public static C3816a m19678j() {
            return zzi.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3455as.f21973a[i - 1]) {
                case 1:
                    return new C3815c();
                case 2:
                    return new C3816a(null);
                case 3:
                    return m20579a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002\b\u0000\u0003\u0002\u0001\u0004\u0002\u0002\u0005\u0004\u0003", new Object[]{"zzc", "zzd", C3819e.class, "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    AbstractC3600fu<C3815c> fuVar = zzj;
                    if (fuVar == null) {
                        synchronized (C3815c.class) {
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
            C3815c cVar = new C3815c();
            zzi = cVar;
            AbstractC3550ed.m20577a(C3815c.class, cVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$d */
    /* loaded from: classes.dex */
    public static final class C3817d extends AbstractC3550ed<C3817d, C3818a> implements AbstractC3593fn {
        private static final C3817d zzf;
        private static volatile AbstractC3600fu<C3817d> zzg;
        private int zzc;
        private String zzd = "";
        private long zze;

        private C3817d() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$d$a */
        /* loaded from: classes.dex */
        public static final class C3818a extends AbstractC3550ed.AbstractC3552b<C3817d, C3818a> implements AbstractC3593fn {
            private C3818a() {
                super(C3817d.zzf);
            }

            /* renamed from: a */
            public final C3818a m19653a(String str) {
                m20559p();
                ((C3817d) this.f22134a).m19656a(str);
                return this;
            }

            /* renamed from: a */
            public final C3818a m19654a(long j) {
                m20559p();
                ((C3817d) this.f22134a).m19659a(j);
                return this;
            }

            /* synthetic */ C3818a(C3455as asVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19656a(String str) {
            if (str != null) {
                this.zzc |= 1;
                this.zzd = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19659a(long j) {
            this.zzc |= 2;
            this.zze = j;
        }

        /* renamed from: a */
        public static C3818a m19660a() {
            return zzf.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3455as.f21973a[i - 1]) {
                case 1:
                    return new C3817d();
                case 2:
                    return new C3818a(null);
                case 3:
                    return m20579a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\b\u0000\u0002\u0002\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    AbstractC3600fu<C3817d> fuVar = zzg;
                    if (fuVar == null) {
                        synchronized (C3817d.class) {
                            fuVar = zzg;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzf);
                                zzg = fuVar;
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
            C3817d dVar = new C3817d();
            zzf = dVar;
            AbstractC3550ed.m20577a(C3817d.class, dVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$e */
    /* loaded from: classes.dex */
    public static final class C3819e extends AbstractC3550ed<C3819e, C3820a> implements AbstractC3593fn {
        private static final C3819e zzi;
        private static volatile AbstractC3600fu<C3819e> zzj;
        private int zzc;
        private String zzd = "";
        private String zze = "";
        private long zzf;
        private float zzg;
        private double zzh;

        private C3819e() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$e$a */
        /* loaded from: classes.dex */
        public static final class C3820a extends AbstractC3550ed.AbstractC3552b<C3819e, C3820a> implements AbstractC3593fn {
            private C3820a() {
                super(C3819e.zzi);
            }

            /* renamed from: a */
            public final C3820a m19626a(String str) {
                m20559p();
                ((C3819e) this.f22134a).m19645a(str);
                return this;
            }

            /* renamed from: b */
            public final C3820a m19624b(String str) {
                m20559p();
                ((C3819e) this.f22134a).m19641b(str);
                return this;
            }

            /* renamed from: a */
            public final C3820a m19629a() {
                m20559p();
                ((C3819e) this.f22134a).m19632j();
                return this;
            }

            /* renamed from: a */
            public final C3820a m19627a(long j) {
                m20559p();
                ((C3819e) this.f22134a).m19650a(j);
                return this;
            }

            /* renamed from: b */
            public final C3820a m19625b() {
                m20559p();
                ((C3819e) this.f22134a).m19631k();
                return this;
            }

            /* renamed from: a */
            public final C3820a m19628a(double d) {
                m20559p();
                ((C3819e) this.f22134a).m19651a(d);
                return this;
            }

            /* renamed from: c */
            public final C3820a m19623c() {
                m20559p();
                ((C3819e) this.f22134a).m19630l();
                return this;
            }

            /* synthetic */ C3820a(C3455as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final String m19652a() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19645a(String str) {
            if (str != null) {
                this.zzc |= 1;
                this.zzd = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: b */
        public final boolean m19644b() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: c */
        public final String m19640c() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m19641b(String str) {
            if (str != null) {
                this.zzc |= 2;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public final void m19632j() {
            this.zzc &= -3;
            this.zze = zzi.zze;
        }

        /* renamed from: d */
        public final boolean m19638d() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: e */
        public final long m19637e() {
            return this.zzf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19650a(long j) {
            this.zzc |= 4;
            this.zzf = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public final void m19631k() {
            this.zzc &= -5;
            this.zzf = 0L;
        }

        /* renamed from: f */
        public final boolean m19636f() {
            return (this.zzc & 16) != 0;
        }

        /* renamed from: g */
        public final double m19635g() {
            return this.zzh;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19651a(double d) {
            this.zzc |= 16;
            this.zzh = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public final void m19630l() {
            this.zzc &= -17;
            this.zzh = 0.0d;
        }

        /* renamed from: h */
        public static C3820a m19634h() {
            return zzi.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3455as.f21973a[i - 1]) {
                case 1:
                    return new C3819e();
                case 2:
                    return new C3820a(null);
                case 3:
                    return m20579a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0001\u0003\u0005\u0000\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    AbstractC3600fu<C3819e> fuVar = zzj;
                    if (fuVar == null) {
                        synchronized (C3819e.class) {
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
            C3819e eVar = new C3819e();
            zzi = eVar;
            AbstractC3550ed.m20577a(C3819e.class, eVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$f */
    /* loaded from: classes.dex */
    public static final class C3821f extends AbstractC3550ed<C3821f, C3822a> implements AbstractC3593fn {
        private static final C3821f zzd;
        private static volatile AbstractC3600fu<C3821f> zze;
        private AbstractC3564el<C3823g> zzc = m20570ap();

        private C3821f() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$f$a */
        /* loaded from: classes.dex */
        public static final class C3822a extends AbstractC3550ed.AbstractC3552b<C3821f, C3822a> implements AbstractC3593fn {
            private C3822a() {
                super(C3821f.zzd);
            }

            /* renamed from: a */
            public final C3823g m19616a(int i) {
                return ((C3821f) this.f22134a).m19621a(0);
            }

            /* renamed from: a */
            public final C3822a m19615a(C3823g.C3824a aVar) {
                m20559p();
                ((C3821f) this.f22134a).m19619a(aVar);
                return this;
            }

            /* synthetic */ C3822a(C3455as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final List<C3823g> m19622a() {
            return this.zzc;
        }

        /* renamed from: a */
        public final C3823g m19621a(int i) {
            return this.zzc.get(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19619a(C3823g.C3824a aVar) {
            if (!this.zzc.mo20522a()) {
                this.zzc = AbstractC3550ed.m20581a(this.zzc);
            }
            this.zzc.add((C3823g) ((AbstractC3550ed) aVar.mo20484t()));
        }

        /* renamed from: b */
        public static C3822a m19618b() {
            return zzd.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3455as.f21973a[i - 1]) {
                case 1:
                    return new C3821f();
                case 2:
                    return new C3822a(null);
                case 3:
                    return m20579a(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", C3823g.class});
                case 4:
                    return zzd;
                case 5:
                    AbstractC3600fu<C3821f> fuVar = zze;
                    if (fuVar == null) {
                        synchronized (C3821f.class) {
                            fuVar = zze;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzd);
                                zze = fuVar;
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
            C3821f fVar = new C3821f();
            zzd = fVar;
            AbstractC3550ed.m20577a(C3821f.class, fVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$g */
    /* loaded from: classes.dex */
    public static final class C3823g extends AbstractC3550ed<C3823g, C3824a> implements AbstractC3593fn {
        private static final C3823g zzav;
        private static volatile AbstractC3600fu<C3823g> zzaw;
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
        private AbstractC3564el<C3815c> zzf = m20570ap();
        private AbstractC3564el<C3829j> zzg = m20570ap();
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
        private AbstractC3564el<C3811a> zzae = m20570ap();
        private String zzaf = "";
        private String zzaj = "";
        private String zzam = "";
        private String zzan = "";
        private String zzap = "";
        private AbstractC3562ej zzar = m20572an();
        private String zzau = "";

        private C3823g() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$g$a */
        /* loaded from: classes.dex */
        public static final class C3824a extends AbstractC3550ed.AbstractC3552b<C3823g, C3824a> implements AbstractC3593fn {
            private C3824a() {
                super(C3823g.zzav);
            }

            /* renamed from: a */
            public final C3824a m19447a(int i) {
                m20559p();
                ((C3823g) this.f22134a).m19528d(1);
                return this;
            }

            /* renamed from: a */
            public final List<C3815c> m19448a() {
                return Collections.unmodifiableList(((C3823g) this.f22134a).m19538c());
            }

            /* renamed from: b */
            public final int m19436b() {
                return ((C3823g) this.f22134a).m19529d();
            }

            /* renamed from: b */
            public final C3815c m19435b(int i) {
                return ((C3823g) this.f22134a).m19587a(i);
            }

            /* renamed from: a */
            public final C3824a m19446a(int i, C3815c.C3816a aVar) {
                m20559p();
                ((C3823g) this.f22134a).m19586a(i, aVar);
                return this;
            }

            /* renamed from: a */
            public final C3824a m19443a(C3815c.C3816a aVar) {
                m20559p();
                ((C3823g) this.f22134a).m19583a(aVar);
                return this;
            }

            /* renamed from: a */
            public final C3824a m19439a(Iterable<? extends C3815c> iterable) {
                m20559p();
                ((C3823g) this.f22134a).m19567a(iterable);
                return this;
            }

            /* renamed from: c */
            public final C3824a m19430c() {
                m20559p();
                ((C3823g) this.f22134a).m19556au();
                return this;
            }

            /* renamed from: c */
            public final C3824a m19429c(int i) {
                m20559p();
                ((C3823g) this.f22134a).m19518e(i);
                return this;
            }

            /* renamed from: d */
            public final List<C3829j> m19425d() {
                return Collections.unmodifiableList(((C3823g) this.f22134a).m19519e());
            }

            /* renamed from: e */
            public final int m19420e() {
                return ((C3823g) this.f22134a).m19511f();
            }

            /* renamed from: d */
            public final C3829j m19424d(int i) {
                return ((C3823g) this.f22134a).m19549b(i);
            }

            /* renamed from: a */
            public final C3824a m19445a(int i, C3829j jVar) {
                m20559p();
                ((C3823g) this.f22134a).m19585a(i, jVar);
                return this;
            }

            /* renamed from: a */
            public final C3824a m19441a(C3829j jVar) {
                m20559p();
                ((C3823g) this.f22134a).m19569a(jVar);
                return this;
            }

            /* renamed from: a */
            public final C3824a m19442a(C3829j.C3830a aVar) {
                m20559p();
                ((C3823g) this.f22134a).m19570a(aVar);
                return this;
            }

            /* renamed from: b */
            public final C3824a m19433b(Iterable<? extends C3829j> iterable) {
                m20559p();
                ((C3823g) this.f22134a).m19541b(iterable);
                return this;
            }

            /* renamed from: e */
            public final C3824a m19419e(int i) {
                m20559p();
                ((C3823g) this.f22134a).m19510f(i);
                return this;
            }

            /* renamed from: a */
            public final C3824a m19444a(long j) {
                m20559p();
                ((C3823g) this.f22134a).m19584a(j);
                return this;
            }

            /* renamed from: f */
            public final long m19416f() {
                return ((C3823g) this.f22134a).m19484j();
            }

            /* renamed from: b */
            public final C3824a m19434b(long j) {
                m20559p();
                ((C3823g) this.f22134a).m19548b(j);
                return this;
            }

            /* renamed from: g */
            public final long m19412g() {
                return ((C3823g) this.f22134a).m19473l();
            }

            /* renamed from: c */
            public final C3824a m19428c(long j) {
                m20559p();
                ((C3823g) this.f22134a).m19537c(j);
                return this;
            }

            /* renamed from: d */
            public final C3824a m19423d(long j) {
                m20559p();
                ((C3823g) this.f22134a).m19527d(j);
                return this;
            }

            /* renamed from: h */
            public final C3824a m19408h() {
                m20559p();
                ((C3823g) this.f22134a).m19554aw();
                return this;
            }

            /* renamed from: e */
            public final C3824a m19418e(long j) {
                m20559p();
                ((C3823g) this.f22134a).m19517e(j);
                return this;
            }

            /* renamed from: i */
            public final C3824a m19404i() {
                m20559p();
                ((C3823g) this.f22134a).m19553ax();
                return this;
            }

            /* renamed from: a */
            public final C3824a m19438a(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19566a(str);
                return this;
            }

            /* renamed from: b */
            public final C3824a m19432b(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19540b(str);
                return this;
            }

            /* renamed from: c */
            public final C3824a m19426c(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19530c(str);
                return this;
            }

            /* renamed from: d */
            public final C3824a m19421d(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19520d(str);
                return this;
            }

            /* renamed from: f */
            public final C3824a m19415f(int i) {
                m20559p();
                ((C3823g) this.f22134a).m19502g(i);
                return this;
            }

            /* renamed from: e */
            public final C3824a m19417e(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19512e(str);
                return this;
            }

            /* renamed from: j */
            public final String m19400j() {
                return ((C3823g) this.f22134a).m19451x();
            }

            /* renamed from: f */
            public final C3824a m19413f(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19504f(str);
                return this;
            }

            /* renamed from: g */
            public final C3824a m19409g(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19497g(str);
                return this;
            }

            /* renamed from: f */
            public final C3824a m19414f(long j) {
                m20559p();
                ((C3823g) this.f22134a).m19509f(j);
                return this;
            }

            /* renamed from: g */
            public final C3824a m19410g(long j) {
                m20559p();
                ((C3823g) this.f22134a).m19501g(j);
                return this;
            }

            /* renamed from: h */
            public final C3824a m19405h(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19491h(str);
                return this;
            }

            /* renamed from: a */
            public final C3824a m19437a(boolean z) {
                m20559p();
                ((C3823g) this.f22134a).m19565a(z);
                return this;
            }

            /* renamed from: i */
            public final C3824a m19401i(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19485i(str);
                return this;
            }

            /* renamed from: h */
            public final C3824a m19406h(long j) {
                m20559p();
                ((C3823g) this.f22134a).m19494h(j);
                return this;
            }

            /* renamed from: g */
            public final C3824a m19411g(int i) {
                m20559p();
                ((C3823g) this.f22134a).m19495h(i);
                return this;
            }

            /* renamed from: j */
            public final C3824a m19398j(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19479j(str);
                return this;
            }

            /* renamed from: k */
            public final C3824a m19397k() {
                m20559p();
                ((C3823g) this.f22134a).m19552ay();
                return this;
            }

            /* renamed from: l */
            public final String m19394l() {
                return ((C3823g) this.f22134a).m19602M();
            }

            /* renamed from: k */
            public final C3824a m19395k(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19474k(str);
                return this;
            }

            /* renamed from: b */
            public final C3824a m19431b(boolean z) {
                m20559p();
                ((C3823g) this.f22134a).m19539b(z);
                return this;
            }

            /* renamed from: c */
            public final C3824a m19427c(Iterable<? extends C3811a> iterable) {
                m20559p();
                ((C3823g) this.f22134a).m19531c(iterable);
                return this;
            }

            /* renamed from: m */
            public final C3824a m19391m() {
                m20559p();
                ((C3823g) this.f22134a).m19551az();
                return this;
            }

            /* renamed from: l */
            public final C3824a m19392l(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19469l(str);
                return this;
            }

            /* renamed from: h */
            public final C3824a m19407h(int i) {
                m20559p();
                ((C3823g) this.f22134a).m19489i(i);
                return this;
            }

            /* renamed from: m */
            public final C3824a m19390m(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19466m(str);
                return this;
            }

            /* renamed from: i */
            public final C3824a m19402i(long j) {
                m20559p();
                ((C3823g) this.f22134a).m19488i(j);
                return this;
            }

            /* renamed from: j */
            public final C3824a m19399j(long j) {
                m20559p();
                ((C3823g) this.f22134a).m19482j(j);
                return this;
            }

            /* renamed from: n */
            public final C3824a m19388n(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19463n(null);
                return this;
            }

            /* renamed from: n */
            public final C3824a m19389n() {
                m20559p();
                ((C3823g) this.f22134a).m19564aA();
                return this;
            }

            /* renamed from: i */
            public final C3824a m19403i(int i) {
                m20559p();
                ((C3823g) this.f22134a).m19483j(i);
                return this;
            }

            /* renamed from: o */
            public final C3824a m19387o(String str) {
                m20559p();
                ((C3823g) this.f22134a).m19460o(str);
                return this;
            }

            /* renamed from: a */
            public final C3824a m19440a(zzh.C3831a aVar) {
                m20559p();
                ((C3823g) this.f22134a).m19568a(aVar);
                return this;
            }

            /* renamed from: d */
            public final C3824a m19422d(Iterable<? extends Integer> iterable) {
                m20559p();
                ((C3823g) this.f22134a).m19521d(iterable);
                return this;
            }

            /* renamed from: k */
            public final C3824a m19396k(long j) {
                m20559p();
                ((C3823g) this.f22134a).m19477k(j);
                return this;
            }

            /* renamed from: l */
            public final C3824a m19393l(long j) {
                m20559p();
                ((C3823g) this.f22134a).m19472l(j);
                return this;
            }

            /* synthetic */ C3824a(C3455as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m19588a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m19550b() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m19528d(int i) {
            this.zzc |= 1;
            this.zze = i;
        }

        /* renamed from: c */
        public final List<C3815c> m19538c() {
            return this.zzf;
        }

        /* renamed from: d */
        public final int m19529d() {
            return this.zzf.size();
        }

        /* renamed from: a */
        public final C3815c m19587a(int i) {
            return this.zzf.get(i);
        }

        /* renamed from: at */
        private final void m19557at() {
            if (!this.zzf.mo20522a()) {
                this.zzf = AbstractC3550ed.m20581a(this.zzf);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19586a(int i, C3815c.C3816a aVar) {
            m19557at();
            this.zzf.set(i, (C3815c) ((AbstractC3550ed) aVar.mo20484t()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19583a(C3815c.C3816a aVar) {
            m19557at();
            this.zzf.add((C3815c) ((AbstractC3550ed) aVar.mo20484t()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19567a(Iterable<? extends C3815c> iterable) {
            m19557at();
            AbstractC3504cm.m20705a(iterable, this.zzf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: au */
        public final void m19556au() {
            this.zzf = m20570ap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public final void m19518e(int i) {
            m19557at();
            this.zzf.remove(i);
        }

        /* renamed from: e */
        public final List<C3829j> m19519e() {
            return this.zzg;
        }

        /* renamed from: f */
        public final int m19511f() {
            return this.zzg.size();
        }

        /* renamed from: b */
        public final C3829j m19549b(int i) {
            return this.zzg.get(i);
        }

        /* renamed from: av */
        private final void m19555av() {
            if (!this.zzg.mo20522a()) {
                this.zzg = AbstractC3550ed.m20581a(this.zzg);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19585a(int i, C3829j jVar) {
            if (jVar != null) {
                m19555av();
                this.zzg.set(i, jVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19569a(C3829j jVar) {
            if (jVar != null) {
                m19555av();
                this.zzg.add(jVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19570a(C3829j.C3830a aVar) {
            m19555av();
            this.zzg.add((C3829j) ((AbstractC3550ed) aVar.mo20484t()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m19541b(Iterable<? extends C3829j> iterable) {
            m19555av();
            AbstractC3504cm.m20705a(iterable, this.zzg);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public final void m19510f(int i) {
            m19555av();
            this.zzg.remove(i);
        }

        /* renamed from: g */
        public final boolean m19503g() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: h */
        public final long m19496h() {
            return this.zzh;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19584a(long j) {
            this.zzc |= 2;
            this.zzh = j;
        }

        /* renamed from: i */
        public final boolean m19490i() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: j */
        public final long m19484j() {
            return this.zzi;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m19548b(long j) {
            this.zzc |= 4;
            this.zzi = j;
        }

        /* renamed from: k */
        public final boolean m19478k() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: l */
        public final long m19473l() {
            return this.zzj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public final void m19537c(long j) {
            this.zzc |= 8;
            this.zzj = j;
        }

        /* renamed from: m */
        public final boolean m19468m() {
            return (this.zzc & 16) != 0;
        }

        /* renamed from: n */
        public final long m19465n() {
            return this.zzk;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m19527d(long j) {
            this.zzc |= 16;
            this.zzk = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: aw */
        public final void m19554aw() {
            this.zzc &= -17;
            this.zzk = 0L;
        }

        /* renamed from: o */
        public final boolean m19462o() {
            return (this.zzc & 32) != 0;
        }

        /* renamed from: p */
        public final long m19459p() {
            return this.zzl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public final void m19517e(long j) {
            this.zzc |= 32;
            this.zzl = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: ax */
        public final void m19553ax() {
            this.zzc &= -33;
            this.zzl = 0L;
        }

        /* renamed from: q */
        public final String m19458q() {
            return this.zzm;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19566a(String str) {
            if (str != null) {
                this.zzc |= 64;
                this.zzm = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: r */
        public final String m19457r() {
            return this.zzn;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m19540b(String str) {
            if (str != null) {
                this.zzc |= 128;
                this.zzn = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: s */
        public final String m19456s() {
            return this.zzo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public final void m19530c(String str) {
            if (str != null) {
                this.zzc |= 256;
                this.zzo = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: t */
        public final String m19455t() {
            return this.zzp;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m19520d(String str) {
            if (str != null) {
                this.zzc |= 512;
                this.zzp = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: u */
        public final boolean m19454u() {
            return (this.zzc & 1024) != 0;
        }

        /* renamed from: v */
        public final int m19453v() {
            return this.zzq;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public final void m19502g(int i) {
            this.zzc |= 1024;
            this.zzq = i;
        }

        /* renamed from: w */
        public final String m19452w() {
            return this.zzr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public final void m19512e(String str) {
            if (str != null) {
                this.zzc |= 2048;
                this.zzr = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: x */
        public final String m19451x() {
            return this.zzs;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public final void m19504f(String str) {
            if (str != null) {
                this.zzc |= 4096;
                this.zzs = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: y */
        public final String m19450y() {
            return this.zzt;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public final void m19497g(String str) {
            if (str != null) {
                this.zzc |= 8192;
                this.zzt = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: z */
        public final boolean m19449z() {
            return (this.zzc & 16384) != 0;
        }

        /* renamed from: A */
        public final long m19614A() {
            return this.zzu;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public final void m19509f(long j) {
            this.zzc |= 16384;
            this.zzu = j;
        }

        /* renamed from: B */
        public final boolean m19613B() {
            return (this.zzc & 32768) != 0;
        }

        /* renamed from: C */
        public final long m19612C() {
            return this.zzv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public final void m19501g(long j) {
            this.zzc |= 32768;
            this.zzv = j;
        }

        /* renamed from: D */
        public final String m19611D() {
            return this.zzw;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public final void m19491h(String str) {
            if (str != null) {
                this.zzc |= 65536;
                this.zzw = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: E */
        public final boolean m19610E() {
            return (this.zzc & 131072) != 0;
        }

        /* renamed from: F */
        public final boolean m19609F() {
            return this.zzx;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19565a(boolean z) {
            this.zzc |= 131072;
            this.zzx = z;
        }

        /* renamed from: G */
        public final String m19608G() {
            return this.zzy;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public final void m19485i(String str) {
            if (str != null) {
                this.zzc |= 262144;
                this.zzy = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: H */
        public final boolean m19607H() {
            return (this.zzc & 524288) != 0;
        }

        /* renamed from: I */
        public final long m19606I() {
            return this.zzz;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public final void m19494h(long j) {
            this.zzc |= 524288;
            this.zzz = j;
        }

        /* renamed from: J */
        public final boolean m19605J() {
            return (this.zzc & 1048576) != 0;
        }

        /* renamed from: K */
        public final int m19604K() {
            return this.zzaa;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public final void m19495h(int i) {
            this.zzc |= 1048576;
            this.zzaa = i;
        }

        /* renamed from: L */
        public final String m19603L() {
            return this.zzab;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public final void m19479j(String str) {
            if (str != null) {
                this.zzc |= 2097152;
                this.zzab = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: ay */
        public final void m19552ay() {
            this.zzc &= -2097153;
            this.zzab = zzav.zzab;
        }

        /* renamed from: M */
        public final String m19602M() {
            return this.zzac;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public final void m19474k(String str) {
            if (str != null) {
                this.zzc |= 4194304;
                this.zzac = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: N */
        public final boolean m19601N() {
            return (this.zzc & 8388608) != 0;
        }

        /* renamed from: O */
        public final boolean m19600O() {
            return this.zzad;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m19539b(boolean z) {
            this.zzc |= 8388608;
            this.zzad = z;
        }

        /* renamed from: P */
        public final List<C3811a> m19599P() {
            return this.zzae;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public final void m19531c(Iterable<? extends C3811a> iterable) {
            if (!this.zzae.mo20522a()) {
                this.zzae = AbstractC3550ed.m20581a(this.zzae);
            }
            AbstractC3504cm.m20705a(iterable, this.zzae);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: az */
        public final void m19551az() {
            this.zzae = m20570ap();
        }

        /* renamed from: Q */
        public final String m19598Q() {
            return this.zzaf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public final void m19469l(String str) {
            if (str != null) {
                this.zzc |= 16777216;
                this.zzaf = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: R */
        public final boolean m19597R() {
            return (this.zzc & 33554432) != 0;
        }

        /* renamed from: S */
        public final int m19596S() {
            return this.zzag;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public final void m19489i(int i) {
            this.zzc |= 33554432;
            this.zzag = i;
        }

        /* renamed from: T */
        public final String m19595T() {
            return this.zzaj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public final void m19466m(String str) {
            if (str != null) {
                this.zzc |= 268435456;
                this.zzaj = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: U */
        public final boolean m19594U() {
            return (this.zzc & 536870912) != 0;
        }

        /* renamed from: V */
        public final long m19593V() {
            return this.zzak;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public final void m19488i(long j) {
            this.zzc |= 536870912;
            this.zzak = j;
        }

        /* renamed from: W */
        public final boolean m19592W() {
            return (this.zzc & 1073741824) != 0;
        }

        /* renamed from: X */
        public final long m19591X() {
            return this.zzal;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public final void m19482j(long j) {
            this.zzc |= 1073741824;
            this.zzal = j;
        }

        /* renamed from: Y */
        public final String m19590Y() {
            return this.zzam;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public final void m19463n(String str) {
            if (str != null) {
                this.zzc |= Integer.MIN_VALUE;
                this.zzam = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: aA */
        public final void m19564aA() {
            this.zzc &= Integer.MAX_VALUE;
            this.zzam = zzav.zzam;
        }

        /* renamed from: Z */
        public final boolean m19589Z() {
            return (this.zzd & 2) != 0;
        }

        /* renamed from: aa */
        public final int m19563aa() {
            return this.zzao;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public final void m19483j(int i) {
            this.zzd |= 2;
            this.zzao = i;
        }

        /* renamed from: ab */
        public final String m19562ab() {
            return this.zzap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: o */
        public final void m19460o(String str) {
            if (str != null) {
                this.zzd |= 4;
                this.zzap = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19568a(zzh.C3831a aVar) {
            this.zzaq = (zzh) ((AbstractC3550ed) aVar.mo20484t());
            this.zzd |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m19521d(Iterable<? extends Integer> iterable) {
            if (!this.zzar.mo20522a()) {
                AbstractC3562ej ejVar = this.zzar;
                int size = ejVar.size();
                this.zzar = ejVar.mo20531b(size == 0 ? 10 : size << 1);
            }
            AbstractC3504cm.m20705a(iterable, this.zzar);
        }

        /* renamed from: ac */
        public final boolean m19561ac() {
            return (this.zzd & 16) != 0;
        }

        /* renamed from: ad */
        public final long m19560ad() {
            return this.zzas;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public final void m19477k(long j) {
            this.zzd |= 16;
            this.zzas = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public final void m19472l(long j) {
            this.zzd |= 32;
            this.zzat = j;
        }

        /* renamed from: ae */
        public static C3824a m19559ae() {
            return zzav.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3455as.f21973a[i - 1]) {
                case 1:
                    return new C3823g();
                case 2:
                    return new C3824a(null);
                case 3:
                    return m20579a(zzav, "\u0001+\u0000\u0002\u00012+\u0000\u0004\u0000\u0001\u0004\u0000\u0002\u001b\u0003\u001b\u0004\u0002\u0001\u0005\u0002\u0002\u0006\u0002\u0003\u0007\u0002\u0005\b\b\u0006\t\b\u0007\n\b\b\u000b\b\t\f\u0004\n\r\b\u000b\u000e\b\f\u0010\b\r\u0011\u0002\u000e\u0012\u0002\u000f\u0013\b\u0010\u0014\u0007\u0011\u0015\b\u0012\u0016\u0002\u0013\u0017\u0004\u0014\u0018\b\u0015\u0019\b\u0016\u001a\u0002\u0004\u001c\u0007\u0017\u001d\u001b\u001e\b\u0018\u001f\u0004\u0019 \u0004\u001a!\u0004\u001b\"\b\u001c#\u0002\u001d$\u0002\u001e%\b\u001f&\b '\u0004!)\b\",\t#-\u001d.\u0002$/\u0002%2\b&", new Object[]{"zzc", "zzd", "zze", "zzf", C3815c.class, "zzg", C3829j.class, "zzh", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaa", "zzab", "zzac", "zzk", "zzad", "zzae", C3811a.class, "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau"});
                case 4:
                    return zzav;
                case 5:
                    AbstractC3600fu<C3823g> fuVar = zzaw;
                    if (fuVar == null) {
                        synchronized (C3823g.class) {
                            fuVar = zzaw;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzav);
                                zzaw = fuVar;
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
            C3823g gVar = new C3823g();
            zzav = gVar;
            AbstractC3550ed.m20577a(C3823g.class, gVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$h */
    /* loaded from: classes.dex */
    public static final class C3825h extends AbstractC3550ed<C3825h, C3826a> implements AbstractC3593fn {
        private static final C3825h zzg;
        private static volatile AbstractC3600fu<C3825h> zzh;
        private AbstractC3565em zzc = m20571ao();
        private AbstractC3565em zzd = m20571ao();
        private AbstractC3564el<C3813b> zze = m20570ap();
        private AbstractC3564el<C3827i> zzf = m20570ap();

        private C3825h() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$h$a */
        /* loaded from: classes.dex */
        public static final class C3826a extends AbstractC3550ed.AbstractC3552b<C3825h, C3826a> implements AbstractC3593fn {
            private C3826a() {
                super(C3825h.zzg);
            }

            /* renamed from: a */
            public final C3826a m19353a(Iterable<? extends Long> iterable) {
                m20559p();
                ((C3825h) this.f22134a).m19381a(iterable);
                return this;
            }

            /* renamed from: a */
            public final C3826a m19355a() {
                m20559p();
                ((C3825h) this.f22134a).m19359l();
                return this;
            }

            /* renamed from: b */
            public final C3826a m19350b(Iterable<? extends Long> iterable) {
                m20559p();
                ((C3825h) this.f22134a).m19375b(iterable);
                return this;
            }

            /* renamed from: b */
            public final C3826a m19352b() {
                m20559p();
                ((C3825h) this.f22134a).m19358m();
                return this;
            }

            /* renamed from: c */
            public final C3826a m19349c(Iterable<? extends C3813b> iterable) {
                m20559p();
                ((C3825h) this.f22134a).m19372c(iterable);
                return this;
            }

            /* renamed from: a */
            public final C3826a m19354a(int i) {
                m20559p();
                ((C3825h) this.f22134a).m19370d(i);
                return this;
            }

            /* renamed from: d */
            public final C3826a m19348d(Iterable<? extends C3827i> iterable) {
                m20559p();
                ((C3825h) this.f22134a).m19368d(iterable);
                return this;
            }

            /* renamed from: b */
            public final C3826a m19351b(int i) {
                m20559p();
                ((C3825h) this.f22134a).m19366e(i);
                return this;
            }

            /* synthetic */ C3826a(C3455as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final List<Long> m19386a() {
            return this.zzc;
        }

        /* renamed from: b */
        public final int m19380b() {
            return this.zzc.size();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19381a(Iterable<? extends Long> iterable) {
            if (!this.zzc.mo20522a()) {
                this.zzc = AbstractC3550ed.m20580a(this.zzc);
            }
            AbstractC3504cm.m20705a(iterable, this.zzc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public final void m19359l() {
            this.zzc = m20571ao();
        }

        /* renamed from: c */
        public final List<Long> m19374c() {
            return this.zzd;
        }

        /* renamed from: d */
        public final int m19371d() {
            return this.zzd.size();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m19375b(Iterable<? extends Long> iterable) {
            if (!this.zzd.mo20522a()) {
                this.zzd = AbstractC3550ed.m20580a(this.zzd);
            }
            AbstractC3504cm.m20705a(iterable, this.zzd);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public final void m19358m() {
            this.zzd = m20571ao();
        }

        /* renamed from: e */
        public final List<C3813b> m19367e() {
            return this.zze;
        }

        /* renamed from: f */
        public final int m19365f() {
            return this.zze.size();
        }

        /* renamed from: a */
        public final C3813b m19385a(int i) {
            return this.zze.get(i);
        }

        /* renamed from: n */
        private final void m19357n() {
            if (!this.zze.mo20522a()) {
                this.zze = AbstractC3550ed.m20581a(this.zze);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public final void m19372c(Iterable<? extends C3813b> iterable) {
            m19357n();
            AbstractC3504cm.m20705a(iterable, this.zze);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m19370d(int i) {
            m19357n();
            this.zze.remove(i);
        }

        /* renamed from: g */
        public final List<C3827i> m19364g() {
            return this.zzf;
        }

        /* renamed from: h */
        public final int m19363h() {
            return this.zzf.size();
        }

        /* renamed from: b */
        public final C3827i m19379b(int i) {
            return this.zzf.get(i);
        }

        /* renamed from: o */
        private final void m19356o() {
            if (!this.zzf.mo20522a()) {
                this.zzf = AbstractC3550ed.m20581a(this.zzf);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m19368d(Iterable<? extends C3827i> iterable) {
            m19356o();
            AbstractC3504cm.m20705a(iterable, this.zzf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public final void m19366e(int i) {
            m19356o();
            this.zzf.remove(i);
        }

        /* renamed from: i */
        public static C3826a m19362i() {
            return zzg.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3455as.f21973a[i - 1]) {
                case 1:
                    return new C3825h();
                case 2:
                    return new C3826a(null);
                case 3:
                    return m20579a(zzg, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzc", "zzd", "zze", C3813b.class, "zzf", C3827i.class});
                case 4:
                    return zzg;
                case 5:
                    AbstractC3600fu<C3825h> fuVar = zzh;
                    if (fuVar == null) {
                        synchronized (C3825h.class) {
                            fuVar = zzh;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzg);
                                zzh = fuVar;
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

        /* renamed from: j */
        public static C3825h m19361j() {
            return zzg;
        }

        static {
            C3825h hVar = new C3825h();
            zzg = hVar;
            AbstractC3550ed.m20577a(C3825h.class, hVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$i */
    /* loaded from: classes.dex */
    public static final class C3827i extends AbstractC3550ed<C3827i, C3828a> implements AbstractC3593fn {
        private static final C3827i zzf;
        private static volatile AbstractC3600fu<C3827i> zzg;
        private int zzc;
        private int zzd;
        private AbstractC3565em zze = m20571ao();

        private C3827i() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$i$a */
        /* loaded from: classes.dex */
        public static final class C3828a extends AbstractC3550ed.AbstractC3552b<C3827i, C3828a> implements AbstractC3593fn {
            private C3828a() {
                super(C3827i.zzf);
            }

            /* renamed from: a */
            public final C3828a m19330a(int i) {
                m20559p();
                ((C3827i) this.f22134a).m19338b(i);
                return this;
            }

            /* renamed from: a */
            public final C3828a m19329a(long j) {
                m20559p();
                ((C3827i) this.f22134a).m19345a(j);
                return this;
            }

            /* renamed from: a */
            public final C3828a m19328a(Iterable<? extends Long> iterable) {
                m20559p();
                ((C3827i) this.f22134a).m19340a(iterable);
                return this;
            }

            /* renamed from: a */
            public final C3828a m19331a() {
                m20559p();
                ((C3827i) this.f22134a).m19332h();
                return this;
            }

            /* synthetic */ C3828a(C3455as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m19347a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m19339b() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m19338b(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        /* renamed from: c */
        public final List<Long> m19337c() {
            return this.zze;
        }

        /* renamed from: d */
        public final int m19336d() {
            return this.zze.size();
        }

        /* renamed from: a */
        public final long m19346a(int i) {
            return this.zze.mo20508b(i);
        }

        /* renamed from: g */
        private final void m19333g() {
            if (!this.zze.mo20522a()) {
                this.zze = AbstractC3550ed.m20580a(this.zze);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19345a(long j) {
            m19333g();
            this.zze.mo20509a(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19340a(Iterable<? extends Long> iterable) {
            m19333g();
            AbstractC3504cm.m20705a(iterable, this.zze);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public final void m19332h() {
            this.zze = m20571ao();
        }

        /* renamed from: e */
        public static C3828a m19335e() {
            return zzf.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3455as.f21973a[i - 1]) {
                case 1:
                    return new C3827i();
                case 2:
                    return new C3828a(null);
                case 3:
                    return m20579a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0004\u0000\u0002\u0014", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    AbstractC3600fu<C3827i> fuVar = zzg;
                    if (fuVar == null) {
                        synchronized (C3827i.class) {
                            fuVar = zzg;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzf);
                                zzg = fuVar;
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
            C3827i iVar = new C3827i();
            zzf = iVar;
            AbstractC3550ed.m20577a(C3827i.class, iVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$j */
    /* loaded from: classes.dex */
    public static final class C3829j extends AbstractC3550ed<C3829j, C3830a> implements AbstractC3593fn {
        private static final C3829j zzj;
        private static volatile AbstractC3600fu<C3829j> zzk;
        private int zzc;
        private long zzd;
        private String zze = "";
        private String zzf = "";
        private long zzg;
        private float zzh;
        private double zzi;

        private C3829j() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$j$a */
        /* loaded from: classes.dex */
        public static final class C3830a extends AbstractC3550ed.AbstractC3552b<C3829j, C3830a> implements AbstractC3593fn {
            private C3830a() {
                super(C3829j.zzj);
            }

            /* renamed from: a */
            public final C3830a m19298a(long j) {
                m20559p();
                ((C3829j) this.f22134a).m19325a(j);
                return this;
            }

            /* renamed from: a */
            public final C3830a m19297a(String str) {
                m20559p();
                ((C3829j) this.f22134a).m19320a(str);
                return this;
            }

            /* renamed from: b */
            public final C3830a m19294b(String str) {
                m20559p();
                ((C3829j) this.f22134a).m19314b(str);
                return this;
            }

            /* renamed from: a */
            public final C3830a m19300a() {
                m20559p();
                ((C3829j) this.f22134a).m19303l();
                return this;
            }

            /* renamed from: b */
            public final C3830a m19295b(long j) {
                m20559p();
                ((C3829j) this.f22134a).m19318b(j);
                return this;
            }

            /* renamed from: b */
            public final C3830a m19296b() {
                m20559p();
                ((C3829j) this.f22134a).m19302m();
                return this;
            }

            /* renamed from: a */
            public final C3830a m19299a(double d) {
                m20559p();
                ((C3829j) this.f22134a).m19326a(d);
                return this;
            }

            /* renamed from: c */
            public final C3830a m19293c() {
                m20559p();
                ((C3829j) this.f22134a).m19301n();
                return this;
            }

            /* synthetic */ C3830a(C3455as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m19327a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final long m19319b() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19325a(long j) {
            this.zzc |= 1;
            this.zzd = j;
        }

        /* renamed from: c */
        public final String m19313c() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19320a(String str) {
            if (str != null) {
                this.zzc |= 2;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: d */
        public final boolean m19311d() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: e */
        public final String m19310e() {
            return this.zzf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m19314b(String str) {
            if (str != null) {
                this.zzc |= 4;
                this.zzf = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public final void m19303l() {
            this.zzc &= -5;
            this.zzf = zzj.zzf;
        }

        /* renamed from: f */
        public final boolean m19309f() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: g */
        public final long m19308g() {
            return this.zzg;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m19318b(long j) {
            this.zzc |= 8;
            this.zzg = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public final void m19302m() {
            this.zzc &= -9;
            this.zzg = 0L;
        }

        /* renamed from: h */
        public final boolean m19307h() {
            return (this.zzc & 32) != 0;
        }

        /* renamed from: i */
        public final double m19306i() {
            return this.zzi;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19326a(double d) {
            this.zzc |= 32;
            this.zzi = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public final void m19301n() {
            this.zzc &= -33;
            this.zzi = 0.0d;
        }

        /* renamed from: j */
        public static C3830a m19305j() {
            return zzj.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3455as.f21973a[i - 1]) {
                case 1:
                    return new C3829j();
                case 2:
                    return new C3830a(null);
                case 3:
                    return m20579a(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0002\u0000\u0002\b\u0001\u0003\b\u0002\u0004\u0002\u0003\u0005\u0001\u0004\u0006\u0000\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    AbstractC3600fu<C3829j> fuVar = zzk;
                    if (fuVar == null) {
                        synchronized (C3829j.class) {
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
            C3829j jVar = new C3829j();
            zzj = jVar;
            AbstractC3550ed.m20577a(C3829j.class, jVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class zzh extends AbstractC3550ed<zzh, C3831a> implements AbstractC3593fn {
        private static final zzh zzf;
        private static volatile AbstractC3600fu<zzh> zzg;
        private int zzc;
        private int zzd = 1;
        private AbstractC3564el<C3817d> zze = m20570ap();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public enum zza implements AbstractC3561ei {
            RADS(1),
            PROVISIONING(2);
            

            /* renamed from: c */
            private static final AbstractC3560eh<zza> f22557c = new C3457au();
            private final int zzd;

            @Override // com.google.android.gms.internal.measurement.AbstractC3561ei
            public final int zza() {
                return this.zzd;
            }

            public static zza zza(int i) {
                switch (i) {
                    case 1:
                        return RADS;
                    case 2:
                        return PROVISIONING;
                    default:
                        return null;
                }
            }

            public static AbstractC3563ek zzb() {
                return C3456at.f21974a;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + Typography.greater;
            }

            zza(int i) {
                this.zzd = i;
            }
        }

        private zzh() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$zzh$a */
        /* loaded from: classes.dex */
        public static final class C3831a extends AbstractC3550ed.AbstractC3552b<zzh, C3831a> implements AbstractC3593fn {
            private C3831a() {
                super(zzh.zzf);
            }

            /* renamed from: a */
            public final C3831a m19287a(C3817d.C3818a aVar) {
                m20559p();
                ((zzh) this.f22134a).m19290a(aVar);
                return this;
            }

            /* synthetic */ C3831a(C3455as asVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m19290a(C3817d.C3818a aVar) {
            if (!this.zze.mo20522a()) {
                this.zze = AbstractC3550ed.m20581a(this.zze);
            }
            this.zze.add((C3817d) ((AbstractC3550ed) aVar.mo20484t()));
        }

        /* renamed from: a */
        public static C3831a m19292a() {
            return zzf.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3455as.f21973a[i - 1]) {
                case 1:
                    return new zzh();
                case 2:
                    return new C3831a(null);
                case 3:
                    return m20579a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0000\u0002\u001b", new Object[]{"zzc", "zzd", zza.zzb(), "zze", C3817d.class});
                case 4:
                    return zzf;
                case 5:
                    AbstractC3600fu<zzh> fuVar = zzg;
                    if (fuVar == null) {
                        synchronized (zzh.class) {
                            fuVar = zzg;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzf);
                                zzg = fuVar;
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
            zzh zzhVar = new zzh();
            zzf = zzhVar;
            AbstractC3550ed.m20577a(zzh.class, zzhVar);
        }
    }
}
