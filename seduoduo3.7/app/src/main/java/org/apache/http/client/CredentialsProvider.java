package org.apache.http.client;

import org.apache.http.auth.AuthScope;
import org.apache.http.auth.Credentials;

/* loaded from: classes3.dex */
public interface CredentialsProvider {
    /* renamed from: a */
    Credentials mo1420a(AuthScope authScope);

    /* renamed from: a */
    void mo1419a(AuthScope authScope, Credentials credentials);
}
