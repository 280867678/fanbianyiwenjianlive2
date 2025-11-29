package com.amazonaws.services.p054s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p054s3.internal.S3RequesterChargedResult;

/* renamed from: com.amazonaws.services.s3.internal.S3RequesterChargedHeaderHandler */
public class S3RequesterChargedHeaderHandler<T extends S3RequesterChargedResult> implements HeaderHandler<T> {
    public void handle(T t, HttpResponse httpResponse) {
        t.setRequesterCharged(httpResponse.getHeaders().get("x-amz-request-charged") != null);
    }
}
