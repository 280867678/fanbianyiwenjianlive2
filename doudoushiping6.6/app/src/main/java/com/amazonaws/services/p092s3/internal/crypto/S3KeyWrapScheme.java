package com.amazonaws.services.p092s3.internal.crypto;

import java.security.Key;
import java.security.Provider;
import org.eclipse.jetty.util.security.Constraint;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.S3KeyWrapScheme */
/* loaded from: classes2.dex */
class S3KeyWrapScheme {

    /* renamed from: a */
    static final S3KeyWrapScheme f8562a = new S3KeyWrapScheme() { // from class: com.amazonaws.services.s3.internal.crypto.S3KeyWrapScheme.1
        @Override // com.amazonaws.services.p092s3.internal.crypto.S3KeyWrapScheme
        /* renamed from: a */
        String mo63010a(Key key, Provider provider) {
            return null;
        }

        @Override // com.amazonaws.services.p092s3.internal.crypto.S3KeyWrapScheme
        public String toString() {
            return Constraint.NONE;
        }
    };

    /* renamed from: b */
    public static final String f8563b = "AESWrap";

    /* renamed from: c */
    public static final String f8564c = "RSA/ECB/OAEPWithSHA-256AndMGF1Padding";

    public String toString() {
        return "S3KeyWrapScheme";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String mo63010a(Key key, Provider provider) {
        String algorithm = key.getAlgorithm();
        if (JceEncryptionConstants.f8529a.equals(algorithm)) {
            return f8563b;
        }
        if (!"RSA".equals(algorithm) || !CryptoRuntime.m63150b(provider)) {
            return null;
        }
        return f8564c;
    }
}
