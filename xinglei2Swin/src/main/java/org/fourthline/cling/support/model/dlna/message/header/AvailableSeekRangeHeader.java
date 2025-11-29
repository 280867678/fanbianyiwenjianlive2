package org.fourthline.cling.support.model.dlna.message.header;

import com.slzhibo.library.utils.ConstantUtils;
import org.fourthline.cling.support.model.dlna.types.AvailableSeekRangeType;
import org.fourthline.cling.support.model.dlna.types.NormalPlayTimeRange;

public class AvailableSeekRangeHeader extends DLNAHeader<AvailableSeekRangeType> {
    public AvailableSeekRangeHeader(AvailableSeekRangeType availableSeekRangeType) {
        setValue(availableSeekRangeType);
    }

    public void setString(java.lang.String r8) throws org.fourthline.cling.model.message.header.InvalidHeaderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = r8.length();
        r1 = "Invalid AvailableSeekRange header value: ";
        if (r0 == 0) goto L_0x0095;
    L_0x0008:
        r0 = " ";
        r0 = r8.split(r0);
        r2 = r0.length;
        r3 = 1;
        if (r2 <= r3) goto L_0x0095;
    L_0x0012:
        r2 = new java.lang.StringBuilder;	 Catch:{ IllegalArgumentException -> 0x006c }
        r2.<init>();	 Catch:{ IllegalArgumentException -> 0x006c }
        r4 = "MODE_";	 Catch:{ IllegalArgumentException -> 0x006c }
        r2.append(r4);	 Catch:{ IllegalArgumentException -> 0x006c }
        r4 = 0;	 Catch:{ IllegalArgumentException -> 0x006c }
        r5 = r0[r4];	 Catch:{ IllegalArgumentException -> 0x006c }
        r2.append(r5);	 Catch:{ IllegalArgumentException -> 0x006c }
        r2 = r2.toString();	 Catch:{ IllegalArgumentException -> 0x006c }
        r2 = org.fourthline.cling.support.model.dlna.types.AvailableSeekRangeType.Mode.valueOf(r2);	 Catch:{ IllegalArgumentException -> 0x006c }
        r5 = 0;
        r6 = r0[r3];	 Catch:{ InvalidValueException -> 0x0032 }
        r4 = org.fourthline.cling.support.model.dlna.types.NormalPlayTimeRange.valueOf(r6, r3);	 Catch:{ InvalidValueException -> 0x0032 }
        goto L_0x003b;
    L_0x0032:
        r3 = r0[r3];	 Catch:{ InvalidValueException -> 0x0062 }
        r3 = org.fourthline.cling.model.types.BytesRange.valueOf(r3);	 Catch:{ InvalidValueException -> 0x0062 }
        r4 = r5;
        r5 = r3;
        r3 = 0;
    L_0x003b:
        if (r3 == 0) goto L_0x0059;
    L_0x003d:
        r3 = r0.length;	 Catch:{ InvalidValueException -> 0x006a }
        r5 = 2;	 Catch:{ InvalidValueException -> 0x006a }
        if (r3 <= r5) goto L_0x0050;	 Catch:{ InvalidValueException -> 0x006a }
    L_0x0041:
        r0 = r0[r5];	 Catch:{ InvalidValueException -> 0x006a }
        r0 = org.fourthline.cling.model.types.BytesRange.valueOf(r0);	 Catch:{ InvalidValueException -> 0x006a }
        r3 = new org.fourthline.cling.support.model.dlna.types.AvailableSeekRangeType;	 Catch:{ InvalidValueException -> 0x006a }
        r3.<init>(r2, r4, r0);	 Catch:{ InvalidValueException -> 0x006a }
        r7.setValue(r3);	 Catch:{ InvalidValueException -> 0x006a }
        goto L_0x0061;	 Catch:{ InvalidValueException -> 0x006a }
    L_0x0050:
        r0 = new org.fourthline.cling.support.model.dlna.types.AvailableSeekRangeType;	 Catch:{ InvalidValueException -> 0x006a }
        r0.<init>(r2, r4);	 Catch:{ InvalidValueException -> 0x006a }
        r7.setValue(r0);	 Catch:{ InvalidValueException -> 0x006a }
        goto L_0x0061;	 Catch:{ InvalidValueException -> 0x006a }
    L_0x0059:
        r0 = new org.fourthline.cling.support.model.dlna.types.AvailableSeekRangeType;	 Catch:{ InvalidValueException -> 0x006a }
        r0.<init>(r2, r5);	 Catch:{ InvalidValueException -> 0x006a }
        r7.setValue(r0);	 Catch:{ InvalidValueException -> 0x006a }
    L_0x0061:
        return;	 Catch:{ InvalidValueException -> 0x006a }
    L_0x0062:
        r0 = new org.fourthline.cling.model.types.InvalidValueException;	 Catch:{ InvalidValueException -> 0x006a }
        r2 = "Invalid AvailableSeekRange Range";	 Catch:{ InvalidValueException -> 0x006a }
        r0.<init>(r2);	 Catch:{ InvalidValueException -> 0x006a }
        throw r0;	 Catch:{ InvalidValueException -> 0x006a }
    L_0x006a:
        r0 = move-exception;	 Catch:{ InvalidValueException -> 0x006a }
        goto L_0x0074;	 Catch:{ InvalidValueException -> 0x006a }
    L_0x006c:
        r0 = new org.fourthline.cling.model.types.InvalidValueException;	 Catch:{ InvalidValueException -> 0x006a }
        r2 = "Invalid AvailableSeekRange Mode";	 Catch:{ InvalidValueException -> 0x006a }
        r0.<init>(r2);	 Catch:{ InvalidValueException -> 0x006a }
        throw r0;	 Catch:{ InvalidValueException -> 0x006a }
    L_0x0074:
        r2 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r1);
        r3.append(r8);
        r8 = "; ";
        r3.append(r8);
        r8 = r0.getMessage();
        r3.append(r8);
        r8 = r3.toString();
        r2.<init>(r8);
        throw r2;
    L_0x0095:
        r0 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r1);
        r2.append(r8);
        r8 = r2.toString();
        r0.<init>(r8);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.message.header.AvailableSeekRangeHeader.setString(java.lang.String):void");
    }

    public String getString() {
        AvailableSeekRangeType availableSeekRangeType = (AvailableSeekRangeType) getValue();
        String num = Integer.toString(availableSeekRangeType.getModeFlag().ordinal());
        NormalPlayTimeRange normalPlayTimeRange = availableSeekRangeType.getNormalPlayTimeRange();
        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
        if (normalPlayTimeRange != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(num);
            stringBuilder.append(str);
            stringBuilder.append(availableSeekRangeType.getNormalPlayTimeRange().getString(false));
            num = stringBuilder.toString();
        }
        if (availableSeekRangeType.getBytesRange() == null) {
            return num;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(num);
        stringBuilder.append(str);
        stringBuilder.append(availableSeekRangeType.getBytesRange().getString(false));
        return stringBuilder.toString();
    }
}
