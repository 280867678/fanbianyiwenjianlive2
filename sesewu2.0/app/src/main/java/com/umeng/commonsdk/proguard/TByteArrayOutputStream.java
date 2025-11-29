package com.umeng.commonsdk.proguard;

import java.io.ByteArrayOutputStream;

/* renamed from: com.umeng.commonsdk.proguard.k */
/* loaded from: classes.dex */
public class TByteArrayOutputStream extends ByteArrayOutputStream {
    public TByteArrayOutputStream(int i) {
        super(i);
    }

    /* renamed from: a */
    public byte[] m10550a() {
        return ((ByteArrayOutputStream) this).buf;
    }

    /* renamed from: b */
    public int m10549b() {
        return ((ByteArrayOutputStream) this).count;
    }

    public TByteArrayOutputStream() {
    }
}
