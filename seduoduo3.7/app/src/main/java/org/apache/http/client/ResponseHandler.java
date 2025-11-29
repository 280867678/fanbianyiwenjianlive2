package org.apache.http.client;

import java.io.IOException;
import org.apache.http.HttpResponse;

/* loaded from: classes3.dex */
public interface ResponseHandler<T> {
    /* renamed from: a */
    T mo1502a(HttpResponse httpResponse) throws ClientProtocolException, IOException;
}
