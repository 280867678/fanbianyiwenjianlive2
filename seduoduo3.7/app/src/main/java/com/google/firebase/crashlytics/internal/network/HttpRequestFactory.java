package com.google.firebase.crashlytics.internal.network;

import java.util.Map;

/* loaded from: classes2.dex */
public class HttpRequestFactory {
    /* renamed from: a */
    public HttpRequest m15873a(HttpMethod httpMethod, String str, Map<String, String> map) {
        return new HttpRequest(httpMethod, str, map);
    }
}
