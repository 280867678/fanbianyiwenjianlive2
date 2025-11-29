package com.google.android.gms.internal;

public abstract class zzaqa extends zzapz {
    private boolean zzdtb;

    protected zzaqa(zzaqc zzaqc) {
        super(zzaqc);
    }

    public final void initialize() {
        zzvf();
        this.zzdtb = true;
    }

    public final boolean isInitialized() {
        return this.zzdtb;
    }

    /* access modifiers changed from: protected */
    public abstract void zzvf();

    /* access modifiers changed from: protected */
    public final void zzxf() {
        if (!isInitialized()) {
            throw new IllegalStateException("Not initialized");
        }
    }
}
