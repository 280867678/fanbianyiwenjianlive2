package com.google.android.gms.internal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class zzf implements zzt {
    private final Map<String, List<zzr<?>>> zzp = new HashMap();
    private final zzd zzq;

    zzf(zzd zzd) {
        this.zzq = zzd;
    }

    /* access modifiers changed from: private */
    public final synchronized boolean zzb(zzr<?> zzr) {
        String url = zzr.getUrl();
        if (this.zzp.containsKey(url)) {
            List<zzr<?>> list = this.zzp.get(url);
            if (list == null) {
                list = new ArrayList<>();
            }
            zzr.zzb("waiting-for-response");
            list.add(zzr);
            this.zzp.put(url, list);
            if (zzae.DEBUG) {
                zzae.zzb("Request for cacheKey=%s is in flight, putting on hold.", url);
            }
            return true;
        }
        this.zzp.put(url, null);
        zzr.zza((zzt) this);
        if (zzae.DEBUG) {
            zzae.zzb("new request, sending to network %s", url);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.zzt
    public final synchronized void zza(zzr<?> zzr) {
        String url = zzr.getUrl();
        List<zzr<?>> remove = this.zzp.remove(url);
        if (remove != null && !remove.isEmpty()) {
            if (zzae.DEBUG) {
                zzae.zza("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(remove.size()), url);
            }
            zzr<?> remove2 = remove.remove(0);
            this.zzp.put(url, remove);
            remove2.zza((zzt) this);
            try {
                zzd.zza(this.zzq).put(remove2);
            } catch (InterruptedException e) {
                zzae.zzc("Couldn't add request to queue. %s", e.toString());
                Thread.currentThread().interrupt();
                this.zzq.quit();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzt
    public final void zza(zzr<?> zzr, zzw<?> zzw) {
        List<zzr<?>> remove;
        if (zzw.zzbh == null || zzw.zzbh.zza()) {
            zza(zzr);
            return;
        }
        String url = zzr.getUrl();
        synchronized (this) {
            remove = this.zzp.remove(url);
        }
        if (remove != null) {
            if (zzae.DEBUG) {
                zzae.zza("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(remove.size()), url);
            }
            for (zzr<?> zzr2 : remove) {
                zzd.zzb(this.zzq).zzb(zzr2, zzw);
            }
        }
    }
}
