package com.amazonaws.handlers;

import com.amazonaws.Request;
import com.amazonaws.Response;

/* loaded from: classes2.dex */
public abstract class RequestHandler2 {
    /* renamed from: a */
    public abstract void mo66010a(Request<?> request);

    /* renamed from: a */
    public abstract void mo66009a(Request<?> request, Response<?> response);

    /* renamed from: a */
    public abstract void mo66008a(Request<?> request, Response<?> response, Exception exc);

    /* renamed from: a */
    public static RequestHandler2 m66011a(RequestHandler requestHandler) {
        return new RequestHandler2Adaptor(requestHandler);
    }
}
