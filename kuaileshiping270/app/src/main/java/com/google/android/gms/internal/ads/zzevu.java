package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final class zzevu implements zzevn<zzevs> {
    public final zzfxb zza;
    public final Context zzb;

    public zzevu(zzfxb zzfxbVar, Context context) {
        this.zza = zzfxbVar;
        this.zzb = context;
    }

    public static ResolveInfo zzc(PackageManager packageManager, String str) {
        return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:2|(1:4)(1:5)|6|(1:8)(1:9)|10|(3:12|(2:15|13)|52)|16|(3:50|21|(12:23|24|25|48|26|(7:28|29|31|(2:34|(3:37|(3:40|(2:54|42)(1:43)|38)|53))|33|44|45)|30|31|(0)|33|44|45))|18|25|48|26|(0)|30|31|(0)|33|44|45) */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6 A[Catch: Exception -> 0x00d9, TRY_LEAVE, TryCatch #0 {Exception -> 0x00d9, blocks: (B:26:0x00a8, B:28:0x00b6), top: B:48:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ com.google.android.gms.internal.ads.zzevs zza() throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzevu.zza():com.google.android.gms.internal.ads.zzevs");
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzevs> zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzevt
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzevu.this.zza();
            }
        });
    }
}
