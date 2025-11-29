package com.google.android.gms.internal.ads;

import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.util.Arrays;

@VisibleForTesting
/* loaded from: classes6.dex */
public final class zzfmc {
    @VisibleForTesting
    public static final byte[] zza = {61, 122, 18, 35, 1, -102, -93, -99, -98, -96, -29, 67, 106, -73, ExifInterface.MARKER_SOF0, -119, 107, -5, 79, -74, 121, -12, -34, 95, -25, ExifInterface.MARKER_SOF2, 63, 50, 108, -113, -103, 74};
    @VisibleForTesting
    public static final byte[] zzb = {16, 57, 56, -18, 69, 55, -27, -98, -114, -25, -110, -10, 84, 80, 79, -72, 52, 111, ExifInterface.MARKER_SOF6, -77, 70, -48, -69, -60, 65, 95, ExifInterface.MARKER_SOF3, 57, -4, -4, -114, ExifInterface.MARKER_SOF1};
    public final byte[] zzc = zzb;
    public final byte[] zzd = zza;

    public final boolean zza(File file) throws GeneralSecurityException {
        Throwable e;
        try {
            X509Certificate[][] zza2 = zzafy.zza(file.getAbsolutePath());
            if (zza2.length == 1) {
                byte[] digest = MessageDigest.getInstance("SHA-256").digest(zza2[0][0].getEncoded());
                if (!Arrays.equals(this.zzd, digest)) {
                    return !"user".equals(Build.TYPE) && Arrays.equals(this.zzc, digest);
                }
                return true;
            }
            throw new GeneralSecurityException("APK has more than one signature.");
        } catch (zzafv e2) {
            throw new GeneralSecurityException("Package is not signed", e2);
        } catch (IOException e3) {
            e = e3;
            throw new GeneralSecurityException("Failed to verify signatures", e);
        } catch (RuntimeException e4) {
            e = e4;
            throw new GeneralSecurityException("Failed to verify signatures", e);
        }
    }
}
