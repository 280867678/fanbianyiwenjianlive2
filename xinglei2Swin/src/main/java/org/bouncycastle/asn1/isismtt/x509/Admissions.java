package org.bouncycastle.asn1.isismtt.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x509.GeneralName;

public class Admissions extends ASN1Object {
    private GeneralName admissionAuthority;
    private NamingAuthority namingAuthority;
    private ASN1Sequence professionInfos;

    private Admissions(ASN1Sequence aSN1Sequence) {
        StringBuilder stringBuilder;
        if (aSN1Sequence.size() <= 3) {
            ASN1TaggedObject aSN1TaggedObject;
            Enumeration objects = aSN1Sequence.getObjects();
            Object obj = (ASN1Encodable) objects.nextElement();
            String str = "Bad tag number: ";
            if (obj instanceof ASN1TaggedObject) {
                aSN1TaggedObject = (ASN1TaggedObject) obj;
                int tagNo = aSN1TaggedObject.getTagNo();
                if (tagNo == 0) {
                    this.admissionAuthority = GeneralName.getInstance(aSN1TaggedObject, true);
                } else if (tagNo == 1) {
                    this.namingAuthority = NamingAuthority.getInstance(aSN1TaggedObject, true);
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(aSN1TaggedObject.getTagNo());
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
                obj = (ASN1Encodable) objects.nextElement();
            }
            if (obj instanceof ASN1TaggedObject) {
                aSN1TaggedObject = (ASN1TaggedObject) obj;
                if (aSN1TaggedObject.getTagNo() == 1) {
                    this.namingAuthority = NamingAuthority.getInstance(aSN1TaggedObject, true);
                    obj = (ASN1Encodable) objects.nextElement();
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(aSN1TaggedObject.getTagNo());
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            this.professionInfos = ASN1Sequence.getInstance(obj);
            if (objects.hasMoreElements()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Bad object encountered: ");
                stringBuilder.append(objects.nextElement().getClass());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            return;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Bad sequence size: ");
        stringBuilder.append(aSN1Sequence.size());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public Admissions(GeneralName generalName, NamingAuthority namingAuthority, ProfessionInfo[] professionInfoArr) {
        this.admissionAuthority = generalName;
        this.namingAuthority = namingAuthority;
        this.professionInfos = new DERSequence(professionInfoArr);
    }

    public static Admissions getInstance(Object obj) {
        if (obj != null) {
            if (!(obj instanceof Admissions)) {
                if (obj instanceof ASN1Sequence) {
                    return new Admissions((ASN1Sequence) obj);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("illegal object in getInstance: ");
                stringBuilder.append(obj.getClass().getName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return (Admissions) obj;
    }

    public GeneralName getAdmissionAuthority() {
        return this.admissionAuthority;
    }

    public NamingAuthority getNamingAuthority() {
        return this.namingAuthority;
    }

    public ProfessionInfo[] getProfessionInfos() {
        ProfessionInfo[] professionInfoArr = new ProfessionInfo[this.professionInfos.size()];
        Enumeration objects = this.professionInfos.getObjects();
        int i = 0;
        while (objects.hasMoreElements()) {
            int i2 = i + 1;
            professionInfoArr[i] = ProfessionInfo.getInstance(objects.nextElement());
            i = i2;
        }
        return professionInfoArr;
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        ASN1Encodable aSN1Encodable = this.admissionAuthority;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 0, aSN1Encodable));
        }
        aSN1Encodable = this.namingAuthority;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 1, aSN1Encodable));
        }
        aSN1EncodableVector.add(this.professionInfos);
        return new DERSequence(aSN1EncodableVector);
    }
}
