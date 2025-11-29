package org.eclipse.jetty.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Map;
import kotlin.UByte;
import kotlin.text.Typography;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.eclipse.jetty.http.HttpTokens;
import org.eclipse.jetty.util.Utf8Appendable;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes12.dex */
public class UrlEncoded extends MultiMap implements Cloneable {
    private static final Logger LOG = Log.getLogger(UrlEncoded.class);
    public static final String ENCODING = System.getProperty("org.eclipse.jetty.util.UrlEncoding.charset", "UTF-8");

    public UrlEncoded(UrlEncoded urlEncoded) {
        super((MultiMap) urlEncoded);
    }

    public UrlEncoded() {
        super(6);
    }

    public UrlEncoded(String str) {
        super(6);
        decode(str, ENCODING);
    }

    public UrlEncoded(String str, String str2) {
        super(6);
        decode(str, str2);
    }

    public void decode(String str) {
        decodeTo(str, this, ENCODING, -1);
    }

    public void decode(String str, String str2) {
        decodeTo(str, this, str2, -1);
    }

    public String encode() {
        return encode(ENCODING, false);
    }

    public String encode(String str) {
        return encode(str, false);
    }

    public synchronized String encode(String str, boolean z) {
        return encode(this, str, z);
    }

    public static String encode(MultiMap multiMap, String str, boolean z) {
        if (str == null) {
            str = ENCODING;
        }
        StringBuilder sb = new StringBuilder(128);
        Iterator it2 = multiMap.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String obj = entry.getKey().toString();
            Object value = entry.getValue();
            int size = LazyList.size(value);
            if (size == 0) {
                sb.append(encodeString(obj, str));
                if (z) {
                    sb.append('=');
                }
            } else {
                for (int i = 0; i < size; i++) {
                    if (i > 0) {
                        sb.append(Typography.amp);
                    }
                    Object obj2 = LazyList.get(value, i);
                    sb.append(encodeString(obj, str));
                    if (obj2 != null) {
                        String obj3 = obj2.toString();
                        if (obj3.length() > 0) {
                            sb.append('=');
                            sb.append(encodeString(obj3, str));
                        } else if (z) {
                            sb.append('=');
                        }
                    } else if (z) {
                        sb.append('=');
                    }
                }
            }
            if (it2.hasNext()) {
                sb.append(Typography.amp);
            }
        }
        return sb.toString();
    }

    public static void decodeTo(String str, MultiMap multiMap, String str2) {
        decodeTo(str, multiMap, str2, -1);
    }

    public static void decodeTo(String str, MultiMap multiMap, String str2, int i) {
        String str3;
        String str4;
        if (str2 == null) {
            str2 = ENCODING;
        }
        synchronized (multiMap) {
            String str5 = null;
            int i2 = -1;
            boolean z = false;
            for (int i3 = 0; i3 < str.length(); i3++) {
                char charAt = str.charAt(i3);
                if (charAt != '%') {
                    if (charAt == '&') {
                        int i4 = (i3 - i2) - 1;
                        if (i4 == 0) {
                            str4 = "";
                        } else {
                            int i5 = i2 + 1;
                            str4 = z ? decodeString(str, i5, i4, str2) : str.substring(i5, i3);
                        }
                        if (str5 != null) {
                            multiMap.add(str5, str4);
                        } else if (str4 != null && str4.length() > 0) {
                            multiMap.add(str4, "");
                        }
                        if (i > 0 && multiMap.size() > i) {
                            throw new IllegalStateException("Form too many keys");
                        }
                        i2 = i3;
                        str5 = null;
                    } else if (charAt != '+') {
                        if (charAt == '=' && str5 == null) {
                            str5 = z ? decodeString(str, i2 + 1, (i3 - i2) - 1, str2) : str.substring(i2 + 1, i3);
                            i2 = i3;
                        }
                    }
                    z = false;
                }
                z = true;
            }
            if (str5 != null) {
                int length = (str.length() - i2) - 1;
                if (length == 0) {
                    str3 = "";
                } else {
                    int i6 = i2 + 1;
                    str3 = z ? decodeString(str, i6, length, str2) : str.substring(i6);
                }
                multiMap.add(str5, str3);
            } else if (i2 < str.length()) {
                String decodeString = z ? decodeString(str, i2 + 1, (str.length() - i2) - 1, str2) : str.substring(i2 + 1);
                if (decodeString != null && decodeString.length() > 0) {
                    multiMap.add(decodeString, "");
                }
            }
        }
    }

    public static void decodeUtf8To(byte[] bArr, int i, int i2, MultiMap multiMap) {
        decodeUtf8To(bArr, i, i2, multiMap, new Utf8StringBuilder());
    }

    public static void decodeUtf8To(byte[] bArr, int i, int i2, MultiMap multiMap, Utf8StringBuilder utf8StringBuilder) {
        Utf8Appendable.NotUtf8Exception e;
        synchronized (multiMap) {
            int i3 = i2 + i;
            String str = null;
            while (i < i3) {
                try {
                    byte b = bArr[i];
                    char c = (char) (b & UByte.MAX_VALUE);
                    if (c == '%') {
                        if (i + 2 < i3) {
                            int i4 = i + 1;
                            if (117 != bArr[i4]) {
                                i = i4 + 1;
                                utf8StringBuilder.append((byte) ((TypeUtil.convertHexDigit(bArr[i4]) << 4) + TypeUtil.convertHexDigit(bArr[i])));
                            } else if (i4 + 4 < i3) {
                                try {
                                    i = i4 + 1;
                                } catch (Utf8Appendable.NotUtf8Exception e2) {
                                    e = e2;
                                    i = i4;
                                }
                                try {
                                    int i5 = i + 1;
                                    int i6 = i5 + 1;
                                    i = i6 + 1;
                                    utf8StringBuilder.getStringBuilder().append(Character.toChars((TypeUtil.convertHexDigit(bArr[i]) << 12) + (TypeUtil.convertHexDigit(bArr[i5]) << 8) + (TypeUtil.convertHexDigit(bArr[i6]) << 4) + TypeUtil.convertHexDigit(bArr[i])));
                                } catch (Utf8Appendable.NotUtf8Exception e3) {
                                    e = e3;
                                    LOG.warn(e.toString(), new Object[0]);
                                    LOG.debug(e);
                                    i++;
                                }
                            } else {
                                utf8StringBuilder.getStringBuilder().append((char) 65533);
                            }
                        } else {
                            utf8StringBuilder.getStringBuilder().append((char) 65533);
                        }
                        i = i3;
                    } else if (c == '&') {
                        String utf8StringBuilder2 = utf8StringBuilder.length() == 0 ? "" : utf8StringBuilder.toString();
                        utf8StringBuilder.reset();
                        if (str != null) {
                            multiMap.add(str, utf8StringBuilder2);
                        } else if (utf8StringBuilder2 != null && utf8StringBuilder2.length() > 0) {
                            multiMap.add(utf8StringBuilder2, "");
                        }
                        str = null;
                    } else if (c == '+') {
                        utf8StringBuilder.append(HttpTokens.SPACE);
                    } else if (c != '=') {
                        try {
                            utf8StringBuilder.append(b);
                        } catch (Utf8Appendable.NotUtf8Exception e4) {
                            e = e4;
                            LOG.warn(e.toString(), new Object[0]);
                            LOG.debug(e);
                            i++;
                        }
                    } else if (str != null) {
                        utf8StringBuilder.append(b);
                    } else {
                        str = utf8StringBuilder.toString();
                        utf8StringBuilder.reset();
                    }
                    i++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (str != null) {
                String replacedString = utf8StringBuilder.length() == 0 ? "" : utf8StringBuilder.toReplacedString();
                utf8StringBuilder.reset();
                multiMap.add(str, replacedString);
            } else if (utf8StringBuilder.length() > 0) {
                multiMap.add(utf8StringBuilder.toReplacedString(), "");
            }
        }
    }

    public static void decode88591To(InputStream inputStream, MultiMap multiMap, int i, int i2) throws IOException {
        int read;
        int read2;
        int read3;
        synchronized (multiMap) {
            StringBuffer stringBuffer = new StringBuffer();
            String str = null;
            int i3 = 0;
            while (true) {
                int read4 = inputStream.read();
                if (read4 >= 0) {
                    char c = (char) read4;
                    if (c == '%') {
                        int read5 = inputStream.read();
                        if (117 == read5) {
                            int read6 = inputStream.read();
                            if (read6 >= 0 && (read2 = inputStream.read()) >= 0 && (read3 = inputStream.read()) >= 0) {
                                stringBuffer.append(Character.toChars((TypeUtil.convertHexDigit(read5) << 12) + (TypeUtil.convertHexDigit(read6) << 8) + (TypeUtil.convertHexDigit(read2) << 4) + TypeUtil.convertHexDigit(read3)));
                            }
                        } else if (read5 >= 0 && (read = inputStream.read()) >= 0) {
                            stringBuffer.append((char) ((TypeUtil.convertHexDigit(read5) << 4) + TypeUtil.convertHexDigit(read)));
                        }
                    } else if (c == '&') {
                        String stringBuffer2 = stringBuffer.length() == 0 ? "" : stringBuffer.toString();
                        stringBuffer.setLength(0);
                        if (str != null) {
                            multiMap.add(str, stringBuffer2);
                        } else if (stringBuffer2 != null && stringBuffer2.length() > 0) {
                            multiMap.add(stringBuffer2, "");
                        }
                        if (i2 > 0 && multiMap.size() > i2) {
                            throw new IllegalStateException("Form too many keys");
                        }
                        str = null;
                    } else if (c == '+') {
                        stringBuffer.append(' ');
                    } else if (c != '=') {
                        stringBuffer.append(c);
                    } else if (str != null) {
                        stringBuffer.append(c);
                    } else {
                        str = stringBuffer.toString();
                        stringBuffer.setLength(0);
                    }
                    if (i >= 0 && (i3 = i3 + 1) > i) {
                        throw new IllegalStateException("Form too large");
                    }
                } else if (str != null) {
                    String stringBuffer3 = stringBuffer.length() == 0 ? "" : stringBuffer.toString();
                    stringBuffer.setLength(0);
                    multiMap.add(str, stringBuffer3);
                } else if (stringBuffer.length() > 0) {
                    multiMap.add(stringBuffer.toString(), "");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x000a A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void decodeUtf8To(InputStream inputStream, MultiMap multiMap, int i, int i2) throws IOException {
        int read;
        int read2;
        int read3;
        Utf8Appendable.NotUtf8Exception e;
        synchronized (multiMap) {
            Utf8StringBuilder utf8StringBuilder = new Utf8StringBuilder();
            String str = null;
            int i3 = 0;
            while (true) {
                int read4 = inputStream.read();
                if (read4 >= 0) {
                    char c = (char) read4;
                    if (c == '%') {
                        int read5 = inputStream.read();
                        if (117 == read5) {
                            int read6 = inputStream.read();
                            if (read6 >= 0 && (read2 = inputStream.read()) >= 0 && (read3 = inputStream.read()) >= 0) {
                                utf8StringBuilder.getStringBuilder().append(Character.toChars((TypeUtil.convertHexDigit(read5) << 12) + (TypeUtil.convertHexDigit(read6) << 8) + (TypeUtil.convertHexDigit(read2) << 4) + TypeUtil.convertHexDigit(read3)));
                            }
                        } else if (read5 >= 0 && (read = inputStream.read()) >= 0) {
                            utf8StringBuilder.append((byte) ((TypeUtil.convertHexDigit(read5) << 4) + TypeUtil.convertHexDigit(read)));
                        }
                    } else if (c == '&') {
                        String utf8StringBuilder2 = utf8StringBuilder.length() == 0 ? "" : utf8StringBuilder.toString();
                        utf8StringBuilder.reset();
                        if (str != null) {
                            multiMap.add(str, utf8StringBuilder2);
                        } else if (utf8StringBuilder2 != null && utf8StringBuilder2.length() > 0) {
                            multiMap.add(utf8StringBuilder2, "");
                        }
                        if (i2 > 0) {
                            try {
                                if (multiMap.size() > i2) {
                                    throw new IllegalStateException("Form too many keys");
                                    break;
                                }
                            } catch (Utf8Appendable.NotUtf8Exception e2) {
                                e = e2;
                                str = null;
                                LOG.warn(e.toString(), new Object[0]);
                                LOG.debug(e);
                                if (i < 0) {
                                    throw new IllegalStateException("Form too large");
                                }
                            }
                        }
                        str = null;
                    } else if (c == '+') {
                        utf8StringBuilder.append(HttpTokens.SPACE);
                    } else if (c != '=') {
                        try {
                            utf8StringBuilder.append((byte) read4);
                        } catch (Utf8Appendable.NotUtf8Exception e3) {
                            e = e3;
                            LOG.warn(e.toString(), new Object[0]);
                            LOG.debug(e);
                            if (i < 0) {
                            }
                        }
                    } else if (str != null) {
                        utf8StringBuilder.append((byte) read4);
                    } else {
                        str = utf8StringBuilder.toString();
                        utf8StringBuilder.reset();
                    }
                    if (i < 0 && (i3 = i3 + 1) > i) {
                        throw new IllegalStateException("Form too large");
                    }
                } else if (str != null) {
                    String utf8StringBuilder3 = utf8StringBuilder.length() == 0 ? "" : utf8StringBuilder.toString();
                    utf8StringBuilder.reset();
                    multiMap.add(str, utf8StringBuilder3);
                } else if (utf8StringBuilder.length() > 0) {
                    multiMap.add(utf8StringBuilder.toString(), "");
                }
            }
        }
    }

    public static void decodeUtf16To(InputStream inputStream, MultiMap multiMap, int i, int i2) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-16");
        StringWriter stringWriter = new StringWriter(8192);
        C9742IO.copy(inputStreamReader, stringWriter, i);
        decodeTo(stringWriter.getBuffer().toString(), multiMap, "UTF-16", i2);
    }

    public static void decodeTo(InputStream inputStream, MultiMap multiMap, String str, int i, int i2) throws IOException {
        int read;
        int read2;
        int read3;
        if (str == null) {
            str = ENCODING;
        }
        if ("UTF-8".equalsIgnoreCase(str)) {
            decodeUtf8To(inputStream, multiMap, i, i2);
        } else if ("ISO-8859-1".equals(str)) {
            decode88591To(inputStream, multiMap, i, i2);
        } else if ("UTF-16".equalsIgnoreCase(str)) {
            decodeUtf16To(inputStream, multiMap, i, i2);
        } else {
            synchronized (multiMap) {
                ByteArrayOutputStream2 byteArrayOutputStream2 = new ByteArrayOutputStream2();
                String str2 = null;
                int i3 = 0;
                while (true) {
                    int read4 = inputStream.read();
                    if (read4 > 0) {
                        char c = (char) read4;
                        if (c == '%') {
                            int read5 = inputStream.read();
                            if (117 == read5) {
                                int read6 = inputStream.read();
                                if (read6 >= 0 && (read2 = inputStream.read()) >= 0 && (read3 = inputStream.read()) >= 0) {
                                    byteArrayOutputStream2.write(new String(Character.toChars((TypeUtil.convertHexDigit(read5) << 12) + (TypeUtil.convertHexDigit(read6) << 8) + (TypeUtil.convertHexDigit(read2) << 4) + TypeUtil.convertHexDigit(read3))).getBytes(str));
                                }
                            } else if (read5 >= 0 && (read = inputStream.read()) >= 0) {
                                byteArrayOutputStream2.write((TypeUtil.convertHexDigit(read5) << 4) + TypeUtil.convertHexDigit(read));
                            }
                        } else if (c == '&') {
                            String byteArrayOutputStream = byteArrayOutputStream2.size() == 0 ? "" : byteArrayOutputStream2.toString(str);
                            byteArrayOutputStream2.setCount(0);
                            if (str2 != null) {
                                multiMap.add(str2, byteArrayOutputStream);
                            } else if (byteArrayOutputStream != null && byteArrayOutputStream.length() > 0) {
                                multiMap.add(byteArrayOutputStream, "");
                            }
                            if (i2 > 0 && multiMap.size() > i2) {
                                throw new IllegalStateException("Form too many keys");
                            }
                            str2 = null;
                        } else if (c == '+') {
                            byteArrayOutputStream2.write(32);
                        } else if (c != '=') {
                            byteArrayOutputStream2.write(read4);
                        } else if (str2 != null) {
                            byteArrayOutputStream2.write(read4);
                        } else {
                            str2 = byteArrayOutputStream2.size() == 0 ? "" : byteArrayOutputStream2.toString(str);
                            byteArrayOutputStream2.setCount(0);
                        }
                        i3++;
                        if (i >= 0 && i3 > i) {
                            throw new IllegalStateException("Form too large");
                        }
                    } else {
                        int size = byteArrayOutputStream2.size();
                        if (str2 != null) {
                            String byteArrayOutputStream3 = size == 0 ? "" : byteArrayOutputStream2.toString(str);
                            byteArrayOutputStream2.setCount(0);
                            multiMap.add(str2, byteArrayOutputStream3);
                        } else if (size > 0) {
                            multiMap.add(byteArrayOutputStream2.toString(str), "");
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f3, code lost:
        r7 = new java.lang.StringBuffer(r19);
        r7.append((java.lang.CharSequence) r17, r18, r15 + 1);
        r14 = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cf A[Catch: UnsupportedEncodingException -> 0x010c, LOOP:1: B:22:0x0053->B:55:0x00cf, LOOP_END, TryCatch #5 {UnsupportedEncodingException -> 0x010c, blocks: (B:9:0x0027, B:15:0x0035, B:16:0x003d, B:19:0x0046, B:20:0x004e, B:28:0x0063, B:33:0x006f, B:37:0x008d, B:42:0x0099, B:47:0x00a9, B:48:0x00b4, B:50:0x00bc, B:51:0x00c3, B:52:0x00c8, B:55:0x00cf, B:57:0x00df, B:59:0x00ed, B:61:0x00f3, B:62:0x00ff, B:63:0x0102, B:68:0x0112, B:71:0x0119, B:73:0x0120), top: B:143:0x0027 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String decodeString(String str, int i, int i2, String str2) {
        Utf8Appendable.NotUtf8Exception e;
        NumberFormatException e2;
        int i3;
        int i4;
        NumberFormatException e3;
        Utf8StringBuffer utf8StringBuffer = null;
        char c = ' ';
        char c2 = '%';
        char c3 = '+';
        char c4 = 255;
        if (str2 == null || StringUtil.isUTF8(str2)) {
            int i5 = 0;
            while (i5 < i2) {
                int i6 = i + i5;
                char charAt = str.charAt(i6);
                if (charAt < 0 || charAt > 255) {
                    if (utf8StringBuffer == null) {
                        utf8StringBuffer = new Utf8StringBuffer(i2);
                        utf8StringBuffer.getStringBuffer().append((CharSequence) str, i, i6 + 1);
                    } else {
                        utf8StringBuffer.getStringBuffer().append(charAt);
                    }
                } else if (charAt == c3) {
                    if (utf8StringBuffer == null) {
                        utf8StringBuffer = new Utf8StringBuffer(i2);
                        utf8StringBuffer.getStringBuffer().append((CharSequence) str, i, i6);
                    }
                    utf8StringBuffer.getStringBuffer().append(' ');
                } else if (charAt == '%') {
                    if (utf8StringBuffer == null) {
                        utf8StringBuffer = new Utf8StringBuffer(i2);
                        utf8StringBuffer.getStringBuffer().append((CharSequence) str, i, i6);
                    }
                    i5 += 2;
                    if (i5 < i2) {
                        int i7 = i6 + 1;
                        try {
                            if ('u' == str.charAt(i7)) {
                                int i8 = i5 + 5;
                                if (i8 < i2) {
                                    utf8StringBuffer.getStringBuffer().append(new String(Character.toChars(TypeUtil.parseInt(str, i6 + 2, 4, 16))));
                                    i5 = i8;
                                } else {
                                    try {
                                        utf8StringBuffer.getStringBuffer().append((char) 65533);
                                        i5 = i2;
                                    } catch (NumberFormatException e4) {
                                        e2 = e4;
                                        i5 = i2;
                                        LOG.debug(e2);
                                        utf8StringBuffer.getStringBuffer().append((char) 65533);
                                        utf8StringBuffer = utf8StringBuffer;
                                        i5++;
                                        c3 = '+';
                                    } catch (Utf8Appendable.NotUtf8Exception e5) {
                                        e = e5;
                                        i5 = i2;
                                        LOG.warn(e.toString(), new Object[0]);
                                        LOG.debug(e);
                                        utf8StringBuffer = utf8StringBuffer;
                                        i5++;
                                        c3 = '+';
                                    }
                                }
                            } else {
                                try {
                                    utf8StringBuffer.append((byte) TypeUtil.parseInt(str, i7, 2, 16));
                                } catch (NumberFormatException e6) {
                                    e2 = e6;
                                    i5 = i5;
                                    LOG.debug(e2);
                                    utf8StringBuffer.getStringBuffer().append((char) 65533);
                                    utf8StringBuffer = utf8StringBuffer;
                                    i5++;
                                    c3 = '+';
                                } catch (Utf8Appendable.NotUtf8Exception e7) {
                                    e = e7;
                                    i5 = i5;
                                    LOG.warn(e.toString(), new Object[0]);
                                    LOG.debug(e);
                                    utf8StringBuffer = utf8StringBuffer;
                                    i5++;
                                    c3 = '+';
                                }
                            }
                            utf8StringBuffer = utf8StringBuffer;
                        } catch (NumberFormatException e8) {
                            e2 = e8;
                        } catch (Utf8Appendable.NotUtf8Exception e9) {
                            e = e9;
                        }
                    } else {
                        utf8StringBuffer.getStringBuffer().append((char) 65533);
                        i5 = i2;
                    }
                    utf8StringBuffer = utf8StringBuffer;
                } else if (utf8StringBuffer != null) {
                    utf8StringBuffer.getStringBuffer().append(charAt);
                }
                i5++;
                c3 = '+';
            }
            if (utf8StringBuffer != null) {
                return utf8StringBuffer.toReplacedString();
            }
            if (i == 0 && str.length() == i2) {
                return str;
            }
            return str.substring(i, i + i2);
        }
        StringBuffer stringBuffer = null;
        int i9 = 0;
        while (i9 < i2) {
            int i10 = i + i9;
            try {
                char charAt2 = str.charAt(i10);
                if (charAt2 >= 0 && charAt2 <= c4) {
                    if (charAt2 == '+') {
                        if (stringBuffer == null) {
                            stringBuffer = new StringBuffer(i2);
                            stringBuffer.append((CharSequence) str, i, i10);
                        }
                        stringBuffer.append(c);
                    } else if (charAt2 == c2) {
                        if (stringBuffer == null) {
                            stringBuffer = new StringBuffer(i2);
                            stringBuffer.append((CharSequence) str, i, i10);
                        }
                        byte[] bArr = new byte[i2];
                        int i11 = i9;
                        int i12 = 0;
                        while (charAt2 >= 0 && charAt2 <= c4) {
                            if (charAt2 != c2) {
                                if (charAt2 == '+') {
                                    i3 = i12 + 1;
                                    bArr[i12] = HttpTokens.SPACE;
                                } else {
                                    i3 = i12 + 1;
                                    bArr[i12] = (byte) charAt2;
                                }
                                i4 = i11 + 1;
                            } else if (i11 + 2 < i2) {
                                int i13 = i + i11;
                                int i14 = i13 + 1;
                                try {
                                    if ('u' == str.charAt(i14)) {
                                        i4 = i11 + 6;
                                        if (i4 < i2) {
                                            try {
                                                byte[] bytes = new String(Character.toChars(TypeUtil.parseInt(str, i13 + 2, 4, 16))).getBytes(str2);
                                                System.arraycopy(bytes, 0, bArr, i12, bytes.length);
                                                i3 = i12 + bytes.length;
                                                i4 = i4;
                                            } catch (NumberFormatException e10) {
                                                e3 = e10;
                                                LOG.ignore(e3);
                                                i3 = i12 + 1;
                                                bArr[i12] = Utf8.REPLACEMENT_BYTE;
                                                if (i4 >= i2) {
                                                }
                                            }
                                        } else {
                                            int i15 = i12 + 1;
                                            try {
                                                bArr[i12] = Utf8.REPLACEMENT_BYTE;
                                                i4 = i2;
                                                i3 = i15;
                                            } catch (NumberFormatException e11) {
                                                e3 = e11;
                                                i12 = i15;
                                                i4 = i11;
                                                LOG.ignore(e3);
                                                i3 = i12 + 1;
                                                bArr[i12] = Utf8.REPLACEMENT_BYTE;
                                                if (i4 >= i2) {
                                                }
                                            }
                                        }
                                    } else {
                                        i4 = i11 + 3;
                                        bArr[i12] = (byte) TypeUtil.parseInt(str, i14, 2, 16);
                                        i3 = i12 + 1;
                                    }
                                } catch (NumberFormatException e12) {
                                    e3 = e12;
                                }
                            } else {
                                i3 = i12 + 1;
                                bArr[i12] = Utf8.REPLACEMENT_BYTE;
                                i4 = i2;
                            }
                            if (i4 >= i2) {
                                i11 = i4;
                                break;
                            }
                            charAt2 = str.charAt(i + i4);
                            i11 = i4;
                            c2 = '%';
                            c4 = 255;
                            i12 = i3;
                        }
                        i3 = i12;
                        i9 = i11 - 1;
                        stringBuffer.append(new String(bArr, 0, i3, str2));
                    } else if (stringBuffer != null) {
                        stringBuffer.append(charAt2);
                    }
                    i9++;
                    c = ' ';
                    c2 = '%';
                    c4 = 255;
                }
                stringBuffer.append(charAt2);
                i9++;
                c = ' ';
                c2 = '%';
                c4 = 255;
            } catch (UnsupportedEncodingException e13) {
                throw new RuntimeException(e13);
            }
        }
        if (stringBuffer != null) {
            return stringBuffer.toString();
        }
        if (i == 0 && str.length() == i2) {
            return str;
        }
        return str.substring(i, i + i2);
    }

    public static String encodeString(String str) {
        return encodeString(str, ENCODING);
    }

    public static String encodeString(String str, String str2) {
        byte[] bArr;
        int i;
        if (str2 == null) {
            str2 = ENCODING;
        }
        try {
            bArr = str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            bArr = str.getBytes();
        }
        byte[] bArr2 = new byte[bArr.length * 3];
        boolean z = true;
        int i2 = 0;
        for (byte b : bArr) {
            if (b == 32) {
                i2++;
                bArr2[i2] = 43;
            } else if ((b < 97 || b > 122) && ((b < 65 || b > 90) && (b < 48 || b > 57))) {
                int i3 = i2 + 1;
                bArr2[i2] = 37;
                byte b2 = (byte) ((b & 240) >> 4);
                if (b2 >= 10) {
                    i = i3 + 1;
                    bArr2[i3] = (byte) ((b2 + 65) - 10);
                } else {
                    i = i3 + 1;
                    bArr2[i3] = (byte) (b2 + TarConstants.LF_NORMAL);
                }
                byte b3 = (byte) (b & 15);
                if (b3 >= 10) {
                    i2 = i + 1;
                    bArr2[i] = (byte) ((b3 + 65) - 10);
                } else {
                    i2 = i + 1;
                    bArr2[i] = (byte) (b3 + TarConstants.LF_NORMAL);
                }
            } else {
                i2++;
                bArr2[i2] = b;
            }
            z = false;
        }
        if (z) {
            return str;
        }
        try {
            return new String(bArr2, 0, i2, str2);
        } catch (UnsupportedEncodingException unused2) {
            return new String(bArr2, 0, i2);
        }
    }

    public Object clone() {
        return new UrlEncoded(this);
    }
}
