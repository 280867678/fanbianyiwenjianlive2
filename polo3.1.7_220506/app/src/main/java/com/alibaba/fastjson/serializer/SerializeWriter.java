package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.RyuDouble;
import com.alibaba.fastjson.util.RyuFloat;
import com.flurry.android.Constants;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.List;
import okhttp3.HttpUrl;

/* loaded from: classes.dex */
public final class SerializeWriter extends Writer {
    public static int BUFFER_THRESHOLD;
    public static final int nonDirectFeatures;
    public boolean beanToArray;
    public boolean browserSecure;
    public char[] buf;
    public int count;
    public boolean disableCircularReferenceDetect;
    public int features;
    public char keySeperator;
    public int maxBufSize;
    public boolean notWriteDefaultValue;
    public boolean quoteFieldNames;
    public long sepcialBits;
    public boolean sortField;
    public boolean useSingleQuotes;
    public boolean writeDirect;
    public boolean writeEnumUsingName;
    public boolean writeEnumUsingToString;
    public boolean writeNonStringValueAsString;
    public final Writer writer;
    public static final ThreadLocal<char[]> bufLocal = new ThreadLocal<>();
    public static final ThreadLocal<byte[]> bytesBufLocal = new ThreadLocal<>();
    public static final char[] VALUE_TRUE = ":true".toCharArray();
    public static final char[] VALUE_FALSE = ":false".toCharArray();

    static {
        int parseInt;
        BUFFER_THRESHOLD = 131072;
        try {
            String stringProperty = IOUtils.getStringProperty("fastjson.serializer_buffer_threshold");
            if (stringProperty != null && stringProperty.length() > 0 && (parseInt = Integer.parseInt(stringProperty)) >= 64 && parseInt <= 65536) {
                BUFFER_THRESHOLD = parseInt * 1024;
            }
        } catch (Throwable unused) {
        }
        nonDirectFeatures = SerializerFeature.UseSingleQuotes.mask | 0 | SerializerFeature.BrowserCompatible.mask | SerializerFeature.PrettyFormat.mask | SerializerFeature.WriteEnumUsingToString.mask | SerializerFeature.WriteNonStringValueAsString.mask | SerializerFeature.WriteSlashAsSpecial.mask | SerializerFeature.IgnoreErrorGetter.mask | SerializerFeature.WriteClassName.mask | SerializerFeature.NotWriteDefaultValue.mask;
    }

    public SerializeWriter() {
        this((Writer) null);
    }

    private int encodeToUTF8(OutputStream outputStream) throws IOException {
        double d = this.count;
        Double.isNaN(d);
        int i = (int) (d * 3.0d);
        byte[] bArr = bytesBufLocal.get();
        if (bArr == null) {
            bArr = new byte[8192];
            bytesBufLocal.set(bArr);
        }
        byte[] bArr2 = bArr.length < i ? new byte[i] : bArr;
        int encodeUTF8 = IOUtils.encodeUTF8(this.buf, 0, this.count, bArr2);
        outputStream.write(bArr2, 0, encodeUTF8);
        if (bArr2 != bArr && bArr2.length <= BUFFER_THRESHOLD) {
            bytesBufLocal.set(bArr2);
        }
        return encodeUTF8;
    }

    private byte[] encodeToUTF8Bytes() {
        double d = this.count;
        Double.isNaN(d);
        int i = (int) (d * 3.0d);
        byte[] bArr = bytesBufLocal.get();
        if (bArr == null) {
            bArr = new byte[8192];
            bytesBufLocal.set(bArr);
        }
        byte[] bArr2 = bArr.length < i ? new byte[i] : bArr;
        int encodeUTF8 = IOUtils.encodeUTF8(this.buf, 0, this.count, bArr2);
        byte[] bArr3 = new byte[encodeUTF8];
        System.arraycopy(bArr2, 0, bArr3, 0, encodeUTF8);
        if (bArr2 != bArr && bArr2.length <= BUFFER_THRESHOLD) {
            bytesBufLocal.set(bArr2);
        }
        return bArr3;
    }

    private void writeEnumFieldValue(char c, String str, String str2) {
        if (this.useSingleQuotes) {
            writeFieldValue(c, str, str2);
        } else {
            writeFieldValueStringWithDoubleQuote(c, str, str2);
        }
    }

    private void writeKeyWithSingleQuoteIfHasSpecial(String str) {
        int i;
        byte[] bArr = IOUtils.specicalFlags_singleQuotes;
        int length = str.length();
        boolean z = true;
        int i2 = this.count + length + 1;
        int i3 = 0;
        if (i2 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i2);
            } else if (length == 0) {
                write(39);
                write(39);
                write(58);
                return;
            } else {
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        char charAt = str.charAt(i4);
                        if (charAt < bArr.length && bArr[charAt] != 0) {
                            break;
                        }
                        i4++;
                    } else {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    write(39);
                }
                while (i3 < length) {
                    char charAt2 = str.charAt(i3);
                    if (charAt2 >= bArr.length || bArr[charAt2] == 0) {
                        write(charAt2);
                    } else {
                        write(92);
                        write(IOUtils.replaceChars[charAt2]);
                    }
                    i3++;
                }
                if (z) {
                    write(39);
                }
                write(58);
                return;
            }
        }
        if (length == 0) {
            int i5 = this.count;
            if (i5 + 3 > this.buf.length) {
                expandCapacity(i5 + 3);
            }
            char[] cArr = this.buf;
            int i6 = this.count;
            this.count = i6 + 1;
            cArr[i6] = '\'';
            int i7 = this.count;
            this.count = i7 + 1;
            cArr[i7] = '\'';
            int i8 = this.count;
            this.count = i8 + 1;
            cArr[i8] = ':';
            return;
        }
        int i9 = this.count;
        int i10 = i9 + length;
        str.getChars(0, length, this.buf, i9);
        this.count = i2;
        int i11 = i9;
        boolean z2 = false;
        while (i11 < i10) {
            char[] cArr2 = this.buf;
            char c = cArr2[i11];
            if (c >= bArr.length || bArr[c] == 0) {
                i = i11;
            } else if (!z2) {
                i2 += 3;
                if (i2 > cArr2.length) {
                    expandCapacity(i2);
                }
                this.count = i2;
                char[] cArr3 = this.buf;
                int i12 = i11 + 1;
                System.arraycopy(cArr3, i12, cArr3, i11 + 3, (i10 - i11) - 1);
                char[] cArr4 = this.buf;
                System.arraycopy(cArr4, i3, cArr4, 1, i11);
                char[] cArr5 = this.buf;
                cArr5[i9] = '\'';
                cArr5[i12] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                int i13 = i12 + 1;
                cArr5[i13] = IOUtils.replaceChars[c];
                i10 += 2;
                cArr5[this.count - 2] = '\'';
                i = i13;
                z2 = true;
            } else {
                i2++;
                if (i2 > cArr2.length) {
                    expandCapacity(i2);
                }
                this.count = i2;
                char[] cArr6 = this.buf;
                i = i11 + 1;
                System.arraycopy(cArr6, i, cArr6, i11 + 2, i10 - i11);
                char[] cArr7 = this.buf;
                cArr7[i11] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                cArr7[i] = IOUtils.replaceChars[c];
                i10++;
            }
            i11 = i + 1;
            i3 = 0;
        }
        this.buf[i2 - 1] = ':';
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.writer != null && this.count > 0) {
            flush();
        }
        char[] cArr = this.buf;
        if (cArr.length <= BUFFER_THRESHOLD) {
            bufLocal.set(cArr);
        }
        this.buf = null;
    }

    public void computeFeatures() {
        boolean z = true;
        this.quoteFieldNames = (this.features & SerializerFeature.QuoteFieldNames.mask) != 0;
        this.useSingleQuotes = (this.features & SerializerFeature.UseSingleQuotes.mask) != 0;
        this.sortField = (this.features & SerializerFeature.SortField.mask) != 0;
        this.disableCircularReferenceDetect = (this.features & SerializerFeature.DisableCircularReferenceDetect.mask) != 0;
        this.beanToArray = (this.features & SerializerFeature.BeanToArray.mask) != 0;
        this.writeNonStringValueAsString = (this.features & SerializerFeature.WriteNonStringValueAsString.mask) != 0;
        this.notWriteDefaultValue = (this.features & SerializerFeature.NotWriteDefaultValue.mask) != 0;
        this.writeEnumUsingName = (this.features & SerializerFeature.WriteEnumUsingName.mask) != 0;
        this.writeEnumUsingToString = (this.features & SerializerFeature.WriteEnumUsingToString.mask) != 0;
        this.writeDirect = this.quoteFieldNames && (this.features & nonDirectFeatures) == 0 && (this.beanToArray || this.writeEnumUsingName);
        this.keySeperator = this.useSingleQuotes ? '\'' : '\"';
        if ((this.features & SerializerFeature.BrowserSecure.mask) == 0) {
            z = false;
        }
        this.browserSecure = z;
        this.sepcialBits = this.browserSecure ? 5764610843043954687L : (this.features & SerializerFeature.WriteSlashAsSpecial.mask) != 0 ? 140758963191807L : 21474836479L;
    }

    public void config(SerializerFeature serializerFeature, boolean z) {
        if (z) {
            this.features |= serializerFeature.getMask();
            if (serializerFeature == SerializerFeature.WriteEnumUsingToString) {
                this.features &= SerializerFeature.WriteEnumUsingName.getMask() ^ (-1);
            } else if (serializerFeature == SerializerFeature.WriteEnumUsingName) {
                this.features &= SerializerFeature.WriteEnumUsingToString.getMask() ^ (-1);
            }
        } else {
            this.features = (serializerFeature.getMask() ^ (-1)) & this.features;
        }
        computeFeatures();
    }

    public void expandCapacity(int i) {
        char[] cArr;
        int i2 = this.maxBufSize;
        if (i2 == -1 || i < i2) {
            char[] cArr2 = this.buf;
            int length = cArr2.length + (cArr2.length >> 1) + 1;
            if (length >= i) {
                i = length;
            }
            char[] cArr3 = new char[i];
            System.arraycopy(this.buf, 0, cArr3, 0, this.count);
            if (this.buf.length < BUFFER_THRESHOLD && ((cArr = bufLocal.get()) == null || cArr.length < this.buf.length)) {
                bufLocal.set(this.buf);
            }
            this.buf = cArr3;
            return;
        }
        throw new JSONException("serialize exceeded MAX_OUTPUT_LENGTH=" + this.maxBufSize + ", minimumCapacity=" + i);
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        Writer writer = this.writer;
        if (writer != null) {
            try {
                writer.write(this.buf, 0, this.count);
                this.writer.flush();
                this.count = 0;
            } catch (IOException e) {
                throw new JSONException(e.getMessage(), e);
            }
        }
    }

    public int getBufferLength() {
        return this.buf.length;
    }

    public int getMaxBufSize() {
        return this.maxBufSize;
    }

    public boolean isEnabled(SerializerFeature serializerFeature) {
        return (serializerFeature.mask & this.features) != 0;
    }

    public boolean isNotWriteDefaultValue() {
        return this.notWriteDefaultValue;
    }

    public boolean isSortField() {
        return this.sortField;
    }

    public void reset() {
        this.count = 0;
    }

    public void setMaxBufSize(int i) {
        if (i >= this.buf.length) {
            this.maxBufSize = i;
            return;
        }
        throw new JSONException("must > " + this.buf.length);
    }

    public int size() {
        return this.count;
    }

    public byte[] toBytes(String str) {
        Charset charset;
        if (str == null || "UTF-8".equals(str)) {
            charset = IOUtils.UTF8;
        } else {
            charset = Charset.forName(str);
        }
        return toBytes(charset);
    }

    public char[] toCharArray() {
        if (this.writer == null) {
            int i = this.count;
            char[] cArr = new char[i];
            System.arraycopy(this.buf, 0, cArr, 0, i);
            return cArr;
        }
        throw new UnsupportedOperationException("writer not null");
    }

    public char[] toCharArrayForSpringWebSocket() {
        if (this.writer == null) {
            int i = this.count;
            char[] cArr = new char[i - 2];
            System.arraycopy(this.buf, 1, cArr, 0, i - 2);
            return cArr;
        }
        throw new UnsupportedOperationException("writer not null");
    }

    public String toString() {
        return new String(this.buf, 0, this.count);
    }

    @Override // java.io.Writer
    public void write(int i) {
        int i2 = this.count + 1;
        if (i2 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i2);
            } else {
                flush();
                i2 = 1;
            }
        }
        this.buf[this.count] = (char) i;
        this.count = i2;
    }

    public void writeByteArray(byte[] bArr) {
        if (isEnabled(SerializerFeature.WriteClassName.mask)) {
            writeHex(bArr);
            return;
        }
        int length = bArr.length;
        char c = this.useSingleQuotes ? '\'' : '\"';
        if (length == 0) {
            write(this.useSingleQuotes ? "''" : "\"\"");
            return;
        }
        char[] cArr = IOUtils.f244CA;
        int i = (length / 3) * 3;
        int i2 = length - 1;
        int i3 = this.count;
        int i4 = (((i2 / 3) + 1) << 2) + i3 + 2;
        int i5 = 0;
        if (i4 > this.buf.length) {
            if (this.writer != null) {
                write(c);
                int i6 = 0;
                while (i6 < i) {
                    int i7 = i6 + 1;
                    int i8 = i7 + 1;
                    int i9 = ((bArr[i6] & Constants.UNKNOWN) << 16) | ((bArr[i7] & Constants.UNKNOWN) << 8);
                    i6 = i8 + 1;
                    int i10 = i9 | (bArr[i8] & Constants.UNKNOWN);
                    write(cArr[(i10 >>> 18) & 63]);
                    write(cArr[(i10 >>> 12) & 63]);
                    write(cArr[(i10 >>> 6) & 63]);
                    write(cArr[i10 & 63]);
                }
                int i11 = length - i;
                if (i11 > 0) {
                    int i12 = (bArr[i] & Constants.UNKNOWN) << 10;
                    if (i11 == 2) {
                        i5 = (bArr[i2] & Constants.UNKNOWN) << 2;
                    }
                    int i13 = i12 | i5;
                    write(cArr[i13 >> 12]);
                    write(cArr[(i13 >>> 6) & 63]);
                    write(i11 == 2 ? cArr[i13 & 63] : '=');
                    write(61);
                }
                write(c);
                return;
            }
            expandCapacity(i4);
        }
        this.count = i4;
        int i14 = i3 + 1;
        this.buf[i3] = c;
        int i15 = 0;
        while (i15 < i) {
            int i16 = i15 + 1;
            int i17 = i16 + 1;
            int i18 = ((bArr[i15] & Constants.UNKNOWN) << 16) | ((bArr[i16] & Constants.UNKNOWN) << 8);
            i15 = i17 + 1;
            int i19 = i18 | (bArr[i17] & Constants.UNKNOWN);
            char[] cArr2 = this.buf;
            int i20 = i14 + 1;
            cArr2[i14] = cArr[(i19 >>> 18) & 63];
            int i21 = i20 + 1;
            cArr2[i20] = cArr[(i19 >>> 12) & 63];
            int i22 = i21 + 1;
            cArr2[i21] = cArr[(i19 >>> 6) & 63];
            i14 = i22 + 1;
            cArr2[i22] = cArr[i19 & 63];
        }
        int i23 = length - i;
        if (i23 > 0) {
            int i24 = (bArr[i] & Constants.UNKNOWN) << 10;
            if (i23 == 2) {
                i5 = (bArr[i2] & Constants.UNKNOWN) << 2;
            }
            int i25 = i24 | i5;
            char[] cArr3 = this.buf;
            cArr3[i4 - 5] = cArr[i25 >> 12];
            cArr3[i4 - 4] = cArr[(i25 >>> 6) & 63];
            cArr3[i4 - 3] = i23 == 2 ? cArr[i25 & 63] : '=';
            this.buf[i4 - 2] = '=';
        }
        this.buf[i4 - 1] = c;
    }

    public void writeDouble(double d, boolean z) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            writeNull();
            return;
        }
        int i = this.count + 24;
        if (i > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i);
            } else {
                String ryuDouble = RyuDouble.toString(d);
                write(ryuDouble, 0, ryuDouble.length());
                if (z && isEnabled(SerializerFeature.WriteClassName)) {
                    write(68);
                    return;
                }
                return;
            }
        }
        this.count += RyuDouble.toString(d, this.buf, this.count);
        if (z && isEnabled(SerializerFeature.WriteClassName)) {
            write(68);
        }
    }

    public void writeEnum(Enum<?> r3) {
        if (r3 == null) {
            writeNull();
            return;
        }
        String str = null;
        if (this.writeEnumUsingName && !this.writeEnumUsingToString) {
            str = r3.name();
        } else if (this.writeEnumUsingToString) {
            str = r3.toString();
        }
        if (str != null) {
            int i = isEnabled(SerializerFeature.UseSingleQuotes) ? 39 : 34;
            write(i);
            write(str);
            write(i);
            return;
        }
        writeInt(r3.ordinal());
    }

    public void writeFieldName(String str) {
        writeFieldName(str, false);
    }

    public void writeFieldNameDirect(String str) {
        int length = str.length();
        int i = this.count + length + 3;
        if (i > this.buf.length) {
            expandCapacity(i);
        }
        int i2 = this.count;
        char[] cArr = this.buf;
        cArr[i2] = '\"';
        str.getChars(0, length, cArr, i2 + 1);
        this.count = i;
        char[] cArr2 = this.buf;
        int i3 = this.count;
        cArr2[i3 - 2] = '\"';
        cArr2[i3 - 1] = ':';
    }

    public void writeFieldValue(char c, String str, char c2) {
        write(c);
        writeFieldName(str);
        if (c2 == 0) {
            writeString("\u0000");
        } else {
            writeString(Character.toString(c2));
        }
    }

    public void writeFieldValueStringWithDoubleQuote(char c, String str, String str2) {
        int length = str.length();
        int i = this.count;
        int length2 = str2.length();
        int i2 = i + length + length2 + 6;
        if (i2 > this.buf.length) {
            if (this.writer != null) {
                write(c);
                writeStringWithDoubleQuote(str, ':');
                writeStringWithDoubleQuote(str2, (char) 0);
                return;
            }
            expandCapacity(i2);
        }
        char[] cArr = this.buf;
        int i3 = this.count;
        cArr[i3] = c;
        int i4 = i3 + 2;
        int i5 = i4 + length;
        cArr[i3 + 1] = '\"';
        str.getChars(0, length, cArr, i4);
        this.count = i2;
        char[] cArr2 = this.buf;
        cArr2[i5] = '\"';
        int i6 = i5 + 1;
        int i7 = i6 + 1;
        cArr2[i6] = ':';
        cArr2[i7] = '\"';
        str2.getChars(0, length2, cArr2, i7 + 1);
        this.buf[this.count - 1] = '\"';
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d7, code lost:
        if (r7[r5] == 4) goto L_0x00d9;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeFieldValueStringWithDoubleQuoteCheck(char c, String str, String str2) {
        int i;
        int i2;
        int length = str.length();
        int i3 = this.count;
        if (str2 == null) {
            i2 = i3 + length + 8;
            i = 4;
        } else {
            i = str2.length();
            i2 = i3 + length + i + 6;
        }
        if (i2 > this.buf.length) {
            if (this.writer != null) {
                write(c);
                writeStringWithDoubleQuote(str, ':');
                writeStringWithDoubleQuote(str2, (char) 0);
                return;
            }
            expandCapacity(i2);
        }
        char[] cArr = this.buf;
        int i4 = this.count;
        cArr[i4] = c;
        int i5 = i4 + 2;
        int i6 = i5 + length;
        cArr[i4 + 1] = '\"';
        str.getChars(0, length, cArr, i5);
        this.count = i2;
        char[] cArr2 = this.buf;
        cArr2[i6] = '\"';
        int i7 = i6 + 1;
        int i8 = i7 + 1;
        cArr2[i7] = ':';
        if (str2 == null) {
            int i9 = i8 + 1;
            cArr2[i8] = 'n';
            int i10 = i9 + 1;
            cArr2[i9] = 'u';
            cArr2[i10] = 'l';
            cArr2[i10 + 1] = 'l';
            return;
        }
        int i11 = i8 + 1;
        cArr2[i8] = '\"';
        int i12 = i11 + i;
        str2.getChars(0, i, cArr2, i11);
        int i13 = i2;
        int i14 = 0;
        char c2 = 0;
        int i15 = -1;
        int i16 = -1;
        for (int i17 = i11; i17 < i12; i17++) {
            char c3 = this.buf[i17];
            if (c3 >= ']') {
                if (c3 >= 127 && (c3 == 8232 || c3 == 8233 || c3 < 160)) {
                    if (i15 == -1) {
                        i15 = i17;
                    }
                    i14++;
                    i13 += 4;
                    i16 = i17;
                }
            } else if ((c3 < '@' && (this.sepcialBits & (1 << c3)) != 0) || c3 == '\\') {
                i14++;
                if (!(c3 == '(' || c3 == ')' || c3 == '<' || c3 == '>')) {
                    byte[] bArr = IOUtils.specicalFlags_doubleQuotes;
                    if (c3 < bArr.length) {
                    }
                    if (i15 == -1) {
                        i15 = i17;
                        i16 = i15;
                    }
                    i16 = i17;
                }
                i13 += 4;
                if (i15 == -1) {
                }
                i16 = i17;
            }
            c2 = c3;
        }
        if (i14 > 0) {
            int i18 = i13 + i14;
            if (i18 > this.buf.length) {
                expandCapacity(i18);
            }
            this.count = i18;
            if (i14 == 1) {
                if (c2 == 8232) {
                    int i19 = i16 + 1;
                    char[] cArr3 = this.buf;
                    System.arraycopy(cArr3, i19, cArr3, i16 + 6, (i12 - i16) - 1);
                    char[] cArr4 = this.buf;
                    cArr4[i16] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr4[i19] = 'u';
                    int i20 = i19 + 1;
                    cArr4[i20] = '2';
                    int i21 = i20 + 1;
                    cArr4[i21] = '0';
                    int i22 = i21 + 1;
                    cArr4[i22] = '2';
                    cArr4[i22 + 1] = '8';
                } else if (c2 == 8233) {
                    int i23 = i16 + 1;
                    char[] cArr5 = this.buf;
                    System.arraycopy(cArr5, i23, cArr5, i16 + 6, (i12 - i16) - 1);
                    char[] cArr6 = this.buf;
                    cArr6[i16] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr6[i23] = 'u';
                    int i24 = i23 + 1;
                    cArr6[i24] = '2';
                    int i25 = i24 + 1;
                    cArr6[i25] = '0';
                    int i26 = i25 + 1;
                    cArr6[i26] = '2';
                    cArr6[i26 + 1] = '9';
                } else if (c2 == '(' || c2 == ')' || c2 == '<' || c2 == '>') {
                    int i27 = i16 + 1;
                    char[] cArr7 = this.buf;
                    System.arraycopy(cArr7, i27, cArr7, i16 + 6, (i12 - i16) - 1);
                    char[] cArr8 = this.buf;
                    cArr8[i16] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    int i28 = i27 + 1;
                    cArr8[i27] = 'u';
                    int i29 = i28 + 1;
                    char[] cArr9 = IOUtils.DIGITS;
                    cArr8[i28] = cArr9[(c2 >>> '\f') & 15];
                    int i30 = i29 + 1;
                    cArr8[i29] = cArr9[(c2 >>> '\b') & 15];
                    cArr8[i30] = cArr9[(c2 >>> 4) & 15];
                    cArr8[i30 + 1] = cArr9[c2 & 15];
                } else {
                    byte[] bArr2 = IOUtils.specicalFlags_doubleQuotes;
                    if (c2 >= bArr2.length || bArr2[c2] != 4) {
                        int i31 = i16 + 1;
                        char[] cArr10 = this.buf;
                        System.arraycopy(cArr10, i31, cArr10, i16 + 2, (i12 - i16) - 1);
                        char[] cArr11 = this.buf;
                        cArr11[i16] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr11[i31] = IOUtils.replaceChars[c2];
                    } else {
                        int i32 = i16 + 1;
                        char[] cArr12 = this.buf;
                        System.arraycopy(cArr12, i32, cArr12, i16 + 6, (i12 - i16) - 1);
                        char[] cArr13 = this.buf;
                        cArr13[i16] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        int i33 = i32 + 1;
                        cArr13[i32] = 'u';
                        int i34 = i33 + 1;
                        char[] cArr14 = IOUtils.DIGITS;
                        cArr13[i33] = cArr14[(c2 >>> '\f') & 15];
                        int i35 = i34 + 1;
                        cArr13[i34] = cArr14[(c2 >>> '\b') & 15];
                        cArr13[i35] = cArr14[(c2 >>> 4) & 15];
                        cArr13[i35 + 1] = cArr14[c2 & 15];
                    }
                }
            } else if (i14 > 1) {
                for (int i36 = i15 - i11; i36 < str2.length(); i36++) {
                    char charAt = str2.charAt(i36);
                    if (this.browserSecure && (charAt == '(' || charAt == ')' || charAt == '<' || charAt == '>')) {
                        char[] cArr15 = this.buf;
                        int i37 = i15 + 1;
                        cArr15[i15] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        int i38 = i37 + 1;
                        cArr15[i37] = 'u';
                        int i39 = i38 + 1;
                        char[] cArr16 = IOUtils.DIGITS;
                        cArr15[i38] = cArr16[(charAt >>> '\f') & 15];
                        int i40 = i39 + 1;
                        cArr15[i39] = cArr16[(charAt >>> '\b') & 15];
                        int i41 = i40 + 1;
                        cArr15[i40] = cArr16[(charAt >>> 4) & 15];
                        i15 = i41 + 1;
                        cArr15[i41] = cArr16[charAt & 15];
                    }
                    byte[] bArr3 = IOUtils.specicalFlags_doubleQuotes;
                    if ((charAt < bArr3.length && bArr3[charAt] != 0) || (charAt == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        char[] cArr17 = this.buf;
                        int i42 = i15 + 1;
                        cArr17[i15] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        if (IOUtils.specicalFlags_doubleQuotes[charAt] == 4) {
                            int i43 = i42 + 1;
                            cArr17[i42] = 'u';
                            int i44 = i43 + 1;
                            char[] cArr18 = IOUtils.DIGITS;
                            cArr17[i43] = cArr18[(charAt >>> '\f') & 15];
                            int i45 = i44 + 1;
                            cArr17[i44] = cArr18[(charAt >>> '\b') & 15];
                            int i46 = i45 + 1;
                            cArr17[i45] = cArr18[(charAt >>> 4) & 15];
                            i15 = i46 + 1;
                            cArr17[i46] = cArr18[charAt & 15];
                        } else {
                            i15 = i42 + 1;
                            cArr17[i42] = IOUtils.replaceChars[charAt];
                        }
                    } else if (charAt == 8232 || charAt == 8233) {
                        char[] cArr19 = this.buf;
                        int i47 = i15 + 1;
                        cArr19[i15] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        int i48 = i47 + 1;
                        cArr19[i47] = 'u';
                        int i49 = i48 + 1;
                        char[] cArr20 = IOUtils.DIGITS;
                        cArr19[i48] = cArr20[(charAt >>> '\f') & 15];
                        int i50 = i49 + 1;
                        cArr19[i49] = cArr20[(charAt >>> '\b') & 15];
                        int i51 = i50 + 1;
                        cArr19[i50] = cArr20[(charAt >>> 4) & 15];
                        i15 = i51 + 1;
                        cArr19[i51] = cArr20[charAt & 15];
                    } else {
                        i15++;
                        this.buf[i15] = charAt;
                    }
                }
            }
        }
        this.buf[this.count - 1] = '\"';
    }

    public void writeFloat(float f, boolean z) {
        if (f != f || f == Float.POSITIVE_INFINITY || f == Float.NEGATIVE_INFINITY) {
            writeNull();
            return;
        }
        int i = this.count + 15;
        if (i > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i);
            } else {
                String ryuFloat = RyuFloat.toString(f);
                write(ryuFloat, 0, ryuFloat.length());
                if (z && isEnabled(SerializerFeature.WriteClassName)) {
                    write(70);
                    return;
                }
                return;
            }
        }
        this.count += RyuFloat.toString(f, this.buf, this.count);
        if (z && isEnabled(SerializerFeature.WriteClassName)) {
            write(70);
        }
    }

    public void writeHex(byte[] bArr) {
        int length = this.count + (bArr.length * 2) + 3;
        if (length > this.buf.length) {
            expandCapacity(length);
        }
        char[] cArr = this.buf;
        int i = this.count;
        this.count = i + 1;
        cArr[i] = 'x';
        int i2 = this.count;
        this.count = i2 + 1;
        cArr[i2] = '\'';
        for (byte b : bArr) {
            int i3 = b & Constants.UNKNOWN;
            int i4 = i3 >> 4;
            int i5 = i3 & 15;
            char[] cArr2 = this.buf;
            int i6 = this.count;
            this.count = i6 + 1;
            int i7 = 48;
            cArr2[i6] = (char) (i4 + (i4 < 10 ? 48 : 55));
            char[] cArr3 = this.buf;
            int i8 = this.count;
            this.count = i8 + 1;
            if (i5 >= 10) {
                i7 = 55;
            }
            cArr3[i8] = (char) (i5 + i7);
        }
        char[] cArr4 = this.buf;
        int i9 = this.count;
        this.count = i9 + 1;
        cArr4[i9] = '\'';
    }

    public void writeInt(int i) {
        if (i == Integer.MIN_VALUE) {
            write("-2147483648");
            return;
        }
        int stringSize = i < 0 ? IOUtils.stringSize(-i) + 1 : IOUtils.stringSize(i);
        int i2 = this.count + stringSize;
        if (i2 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i2);
            } else {
                char[] cArr = new char[stringSize];
                IOUtils.getChars(i, stringSize, cArr);
                write(cArr, 0, cArr.length);
                return;
            }
        }
        IOUtils.getChars(i, i2, this.buf);
        this.count = i2;
    }

    public void writeLong(long j) {
        boolean z = isEnabled(SerializerFeature.BrowserCompatible) && !isEnabled(SerializerFeature.WriteClassName) && (j > 9007199254740991L || j < -9007199254740991L);
        if (j != Long.MIN_VALUE) {
            int stringSize = j < 0 ? IOUtils.stringSize(-j) + 1 : IOUtils.stringSize(j);
            int i = this.count + stringSize;
            if (z) {
                i += 2;
            }
            if (i > this.buf.length) {
                if (this.writer == null) {
                    expandCapacity(i);
                } else {
                    char[] cArr = new char[stringSize];
                    IOUtils.getChars(j, stringSize, cArr);
                    if (z) {
                        write(34);
                        write(cArr, 0, cArr.length);
                        write(34);
                        return;
                    }
                    write(cArr, 0, cArr.length);
                    return;
                }
            }
            if (z) {
                char[] cArr2 = this.buf;
                cArr2[this.count] = '\"';
                int i2 = i - 1;
                IOUtils.getChars(j, i2, cArr2);
                this.buf[i2] = '\"';
            } else {
                IOUtils.getChars(j, i, this.buf);
            }
            this.count = i;
        } else if (z) {
            write("\"-9223372036854775808\"");
        } else {
            write("-9223372036854775808");
        }
    }

    public void writeLongAndChar(long j, char c) throws IOException {
        writeLong(j);
        write(c);
    }

    public void writeNull() {
        write("null");
    }

    public void writeString(String str, char c) {
        if (this.useSingleQuotes) {
            writeStringWithSingleQuote(str);
            write(c);
            return;
        }
        writeStringWithDoubleQuote(str, c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x02ff, code lost:
        if (r5[r7] == 4) goto L_0x0301;
     */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0306  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeStringWithDoubleQuote(String str, char c) {
        if (str == null) {
            writeNull();
            if (c != 0) {
                write(c);
                return;
            }
            return;
        }
        int length = str.length();
        int i = this.count + length + 2;
        if (c != 0) {
            i++;
        }
        if (i > this.buf.length) {
            if (this.writer != null) {
                write(34);
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char charAt = str.charAt(i2);
                    if (isEnabled(SerializerFeature.BrowserSecure) && (charAt == '(' || charAt == ')' || charAt == '<' || charAt == '>')) {
                        write(92);
                        write(117);
                        write(IOUtils.DIGITS[(charAt >>> '\f') & 15]);
                        write(IOUtils.DIGITS[(charAt >>> '\b') & 15]);
                        write(IOUtils.DIGITS[(charAt >>> 4) & 15]);
                        write(IOUtils.DIGITS[charAt & 15]);
                    } else if (!isEnabled(SerializerFeature.BrowserCompatible)) {
                        byte[] bArr = IOUtils.specicalFlags_doubleQuotes;
                        if ((charAt < bArr.length && bArr[charAt] != 0) || (charAt == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                            write(92);
                            if (IOUtils.specicalFlags_doubleQuotes[charAt] == 4) {
                                write(117);
                                write(IOUtils.DIGITS[(charAt >>> '\f') & 15]);
                                write(IOUtils.DIGITS[(charAt >>> '\b') & 15]);
                                write(IOUtils.DIGITS[(charAt >>> 4) & 15]);
                                write(IOUtils.DIGITS[charAt & 15]);
                            } else {
                                write(IOUtils.replaceChars[charAt]);
                            }
                        }
                        write(charAt);
                    } else if (charAt == '\b' || charAt == '\f' || charAt == '\n' || charAt == '\r' || charAt == '\t' || charAt == '\"' || charAt == '/' || charAt == '\\') {
                        write(92);
                        write(IOUtils.replaceChars[charAt]);
                    } else if (charAt < ' ') {
                        write(92);
                        write(117);
                        write(48);
                        write(48);
                        int i3 = charAt * 2;
                        write(IOUtils.ASCII_CHARS[i3]);
                        write(IOUtils.ASCII_CHARS[i3 + 1]);
                    } else {
                        if (charAt >= 127) {
                            write(92);
                            write(117);
                            write(IOUtils.DIGITS[(charAt >>> '\f') & 15]);
                            write(IOUtils.DIGITS[(charAt >>> '\b') & 15]);
                            write(IOUtils.DIGITS[(charAt >>> 4) & 15]);
                            write(IOUtils.DIGITS[charAt & 15]);
                        }
                        write(charAt);
                    }
                }
                write(34);
                if (c != 0) {
                    write(c);
                    return;
                }
                return;
            }
            expandCapacity(i);
        }
        int i4 = this.count;
        int i5 = i4 + 1;
        int i6 = i5 + length;
        char[] cArr = this.buf;
        cArr[i4] = '\"';
        str.getChars(0, length, cArr, i5);
        this.count = i;
        int i7 = -1;
        if (isEnabled(SerializerFeature.BrowserCompatible)) {
            for (int i8 = i5; i8 < i6; i8++) {
                char c2 = this.buf[i8];
                if (c2 == '\"' || c2 == '/' || c2 == '\\' || c2 == '\b' || c2 == '\f' || c2 == '\n' || c2 == '\r' || c2 == '\t') {
                    i++;
                } else if (c2 < ' ' || c2 >= 127) {
                    i += 5;
                }
                i7 = i8;
            }
            if (i > this.buf.length) {
                expandCapacity(i);
            }
            this.count = i;
            while (i7 >= i5) {
                char[] cArr2 = this.buf;
                char c3 = cArr2[i7];
                if (c3 == '\b' || c3 == '\f' || c3 == '\n' || c3 == '\r' || c3 == '\t') {
                    char[] cArr3 = this.buf;
                    int i9 = i7 + 1;
                    System.arraycopy(cArr3, i9, cArr3, i7 + 2, (i6 - i7) - 1);
                    char[] cArr4 = this.buf;
                    cArr4[i7] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr4[i9] = IOUtils.replaceChars[c3];
                } else if (c3 == '\"' || c3 == '/' || c3 == '\\') {
                    char[] cArr5 = this.buf;
                    int i10 = i7 + 1;
                    System.arraycopy(cArr5, i10, cArr5, i7 + 2, (i6 - i7) - 1);
                    char[] cArr6 = this.buf;
                    cArr6[i7] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr6[i10] = c3;
                } else {
                    if (c3 < ' ') {
                        int i11 = i7 + 1;
                        System.arraycopy(cArr2, i11, cArr2, i7 + 6, (i6 - i7) - 1);
                        char[] cArr7 = this.buf;
                        cArr7[i7] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr7[i11] = 'u';
                        cArr7[i7 + 2] = '0';
                        cArr7[i7 + 3] = '0';
                        char[] cArr8 = IOUtils.ASCII_CHARS;
                        int i12 = c3 * 2;
                        cArr7[i7 + 4] = cArr8[i12];
                        cArr7[i7 + 5] = cArr8[i12 + 1];
                    } else if (c3 >= 127) {
                        int i13 = i7 + 1;
                        System.arraycopy(cArr2, i13, cArr2, i7 + 6, (i6 - i7) - 1);
                        char[] cArr9 = this.buf;
                        cArr9[i7] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr9[i13] = 'u';
                        char[] cArr10 = IOUtils.DIGITS;
                        cArr9[i7 + 2] = cArr10[(c3 >>> '\f') & 15];
                        cArr9[i7 + 3] = cArr10[(c3 >>> '\b') & 15];
                        cArr9[i7 + 4] = cArr10[(c3 >>> 4) & 15];
                        cArr9[i7 + 5] = cArr10[c3 & 15];
                    } else {
                        i7--;
                    }
                    i6 += 5;
                    i7--;
                }
                i6++;
                i7--;
            }
            if (c != 0) {
                char[] cArr11 = this.buf;
                int i14 = this.count;
                cArr11[i14 - 2] = '\"';
                cArr11[i14 - 1] = c;
                return;
            }
            this.buf[this.count - 1] = '\"';
            return;
        }
        int i15 = i;
        int i16 = 0;
        char c4 = 0;
        int i17 = -1;
        int i18 = -1;
        for (int i19 = i5; i19 < i6; i19++) {
            char c5 = this.buf[i19];
            if (c5 >= ']') {
                if (c5 >= 127 && (c5 == 8232 || c5 == 8233 || c5 < 160)) {
                    if (i17 == i7) {
                        i17 = i19;
                    }
                    i16++;
                    i15 += 4;
                    i18 = i19;
                }
            } else if ((c5 < '@' && (this.sepcialBits & (1 << c5)) != 0) || c5 == '\\') {
                i16++;
                if (!(c5 == '(' || c5 == ')' || c5 == '<' || c5 == '>')) {
                    byte[] bArr2 = IOUtils.specicalFlags_doubleQuotes;
                    if (c5 < bArr2.length) {
                    }
                    i7 = -1;
                    if (i17 == -1) {
                        i17 = i19;
                        i18 = i17;
                    }
                    i18 = i19;
                }
                i15 += 4;
                i7 = -1;
                if (i17 == -1) {
                }
                i18 = i19;
            } else {
                i7 = -1;
            }
            c4 = c5;
        }
        if (i16 > 0) {
            int i20 = i15 + i16;
            if (i20 > this.buf.length) {
                expandCapacity(i20);
            }
            this.count = i20;
            if (i16 == 1) {
                if (c4 == 8232) {
                    int i21 = i18 + 1;
                    char[] cArr12 = this.buf;
                    System.arraycopy(cArr12, i21, cArr12, i18 + 6, (i6 - i18) - 1);
                    char[] cArr13 = this.buf;
                    cArr13[i18] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr13[i21] = 'u';
                    int i22 = i21 + 1;
                    cArr13[i22] = '2';
                    int i23 = i22 + 1;
                    cArr13[i23] = '0';
                    int i24 = i23 + 1;
                    cArr13[i24] = '2';
                    cArr13[i24 + 1] = '8';
                } else if (c4 == 8233) {
                    int i25 = i18 + 1;
                    char[] cArr14 = this.buf;
                    System.arraycopy(cArr14, i25, cArr14, i18 + 6, (i6 - i18) - 1);
                    char[] cArr15 = this.buf;
                    cArr15[i18] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr15[i25] = 'u';
                    int i26 = i25 + 1;
                    cArr15[i26] = '2';
                    int i27 = i26 + 1;
                    cArr15[i27] = '0';
                    int i28 = i27 + 1;
                    cArr15[i28] = '2';
                    cArr15[i28 + 1] = '9';
                } else if (c4 == '(' || c4 == ')' || c4 == '<' || c4 == '>') {
                    int i29 = i18 + 1;
                    char[] cArr16 = this.buf;
                    System.arraycopy(cArr16, i29, cArr16, i18 + 6, (i6 - i18) - 1);
                    char[] cArr17 = this.buf;
                    cArr17[i18] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr17[i29] = 'u';
                    int i30 = i29 + 1;
                    char[] cArr18 = IOUtils.DIGITS;
                    cArr17[i30] = cArr18[(c4 >>> '\f') & 15];
                    int i31 = i30 + 1;
                    cArr17[i31] = cArr18[(c4 >>> '\b') & 15];
                    int i32 = i31 + 1;
                    cArr17[i32] = cArr18[(c4 >>> 4) & 15];
                    cArr17[i32 + 1] = cArr18[c4 & 15];
                } else {
                    byte[] bArr3 = IOUtils.specicalFlags_doubleQuotes;
                    if (c4 >= bArr3.length || bArr3[c4] != 4) {
                        int i33 = i18 + 1;
                        char[] cArr19 = this.buf;
                        System.arraycopy(cArr19, i33, cArr19, i18 + 2, (i6 - i18) - 1);
                        char[] cArr20 = this.buf;
                        cArr20[i18] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr20[i33] = IOUtils.replaceChars[c4];
                    } else {
                        int i34 = i18 + 1;
                        char[] cArr21 = this.buf;
                        System.arraycopy(cArr21, i34, cArr21, i18 + 6, (i6 - i18) - 1);
                        char[] cArr22 = this.buf;
                        cArr22[i18] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        int i35 = i34 + 1;
                        cArr22[i34] = 'u';
                        int i36 = i35 + 1;
                        char[] cArr23 = IOUtils.DIGITS;
                        cArr22[i35] = cArr23[(c4 >>> '\f') & 15];
                        int i37 = i36 + 1;
                        cArr22[i36] = cArr23[(c4 >>> '\b') & 15];
                        cArr22[i37] = cArr23[(c4 >>> 4) & 15];
                        cArr22[i37 + 1] = cArr23[c4 & 15];
                    }
                }
            } else if (i16 > 1) {
                for (int i38 = i17 - i5; i38 < str.length(); i38++) {
                    char charAt2 = str.charAt(i38);
                    if (!this.browserSecure || !(charAt2 == '(' || charAt2 == ')' || charAt2 == '<' || charAt2 == '>')) {
                        byte[] bArr4 = IOUtils.specicalFlags_doubleQuotes;
                        if ((charAt2 >= bArr4.length || bArr4[charAt2] == 0) && (charAt2 != '/' || !isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                            if (charAt2 == 8232 || charAt2 == 8233) {
                                char[] cArr24 = this.buf;
                                int i39 = i17 + 1;
                                cArr24[i17] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                                int i40 = i39 + 1;
                                cArr24[i39] = 'u';
                                int i41 = i40 + 1;
                                char[] cArr25 = IOUtils.DIGITS;
                                cArr24[i40] = cArr25[(charAt2 >>> '\f') & 15];
                                int i42 = i41 + 1;
                                cArr24[i41] = cArr25[(charAt2 >>> '\b') & 15];
                                int i43 = i42 + 1;
                                cArr24[i42] = cArr25[(charAt2 >>> 4) & 15];
                                i17 = i43 + 1;
                                cArr24[i43] = cArr25[charAt2 & 15];
                            } else {
                                i17++;
                                this.buf[i17] = charAt2;
                            }
                        }
                        char[] cArr26 = this.buf;
                        int i44 = i17 + 1;
                        cArr26[i17] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        if (IOUtils.specicalFlags_doubleQuotes[charAt2] == 4) {
                            int i45 = i44 + 1;
                            cArr26[i44] = 'u';
                            int i46 = i45 + 1;
                            char[] cArr27 = IOUtils.DIGITS;
                            cArr26[i45] = cArr27[(charAt2 >>> '\f') & 15];
                            int i47 = i46 + 1;
                            cArr26[i46] = cArr27[(charAt2 >>> '\b') & 15];
                            int i48 = i47 + 1;
                            cArr26[i47] = cArr27[(charAt2 >>> 4) & 15];
                            i17 = i48 + 1;
                            cArr26[i48] = cArr27[charAt2 & 15];
                        } else {
                            i17 = i44 + 1;
                            cArr26[i44] = IOUtils.replaceChars[charAt2];
                        }
                    } else {
                        char[] cArr28 = this.buf;
                        int i49 = i17 + 1;
                        cArr28[i17] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        int i50 = i49 + 1;
                        cArr28[i49] = 'u';
                        int i51 = i50 + 1;
                        char[] cArr29 = IOUtils.DIGITS;
                        cArr28[i50] = cArr29[(charAt2 >>> '\f') & 15];
                        int i52 = i51 + 1;
                        cArr28[i51] = cArr29[(charAt2 >>> '\b') & 15];
                        int i53 = i52 + 1;
                        cArr28[i52] = cArr29[(charAt2 >>> 4) & 15];
                        i17 = i53 + 1;
                        cArr28[i53] = cArr29[charAt2 & 15];
                    }
                }
            }
        }
        if (c != 0) {
            char[] cArr30 = this.buf;
            int i54 = this.count;
            cArr30[i54 - 2] = '\"';
            cArr30[i54 - 1] = c;
            return;
        }
        this.buf[this.count - 1] = '\"';
    }

    public void writeStringWithSingleQuote(String str) {
        int i = 0;
        if (str == null) {
            int i2 = this.count + 4;
            if (i2 > this.buf.length) {
                expandCapacity(i2);
            }
            "null".getChars(0, 4, this.buf, this.count);
            this.count = i2;
            return;
        }
        int length = str.length();
        int i3 = this.count + length + 2;
        if (i3 > this.buf.length) {
            if (this.writer != null) {
                write(39);
                while (i < str.length()) {
                    char charAt = str.charAt(i);
                    if (charAt <= '\r' || charAt == '\\' || charAt == '\'' || (charAt == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        write(92);
                        write(IOUtils.replaceChars[charAt]);
                    } else {
                        write(charAt);
                    }
                    i++;
                }
                write(39);
                return;
            }
            expandCapacity(i3);
        }
        int i4 = this.count;
        int i5 = i4 + 1;
        int i6 = i5 + length;
        char[] cArr = this.buf;
        cArr[i4] = '\'';
        str.getChars(0, length, cArr, i5);
        this.count = i3;
        int i7 = -1;
        char c = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char c2 = this.buf[i8];
            if (c2 <= '\r' || c2 == '\\' || c2 == '\'' || (c2 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                i++;
                i7 = i8;
                c = c2;
            }
        }
        int i9 = i3 + i;
        if (i9 > this.buf.length) {
            expandCapacity(i9);
        }
        this.count = i9;
        if (i == 1) {
            char[] cArr2 = this.buf;
            int i10 = i7 + 1;
            System.arraycopy(cArr2, i10, cArr2, i7 + 2, (i6 - i7) - 1);
            char[] cArr3 = this.buf;
            cArr3[i7] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
            cArr3[i10] = IOUtils.replaceChars[c];
        } else if (i > 1) {
            char[] cArr4 = this.buf;
            int i11 = i7 + 1;
            System.arraycopy(cArr4, i11, cArr4, i7 + 2, (i6 - i7) - 1);
            char[] cArr5 = this.buf;
            cArr5[i7] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
            cArr5[i11] = IOUtils.replaceChars[c];
            int i12 = i6 + 1;
            for (int i13 = i11 - 2; i13 >= i5; i13--) {
                char c3 = this.buf[i13];
                if (c3 <= '\r' || c3 == '\\' || c3 == '\'' || (c3 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                    char[] cArr6 = this.buf;
                    int i14 = i13 + 1;
                    System.arraycopy(cArr6, i14, cArr6, i13 + 2, (i12 - i13) - 1);
                    char[] cArr7 = this.buf;
                    cArr7[i13] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr7[i14] = IOUtils.replaceChars[c3];
                    i12++;
                }
            }
        }
        this.buf[this.count - 1] = '\'';
    }

    public void writeTo(Writer writer) throws IOException {
        if (this.writer == null) {
            writer.write(this.buf, 0, this.count);
            return;
        }
        throw new UnsupportedOperationException("writer not null");
    }

    public int writeToEx(OutputStream outputStream, Charset charset) throws IOException {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        } else if (charset == IOUtils.UTF8) {
            return encodeToUTF8(outputStream);
        } else {
            byte[] bytes = new String(this.buf, 0, this.count).getBytes(charset);
            outputStream.write(bytes);
            return bytes.length;
        }
    }

    public SerializeWriter(Writer writer) {
        this(writer, JSON.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY);
    }

    public boolean isEnabled(int i) {
        return (i & this.features) != 0;
    }

    public void writeFieldName(String str, boolean z) {
        if (str == null) {
            write("null:");
        } else if (this.useSingleQuotes) {
            if (this.quoteFieldNames) {
                writeStringWithSingleQuote(str);
                write(58);
                return;
            }
            writeKeyWithSingleQuoteIfHasSpecial(str);
        } else if (this.quoteFieldNames) {
            writeStringWithDoubleQuote(str, ':');
        } else {
            boolean z2 = str.length() == 0;
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    break;
                }
                char charAt = str.charAt(i);
                if ((charAt < '@' && (this.sepcialBits & (1 << charAt)) != 0) || charAt == '\\') {
                    z2 = true;
                    break;
                }
                i++;
            }
            if (z2) {
                writeStringWithDoubleQuote(str, ':');
                return;
            }
            write(str);
            write(58);
        }
    }

    public void writeNull(SerializerFeature serializerFeature) {
        writeNull(0, serializerFeature.mask);
    }

    public SerializeWriter(SerializerFeature... serializerFeatureArr) {
        this((Writer) null, serializerFeatureArr);
    }

    public void writeNull(int i, int i2) {
        if ((i & i2) == 0 && (this.features & i2) == 0) {
            writeNull();
            return;
        }
        int i3 = SerializerFeature.WriteMapNullValue.mask;
        if ((i & i3) != 0 && (i & (i3 ^ (-1)) & SerializerFeature.WRITE_MAP_NULL_FEATURES) == 0) {
            writeNull();
        } else if (i2 == SerializerFeature.WriteNullListAsEmpty.mask) {
            write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        } else if (i2 == SerializerFeature.WriteNullStringAsEmpty.mask) {
            writeString("");
        } else if (i2 == SerializerFeature.WriteNullBooleanAsFalse.mask) {
            write("false");
        } else if (i2 == SerializerFeature.WriteNullNumberAsZero.mask) {
            write(48);
        } else {
            writeNull();
        }
    }

    public SerializeWriter(Writer writer, SerializerFeature... serializerFeatureArr) {
        this(writer, 0, serializerFeatureArr);
    }

    public byte[] toBytes(Charset charset) {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        } else if (charset == IOUtils.UTF8) {
            return encodeToUTF8Bytes();
        } else {
            return new String(this.buf, 0, this.count).getBytes(charset);
        }
    }

    public void writeTo(OutputStream outputStream, String str) throws IOException {
        writeTo(outputStream, Charset.forName(str));
    }

    public SerializeWriter(Writer writer, int i, SerializerFeature... serializerFeatureArr) {
        this.maxBufSize = -1;
        this.writer = writer;
        this.buf = bufLocal.get();
        if (this.buf != null) {
            bufLocal.set(null);
        } else {
            this.buf = new char[2048];
        }
        for (SerializerFeature serializerFeature : serializerFeatureArr) {
            i |= serializerFeature.getMask();
        }
        this.features = i;
        computeFeatures();
    }

    public void writeFieldValue(char c, String str, boolean z) {
        if (!this.quoteFieldNames) {
            write(c);
            writeFieldName(str);
            write(z);
            return;
        }
        int i = z ? 4 : 5;
        int length = str.length();
        int i2 = this.count + length + 4 + i;
        if (i2 > this.buf.length) {
            if (this.writer != null) {
                write(c);
                writeString(str);
                write(58);
                write(z);
                return;
            }
            expandCapacity(i2);
        }
        int i3 = this.count;
        this.count = i2;
        char[] cArr = this.buf;
        cArr[i3] = c;
        int i4 = i3 + length + 1;
        cArr[i3 + 1] = this.keySeperator;
        str.getChars(0, length, cArr, i3 + 2);
        char[] cArr2 = this.buf;
        cArr2[i4 + 1] = this.keySeperator;
        if (z) {
            System.arraycopy(VALUE_TRUE, 0, cArr2, i4 + 2, 5);
        } else {
            System.arraycopy(VALUE_FALSE, 0, cArr2, i4 + 2, 6);
        }
    }

    public void writeString(String str) {
        if (this.useSingleQuotes) {
            writeStringWithSingleQuote(str);
        } else {
            writeStringWithDoubleQuote(str, (char) 0);
        }
    }

    public void writeTo(OutputStream outputStream, Charset charset) throws IOException {
        writeToEx(outputStream, charset);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "null" : charSequence.toString();
        write(charSequence2, 0, charSequence2.length());
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        int i3;
        if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) > cArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        } else if (i2 != 0) {
            int i4 = this.count + i2;
            if (i4 > this.buf.length) {
                if (this.writer == null) {
                    expandCapacity(i4);
                } else {
                    do {
                        char[] cArr2 = this.buf;
                        int length = cArr2.length;
                        int i5 = this.count;
                        int i6 = length - i5;
                        System.arraycopy(cArr, i, cArr2, i5, i6);
                        this.count = this.buf.length;
                        flush();
                        i2 -= i6;
                        i += i6;
                    } while (i2 > this.buf.length);
                    i4 = i2;
                }
            }
            System.arraycopy(cArr, i, this.buf, this.count, i2);
            this.count = i4;
        }
    }

    public void writeString(char[] cArr) {
        if (this.useSingleQuotes) {
            writeStringWithSingleQuote(cArr);
        } else {
            writeStringWithDoubleQuote(new String(cArr), (char) 0);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            charSequence = "null";
        }
        String charSequence2 = charSequence.subSequence(i, i2).toString();
        write(charSequence2, 0, charSequence2.length());
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(char c) {
        write(c);
        return this;
    }

    public SerializeWriter(int i) {
        this((Writer) null, i);
    }

    public SerializeWriter(Writer writer, int i) {
        this.maxBufSize = -1;
        this.writer = writer;
        if (i > 0) {
            this.buf = new char[i];
            computeFeatures();
            return;
        }
        throw new IllegalArgumentException("Negative initial size: " + i);
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) {
        int i3;
        int i4 = this.count + i2;
        if (i4 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i4);
            } else {
                while (true) {
                    char[] cArr = this.buf;
                    int length = cArr.length;
                    int i5 = this.count;
                    int i6 = length - i5;
                    i3 = i + i6;
                    str.getChars(i, i3, cArr, i5);
                    this.count = this.buf.length;
                    flush();
                    i2 -= i6;
                    if (i2 <= this.buf.length) {
                        break;
                    }
                    i = i3;
                }
                i4 = i2;
                i = i3;
            }
        }
        str.getChars(i, i2 + i, this.buf, this.count);
        this.count = i4;
    }

    public void writeFieldValue(char c, String str, int i) {
        if (i == Integer.MIN_VALUE || !this.quoteFieldNames) {
            write(c);
            writeFieldName(str);
            writeInt(i);
            return;
        }
        int stringSize = i < 0 ? IOUtils.stringSize(-i) + 1 : IOUtils.stringSize(i);
        int length = str.length();
        int i2 = this.count + length + 4 + stringSize;
        if (i2 > this.buf.length) {
            if (this.writer != null) {
                write(c);
                writeFieldName(str);
                writeInt(i);
                return;
            }
            expandCapacity(i2);
        }
        int i3 = this.count;
        this.count = i2;
        char[] cArr = this.buf;
        cArr[i3] = c;
        int i4 = i3 + length + 1;
        cArr[i3 + 1] = this.keySeperator;
        str.getChars(0, length, cArr, i3 + 2);
        char[] cArr2 = this.buf;
        cArr2[i4 + 1] = this.keySeperator;
        cArr2[i4 + 2] = ':';
        IOUtils.getChars(i, this.count, cArr2);
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str == null) {
            writeNull();
        } else {
            write(str, 0, str.length());
        }
    }

    public void write(List<String> list) {
        boolean z;
        int i;
        if (list.isEmpty()) {
            write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        int i2 = this.count;
        int size = list.size();
        int i3 = i2;
        for (int i4 = 0; i4 < size; i4++) {
            String str = list.get(i4);
            if (str == null) {
                z = true;
            } else {
                int length = str.length();
                z = false;
                for (int i5 = 0; i5 < length; i5++) {
                    char charAt = str.charAt(i5);
                    z = charAt < ' ' || charAt > '~' || charAt == '\"' || charAt == '\\';
                    if (z) {
                        break;
                    }
                }
            }
            if (z) {
                this.count = i2;
                write(91);
                for (int i6 = 0; i6 < list.size(); i6++) {
                    String str2 = list.get(i6);
                    if (i6 != 0) {
                        write(44);
                    }
                    if (str2 == null) {
                        write("null");
                    } else {
                        writeStringWithDoubleQuote(str2, (char) 0);
                    }
                }
                write(93);
                return;
            }
            int length2 = str.length() + i3 + 3;
            if (i4 == list.size() - 1) {
                length2++;
            }
            if (length2 > this.buf.length) {
                this.count = i3;
                expandCapacity(length2);
            }
            if (i4 == 0) {
                i = i3 + 1;
                this.buf[i3] = '[';
            } else {
                i = i3 + 1;
                this.buf[i3] = ',';
            }
            int i7 = i + 1;
            this.buf[i] = '\"';
            str.getChars(0, str.length(), this.buf, i7);
            int length3 = i7 + str.length();
            i3 = length3 + 1;
            this.buf[length3] = '\"';
        }
        this.buf[i3] = ']';
        this.count = i3 + 1;
    }

    public void writeStringWithSingleQuote(char[] cArr) {
        int i = 0;
        if (cArr == null) {
            int i2 = this.count + 4;
            if (i2 > this.buf.length) {
                expandCapacity(i2);
            }
            "null".getChars(0, 4, this.buf, this.count);
            this.count = i2;
            return;
        }
        int length = cArr.length;
        int i3 = this.count + length + 2;
        if (i3 > this.buf.length) {
            if (this.writer != null) {
                write(39);
                while (i < cArr.length) {
                    char c = cArr[i];
                    if (c <= '\r' || c == '\\' || c == '\'' || (c == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        write(92);
                        write(IOUtils.replaceChars[c]);
                    } else {
                        write(c);
                    }
                    i++;
                }
                write(39);
                return;
            }
            expandCapacity(i3);
        }
        int i4 = this.count;
        int i5 = i4 + 1;
        int i6 = length + i5;
        char[] cArr2 = this.buf;
        cArr2[i4] = '\'';
        System.arraycopy(cArr, 0, cArr2, i5, cArr.length);
        this.count = i3;
        int i7 = -1;
        char c2 = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char c3 = this.buf[i8];
            if (c3 <= '\r' || c3 == '\\' || c3 == '\'' || (c3 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                i++;
                i7 = i8;
                c2 = c3;
            }
        }
        int i9 = i3 + i;
        if (i9 > this.buf.length) {
            expandCapacity(i9);
        }
        this.count = i9;
        if (i == 1) {
            char[] cArr3 = this.buf;
            int i10 = i7 + 1;
            System.arraycopy(cArr3, i10, cArr3, i7 + 2, (i6 - i7) - 1);
            char[] cArr4 = this.buf;
            cArr4[i7] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
            cArr4[i10] = IOUtils.replaceChars[c2];
        } else if (i > 1) {
            char[] cArr5 = this.buf;
            int i11 = i7 + 1;
            System.arraycopy(cArr5, i11, cArr5, i7 + 2, (i6 - i7) - 1);
            char[] cArr6 = this.buf;
            cArr6[i7] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
            cArr6[i11] = IOUtils.replaceChars[c2];
            int i12 = i6 + 1;
            for (int i13 = i11 - 2; i13 >= i5; i13--) {
                char c4 = this.buf[i13];
                if (c4 <= '\r' || c4 == '\\' || c4 == '\'' || (c4 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                    char[] cArr7 = this.buf;
                    int i14 = i13 + 1;
                    System.arraycopy(cArr7, i14, cArr7, i13 + 2, (i12 - i13) - 1);
                    char[] cArr8 = this.buf;
                    cArr8[i13] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr8[i14] = IOUtils.replaceChars[c4];
                    i12++;
                }
            }
        }
        this.buf[this.count - 1] = '\'';
    }

    public void writeFieldValue(char c, String str, long j) {
        if (j == Long.MIN_VALUE || !this.quoteFieldNames || isEnabled(SerializerFeature.BrowserCompatible.mask)) {
            write(c);
            writeFieldName(str);
            writeLong(j);
            return;
        }
        int stringSize = j < 0 ? IOUtils.stringSize(-j) + 1 : IOUtils.stringSize(j);
        int length = str.length();
        int i = this.count + length + 4 + stringSize;
        if (i > this.buf.length) {
            if (this.writer != null) {
                write(c);
                writeFieldName(str);
                writeLong(j);
                return;
            }
            expandCapacity(i);
        }
        int i2 = this.count;
        this.count = i;
        char[] cArr = this.buf;
        cArr[i2] = c;
        int i3 = i2 + length + 1;
        cArr[i2 + 1] = this.keySeperator;
        str.getChars(0, length, cArr, i2 + 2);
        char[] cArr2 = this.buf;
        cArr2[i3 + 1] = this.keySeperator;
        cArr2[i3 + 2] = ':';
        IOUtils.getChars(j, this.count, cArr2);
    }

    public void write(boolean z) {
        if (z) {
            write("true");
        } else {
            write("false");
        }
    }

    public void writeFieldValue(char c, String str, float f) {
        write(c);
        writeFieldName(str);
        writeFloat(f, false);
    }

    public void writeFieldValue(char c, String str, double d) {
        write(c);
        writeFieldName(str);
        writeDouble(d, false);
    }

    public void writeFieldValue(char c, String str, String str2) {
        if (!this.quoteFieldNames) {
            write(c);
            writeFieldName(str);
            if (str2 == null) {
                writeNull();
            } else {
                writeString(str2);
            }
        } else if (this.useSingleQuotes) {
            write(c);
            writeFieldName(str);
            if (str2 == null) {
                writeNull();
            } else {
                writeString(str2);
            }
        } else if (isEnabled(SerializerFeature.BrowserCompatible)) {
            write(c);
            writeStringWithDoubleQuote(str, ':');
            writeStringWithDoubleQuote(str2, (char) 0);
        } else {
            writeFieldValueStringWithDoubleQuoteCheck(c, str, str2);
        }
    }

    public void writeFieldValue(char c, String str, Enum<?> r4) {
        if (r4 == null) {
            write(c);
            writeFieldName(str);
            writeNull();
        } else if (this.writeEnumUsingName && !this.writeEnumUsingToString) {
            writeEnumFieldValue(c, str, r4.name());
        } else if (this.writeEnumUsingToString) {
            writeEnumFieldValue(c, str, r4.toString());
        } else {
            writeFieldValue(c, str, r4.ordinal());
        }
    }

    public void writeFieldValue(char c, String str, BigDecimal bigDecimal) {
        String str2;
        write(c);
        writeFieldName(str);
        if (bigDecimal == null) {
            writeNull();
            return;
        }
        int scale = bigDecimal.scale();
        if (!isEnabled(SerializerFeature.WriteBigDecimalAsPlain) || scale < -100 || scale >= 100) {
            str2 = bigDecimal.toString();
        } else {
            str2 = bigDecimal.toPlainString();
        }
        write(str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x02fa, code lost:
        if (r11[r9] == 4) goto L_0x02fc;
     */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0304  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeStringWithDoubleQuote(char[] cArr, char c) {
        if (cArr == null) {
            writeNull();
            if (c != 0) {
                write(c);
                return;
            }
            return;
        }
        int length = cArr.length;
        int i = this.count + length + 2;
        if (c != 0) {
            i++;
        }
        char c2 = '\f';
        if (i > this.buf.length) {
            if (this.writer != null) {
                write(34);
                for (char c3 : cArr) {
                    if (isEnabled(SerializerFeature.BrowserSecure) && (c3 == '(' || c3 == ')' || c3 == '<' || c3 == '>')) {
                        write(92);
                        write(117);
                        write(IOUtils.DIGITS[(c3 >>> '\f') & 15]);
                        write(IOUtils.DIGITS[(c3 >>> '\b') & 15]);
                        write(IOUtils.DIGITS[(c3 >>> 4) & 15]);
                        write(IOUtils.DIGITS[c3 & 15]);
                    } else if (!isEnabled(SerializerFeature.BrowserCompatible)) {
                        byte[] bArr = IOUtils.specicalFlags_doubleQuotes;
                        if ((c3 < bArr.length && bArr[c3] != 0) || (c3 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                            write(92);
                            if (IOUtils.specicalFlags_doubleQuotes[c3] == 4) {
                                write(117);
                                write(IOUtils.DIGITS[(c3 >>> '\f') & 15]);
                                write(IOUtils.DIGITS[(c3 >>> '\b') & 15]);
                                write(IOUtils.DIGITS[(c3 >>> 4) & 15]);
                                write(IOUtils.DIGITS[c3 & 15]);
                            } else {
                                write(IOUtils.replaceChars[c3]);
                            }
                        }
                        write(c3);
                    } else if (c3 == '\b' || c3 == '\f' || c3 == '\n' || c3 == '\r' || c3 == '\t' || c3 == '\"' || c3 == '/' || c3 == '\\') {
                        write(92);
                        write(IOUtils.replaceChars[c3]);
                    } else if (c3 < ' ') {
                        write(92);
                        write(117);
                        write(48);
                        write(48);
                        int i2 = c3 * 2;
                        write(IOUtils.ASCII_CHARS[i2]);
                        write(IOUtils.ASCII_CHARS[i2 + 1]);
                    } else {
                        if (c3 >= 127) {
                            write(92);
                            write(117);
                            write(IOUtils.DIGITS[(c3 >>> '\f') & 15]);
                            write(IOUtils.DIGITS[(c3 >>> '\b') & 15]);
                            write(IOUtils.DIGITS[(c3 >>> 4) & 15]);
                            write(IOUtils.DIGITS[c3 & 15]);
                        }
                        write(c3);
                    }
                }
                write(34);
                if (c != 0) {
                    write(c);
                    return;
                }
                return;
            }
            expandCapacity(i);
        }
        int i3 = this.count;
        int i4 = i3 + 1;
        int i5 = length + i4;
        char[] cArr2 = this.buf;
        cArr2[i3] = '\"';
        System.arraycopy(cArr, 0, cArr2, i4, cArr.length);
        this.count = i;
        int i6 = -1;
        if (isEnabled(SerializerFeature.BrowserCompatible)) {
            for (int i7 = i4; i7 < i5; i7++) {
                char c4 = this.buf[i7];
                if (c4 == '\"' || c4 == '/' || c4 == '\\' || c4 == '\b' || c4 == '\f' || c4 == '\n' || c4 == '\r' || c4 == '\t') {
                    i++;
                } else if (c4 < ' ' || c4 >= 127) {
                    i += 5;
                }
                i6 = i7;
            }
            if (i > this.buf.length) {
                expandCapacity(i);
            }
            this.count = i;
            while (i6 >= i4) {
                char[] cArr3 = this.buf;
                char c5 = cArr3[i6];
                if (c5 == '\b' || c5 == c2 || c5 == '\n' || c5 == '\r' || c5 == '\t') {
                    char[] cArr4 = this.buf;
                    int i8 = i6 + 1;
                    System.arraycopy(cArr4, i8, cArr4, i6 + 2, (i5 - i6) - 1);
                    char[] cArr5 = this.buf;
                    cArr5[i6] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr5[i8] = IOUtils.replaceChars[c5];
                } else if (c5 == '\"' || c5 == '/' || c5 == '\\') {
                    char[] cArr6 = this.buf;
                    int i9 = i6 + 1;
                    System.arraycopy(cArr6, i9, cArr6, i6 + 2, (i5 - i6) - 1);
                    char[] cArr7 = this.buf;
                    cArr7[i6] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr7[i9] = c5;
                } else {
                    if (c5 < ' ') {
                        int i10 = i6 + 1;
                        System.arraycopy(cArr3, i10, cArr3, i6 + 6, (i5 - i6) - 1);
                        char[] cArr8 = this.buf;
                        cArr8[i6] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr8[i10] = 'u';
                        cArr8[i6 + 2] = '0';
                        cArr8[i6 + 3] = '0';
                        char[] cArr9 = IOUtils.ASCII_CHARS;
                        int i11 = c5 * 2;
                        cArr8[i6 + 4] = cArr9[i11];
                        cArr8[i6 + 5] = cArr9[i11 + 1];
                    } else if (c5 >= 127) {
                        int i12 = i6 + 1;
                        System.arraycopy(cArr3, i12, cArr3, i6 + 6, (i5 - i6) - 1);
                        char[] cArr10 = this.buf;
                        cArr10[i6] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr10[i12] = 'u';
                        char[] cArr11 = IOUtils.DIGITS;
                        cArr10[i6 + 2] = cArr11[(c5 >>> '\f') & 15];
                        cArr10[i6 + 3] = cArr11[(c5 >>> '\b') & 15];
                        cArr10[i6 + 4] = cArr11[(c5 >>> 4) & 15];
                        cArr10[i6 + 5] = cArr11[c5 & 15];
                    } else {
                        i6--;
                        c2 = '\f';
                    }
                    i5 += 5;
                    i6--;
                    c2 = '\f';
                }
                i5++;
                i6--;
                c2 = '\f';
            }
            if (c != 0) {
                char[] cArr12 = this.buf;
                int i13 = this.count;
                cArr12[i13 - 2] = '\"';
                cArr12[i13 - 1] = c;
                return;
            }
            this.buf[this.count - 1] = '\"';
            return;
        }
        int i14 = i;
        int i15 = 0;
        int i16 = -1;
        char c6 = 0;
        int i17 = -1;
        for (int i18 = i4; i18 < i5; i18++) {
            char c7 = this.buf[i18];
            if (c7 >= ']') {
                if (c7 >= 127 && (c7 == 8232 || c7 == 8233 || c7 < 160)) {
                    if (i16 == -1) {
                        i16 = i18;
                    }
                    i15++;
                    i14 += 4;
                    i17 = i18;
                    c6 = c7;
                }
                i4 = i4;
            } else {
                i4 = i4;
                if ((c7 < '@' && (this.sepcialBits & (1 << c7)) != 0) || c7 == '\\') {
                    i15++;
                    if (!(c7 == '(' || c7 == ')' || c7 == '<' || c7 == '>')) {
                        byte[] bArr2 = IOUtils.specicalFlags_doubleQuotes;
                        if (c7 < bArr2.length) {
                        }
                        if (i16 != -1) {
                            i16 = i18;
                            i17 = i16;
                        } else {
                            i17 = i18;
                        }
                        c6 = c7;
                    }
                    i14 += 4;
                    if (i16 != -1) {
                    }
                    c6 = c7;
                }
            }
        }
        if (i15 > 0) {
            int i19 = i14 + i15;
            if (i19 > this.buf.length) {
                expandCapacity(i19);
            }
            this.count = i19;
            if (i15 == 1) {
                if (c6 == 8232) {
                    int i20 = i17 + 1;
                    char[] cArr13 = this.buf;
                    System.arraycopy(cArr13, i20, cArr13, i17 + 6, (i5 - i17) - 1);
                    char[] cArr14 = this.buf;
                    cArr14[i17] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr14[i20] = 'u';
                    int i21 = i20 + 1;
                    cArr14[i21] = '2';
                    int i22 = i21 + 1;
                    cArr14[i22] = '0';
                    int i23 = i22 + 1;
                    cArr14[i23] = '2';
                    cArr14[i23 + 1] = '8';
                } else if (c6 == 8233) {
                    int i24 = i17 + 1;
                    char[] cArr15 = this.buf;
                    System.arraycopy(cArr15, i24, cArr15, i17 + 6, (i5 - i17) - 1);
                    char[] cArr16 = this.buf;
                    cArr16[i17] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr16[i24] = 'u';
                    int i25 = i24 + 1;
                    cArr16[i25] = '2';
                    int i26 = i25 + 1;
                    cArr16[i26] = '0';
                    int i27 = i26 + 1;
                    cArr16[i27] = '2';
                    cArr16[i27 + 1] = '9';
                } else if (c6 == '(' || c6 == ')' || c6 == '<' || c6 == '>') {
                    int i28 = i17 + 1;
                    char[] cArr17 = this.buf;
                    System.arraycopy(cArr17, i28, cArr17, i17 + 6, (i5 - i17) - 1);
                    char[] cArr18 = this.buf;
                    cArr18[i17] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr18[i28] = 'u';
                    int i29 = i28 + 1;
                    char[] cArr19 = IOUtils.DIGITS;
                    cArr18[i29] = cArr19[(c6 >>> '\f') & 15];
                    int i30 = i29 + 1;
                    cArr18[i30] = cArr19[(c6 >>> '\b') & 15];
                    int i31 = i30 + 1;
                    cArr18[i31] = cArr19[(c6 >>> 4) & 15];
                    cArr18[i31 + 1] = cArr19[c6 & 15];
                } else {
                    byte[] bArr3 = IOUtils.specicalFlags_doubleQuotes;
                    if (c6 >= bArr3.length || bArr3[c6] != 4) {
                        int i32 = i17 + 1;
                        char[] cArr20 = this.buf;
                        System.arraycopy(cArr20, i32, cArr20, i17 + 2, (i5 - i17) - 1);
                        char[] cArr21 = this.buf;
                        cArr21[i17] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        cArr21[i32] = IOUtils.replaceChars[c6];
                    } else {
                        int i33 = i17 + 1;
                        char[] cArr22 = this.buf;
                        System.arraycopy(cArr22, i33, cArr22, i17 + 6, (i5 - i17) - 1);
                        char[] cArr23 = this.buf;
                        cArr23[i17] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        int i34 = i33 + 1;
                        cArr23[i33] = 'u';
                        int i35 = i34 + 1;
                        char[] cArr24 = IOUtils.DIGITS;
                        cArr23[i34] = cArr24[(c6 >>> '\f') & 15];
                        int i36 = i35 + 1;
                        cArr23[i35] = cArr24[(c6 >>> '\b') & 15];
                        cArr23[i36] = cArr24[(c6 >>> 4) & 15];
                        cArr23[i36 + 1] = cArr24[c6 & 15];
                    }
                }
            } else if (i15 > 1) {
                for (int i37 = i16 - i4; i37 < cArr.length; i37++) {
                    char c8 = cArr[i37];
                    if (!this.browserSecure || !(c8 == '(' || c8 == ')' || c8 == '<' || c8 == '>')) {
                        byte[] bArr4 = IOUtils.specicalFlags_doubleQuotes;
                        if ((c8 >= bArr4.length || bArr4[c8] == 0) && (c8 != '/' || !isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                            if (c8 == 8232 || c8 == 8233) {
                                char[] cArr25 = this.buf;
                                int i38 = i16 + 1;
                                cArr25[i16] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                                int i39 = i38 + 1;
                                cArr25[i38] = 'u';
                                int i40 = i39 + 1;
                                char[] cArr26 = IOUtils.DIGITS;
                                cArr25[i39] = cArr26[(c8 >>> '\f') & 15];
                                int i41 = i40 + 1;
                                cArr25[i40] = cArr26[(c8 >>> '\b') & 15];
                                int i42 = i41 + 1;
                                cArr25[i41] = cArr26[(c8 >>> 4) & 15];
                                i16 = i42 + 1;
                                cArr25[i42] = cArr26[c8 & 15];
                            } else {
                                i16++;
                                this.buf[i16] = c8;
                            }
                        }
                        char[] cArr27 = this.buf;
                        int i43 = i16 + 1;
                        cArr27[i16] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        if (IOUtils.specicalFlags_doubleQuotes[c8] == 4) {
                            int i44 = i43 + 1;
                            cArr27[i43] = 'u';
                            int i45 = i44 + 1;
                            char[] cArr28 = IOUtils.DIGITS;
                            cArr27[i44] = cArr28[(c8 >>> '\f') & 15];
                            int i46 = i45 + 1;
                            cArr27[i45] = cArr28[(c8 >>> '\b') & 15];
                            int i47 = i46 + 1;
                            cArr27[i46] = cArr28[(c8 >>> 4) & 15];
                            i16 = i47 + 1;
                            cArr27[i47] = cArr28[c8 & 15];
                        } else {
                            i16 = i43 + 1;
                            cArr27[i43] = IOUtils.replaceChars[c8];
                        }
                    } else {
                        char[] cArr29 = this.buf;
                        int i48 = i16 + 1;
                        cArr29[i16] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        int i49 = i48 + 1;
                        cArr29[i48] = 'u';
                        int i50 = i49 + 1;
                        char[] cArr30 = IOUtils.DIGITS;
                        cArr29[i49] = cArr30[(c8 >>> '\f') & 15];
                        int i51 = i50 + 1;
                        cArr29[i50] = cArr30[(c8 >>> '\b') & 15];
                        int i52 = i51 + 1;
                        cArr29[i51] = cArr30[(c8 >>> 4) & 15];
                        i16 = i52 + 1;
                        cArr29[i52] = cArr30[c8 & 15];
                    }
                }
            }
        }
        if (c != 0) {
            char[] cArr31 = this.buf;
            int i53 = this.count;
            cArr31[i53 - 2] = '\"';
            cArr31[i53 - 1] = c;
            return;
        }
        this.buf[this.count - 1] = '\"';
    }
}
