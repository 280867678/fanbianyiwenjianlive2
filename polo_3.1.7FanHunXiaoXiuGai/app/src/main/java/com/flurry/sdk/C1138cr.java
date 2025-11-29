package com.flurry.sdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;

/* renamed from: com.flurry.sdk.cr */
/* loaded from: classes.dex */
public final class C1138cr {

    /* renamed from: a */
    public static final Charset f2600a = Charset.forName("UTF-8");

    /* renamed from: a */
    public static synchronized boolean m19633a(Context context) {
        synchronized (C1138cr.class) {
            if (context == null) {
                return false;
            }
            return m19627b(context, m19623d(context));
        }
    }

    /* renamed from: b */
    public static synchronized boolean m19627b(Context context, String str) {
        boolean exists;
        synchronized (C1138cr.class) {
            exists = context.getFileStreamPath(str).exists();
        }
        return exists;
    }

    /* renamed from: c */
    public static synchronized boolean m19625c(Context context) {
        synchronized (C1138cr.class) {
            if (context == null) {
                return false;
            }
            boolean deleteFile = context.deleteFile(m19623d(context));
            if (deleteFile) {
                C1150cy.m19609a(5, "ConfigUtils", "File removed from memory");
            } else {
                C1150cy.m19609a(5, "ConfigUtils", "Error in clearing data from memory");
            }
            return deleteFile;
        }
    }

    /* renamed from: d */
    public static String m19623d(Context context) {
        return context.getPackageName() + ".variants";
    }

    /* renamed from: a */
    public static synchronized void m19632a(Context context, String str) {
        synchronized (C1138cr.class) {
            if (str != null) {
                FileOutputStream fileOutputStream = null;
                try {
                    fileOutputStream = context.openFileOutput(m19623d(context), 0);
                    fileOutputStream.write(str.getBytes());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (IOException e) {
                    C1150cy.m19606a("ConfigUtils", "Error in writing data to file", e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* renamed from: b */
    public static synchronized String m19628b(Context context) {
        Throwable th;
        FileInputStream fileInputStream;
        IOException e;
        synchronized (C1138cr.class) {
            try {
                if (context == 0) {
                    return null;
                }
                try {
                    fileInputStream = context.openFileInput(m19623d(context));
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            sb.append(readLine);
                        }
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        return sb.toString();
                    } catch (FileNotFoundException unused2) {
                        C1150cy.m19609a(5, "ConfigUtils", "File not found!");
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        return null;
                    } catch (IOException e2) {
                        e = e2;
                        C1150cy.m19606a("ConfigUtils", "Error in reading file!", e);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused4) {
                            }
                        }
                        return null;
                    }
                } catch (FileNotFoundException unused5) {
                    fileInputStream = null;
                } catch (IOException e3) {
                    e = e3;
                    fileInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    context = 0;
                    if (context != 0) {
                        try {
                            context.close();
                        } catch (IOException unused6) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* renamed from: c */
    public static boolean m19624c(String str, String str2, String str3) {
        return m19629a(str, str2, str3, "EC", "SHA256withECDSA");
    }

    /* renamed from: a */
    public static boolean m19630a(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str) || (str4 = C1139cs.f2601a.get(str)) == null) {
            return false;
        }
        if (str.indexOf("com.flurry.configkey.prod.ec.") != -1) {
            return m19624c(str4, str2, str3);
        }
        return m19626b(str4, str2, str3);
    }

    /* renamed from: a */
    public static boolean m19629a(String str, String str2, String str3, String str4, String str5) {
        try {
            PublicKey generatePublic = KeyFactory.getInstance(str4).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
            Signature instance = Signature.getInstance(str5);
            instance.initVerify(generatePublic);
            instance.update(str2.getBytes(f2600a));
            return instance.verify(Base64.decode(str3, 0));
        } catch (GeneralSecurityException e) {
            C1150cy.m19601b("ConfigUtils", "GeneralSecurityException for Signature: ".concat(String.valueOf(e)));
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m19626b(String str, String str2, String str3) {
        return m19629a(str, str2, str3, "RSA", "SHA256withRSA");
    }

    /* renamed from: a */
    public static boolean m19634a() {
        try {
            KeyFactory.getInstance("EC");
            Signature.getInstance("SHA256withECDSA");
            return true;
        } catch (NoSuchAlgorithmException e) {
            C1150cy.m19607a("ConfigUtils", "ECDSA encryption is not available: ".concat(String.valueOf(e)));
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m19631a(String str) {
        return "com.flurry.configkey.prod.ec.2".equals(str) || "com.flurry.configkey.prod.rot.7".equals(str) || "com.flurry.configkey.prod.fs.0".equals(str);
    }
}
