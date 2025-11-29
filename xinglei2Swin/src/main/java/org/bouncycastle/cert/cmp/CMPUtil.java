package org.bouncycastle.cert.cmp;

import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1Object;

class CMPUtil {
    CMPUtil() {
    }

    static void derEncodeToStream(ASN1Object aSN1Object, OutputStream outputStream) {
        try {
            aSN1Object.encodeTo(outputStream, ASN1Encoding.DER);
            outputStream.close();
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unable to DER encode object: ");
            stringBuilder.append(e.getMessage());
            throw new CMPRuntimeException(stringBuilder.toString(), e);
        }
    }
}
