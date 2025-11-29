package com.amazonaws.services.p025s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p025s3.Headers;
import com.amazonaws.services.p025s3.model.DeleteObjectTaggingResult;

/* renamed from: com.amazonaws.services.s3.internal.DeleteObjectTaggingHeaderHandler */
/* loaded from: classes7.dex */
public class DeleteObjectTaggingHeaderHandler implements HeaderHandler<DeleteObjectTaggingResult> {
    public void handle(DeleteObjectTaggingResult deleteObjectTaggingResult, HttpResponse httpResponse) {
        deleteObjectTaggingResult.setVersionId(httpResponse.getHeaders().get(Headers.S3_VERSION_ID));
    }
}
