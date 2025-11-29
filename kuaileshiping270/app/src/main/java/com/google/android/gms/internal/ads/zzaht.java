package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes6.dex */
public final class zzaht extends zzahg {
    public zzaht() {
    }

    public zzaht(zzahs zzahsVar, SSLSocketFactory sSLSocketFactory) {
    }

    @VisibleForTesting
    public static List<zzagk> zza(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                for (String str : entry.getValue()) {
                    arrayList.add(new zzagk(entry.getKey(), str));
                }
            }
        }
        return arrayList;
    }
}
