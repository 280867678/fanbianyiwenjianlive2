package com.amazonaws.services.p054s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p054s3.internal.S3VersionResult;

/* renamed from: com.amazonaws.services.s3.internal.S3VersionHeaderHandler */
public class S3VersionHeaderHandler<T extends S3VersionResult> implements HeaderHandler<T> {
    public void handle(T t, HttpResponse httpResponse) {
        t.setVersionId(httpResponse.getHeaders().get("x-amz-version-id"));
    }
}
