package com.heytap.mcssdk.o;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final int f5364a = 1024;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(byte[] r6) {
        /*
            if (r6 == 0) goto L_0x0067
            int r0 = r6.length
            if (r0 != 0) goto L_0x0006
            goto L_0x0067
        L_0x0006:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r6)
            r6 = 0
            java.util.zip.GZIPInputStream r2 = new java.util.zip.GZIPInputStream     // Catch: all -> 0x0034, IOException -> 0x0039
            r2.<init>(r1)     // Catch: all -> 0x0034, IOException -> 0x0039
            r6 = 1024(0x400, float:1.435E-42)
            byte[] r6 = new byte[r6]     // Catch: IOException -> 0x0032, all -> 0x0055
        L_0x001a:
            int r3 = r2.read(r6)     // Catch: IOException -> 0x0032, all -> 0x0055
            if (r3 <= 0) goto L_0x0028
            r4 = 0
            r0.write(r6, r4, r3)     // Catch: IOException -> 0x0032, all -> 0x0055
            r0.flush()     // Catch: IOException -> 0x0032, all -> 0x0055
            goto L_0x001a
        L_0x0028:
            r2.close()     // Catch: IOException -> 0x004c
            r1.close()     // Catch: IOException -> 0x004c
            r0.close()     // Catch: IOException -> 0x004c
            goto L_0x0050
        L_0x0032:
            r6 = move-exception
            goto L_0x003d
        L_0x0034:
            r2 = move-exception
            r5 = r2
            r2 = r6
            r6 = r5
            goto L_0x0056
        L_0x0039:
            r2 = move-exception
            r5 = r2
            r2 = r6
            r6 = r5
        L_0x003d:
            com.heytap.mcssdk.o.e.a(r6)     // Catch: all -> 0x0055
            if (r2 == 0) goto L_0x0045
            r2.close()     // Catch: IOException -> 0x004c
        L_0x0045:
            r1.close()     // Catch: IOException -> 0x004c
            r0.close()     // Catch: IOException -> 0x004c
            goto L_0x0050
        L_0x004c:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0050:
            java.lang.String r6 = r0.toString()
            return r6
        L_0x0055:
            r6 = move-exception
        L_0x0056:
            if (r2 == 0) goto L_0x005b
            r2.close()     // Catch: IOException -> 0x0062
        L_0x005b:
            r1.close()     // Catch: IOException -> 0x0062
            r0.close()     // Catch: IOException -> 0x0062
            goto L_0x0066
        L_0x0062:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0066:
            throw r6
        L_0x0067:
            java.lang.String r6 = ""
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.mcssdk.o.d.a(byte[]):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0063 A[Catch: IOException -> 0x006a, TryCatch #0 {IOException -> 0x006a, blocks: (B:28:0x005e, B:30:0x0063, B:31:0x0066), top: B:37:0x005e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] a(java.lang.String r6) {
        /*
            if (r6 == 0) goto L_0x006f
            int r0 = r6.length()
            if (r0 != 0) goto L_0x000a
            goto L_0x006f
        L_0x000a:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            byte[] r6 = r6.getBytes()
            r1.<init>(r6)
            r6 = 0
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: all -> 0x003c, IOException -> 0x0041
            r2.<init>(r0)     // Catch: all -> 0x003c, IOException -> 0x0041
            r6 = 1024(0x400, float:1.435E-42)
            byte[] r6 = new byte[r6]     // Catch: IOException -> 0x003a, all -> 0x005d
        L_0x0022:
            int r3 = r1.read(r6)     // Catch: IOException -> 0x003a, all -> 0x005d
            if (r3 <= 0) goto L_0x0030
            r4 = 0
            r2.write(r6, r4, r3)     // Catch: IOException -> 0x003a, all -> 0x005d
            r2.flush()     // Catch: IOException -> 0x003a, all -> 0x005d
            goto L_0x0022
        L_0x0030:
            r1.close()     // Catch: IOException -> 0x0054
            r2.close()     // Catch: IOException -> 0x0054
            r0.close()     // Catch: IOException -> 0x0054
            goto L_0x0058
        L_0x003a:
            r6 = move-exception
            goto L_0x0045
        L_0x003c:
            r2 = move-exception
            r5 = r2
            r2 = r6
            r6 = r5
            goto L_0x005e
        L_0x0041:
            r2 = move-exception
            r5 = r2
            r2 = r6
            r6 = r5
        L_0x0045:
            com.heytap.mcssdk.o.e.a(r6)     // Catch: all -> 0x005d
            r1.close()     // Catch: IOException -> 0x0054
            if (r2 == 0) goto L_0x0050
            r2.close()     // Catch: IOException -> 0x0054
        L_0x0050:
            r0.close()     // Catch: IOException -> 0x0054
            goto L_0x0058
        L_0x0054:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0058:
            byte[] r6 = r0.toByteArray()
            return r6
        L_0x005d:
            r6 = move-exception
        L_0x005e:
            r1.close()     // Catch: IOException -> 0x006a
            if (r2 == 0) goto L_0x0066
            r2.close()     // Catch: IOException -> 0x006a
        L_0x0066:
            r0.close()     // Catch: IOException -> 0x006a
            goto L_0x006e
        L_0x006a:
            r0 = move-exception
            r0.printStackTrace()
        L_0x006e:
            throw r6
        L_0x006f:
            java.lang.String r6 = ""
            byte[] r6 = r6.getBytes()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.mcssdk.o.d.a(java.lang.String):byte[]");
    }

    /* renamed from: ًٌَََََُُِّّّّْْٖٖٕٕٟٕٝٔٔٝٛٚ٘ٚٚٞٓٛٓٙٚٝٔٝ  reason: not valid java name and contains not printable characters */
    private static int m4397(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-143822966);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍٍََُُِِّْْْٟٖٟٟٟٟٟٜٜٔٔ٘ٔٛٙٙٞٗٝٗٝٓٞٔٙٓ  reason: not valid java name and contains not printable characters */
    private static String m4398(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12394));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 52331));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43241));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
