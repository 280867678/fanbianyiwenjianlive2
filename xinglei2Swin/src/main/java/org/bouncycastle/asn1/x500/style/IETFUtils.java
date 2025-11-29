package org.bouncycastle.asn1.x500.style;

import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1String;
import org.bouncycastle.asn1.x500.AttributeTypeAndValue;
import org.bouncycastle.asn1.x500.RDN;
import org.bouncycastle.asn1.x500.X500NameBuilder;
import org.bouncycastle.asn1.x500.X500NameStyle;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

public class IETFUtils {
    public static void appendRDN(StringBuffer stringBuffer, RDN rdn, Hashtable hashtable) {
        if (rdn.isMultiValued()) {
            AttributeTypeAndValue[] typesAndValues = rdn.getTypesAndValues();
            Object obj = 1;
            for (int i = 0; i != typesAndValues.length; i++) {
                if (obj != null) {
                    obj = null;
                } else {
                    stringBuffer.append('+');
                }
                appendTypeAndValue(stringBuffer, typesAndValues[i], hashtable);
            }
        } else if (rdn.getFirst() != null) {
            appendTypeAndValue(stringBuffer, rdn.getFirst(), hashtable);
        }
    }

    public static void appendTypeAndValue(StringBuffer stringBuffer, AttributeTypeAndValue attributeTypeAndValue, Hashtable hashtable) {
        String str = (String) hashtable.get(attributeTypeAndValue.getType());
        if (str == null) {
            str = attributeTypeAndValue.getType().getId();
        }
        stringBuffer.append(str);
        stringBuffer.append('=');
        stringBuffer.append(valueToString(attributeTypeAndValue.getValue()));
    }

    private static boolean atvAreEqual(AttributeTypeAndValue attributeTypeAndValue, AttributeTypeAndValue attributeTypeAndValue2) {
        if (attributeTypeAndValue == attributeTypeAndValue2) {
            return true;
        }
        if (attributeTypeAndValue != null) {
            if (attributeTypeAndValue2 != null) {
                return attributeTypeAndValue.getType().equals(attributeTypeAndValue2.getType()) && canonicalString(attributeTypeAndValue.getValue()).equals(canonicalString(attributeTypeAndValue2.getValue()));
            }
        }
        return false;
    }

    public static String canonicalString(ASN1Encodable aSN1Encodable) {
        return canonicalize(valueToString(aSN1Encodable));
    }

    public static String canonicalize(String str) {
        int i = 0;
        if (str.length() > 0 && str.charAt(0) == '#') {
            ASN1Primitive decodeObject = decodeObject(str);
            if (decodeObject instanceof ASN1String) {
                str = ((ASN1String) decodeObject).getString();
            }
        }
        str = Strings.toLowerCase(str);
        int length = str.length();
        if (length < 2) {
            return str;
        }
        length--;
        while (i < length && str.charAt(i) == IOUtils.DIR_SEPARATOR_WINDOWS && str.charAt(i + 1) == ' ') {
            i += 2;
        }
        int i2 = i + 1;
        int i3 = length;
        while (i3 > i2 && str.charAt(i3 - 1) == IOUtils.DIR_SEPARATOR_WINDOWS && str.charAt(i3) == ' ') {
            i3 -= 2;
        }
        if (i > 0 || i3 < length) {
            str = str.substring(i, i3 + 1);
        }
        return stripInternalSpaces(str);
    }

    private static int convertHex(char c) {
        if ('0' <= c && c <= '9') {
            return c - 48;
        }
        int i = ('a' > c || c > 'f') ? c - 65 : c - 97;
        return i + 10;
    }

    public static ASN1ObjectIdentifier decodeAttrName(String str, Hashtable hashtable) {
        if (Strings.toUpperCase(str).startsWith("OID.")) {
            return new ASN1ObjectIdentifier(str.substring(4));
        }
        if (str.charAt(0) >= '0' && str.charAt(0) <= '9') {
            return new ASN1ObjectIdentifier(str);
        }
        ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) hashtable.get(Strings.toLowerCase(str));
        if (aSN1ObjectIdentifier != null) {
            return aSN1ObjectIdentifier;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown object id - ");
        stringBuilder.append(str);
        stringBuilder.append(" - passed to distinguished name");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private static ASN1Primitive decodeObject(String str) {
        try {
            return ASN1Primitive.fromByteArray(Hex.decodeStrict(str, 1, str.length() - 1));
        } catch (IOException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unknown encoding in name: ");
            stringBuilder.append(e);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public static String[] findAttrNamesForOID(ASN1ObjectIdentifier aSN1ObjectIdentifier, Hashtable hashtable) {
        Enumeration elements = hashtable.elements();
        int i = 0;
        int i2 = 0;
        while (elements.hasMoreElements()) {
            if (aSN1ObjectIdentifier.equals(elements.nextElement())) {
                i2++;
            }
        }
        String[] strArr = new String[i2];
        Enumeration keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            String str = (String) keys.nextElement();
            if (aSN1ObjectIdentifier.equals(hashtable.get(str))) {
                int i3 = i + 1;
                strArr[i] = str;
                i = i3;
            }
        }
        return strArr;
    }

    private static boolean isHexDigit(char c) {
        return ('0' <= c && c <= '9') || (('a' <= c && c <= 'f') || ('A' <= c && c <= 'F'));
    }

    public static boolean rDNAreEqual(RDN rdn, RDN rdn2) {
        if (rdn.size() != rdn2.size()) {
            return false;
        }
        AttributeTypeAndValue[] typesAndValues = rdn.getTypesAndValues();
        AttributeTypeAndValue[] typesAndValues2 = rdn2.getTypesAndValues();
        if (typesAndValues.length != typesAndValues2.length) {
            return false;
        }
        for (int i = 0; i != typesAndValues.length; i++) {
            if (!atvAreEqual(typesAndValues[i], typesAndValues2[i])) {
                return false;
            }
        }
        return true;
    }

    public static RDN[] rDNsFromString(String str, X500NameStyle x500NameStyle) {
        X500NameTokenizer x500NameTokenizer = new X500NameTokenizer(str);
        X500NameBuilder x500NameBuilder = new X500NameBuilder(x500NameStyle);
        while (x500NameTokenizer.hasMoreTokens()) {
            String nextToken = x500NameTokenizer.nextToken();
            String str2 = "badly formatted directory string";
            if (nextToken.indexOf(43) > 0) {
                X500NameTokenizer x500NameTokenizer2 = new X500NameTokenizer(nextToken, '+');
                X500NameTokenizer x500NameTokenizer3 = new X500NameTokenizer(x500NameTokenizer2.nextToken(), '=');
                String nextToken2 = x500NameTokenizer3.nextToken();
                if (x500NameTokenizer3.hasMoreTokens()) {
                    nextToken = x500NameTokenizer3.nextToken();
                    ASN1ObjectIdentifier attrNameToOID = x500NameStyle.attrNameToOID(nextToken2.trim());
                    if (x500NameTokenizer2.hasMoreTokens()) {
                        Vector vector = new Vector();
                        Vector vector2 = new Vector();
                        while (true) {
                            Object attrNameToOID2;
                            vector.addElement(attrNameToOID2);
                            vector2.addElement(unescape(nextToken));
                            if (!x500NameTokenizer2.hasMoreTokens()) {
                                break;
                            }
                            x500NameTokenizer3 = new X500NameTokenizer(x500NameTokenizer2.nextToken(), '=');
                            nextToken2 = x500NameTokenizer3.nextToken();
                            if (x500NameTokenizer3.hasMoreTokens()) {
                                nextToken = x500NameTokenizer3.nextToken();
                                attrNameToOID2 = x500NameStyle.attrNameToOID(nextToken2.trim());
                            } else {
                                throw new IllegalArgumentException(str2);
                            }
                        }
                        x500NameBuilder.addMultiValuedRDN(toOIDArray(vector), toValueArray(vector2));
                    } else {
                        x500NameBuilder.addRDN(attrNameToOID, unescape(nextToken));
                    }
                } else {
                    throw new IllegalArgumentException(str2);
                }
            }
            X500NameTokenizer x500NameTokenizer4 = new X500NameTokenizer(nextToken, '=');
            nextToken = x500NameTokenizer4.nextToken();
            if (x500NameTokenizer4.hasMoreTokens()) {
                x500NameBuilder.addRDN(x500NameStyle.attrNameToOID(nextToken.trim()), unescape(x500NameTokenizer4.nextToken()));
            } else {
                throw new IllegalArgumentException(str2);
            }
        }
        return x500NameBuilder.build().getRDNs();
    }

    public static String stripInternalSpaces(String str) {
        if (str.indexOf(ConstantUtils.PLACEHOLDER_STR_TWO) < 0) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        char charAt = str.charAt(0);
        stringBuffer.append(charAt);
        for (int i = 1; i < str.length(); i++) {
            char charAt2 = str.charAt(i);
            if (charAt != ' ' || charAt2 != ' ') {
                stringBuffer.append(charAt2);
                charAt = charAt2;
            }
        }
        return stringBuffer.toString();
    }

    private static ASN1ObjectIdentifier[] toOIDArray(Vector vector) {
        ASN1ObjectIdentifier[] aSN1ObjectIdentifierArr = new ASN1ObjectIdentifier[vector.size()];
        for (int i = 0; i != aSN1ObjectIdentifierArr.length; i++) {
            aSN1ObjectIdentifierArr[i] = (ASN1ObjectIdentifier) vector.elementAt(i);
        }
        return aSN1ObjectIdentifierArr;
    }

    private static String[] toValueArray(Vector vector) {
        String[] strArr = new String[vector.size()];
        for (int i = 0; i != strArr.length; i++) {
            strArr[i] = (String) vector.elementAt(i);
        }
        return strArr;
    }

    private static String unescape(String str) {
        if (str.length() != 0) {
            if (str.indexOf(92) >= 0 || str.indexOf(34) >= 0) {
                int i;
                char[] toCharArray = str.toCharArray();
                StringBuffer stringBuffer = new StringBuffer(str.length());
                if (toCharArray[0] == IOUtils.DIR_SEPARATOR_WINDOWS && toCharArray[1] == '#') {
                    i = 2;
                    stringBuffer.append("\\#");
                } else {
                    i = 0;
                }
                Object obj = null;
                int i2 = 0;
                int i3 = 0;
                Object obj2 = null;
                char c = '\u0000';
                for (i = 
/*
Method generation error in method: org.bouncycastle.asn1.x500.style.IETFUtils.unescape(java.lang.String):java.lang.String
jadx.core.utils.exceptions.CodegenException: Error generate insn: PHI: (r4_4 'i' int) = (r4_2 'i' int), (r4_3 'i' int) binds: {(r4_2 'i' int)=B:11:0x0031, (r4_3 'i' int)=B:12:0x0038} in method: org.bouncycastle.asn1.x500.style.IETFUtils.unescape(java.lang.String):java.lang.String
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:226)
	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:184)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:61)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:118)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:57)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:118)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:57)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:187)
	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:330)
	at jadx.core.codegen.ClassGen.addMethods(ClassGen.java:267)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:230)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:85)
	at jadx.core.codegen.CodeGen.visit(CodeGen.java:19)
	at jadx.core.ProcessClass.process(ProcessClass.java:40)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: jadx.core.utils.exceptions.CodegenException: PHI can be used only in fallback mode
	at jadx.core.codegen.InsnGen.fallbackOnlyInsn(InsnGen.java:530)
	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:514)
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:220)
	... 27 more

*/

                public static ASN1Encodable valueFromHexString(String str, int i) throws IOException {
                    byte[] bArr = new byte[((str.length() - i) / 2)];
                    for (int i2 = 0; i2 != bArr.length; i2++) {
                        int i3 = (i2 * 2) + i;
                        char charAt = str.charAt(i3);
                        int convertHex = convertHex(charAt) << 4;
                        bArr[i2] = (byte) (convertHex(str.charAt(i3 + 1)) | convertHex);
                    }
                    return ASN1Primitive.fromByteArray(bArr);
                }

                public static java.lang.String valueToString(org.bouncycastle.asn1.ASN1Encodable r8) {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r0 = new java.lang.StringBuffer;
                    r0.<init>();
                    r1 = r8 instanceof org.bouncycastle.asn1.ASN1String;
                    r2 = 35;
                    r3 = 92;
                    r4 = 0;
                    if (r1 == 0) goto L_0x002b;
                L_0x000e:
                    r1 = r8 instanceof org.bouncycastle.asn1.DERUniversalString;
                    if (r1 != 0) goto L_0x002b;
                L_0x0012:
                    r8 = (org.bouncycastle.asn1.ASN1String) r8;
                    r8 = r8.getString();
                    r1 = r8.length();
                    if (r1 <= 0) goto L_0x0027;
                L_0x001e:
                    r1 = r8.charAt(r4);
                    if (r1 != r2) goto L_0x0027;
                L_0x0024:
                    r0.append(r3);
                L_0x0027:
                    r0.append(r8);
                    goto L_0x003f;
                L_0x002b:
                    r0.append(r2);	 Catch:{ IOException -> 0x00af }
                    r8 = r8.toASN1Primitive();	 Catch:{ IOException -> 0x00af }
                    r1 = "DER";	 Catch:{ IOException -> 0x00af }
                    r8 = r8.getEncoded(r1);	 Catch:{ IOException -> 0x00af }
                    r8 = org.bouncycastle.util.encoders.Hex.toHexString(r8);	 Catch:{ IOException -> 0x00af }
                    r0.append(r8);	 Catch:{ IOException -> 0x00af }
                L_0x003f:
                    r8 = r0.length();
                    r1 = r0.length();
                    r5 = 1;
                    r6 = 2;
                    if (r1 < r6) goto L_0x0058;
                L_0x004b:
                    r1 = r0.charAt(r4);
                    if (r1 != r3) goto L_0x0058;
                L_0x0051:
                    r1 = r0.charAt(r5);
                    if (r1 != r2) goto L_0x0058;
                L_0x0057:
                    goto L_0x0059;
                L_0x0058:
                    r6 = 0;
                L_0x0059:
                    r1 = "\\";
                    if (r6 == r8) goto L_0x007d;
                L_0x005d:
                    r2 = r0.charAt(r6);
                    r7 = 34;
                    if (r2 == r7) goto L_0x0075;
                L_0x0065:
                    if (r2 == r3) goto L_0x0075;
                L_0x0067:
                    r7 = 43;
                    if (r2 == r7) goto L_0x0075;
                L_0x006b:
                    r7 = 44;
                    if (r2 == r7) goto L_0x0075;
                L_0x006f:
                    switch(r2) {
                        case 59: goto L_0x0075;
                        case 60: goto L_0x0075;
                        case 61: goto L_0x0075;
                        case 62: goto L_0x0075;
                        default: goto L_0x0072;
                    };
                L_0x0072:
                    r6 = r6 + 1;
                    goto L_0x0059;
                L_0x0075:
                    r0.insert(r6, r1);
                    r6 = r6 + 2;
                    r8 = r8 + 1;
                    goto L_0x0059;
                L_0x007d:
                    r8 = r0.length();
                    r2 = 32;
                    if (r8 <= 0) goto L_0x0097;
                L_0x0085:
                    r8 = r0.length();
                    if (r8 <= r4) goto L_0x0097;
                L_0x008b:
                    r8 = r0.charAt(r4);
                    if (r8 != r2) goto L_0x0097;
                L_0x0091:
                    r0.insert(r4, r1);
                    r4 = r4 + 2;
                    goto L_0x0085;
                L_0x0097:
                    r8 = r0.length();
                    r8 = r8 - r5;
                L_0x009c:
                    if (r8 < 0) goto L_0x00aa;
                L_0x009e:
                    r1 = r0.charAt(r8);
                    if (r1 != r2) goto L_0x00aa;
                L_0x00a4:
                    r0.insert(r8, r3);
                    r8 = r8 + -1;
                    goto L_0x009c;
                L_0x00aa:
                    r8 = r0.toString();
                    return r8;
                L_0x00af:
                    r8 = new java.lang.IllegalArgumentException;
                    r0 = "Other value has no encoded form";
                    r8.<init>(r0);
                    goto L_0x00b8;
                L_0x00b7:
                    throw r8;
                L_0x00b8:
                    goto L_0x00b7;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x500.style.IETFUtils.valueToString(org.bouncycastle.asn1.ASN1Encodable):java.lang.String");
                }
            }
