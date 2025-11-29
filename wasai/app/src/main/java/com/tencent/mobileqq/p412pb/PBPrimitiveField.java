package com.tencent.mobileqq.p412pb;

/* renamed from: com.tencent.mobileqq.pb.PBPrimitiveField */
/* loaded from: classes.dex */
public abstract class PBPrimitiveField<T> extends PBField<T> {
    private boolean hasFlag = false;

    public final void setHasFlag(boolean z) {
        this.hasFlag = z;
    }

    public final boolean has() {
        return this.hasFlag;
    }
}
