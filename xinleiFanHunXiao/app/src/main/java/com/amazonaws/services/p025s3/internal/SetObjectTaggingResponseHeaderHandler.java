package com.amazonaws.services.p025s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p025s3.Headers;
import com.amazonaws.services.p025s3.model.SetObjectTaggingResult;

/* renamed from: com.amazonaws.services.s3.internal.SetObjectTaggingResponseHeaderHandler */
/* loaded from: classes6.dex */
public class SetObjectTaggingResponseHeaderHandler implements HeaderHandler<SetObjectTaggingResult> {
    public void handle(SetObjectTaggingResult setObjectTaggingResult, HttpResponse httpResponse) {
        setObjectTaggingResult.setVersionId(httpResponse.getHeaders().get(Headers.S3_VERSION_ID));
    }
}
