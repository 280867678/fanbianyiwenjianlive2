package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.S3ObjectId;
import com.amazonaws.services.p092s3.model.S3ObjectInputStream;
import com.amazonaws.util.StringUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.S3ObjectWrapper */
/* loaded from: classes2.dex */
class S3ObjectWrapper implements Closeable {

    /* renamed from: a */
    private final S3Object f8565a;

    /* renamed from: b */
    private final S3ObjectId f8566b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public S3ObjectWrapper(S3Object s3Object, S3ObjectId s3ObjectId) {
        if (s3Object != null) {
            this.f8565a = s3Object;
            this.f8566b = s3ObjectId;
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public S3ObjectId m63009a() {
        return this.f8566b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ObjectMetadata m63003b() {
        return this.f8565a.getObjectMetadata();
    }

    /* renamed from: a */
    void m63008a(ObjectMetadata objectMetadata) {
        this.f8565a.setObjectMetadata(objectMetadata);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public S3ObjectInputStream m63000c() {
        return this.f8565a.getObjectContent();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m63007a(S3ObjectInputStream s3ObjectInputStream) {
        this.f8565a.setObjectContent(s3ObjectInputStream);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m63006a(InputStream inputStream) {
        this.f8565a.setObjectContent(inputStream);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public String m62998d() {
        return this.f8565a.getBucketName();
    }

    /* renamed from: a */
    void m63005a(String str) {
        this.f8565a.setBucketName(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public String m62997e() {
        return this.f8565a.getKey();
    }

    /* renamed from: b */
    void m63001b(String str) {
        this.f8565a.setKey(str);
    }

    /* renamed from: f */
    String m62996f() {
        return this.f8565a.getRedirectLocation();
    }

    /* renamed from: c */
    void m62999c(String str) {
        this.f8565a.setRedirectLocation(str);
    }

    public String toString() {
        return this.f8565a.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public final boolean m62995g() {
        Map<String, String> userMetadata = this.f8565a.getObjectMetadata().getUserMetadata();
        return userMetadata != null && userMetadata.containsKey(Headers.f8258X);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public final boolean m62994h() {
        Map<String, String> userMetadata = this.f8565a.getObjectMetadata().getUserMetadata();
        return userMetadata != null && userMetadata.containsKey(Headers.f8256V) && (userMetadata.containsKey(Headers.f8255U) || userMetadata.containsKey(Headers.f8254T));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public String m62993i() {
        try {
            return m63002b(this.f8565a.getObjectContent());
        } catch (Exception e) {
            throw new AmazonClientException("Error parsing JSON: " + e.getMessage());
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    private static String m63002b(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StringUtils.f9201a));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    inputStream.close();
                    return sb.toString();
                }
            }
        } catch (Throwable th) {
            inputStream.close();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f8565a.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public S3Object m62992j() {
        return this.f8565a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ContentCryptoScheme m63004a(Map<String, String> map) {
        if (map != null) {
            return ContentCryptoScheme.m63169a(map.get(Headers.f8265ad));
        }
        return ContentCryptoScheme.m63169a(this.f8565a.getObjectMetadata().getUserMetadata().get(Headers.f8265ad));
    }
}
