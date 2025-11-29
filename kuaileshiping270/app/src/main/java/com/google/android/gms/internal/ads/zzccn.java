package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.query.UpdateClickUrlCallback;
import com.google.android.gms.ads.query.UpdateImpressionUrlsCallback;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;

/* loaded from: classes6.dex */
public final class zzccn {
    @Nonnull
    public final View zza;
    @Nullable
    public final Map<String, WeakReference<View>> zzb;
    @Nullable
    public final zzcht zzc;

    public zzccn(zzccm zzccmVar) {
        View view;
        Map<String, WeakReference<View>> map;
        View view2;
        view = zzccmVar.zza;
        this.zza = view;
        map = zzccmVar.zzb;
        this.zzb = map;
        view2 = zzccmVar.zza;
        zzcht zza = zzccj.zza(view2.getContext());
        this.zzc = zza;
        if (zza != null && !this.zzb.isEmpty()) {
            try {
                this.zzc.zzf(new zzcco(ObjectWrapper.wrap(this.zza).asBinder(), ObjectWrapper.wrap(this.zzb).asBinder()));
            } catch (RemoteException unused) {
                zzciz.zzg("Failed to call remote method.");
            }
        }
    }

    public final void zza(MotionEvent motionEvent) {
        zzcht zzchtVar = this.zzc;
        if (zzchtVar != null) {
            try {
                zzchtVar.zzh(ObjectWrapper.wrap(motionEvent));
            } catch (RemoteException unused) {
                zzciz.zzg("Failed to call remote method.");
            }
        } else {
            zzciz.zze("Failed to get internal reporting info generator.");
        }
    }

    public final void zzb(Uri uri, UpdateClickUrlCallback updateClickUrlCallback) {
        if (this.zzc == null) {
            updateClickUrlCallback.onFailure("Failed to get internal reporting info generator.");
        }
        try {
            this.zzc.zzi(new ArrayList(Arrays.asList(uri)), ObjectWrapper.wrap(this.zza), new zzccl(this, updateClickUrlCallback));
        } catch (RemoteException e) {
            updateClickUrlCallback.onFailure("Internal error: ".concat(e.toString()));
        }
    }

    public final void zzc(List<Uri> list, UpdateImpressionUrlsCallback updateImpressionUrlsCallback) {
        if (this.zzc == null) {
            updateImpressionUrlsCallback.onFailure("Failed to get internal reporting info generator.");
        }
        try {
            this.zzc.zzj(list, ObjectWrapper.wrap(this.zza), new zzcck(this, updateImpressionUrlsCallback));
        } catch (RemoteException e) {
            updateImpressionUrlsCallback.onFailure("Internal error: ".concat(e.toString()));
        }
    }
}
