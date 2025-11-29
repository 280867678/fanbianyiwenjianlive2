package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import com.amazonaws.SDKGlobalConfiguration;

@Deprecated
public class SystemPropertiesCredentialsProvider implements AWSCredentialsProvider {
    public void refresh() {
    }

    public AWSCredentials getCredentials() {
        String str = SDKGlobalConfiguration.ACCESS_KEY_SYSTEM_PROPERTY;
        if (System.getProperty(str) != null) {
            String str2 = SDKGlobalConfiguration.SECRET_KEY_SYSTEM_PROPERTY;
            if (System.getProperty(str2) != null) {
                return new BasicAWSCredentials(System.getProperty(str), System.getProperty(str2));
            }
        }
        throw new AmazonClientException("Unable to load AWS credentials from Java system properties (aws.accessKeyId and aws.secretKey)");
    }

    public String toString() {
        return SystemPropertiesCredentialsProvider.class.getSimpleName();
    }
}
