package com.amazonaws.auth;

import com.amazonaws.Request;

/* loaded from: classes.dex */
public interface Signer {
    void a(Request<?> request, AWSCredentials aWSCredentials);
}
