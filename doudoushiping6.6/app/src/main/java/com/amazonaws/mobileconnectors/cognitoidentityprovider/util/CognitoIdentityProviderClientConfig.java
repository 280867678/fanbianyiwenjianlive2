package com.amazonaws.mobileconnectors.cognitoidentityprovider.util;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;

/* loaded from: classes2.dex */
public final class CognitoIdentityProviderClientConfig {

    /* renamed from: a */
    private static final long f7296a = 1800000;

    /* renamed from: b */
    private static final long f7297b = 0;

    /* renamed from: c */
    private static final long f7298c = 300000;

    /* renamed from: d */
    private static long f7299d = 300000;

    /* renamed from: a */
    public static void m65002a(long j) {
        if (j > f7296a || j < 0) {
            throw new CognitoParameterInvalidException(String.format("The value of refreshThreshold must between %d and %d milliseconds", 0L, Long.valueOf((long) f7296a)));
        }
        f7299d = j;
    }

    /* renamed from: a */
    public static long m65003a() {
        return f7299d;
    }
}
