package com.tencent.qcloud.core.http;

import android.content.ContentResolver;
import android.net.Uri;
import android.support.p004v7.widget.RecyclerView;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.qcloud.core.common.QCloudDigistListener;
import com.tencent.qcloud.core.common.QCloudProgressListener;
import com.tencent.qcloud.core.util.Base64Utils;
import com.tencent.qcloud.core.util.QCloudUtils;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import p067e.p452u.p462c.p463a.p464a.CountingSink;

/* loaded from: classes2.dex */
public class StreamingRequestBody extends RequestBody implements ProgressBody, QCloudDigistListener {
    public byte[] bytes;
    public ContentResolver contentResolver;
    public String contentType;
    public CountingSink countingSink;
    public File file;
    public QCloudProgressListener progressListener;
    public InputStream stream;
    public Uri uri;
    public URL url;
    public long offset = 0;
    public long requiredLength = -1;
    public long contentRawLength = -1;

    public static StreamingRequestBody bytes(byte[] bArr, String str, long j, long j2) {
        StreamingRequestBody streamingRequestBody = new StreamingRequestBody();
        streamingRequestBody.bytes = bArr;
        streamingRequestBody.contentType = str;
        long j3 = 0;
        if (j >= 0) {
            j3 = j;
        }
        streamingRequestBody.offset = j3;
        streamingRequestBody.requiredLength = j2;
        return streamingRequestBody;
    }

    public static StreamingRequestBody file(File file, String str) {
        return file(file, str, 0L, RecyclerView.FOREVER_NS);
    }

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
        streamingRequestBody.requiredLength = j2;
        return streamingRequestBody;
    }

    public static StreamingRequestBody uri(Uri uri, ContentResolver contentResolver, String str, long j, long j2) {
        StreamingRequestBody streamingRequestBody = new StreamingRequestBody();
        streamingRequestBody.uri = uri;
        streamingRequestBody.contentResolver = contentResolver;
        streamingRequestBody.contentType = str;
        long j3 = 0;
        if (j >= 0) {
            j3 = j;
        }
        streamingRequestBody.offset = j3;
        streamingRequestBody.requiredLength = j2;
        return streamingRequestBody;
    }

    public static StreamingRequestBody url(URL url, String str, long j, long j2) {
        StreamingRequestBody streamingRequestBody = new StreamingRequestBody();
        streamingRequestBody.url = url;
        streamingRequestBody.contentType = str;
        long j3 = 0;
        if (j >= 0) {
            j3 = j;
        }
        streamingRequestBody.offset = j3;
        streamingRequestBody.requiredLength = j2;
        return streamingRequestBody;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        long contentRawLength = getContentRawLength();
        if (contentRawLength <= 0) {
            return Math.max(this.requiredLength, -1L);
        }
        long j = this.requiredLength;
        if (j <= 0) {
            return Math.max(contentRawLength - this.offset, -1L);
        }
        return Math.min(contentRawLength - this.offset, j);
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        String str = this.contentType;
        if (str != null) {
            return MediaType.parse(str);
        }
        return null;
    }

    @Override // com.tencent.qcloud.core.http.ProgressBody
    public long getBytesTransferred() {
        CountingSink aVar = this.countingSink;
        if (aVar != null) {
            return aVar.m946a();
        }
        return 0L;
    }

    public long getContentRawLength() throws IOException {
        if (this.contentRawLength < 0) {
            InputStream inputStream = this.stream;
            if (inputStream != null) {
                this.contentRawLength = inputStream.available();
            } else {
                File file = this.file;
                if (file != null) {
                    this.contentRawLength = file.length();
                } else {
                    byte[] bArr = this.bytes;
                    if (bArr != null) {
                        this.contentRawLength = bArr.length;
                    } else {
                        Uri uri = this.uri;
                        if (uri != null) {
                            this.contentRawLength = QCloudUtils.getUriContentLength(uri, this.contentResolver);
                        }
                    }
                }
            }
        }
        return this.contentRawLength;
    }

    public QCloudProgressListener getProgressListener() {
        return this.progressListener;
    }

    /* JADX WARN: Finally extract failed */
    public InputStream getStream() throws IOException {
        byte[] bArr = this.bytes;
        InputStream inputStream = null;
        if (bArr != null) {
            inputStream = new ByteArrayInputStream(bArr);
        } else {
            InputStream inputStream2 = this.stream;
            if (inputStream2 != null) {
                try {
                    saveInputStreamToTmpFile(inputStream2, this.file);
                    InputStream inputStream3 = this.stream;
                    if (inputStream3 != null) {
                        Util.closeQuietly(inputStream3);
                    }
                    this.stream = null;
                    this.offset = 0L;
                    inputStream = new FileInputStream(this.file);
                } catch (Throwable th) {
                    InputStream inputStream4 = this.stream;
                    if (inputStream4 != null) {
                        Util.closeQuietly(inputStream4);
                    }
                    this.stream = null;
                    this.offset = 0L;
                    throw th;
                }
            } else {
                File file = this.file;
                if (file != null) {
                    inputStream = new FileInputStream(file);
                } else {
                    URL url = this.url;
                    if (url != null) {
                        inputStream = url.openStream();
                    } else {
                        Uri uri = this.uri;
                        if (uri != null) {
                            inputStream = this.contentResolver.openInputStream(uri);
                        }
                    }
                }
            }
        }
        if (inputStream != null) {
            long j = this.offset;
            if (j > 0) {
                inputStream.skip(j);
            }
        }
        return inputStream;
    }

    public boolean isLargeData() {
        return (this.file == null && this.stream == null) ? false : true;
    }

    @Override // com.tencent.qcloud.core.common.QCloudDigistListener
    public String onGetMd5() throws IOException {
        Closeable closeable = null;
        try {
            try {
                MessageDigest instance = MessageDigest.getInstance(LitePalSupport.MD5);
                if (this.bytes != null) {
                    instance.update(this.bytes, (int) this.offset, (int) contentLength());
                    return Base64Utils.encode(instance.digest());
                }
                closeable = getStream();
                byte[] bArr = new byte[8192];
                long contentLength = contentLength();
                while (contentLength > 0) {
                    int read = closeable.read(bArr, 0, ((long) bArr.length) > contentLength ? (int) contentLength : bArr.length);
                    if (read == -1) {
                        break;
                    }
                    instance.update(bArr, 0, read);
                    contentLength -= read;
                }
                return Base64Utils.encode(instance.digest());
            } catch (IOException e) {
                throw e;
            } catch (NoSuchAlgorithmException e2) {
                throw new IOException("unSupport Md5 algorithm", e2);
            }
        } finally {
            if (closeable != null) {
                Util.closeQuietly(closeable);
            }
        }
    }

    public void saveInputStreamToTmpFile(InputStream inputStream, File file) throws IOException {
        Throwable th;
        FileOutputStream fileOutputStream;
        int read;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[8192];
                long contentLength = contentLength();
                long j = 0;
                if (contentLength < 0) {
                    contentLength = RecyclerView.FOREVER_NS;
                }
                if (this.offset > 0) {
                    inputStream.skip(this.offset);
                }
                while (j < contentLength && (read = inputStream.read(bArr)) != -1) {
                    long j2 = read;
                    fileOutputStream.write(bArr, 0, (int) Math.min(j2, contentLength - j));
                    j += j2;
                }
                fileOutputStream.flush();
                Util.closeQuietly(fileOutputStream);
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream != null) {
                    Util.closeQuietly(fileOutputStream);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    @Override // com.tencent.qcloud.core.http.ProgressBody
    public void setProgressListener(QCloudProgressListener qCloudProgressListener) {
        this.progressListener = qCloudProgressListener;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink) throws IOException {
        Throwable th;
        InputStream inputStream;
        BufferedSource bufferedSource = null;
        try {
            inputStream = getStream();
            if (inputStream != null) {
                try {
                    bufferedSource = Okio.buffer(Okio.source(inputStream));
                    long contentLength = contentLength();
                    this.countingSink = new CountingSink(bufferedSink, contentLength, this.progressListener);
                    BufferedSink buffer = Okio.buffer(this.countingSink);
                    if (contentLength > 0) {
                        buffer.write(bufferedSource, contentLength);
                    } else {
                        buffer.writeAll(bufferedSource);
                    }
                    buffer.flush();
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream != null) {
                        Util.closeQuietly(inputStream);
                    }
                    if (bufferedSource != null) {
                        Util.closeQuietly(bufferedSource);
                    }
                    CountingSink aVar = this.countingSink;
                    if (aVar != null) {
                        Util.closeQuietly(aVar);
                    }
                    throw th;
                }
            }
            if (inputStream != null) {
                Util.closeQuietly(inputStream);
            }
            if (bufferedSource != null) {
                Util.closeQuietly(bufferedSource);
            }
            CountingSink aVar2 = this.countingSink;
            if (aVar2 != null) {
                Util.closeQuietly(aVar2);
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }

    public static StreamingRequestBody file(File file, String str, long j, long j2) {
        StreamingRequestBody streamingRequestBody = new StreamingRequestBody();
        streamingRequestBody.file = file;
        streamingRequestBody.contentType = str;
        long j3 = 0;
        if (j >= 0) {
            j3 = j;
        }
        streamingRequestBody.offset = j3;
        streamingRequestBody.requiredLength = j2;
        return streamingRequestBody;
    }
}
