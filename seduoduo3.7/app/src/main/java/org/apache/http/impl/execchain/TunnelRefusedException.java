package org.apache.http.impl.execchain;

import org.apache.http.HttpException;
import org.apache.http.HttpResponse;

/* loaded from: classes3.dex */
public class TunnelRefusedException extends HttpException {

    /* renamed from: a */
    public final HttpResponse f43954a;

    public TunnelRefusedException(String str, HttpResponse httpResponse) {
        super(str);
        this.f43954a = httpResponse;
    }

    /* renamed from: b */
    public HttpResponse m805b() {
        return this.f43954a;
    }
}
