package org.fourthline.cling.support.model.dlna;

public class DLNAConversionIndicatorAttribute extends DLNAAttribute<DLNAConversionIndicator> {
    public DLNAConversionIndicatorAttribute() {
        setValue(DLNAConversionIndicator.NONE);
    }

    public DLNAConversionIndicatorAttribute(DLNAConversionIndicator dLNAConversionIndicator) {
        setValue(dLNAConversionIndicator);
    }

    public void setString(java.lang.String r3, java.lang.String r4) throws org.fourthline.cling.support.model.dlna.InvalidDLNAProtocolAttributeException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r4 = java.lang.Integer.parseInt(r3);	 Catch:{ NumberFormatException -> 0x0009 }
        r4 = org.fourthline.cling.support.model.dlna.DLNAConversionIndicator.valueOf(r4);	 Catch:{ NumberFormatException -> 0x0009 }
        goto L_0x000a;
    L_0x0009:
        r4 = 0;
    L_0x000a:
        if (r4 == 0) goto L_0x0010;
    L_0x000c:
        r2.setValue(r4);
        return;
    L_0x0010:
        r4 = new org.fourthline.cling.support.model.dlna.InvalidDLNAProtocolAttributeException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Can't parse DLNA play speed integer from: ";
        r0.append(r1);
        r0.append(r3);
        r3 = r0.toString();
        r4.<init>(r3);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.DLNAConversionIndicatorAttribute.setString(java.lang.String, java.lang.String):void");
    }

    public String getString() {
        return Integer.toString(((DLNAConversionIndicator) getValue()).getCode());
    }
}
