package com.slzhibo.library.utils;

import android.database.Cursor;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringWriter;

public class IOUtils {
    static final int DEFAULT_BUFFER_SIZE = 8192;

    private IOUtils() {
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Closeable closeable2) {
                closeable2.printStackTrace();
            }
        }
    }

    public static void closeQuietly(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Cursor cursor2) {
                cursor2.printStackTrace();
            }
        }
    }

    public static void copyStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        copyStream(inputStream, outputStream, 8192);
    }

    public static void copyStream(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        i = new byte[i];
        while (true) {
            int read = inputStream.read(i);
            if (read != -1) {
                outputStream.write(i, 0, read);
            } else {
                outputStream.flush();
                return;
            }
        }
    }

    public static byte[] toByteArray(InputStream inputStream) throws Exception {
        Throwable th;
        if (inputStream == null) {
            return null;
        }
        Closeable byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (-1 != read) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        bArr = byteArrayOutputStream.toByteArray();
                        closeQuietly((Closeable) inputStream);
                        closeQuietly(byteArrayOutputStream);
                        return bArr;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                closeQuietly((Closeable) inputStream);
                closeQuietly(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            Throwable th4 = th3;
            byteArrayOutputStream = null;
            th = th4;
            closeQuietly((Closeable) inputStream);
            closeQuietly(byteArrayOutputStream);
            throw th;
        }
    }

    public static String toString(InputStream inputStream) {
        Closeable closeable = null;
        Closeable inputStreamReader;
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            inputStreamReader = new InputStreamReader(inputStream);
            while (true) {
                try {
                    inputStream = inputStreamReader.read(cArr);
                    if (inputStream != -1) {
                        stringWriter.write(cArr, 0, inputStream);
                    } else {
                        inputStream = stringWriter.toString();
                        closeQuietly(inputStreamReader);
                        return inputStream;
                    }
                } catch (IOException e) {
                    inputStream = e;
                }
            }
        } catch (IOException e2) {
            inputStream = e2;
            inputStreamReader = null;
            try {
                inputStream.printStackTrace();
                closeQuietly(inputStreamReader);
                return null;
            } catch (Throwable th) {
                inputStream = th;
                closeable = inputStreamReader;
                closeQuietly(closeable);
                throw inputStream;
            }
        } catch (Throwable th2) {
            inputStream = th2;
            closeQuietly(closeable);
            throw inputStream;
        }
    }
}
