package com.google.android.gms.internal.ads;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzflb implements zzfky {
    public final int[] zza = new int[2];

    @Override // com.google.android.gms.internal.ads.zzfky
    public final JSONObject zza(View view) {
        if (view == null) {
            return zzflg.zza(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.zza);
        int[] iArr = this.zza;
        return zzflg.zza(iArr[0], iArr[1], width, height);
    }

    @Override // com.google.android.gms.internal.ads.zzfky
    public final void zzb(View view, JSONObject jSONObject, zzfkx zzfkxVar, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!z || Build.VERSION.SDK_INT < 21) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    zzfkxVar.zza(viewGroup.getChildAt(i), this, jSONObject);
                }
                return;
            }
            HashMap hashMap = new HashMap();
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                ArrayList arrayList = (ArrayList) hashMap.get(Float.valueOf(childAt.getZ()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(Float.valueOf(childAt.getZ()), arrayList);
                }
                arrayList.add(childAt);
            }
            ArrayList arrayList2 = new ArrayList(hashMap.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                ArrayList arrayList3 = (ArrayList) hashMap.get((Float) arrayList2.get(i3));
                int size2 = arrayList3.size();
                int i4 = 0;
                while (true) {
                    i3++;
                    if (i4 < size2) {
                        zzfkxVar.zza((View) arrayList3.get(i4), this, jSONObject);
                        i4++;
                    }
                }
            }
        }
    }
}
