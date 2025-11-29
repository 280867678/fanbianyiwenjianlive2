package org.bouncycastle.crypto.modes;

import java.io.ByteArrayOutputStream;

class KGCMBlockCipher$ExposedByteArrayOutputStream extends ByteArrayOutputStream {
    final /* synthetic */ KGCMBlockCipher this$0;

    public KGCMBlockCipher$ExposedByteArrayOutputStream(KGCMBlockCipher kGCMBlockCipher) {
        this.this$0 = kGCMBlockCipher;
    }

    public byte[] getBuffer() {
        return this.buf;
    }
}
