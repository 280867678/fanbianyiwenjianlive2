package org.apache.http.client.methods;

import java.net.URI;
import org.apache.http.HttpRequest;

/* loaded from: classes3.dex */
public interface HttpUriRequest extends HttpRequest {
    void abort() throws UnsupportedOperationException;

    /* renamed from: g */
    boolean mo1434g();

    String getMethod();

    /* renamed from: j */
    URI mo1433j();
}
