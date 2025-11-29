package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;

/* loaded from: classes2.dex */
class DecodedStreamBuffer {

    /* renamed from: a */
    private static final Log f6047a = LogFactory.m65837a(DecodedStreamBuffer.class);

    /* renamed from: b */
    private byte[] f6048b;

    /* renamed from: c */
    private int f6049c;

    /* renamed from: d */
    private int f6050d;

    /* renamed from: e */
    private int f6051e = -1;

    /* renamed from: f */
    private boolean f6052f;

    public DecodedStreamBuffer(int i) {
        this.f6048b = new byte[i];
        this.f6049c = i;
    }

    /* renamed from: a */
    public void m66180a(byte b) {
        this.f6051e = -1;
        int i = this.f6050d;
        if (i >= this.f6049c) {
            if (f6047a.mo65855a()) {
                Log log = f6047a;
                log.mo65850b("Buffer size " + this.f6049c + " has been exceeded and the input stream will not be repeatable. Freeing buffer memory");
            }
            this.f6052f = true;
            return;
        }
        byte[] bArr = this.f6048b;
        this.f6050d = i + 1;
        bArr[i] = b;
    }

    /* renamed from: a */
    public void m66179a(byte[] bArr, int i, int i2) {
        this.f6051e = -1;
        int i3 = this.f6050d;
        if (i3 + i2 > this.f6049c) {
            if (f6047a.mo65855a()) {
                f6047a.mo65850b("Buffer size " + this.f6049c + " has been exceeded and the input stream will not be repeatable. Freeing buffer memory");
            }
            this.f6052f = true;
            return;
        }
        System.arraycopy(bArr, i, this.f6048b, i3, i2);
        this.f6050d += i2;
    }

    /* renamed from: a */
    public boolean m66181a() {
        int i = this.f6051e;
        return i != -1 && i < this.f6050d;
    }

    /* renamed from: b */
    public byte m66178b() {
        byte[] bArr = this.f6048b;
        int i = this.f6051e;
        this.f6051e = i + 1;
        return bArr[i];
    }

    /* renamed from: c */
    public void m66177c() {
        if (!this.f6052f) {
            this.f6051e = 0;
            return;
        }
        throw new AmazonClientException("The input stream is not repeatable since the buffer size " + this.f6049c + " has been exceeded.");
    }
}
