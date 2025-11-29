package org.bouncycastle.est;

import com.slzhibo.library.ui.view.widget.matisse.internal.loader.AlbumLoader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.bouncycastle.operator.DefaultDigestAlgorithmIdentifierFinder;
import org.bouncycastle.operator.DigestAlgorithmIdentifierFinder;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Base64;
import org.bouncycastle.util.encoders.Hex;
import org.eclipse.jetty.http.HttpHeaders;

public class HttpAuth implements ESTAuth {
    private static final DigestAlgorithmIdentifierFinder digestAlgorithmIdentifierFinder = new DefaultDigestAlgorithmIdentifierFinder();
    private static final Set<String> validParts;
    private final DigestCalculatorProvider digestCalculatorProvider;
    private final SecureRandom nonceGenerator;
    private final char[] password;
    private final String realm;
    private final String username;

    static {
        Set hashSet = new HashSet();
        hashSet.add("realm");
        hashSet.add("nonce");
        hashSet.add("opaque");
        hashSet.add("algorithm");
        hashSet.add("qop");
        validParts = Collections.unmodifiableSet(hashSet);
    }

    public HttpAuth(String str, String str2, char[] cArr) {
        this(str, str2, cArr, null, null);
    }

    public HttpAuth(String str, String str2, char[] cArr, SecureRandom secureRandom, DigestCalculatorProvider digestCalculatorProvider) {
        this.realm = str;
        this.username = str2;
        this.password = cArr;
        this.nonceGenerator = secureRandom;
        this.digestCalculatorProvider = digestCalculatorProvider;
    }

    public HttpAuth(String str, char[] cArr) {
        this(null, str, cArr, null, null);
    }

    public HttpAuth(String str, char[] cArr, SecureRandom secureRandom, DigestCalculatorProvider digestCalculatorProvider) {
        this(null, str, cArr, secureRandom, digestCalculatorProvider);
    }

    private ESTResponse doDigestFunction(ESTResponse eSTResponse) throws IOException {
        HttpAuth httpAuth = this;
        ESTResponse eSTResponse2 = eSTResponse;
        String str = HttpHeaders.WWW_AUTHENTICATE;
        String str2 = "Digest";
        eSTResponse.close();
        ESTRequest originalRequest = eSTResponse.getOriginalRequest();
        try {
            eSTResponse2 = HttpUtil.splitCSL(str2, eSTResponse2.getHeader(str));
            try {
                String str3;
                Object next;
                StringBuilder stringBuilder;
                str = originalRequest.getURL().toURI().getPath();
                Iterator it = eSTResponse2.keySet().iterator();
                while (true) {
                    str3 = "'";
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                    if (!validParts.contains(next)) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Unrecognised entry in WWW-Authenticate header: '");
                        stringBuilder.append(next);
                        stringBuilder.append(str3);
                        throw new ESTException(stringBuilder.toString());
                    }
                }
                String method = originalRequest.getMethod();
                String str4 = "realm";
                String str5 = (String) eSTResponse2.get(str4);
                String str6 = "nonce";
                String str7 = (String) eSTResponse2.get(str6);
                String str8 = "opaque";
                String str9 = (String) eSTResponse2.get(str8);
                String str10 = "algorithm";
                String str11 = (String) eSTResponse2.get(str10);
                String str12 = "qop";
                String str13 = (String) eSTResponse2.get(str12);
                String str14 = str2;
                List arrayList = new ArrayList();
                String str15 = str8;
                str8 = httpAuth.realm;
                String str16 = str9;
                if (str8 != null) {
                    if (!str8.equals(str5)) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Supplied realm '");
                        stringBuilder.append(httpAuth.realm);
                        stringBuilder.append("' does not match server realm '");
                        stringBuilder.append(str5);
                        stringBuilder.append(str3);
                        throw new ESTException(stringBuilder.toString(), null, 401, null);
                    }
                }
                if (str11 == null) {
                    str11 = "MD5";
                }
                if (str11.length() != 0) {
                    str8 = Strings.toUpperCase(str11);
                    if (str13 == null) {
                        throw new ESTException("Qop is not defined in WWW-Authenticate header.");
                    } else if (str13.length() != 0) {
                        String str17;
                        String str18;
                        String[] split = Strings.toLowerCase(str13).split(",");
                        int i = 0;
                        while (true) {
                            str17 = str10;
                            str10 = "auth";
                            str18 = str12;
                            str12 = "auth-int";
                            if (i == split.length) {
                                break;
                            }
                            if (!split[i].equals(str10)) {
                                if (!split[i].equals(str12)) {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append("QoP value unknown: '");
                                    stringBuilder.append(i);
                                    stringBuilder.append(str3);
                                    throw new ESTException(stringBuilder.toString());
                                }
                            }
                            str10 = split[i].trim();
                            if (!arrayList.contains(str10)) {
                                arrayList.add(str10);
                            }
                            i++;
                            str10 = str17;
                            str12 = str18;
                        }
                        AlgorithmIdentifier lookupDigest = lookupDigest(str8);
                        if (lookupDigest == null || lookupDigest.getAlgorithm() == null) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("auth digest algorithm unknown: ");
                            stringBuilder.append(str8);
                            throw new IOException(stringBuilder.toString());
                        }
                        String str19;
                        ESTRequestBuilder withHijacker;
                        DigestCalculator digestCalculator = getDigestCalculator(str8, lookupDigest);
                        OutputStream outputStream = digestCalculator.getOutputStream();
                        str11 = makeNonce(10);
                        String str20 = str6;
                        update(outputStream, httpAuth.username);
                        str6 = ":";
                        update(outputStream, str6);
                        update(outputStream, str5);
                        update(outputStream, str6);
                        String str21 = str4;
                        update(outputStream, httpAuth.password);
                        outputStream.close();
                        byte[] digest = digestCalculator.getDigest();
                        if (str8.endsWith("-SESS")) {
                            digestCalculator = getDigestCalculator(str8, lookupDigest);
                            outputStream = digestCalculator.getOutputStream();
                            update(outputStream, Hex.toHexString(digest));
                            update(outputStream, str6);
                            update(outputStream, str7);
                            update(outputStream, str6);
                            update(outputStream, str11);
                            outputStream.close();
                            digest = digestCalculator.getDigest();
                        }
                        str4 = Hex.toHexString(digest);
                        digestCalculator = getDigestCalculator(str8, lookupDigest);
                        outputStream = digestCalculator.getOutputStream();
                        String str22 = str5;
                        if (((String) arrayList.get(0)).equals(str12)) {
                            DigestCalculator digestCalculator2 = getDigestCalculator(str8, lookupDigest);
                            str19 = str12;
                            OutputStream outputStream2 = digestCalculator2.getOutputStream();
                            originalRequest.writeData(outputStream2);
                            outputStream2.close();
                            byte[] digest2 = digestCalculator2.getDigest();
                            update(outputStream, method);
                            update(outputStream, str6);
                            update(outputStream, str);
                            update(outputStream, str6);
                            update(outputStream, Hex.toHexString(digest2));
                        } else {
                            str19 = str12;
                            if (((String) arrayList.get(0)).equals(str10)) {
                                update(outputStream, method);
                                update(outputStream, str6);
                                update(outputStream, str);
                            }
                        }
                        outputStream.close();
                        method = Hex.toHexString(digestCalculator.getDigest());
                        DigestCalculator digestCalculator3 = getDigestCalculator(str8, lookupDigest);
                        OutputStream outputStream3 = digestCalculator3.getOutputStream();
                        boolean contains = arrayList.contains("missing");
                        str9 = "00000001";
                        update(outputStream3, str4);
                        update(outputStream3, str6);
                        update(outputStream3, str7);
                        update(outputStream3, str6);
                        if (contains) {
                            update(outputStream3, method);
                            next = str19;
                        } else {
                            update(outputStream3, str9);
                            update(outputStream3, str6);
                            update(outputStream3, str11);
                            update(outputStream3, str6);
                            next = str19;
                            if (((String) arrayList.get(0)).equals(next)) {
                                update(outputStream3, (String) next);
                            } else {
                                update(outputStream3, str10);
                            }
                            update(outputStream3, str6);
                            update(outputStream3, method);
                        }
                        outputStream3.close();
                        str13 = Hex.toHexString(digestCalculator3.getDigest());
                        Map hashMap = new HashMap();
                        hashMap.put("username", httpAuth.username);
                        hashMap.put(str21, str22);
                        hashMap.put(str20, str7);
                        hashMap.put(AlbumLoader.COLUMN_URI, str);
                        hashMap.put("response", str13);
                        str3 = "nc";
                        if (((String) arrayList.get(0)).equals(next)) {
                            hashMap.put(str18, next);
                        } else {
                            str = str18;
                            if (((String) arrayList.get(0)).equals(str10)) {
                                hashMap.put(str, str10);
                            }
                            hashMap.put(str17, str8);
                            if (str16 == null || str16.length() == 0) {
                                hashMap.put(str15, makeNonce(20));
                            }
                            withHijacker = new ESTRequestBuilder(originalRequest).withHijacker(null);
                            withHijacker.setHeader("Authorization", HttpUtil.mergeCSL(str14, hashMap));
                            return originalRequest.getClient().doRequest(withHijacker.build());
                        }
                        hashMap.put(str3, str9);
                        hashMap.put("cnonce", str11);
                        hashMap.put(str17, str8);
                        hashMap.put(str15, makeNonce(20));
                        withHijacker = new ESTRequestBuilder(originalRequest).withHijacker(null);
                        withHijacker.setHeader("Authorization", HttpUtil.mergeCSL(str14, hashMap));
                        return originalRequest.getClient().doRequest(withHijacker.build());
                    } else {
                        throw new ESTException("QoP value is empty.");
                    }
                }
                throw new ESTException("WWW-Authenticate no algorithm defined.");
            } catch (Exception e) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("unable to process URL in request: ");
                stringBuilder2.append(e.getMessage());
                throw new IOException(stringBuilder2.toString());
            }
        } catch (Throwable th) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Parsing WWW-Authentication header: ");
            stringBuilder3.append(th.getMessage());
            ESTException eSTException = new ESTException(stringBuilder3.toString(), th, eSTResponse.getStatusCode(), new ByteArrayInputStream(eSTResponse2.getHeader(str).getBytes()));
        }
    }

    private DigestCalculator getDigestCalculator(String str, AlgorithmIdentifier algorithmIdentifier) throws IOException {
        try {
            str = this.digestCalculatorProvider.get(algorithmIdentifier);
            return str;
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cannot create digest calculator for ");
            stringBuilder.append(str);
            stringBuilder.append(": ");
            stringBuilder.append(e.getMessage());
            throw new IOException(stringBuilder.toString());
        }
    }

    private AlgorithmIdentifier lookupDigest(String str) {
        if (str.endsWith("-SESS")) {
            str = str.substring(0, str.length() - 5);
        }
        return str.equals("SHA-512-256") ? new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_256, DERNull.INSTANCE) : digestAlgorithmIdentifierFinder.find(str);
    }

    private String makeNonce(int i) {
        byte[] bArr = new byte[i];
        this.nonceGenerator.nextBytes(bArr);
        return Hex.toHexString(bArr);
    }

    private void update(OutputStream outputStream, String str) throws IOException {
        outputStream.write(Strings.toUTF8ByteArray(str));
    }

    private void update(OutputStream outputStream, char[] cArr) throws IOException {
        outputStream.write(Strings.toUTF8ByteArray(cArr));
    }

    public void applyAuth(ESTRequestBuilder eSTRequestBuilder) {
        eSTRequestBuilder.withHijacker(new ESTHijacker() {
            public ESTResponse hijack(ESTRequest eSTRequest, Source source) throws IOException {
                ESTResponse eSTResponse = new ESTResponse(eSTRequest, source);
                if (eSTResponse.getStatusCode() != 401) {
                    return eSTResponse;
                }
                String str = HttpHeaders.WWW_AUTHENTICATE;
                String header = eSTResponse.getHeader(str);
                if (header != null) {
                    ESTResponse access$000;
                    header = Strings.toLowerCase(header);
                    if (header.startsWith(CMSAttributeTableGenerator.DIGEST)) {
                        access$000 = HttpAuth.this.doDigestFunction(eSTResponse);
                    } else if (header.startsWith("basic")) {
                        StringBuilder stringBuilder;
                        eSTResponse.close();
                        Map splitCSL = HttpUtil.splitCSL("Basic", eSTResponse.getHeader(str));
                        if (HttpAuth.this.realm != null) {
                            String str2 = "realm";
                            if (!HttpAuth.this.realm.equals(splitCSL.get(str2))) {
                                r8 = new StringBuilder();
                                r8.append("Supplied realm '");
                                r8.append(HttpAuth.this.realm);
                                r8.append("' does not match server realm '");
                                r8.append((String) splitCSL.get(str2));
                                r8.append("'");
                                throw new ESTException(r8.toString(), null, 401, null);
                            }
                        }
                        ESTRequestBuilder withHijacker = new ESTRequestBuilder(eSTRequest).withHijacker(null);
                        if (HttpAuth.this.realm != null && HttpAuth.this.realm.length() > 0) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Basic realm=\"");
                            stringBuilder.append(HttpAuth.this.realm);
                            stringBuilder.append("\"");
                            withHijacker.setHeader(str, stringBuilder.toString());
                        }
                        if (HttpAuth.this.username.contains(":")) {
                            throw new IllegalArgumentException("User must not contain a ':'");
                        }
                        char[] cArr = new char[((HttpAuth.this.username.length() + 1) + HttpAuth.this.password.length)];
                        System.arraycopy(HttpAuth.this.username.toCharArray(), 0, cArr, 0, HttpAuth.this.username.length());
                        cArr[HttpAuth.this.username.length()] = ':';
                        System.arraycopy(HttpAuth.this.password, 0, cArr, HttpAuth.this.username.length() + 1, HttpAuth.this.password.length);
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Basic ");
                        stringBuilder.append(Base64.toBase64String(Strings.toByteArray(cArr)));
                        withHijacker.setHeader("Authorization", stringBuilder.toString());
                        access$000 = eSTRequest.getClient().doRequest(withHijacker.build());
                        Arrays.fill(cArr, '\u0000');
                    } else {
                        r8 = new StringBuilder();
                        r8.append("Unknown auth mode: ");
                        r8.append(header);
                        throw new ESTException(r8.toString());
                    }
                    return access$000;
                }
                throw new ESTException("Status of 401 but no WWW-Authenticate header");
            }
        });
    }
}
