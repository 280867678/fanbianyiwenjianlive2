package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.security.Provider;
import java.security.Security;
import javax.crypto.Cipher;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.CryptoRuntime */
/* loaded from: classes2.dex */
public class CryptoRuntime {

    /* renamed from: a */
    static final String f8507a = "BC";

    /* renamed from: b */
    private static final String f8508b = "org.bouncycastle.jce.provider.BouncyCastleProvider";

    /* renamed from: c */
    private static final Log f8509c = LogFactory.m65837a(CryptoRuntime.class);

    /* renamed from: a */
    public static synchronized boolean m63153a() {
        boolean z;
        synchronized (CryptoRuntime.class) {
            z = Security.getProvider(f8507a) != null;
        }
        return z;
    }

    /* renamed from: b */
    public static synchronized void m63151b() {
        synchronized (CryptoRuntime.class) {
            if (!m63153a()) {
                try {
                    Security.addProvider((Provider) Class.forName(f8508b).newInstance());
                } catch (Exception e) {
                    f8509c.mo65849b("Bouncy Castle not available", e);
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m63152a(Provider provider) {
        if (provider == null) {
            provider = Security.getProvider(f8507a);
        }
        return AesGcm.m63148b(provider);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m63150b(Provider provider) {
        if (provider == null) {
            provider = Security.getProvider(f8507a);
        }
        return RsaEcbOaepWithSHA256AndMGF1Padding.m63146b(provider);
    }

    /* renamed from: com.amazonaws.services.s3.internal.crypto.CryptoRuntime$AesGcm */
    /* loaded from: classes2.dex */
    private static final class AesGcm {
        private AesGcm() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static boolean m63148b(Provider provider) {
            try {
                Cipher.getInstance(ContentCryptoScheme.f8494f.mo63162b(), provider);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.internal.crypto.CryptoRuntime$RsaEcbOaepWithSHA256AndMGF1Padding */
    /* loaded from: classes2.dex */
    private static final class RsaEcbOaepWithSHA256AndMGF1Padding {
        private RsaEcbOaepWithSHA256AndMGF1Padding() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static boolean m63146b(Provider provider) {
            try {
                Cipher.getInstance(S3KeyWrapScheme.f8564c, provider);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }
}
