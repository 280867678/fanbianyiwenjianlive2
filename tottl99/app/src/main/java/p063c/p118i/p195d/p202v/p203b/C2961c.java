package p063c.p118i.p195d.p202v.p203b;

import com.p381uc.crashsdk.export.LogType;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.p199u.C2941c;
import p063c.p118i.p195d.p199u.C2943e;

/* renamed from: c.i.d.v.b.c */
/* loaded from: classes.dex */
final class C2961c {

    /* renamed from: b */
    private static final char[] f12573b;

    /* renamed from: d */
    private static final char[] f12575d;

    /* renamed from: a */
    private static final char[] f12572a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* renamed from: c */
    private static final char[] f12574c = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* renamed from: e */
    private static final char[] f12576e = {'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};

    /* renamed from: c.i.d.v.b.c$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C2962a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12577a;

        static {
            int[] iArr = new int[EnumC2963b.values().length];
            f12577a = iArr;
            try {
                iArr[EnumC2963b.C40_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12577a[EnumC2963b.TEXT_ENCODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12577a[EnumC2963b.ANSIX12_ENCODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12577a[EnumC2963b.EDIFACT_ENCODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12577a[EnumC2963b.BASE256_ENCODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.d.v.b.c$b */
    /* loaded from: classes.dex */
    public enum EnumC2963b {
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
        f12573b = cArr;
        f12575d = cArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2943e m14146a(byte[] bArr) {
        C2941c c2941c = new C2941c(bArr);
        StringBuilder sb = new StringBuilder(100);
        StringBuilder sb2 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        EnumC2963b enumC2963b = EnumC2963b.ASCII_ENCODE;
        do {
            EnumC2963b enumC2963b2 = EnumC2963b.ASCII_ENCODE;
            if (enumC2963b == enumC2963b2) {
                enumC2963b = m14148c(c2941c, sb, sb2);
            } else {
                int i = C2962a.f12577a[enumC2963b.ordinal()];
                if (i == 1) {
                    m14150e(c2941c, sb);
                } else if (i == 2) {
                    m14152g(c2941c, sb);
                } else if (i == 3) {
                    m14147b(c2941c, sb);
                } else if (i == 4) {
                    m14151f(c2941c, sb);
                } else if (i != 5) {
                    throw C2919g.m13951a();
                } else {
                    m14149d(c2941c, sb, arrayList);
                }
                enumC2963b = enumC2963b2;
            }
            if (enumC2963b == EnumC2963b.PAD_ENCODE) {
                break;
            }
        } while (c2941c.mo10204a() > 0);
        if (sb2.length() > 0) {
            sb.append((CharSequence) sb2);
        }
        String sb3 = sb.toString();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new C2943e(bArr, sb3, arrayList, null);
    }

    /* renamed from: b */
    private static void m14147b(C2941c c2941c, StringBuilder sb) {
        int mo10207d;
        char c;
        int i;
        int[] iArr = new int[3];
        while (c2941c.mo10204a() != 8 && (mo10207d = c2941c.mo10207d(8)) != 254) {
            m14153h(mo10207d, c2941c.mo10207d(8), iArr);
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
                        throw C2919g.m13951a();
                    } else {
                        i = i3 + 51;
                    }
                    c = (char) i;
                } else {
                    c = ' ';
                }
                sb.append(c);
            }
            if (c2941c.mo10204a() <= 0) {
                return;
            }
        }
    }

    /* renamed from: c */
    private static EnumC2963b m14148c(C2941c c2941c, StringBuilder sb, StringBuilder sb2) {
        String str;
        boolean z = false;
        do {
            int mo10207d = c2941c.mo10207d(8);
            if (mo10207d == 0) {
                throw C2919g.m13951a();
            }
            if (mo10207d > 128) {
                if (mo10207d != 129) {
                    if (mo10207d > 229) {
                        switch (mo10207d) {
                            case 230:
                                return EnumC2963b.C40_ENCODE;
                            case 231:
                                return EnumC2963b.BASE256_ENCODE;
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
                                return EnumC2963b.ANSIX12_ENCODE;
                            case 239:
                                return EnumC2963b.TEXT_ENCODE;
                            case 240:
                                return EnumC2963b.EDIFACT_ENCODE;
                            default:
                                if (mo10207d != 254 || c2941c.mo10204a() != 0) {
                                    throw C2919g.m13951a();
                                }
                                break;
                        }
                    } else {
                        int i = mo10207d - 130;
                        if (i < 10) {
                            sb.append('0');
                        }
                        sb.append(i);
                    }
                } else {
                    return EnumC2963b.PAD_ENCODE;
                }
            } else {
                if (z) {
                    mo10207d += 128;
                }
                sb.append((char) (mo10207d - 1));
                return EnumC2963b.ASCII_ENCODE;
            }
        } while (c2941c.mo10204a() > 0);
        return EnumC2963b.ASCII_ENCODE;
    }

    /* renamed from: d */
    private static void m14149d(C2941c c2941c, StringBuilder sb, Collection<byte[]> collection) {
        int mo10206c = c2941c.mo10206c() + 1;
        int i = mo10206c + 1;
        int m14154i = m14154i(c2941c.mo10207d(8), mo10206c);
        if (m14154i == 0) {
            m14154i = c2941c.mo10204a() / 8;
        } else if (m14154i >= 250) {
            m14154i = ((m14154i - 249) * 250) + m14154i(c2941c.mo10207d(8), i);
            i++;
        }
        if (m14154i >= 0) {
            byte[] bArr = new byte[m14154i];
            int i2 = 0;
            while (i2 < m14154i) {
                if (c2941c.mo10204a() < 8) {
                    throw C2919g.m13951a();
                }
                bArr[i2] = (byte) m14154i(c2941c.mo10207d(8), i);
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
        throw C2919g.m13951a();
    }

    /* renamed from: e */
    private static void m14150e(C2941c c2941c, StringBuilder sb) {
        int mo10207d;
        int i;
        char c;
        char c2;
        int[] iArr = new int[3];
        boolean z = false;
        int i2 = 0;
        while (c2941c.mo10204a() != 8 && (mo10207d = c2941c.mo10207d(8)) != 254) {
            m14153h(mo10207d, c2941c.mo10207d(8), iArr);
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
                        char[] cArr = f12573b;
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
                            throw C2919g.m13951a();
                        } else {
                            z = true;
                        }
                        sb.append(c);
                    } else if (i2 != 3) {
                        throw C2919g.m13951a();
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
                    char[] cArr2 = f12572a;
                    if (i4 >= cArr2.length) {
                        throw C2919g.m13951a();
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
            if (c2941c.mo10204a() <= 0) {
                return;
            }
        }
    }

    /* renamed from: f */
    private static void m14151f(C2941c c2941c, StringBuilder sb) {
        while (c2941c.mo10204a() > 16) {
            for (int i = 0; i < 4; i++) {
                int mo10207d = c2941c.mo10207d(6);
                if (mo10207d == 31) {
                    int mo10205b = 8 - c2941c.mo10205b();
                    if (mo10205b == 8) {
                        return;
                    }
                    c2941c.mo10207d(mo10205b);
                    return;
                }
                if ((mo10207d & 32) == 0) {
                    mo10207d |= 64;
                }
                sb.append((char) mo10207d);
            }
            if (c2941c.mo10204a() <= 0) {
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
    private static void m14152g(C2941c c2941c, StringBuilder sb) {
        int mo10207d;
        char c;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (c2941c.mo10204a() != 8 && (mo10207d = c2941c.mo10207d(8)) != 254) {
            m14153h(mo10207d, c2941c.mo10207d(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = f12575d;
                            if (i3 < cArr.length) {
                                c = cArr[i3];
                            } else if (i3 == 27) {
                                c = 29;
                            } else if (i3 != 30) {
                                throw C2919g.m13951a();
                            } else {
                                z = true;
                            }
                            sb.append(c);
                        } else if (i != 3) {
                            throw C2919g.m13951a();
                        } else {
                            char[] cArr2 = f12576e;
                            if (i3 >= cArr2.length) {
                                throw C2919g.m13951a();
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
                    char[] cArr3 = f12574c;
                    if (i3 >= cArr3.length) {
                        throw C2919g.m13951a();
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
            if (c2941c.mo10204a() <= 0) {
                return;
            }
        }
    }

    /* renamed from: h */
    private static void m14153h(int i, int i2, int[] iArr) {
        int i3 = ((i << 8) + i2) - 1;
        int i4 = i3 / 1600;
        iArr[0] = i4;
        int i5 = i3 - (i4 * 1600);
        int i6 = i5 / 40;
        iArr[1] = i6;
        iArr[2] = i5 - (i6 * 40);
    }

    /* renamed from: i */
    private static int m14154i(int i, int i2) {
        int i3 = i - (((i2 * 149) % 255) + 1);
        return i3 >= 0 ? i3 : i3 + LogType.UNEXP;
    }
}
