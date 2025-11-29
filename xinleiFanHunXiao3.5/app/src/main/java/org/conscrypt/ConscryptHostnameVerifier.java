package org.conscrypt;

import javax.net.ssl.SSLSession;

/* loaded from: classes12.dex */
public interface ConscryptHostnameVerifier {
    boolean verify(String str, SSLSession sSLSession);
}
