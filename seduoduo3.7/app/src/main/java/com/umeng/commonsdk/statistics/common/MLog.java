package com.umeng.commonsdk.statistics.common;

import android.text.TextUtils;
import android.util.Log;
import java.util.Formatter;

/* loaded from: classes2.dex */
public class MLog {

    /* renamed from: a */
    public static boolean f34760a = false;

    /* renamed from: b */
    public static String f34761b = "MobclickAgent";

    /* renamed from: c */
    public static int f34762c = 2000;

    /* renamed from: a */
    public static void m6629a(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m6626b(f34761b, new Formatter().format(str, objArr).toString(), null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m6626b(str, str2, null);
        } catch (Throwable th) {
            m6628a(th);
        }
    }

    /* renamed from: b */
    public static void m6624b(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m6621c(f34761b, new Formatter().format(str, objArr).toString(), null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m6621c(str, str2, null);
        } catch (Throwable th) {
            m6628a(th);
        }
    }

    /* renamed from: c */
    public static void m6619c(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m6617d(f34761b, new Formatter().format(str, objArr).toString(), null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m6617d(str, str2, null);
        } catch (Throwable th) {
            m6628a(th);
        }
    }

    /* renamed from: d */
    public static void m6618d(String str) {
        m6617d(f34761b, str, null);
    }

    /* renamed from: d */
    public static void m6617d(String str, String str2, Throwable th) {
        if (f34760a) {
            m6633a(4, str, str2, th);
        }
    }

    /* renamed from: a */
    public static void m6628a(Throwable th) {
        m6626b(f34761b, null, th);
    }

    /* renamed from: b */
    public static void m6625b(String str, Throwable th) {
        m6621c(f34761b, str, th);
    }

    /* renamed from: c */
    public static void m6620c(String str, Throwable th) {
        m6617d(f34761b, str, th);
    }

    /* renamed from: a */
    public static void m6630a(String str, Throwable th) {
        m6626b(f34761b, str, th);
    }

    /* renamed from: b */
    public static void m6627b(String str) {
        m6626b(f34761b, str, null);
    }

    /* renamed from: c */
    public static void m6622c(String str) {
        m6621c(f34761b, str, null);
    }

    /* renamed from: a */
    public static void m6632a(String str) {
        m6631a(f34761b, str, null);
    }

    /* renamed from: b */
    public static void m6626b(String str, String str2, Throwable th) {
        if (f34760a) {
            m6633a(5, str, str2, th);
        }
    }

    /* renamed from: c */
    public static void m6621c(String str, String str2, Throwable th) {
        if (f34760a) {
            m6633a(3, str, str2, th);
        }
    }

    /* renamed from: a */
    public static void m6631a(String str, String str2, Throwable th) {
        if (f34760a) {
            m6633a(2, str, str2, th);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:8:0x001f
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: b */
    public static java.lang.String m6623b(java.lang.Throwable r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.common.MLog.m6623b(java.lang.Throwable):java.lang.String");
    }

    /* renamed from: a */
    public static void m6633a(int i, String str, String str2, Throwable th) {
        if (!TextUtils.isEmpty(str2)) {
            int length = str2.length();
            int i2 = f34762c;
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
                    i2 = f34762c + i2;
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
            String b = m6623b(th);
            if (TextUtils.isEmpty(b)) {
                return;
            }
            if (i == 1) {
                Log.v(str, b);
            } else if (i == 2) {
                Log.d(str, b);
            } else if (i == 3) {
                Log.i(str, b);
            } else if (i == 4) {
                Log.w(str, b);
            } else if (i == 5) {
                Log.e(str, b);
            }
        }
    }
}
