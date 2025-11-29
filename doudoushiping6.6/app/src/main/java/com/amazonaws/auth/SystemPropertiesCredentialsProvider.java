package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import com.amazonaws.SDKGlobalConfiguration;

@Deprecated
/* loaded from: classes2.dex */
public class SystemPropertiesCredentialsProvider implements AWSCredentialsProvider {
    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: b */
    public void mo65615b() {
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: a */
    public AWSCredentials mo65666a() {
        if (System.getProperty(SDKGlobalConfiguration.f5934c) != null && System.getProperty(SDKGlobalConfiguration.f5935d) != null) {
            return new BasicAWSCredentials(System.getProperty(SDKGlobalConfiguration.f5934c), System.getProperty(SDKGlobalConfiguration.f5935d));
        }
        throw new AmazonClientException("Unable to load AWS credentials from Java system properties (aws.accessKeyId and aws.secretKey)");
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
