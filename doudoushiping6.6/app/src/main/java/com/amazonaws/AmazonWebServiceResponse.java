package com.amazonaws;

/* loaded from: classes2.dex */
public class AmazonWebServiceResponse<T> {

    /* renamed from: a */
    private T f5881a;

    /* renamed from: b */
    private ResponseMetadata f5882b;

    /* renamed from: a */
    public T m66404a() {
        return this.f5881a;
    }

    /* renamed from: a */
    public void m66402a(T t) {
        this.f5881a = t;
    }

    /* renamed from: a */
    public void m66403a(ResponseMetadata responseMetadata) {
        this.f5882b = responseMetadata;
    }

    /* renamed from: b */
    public ResponseMetadata m66401b() {
        return this.f5882b;
    }

    /* renamed from: c */
    public String m66400c() {
        ResponseMetadata responseMetadata = this.f5882b;
        if (responseMetadata == null) {
            return null;
        }
        return responseMetadata.m66304a();
    }
}
