package org.apache.http.params;

import org.apache.http.config.MessageConstraints;

@Deprecated
/* loaded from: classes3.dex */
public final class HttpParamConfig {
    /* renamed from: a */
    public static MessageConstraints m620a(HttpParams httpParams) {
        return MessageConstraints.m1881a().m1877a(httpParams.mo614b("http.connection.max-header-count", -1)).m1876b(httpParams.mo614b("http.connection.max-line-length", -1)).m1878a();
    }
}
