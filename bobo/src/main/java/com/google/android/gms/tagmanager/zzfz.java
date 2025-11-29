package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbs;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzfz extends zzga {
    private static final String ID = zzbg.STARTS_WITH.toString();

    public zzfz() {
        super(ID);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.tagmanager.zzga
    public final boolean zza(String str, String str2, Map<String, zzbs> map) {
        return str.startsWith(str2);
    }
}
