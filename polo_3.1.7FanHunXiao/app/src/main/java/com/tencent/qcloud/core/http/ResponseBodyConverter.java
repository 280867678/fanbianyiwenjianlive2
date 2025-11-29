package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudServiceException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public abstract class ResponseBodyConverter<T> {

    /* renamed from: com.tencent.qcloud.core.http.ResponseBodyConverter$b */
    /* loaded from: classes2.dex */
    public static final class C3446b extends ResponseBodyConverter<byte[]> {
        public C3446b() {
        }

        @Override // com.tencent.qcloud.core.http.ResponseBodyConverter
        public byte[] convert(HttpResponse<byte[]> httpResponse) throws QCloudClientException, QCloudServiceException {
            try {
                return httpResponse.bytes();
            } catch (IOException e) {
                throw new QCloudClientException(e);
            }
        }
    }

    /* renamed from: com.tencent.qcloud.core.http.ResponseBodyConverter$c */
    /* loaded from: classes2.dex */
    public static final class C3447c extends ResponseBodyConverter<InputStream> {
        public C3447c() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tencent.qcloud.core.http.ResponseBodyConverter
        public InputStream convert(HttpResponse<InputStream> httpResponse) throws QCloudClientException, QCloudServiceException {
            return httpResponse.byteStream();
        }
    }

    /* renamed from: com.tencent.qcloud.core.http.ResponseBodyConverter$d */
    /* loaded from: classes2.dex */
    public static final class C3448d extends ResponseBodyConverter<String> {
        public C3448d() {
        }

        @Override // com.tencent.qcloud.core.http.ResponseBodyConverter
        public String convert(HttpResponse<String> httpResponse) throws QCloudClientException, QCloudServiceException {
            try {
                return httpResponse.string();
            } catch (IOException e) {
                throw new QCloudClientException(e);
            }
        }
    }

    public static ResponseBodyConverter<byte[]> bytes() {
        return new C3446b();
    }

    public static ResponseBodyConverter<Void> file(String str) {
        return file(str, -1L);
    }

    public static ResponseBodyConverter<InputStream> inputStream() {
        return new C3447c();
    }

    public static ResponseBodyConverter<String> string() {
        return new C3448d();
    }

    public abstract T convert(HttpResponse<T> httpResponse) throws QCloudClientException, QCloudServiceException;

    public static ResponseBodyConverter<Void> file(String str, long j) {
        return new ResponseFileConverter(str, j);
    }
}
