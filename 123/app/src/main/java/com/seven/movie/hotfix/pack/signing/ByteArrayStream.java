package com.seven.movie.hotfix.pack.signing;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes12.dex */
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
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public ByteArrayInputStream getInputStream() {
        return new ByteArrayInputStream(((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count);
    }
}
