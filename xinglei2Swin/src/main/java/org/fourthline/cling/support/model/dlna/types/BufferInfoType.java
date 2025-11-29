package org.fourthline.cling.support.model.dlna.types;

import java.util.regex.Pattern;

public class BufferInfoType {
    static final Pattern pattern = Pattern.compile("^dejitter=(\\d{1,10})(;CDB=(\\d{1,10});BTM=(0|1|2))?(;TD=(\\d{1,10}))?(;BFR=(0|1))?$", 2);
    private CodedDataBuffer cdb;
    private Long dejitterSize;
    private Boolean fullnessReports;
    private Long targetDuration;

    public BufferInfoType(Long l) {
        this.dejitterSize = l;
    }

    public BufferInfoType(Long l, CodedDataBuffer codedDataBuffer, Long l2, Boolean bool) {
        this.dejitterSize = l;
        this.cdb = codedDataBuffer;
        this.targetDuration = l2;
        this.fullnessReports = bool;
    }

    public static org.fourthline.cling.support.model.dlna.types.BufferInfoType valueOf(java.lang.String r7) throws org.fourthline.cling.model.types.InvalidValueException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = pattern;
        r0 = r0.matcher(r7);
        r1 = r0.matches();
        if (r1 == 0) goto L_0x0077;
    L_0x000c:
        r1 = 1;
        r1 = r0.group(r1);	 Catch:{ NumberFormatException -> 0x0077 }
        r1 = java.lang.Long.parseLong(r1);	 Catch:{ NumberFormatException -> 0x0077 }
        r1 = java.lang.Long.valueOf(r1);	 Catch:{ NumberFormatException -> 0x0077 }
        r2 = 2;	 Catch:{ NumberFormatException -> 0x0077 }
        r2 = r0.group(r2);	 Catch:{ NumberFormatException -> 0x0077 }
        r3 = 0;	 Catch:{ NumberFormatException -> 0x0077 }
        if (r2 == 0) goto L_0x0043;	 Catch:{ NumberFormatException -> 0x0077 }
    L_0x0021:
        r2 = new org.fourthline.cling.support.model.dlna.types.CodedDataBuffer;	 Catch:{ NumberFormatException -> 0x0077 }
        r4 = 3;	 Catch:{ NumberFormatException -> 0x0077 }
        r4 = r0.group(r4);	 Catch:{ NumberFormatException -> 0x0077 }
        r4 = java.lang.Long.parseLong(r4);	 Catch:{ NumberFormatException -> 0x0077 }
        r4 = java.lang.Long.valueOf(r4);	 Catch:{ NumberFormatException -> 0x0077 }
        r5 = org.fourthline.cling.support.model.dlna.types.CodedDataBuffer.TransferMechanism.values();	 Catch:{ NumberFormatException -> 0x0077 }
        r6 = 4;	 Catch:{ NumberFormatException -> 0x0077 }
        r6 = r0.group(r6);	 Catch:{ NumberFormatException -> 0x0077 }
        r6 = java.lang.Integer.parseInt(r6);	 Catch:{ NumberFormatException -> 0x0077 }
        r5 = r5[r6];	 Catch:{ NumberFormatException -> 0x0077 }
        r2.<init>(r4, r5);	 Catch:{ NumberFormatException -> 0x0077 }
        goto L_0x0044;	 Catch:{ NumberFormatException -> 0x0077 }
    L_0x0043:
        r2 = r3;	 Catch:{ NumberFormatException -> 0x0077 }
    L_0x0044:
        r4 = 5;	 Catch:{ NumberFormatException -> 0x0077 }
        r4 = r0.group(r4);	 Catch:{ NumberFormatException -> 0x0077 }
        if (r4 == 0) goto L_0x0059;	 Catch:{ NumberFormatException -> 0x0077 }
    L_0x004b:
        r4 = 6;	 Catch:{ NumberFormatException -> 0x0077 }
        r4 = r0.group(r4);	 Catch:{ NumberFormatException -> 0x0077 }
        r4 = java.lang.Long.parseLong(r4);	 Catch:{ NumberFormatException -> 0x0077 }
        r4 = java.lang.Long.valueOf(r4);	 Catch:{ NumberFormatException -> 0x0077 }
        goto L_0x005a;	 Catch:{ NumberFormatException -> 0x0077 }
    L_0x0059:
        r4 = r3;	 Catch:{ NumberFormatException -> 0x0077 }
    L_0x005a:
        r5 = 7;	 Catch:{ NumberFormatException -> 0x0077 }
        r5 = r0.group(r5);	 Catch:{ NumberFormatException -> 0x0077 }
        if (r5 == 0) goto L_0x0071;	 Catch:{ NumberFormatException -> 0x0077 }
    L_0x0061:
        r3 = 8;	 Catch:{ NumberFormatException -> 0x0077 }
        r0 = r0.group(r3);	 Catch:{ NumberFormatException -> 0x0077 }
        r3 = "1";	 Catch:{ NumberFormatException -> 0x0077 }
        r0 = r0.equals(r3);	 Catch:{ NumberFormatException -> 0x0077 }
        r3 = java.lang.Boolean.valueOf(r0);	 Catch:{ NumberFormatException -> 0x0077 }
    L_0x0071:
        r0 = new org.fourthline.cling.support.model.dlna.types.BufferInfoType;	 Catch:{ NumberFormatException -> 0x0077 }
        r0.<init>(r1, r2, r4, r3);	 Catch:{ NumberFormatException -> 0x0077 }
        return r0;
    L_0x0077:
        r0 = new org.fourthline.cling.model.types.InvalidValueException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Can't parse BufferInfoType: ";
        r1.append(r2);
        r1.append(r7);
        r7 = r1.toString();
        r0.<init>(r7);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.types.BufferInfoType.valueOf(java.lang.String):org.fourthline.cling.support.model.dlna.types.BufferInfoType");
    }

    public String getString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("dejitter=");
        stringBuilder.append(this.dejitterSize.toString());
        String stringBuilder2 = stringBuilder.toString();
        if (this.cdb != null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(";CDB=");
            stringBuilder3.append(this.cdb.getSize().toString());
            stringBuilder3.append(";BTM=");
            stringBuilder3.append(this.cdb.getTranfer().ordinal());
            stringBuilder2 = stringBuilder3.toString();
        }
        if (this.targetDuration != null) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(";TD=");
            stringBuilder3.append(this.targetDuration.toString());
            stringBuilder2 = stringBuilder3.toString();
        }
        if (this.fullnessReports == null) {
            return stringBuilder2;
        }
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(stringBuilder2);
        stringBuilder3.append(";BFR=");
        stringBuilder3.append(this.fullnessReports.booleanValue() ? "1" : "0");
        return stringBuilder3.toString();
    }

    public Long getDejitterSize() {
        return this.dejitterSize;
    }

    public CodedDataBuffer getCdb() {
        return this.cdb;
    }

    public Long getTargetDuration() {
        return this.targetDuration;
    }

    public Boolean isFullnessReports() {
        return this.fullnessReports;
    }
}
