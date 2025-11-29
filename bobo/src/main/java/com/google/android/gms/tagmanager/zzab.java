package com.google.android.gms.tagmanager;

/* access modifiers changed from: package-private */
public final class zzab implements zzac {
    private /* synthetic */ zzy zzkee;
    private Long zzkef;
    private /* synthetic */ boolean zzkeg;

    zzab(zzy zzy, boolean z) {
        this.zzkee = zzy;
        this.zzkeg = z;
    }

    @Override // com.google.android.gms.tagmanager.zzac
    public final boolean zzb(Container container) {
        if (!this.zzkeg) {
            return !container.isDefault();
        }
        long lastRefreshTime = container.getLastRefreshTime();
        if (this.zzkef == null) {
            this.zzkef = Long.valueOf(this.zzkee.zzkdv.zzbed());
        }
        return lastRefreshTime + this.zzkef.longValue() >= this.zzkee.zzata.currentTimeMillis();
    }
}
