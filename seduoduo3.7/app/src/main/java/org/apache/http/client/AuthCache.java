package org.apache.http.client;

import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScheme;

/* loaded from: classes3.dex */
public interface AuthCache {
    /* renamed from: a */
    AuthScheme mo1510a(HttpHost httpHost);

    /* renamed from: a */
    void mo1509a(HttpHost httpHost, AuthScheme authScheme);

    /* renamed from: b */
    void mo1508b(HttpHost httpHost);
}
