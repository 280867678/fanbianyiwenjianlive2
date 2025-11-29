package com.google.android.gms.tagmanager;

import android.os.Build;
import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbs;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzbd extends zzbr {
    private static final String ID = zzbg.DEVICE_NAME.toString();

    public zzbd() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (!str2.startsWith(str) && !str.equals("unknown")) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
            sb.append(str);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(str2);
            str2 = sb.toString();
        }
        return zzgk.zzam(str2);
    }
}
