package org.bouncycastle.jcajce.provider.asymmetric.ies;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.jce.spec.IESParameterSpec;

public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {
    IESParameterSpec currentSpec;

    protected byte[] engineGetEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = new org.bouncycastle.asn1.ASN1EncodableVector;	 Catch:{ IOException -> 0x008a }
        r0.<init>();	 Catch:{ IOException -> 0x008a }
        r1 = r6.currentSpec;	 Catch:{ IOException -> 0x008a }
        r1 = r1.getDerivationV();	 Catch:{ IOException -> 0x008a }
        r2 = 0;	 Catch:{ IOException -> 0x008a }
        if (r1 == 0) goto L_0x0021;	 Catch:{ IOException -> 0x008a }
    L_0x000e:
        r1 = new org.bouncycastle.asn1.DERTaggedObject;	 Catch:{ IOException -> 0x008a }
        r3 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x008a }
        r4 = r6.currentSpec;	 Catch:{ IOException -> 0x008a }
        r4 = r4.getDerivationV();	 Catch:{ IOException -> 0x008a }
        r3.<init>(r4);	 Catch:{ IOException -> 0x008a }
        r1.<init>(r2, r2, r3);	 Catch:{ IOException -> 0x008a }
        r0.add(r1);	 Catch:{ IOException -> 0x008a }
    L_0x0021:
        r1 = r6.currentSpec;	 Catch:{ IOException -> 0x008a }
        r1 = r1.getEncodingV();	 Catch:{ IOException -> 0x008a }
        if (r1 == 0) goto L_0x003d;	 Catch:{ IOException -> 0x008a }
    L_0x0029:
        r1 = new org.bouncycastle.asn1.DERTaggedObject;	 Catch:{ IOException -> 0x008a }
        r3 = 1;	 Catch:{ IOException -> 0x008a }
        r4 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x008a }
        r5 = r6.currentSpec;	 Catch:{ IOException -> 0x008a }
        r5 = r5.getEncodingV();	 Catch:{ IOException -> 0x008a }
        r4.<init>(r5);	 Catch:{ IOException -> 0x008a }
        r1.<init>(r2, r3, r4);	 Catch:{ IOException -> 0x008a }
        r0.add(r1);	 Catch:{ IOException -> 0x008a }
    L_0x003d:
        r1 = new org.bouncycastle.asn1.ASN1Integer;	 Catch:{ IOException -> 0x008a }
        r2 = r6.currentSpec;	 Catch:{ IOException -> 0x008a }
        r2 = r2.getMacKeySize();	 Catch:{ IOException -> 0x008a }
        r2 = (long) r2;	 Catch:{ IOException -> 0x008a }
        r1.<init>(r2);	 Catch:{ IOException -> 0x008a }
        r0.add(r1);	 Catch:{ IOException -> 0x008a }
        r1 = r6.currentSpec;	 Catch:{ IOException -> 0x008a }
        r1 = r1.getNonce();	 Catch:{ IOException -> 0x008a }
        if (r1 == 0) goto L_0x007e;	 Catch:{ IOException -> 0x008a }
    L_0x0054:
        r1 = new org.bouncycastle.asn1.ASN1EncodableVector;	 Catch:{ IOException -> 0x008a }
        r1.<init>();	 Catch:{ IOException -> 0x008a }
        r2 = new org.bouncycastle.asn1.ASN1Integer;	 Catch:{ IOException -> 0x008a }
        r3 = r6.currentSpec;	 Catch:{ IOException -> 0x008a }
        r3 = r3.getCipherKeySize();	 Catch:{ IOException -> 0x008a }
        r3 = (long) r3;	 Catch:{ IOException -> 0x008a }
        r2.<init>(r3);	 Catch:{ IOException -> 0x008a }
        r1.add(r2);	 Catch:{ IOException -> 0x008a }
        r2 = new org.bouncycastle.asn1.ASN1Integer;	 Catch:{ IOException -> 0x008a }
        r3 = r6.currentSpec;	 Catch:{ IOException -> 0x008a }
        r3 = r3.getNonce();	 Catch:{ IOException -> 0x008a }
        r2.<init>(r3);	 Catch:{ IOException -> 0x008a }
        r1.add(r2);	 Catch:{ IOException -> 0x008a }
        r2 = new org.bouncycastle.asn1.DERSequence;	 Catch:{ IOException -> 0x008a }
        r2.<init>(r1);	 Catch:{ IOException -> 0x008a }
        r0.add(r2);	 Catch:{ IOException -> 0x008a }
    L_0x007e:
        r1 = new org.bouncycastle.asn1.DERSequence;	 Catch:{ IOException -> 0x008a }
        r1.<init>(r0);	 Catch:{ IOException -> 0x008a }
        r0 = "DER";	 Catch:{ IOException -> 0x008a }
        r0 = r1.getEncoded(r0);	 Catch:{ IOException -> 0x008a }
        return r0;
    L_0x008a:
        r0 = new java.lang.RuntimeException;
        r1 = "Error encoding IESParameters";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ies.AlgorithmParametersSpi.engineGetEncoded():byte[]");
    }

    protected byte[] engineGetEncoded(String str) {
        if (!isASN1FormatString(str)) {
            if (!str.equalsIgnoreCase("X.509")) {
                return null;
            }
        }
        return engineGetEncoded();
    }

    protected AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls != null) {
            return localEngineGetParameterSpec(cls);
        }
        throw new NullPointerException("argument to getParameterSpec must not be null");
    }

    protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (algorithmParameterSpec instanceof IESParameterSpec) {
            this.currentSpec = (IESParameterSpec) algorithmParameterSpec;
            return;
        }
        throw new InvalidParameterSpecException("IESParameterSpec required to initialise a IES algorithm parameters object");
    }

    protected void engineInit(byte[] r15) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r14 = this;
        r0 = "Not a valid IES Parameter encoding.";
        r15 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r15);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = (org.bouncycastle.asn1.ASN1Sequence) r15;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1 = r15.size();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r2 = 0;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r3 = 1;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r4 = 0;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        if (r1 != r3) goto L_0x0026;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
    L_0x0011:
        r1 = new org.bouncycastle.jce.spec.IESParameterSpec;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = r15.getObjectAt(r4);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = org.bouncycastle.asn1.ASN1Integer.getInstance(r15);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = r15.intValueExact();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1.<init>(r2, r2, r15);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r14.currentSpec = r1;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        goto L_0x0108;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
    L_0x0026:
        r1 = r15.size();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r5 = 2;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        if (r1 != r5) goto L_0x0072;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
    L_0x002d:
        r1 = r15.getObjectAt(r4);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1 = org.bouncycastle.asn1.ASN1TaggedObject.getInstance(r1);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r5 = r1.getTagNo();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        if (r5 != 0) goto L_0x0058;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
    L_0x003b:
        r5 = new org.bouncycastle.jce.spec.IESParameterSpec;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r1, r4);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1 = r1.getOctets();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = r15.getObjectAt(r3);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = org.bouncycastle.asn1.ASN1Integer.getInstance(r15);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = r15.intValueExact();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r5.<init>(r1, r2, r15);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
    L_0x0054:
        r14.currentSpec = r5;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        goto L_0x0108;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
    L_0x0058:
        r5 = new org.bouncycastle.jce.spec.IESParameterSpec;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r1, r4);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1 = r1.getOctets();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = r15.getObjectAt(r3);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = org.bouncycastle.asn1.ASN1Integer.getInstance(r15);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = r15.intValueExact();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r5.<init>(r2, r1, r15);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        goto L_0x0054;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
    L_0x0072:
        r1 = r15.size();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r2 = 3;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        if (r1 != r2) goto L_0x00ad;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
    L_0x0079:
        r1 = r15.getObjectAt(r4);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1 = org.bouncycastle.asn1.ASN1TaggedObject.getInstance(r1);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r2 = r15.getObjectAt(r3);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r2 = org.bouncycastle.asn1.ASN1TaggedObject.getInstance(r2);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r3 = new org.bouncycastle.jce.spec.IESParameterSpec;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r1, r4);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1 = r1.getOctets();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r2 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r2, r4);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r2 = r2.getOctets();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = r15.getObjectAt(r5);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = org.bouncycastle.asn1.ASN1Integer.getInstance(r15);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = r15.intValueExact();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r3.<init>(r1, r2, r15);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r14.currentSpec = r3;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        goto L_0x0108;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
    L_0x00ad:
        r1 = r15.size();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r6 = 4;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        if (r1 != r6) goto L_0x0108;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
    L_0x00b4:
        r1 = r15.getObjectAt(r4);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1 = org.bouncycastle.asn1.ASN1TaggedObject.getInstance(r1);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r6 = r15.getObjectAt(r3);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r6 = org.bouncycastle.asn1.ASN1TaggedObject.getInstance(r6);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r2 = r15.getObjectAt(r2);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r2 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r2);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r13 = new org.bouncycastle.jce.spec.IESParameterSpec;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r1, r4);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r8 = r1.getOctets();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r1 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r6, r4);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r9 = r1.getOctets();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = r15.getObjectAt(r5);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = org.bouncycastle.asn1.ASN1Integer.getInstance(r15);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r10 = r15.intValueExact();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = r2.getObjectAt(r4);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = org.bouncycastle.asn1.ASN1Integer.getInstance(r15);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r11 = r15.intValueExact();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = r2.getObjectAt(r3);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r15 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r15);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r12 = r15.getOctets();	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r7 = r13;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r7.<init>(r8, r9, r10, r11, r12);	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
        r14.currentSpec = r13;	 Catch:{ ClassCastException -> 0x010f, ArrayIndexOutOfBoundsException -> 0x0109 }
    L_0x0108:
        return;
    L_0x0109:
        r15 = new java.io.IOException;
        r15.<init>(r0);
        throw r15;
    L_0x010f:
        r15 = new java.io.IOException;
        r15.<init>(r0);
        goto L_0x0116;
    L_0x0115:
        throw r15;
    L_0x0116:
        goto L_0x0115;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ies.AlgorithmParametersSpi.engineInit(byte[]):void");
    }

    protected void engineInit(byte[] bArr, String str) throws IOException {
        if (!isASN1FormatString(str)) {
            if (!str.equalsIgnoreCase("X.509")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown parameter format ");
                stringBuilder.append(str);
                throw new IOException(stringBuilder.toString());
            }
        }
        engineInit(bArr);
    }

    protected String engineToString() {
        return "IES Parameters";
    }

    protected boolean isASN1FormatString(String str) {
        if (str != null) {
            if (!str.equals("ASN.1")) {
                return false;
            }
        }
        return true;
    }

    protected AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls != IESParameterSpec.class) {
            if (cls != AlgorithmParameterSpec.class) {
                throw new InvalidParameterSpecException("unknown parameter spec passed to ElGamal parameters object.");
            }
        }
        return this.currentSpec;
    }
}
