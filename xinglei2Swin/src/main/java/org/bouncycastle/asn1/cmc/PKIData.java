package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class PKIData extends ASN1Object {
    private final TaggedContentInfo[] cmsSequence;
    private final TaggedAttribute[] controlSequence;
    private final OtherMsg[] otherMsgSequence;
    private final TaggedRequest[] reqSequence;

    private PKIData(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() == 4) {
            int i = 0;
            ASN1Sequence aSN1Sequence2 = (ASN1Sequence) aSN1Sequence.getObjectAt(0);
            this.controlSequence = new TaggedAttribute[aSN1Sequence2.size()];
            int i2 = 0;
            while (true) {
                TaggedAttribute[] taggedAttributeArr = this.controlSequence;
                if (i2 >= taggedAttributeArr.length) {
                    break;
                }
                taggedAttributeArr[i2] = TaggedAttribute.getInstance(aSN1Sequence2.getObjectAt(i2));
                i2++;
            }
            aSN1Sequence2 = (ASN1Sequence) aSN1Sequence.getObjectAt(1);
            this.reqSequence = new TaggedRequest[aSN1Sequence2.size()];
            i2 = 0;
            while (true) {
                TaggedRequest[] taggedRequestArr = this.reqSequence;
                if (i2 >= taggedRequestArr.length) {
                    break;
                }
                taggedRequestArr[i2] = TaggedRequest.getInstance(aSN1Sequence2.getObjectAt(i2));
                i2++;
            }
            aSN1Sequence2 = (ASN1Sequence) aSN1Sequence.getObjectAt(2);
            this.cmsSequence = new TaggedContentInfo[aSN1Sequence2.size()];
            i2 = 0;
            while (true) {
                TaggedContentInfo[] taggedContentInfoArr = this.cmsSequence;
                if (i2 >= taggedContentInfoArr.length) {
                    break;
                }
                taggedContentInfoArr[i2] = TaggedContentInfo.getInstance(aSN1Sequence2.getObjectAt(i2));
                i2++;
            }
            aSN1Sequence = (ASN1Sequence) aSN1Sequence.getObjectAt(3);
            this.otherMsgSequence = new OtherMsg[aSN1Sequence.size()];
            while (true) {
                OtherMsg[] otherMsgArr = this.otherMsgSequence;
                if (i < otherMsgArr.length) {
                    otherMsgArr[i] = OtherMsg.getInstance(aSN1Sequence.getObjectAt(i));
                    i++;
                } else {
                    return;
                }
            }
        }
        throw new IllegalArgumentException("Sequence not 4 elements.");
    }

    public PKIData(TaggedAttribute[] taggedAttributeArr, TaggedRequest[] taggedRequestArr, TaggedContentInfo[] taggedContentInfoArr, OtherMsg[] otherMsgArr) {
        this.controlSequence = copy(taggedAttributeArr);
        this.reqSequence = copy(taggedRequestArr);
        this.cmsSequence = copy(taggedContentInfoArr);
        this.otherMsgSequence = copy(otherMsgArr);
    }

    private OtherMsg[] copy(OtherMsg[] otherMsgArr) {
        Object obj = new OtherMsg[otherMsgArr.length];
        System.arraycopy(otherMsgArr, 0, obj, 0, obj.length);
        return obj;
    }

    private TaggedAttribute[] copy(TaggedAttribute[] taggedAttributeArr) {
        Object obj = new TaggedAttribute[taggedAttributeArr.length];
        System.arraycopy(taggedAttributeArr, 0, obj, 0, obj.length);
        return obj;
    }

    private TaggedContentInfo[] copy(TaggedContentInfo[] taggedContentInfoArr) {
        Object obj = new TaggedContentInfo[taggedContentInfoArr.length];
        System.arraycopy(taggedContentInfoArr, 0, obj, 0, obj.length);
        return obj;
    }

    private TaggedRequest[] copy(TaggedRequest[] taggedRequestArr) {
        Object obj = new TaggedRequest[taggedRequestArr.length];
        System.arraycopy(taggedRequestArr, 0, obj, 0, obj.length);
        return obj;
    }

    public static PKIData getInstance(Object obj) {
        return obj instanceof PKIData ? (PKIData) obj : obj != null ? new PKIData(ASN1Sequence.getInstance(obj)) : null;
    }

    public TaggedContentInfo[] getCmsSequence() {
        return copy(this.cmsSequence);
    }

    public TaggedAttribute[] getControlSequence() {
        return copy(this.controlSequence);
    }

    public OtherMsg[] getOtherMsgSequence() {
        return copy(this.otherMsgSequence);
    }

    public TaggedRequest[] getReqSequence() {
        return copy(this.reqSequence);
    }

    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(new ASN1Encodable[]{new DERSequence(this.controlSequence), new DERSequence(this.reqSequence), new DERSequence(this.cmsSequence), new DERSequence(this.otherMsgSequence)});
    }
}
