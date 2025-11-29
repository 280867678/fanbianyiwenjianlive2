package com.bytedance.embedapplog.c;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class l extends c {

    /* renamed from: e  reason: collision with root package name */
    private final Context f1401e;

    /* renamed from: f  reason: collision with root package name */
    private final h f1402f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(Context context, h hVar) {
        super(true, false);
        this.f1401e = context;
        this.f1402f = hVar;
    }

    /* renamed from: ًٌٌٍٍَََََِّّْٖٜٜٜٔٓٔٛٗٗٗٞٓٛٗٗٚٓٚٓٗٛٛٛٓٚ  reason: not valid java name and contains not printable characters */
    private static String m643(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37518));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17760));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 14105));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٌٌٍََُُُّْٜٟٜٕٖٖٕٝٓٝٛٚ٘ٛٝٔٚٔٙٞٓٔٙٓٓٓٚ  reason: not valid java name and contains not printable characters */
    private static int m644(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2012330627;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.embedapplog.c.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(org.json.JSONObject r11) {
        /*
            r10 = this;
            com.bytedance.embedapplog.c.h r0 = r10.f1402f
            boolean r0 = r0.r()
            r1 = 1
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 23
            r3 = 0
            if (r0 < r2) goto L_0x007f
            java.util.Enumeration r0 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch: SocketException -> 0x007b
        L_0x0015:
            if (r0 == 0) goto L_0x007f
            boolean r2 = r0.hasMoreElements()     // Catch: SocketException -> 0x007b
            if (r2 == 0) goto L_0x007f
            java.lang.Object r2 = r0.nextElement()     // Catch: SocketException -> 0x007b
            java.net.NetworkInterface r2 = (java.net.NetworkInterface) r2     // Catch: SocketException -> 0x007b
            java.lang.String r4 = "鋹䔌㝸ﾑ銾"
            java.lang.String r4 = m643(r4)     // Catch: SocketException -> 0x007b
            java.lang.String r4 = r4.intern()     // Catch: SocketException -> 0x007b
            java.lang.String r5 = r2.getName()     // Catch: SocketException -> 0x007b
            boolean r4 = r4.equals(r5)     // Catch: SocketException -> 0x007b
            if (r4 == 0) goto L_0x0015
            byte[] r2 = r2.getHardwareAddress()     // Catch: SocketException -> 0x007b
            if (r2 == 0) goto L_0x0015
            int r4 = r2.length     // Catch: SocketException -> 0x007b
            if (r4 <= 0) goto L_0x0015
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: SocketException -> 0x007b
            r0.<init>()     // Catch: SocketException -> 0x007b
            int r4 = r2.length     // Catch: SocketException -> 0x007b
            r5 = 0
            r6 = 0
        L_0x0048:
            if (r6 >= r4) goto L_0x0068
            r7 = r2[r6]     // Catch: SocketException -> 0x007b
            java.lang.String r8 = "銫䕐㜫ﾧ銴"
            java.lang.String r8 = m643(r8)     // Catch: SocketException -> 0x007b
            java.lang.String r8 = r8.intern()     // Catch: SocketException -> 0x007b
            java.lang.Object[] r9 = new java.lang.Object[r1]     // Catch: SocketException -> 0x007b
            java.lang.Byte r7 = java.lang.Byte.valueOf(r7)     // Catch: SocketException -> 0x007b
            r9[r5] = r7     // Catch: SocketException -> 0x007b
            java.lang.String r7 = java.lang.String.format(r8, r9)     // Catch: SocketException -> 0x007b
            r0.append(r7)     // Catch: SocketException -> 0x007b
            int r6 = r6 + 1
            goto L_0x0048
        L_0x0068:
            int r2 = r0.length()     // Catch: SocketException -> 0x007b
            if (r2 <= 0) goto L_0x0076
            int r2 = r0.length()     // Catch: SocketException -> 0x007b
            int r2 = r2 - r1
            r0.deleteCharAt(r2)     // Catch: SocketException -> 0x007b
        L_0x0076:
            java.lang.String r0 = r0.toString()     // Catch: SocketException -> 0x007b
            goto L_0x0080
        L_0x007b:
            r0 = move-exception
            com.bytedance.embedapplog.util.h.a(r0)
        L_0x007f:
            r0 = r3
        L_0x0080:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 == 0) goto L_0x00a7
            android.content.Context r2 = r10.f1401e     // Catch: SecurityException -> 0x00a3
            java.lang.String r4 = "鋹䔉㝿ﾖ"
            java.lang.String r4 = m643(r4)     // Catch: SecurityException -> 0x00a3
            java.lang.String r4 = r4.intern()     // Catch: SecurityException -> 0x00a3
            java.lang.Object r2 = r2.getSystemService(r4)     // Catch: SecurityException -> 0x00a3
            android.net.wifi.WifiManager r2 = (android.net.wifi.WifiManager) r2     // Catch: SecurityException -> 0x00a3
            android.net.wifi.WifiInfo r2 = r2.getConnectionInfo()     // Catch: SecurityException -> 0x00a3
            if (r2 == 0) goto L_0x00a7
            java.lang.String r0 = r2.getMacAddress()     // Catch: SecurityException -> 0x00a3
            goto L_0x00a7
        L_0x00a3:
            r2 = move-exception
            com.bytedance.embedapplog.util.h.a(r2)
        L_0x00a7:
            com.bytedance.embedapplog.c.h r2 = r10.f1402f
            android.content.SharedPreferences r2 = r2.x()
            java.lang.String r4 = "鋣䔁㝺ﾠ鋯䔄㝽ﾍ"
            java.lang.String r4 = m643(r4)
            java.lang.String r4 = r4.intern()
            java.lang.String r3 = r2.getString(r4, r3)
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r6 = "鋣䔃"
            java.lang.String r6 = m643(r6)
            java.lang.String r6 = r6.intern()
            if (r5 != 0) goto L_0x00e0
            boolean r3 = android.text.TextUtils.equals(r3, r0)
            if (r3 == 0) goto L_0x00dc
            android.content.SharedPreferences$Editor r2 = r2.edit()
            android.content.SharedPreferences$Editor r2 = r2.putString(r4, r0)
            r2.apply()
        L_0x00dc:
            r11.put(r6, r0)
            goto L_0x00e9
        L_0x00e0:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L_0x00e9
            r11.put(r6, r3)
        L_0x00e9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.c.l.a(org.json.JSONObject):boolean");
    }
}
