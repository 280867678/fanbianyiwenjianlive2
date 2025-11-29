package org.bouncycastle.asn1;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

public class ASN1UTCTime extends ASN1Primitive {
    private byte[] time;

    public ASN1UTCTime(String str) {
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

    public ASN1UTCTime(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'", DateUtil.EN_Locale);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.time = Strings.toByteArray(simpleDateFormat.format(date));
    }

    public ASN1UTCTime(Date date, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'", locale);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.time = Strings.toByteArray(simpleDateFormat.format(date));
    }

    ASN1UTCTime(byte[] bArr) {
        if (bArr.length >= 2) {
            this.time = bArr;
            if (!isDigit(0) || !isDigit(1)) {
                throw new IllegalArgumentException("illegal characters in UTCTime string");
            }
            return;
        }
        throw new IllegalArgumentException("UTCTime string too short");
    }

    public static ASN1UTCTime getInstance(Object obj) {
        StringBuilder stringBuilder;
        if (obj != null) {
            if (!(obj instanceof ASN1UTCTime)) {
                if (obj instanceof byte[]) {
                    try {
                        return (ASN1UTCTime) ASN1Primitive.fromByteArray((byte[]) obj);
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
        return (ASN1UTCTime) obj;
    }

    public static ASN1UTCTime getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        ASN1Primitive object = aSN1TaggedObject.getObject();
        if (!z) {
            if (!(object instanceof ASN1UTCTime)) {
                return new ASN1UTCTime(ASN1OctetString.getInstance(object).getOctets());
            }
        }
        return getInstance(object);
    }

    private boolean isDigit(int i) {
        byte[] bArr = this.time;
        return bArr.length > i && bArr[i] >= TarConstants.LF_NORMAL && bArr[i] <= (byte) 57;
    }

    boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        return !(aSN1Primitive instanceof ASN1UTCTime) ? false : Arrays.areEqual(this.time, ((ASN1UTCTime) aSN1Primitive).time);
    }

    void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException {
        aSN1OutputStream.writeEncoded(z, 23, this.time);
    }

    int encodedLength() {
        int length = this.time.length;
        return (StreamUtil.calculateBodyLength(length) + 1) + length;
    }

    public Date getAdjustedDate() throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz");
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return DateUtil.epochAdjust(simpleDateFormat.parse(getAdjustedTime()));
    }

    public String getAdjustedTime() {
        StringBuilder stringBuilder;
        String str;
        String time = getTime();
        if (time.charAt(0) < '5') {
            stringBuilder = new StringBuilder();
            str = "20";
        } else {
            stringBuilder = new StringBuilder();
            str = "19";
        }
        stringBuilder.append(str);
        stringBuilder.append(time);
        return stringBuilder.toString();
    }

    public Date getDate() throws ParseException {
        return DateUtil.epochAdjust(new SimpleDateFormat("yyMMddHHmmssz").parse(getTime()));
    }

    public String getTime() {
        StringBuilder stringBuilder;
        String fromByteArray = Strings.fromByteArray(this.time);
        if (fromByteArray.indexOf(45) >= 0 || fromByteArray.indexOf(43) >= 0) {
            int indexOf = fromByteArray.indexOf(45);
            if (indexOf < 0) {
                indexOf = fromByteArray.indexOf(43);
            }
            if (indexOf == fromByteArray.length() - 3) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(fromByteArray);
                stringBuilder2.append("00");
                fromByteArray = stringBuilder2.toString();
            }
            String str = ":";
            if (indexOf == 10) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(fromByteArray.substring(0, 10));
                stringBuilder.append("00GMT");
                stringBuilder.append(fromByteArray.substring(10, 13));
                stringBuilder.append(str);
                fromByteArray = fromByteArray.substring(13, 15);
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(fromByteArray.substring(0, 12));
                stringBuilder.append("GMT");
                stringBuilder.append(fromByteArray.substring(12, 15));
                stringBuilder.append(str);
                fromByteArray = fromByteArray.substring(15, 17);
            }
        } else if (fromByteArray.length() == 11) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(fromByteArray.substring(0, 10));
            fromByteArray = "00GMT+00:00";
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(fromByteArray.substring(0, 12));
            fromByteArray = "GMT+00:00";
        }
        stringBuilder.append(fromByteArray);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return Arrays.hashCode(this.time);
    }

    boolean isConstructed() {
        return false;
    }

    public String toString() {
        return Strings.fromByteArray(this.time);
    }
}
