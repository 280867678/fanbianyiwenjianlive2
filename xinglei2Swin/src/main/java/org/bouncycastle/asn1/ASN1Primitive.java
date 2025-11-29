package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

public abstract class ASN1Primitive extends ASN1Object {
    ASN1Primitive() {
    }

    public static org.bouncycastle.asn1.ASN1Primitive fromByteArray(byte[] r1) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new org.bouncycastle.asn1.ASN1InputStream;
        r0.<init>(r1);
        r1 = r0.readObject();	 Catch:{ ClassCastException -> 0x0018 }
        r0 = r0.available();	 Catch:{ ClassCastException -> 0x0018 }
        if (r0 != 0) goto L_0x0010;	 Catch:{ ClassCastException -> 0x0018 }
    L_0x000f:
        return r1;	 Catch:{ ClassCastException -> 0x0018 }
    L_0x0010:
        r1 = new java.io.IOException;	 Catch:{ ClassCastException -> 0x0018 }
        r0 = "Extra data detected in stream";	 Catch:{ ClassCastException -> 0x0018 }
        r1.<init>(r0);	 Catch:{ ClassCastException -> 0x0018 }
        throw r1;	 Catch:{ ClassCastException -> 0x0018 }
    L_0x0018:
        r1 = new java.io.IOException;
        r0 = "cannot recognise object in stream";
        r1.<init>(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.ASN1Primitive.fromByteArray(byte[]):org.bouncycastle.asn1.ASN1Primitive");
    }

    abstract boolean asn1Equals(ASN1Primitive aSN1Primitive);

    abstract void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException;

    public void encodeTo(OutputStream outputStream) throws IOException {
        ASN1OutputStream.create(outputStream).writeObject(this);
    }

    public void encodeTo(OutputStream outputStream, String str) throws IOException {
        ASN1OutputStream.create(outputStream, str).writeObject(this);
    }

    abstract int encodedLength() throws IOException;

    public final boolean equals(Object obj) {
        boolean z = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ASN1Encodable) || !asn1Equals(((ASN1Encodable) obj).toASN1Primitive())) {
            z = false;
        }
        return z;
    }

    public final boolean equals(ASN1Encodable aSN1Encodable) {
        if (this != aSN1Encodable) {
            if (aSN1Encodable == null || !asn1Equals(aSN1Encodable.toASN1Primitive())) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(ASN1Primitive aSN1Primitive) {
        if (this != aSN1Primitive) {
            if (!asn1Equals(aSN1Primitive)) {
                return false;
            }
        }
        return true;
    }

    public abstract int hashCode();

    abstract boolean isConstructed();

    public final ASN1Primitive toASN1Primitive() {
        return this;
    }

    ASN1Primitive toDERObject() {
        return this;
    }

    ASN1Primitive toDLObject() {
        return this;
    }
}
