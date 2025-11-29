package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudServiceException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public abstract class ResponseBodyConverter<T> {

    /* loaded from: classes2.dex */
    public static final class b extends ResponseBodyConverter<byte[]> {
        public b() {
        }

        @Override // com.tencent.qcloud.core.http.ResponseBodyConverter
        public byte[] convert(HttpResponse<byte[]> httpResponse) throws QCloudClientException, QCloudServiceException {
            try {
                return httpResponse.bytes();
            } catch (IOException e2) {
                throw new QCloudClientException(e2);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends ResponseBodyConverter<InputStream> {
        public c() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tencent.qcloud.core.http.ResponseBodyConverter
        public InputStream convert(HttpResponse<InputStream> httpResponse) throws QCloudClientException, QCloudServiceException {
            return httpResponse.byteStream();
        }
    }

    /* loaded from: classes2.dex */
    public static final class d extends ResponseBodyConverter<String> {
        public d() {
        }

        @Override // com.tencent.qcloud.core.http.ResponseBodyConverter
        public String convert(HttpResponse<String> httpResponse) throws QCloudClientException, QCloudServiceException {
            try {
                return httpResponse.string();
            } catch (IOException e2) {
                throw new QCloudClientException(e2);
            }
        }
    }

    public static ResponseBodyConverter<byte[]> bytes() {
        return new b();
    }

    public static ResponseBodyConverter<Void> file(String str) {
        return file(str, -1L);
    }

    public static ResponseBodyConverter<InputStream> inputStream() {
        return new c();
    }

    public static ResponseBodyConverter<String> string() {
        return new d();
    }

    public abstract T convert(HttpResponse<T> httpResponse) throws QCloudClientException, QCloudServiceException;

    public static ResponseBodyConverter<Void> file(String str, long j) {
        return new ResponseFileConverter(str, j);
    }
}
