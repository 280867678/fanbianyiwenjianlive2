package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import java.io.File;
import java.io.IOException;

/* loaded from: classes2.dex */
public class PropertiesFileCredentialsProvider implements AWSCredentialsProvider {

    /* renamed from: a */
    private final String f6055a;

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: b */
    public void mo65615b() {
    }

    public PropertiesFileCredentialsProvider(String str) {
        if (str != null) {
            this.f6055a = str;
            return;
        }
        throw new IllegalArgumentException("Credentials file path cannot be null");
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: a */
    public AWSCredentials mo65666a() {
        try {
            return new PropertiesCredentials(new File(this.f6055a));
        } catch (IOException e) {
            throw new AmazonClientException("Unable to load AWS credentials from the " + this.f6055a + " file", e);
        }
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f6055a + ")";
    }
}
