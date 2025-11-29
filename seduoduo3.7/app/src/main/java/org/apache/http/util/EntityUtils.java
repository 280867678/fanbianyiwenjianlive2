package org.apache.http.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import org.apache.http.HttpEntity;
import org.apache.http.ParseException;
import org.apache.http.entity.ContentType;
import org.apache.http.protocol.HTTP;

/* loaded from: classes3.dex */
public final class EntityUtils {
    /* renamed from: a */
    public static void m438a(HttpEntity httpEntity) throws IOException {
        InputStream content;
        if (httpEntity != null && httpEntity.isStreaming() && (content = httpEntity.getContent()) != null) {
            content.close();
        }
    }

    /* renamed from: b */
    public static byte[] m436b(HttpEntity httpEntity) throws IOException {
        Args.m475a(httpEntity, "Entity");
        InputStream content = httpEntity.getContent();
        if (content == null) {
            return null;
        }
        try {
            Args.m473a(httpEntity.getContentLength() <= 2147483647L, "HTTP entity too large to be buffered in memory");
            int contentLength = (int) httpEntity.getContentLength();
            if (contentLength < 0) {
                contentLength = 4096;
            }
            ByteArrayBuffer byteArrayBuffer = new ByteArrayBuffer(contentLength);
            byte[] bArr = new byte[4096];
            while (true) {
                int read = content.read(bArr);
                if (read == -1) {
                    return byteArrayBuffer.m454g();
                }
                byteArrayBuffer.m463a(bArr, 0, read);
            }
        } finally {
            content.close();
        }
    }

    /* renamed from: c */
    public static String m435c(HttpEntity httpEntity) throws IOException, ParseException {
        Args.m475a(httpEntity, "Entity");
        return m437a(httpEntity, ContentType.m1736a(httpEntity));
    }

    /* renamed from: a */
    public static String m437a(HttpEntity httpEntity, ContentType contentType) throws IOException {
        InputStream content = httpEntity.getContent();
        Charset charset = null;
        if (content == null) {
            return null;
        }
        try {
            Args.m473a(httpEntity.getContentLength() <= 2147483647L, "HTTP entity too large to be buffered in memory");
            int contentLength = (int) httpEntity.getContentLength();
            if (contentLength < 0) {
                contentLength = 4096;
            }
            if (contentType != null) {
                Charset b = contentType.m1734b();
                if (b == null) {
                    ContentType b2 = ContentType.m1733b(contentType.m1731c());
                    if (b2 != null) {
                        charset = b2.m1734b();
                    }
                } else {
                    charset = b;
                }
            }
            if (charset == null) {
                charset = HTTP.f44174a;
            }
            InputStreamReader inputStreamReader = new InputStreamReader(content, charset);
            CharArrayBuffer charArrayBuffer = new CharArrayBuffer(contentLength);
            char[] cArr = new char[1024];
            while (true) {
                int read = inputStreamReader.read(cArr);
                if (read == -1) {
                    return charArrayBuffer.toString();
                }
                charArrayBuffer.m446a(cArr, 0, read);
            }
        } finally {
            content.close();
        }
    }
}
