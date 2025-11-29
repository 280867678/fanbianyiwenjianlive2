package org.apache.http.impl.client;

import org.apache.http.HttpException;
import org.apache.http.HttpResponse;

@Deprecated
/* loaded from: classes3.dex */
public class TunnelRefusedException extends HttpException {

    /* renamed from: a */
    public final HttpResponse f43407a;

    public TunnelRefusedException(String str, HttpResponse httpResponse) {
        super(str);
        this.f43407a = httpResponse;
    }

    /* renamed from: b */
    public HttpResponse m1417b() {
        return this.f43407a;
    }
}
