package org.eclipse.jetty.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Map.Entry;
import kotlin.text.Typography;
import org.eclipse.jetty.http.HttpTokens;
import org.eclipse.jetty.util.Utf8Appendable.NotUtf8Exception;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class UrlEncoded extends MultiMap implements Cloneable {
    public static final String ENCODING = System.getProperty("org.eclipse.jetty.util.UrlEncoding.charset", "UTF-8");
    private static final Logger LOG = Log.getLogger(UrlEncoded.class);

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
        StringBuilder stringBuilder = new StringBuilder(128);
        multiMap = multiMap.entrySet().iterator();
        while (multiMap.hasNext()) {
            Entry entry = (Entry) multiMap.next();
            String obj = entry.getKey().toString();
            Object value = entry.getValue();
            int size = LazyList.size(value);
            if (size == 0) {
                stringBuilder.append(encodeString(obj, str));
                if (z) {
                    stringBuilder.append('=');
                }
            } else {
                for (int i = 0; i < size; i++) {
                    if (i > 0) {
                        stringBuilder.append(Typography.amp);
                    }
                    Object obj2 = LazyList.get(value, i);
                    stringBuilder.append(encodeString(obj, str));
                    if (obj2 != null) {
                        String obj3 = obj2.toString();
                        if (obj3.length() > 0) {
                            stringBuilder.append('=');
                            stringBuilder.append(encodeString(obj3, str));
                        } else if (z) {
                            stringBuilder.append('=');
                        }
                    } else if (z) {
                        stringBuilder.append('=');
                    }
                }
            }
            if (multiMap.hasNext()) {
                stringBuilder.append(Typography.amp);
            }
        }
        return stringBuilder.toString();
    }

    public static void decodeTo(String str, MultiMap multiMap, String str2) {
        decodeTo(str, multiMap, str2, -1);
    }

    public static void decodeTo(String str, MultiMap multiMap, String str2, int i) {
        if (str2 == null) {
            str2 = ENCODING;
        }
        synchronized (multiMap) {
            Object obj = null;
            int i2 = 0;
            int i3 = -1;
            Object obj2 = null;
            while (i2 < str.length()) {
                char charAt = str.charAt(i2);
                if (charAt != '%') {
                    if (charAt == Typography.amp) {
                        String str3;
                        int i4 = (i2 - i3) - 1;
                        if (i4 == 0) {
                            str3 = "";
                        } else {
                            i3++;
                            str3 = obj2 != null ? decodeString(str, i3, i4, str2) : str.substring(i3, i2);
                        }
                        if (obj != null) {
                            multiMap.add(obj, str3);
                        } else if (str3 != null && str3.length() > 0) {
                            multiMap.add(str3, "");
                        }
                        if (i > 0) {
                            if (multiMap.size() > i) {
                                throw new IllegalStateException("Form too many keys");
                            }
                        }
                        i3 = i2;
                        obj = null;
                    } else if (charAt != '+') {
                        if (charAt == '=') {
                            if (obj == null) {
                                if (obj2 != null) {
                                    obj = decodeString(str, i3 + 1, (i2 - i3) - 1, str2);
                                } else {
                                    obj = str.substring(i3 + 1, i2);
                                }
                                i3 = i2;
                            }
                        }
                        i2++;
                    }
                    obj2 = null;
                    i2++;
                }
                obj2 = 1;
                i2++;
            }
            if (obj != null) {
                i = (str.length() - i3) - 1;
                if (i == 0) {
                    str = "";
                } else {
                    i3++;
                    str = obj2 != null ? decodeString(str, i3, i, str2) : str.substring(i3);
                }
                multiMap.add(obj, str);
            } else if (i3 < str.length()) {
                str = obj2 != null ? decodeString(str, i3 + 1, (str.length() - i3) - 1, str2) : str.substring(i3 + 1);
                if (str != null && str.length() > null) {
                    multiMap.add(str, "");
                }
            }
        }
    }

    public static void decodeUtf8To(byte[] bArr, int i, int i2, MultiMap multiMap) {
        decodeUtf8To(bArr, i, i2, multiMap, new Utf8StringBuilder());
    }

    public static void decodeUtf8To(byte[] bArr, int i, int i2, MultiMap multiMap, Utf8StringBuilder utf8StringBuilder) {
        Throwable e;
        synchronized (multiMap) {
            i2 += i;
            Object obj = null;
            while (i < i2) {
                byte b = bArr[i];
                char c = (char) (b & 255);
                if (c == '%') {
                    if (i + 2 < i2) {
                        int i3;
                        int i4 = i + 1;
                        if (117 != bArr[i4]) {
                            i3 = i4 + 1;
                            utf8StringBuilder.append((byte) ((TypeUtil.convertHexDigit(bArr[i4]) << 4) + TypeUtil.convertHexDigit(bArr[i3])));
                        } else if (i4 + 4 < i2) {
                            try {
                                i3 = i4 + 1;
                            } catch (NotUtf8Exception e2) {
                                e = e2;
                                i = i4;
                                LOG.warn(e.toString(), new Object[0]);
                                LOG.debug(e);
                                i++;
                            }
                            try {
                                i3++;
                                i3++;
                                i3++;
                                utf8StringBuilder.getStringBuilder().append(Character.toChars((((TypeUtil.convertHexDigit(bArr[i3]) << 12) + (TypeUtil.convertHexDigit(bArr[i3]) << 8)) + (TypeUtil.convertHexDigit(bArr[i3]) << 4)) + TypeUtil.convertHexDigit(bArr[i3])));
                            } catch (int i5) {
                                int i6 = i3;
                                e = i5;
                                i5 = i6;
                                LOG.warn(e.toString(), new Object[0]);
                                LOG.debug(e);
                                i5++;
                            }
                        } else {
                            utf8StringBuilder.getStringBuilder().append('�');
                        }
                        i5 = i3;
                    } else {
                        utf8StringBuilder.getStringBuilder().append('�');
                    }
                    i5 = i2;
                } else if (c == Typography.amp) {
                    String utf8StringBuilder2 = utf8StringBuilder.length() == 0 ? "" : utf8StringBuilder.toString();
                    utf8StringBuilder.reset();
                    if (obj != null) {
                        multiMap.add(obj, utf8StringBuilder2);
                    } else if (utf8StringBuilder2 != null && utf8StringBuilder2.length() > 0) {
                        multiMap.add(utf8StringBuilder2, "");
                    }
                    obj = null;
                } else if (c == '+') {
                    utf8StringBuilder.append(HttpTokens.SPACE);
                } else if (c != '=') {
                    try {
                        utf8StringBuilder.append(b);
                    } catch (NotUtf8Exception e3) {
                        e = e3;
                        LOG.warn(e.toString(), new Object[0]);
                        LOG.debug(e);
                        i5++;
                    }
                } else if (obj != null) {
                    utf8StringBuilder.append(b);
                } else {
                    obj = utf8StringBuilder.toString();
                    utf8StringBuilder.reset();
                }
                i5++;
            }
            if (obj != null) {
                bArr = utf8StringBuilder.length() == null ? "" : utf8StringBuilder.toReplacedString();
                utf8StringBuilder.reset();
                multiMap.add(obj, bArr);
            } else if (utf8StringBuilder.length() > null) {
                multiMap.add(utf8StringBuilder.toReplacedString(), "");
            }
        }
    }

    public static void decode88591To(InputStream inputStream, MultiMap multiMap, int i, int i2) throws IOException {
        synchronized (multiMap) {
            StringBuffer stringBuffer = new StringBuffer();
            Object obj = null;
            int i3 = 0;
            while (true) {
                int read = inputStream.read();
                if (read < 0) {
                    break;
                }
                char c = (char) read;
                if (c == '%') {
                    read = inputStream.read();
                    int read2;
                    if (117 == read) {
                        read2 = inputStream.read();
                        if (read2 >= 0) {
                            int read3 = inputStream.read();
                            if (read3 >= 0) {
                                int read4 = inputStream.read();
                                if (read4 >= 0) {
                                    stringBuffer.append(Character.toChars((((TypeUtil.convertHexDigit(read) << 12) + (TypeUtil.convertHexDigit(read2) << 8)) + (TypeUtil.convertHexDigit(read3) << 4)) + TypeUtil.convertHexDigit(read4)));
                                }
                            }
                        }
                    } else if (read >= 0) {
                        read2 = inputStream.read();
                        if (read2 >= 0) {
                            stringBuffer.append((char) ((TypeUtil.convertHexDigit(read) << 4) + TypeUtil.convertHexDigit(read2)));
                        }
                    }
                } else if (c == Typography.amp) {
                    String stringBuffer2 = stringBuffer.length() == 0 ? "" : stringBuffer.toString();
                    stringBuffer.setLength(0);
                    if (obj != null) {
                        multiMap.add(obj, stringBuffer2);
                    } else if (stringBuffer2 != null && stringBuffer2.length() > 0) {
                        multiMap.add(stringBuffer2, "");
                    }
                    if (i2 > 0) {
                        if (multiMap.size() > i2) {
                            throw new IllegalStateException("Form too many keys");
                        }
                    }
                    obj = null;
                } else if (c == '+') {
                    stringBuffer.append(' ');
                } else if (c != '=') {
                    stringBuffer.append(c);
                } else if (obj != null) {
                    stringBuffer.append(c);
                } else {
                    obj = stringBuffer.toString();
                    stringBuffer.setLength(0);
                }
                if (i >= 0) {
                    i3++;
                    if (i3 > i) {
                        throw new IllegalStateException("Form too large");
                    }
                }
            }
            if (obj != null) {
                inputStream = stringBuffer.length() == null ? "" : stringBuffer.toString();
                stringBuffer.setLength(0);
                multiMap.add(obj, inputStream);
            } else if (stringBuffer.length() > null) {
                multiMap.add(stringBuffer.toString(), "");
            }
        }
    }

    public static void decodeUtf8To(InputStream inputStream, MultiMap multiMap, int i, int i2) throws IOException {
        Throwable e;
        synchronized (multiMap) {
            Utf8Appendable utf8StringBuilder = new Utf8StringBuilder();
            Object obj = null;
            int i3 = 0;
            while (true) {
                int read = inputStream.read();
                if (read < 0) {
                    break;
                }
                char c = (char) read;
                if (c == '%') {
                    read = inputStream.read();
                    int read2;
                    if (117 == read) {
                        read2 = inputStream.read();
                        if (read2 >= 0) {
                            int read3 = inputStream.read();
                            if (read3 >= 0) {
                                int read4 = inputStream.read();
                                if (read4 >= 0) {
                                    utf8StringBuilder.getStringBuilder().append(Character.toChars((((TypeUtil.convertHexDigit(read) << 12) + (TypeUtil.convertHexDigit(read2) << 8)) + (TypeUtil.convertHexDigit(read3) << 4)) + TypeUtil.convertHexDigit(read4)));
                                }
                            }
                        }
                    } else if (read >= 0) {
                        read2 = inputStream.read();
                        if (read2 >= 0) {
                            utf8StringBuilder.append((byte) ((TypeUtil.convertHexDigit(read) << 4) + TypeUtil.convertHexDigit(read2)));
                        }
                    }
                } else if (c == Typography.amp) {
                    String utf8StringBuilder2 = utf8StringBuilder.length() == 0 ? "" : utf8StringBuilder.toString();
                    utf8StringBuilder.reset();
                    if (obj != null) {
                        multiMap.add(obj, utf8StringBuilder2);
                    } else if (utf8StringBuilder2 != null && utf8StringBuilder2.length() > 0) {
                        multiMap.add(utf8StringBuilder2, "");
                    }
                    if (i2 > 0) {
                        try {
                            if (multiMap.size() > i2) {
                                throw new IllegalStateException("Form too many keys");
                            }
                        } catch (NotUtf8Exception e2) {
                            e = e2;
                            obj = null;
                            LOG.warn(e.toString(), new Object[0]);
                            LOG.debug(e);
                            if (i < 0) {
                                i3++;
                                if (i3 <= i) {
                                    throw new IllegalStateException("Form too large");
                                }
                            }
                        }
                    }
                    obj = null;
                } else if (c == '+') {
                    utf8StringBuilder.append(HttpTokens.SPACE);
                } else if (c != '=') {
                    try {
                        utf8StringBuilder.append((byte) read);
                    } catch (NotUtf8Exception e3) {
                        e = e3;
                        LOG.warn(e.toString(), new Object[0]);
                        LOG.debug(e);
                        if (i < 0) {
                            i3++;
                            if (i3 <= i) {
                                throw new IllegalStateException("Form too large");
                            }
                        }
                    }
                } else if (obj != null) {
                    utf8StringBuilder.append((byte) read);
                } else {
                    obj = utf8StringBuilder.toString();
                    utf8StringBuilder.reset();
                }
                if (i < 0) {
                    i3++;
                    if (i3 <= i) {
                        throw new IllegalStateException("Form too large");
                    }
                }
            }
            if (obj != null) {
                inputStream = utf8StringBuilder.length() == null ? "" : utf8StringBuilder.toString();
                utf8StringBuilder.reset();
                multiMap.add(obj, inputStream);
            } else if (utf8StringBuilder.length() > null) {
                multiMap.add(utf8StringBuilder.toString(), "");
            }
        }
    }

    public static void decodeUtf16To(InputStream inputStream, MultiMap multiMap, int i, int i2) throws IOException {
        String str = "UTF-16";
        Reader inputStreamReader = new InputStreamReader(inputStream, str);
        Writer stringWriter = new StringWriter(8192);
        IO.copy(inputStreamReader, stringWriter, (long) i);
        decodeTo(stringWriter.getBuffer().toString(), multiMap, str, i2);
    }

    public static void decodeTo(InputStream inputStream, MultiMap multiMap, String str, int i, int i2) throws IOException {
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
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream2();
                Object obj = null;
                int i3 = 0;
                while (true) {
                    int read = inputStream.read();
                    if (read <= 0) {
                        break;
                    }
                    char c = (char) read;
                    if (c == '%') {
                        read = inputStream.read();
                        int read2;
                        if (117 == read) {
                            read2 = inputStream.read();
                            if (read2 >= 0) {
                                int read3 = inputStream.read();
                                if (read3 >= 0) {
                                    int read4 = inputStream.read();
                                    if (read4 >= 0) {
                                        byteArrayOutputStream2.write(new String(Character.toChars((((TypeUtil.convertHexDigit(read) << 12) + (TypeUtil.convertHexDigit(read2) << 8)) + (TypeUtil.convertHexDigit(read3) << 4)) + TypeUtil.convertHexDigit(read4))).getBytes(str));
                                    }
                                }
                            }
                        } else if (read >= 0) {
                            read2 = inputStream.read();
                            if (read2 >= 0) {
                                byteArrayOutputStream2.write((TypeUtil.convertHexDigit(read) << 4) + TypeUtil.convertHexDigit(read2));
                            }
                        }
                    } else if (c == Typography.amp) {
                        String str2;
                        if (byteArrayOutputStream2.size() == 0) {
                            str2 = "";
                        } else {
                            str2 = byteArrayOutputStream2.toString(str);
                        }
                        byteArrayOutputStream2.setCount(0);
                        if (obj != null) {
                            multiMap.add(obj, str2);
                        } else if (str2 != null && str2.length() > 0) {
                            multiMap.add(str2, "");
                        }
                        if (i2 > 0) {
                            if (multiMap.size() > i2) {
                                throw new IllegalStateException("Form too many keys");
                            }
                        }
                        obj = null;
                    } else if (c == '+') {
                        byteArrayOutputStream2.write(32);
                    } else if (c != '=') {
                        byteArrayOutputStream2.write(read);
                    } else if (obj != null) {
                        byteArrayOutputStream2.write(read);
                    } else {
                        if (byteArrayOutputStream2.size() == 0) {
                            obj = "";
                        } else {
                            obj = byteArrayOutputStream2.toString(str);
                        }
                        byteArrayOutputStream2.setCount(0);
                    }
                    i3++;
                    if (i >= 0) {
                        if (i3 > i) {
                            throw new IllegalStateException("Form too large");
                        }
                    }
                }
                inputStream = byteArrayOutputStream2.size();
                if (obj != null) {
                    if (inputStream == null) {
                        inputStream = "";
                    } else {
                        inputStream = byteArrayOutputStream2.toString(str);
                    }
                    byteArrayOutputStream2.setCount(0);
                    multiMap.add(obj, inputStream);
                } else if (inputStream > null) {
                    multiMap.add(byteArrayOutputStream2.toString(str), "");
                }
            }
        }
    }

    public static String decodeString(String str, int i, int i2, String str2) {
        int i3;
        int i4;
        int i5;
        Throwable e;
        String str3 = str;
        int i6 = i;
        int i7 = i2;
        String str4 = str2;
        Utf8Appendable utf8Appendable = null;
        char c = ' ';
        int i8 = 37;
        char c2 = '+';
        int i9 = 255;
        if (str4 != null) {
            if (!StringUtil.isUTF8(str2)) {
                StringBuffer stringBuffer = null;
                i3 = 0;
                while (i3 < i7) {
                    i4 = i6 + i3;
                    try {
                        int charAt = str3.charAt(i4);
                        if (charAt >= 0) {
                            if (charAt <= i9) {
                                if (charAt == 43) {
                                    if (stringBuffer == null) {
                                        stringBuffer = new StringBuffer(i7);
                                        stringBuffer.append(str3, i6, i4);
                                    }
                                    stringBuffer.append(c);
                                } else if (charAt == i8) {
                                    if (stringBuffer == null) {
                                        stringBuffer = new StringBuffer(i7);
                                        stringBuffer.append(str3, i6, i4);
                                    }
                                    Object obj = new byte[i7];
                                    int i10 = i3;
                                    i5 = 0;
                                    while (charAt >= 0 && charAt <= r10) {
                                        if (charAt != i8) {
                                            if (charAt == 43) {
                                                i3 = i5 + 1;
                                                obj[i5] = HttpTokens.SPACE;
                                            } else {
                                                i3 = i5 + 1;
                                                obj[i5] = (byte) charAt;
                                            }
                                            i5 = i10 + 1;
                                        } else if (i10 + 2 < i7) {
                                            i3 = i6 + i10;
                                            i8 = i3 + 1;
                                            try {
                                                if ('u' == str3.charAt(i8)) {
                                                    i8 = i10 + 6;
                                                    if (i8 < i7) {
                                                        try {
                                                            Object bytes = new String(Character.toChars(TypeUtil.parseInt(str3, i3 + 2, 4, 16))).getBytes(str4);
                                                            System.arraycopy(bytes, 0, obj, i5, bytes.length);
                                                            i5 += bytes.length;
                                                            i10 = i8;
                                                        } catch (NumberFormatException e2) {
                                                            e = e2;
                                                            LOG.ignore(e);
                                                            i3 = i5 + 1;
                                                            obj[i5] = 63;
                                                            i5 = i8;
                                                            if (i5 < i7) {
                                                                charAt = str3.charAt(i6 + i5);
                                                                i10 = i5;
                                                                i8 = 37;
                                                                i9 = 255;
                                                                i5 = i3;
                                                            } else {
                                                                i10 = i5;
                                                                i5 = i10 - 1;
                                                                stringBuffer.append(new String(obj, 0, i3, str4));
                                                                i3 = i5;
                                                                i3++;
                                                                c = ' ';
                                                                i8 = 37;
                                                                i9 = 255;
                                                            }
                                                        }
                                                    } else {
                                                        i8 = i5 + 1;
                                                        try {
                                                            obj[i5] = 63;
                                                            i10 = i7;
                                                            i5 = i8;
                                                        } catch (NumberFormatException e3) {
                                                            e = e3;
                                                            i5 = i8;
                                                            i8 = i10;
                                                            LOG.ignore(e);
                                                            i3 = i5 + 1;
                                                            obj[i5] = 63;
                                                            i5 = i8;
                                                            if (i5 < i7) {
                                                                charAt = str3.charAt(i6 + i5);
                                                                i10 = i5;
                                                                i8 = 37;
                                                                i9 = 255;
                                                                i5 = i3;
                                                            } else {
                                                                i10 = i5;
                                                                i5 = i10 - 1;
                                                                stringBuffer.append(new String(obj, 0, i3, str4));
                                                                i3 = i5;
                                                                i3++;
                                                                c = ' ';
                                                                i8 = 37;
                                                                i9 = 255;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    i10 += 3;
                                                    obj[i5] = (byte) TypeUtil.parseInt(str3, i8, 2, 16);
                                                    i5++;
                                                }
                                                i3 = i5;
                                                i5 = i10;
                                            } catch (NumberFormatException e4) {
                                                e = e4;
                                                i8 = i10;
                                                LOG.ignore(e);
                                                i3 = i5 + 1;
                                                obj[i5] = 63;
                                                i5 = i8;
                                                if (i5 < i7) {
                                                    i10 = i5;
                                                    i5 = i10 - 1;
                                                    stringBuffer.append(new String(obj, 0, i3, str4));
                                                    i3 = i5;
                                                    i3++;
                                                    c = ' ';
                                                    i8 = 37;
                                                    i9 = 255;
                                                } else {
                                                    charAt = str3.charAt(i6 + i5);
                                                    i10 = i5;
                                                    i8 = 37;
                                                    i9 = 255;
                                                    i5 = i3;
                                                }
                                            }
                                        } else {
                                            i3 = i5 + 1;
                                            obj[i5] = 63;
                                            i5 = i7;
                                        }
                                        if (i5 < i7) {
                                            i10 = i5;
                                            break;
                                        }
                                        charAt = str3.charAt(i6 + i5);
                                        i10 = i5;
                                        i8 = 37;
                                        i9 = 255;
                                        i5 = i3;
                                    }
                                    i3 = i5;
                                    i5 = i10 - 1;
                                    stringBuffer.append(new String(obj, 0, i3, str4));
                                    i3 = i5;
                                } else if (stringBuffer != null) {
                                    stringBuffer.append(charAt);
                                }
                                i3++;
                                c = ' ';
                                i8 = 37;
                                i9 = 255;
                            }
                        }
                        if (stringBuffer == null) {
                            StringBuffer stringBuffer2 = new StringBuffer(i7);
                            stringBuffer2.append(str3, i6, i4 + 1);
                            stringBuffer = stringBuffer2;
                        } else {
                            stringBuffer.append(charAt);
                        }
                        i3++;
                        c = ' ';
                        i8 = 37;
                        i9 = 255;
                    } catch (Throwable e5) {
                        throw new RuntimeException(e5);
                    }
                }
                if (stringBuffer != null) {
                    return stringBuffer.toString();
                }
                if (i6 == 0 && str.length() == i7) {
                    return str3;
                }
                return str3.substring(i6, i6 + i7);
            }
        }
        int i11 = 0;
        while (i11 < i7) {
            i5 = i6 + i11;
            char charAt2 = str3.charAt(i5);
            if (charAt2 >= '\u0000') {
                if (charAt2 <= 'ÿ') {
                    if (charAt2 == c2) {
                        if (utf8Appendable == null) {
                            utf8Appendable = new Utf8StringBuffer(i7);
                            utf8Appendable.getStringBuffer().append(str3, i6, i5);
                        }
                        utf8Appendable.getStringBuffer().append(' ');
                    } else if (charAt2 == '%') {
                        if (utf8Appendable == null) {
                            utf8Appendable = new Utf8StringBuffer(i7);
                            utf8Appendable.getStringBuffer().append(str3, i6, i5);
                        }
                        Utf8Appendable utf8Appendable2 = utf8Appendable;
                        i4 = i11 + 2;
                        if (i4 < i7) {
                            i3 = i5 + 1;
                            try {
                                if ('u' == str3.charAt(i3)) {
                                    i11 += 5;
                                    if (i11 < i7) {
                                        utf8Appendable2.getStringBuffer().append(new String(Character.toChars(TypeUtil.parseInt(str3, i5 + 2, 4, 16))));
                                        i4 = i11;
                                    } else {
                                        try {
                                            utf8Appendable2.getStringBuffer().append('�');
                                            i4 = i7;
                                        } catch (NotUtf8Exception e6) {
                                            e5 = e6;
                                            i11 = i7;
                                            LOG.warn(e5.toString(), new Object[0]);
                                            LOG.debug(e5);
                                            utf8Appendable = utf8Appendable2;
                                            i11++;
                                            c2 = '+';
                                        } catch (NumberFormatException e7) {
                                            e5 = e7;
                                            i11 = i7;
                                            LOG.debug(e5);
                                            utf8Appendable2.getStringBuffer().append('�');
                                            utf8Appendable = utf8Appendable2;
                                            i11++;
                                            c2 = '+';
                                        }
                                    }
                                } else {
                                    try {
                                        utf8Appendable2.append((byte) TypeUtil.parseInt(str3, i3, 2, 16));
                                    } catch (NotUtf8Exception e8) {
                                        e5 = e8;
                                        i11 = i4;
                                        LOG.warn(e5.toString(), new Object[0]);
                                        LOG.debug(e5);
                                        utf8Appendable = utf8Appendable2;
                                        i11++;
                                        c2 = '+';
                                    } catch (NumberFormatException e9) {
                                        e5 = e9;
                                        i11 = i4;
                                        LOG.debug(e5);
                                        utf8Appendable2.getStringBuffer().append('�');
                                        utf8Appendable = utf8Appendable2;
                                        i11++;
                                        c2 = '+';
                                    }
                                }
                                utf8Appendable = utf8Appendable2;
                                i11 = i4;
                            } catch (NotUtf8Exception e10) {
                                e5 = e10;
                                LOG.warn(e5.toString(), new Object[0]);
                                LOG.debug(e5);
                                utf8Appendable = utf8Appendable2;
                                i11++;
                                c2 = '+';
                            } catch (NumberFormatException e11) {
                                e5 = e11;
                                LOG.debug(e5);
                                utf8Appendable2.getStringBuffer().append('�');
                                utf8Appendable = utf8Appendable2;
                                i11++;
                                c2 = '+';
                            }
                        } else {
                            utf8Appendable2.getStringBuffer().append('�');
                            i11 = i7;
                            utf8Appendable = utf8Appendable2;
                        }
                    } else if (utf8Appendable != null) {
                        utf8Appendable.getStringBuffer().append(charAt2);
                    }
                    i11++;
                    c2 = '+';
                }
            }
            if (utf8Appendable == null) {
                utf8Appendable = new Utf8StringBuffer(i7);
                utf8Appendable.getStringBuffer().append(str3, i6, i5 + 1);
            } else {
                utf8Appendable.getStringBuffer().append(charAt2);
            }
            i11++;
            c2 = '+';
        }
        if (utf8Appendable != null) {
            return utf8Appendable.toReplacedString();
        }
        if (i6 == 0 && str.length() == i7) {
            return str3;
        }
        return str3.substring(i6, i6 + i7);
    }

    public static String encodeString(String str) {
        return encodeString(str, ENCODING);
    }

    public static java.lang.String encodeString(java.lang.String r10, java.lang.String r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r11 != 0) goto L_0x0004;
    L_0x0002:
        r11 = ENCODING;
    L_0x0004:
        r0 = r10.getBytes(r11);	 Catch:{ UnsupportedEncodingException -> 0x0009 }
        goto L_0x000d;
    L_0x0009:
        r0 = r10.getBytes();
    L_0x000d:
        r1 = r0.length;
        r2 = r0.length;
        r2 = r2 * 3;
        r2 = new byte[r2];
        r3 = 0;
        r4 = 1;
        r4 = 0;
        r5 = 1;
        r6 = 0;
    L_0x0018:
        if (r4 >= r1) goto L_0x007f;
    L_0x001a:
        r7 = r0[r4];
        r8 = 32;
        if (r7 != r8) goto L_0x0029;
    L_0x0020:
        r5 = r6 + 1;
        r7 = 43;
        r2[r6] = r7;
        r6 = r5;
    L_0x0027:
        r5 = 0;
        goto L_0x007c;
    L_0x0029:
        r8 = 97;
        if (r7 < r8) goto L_0x0031;
    L_0x002d:
        r8 = 122; // 0x7a float:1.71E-43 double:6.03E-322;
        if (r7 <= r8) goto L_0x0041;
    L_0x0031:
        r8 = 65;
        if (r7 < r8) goto L_0x0039;
    L_0x0035:
        r8 = 90;
        if (r7 <= r8) goto L_0x0041;
    L_0x0039:
        r8 = 48;
        if (r7 < r8) goto L_0x0047;
    L_0x003d:
        r8 = 57;
        if (r7 > r8) goto L_0x0047;
    L_0x0041:
        r8 = r6 + 1;
        r2[r6] = r7;
        r6 = r8;
        goto L_0x007c;
    L_0x0047:
        r5 = r6 + 1;
        r8 = 37;
        r2[r6] = r8;
        r6 = r7 & 240;
        r6 = r6 >> 4;
        r6 = (byte) r6;
        r8 = 10;
        if (r6 < r8) goto L_0x005f;
    L_0x0056:
        r9 = r5 + 1;
        r6 = r6 + 65;
        r6 = r6 - r8;
        r6 = (byte) r6;
        r2[r5] = r6;
        goto L_0x0066;
    L_0x005f:
        r9 = r5 + 1;
        r6 = r6 + 48;
        r6 = (byte) r6;
        r2[r5] = r6;
    L_0x0066:
        r5 = r7 & 15;
        r5 = (byte) r5;
        if (r5 < r8) goto L_0x0074;
    L_0x006b:
        r6 = r9 + 1;
        r5 = r5 + 65;
        r5 = r5 - r8;
        r5 = (byte) r5;
        r2[r9] = r5;
        goto L_0x0027;
    L_0x0074:
        r6 = r9 + 1;
        r5 = r5 + 48;
        r5 = (byte) r5;
        r2[r9] = r5;
        goto L_0x0027;
    L_0x007c:
        r4 = r4 + 1;
        goto L_0x0018;
    L_0x007f:
        if (r5 == 0) goto L_0x0082;
    L_0x0081:
        return r10;
    L_0x0082:
        r10 = new java.lang.String;	 Catch:{ UnsupportedEncodingException -> 0x0088 }
        r10.<init>(r2, r3, r6, r11);	 Catch:{ UnsupportedEncodingException -> 0x0088 }
        return r10;
    L_0x0088:
        r10 = new java.lang.String;
        r10.<init>(r2, r3, r6);
        return r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.UrlEncoded.encodeString(java.lang.String, java.lang.String):java.lang.String");
    }

    public Object clone() {
        return new UrlEncoded(this);
    }
}
