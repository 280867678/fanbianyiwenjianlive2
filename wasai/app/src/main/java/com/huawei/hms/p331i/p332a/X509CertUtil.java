package com.huawei.hms.p331i.p332a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.p331i.C3416f;
import com.huawei.hms.support.p344d.HMSLog;
import com.huawei.hms.support.p344d.p346b.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: com.huawei.hms.i.a.a */
/* loaded from: classes.dex */
public class X509CertUtil {
    /* renamed from: a */
    public static boolean m8309a(X509Certificate x509Certificate, List<X509Certificate> list) {
        if (list == null || list.size() == 0) {
            return false;
        }
        if (x509Certificate == null) {
            HMSLog.m7975d("X509CertUtil", "rootCert is null,verify failed ");
            return false;
        }
        PublicKey publicKey = x509Certificate.getPublicKey();
        for (X509Certificate x509Certificate2 : list) {
            if (x509Certificate2 != null) {
                try {
                    x509Certificate2.verify(publicKey);
                    publicKey = x509Certificate2.getPublicKey();
                } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | SignatureException | CertificateException e) {
                    HMSLog.m7975d("X509CertUtil", "verify failed " + e.getMessage());
                }
            }
            return false;
        }
        return m8302b(list);
    }

    /* renamed from: a */
    public static X509Certificate m8314a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return m8306a(Base64.m7970a(str));
        } catch (IllegalArgumentException e) {
            HMSLog.m7975d("X509CertUtil", "getCert failed : " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static X509Certificate m8306a(byte[] bArr) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr));
        } catch (CertificateException e) {
            HMSLog.m7975d("X509CertUtil", "Failed to get cert: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static List<X509Certificate> m8307a(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            arrayList.add(m8314a(str));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static List<X509Certificate> m8305b(String str) {
        return m8307a(m8301c(str));
    }

    /* renamed from: c */
    private static List<String> m8301c(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 1) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            return arrayList;
        } catch (JSONException e) {
            HMSLog.m7975d("X509CertUtil", "Failed to getCertChain: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    /* renamed from: a */
    private static String m8313a(String str, String str2) {
        String upperCase = str.toUpperCase(Locale.getDefault());
        int indexOf = upperCase.indexOf(str2 + ContainerUtils.KEY_VALUE_DELIMITER);
        if (indexOf == -1) {
            return null;
        }
        int indexOf2 = str.indexOf(",", indexOf);
        if (indexOf2 != -1) {
            return str.substring(indexOf + str2.length() + 1, indexOf2);
        }
        return str.substring(indexOf + str2.length() + 1);
    }

    /* renamed from: a */
    public static boolean m8312a(X509Certificate x509Certificate) {
        if (x509Certificate == null || x509Certificate.getBasicConstraints() == -1) {
            return false;
        }
        return x509Certificate.getKeyUsage()[5];
    }

    /* renamed from: b */
    public static boolean m8302b(List<X509Certificate> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (!m8312a(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m8310a(X509Certificate x509Certificate, String str, String str2) {
        if (x509Certificate == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return str2.equals(m8313a(x509Certificate.getSubjectDN().getName(), str));
    }

    /* renamed from: a */
    public static boolean m8311a(X509Certificate x509Certificate, String str) {
        return m8310a(x509Certificate, "CN", str);
    }

    /* renamed from: b */
    public static boolean m8304b(X509Certificate x509Certificate, String str) {
        return m8310a(x509Certificate, "OU", str);
    }

    /* renamed from: b */
    public static boolean m8303b(X509Certificate x509Certificate, String str, String str2) {
        try {
            return m8308a(x509Certificate, str.getBytes("UTF-8"), Base64.m7970a(str2));
        } catch (UnsupportedEncodingException | IllegalArgumentException e) {
            HMSLog.m7975d("X509CertUtil", " plainText exception: " + e.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m8308a(X509Certificate x509Certificate, byte[] bArr, byte[] bArr2) {
        try {
            Signature instance = Signature.getInstance(x509Certificate.getSigAlgName());
            instance.initVerify(x509Certificate.getPublicKey());
            instance.update(bArr);
            return instance.verify(bArr2);
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e) {
            HMSLog.m7975d("X509CertUtil", "failed checkSignature : " + e.getMessage());
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* renamed from: a */
    public static X509Certificate m8315a(Context context, String str) {
        Throwable th;
        InputStream inputStream;
        Exception e;
        KeyStore instance;
        if (context != 0) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        instance = KeyStore.getInstance("bks");
                        inputStream = context.getAssets().open("updatesdkcas.bks");
                        try {
                            instance.load(inputStream, "".toCharArray());
                        } catch (IOException e2) {
                            e = e2;
                            HMSLog.m7975d("X509CertUtil", "exception:" + e.getMessage());
                            C3416f.m8270a(inputStream);
                            return null;
                        } catch (KeyStoreException e3) {
                            e = e3;
                            HMSLog.m7975d("X509CertUtil", "exception:" + e.getMessage());
                            C3416f.m8270a(inputStream);
                            return null;
                        } catch (NoSuchAlgorithmException e4) {
                            e = e4;
                            HMSLog.m7975d("X509CertUtil", "exception:" + e.getMessage());
                            C3416f.m8270a(inputStream);
                            return null;
                        } catch (CertificateException e5) {
                            e = e5;
                            HMSLog.m7975d("X509CertUtil", "exception:" + e.getMessage());
                            C3416f.m8270a(inputStream);
                            return null;
                        }
                    } catch (IOException e6) {
                        e = e6;
                        inputStream = null;
                        HMSLog.m7975d("X509CertUtil", "exception:" + e.getMessage());
                        C3416f.m8270a(inputStream);
                        return null;
                    } catch (KeyStoreException e7) {
                        e = e7;
                        inputStream = null;
                        HMSLog.m7975d("X509CertUtil", "exception:" + e.getMessage());
                        C3416f.m8270a(inputStream);
                        return null;
                    } catch (NoSuchAlgorithmException e8) {
                        e = e8;
                        inputStream = null;
                        HMSLog.m7975d("X509CertUtil", "exception:" + e.getMessage());
                        C3416f.m8270a(inputStream);
                        return null;
                    } catch (CertificateException e9) {
                        e = e9;
                        inputStream = null;
                        HMSLog.m7975d("X509CertUtil", "exception:" + e.getMessage());
                        C3416f.m8270a(inputStream);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        context = 0;
                        C3416f.m8270a((InputStream) context);
                        throw th;
                    }
                    if (!instance.containsAlias(str)) {
                        HMSLog.m7975d("X509CertUtil", "Not include alias " + str);
                        C3416f.m8270a(inputStream);
                        return null;
                    }
                    Certificate certificate = instance.getCertificate(str);
                    if (certificate instanceof X509Certificate) {
                        X509Certificate x509Certificate = (X509Certificate) certificate;
                        x509Certificate.checkValidity();
                        C3416f.m8270a(inputStream);
                        return x509Certificate;
                    }
                    C3416f.m8270a(inputStream);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        HMSLog.m7975d("X509CertUtil", "args are error");
        return null;
    }

    /* renamed from: a */
    public static X509Certificate m8316a(Context context) {
        return m8315a(context, "052root");
    }
}
