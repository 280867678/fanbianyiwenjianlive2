package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.HandlerThread;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zznr implements zzoe {
    public final zzfqs<HandlerThread> zzb;
    public final zzfqs<HandlerThread> zzc;

    public zznr(int i, boolean z) {
        zznp zznpVar = new zznp(i);
        zznq zznqVar = new zznq(i);
        this.zzb = zznpVar;
        this.zzc = zznqVar;
    }

    public static /* synthetic */ HandlerThread zza(int i) {
        String zzs;
        zzs = zznt.zzs(i, "ExoPlayer:MediaCodecAsyncAdapter:");
        return new HandlerThread(zzs);
    }

    public static /* synthetic */ HandlerThread zzb(int i) {
        String zzs;
        zzs = zznt.zzs(i, "ExoPlayer:MediaCodecQueueingThread:");
        return new HandlerThread(zzs);
    }

    public final zznt zzc(zzod zzodVar) throws IOException {
        Exception e;
        MediaCodec mediaCodec;
        String str = zzodVar.zza.zza;
        zznt zzntVar = null;
        try {
            String valueOf = String.valueOf(str);
            zzfl.zza(valueOf.length() != 0 ? "createCodec:".concat(valueOf) : new String("createCodec:"));
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                zznt zzntVar2 = new zznt(mediaCodec, zza(((zznp) this.zzb).zza), zzb(((zznq) this.zzc).zza), false, null);
                try {
                    zzfl.zzb();
                    zznt.zzh(zzntVar2, zzodVar.zzb, zzodVar.zzd, null, 0, false);
                    return zzntVar2;
                } catch (Exception e2) {
                    e = e2;
                    zzntVar = zzntVar2;
                    if (zzntVar != null) {
                        zzntVar.zzl();
                    } else if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            mediaCodec = null;
        }
    }
}
