package org.eclipse.jetty.server;

import androidx.core.internal.view.SupportMenu;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import okio.Utf8;
import org.eclipse.jetty.http.AbstractGenerator;
import org.eclipse.jetty.util.ByteArrayOutputStream2;

public class HttpWriter extends Writer {
    public static final int MAX_OUTPUT_CHARS = 512;
    private static final int WRITE_CONV = 0;
    private static final int WRITE_ISO1 = 1;
    private static final int WRITE_UTF8 = 2;
    final AbstractGenerator _generator = this._out._generator;
    final HttpOutput _out;
    int _surrogate = null;
    int _writeMode;

    public HttpWriter(HttpOutput httpOutput) {
        this._out = httpOutput;
    }

    public void setCharacterEncoding(String str) {
        HttpOutput httpOutput;
        if (str != null) {
            if (!"ISO-8859-1".equalsIgnoreCase(str)) {
                if ("UTF-8".equalsIgnoreCase(str)) {
                    this._writeMode = 2;
                } else {
                    this._writeMode = 0;
                    String str2 = this._out._characterEncoding;
                    if (str2 == null || !str2.equalsIgnoreCase(str)) {
                        this._out._converter = null;
                    }
                }
                httpOutput = this._out;
                httpOutput._characterEncoding = str;
                if (httpOutput._bytes == null) {
                    httpOutput._bytes = new ByteArrayOutputStream2(512);
                }
            }
        }
        this._writeMode = 1;
        httpOutput = this._out;
        httpOutput._characterEncoding = str;
        if (httpOutput._bytes == null) {
            httpOutput._bytes = new ByteArrayOutputStream2(512);
        }
    }

    public void close() throws IOException {
        this._out.close();
    }

    public void flush() throws IOException {
        this._out.flush();
    }

    public void write(String str, int i, int i2) throws IOException {
        while (i2 > 512) {
            write(str, i, 512);
            i += 512;
            i2 -= 512;
        }
        HttpOutput httpOutput = this._out;
        if (httpOutput._chars == null) {
            httpOutput._chars = new char[512];
        }
        char[] cArr = this._out._chars;
        str.getChars(i, i + i2, cArr, 0);
        write(cArr, 0, i2);
    }

    public void write(char[] cArr, int i, int i2) throws IOException {
        OutputStream outputStream = this._out;
        while (i2 > 0) {
            outputStream._bytes.reset();
            int i3 = 512;
            if (i2 <= 512) {
                i3 = i2;
            }
            int i4 = this._writeMode;
            if (i4 != 0) {
                int i5 = 0;
                byte[] buf;
                int i6;
                int i7;
                if (i4 == 1) {
                    buf = outputStream._bytes.getBuf();
                    int count = outputStream._bytes.getCount();
                    if (i3 > buf.length - count) {
                        i3 = buf.length - count;
                    }
                    while (i5 < i3) {
                        i6 = cArr[i + i5];
                        i7 = count + 1;
                        if (i6 >= 256) {
                            i6 = 63;
                        }
                        buf[count] = (byte) i6;
                        i5++;
                        count = i7;
                    }
                    if (count >= 0) {
                        outputStream._bytes.setCount(count);
                    }
                } else if (i4 == 2) {
                    buf = outputStream._bytes.getBuf();
                    i6 = outputStream._bytes.getCount();
                    if (i6 + i3 > buf.length) {
                        i3 = buf.length - i6;
                    }
                    i7 = i6;
                    i6 = 0;
                    while (i6 < i3) {
                        int i8 = cArr[i + i6];
                        if (this._surrogate != 0) {
                            char c = (char) i8;
                            if (Character.isLowSurrogate(c)) {
                                i8 = Character.toCodePoint((char) this._surrogate, c);
                            } else {
                                i8 = this._surrogate;
                                this._surrogate = 0;
                                i6--;
                            }
                        } else if (Character.isHighSurrogate((char) i8)) {
                            this._surrogate = i8;
                        }
                        int i9;
                        if ((i8 & -128) != 0) {
                            if ((i8 & -2048) != 0) {
                                if ((SupportMenu.CATEGORY_MASK & i8) == 0) {
                                    if (i7 + 3 <= buf.length) {
                                        i9 = i7 + 1;
                                        buf[i7] = (byte) ((i8 >> 12) | 224);
                                        i7 = i9 + 1;
                                        buf[i9] = (byte) (((i8 >> 6) & 63) | 128);
                                        i9 = i7 + 1;
                                        buf[i7] = (byte) ((i8 & 63) | 128);
                                    }
                                } else if ((-14680064 & i8) == 0) {
                                    if (i7 + 4 <= buf.length) {
                                        i9 = i7 + 1;
                                        buf[i7] = (byte) ((i8 >> 18) | 240);
                                        i7 = i9 + 1;
                                        buf[i9] = (byte) (((i8 >> 12) & 63) | 128);
                                        i9 = i7 + 1;
                                        buf[i7] = (byte) (((i8 >> 6) & 63) | 128);
                                        i7 = i9 + 1;
                                        buf[i9] = (byte) ((i8 & 63) | 128);
                                    }
                                } else if ((-201326592 & i8) == 0) {
                                    if (i7 + 5 <= buf.length) {
                                        i9 = i7 + 1;
                                        buf[i7] = (byte) ((i8 >> 24) | 248);
                                        i7 = i9 + 1;
                                        buf[i9] = (byte) (((i8 >> 18) & 63) | 128);
                                        i9 = i7 + 1;
                                        buf[i7] = (byte) (((i8 >> 12) & 63) | 128);
                                        i7 = i9 + 1;
                                        buf[i9] = (byte) (((i8 >> 6) & 63) | 128);
                                        i9 = i7 + 1;
                                        buf[i7] = (byte) ((i8 & 63) | 128);
                                    }
                                } else if ((Integer.MIN_VALUE & i8) != 0) {
                                    i8 = i7 + 1;
                                    buf[i7] = Utf8.REPLACEMENT_BYTE;
                                    i7 = i8;
                                } else if (i7 + 6 <= buf.length) {
                                    i9 = i7 + 1;
                                    buf[i7] = (byte) ((i8 >> 30) | 252);
                                    i7 = i9 + 1;
                                    buf[i9] = (byte) (((i8 >> 24) & 63) | 128);
                                    i9 = i7 + 1;
                                    buf[i7] = (byte) (((i8 >> 18) & 63) | 128);
                                    i7 = i9 + 1;
                                    buf[i9] = (byte) (((i8 >> 12) & 63) | 128);
                                    i9 = i7 + 1;
                                    buf[i7] = (byte) (((i8 >> 6) & 63) | 128);
                                    i7 = i9 + 1;
                                    buf[i9] = (byte) ((i8 & 63) | 128);
                                }
                                i7 = i9;
                            } else if (i7 + 2 <= buf.length) {
                                i9 = i7 + 1;
                                buf[i7] = (byte) ((i8 >> 6) | 192);
                                i7 = i9 + 1;
                                buf[i9] = (byte) ((i8 & 63) | 128);
                            }
                            this._surrogate = 0;
                            i6 = i7 == buf.length ? i6 + 1 : i6 + 1;
                        } else if (i7 < buf.length) {
                            i9 = i7 + 1;
                            buf[i7] = (byte) i8;
                            i7 = i9;
                        }
                        i3 = i6;
                        break;
                    }
                    outputStream._bytes.setCount(i7);
                } else {
                    throw new IllegalStateException();
                }
            }
            Writer converter = getConverter();
            converter.write(cArr, i, i3);
            converter.flush();
            outputStream._bytes.writeTo(outputStream);
            i2 -= i3;
            i += i3;
        }
    }

    private Writer getConverter() throws IOException {
        HttpOutput httpOutput = this._out;
        if (httpOutput._converter == null) {
            httpOutput._converter = new OutputStreamWriter(httpOutput._bytes, httpOutput._characterEncoding);
        }
        return this._out._converter;
    }
}
