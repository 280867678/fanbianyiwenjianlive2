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

/* loaded from: classes.dex */
public final class cr {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f1818a = Charset.forName("UTF-8");

    public static synchronized boolean a(Context context) {
        synchronized (cr.class) {
            if (context == null) {
                return false;
            }
            return b(context, d(context));
        }
    }

    public static synchronized boolean b(Context context, String str) {
        boolean exists;
        synchronized (cr.class) {
            exists = context.getFileStreamPath(str).exists();
        }
        return exists;
    }

    public static synchronized boolean c(Context context) {
        synchronized (cr.class) {
            if (context == null) {
                return false;
            }
            boolean deleteFile = context.deleteFile(d(context));
            if (deleteFile) {
                cy.a(5, "ConfigUtils", "File removed from memory");
            } else {
                cy.a(5, "ConfigUtils", "Error in clearing data from memory");
            }
            return deleteFile;
        }
    }

    public static String d(Context context) {
        return context.getPackageName() + ".variants";
    }

    public static synchronized void a(Context context, String str) {
        synchronized (cr.class) {
            if (str != null) {
                FileOutputStream fileOutputStream = null;
                try {
                    fileOutputStream = context.openFileOutput(d(context), 0);
                    fileOutputStream.write(str.getBytes());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (IOException e2) {
                    cy.a("ConfigUtils", "Error in writing data to file", e2);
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
    public static synchronized String b(Context context) {
        Throwable th;
        FileInputStream fileInputStream;
        IOException e2;
        synchronized (cr.class) {
            try {
                if (context == 0) {
                    return null;
                }
                try {
                    fileInputStream = context.openFileInput(d(context));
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
                        cy.a(5, "ConfigUtils", "File not found!");
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        return null;
                    } catch (IOException e3) {
                        e2 = e3;
                        cy.a("ConfigUtils", "Error in reading file!", e2);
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
                } catch (IOException e4) {
                    e2 = e4;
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

    public static boolean c(String str, String str2, String str3) {
        return a(str, str2, str3, "EC", "SHA256withECDSA");
    }

    public static boolean a(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str) || (str4 = cs.f1819a.get(str)) == null) {
            return false;
        }
        if (str.indexOf("com.flurry.configkey.prod.ec.") != -1) {
            return c(str4, str2, str3);
        }
        return b(str4, str2, str3);
    }

    public static boolean a(String str, String str2, String str3, String str4, String str5) {
        try {
            PublicKey generatePublic = KeyFactory.getInstance(str4).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
            Signature instance = Signature.getInstance(str5);
            instance.initVerify(generatePublic);
            instance.update(str2.getBytes(f1818a));
            return instance.verify(Base64.decode(str3, 0));
        } catch (GeneralSecurityException e2) {
            cy.b("ConfigUtils", "GeneralSecurityException for Signature: ".concat(String.valueOf(e2)));
            return false;
        }
    }

    public static boolean b(String str, String str2, String str3) {
        return a(str, str2, str3, "RSA", "SHA256withRSA");
    }

    public static boolean a() {
        try {
            KeyFactory.getInstance("EC");
            Signature.getInstance("SHA256withECDSA");
            return true;
        } catch (NoSuchAlgorithmException e2) {
            cy.a("ConfigUtils", "ECDSA encryption is not available: ".concat(String.valueOf(e2)));
            return false;
        }
    }

    public static boolean a(String str) {
        return "com.flurry.configkey.prod.ec.2".equals(str) || "com.flurry.configkey.prod.rot.7".equals(str) || "com.flurry.configkey.prod.fs.0".equals(str);
    }
}
