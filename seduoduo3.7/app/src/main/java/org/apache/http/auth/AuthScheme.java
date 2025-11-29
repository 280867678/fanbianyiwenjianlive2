package org.apache.http.auth;

import org.apache.http.Header;
import org.apache.http.HttpRequest;

/* loaded from: classes3.dex */
public interface AuthScheme {
    @Deprecated
    /* renamed from: a */
    Header mo1541a(Credentials credentials, HttpRequest httpRequest) throws AuthenticationException;

    /* renamed from: a */
    void mo1655a(Header header) throws MalformedChallengeException;

    /* renamed from: b */
    boolean mo1542b();

    /* renamed from: c */
    boolean mo1532c();

    /* renamed from: d */
    String mo1531d();

    /* renamed from: e */
    String mo1530e();
}
