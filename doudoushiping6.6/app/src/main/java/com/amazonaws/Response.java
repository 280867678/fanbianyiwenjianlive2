package com.amazonaws;

import com.amazonaws.http.HttpResponse;

/* loaded from: classes2.dex */
public final class Response<T> {

    /* renamed from: a */
    private final T f5928a;

    /* renamed from: b */
    private final HttpResponse f5929b;

    public Response(T t, HttpResponse httpResponse) {
        this.f5928a = t;
        this.f5929b = httpResponse;
    }

    /* renamed from: a */
    public T m66306a() {
        return this.f5928a;
    }

    /* renamed from: b */
    public HttpResponse m66305b() {
        return this.f5929b;
    }
}
