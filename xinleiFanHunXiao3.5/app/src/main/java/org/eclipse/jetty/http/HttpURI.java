package org.eclipse.jetty.http;

import java.io.UnsupportedEncodingException;
import java.net.URI;
import kotlin.UByte;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.StringUtil;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.UrlEncoded;
import org.eclipse.jetty.util.Utf8StringBuilder;

/* loaded from: classes12.dex */
public class HttpURI {
    private static final int ASTERISK = 10;
    private static final int AUTH = 4;
    private static final int AUTH_OR_PATH = 1;
    private static final int IPV6 = 5;
    private static final int PARAM = 8;
    private static final int PATH = 7;
    private static final int PORT = 6;
    private static final int QUERY = 9;
    private static final int SCHEME_OR_PATH = 2;
    private static final int START = 0;
    private static final byte[] __empty = new byte[0];
    int _authority;
    boolean _encoded;
    int _end;
    int _fragment;
    int _host;
    int _param;
    boolean _partial;
    int _path;
    int _port;
    int _portValue;
    int _query;
    byte[] _raw;
    String _rawString;
    int _scheme;
    final Utf8StringBuilder _utf8b;

    public HttpURI() {
        this._partial = false;
        this._raw = __empty;
        this._encoded = false;
        this._utf8b = new Utf8StringBuilder(64);
    }

    public HttpURI(boolean z) {
        this._partial = false;
        this._raw = __empty;
        this._encoded = false;
        this._utf8b = new Utf8StringBuilder(64);
        this._partial = z;
    }

    public HttpURI(String str) {
        this._partial = false;
        this._raw = __empty;
        this._encoded = false;
        this._utf8b = new Utf8StringBuilder(64);
        this._rawString = str;
        try {
            byte[] bytes = str.getBytes("UTF-8");
            parse(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public HttpURI(byte[] bArr, int i, int i2) {
        this._partial = false;
        this._raw = __empty;
        this._encoded = false;
        this._utf8b = new Utf8StringBuilder(64);
        parse2(bArr, i, i2);
    }

    public HttpURI(URI uri) {
        this._partial = false;
        this._raw = __empty;
        this._encoded = false;
        this._utf8b = new Utf8StringBuilder(64);
        parse(uri.toASCIIString());
    }

    public void parse(String str) {
        byte[] bytes = str.getBytes();
        parse2(bytes, 0, bytes.length);
        this._rawString = str;
    }

    public void parse(byte[] bArr, int i, int i2) {
        this._rawString = null;
        parse2(bArr, i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
        r8 = r7._port;
        r10 = r7._path;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
        if (r8 >= r10) goto L_0x0085;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
        r7._portValue = org.eclipse.jetty.util.TypeUtil.parseInt(r7._raw, r8 + 1, (r10 - r8) - 1, 10);
        r7._path = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
        throw new java.lang.IllegalArgumentException("No port");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void parseConnect(byte[] bArr, int i, int i2) {
        this._rawString = null;
        this._encoded = false;
        this._raw = bArr;
        int i3 = i + i2;
        this._end = i3;
        this._scheme = i;
        this._authority = i;
        this._host = i;
        int i4 = this._end;
        this._port = i4;
        this._portValue = -1;
        this._path = i4;
        this._param = i4;
        this._query = i4;
        this._fragment = i4;
        int i5 = i;
        char c = 4;
        while (true) {
            if (i5 >= i3) {
                break;
            }
            char c2 = (char) (this._raw[i5] & UByte.MAX_VALUE);
            i5++;
            if (c == 4) {
                if (c2 == ':') {
                    this._port = i5;
                    break;
                } else if (c2 == '[') {
                    c = 5;
                }
            } else if (c != 5) {
                continue;
            } else if (c2 == '/') {
                throw new IllegalArgumentException("No closing ']' for " + StringUtil.toString(this._raw, i, i2, URIUtil.__CHARSET));
            } else if (c2 == ']') {
                c = 4;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void parse2(byte[] bArr, int i, int i2) {
        int i3;
        this._encoded = false;
        this._raw = bArr;
        int i4 = i + i2;
        this._end = i4;
        this._scheme = i;
        this._authority = i;
        this._host = i;
        this._port = i;
        this._portValue = -1;
        this._path = i;
        int i5 = this._end;
        this._param = i5;
        this._query = i5;
        this._fragment = i5;
        boolean z = true;
        int i6 = i;
        int i7 = i6;
        char c = 0;
        while (i6 < i4) {
            byte[] bArr2 = this._raw;
            char c2 = (char) (bArr2[i6] & UByte.MAX_VALUE);
            i6++;
            switch (c) {
                case 0:
                    if (c2 == '#') {
                        this._param = i6;
                        this._query = i6;
                        this._fragment = i6;
                    } else if (c2 != '*') {
                        if (c2 != '/') {
                            if (c2 != ';') {
                                if (c2 == '?') {
                                    this._param = i6;
                                    this._query = i6;
                                    i7 = i6;
                                    i6 = i6;
                                    z = true;
                                    c = '\t';
                                    break;
                                } else {
                                    c = 2;
                                }
                            } else {
                                this._param = i6;
                                i7 = i6;
                                i6 = i6;
                                z = true;
                                c = '\b';
                                break;
                            }
                        } else {
                            i7 = i6;
                            i6 = i6;
                            z = true;
                            c = 1;
                            break;
                        }
                    } else {
                        this._path = i6;
                        c = '\n';
                    }
                    i7 = i6;
                    z = true;
                    break;
                case 1:
                    if ((!this._partial && this._scheme == this._authority) || c2 != '/') {
                        if (c2 == ';' || c2 == '?' || c2 == '#') {
                            i6--;
                        } else {
                            this._host = i7;
                            this._port = i7;
                            i6 = i6;
                        }
                        z = true;
                        c = 7;
                        break;
                    } else {
                        this._host = i6;
                        int i8 = this._end;
                        this._port = i8;
                        this._path = i8;
                        i6 = i6;
                        z = true;
                        c = 4;
                        break;
                    }
                case 2:
                    if (i2 > 6 && c2 == 't') {
                        int i9 = i + 3;
                        if (bArr2[i9] == 58) {
                            i6 = i + 4;
                            i3 = i9;
                        } else {
                            i3 = i + 4;
                            if (bArr2[i3] == 58) {
                                i6 = i + 5;
                            } else {
                                i3 = i + 5;
                                if (bArr2[i3] == 58) {
                                    i6 = i + 6;
                                }
                            }
                        }
                        c2 = ':';
                        if (c2 == '#') {
                            if (c2 != '/') {
                                if (c2 == '?') {
                                    this._param = i3;
                                    this._query = i3;
                                    i6 = i6;
                                    c = '\t';
                                } else if (c2 == ':') {
                                    i6++;
                                    this._authority = i6;
                                    this._path = i6;
                                    if (((char) (this._raw[i6] & UByte.MAX_VALUE)) == '/') {
                                        i7 = i6;
                                        c = 1;
                                    } else {
                                        this._host = i6;
                                        this._port = i6;
                                        i7 = i6;
                                    }
                                } else if (c2 == ';') {
                                    this._param = i3;
                                    i6 = i6;
                                    c = '\b';
                                }
                                z = true;
                                break;
                            } else {
                                i6 = i6;
                            }
                            c = 7;
                            z = true;
                        } else {
                            this._param = i3;
                            this._query = i3;
                            this._fragment = i3;
                        }
                        z = true;
                    }
                    i3 = i6;
                    if (c2 == '#') {
                    }
                    z = true;
                    break;
                case 3:
                default:
                    z = true;
                    break;
                case 4:
                    if (c2 == '/') {
                        this._path = i6;
                        this._port = this._path;
                        i7 = i6;
                        c = 7;
                    } else if (c2 == ':') {
                        this._port = i6;
                        c = 6;
                    } else if (c2 == '@') {
                        this._host = i6;
                    } else if (c2 == '[') {
                        c = 5;
                    }
                    i6 = i6;
                    break;
                case 5:
                    if (c2 != '/') {
                        if (c2 == ']') {
                            c = 4;
                        }
                        i6 = i6;
                        break;
                    } else {
                        throw new IllegalArgumentException("No closing ']' for " + StringUtil.toString(this._raw, i, i2, URIUtil.__CHARSET));
                    }
                case 6:
                    if (c2 != '/') {
                        z = true;
                        break;
                    } else {
                        this._path = i6;
                        if (this._port <= this._authority) {
                            this._port = this._path;
                        }
                        i7 = i6;
                        i6 = i6;
                        c = 7;
                        break;
                    }
                case 7:
                    if (c2 == '#') {
                        this._param = i6;
                        this._query = i6;
                        this._fragment = i6;
                        z = true;
                        break;
                    } else {
                        if (c2 == '%') {
                            this._encoded = z;
                        } else if (c2 == ';') {
                            this._param = i6;
                            c = '\b';
                        } else if (c2 == '?') {
                            this._param = i6;
                            this._query = i6;
                            c = '\t';
                        }
                        i6 = i6;
                        break;
                    }
                case '\b':
                    if (c2 == '#') {
                        this._query = i6;
                        this._fragment = i6;
                        z = true;
                        break;
                    } else {
                        if (c2 == '?') {
                            this._query = i6;
                            c = '\t';
                        }
                        i6 = i6;
                        break;
                    }
                case '\t':
                    if (c2 == '#') {
                        this._fragment = i6;
                    }
                    z = true;
                    break;
                case '\n':
                    throw new IllegalArgumentException("only '*'");
            }
        }
        int i10 = this._port;
        int i11 = this._path;
        if (i10 < i11) {
            this._portValue = TypeUtil.parseInt(this._raw, i10 + 1, (i11 - i10) - 1, 10);
        }
    }

    private String toUtf8String(int i, int i2) {
        this._utf8b.reset();
        this._utf8b.append(this._raw, i, i2);
        return this._utf8b.toString();
    }

    public String getScheme() {
        int i = this._scheme;
        int i2 = this._authority;
        if (i == i2) {
            return null;
        }
        int i3 = i2 - i;
        if (i3 == 5) {
            byte[] bArr = this._raw;
            if (bArr[i] == 104 && bArr[i + 1] == 116 && bArr[i + 2] == 116 && bArr[i + 3] == 112) {
                return "http";
            }
        }
        if (i3 == 6) {
            byte[] bArr2 = this._raw;
            int i4 = this._scheme;
            if (bArr2[i4] == 104 && bArr2[i4 + 1] == 116 && bArr2[i4 + 2] == 116 && bArr2[i4 + 3] == 112 && bArr2[i4 + 4] == 115) {
                return "https";
            }
        }
        int i5 = this._scheme;
        return toUtf8String(i5, (this._authority - i5) - 1);
    }

    public String getAuthority() {
        int i = this._authority;
        int i2 = this._path;
        if (i == i2) {
            return null;
        }
        return toUtf8String(i, i2 - i);
    }

    public String getHost() {
        int i = this._host;
        int i2 = this._port;
        if (i == i2) {
            return null;
        }
        return toUtf8String(i, i2 - i);
    }

    public int getPort() {
        return this._portValue;
    }

    public String getPath() {
        int i = this._path;
        int i2 = this._param;
        if (i == i2) {
            return null;
        }
        return toUtf8String(i, i2 - i);
    }

    public String getDecodedPath() {
        int i = this._path;
        int i2 = this._param;
        if (i == i2) {
            return null;
        }
        int i3 = i2 - i;
        boolean z = false;
        while (i < this._param) {
            byte b = this._raw[i];
            if (b == 37) {
                if (!z) {
                    this._utf8b.reset();
                    Utf8StringBuilder utf8StringBuilder = this._utf8b;
                    byte[] bArr = this._raw;
                    int i4 = this._path;
                    utf8StringBuilder.append(bArr, i4, i - i4);
                    z = true;
                }
                int i5 = i + 2;
                int i6 = this._param;
                if (i5 < i6) {
                    byte[] bArr2 = this._raw;
                    int i7 = i + 1;
                    if (bArr2[i7] == 117) {
                        i += 5;
                        if (i < i6) {
                            try {
                                this._utf8b.getStringBuilder().append(new String(Character.toChars(TypeUtil.parseInt(bArr2, i5, 4, 16))));
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        } else {
                            throw new IllegalArgumentException("Bad %u encoding: " + this);
                        }
                    } else {
                        this._utf8b.append((byte) (TypeUtil.parseInt(bArr2, i7, 2, 16) & 255));
                        i = i5;
                    }
                } else {
                    throw new IllegalArgumentException("Bad % encoding: " + this);
                }
            } else if (z) {
                this._utf8b.append(b);
            }
            i++;
        }
        if (!z) {
            return toUtf8String(this._path, i3);
        }
        return this._utf8b.toString();
    }

    public String getDecodedPath(String str) {
        int i = this._path;
        int i2 = this._param;
        byte[] bArr = null;
        if (i == i2) {
            return null;
        }
        int i3 = i2 - i;
        int i4 = 0;
        while (true) {
            int i5 = this._param;
            if (i < i5) {
                byte[] bArr2 = this._raw;
                byte b = bArr2[i];
                if (b == 37) {
                    if (bArr == null) {
                        bArr = new byte[i3];
                        System.arraycopy(bArr2, this._path, bArr, 0, i4);
                    }
                    int i6 = i + 2;
                    int i7 = this._param;
                    if (i6 < i7) {
                        byte[] bArr3 = this._raw;
                        int i8 = i + 1;
                        if (bArr3[i8] == 117) {
                            i += 5;
                            if (i < i7) {
                                try {
                                    byte[] bytes = new String(Character.toChars(TypeUtil.parseInt(bArr3, i6, 4, 16))).getBytes(str);
                                    System.arraycopy(bytes, 0, bArr, i4, bytes.length);
                                    i4 += bytes.length;
                                } catch (Exception e) {
                                    throw new RuntimeException(e);
                                }
                            } else {
                                throw new IllegalArgumentException("Bad %u encoding: " + this);
                            }
                        } else {
                            i4++;
                            bArr[i4] = (byte) (TypeUtil.parseInt(bArr3, i8, 2, 16) & 255);
                            i = i6;
                        }
                    } else {
                        throw new IllegalArgumentException("Bad % encoding: " + this);
                    }
                } else if (bArr == null) {
                    i4++;
                } else {
                    i4++;
                    bArr[i4] = b;
                }
                i++;
            } else if (bArr != null) {
                return StringUtil.toString(bArr, 0, i4, str);
            } else {
                byte[] bArr4 = this._raw;
                int i9 = this._path;
                return StringUtil.toString(bArr4, i9, i5 - i9, str);
            }
        }
    }

    public String getPathAndParam() {
        int i = this._path;
        int i2 = this._query;
        if (i == i2) {
            return null;
        }
        return toUtf8String(i, i2 - i);
    }

    public String getCompletePath() {
        int i = this._path;
        int i2 = this._end;
        if (i == i2) {
            return null;
        }
        return toUtf8String(i, i2 - i);
    }

    public String getParam() {
        int i = this._param;
        int i2 = this._query;
        if (i == i2) {
            return null;
        }
        return toUtf8String(i + 1, (i2 - i) - 1);
    }

    public String getQuery() {
        int i = this._query;
        int i2 = this._fragment;
        if (i == i2) {
            return null;
        }
        return toUtf8String(i + 1, (i2 - i) - 1);
    }

    public String getQuery(String str) {
        int i = this._query;
        int i2 = this._fragment;
        if (i == i2) {
            return null;
        }
        return StringUtil.toString(this._raw, i + 1, (i2 - i) - 1, str);
    }

    public boolean hasQuery() {
        return this._fragment > this._query;
    }

    public String getFragment() {
        int i = this._fragment;
        int i2 = this._end;
        if (i == i2) {
            return null;
        }
        return toUtf8String(i + 1, (i2 - i) - 1);
    }

    public void decodeQueryTo(MultiMap multiMap) {
        if (this._query != this._fragment) {
            this._utf8b.reset();
            byte[] bArr = this._raw;
            int i = this._query;
            UrlEncoded.decodeUtf8To(bArr, i + 1, (this._fragment - i) - 1, multiMap, this._utf8b);
        }
    }

    public void decodeQueryTo(MultiMap multiMap, String str) throws UnsupportedEncodingException {
        if (this._query != this._fragment) {
            if (str == null || StringUtil.isUTF8(str)) {
                byte[] bArr = this._raw;
                int i = this._query;
                UrlEncoded.decodeUtf8To(bArr, i + 1, (this._fragment - i) - 1, multiMap);
                return;
            }
            byte[] bArr2 = this._raw;
            int i2 = this._query;
            UrlEncoded.decodeTo(StringUtil.toString(bArr2, i2 + 1, (this._fragment - i2) - 1, str), multiMap, str);
        }
    }

    public void clear() {
        this._end = 0;
        this._fragment = 0;
        this._query = 0;
        this._param = 0;
        this._path = 0;
        this._port = 0;
        this._host = 0;
        this._authority = 0;
        this._scheme = 0;
        this._raw = __empty;
        this._rawString = "";
        this._encoded = false;
    }

    public String toString() {
        if (this._rawString == null) {
            int i = this._scheme;
            this._rawString = toUtf8String(i, this._end - i);
        }
        return this._rawString;
    }

    public void writeTo(Utf8StringBuilder utf8StringBuilder) {
        byte[] bArr = this._raw;
        int i = this._scheme;
        utf8StringBuilder.append(bArr, i, this._end - i);
    }
}
