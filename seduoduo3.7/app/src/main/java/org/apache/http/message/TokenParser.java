package org.apache.http.message;

import java.util.BitSet;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class TokenParser {

    /* renamed from: a */
    public static final TokenParser f44125a = new TokenParser();

    /* renamed from: a */
    public static BitSet m636a(int... iArr) {
        BitSet bitSet = new BitSet();
        for (int i : iArr) {
            bitSet.set(i);
        }
        return bitSet;
    }

    /* renamed from: a */
    public static boolean m641a(char c) {
        return c == ' ' || c == '\t' || c == '\r' || c == '\n';
    }

    /* renamed from: b */
    public String m635b(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor, BitSet bitSet) {
        StringBuilder sb = new StringBuilder();
        loop0: while (true) {
            boolean z = false;
            while (!parserCursor.m645a()) {
                char charAt = charArrayBuffer.charAt(parserCursor.m643b());
                if (bitSet != null && bitSet.get(charAt)) {
                    break loop0;
                } else if (m641a(charAt)) {
                    m640a(charArrayBuffer, parserCursor);
                    z = true;
                } else if (charAt == '\"') {
                    if (z && sb.length() > 0) {
                        sb.append(' ');
                    }
                    m639a(charArrayBuffer, parserCursor, sb);
                } else {
                    if (z && sb.length() > 0) {
                        sb.append(' ');
                    }
                    m634b(charArrayBuffer, parserCursor, bitSet, sb);
                }
            }
            break loop0;
        }
        return sb.toString();
    }

    /* renamed from: a */
    public String m638a(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor, BitSet bitSet) {
        StringBuilder sb = new StringBuilder();
        loop0: while (true) {
            boolean z = false;
            while (!parserCursor.m645a()) {
                char charAt = charArrayBuffer.charAt(parserCursor.m643b());
                if (bitSet != null && bitSet.get(charAt)) {
                    break loop0;
                } else if (m641a(charAt)) {
                    m640a(charArrayBuffer, parserCursor);
                    z = true;
                } else {
                    if (z && sb.length() > 0) {
                        sb.append(' ');
                    }
                    m637a(charArrayBuffer, parserCursor, bitSet, sb);
                }
            }
            break loop0;
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m640a(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) {
        int b = parserCursor.m643b();
        int c = parserCursor.m642c();
        for (int b2 = parserCursor.m643b(); b2 < c && m641a(charArrayBuffer.charAt(b2)); b2++) {
            b++;
        }
        parserCursor.m644a(b);
    }

    /* renamed from: b */
    public void m634b(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor, BitSet bitSet, StringBuilder sb) {
        int b = parserCursor.m643b();
        int c = parserCursor.m642c();
        for (int b2 = parserCursor.m643b(); b2 < c; b2++) {
            char charAt = charArrayBuffer.charAt(b2);
            if ((bitSet != null && bitSet.get(charAt)) || m641a(charAt) || charAt == '\"') {
                break;
            }
            b++;
            sb.append(charAt);
        }
        parserCursor.m644a(b);
    }

    /* renamed from: a */
    public void m637a(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor, BitSet bitSet, StringBuilder sb) {
        int b = parserCursor.m643b();
        int c = parserCursor.m642c();
        for (int b2 = parserCursor.m643b(); b2 < c; b2++) {
            char charAt = charArrayBuffer.charAt(b2);
            if ((bitSet != null && bitSet.get(charAt)) || m641a(charAt)) {
                break;
            }
            b++;
            sb.append(charAt);
        }
        parserCursor.m644a(b);
    }

    /* renamed from: a */
    public void m639a(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor, StringBuilder sb) {
        if (!parserCursor.m645a()) {
            int b = parserCursor.m643b();
            int b2 = parserCursor.m643b();
            int c = parserCursor.m642c();
            if (charArrayBuffer.charAt(b) == '\"') {
                int i = b + 1;
                int i2 = b2 + 1;
                boolean z = false;
                while (true) {
                    if (i2 >= c) {
                        break;
                    }
                    char charAt = charArrayBuffer.charAt(i2);
                    if (z) {
                        if (!(charAt == '\"' || charAt == '\\')) {
                            sb.append('\\');
                        }
                        sb.append(charAt);
                        z = false;
                    } else if (charAt == '\"') {
                        i++;
                        break;
                    } else if (charAt == '\\') {
                        z = true;
                    } else if (!(charAt == '\r' || charAt == '\n')) {
                        sb.append(charAt);
                    }
                    i2++;
                    i++;
                }
                parserCursor.m644a(i);
            }
        }
    }
}
