package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudProgressListener;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.util.QCloudHttpUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import p054c.p055a.Util;
import p462d.Buffer;
import p462d.BufferedSink;
import p462d.Okio;

/* loaded from: classes.dex */
public class ResponseFileConverter<T> extends ResponseBodyConverter<T> implements ProgressBody {
    private CountingSink countingSink;
    private String filePath;
    private long offset;
    private QCloudProgressListener progressListener;

    public ResponseFileConverter(String str, long j) {
        this.filePath = str;
        this.offset = j;
    }

    @Override // com.tencent.qcloud.core.http.ProgressBody
    public void setProgressListener(QCloudProgressListener qCloudProgressListener) {
        this.progressListener = qCloudProgressListener;
    }

    @Override // com.tencent.qcloud.core.http.ResponseBodyConverter
    public T convert(HttpResponse<T> httpResponse) throws QCloudClientException, QCloudServiceException {
        long j;
        IOException e;
        BufferedSink dVar;
        HttpResponse.checkResponseSuccessful(httpResponse);
        long[] parseContentRange = QCloudHttpUtils.parseContentRange(httpResponse.header(HttpConstants.Header.CONTENT_RANGE));
        if (parseContentRange != null) {
            j = (parseContentRange[1] - parseContentRange[0]) + 1;
        } else {
            j = httpResponse.contentLength();
        }
        File file = new File(this.filePath);
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
            BufferedSink dVar2 = null;
            try {
                try {
                    if (this.offset <= 0) {
                        this.countingSink = new CountingSink(Okio.m251b(file), j, this.progressListener);
                        dVar = Okio.m260a(this.countingSink);
                        try {
                            dVar.mo245a(httpResponse.response.m21167g().mo21138d(), j);
                            dVar.flush();
                        } catch (IOException e2) {
                            e = e2;
                            throw new QCloudClientException("write local file error for " + e.toString(), e);
                        } catch (Throwable th) {
                            th = th;
                            dVar2 = dVar;
                            Util.m21479a(dVar2);
                            throw th;
                        }
                    } else {
                        writeRandomAccessFile(file, httpResponse.byteStream(), j);
                        dVar = null;
                    }
                    Util.m21479a(dVar);
                    return null;
                } catch (IOException e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            throw new QCloudClientException("local file directory can not create.");
        }
    }

    private void writeRandomAccessFile(File file, InputStream inputStream, long j) throws IOException, QCloudClientException {
        Throwable th;
        if (inputStream != null) {
            RandomAccessFile randomAccessFile = null;
            try {
                randomAccessFile = new RandomAccessFile(file, "rws");
                try {
                    randomAccessFile.seek(this.offset);
                    byte[] bArr = new byte[8192];
                    this.countingSink = new CountingSink(new Buffer(), j, this.progressListener);
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read != -1) {
                            randomAccessFile.write(bArr, 0, read);
                            this.countingSink.writeBytesInternal(read);
                        } else {
                            Util.m21479a(inputStream);
                            Util.m21479a(randomAccessFile);
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Util.m21479a(inputStream);
                    Util.m21479a(randomAccessFile);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            throw new QCloudClientException("response body stream is null");
        }
    }

    @Override // com.tencent.qcloud.core.http.ProgressBody
    public long getBytesTransferred() {
        CountingSink countingSink = this.countingSink;
        if (countingSink != null) {
            return countingSink.getTotalTransferred();
        }
        return 0L;
    }
}
