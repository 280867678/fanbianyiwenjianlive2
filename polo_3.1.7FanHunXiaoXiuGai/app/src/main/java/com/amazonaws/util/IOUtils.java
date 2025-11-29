package com.amazonaws.util;

import com.amazonaws.logging.LogFactory;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p067e.p068a.p075o.Log;
import p067e.p068a.p097w.StringUtils;

/* loaded from: classes.dex */
public enum IOUtils {
    ;
    
    public static final int BUFFER_SIZE = 4096;
    public static final Log logger = LogFactory.m21444a(IOUtils.class);

    public static void closeQuietly(Closeable closeable, Log cVar) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                if (logger.mo10793a()) {
                    logger.mo10791a("Ignore failure in closing the Closeable", e);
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

    public static void release(Closeable closeable, Log cVar) {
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
        return new String(toByteArray(inputStream), StringUtils.f12095a);
    }
}
