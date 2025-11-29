package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.common.QCloudProgressListener;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p054c.MediaType;
import p054c.RequestBody;
import p054c.p055a.Util;
import p462d.BufferedSink;
import p462d.Okio;
import p462d.Source;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class StreamingRequestBody extends RequestBody implements ProgressBody {
    private byte[] bytes;
    private String contentType;
    private CountingSink countingSink;
    private File file;
    private QCloudProgressListener progressListener;
    private InputStream stream;
    private long offset = 0;
    private long length = 0;

    @Override // com.tencent.qcloud.core.http.ProgressBody
    public void setProgressListener(QCloudProgressListener qCloudProgressListener) {
        this.progressListener = qCloudProgressListener;
    }

    private StreamingRequestBody() {
    }

    @Override // com.tencent.qcloud.core.http.ProgressBody
    public long getBytesTransferred() {
        CountingSink countingSink = this.countingSink;
        if (countingSink != null) {
            return countingSink.getTotalTransferred();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StreamingRequestBody file(File file, String str) {
        return file(file, str, 0L, Long.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StreamingRequestBody file(File file, String str, long j, long j2) {
        StreamingRequestBody streamingRequestBody = new StreamingRequestBody();
        streamingRequestBody.file = file;
        streamingRequestBody.contentType = str;
        long j3 = 0;
        if (j >= 0) {
            j3 = j;
        }
        streamingRequestBody.offset = j3;
        if (j2 < 1) {
            j2 = Long.MAX_VALUE;
        }
        streamingRequestBody.length = j2;
        return streamingRequestBody;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StreamingRequestBody bytes(byte[] bArr, String str, long j, long j2) {
        StreamingRequestBody streamingRequestBody = new StreamingRequestBody();
        streamingRequestBody.bytes = bArr;
        streamingRequestBody.contentType = str;
        long j3 = 0;
        if (j >= 0) {
            j3 = j;
        }
        streamingRequestBody.offset = j3;
        if (j2 < 1) {
            j2 = Long.MAX_VALUE;
        }
        streamingRequestBody.length = j2;
        return streamingRequestBody;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StreamingRequestBody steam(InputStream inputStream, File file, String str, long j, long j2) {
        StreamingRequestBody streamingRequestBody = new StreamingRequestBody();
        streamingRequestBody.stream = inputStream;
        streamingRequestBody.contentType = str;
        streamingRequestBody.file = file;
        long j3 = 0;
        if (j >= 0) {
            j3 = j;
        }
        streamingRequestBody.offset = j3;
        if (j2 < 1) {
            j2 = Long.MAX_VALUE;
        }
        streamingRequestBody.length = j2;
        return streamingRequestBody;
    }

    @Override // p054c.RequestBody
    public MediaType contentType() {
        String str = this.contentType;
        if (str != null) {
            return MediaType.m20969a(str);
        }
        return null;
    }

    @Override // p054c.RequestBody
    public long contentLength() throws IOException {
        InputStream inputStream = this.stream;
        if (inputStream != null) {
            return Math.min(inputStream.available() - this.offset, this.length);
        }
        File file = this.file;
        if (file != null) {
            return Math.min(file.length() - this.offset, this.length);
        }
        return Math.min(this.bytes.length - this.offset, this.length);
    }

    private InputStream getStream() throws IOException {
        Throwable th;
        FileOutputStream fileOutputStream;
        byte[] bArr = this.bytes;
        if (bArr != null) {
            return new ByteArrayInputStream(bArr);
        }
        if (this.stream == null) {
            return new FileInputStream(this.file);
        }
        try {
            fileOutputStream = new FileOutputStream(this.file);
            try {
                byte[] bArr2 = new byte[8192];
                while (true) {
                    int read = this.stream.read(bArr2);
                    if (read != -1) {
                        fileOutputStream.write(bArr2, 0, read);
                    } else {
                        fileOutputStream.flush();
                        FileInputStream fileInputStream = new FileInputStream(this.file);
                        Util.m21479a(fileOutputStream);
                        Util.m21479a(this.stream);
                        this.stream = null;
                        return fileInputStream;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                Util.m21479a(fileOutputStream);
                Util.m21479a(this.stream);
                this.stream = null;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    @Override // p054c.RequestBody
    public void writeTo(BufferedSink dVar) throws IOException {
        Throwable th;
        InputStream inputStream;
        Source sVar = null;
        try {
            inputStream = getStream();
            try {
                if (this.offset > 0) {
                    inputStream.skip(this.offset);
                }
                sVar = Okio.m257a(inputStream);
                long contentLength = contentLength();
                this.countingSink = new CountingSink(dVar, contentLength, this.progressListener);
                BufferedSink a = Okio.m260a(this.countingSink);
                a.mo245a(sVar, contentLength);
                a.flush();
                Util.m21479a(inputStream);
                Util.m21479a(sVar);
                Util.m21479a(this.countingSink);
            } catch (Throwable th2) {
                th = th2;
                Util.m21479a(inputStream);
                Util.m21479a(sVar);
                Util.m21479a(this.countingSink);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }
}
