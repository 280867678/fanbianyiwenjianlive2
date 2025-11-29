package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3187ed;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class zzbr {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$a */
    /* loaded from: classes.dex */
    public static final class C3448a extends AbstractC3187ed<C3448a, C3449a> implements AbstractC3230fn {
        private static final C3448a zzh;
        private static volatile AbstractC3237fu<C3448a> zzi;
        private int zzc;
        private int zzd;
        private C3462h zze;
        private C3462h zzf;
        private boolean zzg;

        private C3448a() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$a$a */
        /* loaded from: classes.dex */
        public static final class C3449a extends AbstractC3187ed.AbstractC3189b<C3448a, C3449a> implements AbstractC3230fn {
            private C3449a() {
                super(C3448a.zzh);
            }

            /* renamed from: a */
            public final C3449a m17136a(int i) {
                m17974p();
                ((C3448a) this.f20108a).m17153a(i);
                return this;
            }

            /* renamed from: a */
            public final C3449a m17135a(C3462h.C3463a aVar) {
                m17974p();
                ((C3448a) this.f20108a).m17148a(aVar);
                return this;
            }

            /* renamed from: a */
            public final boolean m17137a() {
                return ((C3448a) this.f20108a).m17143d();
            }

            /* renamed from: b */
            public final C3462h m17132b() {
                return ((C3448a) this.f20108a).m17142e();
            }

            /* renamed from: a */
            public final C3449a m17134a(C3462h hVar) {
                m17974p();
                ((C3448a) this.f20108a).m17147a(hVar);
                return this;
            }

            /* renamed from: a */
            public final C3449a m17133a(boolean z) {
                m17974p();
                ((C3448a) this.f20108a).m17146a(z);
                return this;
            }

            /* synthetic */ C3449a(C3092as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m17154a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m17145b() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17153a(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        /* renamed from: c */
        public final C3462h m17144c() {
            C3462h hVar = this.zze;
            return hVar == null ? C3462h.m16776j() : hVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17148a(C3462h.C3463a aVar) {
            this.zze = (C3462h) ((AbstractC3187ed) aVar.mo17899t());
            this.zzc |= 2;
        }

        /* renamed from: d */
        public final boolean m17143d() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: e */
        public final C3462h m17142e() {
            C3462h hVar = this.zzf;
            return hVar == null ? C3462h.m16776j() : hVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17147a(C3462h hVar) {
            if (hVar != null) {
                this.zzf = hVar;
                this.zzc |= 4;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: f */
        public final boolean m17141f() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: g */
        public final boolean m17140g() {
            return this.zzg;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17146a(boolean z) {
            this.zzc |= 8;
            this.zzg = z;
        }

        /* renamed from: h */
        public static C3449a m17139h() {
            return zzh.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3092as.f19947a[i - 1]) {
                case 1:
                    return new C3448a();
                case 2:
                    return new C3449a(null);
                case 3:
                    return m17994a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0000\u0002\t\u0001\u0003\t\u0002\u0004\u0007\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    AbstractC3237fu<C3448a> fuVar = zzi;
                    if (fuVar == null) {
                        synchronized (C3448a.class) {
                            fuVar = zzi;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzh);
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
            C3448a aVar = new C3448a();
            zzh = aVar;
            AbstractC3187ed.m17992a(C3448a.class, aVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$b */
    /* loaded from: classes.dex */
    public static final class C3450b extends AbstractC3187ed<C3450b, C3451a> implements AbstractC3230fn {
        private static final C3450b zzf;
        private static volatile AbstractC3237fu<C3450b> zzg;
        private int zzc;
        private int zzd;
        private long zze;

        private C3450b() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$b$a */
        /* loaded from: classes.dex */
        public static final class C3451a extends AbstractC3187ed.AbstractC3189b<C3450b, C3451a> implements AbstractC3230fn {
            private C3451a() {
                super(C3450b.zzf);
            }

            /* renamed from: a */
            public final C3451a m17121a(int i) {
                m17974p();
                ((C3450b) this.f20108a).m17130a(i);
                return this;
            }

            /* renamed from: a */
            public final C3451a m17120a(long j) {
                m17974p();
                ((C3450b) this.f20108a).m17129a(j);
                return this;
            }

            /* synthetic */ C3451a(C3092as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m17131a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m17126b() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17130a(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        /* renamed from: c */
        public final boolean m17125c() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: d */
        public final long m17124d() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17129a(long j) {
            this.zzc |= 2;
            this.zze = j;
        }

        /* renamed from: e */
        public static C3451a m17123e() {
            return zzf.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3092as.f19947a[i - 1]) {
                case 1:
                    return new C3450b();
                case 2:
                    return new C3451a(null);
                case 3:
                    return m17994a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0002\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    AbstractC3237fu<C3450b> fuVar = zzg;
                    if (fuVar == null) {
                        synchronized (C3450b.class) {
                            fuVar = zzg;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzf);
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
            C3450b bVar = new C3450b();
            zzf = bVar;
            AbstractC3187ed.m17992a(C3450b.class, bVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$c */
    /* loaded from: classes.dex */
    public static final class C3452c extends AbstractC3187ed<C3452c, C3453a> implements AbstractC3230fn {
        private static final C3452c zzi;
        private static volatile AbstractC3237fu<C3452c> zzj;
        private int zzc;
        private AbstractC3201el<C3456e> zzd = m17985ap();
        private String zze = "";
        private long zzf;
        private long zzg;
        private int zzh;

        private C3452c() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$c$a */
        /* loaded from: classes.dex */
        public static final class C3453a extends AbstractC3187ed.AbstractC3189b<C3452c, C3453a> implements AbstractC3230fn {
            private C3453a() {
                super(C3452c.zzi);
            }

            /* renamed from: a */
            public final List<C3456e> m17090a() {
                return Collections.unmodifiableList(((C3452c) this.f20108a).m17119a());
            }

            /* renamed from: b */
            public final int m17082b() {
                return ((C3452c) this.f20108a).m17104b();
            }

            /* renamed from: a */
            public final C3456e m17089a(int i) {
                return ((C3452c) this.f20108a).m17118a(i);
            }

            /* renamed from: a */
            public final C3453a m17087a(int i, C3456e eVar) {
                m17974p();
                ((C3452c) this.f20108a).m17116a(i, eVar);
                return this;
            }

            /* renamed from: a */
            public final C3453a m17088a(int i, C3456e.C3457a aVar) {
                m17974p();
                ((C3452c) this.f20108a).m17117a(i, aVar);
                return this;
            }

            /* renamed from: a */
            public final C3453a m17084a(C3456e eVar) {
                m17974p();
                ((C3452c) this.f20108a).m17106a(eVar);
                return this;
            }

            /* renamed from: a */
            public final C3453a m17085a(C3456e.C3457a aVar) {
                m17974p();
                ((C3452c) this.f20108a).m17107a(aVar);
                return this;
            }

            /* renamed from: b */
            public final C3453a m17081b(int i) {
                m17974p();
                ((C3452c) this.f20108a).m17103b(i);
                return this;
            }

            /* renamed from: c */
            public final String m17079c() {
                return ((C3452c) this.f20108a).m17100c();
            }

            /* renamed from: a */
            public final C3453a m17083a(String str) {
                m17974p();
                ((C3452c) this.f20108a).m17105a(str);
                return this;
            }

            /* renamed from: d */
            public final boolean m17078d() {
                return ((C3452c) this.f20108a).m17099d();
            }

            /* renamed from: e */
            public final long m17077e() {
                return ((C3452c) this.f20108a).m17098e();
            }

            /* renamed from: a */
            public final C3453a m17086a(long j) {
                m17974p();
                ((C3452c) this.f20108a).m17115a(j);
                return this;
            }

            /* renamed from: f */
            public final long m17076f() {
                return ((C3452c) this.f20108a).m17096g();
            }

            /* renamed from: b */
            public final C3453a m17080b(long j) {
                m17974p();
                ((C3452c) this.f20108a).m17102b(j);
                return this;
            }

            /* synthetic */ C3453a(C3092as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final List<C3456e> m17119a() {
            return this.zzd;
        }

        /* renamed from: b */
        public final int m17104b() {
            return this.zzd.size();
        }

        /* renamed from: a */
        public final C3456e m17118a(int i) {
            return this.zzd.get(i);
        }

        /* renamed from: l */
        private final void m17091l() {
            if (!this.zzd.mo17937a()) {
                this.zzd = AbstractC3187ed.m17996a(this.zzd);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17116a(int i, C3456e eVar) {
            if (eVar != null) {
                m17091l();
                this.zzd.set(i, eVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17117a(int i, C3456e.C3457a aVar) {
            m17091l();
            this.zzd.set(i, (C3456e) ((AbstractC3187ed) aVar.mo17899t()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17106a(C3456e eVar) {
            if (eVar != null) {
                m17091l();
                this.zzd.add(eVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17107a(C3456e.C3457a aVar) {
            m17091l();
            this.zzd.add((C3456e) ((AbstractC3187ed) aVar.mo17899t()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m17103b(int i) {
            m17091l();
            this.zzd.remove(i);
        }

        /* renamed from: c */
        public final String m17100c() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17105a(String str) {
            if (str != null) {
                this.zzc |= 1;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: d */
        public final boolean m17099d() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: e */
        public final long m17098e() {
            return this.zzf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17115a(long j) {
            this.zzc |= 2;
            this.zzf = j;
        }

        /* renamed from: f */
        public final boolean m17097f() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: g */
        public final long m17096g() {
            return this.zzg;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m17102b(long j) {
            this.zzc |= 4;
            this.zzg = j;
        }

        /* renamed from: h */
        public final boolean m17095h() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: i */
        public final int m17094i() {
            return this.zzh;
        }

        /* renamed from: j */
        public static C3453a m17093j() {
            return zzi.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3092as.f19947a[i - 1]) {
                case 1:
                    return new C3452c();
                case 2:
                    return new C3453a(null);
                case 3:
                    return m17994a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002\b\u0000\u0003\u0002\u0001\u0004\u0002\u0002\u0005\u0004\u0003", new Object[]{"zzc", "zzd", C3456e.class, "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    AbstractC3237fu<C3452c> fuVar = zzj;
                    if (fuVar == null) {
                        synchronized (C3452c.class) {
                            fuVar = zzj;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzi);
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
            C3452c cVar = new C3452c();
            zzi = cVar;
            AbstractC3187ed.m17992a(C3452c.class, cVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$d */
    /* loaded from: classes.dex */
    public static final class C3454d extends AbstractC3187ed<C3454d, C3455a> implements AbstractC3230fn {
        private static final C3454d zzf;
        private static volatile AbstractC3237fu<C3454d> zzg;
        private int zzc;
        private String zzd = "";
        private long zze;

        private C3454d() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$d$a */
        /* loaded from: classes.dex */
        public static final class C3455a extends AbstractC3187ed.AbstractC3189b<C3454d, C3455a> implements AbstractC3230fn {
            private C3455a() {
                super(C3454d.zzf);
            }

            /* renamed from: a */
            public final C3455a m17068a(String str) {
                m17974p();
                ((C3454d) this.f20108a).m17071a(str);
                return this;
            }

            /* renamed from: a */
            public final C3455a m17069a(long j) {
                m17974p();
                ((C3454d) this.f20108a).m17074a(j);
                return this;
            }

            /* synthetic */ C3455a(C3092as asVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17071a(String str) {
            if (str != null) {
                this.zzc |= 1;
                this.zzd = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17074a(long j) {
            this.zzc |= 2;
            this.zze = j;
        }

        /* renamed from: a */
        public static C3455a m17075a() {
            return zzf.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3092as.f19947a[i - 1]) {
                case 1:
                    return new C3454d();
                case 2:
                    return new C3455a(null);
                case 3:
                    return m17994a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\b\u0000\u0002\u0002\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    AbstractC3237fu<C3454d> fuVar = zzg;
                    if (fuVar == null) {
                        synchronized (C3454d.class) {
                            fuVar = zzg;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzf);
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
            C3454d dVar = new C3454d();
            zzf = dVar;
            AbstractC3187ed.m17992a(C3454d.class, dVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$e */
    /* loaded from: classes.dex */
    public static final class C3456e extends AbstractC3187ed<C3456e, C3457a> implements AbstractC3230fn {
        private static final C3456e zzi;
        private static volatile AbstractC3237fu<C3456e> zzj;
        private int zzc;
        private String zzd = "";
        private String zze = "";
        private long zzf;
        private float zzg;
        private double zzh;

        private C3456e() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$e$a */
        /* loaded from: classes.dex */
        public static final class C3457a extends AbstractC3187ed.AbstractC3189b<C3456e, C3457a> implements AbstractC3230fn {
            private C3457a() {
                super(C3456e.zzi);
            }

            /* renamed from: a */
            public final C3457a m17041a(String str) {
                m17974p();
                ((C3456e) this.f20108a).m17060a(str);
                return this;
            }

            /* renamed from: b */
            public final C3457a m17039b(String str) {
                m17974p();
                ((C3456e) this.f20108a).m17056b(str);
                return this;
            }

            /* renamed from: a */
            public final C3457a m17044a() {
                m17974p();
                ((C3456e) this.f20108a).m17047j();
                return this;
            }

            /* renamed from: a */
            public final C3457a m17042a(long j) {
                m17974p();
                ((C3456e) this.f20108a).m17065a(j);
                return this;
            }

            /* renamed from: b */
            public final C3457a m17040b() {
                m17974p();
                ((C3456e) this.f20108a).m17046k();
                return this;
            }

            /* renamed from: a */
            public final C3457a m17043a(double d) {
                m17974p();
                ((C3456e) this.f20108a).m17066a(d);
                return this;
            }

            /* renamed from: c */
            public final C3457a m17038c() {
                m17974p();
                ((C3456e) this.f20108a).m17045l();
                return this;
            }

            /* synthetic */ C3457a(C3092as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final String m17067a() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17060a(String str) {
            if (str != null) {
                this.zzc |= 1;
                this.zzd = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: b */
        public final boolean m17059b() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: c */
        public final String m17055c() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m17056b(String str) {
            if (str != null) {
                this.zzc |= 2;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public final void m17047j() {
            this.zzc &= -3;
            this.zze = zzi.zze;
        }

        /* renamed from: d */
        public final boolean m17053d() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: e */
        public final long m17052e() {
            return this.zzf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17065a(long j) {
            this.zzc |= 4;
            this.zzf = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public final void m17046k() {
            this.zzc &= -5;
            this.zzf = 0L;
        }

        /* renamed from: f */
        public final boolean m17051f() {
            return (this.zzc & 16) != 0;
        }

        /* renamed from: g */
        public final double m17050g() {
            return this.zzh;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17066a(double d) {
            this.zzc |= 16;
            this.zzh = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public final void m17045l() {
            this.zzc &= -17;
            this.zzh = 0.0d;
        }

        /* renamed from: h */
        public static C3457a m17049h() {
            return zzi.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3092as.f19947a[i - 1]) {
                case 1:
                    return new C3456e();
                case 2:
                    return new C3457a(null);
                case 3:
                    return m17994a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0001\u0003\u0005\u0000\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    AbstractC3237fu<C3456e> fuVar = zzj;
                    if (fuVar == null) {
                        synchronized (C3456e.class) {
                            fuVar = zzj;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzi);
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
            C3456e eVar = new C3456e();
            zzi = eVar;
            AbstractC3187ed.m17992a(C3456e.class, eVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$f */
    /* loaded from: classes.dex */
    public static final class C3458f extends AbstractC3187ed<C3458f, C3459a> implements AbstractC3230fn {
        private static final C3458f zzd;
        private static volatile AbstractC3237fu<C3458f> zze;
        private AbstractC3201el<C3460g> zzc = m17985ap();

        private C3458f() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$f$a */
        /* loaded from: classes.dex */
        public static final class C3459a extends AbstractC3187ed.AbstractC3189b<C3458f, C3459a> implements AbstractC3230fn {
            private C3459a() {
                super(C3458f.zzd);
            }

            /* renamed from: a */
            public final C3460g m17031a(int i) {
                return ((C3458f) this.f20108a).m17036a(0);
            }

            /* renamed from: a */
            public final C3459a m17030a(C3460g.C3461a aVar) {
                m17974p();
                ((C3458f) this.f20108a).m17034a(aVar);
                return this;
            }

            /* synthetic */ C3459a(C3092as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final List<C3460g> m17037a() {
            return this.zzc;
        }

        /* renamed from: a */
        public final C3460g m17036a(int i) {
            return this.zzc.get(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17034a(C3460g.C3461a aVar) {
            if (!this.zzc.mo17937a()) {
                this.zzc = AbstractC3187ed.m17996a(this.zzc);
            }
            this.zzc.add((C3460g) ((AbstractC3187ed) aVar.mo17899t()));
        }

        /* renamed from: b */
        public static C3459a m17033b() {
            return zzd.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3092as.f19947a[i - 1]) {
                case 1:
                    return new C3458f();
                case 2:
                    return new C3459a(null);
                case 3:
                    return m17994a(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", C3460g.class});
                case 4:
                    return zzd;
                case 5:
                    AbstractC3237fu<C3458f> fuVar = zze;
                    if (fuVar == null) {
                        synchronized (C3458f.class) {
                            fuVar = zze;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzd);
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
            C3458f fVar = new C3458f();
            zzd = fVar;
            AbstractC3187ed.m17992a(C3458f.class, fVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$g */
    /* loaded from: classes.dex */
    public static final class C3460g extends AbstractC3187ed<C3460g, C3461a> implements AbstractC3230fn {
        private static final C3460g zzav;
        private static volatile AbstractC3237fu<C3460g> zzaw;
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
        private AbstractC3201el<C3452c> zzf = m17985ap();
        private AbstractC3201el<C3466j> zzg = m17985ap();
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
        private AbstractC3201el<C3448a> zzae = m17985ap();
        private String zzaf = "";
        private String zzaj = "";
        private String zzam = "";
        private String zzan = "";
        private String zzap = "";
        private AbstractC3199ej zzar = m17987an();
        private String zzau = "";

        private C3460g() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$g$a */
        /* loaded from: classes.dex */
        public static final class C3461a extends AbstractC3187ed.AbstractC3189b<C3460g, C3461a> implements AbstractC3230fn {
            private C3461a() {
                super(C3460g.zzav);
            }

            /* renamed from: a */
            public final C3461a m16862a(int i) {
                m17974p();
                ((C3460g) this.f20108a).m16943d(1);
                return this;
            }

            /* renamed from: a */
            public final List<C3452c> m16863a() {
                return Collections.unmodifiableList(((C3460g) this.f20108a).m16953c());
            }

            /* renamed from: b */
            public final int m16851b() {
                return ((C3460g) this.f20108a).m16944d();
            }

            /* renamed from: b */
            public final C3452c m16850b(int i) {
                return ((C3460g) this.f20108a).m17002a(i);
            }

            /* renamed from: a */
            public final C3461a m16861a(int i, C3452c.C3453a aVar) {
                m17974p();
                ((C3460g) this.f20108a).m17001a(i, aVar);
                return this;
            }

            /* renamed from: a */
            public final C3461a m16858a(C3452c.C3453a aVar) {
                m17974p();
                ((C3460g) this.f20108a).m16998a(aVar);
                return this;
            }

            /* renamed from: a */
            public final C3461a m16854a(Iterable<? extends C3452c> iterable) {
                m17974p();
                ((C3460g) this.f20108a).m16982a(iterable);
                return this;
            }

            /* renamed from: c */
            public final C3461a m16845c() {
                m17974p();
                ((C3460g) this.f20108a).m16971au();
                return this;
            }

            /* renamed from: c */
            public final C3461a m16844c(int i) {
                m17974p();
                ((C3460g) this.f20108a).m16933e(i);
                return this;
            }

            /* renamed from: d */
            public final List<C3466j> m16840d() {
                return Collections.unmodifiableList(((C3460g) this.f20108a).m16934e());
            }

            /* renamed from: e */
            public final int m16835e() {
                return ((C3460g) this.f20108a).m16926f();
            }

            /* renamed from: d */
            public final C3466j m16839d(int i) {
                return ((C3460g) this.f20108a).m16964b(i);
            }

            /* renamed from: a */
            public final C3461a m16860a(int i, C3466j jVar) {
                m17974p();
                ((C3460g) this.f20108a).m17000a(i, jVar);
                return this;
            }

            /* renamed from: a */
            public final C3461a m16856a(C3466j jVar) {
                m17974p();
                ((C3460g) this.f20108a).m16984a(jVar);
                return this;
            }

            /* renamed from: a */
            public final C3461a m16857a(C3466j.C3467a aVar) {
                m17974p();
                ((C3460g) this.f20108a).m16985a(aVar);
                return this;
            }

            /* renamed from: b */
            public final C3461a m16848b(Iterable<? extends C3466j> iterable) {
                m17974p();
                ((C3460g) this.f20108a).m16956b(iterable);
                return this;
            }

            /* renamed from: e */
            public final C3461a m16834e(int i) {
                m17974p();
                ((C3460g) this.f20108a).m16925f(i);
                return this;
            }

            /* renamed from: a */
            public final C3461a m16859a(long j) {
                m17974p();
                ((C3460g) this.f20108a).m16999a(j);
                return this;
            }

            /* renamed from: f */
            public final long m16831f() {
                return ((C3460g) this.f20108a).m16899j();
            }

            /* renamed from: b */
            public final C3461a m16849b(long j) {
                m17974p();
                ((C3460g) this.f20108a).m16963b(j);
                return this;
            }

            /* renamed from: g */
            public final long m16827g() {
                return ((C3460g) this.f20108a).m16888l();
            }

            /* renamed from: c */
            public final C3461a m16843c(long j) {
                m17974p();
                ((C3460g) this.f20108a).m16952c(j);
                return this;
            }

            /* renamed from: d */
            public final C3461a m16838d(long j) {
                m17974p();
                ((C3460g) this.f20108a).m16942d(j);
                return this;
            }

            /* renamed from: h */
            public final C3461a m16823h() {
                m17974p();
                ((C3460g) this.f20108a).m16969aw();
                return this;
            }

            /* renamed from: e */
            public final C3461a m16833e(long j) {
                m17974p();
                ((C3460g) this.f20108a).m16932e(j);
                return this;
            }

            /* renamed from: i */
            public final C3461a m16819i() {
                m17974p();
                ((C3460g) this.f20108a).m16968ax();
                return this;
            }

            /* renamed from: a */
            public final C3461a m16853a(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16981a(str);
                return this;
            }

            /* renamed from: b */
            public final C3461a m16847b(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16955b(str);
                return this;
            }

            /* renamed from: c */
            public final C3461a m16841c(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16945c(str);
                return this;
            }

            /* renamed from: d */
            public final C3461a m16836d(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16935d(str);
                return this;
            }

            /* renamed from: f */
            public final C3461a m16830f(int i) {
                m17974p();
                ((C3460g) this.f20108a).m16917g(i);
                return this;
            }

            /* renamed from: e */
            public final C3461a m16832e(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16927e(str);
                return this;
            }

            /* renamed from: j */
            public final String m16815j() {
                return ((C3460g) this.f20108a).m16866x();
            }

            /* renamed from: f */
            public final C3461a m16828f(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16919f(str);
                return this;
            }

            /* renamed from: g */
            public final C3461a m16824g(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16912g(str);
                return this;
            }

            /* renamed from: f */
            public final C3461a m16829f(long j) {
                m17974p();
                ((C3460g) this.f20108a).m16924f(j);
                return this;
            }

            /* renamed from: g */
            public final C3461a m16825g(long j) {
                m17974p();
                ((C3460g) this.f20108a).m16916g(j);
                return this;
            }

            /* renamed from: h */
            public final C3461a m16820h(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16906h(str);
                return this;
            }

            /* renamed from: a */
            public final C3461a m16852a(boolean z) {
                m17974p();
                ((C3460g) this.f20108a).m16980a(z);
                return this;
            }

            /* renamed from: i */
            public final C3461a m16816i(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16900i(str);
                return this;
            }

            /* renamed from: h */
            public final C3461a m16821h(long j) {
                m17974p();
                ((C3460g) this.f20108a).m16909h(j);
                return this;
            }

            /* renamed from: g */
            public final C3461a m16826g(int i) {
                m17974p();
                ((C3460g) this.f20108a).m16910h(i);
                return this;
            }

            /* renamed from: j */
            public final C3461a m16813j(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16894j(str);
                return this;
            }

            /* renamed from: k */
            public final C3461a m16812k() {
                m17974p();
                ((C3460g) this.f20108a).m16967ay();
                return this;
            }

            /* renamed from: l */
            public final String m16809l() {
                return ((C3460g) this.f20108a).m17017M();
            }

            /* renamed from: k */
            public final C3461a m16810k(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16889k(str);
                return this;
            }

            /* renamed from: b */
            public final C3461a m16846b(boolean z) {
                m17974p();
                ((C3460g) this.f20108a).m16954b(z);
                return this;
            }

            /* renamed from: c */
            public final C3461a m16842c(Iterable<? extends C3448a> iterable) {
                m17974p();
                ((C3460g) this.f20108a).m16946c(iterable);
                return this;
            }

            /* renamed from: m */
            public final C3461a m16806m() {
                m17974p();
                ((C3460g) this.f20108a).m16966az();
                return this;
            }

            /* renamed from: l */
            public final C3461a m16807l(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16884l(str);
                return this;
            }

            /* renamed from: h */
            public final C3461a m16822h(int i) {
                m17974p();
                ((C3460g) this.f20108a).m16904i(i);
                return this;
            }

            /* renamed from: m */
            public final C3461a m16805m(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16881m(str);
                return this;
            }

            /* renamed from: i */
            public final C3461a m16817i(long j) {
                m17974p();
                ((C3460g) this.f20108a).m16903i(j);
                return this;
            }

            /* renamed from: j */
            public final C3461a m16814j(long j) {
                m17974p();
                ((C3460g) this.f20108a).m16897j(j);
                return this;
            }

            /* renamed from: n */
            public final C3461a m16803n(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16878n(null);
                return this;
            }

            /* renamed from: n */
            public final C3461a m16804n() {
                m17974p();
                ((C3460g) this.f20108a).m16979aA();
                return this;
            }

            /* renamed from: i */
            public final C3461a m16818i(int i) {
                m17974p();
                ((C3460g) this.f20108a).m16898j(i);
                return this;
            }

            /* renamed from: o */
            public final C3461a m16802o(String str) {
                m17974p();
                ((C3460g) this.f20108a).m16875o(str);
                return this;
            }

            /* renamed from: a */
            public final C3461a m16855a(zzh.C3468a aVar) {
                m17974p();
                ((C3460g) this.f20108a).m16983a(aVar);
                return this;
            }

            /* renamed from: d */
            public final C3461a m16837d(Iterable<? extends Integer> iterable) {
                m17974p();
                ((C3460g) this.f20108a).m16936d(iterable);
                return this;
            }

            /* renamed from: k */
            public final C3461a m16811k(long j) {
                m17974p();
                ((C3460g) this.f20108a).m16892k(j);
                return this;
            }

            /* renamed from: l */
            public final C3461a m16808l(long j) {
                m17974p();
                ((C3460g) this.f20108a).m16887l(j);
                return this;
            }

            /* synthetic */ C3461a(C3092as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m17003a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m16965b() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m16943d(int i) {
            this.zzc |= 1;
            this.zze = i;
        }

        /* renamed from: c */
        public final List<C3452c> m16953c() {
            return this.zzf;
        }

        /* renamed from: d */
        public final int m16944d() {
            return this.zzf.size();
        }

        /* renamed from: a */
        public final C3452c m17002a(int i) {
            return this.zzf.get(i);
        }

        /* renamed from: at */
        private final void m16972at() {
            if (!this.zzf.mo17937a()) {
                this.zzf = AbstractC3187ed.m17996a(this.zzf);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17001a(int i, C3452c.C3453a aVar) {
            m16972at();
            this.zzf.set(i, (C3452c) ((AbstractC3187ed) aVar.mo17899t()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16998a(C3452c.C3453a aVar) {
            m16972at();
            this.zzf.add((C3452c) ((AbstractC3187ed) aVar.mo17899t()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16982a(Iterable<? extends C3452c> iterable) {
            m16972at();
            AbstractC3141cm.m18120a(iterable, this.zzf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: au */
        public final void m16971au() {
            this.zzf = m17985ap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public final void m16933e(int i) {
            m16972at();
            this.zzf.remove(i);
        }

        /* renamed from: e */
        public final List<C3466j> m16934e() {
            return this.zzg;
        }

        /* renamed from: f */
        public final int m16926f() {
            return this.zzg.size();
        }

        /* renamed from: b */
        public final C3466j m16964b(int i) {
            return this.zzg.get(i);
        }

        /* renamed from: av */
        private final void m16970av() {
            if (!this.zzg.mo17937a()) {
                this.zzg = AbstractC3187ed.m17996a(this.zzg);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17000a(int i, C3466j jVar) {
            if (jVar != null) {
                m16970av();
                this.zzg.set(i, jVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16984a(C3466j jVar) {
            if (jVar != null) {
                m16970av();
                this.zzg.add(jVar);
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16985a(C3466j.C3467a aVar) {
            m16970av();
            this.zzg.add((C3466j) ((AbstractC3187ed) aVar.mo17899t()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m16956b(Iterable<? extends C3466j> iterable) {
            m16970av();
            AbstractC3141cm.m18120a(iterable, this.zzg);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public final void m16925f(int i) {
            m16970av();
            this.zzg.remove(i);
        }

        /* renamed from: g */
        public final boolean m16918g() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: h */
        public final long m16911h() {
            return this.zzh;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16999a(long j) {
            this.zzc |= 2;
            this.zzh = j;
        }

        /* renamed from: i */
        public final boolean m16905i() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: j */
        public final long m16899j() {
            return this.zzi;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m16963b(long j) {
            this.zzc |= 4;
            this.zzi = j;
        }

        /* renamed from: k */
        public final boolean m16893k() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: l */
        public final long m16888l() {
            return this.zzj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public final void m16952c(long j) {
            this.zzc |= 8;
            this.zzj = j;
        }

        /* renamed from: m */
        public final boolean m16883m() {
            return (this.zzc & 16) != 0;
        }

        /* renamed from: n */
        public final long m16880n() {
            return this.zzk;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m16942d(long j) {
            this.zzc |= 16;
            this.zzk = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: aw */
        public final void m16969aw() {
            this.zzc &= -17;
            this.zzk = 0L;
        }

        /* renamed from: o */
        public final boolean m16877o() {
            return (this.zzc & 32) != 0;
        }

        /* renamed from: p */
        public final long m16874p() {
            return this.zzl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public final void m16932e(long j) {
            this.zzc |= 32;
            this.zzl = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: ax */
        public final void m16968ax() {
            this.zzc &= -33;
            this.zzl = 0L;
        }

        /* renamed from: q */
        public final String m16873q() {
            return this.zzm;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16981a(String str) {
            if (str != null) {
                this.zzc |= 64;
                this.zzm = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: r */
        public final String m16872r() {
            return this.zzn;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m16955b(String str) {
            if (str != null) {
                this.zzc |= 128;
                this.zzn = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: s */
        public final String m16871s() {
            return this.zzo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public final void m16945c(String str) {
            if (str != null) {
                this.zzc |= 256;
                this.zzo = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: t */
        public final String m16870t() {
            return this.zzp;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m16935d(String str) {
            if (str != null) {
                this.zzc |= 512;
                this.zzp = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: u */
        public final boolean m16869u() {
            return (this.zzc & 1024) != 0;
        }

        /* renamed from: v */
        public final int m16868v() {
            return this.zzq;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public final void m16917g(int i) {
            this.zzc |= 1024;
            this.zzq = i;
        }

        /* renamed from: w */
        public final String m16867w() {
            return this.zzr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public final void m16927e(String str) {
            if (str != null) {
                this.zzc |= 2048;
                this.zzr = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: x */
        public final String m16866x() {
            return this.zzs;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public final void m16919f(String str) {
            if (str != null) {
                this.zzc |= 4096;
                this.zzs = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: y */
        public final String m16865y() {
            return this.zzt;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public final void m16912g(String str) {
            if (str != null) {
                this.zzc |= 8192;
                this.zzt = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: z */
        public final boolean m16864z() {
            return (this.zzc & 16384) != 0;
        }

        /* renamed from: A */
        public final long m17029A() {
            return this.zzu;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public final void m16924f(long j) {
            this.zzc |= 16384;
            this.zzu = j;
        }

        /* renamed from: B */
        public final boolean m17028B() {
            return (this.zzc & 32768) != 0;
        }

        /* renamed from: C */
        public final long m17027C() {
            return this.zzv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public final void m16916g(long j) {
            this.zzc |= 32768;
            this.zzv = j;
        }

        /* renamed from: D */
        public final String m17026D() {
            return this.zzw;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public final void m16906h(String str) {
            if (str != null) {
                this.zzc |= 65536;
                this.zzw = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: E */
        public final boolean m17025E() {
            return (this.zzc & 131072) != 0;
        }

        /* renamed from: F */
        public final boolean m17024F() {
            return this.zzx;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16980a(boolean z) {
            this.zzc |= 131072;
            this.zzx = z;
        }

        /* renamed from: G */
        public final String m17023G() {
            return this.zzy;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public final void m16900i(String str) {
            if (str != null) {
                this.zzc |= 262144;
                this.zzy = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: H */
        public final boolean m17022H() {
            return (this.zzc & 524288) != 0;
        }

        /* renamed from: I */
        public final long m17021I() {
            return this.zzz;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public final void m16909h(long j) {
            this.zzc |= 524288;
            this.zzz = j;
        }

        /* renamed from: J */
        public final boolean m17020J() {
            return (this.zzc & 1048576) != 0;
        }

        /* renamed from: K */
        public final int m17019K() {
            return this.zzaa;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public final void m16910h(int i) {
            this.zzc |= 1048576;
            this.zzaa = i;
        }

        /* renamed from: L */
        public final String m17018L() {
            return this.zzab;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public final void m16894j(String str) {
            if (str != null) {
                this.zzc |= 2097152;
                this.zzab = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: ay */
        public final void m16967ay() {
            this.zzc &= -2097153;
            this.zzab = zzav.zzab;
        }

        /* renamed from: M */
        public final String m17017M() {
            return this.zzac;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public final void m16889k(String str) {
            if (str != null) {
                this.zzc |= 4194304;
                this.zzac = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: N */
        public final boolean m17016N() {
            return (this.zzc & 8388608) != 0;
        }

        /* renamed from: O */
        public final boolean m17015O() {
            return this.zzad;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m16954b(boolean z) {
            this.zzc |= 8388608;
            this.zzad = z;
        }

        /* renamed from: P */
        public final List<C3448a> m17014P() {
            return this.zzae;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public final void m16946c(Iterable<? extends C3448a> iterable) {
            if (!this.zzae.mo17937a()) {
                this.zzae = AbstractC3187ed.m17996a(this.zzae);
            }
            AbstractC3141cm.m18120a(iterable, this.zzae);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: az */
        public final void m16966az() {
            this.zzae = m17985ap();
        }

        /* renamed from: Q */
        public final String m17013Q() {
            return this.zzaf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public final void m16884l(String str) {
            if (str != null) {
                this.zzc |= 16777216;
                this.zzaf = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: R */
        public final boolean m17012R() {
            return (this.zzc & 33554432) != 0;
        }

        /* renamed from: S */
        public final int m17011S() {
            return this.zzag;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public final void m16904i(int i) {
            this.zzc |= 33554432;
            this.zzag = i;
        }

        /* renamed from: T */
        public final String m17010T() {
            return this.zzaj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public final void m16881m(String str) {
            if (str != null) {
                this.zzc |= 268435456;
                this.zzaj = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: U */
        public final boolean m17009U() {
            return (this.zzc & 536870912) != 0;
        }

        /* renamed from: V */
        public final long m17008V() {
            return this.zzak;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public final void m16903i(long j) {
            this.zzc |= 536870912;
            this.zzak = j;
        }

        /* renamed from: W */
        public final boolean m17007W() {
            return (this.zzc & 1073741824) != 0;
        }

        /* renamed from: X */
        public final long m17006X() {
            return this.zzal;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public final void m16897j(long j) {
            this.zzc |= 1073741824;
            this.zzal = j;
        }

        /* renamed from: Y */
        public final String m17005Y() {
            return this.zzam;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public final void m16878n(String str) {
            if (str != null) {
                this.zzc |= Integer.MIN_VALUE;
                this.zzam = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: aA */
        public final void m16979aA() {
            this.zzc &= Integer.MAX_VALUE;
            this.zzam = zzav.zzam;
        }

        /* renamed from: Z */
        public final boolean m17004Z() {
            return (this.zzd & 2) != 0;
        }

        /* renamed from: aa */
        public final int m16978aa() {
            return this.zzao;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public final void m16898j(int i) {
            this.zzd |= 2;
            this.zzao = i;
        }

        /* renamed from: ab */
        public final String m16977ab() {
            return this.zzap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: o */
        public final void m16875o(String str) {
            if (str != null) {
                this.zzd |= 4;
                this.zzap = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16983a(zzh.C3468a aVar) {
            this.zzaq = (zzh) ((AbstractC3187ed) aVar.mo17899t());
            this.zzd |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m16936d(Iterable<? extends Integer> iterable) {
            if (!this.zzar.mo17937a()) {
                AbstractC3199ej ejVar = this.zzar;
                int size = ejVar.size();
                this.zzar = ejVar.mo17946b(size == 0 ? 10 : size << 1);
            }
            AbstractC3141cm.m18120a(iterable, this.zzar);
        }

        /* renamed from: ac */
        public final boolean m16976ac() {
            return (this.zzd & 16) != 0;
        }

        /* renamed from: ad */
        public final long m16975ad() {
            return this.zzas;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public final void m16892k(long j) {
            this.zzd |= 16;
            this.zzas = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public final void m16887l(long j) {
            this.zzd |= 32;
            this.zzat = j;
        }

        /* renamed from: ae */
        public static C3461a m16974ae() {
            return zzav.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3092as.f19947a[i - 1]) {
                case 1:
                    return new C3460g();
                case 2:
                    return new C3461a(null);
                case 3:
                    return m17994a(zzav, "\u0001+\u0000\u0002\u00012+\u0000\u0004\u0000\u0001\u0004\u0000\u0002\u001b\u0003\u001b\u0004\u0002\u0001\u0005\u0002\u0002\u0006\u0002\u0003\u0007\u0002\u0005\b\b\u0006\t\b\u0007\n\b\b\u000b\b\t\f\u0004\n\r\b\u000b\u000e\b\f\u0010\b\r\u0011\u0002\u000e\u0012\u0002\u000f\u0013\b\u0010\u0014\u0007\u0011\u0015\b\u0012\u0016\u0002\u0013\u0017\u0004\u0014\u0018\b\u0015\u0019\b\u0016\u001a\u0002\u0004\u001c\u0007\u0017\u001d\u001b\u001e\b\u0018\u001f\u0004\u0019 \u0004\u001a!\u0004\u001b\"\b\u001c#\u0002\u001d$\u0002\u001e%\b\u001f&\b '\u0004!)\b\",\t#-\u001d.\u0002$/\u0002%2\b&", new Object[]{"zzc", "zzd", "zze", "zzf", C3452c.class, "zzg", C3466j.class, "zzh", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaa", "zzab", "zzac", "zzk", "zzad", "zzae", C3448a.class, "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau"});
                case 4:
                    return zzav;
                case 5:
                    AbstractC3237fu<C3460g> fuVar = zzaw;
                    if (fuVar == null) {
                        synchronized (C3460g.class) {
                            fuVar = zzaw;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzav);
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
            C3460g gVar = new C3460g();
            zzav = gVar;
            AbstractC3187ed.m17992a(C3460g.class, gVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$h */
    /* loaded from: classes.dex */
    public static final class C3462h extends AbstractC3187ed<C3462h, C3463a> implements AbstractC3230fn {
        private static final C3462h zzg;
        private static volatile AbstractC3237fu<C3462h> zzh;
        private AbstractC3202em zzc = m17986ao();
        private AbstractC3202em zzd = m17986ao();
        private AbstractC3201el<C3450b> zze = m17985ap();
        private AbstractC3201el<C3464i> zzf = m17985ap();

        private C3462h() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$h$a */
        /* loaded from: classes.dex */
        public static final class C3463a extends AbstractC3187ed.AbstractC3189b<C3462h, C3463a> implements AbstractC3230fn {
            private C3463a() {
                super(C3462h.zzg);
            }

            /* renamed from: a */
            public final C3463a m16768a(Iterable<? extends Long> iterable) {
                m17974p();
                ((C3462h) this.f20108a).m16796a(iterable);
                return this;
            }

            /* renamed from: a */
            public final C3463a m16770a() {
                m17974p();
                ((C3462h) this.f20108a).m16774l();
                return this;
            }

            /* renamed from: b */
            public final C3463a m16765b(Iterable<? extends Long> iterable) {
                m17974p();
                ((C3462h) this.f20108a).m16790b(iterable);
                return this;
            }

            /* renamed from: b */
            public final C3463a m16767b() {
                m17974p();
                ((C3462h) this.f20108a).m16773m();
                return this;
            }

            /* renamed from: c */
            public final C3463a m16764c(Iterable<? extends C3450b> iterable) {
                m17974p();
                ((C3462h) this.f20108a).m16787c(iterable);
                return this;
            }

            /* renamed from: a */
            public final C3463a m16769a(int i) {
                m17974p();
                ((C3462h) this.f20108a).m16785d(i);
                return this;
            }

            /* renamed from: d */
            public final C3463a m16763d(Iterable<? extends C3464i> iterable) {
                m17974p();
                ((C3462h) this.f20108a).m16783d(iterable);
                return this;
            }

            /* renamed from: b */
            public final C3463a m16766b(int i) {
                m17974p();
                ((C3462h) this.f20108a).m16781e(i);
                return this;
            }

            /* synthetic */ C3463a(C3092as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final List<Long> m16801a() {
            return this.zzc;
        }

        /* renamed from: b */
        public final int m16795b() {
            return this.zzc.size();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16796a(Iterable<? extends Long> iterable) {
            if (!this.zzc.mo17937a()) {
                this.zzc = AbstractC3187ed.m17995a(this.zzc);
            }
            AbstractC3141cm.m18120a(iterable, this.zzc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public final void m16774l() {
            this.zzc = m17986ao();
        }

        /* renamed from: c */
        public final List<Long> m16789c() {
            return this.zzd;
        }

        /* renamed from: d */
        public final int m16786d() {
            return this.zzd.size();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m16790b(Iterable<? extends Long> iterable) {
            if (!this.zzd.mo17937a()) {
                this.zzd = AbstractC3187ed.m17995a(this.zzd);
            }
            AbstractC3141cm.m18120a(iterable, this.zzd);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public final void m16773m() {
            this.zzd = m17986ao();
        }

        /* renamed from: e */
        public final List<C3450b> m16782e() {
            return this.zze;
        }

        /* renamed from: f */
        public final int m16780f() {
            return this.zze.size();
        }

        /* renamed from: a */
        public final C3450b m16800a(int i) {
            return this.zze.get(i);
        }

        /* renamed from: n */
        private final void m16772n() {
            if (!this.zze.mo17937a()) {
                this.zze = AbstractC3187ed.m17996a(this.zze);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public final void m16787c(Iterable<? extends C3450b> iterable) {
            m16772n();
            AbstractC3141cm.m18120a(iterable, this.zze);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m16785d(int i) {
            m16772n();
            this.zze.remove(i);
        }

        /* renamed from: g */
        public final List<C3464i> m16779g() {
            return this.zzf;
        }

        /* renamed from: h */
        public final int m16778h() {
            return this.zzf.size();
        }

        /* renamed from: b */
        public final C3464i m16794b(int i) {
            return this.zzf.get(i);
        }

        /* renamed from: o */
        private final void m16771o() {
            if (!this.zzf.mo17937a()) {
                this.zzf = AbstractC3187ed.m17996a(this.zzf);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m16783d(Iterable<? extends C3464i> iterable) {
            m16771o();
            AbstractC3141cm.m18120a(iterable, this.zzf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public final void m16781e(int i) {
            m16771o();
            this.zzf.remove(i);
        }

        /* renamed from: i */
        public static C3463a m16777i() {
            return zzg.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3092as.f19947a[i - 1]) {
                case 1:
                    return new C3462h();
                case 2:
                    return new C3463a(null);
                case 3:
                    return m17994a(zzg, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzc", "zzd", "zze", C3450b.class, "zzf", C3464i.class});
                case 4:
                    return zzg;
                case 5:
                    AbstractC3237fu<C3462h> fuVar = zzh;
                    if (fuVar == null) {
                        synchronized (C3462h.class) {
                            fuVar = zzh;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzg);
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
        public static C3462h m16776j() {
            return zzg;
        }

        static {
            C3462h hVar = new C3462h();
            zzg = hVar;
            AbstractC3187ed.m17992a(C3462h.class, hVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$i */
    /* loaded from: classes.dex */
    public static final class C3464i extends AbstractC3187ed<C3464i, C3465a> implements AbstractC3230fn {
        private static final C3464i zzf;
        private static volatile AbstractC3237fu<C3464i> zzg;
        private int zzc;
        private int zzd;
        private AbstractC3202em zze = m17986ao();

        private C3464i() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$i$a */
        /* loaded from: classes.dex */
        public static final class C3465a extends AbstractC3187ed.AbstractC3189b<C3464i, C3465a> implements AbstractC3230fn {
            private C3465a() {
                super(C3464i.zzf);
            }

            /* renamed from: a */
            public final C3465a m16745a(int i) {
                m17974p();
                ((C3464i) this.f20108a).m16753b(i);
                return this;
            }

            /* renamed from: a */
            public final C3465a m16744a(long j) {
                m17974p();
                ((C3464i) this.f20108a).m16760a(j);
                return this;
            }

            /* renamed from: a */
            public final C3465a m16743a(Iterable<? extends Long> iterable) {
                m17974p();
                ((C3464i) this.f20108a).m16755a(iterable);
                return this;
            }

            /* renamed from: a */
            public final C3465a m16746a() {
                m17974p();
                ((C3464i) this.f20108a).m16747h();
                return this;
            }

            /* synthetic */ C3465a(C3092as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m16762a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m16754b() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m16753b(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        /* renamed from: c */
        public final List<Long> m16752c() {
            return this.zze;
        }

        /* renamed from: d */
        public final int m16751d() {
            return this.zze.size();
        }

        /* renamed from: a */
        public final long m16761a(int i) {
            return this.zze.mo17923b(i);
        }

        /* renamed from: g */
        private final void m16748g() {
            if (!this.zze.mo17937a()) {
                this.zze = AbstractC3187ed.m17995a(this.zze);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16760a(long j) {
            m16748g();
            this.zze.mo17924a(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16755a(Iterable<? extends Long> iterable) {
            m16748g();
            AbstractC3141cm.m18120a(iterable, this.zze);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public final void m16747h() {
            this.zze = m17986ao();
        }

        /* renamed from: e */
        public static C3465a m16750e() {
            return zzf.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3092as.f19947a[i - 1]) {
                case 1:
                    return new C3464i();
                case 2:
                    return new C3465a(null);
                case 3:
                    return m17994a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0004\u0000\u0002\u0014", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    AbstractC3237fu<C3464i> fuVar = zzg;
                    if (fuVar == null) {
                        synchronized (C3464i.class) {
                            fuVar = zzg;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzf);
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
            C3464i iVar = new C3464i();
            zzf = iVar;
            AbstractC3187ed.m17992a(C3464i.class, iVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbr$j */
    /* loaded from: classes.dex */
    public static final class C3466j extends AbstractC3187ed<C3466j, C3467a> implements AbstractC3230fn {
        private static final C3466j zzj;
        private static volatile AbstractC3237fu<C3466j> zzk;
        private int zzc;
        private long zzd;
        private String zze = "";
        private String zzf = "";
        private long zzg;
        private float zzh;
        private double zzi;

        private C3466j() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbr$j$a */
        /* loaded from: classes.dex */
        public static final class C3467a extends AbstractC3187ed.AbstractC3189b<C3466j, C3467a> implements AbstractC3230fn {
            private C3467a() {
                super(C3466j.zzj);
            }

            /* renamed from: a */
            public final C3467a m16713a(long j) {
                m17974p();
                ((C3466j) this.f20108a).m16740a(j);
                return this;
            }

            /* renamed from: a */
            public final C3467a m16712a(String str) {
                m17974p();
                ((C3466j) this.f20108a).m16735a(str);
                return this;
            }

            /* renamed from: b */
            public final C3467a m16709b(String str) {
                m17974p();
                ((C3466j) this.f20108a).m16729b(str);
                return this;
            }

            /* renamed from: a */
            public final C3467a m16715a() {
                m17974p();
                ((C3466j) this.f20108a).m16718l();
                return this;
            }

            /* renamed from: b */
            public final C3467a m16710b(long j) {
                m17974p();
                ((C3466j) this.f20108a).m16733b(j);
                return this;
            }

            /* renamed from: b */
            public final C3467a m16711b() {
                m17974p();
                ((C3466j) this.f20108a).m16717m();
                return this;
            }

            /* renamed from: a */
            public final C3467a m16714a(double d) {
                m17974p();
                ((C3466j) this.f20108a).m16741a(d);
                return this;
            }

            /* renamed from: c */
            public final C3467a m16708c() {
                m17974p();
                ((C3466j) this.f20108a).m16716n();
                return this;
            }

            /* synthetic */ C3467a(C3092as asVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m16742a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final long m16734b() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16740a(long j) {
            this.zzc |= 1;
            this.zzd = j;
        }

        /* renamed from: c */
        public final String m16728c() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16735a(String str) {
            if (str != null) {
                this.zzc |= 2;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: d */
        public final boolean m16726d() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: e */
        public final String m16725e() {
            return this.zzf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m16729b(String str) {
            if (str != null) {
                this.zzc |= 4;
                this.zzf = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public final void m16718l() {
            this.zzc &= -5;
            this.zzf = zzj.zzf;
        }

        /* renamed from: f */
        public final boolean m16724f() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: g */
        public final long m16723g() {
            return this.zzg;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final void m16733b(long j) {
            this.zzc |= 8;
            this.zzg = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public final void m16717m() {
            this.zzc &= -9;
            this.zzg = 0L;
        }

        /* renamed from: h */
        public final boolean m16722h() {
            return (this.zzc & 32) != 0;
        }

        /* renamed from: i */
        public final double m16721i() {
            return this.zzi;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16741a(double d) {
            this.zzc |= 32;
            this.zzi = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public final void m16716n() {
            this.zzc &= -33;
            this.zzi = 0.0d;
        }

        /* renamed from: j */
        public static C3467a m16720j() {
            return zzj.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3092as.f19947a[i - 1]) {
                case 1:
                    return new C3466j();
                case 2:
                    return new C3467a(null);
                case 3:
                    return m17994a(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0002\u0000\u0002\b\u0001\u0003\b\u0002\u0004\u0002\u0003\u0005\u0001\u0004\u0006\u0000\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    AbstractC3237fu<C3466j> fuVar = zzk;
                    if (fuVar == null) {
                        synchronized (C3466j.class) {
                            fuVar = zzk;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzj);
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
            C3466j jVar = new C3466j();
            zzj = jVar;
            AbstractC3187ed.m17992a(C3466j.class, jVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class zzh extends AbstractC3187ed<zzh, C3468a> implements AbstractC3230fn {
        private static final zzh zzf;
        private static volatile AbstractC3237fu<zzh> zzg;
        private int zzc;
        private int zzd = 1;
        private AbstractC3201el<C3454d> zze = m17985ap();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public enum zza implements AbstractC3198ei {
            RADS(1),
            PROVISIONING(2);
            

            /* renamed from: c */
            private static final AbstractC3197eh<zza> f20531c = new C3094au();
            private final int zzd;

            @Override // com.google.android.gms.internal.measurement.AbstractC3198ei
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

            public static AbstractC3200ek zzb() {
                return C3093at.f19948a;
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
        public static final class C3468a extends AbstractC3187ed.AbstractC3189b<zzh, C3468a> implements AbstractC3230fn {
            private C3468a() {
                super(zzh.zzf);
            }

            /* renamed from: a */
            public final C3468a m16702a(C3454d.C3455a aVar) {
                m17974p();
                ((zzh) this.f20108a).m16705a(aVar);
                return this;
            }

            /* synthetic */ C3468a(C3092as asVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m16705a(C3454d.C3455a aVar) {
            if (!this.zze.mo17937a()) {
                this.zze = AbstractC3187ed.m17996a(this.zze);
            }
            this.zze.add((C3454d) ((AbstractC3187ed) aVar.mo17899t()));
        }

        /* renamed from: a */
        public static C3468a m16707a() {
            return zzf.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3092as.f19947a[i - 1]) {
                case 1:
                    return new zzh();
                case 2:
                    return new C3468a(null);
                case 3:
                    return m17994a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0000\u0002\u001b", new Object[]{"zzc", "zzd", zza.zzb(), "zze", C3454d.class});
                case 4:
                    return zzf;
                case 5:
                    AbstractC3237fu<zzh> fuVar = zzg;
                    if (fuVar == null) {
                        synchronized (zzh.class) {
                            fuVar = zzg;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzf);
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
            AbstractC3187ed.m17992a(zzh.class, zzhVar);
        }
    }
}
