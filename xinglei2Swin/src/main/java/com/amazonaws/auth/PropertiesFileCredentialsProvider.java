package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import java.io.File;

public class PropertiesFileCredentialsProvider implements AWSCredentialsProvider {
    private final String credentialsFilePath;

    public void refresh() {
    }

    public PropertiesFileCredentialsProvider(String str) {
        if (str != null) {
            this.credentialsFilePath = str;
            return;
        }
        throw new IllegalArgumentException("Credentials file path cannot be null");
    }

    public AWSCredentials getCredentials() {
        try {
            return new PropertiesCredentials(new File(this.credentialsFilePath));
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to load AWS credentials from the ");
            stringBuilder.append(this.credentialsFilePath);
            stringBuilder.append(" file");
            throw new AmazonClientException(stringBuilder.toString(), e);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PropertiesFileCredentialsProvider.class.getSimpleName());
        stringBuilder.append("(");
        stringBuilder.append(this.credentialsFilePath);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
