package org.fourthline.cling.support.model.dlna;

import org.fourthline.cling.support.avtransport.lastchange.AVTransportVariable.TransportPlaySpeed;
import org.fourthline.cling.support.lastchange.EventedValue;

public class DLNAPlaySpeedAttribute extends DLNAAttribute<TransportPlaySpeed[]> {
    public void setString(java.lang.String r1, java.lang.String r2) throws org.fourthline.cling.support.model.dlna.InvalidDLNAProtocolAttributeException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.fourthline.cling.support.model.dlna.DLNAPlaySpeedAttribute.setString(java.lang.String, java.lang.String):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r7 = 0;
        if (r6 == 0) goto L_0x0025;
        r0 = r6.length();
        if (r0 == 0) goto L_0x0025;
        r0 = ",";
        r0 = r6.split(r0);
        r1 = r0.length;
        r1 = new org.fourthline.cling.support.avtransport.lastchange.AVTransportVariable.TransportPlaySpeed[r1];
        r2 = 0;
        r3 = r0.length;
        if (r2 >= r3) goto L_0x0022;
        r3 = new org.fourthline.cling.support.avtransport.lastchange.AVTransportVariable$TransportPlaySpeed;
        r4 = r0[r2];
        r3.<init>(r4);
        r1[r2] = r3;
        r2 = r2 + 1;
        goto L_0x0013;
        r7 = r1;
        goto L_0x0025;
        if (r7 == 0) goto L_0x002b;
        r5.setValue(r7);
        return;
        r7 = new org.fourthline.cling.support.model.dlna.InvalidDLNAProtocolAttributeException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Can't parse DLNA play speeds from: ";
        r0.append(r1);
        r0.append(r6);
        r6 = r0.toString();
        r7.<init>(r6);
        goto L_0x0043;
        throw r7;
        goto L_0x0042;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.DLNAPlaySpeedAttribute.setString(java.lang.String, java.lang.String):void");
    }

    public DLNAPlaySpeedAttribute() {
        setValue(new TransportPlaySpeed[0]);
    }

    public DLNAPlaySpeedAttribute(TransportPlaySpeed[] transportPlaySpeedArr) {
        setValue(transportPlaySpeedArr);
    }

    public DLNAPlaySpeedAttribute(java.lang.String[] r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r4.<init>();
        r0 = r5.length;
        r0 = new org.fourthline.cling.support.avtransport.lastchange.AVTransportVariable.TransportPlaySpeed[r0];
        r1 = 0;
    L_0x0007:
        r2 = r5.length;	 Catch:{ InvalidValueException -> 0x001a }
        if (r1 >= r2) goto L_0x0016;	 Catch:{ InvalidValueException -> 0x001a }
    L_0x000a:
        r2 = new org.fourthline.cling.support.avtransport.lastchange.AVTransportVariable$TransportPlaySpeed;	 Catch:{ InvalidValueException -> 0x001a }
        r3 = r5[r1];	 Catch:{ InvalidValueException -> 0x001a }
        r2.<init>(r3);	 Catch:{ InvalidValueException -> 0x001a }
        r0[r1] = r2;	 Catch:{ InvalidValueException -> 0x001a }
        r1 = r1 + 1;
        goto L_0x0007;
    L_0x0016:
        r4.setValue(r0);
        return;
    L_0x001a:
        r5 = new org.fourthline.cling.support.model.dlna.InvalidDLNAProtocolAttributeException;
        r0 = "Can't parse DLNA play speeds.";
        r5.<init>(r0);
        goto L_0x0023;
    L_0x0022:
        throw r5;
    L_0x0023:
        goto L_0x0022;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.DLNAPlaySpeedAttribute.<init>(java.lang.String[]):void");
    }

    public String getString() {
        String str = "";
        String str2 = str;
        for (EventedValue eventedValue : (TransportPlaySpeed[]) getValue()) {
            if (!((String) eventedValue.getValue()).equals("1")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str2.length() == 0 ? str : ",");
                stringBuilder.append(eventedValue);
                str2 = stringBuilder.toString();
            }
        }
        return str2;
    }
}
