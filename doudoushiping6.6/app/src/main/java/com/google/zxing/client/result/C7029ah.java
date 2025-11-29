package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;
import com.tencent.rtmp.TXLiveConstants;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.ah */
/* loaded from: classes4.dex */
public final class C7029ah extends AbstractC7050t {

    /* renamed from: b */
    private static final Pattern f23119b = Pattern.compile("[IOQ]");

    /* renamed from: c */
    private static final Pattern f23120c = Pattern.compile("[A-Z0-9]{17}");

    /* renamed from: a */
    public C7028ag mo46827b(C7107k kVar) {
        if (kVar.m46548e() != BarcodeFormat.CODE_39) {
            return null;
        }
        String trim = f23119b.matcher(kVar.m46555a()).replaceAll("").trim();
        if (!f23120c.matcher(trim).matches()) {
            return null;
        }
        try {
            if (!m46953a(trim)) {
                return null;
            }
            String substring = trim.substring(0, 3);
            return new C7028ag(trim, substring, trim.substring(3, 9), trim.substring(9, 17), m46950b((CharSequence) substring), trim.substring(3, 8), m46949c(trim.charAt(9)), trim.charAt(10), trim.substring(11));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m46953a(CharSequence charSequence) {
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            int i3 = i + 1;
            i2 += m46955a(i3) * m46952b(charSequence.charAt(i));
            i = i3;
        }
        return charSequence.charAt(8) == m46951b(i2 % 11);
    }

    /* renamed from: b */
    private static int m46952b(char c) {
        if (c >= 'A' && c <= 'I') {
            return (c - 'A') + 1;
        }
        if (c >= 'J' && c <= 'R') {
            return (c - 'J') + 1;
        }
        if (c >= 'S' && c <= 'Z') {
            return (c - 'S') + 2;
        }
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    private static int m46955a(int i) {
        if (i > 0 && i <= 7) {
            return 9 - i;
        }
        if (i == 8) {
            return 10;
        }
        if (i == 9) {
            return 0;
        }
        if (i >= 10 && i <= 17) {
            return 19 - i;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: b */
    private static char m46951b(int i) {
        if (i < 10) {
            return (char) (i + 48);
        }
        if (i == 10) {
            return 'X';
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: c */
    private static int m46949c(char c) {
        if (c >= 'E' && c <= 'H') {
            return (c - 'E') + 1984;
        }
        if (c >= 'J' && c <= 'N') {
            return (c - 'J') + 1988;
        }
        if (c == 'P') {
            return 1993;
        }
        if (c >= 'R' && c <= 'T') {
            return (c - 'R') + 1994;
        }
        if (c >= 'V' && c <= 'Y') {
            return (c - 'V') + 1997;
        }
        if (c >= '1' && c <= '9') {
            return (c - '1') + TXLiveConstants.PLAY_EVT_CONNECT_SUCC;
        }
        if (c >= 'A' && c <= 'D') {
            return (c - 'A') + TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: b */
    private static String m46950b(CharSequence charSequence) {
        char charAt = charSequence.charAt(0);
        char charAt2 = charSequence.charAt(1);
        if (charAt != '9') {
            if (charAt != 'S') {
                if (charAt != 'Z') {
                    switch (charAt) {
                        case '1':
                        case '4':
                        case '5':
                            return "US";
                        case '2':
                            return "CA";
                        case '3':
                            if (charAt2 < 'A' || charAt2 > 'W') {
                                return null;
                            }
                            return "MX";
                        default:
                            switch (charAt) {
                                case 'J':
                                    if (charAt2 < 'A' || charAt2 > 'T') {
                                        return null;
                                    }
                                    return "JP";
                                case 'K':
                                    if (charAt2 < 'L' || charAt2 > 'R') {
                                        return null;
                                    }
                                    return "KO";
                                case 'L':
                                    return "CN";
                                case 'M':
                                    if (charAt2 < 'A' || charAt2 > 'E') {
                                        return null;
                                    }
                                    return "IN";
                                default:
                                    switch (charAt) {
                                        case 'V':
                                            if (charAt2 >= 'F' && charAt2 <= 'R') {
                                                return "FR";
                                            }
                                            if (charAt2 < 'S' || charAt2 > 'W') {
                                                return null;
                                            }
                                            return "ES";
                                        case 'W':
                                            return "DE";
                                        case 'X':
                                            if (charAt2 == '0') {
                                                return "RU";
                                            }
                                            if (charAt2 < '3' || charAt2 > '9') {
                                                return null;
                                            }
                                            return "RU";
                                        default:
                                            return null;
                                    }
                            }
                    }
                } else if (charAt2 < 'A' || charAt2 > 'R') {
                    return null;
                } else {
                    return "IT";
                }
            } else if (charAt2 >= 'A' && charAt2 <= 'M') {
                return "UK";
            } else {
                if (charAt2 < 'N' || charAt2 > 'T') {
                    return null;
                }
                return "DE";
            }
        } else if (charAt2 >= 'A' && charAt2 <= 'E') {
            return "BR";
        } else {
            if (charAt2 < '3' || charAt2 > '9') {
                return null;
            }
            return "BR";
        }
    }
}
