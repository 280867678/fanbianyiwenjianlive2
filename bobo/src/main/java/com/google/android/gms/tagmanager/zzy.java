package com.google.android.gms.tagmanager;

import android.content.Context;
import android.os.Looper;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.util.zzd;
import com.google.android.gms.common.util.zzh;
import com.google.android.gms.internal.zzbo;
import com.google.android.gms.internal.zzbr;
import com.google.android.gms.internal.zzdiy;
import com.google.android.gms.internal.zzdiz;
import com.google.android.gms.internal.zzdje;
import com.google.android.gms.tagmanager.zzei;

public final class zzy extends BasePendingResult<ContainerHolder> {
    private final Context mContext;
    private final Looper zzall;
    private final zzd zzata;
    private final String zzkdd;
    private long zzkdi;
    private final TagManager zzkdp;
    private final zzaf zzkds;
    private final zzek zzkdt;
    private final int zzkdu;
    private final zzai zzkdv;
    private zzah zzkdw;
    private zzdiz zzkdx;
    private volatile zzv zzkdy;
    private volatile boolean zzkdz;
    private zzbr zzkea;
    private String zzkeb;
    private zzag zzkec;
    private zzac zzked;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    private zzy(Context context, TagManager tagManager, Looper looper, String str, int i, zzah zzah, zzag zzag, zzdiz zzdiz, zzd zzd, zzek zzek, zzai zzai) {
        super(looper == null ? Looper.getMainLooper() : looper);
        this.mContext = context;
        this.zzkdp = tagManager;
        this.zzall = looper == null ? Looper.getMainLooper() : looper;
        this.zzkdd = str;
        this.zzkdu = i;
        this.zzkdw = zzah;
        this.zzkec = zzag;
        this.zzkdx = zzdiz;
        this.zzkds = new zzaf(this, null);
        this.zzkea = new zzbr();
        this.zzata = zzd;
        this.zzkdt = zzek;
        this.zzkdv = zzai;
        if (zzbeb()) {
            zzle(zzei.zzbfo().zzbfq());
        }
    }

    public zzy(Context context, TagManager tagManager, Looper looper, String str, int i, zzal zzal) {
        this(context, tagManager, looper, str, i, new zzey(context, str), new zzet(context, str, zzal), new zzdiz(context), zzh.zzamg(), new zzdh(1, 5, 900000, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, "refreshing", zzh.zzamg()), new zzai(context, str));
        this.zzkdx.zzng(zzal.zzbei());
    }

    /* access modifiers changed from: private */
    public final synchronized void zza(zzbr zzbr) {
        if (this.zzkdw != null) {
            zzdiy zzdiy = new zzdiy();
            zzdiy.zzktn = this.zzkdi;
            zzdiy.zzyi = new zzbo();
            zzdiy.zzkto = zzbr;
            this.zzkdw.zza(zzdiy);
        }
    }

    /* access modifiers changed from: private */
    public final synchronized void zza(zzbr zzbr, long j, boolean z) {
        if (z) {
            boolean z2 = this.zzkdz;
        }
        if (!isReady() || this.zzkdy != null) {
            this.zzkea = zzbr;
            this.zzkdi = j;
            long zzbed = this.zzkdv.zzbed();
            zzbg(Math.max(0L, Math.min(zzbed, (this.zzkdi + zzbed) - this.zzata.currentTimeMillis())));
            Container container = new Container(this.mContext, this.zzkdp.getDataLayer(), this.zzkdd, j, zzbr);
            if (this.zzkdy == null) {
                this.zzkdy = new zzv(this.zzkdp, this.zzall, container, this.zzkds);
            } else {
                this.zzkdy.zza(container);
            }
            if (!isReady() && this.zzked.zzb(container)) {
                setResult(this.zzkdy);
            }
        }
    }

    /* access modifiers changed from: private */
    public final boolean zzbeb() {
        zzei zzbfo = zzei.zzbfo();
        return (zzbfo.zzbfp() == zzei.zza.CONTAINER || zzbfo.zzbfp() == zzei.zza.CONTAINER_DEBUG) && this.zzkdd.equals(zzbfo.getContainerId());
    }

    /* access modifiers changed from: private */
    public final synchronized void zzbg(long j) {
        if (this.zzkec == null) {
            zzdj.zzcu("Refresh requested, but no network load scheduler.");
        } else {
            this.zzkec.zza(j, this.zzkea.zzyj);
        }
    }

    private final void zzbt(boolean z) {
        this.zzkdw.zza(new zzad(this, null));
        this.zzkec.zza(new zzae(this, null));
        zzdje zzej = this.zzkdw.zzej(this.zzkdu);
        if (zzej != null) {
            TagManager tagManager = this.zzkdp;
            this.zzkdy = new zzv(tagManager, this.zzall, new Container(this.mContext, tagManager.getDataLayer(), this.zzkdd, 0, zzej), this.zzkds);
        }
        this.zzked = new zzab(this, z);
        if (zzbeb()) {
            this.zzkec.zza(0, "");
        } else {
            this.zzkdw.zzbec();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: zzam */
    public final ContainerHolder zzb(Status status) {
        if (this.zzkdy != null) {
            return this.zzkdy;
        }
        if (status == Status.zzfnl) {
            zzdj.e("timer expired: setting result to failure");
        }
        return new zzv(status);
    }

    /* access modifiers changed from: package-private */
    public final synchronized String zzbdv() {
        return this.zzkeb;
    }

    public final void zzbdy() {
        zzdje zzej = this.zzkdw.zzej(this.zzkdu);
        if (zzej != null) {
            setResult(new zzv(this.zzkdp, this.zzall, new Container(this.mContext, this.zzkdp.getDataLayer(), this.zzkdd, 0, zzej), new zzaa(this)));
        } else {
            zzdj.e("Default was requested, but no default container was found");
            setResult(zzb(new Status(10, "Default was requested, but no default container was found", null)));
        }
        this.zzkec = null;
        this.zzkdw = null;
    }

    public final void zzbdz() {
        zzbt(false);
    }

    public final void zzbea() {
        zzbt(true);
    }

    /* access modifiers changed from: package-private */
    public final synchronized void zzle(String str) {
        this.zzkeb = str;
        if (this.zzkec != null) {
            this.zzkec.zzlf(str);
        }
    }
}
