package com.umeng.analytics.pro;

import java.io.ByteArrayOutputStream;

/* compiled from: TByteArrayOutputStream.java */
/* loaded from: classes6.dex */
public class ax extends ByteArrayOutputStream {
    public ax(int i) {
        super(i);
    }

    public ax() {
    }

    public byte[] a() {
        return this.buf;
    }

    public int b() {
        return this.count;
    }
}
