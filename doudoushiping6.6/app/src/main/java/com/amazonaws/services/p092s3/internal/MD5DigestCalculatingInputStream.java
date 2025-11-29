package com.amazonaws.services.p092s3.internal;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.amazonaws.services.s3.internal.MD5DigestCalculatingInputStream */
/* loaded from: classes2.dex */
public class MD5DigestCalculatingInputStream extends SdkFilterInputStream {

    /* renamed from: a */
    private MessageDigest f8384a = m63317b();

    /* renamed from: b */
    private MessageDigest f8385b;

    public MD5DigestCalculatingInputStream(InputStream inputStream) {
        super(inputStream);
    }

    /* renamed from: b */
    private MessageDigest m63317b() {
        try {
            return MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("unexpected", e);
        }
    }

    /* renamed from: a */
    private MessageDigest m63318a(MessageDigest messageDigest) {
        try {
            return (MessageDigest) messageDigest.clone();
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException("unexpected", e);
        }
    }

    /* renamed from: a */
    public byte[] m63319a() {
        return this.f8384a.digest();
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        if (markSupported()) {
            super.mark(i);
            this.f8385b = m63318a(this.f8384a);
        }
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        MessageDigest messageDigest;
        if (markSupported()) {
            super.reset();
            MessageDigest messageDigest2 = this.f8385b;
            if (messageDigest2 == null) {
                messageDigest = m63317b();
            } else {
                messageDigest = m63318a(messageDigest2);
            }
            this.f8384a = messageDigest;
            return;
        }
        throw new IOException("mark/reset not supported");
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read != -1) {
            this.f8384a.update((byte) read);
        }
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        if (read != -1) {
            this.f8384a.update(bArr, i, read);
        }
        return read;
    }
}
