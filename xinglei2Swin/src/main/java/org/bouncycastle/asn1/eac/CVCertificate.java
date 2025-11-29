package org.bouncycastle.asn1.eac;

import java.io.FilterInputStream;
import java.io.IOException;
import org.bouncycastle.asn1.ASN1ApplicationSpecific;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.util.Arrays;

public class CVCertificate extends ASN1Object {
    private static int bodyValid = 1;
    private static int signValid = 2;
    private CertificateBody certificateBody;
    private byte[] signature;
    private int valid;

    private CVCertificate(ASN1ApplicationSpecific aSN1ApplicationSpecific) throws IOException {
        setPrivateData(aSN1ApplicationSpecific);
    }

    public CVCertificate(ASN1InputStream aSN1InputStream) throws IOException {
        initFrom(aSN1InputStream);
    }

    public CVCertificate(CertificateBody certificateBody, byte[] bArr) throws IOException {
        this.certificateBody = certificateBody;
        this.signature = Arrays.clone(bArr);
        this.valid |= bodyValid;
        this.valid |= signValid;
    }

    public static CVCertificate getInstance(Object obj) {
        if (obj instanceof CVCertificate) {
            return (CVCertificate) obj;
        }
        if (obj == null) {
            return null;
        }
        try {
            return new CVCertificate(ASN1ApplicationSpecific.getInstance(obj));
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unable to parse data: ");
            stringBuilder.append(e.getMessage());
            throw new ASN1ParsingException(stringBuilder.toString(), e);
        }
    }

    private void initFrom(ASN1InputStream aSN1InputStream) throws IOException {
        while (true) {
            ASN1Primitive readObject = aSN1InputStream.readObject();
            if (readObject == null) {
                return;
            }
            if (readObject instanceof ASN1ApplicationSpecific) {
                setPrivateData((ASN1ApplicationSpecific) readObject);
            } else {
                throw new IOException("Invalid Input Stream for creating an Iso7816CertificateStructure");
            }
        }
    }

    private void setPrivateData(ASN1ApplicationSpecific aSN1ApplicationSpecific) throws IOException {
        this.valid = 0;
        if (aSN1ApplicationSpecific.getApplicationTag() == 33) {
            FilterInputStream aSN1InputStream = new ASN1InputStream(aSN1ApplicationSpecific.getContents());
            while (true) {
                ASN1Primitive readObject = aSN1InputStream.readObject();
                if (readObject == null) {
                    break;
                } else if (readObject instanceof ASN1ApplicationSpecific) {
                    int i;
                    ASN1ApplicationSpecific aSN1ApplicationSpecific2 = (ASN1ApplicationSpecific) readObject;
                    int applicationTag = aSN1ApplicationSpecific2.getApplicationTag();
                    if (applicationTag == 55) {
                        this.signature = aSN1ApplicationSpecific2.getContents();
                        i = this.valid;
                        applicationTag = signValid;
                    } else if (applicationTag == 78) {
                        this.certificateBody = CertificateBody.getInstance(aSN1ApplicationSpecific2);
                        i = this.valid;
                        applicationTag = bodyValid;
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Invalid tag, not an Iso7816CertificateStructure :");
                        stringBuilder.append(aSN1ApplicationSpecific2.getApplicationTag());
                        throw new IOException(stringBuilder.toString());
                    }
                    this.valid = i | applicationTag;
                } else {
                    throw new IOException("Invalid Object, not an Iso7816CertificateStructure");
                }
            }
            aSN1InputStream.close();
            if (this.valid != (signValid | bodyValid)) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("invalid CARDHOLDER_CERTIFICATE :");
                stringBuilder2.append(aSN1ApplicationSpecific.getApplicationTag());
                throw new IOException(stringBuilder2.toString());
            }
            return;
        }
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("not a CARDHOLDER_CERTIFICATE :");
        stringBuilder2.append(aSN1ApplicationSpecific.getApplicationTag());
        throw new IOException(stringBuilder2.toString());
    }

    public CertificationAuthorityReference getAuthorityReference() throws IOException {
        return this.certificateBody.getCertificationAuthorityReference();
    }

    public CertificateBody getBody() {
        return this.certificateBody;
    }

    public int getCertificateType() {
        return this.certificateBody.getCertificateType();
    }

    public PackedDate getEffectiveDate() throws IOException {
        return this.certificateBody.getCertificateEffectiveDate();
    }

    public PackedDate getExpirationDate() throws IOException {
        return this.certificateBody.getCertificateExpirationDate();
    }

    public ASN1ObjectIdentifier getHolderAuthorization() throws IOException {
        return this.certificateBody.getCertificateHolderAuthorization().getOid();
    }

    public Flags getHolderAuthorizationRights() throws IOException {
        return new Flags(this.certificateBody.getCertificateHolderAuthorization().getAccessRights() & 31);
    }

    public int getHolderAuthorizationRole() throws IOException {
        return this.certificateBody.getCertificateHolderAuthorization().getAccessRights() & 192;
    }

    public CertificateHolderReference getHolderReference() throws IOException {
        return this.certificateBody.getCertificateHolderReference();
    }

    public int getRole() throws IOException {
        return this.certificateBody.getCertificateHolderAuthorization().getAccessRights();
    }

    public byte[] getSignature() {
        return Arrays.clone(this.signature);
    }

    public org.bouncycastle.asn1.ASN1Primitive toASN1Primitive() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = new org.bouncycastle.asn1.ASN1EncodableVector;
        r1 = 2;
        r0.<init>(r1);
        r1 = r6.certificateBody;
        r0.add(r1);
        r1 = new org.bouncycastle.asn1.DERApplicationSpecific;	 Catch:{ IOException -> 0x0025 }
        r2 = 0;	 Catch:{ IOException -> 0x0025 }
        r3 = 55;	 Catch:{ IOException -> 0x0025 }
        r4 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x0025 }
        r5 = r6.signature;	 Catch:{ IOException -> 0x0025 }
        r4.<init>(r5);	 Catch:{ IOException -> 0x0025 }
        r1.<init>(r2, r3, r4);	 Catch:{ IOException -> 0x0025 }
        r0.add(r1);	 Catch:{ IOException -> 0x0025 }
        r1 = new org.bouncycastle.asn1.DERApplicationSpecific;
        r2 = 33;
        r1.<init>(r2, r0);
        return r1;
    L_0x0025:
        r0 = new java.lang.IllegalStateException;
        r1 = "unable to convert signature!";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.eac.CVCertificate.toASN1Primitive():org.bouncycastle.asn1.ASN1Primitive");
    }
}
