package org.apache.http.impl.client.cache;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import org.apache.http.HttpEntity;

/* loaded from: classes3.dex */
public class IOUtils {
    /* renamed from: a */
    public static void m1193a(HttpEntity httpEntity) throws IOException {
        InputStream content;
        if (httpEntity != null && httpEntity.isStreaming() && (content = httpEntity.getContent()) != null) {
            content.close();
        }
    }

    /* renamed from: b */
    public static void m1192b(InputStream inputStream, OutputStream outputStream) throws IOException {
        try {
            m1194a(inputStream, outputStream);
            inputStream.close();
            outputStream.close();
        } catch (IOException e) {
            m1196a(inputStream);
            m1196a(outputStream);
            throw e;
        }
    }

    /* renamed from: a */
    public static void m1194a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[2048];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m1196a(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: a */
    public static void m1195a(File file, File file2) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            FileChannel channel2 = randomAccessFile2.getChannel();
            try {
                channel.transferTo(0L, randomAccessFile.length(), channel2);
                channel.close();
                channel2.close();
                randomAccessFile.close();
                randomAccessFile2.close();
            } catch (IOException e) {
                m1196a(channel);
                m1196a(channel2);
                throw e;
            }
        } catch (IOException e2) {
            m1196a(randomAccessFile);
            m1196a(randomAccessFile2);
            throw e2;
        }
    }
}
