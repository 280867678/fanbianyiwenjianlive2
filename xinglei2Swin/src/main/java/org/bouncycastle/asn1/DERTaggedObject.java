package org.bouncycastle.asn1;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.io.IOException;

public class DERTaggedObject extends ASN1TaggedObject {
    public DERTaggedObject(int i, ASN1Encodable aSN1Encodable) {
        super(true, i, aSN1Encodable);
    }

    public DERTaggedObject(boolean z, int i, ASN1Encodable aSN1Encodable) {
        super(z, i, aSN1Encodable);
    }

    void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException {
        int i;
        ASN1Primitive toDERObject = this.obj.toASN1Primitive().toDERObject();
        if (!this.explicit) {
            if (!toDERObject.isConstructed()) {
                i = 128;
                aSN1OutputStream.writeTag(z, i, this.tagNo);
                if (this.explicit) {
                    aSN1OutputStream.writeLength(toDERObject.encodedLength());
                }
                toDERObject.encode(aSN1OutputStream.getDERSubStream(), this.explicit);
            }
        }
        i = ErrorCode.STARTDOWNLOAD_1;
        aSN1OutputStream.writeTag(z, i, this.tagNo);
        if (this.explicit) {
            aSN1OutputStream.writeLength(toDERObject.encodedLength());
        }
        toDERObject.encode(aSN1OutputStream.getDERSubStream(), this.explicit);
    }

    int encodedLength() throws IOException {
        int calculateTagLength;
        int encodedLength = this.obj.toASN1Primitive().toDERObject().encodedLength();
        if (this.explicit) {
            calculateTagLength = StreamUtil.calculateTagLength(this.tagNo) + StreamUtil.calculateBodyLength(encodedLength);
        } else {
            encodedLength--;
            calculateTagLength = StreamUtil.calculateTagLength(this.tagNo);
        }
        return calculateTagLength + encodedLength;
    }

    boolean isConstructed() {
        if (!this.explicit) {
            if (!this.obj.toASN1Primitive().toDERObject().isConstructed()) {
                return false;
            }
        }
        return true;
    }

    ASN1Primitive toDERObject() {
        return this;
    }

    ASN1Primitive toDLObject() {
        return this;
    }
}
