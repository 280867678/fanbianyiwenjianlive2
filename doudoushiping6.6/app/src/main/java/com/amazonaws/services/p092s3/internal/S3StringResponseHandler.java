package com.amazonaws.services.p092s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.util.StringUtils;
import java.io.InputStream;

/* renamed from: com.amazonaws.services.s3.internal.S3StringResponseHandler */
/* loaded from: classes2.dex */
public class S3StringResponseHandler extends AbstractS3ResponseHandler<String> {

    /* renamed from: a */
    private static final int f8434a = 1024;

    /* renamed from: c */
    public AmazonWebServiceResponse<String> mo62299b(HttpResponse httpResponse) throws Exception {
        AmazonWebServiceResponse<String> a = m63335a(httpResponse);
        byte[] bArr = new byte[1024];
        StringBuilder sb = new StringBuilder();
        InputStream b = httpResponse.m65962b();
        while (true) {
            int read = b.read(bArr);
            if (read > 0) {
                sb.append(new String(bArr, 0, read, StringUtils.f9201a));
            } else {
                a.m66402a((AmazonWebServiceResponse<String>) sb.toString());
                return a;
            }
        }
    }
}
