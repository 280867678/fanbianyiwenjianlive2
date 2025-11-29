package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudProgressListener;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.util.QCloudHttpUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import okhttp3.internal.Util;
import okio.Buffer;
import p067e.p452u.p462c.p463a.p464a.CountingSink;

/* loaded from: classes2.dex */
public class ResponseFileConverter<T> extends ResponseBodyConverter<T> implements ProgressBody {
    public CountingSink countingSink;
    public String filePath;
    public boolean isQuic = false;
    public long offset;
    public QCloudProgressListener progressListener;

    public ResponseFileConverter(String str, long j) {
        this.filePath = str;
        this.offset = j;
    }

    private void writeRandomAccessFile(File file, InputStream inputStream, long j) throws IOException, QCloudClientException {
        Throwable th;
        if (inputStream != null) {
            RandomAccessFile randomAccessFile = null;
            try {
                randomAccessFile = new RandomAccessFile(file, "rws");
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (this.offset > 0) {
                    randomAccessFile.seek(this.offset);
                }
                byte[] bArr = new byte[8192];
                this.countingSink = new CountingSink(new Buffer(), j, this.progressListener);
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read != -1) {
                        randomAccessFile.write(bArr, 0, read);
                        this.countingSink.m945a(read);
                    } else {
                        Util.closeQuietly(randomAccessFile);
                        return;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (randomAccessFile != null) {
                    Util.closeQuietly(randomAccessFile);
                }
                throw th;
            }
        } else {
            throw new QCloudClientException(new IOException("response body stream is null"));
        }
    }

    @Override // com.tencent.qcloud.core.http.ResponseBodyConverter
    public T convert(HttpResponse<T> httpResponse) throws QCloudClientException, QCloudServiceException {
        long j;
        if (this.isQuic) {
            return null;
        }
        HttpResponse.checkResponseSuccessful(httpResponse);
        long[] parseContentRange = QCloudHttpUtils.parseContentRange(httpResponse.header("Content-Range"));
        if (parseContentRange != null) {
            j = (parseContentRange[1] - parseContentRange[0]) + 1;
        } else {
            j = httpResponse.contentLength();
        }
        File file = new File(this.filePath);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new QCloudClientException(new IOException("local file directory can not create."));
        } else if (httpResponse.response.body() != null) {
            try {
                writeRandomAccessFile(file, httpResponse.byteStream(), j);
                return null;
            } catch (IOException e) {
                e.printStackTrace();
                throw new QCloudClientException("write local file error for " + e.toString(), e);
            }
        } else {
            throw new QCloudServiceException("response body is empty !");
        }
    }

    public void enableQuic(boolean z) {
        this.isQuic = z;
    }

    @Override // com.tencent.qcloud.core.http.ProgressBody
    public long getBytesTransferred() {
        CountingSink aVar = this.countingSink;
        if (aVar != null) {
            return aVar.m946a();
        }
        return 0L;
    }

    public OutputStream getOutputStream() throws QCloudClientException {
        File file = new File(this.filePath);
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e) {
                throw new QCloudClientException(e);
            }
        } else {
            throw new QCloudClientException(new IOException("local file directory can not create."));
        }
    }

    public QCloudProgressListener getProgressListener() {
        return this.progressListener;
    }

    @Override // com.tencent.qcloud.core.http.ProgressBody
    public void setProgressListener(QCloudProgressListener qCloudProgressListener) {
        this.progressListener = qCloudProgressListener;
    }
}
