package com.amazonaws.services.p092s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.model.SetObjectTaggingResult;

/* renamed from: com.amazonaws.services.s3.internal.SetObjectTaggingResponseHeaderHandler */
/* loaded from: classes2.dex */
public class SetObjectTaggingResponseHeaderHandler implements HeaderHandler<SetObjectTaggingResult> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo63236a(SetObjectTaggingResult setObjectTaggingResult, HttpResponse httpResponse) {
        setObjectTaggingResult.m62416a(httpResponse.m65963a().get(Headers.f8294r));
    }
}
