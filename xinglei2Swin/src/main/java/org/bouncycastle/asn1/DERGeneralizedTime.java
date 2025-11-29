package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Date;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.util.Strings;

public class DERGeneralizedTime extends ASN1GeneralizedTime {
    public DERGeneralizedTime(String str) {
        super(str);
    }

    public DERGeneralizedTime(Date date) {
        super(date);
    }

    public DERGeneralizedTime(byte[] bArr) {
        super(bArr);
    }

    private byte[] getDERTime() {
        byte[] bArr = this.time;
        if (bArr[bArr.length - 1] == (byte) 90) {
            Object obj;
            Object obj2;
            if (!hasMinutes()) {
                obj = this.time;
                obj2 = new byte[(obj.length + 4)];
                System.arraycopy(obj, 0, obj2, 0, obj.length - 1);
                System.arraycopy(Strings.toByteArray("0000Z"), 0, obj2, this.time.length - 1, 5);
                return obj2;
            } else if (!hasSeconds()) {
                obj = this.time;
                obj2 = new byte[(obj.length + 2)];
                System.arraycopy(obj, 0, obj2, 0, obj.length - 1);
                System.arraycopy(Strings.toByteArray("00Z"), 0, obj2, this.time.length - 1, 3);
                return obj2;
            } else if (hasFractionalSeconds()) {
                int length = this.time.length - 2;
                while (length > 0 && this.time[length] == TarConstants.LF_NORMAL) {
                    length--;
                }
                Object obj3 = this.time;
                Object obj4;
                if (obj3[length] == (byte) 46) {
                    obj4 = new byte[(length + 1)];
                    System.arraycopy(obj3, 0, obj4, 0, length);
                    obj4[length] = 90;
                    return obj4;
                }
                obj4 = new byte[(length + 2)];
                length++;
                System.arraycopy(obj3, 0, obj4, 0, length);
                obj4[length] = 90;
                return obj4;
            } else {
                bArr = this.time;
            }
        }
        return bArr;
    }

    void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException {
        aSN1OutputStream.writeEncoded(z, 24, getDERTime());
    }

    int encodedLength() {
        int length = getDERTime().length;
        return (StreamUtil.calculateBodyLength(length) + 1) + length;
    }

    ASN1Primitive toDERObject() {
        return this;
    }

    ASN1Primitive toDLObject() {
        return this;
    }
}
