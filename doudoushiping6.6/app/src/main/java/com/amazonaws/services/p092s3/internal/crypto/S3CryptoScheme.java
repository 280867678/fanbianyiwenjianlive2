package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.services.p092s3.model.CryptoMode;
import java.security.SecureRandom;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.S3CryptoScheme */
/* loaded from: classes2.dex */
final class S3CryptoScheme {

    /* renamed from: a */
    static final String f8556a = "AES";

    /* renamed from: b */
    static final String f8557b = "RSA";

    /* renamed from: c */
    private static final SecureRandom f8558c = new SecureRandom();

    /* renamed from: d */
    private final S3KeyWrapScheme f8559d;

    /* renamed from: e */
    private final ContentCryptoScheme f8560e;

    S3CryptoScheme(ContentCryptoScheme contentCryptoScheme) {
        this.f8560e = contentCryptoScheme;
        this.f8559d = new S3KeyWrapScheme();
    }

    private S3CryptoScheme(ContentCryptoScheme contentCryptoScheme, S3KeyWrapScheme s3KeyWrapScheme) {
        this.f8560e = contentCryptoScheme;
        this.f8559d = s3KeyWrapScheme;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public SecureRandom m63015a() {
        return f8558c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ContentCryptoScheme m63012b() {
        return this.f8560e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public S3KeyWrapScheme m63011c() {
        return this.f8559d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m63013a(String str) {
        return ContentCryptoScheme.f8494f.mo63162b().equals(str);
    }

    /* renamed from: com.amazonaws.services.s3.internal.crypto.S3CryptoScheme$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C30651 {

        /* renamed from: a */
        static final /* synthetic */ int[] f8561a = new int[CryptoMode.values().length];

        static {
            try {
                f8561a[CryptoMode.EncryptionOnly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8561a[CryptoMode.AuthenticatedEncryption.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8561a[CryptoMode.StrictAuthenticatedEncryption.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static S3CryptoScheme m63014a(CryptoMode cryptoMode) {
        int i = C30651.f8561a[cryptoMode.ordinal()];
        if (i == 1) {
            return new S3CryptoScheme(ContentCryptoScheme.f8493e, S3KeyWrapScheme.f8562a);
        }
        if (i == 2 || i == 3) {
            return new S3CryptoScheme(ContentCryptoScheme.f8494f, new S3KeyWrapScheme());
        }
        throw new IllegalStateException();
    }
}
