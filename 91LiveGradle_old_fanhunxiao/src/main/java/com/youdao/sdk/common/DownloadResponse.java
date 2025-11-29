package com.youdao.sdk.common;

import com.youdao.sdk.common.util.Streams;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import org.apache.http.HttpResponse;

public class DownloadResponse {
    private byte[] mBytes = new byte[0];

    public DownloadResponse(HttpResponse httpResponse) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpResponse.getEntity().getContent());
            try {
                Streams.copyContent(bufferedInputStream2, byteArrayOutputStream);
                this.mBytes = byteArrayOutputStream.toByteArray();
                Streams.closeStream(bufferedInputStream2);
                Streams.closeStream(byteArrayOutputStream);
                if (httpResponse.getStatusLine() != null) {
                    httpResponse.getStatusLine().getStatusCode();
                }
                int length = this.mBytes.length;
                httpResponse.getAllHeaders();
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                Streams.closeStream(bufferedInputStream);
                Streams.closeStream(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            Streams.closeStream(bufferedInputStream);
            Streams.closeStream(byteArrayOutputStream);
            throw th;
        }
    }

    public byte[] getByteArray() {
        return this.mBytes;
    }
}
