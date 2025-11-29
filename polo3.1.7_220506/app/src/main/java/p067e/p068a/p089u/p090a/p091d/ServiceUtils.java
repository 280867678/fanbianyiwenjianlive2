package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p010s3.model.GetObjectRequest;
import com.amazonaws.services.p010s3.model.ObjectMetadata;
import com.amazonaws.services.p010s3.model.PutObjectRequest;
import com.amazonaws.services.p010s3.model.SSEAlgorithm;
import com.amazonaws.services.p010s3.model.UploadPartRequest;
import java.util.Date;
import java.util.List;
import p067e.p068a.AmazonWebServiceRequest;
import p067e.p068a.p089u.p090a.S3ClientOptions;
import p067e.p068a.p097w.DateUtils;

/* renamed from: e.a.u.a.d.d0 */
/* loaded from: classes.dex */
public class ServiceUtils {
    static {
        LogFactory.m21444a(ServiceUtils.class);
        new DateUtils();
    }

    /* renamed from: a */
    public static String m10607a(Date date) {
        return DateUtils.m10487b(date);
    }

    /* renamed from: b */
    public static Date m10605b(String str) {
        return DateUtils.m10486c(str);
    }

    /* renamed from: c */
    public static String m10604c(String str) {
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
    public static boolean m10608a(String str) {
        return str.contains("-");
    }

    /* renamed from: a */
    public static String m10606a(List<String> list) {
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
    public static boolean m10610a(ObjectMetadata objectMetadata, S3ClientOptions bVar) {
        if (bVar != null && bVar.m10627b()) {
            return true;
        }
        if (objectMetadata == null) {
            return false;
        }
        return objectMetadata.getSSECustomerAlgorithm() != null || SSEAlgorithm.KMS.toString().equals(objectMetadata.getSSEAlgorithm());
    }

    /* renamed from: a */
    public static boolean m10609a(AmazonWebServiceRequest bVar, S3ClientOptions bVar2) {
        if ((bVar2 != null && bVar2.m10627b()) || System.getProperty("com.amazonaws.services.s3.disableGetObjectMD5Validation") != null) {
            return true;
        }
        if (bVar instanceof GetObjectRequest) {
            GetObjectRequest getObjectRequest = (GetObjectRequest) bVar;
            if (getObjectRequest.getRange() != null || getObjectRequest.getSSECustomerKey() != null) {
                return true;
            }
        } else if (!(bVar instanceof PutObjectRequest)) {
            return (bVar instanceof UploadPartRequest) && ((UploadPartRequest) bVar).getSSECustomerKey() != null;
        } else {
            PutObjectRequest putObjectRequest = (PutObjectRequest) bVar;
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
