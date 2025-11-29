package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import java.io.InputStream;

@Deprecated
public class ClasspathPropertiesFileCredentialsProvider implements AWSCredentialsProvider {
    private static String defaultPropertiesFile = "AwsCredentials.properties";
    private final String credentialsFilePath;

    public void refresh() {
    }

    public ClasspathPropertiesFileCredentialsProvider() {
        this(defaultPropertiesFile);
    }

    public ClasspathPropertiesFileCredentialsProvider(String str) {
        if (str != null) {
            String str2 = "/";
            if (str.startsWith(str2)) {
                this.credentialsFilePath = str;
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(str);
            this.credentialsFilePath = stringBuilder.toString();
            return;
        }
        throw new IllegalArgumentException("Credentials file path cannot be null");
    }

    public AWSCredentials getCredentials() {
        InputStream resourceAsStream = ClasspathPropertiesFileCredentialsProvider.class.getResourceAsStream(this.credentialsFilePath);
        String str = " file on the classpath";
        String str2 = "Unable to load AWS credentials from the ";
        if (resourceAsStream != null) {
            try {
                return new PropertiesCredentials(resourceAsStream);
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(this.credentialsFilePath);
                stringBuilder.append(str);
                throw new AmazonClientException(stringBuilder.toString(), e);
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str2);
        stringBuilder2.append(this.credentialsFilePath);
        stringBuilder2.append(str);
        throw new AmazonClientException(stringBuilder2.toString());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ClasspathPropertiesFileCredentialsProvider.class.getSimpleName());
        stringBuilder.append("(");
        stringBuilder.append(this.credentialsFilePath);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
