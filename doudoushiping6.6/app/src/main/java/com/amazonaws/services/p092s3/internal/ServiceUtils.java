package com.amazonaws.services.p092s3.internal;

import com.alipay.sdk.p086g.C2773a;
import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.Request;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.S3ClientOptions;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.SSEAlgorithm;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.Md5Utils;
import com.amazonaws.util.StringUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.net.URL;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import javax.net.ssl.SSLProtocolException;

/* renamed from: com.amazonaws.services.s3.internal.ServiceUtils */
/* loaded from: classes2.dex */
public class ServiceUtils {

    /* renamed from: a */
    public static final boolean f8438a = true;

    /* renamed from: b */
    public static final boolean f8439b = false;

    /* renamed from: e */
    private static final int f8442e = 10240;

    /* renamed from: d */
    private static final Log f8441d = LogFactory.m65837a(ServiceUtils.class);
    @Deprecated

    /* renamed from: c */
    protected static final DateUtils f8440c = new DateUtils();

    /* renamed from: com.amazonaws.services.s3.internal.ServiceUtils$RetryableS3DownloadTask */
    /* loaded from: classes2.dex */
    public interface RetryableS3DownloadTask {
        /* renamed from: a */
        S3Object mo63239a();

        /* renamed from: b */
        boolean mo63238b();
    }

    /* renamed from: a */
    public static Date m63247a(String str) {
        return DateUtils.m61956a(str);
    }

    /* renamed from: a */
    public static String m63246a(Date date) {
        return DateUtils.m61953a(date);
    }

    /* renamed from: b */
    public static Date m63244b(String str) {
        return DateUtils.m61952b(str);
    }

    /* renamed from: b */
    public static String m63243b(Date date) {
        return DateUtils.m61951b(date);
    }

    /* renamed from: c */
    public static boolean m63242c(String str) {
        return str.contains(C16737c.f52603s);
    }

    /* renamed from: d */
    public static byte[] m63241d(String str) {
        return str.getBytes(StringUtils.f9201a);
    }

    /* renamed from: e */
    public static String m63240e(String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("\"")) {
            trim = trim.substring(1);
        }
        return trim.endsWith("\"") ? trim.substring(0, trim.length() - 1) : trim;
    }

    /* renamed from: a */
    public static URL m63253a(Request<?> request) {
        return m63252a(request, false);
    }

    /* renamed from: a */
    public static URL m63252a(Request<?> request, boolean z) {
        String str;
        boolean z2 = true;
        String a = S3HttpUtils.m63268a(request.mo66322c(), true);
        if (z && a.startsWith("/")) {
            a = a.substring(1);
        }
        String str2 = request.mo66318f() + ("/" + a).replaceAll("(?<=/)/", "%2F");
        for (String str3 : request.mo66320d().keySet()) {
            if (z2) {
                str = str2 + "?";
                z2 = false;
            } else {
                str = str2 + C2773a.f5664b;
            }
            str2 = str + str3 + "=" + S3HttpUtils.m63268a(request.mo66320d().get(str3), false);
        }
        try {
            return new URL(str2);
        } catch (MalformedURLException e) {
            throw new AmazonClientException("Unable to convert request to well formed URL: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public static String m63245a(List<String> list) {
        String str = "";
        boolean z = true;
        for (String str2 : list) {
            if (!z) {
                str = str + ", ";
            }
            str = str + str2;
            z = false;
        }
        return str;
    }

    /* renamed from: a */
    public static void m63249a(S3Object s3Object, File file, boolean z, boolean z2) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        byte[] bArr;
        Exception e2;
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        r1 = null;
        byte[] bArr2 = null;
        bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, z2));
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr3 = new byte[f8442e];
            while (true) {
                int read = s3Object.getObjectContent().read(bArr3);
                if (read > -1) {
                    bufferedOutputStream.write(bArr3, 0, read);
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                        f8441d.mo65850b("Caught exception. Ignoring.");
                    }
                }
            }
            bufferedOutputStream.close();
            try {
                s3Object.getObjectContent().close();
            } catch (Exception unused2) {
                f8441d.mo65850b("Caught exception. Ignoring.");
            }
            try {
                if (!m63242c(s3Object.getObjectMetadata().getETag())) {
                    bArr = Md5Utils.m61923a(new FileInputStream(file));
                    try {
                        bArr2 = BinaryUtils.m61972a(s3Object.getObjectMetadata().getETag());
                    } catch (Exception e4) {
                        e2 = e4;
                        f8441d.mo65843d("Unable to calculate MD5 hash to validate download: " + e2.getMessage(), e2);
                        if (z) {
                            return;
                        }
                        return;
                    }
                } else {
                    bArr = null;
                }
            } catch (Exception e5) {
                e2 = e5;
                bArr = null;
            }
            if (z && bArr != null && bArr2 != null && !Arrays.equals(bArr, bArr2)) {
                throw new AmazonClientException("Unable to verify integrity of data download.  Client calculated content hash didn't match hash calculated by Amazon S3.  The data stored in '" + file.getAbsolutePath() + "' may be corrupt.");
            }
        } catch (IOException e6) {
            e = e6;
            bufferedOutputStream2 = bufferedOutputStream;
            s3Object.getObjectContent().mo62530g();
            throw new AmazonClientException("Unable to store object contents to disk: " + e.getMessage(), e);
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            try {
                bufferedOutputStream2.close();
            } catch (Exception unused3) {
                f8441d.mo65850b("Caught exception. Ignoring.");
            }
            try {
                s3Object.getObjectContent().close();
            } catch (Exception unused4) {
                f8441d.mo65850b("Caught exception. Ignoring.");
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static S3Object m63248a(File file, RetryableS3DownloadTask retryableS3DownloadTask, boolean z) {
        S3Object a;
        boolean z2;
        boolean z3 = false;
        do {
            a = retryableS3DownloadTask.mo63239a();
            if (a == null) {
                return null;
            }
            z2 = true;
            try {
                try {
                    m63249a(a, file, retryableS3DownloadTask.mo63238b(), z);
                    a.getObjectContent().mo62530g();
                    z2 = false;
                    continue;
                } catch (AmazonClientException e) {
                    if (!e.isRetryable()) {
                        throw e;
                    } else if ((e.getCause() instanceof SocketException) || (e.getCause() instanceof SSLProtocolException)) {
                        throw e;
                    } else if (!z3) {
                        Log log = f8441d;
                        log.mo65846c("Retry the download of object " + a.getKey() + " (bucket " + a.getBucketName() + ")", e);
                        a.getObjectContent().mo62530g();
                        z3 = true;
                        continue;
                    } else {
                        throw e;
                    }
                }
            } catch (Throwable th) {
                a.getObjectContent().mo62530g();
                throw th;
            }
        } while (z2);
        return a;
    }

    /* renamed from: a */
    public static boolean m63251a(ObjectMetadata objectMetadata) {
        return m63250a(objectMetadata, (S3ClientOptions) null);
    }

    /* renamed from: a */
    public static boolean m63250a(ObjectMetadata objectMetadata, S3ClientOptions s3ClientOptions) {
        if (s3ClientOptions != null && s3ClientOptions.m63373b()) {
            return true;
        }
        if (objectMetadata == null) {
            return false;
        }
        return objectMetadata.getSSECustomerAlgorithm() != null || SSEAlgorithm.KMS.toString().equals(objectMetadata.getSSEAlgorithm());
    }

    /* renamed from: a */
    public static boolean m63255a(AmazonWebServiceRequest amazonWebServiceRequest) {
        return m63254a(amazonWebServiceRequest, (S3ClientOptions) null);
    }

    /* renamed from: a */
    public static boolean m63254a(AmazonWebServiceRequest amazonWebServiceRequest, S3ClientOptions s3ClientOptions) {
        if ((s3ClientOptions != null && s3ClientOptions.m63373b()) || System.getProperty("com.amazonaws.services.s3.disableGetObjectMD5Validation") != null) {
            return true;
        }
        if (amazonWebServiceRequest instanceof GetObjectRequest) {
            GetObjectRequest getObjectRequest = (GetObjectRequest) amazonWebServiceRequest;
            if (getObjectRequest.getRange() != null || getObjectRequest.getSSECustomerKey() != null) {
                return true;
            }
        } else if (!(amazonWebServiceRequest instanceof PutObjectRequest)) {
            return (amazonWebServiceRequest instanceof UploadPartRequest) && ((UploadPartRequest) amazonWebServiceRequest).getSSECustomerKey() != null;
        } else {
            PutObjectRequest putObjectRequest = (PutObjectRequest) amazonWebServiceRequest;
            ObjectMetadata metadata = putObjectRequest.getMetadata();
            if ((metadata != null && metadata.getSSEAlgorithm() != null) || putObjectRequest.getSSECustomerKey() != null) {
                return true;
            }
            if (putObjectRequest.getSSEAwsKeyManagementParams() != null && (putObjectRequest.getSSEAwsKeyManagementParams().getEncryption() != null || putObjectRequest.getSSEAwsKeyManagementParams().getAwsKmsKeyId() != null)) {
                return true;
            }
        }
        return false;
    }
}
