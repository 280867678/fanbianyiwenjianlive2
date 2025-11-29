package com.amazonaws.util;

import com.amazonaws.logging.LogFactory;
import e.a.o.c;
import e.a.w.m;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public enum IOUtils {
    ;
    
    public static final int BUFFER_SIZE = 4096;
    public static final c logger = LogFactory.a(IOUtils.class);

    public static void closeQuietly(Closeable closeable, c cVar) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e2) {
                if (logger.a()) {
                    logger.a("Ignore failure in closing the Closeable", e2);
                }
            }
        }
    }

    public static long copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read <= -1) {
                return j;
            }
            outputStream.write(bArr, 0, read);
            j += read;
        }
    }

    public static void release(Closeable closeable, c cVar) {
        closeQuietly(closeable, cVar);
    }

    public static byte[] toByteArray(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    public static String toString(InputStream inputStream) throws IOException {
        return new String(toByteArray(inputStream), m.f7853a);
    }
}
