package com.google.android.gms.internal.ads;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes6.dex */
public final class zzgnp {
    public static final long zza;
    public static final boolean zzb;
    public static final Unsafe zzc = zzi();
    public static final Class<?> zzd = zzgip.zza();
    public static final boolean zze = zzy(Long.TYPE);
    public static final boolean zzf;
    public static final zzgno zzg;
    public static final boolean zzh;
    public static final boolean zzi;
    public static final long zzj;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0154  */
    static {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgnp.<clinit>():void");
    }

    public static boolean zzA() {
        return zzi;
    }

    public static boolean zzB() {
        return zzh;
    }

    public static int zzC(Class<?> cls) {
        if (zzi) {
            return zzg.zzj(cls);
        }
        return -1;
    }

    public static int zzD(Class<?> cls) {
        if (zzi) {
            return zzg.zzk(cls);
        }
        return -1;
    }

    public static Field zzE() {
        int i = zzgip.zza;
        Field zzF = zzF(Buffer.class, "effectiveDirectAddress");
        if (zzF != null) {
            return zzF;
        }
        Field zzF2 = zzF(Buffer.class, "address");
        if (zzF2 == null || zzF2.getType() != Long.TYPE) {
            return null;
        }
        return zzF2;
    }

    public static Field zzF(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void zzG(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int zzl = zzg.zzl(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        zzg.zzp(obj, j2, ((b & 255) << i) | (zzl & (~(255 << i))));
    }

    public static void zzH(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        int i2 = (b & 255) << i;
        zzg.zzp(obj, j2, i2 | (zzg.zzl(obj, j2) & (~(255 << i))));
    }

    public static byte zza(long j) {
        return zzg.zza(j);
    }

    public static double zzb(Object obj, long j) {
        return zzg.zzb(obj, j);
    }

    public static float zzc(Object obj, long j) {
        return zzg.zzc(obj, j);
    }

    public static int zzd(Object obj, long j) {
        return zzg.zzl(obj, j);
    }

    public static long zze(ByteBuffer byteBuffer) {
        return zzg.zzm(byteBuffer, zzj);
    }

    public static long zzf(Object obj, long j) {
        return zzg.zzm(obj, j);
    }

    public static <T> T zzg(Class<T> cls) {
        try {
            return (T) zzc.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    public static Object zzh(Object obj, long j) {
        return zzg.zzo(obj, j);
    }

    public static Unsafe zzi() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzgnl());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ void zzj(Throwable th) {
        Logger.getLogger(zzgnp.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    public static void zzo(long j, byte[] bArr, long j2, long j3) {
        zzg.zzd(j, bArr, j2, j3);
    }

    public static void zzp(Object obj, long j, boolean z) {
        zzg.zze(obj, j, z);
    }

    public static void zzq(byte[] bArr, long j, byte b) {
        zzg.zzf(bArr, zza + j, b);
    }

    public static void zzr(Object obj, long j, double d) {
        zzg.zzg(obj, j, d);
    }

    public static void zzs(Object obj, long j, float f) {
        zzg.zzh(obj, j, f);
    }

    public static void zzt(Object obj, long j, int i) {
        zzg.zzp(obj, j, i);
    }

    public static void zzu(Object obj, long j, long j2) {
        zzg.zzq(obj, j, j2);
    }

    public static void zzv(Object obj, long j, Object obj2) {
        zzg.zzr(obj, j, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean zzw(Object obj, long j) {
        return ((byte) ((zzg.zzl(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean zzx(Object obj, long j) {
        return ((byte) ((zzg.zzl(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public static boolean zzy(Class<?> cls) {
        int i = zzgip.zza;
        try {
            Class<?> cls2 = zzd;
            cls2.getMethod("peekLong", cls, Boolean.TYPE);
            cls2.getMethod("pokeLong", cls, Long.TYPE, Boolean.TYPE);
            cls2.getMethod("pokeInt", cls, Integer.TYPE, Boolean.TYPE);
            cls2.getMethod("peekInt", cls, Boolean.TYPE);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            cls2.getMethod("peekByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean zzz(Object obj, long j) {
        return zzg.zzi(obj, j);
    }
}
