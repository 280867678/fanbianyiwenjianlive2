package com.blankj.utilcode.util;

import androidx.annotation.RawRes;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.al */
/* loaded from: classes.dex */
public final class ResourceUtils {

    /* renamed from: a */
    private static final int f10973a = 8192;

    private ResourceUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m26979a(String str, String str2) {
        try {
            String[] list = Utils.m27424a().getAssets().list(str);
            if (list.length <= 0) {
                return m26980a(str2, Utils.m27424a().getAssets().open(str), false);
            }
            boolean z = true;
            for (String str3 : list) {
                z &= m26979a(str + "/" + str3, str2 + "/" + str3);
            }
            return z;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static String m26981a(String str) {
        return m26974b(str, (String) null);
    }

    /* renamed from: b */
    public static String m26974b(String str, String str2) {
        try {
            byte[] a = m26983a(Utils.m27424a().getAssets().open(str));
            if (a == null) {
                return null;
            }
            if (m26970d(str2)) {
                return new String(a);
            }
            try {
                return new String(a, str2);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                return "";
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static List<String> m26975b(String str) {
        return m26971c(str, (String) null);
    }

    /* renamed from: c */
    public static List<String> m26971c(String str, String str2) {
        try {
            return m26982a(Utils.m27424a().getResources().getAssets().open(str), str2);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m26986a(@RawRes int i, String str) {
        return m26980a(str, Utils.m27424a().getResources().openRawResource(i), false);
    }

    /* renamed from: a */
    public static String m26987a(@RawRes int i) {
        return m26977b(i, (String) null);
    }

    /* renamed from: b */
    public static String m26977b(@RawRes int i, String str) {
        byte[] a = m26983a(Utils.m27424a().getResources().openRawResource(i));
        if (a == null) {
            return null;
        }
        if (m26970d(str)) {
            return new String(a);
        }
        try {
            return new String(a, str);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static List<String> m26978b(@RawRes int i) {
        return m26973c(i, (String) null);
    }

    /* renamed from: c */
    public static List<String> m26973c(@RawRes int i, String str) {
        return m26982a(Utils.m27424a().getResources().openRawResource(i), str);
    }

    /* renamed from: a */
    private static boolean m26980a(String str, InputStream inputStream, boolean z) {
        return m26984a(m26972c(str), inputStream, z);
    }

    /* renamed from: a */
    private static boolean m26984a(File file, InputStream inputStream, boolean z) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        if (!m26985a(file) || inputStream == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, z));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int read = inputStream.read(bArr, 0, 8192);
                if (read == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, read);
            }
            try {
                inputStream.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            try {
                bufferedOutputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return true;
        } catch (IOException e5) {
            e = e5;
            bufferedOutputStream2 = bufferedOutputStream;
            e.printStackTrace();
            try {
                inputStream.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            try {
                inputStream.close();
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: c */
    private static File m26972c(String str) {
        if (m26970d(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: a */
    private static boolean m26985a(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m26976b(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    private static boolean m26976b(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: d */
    private static boolean m26970d(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static byte[] m26983a(InputStream inputStream) {
        Throwable th;
        IOException e;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            if (inputStream == null) {
                return null;
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = inputStream.read(bArr, 0, 8192);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    return byteArray;
                } catch (IOException e4) {
                    e = e4;
                    e.printStackTrace();
                    try {
                        inputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (IOException e7) {
                e = e7;
                byteArrayOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                try {
                    inputStream.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
                if (0 != 0) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (IOException e9) {
                        e9.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<java.lang.String> m26982a(java.io.InputStream r4, java.lang.String r5) {
        /*
            r0 = 0
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: all -> 0x0039, IOException -> 0x003b
            r1.<init>()     // Catch: all -> 0x0039, IOException -> 0x003b
            boolean r2 = m26970d(r5)     // Catch: all -> 0x0039, IOException -> 0x003b
            if (r2 == 0) goto L_0x0017
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: all -> 0x0039, IOException -> 0x003b
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: all -> 0x0039, IOException -> 0x003b
            r2.<init>(r4)     // Catch: all -> 0x0039, IOException -> 0x003b
            r5.<init>(r2)     // Catch: all -> 0x0039, IOException -> 0x003b
            goto L_0x0022
        L_0x0017:
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x0039, IOException -> 0x003b
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: all -> 0x0039, IOException -> 0x003b
            r3.<init>(r4, r5)     // Catch: all -> 0x0039, IOException -> 0x003b
            r2.<init>(r3)     // Catch: all -> 0x0039, IOException -> 0x003b
            r5 = r2
        L_0x0022:
            java.lang.String r4 = r5.readLine()     // Catch: IOException -> 0x0037, all -> 0x004b
            if (r4 == 0) goto L_0x002c
            r1.add(r4)     // Catch: IOException -> 0x0037, all -> 0x004b
            goto L_0x0022
        L_0x002c:
            if (r5 == 0) goto L_0x0036
            r5.close()     // Catch: IOException -> 0x0032
            goto L_0x0036
        L_0x0032:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0036:
            return r1
        L_0x0037:
            r4 = move-exception
            goto L_0x003d
        L_0x0039:
            r4 = move-exception
            goto L_0x004d
        L_0x003b:
            r4 = move-exception
            r5 = r0
        L_0x003d:
            r4.printStackTrace()     // Catch: all -> 0x004b
            if (r5 == 0) goto L_0x004a
            r5.close()     // Catch: IOException -> 0x0046
            goto L_0x004a
        L_0x0046:
            r4 = move-exception
            r4.printStackTrace()
        L_0x004a:
            return r0
        L_0x004b:
            r4 = move-exception
            r0 = r5
        L_0x004d:
            if (r0 == 0) goto L_0x0057
            r0.close()     // Catch: IOException -> 0x0053
            goto L_0x0057
        L_0x0053:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0057:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.ResourceUtils.m26982a(java.io.InputStream, java.lang.String):java.util.List");
    }
}
