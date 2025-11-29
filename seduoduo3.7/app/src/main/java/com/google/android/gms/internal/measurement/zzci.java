package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzci {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zza extends zzhv<zza, C5461zza> implements zzji {
        public static final zza zzd;
        public static volatile zzjp<zza> zze;
        public zzid<zzb> zzc = zzhv.m23569n();

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzci$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C5461zza extends zzhv.zzb<zza, C5461zza> implements zzji {
            public C5461zza() {
                super(zza.zzd);
            }

            public /* synthetic */ C5461zza(zzch zzchVar) {
                this();
            }
        }

        static {
            zza zzaVar = new zza();
            zzd = zzaVar;
            zzhv.m23576a(zza.class, zzaVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzch.f20331a[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C5461zza(null);
                case 3:
                    return zzhv.m23578a(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", zzb.class});
                case 4:
                    return zzd;
                case 5:
                    zzjp<zza> zzjpVar = zze;
                    if (zzjpVar == null) {
                        synchronized (zza.class) {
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
    public static final class zzb extends zzhv<zzb, zza> implements zzji {
        public static final zzb zzk;
        public static volatile zzjp<zzb> zzl;
        public int zzc;
        public int zzd;
        public boolean zzf;
        public long zzg;
        public double zzh;
        public String zze = "";
        public zzid<zzb> zzi = zzhv.m23569n();
        public String zzj = "";

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* loaded from: classes.dex */
        public static final class zza extends zzhv.zzb<zzb, zza> implements zzji {
            public zza() {
                super(zzb.zzk);
            }

            public /* synthetic */ zza(zzch zzchVar) {
                this();
            }
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
        /* renamed from: com.google.android.gms.internal.measurement.zzci$zzb$zzb  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public enum EnumC5462zzb implements zzia {
            UNDEFINED(0),
            NULL(1),
            STRING(2),
            NUMBER(3),
            BOOLEAN(4),
            LIST(5),
            MAP(6),
            STATEMENT(7);
            

            /* renamed from: i */
            public static final zzhz<EnumC5462zzb> f20340i = new zzcj();

            /* renamed from: k */
            public final int f20342k;

            EnumC5462zzb(int i) {
                this.f20342k = i;
            }

            /* renamed from: a */
            public static EnumC5462zzb m23961a(int i) {
                switch (i) {
                    case 0:
                        return UNDEFINED;
                    case 1:
                        return NULL;
                    case 2:
                        return STRING;
                    case 3:
                        return NUMBER;
                    case 4:
                        return BOOLEAN;
                    case 5:
                        return LIST;
                    case 6:
                        return MAP;
                    case 7:
                        return STATEMENT;
                    default:
                        return null;
                }
            }

            /* renamed from: l */
            public static zzic m23960l() {
                return zzcl.f20356a;
            }

            @Override // com.google.android.gms.internal.measurement.zzia
            /* renamed from: b */
            public final int mo23530b() {
                return this.f20342k;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + EnumC5462zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f20342k + " name=" + name() + '>';
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzk = zzbVar;
            zzhv.m23576a(zzb.class, zzbVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzhv
        /* renamed from: a */
        public final Object mo23582a(int i, Object obj, Object obj2) {
            switch (zzch.f20331a[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(null);
                case 3:
                    return zzhv.m23578a(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004ဂ\u0003\u0005က\u0004\u0006\u001b\u0007ဈ\u0005", new Object[]{"zzc", "zzd", EnumC5462zzb.m23960l(), "zze", "zzf", "zzg", "zzh", "zzi", zzb.class, "zzj"});
                case 4:
                    return zzk;
                case 5:
                    zzjp<zzb> zzjpVar = zzl;
                    if (zzjpVar == null) {
                        synchronized (zzb.class) {
                            zzjpVar = zzl;
                            if (zzjpVar == null) {
                                zzjpVar = new zzhv.zza<>(zzk);
                                zzl = zzjpVar;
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
