package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchProviderException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;

public class PKIXCertPath extends CertPath {
    static final List certPathEncodings;
    private List certificates;
    private final JcaJceHelper helper = new BCJcaJceHelper();

    static {
        List arrayList = new ArrayList();
        arrayList.add("PkiPath");
        arrayList.add("PEM");
        arrayList.add("PKCS7");
        certPathEncodings = Collections.unmodifiableList(arrayList);
    }

    PKIXCertPath(InputStream inputStream, String str) throws CertificateException {
        StringBuilder stringBuilder;
        String str2 = "X.509";
        super(str2);
        try {
            if (!str.equalsIgnoreCase("PkiPath")) {
                if (!str.equalsIgnoreCase("PKCS7")) {
                    if (!str.equalsIgnoreCase("PEM")) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("unsupported encoding: ");
                        stringBuilder.append(str);
                        throw new CertificateException(stringBuilder.toString());
                    }
                }
                InputStream bufferedInputStream = new BufferedInputStream(inputStream);
                this.certificates = new ArrayList();
                CertificateFactory createCertificateFactory = this.helper.createCertificateFactory(str2);
                while (true) {
                    Certificate generateCertificate = createCertificateFactory.generateCertificate(bufferedInputStream);
                    if (generateCertificate == null) {
                        break;
                    }
                    this.certificates.add(generateCertificate);
                }
            } else {
                ASN1Primitive readObject = new ASN1InputStream(inputStream).readObject();
                if (readObject instanceof ASN1Sequence) {
                    Enumeration objects = ((ASN1Sequence) readObject).getObjects();
                    this.certificates = new ArrayList();
                    CertificateFactory createCertificateFactory2 = this.helper.createCertificateFactory(str2);
                    while (objects.hasMoreElements()) {
                        this.certificates.add(0, createCertificateFactory2.generateCertificate(new ByteArrayInputStream(((ASN1Encodable) objects.nextElement()).toASN1Primitive().getEncoded(ASN1Encoding.DER))));
                    }
                } else {
                    throw new CertificateException("input stream does not contain a ASN1 SEQUENCE while reading PkiPath encoded data to load CertPath");
                }
            }
            this.certificates = sortCerts(this.certificates);
        } catch (IOException e) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("IOException throw while decoding CertPath:\n");
            stringBuilder.append(e.toString());
            throw new CertificateException(stringBuilder.toString());
        } catch (NoSuchProviderException e2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("BouncyCastle provider not found while trying to get a CertificateFactory:\n");
            stringBuilder.append(e2.toString());
            throw new CertificateException(stringBuilder.toString());
        }
    }

    PKIXCertPath(List list) {
        super("X.509");
        this.certificates = sortCerts(new ArrayList(list));
    }

    private List sortCerts(List list) {
        if (list.size() < 2) {
            return list;
        }
        Object obj;
        X500Principal issuerX500Principal = ((X509Certificate) list.get(0)).getIssuerX500Principal();
        for (int i = 1; i != list.size(); i++) {
            if (!issuerX500Principal.equals(((X509Certificate) list.get(i)).getSubjectX500Principal())) {
                obj = null;
                break;
            }
            issuerX500Principal = ((X509Certificate) list.get(i)).getIssuerX500Principal();
        }
        obj = 1;
        if (obj != null) {
            return list;
        }
        List arrayList = new ArrayList(list.size());
        List arrayList2 = new ArrayList(list);
        for (int i2 = 0; i2 < list.size(); i2++) {
            Object obj2;
            X509Certificate x509Certificate = (X509Certificate) list.get(i2);
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            for (int i3 = 0; i3 != list.size(); i3++) {
                if (((X509Certificate) list.get(i3)).getIssuerX500Principal().equals(subjectX500Principal)) {
                    obj2 = 1;
                    break;
                }
            }
            obj2 = null;
            if (obj2 == null) {
                arrayList.add(x509Certificate);
                list.remove(i2);
            }
        }
        if (arrayList.size() > 1) {
            return arrayList2;
        }
        for (int i4 = 0; i4 != arrayList.size(); i4++) {
            X500Principal issuerX500Principal2 = ((X509Certificate) arrayList.get(i4)).getIssuerX500Principal();
            for (int i5 = 0; i5 < list.size(); i5++) {
                X509Certificate x509Certificate2 = (X509Certificate) list.get(i5);
                if (issuerX500Principal2.equals(x509Certificate2.getSubjectX500Principal())) {
                    arrayList.add(x509Certificate2);
                    list.remove(i5);
                    break;
                }
            }
        }
        return list.size() > 0 ? arrayList2 : arrayList;
    }

    private ASN1Primitive toASN1Object(X509Certificate x509Certificate) throws CertificateEncodingException {
        try {
            return new ASN1InputStream(x509Certificate.getEncoded()).readObject();
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Exception while encoding certificate: ");
            stringBuilder.append(e.toString());
            throw new CertificateEncodingException(stringBuilder.toString());
        }
    }

    private byte[] toDEREncoded(ASN1Encodable aSN1Encodable) throws CertificateEncodingException {
        try {
            return aSN1Encodable.toASN1Primitive().getEncoded(ASN1Encoding.DER);
        } catch (IOException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Exception thrown: ");
            stringBuilder.append(e);
            throw new CertificateEncodingException(stringBuilder.toString());
        }
    }

    public List getCertificates() {
        return Collections.unmodifiableList(new ArrayList(this.certificates));
    }

    public byte[] getEncoded() throws CertificateEncodingException {
        Iterator encodings = getEncodings();
        if (encodings.hasNext()) {
            Object next = encodings.next();
            if (next instanceof String) {
                return getEncoded((String) next);
            }
        }
        return null;
    }

    public byte[] getEncoded(java.lang.String r10) throws java.security.cert.CertificateEncodingException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = "PkiPath";
        r0 = r10.equalsIgnoreCase(r0);
        if (r0 == 0) goto L_0x0035;
    L_0x0008:
        r10 = new org.bouncycastle.asn1.ASN1EncodableVector;
        r10.<init>();
        r0 = r9.certificates;
        r1 = r0.size();
        r0 = r0.listIterator(r1);
    L_0x0017:
        r1 = r0.hasPrevious();
        if (r1 == 0) goto L_0x002b;
    L_0x001d:
        r1 = r0.previous();
        r1 = (java.security.cert.X509Certificate) r1;
        r1 = r9.toASN1Object(r1);
        r10.add(r1);
        goto L_0x0017;
    L_0x002b:
        r0 = new org.bouncycastle.asn1.DERSequence;
        r0.<init>(r10);
        r10 = r9.toDEREncoded(r0);
        return r10;
    L_0x0035:
        r0 = "PKCS7";
        r0 = r10.equalsIgnoreCase(r0);
        r1 = 0;
        if (r0 == 0) goto L_0x008e;
    L_0x003e:
        r5 = new org.bouncycastle.asn1.pkcs.ContentInfo;
        r10 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.data;
        r0 = 0;
        r5.<init>(r10, r0);
        r10 = new org.bouncycastle.asn1.ASN1EncodableVector;
        r10.<init>();
    L_0x004b:
        r0 = r9.certificates;
        r0 = r0.size();
        if (r1 == r0) goto L_0x0065;
    L_0x0053:
        r0 = r9.certificates;
        r0 = r0.get(r1);
        r0 = (java.security.cert.X509Certificate) r0;
        r0 = r9.toASN1Object(r0);
        r10.add(r0);
        r1 = r1 + 1;
        goto L_0x004b;
    L_0x0065:
        r0 = new org.bouncycastle.asn1.pkcs.SignedData;
        r3 = new org.bouncycastle.asn1.ASN1Integer;
        r1 = 1;
        r3.<init>(r1);
        r4 = new org.bouncycastle.asn1.DERSet;
        r4.<init>();
        r6 = new org.bouncycastle.asn1.DERSet;
        r6.<init>(r10);
        r7 = 0;
        r8 = new org.bouncycastle.asn1.DERSet;
        r8.<init>();
        r2 = r0;
        r2.<init>(r3, r4, r5, r6, r7, r8);
        r10 = new org.bouncycastle.asn1.pkcs.ContentInfo;
        r1 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.signedData;
        r10.<init>(r1, r0);
        r10 = r9.toDEREncoded(r10);
        return r10;
    L_0x008e:
        r0 = "PEM";
        r0 = r10.equalsIgnoreCase(r0);
        if (r0 == 0) goto L_0x00d6;
    L_0x0096:
        r10 = new java.io.ByteArrayOutputStream;
        r10.<init>();
        r0 = new org.bouncycastle.util.io.pem.PemWriter;
        r2 = new java.io.OutputStreamWriter;
        r2.<init>(r10);
        r0.<init>(r2);
    L_0x00a5:
        r2 = r9.certificates;	 Catch:{ Exception -> 0x00ce }
        r2 = r2.size();	 Catch:{ Exception -> 0x00ce }
        if (r1 == r2) goto L_0x00c6;	 Catch:{ Exception -> 0x00ce }
    L_0x00ad:
        r2 = new org.bouncycastle.util.io.pem.PemObject;	 Catch:{ Exception -> 0x00ce }
        r3 = "CERTIFICATE";	 Catch:{ Exception -> 0x00ce }
        r4 = r9.certificates;	 Catch:{ Exception -> 0x00ce }
        r4 = r4.get(r1);	 Catch:{ Exception -> 0x00ce }
        r4 = (java.security.cert.X509Certificate) r4;	 Catch:{ Exception -> 0x00ce }
        r4 = r4.getEncoded();	 Catch:{ Exception -> 0x00ce }
        r2.<init>(r3, r4);	 Catch:{ Exception -> 0x00ce }
        r0.writeObject(r2);	 Catch:{ Exception -> 0x00ce }
        r1 = r1 + 1;	 Catch:{ Exception -> 0x00ce }
        goto L_0x00a5;	 Catch:{ Exception -> 0x00ce }
    L_0x00c6:
        r0.close();	 Catch:{ Exception -> 0x00ce }
        r10 = r10.toByteArray();
        return r10;
    L_0x00ce:
        r10 = new java.security.cert.CertificateEncodingException;
        r0 = "can't encode certificate for PEM encoded path";
        r10.<init>(r0);
        throw r10;
    L_0x00d6:
        r0 = new java.security.cert.CertificateEncodingException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "unsupported encoding: ";
        r1.append(r2);
        r1.append(r10);
        r10 = r1.toString();
        r0.<init>(r10);
        goto L_0x00ee;
    L_0x00ed:
        throw r0;
    L_0x00ee:
        goto L_0x00ed;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.PKIXCertPath.getEncoded(java.lang.String):byte[]");
    }

    public Iterator getEncodings() {
        return certPathEncodings.iterator();
    }
}
