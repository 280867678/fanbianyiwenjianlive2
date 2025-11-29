package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.RawRes;
import android.support.annotation.RequiresPermission;
import com.google.android.gms.common.api.PendingResult;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class TagManager {
    private static TagManager zzkkd;
    private final Context mContext;
    private final DataLayer zzkde;
    private final zzal zzkid;
    private final zza zzkka;
    private final zzfn zzkkb;
    private final ConcurrentMap<String, zzv> zzkkc;

    public interface zza {
        zzy zza(Context context, TagManager tagManager, Looper looper, String str, int i, zzal zzal);
    }

    private TagManager(Context context, zza zza2, DataLayer dataLayer, zzfn zzfn) {
        if (context != null) {
            this.mContext = context.getApplicationContext();
            this.zzkkb = zzfn;
            this.zzkka = zza2;
            this.zzkkc = new ConcurrentHashMap();
            this.zzkde = dataLayer;
            this.zzkde.zza(new zzgb(this));
            this.zzkde.zza(new zzg(this.mContext));
            this.zzkid = new zzal();
            this.mContext.registerComponentCallbacks(new zzgd(this));
            zza.zzeb(this.mContext);
            return;
        }
        throw new NullPointerException("context cannot be null");
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public static TagManager getInstance(Context context) {
        TagManager tagManager;
        synchronized (TagManager.class) {
            if (zzkkd == null) {
                if (context != null) {
                    zzkkd = new TagManager(context, new zzgc(), new DataLayer(new zzat(context)), zzfo.zzbgg());
                } else {
                    zzdj.e("TagManager.getInstance requires non-null context.");
                    throw new NullPointerException();
                }
            }
            tagManager = zzkkd;
        }
        return tagManager;
    }

    /* access modifiers changed from: private */
    public final void zzly(String str) {
        for (zzv zzv : this.zzkkc.values()) {
            zzv.zzld(str);
        }
    }

    public void dispatch() {
        this.zzkkb.dispatch();
    }

    public DataLayer getDataLayer() {
        return this.zzkde;
    }

    public PendingResult<ContainerHolder> loadContainerDefaultOnly(String str, @RawRes int i) {
        zzy zza2 = this.zzkka.zza(this.mContext, this, null, str, i, this.zzkid);
        zza2.zzbdy();
        return zza2;
    }

    public PendingResult<ContainerHolder> loadContainerDefaultOnly(String str, @RawRes int i, Handler handler) {
        zzy zza2 = this.zzkka.zza(this.mContext, this, handler.getLooper(), str, i, this.zzkid);
        zza2.zzbdy();
        return zza2;
    }

    public PendingResult<ContainerHolder> loadContainerPreferFresh(String str, @RawRes int i) {
        zzy zza2 = this.zzkka.zza(this.mContext, this, null, str, i, this.zzkid);
        zza2.zzbea();
        return zza2;
    }

    public PendingResult<ContainerHolder> loadContainerPreferFresh(String str, @RawRes int i, Handler handler) {
        zzy zza2 = this.zzkka.zza(this.mContext, this, handler.getLooper(), str, i, this.zzkid);
        zza2.zzbea();
        return zza2;
    }

    public PendingResult<ContainerHolder> loadContainerPreferNonDefault(String str, @RawRes int i) {
        zzy zza2 = this.zzkka.zza(this.mContext, this, null, str, i, this.zzkid);
        zza2.zzbdz();
        return zza2;
    }

    public PendingResult<ContainerHolder> loadContainerPreferNonDefault(String str, @RawRes int i, Handler handler) {
        zzy zza2 = this.zzkka.zza(this.mContext, this, handler.getLooper(), str, i, this.zzkid);
        zza2.zzbdz();
        return zza2;
    }

    public void setVerboseLoggingEnabled(boolean z) {
        zzdj.setLogLevel(z ? 2 : 5);
    }

    public final int zza(zzv zzv) {
        this.zzkkc.put(zzv.getContainerId(), zzv);
        return this.zzkkc.size();
    }

    public final boolean zzb(zzv zzv) {
        return this.zzkkc.remove(zzv.getContainerId()) != null;
    }

    /* access modifiers changed from: package-private */
    public final synchronized boolean zzq(Uri uri) {
        zzei zzbfo = zzei.zzbfo();
        if (!zzbfo.zzq(uri)) {
            return false;
        }
        String containerId = zzbfo.getContainerId();
        int i = zzge.zzkkf[zzbfo.zzbfp().ordinal()];
        if (i == 1) {
            zzv zzv = this.zzkkc.get(containerId);
            if (zzv != null) {
                zzv.zzle(null);
                zzv.refresh();
            }
        } else if (i == 2 || i == 3) {
            for (String str : this.zzkkc.keySet()) {
                zzv zzv2 = this.zzkkc.get(str);
                if (str.equals(containerId)) {
                    zzv2.zzle(zzbfo.zzbfq());
                } else if (zzv2.zzbdv() != null) {
                    zzv2.zzle(null);
                }
                zzv2.refresh();
            }
        }
        return true;
    }
}
