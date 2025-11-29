package com.amazonaws;

/* loaded from: classes.dex */
public class AmazonWebServiceResponse<T> {
    private T a;
    private ResponseMetadata b;

    public void a(T t) {
        this.a = t;
    }

    public T b() {
        return this.a;
    }

    public void a(ResponseMetadata responseMetadata) {
        this.b = responseMetadata;
    }

    public String a() {
        ResponseMetadata responseMetadata = this.b;
        if (responseMetadata == null) {
            return null;
        }
        return responseMetadata.a();
    }
}
