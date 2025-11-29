package com.umeng.commonsdk.statistics.p407a;

import android.text.TextUtils;
import android.util.Log;
import java.util.Formatter;
import java.util.Locale;

/* renamed from: com.umeng.commonsdk.statistics.a.j */
/* loaded from: classes3.dex */
public class C16138j {

    /* renamed from: a */
    public static boolean f50188a = false;

    /* renamed from: b */
    private static String f50189b = "ULog";

    /* renamed from: c */
    private static final int f50190c = 1;

    /* renamed from: d */
    private static final int f50191d = 2;

    /* renamed from: e */
    private static final int f50192e = 3;

    /* renamed from: f */
    private static final int f50193f = 4;

    /* renamed from: g */
    private static final int f50194g = 5;

    /* renamed from: h */
    private static int f50195h = 2000;

    private C16138j() {
    }

    /* renamed from: a */
    public static void m23898a(Locale locale, String str, Object... objArr) {
        try {
            m23890c(f50189b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m23875e(th);
        }
    }

    /* renamed from: b */
    public static void m23892b(Locale locale, String str, Object... objArr) {
        try {
            m23896b(f50189b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m23875e(th);
        }
    }

    /* renamed from: c */
    public static void m23886c(Locale locale, String str, Object... objArr) {
        try {
            m23878e(f50189b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m23875e(th);
        }
    }

    /* renamed from: d */
    public static void m23880d(Locale locale, String str, Object... objArr) {
        try {
            m23902a(f50189b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m23875e(th);
        }
    }

    /* renamed from: e */
    public static void m23874e(Locale locale, String str, Object... objArr) {
        try {
            m23884d(f50189b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m23875e(th);
        }
    }

    /* renamed from: a */
    public static void m23900a(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m23890c(f50189b, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m23890c(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m23875e(th);
        }
    }

    /* renamed from: b */
    public static void m23894b(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m23896b(f50189b, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m23896b(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m23875e(th);
        }
    }

    /* renamed from: c */
    public static void m23888c(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m23878e(f50189b, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m23878e(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m23875e(th);
        }
    }

    /* renamed from: d */
    public static void m23882d(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m23902a(f50189b, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m23902a(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m23875e(th);
        }
    }

    /* renamed from: e */
    public static void m23876e(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m23884d(f50189b, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m23884d(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m23875e(th);
        }
    }

    /* renamed from: a */
    public static void m23899a(Throwable th) {
        m23890c(f50189b, (String) null, th);
    }

    /* renamed from: b */
    public static void m23893b(Throwable th) {
        m23902a(f50189b, (String) null, th);
    }

    /* renamed from: c */
    public static void m23887c(Throwable th) {
        m23884d(f50189b, (String) null, th);
    }

    /* renamed from: d */
    public static void m23881d(Throwable th) {
        m23896b(f50189b, (String) null, th);
    }

    /* renamed from: e */
    public static void m23875e(Throwable th) {
        m23878e(f50189b, (String) null, th);
    }

    /* renamed from: a */
    public static void m23901a(String str, Throwable th) {
        m23890c(f50189b, str, th);
    }

    /* renamed from: b */
    public static void m23895b(String str, Throwable th) {
        m23902a(f50189b, str, th);
    }

    /* renamed from: c */
    public static void m23889c(String str, Throwable th) {
        m23884d(f50189b, str, th);
    }

    /* renamed from: d */
    public static void m23883d(String str, Throwable th) {
        m23896b(f50189b, str, th);
    }

    /* renamed from: e */
    public static void m23877e(String str, Throwable th) {
        m23878e(f50189b, str, th);
    }

    /* renamed from: a */
    public static void m23903a(String str) {
        m23902a(f50189b, str, (Throwable) null);
    }

    /* renamed from: b */
    public static void m23897b(String str) {
        m23896b(f50189b, str, (Throwable) null);
    }

    /* renamed from: c */
    public static void m23891c(String str) {
        m23890c(f50189b, str, (Throwable) null);
    }

    /* renamed from: d */
    public static void m23885d(String str) {
        m23884d(f50189b, str, (Throwable) null);
    }

    /* renamed from: e */
    public static void m23879e(String str) {
        m23878e(f50189b, str, (Throwable) null);
    }

    /* renamed from: a */
    public static void m23902a(String str, String str2, Throwable th) {
        if (f50188a) {
            m23904a(1, str, str2, th);
        }
    }

    /* renamed from: b */
    public static void m23896b(String str, String str2, Throwable th) {
        if (f50188a) {
            m23904a(2, str, str2, th);
        }
    }

    /* renamed from: c */
    public static void m23890c(String str, String str2, Throwable th) {
        if (f50188a) {
            m23904a(3, str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m23884d(String str, String str2, Throwable th) {
        if (f50188a) {
            m23904a(4, str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m23878e(String str, String str2, Throwable th) {
        if (f50188a) {
            m23904a(5, str, str2, th);
        }
    }

    /* renamed from: a */
    private static void m23904a(int i, String str, String str2, Throwable th) {
        if (!TextUtils.isEmpty(str2)) {
            int length = str2.length();
            int i2 = f50195h;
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
                    i2 = f50195h + i2;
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
            String f = m23873f(th);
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
    public static java.lang.String m23873f(java.lang.Throwable r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.p407a.C16138j.m23873f(java.lang.Throwable):java.lang.String");
    }
}
