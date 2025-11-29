package com.google.android.gms.internal.ads;

import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.tencent.smtt.sdk.TbsListener;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes6.dex */
public final class zzaki {
    public static boolean zza;
    public static MessageDigest zzc;
    public static final Object zzd = new Object();
    public static final Object zze = new Object();
    public static final CountDownLatch zzb = new CountDownLatch(1);

    public static String zza(zzajp zzajpVar, String str) throws GeneralSecurityException, UnsupportedEncodingException {
        byte[] bArr;
        byte[] zzar = zzajpVar.zzar();
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbX)).booleanValue()) {
            Vector<byte[]> zzb2 = zzb(zzar, 255);
            if (zzb2 == null || zzb2.size() == 0) {
                bArr = zzg(zzf(4096).zzar(), str, true);
            } else {
                zzakb zza2 = zzakc.zza();
                int size = zzb2.size();
                for (int i = 0; i < size; i++) {
                    zza2.zza(zzgjf.zzv(zzg(zzb2.get(i), str, false)));
                }
                zza2.zzb(zzgjf.zzv(zze(zzar)));
                bArr = zza2.zzah().zzar();
            }
        } else if (zzamt.zza != null) {
            byte[] zza3 = zzamt.zza.zza(zzar, str != null ? str.getBytes() : new byte[0]);
            zzakb zza4 = zzakc.zza();
            zza4.zza(zzgjf.zzv(zza3));
            zza4.zzc(3);
            bArr = zza4.zzah().zzar();
        } else {
            throw new GeneralSecurityException();
        }
        return zzake.zza(bArr, true);
    }

    public static Vector<byte[]> zzb(byte[] bArr, int i) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return null;
        }
        int i2 = (length + GifHeaderParser.LABEL_COMMENT_EXTENSION) / 255;
        Vector<byte[]> vector = new Vector<>();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * 255;
            try {
                int length2 = bArr.length;
                if (length2 - i4 > 255) {
                    length2 = i4 + 255;
                }
                vector.add(Arrays.copyOfRange(bArr, i4, length2));
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return vector;
    }

    public static void zzd() {
        synchronized (zze) {
            if (!zza) {
                zza = true;
                new Thread(new zzakh(null)).start();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
        r1.reset();
        r1.update(r6);
        r6 = com.google.android.gms.internal.ads.zzaki.zzc.digest();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] zze(byte[] r6) throws java.security.NoSuchAlgorithmException {
        /*
            java.lang.Object r0 = com.google.android.gms.internal.ads.zzaki.zzd
            monitor-enter(r0)
            zzd()     // Catch: java.lang.Throwable -> L35
            r1 = 0
            java.util.concurrent.CountDownLatch r2 = com.google.android.gms.internal.ads.zzaki.zzb     // Catch: java.lang.InterruptedException -> L1c java.lang.Throwable -> L35
            r3 = 2
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.InterruptedException -> L1c java.lang.Throwable -> L35
            boolean r2 = r2.await(r3, r5)     // Catch: java.lang.InterruptedException -> L1c java.lang.Throwable -> L35
            if (r2 != 0) goto L14
            goto L1d
        L14:
            java.security.MessageDigest r2 = com.google.android.gms.internal.ads.zzaki.zzc     // Catch: java.lang.Throwable -> L35
            if (r2 != 0) goto L19
            goto L1d
        L19:
            java.security.MessageDigest r1 = com.google.android.gms.internal.ads.zzaki.zzc     // Catch: java.lang.Throwable -> L35
            goto L1d
        L1c:
        L1d:
            if (r1 == 0) goto L2d
            r1.reset()     // Catch: java.lang.Throwable -> L35
            r1.update(r6)     // Catch: java.lang.Throwable -> L35
            java.security.MessageDigest r6 = com.google.android.gms.internal.ads.zzaki.zzc     // Catch: java.lang.Throwable -> L35
            byte[] r6 = r6.digest()     // Catch: java.lang.Throwable -> L35
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            return r6
        L2d:
            java.security.NoSuchAlgorithmException r6 = new java.security.NoSuchAlgorithmException     // Catch: java.lang.Throwable -> L35
            java.lang.String r1 = "Cannot compute hash"
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L35
            throw r6     // Catch: java.lang.Throwable -> L35
        L35:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaki.zze(byte[]):byte[]");
    }

    public static zzajp zzf(int i) {
        zzaiz zza2 = zzajp.zza();
        zza2.zzz(IjkMediaMeta.AV_CH_TOP_FRONT_LEFT);
        return zza2.zzah();
    }

    public static byte[] zzg(byte[] bArr, String str, boolean z) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        byte[] bArr2;
        int i = true != z ? 255 : TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL;
        if (bArr.length > i) {
            bArr = zzf(4096).zzar();
        }
        int length = bArr.length;
        if (length < i) {
            byte[] bArr3 = new byte[i - length];
            new SecureRandom().nextBytes(bArr3);
            bArr2 = ByteBuffer.allocate(i + 1).put((byte) length).put(bArr).put(bArr3).array();
        } else {
            bArr2 = ByteBuffer.allocate(i + 1).put((byte) length).put(bArr).array();
        }
        if (z) {
            bArr2 = ByteBuffer.allocate(256).put(zze(bArr2)).put(bArr2).array();
        }
        byte[] bArr4 = new byte[256];
        zzakj[] zzakjVarArr = new zzali().zzcG;
        int length2 = zzakjVarArr.length;
        for (int i2 = 0; i2 < 12; i2++) {
            zzakjVarArr[i2].zza(bArr2, bArr4);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            new zzgil(str.getBytes("UTF-8")).zza(bArr4);
        }
        return bArr4;
    }
}
