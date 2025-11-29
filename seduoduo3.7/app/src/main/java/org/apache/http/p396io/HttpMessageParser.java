package org.apache.http.p396io;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;

/* renamed from: org.apache.http.io.HttpMessageParser */
/* loaded from: classes3.dex */
public interface HttpMessageParser<T extends HttpMessage> {
    /* renamed from: a */
    T mo750a() throws IOException, HttpException;
}
