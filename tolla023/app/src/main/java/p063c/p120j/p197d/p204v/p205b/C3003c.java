package p063c.p120j.p197d.p204v.p205b;

import com.p385uc.crashsdk.export.LogType;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.p201u.C2983c;
import p063c.p120j.p197d.p201u.C2985e;

/* renamed from: c.j.d.v.b.c */
/* loaded from: classes.dex */
final class C3003c {

    /* renamed from: b */
    private static final char[] f12607b;

    /* renamed from: d */
    private static final char[] f12609d;

    /* renamed from: a */
    private static final char[] f12606a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* renamed from: c */
    private static final char[] f12608c = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* renamed from: e */
    private static final char[] f12610e = {'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};

    /* renamed from: c.j.d.v.b.c$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C3004a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12611a;

        static {
            int[] iArr = new int[EnumC3005b.values().length];
            f12611a = iArr;
            try {
                iArr[EnumC3005b.C40_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12611a[EnumC3005b.TEXT_ENCODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12611a[EnumC3005b.ANSIX12_ENCODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12611a[EnumC3005b.EDIFACT_ENCODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12611a[EnumC3005b.BASE256_ENCODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.d.v.b.c$b */
    /* loaded from: classes.dex */
    public enum EnumC3005b {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE
    }

    static {
        char[] cArr = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_'};
        f12607b = cArr;
        f12609d = cArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2985e m16582a(byte[] bArr) {
        C2983c c2983c = new C2983c(bArr);
        StringBuilder sb = new StringBuilder(100);
        StringBuilder sb2 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        EnumC3005b enumC3005b = EnumC3005b.ASCII_ENCODE;
        do {
            EnumC3005b enumC3005b2 = EnumC3005b.ASCII_ENCODE;
            if (enumC3005b == enumC3005b2) {
                enumC3005b = m16580c(c2983c, sb, sb2);
            } else {
                int i = C3004a.f12611a[enumC3005b.ordinal()];
                if (i == 1) {
                    m16578e(c2983c, sb);
                } else if (i == 2) {
                    m16576g(c2983c, sb);
                } else if (i == 3) {
                    m16581b(c2983c, sb);
                } else if (i == 4) {
                    m16577f(c2983c, sb);
                } else if (i != 5) {
                    throw C2961g.m16765a();
                } else {
                    m16579d(c2983c, sb, arrayList);
                }
                enumC3005b = enumC3005b2;
            }
            if (enumC3005b == EnumC3005b.PAD_ENCODE) {
                break;
            }
        } while (c2983c.m16670a() > 0);
        if (sb2.length() > 0) {
            sb.append((CharSequence) sb2);
        }
        String sb3 = sb.toString();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new C2985e(bArr, sb3, arrayList, null);
    }

    /* renamed from: b */
    private static void m16581b(C2983c c2983c, StringBuilder sb) {
        int m16667d;
        char c;
        int i;
        int[] iArr = new int[3];
        while (c2983c.m16670a() != 8 && (m16667d = c2983c.m16667d(8)) != 254) {
            m16575h(m16667d, c2983c.m16667d(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i3 == 0) {
                    c = '\r';
                } else if (i3 == 1) {
                    c = '*';
                } else if (i3 == 2) {
                    c = '>';
                } else if (i3 != 3) {
                    if (i3 < 14) {
                        i = i3 + 44;
                    } else if (i3 >= 40) {
                        throw C2961g.m16765a();
                    } else {
                        i = i3 + 51;
                    }
                    c = (char) i;
                } else {
                    c = ' ';
                }
                sb.append(c);
            }
            if (c2983c.m16670a() <= 0) {
                return;
            }
        }
    }

    /* renamed from: c */
    private static EnumC3005b m16580c(C2983c c2983c, StringBuilder sb, StringBuilder sb2) {
        String str;
        boolean z = false;
        do {
            int m16667d = c2983c.m16667d(8);
            if (m16667d == 0) {
                throw C2961g.m16765a();
            }
            if (m16667d > 128) {
                if (m16667d != 129) {
                    if (m16667d > 229) {
                        switch (m16667d) {
                            case 230:
                                return EnumC3005b.C40_ENCODE;
                            case 231:
                                return EnumC3005b.BASE256_ENCODE;
                            case 232:
                                sb.append((char) 29);
                                break;
                            case 233:
                            case 234:
                            case 241:
                                break;
                            case 235:
                                z = true;
                                break;
                            case 236:
                                str = "[)>\u001e05\u001d";
                                sb.append(str);
                                sb2.insert(0, "\u001e\u0004");
                                break;
                            case 237:
                                str = "[)>\u001e06\u001d";
                                sb.append(str);
                                sb2.insert(0, "\u001e\u0004");
                                break;
                            case 238:
                                return EnumC3005b.ANSIX12_ENCODE;
                            case 239:
                                return EnumC3005b.TEXT_ENCODE;
                            case 240:
                                return EnumC3005b.EDIFACT_ENCODE;
                            default:
                                if (m16667d != 254 || c2983c.m16670a() != 0) {
                                    throw C2961g.m16765a();
                                }
                                break;
                        }
                    } else {
                        int i = m16667d - 130;
                        if (i < 10) {
                            sb.append('0');
                        }
                        sb.append(i);
                    }
                } else {
                    return EnumC3005b.PAD_ENCODE;
                }
            } else {
                if (z) {
                    m16667d += 128;
                }
                sb.append((char) (m16667d - 1));
                return EnumC3005b.ASCII_ENCODE;
            }
        } while (c2983c.m16670a() > 0);
        return EnumC3005b.ASCII_ENCODE;
    }

    /* renamed from: d */
    private static void m16579d(C2983c c2983c, StringBuilder sb, Collection<byte[]> collection) {
        int m16668c = c2983c.m16668c() + 1;
        int i = m16668c + 1;
        int m16574i = m16574i(c2983c.m16667d(8), m16668c);
        if (m16574i == 0) {
            m16574i = c2983c.m16670a() / 8;
        } else if (m16574i >= 250) {
            m16574i = ((m16574i - 249) * 250) + m16574i(c2983c.m16667d(8), i);
            i++;
        }
        if (m16574i >= 0) {
            byte[] bArr = new byte[m16574i];
            int i2 = 0;
            while (i2 < m16574i) {
                if (c2983c.m16670a() < 8) {
                    throw C2961g.m16765a();
                }
                bArr[i2] = (byte) m16574i(c2983c.m16667d(8), i);
                i2++;
                i++;
            }
            collection.add(bArr);
            try {
                sb.append(new String(bArr, "ISO8859_1"));
                return;
            } catch (UnsupportedEncodingException e) {
                throw new IllegalStateException("Platform does not support required encoding: ".concat(String.valueOf(e)));
            }
        }
        throw C2961g.m16765a();
    }

    /* renamed from: e */
    private static void m16578e(C2983c c2983c, StringBuilder sb) {
        int m16667d;
        int i;
        char c;
        char c2;
        int[] iArr = new int[3];
        boolean z = false;
        int i2 = 0;
        while (c2983c.m16670a() != 8 && (m16667d = c2983c.m16667d(8)) != 254) {
            m16575h(m16667d, c2983c.m16667d(8), iArr);
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = iArr[i3];
                if (i2 != 0) {
                    if (i2 == 1) {
                        if (z) {
                            i = i4 + 128;
                            c2 = (char) i;
                            sb.append(c2);
                            z = false;
                        }
                        c = (char) i4;
                        sb.append(c);
                    } else if (i2 == 2) {
                        char[] cArr = f12607b;
                        if (i4 < cArr.length) {
                            c = cArr[i4];
                            if (z) {
                                c2 = (char) (c + 128);
                                sb.append(c2);
                                z = false;
                            }
                        } else if (i4 == 27) {
                            c = 29;
                        } else if (i4 != 30) {
                            throw C2961g.m16765a();
                        } else {
                            z = true;
                        }
                        sb.append(c);
                    } else if (i2 != 3) {
                        throw C2961g.m16765a();
                    } else {
                        if (z) {
                            i = i4 + 224;
                            c2 = (char) i;
                            sb.append(c2);
                            z = false;
                        } else {
                            i4 += 96;
                            c = (char) i4;
                            sb.append(c);
                        }
                    }
                    i2 = 0;
                } else if (i4 < 3) {
                    i2 = i4 + 1;
                } else {
                    char[] cArr2 = f12606a;
                    if (i4 >= cArr2.length) {
                        throw C2961g.m16765a();
                    }
                    char c3 = cArr2[i4];
                    if (z) {
                        sb.append((char) (c3 + 128));
                        z = false;
                    } else {
                        sb.append(c3);
                    }
                }
            }
            if (c2983c.m16670a() <= 0) {
                return;
            }
        }
    }

    /* renamed from: f */
    private static void m16577f(C2983c c2983c, StringBuilder sb) {
        while (c2983c.m16670a() > 16) {
            for (int i = 0; i < 4; i++) {
                int m16667d = c2983c.m16667d(6);
                if (m16667d == 31) {
                    int m16669b = 8 - c2983c.m16669b();
                    if (m16669b == 8) {
                        return;
                    }
                    c2983c.m16667d(m16669b);
                    return;
                }
                if ((m16667d & 32) == 0) {
                    m16667d |= 64;
                }
                sb.append((char) m16667d);
            }
            if (c2983c.m16670a() <= 0) {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
        if (r3 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
        r3 = (char) (r4 + 128);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004c, code lost:
        if (r3 != false) goto L19;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m16576g(C2983c c2983c, StringBuilder sb) {
        int m16667d;
        char c;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (c2983c.m16670a() != 8 && (m16667d = c2983c.m16667d(8)) != 254) {
            m16575h(m16667d, c2983c.m16667d(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = f12609d;
                            if (i3 < cArr.length) {
                                c = cArr[i3];
                            } else if (i3 == 27) {
                                c = 29;
                            } else if (i3 != 30) {
                                throw C2961g.m16765a();
                            } else {
                                z = true;
                            }
                            sb.append(c);
                        } else if (i != 3) {
                            throw C2961g.m16765a();
                        } else {
                            char[] cArr2 = f12610e;
                            if (i3 >= cArr2.length) {
                                throw C2961g.m16765a();
                            }
                            c = cArr2[i3];
                        }
                    } else if (z) {
                        char c2 = (char) (i3 + 128);
                        sb.append(c2);
                        z = false;
                    } else {
                        c = (char) i3;
                        sb.append(c);
                    }
                    i = 0;
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr3 = f12608c;
                    if (i3 >= cArr3.length) {
                        throw C2961g.m16765a();
                    }
                    char c3 = cArr3[i3];
                    if (z) {
                        sb.append((char) (c3 + 128));
                        z = false;
                    } else {
                        sb.append(c3);
                    }
                }
            }
            if (c2983c.m16670a() <= 0) {
                return;
            }
        }
    }

    /* renamed from: h */
    private static void m16575h(int i, int i2, int[] iArr) {
        int i3 = ((i << 8) + i2) - 1;
        int i4 = i3 / 1600;
        iArr[0] = i4;
        int i5 = i3 - (i4 * 1600);
        int i6 = i5 / 40;
        iArr[1] = i6;
        iArr[2] = i5 - (i6 * 40);
    }

    /* renamed from: i */
    private static int m16574i(int i, int i2) {
        int i3 = i - (((i2 * 149) % 255) + 1);
        return i3 >= 0 ? i3 : i3 + LogType.UNEXP;
    }
}
