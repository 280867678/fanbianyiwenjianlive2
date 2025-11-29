package org.bouncycastle.asn1.tsp;

import com.tencent.smtt.utils.TbsLog;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;

public class Accuracy extends ASN1Object {
    protected static final int MAX_MICROS = 999;
    protected static final int MAX_MILLIS = 999;
    protected static final int MIN_MICROS = 1;
    protected static final int MIN_MILLIS = 1;
    ASN1Integer micros;
    ASN1Integer millis;
    ASN1Integer seconds;

    protected Accuracy() {
    }

    public Accuracy(ASN1Integer aSN1Integer, ASN1Integer aSN1Integer2, ASN1Integer aSN1Integer3) {
        int intValueExact;
        if (aSN1Integer2 != null) {
            intValueExact = aSN1Integer2.intValueExact();
            if (intValueExact < 1 || intValueExact > TbsLog.TBSLOG_CODE_SDK_INIT) {
                throw new IllegalArgumentException("Invalid millis field : not in (1..999)");
            }
        }
        if (aSN1Integer3 != null) {
            intValueExact = aSN1Integer3.intValueExact();
            if (intValueExact < 1 || intValueExact > TbsLog.TBSLOG_CODE_SDK_INIT) {
                throw new IllegalArgumentException("Invalid micros field : not in (1..999)");
            }
        }
        this.seconds = aSN1Integer;
        this.millis = aSN1Integer2;
        this.micros = aSN1Integer3;
    }

    private Accuracy(ASN1Sequence aSN1Sequence) {
        this.seconds = null;
        this.millis = null;
        this.micros = null;
        for (int i = 0; i < aSN1Sequence.size(); i++) {
            if (aSN1Sequence.getObjectAt(i) instanceof ASN1Integer) {
                this.seconds = (ASN1Integer) aSN1Sequence.getObjectAt(i);
            } else if (aSN1Sequence.getObjectAt(i) instanceof ASN1TaggedObject) {
                ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Sequence.getObjectAt(i);
                int tagNo = aSN1TaggedObject.getTagNo();
                int intValueExact;
                if (tagNo == 0) {
                    this.millis = ASN1Integer.getInstance(aSN1TaggedObject, false);
                    intValueExact = this.millis.intValueExact();
                    if (intValueExact < 1 || intValueExact > TbsLog.TBSLOG_CODE_SDK_INIT) {
                        throw new IllegalArgumentException("Invalid millis field : not in (1..999)");
                    }
                } else if (tagNo == 1) {
                    this.micros = ASN1Integer.getInstance(aSN1TaggedObject, false);
                    intValueExact = this.micros.intValueExact();
                    if (intValueExact < 1 || intValueExact > TbsLog.TBSLOG_CODE_SDK_INIT) {
                        throw new IllegalArgumentException("Invalid micros field : not in (1..999)");
                    }
                } else {
                    throw new IllegalArgumentException("Invalid tag number");
                }
            } else {
                continue;
            }
        }
    }

    public static Accuracy getInstance(Object obj) {
        return obj instanceof Accuracy ? (Accuracy) obj : obj != null ? new Accuracy(ASN1Sequence.getInstance(obj)) : null;
    }

    public ASN1Integer getMicros() {
        return this.micros;
    }

    public ASN1Integer getMillis() {
        return this.millis;
    }

    public ASN1Integer getSeconds() {
        return this.seconds;
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        ASN1Encodable aSN1Encodable = this.seconds;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(aSN1Encodable);
        }
        aSN1Encodable = this.millis;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(false, 0, aSN1Encodable));
        }
        aSN1Encodable = this.micros;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new DERTaggedObject(false, 1, aSN1Encodable));
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
