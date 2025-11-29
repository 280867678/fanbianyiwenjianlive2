package com.tencent.qcloud.core.http;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.tencent.qcloud.core.common.QCloudDigistListener;
import com.tencent.qcloud.core.common.QCloudProgressListener;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import p067e.p452u.p462c.p463a.p464a.CountingSink;

/* loaded from: classes2.dex */
public class MultipartStreamRequestBody extends RequestBody implements ProgressBody, QCloudDigistListener, ReactiveBody {
    public Map<String, String> bodyParameters = new LinkedHashMap();
    public String fileName;
    public MultipartBody multipartBody;
    public String name;
    public StreamingRequestBody streamingRequestBody;

    /* renamed from: com.tencent.qcloud.core.http.MultipartStreamRequestBody$a */
    /* loaded from: classes2.dex */
    public static class C3438a extends StreamingRequestBody {
        public static StreamingRequestBody bytes(byte[] bArr, String str, long j, long j2) {
            C3438a aVar = new C3438a();
            aVar.bytes = bArr;
            aVar.contentType = str;
            long j3 = 0;
            if (j >= 0) {
                j3 = j;
            }
            aVar.offset = j3;
            aVar.requiredLength = j2;
            return aVar;
        }

        public static StreamingRequestBody file(File file, String str, long j, long j2) {
            C3438a aVar = new C3438a();
            aVar.file = file;
            aVar.contentType = str;
            long j3 = 0;
            if (j >= 0) {
                j3 = j;
            }
            aVar.offset = j3;
            aVar.requiredLength = j2;
            return aVar;
        }

        public static StreamingRequestBody steam(InputStream inputStream, File file, String str, long j, long j2) {
            C3438a aVar = new C3438a();
            aVar.stream = inputStream;
            aVar.contentType = str;
            aVar.file = file;
            long j3 = 0;
            if (j >= 0) {
                j3 = j;
            }
            aVar.offset = j3;
            aVar.requiredLength = j2;
            return aVar;
        }

        @Override // com.tencent.qcloud.core.http.StreamingRequestBody, okhttp3.RequestBody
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
                        throw th;
                    }
                }
                if (inputStream != null) {
                    Util.closeQuietly(inputStream);
                }
                if (bufferedSource != null) {
                    Util.closeQuietly(bufferedSource);
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
        }
    }

    public void addMd5() throws IOException {
        try {
            this.bodyParameters.put(HttpConstants.Header.CONTENT_MD5, onGetMd5());
        } catch (IOException e) {
            throw e;
        }
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return this.multipartBody.contentLength();
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.multipartBody.contentType();
    }

    @Override // com.tencent.qcloud.core.http.ReactiveBody
    public <T> void end(HttpResult<T> httpResult) throws IOException {
    }

    @Override // com.tencent.qcloud.core.http.ProgressBody
    public long getBytesTransferred() {
        StreamingRequestBody streamingRequestBody = this.streamingRequestBody;
        if (streamingRequestBody != null) {
            return streamingRequestBody.getBytesTransferred();
        }
        return 0L;
    }

    @Override // com.tencent.qcloud.core.common.QCloudDigistListener
    public String onGetMd5() throws IOException {
        StreamingRequestBody streamingRequestBody = this.streamingRequestBody;
        if (streamingRequestBody == null) {
            return null;
        }
        String onGetMd5 = streamingRequestBody.onGetMd5();
        this.bodyParameters.put(HttpConstants.Header.CONTENT_MD5, onGetMd5);
        return onGetMd5;
    }

    @Override // com.tencent.qcloud.core.http.ReactiveBody
    public void prepare() {
        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MediaType.parse(HttpConstants.ContentType.MULTIPART_FORM_DATA));
        for (Map.Entry<String, String> entry : this.bodyParameters.entrySet()) {
            builder.addFormDataPart(entry.getKey(), entry.getValue());
        }
        builder.addFormDataPart(this.name, this.fileName, this.streamingRequestBody);
        this.multipartBody = builder.build();
    }

    public void setBodyParameters(Map<String, String> map) {
        if (map != null) {
            this.bodyParameters.putAll(map);
        }
    }

    public void setContent(String str, String str2, String str3, File file, long j, long j2) {
        if (str2 != null) {
            this.name = str2;
        }
        this.fileName = str3;
        if (TextUtils.isEmpty(str)) {
            str = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(file.getPath()));
        }
        this.streamingRequestBody = C3438a.file(file, str, j, j2);
    }

    @Override // com.tencent.qcloud.core.http.ProgressBody
    public void setProgressListener(QCloudProgressListener qCloudProgressListener) {
        StreamingRequestBody streamingRequestBody = this.streamingRequestBody;
        if (streamingRequestBody != null) {
            streamingRequestBody.setProgressListener(qCloudProgressListener);
        }
    }

    public void setSign(String str) {
        if (str != null) {
            this.bodyParameters.put("Signature", str);
        }
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink) throws IOException {
        try {
            this.multipartBody.writeTo(bufferedSink);
        } finally {
            CountingSink aVar = this.streamingRequestBody.countingSink;
            if (aVar != null) {
                Util.closeQuietly(aVar);
            }
        }
    }

    public void setContent(String str, String str2, String str3, byte[] bArr, long j, long j2) {
        if (str2 != null) {
            this.name = str2;
        }
        this.fileName = str3;
        this.streamingRequestBody = C3438a.bytes(bArr, str, j, j2);
    }

    public void setContent(String str, String str2, String str3, File file, InputStream inputStream, long j, long j2) throws IOException {
        if (str2 != null) {
            this.name = str2;
        }
        this.fileName = str3;
        this.streamingRequestBody = C3438a.steam(inputStream, file, str, j, j2);
    }
}
