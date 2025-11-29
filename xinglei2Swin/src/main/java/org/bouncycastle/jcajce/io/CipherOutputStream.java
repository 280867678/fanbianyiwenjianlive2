package org.bouncycastle.jcajce.io;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.Cipher;
import org.bouncycastle.crypto.io.InvalidCipherTextIOException;

public class CipherOutputStream extends FilterOutputStream {
    private final Cipher cipher;
    private final byte[] oneByte = new byte[1];

    public CipherOutputStream(OutputStream outputStream, Cipher cipher) {
        super(outputStream);
        this.cipher = cipher;
    }

    public void close() throws IOException {
        IOException iOException;
        IOException e;
        try {
            byte[] doFinal = this.cipher.doFinal();
            if (doFinal != null) {
                this.out.write(doFinal);
            }
            iOException = null;
        } catch (Throwable e2) {
            iOException = new InvalidCipherTextIOException("Error during cipher finalisation", e2);
        } catch (Exception e3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error closing stream: ");
            stringBuilder.append(e3);
            iOException = new IOException(stringBuilder.toString());
        }
        try {
            flush();
            this.out.close();
        } catch (IOException e4) {
            e = e4;
            if (iOException == null) {
            }
        }
        e = iOException;
        if (e != null) {
            throw e;
        }
    }

    public void flush() throws IOException {
        this.out.flush();
    }

    public void write(int i) throws IOException {
        byte[] bArr = this.oneByte;
        bArr[0] = (byte) i;
        write(bArr, 0, 1);
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        bArr = this.cipher.update(bArr, i, i2);
        if (bArr != null) {
            this.out.write(bArr);
        }
    }
}
