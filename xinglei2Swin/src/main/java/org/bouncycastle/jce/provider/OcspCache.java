package org.bouncycastle.jce.provider;

import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.bouncycastle.asn1.ocsp.CertID;
import org.bouncycastle.asn1.ocsp.OCSPResponse;

class OcspCache {
    private static final int DEFAULT_MAX_RESPONSE_SIZE = 32768;
    private static final int DEFAULT_TIMEOUT = 15000;
    private static Map<URI, WeakReference<Map<CertID, OCSPResponse>>> cache = Collections.synchronizedMap(new WeakHashMap());

    OcspCache() {
    }

    static org.bouncycastle.asn1.ocsp.OCSPResponse getOcspResponse(org.bouncycastle.asn1.ocsp.CertID r16, org.bouncycastle.jcajce.PKIXCertRevocationCheckerParameters r17, java.net.URI r18, java.security.cert.X509Certificate r19, java.util.List<java.security.cert.Extension> r20, org.bouncycastle.jcajce.util.JcaJceHelper r21) throws java.security.cert.CertPathValidatorException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r16;
        r1 = r18;
        r2 = "configuration error: ";
        r3 = cache;
        r3 = r3.get(r1);
        r3 = (java.lang.ref.WeakReference) r3;
        r4 = 0;
        if (r3 == 0) goto L_0x0018;
    L_0x0011:
        r3 = r3.get();
        r3 = (java.util.Map) r3;
        goto L_0x0019;
    L_0x0018:
        r3 = r4;
    L_0x0019:
        r5 = 0;
        if (r3 == 0) goto L_0x0080;
    L_0x001c:
        r6 = r3.get(r0);
        r6 = (org.bouncycastle.asn1.ocsp.OCSPResponse) r6;
        if (r6 == 0) goto L_0x0080;
    L_0x0024:
        r7 = r6.getResponseBytes();
        r7 = r7.getResponse();
        r7 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r7);
        r7 = r7.getOctets();
        r7 = org.bouncycastle.asn1.ocsp.BasicOCSPResponse.getInstance(r7);
        r7 = r7.getTbsResponseData();
        r7 = org.bouncycastle.asn1.ocsp.ResponseData.getInstance(r7);
        r7 = r7.getResponses();
        r8 = r6;
        r6 = 0;
    L_0x0046:
        r9 = r7.size();
        if (r6 == r9) goto L_0x007d;
    L_0x004c:
        r9 = r7.getObjectAt(r6);
        r9 = org.bouncycastle.asn1.ocsp.SingleResponse.getInstance(r9);
        r10 = r9.getCertID();
        r10 = r0.equals(r10);
        if (r10 == 0) goto L_0x007a;
    L_0x005e:
        r9 = r9.getNextUpdate();
        if (r9 == 0) goto L_0x007a;
    L_0x0064:
        r10 = r17.getValidDate();	 Catch:{ ParseException -> 0x0076 }
        r9 = r9.getDate();	 Catch:{ ParseException -> 0x0076 }
        r9 = r10.after(r9);	 Catch:{ ParseException -> 0x0076 }
        if (r9 == 0) goto L_0x007a;	 Catch:{ ParseException -> 0x0076 }
    L_0x0072:
        r3.remove(r0);	 Catch:{ ParseException -> 0x0076 }
        goto L_0x0079;
    L_0x0076:
        r3.remove(r0);
    L_0x0079:
        r8 = r4;
    L_0x007a:
        r6 = r6 + 1;
        goto L_0x0046;
    L_0x007d:
        if (r8 == 0) goto L_0x0080;
    L_0x007f:
        return r8;
    L_0x0080:
        r3 = r18.toURL();	 Catch:{ MalformedURLException -> 0x01f8 }
        r6 = new org.bouncycastle.asn1.ASN1EncodableVector;
        r6.<init>();
        r7 = new org.bouncycastle.asn1.ocsp.Request;
        r7.<init>(r0, r4);
        r6.add(r7);
        r7 = new org.bouncycastle.asn1.ASN1EncodableVector;
        r7.<init>();
        r9 = r4;
        r8 = 0;
    L_0x0098:
        r10 = r20.size();
        if (r8 == r10) goto L_0x00d3;
    L_0x009e:
        r10 = r20;
        r11 = r10.get(r8);
        r11 = (java.security.cert.Extension) r11;
        r12 = r11.getValue();
        r13 = org.bouncycastle.asn1.ocsp.OCSPObjectIdentifiers.id_pkix_ocsp_nonce;
        r13 = r13.getId();
        r14 = r11.getId();
        r13 = r13.equals(r14);
        if (r13 == 0) goto L_0x00bb;
    L_0x00ba:
        r9 = r12;
    L_0x00bb:
        r13 = new org.bouncycastle.asn1.x509.Extension;
        r14 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r15 = r11.getId();
        r14.<init>(r15);
        r11 = r11.isCritical();
        r13.<init>(r14, r11, r12);
        r7.add(r13);
        r8 = r8 + 1;
        goto L_0x0098;
    L_0x00d3:
        r8 = new org.bouncycastle.asn1.ocsp.TBSRequest;
        r10 = new org.bouncycastle.asn1.DERSequence;
        r10.<init>(r6);
        r6 = new org.bouncycastle.asn1.DERSequence;
        r6.<init>(r7);
        r6 = org.bouncycastle.asn1.x509.Extensions.getInstance(r6);
        r8.<init>(r4, r10, r6);
        r6 = new org.bouncycastle.asn1.ocsp.OCSPRequest;	 Catch:{ IOException -> 0x01d4 }
        r6.<init>(r8, r4);	 Catch:{ IOException -> 0x01d4 }
        r6 = r6.getEncoded();	 Catch:{ IOException -> 0x01d4 }
        r3 = r3.openConnection();	 Catch:{ IOException -> 0x01d4 }
        r3 = (java.net.HttpURLConnection) r3;	 Catch:{ IOException -> 0x01d4 }
        r7 = 15000; // 0x3a98 float:2.102E-41 double:7.411E-320;	 Catch:{ IOException -> 0x01d4 }
        r3.setConnectTimeout(r7);	 Catch:{ IOException -> 0x01d4 }
        r3.setReadTimeout(r7);	 Catch:{ IOException -> 0x01d4 }
        r7 = 1;	 Catch:{ IOException -> 0x01d4 }
        r3.setDoOutput(r7);	 Catch:{ IOException -> 0x01d4 }
        r3.setDoInput(r7);	 Catch:{ IOException -> 0x01d4 }
        r7 = "POST";	 Catch:{ IOException -> 0x01d4 }
        r3.setRequestMethod(r7);	 Catch:{ IOException -> 0x01d4 }
        r7 = "Content-type";	 Catch:{ IOException -> 0x01d4 }
        r8 = "application/ocsp-request";	 Catch:{ IOException -> 0x01d4 }
        r3.setRequestProperty(r7, r8);	 Catch:{ IOException -> 0x01d4 }
        r7 = "Content-length";	 Catch:{ IOException -> 0x01d4 }
        r8 = r6.length;	 Catch:{ IOException -> 0x01d4 }
        r8 = java.lang.String.valueOf(r8);	 Catch:{ IOException -> 0x01d4 }
        r3.setRequestProperty(r7, r8);	 Catch:{ IOException -> 0x01d4 }
        r7 = r3.getOutputStream();	 Catch:{ IOException -> 0x01d4 }
        r7.write(r6);	 Catch:{ IOException -> 0x01d4 }
        r7.flush();	 Catch:{ IOException -> 0x01d4 }
        r6 = r3.getInputStream();	 Catch:{ IOException -> 0x01d4 }
        r3 = r3.getContentLength();	 Catch:{ IOException -> 0x01d4 }
        if (r3 >= 0) goto L_0x0131;	 Catch:{ IOException -> 0x01d4 }
    L_0x012e:
        r3 = 32768; // 0x8000 float:4.5918E-41 double:1.61895E-319;	 Catch:{ IOException -> 0x01d4 }
    L_0x0131:
        r3 = org.bouncycastle.util.io.Streams.readAllLimited(r6, r3);	 Catch:{ IOException -> 0x01d4 }
        r3 = org.bouncycastle.asn1.ocsp.OCSPResponse.getInstance(r3);	 Catch:{ IOException -> 0x01d4 }
        r6 = r3.getResponseStatus();	 Catch:{ IOException -> 0x01d4 }
        r6 = r6.getIntValue();	 Catch:{ IOException -> 0x01d4 }
        if (r6 != 0) goto L_0x01a9;	 Catch:{ IOException -> 0x01d4 }
    L_0x0143:
        r6 = r3.getResponseBytes();	 Catch:{ IOException -> 0x01d4 }
        r6 = org.bouncycastle.asn1.ocsp.ResponseBytes.getInstance(r6);	 Catch:{ IOException -> 0x01d4 }
        r7 = r6.getResponseType();	 Catch:{ IOException -> 0x01d4 }
        r8 = org.bouncycastle.asn1.ocsp.OCSPObjectIdentifiers.id_pkix_ocsp_basic;	 Catch:{ IOException -> 0x01d4 }
        r7 = r7.equals(r8);	 Catch:{ IOException -> 0x01d4 }
        if (r7 == 0) goto L_0x016e;	 Catch:{ IOException -> 0x01d4 }
    L_0x0157:
        r5 = r6.getResponse();	 Catch:{ IOException -> 0x01d4 }
        r5 = r5.getOctets();	 Catch:{ IOException -> 0x01d4 }
        r5 = org.bouncycastle.asn1.ocsp.BasicOCSPResponse.getInstance(r5);	 Catch:{ IOException -> 0x01d4 }
        r6 = r17;
        r7 = r19;
        r8 = r21;
        r5 = org.bouncycastle.jce.provider.ProvOcspRevocationChecker.validatedOcspResponse(r5, r6, r9, r7, r8);	 Catch:{ IOException -> 0x01d2 }
        goto L_0x0170;	 Catch:{ IOException -> 0x01d2 }
    L_0x016e:
        r6 = r17;	 Catch:{ IOException -> 0x01d2 }
    L_0x0170:
        if (r5 == 0) goto L_0x0199;	 Catch:{ IOException -> 0x01d2 }
    L_0x0172:
        r4 = cache;	 Catch:{ IOException -> 0x01d2 }
        r4 = r4.get(r1);	 Catch:{ IOException -> 0x01d2 }
        r4 = (java.lang.ref.WeakReference) r4;	 Catch:{ IOException -> 0x01d2 }
        if (r4 == 0) goto L_0x0186;	 Catch:{ IOException -> 0x01d2 }
    L_0x017c:
        r1 = r4.get();	 Catch:{ IOException -> 0x01d2 }
        r1 = (java.util.Map) r1;	 Catch:{ IOException -> 0x01d2 }
        r1.put(r0, r3);	 Catch:{ IOException -> 0x01d2 }
        goto L_0x0198;	 Catch:{ IOException -> 0x01d2 }
    L_0x0186:
        r4 = new java.util.HashMap;	 Catch:{ IOException -> 0x01d2 }
        r4.<init>();	 Catch:{ IOException -> 0x01d2 }
        r4.put(r0, r3);	 Catch:{ IOException -> 0x01d2 }
        r0 = cache;	 Catch:{ IOException -> 0x01d2 }
        r5 = new java.lang.ref.WeakReference;	 Catch:{ IOException -> 0x01d2 }
        r5.<init>(r4);	 Catch:{ IOException -> 0x01d2 }
        r0.put(r1, r5);	 Catch:{ IOException -> 0x01d2 }
    L_0x0198:
        return r3;	 Catch:{ IOException -> 0x01d2 }
    L_0x0199:
        r0 = new java.security.cert.CertPathValidatorException;	 Catch:{ IOException -> 0x01d2 }
        r1 = "OCSP response failed to validate";	 Catch:{ IOException -> 0x01d2 }
        r3 = r17.getCertPath();	 Catch:{ IOException -> 0x01d2 }
        r5 = r17.getIndex();	 Catch:{ IOException -> 0x01d2 }
        r0.<init>(r1, r4, r3, r5);	 Catch:{ IOException -> 0x01d2 }
        throw r0;	 Catch:{ IOException -> 0x01d2 }
    L_0x01a9:
        r6 = r17;	 Catch:{ IOException -> 0x01d2 }
        r0 = new java.security.cert.CertPathValidatorException;	 Catch:{ IOException -> 0x01d2 }
        r1 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x01d2 }
        r1.<init>();	 Catch:{ IOException -> 0x01d2 }
        r5 = "OCSP responder failed: ";	 Catch:{ IOException -> 0x01d2 }
        r1.append(r5);	 Catch:{ IOException -> 0x01d2 }
        r3 = r3.getResponseStatus();	 Catch:{ IOException -> 0x01d2 }
        r3 = r3.getValue();	 Catch:{ IOException -> 0x01d2 }
        r1.append(r3);	 Catch:{ IOException -> 0x01d2 }
        r1 = r1.toString();	 Catch:{ IOException -> 0x01d2 }
        r3 = r17.getCertPath();	 Catch:{ IOException -> 0x01d2 }
        r5 = r17.getIndex();	 Catch:{ IOException -> 0x01d2 }
        r0.<init>(r1, r4, r3, r5);	 Catch:{ IOException -> 0x01d2 }
        throw r0;	 Catch:{ IOException -> 0x01d2 }
    L_0x01d2:
        r0 = move-exception;
        goto L_0x01d7;
    L_0x01d4:
        r0 = move-exception;
        r6 = r17;
    L_0x01d7:
        r1 = new java.security.cert.CertPathValidatorException;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r2);
        r2 = r0.getMessage();
        r3.append(r2);
        r2 = r3.toString();
        r3 = r17.getCertPath();
        r4 = r17.getIndex();
        r1.<init>(r2, r0, r3, r4);
        throw r1;
    L_0x01f8:
        r0 = move-exception;
        r6 = r17;
        r1 = r0;
        r0 = new java.security.cert.CertPathValidatorException;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r2);
        r2 = r1.getMessage();
        r3.append(r2);
        r2 = r3.toString();
        r3 = r17.getCertPath();
        r4 = r17.getIndex();
        r0.<init>(r2, r1, r3, r4);
        goto L_0x021e;
    L_0x021d:
        throw r0;
    L_0x021e:
        goto L_0x021d;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.OcspCache.getOcspResponse(org.bouncycastle.asn1.ocsp.CertID, org.bouncycastle.jcajce.PKIXCertRevocationCheckerParameters, java.net.URI, java.security.cert.X509Certificate, java.util.List, org.bouncycastle.jcajce.util.JcaJceHelper):org.bouncycastle.asn1.ocsp.OCSPResponse");
    }
}
