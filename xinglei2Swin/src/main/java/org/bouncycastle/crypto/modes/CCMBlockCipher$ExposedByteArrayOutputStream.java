package org.bouncycastle.crypto.modes;

import java.io.ByteArrayOutputStream;

class CCMBlockCipher$ExposedByteArrayOutputStream extends ByteArrayOutputStream {
    final /* synthetic */ CCMBlockCipher this$0;

    public CCMBlockCipher$ExposedByteArrayOutputStream(CCMBlockCipher cCMBlockCipher) {
        this.this$0 = cCMBlockCipher;
    }

    public byte[] getBuffer() {
        return this.buf;
    }
}
