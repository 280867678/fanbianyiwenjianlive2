package com.amazonaws.handlers;

import com.amazonaws.Request;
import com.amazonaws.Response;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.TimingInfo;

/* loaded from: classes2.dex */
final class RequestHandler2Adaptor extends RequestHandler2 {

    /* renamed from: a */
    private final RequestHandler f6237a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestHandler2Adaptor(RequestHandler requestHandler) {
        if (requestHandler != null) {
            this.f6237a = requestHandler;
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.amazonaws.handlers.RequestHandler2
    /* renamed from: a */
    public void mo66010a(Request<?> request) {
        this.f6237a.mo66014a(request);
    }

    @Override // com.amazonaws.handlers.RequestHandler2
    /* renamed from: a */
    public void mo66009a(Request<?> request, Response<?> response) {
        Object obj;
        TimingInfo timingInfo = null;
        AWSRequestMetrics j = request == null ? null : request.mo66314j();
        if (response == null) {
            obj = null;
        } else {
            obj = response.m66306a();
        }
        if (j != null) {
            timingInfo = j.m62016a();
        }
        this.f6237a.mo66012a(request, obj, timingInfo);
    }

    @Override // com.amazonaws.handlers.RequestHandler2
    /* renamed from: a */
    public void mo66008a(Request<?> request, Response<?> response, Exception exc) {
        this.f6237a.mo66013a(request, exc);
    }

    public int hashCode() {
        return this.f6237a.hashCode();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RequestHandler2Adaptor)) {
            return false;
        }
        return this.f6237a.equals(((RequestHandler2Adaptor) obj).f6237a);
    }
}
