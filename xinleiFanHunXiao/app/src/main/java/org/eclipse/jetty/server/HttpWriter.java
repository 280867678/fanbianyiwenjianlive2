package org.eclipse.jetty.server;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import okio.Utf8;
import org.eclipse.jetty.http.AbstractGenerator;
import org.eclipse.jetty.util.ByteArrayOutputStream2;

/* loaded from: classes10.dex */
public class HttpWriter extends Writer {
    public static final int MAX_OUTPUT_CHARS = 512;
    private static final int WRITE_CONV = 0;
    private static final int WRITE_ISO1 = 1;
    private static final int WRITE_UTF8 = 2;
    final AbstractGenerator _generator;
    final HttpOutput _out;
    int _surrogate = 0;
    int _writeMode;

    public HttpWriter(HttpOutput httpOutput) {
        this._out = httpOutput;
        this._generator = this._out._generator;
    }

    public void setCharacterEncoding(String str) {
        if (str == null || "ISO-8859-1".equalsIgnoreCase(str)) {
            this._writeMode = 1;
        } else if ("UTF-8".equalsIgnoreCase(str)) {
            this._writeMode = 2;
        } else {
            this._writeMode = 0;
            String str2 = this._out._characterEncoding;
            if (str2 == null || !str2.equalsIgnoreCase(str)) {
                this._out._converter = null;
            }
        }
        HttpOutput httpOutput = this._out;
        httpOutput._characterEncoding = str;
        if (httpOutput._bytes == null) {
            httpOutput._bytes = new ByteArrayOutputStream2(512);
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this._out.close();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        this._out.flush();
    }

    @Override // java.io.Writer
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

    /* JADX WARN: Removed duplicated region for block: B:92:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0179 A[SYNTHETIC] */
    @Override // java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(char[] cArr, int i, int i2) throws IOException {
        int i3;
        HttpOutput httpOutput = this._out;
        while (i2 > 0) {
            httpOutput._bytes.reset();
            int i4 = 512;
            if (i2 <= 512) {
                i4 = i2;
            }
            int i5 = this._writeMode;
            if (i5 != 0) {
                if (i5 == 1) {
                    byte[] buf = httpOutput._bytes.getBuf();
                    int count = httpOutput._bytes.getCount();
                    if (i4 > buf.length - count) {
                        i4 = buf.length - count;
                    }
                    for (int i6 = 0; i6 < i4; i6++) {
                        char c = cArr[i + i6];
                        count++;
                        if (c >= 256) {
                            c = '?';
                        }
                        buf[count] = (byte) c;
                    }
                    if (count >= 0) {
                        httpOutput._bytes.setCount(count);
                    }
                } else if (i5 == 2) {
                    byte[] buf2 = httpOutput._bytes.getBuf();
                    int count2 = httpOutput._bytes.getCount();
                    if (count2 + i4 > buf2.length) {
                        i4 = buf2.length - count2;
                    }
                    int i7 = count2;
                    i4 = 0;
                    while (i4 < i4) {
                        char c2 = cArr[i + i4];
                        if (this._surrogate == 0) {
                            boolean isHighSurrogate = Character.isHighSurrogate(c2);
                            i3 = c2;
                            if (isHighSurrogate) {
                                this._surrogate = c2;
                                i4++;
                            }
                        } else {
                            char c3 = c2;
                            if (Character.isLowSurrogate(c3)) {
                                i3 = Character.toCodePoint((char) this._surrogate, c3);
                            } else {
                                int i8 = this._surrogate;
                                this._surrogate = 0;
                                i4--;
                                i3 = i8;
                            }
                        }
                        if ((i3 & (-128)) != 0) {
                            if ((i3 & (-2048)) != 0) {
                                if (((-65536) & i3) != 0) {
                                    if (((-14680064) & i3) != 0) {
                                        if (((-201326592) & i3) != 0) {
                                            if ((Integer.MIN_VALUE & i3) != 0) {
                                                i7++;
                                                buf2[i7] = Utf8.REPLACEMENT_BYTE;
                                            } else if (i7 + 6 <= buf2.length) {
                                                int i9 = i7 + 1;
                                                buf2[i7] = (byte) ((i3 >> 30) | 252);
                                                int i10 = i9 + 1;
                                                buf2[i9] = (byte) (((i3 >> 24) & 63) | 128);
                                                int i11 = i10 + 1;
                                                buf2[i10] = (byte) (((i3 >> 18) & 63) | 128);
                                                int i12 = i11 + 1;
                                                buf2[i11] = (byte) (((i3 >> 12) & 63) | 128);
                                                int i13 = i12 + 1;
                                                buf2[i12] = (byte) (((i3 >> 6) & 63) | 128);
                                                i7 = i13 + 1;
                                                buf2[i13] = (byte) ((i3 & 63) | 128);
                                            }
                                            this._surrogate = 0;
                                            if (i7 == buf2.length) {
                                            }
                                        } else if (i7 + 5 <= buf2.length) {
                                            int i14 = i7 + 1;
                                            buf2[i7] = (byte) ((i3 >> 24) | 248);
                                            int i15 = i14 + 1;
                                            buf2[i14] = (byte) (((i3 >> 18) & 63) | 128);
                                            int i16 = i15 + 1;
                                            buf2[i15] = (byte) (((i3 >> 12) & 63) | 128);
                                            int i17 = i16 + 1;
                                            buf2[i16] = (byte) (((i3 >> 6) & 63) | 128);
                                            i7 = i17 + 1;
                                            buf2[i17] = (byte) ((i3 & 63) | 128);
                                            this._surrogate = 0;
                                            if (i7 == buf2.length) {
                                            }
                                        }
                                        break;
                                        break;
                                    } else if (i7 + 4 > buf2.length) {
                                        break;
                                        break;
                                    } else {
                                        int i18 = i7 + 1;
                                        buf2[i7] = (byte) ((i3 >> 18) | 240);
                                        int i19 = i18 + 1;
                                        buf2[i18] = (byte) (((i3 >> 12) & 63) | 128);
                                        int i20 = i19 + 1;
                                        buf2[i19] = (byte) (((i3 >> 6) & 63) | 128);
                                        i7 = i20 + 1;
                                        buf2[i20] = (byte) ((i3 & 63) | 128);
                                        this._surrogate = 0;
                                        if (i7 == buf2.length) {
                                        }
                                    }
                                } else if (i7 + 3 > buf2.length) {
                                    break;
                                    break;
                                } else {
                                    int i21 = i7 + 1;
                                    buf2[i7] = (byte) ((i3 >> 12) | 224);
                                    int i22 = i21 + 1;
                                    buf2[i21] = (byte) (((i3 >> 6) & 63) | 128);
                                    i7 = i22 + 1;
                                    buf2[i22] = (byte) ((i3 & 63) | 128);
                                    this._surrogate = 0;
                                    if (i7 == buf2.length) {
                                    }
                                }
                            } else if (i7 + 2 > buf2.length) {
                                break;
                                break;
                            } else {
                                int i23 = i7 + 1;
                                buf2[i7] = (byte) ((i3 >> 6) | 192);
                                i7 = i23 + 1;
                                buf2[i23] = (byte) ((i3 & 63) | 128);
                                this._surrogate = 0;
                                if (i7 == buf2.length) {
                                    i4++;
                                    break;
                                    break;
                                }
                                i4++;
                            }
                        } else if (i7 >= buf2.length) {
                            break;
                        } else {
                            i7++;
                            buf2[i7] = (byte) i3;
                            i4++;
                        }
                    }
                    httpOutput._bytes.setCount(i7);
                } else {
                    throw new IllegalStateException();
                }
            } else {
                Writer converter = getConverter();
                converter.write(cArr, i, i4);
                converter.flush();
            }
            httpOutput._bytes.writeTo(httpOutput);
            i2 -= i4;
            i += i4;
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
