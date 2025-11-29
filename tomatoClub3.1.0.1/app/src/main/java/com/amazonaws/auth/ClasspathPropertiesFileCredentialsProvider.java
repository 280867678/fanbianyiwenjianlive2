package com.amazonaws.auth;

import cn.jiguang.net.HttpUtils;
import com.amazonaws.AmazonClientException;
import java.io.IOException;
import java.io.InputStream;

@Deprecated
/* loaded from: classes.dex */
public class ClasspathPropertiesFileCredentialsProvider implements AWSCredentialsProvider {
    private static String b = "AwsCredentials.properties";
    private final String a;

    public ClasspathPropertiesFileCredentialsProvider() {
        this(b);
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    public AWSCredentials a() {
        InputStream resourceAsStream = ClasspathPropertiesFileCredentialsProvider.class.getResourceAsStream(this.a);
        if (resourceAsStream != null) {
            try {
                return new PropertiesCredentials(resourceAsStream);
            } catch (IOException e) {
                throw new AmazonClientException("Unable to load AWS credentials from the " + this.a + " file on the classpath", e);
            }
        } else {
            throw new AmazonClientException("Unable to load AWS credentials from the " + this.a + " file on the classpath");
        }
    }

    public String toString() {
        return ClasspathPropertiesFileCredentialsProvider.class.getSimpleName() + "(" + this.a + ")";
    }

    public ClasspathPropertiesFileCredentialsProvider(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Credentials file path cannot be null");
        } else if (!str.startsWith(HttpUtils.PATHS_SEPARATOR)) {
            this.a = HttpUtils.PATHS_SEPARATOR + str;
        } else {
            this.a = str;
        }
    }
}
