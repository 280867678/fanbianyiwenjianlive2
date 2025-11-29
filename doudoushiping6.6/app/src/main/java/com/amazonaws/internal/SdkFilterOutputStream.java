package com.amazonaws.internal;

import java.io.FilterOutputStream;
import java.io.OutputStream;

@Deprecated
/* loaded from: classes2.dex */
public class SdkFilterOutputStream extends FilterOutputStream implements MetricAware {
    public SdkFilterOutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // com.amazonaws.internal.MetricAware
    /* renamed from: d */
    public boolean mo65812d() {
        if (this.out instanceof MetricAware) {
            return ((MetricAware) this.out).mo65812d();
        }
        return false;
    }
}
