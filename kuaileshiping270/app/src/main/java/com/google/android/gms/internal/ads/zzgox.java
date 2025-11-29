package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: classes6.dex */
public final class zzgox extends zzgkl<zzgox, zzgnz> implements zzglw {
    public static final zzgox zzb;
    public int zze;
    public int zzf;
    public int zzg;
    public zzgob zzk;
    public zzgoo zzn;
    public boolean zzo;
    public boolean zzr;
    public boolean zzs;
    public zzgow zzu;
    public byte zzx = 2;
    public String zzh = "";
    public String zzi = "";
    public String zzj = "";
    public zzgku<zzgou> zzl = zzgkl.zzaE();
    public String zzm = "";
    public zzgku<String> zzp = zzgkl.zzaE();
    public String zzq = "";
    public zzgjf zzt = zzgjf.zzb;
    public zzgku<String> zzv = zzgkl.zzaE();
    public zzgku<String> zzw = zzgkl.zzaE();

    static {
        zzgox zzgoxVar = new zzgox();
        zzb = zzgoxVar;
        zzgkl.zzaK(zzgox.class, zzgoxVar);
    }

    public static zzgnz zza() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzg(zzgox zzgoxVar, String str) {
        str.getClass();
        zzgoxVar.zze |= 4;
        zzgoxVar.zzh = str;
    }

    public static /* synthetic */ void zzh(zzgox zzgoxVar, String str) {
        str.getClass();
        zzgoxVar.zze |= 8;
        zzgoxVar.zzi = str;
    }

    public static /* synthetic */ void zzi(zzgox zzgoxVar, zzgob zzgobVar) {
        zzgobVar.getClass();
        zzgoxVar.zzk = zzgobVar;
        zzgoxVar.zze |= 32;
    }

    public static /* synthetic */ void zzj(zzgox zzgoxVar, zzgou zzgouVar) {
        zzgouVar.getClass();
        zzgku<zzgou> zzgkuVar = zzgoxVar.zzl;
        if (!zzgkuVar.zzc()) {
            zzgoxVar.zzl = zzgkl.zzaF(zzgkuVar);
        }
        zzgoxVar.zzl.add(zzgouVar);
    }

    public static /* synthetic */ void zzk(zzgox zzgoxVar, String str) {
        zzgoxVar.zze |= 64;
        zzgoxVar.zzm = str;
    }

    public static /* synthetic */ void zzl(zzgox zzgoxVar) {
        zzgoxVar.zze &= -65;
        zzgoxVar.zzm = zzb.zzm;
    }

    public static /* synthetic */ void zzm(zzgox zzgoxVar, zzgoo zzgooVar) {
        zzgooVar.getClass();
        zzgoxVar.zzn = zzgooVar;
        zzgoxVar.zze |= 128;
    }

    public static /* synthetic */ void zzn(zzgox zzgoxVar, zzgow zzgowVar) {
        zzgowVar.getClass();
        zzgoxVar.zzu = zzgowVar;
        zzgoxVar.zze |= 8192;
    }

    public static /* synthetic */ void zzo(zzgox zzgoxVar, Iterable iterable) {
        zzgku<String> zzgkuVar = zzgoxVar.zzv;
        if (!zzgkuVar.zzc()) {
            zzgoxVar.zzv = zzgkl.zzaF(zzgkuVar);
        }
        zzgin.zzap(iterable, zzgoxVar.zzv);
    }

    public static /* synthetic */ void zzp(zzgox zzgoxVar, Iterable iterable) {
        zzgku<String> zzgkuVar = zzgoxVar.zzw;
        if (!zzgkuVar.zzc()) {
            zzgoxVar.zzw = zzgkl.zzaF(zzgkuVar);
        }
        zzgin.zzap(iterable, zzgoxVar.zzw);
    }

    public static /* synthetic */ void zzq(zzgox zzgoxVar, int i) {
        zzgoxVar.zzf = i - 1;
        zzgoxVar.zze |= 1;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzx);
        }
        byte b = 1;
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0012\u0000\u0001\u0001\u0015\u0012\u0000\u0004\u0001\u0001ဈ\u0002\u0002ဈ\u0003\u0003ဈ\u0004\u0004Л\u0005ဇ\b\u0006\u001a\u0007ဈ\t\bဇ\n\tဇ\u000b\nဌ\u0000\u000bဌ\u0001\fဉ\u0005\rဈ\u0006\u000eဉ\u0007\u000fည\f\u0011ဉ\r\u0014\u001a\u0015\u001a", new Object[]{"zze", "zzh", "zzi", "zzj", "zzl", zzgou.class, "zzo", "zzp", "zzq", "zzr", "zzs", "zzf", zzgop.zza, "zzg", zzgny.zza, "zzk", "zzm", "zzn", "zzt", "zzu", "zzv", "zzw"});
        }
        if (i2 == 3) {
            return new zzgox();
        }
        if (i2 == 4) {
            return new zzgnz(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        if (obj == null) {
            b = 0;
        }
        this.zzx = b;
        return null;
    }

    public final String zzd() {
        return this.zzm;
    }

    public final String zze() {
        return this.zzh;
    }

    public final List<zzgou> zzf() {
        return this.zzl;
    }
}
