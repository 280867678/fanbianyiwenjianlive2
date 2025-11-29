package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3187ed;
import java.util.List;
import kotlin.text.Typography;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class zzbj {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbj$a */
    /* loaded from: classes.dex */
    public static final class C3438a extends AbstractC3187ed<C3438a, C3439a> implements AbstractC3230fn {
        private static final C3438a zzi;
        private static volatile AbstractC3237fu<C3438a> zzj;
        private int zzc;
        private int zzd;
        private AbstractC3201el<C3444d> zze = m17985ap();
        private AbstractC3201el<C3440b> zzf = m17985ap();
        private boolean zzg;
        private boolean zzh;

        private C3438a() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbj$a$a */
        /* loaded from: classes.dex */
        public static final class C3439a extends AbstractC3187ed.AbstractC3189b<C3438a, C3439a> implements AbstractC3230fn {
            private C3439a() {
                super(C3438a.zzi);
            }

            /* renamed from: a */
            public final int m17230a() {
                return ((C3438a) this.f20108a).m17234d();
            }

            /* renamed from: a */
            public final C3444d m17229a(int i) {
                return ((C3438a) this.f20108a).m17242a(i);
            }

            /* renamed from: a */
            public final C3439a m17227a(int i, C3444d.C3445a aVar) {
                m17974p();
                ((C3438a) this.f20108a).m17240a(i, aVar);
                return this;
            }

            /* renamed from: b */
            public final int m17226b() {
                return ((C3438a) this.f20108a).m17232f();
            }

            /* renamed from: b */
            public final C3440b m17225b(int i) {
                return ((C3438a) this.f20108a).m17236b(i);
            }

            /* renamed from: a */
            public final C3439a m17228a(int i, C3440b.C3441a aVar) {
                m17974p();
                ((C3438a) this.f20108a).m17241a(i, aVar);
                return this;
            }

            /* synthetic */ C3439a(C3079al alVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m17243a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m17237b() {
            return this.zzd;
        }

        /* renamed from: c */
        public final List<C3444d> m17235c() {
            return this.zze;
        }

        /* renamed from: d */
        public final int m17234d() {
            return this.zze.size();
        }

        /* renamed from: a */
        public final C3444d m17242a(int i) {
            return this.zze.get(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17240a(int i, C3444d.C3445a aVar) {
            if (!this.zze.mo17937a()) {
                this.zze = AbstractC3187ed.m17996a(this.zze);
            }
            this.zze.set(i, (C3444d) ((AbstractC3187ed) aVar.mo17899t()));
        }

        /* renamed from: e */
        public final List<C3440b> m17233e() {
            return this.zzf;
        }

        /* renamed from: f */
        public final int m17232f() {
            return this.zzf.size();
        }

        /* renamed from: b */
        public final C3440b m17236b(int i) {
            return this.zzf.get(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17241a(int i, C3440b.C3441a aVar) {
            if (!this.zzf.mo17937a()) {
                this.zzf = AbstractC3187ed.m17996a(this.zzf);
            }
            this.zzf.set(i, (C3440b) ((AbstractC3187ed) aVar.mo17899t()));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3079al.f19943a[i - 1]) {
                case 1:
                    return new C3438a();
                case 2:
                    return new C3439a(null);
                case 3:
                    return m17994a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001\u0004\u0000\u0002\u001b\u0003\u001b\u0004\u0007\u0001\u0005\u0007\u0002", new Object[]{"zzc", "zzd", "zze", C3444d.class, "zzf", C3440b.class, "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    AbstractC3237fu<C3438a> fuVar = zzj;
                    if (fuVar == null) {
                        synchronized (C3438a.class) {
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
            C3438a aVar = new C3438a();
            zzi = aVar;
            AbstractC3187ed.m17992a(C3438a.class, aVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbj$b */
    /* loaded from: classes.dex */
    public static final class C3440b extends AbstractC3187ed<C3440b, C3441a> implements AbstractC3230fn {
        private static final C3440b zzl;
        private static volatile AbstractC3237fu<C3440b> zzm;
        private int zzc;
        private int zzd;
        private String zze = "";
        private AbstractC3201el<C3442c> zzf = m17985ap();
        private boolean zzg;
        private zzd zzh;
        private boolean zzi;
        private boolean zzj;
        private boolean zzk;

        private C3440b() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbj$b$a */
        /* loaded from: classes.dex */
        public static final class C3441a extends AbstractC3187ed.AbstractC3189b<C3440b, C3441a> implements AbstractC3230fn {
            private C3441a() {
                super(C3440b.zzl);
            }

            /* renamed from: a */
            public final String m17206a() {
                return ((C3440b) this.f20108a).m17217c();
            }

            /* renamed from: a */
            public final C3441a m17203a(String str) {
                m17974p();
                ((C3440b) this.f20108a).m17219a(str);
                return this;
            }

            /* renamed from: b */
            public final int m17202b() {
                return ((C3440b) this.f20108a).m17215e();
            }

            /* renamed from: a */
            public final C3442c m17205a(int i) {
                return ((C3440b) this.f20108a).m17223a(i);
            }

            /* renamed from: a */
            public final C3441a m17204a(int i, C3442c cVar) {
                m17974p();
                ((C3440b) this.f20108a).m17222a(i, cVar);
                return this;
            }

            /* synthetic */ C3441a(C3079al alVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m17224a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m17218b() {
            return this.zzd;
        }

        /* renamed from: c */
        public final String m17217c() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17219a(String str) {
            if (str != null) {
                this.zzc |= 2;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: d */
        public final List<C3442c> m17216d() {
            return this.zzf;
        }

        /* renamed from: e */
        public final int m17215e() {
            return this.zzf.size();
        }

        /* renamed from: a */
        public final C3442c m17223a(int i) {
            return this.zzf.get(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17222a(int i, C3442c cVar) {
            if (cVar != null) {
                if (!this.zzf.mo17937a()) {
                    this.zzf = AbstractC3187ed.m17996a(this.zzf);
                }
                this.zzf.set(i, cVar);
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: f */
        public final boolean m17214f() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: g */
        public final zzd m17213g() {
            zzd zzdVar = this.zzh;
            return zzdVar == null ? zzd.m17166k() : zzdVar;
        }

        /* renamed from: h */
        public final boolean m17212h() {
            return this.zzi;
        }

        /* renamed from: i */
        public final boolean m17211i() {
            return this.zzj;
        }

        /* renamed from: j */
        public final boolean m17210j() {
            return (this.zzc & 64) != 0;
        }

        /* renamed from: k */
        public final boolean m17209k() {
            return this.zzk;
        }

        /* renamed from: l */
        public static C3441a m17208l() {
            return zzl.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3079al.f19943a[i - 1]) {
                case 1:
                    return new C3440b();
                case 2:
                    return new C3441a(null);
                case 3:
                    return m17994a(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u001b\u0004\u0007\u0002\u0005\t\u0003\u0006\u0007\u0004\u0007\u0007\u0005\b\u0007\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", C3442c.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
                case 4:
                    return zzl;
                case 5:
                    AbstractC3237fu<C3440b> fuVar = zzm;
                    if (fuVar == null) {
                        synchronized (C3440b.class) {
                            fuVar = zzm;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzl);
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
            C3440b bVar = new C3440b();
            zzl = bVar;
            AbstractC3187ed.m17992a(C3440b.class, bVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbj$c */
    /* loaded from: classes.dex */
    public static final class C3442c extends AbstractC3187ed<C3442c, C3443a> implements AbstractC3230fn {
        private static final C3442c zzh;
        private static volatile AbstractC3237fu<C3442c> zzi;
        private int zzc;
        private zzf zzd;
        private zzd zze;
        private boolean zzf;
        private String zzg = "";

        private C3442c() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbj$c$a */
        /* loaded from: classes.dex */
        public static final class C3443a extends AbstractC3187ed.AbstractC3189b<C3442c, C3443a> implements AbstractC3230fn {
            private C3443a() {
                super(C3442c.zzh);
            }

            /* renamed from: a */
            public final C3443a m17190a(String str) {
                m17974p();
                ((C3442c) this.f20108a).m17199a(str);
                return this;
            }

            /* synthetic */ C3443a(C3079al alVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m17201a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final zzf m17198b() {
            zzf zzfVar = this.zzd;
            return zzfVar == null ? zzf.m17156i() : zzfVar;
        }

        /* renamed from: c */
        public final boolean m17197c() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: d */
        public final zzd m17196d() {
            zzd zzdVar = this.zze;
            return zzdVar == null ? zzd.m17166k() : zzdVar;
        }

        /* renamed from: e */
        public final boolean m17195e() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: f */
        public final boolean m17194f() {
            return this.zzf;
        }

        /* renamed from: g */
        public final String m17193g() {
            return this.zzg;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17199a(String str) {
            if (str != null) {
                this.zzc |= 8;
                this.zzg = str;
                return;
            }
            throw new NullPointerException();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3079al.f19943a[i - 1]) {
                case 1:
                    return new C3442c();
                case 2:
                    return new C3443a(null);
                case 3:
                    return m17994a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0000\u0002\t\u0001\u0003\u0007\u0002\u0004\b\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    AbstractC3237fu<C3442c> fuVar = zzi;
                    if (fuVar == null) {
                        synchronized (C3442c.class) {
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

        /* renamed from: h */
        public static C3442c m17192h() {
            return zzh;
        }

        static {
            C3442c cVar = new C3442c();
            zzh = cVar;
            AbstractC3187ed.m17992a(C3442c.class, cVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzbj$d */
    /* loaded from: classes.dex */
    public static final class C3444d extends AbstractC3187ed<C3444d, C3445a> implements AbstractC3230fn {
        private static final C3444d zzj;
        private static volatile AbstractC3237fu<C3444d> zzk;
        private int zzc;
        private int zzd;
        private String zze = "";
        private C3442c zzf;
        private boolean zzg;
        private boolean zzh;
        private boolean zzi;

        private C3444d() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbj$d$a */
        /* loaded from: classes.dex */
        public static final class C3445a extends AbstractC3187ed.AbstractC3189b<C3444d, C3445a> implements AbstractC3230fn {
            private C3445a() {
                super(C3444d.zzj);
            }

            /* renamed from: a */
            public final C3445a m17177a(String str) {
                m17974p();
                ((C3444d) this.f20108a).m17187a(str);
                return this;
            }

            /* synthetic */ C3445a(C3079al alVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m17189a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final int m17186b() {
            return this.zzd;
        }

        /* renamed from: c */
        public final String m17185c() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m17187a(String str) {
            if (str != null) {
                this.zzc |= 2;
                this.zze = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: d */
        public final C3442c m17184d() {
            C3442c cVar = this.zzf;
            return cVar == null ? C3442c.m17192h() : cVar;
        }

        /* renamed from: e */
        public final boolean m17183e() {
            return this.zzg;
        }

        /* renamed from: f */
        public final boolean m17182f() {
            return this.zzh;
        }

        /* renamed from: g */
        public final boolean m17181g() {
            return (this.zzc & 32) != 0;
        }

        /* renamed from: h */
        public final boolean m17180h() {
            return this.zzi;
        }

        /* renamed from: i */
        public static C3445a m17179i() {
            return zzj.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3079al.f19943a[i - 1]) {
                case 1:
                    return new C3444d();
                case 2:
                    return new C3445a(null);
                case 3:
                    return m17994a(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\t\u0002\u0004\u0007\u0003\u0005\u0007\u0004\u0006\u0007\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    AbstractC3237fu<C3444d> fuVar = zzk;
                    if (fuVar == null) {
                        synchronized (C3444d.class) {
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
            C3444d dVar = new C3444d();
            zzj = dVar;
            AbstractC3187ed.m17992a(C3444d.class, dVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class zzd extends AbstractC3187ed<zzd, C3446a> implements AbstractC3230fn {
        private static final zzd zzi;
        private static volatile AbstractC3237fu<zzd> zzj;
        private int zzc;
        private int zzd;
        private boolean zze;
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public enum zza implements AbstractC3198ei {
            UNKNOWN_COMPARISON_TYPE(0),
            LESS_THAN(1),
            GREATER_THAN(2),
            EQUAL(3),
            BETWEEN(4);
            

            /* renamed from: a */
            private static final AbstractC3197eh<zza> f20525a = new C3081an();
            private final int zzg;

            @Override // com.google.android.gms.internal.measurement.AbstractC3198ei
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

            public static AbstractC3200ek zzb() {
                return C3080am.f19944a;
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
        public static final class C3446a extends AbstractC3187ed.AbstractC3189b<zzd, C3446a> implements AbstractC3230fn {
            private C3446a() {
                super(zzd.zzi);
            }

            /* synthetic */ C3446a(C3079al alVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m17176a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final zza m17175b() {
            zza zza2 = zza.zza(this.zzd);
            return zza2 == null ? zza.UNKNOWN_COMPARISON_TYPE : zza2;
        }

        /* renamed from: c */
        public final boolean m17174c() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: d */
        public final boolean m17173d() {
            return this.zze;
        }

        /* renamed from: e */
        public final boolean m17172e() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: f */
        public final String m17171f() {
            return this.zzf;
        }

        /* renamed from: g */
        public final boolean m17170g() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: h */
        public final String m17169h() {
            return this.zzg;
        }

        /* renamed from: i */
        public final boolean m17168i() {
            return (this.zzc & 16) != 0;
        }

        /* renamed from: j */
        public final String m17167j() {
            return this.zzh;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3079al.f19943a[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new C3446a(null);
                case 3:
                    return m17994a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\f\u0000\u0002\u0007\u0001\u0003\b\u0002\u0004\b\u0003\u0005\b\u0004", new Object[]{"zzc", "zzd", zza.zzb(), "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    AbstractC3237fu<zzd> fuVar = zzj;
                    if (fuVar == null) {
                        synchronized (zzd.class) {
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

        /* renamed from: k */
        public static zzd m17166k() {
            return zzi;
        }

        static {
            zzd zzdVar = new zzd();
            zzi = zzdVar;
            AbstractC3187ed.m17992a(zzd.class, zzdVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class zzf extends AbstractC3187ed<zzf, C3447a> implements AbstractC3230fn {
        private static final zzf zzh;
        private static volatile AbstractC3237fu<zzf> zzi;
        private int zzc;
        private int zzd;
        private boolean zzf;
        private String zze = "";
        private AbstractC3201el<String> zzg = AbstractC3187ed.m17985ap();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public enum zzb implements AbstractC3198ei {
            UNKNOWN_MATCH_TYPE(0),
            REGEXP(1),
            BEGINS_WITH(2),
            ENDS_WITH(3),
            PARTIAL(4),
            EXACT(5),
            IN_LIST(6);
            

            /* renamed from: a */
            private static final AbstractC3197eh<zzb> f20527a = new C3082ao();
            private final int zzi;

            @Override // com.google.android.gms.internal.measurement.AbstractC3198ei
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

            public static AbstractC3200ek zzb() {
                return C3090aq.f19945a;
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
        public static final class C3447a extends AbstractC3187ed.AbstractC3189b<zzf, C3447a> implements AbstractC3230fn {
            private C3447a() {
                super(zzf.zzh);
            }

            /* synthetic */ C3447a(C3079al alVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m17164a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final zzb m17163b() {
            zzb zza = zzb.zza(this.zzd);
            return zza == null ? zzb.UNKNOWN_MATCH_TYPE : zza;
        }

        /* renamed from: c */
        public final boolean m17162c() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: d */
        public final String m17161d() {
            return this.zze;
        }

        /* renamed from: e */
        public final boolean m17160e() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: f */
        public final boolean m17159f() {
            return this.zzf;
        }

        /* renamed from: g */
        public final List<String> m17158g() {
            return this.zzg;
        }

        /* renamed from: h */
        public final int m17157h() {
            return this.zzg.size();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3079al.f19943a[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new C3447a(null);
                case 3:
                    return m17994a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\f\u0000\u0002\b\u0001\u0003\u0007\u0002\u0004\u001a", new Object[]{"zzc", "zzd", zzb.zzb(), "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    AbstractC3237fu<zzf> fuVar = zzi;
                    if (fuVar == null) {
                        synchronized (zzf.class) {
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

        /* renamed from: i */
        public static zzf m17156i() {
            return zzh;
        }

        static {
            zzf zzfVar = new zzf();
            zzh = zzfVar;
            AbstractC3187ed.m17992a(zzf.class, zzfVar);
        }
    }
}
