package com.google.android.gms.tagmanager;

import android.content.Context;

public final class zzbb implements zzby {
    private static final Object zzkcr = new Object();
    private static zzbb zzkff;
    private zzek zzkdt;
    private zzbz zzkfg;

    private zzbb(Context context) {
        this(zzca.zzei(context), new zzfm());
    }

    private zzbb(zzbz zzbz, zzek zzek) {
        this.zzkfg = zzbz;
        this.zzkdt = zzek;
    }

    public static zzby zzec(Context context) {
        zzbb zzbb;
        synchronized (zzkcr) {
            if (zzkff == null) {
                zzkff = new zzbb(context);
            }
            zzbb = zzkff;
        }
        return zzbb;
    }

    @Override // com.google.android.gms.tagmanager.zzby
    public final boolean zzll(String str) {
        if (!this.zzkdt.zzzn()) {
            zzdj.zzcu("Too many urls sent too quickly with the TagManagerSender, rate limiting invoked.");
            return false;
        }
        this.zzkfg.zzlq(str);
        return true;
    }
}
