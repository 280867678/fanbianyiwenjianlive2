package org.apache.http.p396io;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;

/* renamed from: org.apache.http.io.HttpMessageWriter */
/* loaded from: classes3.dex */
public interface HttpMessageWriter<T extends HttpMessage> {
    /* renamed from: a */
    void mo748a(T t) throws IOException, HttpException;
}
