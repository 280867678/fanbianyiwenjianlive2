package com.amazonaws.services.s3.internal;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;

public class MD5DigestCalculatingInputStream extends SdkFilterInputStream {
    private MessageDigest digest = newMD5();
    private MessageDigest digestLastMarked;

    public MD5DigestCalculatingInputStream(InputStream inputStream) {
        super(inputStream);
    }

    private MessageDigest newMD5() {
        try {
            return MessageDigest.getInstance("MD5");
        } catch (Throwable e) {
            throw new IllegalStateException("unexpected", e);
        }
    }

    private MessageDigest cloneFrom(MessageDigest messageDigest) {
        try {
            return (MessageDigest) messageDigest.clone();
        } catch (MessageDigest messageDigest2) {
            throw new IllegalStateException("unexpected", messageDigest2);
        }
    }

    public byte[] getMd5Digest() {
        return this.digest.digest();
    }

    public void mark(int i) {
        if (markSupported()) {
            super.mark(i);
            this.digestLastMarked = cloneFrom(this.digest);
        }
    }

    public void reset() throws IOException {
        if (markSupported()) {
            super.reset();
            MessageDigest messageDigest = this.digestLastMarked;
            if (messageDigest == null) {
                messageDigest = newMD5();
            } else {
                messageDigest = cloneFrom(messageDigest);
            }
            this.digest = messageDigest;
            return;
        }
        throw new IOException("mark/reset not supported");
    }

    public int read() throws IOException {
        int read = super.read();
        if (read != -1) {
            this.digest.update((byte) read);
        }
        return read;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        i2 = super.read(bArr, i, i2);
        if (i2 != -1) {
            this.digest.update(bArr, i, i2);
        }
        return i2;
    }
}
