package org.bouncycastle.its.asn1;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

public class SubjectPermissions extends ASN1Object implements ASN1Choice {
    public static SubjectPermissions getInstance(Object obj) {
        return obj instanceof SubjectPermissions ? (SubjectPermissions) obj : null;
    }

    public ASN1Primitive toASN1Primitive() {
        return null;
    }
}
