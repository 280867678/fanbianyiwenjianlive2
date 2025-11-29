package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzbv {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zza extends zzhv<zza, C5458zza> implements zzji {
        public static final zza zzi;
        public static volatile zzjp<zza> zzj;
        public int zzc;
        public int zzd;
        public zzid<zze> zze = zzhv.m23569n();
        public zzid<zzb> zzf = zzhv.m23569n();
        public boolean zzg;
        public boolean zzh;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzbv$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C5458zza extends zzhv.zzb<zza, C5458zza> implements zzji {
            public C5458zza() {
                super(zza.zzi);
            }

            /* renamed from: a */
            public final zze m24556a(int i) {
                return ((zza) this.f20647b).m24564b(i);
            }

            /* renamed from: b */
            public final int m24553b() {
                return ((zza) this.f20647b).m24560q();
            }

            /* renamed from: l */
            public final int m24551l() {
                return ((zza) this.f20647b).m24558s();
            }

            public /* synthetic */ C5458zza(zzbw zzbwVar) {
                this();
            }

            /* renamed from: a */
            public final C5458zza m24554a(int i, zze.zza zzaVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zza) this.f20647b).m24568a(i, (zze) zzaVar.mo23467z());
                return this;
            }

            /* renamed from: b */
            public final zzb m24552b(int i) {
                return ((zza) this.f20647b).m24563c(i);
            }

            /* renamed from: a */
            public final C5458zza m24555a(int i, zzb.zza zzaVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zza) this.f20647b).m24569a(i, (zzb) zzaVar.mo23467z());
                return this;
            }
        }

        static {
            zza zzaVar = new zza();
            zzi = zzaVar;
            zzhv.m23576a(zza.class, zzaVar);
        }

        /* renamed from: a */
        public final void m24568a(int i, zze zzeVar) {
            zzeVar.getClass();
            zzid<zze> zzidVar = this.zze;
            if (!zzidVar.mo23527b()) {
                this.zze = zzhv.m23580a(zzidVar);
            }
            this.zze.set(i, zzeVar);
        }

        /* renamed from: b */
        public final boolean m24565b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: c */
        public final zzb m24563c(int i) {
            return this.zzf.get(i);
        }

        /* renamed from: o */
        public final int m24562o() {
            return this.zzd;
        }

        /* renamed from: p */
        public final List<zze> m24561p() {
            return this.zze;
        }

        /* renamed from: q */
        public final int m24560q() {
            return this.zze.size();
        }

        /* renamed from: r */
        public final List<zzb> m24559r() {
            return this.zzf;
        }

        /* renamed from: s */
        public final int m24558s() {
            return this.zzf.size();
        }

        /* renamed from: b */
        public final zze m24564b(int i) {
            return this.zze.get(i);
        }

        /* renamed from: a */
        public final void m24569a(int i, zzb zzbVar) {
            zzbVar.getClass();
            zzid<zzb> zzidVar = this.zzf;
            if (!zzidVar.mo23527b()) {
                this.zzf = zzhv.m23580a(zzidVar);
            }
            this.zzf.set(i, zzbVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzbw.f20320a[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C5458zza(null);
                case 3:
                    return zzhv.m23578a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzc", "zzd", "zze", zze.class, "zzf", zzb.class, "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    zzjp<zza> zzjpVar = zzj;
                    if (zzjpVar == null) {
                        synchronized (zza.class) {
                            zzjpVar = zzj;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzi);
                                zzj = zzjpVar;
                            }
                        }
                    }
                    return zzjpVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zzb extends zzhv<zzb, zza> implements zzji {
        public static final zzb zzl;
        public static volatile zzjp<zzb> zzm;
        public int zzc;
        public int zzd;
        public String zze = "";
        public zzid<zzc> zzf = zzhv.m23569n();
        public boolean zzg;
        public zzd zzh;
        public boolean zzi;
        public boolean zzj;
        public boolean zzk;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzb, zza> implements zzji {
            public zza() {
                super(zzb.zzl);
            }

            @Override // com.google.android.gms.internal.measurement.zzgf
            /* renamed from: a */
            public final zza mo23810a(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzb) this.f20647b).m24546a(str);
                return this;
            }

            /* renamed from: b */
            public final String m24530b() {
                return ((zzb) this.f20647b).m24542p();
            }

            /* renamed from: l */
            public final int m24529l() {
                return ((zzb) this.f20647b).m24540r();
            }

            public /* synthetic */ zza(zzbw zzbwVar) {
                this();
            }

            /* renamed from: a */
            public final zzc m24532a(int i) {
                return ((zzb) this.f20647b).m24544b(i);
            }

            /* renamed from: a */
            public final zza m24531a(int i, zzc zzcVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzb) this.f20647b).m24549a(i, zzcVar);
                return this;
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzl = zzbVar;
            zzhv.m23576a(zzb.class, zzbVar);
        }

        /* renamed from: y */
        public static zza m24533y() {
            return zzl.m23573j();
        }

        /* renamed from: a */
        public final void m24546a(String str) {
            str.getClass();
            this.zzc |= 2;
            this.zze = str;
        }

        /* renamed from: b */
        public final boolean m24545b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: o */
        public final int m24543o() {
            return this.zzd;
        }

        /* renamed from: p */
        public final String m24542p() {
            return this.zze;
        }

        /* renamed from: q */
        public final List<zzc> m24541q() {
            return this.zzf;
        }

        /* renamed from: r */
        public final int m24540r() {
            return this.zzf.size();
        }

        /* renamed from: s */
        public final boolean m24539s() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: t */
        public final zzd m24538t() {
            zzd zzdVar = this.zzh;
            return zzdVar == null ? zzd.m24506x() : zzdVar;
        }

        /* renamed from: u */
        public final boolean m24537u() {
            return this.zzi;
        }

        /* renamed from: v */
        public final boolean m24536v() {
            return this.zzj;
        }

        /* renamed from: w */
        public final boolean m24535w() {
            return (this.zzc & 64) != 0;
        }

        /* renamed from: x */
        public final boolean m24534x() {
            return this.zzk;
        }

        /* renamed from: b */
        public final zzc m24544b(int i) {
            return this.zzf.get(i);
        }

        /* renamed from: a */
        public final void m24549a(int i, zzc zzcVar) {
            zzcVar.getClass();
            zzid<zzc> zzidVar = this.zzf;
            if (!zzidVar.mo23527b()) {
                this.zzf = zzhv.m23580a(zzidVar);
            }
            this.zzf.set(i, zzcVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzbw.f20320a[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", zzc.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
                case 4:
                    return zzl;
                case 5:
                    zzjp<zzb> zzjpVar = zzm;
                    if (zzjpVar == null) {
                        synchronized (zzb.class) {
                            zzjpVar = zzm;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzl);
                                zzm = zzjpVar;
                            }
                        }
                    }
                    return zzjpVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zzd extends zzhv<zzd, zzb> implements zzji {
        public static final zzd zzi;
        public static volatile zzjp<zzd> zzj;
        public int zzc;
        public int zzd;
        public boolean zze;
        public String zzf = "";
        public String zzg = "";
        public String zzh = "";

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public enum zza implements zzia {
            UNKNOWN_COMPARISON_TYPE(0),
            LESS_THAN(1),
            GREATER_THAN(2),
            EQUAL(3),
            BETWEEN(4);
            

            /* renamed from: f */
            public static final zzhz<zza> f20307f = new zzby();

            /* renamed from: h */
            public final int f20309h;

            zza(int i) {
                this.f20309h = i;
            }

            /* renamed from: a */
            public static zza m24504a(int i) {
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

            /* renamed from: l */
            public static zzic m24503l() {
                return zzbx.f20321a;
            }

            @Override // com.google.android.gms.internal.measurement.zzia
            /* renamed from: b */
            public final int mo23530b() {
                return this.f20309h;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f20309h + " name=" + name() + '>';
            }
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zzb extends zzhv.zzb<zzd, zzb> implements zzji {
            public zzb() {
                super(zzd.zzi);
            }

            public /* synthetic */ zzb(zzbw zzbwVar) {
                this();
            }
        }

        static {
            zzd zzdVar = new zzd();
            zzi = zzdVar;
            zzhv.m23576a(zzd.class, zzdVar);
        }

        /* renamed from: x */
        public static zzd m24506x() {
            return zzi;
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzbw.f20320a[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zzb(null);
                case 3:
                    return zzhv.m23578a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzc", "zzd", zza.m24503l(), "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    zzjp<zzd> zzjpVar = zzj;
                    if (zzjpVar == null) {
                        synchronized (zzd.class) {
                            zzjpVar = zzj;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzi);
                                zzj = zzjpVar;
                            }
                        }
                    }
                    return zzjpVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* renamed from: b */
        public final boolean m24516b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: o */
        public final zza m24515o() {
            zza a = zza.m24504a(this.zzd);
            return a == null ? zza.UNKNOWN_COMPARISON_TYPE : a;
        }

        /* renamed from: p */
        public final boolean m24514p() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: q */
        public final boolean m24513q() {
            return this.zze;
        }

        /* renamed from: r */
        public final boolean m24512r() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: s */
        public final String m24511s() {
            return this.zzf;
        }

        /* renamed from: t */
        public final boolean m24510t() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: u */
        public final String m24509u() {
            return this.zzg;
        }

        /* renamed from: v */
        public final boolean m24508v() {
            return (this.zzc & 16) != 0;
        }

        /* renamed from: w */
        public final String m24507w() {
            return this.zzh;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zzf extends zzhv<zzf, zza> implements zzji {
        public static final zzf zzh;
        public static volatile zzjp<zzf> zzi;
        public int zzc;
        public int zzd;
        public boolean zzf;
        public String zze = "";
        public zzid<String> zzg = zzhv.m23569n();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzf, zza> implements zzji {
            public zza() {
                super(zzf.zzh);
            }

            public /* synthetic */ zza(zzbw zzbwVar) {
                this();
            }
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public enum zzb implements zzia {
            UNKNOWN_MATCH_TYPE(0),
            REGEXP(1),
            BEGINS_WITH(2),
            ENDS_WITH(3),
            PARTIAL(4),
            EXACT(5),
            IN_LIST(6);
            

            /* renamed from: h */
            public static final zzhz<zzb> f20317h = new zzbz();

            /* renamed from: j */
            public final int f20319j;

            zzb(int i) {
                this.f20319j = i;
            }

            /* renamed from: a */
            public static zzb m24480a(int i) {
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

            /* renamed from: l */
            public static zzic m24479l() {
                return zzcb.f20322a;
            }

            @Override // com.google.android.gms.internal.measurement.zzia
            /* renamed from: b */
            public final int mo23530b() {
                return this.f20319j;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f20319j + " name=" + name() + '>';
            }
        }

        static {
            zzf zzfVar = new zzf();
            zzh = zzfVar;
            zzhv.m23576a(zzf.class, zzfVar);
        }

        /* renamed from: v */
        public static zzf m24482v() {
            return zzh;
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzbw.f20320a[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzc", "zzd", zzb.m24479l(), "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzjp<zzf> zzjpVar = zzi;
                    if (zzjpVar == null) {
                        synchronized (zzf.class) {
                            zzjpVar = zzi;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzh);
                                zzi = zzjpVar;
                            }
                        }
                    }
                    return zzjpVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* renamed from: b */
        public final boolean m24490b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: o */
        public final zzb m24489o() {
            zzb a = zzb.m24480a(this.zzd);
            return a == null ? zzb.UNKNOWN_MATCH_TYPE : a;
        }

        /* renamed from: p */
        public final boolean m24488p() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: q */
        public final String m24487q() {
            return this.zze;
        }

        /* renamed from: r */
        public final boolean m24486r() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: s */
        public final boolean m24485s() {
            return this.zzf;
        }

        /* renamed from: t */
        public final List<String> m24484t() {
            return this.zzg;
        }

        /* renamed from: u */
        public final int m24483u() {
            return this.zzg.size();
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zzc extends zzhv<zzc, zza> implements zzji {
        public static final zzc zzh;
        public static volatile zzjp<zzc> zzi;
        public int zzc;
        public zzf zzd;
        public zzd zze;
        public boolean zzf;
        public String zzg = "";

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzc, zza> implements zzji {
            public zza() {
                super(zzc.zzh);
            }

            @Override // com.google.android.gms.internal.measurement.zzgf
            /* renamed from: a */
            public final zza mo23810a(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzc) this.f20647b).m24527a(str);
                return this;
            }

            public /* synthetic */ zza(zzbw zzbwVar) {
                this();
            }
        }

        static {
            zzc zzcVar = new zzc();
            zzh = zzcVar;
            zzhv.m23576a(zzc.class, zzcVar);
        }

        /* renamed from: v */
        public static zzc m24518v() {
            return zzh;
        }

        /* renamed from: a */
        public final void m24527a(String str) {
            str.getClass();
            this.zzc |= 8;
            this.zzg = str;
        }

        /* renamed from: b */
        public final boolean m24526b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: o */
        public final zzf m24525o() {
            zzf zzfVar = this.zzd;
            return zzfVar == null ? zzf.m24482v() : zzfVar;
        }

        /* renamed from: p */
        public final boolean m24524p() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: q */
        public final zzd m24523q() {
            zzd zzdVar = this.zze;
            return zzdVar == null ? zzd.m24506x() : zzdVar;
        }

        /* renamed from: r */
        public final boolean m24522r() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: s */
        public final boolean m24521s() {
            return this.zzf;
        }

        /* renamed from: t */
        public final boolean m24520t() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: u */
        public final String m24519u() {
            return this.zzg;
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzbw.f20320a[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzjp<zzc> zzjpVar = zzi;
                    if (zzjpVar == null) {
                        synchronized (zzc.class) {
                            zzjpVar = zzi;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzh);
                                zzi = zzjpVar;
                            }
                        }
                    }
                    return zzjpVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zze extends zzhv<zze, zza> implements zzji {
        public static final zze zzj;
        public static volatile zzjp<zze> zzk;
        public int zzc;
        public int zzd;
        public String zze = "";
        public zzc zzf;
        public boolean zzg;
        public boolean zzh;
        public boolean zzi;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zze, zza> implements zzji {
            public zza() {
                super(zze.zzj);
            }

            @Override // com.google.android.gms.internal.measurement.zzgf
            /* renamed from: a */
            public final zza mo23810a(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zze) this.f20647b).m24501a(str);
                return this;
            }

            public /* synthetic */ zza(zzbw zzbwVar) {
                this();
            }
        }

        static {
            zze zzeVar = new zze();
            zzj = zzeVar;
            zzhv.m23576a(zze.class, zzeVar);
        }

        /* renamed from: v */
        public static zza m24492v() {
            return zzj.m23573j();
        }

        /* renamed from: a */
        public final void m24501a(String str) {
            str.getClass();
            this.zzc |= 2;
            this.zze = str;
        }

        /* renamed from: b */
        public final boolean m24500b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: o */
        public final int m24499o() {
            return this.zzd;
        }

        /* renamed from: p */
        public final String m24498p() {
            return this.zze;
        }

        /* renamed from: q */
        public final zzc m24497q() {
            zzc zzcVar = this.zzf;
            return zzcVar == null ? zzc.m24518v() : zzcVar;
        }

        /* renamed from: r */
        public final boolean m24496r() {
            return this.zzg;
        }

        /* renamed from: s */
        public final boolean m24495s() {
            return this.zzh;
        }

        /* renamed from: t */
        public final boolean m24494t() {
            return (this.zzc & 32) != 0;
        }

        /* renamed from: u */
        public final boolean m24493u() {
            return this.zzi;
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzbw.f20320a[i - 1]) {
                case 1:
                    return new zze();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    zzjp<zze> zzjpVar = zzk;
                    if (zzjpVar == null) {
                        synchronized (zze.class) {
                            zzjpVar = zzk;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzj);
                                zzk = zzjpVar;
                            }
                        }
                    }
                    return zzjpVar;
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
