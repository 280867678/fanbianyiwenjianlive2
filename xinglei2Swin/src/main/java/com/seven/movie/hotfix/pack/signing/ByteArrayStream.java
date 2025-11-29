package com.seven.movie.hotfix.pack.signing;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public class ByteArrayStream extends ByteArrayOutputStream {
    public synchronized void readFrom(InputStream inputStream) {
        readFrom(inputStream, Integer.MAX_VALUE);
    }

    public synchronized void readFrom(InputStream inputStream, int i) {
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int read = inputStream.read(bArr, 0, Math.min(i, bArr.length));
                if (read <= 0) {
                    break;
                }
                write(bArr, 0, read);
                i -= read;
            } catch (InputStream inputStream2) {
                inputStream2.printStackTrace();
            }
        }
        return;
    }

    public ByteArrayInputStream getInputStream() {
        return new ByteArrayInputStream(this.buf, 0, this.count);
    }
}
