package org.apache.http.client.utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import org.apache.http.Consts;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.entity.ContentType;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.message.ParserCursor;
import org.apache.http.message.TokenParser;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class URLEncodedUtils {

    /* renamed from: a */
    public static final BitSet f42773a = new BitSet(256);

    /* renamed from: b */
    public static final BitSet f42774b = new BitSet(256);

    /* renamed from: c */
    public static final BitSet f42775c = new BitSet(256);

    /* renamed from: d */
    public static final BitSet f42776d = new BitSet(256);

    /* renamed from: e */
    public static final BitSet f42777e = new BitSet(256);

    /* renamed from: f */
    public static final BitSet f42778f = new BitSet(256);

    /* renamed from: g */
    public static final BitSet f42779g = new BitSet(256);

    /* renamed from: h */
    public static final BitSet f42780h = new BitSet(256);

    /* renamed from: i */
    public static final BitSet f42781i = new BitSet(256);

    static {
        f42773a.set(47);
        for (int i = 97; i <= 122; i++) {
            f42774b.set(i);
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            f42774b.set(i2);
        }
        for (int i3 = 48; i3 <= 57; i3++) {
            f42774b.set(i3);
        }
        f42774b.set(95);
        f42774b.set(45);
        f42774b.set(46);
        f42774b.set(42);
        f42780h.or(f42774b);
        f42774b.set(33);
        f42774b.set(126);
        f42774b.set(39);
        f42774b.set(40);
        f42774b.set(41);
        f42775c.set(44);
        f42775c.set(59);
        f42775c.set(58);
        f42775c.set(36);
        f42775c.set(38);
        f42775c.set(43);
        f42775c.set(61);
        f42776d.or(f42774b);
        f42776d.or(f42775c);
        f42777e.or(f42774b);
        f42777e.set(59);
        f42777e.set(58);
        f42777e.set(64);
        f42777e.set(38);
        f42777e.set(61);
        f42777e.set(43);
        f42777e.set(36);
        f42777e.set(44);
        f42781i.or(f42777e);
        f42781i.set(47);
        f42779g.set(59);
        f42779g.set(47);
        f42779g.set(63);
        f42779g.set(58);
        f42779g.set(64);
        f42779g.set(38);
        f42779g.set(61);
        f42779g.set(43);
        f42779g.set(36);
        f42779g.set(44);
        f42779g.set(91);
        f42779g.set(93);
        f42778f.or(f42779g);
        f42778f.or(f42774b);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static List<NameValuePair> m1902a(HttpEntity httpEntity) throws IOException {
        Args.m475a(httpEntity, "HTTP entity");
        ContentType a = ContentType.m1736a(httpEntity);
        if (a == null || !a.m1731c().equalsIgnoreCase("application/x-www-form-urlencoded")) {
            return m1914a();
        }
        long contentLength = httpEntity.getContentLength();
        Args.m473a(contentLength <= 2147483647L, "HTTP entity is too large");
        Charset b = a.m1734b() != null ? a.m1734b() : HTTP.f44174a;
        InputStream content = httpEntity.getContent();
        if (content == null) {
            return m1914a();
        }
        try {
            CharArrayBuffer charArrayBuffer = new CharArrayBuffer(contentLength > 0 ? (int) contentLength : 1024);
            InputStreamReader inputStreamReader = new InputStreamReader(content, b);
            char[] cArr = new char[1024];
            while (true) {
                int read = inputStreamReader.read(cArr);
                if (read == -1) {
                    break;
                }
                charArrayBuffer.m446a(cArr, 0, read);
            }
            content.close();
            return charArrayBuffer.m442c() ? m1914a() : m1901a(charArrayBuffer, b, '&');
        } catch (Throwable th) {
            content.close();
            throw th;
        }
    }

    /* renamed from: b */
    public static List<String> m1900b(CharSequence charSequence) {
        return m1911a(charSequence, f42773a);
    }

    /* renamed from: c */
    public static String m1897c(String str, Charset charset) {
        return m1906a(str, charset, f42776d, false);
    }

    /* renamed from: d */
    public static String m1896d(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = Consts.f42554a;
        }
        return m1906a(str, charset, f42780h, true);
    }

    /* renamed from: e */
    public static List<NameValuePair> m1895e(String str, Charset charset) {
        if (str == null) {
            return m1914a();
        }
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.m450a(str);
        return m1901a(charArrayBuffer, charset, '&', ';');
    }

    /* renamed from: b */
    public static String m1899b(Iterable<String> iterable, Charset charset) {
        Args.m475a(iterable, "Segments");
        StringBuilder sb = new StringBuilder();
        for (String str : iterable) {
            sb.append('/');
            sb.append(m1906a(str, charset, f42777e, false));
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static String m1898b(String str, Charset charset) {
        return m1906a(str, charset, f42778f, false);
    }

    /* renamed from: a */
    public static List<NameValuePair> m1901a(CharArrayBuffer charArrayBuffer, Charset charset, char... cArr) {
        Args.m475a(charArrayBuffer, "Char array buffer");
        TokenParser tokenParser = TokenParser.f44125a;
        BitSet bitSet = new BitSet();
        for (char c : cArr) {
            bitSet.set(c);
        }
        ParserCursor parserCursor = new ParserCursor(0, charArrayBuffer.length());
        ArrayList arrayList = new ArrayList();
        while (!parserCursor.m645a()) {
            bitSet.set(61);
            String a = tokenParser.m638a(charArrayBuffer, parserCursor, bitSet);
            String str = null;
            if (!parserCursor.m645a()) {
                char charAt = charArrayBuffer.charAt(parserCursor.m643b());
                parserCursor.m644a(parserCursor.m643b() + 1);
                if (charAt == '=') {
                    bitSet.clear(61);
                    str = tokenParser.m638a(charArrayBuffer, parserCursor, bitSet);
                    if (!parserCursor.m645a()) {
                        parserCursor.m644a(parserCursor.m643b() + 1);
                    }
                }
            }
            if (!a.isEmpty()) {
                arrayList.add(new BasicNameValuePair(m1907a(a, charset), m1907a(str, charset)));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static List<String> m1911a(CharSequence charSequence, BitSet bitSet) {
        ParserCursor parserCursor = new ParserCursor(0, charSequence.length());
        if (parserCursor.m645a()) {
            return Collections.emptyList();
        }
        if (bitSet.get(charSequence.charAt(parserCursor.m643b()))) {
            parserCursor.m644a(parserCursor.m643b() + 1);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        while (!parserCursor.m645a()) {
            char charAt = charSequence.charAt(parserCursor.m643b());
            if (bitSet.get(charAt)) {
                arrayList.add(sb.toString());
                sb.setLength(0);
            } else {
                sb.append(charAt);
            }
            parserCursor.m644a(parserCursor.m643b() + 1);
        }
        arrayList.add(sb.toString());
        return arrayList;
    }

    /* renamed from: a */
    public static List<String> m1912a(CharSequence charSequence, Charset charset) {
        Args.m475a(charSequence, "Char sequence");
        List<String> b = m1900b(charSequence);
        for (int i = 0; i < b.size(); i++) {
            b.set(i, m1905a(b.get(i), charset != null ? charset : Consts.f42554a, false));
        }
        return b;
    }

    /* renamed from: a */
    public static List<String> m1913a(CharSequence charSequence) {
        return m1912a(charSequence, Consts.f42554a);
    }

    /* renamed from: a */
    public static String m1903a(List<? extends NameValuePair> list, String str) {
        return m1904a(list, '&', str);
    }

    /* renamed from: a */
    public static String m1904a(List<? extends NameValuePair> list, char c, String str) {
        StringBuilder sb = new StringBuilder();
        for (NameValuePair nameValuePair : list) {
            String a = m1908a(nameValuePair.getName(), str);
            String a2 = m1908a(nameValuePair.getValue(), str);
            if (sb.length() > 0) {
                sb.append(c);
            }
            sb.append(a);
            if (a2 != null) {
                sb.append("=");
                sb.append(a2);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m1909a(Iterable<? extends NameValuePair> iterable, Charset charset) {
        return m1910a(iterable, '&', charset);
    }

    /* renamed from: a */
    public static String m1910a(Iterable<? extends NameValuePair> iterable, char c, Charset charset) {
        Args.m475a(iterable, "Parameters");
        StringBuilder sb = new StringBuilder();
        for (NameValuePair nameValuePair : iterable) {
            String d = m1896d(nameValuePair.getName(), charset);
            String d2 = m1896d(nameValuePair.getValue(), charset);
            if (sb.length() > 0) {
                sb.append(c);
            }
            sb.append(d);
            if (d2 != null) {
                sb.append("=");
                sb.append(d2);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static List<NameValuePair> m1914a() {
        return new ArrayList(0);
    }

    /* renamed from: a */
    public static String m1906a(String str, Charset charset, BitSet bitSet, boolean z) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ByteBuffer encode = charset.encode(str);
        while (encode.hasRemaining()) {
            int i = encode.get() & 255;
            if (bitSet.get(i)) {
                sb.append((char) i);
            } else if (!z || i != 32) {
                sb.append("%");
                char upperCase = Character.toUpperCase(Character.forDigit((i >> 4) & 15, 16));
                char upperCase2 = Character.toUpperCase(Character.forDigit(i & 15, 16));
                sb.append(upperCase);
                sb.append(upperCase2);
            } else {
                sb.append('+');
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m1905a(String str, Charset charset, boolean z) {
        if (str == null) {
            return null;
        }
        ByteBuffer allocate = ByteBuffer.allocate(str.length());
        CharBuffer wrap = CharBuffer.wrap(str);
        while (wrap.hasRemaining()) {
            char c = wrap.get();
            if (c == '%' && wrap.remaining() >= 2) {
                char c2 = wrap.get();
                char c3 = wrap.get();
                int digit = Character.digit(c2, 16);
                int digit2 = Character.digit(c3, 16);
                if (digit == -1 || digit2 == -1) {
                    allocate.put((byte) 37);
                    allocate.put((byte) c2);
                    allocate.put((byte) c3);
                } else {
                    allocate.put((byte) ((digit << 4) + digit2));
                }
            } else if (!z || c != '+') {
                allocate.put((byte) c);
            } else {
                allocate.put((byte) 32);
            }
        }
        allocate.flip();
        return charset.decode(allocate).toString();
    }

    /* renamed from: a */
    public static String m1907a(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = Consts.f42554a;
        }
        return m1905a(str, charset, true);
    }

    /* renamed from: a */
    public static String m1908a(String str, String str2) {
        if (str == null) {
            return null;
        }
        return m1906a(str, str2 != null ? Charset.forName(str2) : Consts.f42554a, f42780h, true);
    }
}
