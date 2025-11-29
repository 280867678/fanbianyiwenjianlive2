package org.bouncycastle.crypto.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.SkippingCipher;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.modes.AEADBlockCipher;
import org.bouncycastle.crypto.modes.AEADCipher;
import org.bouncycastle.util.Arrays;

public class CipherInputStream extends FilterInputStream {
    private static final int INPUT_BUF_SIZE = 2048;
    private AEADBlockCipher aeadBlockCipher;
    private byte[] buf;
    private int bufOff;
    private BufferedBlockCipher bufferedBlockCipher;
    private boolean finalized;
    private byte[] inBuf;
    private byte[] markBuf;
    private int markBufOff;
    private long markPosition;
    private int maxBuf;
    private SkippingCipher skippingCipher;
    private StreamCipher streamCipher;

    public CipherInputStream(InputStream inputStream, BufferedBlockCipher bufferedBlockCipher) {
        this(inputStream, bufferedBlockCipher, 2048);
    }

    public CipherInputStream(InputStream inputStream, BufferedBlockCipher bufferedBlockCipher, int i) {
        super(inputStream);
        this.bufferedBlockCipher = bufferedBlockCipher;
        this.inBuf = new byte[i];
        this.skippingCipher = bufferedBlockCipher instanceof SkippingCipher ? (SkippingCipher) bufferedBlockCipher : null;
    }

    public CipherInputStream(InputStream inputStream, StreamCipher streamCipher) {
        this(inputStream, streamCipher, 2048);
    }

    public CipherInputStream(InputStream inputStream, StreamCipher streamCipher, int i) {
        super(inputStream);
        this.streamCipher = streamCipher;
        this.inBuf = new byte[i];
        this.skippingCipher = streamCipher instanceof SkippingCipher ? (SkippingCipher) streamCipher : null;
    }

    public CipherInputStream(InputStream inputStream, AEADBlockCipher aEADBlockCipher) {
        this(inputStream, aEADBlockCipher, 2048);
    }

    public CipherInputStream(InputStream inputStream, AEADBlockCipher aEADBlockCipher, int i) {
        super(inputStream);
        this.aeadBlockCipher = aEADBlockCipher;
        this.inBuf = new byte[i];
        this.skippingCipher = aEADBlockCipher instanceof SkippingCipher ? (SkippingCipher) aEADBlockCipher : null;
    }

    private void ensureCapacity(int i, boolean z) {
        BufferedBlockCipher bufferedBlockCipher;
        AEADCipher aEADCipher;
        if (z) {
            bufferedBlockCipher = this.bufferedBlockCipher;
            if (bufferedBlockCipher != null) {
                i = bufferedBlockCipher.getOutputSize(i);
            } else {
                aEADCipher = this.aeadBlockCipher;
                if (aEADCipher != null) {
                    i = aEADCipher.getOutputSize(i);
                }
            }
        } else {
            bufferedBlockCipher = this.bufferedBlockCipher;
            if (bufferedBlockCipher != null) {
                i = bufferedBlockCipher.getUpdateOutputSize(i);
            } else {
                aEADCipher = this.aeadBlockCipher;
                if (aEADCipher != null) {
                    i = aEADCipher.getUpdateOutputSize(i);
                }
            }
        }
        byte[] bArr = this.buf;
        if (bArr == null || bArr.length < i) {
            this.buf = new byte[i];
        }
    }

    private void finaliseCipher() throws IOException {
        try {
            int doFinal;
            this.finalized = true;
            ensureCapacity(0, true);
            if (this.bufferedBlockCipher != null) {
                doFinal = this.bufferedBlockCipher.doFinal(this.buf, 0);
            } else if (this.aeadBlockCipher != null) {
                doFinal = this.aeadBlockCipher.doFinal(this.buf, 0);
            } else {
                this.maxBuf = 0;
                return;
            }
            this.maxBuf = doFinal;
        } catch (Throwable e) {
            throw new InvalidCipherTextIOException("Error finalising cipher", e);
        } catch (Exception e2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error finalising cipher ");
            stringBuilder.append(e2);
            throw new IOException(stringBuilder.toString());
        }
    }

    private int nextChunk() throws IOException {
        if (this.finalized) {
            return -1;
        }
        this.bufOff = 0;
        this.maxBuf = 0;
        while (true) {
            int i = this.maxBuf;
            if (i != 0) {
                return i;
            }
            i = this.in.read(this.inBuf);
            if (i == -1) {
                break;
            }
            try {
                ensureCapacity(i, false);
                if (this.bufferedBlockCipher != null) {
                    i = this.bufferedBlockCipher.processBytes(this.inBuf, 0, i, this.buf, 0);
                } else if (this.aeadBlockCipher != null) {
                    i = this.aeadBlockCipher.processBytes(this.inBuf, 0, i, this.buf, 0);
                } else {
                    this.streamCipher.processBytes(this.inBuf, 0, i, this.buf, 0);
                }
                this.maxBuf = i;
            } catch (Throwable e) {
                throw new CipherIOException("Error processing stream ", e);
            }
        }
        finaliseCipher();
        int i2 = this.maxBuf;
        return i2 == 0 ? -1 : i2;
    }

    public int available() throws IOException {
        return this.maxBuf - this.bufOff;
    }

    public void close() throws IOException {
        try {
            this.in.close();
            this.bufOff = 0;
            this.maxBuf = 0;
            this.markBufOff = 0;
            this.markPosition = 0;
            byte[] bArr = this.markBuf;
            if (bArr != null) {
                Arrays.fill(bArr, (byte) 0);
                this.markBuf = null;
            }
            bArr = this.buf;
            if (bArr != null) {
                Arrays.fill(bArr, (byte) 0);
                this.buf = null;
            }
            Arrays.fill(this.inBuf, (byte) 0);
        } finally {
            if (!this.finalized) {
                finaliseCipher();
            }
        }
    }

    public void mark(int i) {
        this.in.mark(i);
        SkippingCipher skippingCipher = this.skippingCipher;
        if (skippingCipher != null) {
            this.markPosition = skippingCipher.getPosition();
        }
        Object obj = this.buf;
        if (obj != null) {
            this.markBuf = new byte[obj.length];
            System.arraycopy(obj, 0, this.markBuf, 0, obj.length);
        }
        this.markBufOff = this.bufOff;
    }

    public boolean markSupported() {
        return this.skippingCipher != null ? this.in.markSupported() : false;
    }

    public int read() throws IOException {
        if (this.bufOff >= this.maxBuf && nextChunk() < 0) {
            return -1;
        }
        byte[] bArr = this.buf;
        int i = this.bufOff;
        this.bufOff = i + 1;
        return bArr[i] & 255;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.bufOff >= this.maxBuf && nextChunk() < 0) {
            return -1;
        }
        i2 = Math.min(i2, available());
        System.arraycopy(this.buf, this.bufOff, bArr, i, i2);
        this.bufOff += i2;
        return i2;
    }

    public void reset() throws IOException {
        if (this.skippingCipher != null) {
            this.in.reset();
            this.skippingCipher.seekTo(this.markPosition);
            byte[] bArr = this.markBuf;
            if (bArr != null) {
                this.buf = bArr;
            }
            this.bufOff = this.markBufOff;
            return;
        }
        throw new IOException("cipher must implement SkippingCipher to be used with reset()");
    }

    public long skip(long j) throws IOException {
        if (j <= 0) {
            return 0;
        }
        if (this.skippingCipher != null) {
            long available = (long) available();
            if (j <= available) {
                this.bufOff = (int) (((long) this.bufOff) + j);
                return j;
            }
            this.bufOff = this.maxBuf;
            j = this.in.skip(j - available);
            if (j == this.skippingCipher.skip(j)) {
                return j + available;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to skip cipher ");
            stringBuilder.append(j);
            stringBuilder.append(" bytes.");
            throw new IOException(stringBuilder.toString());
        }
        int min = (int) Math.min(j, (long) available());
        this.bufOff += min;
        return (long) min;
    }
}
