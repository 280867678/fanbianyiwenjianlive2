package org.bouncycastle.asn1.x500.style;

import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERUTF8String;
import org.bouncycastle.asn1.x500.AttributeTypeAndValue;
import org.bouncycastle.asn1.x500.RDN;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.X500NameStyle;

public abstract class AbstractX500NameStyle implements X500NameStyle {
    private int calcHashCode(ASN1Encodable aSN1Encodable) {
        return IETFUtils.canonicalString(aSN1Encodable).hashCode();
    }

    public static Hashtable copyHashTable(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            Object nextElement = keys.nextElement();
            hashtable2.put(nextElement, hashtable.get(nextElement));
        }
        return hashtable2;
    }

    private boolean foundMatch(boolean z, RDN rdn, RDN[] rdnArr) {
        int length;
        if (z) {
            length = rdnArr.length - 1;
            while (length >= 0) {
                if (rdnArr[length] == null || !rdnAreEqual(rdn, rdnArr[length])) {
                    length--;
                } else {
                    rdnArr[length] = null;
                    return true;
                }
            }
        }
        length = 0;
        while (length != rdnArr.length) {
            if (rdnArr[length] == null || !rdnAreEqual(rdn, rdnArr[length])) {
                length++;
            } else {
                rdnArr[length] = null;
                return true;
            }
        }
        return false;
    }

    public boolean areEqual(X500Name x500Name, X500Name x500Name2) {
        RDN[] rDNs = x500Name.getRDNs();
        RDN[] rDNs2 = x500Name2.getRDNs();
        if (rDNs.length != rDNs2.length) {
            return false;
        }
        boolean equals = (rDNs[0].getFirst() == null || rDNs2[0].getFirst() == null) ? false : rDNs[0].getFirst().getType().equals(rDNs2[0].getFirst().getType()) ^ true;
        for (int i = 0; i != rDNs.length; i++) {
            if (!foundMatch(equals, rDNs[i], rDNs2)) {
                return false;
            }
        }
        return true;
    }

    public int calculateHashCode(X500Name x500Name) {
        RDN[] rDNs = x500Name.getRDNs();
        int i = 0;
        for (int i2 = 0; i2 != rDNs.length; i2++) {
            if (rDNs[i2].isMultiValued()) {
                AttributeTypeAndValue[] typesAndValues = rDNs[i2].getTypesAndValues();
                int i3 = i;
                for (i = 0; i != typesAndValues.length; i++) {
                    i3 = (i3 ^ typesAndValues[i].getType().hashCode()) ^ calcHashCode(typesAndValues[i].getValue());
                }
                i = i3;
            } else {
                i = (i ^ rDNs[i2].getFirst().getType().hashCode()) ^ calcHashCode(rDNs[i2].getFirst().getValue());
            }
        }
        return i;
    }

    protected ASN1Encodable encodeStringValue(ASN1ObjectIdentifier aSN1ObjectIdentifier, String str) {
        return new DERUTF8String(str);
    }

    protected boolean rdnAreEqual(RDN rdn, RDN rdn2) {
        return IETFUtils.rDNAreEqual(rdn, rdn2);
    }

    public org.bouncycastle.asn1.ASN1Encodable stringToValue(org.bouncycastle.asn1.ASN1ObjectIdentifier r5, java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r6.length();
        r1 = 1;
        r2 = 0;
        if (r0 == 0) goto L_0x0030;
    L_0x0008:
        r0 = r6.charAt(r2);
        r3 = 35;
        if (r0 != r3) goto L_0x0030;
    L_0x0010:
        r5 = org.bouncycastle.asn1.x500.style.IETFUtils.valueFromHexString(r6, r1);	 Catch:{ IOException -> 0x0015 }
        return r5;
    L_0x0015:
        r6 = new org.bouncycastle.asn1.ASN1ParsingException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "can't recode value for oid ";
        r0.append(r1);
        r5 = r5.getId();
        r0.append(r5);
        r5 = r0.toString();
        r6.<init>(r5);
        throw r6;
    L_0x0030:
        r0 = r6.length();
        if (r0 == 0) goto L_0x0042;
    L_0x0036:
        r0 = r6.charAt(r2);
        r2 = 92;
        if (r0 != r2) goto L_0x0042;
    L_0x003e:
        r6 = r6.substring(r1);
    L_0x0042:
        r5 = r4.encodeStringValue(r5, r6);
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x500.style.AbstractX500NameStyle.stringToValue(org.bouncycastle.asn1.ASN1ObjectIdentifier, java.lang.String):org.bouncycastle.asn1.ASN1Encodable");
    }
}
