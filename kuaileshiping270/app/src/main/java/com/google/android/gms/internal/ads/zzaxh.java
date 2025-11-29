package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.view.Surface;
import com.google.android.exoplayer2.util.GlUtil;

@TargetApi(17)
/* loaded from: classes6.dex */
public final class zzaxh extends Surface {
    public static boolean zza;
    public static boolean zzb;
    public final zzaxf zzc;
    public boolean zzd;

    public /* synthetic */ zzaxh(zzaxf zzaxfVar, SurfaceTexture surfaceTexture, boolean z, zzaxg zzaxgVar) {
        super(surfaceTexture);
        this.zzc = zzaxfVar;
    }

    public static zzaxh zza(Context context, boolean z) {
        if (zzaxb.zza >= 17) {
            boolean z2 = true;
            if (z && !zzb(context)) {
                z2 = false;
            }
            zzawm.zze(z2);
            return new zzaxf().zza(z);
        }
        throw new UnsupportedOperationException("Unsupported prior to API level 17");
    }

    public static synchronized boolean zzb(Context context) {
        boolean z;
        synchronized (zzaxh.class) {
            if (!zzb) {
                if (zzaxb.zza >= 17) {
                    boolean z2 = false;
                    String eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                    if (eglQueryString != null && eglQueryString.contains(GlUtil.EXTENSION_PROTECTED_CONTENT) && (zzaxb.zza != 24 || ((!zzaxb.zzd.startsWith("SM-G950") && !zzaxb.zzd.startsWith("SM-G955")) || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) {
                        z2 = true;
                    }
                    zza = z2;
                }
                zzb = true;
            }
            z = zza;
        }
        return z;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.zzc) {
            if (!this.zzd) {
                this.zzc.zzb();
                this.zzd = true;
            }
        }
    }
}
