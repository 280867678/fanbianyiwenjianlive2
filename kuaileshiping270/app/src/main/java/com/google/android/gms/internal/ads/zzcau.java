package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.nativead.NativeAd;

/* loaded from: classes6.dex */
public final class zzcau extends NativeAd.Image {
    public final zzboi zza;
    @Nullable
    public final Drawable zzb;
    @Nullable
    public final Uri zzc;
    public final double zzd;

    /* JADX WARN: Can't wrap try/catch for region: R(14:2|(2:34|3)|(4:(13:5|9|28|10|13|26|14|17|30|18|32|21|22)|32|21|22)|8|9|28|10|13|26|14|17|30|18|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        com.google.android.gms.internal.ads.zzciz.zzh("", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
        com.google.android.gms.internal.ads.zzciz.zzh("", r4);
        r1 = 1.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
        com.google.android.gms.internal.ads.zzciz.zzh("", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zzcau(com.google.android.gms.internal.ads.zzboi r4) {
        /*
            r3 = this;
            java.lang.String r0 = ""
            r3.<init>()
            r3.zza = r4
            r1 = 0
            com.google.android.gms.dynamic.IObjectWrapper r4 = r4.zzf()     // Catch: android.os.RemoteException -> L15
            if (r4 == 0) goto L19
            java.lang.Object r4 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r4)     // Catch: android.os.RemoteException -> L15
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4     // Catch: android.os.RemoteException -> L15
            goto L1a
        L15:
            r4 = move-exception
            com.google.android.gms.internal.ads.zzciz.zzh(r0, r4)
        L19:
            r4 = r1
        L1a:
            r3.zzb = r4
            com.google.android.gms.internal.ads.zzboi r4 = r3.zza     // Catch: android.os.RemoteException -> L23
            android.net.Uri r1 = r4.zze()     // Catch: android.os.RemoteException -> L23
            goto L27
        L23:
            r4 = move-exception
            com.google.android.gms.internal.ads.zzciz.zzh(r0, r4)
        L27:
            r3.zzc = r1
            com.google.android.gms.internal.ads.zzboi r4 = r3.zza     // Catch: android.os.RemoteException -> L30
            double r1 = r4.zzb()     // Catch: android.os.RemoteException -> L30
            goto L36
        L30:
            r4 = move-exception
            com.google.android.gms.internal.ads.zzciz.zzh(r0, r4)
            r1 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L36:
            r3.zzd = r1
            com.google.android.gms.internal.ads.zzboi r4 = r3.zza     // Catch: android.os.RemoteException -> L3e
            r4.zzd()     // Catch: android.os.RemoteException -> L3e
            goto L42
        L3e:
            r4 = move-exception
            com.google.android.gms.internal.ads.zzciz.zzh(r0, r4)
        L42:
            com.google.android.gms.internal.ads.zzboi r4 = r3.zza     // Catch: android.os.RemoteException -> L48
            r4.zzc()     // Catch: android.os.RemoteException -> L48
            return
        L48:
            r4 = move-exception
            com.google.android.gms.internal.ads.zzciz.zzh(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcau.<init>(com.google.android.gms.internal.ads.zzboi):void");
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    @Nullable
    public final Drawable getDrawable() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    public final double getScale() {
        return this.zzd;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    @Nullable
    public final Uri getUri() {
        return this.zzc;
    }
}
