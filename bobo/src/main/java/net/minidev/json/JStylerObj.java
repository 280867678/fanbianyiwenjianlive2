package net.minidev.json;

import com.amazonaws.services.s3.internal.Constants;
import java.io.IOException;

/* access modifiers changed from: package-private */
public class JStylerObj {
    public static final Escape4Web ESCAPE4Web = new Escape4Web(null);
    public static final EscapeLT ESCAPE_LT = new EscapeLT(null);
    public static final MPAgressive MP_AGGRESIVE = new MPAgressive(null);
    public static final MPSimple MP_SIMPLE = new MPSimple(null);
    public static final MPTrue MP_TRUE = new MPTrue(null);

    public interface MustProtect {
        boolean mustBeProtect(String str);
    }

    public interface StringProtector {
        void escape(String str, Appendable appendable);
    }

    public static boolean isSpace(char c) {
        return c == '\r' || c == '\n' || c == '\t' || c == ' ';
    }

    public static boolean isSpecial(char c) {
        return c == '{' || c == '[' || c == ',' || c == '}' || c == ']' || c == ':' || c == '\'' || c == '\"';
    }

    public static boolean isSpecialChar(char c) {
        return c == '\b' || c == '\f' || c == '\n';
    }

    public static boolean isSpecialClose(char c) {
        return c == '}' || c == ']' || c == ',' || c == ':';
    }

    public static boolean isSpecialOpen(char c) {
        return c == '{' || c == '[' || c == ',' || c == ':';
    }

    public static boolean isUnicode(char c) {
        if (c >= 0 && c <= 31) {
            return true;
        }
        if (c < 127 || c > 159) {
            return c >= 8192 && c <= 8447;
        }
        return true;
    }

    JStylerObj() {
    }

    /* access modifiers changed from: private */
    public static class MPTrue implements MustProtect {
        @Override // net.minidev.json.JStylerObj.MustProtect
        public boolean mustBeProtect(String str) {
            return true;
        }

        private MPTrue() {
        }

        /* synthetic */ MPTrue(MPTrue mPTrue) {
            this();
        }
    }

    /* access modifiers changed from: private */
    public static class MPSimple implements MustProtect {
        private MPSimple() {
        }

        /* synthetic */ MPSimple(MPSimple mPSimple) {
            this();
        }

        @Override // net.minidev.json.JStylerObj.MustProtect
        public boolean mustBeProtect(String str) {
            if (str == null) {
                return false;
            }
            int length = str.length();
            if (length == 0 || str.trim() != str) {
                return true;
            }
            char charAt = str.charAt(0);
            if ((charAt >= '0' && charAt <= '9') || charAt == '-') {
                return true;
            }
            for (int i = 0; i < length; i++) {
                char charAt2 = str.charAt(i);
                if (JStylerObj.isSpace(charAt2) || JStylerObj.isSpecial(charAt2) || JStylerObj.isSpecialChar(charAt2) || JStylerObj.isUnicode(charAt2)) {
                    return true;
                }
            }
            return JStylerObj.isKeyword(str);
        }
    }

    /* access modifiers changed from: private */
    public static class MPAgressive implements MustProtect {
        private MPAgressive() {
        }

        /* synthetic */ MPAgressive(MPAgressive mPAgressive) {
            this();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:31:0x0055, code lost:
            if (r7 == '.') goto L_0x0057;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x0057, code lost:
            r3 = r3 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x0059, code lost:
            if (r3 < r1) goto L_0x005c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x005c, code lost:
            r7 = r10.charAt(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x0060, code lost:
            if (r7 < '0') goto L_0x0064;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x0062, code lost:
            if (r7 <= '9') goto L_0x0057;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x0064, code lost:
            if (r3 != r1) goto L_0x0067;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x0066, code lost:
            return true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x0069, code lost:
            if (r7 == 'E') goto L_0x006f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x006d, code lost:
            if (r7 != 'e') goto L_0x0083;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x006f, code lost:
            r3 = r3 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x0071, code lost:
            if (r3 != r1) goto L_0x0074;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x0073, code lost:
            return false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x0074, code lost:
            r7 = r10.charAt(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x007a, code lost:
            if (r7 == '+') goto L_0x007e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x007c, code lost:
            if (r7 != '-') goto L_0x0083;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x007e, code lost:
            r3 = r3 + 1;
            r10.charAt(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:0x0083, code lost:
            if (r3 != r1) goto L_0x0086;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:0x0085, code lost:
            return false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x0086, code lost:
            if (r3 < r1) goto L_0x0089;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x0089, code lost:
            r4 = r10.charAt(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:54:0x008d, code lost:
            if (r4 < '0') goto L_0x0095;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:0x008f, code lost:
            if (r4 <= '9') goto L_0x0092;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:56:0x0092, code lost:
            r3 = r3 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:57:0x0095, code lost:
            if (r3 != r1) goto L_0x0098;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:0x0097, code lost:
            return true;
         */
        @Override // net.minidev.json.JStylerObj.MustProtect
        public boolean mustBeProtect(String str) {
            if (str == null) {
                return false;
            }
            int length = str.length();
            if (length == 0 || str.trim() != str) {
                return true;
            }
            char charAt = str.charAt(0);
            if (!JStylerObj.isSpecial(charAt) && !JStylerObj.isUnicode(charAt)) {
                for (int i = 1; i < length; i++) {
                    char charAt2 = str.charAt(i);
                    if (!JStylerObj.isSpecialClose(charAt2) && !JStylerObj.isUnicode(charAt2)) {
                    }
                }
                if (JStylerObj.isKeyword(str)) {
                    return true;
                }
                char charAt3 = str.charAt(0);
                if ((charAt3 >= '0' && charAt3 <= '9') || charAt3 == '-') {
                    char c = charAt3;
                    int i2 = 1;
                    while (i2 < length) {
                        c = str.charAt(i2);
                        if (c < '0' || c > '9') {
                            break;
                        }
                        i2++;
                    }
                    if (i2 == length) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
    }

    public static boolean isKeyword(String str) {
        if (str.length() < 3) {
            return false;
        }
        char charAt = str.charAt(0);
        if (charAt == 'n') {
            return str.equals(Constants.NULL_VERSION_ID);
        }
        if (charAt == 't') {
            return str.equals("true");
        }
        if (charAt == 'f') {
            return str.equals("false");
        }
        if (charAt == 'N') {
            return str.equals("NaN");
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static class EscapeLT implements StringProtector {
        private EscapeLT() {
        }

        /* synthetic */ EscapeLT(EscapeLT escapeLT) {
            this();
        }

        @Override // net.minidev.json.JStylerObj.StringProtector
        public void escape(String str, Appendable appendable) {
            try {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (charAt == '\f') {
                        appendable.append("\\f");
                    } else if (charAt == '\r') {
                        appendable.append("\\r");
                    } else if (charAt == '\"') {
                        appendable.append("\\\"");
                    } else if (charAt != '\\') {
                        switch (charAt) {
                            case '\b':
                                appendable.append("\\b");
                                continue;
                            case '\t':
                                appendable.append("\\t");
                                continue;
                            case '\n':
                                appendable.append("\\n");
                                continue;
                            default:
                                if ((charAt < 0 || charAt > 31) && ((charAt < 127 || charAt > 159) && (charAt < 8192 || charAt > 8447))) {
                                    appendable.append(charAt);
                                    break;
                                } else {
                                    appendable.append("\\u");
                                    appendable.append("0123456789ABCDEF".charAt((charAt >> '\f') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((charAt >> '\b') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((charAt >> 4) & 15));
                                    appendable.append("0123456789ABCDEF".charAt((charAt >> 0) & 15));
                                    continue;
                                }
                        }
                    } else {
                        appendable.append("\\\\");
                    }
                }
            } catch (IOException unused) {
                throw new RuntimeException("Impossible Exeption");
            }
        }
    }

    /* access modifiers changed from: private */
    public static class Escape4Web implements StringProtector {
        private Escape4Web() {
        }

        /* synthetic */ Escape4Web(Escape4Web escape4Web) {
            this();
        }

        @Override // net.minidev.json.JStylerObj.StringProtector
        public void escape(String str, Appendable appendable) {
            try {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (charAt == '\f') {
                        appendable.append("\\f");
                    } else if (charAt == '\r') {
                        appendable.append("\\r");
                    } else if (charAt == '\"') {
                        appendable.append("\\\"");
                    } else if (charAt == '/') {
                        appendable.append("\\/");
                    } else if (charAt != '\\') {
                        switch (charAt) {
                            case '\b':
                                appendable.append("\\b");
                                continue;
                            case '\t':
                                appendable.append("\\t");
                                continue;
                            case '\n':
                                appendable.append("\\n");
                                continue;
                            default:
                                if ((charAt < 0 || charAt > 31) && ((charAt < 127 || charAt > 159) && (charAt < 8192 || charAt > 8447))) {
                                    appendable.append(charAt);
                                    break;
                                } else {
                                    appendable.append("\\u");
                                    appendable.append("0123456789ABCDEF".charAt((charAt >> '\f') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((charAt >> '\b') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((charAt >> 4) & 15));
                                    appendable.append("0123456789ABCDEF".charAt((charAt >> 0) & 15));
                                    continue;
                                }
                        }
                    } else {
                        appendable.append("\\\\");
                    }
                }
            } catch (IOException unused) {
                throw new RuntimeException("Impossible Error");
            }
        }
    }
}
