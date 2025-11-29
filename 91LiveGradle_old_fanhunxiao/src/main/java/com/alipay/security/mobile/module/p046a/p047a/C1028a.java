package com.alipay.security.mobile.module.p046a.p047a;

/* renamed from: com.alipay.security.mobile.module.a.a.a */
public final class C1028a {

    /* renamed from: b */
    private static byte[] f1132b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0080 A[LOOP:0: B:1:0x000e->B:31:0x0080, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0049 A[EDGE_INSN: B:34:0x0049->B:16:0x0049 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0049 A[EDGE_INSN: B:35:0x0049->B:16:0x0049 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0049 A[EDGE_INSN: B:37:0x0049->B:16:0x0049 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0049 A[EDGE_INSN: B:38:0x0049->B:16:0x0049 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025 A[LOOP:2: B:8:0x0025->B:11:0x0032, LOOP_START, PHI: r5 
      PHI: (r5v1 int) = (r5v0 int), (r5v9 int) binds: [B:7:0x0023, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    public static byte[] m1475a(String str) {
        byte b;
        byte b2;
        byte b3;
        byte b4;
        StringBuffer stringBuffer = new StringBuffer();
        byte[] bytes = str.getBytes("US-ASCII");
        int length = bytes.length;
        int i = 0;
        loop0:
        while (i < length) {
            while (true) {
                int i2 = i + 1;
                b = f1132b[bytes[i]];
                if (i2 >= length || b != -1) {
                    if (b != -1) {
                        break;
                    }
                    while (true) {
                        int i3 = i2 + 1;
                        b2 = f1132b[bytes[i2]];
                        if (i3 >= length || b2 != -1) {
                            if (b2 != -1) {
                                break;
                            }
                            stringBuffer.append((char) ((b << 2) | ((b2 & 48) >>> 4)));
                            while (true) {
                                int i4 = i3 + 1;
                                byte b5 = bytes[i3];
                                if (b5 == 61) {
                                    break loop0;
                                }
                                b3 = f1132b[b5];
                                if (i4 >= length || b3 != -1) {
                                    if (b3 != -1) {
                                        break;
                                    }
                                    stringBuffer.append((char) (((b2 & 15) << 4) | ((b3 & 60) >>> 2)));
                                    while (true) {
                                        int i5 = i4 + 1;
                                        byte b6 = bytes[i4];
                                        if (b6 == 61) {
                                            break loop0;
                                        }
                                        b4 = f1132b[b6];
                                        if (i5 >= length || b4 != -1) {
                                            if (b4 != -1) {
                                                break;
                                            }
                                            stringBuffer.append((char) (b4 | ((b3 & 3) << 6)));
                                            i = i5;
                                        } else {
                                            i4 = i5;
                                        }
                                    }
                                    if (b4 != -1) {
                                    }
                                } else {
                                    i3 = i4;
                                }
                            }
                            if (b3 != -1) {
                            }
                        } else {
                            i2 = i3;
                        }
                    }
                    if (b2 != -1) {
                    }
                } else {
                    i = i2;
                }
            }
            if (b != -1) {
            }
        }
        return stringBuffer.toString().getBytes("iso8859-1");
    }
}
