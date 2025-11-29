package p067e.p068a.p088t;

import com.amazonaws.AbortedException;
import com.amazonaws.AmazonServiceException;
import com.tencent.qcloud.core.common.QCloudServiceException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* renamed from: e.a.t.c */
/* loaded from: classes.dex */
public class RetryUtils {
    /* renamed from: a */
    public static boolean m10640a(AmazonServiceException amazonServiceException) {
        if (amazonServiceException == null) {
            return false;
        }
        String errorCode = amazonServiceException.getErrorCode();
        return QCloudServiceException.ERR0R_REQUEST_TIME_TOO_SKEWED.equals(errorCode) || "RequestExpired".equals(errorCode) || "InvalidSignatureException".equals(errorCode) || "SignatureDoesNotMatch".equals(errorCode);
    }

    /* renamed from: b */
    public static boolean m10638b(AmazonServiceException amazonServiceException) {
        if (amazonServiceException == null) {
            return false;
        }
        String errorCode = amazonServiceException.getErrorCode();
        return "Throttling".equals(errorCode) || "ThrottlingException".equals(errorCode) || "ProvisionedThroughputExceededException".equals(errorCode);
    }

    /* renamed from: a */
    public static boolean m10639a(Throwable th) {
        if (th instanceof AbortedException) {
            return true;
        }
        if (th.getCause() == null) {
            return false;
        }
        Throwable cause = th.getCause();
        return (cause instanceof InterruptedException) || ((cause instanceof InterruptedIOException) && !(cause instanceof SocketTimeoutException));
    }
}
