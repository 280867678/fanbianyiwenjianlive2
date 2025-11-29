package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzbv;
import com.google.android.gms.internal.measurement.zzci;
import com.google.android.gms.internal.measurement.zzhv;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzca {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zzb extends zzhv<zzb, zza> implements zzji {
        public static final zzb zzm;
        public static volatile zzjp<zzb> zzn;
        public int zzc;
        public long zzd;
        public int zzf;
        public boolean zzk;
        public String zze = "";
        public zzid<zzc> zzg = zzhv.m23569n();
        public zzid<zza> zzh = zzhv.m23569n();
        public zzid<zzbv.zza> zzi = zzhv.m23569n();
        public String zzj = "";
        public zzid<zzci.zza> zzl = zzhv.m23569n();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzb, zza> implements zzji {
            public zza() {
                super(zzb.zzm);
            }

            /* renamed from: a */
            public final zza m24449a(int i) {
                return ((zzb) this.f20647b).m24461b(i);
            }

            /* renamed from: b */
            public final int m24447b() {
                return ((zzb) this.f20647b).m24456s();
            }

            /* renamed from: l */
            public final List<zzbv.zza> m24446l() {
                return Collections.unmodifiableList(((zzb) this.f20647b).m24455t());
            }

            /* renamed from: m */
            public final zza m24445m() {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzb) this.f20647b).m24450y();
                return this;
            }

            public /* synthetic */ zza(zzcc zzccVar) {
                this();
            }

            /* renamed from: a */
            public final zza m24448a(int i, zza.C5459zza zzaVar) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zzb) this.f20647b).m24465a(i, (zza) zzaVar.mo23467z());
                return this;
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzm = zzbVar;
            zzhv.m23576a(zzb.class, zzbVar);
        }

        /* renamed from: v */
        public static zza m24453v() {
            return zzm.m23573j();
        }

        /* renamed from: w */
        public static zzb m24452w() {
            return zzm;
        }

        /* renamed from: a */
        public final void m24465a(int i, zza zzaVar) {
            zzaVar.getClass();
            zzid<zza> zzidVar = this.zzh;
            if (!zzidVar.mo23527b()) {
                this.zzh = zzhv.m23580a(zzidVar);
            }
            this.zzh.set(i, zzaVar);
        }

        /* renamed from: b */
        public final boolean m24462b() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: o */
        public final long m24460o() {
            return this.zzd;
        }

        /* renamed from: p */
        public final boolean m24459p() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: q */
        public final String m24458q() {
            return this.zze;
        }

        /* renamed from: r */
        public final List<zzc> m24457r() {
            return this.zzg;
        }

        /* renamed from: s */
        public final int m24456s() {
            return this.zzh.size();
        }

        /* renamed from: t */
        public final List<zzbv.zza> m24455t() {
            return this.zzi;
        }

        /* renamed from: u */
        public final boolean m24454u() {
            return this.zzk;
        }

        /* renamed from: y */
        public final void m24450y() {
            this.zzi = zzhv.m23569n();
        }

        /* renamed from: b */
        public final zza m24461b(int i) {
            return this.zzh.get(i);
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzcc.f20323a[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0004\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", zzc.class, "zzh", zza.class, "zzi", zzbv.zza.class, "zzj", "zzk", "zzl", zzci.zza.class});
                case 4:
                    return zzm;
                case 5:
                    zzjp<zzb> zzjpVar = zzn;
                    if (zzjpVar == null) {
                        synchronized (zzb.class) {
                            zzjpVar = zzn;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzm);
                                zzn = zzjpVar;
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
        public static final zzc zzf;
        public static volatile zzjp<zzc> zzg;
        public int zzc;
        public String zzd = "";
        public String zze = "";

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzc, zza> implements zzji {
            public zza() {
                super(zzc.zzf);
            }

            public /* synthetic */ zza(zzcc zzccVar) {
                this();
            }
        }

        static {
            zzc zzcVar = new zzc();
            zzf = zzcVar;
            zzhv.m23576a(zzc.class, zzcVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzcc.f20323a[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzjp<zzc> zzjpVar = zzg;
                    if (zzjpVar == null) {
                        synchronized (zzc.class) {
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

        /* renamed from: b */
        public final String m24444b() {
            return this.zzd;
        }

        /* renamed from: o */
        public final String m24443o() {
            return this.zze;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zza extends zzhv<zza, C5459zza> implements zzji {
        public static final zza zzh;
        public static volatile zzjp<zza> zzi;
        public int zzc;
        public String zzd = "";
        public boolean zze;
        public boolean zzf;
        public int zzg;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzca$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C5459zza extends zzhv.zzb<zza, C5459zza> implements zzji {
            public C5459zza() {
                super(zza.zzh);
            }

            @Override // com.google.android.gms.internal.measurement.zzgf
            /* renamed from: a */
            public final C5459zza mo23810a(String str) {
                if (this.f20648c) {
                    m23559i();
                    this.f20648c = false;
                }
                ((zza) this.f20647b).m24477a(str);
                return this;
            }

            /* renamed from: b */
            public final String m24470b() {
                return ((zza) this.f20647b).m24476b();
            }

            /* renamed from: l */
            public final boolean m24469l() {
                return ((zza) this.f20647b).m24475o();
            }

            /* renamed from: m */
            public final boolean m24468m() {
                return ((zza) this.f20647b).m24474p();
            }

            /* renamed from: n */
            public final boolean m24467n() {
                return ((zza) this.f20647b).m24473q();
            }

            /* renamed from: o */
            public final int m24466o() {
                return ((zza) this.f20647b).m24472r();
            }

            public /* synthetic */ C5459zza(zzcc zzccVar) {
                this();
            }
        }

        static {
            zza zzaVar = new zza();
            zzh = zzaVar;
            zzhv.m23576a(zza.class, zzaVar);
        }

        /* renamed from: a */
        public final void m24477a(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* renamed from: b */
        public final String m24476b() {
            return this.zzd;
        }

        /* renamed from: o */
        public final boolean m24475o() {
            return this.zze;
        }

        /* renamed from: p */
        public final boolean m24474p() {
            return this.zzf;
        }

        /* renamed from: q */
        public final boolean m24473q() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: r */
        public final int m24472r() {
            return this.zzg;
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzcc.f20323a[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C5459zza(null);
                case 3:
                    return zzhv.m23578a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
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
}
