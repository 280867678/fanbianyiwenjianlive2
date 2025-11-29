package org.bouncycastle.asn1.esf;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.ocsp.BasicOCSPResponse;
import org.bouncycastle.asn1.x509.CertificateList;

public class RevocationValues extends ASN1Object {
    private ASN1Sequence crlVals;
    private ASN1Sequence ocspVals;
    private OtherRevVals otherRevVals;

    private RevocationValues(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() <= 3) {
            Enumeration objects = aSN1Sequence.getObjects();
            while (objects.hasMoreElements()) {
                ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) objects.nextElement();
                int tagNo = aSN1TaggedObject.getTagNo();
                ASN1Sequence aSN1Sequence2;
                Enumeration objects2;
                if (tagNo == 0) {
                    aSN1Sequence2 = (ASN1Sequence) aSN1TaggedObject.getObject();
                    objects2 = aSN1Sequence2.getObjects();
                    while (objects2.hasMoreElements()) {
                        CertificateList.getInstance(objects2.nextElement());
                    }
                    this.crlVals = aSN1Sequence2;
                } else if (tagNo == 1) {
                    aSN1Sequence2 = (ASN1Sequence) aSN1TaggedObject.getObject();
                    objects2 = aSN1Sequence2.getObjects();
                    while (objects2.hasMoreElements()) {
                        BasicOCSPResponse.getInstance(objects2.nextElement());
                    }
                    this.ocspVals = aSN1Sequence2;
                } else if (tagNo == 2) {
                    this.otherRevVals = OtherRevVals.getInstance(aSN1TaggedObject.getObject());
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("invalid tag: ");
                    stringBuilder.append(aSN1TaggedObject.getTagNo());
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            return;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Bad sequence size: ");
        stringBuilder.append(aSN1Sequence.size());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public RevocationValues(CertificateList[] certificateListArr, BasicOCSPResponse[] basicOCSPResponseArr, OtherRevVals otherRevVals) {
        if (certificateListArr != null) {
            this.crlVals = new DERSequence(certificateListArr);
        }
        if (basicOCSPResponseArr != null) {
            this.ocspVals = new DERSequence(basicOCSPResponseArr);
        }
        this.otherRevVals = otherRevVals;
    }

    public static RevocationValues getInstance(Object obj) {
        return obj instanceof RevocationValues ? (RevocationValues) obj : obj != null ? new RevocationValues(ASN1Sequence.getInstance(obj)) : null;
    }

    public CertificateList[] getCrlVals() {
        ASN1Sequence aSN1Sequence = this.crlVals;
        int i = 0;
        if (aSN1Sequence == null) {
            return new CertificateList[0];
        }
        CertificateList[] certificateListArr = new CertificateList[aSN1Sequence.size()];
        while (i < certificateListArr.length) {
            certificateListArr[i] = CertificateList.getInstance(this.crlVals.getObjectAt(i));
            i++;
        }
        return certificateListArr;
    }

    public BasicOCSPResponse[] getOcspVals() {
        ASN1Sequence aSN1Sequence = this.ocspVals;
        int i = 0;
        if (aSN1Sequence == null) {
            return new BasicOCSPResponse[0];
        }
        BasicOCSPResponse[] basicOCSPResponseArr = new BasicOCSPResponse[aSN1Sequence.size()];
        while (i < basicOCSPResponseArr.length) {
            basicOCSPResponseArr[i] = BasicOCSPResponse.getInstance(this.ocspVals.getObjectAt(i));
            i++;
        }
        return basicOCSPResponseArr;
    }

    public OtherRevVals getOtherRevVals() {
        return this.otherRevVals;
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        ASN1Encodable aSN1Encodable = this.crlVals;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 0, aSN1Encodable));
        }
        aSN1Encodable = this.ocspVals;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 1, aSN1Encodable));
        }
        OtherRevVals otherRevVals = this.otherRevVals;
        if (otherRevVals != null) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 2, otherRevVals.toASN1Primitive()));
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
