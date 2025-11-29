package commons.validator.routines;

import java.io.Serializable;

public class InetAddressValidator implements Serializable {
    private static final String IPV4_REGEX = "^(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})$";
    private static final InetAddressValidator VALIDATOR = new InetAddressValidator();
    private static final long serialVersionUID = -919201640201914789L;
    private final RegexValidator ipv4Validator = new RegexValidator(IPV4_REGEX);

    public static InetAddressValidator getInstance() {
        return VALIDATOR;
    }

    public boolean isValid(String str) {
        if (!isValidInet4Address(str)) {
            if (isValidInet6Address(str) == null) {
                return null;
            }
        }
        return true;
    }

    public boolean isValidInet4Address(java.lang.String r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r6.ipv4Validator;
        r7 = r0.match(r7);
        r0 = 0;
        if (r7 != 0) goto L_0x000a;
    L_0x0009:
        return r0;
    L_0x000a:
        r1 = 0;
    L_0x000b:
        r2 = 3;
        r3 = 1;
        if (r1 > r2) goto L_0x0036;
    L_0x000f:
        r2 = r7[r1];
        if (r2 == 0) goto L_0x0035;
    L_0x0013:
        r4 = r2.length();
        if (r4 != 0) goto L_0x001a;
    L_0x0019:
        goto L_0x0035;
    L_0x001a:
        r4 = java.lang.Integer.parseInt(r2);	 Catch:{ NumberFormatException -> 0x0035 }
        r5 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        if (r4 <= r5) goto L_0x0023;
    L_0x0022:
        return r0;
    L_0x0023:
        r4 = r2.length();
        if (r4 <= r3) goto L_0x0032;
    L_0x0029:
        r3 = "0";
        r2 = r2.startsWith(r3);
        if (r2 == 0) goto L_0x0032;
    L_0x0031:
        return r0;
    L_0x0032:
        r1 = r1 + 1;
        goto L_0x000b;
    L_0x0035:
        return r0;
    L_0x0036:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: commons.validator.routines.InetAddressValidator.isValidInet4Address(java.lang.String):boolean");
    }

    public boolean isValidInet6Address(java.lang.String r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r11 = this;
        r0 = "::";
        r1 = r12.indexOf(r0);
        r2 = -1;
        r3 = 1;
        r4 = 0;
        if (r1 <= r2) goto L_0x000d;
    L_0x000b:
        r1 = 1;
        goto L_0x000e;
    L_0x000d:
        r1 = 0;
    L_0x000e:
        if (r1 == 0) goto L_0x001b;
    L_0x0010:
        r5 = r12.indexOf(r0);
        r6 = r12.lastIndexOf(r0);
        if (r5 == r6) goto L_0x001b;
    L_0x001a:
        return r4;
    L_0x001b:
        r5 = ":";
        r6 = r12.startsWith(r5);
        if (r6 == 0) goto L_0x0029;
    L_0x0023:
        r6 = r12.startsWith(r0);
        if (r6 == 0) goto L_0x0035;
    L_0x0029:
        r6 = r12.endsWith(r5);
        if (r6 == 0) goto L_0x0036;
    L_0x002f:
        r6 = r12.endsWith(r0);
        if (r6 != 0) goto L_0x0036;
    L_0x0035:
        return r4;
    L_0x0036:
        r5 = r12.split(r5);
        if (r1 == 0) goto L_0x0064;
    L_0x003c:
        r6 = new java.util.ArrayList;
        r5 = java.util.Arrays.asList(r5);
        r6.<init>(r5);
        r5 = r12.endsWith(r0);
        if (r5 == 0) goto L_0x0051;
    L_0x004b:
        r0 = "";
        r6.add(r0);
        goto L_0x0060;
    L_0x0051:
        r0 = r12.startsWith(r0);
        if (r0 == 0) goto L_0x0060;
    L_0x0057:
        r0 = r6.isEmpty();
        if (r0 != 0) goto L_0x0060;
    L_0x005d:
        r6.remove(r4);
    L_0x0060:
        r5 = r6.toArray();
    L_0x0064:
        r0 = r5.length;
        r6 = 8;
        if (r0 <= r6) goto L_0x006a;
    L_0x0069:
        return r4;
    L_0x006a:
        r0 = 0;
        r7 = 0;
        r8 = 0;
    L_0x006d:
        r9 = r5.length;
        if (r0 >= r9) goto L_0x00c2;
    L_0x0070:
        r9 = r5[r0];
        r9 = (java.lang.String) r9;
        r10 = r9.length();
        if (r10 != 0) goto L_0x007e;
    L_0x007a:
        r8 = r8 + r3;
        if (r8 <= r3) goto L_0x00bc;
    L_0x007d:
        return r4;
    L_0x007e:
        r8 = ".";
        r8 = r9.indexOf(r8);
        if (r8 <= r2) goto L_0x00a1;
    L_0x0086:
        r8 = r12.endsWith(r9);
        if (r8 != 0) goto L_0x008d;
    L_0x008c:
        return r4;
    L_0x008d:
        r8 = r5.length;
        r8 = r8 - r3;
        if (r0 > r8) goto L_0x00a0;
    L_0x0091:
        r8 = 6;
        if (r0 <= r8) goto L_0x0095;
    L_0x0094:
        goto L_0x00a0;
    L_0x0095:
        r8 = r11.isValidInet4Address(r9);
        if (r8 != 0) goto L_0x009c;
    L_0x009b:
        return r4;
    L_0x009c:
        r7 = r7 + 2;
        r8 = 0;
        goto L_0x00be;
    L_0x00a0:
        return r4;
    L_0x00a1:
        r8 = r9.length();
        r10 = 4;
        if (r8 <= r10) goto L_0x00a9;
    L_0x00a8:
        return r4;
    L_0x00a9:
        r8 = 16;
        r8 = java.lang.Integer.valueOf(r9, r8);	 Catch:{ NumberFormatException -> 0x00c1 }
        r8 = r8.intValue();	 Catch:{ NumberFormatException -> 0x00c1 }
        if (r8 < 0) goto L_0x00c1;
    L_0x00b5:
        r9 = 65535; // 0xffff float:9.1834E-41 double:3.23786E-319;
        if (r8 <= r9) goto L_0x00bb;
    L_0x00ba:
        goto L_0x00c1;
    L_0x00bb:
        r8 = 0;
    L_0x00bc:
        r7 = r7 + 1;
    L_0x00be:
        r0 = r0 + 1;
        goto L_0x006d;
    L_0x00c1:
        return r4;
    L_0x00c2:
        if (r7 >= r6) goto L_0x00c7;
    L_0x00c4:
        if (r1 != 0) goto L_0x00c7;
    L_0x00c6:
        return r4;
    L_0x00c7:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: commons.validator.routines.InetAddressValidator.isValidInet6Address(java.lang.String):boolean");
    }
}
