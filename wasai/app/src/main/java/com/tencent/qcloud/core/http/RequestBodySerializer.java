package com.tencent.qcloud.core.http;

import android.content.Context;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import p054c.MediaType;
import p054c.MultipartBody;
import p054c.RequestBody;
import p462d.ByteString;

/* loaded from: classes.dex */
public abstract class RequestBodySerializer {
    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract RequestBody body();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class BaseRequestBodyWrapper extends RequestBodySerializer {
        private final RequestBody body;

        public BaseRequestBodyWrapper(RequestBody abVar) {
            this.body = abVar;
        }

        @Override // com.tencent.qcloud.core.http.RequestBodySerializer
        RequestBody body() {
            return this.body;
        }
    }

    public static RequestBodySerializer string(String str, String str2) {
        return new BaseRequestBodyWrapper(RequestBody.create(MediaType.m20969a(str), str2));
    }

    public static RequestBodySerializer string(String str, ByteString fVar) {
        return new BaseRequestBodyWrapper(RequestBody.create(MediaType.m20969a(str), fVar));
    }

    public static RequestBodySerializer bytes(String str, byte[] bArr) {
        return bytes(str, bArr, 0L, -1L);
    }

    public static RequestBodySerializer bytes(String str, byte[] bArr, long j, long j2) {
        return new BaseRequestBodyWrapper(StreamingRequestBody.bytes(bArr, str, j, j2));
    }

    public static RequestBodySerializer file(String str, File file) {
        return file(str, file, 0L, -1L);
    }

    public static RequestBodySerializer file(String str, File file, long j, long j2) {
        return new BaseRequestBodyWrapper(StreamingRequestBody.file(file, str, j, j2));
    }

    public static RequestBodySerializer stream(String str, Context context, InputStream inputStream) {
        return stream(str, context, inputStream, 0L, -1L);
    }

    public static RequestBodySerializer stream(String str, Context context, InputStream inputStream, long j, long j2) {
        return stream(str, new File(context.getExternalCacheDir(), "inputStream_tmp"), inputStream, j, j2);
    }

    public static RequestBodySerializer stream(String str, File file, InputStream inputStream) {
        return stream(str, file, inputStream, 0L, -1L);
    }

    public static RequestBodySerializer stream(String str, File file, InputStream inputStream, long j, long j2) {
        return new BaseRequestBodyWrapper(StreamingRequestBody.steam(inputStream, file, str, j, j2));
    }

    public static RequestBodySerializer multipart(Map<String, String> map, Map<String, String> map2) {
        MultipartBody.C0896a aVar = new MultipartBody.C0896a();
        aVar.m20962a(MediaType.m20969a(HttpConstants.ContentType.MULTIPART_FORM_DATA));
        for (Map.Entry<String, String> entry : map.entrySet()) {
            aVar.m20960a(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            File file = new File(entry2.getKey());
            aVar.m20959a(entry2.getValue(), file.getName(), StreamingRequestBody.file(file, MimeType.getTypeByFileName(file.getName())));
        }
        return new BaseRequestBodyWrapper(aVar.m20964a());
    }
}
