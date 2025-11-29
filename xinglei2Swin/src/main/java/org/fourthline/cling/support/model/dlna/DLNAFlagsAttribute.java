package org.fourthline.cling.support.model.dlna;

import java.util.EnumSet;
import java.util.Iterator;
import java.util.Locale;

public class DLNAFlagsAttribute extends DLNAAttribute<EnumSet<DLNAFlags>> {
    public void setString(java.lang.String r1, java.lang.String r2) throws org.fourthline.cling.support.model.dlna.InvalidDLNAProtocolAttributeException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.fourthline.cling.support.model.dlna.DLNAFlagsAttribute.setString(java.lang.String, java.lang.String):void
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
        r9 = org.fourthline.cling.support.model.dlna.DLNAFlags.class;
        r9 = java.util.EnumSet.noneOf(r9);
        r0 = r8.length();
        r0 = r0 + -24;
        r1 = 0;
        r0 = r8.substring(r1, r0);
        r2 = 16;
        r0 = java.lang.Integer.parseInt(r0, r2);
        r2 = org.fourthline.cling.support.model.dlna.DLNAFlags.values();
        r3 = r2.length;
        if (r1 >= r3) goto L_0x0032;
        r4 = r2[r1];
        r5 = r4.getCode();
        r5 = r5 & r0;
        r6 = r4.getCode();
        if (r6 != r5) goto L_0x002e;
        r9.add(r4);
        r1 = r1 + 1;
        goto L_0x001c;
        r0 = r9.isEmpty();
        if (r0 != 0) goto L_0x003c;
        r7.setValue(r9);
        return;
        r9 = new org.fourthline.cling.support.model.dlna.InvalidDLNAProtocolAttributeException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Can't parse DLNA flags integer from: ";
        r0.append(r1);
        r0.append(r8);
        r8 = r0.toString();
        r9.<init>(r8);
        goto L_0x0054;
        throw r9;
        goto L_0x0053;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.DLNAFlagsAttribute.setString(java.lang.String, java.lang.String):void");
    }

    public DLNAFlagsAttribute() {
        setValue(EnumSet.noneOf(DLNAFlags.class));
    }

    public DLNAFlagsAttribute(DLNAFlags... dLNAFlagsArr) {
        if (dLNAFlagsArr != null && dLNAFlagsArr.length > 0) {
            Enum enumR = dLNAFlagsArr[0];
            if (dLNAFlagsArr.length > 1) {
                System.arraycopy(dLNAFlagsArr, 1, dLNAFlagsArr, 0, dLNAFlagsArr.length - 1);
                setValue(EnumSet.of(enumR, dLNAFlagsArr));
                return;
            }
            setValue(EnumSet.of(enumR));
        }
    }

    public String getString() {
        Iterator it = ((EnumSet) getValue()).iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((DLNAFlags) it.next()).getCode();
        }
        return String.format(Locale.ROOT, "%08x%024x", new Object[]{Integer.valueOf(i), Integer.valueOf(0)});
    }
}
