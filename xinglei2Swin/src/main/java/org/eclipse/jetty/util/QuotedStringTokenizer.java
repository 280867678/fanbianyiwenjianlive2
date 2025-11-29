package org.eclipse.jetty.util;

import com.seven.movie.common.utils.IOUtils;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.text.Typography;

public class QuotedStringTokenizer extends StringTokenizer {
    private static final String __delim = "\t\n\r";
    private static final char[] escapes = new char[32];
    private String _delim;
    private boolean _double;
    private boolean _hasToken;
    private int _i;
    private int _lastStart;
    private boolean _returnDelimiters;
    private boolean _returnQuotes;
    private boolean _single;
    private String _string;
    private StringBuffer _token;

    private static boolean isValidEscaping(char c) {
        if (!(c == 'n' || c == 'r' || c == 't' || c == 'f' || c == 'b' || c == IOUtils.DIR_SEPARATOR_WINDOWS || c == IOUtils.DIR_SEPARATOR_UNIX || c == Typography.quote)) {
            if (c != 'u') {
                return false;
            }
        }
        return true;
    }

    public int countTokens() {
        return -1;
    }

    public QuotedStringTokenizer(String str, String str2, boolean z, boolean z2) {
        super("");
        this._delim = __delim;
        this._returnQuotes = false;
        this._returnDelimiters = false;
        this._hasToken = false;
        this._i = 0;
        this._lastStart = 0;
        this._double = true;
        this._single = true;
        this._string = str;
        if (str2 != null) {
            this._delim = str2;
        }
        this._returnDelimiters = z;
        this._returnQuotes = z2;
        if (this._delim.indexOf(39) >= null || this._delim.indexOf(34) >= null) {
            str2 = new StringBuilder();
            str2.append("Can't use quotes as delimiters: ");
            str2.append(this._delim);
            throw new Error(str2.toString());
        }
        this._token = new StringBuffer(this._string.length() > true ? 512 : this._string.length() / 2);
    }

    public QuotedStringTokenizer(String str, String str2, boolean z) {
        this(str, str2, z, false);
    }

    public QuotedStringTokenizer(String str, String str2) {
        this(str, str2, false, false);
    }

    public QuotedStringTokenizer(String str) {
        this(str, null, false, false);
    }

    public boolean hasMoreTokens() {
        if (this._hasToken) {
            return true;
        }
        this._lastStart = this._i;
        Object obj = null;
        loop0:
        while (true) {
            Object obj2 = null;
            while (this._i < this._string.length()) {
                String str = this._string;
                int i = this._i;
                this._i = i + 1;
                char charAt = str.charAt(i);
                if (obj != null) {
                    if (obj != 1) {
                        if (obj == 2) {
                            this._hasToken = true;
                            if (obj2 != null) {
                                this._token.append(charAt);
                            } else if (charAt == '\'') {
                                if (this._returnQuotes) {
                                    this._token.append(charAt);
                                }
                                obj = 1;
                            } else if (charAt != IOUtils.DIR_SEPARATOR_WINDOWS) {
                                this._token.append(charAt);
                            } else if (this._returnQuotes) {
                                this._token.append(charAt);
                            }
                        } else if (obj == 3) {
                            this._hasToken = true;
                            if (obj2 != null) {
                                this._token.append(charAt);
                            } else if (charAt == Typography.quote) {
                                if (this._returnQuotes) {
                                    this._token.append(charAt);
                                }
                                obj = 1;
                            } else if (charAt != IOUtils.DIR_SEPARATOR_WINDOWS) {
                                this._token.append(charAt);
                            } else if (this._returnQuotes) {
                                this._token.append(charAt);
                            }
                        }
                        obj2 = 1;
                    } else {
                        this._hasToken = true;
                        if (this._delim.indexOf(charAt) >= 0) {
                            break loop0;
                        } else if (charAt == '\'' && this._single) {
                            if (this._returnQuotes) {
                                this._token.append(charAt);
                            }
                        } else if (charAt == Typography.quote && this._double) {
                            if (this._returnQuotes) {
                                this._token.append(charAt);
                            }
                            obj = 3;
                        } else {
                            this._token.append(charAt);
                        }
                    }
                } else if (this._delim.indexOf(charAt) >= 0) {
                    if (this._returnDelimiters) {
                        this._token.append(charAt);
                        this._hasToken = true;
                        return true;
                    }
                } else if (charAt == '\'' && this._single) {
                    if (this._returnQuotes) {
                        this._token.append(charAt);
                    }
                } else if (charAt == Typography.quote && this._double) {
                    if (this._returnQuotes) {
                        this._token.append(charAt);
                    }
                    obj = 3;
                } else {
                    this._token.append(charAt);
                    this._hasToken = true;
                    obj = 1;
                }
                obj = 2;
            }
            return this._hasToken;
        }
        if (this._returnDelimiters) {
            this._i--;
        }
        return this._hasToken;
    }

    public String nextToken() throws NoSuchElementException {
        if (hasMoreTokens()) {
            StringBuffer stringBuffer = this._token;
            if (stringBuffer != null) {
                String stringBuffer2 = stringBuffer.toString();
                this._token.setLength(0);
                this._hasToken = false;
                return stringBuffer2;
            }
        }
        throw new NoSuchElementException();
    }

    public String nextToken(String str) throws NoSuchElementException {
        this._delim = str;
        this._i = this._lastStart;
        this._token.setLength(0);
        this._hasToken = false;
        return nextToken();
    }

    public boolean hasMoreElements() {
        return hasMoreTokens();
    }

    public Object nextElement() throws NoSuchElementException {
        return nextToken();
    }

    public static String quoteIfNeeded(String str, String str2) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "\"\"";
        }
        int i = 0;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != IOUtils.DIR_SEPARATOR_WINDOWS && charAt != Typography.quote && charAt != '\'' && !Character.isWhitespace(charAt)) {
                if (str2.indexOf(charAt) < 0) {
                    i++;
                }
            }
            str2 = new StringBuffer(str.length() + 8);
            quote(str2, str);
            str = str2.toString();
        }
        return str;
    }

    public static String quote(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "\"\"";
        }
        Appendable stringBuffer = new StringBuffer(str.length() + 8);
        quote(stringBuffer, str);
        return stringBuffer.toString();
    }

    static {
        Arrays.fill(escapes, CharCompanionObject.MAX_VALUE);
        char[] cArr = escapes;
        cArr[8] = 'b';
        cArr[9] = 't';
        cArr[10] = 'n';
        cArr[12] = 'f';
        cArr[13] = 'r';
    }

    public static void quote(Appendable appendable, String str) {
        try {
            appendable.append(Typography.quote);
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt >= ' ') {
                    if (charAt == Typography.quote || charAt == IOUtils.DIR_SEPARATOR_WINDOWS) {
                        appendable.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                    }
                    appendable.append(charAt);
                } else {
                    char c = escapes[charAt];
                    if (c == CharCompanionObject.MAX_VALUE) {
                        appendable.append(IOUtils.DIR_SEPARATOR_WINDOWS).append('u').append('0').append('0');
                        if (charAt < '\u0010') {
                            appendable.append('0');
                        }
                        appendable.append(Integer.toString(charAt, 16));
                    } else {
                        appendable.append(IOUtils.DIR_SEPARATOR_WINDOWS).append(c);
                    }
                }
            }
            appendable.append(Typography.quote);
        } catch (Appendable appendable2) {
            throw new RuntimeException(appendable2);
        }
    }

    public static boolean quoteIfNeeded(Appendable appendable, String str, String str2) {
        for (int i = 0; i < str.length(); i++) {
            if (str2.indexOf(str.charAt(i)) >= 0) {
                quote(appendable, str);
                return true;
            }
        }
        try {
            appendable.append(str);
            return false;
        } catch (Appendable appendable2) {
            throw new RuntimeException(appendable2);
        }
    }

    public static String unquoteOnly(String str) {
        return unquoteOnly(str, false);
    }

    public static String unquoteOnly(String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.length() < 2) {
            return str;
        }
        char charAt = str.charAt(0);
        if (charAt == str.charAt(str.length() - 1)) {
            if (charAt == Typography.quote || charAt == '\'') {
                StringBuilder stringBuilder = new StringBuilder(str.length() - 2);
                Object obj = null;
                for (int i = 1; i < str.length() - 1; i++) {
                    char charAt2 = str.charAt(i);
                    if (obj != null) {
                        if (z && !isValidEscaping(charAt2)) {
                            stringBuilder.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                        }
                        stringBuilder.append(charAt2);
                        obj = null;
                    } else if (charAt2 == IOUtils.DIR_SEPARATOR_WINDOWS) {
                        obj = 1;
                    } else {
                        stringBuilder.append(charAt2);
                    }
                }
                str = stringBuilder.toString();
            }
        }
        return str;
    }

    public static String unquote(String str) {
        return unquote(str, false);
    }

    public static String unquote(String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.length() < 2) {
            return str;
        }
        char charAt = str.charAt(0);
        if (charAt == str.charAt(str.length() - 1)) {
            if (charAt == Typography.quote || charAt == '\'') {
                StringBuilder stringBuilder = new StringBuilder(str.length() - 2);
                int i = 1;
                Object obj = null;
                while (i < str.length() - 1) {
                    char charAt2 = str.charAt(i);
                    if (obj != null) {
                        if (charAt2 == Typography.quote) {
                            stringBuilder.append(Typography.quote);
                        } else if (charAt2 == IOUtils.DIR_SEPARATOR_UNIX) {
                            stringBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
                        } else if (charAt2 == IOUtils.DIR_SEPARATOR_WINDOWS) {
                            stringBuilder.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                        } else if (charAt2 == 'b') {
                            stringBuilder.append('\b');
                        } else if (charAt2 == 'f') {
                            stringBuilder.append('\f');
                        } else if (charAt2 == 'n') {
                            stringBuilder.append('\n');
                        } else if (charAt2 == 'r') {
                            stringBuilder.append('\r');
                        } else if (charAt2 == 't') {
                            stringBuilder.append('\t');
                        } else if (charAt2 != 'u') {
                            if (z && !isValidEscaping(charAt2)) {
                                stringBuilder.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                            }
                            stringBuilder.append(charAt2);
                        } else {
                            int i2 = i + 1;
                            int i3 = i2 + 1;
                            i = (TypeUtil.convertHexDigit((byte) str.charAt(i)) << 24) + (TypeUtil.convertHexDigit((byte) str.charAt(i2)) << 16);
                            i2 = i3 + 1;
                            i += TypeUtil.convertHexDigit((byte) str.charAt(i3)) << 8;
                            i3 = i2 + 1;
                            stringBuilder.append((char) (i + TypeUtil.convertHexDigit((byte) str.charAt(i2))));
                            i = i3;
                        }
                        obj = null;
                    } else if (charAt2 == IOUtils.DIR_SEPARATOR_WINDOWS) {
                        obj = 1;
                    } else {
                        stringBuilder.append(charAt2);
                    }
                    i++;
                }
                str = stringBuilder.toString();
            }
        }
        return str;
    }

    public boolean getDouble() {
        return this._double;
    }

    public void setDouble(boolean z) {
        this._double = z;
    }

    public boolean getSingle() {
        return this._single;
    }

    public void setSingle(boolean z) {
        this._single = z;
    }
}
