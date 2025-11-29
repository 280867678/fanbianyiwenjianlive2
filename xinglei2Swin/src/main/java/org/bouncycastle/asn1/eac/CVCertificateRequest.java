package org.bouncycastle.asn1.eac;

import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1ApplicationSpecific;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.util.Arrays;

public class CVCertificateRequest extends ASN1Object {
    private static final int bodyValid = 1;
    private static final int signValid = 2;
    private CertificateBody certificateBody;
    private byte[] innerSignature = null;
    private final ASN1ApplicationSpecific original;
    private byte[] outerSignature = null;

    private CVCertificateRequest(ASN1ApplicationSpecific aSN1ApplicationSpecific) throws IOException {
        this.original = aSN1ApplicationSpecific;
        if (aSN1ApplicationSpecific.isConstructed() && aSN1ApplicationSpecific.getApplicationTag() == 7) {
            ASN1Sequence instance = ASN1Sequence.getInstance(aSN1ApplicationSpecific.getObject(16));
            initCertBody(ASN1ApplicationSpecific.getInstance(instance.getObjectAt(0)));
            this.outerSignature = ASN1ApplicationSpecific.getInstance(instance.getObjectAt(instance.size() - 1)).getContents();
            return;
        }
        initCertBody(aSN1ApplicationSpecific);
    }

    public static CVCertificateRequest getInstance(Object obj) {
        if (obj instanceof CVCertificateRequest) {
            return (CVCertificateRequest) obj;
        }
        if (obj == null) {
            return null;
        }
        try {
            return new CVCertificateRequest(ASN1ApplicationSpecific.getInstance(obj));
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unable to parse data: ");
            stringBuilder.append(e.getMessage());
            throw new ASN1ParsingException(stringBuilder.toString(), e);
        }
    }

    private void initCertBody(ASN1ApplicationSpecific aSN1ApplicationSpecific) throws IOException {
        if (aSN1ApplicationSpecific.getApplicationTag() == 33) {
            int i = 0;
            Enumeration objects = ASN1Sequence.getInstance(aSN1ApplicationSpecific.getObject(16)).getObjects();
            while (objects.hasMoreElements()) {
                ASN1ApplicationSpecific instance = ASN1ApplicationSpecific.getInstance(objects.nextElement());
                int applicationTag = instance.getApplicationTag();
                if (applicationTag == 55) {
                    this.innerSignature = instance.getContents();
                    i |= 2;
                } else if (applicationTag == 78) {
                    this.certificateBody = CertificateBody.getInstance(instance);
                    i |= 1;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid tag, not an CV Certificate Request element:");
                    stringBuilder.append(instance.getApplicationTag());
                    throw new IOException(stringBuilder.toString());
                }
            }
            if ((i & 3) == 0) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Invalid CARDHOLDER_CERTIFICATE in request:");
                stringBuilder2.append(aSN1ApplicationSpecific.getApplicationTag());
                throw new IOException(stringBuilder2.toString());
            }
            return;
        }
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("not a CARDHOLDER_CERTIFICATE in request:");
        stringBuilder2.append(aSN1ApplicationSpecific.getApplicationTag());
        throw new IOException(stringBuilder2.toString());
    }

    public CertificateBody getCertificateBody() {
        return this.certificateBody;
    }

    public byte[] getInnerSignature() {
        return Arrays.clone(this.innerSignature);
    }

    public byte[] getOuterSignature() {
        return Arrays.clone(this.outerSignature);
    }

    public PublicKeyDataObject getPublicKey() {
        return this.certificateBody.getPublicKey();
    }

    public boolean hasOuterSignature() {
        return this.outerSignature != null;
    }

    public org.bouncycastle.asn1.ASN1Primitive toASN1Primitive() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r6.original;
        if (r0 == 0) goto L_0x0005;
    L_0x0004:
        return r0;
    L_0x0005:
        r0 = new org.bouncycastle.asn1.ASN1EncodableVector;
        r1 = 2;
        r0.<init>(r1);
        r1 = r6.certificateBody;
        r0.add(r1);
        r1 = new org.bouncycastle.asn1.DERApplicationSpecific;	 Catch:{ IOException -> 0x002a }
        r2 = 0;	 Catch:{ IOException -> 0x002a }
        r3 = 55;	 Catch:{ IOException -> 0x002a }
        r4 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x002a }
        r5 = r6.innerSignature;	 Catch:{ IOException -> 0x002a }
        r4.<init>(r5);	 Catch:{ IOException -> 0x002a }
        r1.<init>(r2, r3, r4);	 Catch:{ IOException -> 0x002a }
        r0.add(r1);	 Catch:{ IOException -> 0x002a }
        r1 = new org.bouncycastle.asn1.DERApplicationSpecific;
        r2 = 33;
        r1.<init>(r2, r0);
        return r1;
    L_0x002a:
        r0 = new java.lang.IllegalStateException;
        r1 = "unable to convert signature!";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.eac.CVCertificateRequest.toASN1Primitive():org.bouncycastle.asn1.ASN1Primitive");
    }
}
