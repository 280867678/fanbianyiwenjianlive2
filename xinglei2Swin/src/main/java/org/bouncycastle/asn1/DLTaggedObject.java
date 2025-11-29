package org.bouncycastle.asn1;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.io.IOException;

public class DLTaggedObject extends ASN1TaggedObject {
    public DLTaggedObject(boolean z, int i, ASN1Encodable aSN1Encodable) {
        super(z, i, aSN1Encodable);
    }

    void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException {
        int i;
        ASN1Primitive toDLObject = this.obj.toASN1Primitive().toDLObject();
        if (!this.explicit) {
            if (!toDLObject.isConstructed()) {
                i = 128;
                aSN1OutputStream.writeTag(z, i, this.tagNo);
                if (this.explicit) {
                    aSN1OutputStream.writeLength(toDLObject.encodedLength());
                }
                aSN1OutputStream.getDLSubStream().writePrimitive(toDLObject, this.explicit);
            }
        }
        i = ErrorCode.STARTDOWNLOAD_1;
        aSN1OutputStream.writeTag(z, i, this.tagNo);
        if (this.explicit) {
            aSN1OutputStream.writeLength(toDLObject.encodedLength());
        }
        aSN1OutputStream.getDLSubStream().writePrimitive(toDLObject, this.explicit);
    }

    int encodedLength() throws IOException {
        int calculateTagLength;
        int encodedLength = this.obj.toASN1Primitive().toDLObject().encodedLength();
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
            if (!this.obj.toASN1Primitive().toDLObject().isConstructed()) {
                return false;
            }
        }
        return true;
    }

    ASN1Primitive toDLObject() {
        return this;
    }
}
