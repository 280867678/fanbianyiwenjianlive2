package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final class zzepw implements zzevn<zzepx> {
    public final zzfxb zza;
    public final Context zzb;
    public final zzfef zzc;
    public final View zzd;

    public zzepw(zzfxb zzfxbVar, Context context, zzfef zzfefVar, @Nullable ViewGroup viewGroup) {
        this.zza = zzfxbVar;
        this.zzb = context;
        this.zzc = zzfefVar;
        this.zzd = viewGroup;
    }

    public final /* synthetic */ zzepx zza() throws Exception {
        Context context = this.zzb;
        zzbfi zzbfiVar = this.zzc.zze;
        ArrayList arrayList = new ArrayList();
        View view = this.zzd;
        while (view != null) {
            ViewParent parent = view.getParent();
            if (parent == null) {
                break;
            }
            int indexOfChild = parent instanceof ViewGroup ? ((ViewGroup) parent).indexOfChild(view) : -1;
            Bundle bundle = new Bundle();
            bundle.putString("type", parent.getClass().getName());
            bundle.putInt("index_of_child", indexOfChild);
            arrayList.add(bundle);
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return new zzepx(context, zzbfiVar, arrayList);
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzepx> zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzepv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzepw.this.zza();
            }
        });
    }
}
