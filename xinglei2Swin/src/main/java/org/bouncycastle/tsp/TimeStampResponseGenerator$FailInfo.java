package org.bouncycastle.tsp;

import org.bouncycastle.asn1.ASN1BitString;
import org.bouncycastle.asn1.DERBitString;

class TimeStampResponseGenerator$FailInfo extends DERBitString {
    final /* synthetic */ TimeStampResponseGenerator this$0;

    TimeStampResponseGenerator$FailInfo(TimeStampResponseGenerator timeStampResponseGenerator, int i) {
        this.this$0 = timeStampResponseGenerator;
        super(ASN1BitString.getBytes(i), ASN1BitString.getPadBits(i));
    }
}
