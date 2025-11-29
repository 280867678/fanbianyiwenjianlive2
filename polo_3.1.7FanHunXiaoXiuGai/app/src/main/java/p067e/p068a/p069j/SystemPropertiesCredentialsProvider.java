package p067e.p068a.p069j;

import com.amazonaws.AmazonClientException;

@Deprecated
/* renamed from: e.a.j.w */
/* loaded from: classes.dex */
public class SystemPropertiesCredentialsProvider implements AWSCredentialsProvider {
    @Override // p067e.p068a.p069j.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
        if (System.getProperty("aws.accessKeyId") != null && System.getProperty("aws.secretKey") != null) {
            return new BasicAWSCredentials(System.getProperty("aws.accessKeyId"), System.getProperty("aws.secretKey"));
        }
        throw new AmazonClientException("Unable to load AWS credentials from Java system properties (aws.accessKeyId and aws.secretKey)");
    }

    public String toString() {
        return SystemPropertiesCredentialsProvider.class.getSimpleName();
    }
}
