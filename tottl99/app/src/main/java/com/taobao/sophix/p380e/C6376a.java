package com.taobao.sophix.p380e;

import android.util.Base64;
import android.util.Pair;
import com.taobao.sophix.p370a.C6338b;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.taobao.sophix.e.a */
/* loaded from: classes.dex */
public class C6376a {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008b A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static File m27459a(File file, String str, String str2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        CipherInputStream cipherInputStream;
        File file2;
        boolean z = false;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                file2 = File.createTempFile(file.getName(), ".decrypt", file.getParentFile());
                try {
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(str2.getBytes("UTF-8"));
                    SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes("UTF-8"), "AES");
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
                    cipher.init(2, secretKeySpec, ivParameterSpec);
                    fileInputStream = new FileInputStream(file);
                    try {
                        cipherInputStream = new CipherInputStream(fileInputStream, cipher);
                        try {
                            fileOutputStream = new FileOutputStream(file2);
                            try {
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int read = cipherInputStream.read(bArr);
                                        if (read == -1) {
                                            break;
                                        }
                                        fileOutputStream.write(bArr, 0, read);
                                    }
                                    z = true;
                                } catch (Exception e) {
                                    e = e;
                                    C6380e.m27480a("DecryptUtils", "decryptByPair decrypt hotfix patch file error", e, new Object[0]);
                                    if (file2 != null) {
                                        file2.delete();
                                    }
                                    C6378c.m27470a(fileInputStream);
                                    C6378c.m27470a(cipherInputStream);
                                    C6378c.m27470a(fileOutputStream);
                                    if (!z) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream2 = fileInputStream;
                                C6378c.m27470a(fileInputStream2);
                                C6378c.m27470a(cipherInputStream);
                                C6378c.m27470a(fileOutputStream);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = null;
                            fileInputStream2 = fileInputStream;
                            C6378c.m27470a(fileInputStream2);
                            C6378c.m27470a(cipherInputStream);
                            C6378c.m27470a(fileOutputStream);
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        fileOutputStream = null;
                        cipherInputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                        cipherInputStream = null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    fileOutputStream = null;
                    fileInputStream = null;
                    cipherInputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
                cipherInputStream = null;
                C6378c.m27470a(fileInputStream2);
                C6378c.m27470a(cipherInputStream);
                C6378c.m27470a(fileOutputStream);
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            fileOutputStream = null;
            fileInputStream = null;
            cipherInputStream = null;
            file2 = null;
        }
        C6378c.m27470a(fileInputStream);
        C6378c.m27470a(cipherInputStream);
        C6378c.m27470a(fileOutputStream);
        if (!z) {
            file.delete();
            return file2;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c A[Catch: all -> 0x0092, TRY_ENTER, TryCatch #0 {all -> 0x0092, blocks: (B:14:0x0042, B:15:0x0044, B:17:0x004b, B:19:0x004f, B:27:0x007c, B:28:0x007f), top: B:2:0x0007 }] */
    /* JADX WARN: Type inference failed for: r4v10, types: [javax.crypto.CipherInputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m27460a(String str, String str2) {
        Closeable closeable;
        FileOutputStream fileOutputStream;
        Closeable closeable2;
        Closeable closeable3;
        Closeable closeable4;
        Closeable closeable5;
        File createTempFile;
        ?? r4;
        Cipher cipher;
        File file = new File(str);
        File file2 = null;
        Closeable closeable6 = null;
        try {
            try {
                try {
                    createTempFile = File.createTempFile(file.getName(), ".ldecrypt", file.getParentFile());
                    try {
                        cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
                        cipher.init(2, new SecretKeySpec(str2.getBytes("UTF-8"), "AES"), new SecureRandom());
                        str2 = new FileInputStream(file);
                    } catch (Exception e) {
                        e = e;
                        str2 = 0;
                        fileOutputStream = null;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                closeable3 = null;
                closeable4 = null;
                C6378c.m27470a(closeable6);
                C6378c.m27470a(closeable4);
                C6378c.m27470a(closeable3);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            closeable = null;
            fileOutputStream = null;
            closeable2 = null;
        }
        try {
            r4 = new CipherInputStream(str2, cipher);
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
            str2 = str2;
            r4 = fileOutputStream;
            file2 = createTempFile;
            closeable2 = r4;
            closeable = str2;
            if (file2 != null) {
            }
            C6380e.m27487b("DecryptUtils", "aesDecrypt", e, new Object[0]);
            C6378c.m27470a(closeable);
            C6378c.m27470a(closeable2);
            C6378c.m27470a(fileOutputStream);
            return false;
        } catch (Throwable th3) {
            th = th3;
            closeable3 = null;
            closeable5 = null;
        }
        try {
            fileOutputStream = new FileOutputStream(createTempFile);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = r4.read(bArr);
                    if (read == -1) {
                        boolean renameTo = createTempFile.renameTo(file);
                        C6378c.m27470a((Closeable) str2);
                        C6378c.m27470a((Closeable) r4);
                        C6378c.m27470a(fileOutputStream);
                        return renameTo;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
            } catch (Exception e4) {
                e = e4;
                file2 = createTempFile;
                closeable2 = r4;
                closeable = str2;
                if (file2 != null) {
                    file2.delete();
                }
                C6380e.m27487b("DecryptUtils", "aesDecrypt", e, new Object[0]);
                C6378c.m27470a(closeable);
                C6378c.m27470a(closeable2);
                C6378c.m27470a(fileOutputStream);
                return false;
            }
        } catch (Exception e5) {
            e = e5;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            closeable3 = null;
            closeable5 = r4;
            closeable6 = str2;
            closeable4 = closeable5;
            C6378c.m27470a(closeable6);
            C6378c.m27470a(closeable4);
            C6378c.m27470a(closeable3);
            throw th;
        }
    }

    /* renamed from: a */
    public static boolean m27461a(String str, String str2, String str3, String str4) {
        File m27459a;
        File file = new File(str);
        File file2 = new File(str2);
        Pair<String, String> m27462b = m27462b(str3, str4);
        if (m27462b != null) {
            String str5 = (String) m27462b.first;
            String str6 = (String) m27462b.second;
            File m27463c = m27463c(file.getAbsolutePath(), file.getParent());
            if (m27463c != null && (m27459a = m27459a(m27463c, str5, str6)) != null) {
                return m27459a.renameTo(file2);
            }
            return false;
        }
        return false;
    }

    /* renamed from: b */
    private static Pair<String, String> m27462b(String str, String str2) {
        byte[] bArr;
        try {
            byte[] decode = Base64.decode(str, 0);
            PrivateKey generatePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str2, 0)));
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(2, generatePrivate);
            bArr = cipher.doFinal(decode);
        } catch (Exception e) {
            C6380e.m27487b("DecryptUtils", "decryptFileToken", e, new Object[0]);
            bArr = null;
        }
        if (bArr != null) {
            try {
                String[] split = new String(bArr, "utf-8").split("\\|");
                if (split != null && split.length == 2) {
                    return new Pair<>(split[0], split[1]);
                }
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: c */
    private static File m27463c(String str, String str2) {
        File file;
        ZipInputStream zipInputStream;
        FileOutputStream fileOutputStream;
        ZipInputStream zipInputStream2 = null;
        try {
            file = new File(str);
            try {
                if (!file.exists()) {
                    C6380e.m27492e("DecryptUtils", "unZipSingleFile file don't exist", new Object[0]);
                    C6378c.m27470a((Closeable) null);
                    file.delete();
                    return null;
                }
                String str3 = str2 + File.separator + "unzip";
                File file2 = new File(str3);
                C6378c.m27471a(file2);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                zipInputStream = new ZipInputStream(new FileInputStream(file));
                while (true) {
                    try {
                        try {
                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                            if (nextEntry == null) {
                                break;
                            }
                            String name = nextEntry.getName();
                            if (name.contains("../")) {
                                throw new C6338b(11, "entry contains unsafe chars");
                            }
                            if (nextEntry.isDirectory()) {
                                new File(str3 + File.separator + name.substring(0, name.length() - 1)).mkdirs();
                            } else {
                                File file3 = new File(str3 + File.separator + name);
                                file3.createNewFile();
                                try {
                                    fileOutputStream = new FileOutputStream(file3);
                                    try {
                                        try {
                                            byte[] bArr = new byte[1024];
                                            while (true) {
                                                int read = zipInputStream.read(bArr);
                                                if (read == -1) {
                                                    C6378c.m27470a(fileOutputStream);
                                                    C6378c.m27470a(zipInputStream);
                                                    file.delete();
                                                    return file3;
                                                }
                                                fileOutputStream.write(bArr, 0, read);
                                                fileOutputStream.flush();
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            C6380e.m27480a("DecryptUtils", "unZipSingleFile unZip hotfix patch file error", e, new Object[0]);
                                            C6378c.m27470a(fileOutputStream);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        C6378c.m27470a(fileOutputStream);
                                        throw th;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    fileOutputStream = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = null;
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            C6380e.m27480a("DecryptUtils", "unZipSingleFile unZip hotfix patch file error", e, new Object[0]);
                            C6378c.m27470a(zipInputStream);
                            file.delete();
                            return null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        zipInputStream2 = zipInputStream;
                        C6378c.m27470a(zipInputStream2);
                        file.delete();
                        throw th;
                    }
                }
            } catch (Exception e4) {
                e = e4;
                zipInputStream = null;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e5) {
            e = e5;
            zipInputStream = null;
            file = null;
        } catch (Throwable th5) {
            th = th5;
            file = null;
        }
    }
}
