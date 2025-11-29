package org.bouncycastle.asn1;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

public class ASN1GeneralizedTime extends ASN1Primitive {
    protected byte[] time;

    public ASN1GeneralizedTime(String str) {
        this.time = Strings.toByteArray(str);
        try {
            getDate();
        } catch (ParseException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("invalid date string: ");
            stringBuilder.append(e.getMessage());
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public ASN1GeneralizedTime(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'", DateUtil.EN_Locale);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.time = Strings.toByteArray(simpleDateFormat.format(date));
    }

    public ASN1GeneralizedTime(Date date, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'", locale);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.time = Strings.toByteArray(simpleDateFormat.format(date));
    }

    ASN1GeneralizedTime(byte[] bArr) {
        if (bArr.length >= 4) {
            this.time = bArr;
            if (!isDigit(0) || !isDigit(1) || !isDigit(2) || !isDigit(3)) {
                throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
            }
            return;
        }
        throw new IllegalArgumentException("GeneralizedTime string too short");
    }

    private SimpleDateFormat calculateGMTDateFormat() {
        SimpleDateFormat simpleDateFormat = hasFractionalSeconds() ? new SimpleDateFormat("yyyyMMddHHmmss.SSSz") : hasSeconds() ? new SimpleDateFormat("yyyyMMddHHmmssz") : hasMinutes() ? new SimpleDateFormat("yyyyMMddHHmmz") : new SimpleDateFormat("yyyyMMddHHz");
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return simpleDateFormat;
    }

    private java.lang.String calculateGMTOffset(java.lang.String r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = ":";
        r1 = "GMT";
        r2 = java.util.TimeZone.getDefault();
        r3 = r2.getRawOffset();
        r4 = "+";
        if (r3 >= 0) goto L_0x0014;
    L_0x0010:
        r3 = -r3;
        r5 = "-";
        goto L_0x0015;
    L_0x0014:
        r5 = r4;
    L_0x0015:
        r6 = 3600000; // 0x36ee80 float:5.044674E-39 double:1.7786363E-317;
        r6 = r3 / r6;
        r7 = r6 * 60;
        r7 = r7 * 60;
        r7 = r7 * 1000;
        r3 = r3 - r7;
        r7 = 60000; // 0xea60 float:8.4078E-41 double:2.9644E-319;
        r3 = r3 / r7;
        r7 = r2.useDaylightTime();	 Catch:{ ParseException -> 0x0070 }
        if (r7 == 0) goto L_0x0070;	 Catch:{ ParseException -> 0x0070 }
    L_0x002b:
        r7 = r9.hasFractionalSeconds();	 Catch:{ ParseException -> 0x0070 }
        if (r7 == 0) goto L_0x0035;	 Catch:{ ParseException -> 0x0070 }
    L_0x0031:
        r10 = r9.pruneFractionalSeconds(r10);	 Catch:{ ParseException -> 0x0070 }
    L_0x0035:
        r7 = r9.calculateGMTDateFormat();	 Catch:{ ParseException -> 0x0070 }
        r8 = new java.lang.StringBuilder;	 Catch:{ ParseException -> 0x0070 }
        r8.<init>();	 Catch:{ ParseException -> 0x0070 }
        r8.append(r10);	 Catch:{ ParseException -> 0x0070 }
        r8.append(r1);	 Catch:{ ParseException -> 0x0070 }
        r8.append(r5);	 Catch:{ ParseException -> 0x0070 }
        r10 = r9.convert(r6);	 Catch:{ ParseException -> 0x0070 }
        r8.append(r10);	 Catch:{ ParseException -> 0x0070 }
        r8.append(r0);	 Catch:{ ParseException -> 0x0070 }
        r10 = r9.convert(r3);	 Catch:{ ParseException -> 0x0070 }
        r8.append(r10);	 Catch:{ ParseException -> 0x0070 }
        r10 = r8.toString();	 Catch:{ ParseException -> 0x0070 }
        r10 = r7.parse(r10);	 Catch:{ ParseException -> 0x0070 }
        r10 = r2.inDaylightTime(r10);	 Catch:{ ParseException -> 0x0070 }
        if (r10 == 0) goto L_0x0070;	 Catch:{ ParseException -> 0x0070 }
    L_0x0066:
        r10 = r5.equals(r4);	 Catch:{ ParseException -> 0x0070 }
        if (r10 == 0) goto L_0x006e;
    L_0x006c:
        r10 = 1;
        goto L_0x006f;
    L_0x006e:
        r10 = -1;
    L_0x006f:
        r6 = r6 + r10;
    L_0x0070:
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r10.append(r1);
        r10.append(r5);
        r1 = r9.convert(r6);
        r10.append(r1);
        r10.append(r0);
        r0 = r9.convert(r3);
        r10.append(r0);
        r10 = r10.toString();
        return r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.ASN1GeneralizedTime.calculateGMTOffset(java.lang.String):java.lang.String");
    }

    private String convert(int i) {
        if (i >= 10) {
            return Integer.toString(i);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("0");
        stringBuilder.append(i);
        return stringBuilder.toString();
    }

    public static ASN1GeneralizedTime getInstance(Object obj) {
        if (obj != null) {
            if (!(obj instanceof ASN1GeneralizedTime)) {
                StringBuilder stringBuilder;
                if (obj instanceof byte[]) {
                    try {
                        return (ASN1GeneralizedTime) ASN1Primitive.fromByteArray((byte[]) obj);
                    } catch (Exception e) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("encoding error in getInstance: ");
                        stringBuilder.append(e.toString());
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("illegal object in getInstance: ");
                stringBuilder.append(obj.getClass().getName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return (ASN1GeneralizedTime) obj;
    }

    public static ASN1GeneralizedTime getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        ASN1Primitive object = aSN1TaggedObject.getObject();
        if (!z) {
            if (!(object instanceof ASN1GeneralizedTime)) {
                return new ASN1GeneralizedTime(ASN1OctetString.getInstance(object).getOctets());
            }
        }
        return getInstance(object);
    }

    private boolean isDigit(int i) {
        byte[] bArr = this.time;
        return bArr.length > i && bArr[i] >= TarConstants.LF_NORMAL && bArr[i] <= (byte) 57;
    }

    private String pruneFractionalSeconds(String str) {
        StringBuilder stringBuilder;
        String substring = str.substring(14);
        int i = 1;
        while (i < substring.length()) {
            char charAt = substring.charAt(i);
            if ('0' > charAt) {
                break;
            } else if (charAt > '9') {
                break;
            } else {
                i++;
            }
        }
        int i2 = i - 1;
        if (i2 > 3) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(substring.substring(0, 4));
            stringBuilder.append(substring.substring(i));
            substring = stringBuilder.toString();
            stringBuilder = new StringBuilder();
        } else if (i2 == 1) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(substring.substring(0, i));
            stringBuilder.append("00");
            stringBuilder.append(substring.substring(i));
            substring = stringBuilder.toString();
            stringBuilder = new StringBuilder();
        } else if (i2 != 2) {
            return str;
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(substring.substring(0, i));
            stringBuilder.append("0");
            stringBuilder.append(substring.substring(i));
            substring = stringBuilder.toString();
            stringBuilder = new StringBuilder();
        }
        stringBuilder.append(str.substring(0, 14));
        stringBuilder.append(substring);
        return stringBuilder.toString();
    }

    boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        return !(aSN1Primitive instanceof ASN1GeneralizedTime) ? false : Arrays.areEqual(this.time, ((ASN1GeneralizedTime) aSN1Primitive).time);
    }

    void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException {
        aSN1OutputStream.writeEncoded(z, 24, this.time);
    }

    int encodedLength() {
        int length = this.time.length;
        return (StreamUtil.calculateBodyLength(length) + 1) + length;
    }

    public Date getDate() throws ParseException {
        SimpleDateFormat simpleDateFormat;
        String fromByteArray = Strings.fromByteArray(this.time);
        String str = "Z";
        if (fromByteArray.endsWith(str)) {
            simpleDateFormat = hasFractionalSeconds() ? new SimpleDateFormat("yyyyMMddHHmmss.SSS'Z'") : hasSeconds() ? new SimpleDateFormat("yyyyMMddHHmmss'Z'") : hasMinutes() ? new SimpleDateFormat("yyyyMMddHHmm'Z'") : new SimpleDateFormat("yyyyMMddHH'Z'");
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, str));
        } else {
            if (fromByteArray.indexOf(45) <= 0) {
                if (fromByteArray.indexOf(43) <= 0) {
                    SimpleDateFormat simpleDateFormat2 = hasFractionalSeconds() ? new SimpleDateFormat("yyyyMMddHHmmss.SSS") : hasSeconds() ? new SimpleDateFormat("yyyyMMddHHmmss") : hasMinutes() ? new SimpleDateFormat("yyyyMMddHHmm") : new SimpleDateFormat("yyyyMMddHH");
                    simpleDateFormat = simpleDateFormat2;
                    simpleDateFormat.setTimeZone(new SimpleTimeZone(0, TimeZone.getDefault().getID()));
                }
            }
            fromByteArray = getTime();
            simpleDateFormat = calculateGMTDateFormat();
        }
        if (hasFractionalSeconds()) {
            fromByteArray = pruneFractionalSeconds(fromByteArray);
        }
        return DateUtil.epochAdjust(simpleDateFormat.parse(fromByteArray));
    }

    public String getTime() {
        String fromByteArray = Strings.fromByteArray(this.time);
        if (fromByteArray.charAt(fromByteArray.length() - 1) == Matrix.MATRIX_TYPE_ZERO) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(fromByteArray.substring(0, fromByteArray.length() - 1));
            stringBuilder.append("GMT+00:00");
            return stringBuilder.toString();
        }
        int length = fromByteArray.length() - 6;
        char charAt = fromByteArray.charAt(length);
        String str = "GMT";
        if ((charAt == '-' || charAt == '+') && fromByteArray.indexOf(str) == length - 3) {
            return fromByteArray;
        }
        StringBuilder stringBuilder2;
        length = fromByteArray.length() - 5;
        charAt = fromByteArray.charAt(length);
        if (charAt != '-') {
            if (charAt != '+') {
                length = fromByteArray.length() - 3;
                charAt = fromByteArray.charAt(length);
                if (charAt != '-') {
                    if (charAt != '+') {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(fromByteArray);
                        stringBuilder.append(calculateGMTOffset(fromByteArray));
                        return stringBuilder.toString();
                    }
                }
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(fromByteArray.substring(0, length));
                stringBuilder2.append(str);
                stringBuilder2.append(fromByteArray.substring(length));
                stringBuilder2.append(":00");
                return stringBuilder2.toString();
            }
        }
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(fromByteArray.substring(0, length));
        stringBuilder2.append(str);
        int i = length + 3;
        stringBuilder2.append(fromByteArray.substring(length, i));
        stringBuilder2.append(":");
        stringBuilder2.append(fromByteArray.substring(i));
        return stringBuilder2.toString();
    }

    public String getTimeString() {
        return Strings.fromByteArray(this.time);
    }

    protected boolean hasFractionalSeconds() {
        int i = 0;
        while (true) {
            byte[] bArr = this.time;
            if (i == bArr.length) {
                return false;
            }
            if (bArr[i] == (byte) 46 && i == 14) {
                return true;
            }
            i++;
        }
    }

    protected boolean hasMinutes() {
        return isDigit(10) && isDigit(11);
    }

    protected boolean hasSeconds() {
        return isDigit(12) && isDigit(13);
    }

    public int hashCode() {
        return Arrays.hashCode(this.time);
    }

    boolean isConstructed() {
        return false;
    }

    ASN1Primitive toDERObject() {
        return new DERGeneralizedTime(this.time);
    }

    ASN1Primitive toDLObject() {
        return new DERGeneralizedTime(this.time);
    }
}
