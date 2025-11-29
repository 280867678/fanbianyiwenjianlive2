package com.amazonaws.services.p092s3.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.http.HttpResponseHandler;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.S3ResponseMetadata;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.util.DateUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.amazonaws.services.s3.internal.AbstractS3ResponseHandler */
/* loaded from: classes2.dex */
public abstract class AbstractS3ResponseHandler<T> implements HttpResponseHandler<AmazonWebServiceResponse<T>> {

    /* renamed from: a */
    private static final Log f8338a = LogFactory.m65837a(S3MetadataResponseHandler.class);

    /* renamed from: b */
    private static final Set<String> f8339b = new HashSet();

    @Override // com.amazonaws.http.HttpResponseHandler
    /* renamed from: a */
    public boolean mo63266a() {
        return false;
    }

    static {
        f8339b.add("Date");
        f8339b.add("Server");
        f8339b.add(Headers.f8296t);
        f8339b.add(Headers.f8297u);
        f8339b.add(Headers.f8298v);
        f8339b.add("Connection");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AmazonWebServiceResponse<T> m63335a(HttpResponse httpResponse) {
        AmazonWebServiceResponse<T> amazonWebServiceResponse = new AmazonWebServiceResponse<>();
        HashMap hashMap = new HashMap();
        hashMap.put(ResponseMetadata.f5930a, httpResponse.m65963a().get(Headers.f8296t));
        hashMap.put(S3ResponseMetadata.f8321c, httpResponse.m65963a().get(Headers.f8297u));
        hashMap.put(S3ResponseMetadata.f8322d, httpResponse.m65963a().get(Headers.f8298v));
        amazonWebServiceResponse.m66403a((ResponseMetadata) new S3ResponseMetadata(hashMap));
        return amazonWebServiceResponse;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m63334a(HttpResponse httpResponse, ObjectMetadata objectMetadata) {
        for (Map.Entry<String, String> entry : httpResponse.m65963a().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith(Headers.f8293q)) {
                objectMetadata.addUserMetadata(key.substring(11), entry.getValue());
            } else if (f8339b.contains(key)) {
                f8338a.mo65850b(String.format("%s is ignored.", key));
            } else if (key.equalsIgnoreCase("Last-Modified")) {
                try {
                    objectMetadata.setHeader(key, ServiceUtils.m63244b(entry.getValue()));
                } catch (Exception e) {
                    Log log = f8338a;
                    log.mo65843d("Unable to parse last modified date: " + entry.getValue(), e);
                }
            } else if (key.equalsIgnoreCase("Content-Length")) {
                try {
                    objectMetadata.setHeader(key, Long.valueOf(Long.parseLong(entry.getValue())));
                } catch (NumberFormatException e2) {
                    Log log2 = f8338a;
                    log2.mo65843d("Unable to parse content length: " + entry.getValue(), e2);
                }
            } else if (key.equalsIgnoreCase("ETag")) {
                objectMetadata.setHeader(key, ServiceUtils.m63240e(entry.getValue()));
            } else if (key.equalsIgnoreCase("Expires")) {
                try {
                    objectMetadata.setHttpExpiresDate(DateUtils.m61952b(entry.getValue()));
                } catch (Exception e3) {
                    Log log3 = f8338a;
                    log3.mo65843d("Unable to parse http expiration date: " + entry.getValue(), e3);
                }
            } else if (key.equalsIgnoreCase(Headers.f8242H)) {
                new ObjectExpirationHeaderHandler().m63302a((ObjectExpirationHeaderHandler) objectMetadata, httpResponse);
            } else if (key.equalsIgnoreCase(Headers.f8263ab)) {
                new ObjectRestoreHeaderHandler().m63299a((ObjectRestoreHeaderHandler) objectMetadata, httpResponse);
            } else if (key.equalsIgnoreCase(Headers.f8268ag)) {
                new S3RequesterChargedHeaderHandler().m63264a((S3RequesterChargedHeaderHandler) objectMetadata, httpResponse);
            } else if (key.equalsIgnoreCase(Headers.f8274am)) {
                try {
                    objectMetadata.setHeader(key, Integer.valueOf(Integer.parseInt(entry.getValue())));
                } catch (NumberFormatException e4) {
                    throw new AmazonClientException("Unable to parse part count. Header x-amz-mp-parts-count has corrupted data" + e4.getMessage(), e4);
                }
            } else {
                objectMetadata.setHeader(key, entry.getValue());
            }
        }
    }
}
