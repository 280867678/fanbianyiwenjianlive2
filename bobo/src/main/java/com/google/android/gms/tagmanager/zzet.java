package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzbr;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* access modifiers changed from: package-private */
public final class zzet implements zzag {
    private boolean mClosed;
    private final Context mContext;
    private final String zzkdd;
    private String zzkeb;
    private zzdi<zzbr> zzkic;
    private zzal zzkid;
    private final ScheduledExecutorService zzkif;
    private final zzew zzkig;
    private ScheduledFuture<?> zzkih;

    public zzet(Context context, String str, zzal zzal) {
        this(context, str, zzal, null, null);
    }

    private zzet(Context context, String str, zzal zzal, zzex zzex, zzew zzew) {
        this.zzkid = zzal;
        this.mContext = context;
        this.zzkdd = str;
        this.zzkif = new zzeu(this).zzbfs();
        this.zzkig = new zzev(this);
    }

    private final synchronized void zzbfr() {
        if (this.mClosed) {
            throw new IllegalStateException("called method after closed");
        }
    }

    @Override // com.google.android.gms.common.api.Releasable
    public final synchronized void release() {
        zzbfr();
        if (this.zzkih != null) {
            this.zzkih.cancel(false);
        }
        this.zzkif.shutdown();
        this.mClosed = true;
    }

    @Override // com.google.android.gms.tagmanager.zzag
    public final synchronized void zza(long j, String str) {
        String str2 = this.zzkdd;
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 55);
        sb.append("loadAfterDelay: containerId=");
        sb.append(str2);
        sb.append(" delay=");
        sb.append(j);
        zzdj.v(sb.toString());
        zzbfr();
        if (this.zzkic != null) {
            if (this.zzkih != null) {
                this.zzkih.cancel(false);
            }
            ScheduledExecutorService scheduledExecutorService = this.zzkif;
            zzes zza = this.zzkig.zza(this.zzkid);
            zza.zza(this.zzkic);
            zza.zzlf(this.zzkeb);
            zza.zzlv(str);
            this.zzkih = scheduledExecutorService.schedule(zza, j, TimeUnit.MILLISECONDS);
        } else {
            throw new IllegalStateException("callback must be set before loadAfterDelay() is called.");
        }
    }

    @Override // com.google.android.gms.tagmanager.zzag
    public final synchronized void zza(zzdi<zzbr> zzdi) {
        zzbfr();
        this.zzkic = zzdi;
    }

    @Override // com.google.android.gms.tagmanager.zzag
    public final synchronized void zzlf(String str) {
        zzbfr();
        this.zzkeb = str;
    }
}
