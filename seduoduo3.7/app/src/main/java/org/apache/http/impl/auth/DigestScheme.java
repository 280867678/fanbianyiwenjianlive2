package org.apache.http.impl.auth;

import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.HashSet;
import java.util.Locale;
import java.util.StringTokenizer;
import org.apache.http.Consts;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpRequest;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.message.BasicHeaderValueFormatter;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.message.BufferedHeader;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.util.EncodingUtils;

/* loaded from: classes3.dex */
public class DigestScheme extends RFC2617Scheme {

    /* renamed from: d */
    public static final char[] f43080d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: e */
    public boolean f43081e;

    /* renamed from: f */
    public String f43082f;

    /* renamed from: g */
    public long f43083g;

    /* renamed from: h */
    public String f43084h;

    /* renamed from: i */
    public String f43085i;

    /* renamed from: j */
    public String f43086j;

    public DigestScheme(Charset charset) {
        super(charset);
        this.f43081e = false;
    }

    /* renamed from: i */
    public static String m1651i() {
        byte[] bArr = new byte[8];
        new SecureRandom().nextBytes(bArr);
        return m1654a(bArr);
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase, org.apache.http.auth.AuthScheme
    /* renamed from: a */
    public void mo1655a(Header header) throws MalformedChallengeException {
        super.mo1655a(header);
        this.f43081e = true;
        if (m1536h().isEmpty()) {
            throw new MalformedChallengeException("Authentication challenge is empty");
        }
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: b */
    public boolean mo1542b() {
        if ("true".equalsIgnoreCase(m1540a("stale"))) {
            return false;
        }
        return this.f43081e;
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: c */
    public boolean mo1532c() {
        return false;
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: e */
    public String mo1530e() {
        return "digest";
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase
    public String toString() {
        return "DIGEST [complete=" + this.f43081e + ", nonce=" + this.f43082f + ", nc=" + this.f43083g + "]";
    }

    public DigestScheme() {
        this(Consts.f42555b);
    }

    /* renamed from: b */
    public static MessageDigest m1653b(String str) throws UnsupportedDigestAlgorithmException {
        try {
            return MessageDigest.getInstance(str);
        } catch (Exception unused) {
            throw new UnsupportedDigestAlgorithmException("Unsupported algorithm in HTTP Digest authentication: " + str);
        }
    }

    @Override // org.apache.http.auth.AuthScheme
    @Deprecated
    /* renamed from: a */
    public Header mo1541a(Credentials credentials, HttpRequest httpRequest) throws AuthenticationException {
        return mo1535a(credentials, httpRequest, new BasicHttpContext());
    }

    /* renamed from: b */
    public final Header m1652b(Credentials credentials, HttpRequest httpRequest) throws AuthenticationException {
        String str;
        char c;
        String str2;
        String str3;
        String str4;
        String str5;
        String a = m1540a("uri");
        String a2 = m1540a("realm");
        String a3 = m1540a("nonce");
        String a4 = m1540a("opaque");
        String a5 = m1540a("methodname");
        String a6 = m1540a("algorithm");
        if (a6 == null) {
            a6 = "MD5";
        }
        HashSet hashSet = new HashSet(8);
        String a7 = m1540a("qop");
        if (a7 != null) {
            str = "qop";
            StringTokenizer stringTokenizer = new StringTokenizer(a7, ",");
            while (stringTokenizer.hasMoreTokens()) {
                stringTokenizer = stringTokenizer;
                hashSet.add(stringTokenizer.nextToken().trim().toLowerCase(Locale.ROOT));
            }
            if (!(httpRequest instanceof HttpEntityEnclosingRequest) || !hashSet.contains("auth-int")) {
                c = hashSet.contains("auth") ? (char) 2 : (char) 65535;
            } else {
                c = 1;
            }
        } else {
            str = "qop";
            c = 0;
        }
        if (c != 65535) {
            String a8 = m1540a("charset");
            if (a8 == null) {
                a8 = "ISO-8859-1";
            }
            String str6 = a6.equalsIgnoreCase("MD5-sess") ? "MD5" : a6;
            try {
                MessageDigest b = m1653b(str6);
                String name = credentials.mo2077b().getName();
                String password = credentials.getPassword();
                if (a3.equals(this.f43082f)) {
                    str2 = a2;
                    this.f43083g++;
                } else {
                    str2 = a2;
                    this.f43083g = 1L;
                    this.f43084h = null;
                    this.f43082f = a3;
                }
                StringBuilder sb = new StringBuilder(256);
                Formatter formatter = new Formatter(sb, Locale.US);
                formatter.format("%08x", Long.valueOf(this.f43083g));
                formatter.close();
                String sb2 = sb.toString();
                if (this.f43084h == null) {
                    this.f43084h = m1651i();
                }
                this.f43085i = null;
                this.f43086j = null;
                if (a6.equalsIgnoreCase("MD5-sess")) {
                    sb.setLength(0);
                    sb.append(name);
                    sb.append(':');
                    sb.append(str2);
                    sb.append(':');
                    sb.append(password);
                    String a9 = m1654a(b.digest(EncodingUtils.m439a(sb.toString(), a8)));
                    sb.setLength(0);
                    sb.append(a9);
                    sb.append(':');
                    sb.append(a3);
                    sb.append(':');
                    sb.append(this.f43084h);
                    this.f43085i = sb.toString();
                } else {
                    sb.setLength(0);
                    sb.append(name);
                    sb.append(':');
                    sb.append(str2);
                    sb.append(':');
                    sb.append(password);
                    this.f43085i = sb.toString();
                }
                String a10 = m1654a(b.digest(EncodingUtils.m439a(this.f43085i, a8)));
                if (c == 2) {
                    this.f43086j = a5 + ':' + a;
                    str3 = "auth";
                } else if (c == 1) {
                    HttpEntity a11 = httpRequest instanceof HttpEntityEnclosingRequest ? ((HttpEntityEnclosingRequest) httpRequest).mo705a() : null;
                    if (a11 == null || a11.isRepeatable()) {
                        str3 = "auth";
                        HttpEntityDigester httpEntityDigester = new HttpEntityDigester(b);
                        if (a11 != null) {
                            try {
                                a11.writeTo(httpEntityDigester);
                            } catch (IOException e) {
                                throw new AuthenticationException("I/O error reading entity content", e);
                            }
                        }
                        httpEntityDigester.close();
                        this.f43086j = a5 + ':' + a + ':' + m1654a(httpEntityDigester.m1641a());
                    } else {
                        str3 = "auth";
                        if (hashSet.contains(str3)) {
                            this.f43086j = a5 + ':' + a;
                            c = 2;
                        } else {
                            throw new AuthenticationException("Qop auth-int cannot be used with a non-repeatable entity");
                        }
                    }
                } else {
                    str3 = "auth";
                    this.f43086j = a5 + ':' + a;
                }
                String a12 = m1654a(b.digest(EncodingUtils.m439a(this.f43086j, a8)));
                if (c == 0) {
                    sb.setLength(0);
                    sb.append(a10);
                    sb.append(':');
                    sb.append(a3);
                    sb.append(':');
                    sb.append(a12);
                    str4 = sb.toString();
                } else {
                    sb.setLength(0);
                    sb.append(a10);
                    sb.append(':');
                    sb.append(a3);
                    sb.append(':');
                    sb.append(sb2);
                    sb.append(':');
                    sb.append(this.f43084h);
                    sb.append(':');
                    sb.append(c == 1 ? "auth-int" : str3);
                    sb.append(':');
                    sb.append(a12);
                    str4 = sb.toString();
                }
                String a13 = m1654a(b.digest(EncodingUtils.m440a(str4)));
                CharArrayBuffer charArrayBuffer = new CharArrayBuffer(128);
                if (m1656f()) {
                    charArrayBuffer.m450a("Proxy-Authorization");
                } else {
                    charArrayBuffer.m450a("Authorization");
                }
                charArrayBuffer.m450a(": Digest ");
                ArrayList arrayList = new ArrayList(20);
                arrayList.add(new BasicNameValuePair("username", name));
                arrayList.add(new BasicNameValuePair("realm", str2));
                arrayList.add(new BasicNameValuePair("nonce", a3));
                arrayList.add(new BasicNameValuePair("uri", a));
                arrayList.add(new BasicNameValuePair("response", a13));
                if (c != 0) {
                    if (c == 1) {
                        str3 = "auth-int";
                    }
                    str5 = str;
                    arrayList.add(new BasicNameValuePair(str5, str3));
                    arrayList.add(new BasicNameValuePair("nc", sb2));
                    arrayList.add(new BasicNameValuePair("cnonce", this.f43084h));
                } else {
                    str5 = str;
                }
                arrayList.add(new BasicNameValuePair("algorithm", a6));
                if (a4 != null) {
                    arrayList.add(new BasicNameValuePair("opaque", a4));
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    BasicNameValuePair basicNameValuePair = (BasicNameValuePair) arrayList.get(i);
                    if (i > 0) {
                        charArrayBuffer.m450a(", ");
                    }
                    String name2 = basicNameValuePair.getName();
                    BasicHeaderValueFormatter.f44079b.m714a(charArrayBuffer, basicNameValuePair, !("nc".equals(name2) || str5.equals(name2) || "algorithm".equals(name2)));
                }
                return new BufferedHeader(charArrayBuffer);
            } catch (UnsupportedDigestAlgorithmException unused) {
                throw new AuthenticationException("Unsuppported digest algorithm: " + str6);
            }
        } else {
            throw new AuthenticationException("None of the qop methods is supported: " + a7);
        }
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase, org.apache.http.auth.ContextAwareAuthScheme
    /* renamed from: a */
    public Header mo1535a(Credentials credentials, HttpRequest httpRequest, HttpContext httpContext) throws AuthenticationException {
        Args.m475a(credentials, "Credentials");
        Args.m475a(httpRequest, "HTTP request");
        if (m1540a("realm") == null) {
            throw new AuthenticationException("missing realm in challenge");
        } else if (m1540a("nonce") != null) {
            m1536h().put("methodname", httpRequest.mo702h().getMethod());
            m1536h().put("uri", httpRequest.mo702h().getUri());
            if (m1540a("charset") == null) {
                m1536h().put("charset", m1539a(httpRequest));
            }
            return m1652b(credentials, httpRequest);
        } else {
            throw new AuthenticationException("missing nonce in challenge");
        }
    }

    /* renamed from: a */
    public static String m1654a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length * 2];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            char[] cArr2 = f43080d;
            cArr[i2] = cArr2[(bArr[i] & 240) >> 4];
            cArr[i2 + 1] = cArr2[bArr[i] & 15];
        }
        return new String(cArr);
    }
}
