package org.eclipse.jetty.util.security;

import java.io.InputStream;
import java.security.KeyStore;
import java.security.cert.CRL;
import java.security.cert.CertificateFactory;
import java.util.Collection;
import org.eclipse.jetty.util.p576e.AbstractC20925e;

/* renamed from: org.eclipse.jetty.util.security.b */
/* loaded from: classes.dex */
public class C20969b {
    /* renamed from: a */
    public static KeyStore m3005a(InputStream inputStream, String str, String str2, String str3, String str4) throws Exception {
        KeyStore keyStore;
        char[] cArr = null;
        if (inputStream == null && str == null) {
            return null;
        }
        if (inputStream == null) {
            try {
                inputStream = AbstractC20925e.m3345c(str).mo3322f();
            } catch (Throwable th) {
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        }
        if (str3 != null) {
            keyStore = KeyStore.getInstance(str2, str3);
        } else {
            keyStore = KeyStore.getInstance(str2);
        }
        if (str4 != null) {
            cArr = str4.toCharArray();
        }
        keyStore.load(inputStream, cArr);
        if (inputStream == null) {
            return keyStore;
        }
        inputStream.close();
        return keyStore;
    }

    /* renamed from: a */
    public static Collection<? extends CRL> m3004a(String str) throws Exception {
        InputStream inputStream = null;
        if (str == null) {
            return null;
        }
        try {
            inputStream = AbstractC20925e.m3345c(str).mo3322f();
            Collection<? extends CRL> generateCRLs = CertificateFactory.getInstance("X.509").generateCRLs(inputStream);
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }
}
