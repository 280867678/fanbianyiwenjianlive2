package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.remote.VParceledListSlice;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzcd {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zza extends zzhv<zza, C5460zza> implements zzji {
        public static final zza zzh;
        public static volatile zzjp<zza> zzi;
        public int zzc;
        public int zzd;
        public zzi zze;
        public zzi zzf;
        public boolean zzg;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzcd$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C5460zza extends zzhv.zzb<zza, C5460zza> implements zzji {
            public C5460zza() {
                super(zza.zzh);
            }

            /* renamed from: a */
            public final C5460zza m24424a(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zza) this.f20647b).m24435b(i);
                return this;
            }

            public /* synthetic */ C5460zza(zzce zzceVar) {
                this();
            }

            /* renamed from: a */
            public final C5460zza m24423a(zzi.zza zzaVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zza) this.f20647b).m24438a((zzi) zzaVar.mo23467z());
                return this;
            }

            /* renamed from: a */
            public final C5460zza m24422a(zzi zziVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zza) this.f20647b).m24433b(zziVar);
                return this;
            }

            /* renamed from: a */
            public final C5460zza m24421a(boolean z) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zza) this.f20647b).m24437a(z);
                return this;
            }
        }

        static {
            zza zzaVar = new zza();
            zzh = zzaVar;
            zzhv.m23576a(zza.class, zzaVar);
        }

        /* renamed from: u */
        public static C5460zza m24426u() {
            return zzh.m23573j();
        }

        /* renamed from: a */
        public final void m24438a(zzi zziVar) {
            zziVar.getClass();
            this.zze = zziVar;
            this.zzc |= 2;
        }

        /* renamed from: b */
        public final boolean m24436b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: o */
        public final int m24432o() {
            return this.zzd;
        }

        /* renamed from: p */
        public final zzi m24431p() {
            zzi zziVar = this.zze;
            return zziVar == null ? zzi.m24021w() : zziVar;
        }

        /* renamed from: q */
        public final boolean m24430q() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: r */
        public final zzi m24429r() {
            zzi zziVar = this.zzf;
            return zziVar == null ? zzi.m24021w() : zziVar;
        }

        /* renamed from: s */
        public final boolean m24428s() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: t */
        public final boolean m24427t() {
            return this.zzg;
        }

        /* renamed from: b */
        public final void m24435b(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        /* renamed from: a */
        public final void m24437a(boolean z) {
            this.zzc |= 8;
            this.zzg = z;
        }

        /* renamed from: b */
        public final void m24433b(zzi zziVar) {
            zziVar.getClass();
            this.zzf = zziVar;
            this.zzc |= 4;
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzce.f20329a[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C5460zza(null);
                case 3:
                    return zzhv.m23578a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzjp<zza> zzjpVar = zzi;
                    if (zzjpVar == null) {
                        synchronized (zza.class) {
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
    public static final class zzb extends zzhv<zzb, zza> implements zzji {
        public static final zzb zzf;
        public static volatile zzjp<zzb> zzg;
        public int zzc;
        public int zzd;
        public long zze;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzb, zza> implements zzji {
            public zza() {
                super(zzb.zzf);
            }

            /* renamed from: a */
            public final zza m24410a(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzb) this.f20647b).m24416b(i);
                return this;
            }

            public /* synthetic */ zza(zzce zzceVar) {
                this();
            }

            /* renamed from: a */
            public final zza m24409a(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzb) this.f20647b).m24420a(j);
                return this;
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzf = zzbVar;
            zzhv.m23576a(zzb.class, zzbVar);
        }

        /* renamed from: r */
        public static zza m24412r() {
            return zzf.m23573j();
        }

        /* renamed from: a */
        public final void m24420a(long j) {
            this.zzc |= 2;
            this.zze = j;
        }

        /* renamed from: b */
        public final boolean m24417b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: o */
        public final int m24415o() {
            return this.zzd;
        }

        /* renamed from: p */
        public final boolean m24414p() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: q */
        public final long m24413q() {
            return this.zze;
        }

        /* renamed from: b */
        public final void m24416b(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzce.f20329a[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzjp<zzb> zzjpVar = zzg;
                    if (zzjpVar == null) {
                        synchronized (zzb.class) {
                            zzjpVar = zzg;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzf);
                                zzg = zzjpVar;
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
    public static final class zzc extends zzhv<zzc, zza> implements zzji {
        public static final zzc zzi;
        public static volatile zzjp<zzc> zzj;
        public int zzc;
        public zzid<zze> zzd = zzhv.m23569n();
        public String zze = "";
        public long zzf;
        public long zzg;
        public int zzh;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzc, zza> implements zzji {
            public zza() {
                super(zzc.zzi);
            }

            /* renamed from: a */
            public final zze m24379a(int i) {
                return ((zzc) this.f20647b).m24394b(i);
            }

            /* renamed from: b */
            public final List<zze> m24372b() {
                return Collections.unmodifiableList(((zzc) this.f20647b).m24395b());
            }

            /* renamed from: l */
            public final int m24369l() {
                return ((zzc) this.f20647b).m24390o();
            }

            /* renamed from: m */
            public final zza m24368m() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzc) this.f20647b).m24408A();
                return this;
            }

            /* renamed from: n */
            public final String m24367n() {
                return ((zzc) this.f20647b).m24389p();
            }

            /* renamed from: o */
            public final boolean m24366o() {
                return ((zzc) this.f20647b).m24388q();
            }

            /* renamed from: p */
            public final long m24365p() {
                return ((zzc) this.f20647b).m24387r();
            }

            /* renamed from: q */
            public final long m24364q() {
                return ((zzc) this.f20647b).m24385t();
            }

            public /* synthetic */ zza(zzce zzceVar) {
                this();
            }

            /* renamed from: a */
            public final zza m24377a(int i, zze zzeVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzc) this.f20647b).m24407a(i, zzeVar);
                return this;
            }

            /* renamed from: b */
            public final zza m24371b(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzc) this.f20647b).m24391c(i);
                return this;
            }

            /* renamed from: a */
            public final zza m24378a(int i, zze.zza zzaVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzc) this.f20647b).m24407a(i, (zze) zzaVar.mo23467z());
                return this;
            }

            /* renamed from: b */
            public final zza m24370b(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzc) this.f20647b).m24393b(j);
                return this;
            }

            /* renamed from: a */
            public final zza m24374a(zze zzeVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzc) this.f20647b).m24398a(zzeVar);
                return this;
            }

            /* renamed from: a */
            public final zza m24375a(zze.zza zzaVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzc) this.f20647b).m24398a((zze) zzaVar.mo23467z());
                return this;
            }

            /* renamed from: a */
            public final zza m24373a(Iterable<? extends zze> iterable) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzc) this.f20647b).m24397a(iterable);
                return this;
            }

            @Override // com.google.android.gms.internal.measurement.zzgf
            /* renamed from: a */
            public final zza mo23810a(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzc) this.f20647b).m24396a(str);
                return this;
            }

            /* renamed from: a */
            public final zza m24376a(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzc) this.f20647b).m24406a(j);
                return this;
            }
        }

        static {
            zzc zzcVar = new zzc();
            zzi = zzcVar;
            zzhv.m23576a(zzc.class, zzcVar);
        }

        /* renamed from: w */
        public static zza m24382w() {
            return zzi.m23573j();
        }

        /* renamed from: A */
        public final void m24408A() {
            this.zzd = zzhv.m23569n();
        }

        /* renamed from: a */
        public final void m24407a(int i, zze zzeVar) {
            zzeVar.getClass();
            m24380y();
            this.zzd.set(i, zzeVar);
        }

        /* renamed from: b */
        public final List<zze> m24395b() {
            return this.zzd;
        }

        /* renamed from: c */
        public final void m24391c(int i) {
            m24380y();
            this.zzd.remove(i);
        }

        /* renamed from: o */
        public final int m24390o() {
            return this.zzd.size();
        }

        /* renamed from: p */
        public final String m24389p() {
            return this.zze;
        }

        /* renamed from: q */
        public final boolean m24388q() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: r */
        public final long m24387r() {
            return this.zzf;
        }

        /* renamed from: s */
        public final boolean m24386s() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: t */
        public final long m24385t() {
            return this.zzg;
        }

        /* renamed from: u */
        public final boolean m24384u() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: v */
        public final int m24383v() {
            return this.zzh;
        }

        /* renamed from: y */
        public final void m24380y() {
            zzid<zze> zzidVar = this.zzd;
            if (!zzidVar.mo23527b()) {
                this.zzd = zzhv.m23580a(zzidVar);
            }
        }

        /* renamed from: b */
        public final zze m24394b(int i) {
            return this.zzd.get(i);
        }

        /* renamed from: b */
        public final void m24393b(long j) {
            this.zzc |= 4;
            this.zzg = j;
        }

        /* renamed from: a */
        public final void m24398a(zze zzeVar) {
            zzeVar.getClass();
            m24380y();
            this.zzd.add(zzeVar);
        }

        /* renamed from: a */
        public final void m24397a(Iterable<? extends zze> iterable) {
            m24380y();
            zzgd.m23812a(iterable, this.zzd);
        }

        /* renamed from: a */
        public final void m24396a(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zze = str;
        }

        /* renamed from: a */
        public final void m24406a(long j) {
            this.zzc |= 2;
            this.zzf = j;
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzce.f20329a[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zzc", "zzd", zze.class, "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    zzjp<zzc> zzjpVar = zzj;
                    if (zzjpVar == null) {
                        synchronized (zzc.class) {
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
    public static final class zze extends zzhv<zze, zza> implements zzji {
        public static final zze zzj;
        public static volatile zzjp<zze> zzk;
        public int zzc;
        public long zzf;
        public float zzg;
        public double zzh;
        public String zzd = "";
        public String zze = "";
        public zzid<zze> zzi = zzhv.m23569n();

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
                ((zze) this.f20647b).m24340a(str);
                return this;
            }

            /* renamed from: b */
            public final zza m24316b(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zze) this.f20647b).m24336b(str);
                return this;
            }

            /* renamed from: l */
            public final zza m24315l() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zze) this.f20647b).m24353E();
                return this;
            }

            /* renamed from: m */
            public final zza m24314m() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zze) this.f20647b).m24352F();
                return this;
            }

            /* renamed from: n */
            public final int m24313n() {
                return ((zze) this.f20647b).m24322y();
            }

            /* renamed from: o */
            public final zza m24312o() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zze) this.f20647b).m24350H();
                return this;
            }

            public /* synthetic */ zza(zzce zzceVar) {
                this();
            }

            /* renamed from: a */
            public final zza m24320a(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zze) this.f20647b).m24348a(j);
                return this;
            }

            /* renamed from: b */
            public final zza m24317b() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zze) this.f20647b).m24354D();
                return this;
            }

            /* renamed from: a */
            public final zza m24321a(double d) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zze) this.f20647b).m24349a(d);
                return this;
            }

            /* renamed from: a */
            public final zza m24319a(zza zzaVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zze) this.f20647b).m24333e((zze) zzaVar.mo23467z());
                return this;
            }

            /* renamed from: a */
            public final zza m24318a(Iterable<? extends zze> iterable) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zze) this.f20647b).m24341a(iterable);
                return this;
            }
        }

        static {
            zze zzeVar = new zze();
            zzj = zzeVar;
            zzhv.m23576a(zze.class, zzeVar);
        }

        /* renamed from: A */
        public static zza m24356A() {
            return zzj.m23573j();
        }

        /* renamed from: D */
        public final void m24354D() {
            this.zzc &= -3;
            this.zze = zzj.zze;
        }

        /* renamed from: E */
        public final void m24353E() {
            this.zzc &= -5;
            this.zzf = 0L;
        }

        /* renamed from: F */
        public final void m24352F() {
            this.zzc &= -17;
            this.zzh = 0.0d;
        }

        /* renamed from: G */
        public final void m24351G() {
            zzid<zze> zzidVar = this.zzi;
            if (!zzidVar.mo23527b()) {
                this.zzi = zzhv.m23580a(zzidVar);
            }
        }

        /* renamed from: H */
        public final void m24350H() {
            this.zzi = zzhv.m23569n();
        }

        /* renamed from: a */
        public final void m24340a(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* renamed from: b */
        public final boolean m24339b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: e */
        public final void m24333e(zze zzeVar) {
            zzeVar.getClass();
            m24351G();
            this.zzi.add(zzeVar);
        }

        /* renamed from: o */
        public final String m24332o() {
            return this.zzd;
        }

        /* renamed from: p */
        public final boolean m24331p() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: q */
        public final String m24330q() {
            return this.zze;
        }

        /* renamed from: r */
        public final boolean m24329r() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: s */
        public final long m24328s() {
            return this.zzf;
        }

        /* renamed from: t */
        public final boolean m24327t() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: u */
        public final float m24326u() {
            return this.zzg;
        }

        /* renamed from: v */
        public final boolean m24325v() {
            return (this.zzc & 16) != 0;
        }

        /* renamed from: w */
        public final double m24324w() {
            return this.zzh;
        }

        /* renamed from: x */
        public final List<zze> m24323x() {
            return this.zzi;
        }

        /* renamed from: y */
        public final int m24322y() {
            return this.zzi.size();
        }

        /* renamed from: b */
        public final void m24336b(String str) {
            str.getClass();
            this.zzc |= 2;
            this.zze = str;
        }

        /* renamed from: a */
        public final void m24348a(long j) {
            this.zzc |= 4;
            this.zzf = j;
        }

        /* renamed from: a */
        public final void m24349a(double d) {
            this.zzc |= 16;
            this.zzh = d;
        }

        /* renamed from: a */
        public final void m24341a(Iterable<? extends zze> iterable) {
            m24351G();
            zzgd.m23812a(iterable, this.zzi);
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzce.f20329a[i - 1]) {
                case 1:
                    return new zze();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", zze.class});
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

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zzf extends zzhv<zzf, zza> implements zzji {
        public static final zzf zzd;
        public static volatile zzjp<zzf> zze;
        public zzid<zzg> zzc = zzhv.m23569n();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzf, zza> implements zzji {
            public zza() {
                super(zzf.zzd);
            }

            /* renamed from: a */
            public final zzg m24305a(int i) {
                return ((zzf) this.f20647b).m24308b(0);
            }

            public /* synthetic */ zza(zzce zzceVar) {
                this();
            }

            /* renamed from: a */
            public final zza m24304a(zzg.zza zzaVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzf) this.f20647b).m24310a((zzg) zzaVar.mo23467z());
                return this;
            }
        }

        static {
            zzf zzfVar = new zzf();
            zzd = zzfVar;
            zzhv.m23576a(zzf.class, zzfVar);
        }

        /* renamed from: o */
        public static zza m24307o() {
            return zzd.m23573j();
        }

        /* renamed from: a */
        public final void m24310a(zzg zzgVar) {
            zzgVar.getClass();
            zzid<zzg> zzidVar = this.zzc;
            if (!zzidVar.mo23527b()) {
                this.zzc = zzhv.m23580a(zzidVar);
            }
            this.zzc.add(zzgVar);
        }

        /* renamed from: b */
        public final List<zzg> m24309b() {
            return this.zzc;
        }

        /* renamed from: b */
        public final zzg m24308b(int i) {
            return this.zzc.get(0);
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzce.f20329a[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", zzg.class});
                case 4:
                    return zzd;
                case 5:
                    zzjp<zzf> zzjpVar = zze;
                    if (zzjpVar == null) {
                        synchronized (zzf.class) {
                            zzjpVar = zze;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzd);
                                zze = zzjpVar;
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
    public static final class zzg extends zzhv<zzg, zza> implements zzji {
        public static final zzg zzaw;
        public static volatile zzjp<zzg> zzax;
        public int zzaa;
        public boolean zzad;
        public int zzag;
        public int zzah;
        public int zzai;
        public long zzak;
        public long zzal;
        public int zzao;
        public zzh zzaq;
        public long zzas;
        public long zzat;
        public int zzc;
        public int zzd;
        public int zze;
        public long zzh;
        public long zzi;
        public long zzj;
        public long zzk;
        public long zzl;
        public int zzq;
        public long zzu;
        public long zzv;
        public boolean zzx;
        public long zzz;
        public zzid<zzc> zzf = zzhv.m23569n();
        public zzid<zzk> zzg = zzhv.m23569n();
        public String zzm = "";
        public String zzn = "";
        public String zzo = "";
        public String zzp = "";
        public String zzr = "";
        public String zzs = "";
        public String zzt = "";
        public String zzw = "";
        public String zzy = "";
        public String zzab = "";
        public String zzac = "";
        public zzid<zza> zzae = zzhv.m23569n();
        public String zzaf = "";
        public String zzaj = "";
        public String zzam = "";
        public String zzan = "";
        public String zzap = "";
        public zzib zzar = zzhv.m23571l();
        public String zzau = "";
        public String zzav = "";

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzg, zza> implements zzji {
            public zza() {
                super(zzg.zzaw);
            }

            /* renamed from: A */
            public final zza m24124A() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24166ka();
                return this;
            }

            /* renamed from: C */
            public final zza m24123C() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24161la();
                return this;
            }

            /* renamed from: D */
            public final zza m24122D() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24158ma();
                return this;
            }

            /* renamed from: E */
            public final String m24121E() {
                return ((zzg) this.f20647b).m24274V();
            }

            /* renamed from: a */
            public final zza m24120a(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24225d(1);
                return this;
            }

            /* renamed from: b */
            public final List<zzc> m24110b() {
                return Collections.unmodifiableList(((zzg) this.f20647b).m24208ea());
            }

            /* renamed from: c */
            public final zza m24104c(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24215e(i);
                return this;
            }

            /* renamed from: d */
            public final zzk m24100d(int i) {
                return ((zzg) this.f20647b).m24235c(i);
            }

            /* renamed from: e */
            public final zza m24096e(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24207f(i);
                return this;
            }

            /* renamed from: f */
            public final zza m24093f(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24199g(i);
                return this;
            }

            /* renamed from: g */
            public final zza m24088g(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24193g(str);
                return this;
            }

            /* renamed from: h */
            public final zza m24085h(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24186h(str);
                return this;
            }

            /* renamed from: i */
            public final zza m24082i(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24179i(str);
                return this;
            }

            /* renamed from: j */
            public final zza m24080j(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24172j(str);
                return this;
            }

            /* renamed from: k */
            public final zza m24078k(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24167k(str);
                return this;
            }

            /* renamed from: l */
            public final int m24077l() {
                return ((zzg) this.f20647b).m24155na();
            }

            /* renamed from: m */
            public final zza m24074m() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24236ba();
                return this;
            }

            /* renamed from: n */
            public final List<zzk> m24072n() {
                return Collections.unmodifiableList(((zzg) this.f20647b).m24151oa());
            }

            /* renamed from: o */
            public final int m24070o() {
                return ((zzg) this.f20647b).m24147pa();
            }

            /* renamed from: p */
            public final long m24068p() {
                return ((zzg) this.f20647b).m24137ta();
            }

            /* renamed from: q */
            public final long m24066q() {
                return ((zzg) this.f20647b).m24133va();
            }

            /* renamed from: r */
            public final zza m24064r() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24216da();
                return this;
            }

            /* renamed from: s */
            public final zza m24063s() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24200fa();
                return this;
            }

            /* renamed from: t */
            public final String m24062t() {
                return ((zzg) this.f20647b).m24301B();
            }

            /* renamed from: u */
            public final zza m24061u() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24192ga();
                return this;
            }

            /* renamed from: v */
            public final zza m24060v() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24185ha();
                return this;
            }

            /* renamed from: w */
            public final zza m24059w() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24178ia();
                return this;
            }

            /* renamed from: x */
            public final zza m24058x() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24171ja();
                return this;
            }

            /* renamed from: y */
            public final String m24057y() {
                return ((zzg) this.f20647b).m24299C();
            }

            public /* synthetic */ zza(zzce zzceVar) {
                this();
            }

            /* renamed from: d */
            public final zza m24099d(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24224d(j);
                return this;
            }

            /* renamed from: l */
            public final zza m24075l(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24162l(str);
                return this;
            }

            /* renamed from: o */
            public final zza m24069o(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24152o(str);
                return this;
            }

            /* renamed from: p */
            public final zza m24067p(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24148p(str);
                return this;
            }

            /* renamed from: q */
            public final zza m24065q(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24144q(str);
                return this;
            }

            /* renamed from: b */
            public final zzc m24109b(int i) {
                return ((zzg) this.f20647b).m24247b(i);
            }

            /* renamed from: n */
            public final zza m24071n(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24156n(null);
                return this;
            }

            /* renamed from: a */
            public final zza m24119a(int i, zzc.zza zzaVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24269a(i, (zzc) zzaVar.mo23467z());
                return this;
            }

            /* renamed from: b */
            public final zza m24107b(Iterable<? extends zzk> iterable) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24239b(iterable);
                return this;
            }

            /* renamed from: c */
            public final zza m24103c(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24234c(j);
                return this;
            }

            /* renamed from: e */
            public final zza m24095e(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24214e(j);
                return this;
            }

            /* renamed from: f */
            public final zza m24091f(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24201f(str);
                return this;
            }

            /* renamed from: g */
            public final zza m24089g(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24198g(j);
                return this;
            }

            /* renamed from: h */
            public final zza m24086h(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24190h(j);
                return this;
            }

            /* renamed from: i */
            public final zza m24083i(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24183i(j);
                return this;
            }

            /* renamed from: j */
            public final zza m24081j(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24176j(j);
                return this;
            }

            /* renamed from: k */
            public final zza m24079k(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24170k(j);
                return this;
            }

            /* renamed from: m */
            public final zza m24073m(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24159m(str);
                return this;
            }

            /* renamed from: d */
            public final zza m24097d(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24217d(str);
                return this;
            }

            /* renamed from: l */
            public final zza m24076l(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24165l(j);
                return this;
            }

            /* renamed from: b */
            public final zza m24108b(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24246b(j);
                return this;
            }

            /* renamed from: c */
            public final zza m24101c(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24227c(str);
                return this;
            }

            /* renamed from: e */
            public final zza m24094e(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24209e(str);
                return this;
            }

            /* renamed from: f */
            public final zza m24092f(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24206f(j);
                return this;
            }

            /* renamed from: g */
            public final zza m24090g(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24191h(i);
                return this;
            }

            /* renamed from: h */
            public final zza m24087h(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24184i(i);
                return this;
            }

            /* renamed from: i */
            public final zza m24084i(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24177j(i);
                return this;
            }

            /* renamed from: d */
            public final zza m24098d(Iterable<? extends Integer> iterable) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24218d(iterable);
                return this;
            }

            /* renamed from: a */
            public final zza m24116a(zzc.zza zzaVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24266a((zzc) zzaVar.mo23467z());
                return this;
            }

            /* renamed from: b */
            public final zza m24106b(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24238b(str);
                return this;
            }

            /* renamed from: c */
            public final zza m24102c(Iterable<? extends zza> iterable) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24228c(iterable);
                return this;
            }

            /* renamed from: a */
            public final zza m24112a(Iterable<? extends zzc> iterable) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24252a(iterable);
                return this;
            }

            /* renamed from: b */
            public final zza m24105b(boolean z) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24237b(z);
                return this;
            }

            /* renamed from: a */
            public final zza m24118a(int i, zzk zzkVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24268a(i, zzkVar);
                return this;
            }

            /* renamed from: a */
            public final zza m24113a(zzk zzkVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24253a(zzkVar);
                return this;
            }

            /* renamed from: a */
            public final zza m24114a(zzk.zza zzaVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24253a((zzk) zzaVar.mo23467z());
                return this;
            }

            /* renamed from: a */
            public final zza m24117a(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24267a(j);
                return this;
            }

            @Override // com.google.android.gms.internal.measurement.zzgf
            /* renamed from: a */
            public final zza mo23810a(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24251a(str);
                return this;
            }

            /* renamed from: a */
            public final zza m24111a(boolean z) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24250a(z);
                return this;
            }

            /* renamed from: a */
            public final zza m24115a(zzh.zzb zzbVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzg) this.f20647b).m24254a((zzh) zzbVar.mo23467z());
                return this;
            }
        }

        static {
            zzg zzgVar = new zzg();
            zzaw = zzgVar;
            zzhv.m23576a(zzg.class, zzgVar);
        }

        /* renamed from: Y */
        public static zza m24271Y() {
            return zzaw.m23573j();
        }

        /* renamed from: A */
        public final String m24303A() {
            return this.zzab;
        }

        /* renamed from: Aa */
        public final String m24302Aa() {
            return this.zzm;
        }

        /* renamed from: B */
        public final String m24301B() {
            return this.zzs;
        }

        /* renamed from: Ba */
        public final String m24300Ba() {
            return this.zzn;
        }

        /* renamed from: C */
        public final String m24299C() {
            return this.zzac;
        }

        /* renamed from: Ca */
        public final String m24298Ca() {
            return this.zzo;
        }

        /* renamed from: D */
        public final boolean m24297D() {
            return (this.zzc & 8388608) != 0;
        }

        /* renamed from: Da */
        public final String m24296Da() {
            return this.zzp;
        }

        /* renamed from: E */
        public final boolean m24295E() {
            return this.zzad;
        }

        /* renamed from: Ea */
        public final boolean m24294Ea() {
            return (this.zzc & 1024) != 0;
        }

        /* renamed from: F */
        public final List<zza> m24293F() {
            return this.zzae;
        }

        /* renamed from: Fa */
        public final int m24292Fa() {
            return this.zzq;
        }

        /* renamed from: G */
        public final String m24291G() {
            return this.zzaf;
        }

        /* renamed from: Ga */
        public final String m24290Ga() {
            return this.zzr;
        }

        /* renamed from: H */
        public final boolean m24289H() {
            return (this.zzc & 33554432) != 0;
        }

        /* renamed from: Ha */
        public final boolean m24288Ha() {
            return (this.zzc & SKWinNTUtils.MEM_DECOMMIT) != 0;
        }

        /* renamed from: I */
        public final int m24287I() {
            return this.zzag;
        }

        /* renamed from: J */
        public final String m24286J() {
            return this.zzaj;
        }

        /* renamed from: K */
        public final boolean m24285K() {
            return (this.zzc & 536870912) != 0;
        }

        /* renamed from: L */
        public final long m24284L() {
            return this.zzak;
        }

        /* renamed from: M */
        public final boolean m24283M() {
            return (this.zzc & InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE) != 0;
        }

        /* renamed from: N */
        public final long m24282N() {
            return this.zzal;
        }

        /* renamed from: O */
        public final String m24281O() {
            return this.zzam;
        }

        /* renamed from: P */
        public final boolean m24280P() {
            return (this.zzd & 2) != 0;
        }

        /* renamed from: Q */
        public final int m24279Q() {
            return this.zze;
        }

        /* renamed from: R */
        public final int m24278R() {
            return this.zzao;
        }

        /* renamed from: S */
        public final String m24277S() {
            return this.zzap;
        }

        /* renamed from: T */
        public final boolean m24276T() {
            return (this.zzd & 16) != 0;
        }

        /* renamed from: U */
        public final long m24275U() {
            return this.zzas;
        }

        /* renamed from: V */
        public final String m24274V() {
            return this.zzau;
        }

        /* renamed from: W */
        public final boolean m24273W() {
            return (this.zzd & 128) != 0;
        }

        /* renamed from: X */
        public final String m24272X() {
            return this.zzav;
        }

        /* renamed from: a */
        public final void m24269a(int i, zzc zzcVar) {
            zzcVar.getClass();
            m24249aa();
            this.zzf.set(i, zzcVar);
        }

        /* renamed from: aa */
        public final void m24249aa() {
            zzid<zzc> zzidVar = this.zzf;
            if (!zzidVar.mo23527b()) {
                this.zzf = zzhv.m23580a(zzidVar);
            }
        }

        /* renamed from: b */
        public final boolean m24248b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: ba */
        public final void m24236ba() {
            this.zzf = zzhv.m23569n();
        }

        /* renamed from: c */
        public final zzk m24235c(int i) {
            return this.zzg.get(i);
        }

        /* renamed from: ca */
        public final void m24226ca() {
            zzid<zzk> zzidVar = this.zzg;
            if (!zzidVar.mo23527b()) {
                this.zzg = zzhv.m23580a(zzidVar);
            }
        }

        /* renamed from: d */
        public final void m24225d(int i) {
            this.zzc |= 1;
            this.zze = 1;
        }

        /* renamed from: da */
        public final void m24216da() {
            this.zzc &= -17;
            this.zzk = 0L;
        }

        /* renamed from: e */
        public final void m24215e(int i) {
            m24249aa();
            this.zzf.remove(i);
        }

        /* renamed from: ea */
        public final List<zzc> m24208ea() {
            return this.zzf;
        }

        /* renamed from: f */
        public final void m24207f(int i) {
            m24226ca();
            this.zzg.remove(i);
        }

        /* renamed from: fa */
        public final void m24200fa() {
            this.zzc &= -33;
            this.zzl = 0L;
        }

        /* renamed from: g */
        public final void m24199g(int i) {
            this.zzc |= 1024;
            this.zzq = i;
        }

        /* renamed from: ga */
        public final void m24192ga() {
            this.zzc &= -65537;
            this.zzw = zzaw.zzw;
        }

        /* renamed from: h */
        public final void m24186h(String str) {
            str.getClass();
            this.zzc |= 65536;
            this.zzw = str;
        }

        /* renamed from: ha */
        public final void m24185ha() {
            this.zzc &= -131073;
            this.zzx = false;
        }

        /* renamed from: i */
        public final void m24179i(String str) {
            str.getClass();
            this.zzc |= 262144;
            this.zzy = str;
        }

        /* renamed from: ia */
        public final void m24178ia() {
            this.zzc &= -262145;
            this.zzy = zzaw.zzy;
        }

        /* renamed from: j */
        public final void m24172j(String str) {
            str.getClass();
            this.zzc |= 2097152;
            this.zzab = str;
        }

        /* renamed from: ja */
        public final void m24171ja() {
            this.zzc &= -2097153;
            this.zzab = zzaw.zzab;
        }

        /* renamed from: k */
        public final void m24167k(String str) {
            str.getClass();
            this.zzc |= SKWinNTUtils.MEM_PHYSICAL;
            this.zzac = str;
        }

        /* renamed from: ka */
        public final void m24166ka() {
            this.zzae = zzhv.m23569n();
        }

        /* renamed from: l */
        public final void m24162l(String str) {
            str.getClass();
            this.zzc |= SKWinNTUtils.MEM_RESET_UNDO;
            this.zzaf = str;
        }

        /* renamed from: la */
        public final void m24161la() {
            this.zzc &= -268435457;
            this.zzaj = zzaw.zzaj;
        }

        /* renamed from: m */
        public final void m24159m(String str) {
            str.getClass();
            this.zzc |= InstalledAppInfo.FLAG_XPOSED_MODULE;
            this.zzaj = str;
        }

        /* renamed from: ma */
        public final void m24158ma() {
            this.zzc &= Integer.MAX_VALUE;
            this.zzam = zzaw.zzam;
        }

        /* renamed from: n */
        public final void m24156n(String str) {
            str.getClass();
            this.zzc |= Integer.MIN_VALUE;
            this.zzam = str;
        }

        /* renamed from: na */
        public final int m24155na() {
            return this.zzf.size();
        }

        /* renamed from: o */
        public final long m24154o() {
            return this.zzu;
        }

        /* renamed from: oa */
        public final List<zzk> m24151oa() {
            return this.zzg;
        }

        /* renamed from: p */
        public final boolean m24150p() {
            return (this.zzc & SKWinNTUtils.MEM_RELEASE) != 0;
        }

        /* renamed from: pa */
        public final int m24147pa() {
            return this.zzg.size();
        }

        /* renamed from: q */
        public final long m24146q() {
            return this.zzv;
        }

        /* renamed from: qa */
        public final boolean m24143qa() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: r */
        public final String m24142r() {
            return this.zzw;
        }

        /* renamed from: ra */
        public final long m24141ra() {
            return this.zzh;
        }

        /* renamed from: s */
        public final boolean m24140s() {
            return (this.zzc & VParceledListSlice.MAX_FIRST_IPC_SIZE) != 0;
        }

        /* renamed from: sa */
        public final boolean m24139sa() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: t */
        public final boolean m24138t() {
            return this.zzx;
        }

        /* renamed from: ta */
        public final long m24137ta() {
            return this.zzi;
        }

        /* renamed from: u */
        public final String m24136u() {
            return this.zzy;
        }

        /* renamed from: ua */
        public final boolean m24135ua() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: v */
        public final boolean m24134v() {
            return (this.zzc & SKWinNTUtils.MEM_RESET) != 0;
        }

        /* renamed from: va */
        public final long m24133va() {
            return this.zzj;
        }

        /* renamed from: w */
        public final long m24132w() {
            return this.zzz;
        }

        /* renamed from: wa */
        public final boolean m24131wa() {
            return (this.zzc & 16) != 0;
        }

        /* renamed from: x */
        public final boolean m24130x() {
            return (this.zzc & SKWinNTUtils.MEM_TOP_DOWN) != 0;
        }

        /* renamed from: xa */
        public final long m24129xa() {
            return this.zzk;
        }

        /* renamed from: y */
        public final int m24128y() {
            return this.zzaa;
        }

        /* renamed from: ya */
        public final boolean m24127ya() {
            return (this.zzc & 32) != 0;
        }

        /* renamed from: z */
        public final String m24126z() {
            return this.zzt;
        }

        /* renamed from: za */
        public final long m24125za() {
            return this.zzl;
        }

        /* renamed from: b */
        public final zzc m24247b(int i) {
            return this.zzf.get(i);
        }

        /* renamed from: c */
        public final void m24234c(long j) {
            this.zzc |= 8;
            this.zzj = j;
        }

        /* renamed from: o */
        public final void m24152o(String str) {
            str.getClass();
            this.zzd |= 4;
            this.zzap = str;
        }

        /* renamed from: p */
        public final void m24148p(String str) {
            str.getClass();
            this.zzd |= 64;
            this.zzau = str;
        }

        /* renamed from: q */
        public final void m24144q(String str) {
            str.getClass();
            this.zzd |= 128;
            this.zzav = str;
        }

        /* renamed from: b */
        public final void m24239b(Iterable<? extends zzk> iterable) {
            m24226ca();
            zzgd.m23812a(iterable, this.zzg);
        }

        /* renamed from: d */
        public final void m24224d(long j) {
            this.zzc |= 16;
            this.zzk = j;
        }

        /* renamed from: e */
        public final void m24214e(long j) {
            this.zzc |= 32;
            this.zzl = j;
        }

        /* renamed from: f */
        public final void m24201f(String str) {
            str.getClass();
            this.zzc |= 4096;
            this.zzs = str;
        }

        /* renamed from: g */
        public final void m24193g(String str) {
            str.getClass();
            this.zzc |= 8192;
            this.zzt = str;
        }

        /* renamed from: a */
        public final void m24266a(zzc zzcVar) {
            zzcVar.getClass();
            m24249aa();
            this.zzf.add(zzcVar);
        }

        /* renamed from: c */
        public final void m24227c(String str) {
            str.getClass();
            this.zzc |= 256;
            this.zzo = str;
        }

        /* renamed from: h */
        public final void m24190h(long j) {
            this.zzc |= SKWinNTUtils.MEM_RESET;
            this.zzz = j;
        }

        /* renamed from: i */
        public final void m24184i(int i) {
            this.zzc |= 33554432;
            this.zzag = i;
        }

        /* renamed from: j */
        public final void m24176j(long j) {
            this.zzc |= InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
            this.zzal = j;
        }

        /* renamed from: k */
        public final void m24170k(long j) {
            this.zzd |= 16;
            this.zzas = j;
        }

        /* renamed from: l */
        public final void m24165l(long j) {
            this.zzd |= 32;
            this.zzat = j;
        }

        /* renamed from: b */
        public final void m24246b(long j) {
            this.zzc |= 4;
            this.zzi = j;
        }

        /* renamed from: d */
        public final void m24217d(String str) {
            str.getClass();
            this.zzc |= 512;
            this.zzp = str;
        }

        /* renamed from: e */
        public final void m24209e(String str) {
            str.getClass();
            this.zzc |= 2048;
            this.zzr = str;
        }

        /* renamed from: f */
        public final void m24206f(long j) {
            this.zzc |= SKWinNTUtils.MEM_DECOMMIT;
            this.zzu = j;
        }

        /* renamed from: g */
        public final void m24198g(long j) {
            this.zzc |= SKWinNTUtils.MEM_RELEASE;
            this.zzv = j;
        }

        /* renamed from: h */
        public final void m24191h(int i) {
            this.zzc |= SKWinNTUtils.MEM_TOP_DOWN;
            this.zzaa = i;
        }

        /* renamed from: i */
        public final void m24183i(long j) {
            this.zzc |= 536870912;
            this.zzak = j;
        }

        /* renamed from: j */
        public final void m24177j(int i) {
            this.zzd |= 2;
            this.zzao = i;
        }

        /* renamed from: a */
        public final void m24252a(Iterable<? extends zzc> iterable) {
            m24249aa();
            zzgd.m23812a(iterable, this.zzf);
        }

        /* renamed from: b */
        public final void m24238b(String str) {
            str.getClass();
            this.zzc |= 128;
            this.zzn = str;
        }

        /* renamed from: c */
        public final void m24228c(Iterable<? extends zza> iterable) {
            zzid<zza> zzidVar = this.zzae;
            if (!zzidVar.mo23527b()) {
                this.zzae = zzhv.m23580a(zzidVar);
            }
            zzgd.m23812a(iterable, this.zzae);
        }

        /* renamed from: d */
        public final void m24218d(Iterable<? extends Integer> iterable) {
            zzib zzibVar = this.zzar;
            if (!zzibVar.mo23527b()) {
                int size = zzibVar.size();
                this.zzar = zzibVar.mo23529b(size == 0 ? 10 : size << 1);
            }
            zzgd.m23812a(iterable, this.zzar);
        }

        /* renamed from: a */
        public final void m24268a(int i, zzk zzkVar) {
            zzkVar.getClass();
            m24226ca();
            this.zzg.set(i, zzkVar);
        }

        /* renamed from: b */
        public final void m24237b(boolean z) {
            this.zzc |= 8388608;
            this.zzad = z;
        }

        /* renamed from: a */
        public final void m24253a(zzk zzkVar) {
            zzkVar.getClass();
            m24226ca();
            this.zzg.add(zzkVar);
        }

        /* renamed from: a */
        public final void m24267a(long j) {
            this.zzc |= 2;
            this.zzh = j;
        }

        /* renamed from: a */
        public final void m24251a(String str) {
            str.getClass();
            this.zzc |= 64;
            this.zzm = str;
        }

        /* renamed from: a */
        public final void m24250a(boolean z) {
            this.zzc |= VParceledListSlice.MAX_FIRST_IPC_SIZE;
            this.zzx = z;
        }

        /* renamed from: a */
        public final void m24254a(zzh zzhVar) {
            zzhVar.getClass();
            this.zzaq = zzhVar;
            this.zzd |= 8;
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzce.f20329a[i - 1]) {
                case 1:
                    return new zzg();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzaw, "\u0001,\u0000\u0002\u00014,\u0000\u0004\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'", new Object[]{"zzc", "zzd", "zze", "zzf", zzc.class, "zzg", zzk.class, "zzh", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaa", "zzab", "zzac", "zzk", "zzad", "zzae", zza.class, "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau", "zzav"});
                case 4:
                    return zzaw;
                case 5:
                    zzjp<zzg> zzjpVar = zzax;
                    if (zzjpVar == null) {
                        synchronized (zzg.class) {
                            zzjpVar = zzax;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzaw);
                                zzax = zzjpVar;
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
    public static final class zzi extends zzhv<zzi, zza> implements zzji {
        public static final zzi zzg;
        public static volatile zzjp<zzi> zzh;
        public zzie zzc = zzhv.m23570m();
        public zzie zzd = zzhv.m23570m();
        public zzid<zzb> zze = zzhv.m23569n();
        public zzid<zzj> zzf = zzhv.m23569n();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzi, zza> implements zzji {
            public zza() {
                super(zzi.zzg);
            }

            /* renamed from: a */
            public final zza m24017a(Iterable<? extends Long> iterable) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzi) this.f20647b).m24043a(iterable);
                return this;
            }

            /* renamed from: b */
            public final zza m24016b() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzi) this.f20647b).m24019y();
                return this;
            }

            /* renamed from: c */
            public final zza m24013c(Iterable<? extends zzb> iterable) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzi) this.f20647b).m24034c(iterable);
                return this;
            }

            /* renamed from: d */
            public final zza m24012d(Iterable<? extends zzj> iterable) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzi) this.f20647b).m24031d(iterable);
                return this;
            }

            /* renamed from: l */
            public final zza m24011l() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzi) this.f20647b).m24049A();
                return this;
            }

            public /* synthetic */ zza(zzce zzceVar) {
                this();
            }

            /* renamed from: a */
            public final zza m24018a(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzi) this.f20647b).m24033d(i);
                return this;
            }

            /* renamed from: b */
            public final zza m24014b(Iterable<? extends Long> iterable) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzi) this.f20647b).m24037b(iterable);
                return this;
            }

            /* renamed from: b */
            public final zza m24015b(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzi) this.f20647b).m24030e(i);
                return this;
            }
        }

        static {
            zzi zziVar = new zzi();
            zzg = zziVar;
            zzhv.m23576a(zzi.class, zziVar);
        }

        /* renamed from: v */
        public static zza m24022v() {
            return zzg.m23573j();
        }

        /* renamed from: w */
        public static zzi m24021w() {
            return zzg;
        }

        /* renamed from: A */
        public final void m24049A() {
            this.zzd = zzhv.m23570m();
        }

        /* renamed from: C */
        public final void m24048C() {
            zzid<zzb> zzidVar = this.zze;
            if (!zzidVar.mo23527b()) {
                this.zze = zzhv.m23580a(zzidVar);
            }
        }

        /* renamed from: D */
        public final void m24047D() {
            zzid<zzj> zzidVar = this.zzf;
            if (!zzidVar.mo23527b()) {
                this.zzf = zzhv.m23580a(zzidVar);
            }
        }

        /* renamed from: a */
        public final void m24043a(Iterable<? extends Long> iterable) {
            zzie zzieVar = this.zzc;
            if (!zzieVar.mo23527b()) {
                this.zzc = zzhv.m23579a(zzieVar);
            }
            zzgd.m23812a(iterable, this.zzc);
        }

        /* renamed from: b */
        public final List<Long> m24042b() {
            return this.zzc;
        }

        /* renamed from: c */
        public final void m24034c(Iterable<? extends zzb> iterable) {
            m24048C();
            zzgd.m23812a(iterable, this.zze);
        }

        /* renamed from: d */
        public final void m24033d(int i) {
            m24048C();
            this.zze.remove(i);
        }

        /* renamed from: e */
        public final void m24030e(int i) {
            m24047D();
            this.zzf.remove(i);
        }

        /* renamed from: o */
        public final int m24029o() {
            return this.zzc.size();
        }

        /* renamed from: p */
        public final List<Long> m24028p() {
            return this.zzd;
        }

        /* renamed from: q */
        public final int m24027q() {
            return this.zzd.size();
        }

        /* renamed from: r */
        public final List<zzb> m24026r() {
            return this.zze;
        }

        /* renamed from: s */
        public final int m24025s() {
            return this.zze.size();
        }

        /* renamed from: t */
        public final List<zzj> m24024t() {
            return this.zzf;
        }

        /* renamed from: u */
        public final int m24023u() {
            return this.zzf.size();
        }

        /* renamed from: y */
        public final void m24019y() {
            this.zzc = zzhv.m23570m();
        }

        /* renamed from: b */
        public final void m24037b(Iterable<? extends Long> iterable) {
            zzie zzieVar = this.zzd;
            if (!zzieVar.mo23527b()) {
                this.zzd = zzhv.m23579a(zzieVar);
            }
            zzgd.m23812a(iterable, this.zzd);
        }

        /* renamed from: c */
        public final zzj m24036c(int i) {
            return this.zzf.get(i);
        }

        /* renamed from: d */
        public final void m24031d(Iterable<? extends zzj> iterable) {
            m24047D();
            zzgd.m23812a(iterable, this.zzf);
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzce.f20329a[i - 1]) {
                case 1:
                    return new zzi();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzg, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzc", "zzd", "zze", zzb.class, "zzf", zzj.class});
                case 4:
                    return zzg;
                case 5:
                    zzjp<zzi> zzjpVar = zzh;
                    if (zzjpVar == null) {
                        synchronized (zzi.class) {
                            zzjpVar = zzh;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzg);
                                zzh = zzjpVar;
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
        public final zzb m24041b(int i) {
            return this.zze.get(i);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zzj extends zzhv<zzj, zza> implements zzji {
        public static final zzj zzf;
        public static volatile zzjp<zzj> zzg;
        public int zzc;
        public int zzd;
        public zzie zze = zzhv.m23570m();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzj, zza> implements zzji {
            public zza() {
                super(zzj.zzf);
            }

            /* renamed from: a */
            public final zza m23999a(int i) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzj) this.f20647b).m24005c(i);
                return this;
            }

            public /* synthetic */ zza(zzce zzceVar) {
                this();
            }

            /* renamed from: a */
            public final zza m23998a(Iterable<? extends Long> iterable) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzj) this.f20647b).m24008a(iterable);
                return this;
            }
        }

        static {
            zzj zzjVar = new zzj();
            zzf = zzjVar;
            zzhv.m23576a(zzj.class, zzjVar);
        }

        /* renamed from: r */
        public static zza m24001r() {
            return zzf.m23573j();
        }

        /* renamed from: a */
        public final void m24008a(Iterable<? extends Long> iterable) {
            zzie zzieVar = this.zze;
            if (!zzieVar.mo23527b()) {
                this.zze = zzhv.m23579a(zzieVar);
            }
            zzgd.m23812a(iterable, this.zze);
        }

        /* renamed from: b */
        public final boolean m24007b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: c */
        public final void m24005c(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        /* renamed from: o */
        public final int m24004o() {
            return this.zzd;
        }

        /* renamed from: p */
        public final List<Long> m24003p() {
            return this.zze;
        }

        /* renamed from: q */
        public final int m24002q() {
            return this.zze.size();
        }

        /* renamed from: b */
        public final long m24006b(int i) {
            return this.zze.mo23498b(i);
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzce.f20329a[i - 1]) {
                case 1:
                    return new zzj();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzjp<zzj> zzjpVar = zzg;
                    if (zzjpVar == null) {
                        synchronized (zzj.class) {
                            zzjpVar = zzg;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzf);
                                zzg = zzjpVar;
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
    public static final class zzk extends zzhv<zzk, zza> implements zzji {
        public static final zzk zzj;
        public static volatile zzjp<zzk> zzk;
        public int zzc;
        public long zzd;
        public String zze = "";
        public String zzf = "";
        public long zzg;
        public float zzh;
        public double zzi;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzk, zza> implements zzji {
            public zza() {
                super(zzk.zzj);
            }

            /* renamed from: a */
            public final zza m23969a(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzk) this.f20647b).m23994a(j);
                return this;
            }

            /* renamed from: b */
            public final zza m23966b(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzk) this.f20647b).m23983b(str);
                return this;
            }

            /* renamed from: l */
            public final zza m23965l() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzk) this.f20647b).m23997A();
                return this;
            }

            /* renamed from: m */
            public final zza m23964m() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzk) this.f20647b).m23996C();
                return this;
            }

            public /* synthetic */ zza(zzce zzceVar) {
                this();
            }

            @Override // com.google.android.gms.internal.measurement.zzgf
            /* renamed from: a */
            public final zza mo23810a(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzk) this.f20647b).m23989a(str);
                return this;
            }

            /* renamed from: b */
            public final zza m23968b() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzk) this.f20647b).m23971y();
                return this;
            }

            /* renamed from: a */
            public final zza m23970a(double d) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzk) this.f20647b).m23995a(d);
                return this;
            }

            /* renamed from: b */
            public final zza m23967b(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzk) this.f20647b).m23987b(j);
                return this;
            }
        }

        static {
            zzk zzkVar = new zzk();
            zzj = zzkVar;
            zzhv.m23576a(zzk.class, zzkVar);
        }

        /* renamed from: w */
        public static zza m23973w() {
            return zzj.m23573j();
        }

        /* renamed from: A */
        public final void m23997A() {
            this.zzc &= -9;
            this.zzg = 0L;
        }

        /* renamed from: C */
        public final void m23996C() {
            this.zzc &= -33;
            this.zzi = 0.0d;
        }

        /* renamed from: a */
        public final void m23994a(long j) {
            this.zzc |= 1;
            this.zzd = j;
        }

        /* renamed from: b */
        public final boolean m23988b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: o */
        public final long m23981o() {
            return this.zzd;
        }

        /* renamed from: p */
        public final String m23980p() {
            return this.zze;
        }

        /* renamed from: q */
        public final boolean m23979q() {
            return (this.zzc & 4) != 0;
        }

        /* renamed from: r */
        public final String m23978r() {
            return this.zzf;
        }

        /* renamed from: s */
        public final boolean m23977s() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: t */
        public final long m23976t() {
            return this.zzg;
        }

        /* renamed from: u */
        public final boolean m23975u() {
            return (this.zzc & 32) != 0;
        }

        /* renamed from: v */
        public final double m23974v() {
            return this.zzi;
        }

        /* renamed from: y */
        public final void m23971y() {
            this.zzc &= -5;
            this.zzf = zzj.zzf;
        }

        /* renamed from: b */
        public final void m23983b(String str) {
            str.getClass();
            this.zzc |= 4;
            this.zzf = str;
        }

        /* renamed from: a */
        public final void m23989a(String str) {
            str.getClass();
            this.zzc |= 2;
            this.zze = str;
        }

        /* renamed from: b */
        public final void m23987b(long j) {
            this.zzc |= 8;
            this.zzg = j;
        }

        /* renamed from: a */
        public final void m23995a(double d) {
            this.zzc |= 32;
            this.zzi = d;
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzce.f20329a[i - 1]) {
                case 1:
                    return new zzk();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    zzjp<zzk> zzjpVar = zzk;
                    if (zzjpVar == null) {
                        synchronized (zzk.class) {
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

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zzd extends zzhv<zzd, zza> implements zzji {
        public static final zzd zzf;
        public static volatile zzjp<zzd> zzg;
        public int zzc;
        public String zzd = "";
        public long zze;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzd, zza> implements zzji {
            public zza() {
                super(zzd.zzf);
            }

            @Override // com.google.android.gms.internal.measurement.zzgf
            /* renamed from: a */
            public final zza mo23810a(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzd) this.f20647b).m24360a(str);
                return this;
            }

            public /* synthetic */ zza(zzce zzceVar) {
                this();
            }

            /* renamed from: a */
            public final zza m24357a(long j) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzd) this.f20647b).m24363a(j);
                return this;
            }
        }

        static {
            zzd zzdVar = new zzd();
            zzf = zzdVar;
            zzhv.m23576a(zzd.class, zzdVar);
        }

        /* renamed from: b */
        public static zza m24359b() {
            return zzf.m23573j();
        }

        /* renamed from: a */
        public final void m24360a(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* renamed from: a */
        public final void m24363a(long j) {
            this.zzc |= 2;
            this.zze = j;
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzce.f20329a[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzjp<zzd> zzjpVar = zzg;
                    if (zzjpVar == null) {
                        synchronized (zzd.class) {
                            zzjpVar = zzg;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzf);
                                zzg = zzjpVar;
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
    public static final class zzh extends zzhv<zzh, zzb> implements zzji {
        public static final zzh zzf;
        public static volatile zzjp<zzh> zzg;
        public int zzc;
        public int zzd = 1;
        public zzid<zzd> zze = zzhv.m23569n();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public enum zza implements zzia {
            RADS(1),
            PROVISIONING(2);
            

            /* renamed from: c */
            public static final zzhz<zza> f20326c = new zzcg();

            /* renamed from: e */
            public final int f20328e;

            zza(int i) {
                this.f20328e = i;
            }

            /* renamed from: a */
            public static zza m24052a(int i) {
                if (i == 1) {
                    return RADS;
                }
                if (i != 2) {
                    return null;
                }
                return PROVISIONING;
            }

            /* renamed from: l */
            public static zzic m24051l() {
                return zzcf.f20330a;
            }

            @Override // com.google.android.gms.internal.measurement.zzia
            /* renamed from: b */
            public final int mo23530b() {
                return this.f20328e;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f20328e + " name=" + name() + '>';
            }
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zzb extends zzhv.zzb<zzh, zzb> implements zzji {
            public zzb() {
                super(zzh.zzf);
            }

            /* renamed from: a */
            public final zzb m24050a(zzd.zza zzaVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzh) this.f20647b).m24056a((zzd) zzaVar.mo23467z());
                return this;
            }

            public /* synthetic */ zzb(zzce zzceVar) {
                this();
            }
        }

        static {
            zzh zzhVar = new zzh();
            zzf = zzhVar;
            zzhv.m23576a(zzh.class, zzhVar);
        }

        /* renamed from: b */
        public static zzb m24054b() {
            return zzf.m23573j();
        }

        /* renamed from: a */
        public final void m24056a(zzd zzdVar) {
            zzdVar.getClass();
            zzid<zzd> zzidVar = this.zze;
            if (!zzidVar.mo23527b()) {
                this.zze = zzhv.m23580a(zzidVar);
            }
            this.zze.add(zzdVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzce.f20329a[i - 1]) {
                case 1:
                    return new zzh();
                case 2:
                    return new zzb(null);
                case 3:
                    return zzhv.m23578a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zzc", "zzd", zza.m24051l(), "zze", zzd.class});
                case 4:
                    return zzf;
                case 5:
                    zzjp<zzh> zzjpVar = zzg;
                    if (zzjpVar == null) {
                        synchronized (zzh.class) {
                            zzjpVar = zzg;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzf);
                                zzg = zzjpVar;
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
