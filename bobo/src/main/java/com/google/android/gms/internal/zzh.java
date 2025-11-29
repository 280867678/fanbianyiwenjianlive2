package com.google.android.gms.internal;

import com.google.android.exoplayer2.DefaultLoadControl;

public final class zzh implements zzaa {
    private int zzr;
    private int zzs;
    private final int zzt;
    private final float zzu;

    public zzh() {
        this(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 1, 1.0f);
    }

    private zzh(int i, int i2, float f) {
        this.zzr = DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS;
        this.zzt = 1;
        this.zzu = 1.0f;
    }

    @Override // com.google.android.gms.internal.zzaa
    public final void zza(zzad zzad) throws zzad {
        boolean z = true;
        this.zzs++;
        int i = this.zzr;
        this.zzr = (int) (((float) i) + (((float) i) * this.zzu));
        if (this.zzs > this.zzt) {
            z = false;
        }
        if (!z) {
            throw zzad;
        }
    }

    @Override // com.google.android.gms.internal.zzaa
    public final int zzb() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.zzaa
    public final int zzc() {
        return this.zzs;
    }
}
