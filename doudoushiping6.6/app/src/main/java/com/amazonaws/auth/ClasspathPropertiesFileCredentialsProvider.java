package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import java.io.IOException;
import java.io.InputStream;

@Deprecated
/* loaded from: classes2.dex */
public class ClasspathPropertiesFileCredentialsProvider implements AWSCredentialsProvider {

    /* renamed from: a */
    private static String f6014a = "AwsCredentials.properties";

    /* renamed from: b */
    private final String f6015b;

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: b */
    public void mo65615b() {
    }

    public ClasspathPropertiesFileCredentialsProvider() {
        this(f6014a);
    }

    public ClasspathPropertiesFileCredentialsProvider(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Credentials file path cannot be null");
        } else if (!str.startsWith("/")) {
            this.f6015b = "/" + str;
        } else {
            this.f6015b = str;
        }
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: a */
    public AWSCredentials mo65666a() {
        InputStream resourceAsStream = getClass().getResourceAsStream(this.f6015b);
        if (resourceAsStream != null) {
            try {
                return new PropertiesCredentials(resourceAsStream);
            } catch (IOException e) {
                throw new AmazonClientException("Unable to load AWS credentials from the " + this.f6015b + " file on the classpath", e);
            }
        } else {
            throw new AmazonClientException("Unable to load AWS credentials from the " + this.f6015b + " file on the classpath");
        }
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f6015b + ")";
    }
}
