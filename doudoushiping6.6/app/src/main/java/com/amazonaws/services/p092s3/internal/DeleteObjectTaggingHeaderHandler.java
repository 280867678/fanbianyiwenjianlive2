package com.amazonaws.services.p092s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.model.DeleteObjectTaggingResult;

/* renamed from: com.amazonaws.services.s3.internal.DeleteObjectTaggingHeaderHandler */
/* loaded from: classes2.dex */
public class DeleteObjectTaggingHeaderHandler implements HeaderHandler<DeleteObjectTaggingResult> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo63236a(DeleteObjectTaggingResult deleteObjectTaggingResult, HttpResponse httpResponse) {
        deleteObjectTaggingResult.m62921a(httpResponse.m65963a().get(Headers.f8294r));
    }
}
