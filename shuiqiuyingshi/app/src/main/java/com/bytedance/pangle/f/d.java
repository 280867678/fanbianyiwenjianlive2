package com.bytedance.pangle.f;

import android.content.pm.Signature;
import android.os.Build;
import com.bytedance.pangle.f.c;
import com.kuaishou.weapon.p0.C0171;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.Certificate;

/* loaded from: classes7.dex */
public final class d {
    public static o a(String str) {
        int[] iArr;
        RandomAccessFile randomAccessFile = null;
        Signature[] signatureArr = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, C0171.f413);
                try {
                    try {
                        f.a(str, randomAccessFile2, -262969152, 1896449818);
                        try {
                            try {
                                try {
                                    m mVar = f.f932a.get(str).get(-262969152);
                                    if (mVar == null) {
                                        throw new n("findVerifiedSigner, No APK Signature Scheme v3 signature in package");
                                    }
                                    c.C0020c a2 = c.a(randomAccessFile2, mVar);
                                    Signature[] a3 = a(new Certificate[][]{a2.f930a});
                                    if (a2.f931b != null) {
                                        int size = a2.f931b.f928a.size();
                                        Signature[] signatureArr2 = new Signature[size];
                                        iArr = new int[a2.f931b.f929b.size()];
                                        for (int i = 0; i < size; i++) {
                                            signatureArr2[i] = new Signature(a2.f931b.f928a.get(i).getEncoded());
                                            iArr[i] = a2.f931b.f929b.get(i).intValue();
                                        }
                                        signatureArr = signatureArr2;
                                    } else {
                                        iArr = null;
                                    }
                                    o oVar = new o(a3, 3, signatureArr, iArr);
                                    try {
                                        randomAccessFile2.close();
                                    } catch (Exception unused) {
                                    }
                                    return oVar;
                                } catch (n unused2) {
                                    o a4 = a.a(str);
                                    try {
                                        randomAccessFile2.close();
                                    } catch (Exception unused3) {
                                    }
                                    return a4;
                                }
                            } catch (Exception e) {
                                throw new q(4, "Failed to collect certificates from " + str + " using APK Signature Scheme v2", e);
                            }
                        } catch (n unused4) {
                            m mVar2 = f.f932a.get(str).get(1896449818);
                            if (mVar2 == null) {
                                throw new n("findVerifiedSigner, No APK Signature Scheme v2 signature in package");
                            }
                            o oVar2 = new o(a(b.a(randomAccessFile2, mVar2).f926a));
                            try {
                                randomAccessFile2.close();
                            } catch (Exception unused5) {
                            }
                            return oVar2;
                        } catch (Exception e2) {
                            throw new q(4, "Failed to collect certificates from " + str + " using APK Signature Scheme v3", e2);
                        }
                    } catch (Throwable th) {
                        th = th;
                        randomAccessFile = randomAccessFile2;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (Exception unused6) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    throw new q(4, "Failed to collect certificates from " + str + " when findSignatureInfo at once", e3);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused7) {
            throw new q(6, "failed to read apk file, minSignatureSchemeVersion : 1, apkPath : ".concat(String.valueOf(str)));
        }
    }

    public static Signature[] a(Certificate[][] certificateArr) {
        Signature[] signatureArr = new Signature[certificateArr.length];
        for (int i = 0; i < certificateArr.length; i++) {
            if (Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT <= 28) {
                Constructor a2 = com.bytedance.pangle.a.b.a.a(Signature.class, Certificate[].class);
                if (a2 != null) {
                    a2.setAccessible(true);
                }
                if (a2 != null && a2.isAccessible()) {
                    try {
                        signatureArr[i] = (Signature) a2.newInstance(certificateArr[i]);
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    } catch (InstantiationException e2) {
                        e2.printStackTrace();
                    } catch (InvocationTargetException e3) {
                        e3.printStackTrace();
                    }
                }
            } else {
                signatureArr[i] = new Signature(certificateArr[i][0].getEncoded());
            }
        }
        return signatureArr;
    }
}
