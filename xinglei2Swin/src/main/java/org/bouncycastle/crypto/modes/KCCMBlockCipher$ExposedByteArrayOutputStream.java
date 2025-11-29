package org.bouncycastle.crypto.modes;

import java.io.ByteArrayOutputStream;

class KCCMBlockCipher$ExposedByteArrayOutputStream extends ByteArrayOutputStream {
    final /* synthetic */ KCCMBlockCipher this$0;

    public KCCMBlockCipher$ExposedByteArrayOutputStream(KCCMBlockCipher kCCMBlockCipher) {
        this.this$0 = kCCMBlockCipher;
    }

    public byte[] getBuffer() {
        return this.buf;
    }
}
