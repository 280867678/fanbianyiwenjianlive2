package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;

/* loaded from: classes6.dex */
public final class zzaze {
    public final int zza;
    public final zzazb zzb = new zzazg();

    public zzaze(int i) {
        this.zza = i;
    }

    public final String zza(ArrayList<String> arrayList) {
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb.append(arrayList.get(i).toLowerCase(Locale.US));
            sb.append('\n');
        }
        String[] split = sb.toString().split("\n");
        if (split.length == 0) {
            return "";
        }
        zzazd zzazdVar = new zzazd();
        PriorityQueue priorityQueue = new PriorityQueue(this.zza, new zzazc(this));
        for (String str : split) {
            String[] zzb = zzazf.zzb(str, false);
            if (zzb.length != 0) {
                zzazj.zzc(zzb, this.zza, 6, priorityQueue);
            }
        }
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                zzazdVar.zzb.write(this.zzb.zzb(((zzazi) it.next()).zzb));
            } catch (IOException e) {
                zzciz.zzh("Error while writing hash to byteStream", e);
            }
        }
        return zzazdVar.toString();
    }
}
