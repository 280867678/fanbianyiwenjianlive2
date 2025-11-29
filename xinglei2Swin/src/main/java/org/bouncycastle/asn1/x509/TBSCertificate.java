package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.util.BigIntegers;
import org.bouncycastle.util.Properties;

public class TBSCertificate extends ASN1Object {
    Time endDate;
    Extensions extensions;
    X500Name issuer;
    DERBitString issuerUniqueId;
    ASN1Sequence seq;
    ASN1Integer serialNumber;
    AlgorithmIdentifier signature;
    Time startDate;
    X500Name subject;
    SubjectPublicKeyInfo subjectPublicKeyInfo;
    DERBitString subjectUniqueId;
    ASN1Integer version;

    private TBSCertificate(ASN1Sequence aSN1Sequence) {
        int i;
        Object obj;
        Object obj2;
        ASN1Sequence aSN1Sequence2;
        int size;
        ASN1TaggedObject aSN1TaggedObject;
        int tagNo;
        this.seq = aSN1Sequence;
        if (aSN1Sequence.getObjectAt(0) instanceof ASN1TaggedObject) {
            this.version = ASN1Integer.getInstance((ASN1TaggedObject) aSN1Sequence.getObjectAt(0), true);
            i = 0;
        } else {
            this.version = new ASN1Integer(0);
            i = -1;
        }
        if (this.version.hasValue(BigInteger.valueOf(0))) {
            obj = 1;
        } else if (this.version.hasValue(BigInteger.valueOf(1))) {
            obj = null;
            obj2 = 1;
            this.serialNumber = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(i + 1));
            this.signature = AlgorithmIdentifier.getInstance(aSN1Sequence.getObjectAt(i + 2));
            this.issuer = X500Name.getInstance(aSN1Sequence.getObjectAt(i + 3));
            aSN1Sequence2 = (ASN1Sequence) aSN1Sequence.getObjectAt(i + 4);
            this.startDate = Time.getInstance(aSN1Sequence2.getObjectAt(0));
            this.endDate = Time.getInstance(aSN1Sequence2.getObjectAt(1));
            this.subject = X500Name.getInstance(aSN1Sequence.getObjectAt(i + 5));
            i += 6;
            this.subjectPublicKeyInfo = SubjectPublicKeyInfo.getInstance(aSN1Sequence.getObjectAt(i));
            size = (aSN1Sequence.size() - i) - 1;
            if (size != 0) {
                if (obj == null) {
                    throw new IllegalArgumentException("version 1 certificate contains extra data");
                }
            }
            while (size > 0) {
                aSN1TaggedObject = (ASN1TaggedObject) aSN1Sequence.getObjectAt(i + size);
                tagNo = aSN1TaggedObject.getTagNo();
                if (tagNo != 1) {
                    this.issuerUniqueId = DERBitString.getInstance(aSN1TaggedObject, false);
                } else if (tagNo != 2) {
                    this.subjectUniqueId = DERBitString.getInstance(aSN1TaggedObject, false);
                } else if (tagNo == 3) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unknown tag encountered in structure: ");
                    stringBuilder.append(aSN1TaggedObject.getTagNo());
                    throw new IllegalArgumentException(stringBuilder.toString());
                } else if (obj2 != null) {
                    this.extensions = Extensions.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, true));
                } else {
                    throw new IllegalArgumentException("version 2 certificate cannot contain extensions");
                }
                size--;
            }
        } else if (this.version.hasValue(BigInteger.valueOf(2))) {
            obj = null;
        } else {
            throw new IllegalArgumentException("version number not recognised");
        }
        obj2 = null;
        this.serialNumber = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(i + 1));
        this.signature = AlgorithmIdentifier.getInstance(aSN1Sequence.getObjectAt(i + 2));
        this.issuer = X500Name.getInstance(aSN1Sequence.getObjectAt(i + 3));
        aSN1Sequence2 = (ASN1Sequence) aSN1Sequence.getObjectAt(i + 4);
        this.startDate = Time.getInstance(aSN1Sequence2.getObjectAt(0));
        this.endDate = Time.getInstance(aSN1Sequence2.getObjectAt(1));
        this.subject = X500Name.getInstance(aSN1Sequence.getObjectAt(i + 5));
        i += 6;
        this.subjectPublicKeyInfo = SubjectPublicKeyInfo.getInstance(aSN1Sequence.getObjectAt(i));
        size = (aSN1Sequence.size() - i) - 1;
        if (size != 0) {
            if (obj == null) {
                throw new IllegalArgumentException("version 1 certificate contains extra data");
            }
        }
        while (size > 0) {
            aSN1TaggedObject = (ASN1TaggedObject) aSN1Sequence.getObjectAt(i + size);
            tagNo = aSN1TaggedObject.getTagNo();
            if (tagNo != 1) {
                this.issuerUniqueId = DERBitString.getInstance(aSN1TaggedObject, false);
            } else if (tagNo != 2) {
                this.subjectUniqueId = DERBitString.getInstance(aSN1TaggedObject, false);
            } else if (tagNo == 3) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Unknown tag encountered in structure: ");
                stringBuilder2.append(aSN1TaggedObject.getTagNo());
                throw new IllegalArgumentException(stringBuilder2.toString());
            } else if (obj2 != null) {
                throw new IllegalArgumentException("version 2 certificate cannot contain extensions");
            } else {
                this.extensions = Extensions.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, true));
            }
            size--;
        }
    }

    public static TBSCertificate getInstance(Object obj) {
        return obj instanceof TBSCertificate ? (TBSCertificate) obj : obj != null ? new TBSCertificate(ASN1Sequence.getInstance(obj)) : null;
    }

    public static TBSCertificate getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, z));
    }

    public Time getEndDate() {
        return this.endDate;
    }

    public Extensions getExtensions() {
        return this.extensions;
    }

    public X500Name getIssuer() {
        return this.issuer;
    }

    public DERBitString getIssuerUniqueId() {
        return this.issuerUniqueId;
    }

    public ASN1Integer getSerialNumber() {
        return this.serialNumber;
    }

    public AlgorithmIdentifier getSignature() {
        return this.signature;
    }

    public Time getStartDate() {
        return this.startDate;
    }

    public X500Name getSubject() {
        return this.subject;
    }

    public SubjectPublicKeyInfo getSubjectPublicKeyInfo() {
        return this.subjectPublicKeyInfo;
    }

    public DERBitString getSubjectUniqueId() {
        return this.subjectUniqueId;
    }

    public ASN1Integer getVersion() {
        return this.version;
    }

    public int getVersionNumber() {
        return this.version.intValueExact() + 1;
    }

    public ASN1Primitive toASN1Primitive() {
        String str = "org.bouncycastle.x509.allow_non-der_tbscert";
        if (Properties.getPropertyValue(str) == null) {
            return this.seq;
        }
        if (Properties.isOverrideSet(str)) {
            return this.seq;
        }
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        if (!this.version.hasValue(BigIntegers.ZERO)) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 0, this.version));
        }
        aSN1EncodableVector.add(this.serialNumber);
        aSN1EncodableVector.add(this.signature);
        aSN1EncodableVector.add(this.issuer);
        ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector(2);
        aSN1EncodableVector2.add(this.startDate);
        aSN1EncodableVector2.add(this.endDate);
        aSN1EncodableVector.add(new DERSequence(aSN1EncodableVector2));
        ASN1Encodable aSN1Encodable = this.subject;
        if (aSN1Encodable == null) {
            aSN1Encodable = new DERSequence();
        }
        aSN1EncodableVector.add(aSN1Encodable);
        aSN1EncodableVector.add(this.subjectPublicKeyInfo);
        aSN1Encodable = this.issuerUniqueId;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(false, 1, aSN1Encodable));
        }
        aSN1Encodable = this.subjectUniqueId;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(false, 2, aSN1Encodable));
        }
        aSN1Encodable = this.extensions;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 3, aSN1Encodable));
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
