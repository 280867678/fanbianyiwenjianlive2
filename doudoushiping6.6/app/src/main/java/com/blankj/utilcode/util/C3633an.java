package com.blankj.utilcode.util;

import android.support.annotation.AbstractC0212aj;
import com.google.android.exoplayer2.text.p214f.C6639b;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.an */
/* loaded from: classes2.dex */
public final class C3633an {

    /* renamed from: a */
    private static final int f10921a = 8192;

    private C3633an() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static int m59220a(String str) {
        return Utils.m59791a().getResources().getIdentifier(str, "id", Utils.m59791a().getPackageName());
    }

    /* renamed from: b */
    public static int m59214b(String str) {
        return Utils.m59791a().getResources().getIdentifier(str, "string", Utils.m59791a().getPackageName());
    }

    /* renamed from: c */
    public static int m59211c(String str) {
        return Utils.m59791a().getResources().getIdentifier(str, C6639b.f21530z, Utils.m59791a().getPackageName());
    }

    /* renamed from: d */
    public static int m59209d(String str) {
        return Utils.m59791a().getResources().getIdentifier(str, "dimen", Utils.m59791a().getPackageName());
    }

    /* renamed from: e */
    public static int m59208e(String str) {
        return Utils.m59791a().getResources().getIdentifier(str, "drawable", Utils.m59791a().getPackageName());
    }

    /* renamed from: f */
    public static int m59207f(String str) {
        return Utils.m59791a().getResources().getIdentifier(str, "mipmap", Utils.m59791a().getPackageName());
    }

    /* renamed from: g */
    public static int m59206g(String str) {
        return Utils.m59791a().getResources().getIdentifier(str, C6639b.f21514j, Utils.m59791a().getPackageName());
    }

    /* renamed from: h */
    public static int m59205h(String str) {
        return Utils.m59791a().getResources().getIdentifier(str, C6639b.f21512h, Utils.m59791a().getPackageName());
    }

    /* renamed from: i */
    public static int m59204i(String str) {
        return Utils.m59791a().getResources().getIdentifier(str, "anim", Utils.m59791a().getPackageName());
    }

    /* renamed from: j */
    public static int m59203j(String str) {
        return Utils.m59791a().getResources().getIdentifier(str, "menu", Utils.m59791a().getPackageName());
    }

    /* renamed from: a */
    public static boolean m59218a(String str, String str2) {
        try {
            String[] list = Utils.m59791a().getAssets().list(str);
            if (list.length <= 0) {
                return m59219a(str2, Utils.m59791a().getAssets().open(str), false);
            }
            boolean z = true;
            for (String str3 : list) {
                z &= m59218a(str + "/" + str3, str2 + "/" + str3);
            }
            return z;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: k */
    public static String m59202k(String str) {
        return m59213b(str, (String) null);
    }

    /* renamed from: b */
    public static String m59213b(String str, String str2) {
        try {
            byte[] a = m59222a(Utils.m59791a().getAssets().open(str));
            if (a == null) {
                return null;
            }
            if (m59199n(str2)) {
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

    /* renamed from: l */
    public static List<String> m59201l(String str) {
        return m59210c(str, (String) null);
    }

    /* renamed from: c */
    public static List<String> m59210c(String str, String str2) {
        try {
            return m59221a(Utils.m59791a().getResources().getAssets().open(str), str2);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m59225a(@AbstractC0212aj int i, String str) {
        return m59219a(str, Utils.m59791a().getResources().openRawResource(i), false);
    }

    /* renamed from: a */
    public static String m59226a(@AbstractC0212aj int i) {
        return m59216b(i, (String) null);
    }

    /* renamed from: b */
    public static String m59216b(@AbstractC0212aj int i, String str) {
        byte[] a = m59222a(Utils.m59791a().getResources().openRawResource(i));
        if (a == null) {
            return null;
        }
        if (m59199n(str)) {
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
    public static List<String> m59217b(@AbstractC0212aj int i) {
        return m59212c(i, (String) null);
    }

    /* renamed from: c */
    public static List<String> m59212c(@AbstractC0212aj int i, String str) {
        return m59221a(Utils.m59791a().getResources().openRawResource(i), str);
    }

    /* renamed from: a */
    private static boolean m59219a(String str, InputStream inputStream, boolean z) {
        return m59223a(m59200m(str), inputStream, z);
    }

    /* renamed from: a */
    private static boolean m59223a(File file, InputStream inputStream, boolean z) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        if (!m59224a(file) || inputStream == null) {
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

    /* renamed from: m */
    private static File m59200m(String str) {
        if (m59199n(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: a */
    private static boolean m59224a(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m59215b(file.getParentFile())) {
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
    private static boolean m59215b(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: n */
    private static boolean m59199n(String str) {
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
    private static byte[] m59222a(InputStream inputStream) {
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

    /* JADX WARN: Removed duplicated region for block: B:36:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<java.lang.String> m59221a(java.io.InputStream r4, java.lang.String r5) {
        /*
            r0 = 0
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            r1.<init>()     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            boolean r2 = m59199n(r5)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            if (r2 == 0) goto L17
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            goto L22
        L17:
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            r5 = r2
        L22:
            java.lang.String r4 = r5.readLine()     // Catch: java.io.IOException -> L35 java.lang.Throwable -> L49
            if (r4 == 0) goto L2c
            r1.add(r4)     // Catch: java.io.IOException -> L35 java.lang.Throwable -> L49
            goto L22
        L2c:
            r5.close()     // Catch: java.io.IOException -> L30
            goto L34
        L30:
            r4 = move-exception
            r4.printStackTrace()
        L34:
            return r1
        L35:
            r4 = move-exception
            goto L3b
        L37:
            r4 = move-exception
            goto L4b
        L39:
            r4 = move-exception
            r5 = r0
        L3b:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L49
            if (r5 == 0) goto L48
            r5.close()     // Catch: java.io.IOException -> L44
            goto L48
        L44:
            r4 = move-exception
            r4.printStackTrace()
        L48:
            return r0
        L49:
            r4 = move-exception
            r0 = r5
        L4b:
            if (r0 == 0) goto L55
            r0.close()     // Catch: java.io.IOException -> L51
            goto L55
        L51:
            r5 = move-exception
            r5.printStackTrace()
        L55:
            goto L57
        L56:
            throw r4
        L57:
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.C3633an.m59221a(java.io.InputStream, java.lang.String):java.util.List");
    }
}
