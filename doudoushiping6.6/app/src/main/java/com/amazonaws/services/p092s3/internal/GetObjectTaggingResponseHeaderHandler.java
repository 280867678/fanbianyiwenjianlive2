package com.amazonaws.services.p092s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.model.GetObjectTaggingResult;

/* renamed from: com.amazonaws.services.s3.internal.GetObjectTaggingResponseHeaderHandler */
/* loaded from: classes2.dex */
public class GetObjectTaggingResponseHeaderHandler implements HeaderHandler<GetObjectTaggingResult> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo63236a(GetObjectTaggingResult getObjectTaggingResult, HttpResponse httpResponse) {
        getObjectTaggingResult.m62895a(httpResponse.m65963a().get(Headers.f8294r));
    }
}
