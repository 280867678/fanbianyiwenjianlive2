package com.amazonaws.internal;

import java.io.FilterOutputStream;
import java.io.OutputStream;

@Deprecated
public class SdkFilterOutputStream extends FilterOutputStream implements MetricAware {
    public SdkFilterOutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    public boolean isMetricActivated() {
        OutputStream outputStream = this.out;
        return outputStream instanceof MetricAware ? ((MetricAware) outputStream).isMetricActivated() : false;
    }
}
