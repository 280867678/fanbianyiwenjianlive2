package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;

public class GeneralSubtree extends ASN1Object {
    private static final BigInteger ZERO = BigInteger.valueOf(0);
    private GeneralName base;
    private ASN1Integer maximum;
    private ASN1Integer minimum;

    private GeneralSubtree(ASN1Sequence aSN1Sequence) {
        this.base = GeneralName.getInstance(aSN1Sequence.getObjectAt(0));
        int size = aSN1Sequence.size();
        if (size != 1) {
            ASN1TaggedObject instance;
            StringBuilder stringBuilder;
            if (size == 2) {
                instance = ASN1TaggedObject.getInstance(aSN1Sequence.getObjectAt(1));
                size = instance.getTagNo();
                if (size == 0) {
                    this.minimum = ASN1Integer.getInstance(instance, false);
                    return;
                } else if (size != 1) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Bad tag number: ");
                    stringBuilder.append(instance.getTagNo());
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            } else if (size == 3) {
                ASN1TaggedObject instance2 = ASN1TaggedObject.getInstance(aSN1Sequence.getObjectAt(1));
                if (instance2.getTagNo() == 0) {
                    this.minimum = ASN1Integer.getInstance(instance2, false);
                    instance = ASN1TaggedObject.getInstance(aSN1Sequence.getObjectAt(2));
                    if (instance.getTagNo() != 1) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Bad tag number for 'maximum': ");
                        stringBuilder.append(instance.getTagNo());
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                } else {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Bad tag number for 'minimum': ");
                    stringBuilder2.append(instance2.getTagNo());
                    throw new IllegalArgumentException(stringBuilder2.toString());
                }
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Bad sequence size: ");
                stringBuilder.append(aSN1Sequence.size());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            this.maximum = ASN1Integer.getInstance(instance, false);
        }
    }

    public GeneralSubtree(GeneralName generalName) {
        this(generalName, null, null);
    }

    public GeneralSubtree(GeneralName generalName, BigInteger bigInteger, BigInteger bigInteger2) {
        this.base = generalName;
        if (bigInteger2 != null) {
            this.maximum = new ASN1Integer(bigInteger2);
        }
        this.minimum = bigInteger == null ? null : new ASN1Integer(bigInteger);
    }

    public static GeneralSubtree getInstance(Object obj) {
        return obj == null ? null : obj instanceof GeneralSubtree ? (GeneralSubtree) obj : new GeneralSubtree(ASN1Sequence.getInstance(obj));
    }

    public static GeneralSubtree getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return new GeneralSubtree(ASN1Sequence.getInstance(aSN1TaggedObject, z));
    }

    public GeneralName getBase() {
        return this.base;
    }

    public BigInteger getMaximum() {
        ASN1Integer aSN1Integer = this.maximum;
        return aSN1Integer == null ? null : aSN1Integer.getValue();
    }

    public BigInteger getMinimum() {
        ASN1Integer aSN1Integer = this.minimum;
        return aSN1Integer == null ? ZERO : aSN1Integer.getValue();
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        aSN1EncodableVector.add(this.base);
        ASN1Integer aSN1Integer = this.minimum;
        if (!(aSN1Integer == null || aSN1Integer.hasValue(ZERO))) {
            aSN1EncodableVector.add(new DERTaggedObject(false, 0, this.minimum));
        }
        ASN1Encodable aSN1Encodable = this.maximum;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(false, 1, aSN1Encodable));
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
