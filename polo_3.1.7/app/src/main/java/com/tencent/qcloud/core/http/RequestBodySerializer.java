package com.tencent.qcloud.core.http;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.ByteString;

/* loaded from: classes2.dex */
public abstract class RequestBodySerializer {

    /* loaded from: classes2.dex */
    public static final class a extends RequestBodySerializer {

        /* renamed from: a  reason: collision with root package name */
        public final RequestBody f6367a;

        public a(RequestBody requestBody) {
            this.f6367a = requestBody;
        }

        @Override // com.tencent.qcloud.core.http.RequestBodySerializer
        public RequestBody body() {
            return this.f6367a;
        }
    }

    public static RequestBodySerializer bytes(String str, byte[] bArr) {
        return bytes(str, bArr, 0L, -1L);
    }

    public static RequestBodySerializer file(String str, File file) {
        return file(str, file, 0L, -1L);
    }

    public static RequestBodySerializer multiPart(MultipartStreamRequestBody multipartStreamRequestBody) {
        return new a(multipartStreamRequestBody);
    }

    public static MediaType parseType(String str) {
        if (str != null) {
            return MediaType.parse(str);
        }
        return null;
    }

    public static RequestBodySerializer stream(String str, File file, InputStream inputStream) {
        return stream(str, file, inputStream, 0L, -1L);
    }

    public static RequestBodySerializer string(String str, String str2) {
        return new a(RequestBody.create(parseType(str), str2));
    }

    public static RequestBodySerializer uri(String str, Uri uri, Context context) {
        return uri(str, uri, context, 0L, -1L);
    }

    public static RequestBodySerializer url(String str, URL url) {
        return url(str, url, 0L, -1L);
    }

    public static RequestBodySerializer wrap(RequestBody requestBody) {
        return new a(requestBody);
    }

    public abstract RequestBody body();

    public static RequestBodySerializer bytes(String str, byte[] bArr, long j, long j2) {
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        long length = bArr.length - j;
        if (i2 >= 0) {
            length = Math.min(j2, length);
        }
        if (length < 204800) {
            return new a(RequestBody.create(parseType(str), bArr));
        }
        return new a(StreamingRequestBody.bytes(bArr, str, j, j2));
    }

    public static RequestBodySerializer file(String str, File file, long j, long j2) {
        if (TextUtils.isEmpty(str)) {
            str = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(file.getPath()));
        }
        return new a(StreamingRequestBody.file(file, str, j, j2));
    }

    public static RequestBodySerializer stream(String str, File file, InputStream inputStream, long j, long j2) {
        return new a(StreamingRequestBody.steam(inputStream, file, str, j, j2));
    }

    public static RequestBodySerializer string(String str, ByteString byteString) {
        return new a(RequestBody.create(parseType(str), byteString));
    }

    public static RequestBodySerializer uri(String str, Uri uri, Context context, long j, long j2) {
        ContentResolver contentResolver = context.getContentResolver();
        if (TextUtils.isEmpty(str)) {
            str = contentResolver.getType(uri);
        }
        return new a(StreamingRequestBody.uri(uri, contentResolver, str, j, j2));
    }

    public static RequestBodySerializer url(String str, URL url, long j, long j2) {
        if (TextUtils.isEmpty(str)) {
            str = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(url.toString()));
        }
        return new a(StreamingRequestBody.url(url, str, j, j2));
    }
}
