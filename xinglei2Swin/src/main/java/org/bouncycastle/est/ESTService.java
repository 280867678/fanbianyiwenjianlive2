package org.bouncycastle.est;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URL;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import org.bouncycastle.asn1.DERPrintableString;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.pkcs.PKCS10CertificationRequest;
import org.bouncycastle.pkcs.PKCS10CertificationRequestBuilder;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.Store;
import org.bouncycastle.util.encoders.Base64;
import org.eclipse.jetty.http.HttpMethods;

public class ESTService {
    protected static final String CACERTS = "/cacerts";
    protected static final String CSRATTRS = "/csrattrs";
    protected static final String FULLCMC = "/fullcmc";
    protected static final String SERVERGEN = "/serverkeygen";
    protected static final String SIMPLE_ENROLL = "/simpleenroll";
    protected static final String SIMPLE_REENROLL = "/simplereenroll";
    protected static final Set<String> illegalParts = new HashSet();
    private static final Pattern pathInValid = Pattern.compile("^[0-9a-zA-Z_\\-.~!$&'()*+,;:=]+");
    private final ESTClientProvider clientProvider;
    private final String server;

    static {
        illegalParts.add("cacerts");
        illegalParts.add("simpleenroll");
        illegalParts.add("simplereenroll");
        illegalParts.add("fullcmc");
        illegalParts.add("serverkeygen");
        illegalParts.add("csrattrs");
    }

    ESTService(String str, String str2, ESTClientProvider eSTClientProvider) {
        str = verifyServer(str);
        String str3 = "https://";
        if (str2 != null) {
            str2 = verifyLabel(str2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(str);
            stringBuilder.append("/.well-known/est/");
            stringBuilder.append(str2);
            str = stringBuilder.toString();
        } else {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str3);
            stringBuilder2.append(str);
            stringBuilder2.append("/.well-known/est");
            str = stringBuilder2.toString();
        }
        this.server = str;
        this.clientProvider = eSTClientProvider;
    }

    private String annotateRequest(byte[] bArr) {
        Writer stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        int i = 0;
        do {
            int i2 = i + 48;
            if (i2 < bArr.length) {
                printWriter.print(Base64.toBase64String(bArr, i, 48));
                i = i2;
            } else {
                printWriter.print(Base64.toBase64String(bArr, i, bArr.length - i));
                i = bArr.length;
            }
            printWriter.print('\n');
        } while (i < bArr.length);
        printWriter.flush();
        return stringWriter.toString();
    }

    public static X509CertificateHolder[] storeToArray(Store<X509CertificateHolder> store) {
        return storeToArray(store, null);
    }

    public static X509CertificateHolder[] storeToArray(Store<X509CertificateHolder> store, Selector<X509CertificateHolder> selector) {
        Collection matches = store.getMatches(selector);
        return (X509CertificateHolder[]) matches.toArray(new X509CertificateHolder[matches.size()]);
    }

    private String verifyLabel(String str) {
        while (true) {
            String str2 = "/";
            if (!str.endsWith(str2) || str.length() <= 0) {
                while (str.startsWith(str2) && str.length() > 0) {
                    str = str.substring(1);
                }
            } else {
                str = str.substring(0, str.length() - 1);
            }
        }
        while (str.startsWith(str2)) {
            str = str.substring(1);
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException("Label set but after trimming '/' is not zero length string.");
        } else if (!pathInValid.matcher(str).matches()) {
            r1 = new StringBuilder();
            r1.append("Server path ");
            r1.append(str);
            r1.append(" contains invalid characters");
            throw new IllegalArgumentException(r1.toString());
        } else if (!illegalParts.contains(str)) {
            return str;
        } else {
            r1 = new StringBuilder();
            r1.append("Label ");
            r1.append(str);
            r1.append(" is a reserved path segment.");
            throw new IllegalArgumentException(r1.toString());
        }
    }

    private String verifyServer(String str) {
        String str2 = "/";
        while (str.endsWith(str2) && str.length() > 0) {
            try {
                str = str.substring(0, str.length() - 1);
            } catch (Throwable e) {
                if (e instanceof IllegalArgumentException) {
                    throw ((IllegalArgumentException) e);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Scheme and host is invalid: ");
                stringBuilder.append(e.getMessage());
                throw new IllegalArgumentException(stringBuilder.toString(), e);
            }
        }
        if (str.contains("://")) {
            throw new IllegalArgumentException("Server contains scheme, must only be <dnsname/ipaddress>:port, https:// will be added arbitrarily.");
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("https://");
        stringBuilder2.append(str);
        URL url = new URL(stringBuilder2.toString());
        if (url.getPath().length() != 0) {
            if (!url.getPath().equals(str2)) {
                throw new IllegalArgumentException("Server contains path, must only be <dnsname/ipaddress>:port, a path of '/.well-known/est/<label>' will be added arbitrarily.");
            }
        }
        return str;
    }

    public org.bouncycastle.est.CACertsResponse getCACerts() throws org.bouncycastle.est.ESTException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r12 = this;
        r0 = "Content-Type";
        r1 = 0;
        r2 = new java.net.URL;	 Catch:{ all -> 0x0176 }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0176 }
        r3.<init>();	 Catch:{ all -> 0x0176 }
        r4 = r12.server;	 Catch:{ all -> 0x0176 }
        r3.append(r4);	 Catch:{ all -> 0x0176 }
        r4 = "/cacerts";	 Catch:{ all -> 0x0176 }
        r3.append(r4);	 Catch:{ all -> 0x0176 }
        r3 = r3.toString();	 Catch:{ all -> 0x0176 }
        r2.<init>(r3);	 Catch:{ all -> 0x0176 }
        r3 = r12.clientProvider;	 Catch:{ all -> 0x0176 }
        r3 = r3.makeClient();	 Catch:{ all -> 0x0176 }
        r4 = new org.bouncycastle.est.ESTRequestBuilder;	 Catch:{ all -> 0x0176 }
        r5 = "GET";	 Catch:{ all -> 0x0176 }
        r4.<init>(r5, r2);	 Catch:{ all -> 0x0176 }
        r4 = r4.withClient(r3);	 Catch:{ all -> 0x0176 }
        r8 = r4.build();	 Catch:{ all -> 0x0176 }
        r3 = r3.doRequest(r8);	 Catch:{ all -> 0x0176 }
        r4 = r3.getStatusCode();	 Catch:{ all -> 0x0174 }
        r5 = 200; // 0xc8 float:2.8E-43 double:9.9E-322;
        r11 = "Get CACerts: ";
        if (r4 != r5) goto L_0x0109;
    L_0x003e:
        r4 = "application/pkcs7-mime";	 Catch:{ all -> 0x0174 }
        r5 = r3.getHeaders();	 Catch:{ all -> 0x0174 }
        r5 = r5.getFirstValue(r0);	 Catch:{ all -> 0x0174 }
        r4 = r4.equals(r5);	 Catch:{ all -> 0x0174 }
        if (r4 != 0) goto L_0x009f;	 Catch:{ all -> 0x0174 }
    L_0x004e:
        r4 = r3.getHeaders();	 Catch:{ all -> 0x0174 }
        r4 = r4.getFirstValue(r0);	 Catch:{ all -> 0x0174 }
        if (r4 == 0) goto L_0x0072;	 Catch:{ all -> 0x0174 }
    L_0x0058:
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0174 }
        r4.<init>();	 Catch:{ all -> 0x0174 }
        r5 = " got ";	 Catch:{ all -> 0x0174 }
        r4.append(r5);	 Catch:{ all -> 0x0174 }
        r5 = r3.getHeaders();	 Catch:{ all -> 0x0174 }
        r0 = r5.getFirstValue(r0);	 Catch:{ all -> 0x0174 }
        r4.append(r0);	 Catch:{ all -> 0x0174 }
        r0 = r4.toString();	 Catch:{ all -> 0x0174 }
        goto L_0x0074;	 Catch:{ all -> 0x0174 }
    L_0x0072:
        r0 = " but was not present.";	 Catch:{ all -> 0x0174 }
    L_0x0074:
        r4 = new org.bouncycastle.est.ESTException;	 Catch:{ all -> 0x0174 }
        r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0174 }
        r5.<init>();	 Catch:{ all -> 0x0174 }
        r6 = "Response : ";	 Catch:{ all -> 0x0174 }
        r5.append(r6);	 Catch:{ all -> 0x0174 }
        r2 = r2.toString();	 Catch:{ all -> 0x0174 }
        r5.append(r2);	 Catch:{ all -> 0x0174 }
        r2 = "Expecting application/pkcs7-mime ";	 Catch:{ all -> 0x0174 }
        r5.append(r2);	 Catch:{ all -> 0x0174 }
        r5.append(r0);	 Catch:{ all -> 0x0174 }
        r0 = r5.toString();	 Catch:{ all -> 0x0174 }
        r2 = r3.getStatusCode();	 Catch:{ all -> 0x0174 }
        r5 = r3.getInputStream();	 Catch:{ all -> 0x0174 }
        r4.<init>(r0, r1, r2, r5);	 Catch:{ all -> 0x0174 }
        throw r4;	 Catch:{ all -> 0x0174 }
    L_0x009f:
        r0 = r3.getContentLength();	 Catch:{ all -> 0x00d9 }
        if (r0 == 0) goto L_0x00d4;	 Catch:{ all -> 0x00d9 }
    L_0x00a5:
        r0 = r3.getContentLength();	 Catch:{ all -> 0x00d9 }
        r4 = r0.longValue();	 Catch:{ all -> 0x00d9 }
        r6 = 0;	 Catch:{ all -> 0x00d9 }
        r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1));	 Catch:{ all -> 0x00d9 }
        if (r0 <= 0) goto L_0x00d4;	 Catch:{ all -> 0x00d9 }
    L_0x00b3:
        r0 = new org.bouncycastle.asn1.ASN1InputStream;	 Catch:{ all -> 0x00d9 }
        r4 = r3.getInputStream();	 Catch:{ all -> 0x00d9 }
        r0.<init>(r4);	 Catch:{ all -> 0x00d9 }
        r4 = new org.bouncycastle.cmc.SimplePKIResponse;	 Catch:{ all -> 0x00d9 }
        r0 = r0.readObject();	 Catch:{ all -> 0x00d9 }
        r0 = (org.bouncycastle.asn1.ASN1Sequence) r0;	 Catch:{ all -> 0x00d9 }
        r0 = org.bouncycastle.asn1.cms.ContentInfo.getInstance(r0);	 Catch:{ all -> 0x00d9 }
        r4.<init>(r0);	 Catch:{ all -> 0x00d9 }
        r0 = r4.getCertificates();	 Catch:{ all -> 0x00d9 }
        r4 = r4.getCRLs();	 Catch:{ all -> 0x00d9 }
        goto L_0x00d6;
    L_0x00d4:
        r0 = r1;
        r4 = r0;
    L_0x00d6:
        r6 = r0;
        r7 = r4;
        goto L_0x0113;
    L_0x00d9:
        r0 = move-exception;
        r1 = new org.bouncycastle.est.ESTException;	 Catch:{ all -> 0x0174 }
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0174 }
        r4.<init>();	 Catch:{ all -> 0x0174 }
        r5 = "Decoding CACerts: ";	 Catch:{ all -> 0x0174 }
        r4.append(r5);	 Catch:{ all -> 0x0174 }
        r2 = r2.toString();	 Catch:{ all -> 0x0174 }
        r4.append(r2);	 Catch:{ all -> 0x0174 }
        r2 = " ";	 Catch:{ all -> 0x0174 }
        r4.append(r2);	 Catch:{ all -> 0x0174 }
        r2 = r0.getMessage();	 Catch:{ all -> 0x0174 }
        r4.append(r2);	 Catch:{ all -> 0x0174 }
        r2 = r4.toString();	 Catch:{ all -> 0x0174 }
        r4 = r3.getStatusCode();	 Catch:{ all -> 0x0174 }
        r5 = r3.getInputStream();	 Catch:{ all -> 0x0174 }
        r1.<init>(r2, r0, r4, r5);	 Catch:{ all -> 0x0174 }
        throw r1;	 Catch:{ all -> 0x0174 }
    L_0x0109:
        r0 = r3.getStatusCode();	 Catch:{ all -> 0x0174 }
        r4 = 204; // 0xcc float:2.86E-43 double:1.01E-321;	 Catch:{ all -> 0x0174 }
        if (r0 != r4) goto L_0x0153;	 Catch:{ all -> 0x0174 }
    L_0x0111:
        r6 = r1;	 Catch:{ all -> 0x0174 }
        r7 = r6;	 Catch:{ all -> 0x0174 }
    L_0x0113:
        r0 = new org.bouncycastle.est.CACertsResponse;	 Catch:{ all -> 0x0174 }
        r9 = r3.getSource();	 Catch:{ all -> 0x0174 }
        r4 = r12.clientProvider;	 Catch:{ all -> 0x0174 }
        r10 = r4.isTrusted();	 Catch:{ all -> 0x0174 }
        r5 = r0;	 Catch:{ all -> 0x0174 }
        r5.<init>(r6, r7, r8, r9, r10);	 Catch:{ all -> 0x0174 }
        if (r3 == 0) goto L_0x012b;
    L_0x0125:
        r3.close();	 Catch:{ Exception -> 0x0129 }
        goto L_0x012b;
    L_0x0129:
        r4 = move-exception;
        goto L_0x012c;
    L_0x012b:
        r4 = r1;
    L_0x012c:
        if (r4 == 0) goto L_0x0152;
    L_0x012e:
        r0 = r4 instanceof org.bouncycastle.est.ESTException;
        if (r0 == 0) goto L_0x0135;
    L_0x0132:
        r4 = (org.bouncycastle.est.ESTException) r4;
        throw r4;
    L_0x0135:
        r0 = new org.bouncycastle.est.ESTException;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r5.append(r11);
        r2 = r2.toString();
        r5.append(r2);
        r2 = r5.toString();
        r3 = r3.getStatusCode();
        r0.<init>(r2, r4, r3, r1);
        throw r0;
    L_0x0152:
        return r0;
    L_0x0153:
        r0 = new org.bouncycastle.est.ESTException;	 Catch:{ all -> 0x0174 }
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0174 }
        r4.<init>();	 Catch:{ all -> 0x0174 }
        r4.append(r11);	 Catch:{ all -> 0x0174 }
        r2 = r2.toString();	 Catch:{ all -> 0x0174 }
        r4.append(r2);	 Catch:{ all -> 0x0174 }
        r2 = r4.toString();	 Catch:{ all -> 0x0174 }
        r4 = r3.getStatusCode();	 Catch:{ all -> 0x0174 }
        r5 = r3.getInputStream();	 Catch:{ all -> 0x0174 }
        r0.<init>(r2, r1, r4, r5);	 Catch:{ all -> 0x0174 }
        throw r0;	 Catch:{ all -> 0x0174 }
    L_0x0174:
        r0 = move-exception;
        goto L_0x0178;
    L_0x0176:
        r0 = move-exception;
        r3 = r1;
    L_0x0178:
        r1 = r0 instanceof org.bouncycastle.est.ESTException;	 Catch:{ all -> 0x0189 }
        if (r1 == 0) goto L_0x017f;	 Catch:{ all -> 0x0189 }
    L_0x017c:
        r0 = (org.bouncycastle.est.ESTException) r0;	 Catch:{ all -> 0x0189 }
        throw r0;	 Catch:{ all -> 0x0189 }
    L_0x017f:
        r1 = new org.bouncycastle.est.ESTException;	 Catch:{ all -> 0x0189 }
        r2 = r0.getMessage();	 Catch:{ all -> 0x0189 }
        r1.<init>(r2, r0);	 Catch:{ all -> 0x0189 }
        throw r1;	 Catch:{ all -> 0x0189 }
    L_0x0189:
        r0 = move-exception;
        if (r3 == 0) goto L_0x018f;
    L_0x018c:
        r3.close();	 Catch:{ Exception -> 0x018f }
    L_0x018f:
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.ESTService.getCACerts():org.bouncycastle.est.CACertsResponse");
    }

    public org.bouncycastle.est.CSRRequestResponse getCSRAttributes() throws org.bouncycastle.est.ESTException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.bouncycastle.est.ESTService.getCSRAttributes():org.bouncycastle.est.CSRRequestResponse
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:317)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 5 more
*/
        /*
        r0 = this;
        r0 = r8.clientProvider;
        r0 = r0.isTrusted();
        if (r0 == 0) goto L_0x011a;
        r0 = 0;
        r1 = new java.net.URL;	 Catch:{ all -> 0x00fe }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00fe }
        r2.<init>();	 Catch:{ all -> 0x00fe }
        r3 = r8.server;	 Catch:{ all -> 0x00fe }
        r2.append(r3);	 Catch:{ all -> 0x00fe }
        r3 = "/csrattrs";	 Catch:{ all -> 0x00fe }
        r2.append(r3);	 Catch:{ all -> 0x00fe }
        r2 = r2.toString();	 Catch:{ all -> 0x00fe }
        r1.<init>(r2);	 Catch:{ all -> 0x00fe }
        r2 = r8.clientProvider;	 Catch:{ all -> 0x00fe }
        r2 = r2.makeClient();	 Catch:{ all -> 0x00fe }
        r3 = new org.bouncycastle.est.ESTRequestBuilder;	 Catch:{ all -> 0x00fe }
        r4 = "GET";	 Catch:{ all -> 0x00fe }
        r3.<init>(r4, r1);	 Catch:{ all -> 0x00fe }
        r3 = r3.withClient(r2);	 Catch:{ all -> 0x00fe }
        r3 = r3.build();	 Catch:{ all -> 0x00fe }
        r2 = r2.doRequest(r3);	 Catch:{ all -> 0x00fe }
        r4 = r2.getStatusCode();	 Catch:{ all -> 0x00fc }
        r5 = 200; // 0xc8 float:2.8E-43 double:9.9E-322;	 Catch:{ all -> 0x00fc }
        if (r4 == r5) goto L_0x0074;	 Catch:{ all -> 0x00fc }
        r1 = 204; // 0xcc float:2.86E-43 double:1.01E-321;	 Catch:{ all -> 0x00fc }
        if (r4 == r1) goto L_0x0072;	 Catch:{ all -> 0x00fc }
        r1 = 404; // 0x194 float:5.66E-43 double:1.996E-321;	 Catch:{ all -> 0x00fc }
        if (r4 != r1) goto L_0x004b;	 Catch:{ all -> 0x00fc }
        goto L_0x0072;	 Catch:{ all -> 0x00fc }
        r1 = new org.bouncycastle.est.ESTException;	 Catch:{ all -> 0x00fc }
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00fc }
        r4.<init>();	 Catch:{ all -> 0x00fc }
        r5 = "CSR Attribute request: ";	 Catch:{ all -> 0x00fc }
        r4.append(r5);	 Catch:{ all -> 0x00fc }
        r3 = r3.getURL();	 Catch:{ all -> 0x00fc }
        r3 = r3.toString();	 Catch:{ all -> 0x00fc }
        r4.append(r3);	 Catch:{ all -> 0x00fc }
        r3 = r4.toString();	 Catch:{ all -> 0x00fc }
        r4 = r2.getStatusCode();	 Catch:{ all -> 0x00fc }
        r5 = r2.getInputStream();	 Catch:{ all -> 0x00fc }
        r1.<init>(r3, r0, r4, r5);	 Catch:{ all -> 0x00fc }
        throw r1;	 Catch:{ all -> 0x00fc }
        r4 = r0;
        goto L_0x00a2;
        r3 = r2.getContentLength();	 Catch:{ all -> 0x00cc }
        if (r3 == 0) goto L_0x0072;	 Catch:{ all -> 0x00cc }
        r3 = r2.getContentLength();	 Catch:{ all -> 0x00cc }
        r3 = r3.longValue();	 Catch:{ all -> 0x00cc }
        r5 = 0;	 Catch:{ all -> 0x00cc }
        r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1));	 Catch:{ all -> 0x00cc }
        if (r7 <= 0) goto L_0x0072;	 Catch:{ all -> 0x00cc }
        r3 = new org.bouncycastle.asn1.ASN1InputStream;	 Catch:{ all -> 0x00cc }
        r4 = r2.getInputStream();	 Catch:{ all -> 0x00cc }
        r3.<init>(r4);	 Catch:{ all -> 0x00cc }
        r3 = r3.readObject();	 Catch:{ all -> 0x00cc }
        r3 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r3);	 Catch:{ all -> 0x00cc }
        r4 = new org.bouncycastle.est.CSRAttributesResponse;	 Catch:{ all -> 0x00cc }
        r3 = org.bouncycastle.asn1.est.CsrAttrs.getInstance(r3);	 Catch:{ all -> 0x00cc }
        r4.<init>(r3);	 Catch:{ all -> 0x00cc }
        if (r2 == 0) goto L_0x00aa;
        r2.close();	 Catch:{ Exception -> 0x00a8 }
        goto L_0x00aa;
    L_0x00a8:
        r1 = move-exception;
        goto L_0x00ab;
        r1 = r0;
        if (r1 == 0) goto L_0x00c2;
        r3 = r1 instanceof org.bouncycastle.est.ESTException;
        if (r3 == 0) goto L_0x00b4;
        r1 = (org.bouncycastle.est.ESTException) r1;
        throw r1;
        r3 = new org.bouncycastle.est.ESTException;
        r4 = r1.getMessage();
        r2 = r2.getStatusCode();
        r3.<init>(r4, r1, r2, r0);
        throw r3;
        r0 = new org.bouncycastle.est.CSRRequestResponse;
        r1 = r2.getSource();
        r0.<init>(r4, r1);
        return r0;
    L_0x00cc:
        r0 = move-exception;
        r3 = new org.bouncycastle.est.ESTException;	 Catch:{ all -> 0x00fc }
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00fc }
        r4.<init>();	 Catch:{ all -> 0x00fc }
        r5 = "Decoding CACerts: ";	 Catch:{ all -> 0x00fc }
        r4.append(r5);	 Catch:{ all -> 0x00fc }
        r1 = r1.toString();	 Catch:{ all -> 0x00fc }
        r4.append(r1);	 Catch:{ all -> 0x00fc }
        r1 = " ";	 Catch:{ all -> 0x00fc }
        r4.append(r1);	 Catch:{ all -> 0x00fc }
        r1 = r0.getMessage();	 Catch:{ all -> 0x00fc }
        r4.append(r1);	 Catch:{ all -> 0x00fc }
        r1 = r4.toString();	 Catch:{ all -> 0x00fc }
        r4 = r2.getStatusCode();	 Catch:{ all -> 0x00fc }
        r5 = r2.getInputStream();	 Catch:{ all -> 0x00fc }
        r3.<init>(r1, r0, r4, r5);	 Catch:{ all -> 0x00fc }
        throw r3;	 Catch:{ all -> 0x00fc }
    L_0x00fc:
        r0 = move-exception;
        goto L_0x0101;
    L_0x00fe:
        r1 = move-exception;
        r2 = r0;
        r0 = r1;
        r1 = r0 instanceof org.bouncycastle.est.ESTException;
        if (r1 == 0) goto L_0x0109;
        r0 = (org.bouncycastle.est.ESTException) r0;
        throw r0;
        r1 = new org.bouncycastle.est.ESTException;
        r3 = r0.getMessage();
        r1.<init>(r3, r0);
        throw r1;
    L_0x0113:
        r0 = move-exception;
        if (r2 == 0) goto L_0x0119;
        r2.close();
    L_0x0119:
        throw r0;
        r0 = new java.lang.IllegalStateException;
        r1 = "No trust anchors.";
        r0.<init>(r1);
        goto L_0x0123;
        throw r0;
        goto L_0x0122;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.ESTService.getCSRAttributes():org.bouncycastle.est.CSRRequestResponse");
    }

    protected org.bouncycastle.est.EnrollmentResponse handleEnrollResponse(org.bouncycastle.est.ESTResponse r9) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r4 = r9.getOriginalRequest();
        r0 = r9.getStatusCode();
        r1 = 0;
        r2 = 202; // 0xca float:2.83E-43 double:1.0E-321;
        if (r0 != r2) goto L_0x009d;
    L_0x000d:
        r0 = "Retry-After";
        r0 = r9.getHeader(r0);
        if (r0 == 0) goto L_0x007e;
    L_0x0015:
        r2 = java.lang.System.currentTimeMillis();	 Catch:{ NumberFormatException -> 0x0023 }
        r0 = java.lang.Long.parseLong(r0);	 Catch:{ NumberFormatException -> 0x0023 }
        r5 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r0 = r0 * r5;
        r2 = r2 + r0;
        goto L_0x003e;
    L_0x0023:
        r2 = new java.text.SimpleDateFormat;	 Catch:{ Exception -> 0x004a }
        r3 = "EEE, dd MMM yyyy HH:mm:ss z";	 Catch:{ Exception -> 0x004a }
        r5 = java.util.Locale.US;	 Catch:{ Exception -> 0x004a }
        r2.<init>(r3, r5);	 Catch:{ Exception -> 0x004a }
        r3 = "GMT";	 Catch:{ Exception -> 0x004a }
        r3 = java.util.TimeZone.getTimeZone(r3);	 Catch:{ Exception -> 0x004a }
        r2.setTimeZone(r3);	 Catch:{ Exception -> 0x004a }
        r0 = r2.parse(r0);	 Catch:{ Exception -> 0x004a }
        r0 = r0.getTime();	 Catch:{ Exception -> 0x004a }
        r2 = r0;
    L_0x003e:
        r6 = new org.bouncycastle.est.EnrollmentResponse;
        r1 = 0;
        r5 = r9.getSource();
        r0 = r6;
        r0.<init>(r1, r2, r4, r5);
        return r6;
    L_0x004a:
        r0 = move-exception;
        r2 = new org.bouncycastle.est.ESTException;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r5 = "Unable to parse Retry-After header:";
        r3.append(r5);
        r4 = r4.getURL();
        r4 = r4.toString();
        r3.append(r4);
        r4 = " ";
        r3.append(r4);
        r0 = r0.getMessage();
        r3.append(r0);
        r0 = r3.toString();
        r3 = r9.getStatusCode();
        r9 = r9.getInputStream();
        r2.<init>(r0, r1, r3, r9);
        throw r2;
    L_0x007e:
        r9 = new org.bouncycastle.est.ESTException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Got Status 202 but not Retry-After header from: ";
        r0.append(r1);
        r1 = r4.getURL();
        r1 = r1.toString();
        r0.append(r1);
        r0 = r0.toString();
        r9.<init>(r0);
        throw r9;
    L_0x009d:
        r0 = r9.getStatusCode();
        r2 = 200; // 0xc8 float:2.8E-43 double:9.9E-322;
        if (r0 != r2) goto L_0x00dc;
    L_0x00a5:
        r0 = new org.bouncycastle.asn1.ASN1InputStream;
        r1 = r9.getInputStream();
        r0.<init>(r1);
        r1 = new org.bouncycastle.cmc.SimplePKIResponse;	 Catch:{ CMCException -> 0x00cd }
        r0 = r0.readObject();	 Catch:{ CMCException -> 0x00cd }
        r0 = org.bouncycastle.asn1.cms.ContentInfo.getInstance(r0);	 Catch:{ CMCException -> 0x00cd }
        r1.<init>(r0);	 Catch:{ CMCException -> 0x00cd }
        r3 = r1.getCertificates();
        r0 = new org.bouncycastle.est.EnrollmentResponse;
        r4 = -1;
        r6 = 0;
        r7 = r9.getSource();
        r2 = r0;
        r2.<init>(r3, r4, r6, r7);
        return r0;
    L_0x00cd:
        r9 = move-exception;
        r0 = new org.bouncycastle.est.ESTException;
        r1 = r9.getMessage();
        r9 = r9.getCause();
        r0.<init>(r1, r9);
        throw r0;
    L_0x00dc:
        r0 = new org.bouncycastle.est.ESTException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Simple Enroll: ";
        r2.append(r3);
        r3 = r4.getURL();
        r3 = r3.toString();
        r2.append(r3);
        r2 = r2.toString();
        r3 = r9.getStatusCode();
        r9 = r9.getInputStream();
        r0.<init>(r2, r1, r3, r9);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.ESTService.handleEnrollResponse(org.bouncycastle.est.ESTResponse):org.bouncycastle.est.EnrollmentResponse");
    }

    public EnrollmentResponse simpleEnroll(EnrollmentResponse enrollmentResponse) throws Exception {
        if (this.clientProvider.isTrusted()) {
            ESTResponse eSTResponse = null;
            try {
                ESTClient makeClient = this.clientProvider.makeClient();
                eSTResponse = makeClient.doRequest(new ESTRequestBuilder(enrollmentResponse.getRequestToRetry()).withClient(makeClient).build());
                enrollmentResponse = handleEnrollResponse(eSTResponse);
                if (eSTResponse != null) {
                    eSTResponse.close();
                }
                return enrollmentResponse;
            } catch (Throwable th) {
                if (eSTResponse != null) {
                    eSTResponse.close();
                }
            }
        } else {
            throw new IllegalStateException("No trust anchors.");
        }
    }

    public EnrollmentResponse simpleEnroll(boolean z, PKCS10CertificationRequest pKCS10CertificationRequest, ESTAuth eSTAuth) throws IOException {
        if (this.clientProvider.isTrusted()) {
            ESTResponse eSTResponse = null;
            try {
                byte[] bytes = annotateRequest(pKCS10CertificationRequest.getEncoded()).getBytes();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.server);
                stringBuilder.append(z ? SIMPLE_REENROLL : SIMPLE_ENROLL);
                URL url = new URL(stringBuilder.toString());
                ESTClient makeClient = this.clientProvider.makeClient();
                ESTRequestBuilder withClient = new ESTRequestBuilder(HttpMethods.POST, url).withData(bytes).withClient(makeClient);
                withClient.addHeader("Content-Type", "application/pkcs10");
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("");
                stringBuilder2.append(bytes.length);
                withClient.addHeader("Content-Length", stringBuilder2.toString());
                withClient.addHeader("Content-Transfer-Encoding", "base64");
                if (eSTAuth != null) {
                    eSTAuth.applyAuth(withClient);
                }
                eSTResponse = makeClient.doRequest(withClient.build());
                EnrollmentResponse handleEnrollResponse = handleEnrollResponse(eSTResponse);
                if (eSTResponse != null) {
                    eSTResponse.close();
                }
                return handleEnrollResponse;
            } catch (Throwable th) {
                if (eSTResponse != null) {
                    eSTResponse.close();
                }
            }
        } else {
            throw new IllegalStateException("No trust anchors.");
        }
    }

    public EnrollmentResponse simpleEnrollPoP(boolean z, final PKCS10CertificationRequestBuilder pKCS10CertificationRequestBuilder, final ContentSigner contentSigner, ESTAuth eSTAuth) throws IOException {
        if (this.clientProvider.isTrusted()) {
            ESTResponse eSTResponse = null;
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.server);
                stringBuilder.append(z ? SIMPLE_REENROLL : SIMPLE_ENROLL);
                URL url = new URL(stringBuilder.toString());
                ESTClient makeClient = this.clientProvider.makeClient();
                ESTRequestBuilder withConnectionListener = new ESTRequestBuilder(HttpMethods.POST, url).withClient(makeClient).withConnectionListener(new ESTSourceConnectionListener() {
                    public ESTRequest onConnection(Source source, ESTRequest eSTRequest) throws IOException {
                        if (source instanceof TLSUniqueProvider) {
                            TLSUniqueProvider tLSUniqueProvider = (TLSUniqueProvider) source;
                            if (tLSUniqueProvider.isTLSUniqueAvailable()) {
                                PKCS10CertificationRequestBuilder pKCS10CertificationRequestBuilder = new PKCS10CertificationRequestBuilder(pKCS10CertificationRequestBuilder);
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                pKCS10CertificationRequestBuilder.setAttribute(PKCSObjectIdentifiers.pkcs_9_at_challengePassword, new DERPrintableString(Base64.toBase64String(tLSUniqueProvider.getTLSUnique())));
                                byteArrayOutputStream.write(ESTService.this.annotateRequest(pKCS10CertificationRequestBuilder.build(contentSigner).getEncoded()).getBytes());
                                byteArrayOutputStream.flush();
                                ESTRequestBuilder withData = new ESTRequestBuilder(eSTRequest).withData(byteArrayOutputStream.toByteArray());
                                withData.setHeader("Content-Type", "application/pkcs10");
                                withData.setHeader("Content-Transfer-Encoding", "base64");
                                withData.setHeader("Content-Length", Long.toString((long) byteArrayOutputStream.size()));
                                return withData.build();
                            }
                        }
                        throw new IOException("Source does not supply TLS unique.");
                    }
                });
                if (eSTAuth != null) {
                    eSTAuth.applyAuth(withConnectionListener);
                }
                eSTResponse = makeClient.doRequest(withConnectionListener.build());
                EnrollmentResponse handleEnrollResponse = handleEnrollResponse(eSTResponse);
                if (eSTResponse != null) {
                    eSTResponse.close();
                }
                return handleEnrollResponse;
            } catch (Throwable th) {
                if (eSTResponse != null) {
                    eSTResponse.close();
                }
            }
        } else {
            throw new IllegalStateException("No trust anchors.");
        }
    }
}
