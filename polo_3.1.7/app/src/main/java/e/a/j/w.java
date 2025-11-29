package e.a.j;

import com.amazonaws.AmazonClientException;

/* compiled from: SystemPropertiesCredentialsProvider.java */
@Deprecated
/* loaded from: classes.dex */
public class w implements d {
    @Override // e.a.j.d
    public c getCredentials() {
        if (System.getProperty("aws.accessKeyId") != null && System.getProperty("aws.secretKey") != null) {
            return new i(System.getProperty("aws.accessKeyId"), System.getProperty("aws.secretKey"));
        }
        throw new AmazonClientException("Unable to load AWS credentials from Java system properties (aws.accessKeyId and aws.secretKey)");
    }

    public String toString() {
        return w.class.getSimpleName();
    }
}
