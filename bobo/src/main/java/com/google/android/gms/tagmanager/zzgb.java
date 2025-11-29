package com.google.android.gms.tagmanager;

import com.google.android.gms.tagmanager.DataLayer;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzgb implements DataLayer.zzb {
    private /* synthetic */ TagManager zzkke;

    zzgb(TagManager tagManager) {
        this.zzkke = tagManager;
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzb
    public final void zzw(Map<String, Object> map) {
        Object obj = map.get("event");
        if (obj != null) {
            this.zzkke.zzly(obj.toString());
        }
    }
}
