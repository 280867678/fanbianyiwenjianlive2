package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.crmf.EncryptedKey;
import org.bouncycastle.asn1.crmf.EncryptedValue;

public class CertOrEncCert extends ASN1Object implements ASN1Choice {
    private CMPCertificate certificate;
    private EncryptedKey encryptedKey;

    private CertOrEncCert(ASN1TaggedObject aSN1TaggedObject) {
        if (aSN1TaggedObject.getTagNo() == 0) {
            this.certificate = CMPCertificate.getInstance(aSN1TaggedObject.getObject());
        } else if (aSN1TaggedObject.getTagNo() == 1) {
            this.encryptedKey = EncryptedKey.getInstance(aSN1TaggedObject.getObject());
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unknown tag: ");
            stringBuilder.append(aSN1TaggedObject.getTagNo());
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public CertOrEncCert(CMPCertificate cMPCertificate) {
        if (cMPCertificate != null) {
            this.certificate = cMPCertificate;
            return;
        }
        throw new IllegalArgumentException("'certificate' cannot be null");
    }

    public CertOrEncCert(EncryptedKey encryptedKey) {
        if (encryptedKey != null) {
            this.encryptedKey = encryptedKey;
            return;
        }
        throw new IllegalArgumentException("'encryptedKey' cannot be null");
    }

    public CertOrEncCert(EncryptedValue encryptedValue) {
        if (encryptedValue != null) {
            this.encryptedKey = new EncryptedKey(encryptedValue);
            return;
        }
        throw new IllegalArgumentException("'encryptedCert' cannot be null");
    }

    public static CertOrEncCert getInstance(Object obj) {
        return obj instanceof CertOrEncCert ? (CertOrEncCert) obj : obj instanceof ASN1TaggedObject ? new CertOrEncCert((ASN1TaggedObject) obj) : null;
    }

    public CMPCertificate getCertificate() {
        return this.certificate;
    }

    public EncryptedKey getEncryptedCert() {
        return this.encryptedKey;
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1Encodable aSN1Encodable = this.certificate;
        return aSN1Encodable != null ? new DERTaggedObject(true, 0, aSN1Encodable) : new DERTaggedObject(true, 1, this.encryptedKey);
    }
}
