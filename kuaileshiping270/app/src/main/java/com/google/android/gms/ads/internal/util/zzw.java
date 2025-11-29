package com.google.android.gms.ads.internal.util;

import android.annotation.TargetApi;
import android.os.Environment;
import android.os.StatFs;
import android.view.View;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

@TargetApi(18)
/* loaded from: classes6.dex */
public class zzw extends zzv {
    @Override // com.google.android.gms.ads.internal.util.zzae
    public final int zzg() {
        return 14;
    }

    @Override // com.google.android.gms.ads.internal.util.zzae
    public final long zzh() {
        return new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / IjkMediaMeta.AV_CH_SIDE_RIGHT;
    }

    @Override // com.google.android.gms.ads.internal.util.zzae
    public boolean zzi(View view) {
        return super.zzi(view) || view.getWindowId() != null;
    }
}
