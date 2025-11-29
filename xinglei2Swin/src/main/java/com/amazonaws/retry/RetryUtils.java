package com.amazonaws.retry;

import com.amazonaws.AbortedException;
import com.amazonaws.AmazonServiceException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

public class RetryUtils {
    public static boolean isThrottlingException(AmazonServiceException amazonServiceException) {
        boolean z = false;
        if (amazonServiceException == null) {
            return false;
        }
        amazonServiceException = amazonServiceException.getErrorCode();
        if ("Throttling".equals(amazonServiceException) || "ThrottlingException".equals(amazonServiceException) || "ProvisionedThroughputExceededException".equals(amazonServiceException) != null) {
            z = true;
        }
        return z;
    }

    public static boolean isRequestEntityTooLargeException(AmazonServiceException amazonServiceException) {
        if (amazonServiceException == null) {
            return null;
        }
        return "Request entity too large".equals(amazonServiceException.getErrorCode());
    }

    public static boolean isClockSkewError(AmazonServiceException amazonServiceException) {
        boolean z = false;
        if (amazonServiceException == null) {
            return false;
        }
        amazonServiceException = amazonServiceException.getErrorCode();
        if ("RequestTimeTooSkewed".equals(amazonServiceException) || "RequestExpired".equals(amazonServiceException) || "InvalidSignatureException".equals(amazonServiceException) || "SignatureDoesNotMatch".equals(amazonServiceException) != null) {
            z = true;
        }
        return z;
    }

    public static boolean isInterrupted(Throwable th) {
        if (th instanceof AbortedException) {
            return true;
        }
        if (th.getCause() != null) {
            th = th.getCause();
            if ((th instanceof InterruptedException) || ((th instanceof InterruptedIOException) && (th instanceof SocketTimeoutException) == null)) {
                return true;
            }
        }
        return null;
    }
}
