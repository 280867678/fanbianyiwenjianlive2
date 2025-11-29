package com.google.android.gms.internal.ads;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzfla implements zzfky {
    public final zzfky zza;

    public zzfla(zzfky zzfkyVar) {
        this.zza = zzfkyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfky
    public final JSONObject zza(View view) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzfky
    public final void zzb(View view, JSONObject jSONObject, zzfkx zzfkxVar, boolean z) {
        ArrayList arrayList = new ArrayList();
        zzfkp zza = zzfkp.zza();
        if (zza != null) {
            Collection<zzfke> zzb = zza.zzb();
            int size = zzb.size();
            IdentityHashMap identityHashMap = new IdentityHashMap(size + size + 3);
            for (zzfke zzfkeVar : zzb) {
                View zzf = zzfkeVar.zzf();
                if (zzf != null && (Build.VERSION.SDK_INT < 19 || zzf.isAttachedToWindow())) {
                    if (zzf.isShown()) {
                        View view2 = zzf;
                        while (true) {
                            if (view2 == null) {
                                View rootView = zzf.getRootView();
                                if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                    identityHashMap.put(rootView, rootView);
                                    float zza2 = zzflj.zza(rootView);
                                    int size2 = arrayList.size();
                                    while (size2 > 0) {
                                        int i = size2 - 1;
                                        if (zzflj.zza((View) arrayList.get(i)) <= zza2) {
                                            break;
                                        }
                                        size2 = i;
                                    }
                                    arrayList.add(size2, rootView);
                                }
                            } else if (view2.getAlpha() != 0.0f) {
                                ViewParent parent = view2.getParent();
                                view2 = parent instanceof View ? (View) parent : null;
                            }
                        }
                    }
                }
            }
        }
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            zzfkxVar.zza((View) arrayList.get(i2), this.zza, jSONObject);
        }
    }
}
