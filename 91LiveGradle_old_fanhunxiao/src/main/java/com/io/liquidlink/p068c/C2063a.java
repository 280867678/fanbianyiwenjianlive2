package com.io.liquidlink.p068c;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;

/* renamed from: com.io.liquidlink.c.a */
public class C2063a {
    private C2063a() {
    }

    /* renamed from: a */
    public static final C2063a m1781a() {
        return C2065c.f1440a;
    }

    /* renamed from: a */
    private static String m1782a(BufferedInputStream bufferedInputStream) {
        int read;
        if (bufferedInputStream == null) {
            return "";
        }
        byte[] bArr = new byte[512];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                read = bufferedInputStream.read(bArr);
                if (read > 0) {
                    sb.append(new String(bArr, 0, read));
                    continue;
                }
            } catch (Exception unused) {
            }
        } while (read >= 512);
        return sb.toString();
    }

    /* renamed from: a */
    public String mo33399a(String str) {
        try {
            Object invoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (invoke != null) {
                return (String) invoke;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:19:? */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.io.BufferedOutputStream */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.io.BufferedOutputStream */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.io.BufferedOutputStream */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003a */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0058 A[SYNTHETIC, Splitter:B:30:0x0058] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x005f A[SYNTHETIC, Splitter:B:34:0x005f] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x006f A[SYNTHETIC, Splitter:B:44:0x006f] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0076 A[SYNTHETIC, Splitter:B:48:0x0076] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x007d  */
    /* renamed from: b */
    public String mo33400b(String str) {
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        Process process;
        Throwable th;
        BufferedOutputStream bufferedOutputStream2;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            process = Runtime.getRuntime().exec("sh");
            try {
                bufferedOutputStream = new BufferedOutputStream(process.getOutputStream());
            } catch (Exception unused) {
                bufferedOutputStream = 0;
                bufferedInputStream = bufferedOutputStream;
                if (bufferedOutputStream != 0) {
                }
                if (bufferedInputStream != null) {
                }
                if (process != null) {
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream2 = null;
                if (bufferedOutputStream2 != null) {
                }
                if (bufferedInputStream2 != null) {
                }
                if (process != null) {
                }
                throw th;
            }
            try {
                bufferedInputStream = new BufferedInputStream(process.getInputStream());
                try {
                    bufferedOutputStream.write(str.getBytes());
                    bufferedOutputStream.write(10);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                    process.waitFor();
                    String a = m1782a(bufferedInputStream);
                    bufferedOutputStream.close();
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused2) {
                    }
                    if (process != null) {
                        process.destroy();
                    }
                    return a;
                } catch (Exception unused3) {
                    if (bufferedOutputStream != 0) {
                    }
                    if (bufferedInputStream != null) {
                    }
                    if (process != null) {
                    }
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream2 = bufferedInputStream;
                    bufferedOutputStream2 = bufferedOutputStream;
                    if (bufferedOutputStream2 != null) {
                    }
                    if (bufferedInputStream2 != null) {
                    }
                    if (process != null) {
                    }
                    throw th;
                }
            } catch (Exception unused4) {
                bufferedInputStream = null;
                if (bufferedOutputStream != 0) {
                }
                if (bufferedInputStream != null) {
                }
                if (process != null) {
                }
                return null;
            } catch (Throwable th4) {
                th = th4;
                bufferedOutputStream2 = bufferedOutputStream;
                if (bufferedOutputStream2 != null) {
                }
                if (bufferedInputStream2 != null) {
                }
                if (process != null) {
                }
                throw th;
            }
        } catch (Exception unused5) {
            process = null;
            bufferedOutputStream = null;
            bufferedInputStream = bufferedOutputStream;
            if (bufferedOutputStream != 0) {
                try {
                    bufferedOutputStream.close();
                } catch (IOException unused6) {
                }
            }
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException unused7) {
                }
            }
            if (process != null) {
                process.destroy();
            }
            return null;
        } catch (Throwable th5) {
            th = th5;
            process = null;
            bufferedOutputStream2 = null;
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException unused8) {
                }
            }
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused9) {
                }
            }
            if (process != null) {
                process.destroy();
            }
            throw th;
        }
    }
}
