package com.amazonaws.mobileconnectors.cognitoidentityprovider.util;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;

public final class CognitoIdentityProviderClientConfig {
    private static final long REFRESH_THRESHOLD_DEFAULT = 300000;
    private static final long REFRESH_THRESHOLD_MAX = 1800000;
    private static final long REFRESH_THRESHOLD_MIN = 0;
    private static long refreshThreshold = 300000;

    public static void setRefreshThreshold(long j) {
        if (j > REFRESH_THRESHOLD_MAX || j < 0) {
            throw new CognitoParameterInvalidException(String.format("The value of refreshThreshold must between %d and %d milliseconds", new Object[]{Long.valueOf(0), Long.valueOf(REFRESH_THRESHOLD_MAX)}));
        } else {
            refreshThreshold = j;
        }
    }

    public static long getRefreshThreshold() {
        return refreshThreshold;
    }
}
