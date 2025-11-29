package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.material.internal.ManufacturerUtils;

@RequiresApi(17)
/* loaded from: classes6.dex */
public final class zzuq extends Surface {
    public static int zzb;
    public static boolean zzc;
    public final boolean zza;
    public final zzuo zzd;
    public boolean zze;

    public /* synthetic */ zzuq(zzuo zzuoVar, SurfaceTexture surfaceTexture, boolean z, zzup zzupVar) {
        super(surfaceTexture);
        this.zzd = zzuoVar;
        this.zza = z;
    }

    public static zzuq zza(Context context, boolean z) {
        int i = 0;
        boolean z2 = true;
        if (z && !zzb(context)) {
            z2 = false;
        }
        zzdy.zzf(z2);
        zzuo zzuoVar = new zzuo();
        if (z) {
            i = zzb;
        }
        return zzuoVar.zza(i);
    }

    public static synchronized boolean zzb(Context context) {
        int i;
        String eglQueryString;
        String eglQueryString2;
        synchronized (zzuq.class) {
            if (!zzc) {
                int i2 = 2;
                if (zzfn.zza >= 24 && ((zzfn.zza >= 26 || (!ManufacturerUtils.SAMSUNG.equals(zzfn.zzc) && !"XT1650".equals(zzfn.zzd))) && ((zzfn.zza >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains(GlUtil.EXTENSION_PROTECTED_CONTENT)))) {
                    if (zzfn.zza >= 17 && (eglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString2.contains(GlUtil.EXTENSION_SURFACELESS_CONTEXT)) {
                        i2 = 1;
                    }
                    zzb = i2;
                    zzc = true;
                }
                i2 = 0;
                zzb = i2;
                zzc = true;
            }
            i = zzb;
        }
        return i != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.zzd) {
            if (!this.zze) {
                this.zzd.zzb();
                this.zze = true;
            }
        }
    }
}
