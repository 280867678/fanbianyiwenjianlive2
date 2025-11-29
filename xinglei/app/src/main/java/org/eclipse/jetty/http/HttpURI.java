package org.eclipse.jetty.http;

import java.io.UnsupportedEncodingException;
import java.net.URI;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.StringUtil;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.UrlEncoded;
import org.eclipse.jetty.util.Utf8StringBuilder;

/* loaded from: classes5.dex */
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void parseConnect(byte[] r8, int r9, int r10) {
        /*
            r7 = this;
            r0 = 0
            r7._rawString = r0
            r0 = 0
            r7._encoded = r0
            r7._raw = r8
            int r8 = r9 + r10
            r7._end = r8
            r7._scheme = r9
            r7._authority = r9
            r7._host = r9
            int r0 = r7._end
            r7._port = r0
            r1 = -1
            r7._portValue = r1
            r7._path = r0
            r7._param = r0
            r7._query = r0
            r7._fragment = r0
            r0 = 4
            r1 = r9
            r2 = 4
        L_0x0024:
            if (r1 >= r8) goto L_0x006d
            byte[] r3 = r7._raw
            r3 = r3[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            char r3 = (char) r3
            int r4 = r1 + 1
            r5 = 5
            if (r2 == r0) goto L_0x0060
            if (r2 == r5) goto L_0x0036
        L_0x0034:
            r1 = r4
            goto L_0x0024
        L_0x0036:
            r1 = 47
            if (r3 == r1) goto L_0x0041
            r1 = 93
            if (r3 == r1) goto L_0x003f
            goto L_0x0034
        L_0x003f:
            r2 = 4
            goto L_0x0034
        L_0x0041:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "No closing ']' for "
            r0.append(r1)
            byte[] r1 = r7._raw
            java.lang.String r2 = org.eclipse.jetty.util.URIUtil.__CHARSET
            java.lang.String r9 = org.eclipse.jetty.util.StringUtil.toString(r1, r9, r10, r2)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r8.<init>(r9)
            throw r8
        L_0x0060:
            r6 = 58
            if (r3 == r6) goto L_0x006b
            r1 = 91
            if (r3 == r1) goto L_0x0069
            goto L_0x0034
        L_0x0069:
            r2 = 5
            goto L_0x0034
        L_0x006b:
            r7._port = r1
        L_0x006d:
            int r8 = r7._port
            int r10 = r7._path
            if (r8 >= r10) goto L_0x0085
            byte[] r0 = r7._raw
            int r1 = r8 + 1
            int r10 = r10 - r8
            int r10 = r10 + (-1)
            r8 = 10
            int r8 = org.eclipse.jetty.util.TypeUtil.parseInt(r0, r1, r10, r8)
            r7._portValue = r8
            r7._path = r9
            return
        L_0x0085:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "No port"
            r8.<init>(r9)
            goto L_0x008e
        L_0x008d:
            throw r8
        L_0x008e:
            goto L_0x008d
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.http.HttpURI.parseConnect(byte[], int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void parse2(byte[] r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.http.HttpURI.parse2(byte[], int, int):void");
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
