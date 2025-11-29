package com.umeng.commonsdk.statistics.p407a;

import android.text.TextUtils;
import android.util.Log;
import java.util.Formatter;
import java.util.Locale;

/* renamed from: com.umeng.commonsdk.statistics.a.d */
/* loaded from: classes3.dex */
public class C16115d {

    /* renamed from: a */
    public static boolean f50140a = false;

    /* renamed from: b */
    private static String f50141b = "MobclickAgent";

    /* renamed from: c */
    private static final int f50142c = 1;

    /* renamed from: d */
    private static final int f50143d = 2;

    /* renamed from: e */
    private static final int f50144e = 3;

    /* renamed from: f */
    private static final int f50145f = 4;

    /* renamed from: g */
    private static final int f50146g = 5;

    /* renamed from: h */
    private static int f50147h = 2000;

    private C16115d() {
    }

    /* renamed from: a */
    public static void m23968a(Locale locale, String str, Object... objArr) {
        try {
            m23960c(f50141b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m23945e(th);
        }
    }

    /* renamed from: b */
    public static void m23962b(Locale locale, String str, Object... objArr) {
        try {
            m23966b(f50141b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m23945e(th);
        }
    }

    /* renamed from: c */
    public static void m23956c(Locale locale, String str, Object... objArr) {
        try {
            m23948e(f50141b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m23945e(th);
        }
    }

    /* renamed from: d */
    public static void m23950d(Locale locale, String str, Object... objArr) {
        try {
            m23972a(f50141b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m23945e(th);
        }
    }

    /* renamed from: e */
    public static void m23944e(Locale locale, String str, Object... objArr) {
        try {
            m23954d(f50141b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m23945e(th);
        }
    }

    /* renamed from: a */
    public static void m23970a(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m23960c(f50141b, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m23960c(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m23945e(th);
        }
    }

    /* renamed from: b */
    public static void m23964b(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m23966b(f50141b, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m23966b(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m23945e(th);
        }
    }

    /* renamed from: c */
    public static void m23958c(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m23948e(f50141b, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m23948e(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m23945e(th);
        }
    }

    /* renamed from: d */
    public static void m23952d(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m23972a(f50141b, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m23972a(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m23945e(th);
        }
    }

    /* renamed from: e */
    public static void m23946e(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m23954d(f50141b, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m23954d(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m23945e(th);
        }
    }

    /* renamed from: a */
    public static void m23969a(Throwable th) {
        m23960c(f50141b, (String) null, th);
    }

    /* renamed from: b */
    public static void m23963b(Throwable th) {
        m23972a(f50141b, (String) null, th);
    }

    /* renamed from: c */
    public static void m23957c(Throwable th) {
        m23954d(f50141b, (String) null, th);
    }

    /* renamed from: d */
    public static void m23951d(Throwable th) {
        m23966b(f50141b, (String) null, th);
    }

    /* renamed from: e */
    public static void m23945e(Throwable th) {
        m23948e(f50141b, (String) null, th);
    }

    /* renamed from: a */
    public static void m23971a(String str, Throwable th) {
        m23960c(f50141b, str, th);
    }

    /* renamed from: b */
    public static void m23965b(String str, Throwable th) {
        m23972a(f50141b, str, th);
    }

    /* renamed from: c */
    public static void m23959c(String str, Throwable th) {
        m23954d(f50141b, str, th);
    }

    /* renamed from: d */
    public static void m23953d(String str, Throwable th) {
        m23966b(f50141b, str, th);
    }

    /* renamed from: e */
    public static void m23947e(String str, Throwable th) {
        m23948e(f50141b, str, th);
    }

    /* renamed from: a */
    public static void m23973a(String str) {
        m23972a(f50141b, str, (Throwable) null);
    }

    /* renamed from: b */
    public static void m23967b(String str) {
        m23966b(f50141b, str, (Throwable) null);
    }

    /* renamed from: c */
    public static void m23961c(String str) {
        m23960c(f50141b, str, (Throwable) null);
    }

    /* renamed from: d */
    public static void m23955d(String str) {
        m23954d(f50141b, str, (Throwable) null);
    }

    /* renamed from: e */
    public static void m23949e(String str) {
        m23948e(f50141b, str, (Throwable) null);
    }

    /* renamed from: a */
    public static void m23972a(String str, String str2, Throwable th) {
        if (f50140a) {
            m23974a(1, str, str2, th);
        }
    }

    /* renamed from: b */
    public static void m23966b(String str, String str2, Throwable th) {
        if (f50140a) {
            m23974a(2, str, str2, th);
        }
    }

    /* renamed from: c */
    public static void m23960c(String str, String str2, Throwable th) {
        if (f50140a) {
            m23974a(3, str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m23954d(String str, String str2, Throwable th) {
        if (f50140a) {
            m23974a(4, str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m23948e(String str, String str2, Throwable th) {
        if (f50140a) {
            m23974a(5, str, str2, th);
        }
    }

    /* renamed from: a */
    private static void m23974a(int i, String str, String str2, Throwable th) {
        if (!TextUtils.isEmpty(str2)) {
            int length = str2.length();
            int i2 = f50147h;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= 100) {
                    break;
                } else if (length > i2) {
                    if (i == 1) {
                        Log.v(str, str2.substring(i4, i2));
                    } else if (i == 2) {
                        Log.d(str, str2.substring(i4, i2));
                    } else if (i == 3) {
                        Log.i(str, str2.substring(i4, i2));
                    } else if (i == 4) {
                        Log.w(str, str2.substring(i4, i2));
                    } else if (i == 5) {
                        Log.e(str, str2.substring(i4, i2));
                    }
                    i2 = f50147h + i2;
                    i3++;
                    i4 = i2;
                } else if (i == 1) {
                    Log.v(str, str2.substring(i4, length));
                } else if (i == 2) {
                    Log.d(str, str2.substring(i4, length));
                } else if (i == 3) {
                    Log.i(str, str2.substring(i4, length));
                } else if (i == 4) {
                    Log.w(str, str2.substring(i4, length));
                } else if (i == 5) {
                    Log.e(str, str2.substring(i4, length));
                }
            }
        }
        if (th != null) {
            String f = m23943f(th);
            if (TextUtils.isEmpty(f)) {
                return;
            }
            if (i == 1) {
                Log.v(str, f);
            } else if (i == 2) {
                Log.d(str, f);
            } else if (i == 3) {
                Log.i(str, f);
            } else if (i == 4) {
                Log.w(str, f);
            } else if (i == 5) {
                Log.e(str, f);
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:8:0x001f
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: f */
    public static java.lang.String m23943f(java.lang.Throwable r3) {
        /*
            r0 = 0
            java.io.StringWriter r1 = new java.io.StringWriter     // Catch: java.lang.Throwable -> L37
            r1.<init>()     // Catch: java.lang.Throwable -> L37
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L26
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L26
            r3.printStackTrace(r2)     // Catch: java.lang.Throwable -> L22
            r2.flush()     // Catch: java.lang.Throwable -> L22
            r1.flush()     // Catch: java.lang.Throwable -> L22
            java.lang.String r3 = r1.toString()     // Catch: java.lang.Throwable -> L22
            r1.close()     // Catch: java.lang.Throwable -> L1b
        L1b:
            r2.close()
            goto L46
        L1f:
            r3 = move-exception
            r0 = r2
            goto L2a
        L22:
            r0 = r2
            goto L38
        L24:
            r3 = move-exception
            goto L2a
        L26:
            goto L38
        L28:
            r3 = move-exception
            r1 = r0
        L2a:
            if (r1 == 0) goto L31
            r1.close()     // Catch: java.lang.Throwable -> L30
            goto L31
        L30:
        L31:
            if (r0 == 0) goto L36
            r0.close()
        L36:
            throw r3
        L37:
            r1 = r0
        L38:
            if (r1 == 0) goto L3f
            r1.close()     // Catch: java.lang.Throwable -> L3e
            goto L3f
        L3e:
        L3f:
            if (r0 == 0) goto L44
            r0.close()
        L44:
            java.lang.String r3 = ""
        L46:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.p407a.C16115d.m23943f(java.lang.Throwable):java.lang.String");
    }
}
