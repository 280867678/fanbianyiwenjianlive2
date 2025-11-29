package org.bouncycastle.asn1.x509;

import java.util.StringTokenizer;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.util.IPAddress;

public class GeneralName extends ASN1Object implements ASN1Choice {
    public static final int dNSName = 2;
    public static final int directoryName = 4;
    public static final int ediPartyName = 5;
    public static final int iPAddress = 7;
    public static final int otherName = 0;
    public static final int registeredID = 8;
    public static final int rfc822Name = 1;
    public static final int uniformResourceIdentifier = 6;
    public static final int x400Address = 3;
    private ASN1Encodable obj;
    private int tag;

    public GeneralName(int i, String str) {
        ASN1Encodable aSN1ObjectIdentifier;
        this.tag = i;
        if (!(i == 1 || i == 2)) {
            if (i != 6) {
                if (i == 8) {
                    aSN1ObjectIdentifier = new ASN1ObjectIdentifier(str);
                } else if (i == 4) {
                    aSN1ObjectIdentifier = new X500Name(str);
                } else if (i == 7) {
                    byte[] toGeneralNameEncoding = toGeneralNameEncoding(str);
                    if (toGeneralNameEncoding != null) {
                        this.obj = new DEROctetString(toGeneralNameEncoding);
                        return;
                    }
                    throw new IllegalArgumentException("IP Address is invalid");
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("can't process String for tag: ");
                    stringBuilder.append(i);
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
                this.obj = aSN1ObjectIdentifier;
            }
        }
        aSN1ObjectIdentifier = new DERIA5String(str);
        this.obj = aSN1ObjectIdentifier;
    }

    public GeneralName(int i, ASN1Encodable aSN1Encodable) {
        this.obj = aSN1Encodable;
        this.tag = i;
    }

    public GeneralName(X500Name x500Name) {
        this.obj = x500Name;
        this.tag = 4;
    }

    public GeneralName(X509Name x509Name) {
        this.obj = X500Name.getInstance(x509Name);
        this.tag = 4;
    }

    private void copyInts(int[] iArr, byte[] bArr, int i) {
        for (int i2 = 0; i2 != iArr.length; i2++) {
            int i3 = i2 * 2;
            bArr[i3 + i] = (byte) (iArr[i2] >> 8);
            bArr[(i3 + 1) + i] = (byte) iArr[i2];
        }
    }

    public static org.bouncycastle.asn1.x509.GeneralName getInstance(java.lang.Object r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r3 == 0) goto L_0x0096;
    L_0x0002:
        r0 = r3 instanceof org.bouncycastle.asn1.x509.GeneralName;
        if (r0 == 0) goto L_0x0008;
    L_0x0006:
        goto L_0x0096;
    L_0x0008:
        r0 = r3 instanceof org.bouncycastle.asn1.ASN1TaggedObject;
        if (r0 == 0) goto L_0x0060;
    L_0x000c:
        r3 = (org.bouncycastle.asn1.ASN1TaggedObject) r3;
        r0 = r3.getTagNo();
        r1 = 0;
        switch(r0) {
            case 0: goto L_0x0056;
            case 1: goto L_0x004c;
            case 2: goto L_0x004c;
            case 3: goto L_0x0056;
            case 4: goto L_0x0041;
            case 5: goto L_0x0056;
            case 6: goto L_0x004c;
            case 7: goto L_0x0037;
            case 8: goto L_0x002d;
            default: goto L_0x0016;
        };
    L_0x0016:
        r3 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "unknown tag: ";
        r1.append(r2);
        r1.append(r0);
        r0 = r1.toString();
        r3.<init>(r0);
        throw r3;
    L_0x002d:
        r2 = new org.bouncycastle.asn1.x509.GeneralName;
        r3 = org.bouncycastle.asn1.ASN1ObjectIdentifier.getInstance(r3, r1);
        r2.<init>(r0, r3);
        return r2;
    L_0x0037:
        r2 = new org.bouncycastle.asn1.x509.GeneralName;
        r3 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r3, r1);
        r2.<init>(r0, r3);
        return r2;
    L_0x0041:
        r1 = new org.bouncycastle.asn1.x509.GeneralName;
        r2 = 1;
        r3 = org.bouncycastle.asn1.x500.X500Name.getInstance(r3, r2);
        r1.<init>(r0, r3);
        return r1;
    L_0x004c:
        r2 = new org.bouncycastle.asn1.x509.GeneralName;
        r3 = org.bouncycastle.asn1.DERIA5String.getInstance(r3, r1);
        r2.<init>(r0, r3);
        return r2;
    L_0x0056:
        r2 = new org.bouncycastle.asn1.x509.GeneralName;
        r3 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r3, r1);
        r2.<init>(r0, r3);
        return r2;
    L_0x0060:
        r0 = r3 instanceof byte[];
        if (r0 == 0) goto L_0x0077;
    L_0x0064:
        r3 = (byte[]) r3;	 Catch:{ IOException -> 0x006f }
        r3 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r3);	 Catch:{ IOException -> 0x006f }
        r3 = getInstance(r3);	 Catch:{ IOException -> 0x006f }
        return r3;
    L_0x006f:
        r3 = new java.lang.IllegalArgumentException;
        r0 = "unable to parse encoded general name";
        r3.<init>(r0);
        throw r3;
    L_0x0077:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "unknown object in getInstance: ";
        r1.append(r2);
        r3 = r3.getClass();
        r3 = r3.getName();
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
    L_0x0096:
        r3 = (org.bouncycastle.asn1.x509.GeneralName) r3;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x509.GeneralName.getInstance(java.lang.Object):org.bouncycastle.asn1.x509.GeneralName");
    }

    public static GeneralName getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return getInstance(ASN1TaggedObject.getInstance(aSN1TaggedObject, true));
    }

    private void parseIPv4(String str, byte[] bArr, int i) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, "./");
        int i2 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            int i3 = i2 + 1;
            bArr[i2 + i] = (byte) Integer.parseInt(stringTokenizer.nextToken());
            i2 = i3;
        }
    }

    private void parseIPv4Mask(String str, byte[] bArr, int i) {
        int parseInt = Integer.parseInt(str);
        for (int i2 = 0; i2 != parseInt; i2++) {
            int i3 = (i2 / 8) + i;
            bArr[i3] = (byte) (bArr[i3] | (1 << (7 - (i2 % 8))));
        }
    }

    private int[] parseIPv6(String str) {
        String str2 = ":";
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2, true);
        Object obj = new int[8];
        if (str.charAt(0) == ':' && str.charAt(1) == ':') {
            stringTokenizer.nextToken();
        }
        int i = 0;
        int i2 = -1;
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (nextToken.equals(str2)) {
                i2 = i + 1;
                obj[i] = null;
                int i3 = i2;
                i2 = i;
                i = i3;
            } else if (nextToken.indexOf(46) < 0) {
                int i4 = i + 1;
                obj[i] = Integer.parseInt(nextToken, 16);
                if (stringTokenizer.hasMoreTokens()) {
                    stringTokenizer.nextToken();
                }
                i = i4;
            } else {
                StringTokenizer stringTokenizer2 = new StringTokenizer(nextToken, ".");
                int i5 = i + 1;
                obj[i] = (Integer.parseInt(stringTokenizer2.nextToken()) << 8) | Integer.parseInt(stringTokenizer2.nextToken());
                i = i5 + 1;
                obj[i5] = Integer.parseInt(stringTokenizer2.nextToken()) | (Integer.parseInt(stringTokenizer2.nextToken()) << 8);
            }
        }
        if (i != obj.length) {
            i -= i2;
            System.arraycopy(obj, i2, obj, obj.length - i, i);
            while (i2 != obj.length - i) {
                obj[i2] = null;
                i2++;
            }
        }
        return obj;
    }

    private int[] parseMask(String str) {
        int[] iArr = new int[8];
        int parseInt = Integer.parseInt(str);
        for (int i = 0; i != parseInt; i++) {
            int i2 = i / 16;
            iArr[i2] = iArr[i2] | (1 << (15 - (i % 16)));
        }
        return iArr;
    }

    private byte[] toGeneralNameEncoding(String str) {
        int indexOf;
        byte[] bArr;
        if (!IPAddress.isValidIPv6WithNetmask(str)) {
            if (!IPAddress.isValidIPv6(str)) {
                if (!IPAddress.isValidIPv4WithNetmask(str)) {
                    if (!IPAddress.isValidIPv4(str)) {
                        return null;
                    }
                }
                indexOf = str.indexOf(47);
                if (indexOf < 0) {
                    byte[] bArr2 = new byte[4];
                    parseIPv4(str, bArr2, 0);
                    return bArr2;
                }
                bArr = new byte[8];
                parseIPv4(str.substring(0, indexOf), bArr, 0);
                str = str.substring(indexOf + 1);
                if (str.indexOf(46) > 0) {
                    parseIPv4(str, bArr, 4);
                } else {
                    parseIPv4Mask(str, bArr, 4);
                }
                return bArr;
            }
        }
        indexOf = str.indexOf(47);
        if (indexOf < 0) {
            bArr2 = new byte[16];
            copyInts(parseIPv6(str), bArr2, 0);
            return bArr2;
        }
        bArr = new byte[32];
        copyInts(parseIPv6(str.substring(0, indexOf)), bArr, 0);
        str = str.substring(indexOf + 1);
        copyInts(str.indexOf(58) > 0 ? parseIPv6(str) : parseMask(str), bArr, 16);
        return bArr;
    }

    public ASN1Encodable getName() {
        return this.obj;
    }

    public int getTagNo() {
        return this.tag;
    }

    public ASN1Primitive toASN1Primitive() {
        return new DERTaggedObject(this.tag == 4, this.tag, this.obj);
    }

    public String toString() {
        String x500Name;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.tag);
        stringBuffer.append(": ");
        int i = this.tag;
        if (!(i == 1 || i == 2)) {
            if (i == 4) {
                x500Name = X500Name.getInstance(this.obj).toString();
            } else if (i != 6) {
                x500Name = this.obj.toString();
            }
            stringBuffer.append(x500Name);
            return stringBuffer.toString();
        }
        x500Name = DERIA5String.getInstance(this.obj).getString();
        stringBuffer.append(x500Name);
        return stringBuffer.toString();
    }
}
