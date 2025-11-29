package org.jsoup.parser;

import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Locale;
import kotlin.text.Typography;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jsoup.UncheckedIOException;
import org.jsoup.helper.Validate;

public final class CharacterReader {
    static final char EOF = '￿';
    static final int maxBufferLen = 32768;
    private static final int maxStringCacheLen = 12;
    private static final int minReadAheadLen = 1024;
    static final int readAheadLimit = 24576;
    private static final int stringCacheSize = 512;
    private int bufLength;
    private int bufMark;
    private int bufPos;
    private int bufSplitPoint;
    private char[] charBuf;
    private boolean readFully;
    private Reader reader;
    private int readerPos;
    private String[] stringCache;

    public CharacterReader(Reader reader, int i) {
        this.bufMark = -1;
        this.stringCache = new String[512];
        Validate.notNull(reader);
        Validate.isTrue(reader.markSupported());
        this.reader = reader;
        reader = 32768;
        if (i <= 32768) {
            reader = i;
        }
        this.charBuf = new char[reader];
        bufferUp();
    }

    public CharacterReader(Reader reader) {
        this(reader, 32768);
    }

    public CharacterReader(String str) {
        this(new StringReader(str), str.length());
    }

    public void close() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.reader;
        if (r0 != 0) goto L_0x0005;
    L_0x0004:
        return;
    L_0x0005:
        r1 = 0;
        r0.close();	 Catch:{ IOException -> 0x0012, all -> 0x000a }
        goto L_0x0012;
    L_0x000a:
        r0 = move-exception;
        r2.reader = r1;
        r2.charBuf = r1;
        r2.stringCache = r1;
        throw r0;
    L_0x0012:
        r2.reader = r1;
        r2.charBuf = r1;
        r2.stringCache = r1;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.CharacterReader.close():void");
    }

    private void bufferUp() {
        if (!this.readFully) {
            int i = this.bufPos;
            if (i >= this.bufSplitPoint) {
                int i2 = this.bufMark;
                if (i2 != -1) {
                    int i3 = i2;
                    i2 = i - i2;
                    i = i3;
                } else {
                    i2 = 0;
                }
                try {
                    boolean z;
                    long j = (long) i;
                    long skip = this.reader.skip(j);
                    this.reader.mark(32768);
                    int i4 = 0;
                    while (true) {
                        z = true;
                        if (i4 > 1024) {
                            break;
                        }
                        int read = this.reader.read(this.charBuf, i4, this.charBuf.length - i4);
                        if (read == -1) {
                            this.readFully = true;
                        }
                        if (read <= 0) {
                            break;
                        }
                        i4 += read;
                    }
                    this.reader.reset();
                    if (i4 > 0) {
                        if (skip != j) {
                            z = false;
                        }
                        Validate.isTrue(z);
                        this.bufLength = i4;
                        this.readerPos += i;
                        this.bufPos = i2;
                        if (this.bufMark != -1) {
                            this.bufMark = 0;
                        }
                        i2 = 24576;
                        if (this.bufLength <= 24576) {
                            i2 = this.bufLength;
                        }
                        this.bufSplitPoint = i2;
                    }
                } catch (IOException e) {
                    throw new UncheckedIOException(e);
                }
            }
        }
    }

    public int pos() {
        return this.readerPos + this.bufPos;
    }

    public boolean isEmpty() {
        bufferUp();
        return this.bufPos >= this.bufLength;
    }

    private boolean isEmptyNoBufferUp() {
        return this.bufPos >= this.bufLength;
    }

    public char current() {
        bufferUp();
        return isEmptyNoBufferUp() ? '￿' : this.charBuf[this.bufPos];
    }

    char consume() {
        bufferUp();
        char c = isEmptyNoBufferUp() ? '￿' : this.charBuf[this.bufPos];
        this.bufPos++;
        return c;
    }

    void unconsume() {
        int i = this.bufPos;
        if (i >= 1) {
            this.bufPos = i - 1;
            return;
        }
        throw new UncheckedIOException(new IOException("No buffer left to unconsume"));
    }

    public void advance() {
        this.bufPos++;
    }

    void mark() {
        if (this.bufLength - this.bufPos < 1024) {
            this.bufSplitPoint = 0;
        }
        bufferUp();
        this.bufMark = this.bufPos;
    }

    void unmark() {
        this.bufMark = -1;
    }

    void rewindToMark() {
        int i = this.bufMark;
        if (i != -1) {
            this.bufPos = i;
            unmark();
            return;
        }
        throw new UncheckedIOException(new IOException("Mark invalid"));
    }

    int nextIndexOf(char c) {
        bufferUp();
        for (int i = this.bufPos; i < this.bufLength; i++) {
            if (c == this.charBuf[i]) {
                return i - this.bufPos;
            }
        }
        return '￿';
    }

    int nextIndexOf(CharSequence charSequence) {
        bufferUp();
        char charAt = charSequence.charAt(0);
        int i = this.bufPos;
        while (i < this.bufLength) {
            if (charAt != this.charBuf[i]) {
                while (true) {
                    i++;
                    if (i >= this.bufLength || charAt == this.charBuf[i]) {
                        break;
                    }
                }
            }
            int i2 = i + 1;
            int length = (charSequence.length() + i2) - 1;
            int i3 = this.bufLength;
            if (i < i3 && length <= i3) {
                int i4 = i2;
                i3 = 1;
                while (i4 < length && charSequence.charAt(i3) == this.charBuf[i4]) {
                    i4++;
                    i3++;
                }
                if (i4 == length) {
                    return i - this.bufPos;
                }
            }
            i = i2;
        }
        return -1;
    }

    public String consumeTo(char c) {
        c = nextIndexOf(c);
        if (c == '￿') {
            return consumeToEnd();
        }
        String cacheString = cacheString(this.charBuf, this.stringCache, this.bufPos, c);
        this.bufPos += c;
        return cacheString;
    }

    String consumeTo(String str) {
        int nextIndexOf = nextIndexOf((CharSequence) str);
        if (nextIndexOf != -1) {
            str = cacheString(this.charBuf, this.stringCache, this.bufPos, nextIndexOf);
            this.bufPos += nextIndexOf;
            return str;
        } else if (this.bufLength - this.bufPos < str.length()) {
            return consumeToEnd();
        } else {
            nextIndexOf = (this.bufLength - str.length()) + 1;
            str = this.charBuf;
            String[] strArr = this.stringCache;
            int i = this.bufPos;
            str = cacheString(str, strArr, i, nextIndexOf - i);
            this.bufPos = nextIndexOf;
            return str;
        }
    }

    public String consumeToAny(char... cArr) {
        bufferUp();
        int i = this.bufPos;
        int i2 = this.bufLength;
        char[] cArr2 = this.charBuf;
        int i3 = i;
        loop0:
        while (i3 < i2) {
            for (char c : cArr) {
                if (cArr2[i3] == c) {
                    break loop0;
                }
            }
            i3++;
        }
        this.bufPos = i3;
        return i3 > i ? cacheString(this.charBuf, this.stringCache, i, i3 - i) : "";
    }

    String consumeToAnySorted(char... cArr) {
        bufferUp();
        int i = this.bufPos;
        int i2 = this.bufLength;
        char[] cArr2 = this.charBuf;
        int i3 = i;
        while (i3 < i2) {
            if (Arrays.binarySearch(cArr, cArr2[i3]) >= 0) {
                break;
            }
            i3++;
        }
        this.bufPos = i3;
        return this.bufPos > i ? cacheString(this.charBuf, this.stringCache, i, i3 - i) : "";
    }

    String consumeData() {
        int i = this.bufPos;
        int i2 = this.bufLength;
        char[] cArr = this.charBuf;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == '\u0000' || c == Typography.amp || c == Typography.less) {
                break;
            }
            i3++;
        }
        this.bufPos = i3;
        return i3 > i ? cacheString(this.charBuf, this.stringCache, i, i3 - i) : "";
    }

    String consumeRawData() {
        int i = this.bufPos;
        int i2 = this.bufLength;
        char[] cArr = this.charBuf;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == '\u0000' || c == Typography.less) {
                break;
            }
            i3++;
        }
        this.bufPos = i3;
        return i3 > i ? cacheString(this.charBuf, this.stringCache, i, i3 - i) : "";
    }

    String consumeTagName() {
        bufferUp();
        int i = this.bufPos;
        int i2 = this.bufLength;
        char[] cArr = this.charBuf;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == '\u0000' || c == ' ' || c == IOUtils.DIR_SEPARATOR_UNIX || c == Typography.less || c == Typography.greater || c == '\t' || c == '\n' || c == '\f' || c == '\r') {
                break;
            }
            i3++;
        }
        this.bufPos = i3;
        return i3 > i ? cacheString(this.charBuf, this.stringCache, i, i3 - i) : "";
    }

    String consumeToEnd() {
        bufferUp();
        char[] cArr = this.charBuf;
        String[] strArr = this.stringCache;
        int i = this.bufPos;
        String cacheString = cacheString(cArr, strArr, i, this.bufLength - i);
        this.bufPos = this.bufLength;
        return cacheString;
    }

    String consumeLetterSequence() {
        bufferUp();
        int i = this.bufPos;
        while (true) {
            int i2 = this.bufPos;
            if (i2 >= this.bufLength) {
                break;
            }
            char c = this.charBuf[i2];
            if ((c < 'A' || c > Matrix.MATRIX_TYPE_ZERO) && ((c < 'a' || c > 'z') && !Character.isLetter(c))) {
                break;
            }
            this.bufPos++;
        }
        return cacheString(this.charBuf, this.stringCache, i, this.bufPos - i);
    }

    String consumeLetterThenDigitSequence() {
        bufferUp();
        int i = this.bufPos;
        while (true) {
            int i2 = this.bufPos;
            if (i2 >= this.bufLength) {
                break;
            }
            char c = this.charBuf[i2];
            if ((c < 'A' || c > Matrix.MATRIX_TYPE_ZERO) && ((c < 'a' || c > 'z') && !Character.isLetter(c))) {
                break;
            }
            this.bufPos++;
        }
        while (!isEmptyNoBufferUp()) {
            char[] cArr = this.charBuf;
            int i3 = this.bufPos;
            c = cArr[i3];
            if (c < '0' || c > '9') {
                break;
            }
            this.bufPos = i3 + 1;
        }
        return cacheString(this.charBuf, this.stringCache, i, this.bufPos - i);
    }

    String consumeHexSequence() {
        bufferUp();
        int i = this.bufPos;
        while (true) {
            int i2 = this.bufPos;
            if (i2 >= this.bufLength) {
                break;
            }
            char c = this.charBuf[i2];
            if ((c < '0' || c > '9') && ((c < 'A' || c > 'F') && (c < 'a' || c > 'f'))) {
                break;
            }
            this.bufPos++;
        }
        return cacheString(this.charBuf, this.stringCache, i, this.bufPos - i);
    }

    String consumeDigitSequence() {
        bufferUp();
        int i = this.bufPos;
        while (true) {
            int i2 = this.bufPos;
            if (i2 >= this.bufLength) {
                break;
            }
            char c = this.charBuf[i2];
            if (c < '0' || c > '9') {
                break;
            }
            this.bufPos = i2 + 1;
        }
        return cacheString(this.charBuf, this.stringCache, i, this.bufPos - i);
    }

    boolean matches(char c) {
        return !isEmpty() && this.charBuf[this.bufPos] == c;
    }

    boolean matches(String str) {
        bufferUp();
        int length = str.length();
        if (length > this.bufLength - this.bufPos) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) != this.charBuf[this.bufPos + i]) {
                return false;
            }
        }
        return true;
    }

    boolean matchesIgnoreCase(String str) {
        bufferUp();
        int length = str.length();
        if (length > this.bufLength - this.bufPos) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (Character.toUpperCase(str.charAt(i)) != Character.toUpperCase(this.charBuf[this.bufPos + i])) {
                return false;
            }
        }
        return true;
    }

    boolean matchesAny(char... cArr) {
        if (isEmpty()) {
            return false;
        }
        bufferUp();
        char c = this.charBuf[this.bufPos];
        for (char c2 : cArr) {
            if (c2 == c) {
                return 1;
            }
        }
        return false;
    }

    boolean matchesAnySorted(char[] cArr) {
        bufferUp();
        return (isEmpty() || Arrays.binarySearch(cArr, this.charBuf[this.bufPos]) < null) ? null : 1;
    }

    boolean matchesLetter() {
        boolean z = false;
        if (isEmpty()) {
            return false;
        }
        char c = this.charBuf[this.bufPos];
        if ((c >= 'A' && c <= Matrix.MATRIX_TYPE_ZERO) || ((c >= 'a' && c <= 'z') || Character.isLetter(c))) {
            z = true;
        }
        return z;
    }

    boolean matchesDigit() {
        boolean z = false;
        if (isEmpty()) {
            return false;
        }
        char c = this.charBuf[this.bufPos];
        if (c >= '0' && c <= '9') {
            z = true;
        }
        return z;
    }

    boolean matchConsume(String str) {
        bufferUp();
        if (!matches(str)) {
            return null;
        }
        this.bufPos += str.length();
        return true;
    }

    boolean matchConsumeIgnoreCase(String str) {
        if (!matchesIgnoreCase(str)) {
            return null;
        }
        this.bufPos += str.length();
        return true;
    }

    boolean containsIgnoreCase(String str) {
        CharSequence toLowerCase = str.toLowerCase(Locale.ENGLISH);
        CharSequence toUpperCase = str.toUpperCase(Locale.ENGLISH);
        if (nextIndexOf(toLowerCase) <= -1) {
            if (nextIndexOf(toUpperCase) <= -1) {
                return null;
            }
        }
        return true;
    }

    public String toString() {
        int i = this.bufLength;
        int i2 = this.bufPos;
        if (i - i2 < 0) {
            return "";
        }
        return new String(this.charBuf, i2, i - i2);
    }

    private static String cacheString(char[] cArr, String[] strArr, int i, int i2) {
        if (i2 > 12) {
            return new String(cArr, i, i2);
        }
        if (i2 < 1) {
            return "";
        }
        int i3 = i2 * 31;
        int i4 = 0;
        int i5 = i;
        while (i4 < i2) {
            i3 = (i3 * 31) + cArr[i5];
            i4++;
            i5++;
        }
        i3 &= 511;
        String str = strArr[i3];
        if (str == null) {
            str = new String(cArr, i, i2);
            strArr[i3] = str;
        } else if (rangeEquals(cArr, i, i2, str)) {
            return str;
        } else {
            str = new String(cArr, i, i2);
            strArr[i3] = str;
        }
        return str;
    }

    static boolean rangeEquals(char[] cArr, int i, int i2, String str) {
        if (i2 != str.length()) {
            return false;
        }
        int i3 = 0;
        while (true) {
            int i4 = i2 - 1;
            if (i2 == 0) {
                return 1;
            }
            i2 = i + 1;
            int i5 = i3 + 1;
            if (cArr[i] != str.charAt(i3)) {
                return false;
            }
            i = i2;
            i2 = i4;
            i3 = i5;
        }
    }

    boolean rangeEquals(int i, int i2, String str) {
        return rangeEquals(this.charBuf, i, i2, str);
    }
}
