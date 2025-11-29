package org.fourthline.cling.model.types;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class DateTimeDatatype extends AbstractDatatype<Calendar> {
    protected String[] readFormats;
    protected String writeFormat;

    public DateTimeDatatype(String[] strArr, String str) {
        this.readFormats = strArr;
        this.writeFormat = str;
    }

    public Calendar valueOf(String str) throws InvalidValueException {
        if (str.equals("")) {
            return null;
        }
        Date dateValue = getDateValue(str, this.readFormats);
        if (dateValue != null) {
            str = Calendar.getInstance(getTimeZone());
            str.setTime(dateValue);
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can't parse date/time from: ");
        stringBuilder.append(str);
        throw new InvalidValueException(stringBuilder.toString());
    }

    public String getString(Calendar calendar) throws InvalidValueException {
        if (calendar == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.writeFormat);
        simpleDateFormat.setTimeZone(getTimeZone());
        return simpleDateFormat.format(calendar.getTime());
    }

    protected String normalizeTimeZone(String str) {
        StringBuilder stringBuilder;
        if (str.endsWith("Z")) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str.substring(0, str.length() - 1));
            stringBuilder.append("+0000");
            return stringBuilder.toString();
        } else if (str.length() <= 7 || str.charAt(str.length() - 3) != ':') {
            return str;
        } else {
            if (str.charAt(str.length() - 6) != '-' && str.charAt(str.length() - 6) != '+') {
                return str;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(str.substring(0, str.length() - 3));
            stringBuilder.append(str.substring(str.length() - 2));
            return stringBuilder.toString();
        }
    }

    protected java.util.Date getDateValue(java.lang.String r6, java.lang.String[] r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r6 = r5.normalizeTimeZone(r6);
        r0 = r7.length;
        r1 = 0;
        r2 = 0;
    L_0x0007:
        if (r2 >= r0) goto L_0x001e;
    L_0x0009:
        r3 = r7[r2];
        r4 = new java.text.SimpleDateFormat;
        r4.<init>(r3);
        r3 = r5.getTimeZone();
        r4.setTimeZone(r3);
        r1 = r4.parse(r6);	 Catch:{ ParseException -> 0x001b }
    L_0x001b:
        r2 = r2 + 1;
        goto L_0x0007;
    L_0x001e:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.types.DateTimeDatatype.getDateValue(java.lang.String, java.lang.String[]):java.util.Date");
    }

    protected TimeZone getTimeZone() {
        return TimeZone.getDefault();
    }
}
