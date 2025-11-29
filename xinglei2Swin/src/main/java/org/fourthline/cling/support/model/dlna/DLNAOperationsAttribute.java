package org.fourthline.cling.support.model.dlna;

import java.util.EnumSet;
import java.util.Iterator;
import java.util.Locale;

public class DLNAOperationsAttribute extends DLNAAttribute<EnumSet<DLNAOperations>> {
    public void setString(java.lang.String r1, java.lang.String r2) throws org.fourthline.cling.support.model.dlna.InvalidDLNAProtocolAttributeException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.fourthline.cling.support.model.dlna.DLNAOperationsAttribute.setString(java.lang.String, java.lang.String):void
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
        r9 = org.fourthline.cling.support.model.dlna.DLNAOperations.class;
        r9 = java.util.EnumSet.noneOf(r9);
        r0 = 16;
        r0 = java.lang.Integer.parseInt(r8, r0);
        r1 = org.fourthline.cling.support.model.dlna.DLNAOperations.values();
        r2 = r1.length;
        r3 = 0;
        if (r3 >= r2) goto L_0x002c;
        r4 = r1[r3];
        r5 = r4.getCode();
        r5 = r5 & r0;
        r6 = org.fourthline.cling.support.model.dlna.DLNAOperations.NONE;
        if (r4 == r6) goto L_0x0028;
        r6 = r4.getCode();
        if (r6 != r5) goto L_0x0028;
        r9.add(r4);
        r3 = r3 + 1;
        goto L_0x0012;
        r0 = r9.isEmpty();
        if (r0 != 0) goto L_0x0036;
        r7.setValue(r9);
        return;
        r9 = new org.fourthline.cling.support.model.dlna.InvalidDLNAProtocolAttributeException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Can't parse DLNA operations integer from: ";
        r0.append(r1);
        r0.append(r8);
        r8 = r0.toString();
        r9.<init>(r8);
        goto L_0x004e;
        throw r9;
        goto L_0x004d;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.DLNAOperationsAttribute.setString(java.lang.String, java.lang.String):void");
    }

    public DLNAOperationsAttribute() {
        setValue(EnumSet.of(DLNAOperations.NONE));
    }

    public DLNAOperationsAttribute(DLNAOperations... dLNAOperationsArr) {
        if (dLNAOperationsArr != null && dLNAOperationsArr.length > 0) {
            Enum enumR = dLNAOperationsArr[0];
            if (dLNAOperationsArr.length > 1) {
                System.arraycopy(dLNAOperationsArr, 1, dLNAOperationsArr, 0, dLNAOperationsArr.length - 1);
                setValue(EnumSet.of(enumR, dLNAOperationsArr));
                return;
            }
            setValue(EnumSet.of(enumR));
        }
    }

    public String getString() {
        int code = DLNAOperations.NONE.getCode();
        Iterator it = ((EnumSet) getValue()).iterator();
        while (it.hasNext()) {
            code |= ((DLNAOperations) it.next()).getCode();
        }
        return String.format(Locale.ROOT, "%02x", new Object[]{Integer.valueOf(code)});
    }
}
