package com.amazonaws.http;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.internal.CRC32MismatchException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.transform.VoidJsonUnmarshaller;
import com.amazonaws.util.CRC32ChecksumCalculatingInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonReader;
import com.amazonaws.util.json.JsonUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.zip.GZIPInputStream;

/* loaded from: classes2.dex */
public class JsonResponseHandler<T> implements HttpResponseHandler<AmazonWebServiceResponse<T>> {

    /* renamed from: c */
    private static final Log f6314c = LogFactory.m65836a("com.amazonaws.request");

    /* renamed from: a */
    public boolean f6315a = false;

    /* renamed from: b */
    private Unmarshaller<T, JsonUnmarshallerContext> f6316b;

    @Deprecated
    /* renamed from: a */
    protected void m65939a(JsonUnmarshallerContext jsonUnmarshallerContext) {
    }

    public JsonResponseHandler(Unmarshaller<T, JsonUnmarshallerContext> unmarshaller) {
        this.f6316b = unmarshaller;
        if (this.f6316b == null) {
            this.f6316b = new VoidJsonUnmarshaller();
        }
    }

    /* renamed from: a */
    public AmazonWebServiceResponse<T> mo62299b(HttpResponse httpResponse) throws Exception {
        f6314c.mo65853a("Parsing service response JSON");
        String str = httpResponse.m65963a().get("x-amz-crc32");
        GZIPInputStream c = httpResponse.m65961c();
        if (c == null) {
            c = new ByteArrayInputStream("{}".getBytes(StringUtils.f9201a));
        }
        Log log = f6314c;
        log.mo65850b("CRC32Checksum = " + str);
        Log log2 = f6314c;
        log2.mo65850b("content encoding = " + httpResponse.m65963a().get("Content-Encoding"));
        boolean equals = "gzip".equals(httpResponse.m65963a().get("Content-Encoding"));
        CRC32ChecksumCalculatingInputStream cRC32ChecksumCalculatingInputStream = null;
        if (str != null) {
            cRC32ChecksumCalculatingInputStream = new CRC32ChecksumCalculatingInputStream(c);
            c = cRC32ChecksumCalculatingInputStream;
        }
        if (equals) {
            c = new GZIPInputStream(c);
        }
        AwsJsonReader a = JsonUtils.m61773a(new InputStreamReader(c, StringUtils.f9201a));
        try {
            AmazonWebServiceResponse<T> amazonWebServiceResponse = new AmazonWebServiceResponse<>();
            T a2 = this.f6316b.mo62018a(new JsonUnmarshallerContext(a, httpResponse));
            if (cRC32ChecksumCalculatingInputStream != null) {
                if (cRC32ChecksumCalculatingInputStream.m61966a() != Long.parseLong(str)) {
                    throw new CRC32MismatchException("Client calculated crc32 checksum didn't match that calculated by server side");
                }
            }
            amazonWebServiceResponse.m66402a((AmazonWebServiceResponse<T>) a2);
            HashMap hashMap = new HashMap();
            hashMap.put(ResponseMetadata.f5930a, httpResponse.m65963a().get("x-amzn-RequestId"));
            amazonWebServiceResponse.m66403a(new ResponseMetadata(hashMap));
            f6314c.mo65853a("Done parsing service response");
            return amazonWebServiceResponse;
        } finally {
            if (!this.f6315a) {
                try {
                    a.mo61793k();
                } catch (IOException e) {
                    f6314c.mo65843d("Error closing json parser", e);
                }
            }
        }
    }

    @Override // com.amazonaws.http.HttpResponseHandler
    /* renamed from: a */
    public boolean mo63266a() {
        return this.f6315a;
    }
}
