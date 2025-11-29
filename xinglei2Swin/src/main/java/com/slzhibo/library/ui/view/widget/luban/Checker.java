package com.slzhibo.library.ui.view.widget.luban;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

enum Checker {
    SINGLE;
    
    private static final String GIF = ".gif";
    private static final String JPEG = ".jpeg";
    private static final String JPG = ".jpg";
    private static final String PNG = ".png";
    private static final String TAG = "Luban";
    private static final String WEBP = ".webp";
    private static List<String> format;
    private final byte[] JPEG_SIGNATURE;

    static {
        format = new ArrayList();
        format.add(".jpg");
        format.add(JPEG);
        format.add(PNG);
        format.add(WEBP);
        format.add(GIF);
    }

    boolean isJPG(InputStream inputStream) {
        return isJPG(toByteArray(inputStream));
    }

    int getOrientation(InputStream inputStream) {
        return getOrientation(toByteArray(inputStream));
    }

    private boolean isJPG(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length >= 3) {
                return Arrays.equals(this.JPEG_SIGNATURE, new byte[]{bArr[0], bArr[1], bArr[2]});
            }
        }
        return false;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int getOrientation(byte[] r12) {
        /*
        r11 = this;
        r0 = 0;
        if (r12 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = 0;
    L_0x0005:
        r2 = r1 + 3;
        r3 = r12.length;
        r4 = 4;
        r5 = "Luban";
        r6 = 1;
        r7 = 8;
        r8 = 2;
        if (r2 >= r3) goto L_0x0067;
    L_0x0011:
        r2 = r1 + 1;
        r1 = r12[r1];
        r3 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        r1 = r1 & r3;
        if (r1 != r3) goto L_0x0066;
    L_0x001a:
        r1 = r12[r2];
        r1 = r1 & r3;
        if (r1 != r3) goto L_0x0020;
    L_0x001f:
        goto L_0x0064;
    L_0x0020:
        r2 = r2 + 1;
        r3 = 216; // 0xd8 float:3.03E-43 double:1.067E-321;
        if (r1 == r3) goto L_0x0064;
    L_0x0026:
        if (r1 != r6) goto L_0x0029;
    L_0x0028:
        goto L_0x0064;
    L_0x0029:
        r3 = 217; // 0xd9 float:3.04E-43 double:1.07E-321;
        if (r1 == r3) goto L_0x0066;
    L_0x002d:
        r3 = 218; // 0xda float:3.05E-43 double:1.077E-321;
        if (r1 != r3) goto L_0x0032;
    L_0x0031:
        goto L_0x0066;
    L_0x0032:
        r3 = r11.pack(r12, r2, r8, r0);
        if (r3 < r8) goto L_0x005e;
    L_0x0038:
        r9 = r2 + r3;
        r10 = r12.length;
        if (r9 <= r10) goto L_0x003e;
    L_0x003d:
        goto L_0x005e;
    L_0x003e:
        r10 = 225; // 0xe1 float:3.15E-43 double:1.11E-321;
        if (r1 != r10) goto L_0x005c;
    L_0x0042:
        if (r3 < r7) goto L_0x005c;
    L_0x0044:
        r1 = r2 + 2;
        r1 = r11.pack(r12, r1, r4, r0);
        r10 = 1165519206; // 0x45786966 float:3974.5874 double:5.758429993E-315;
        if (r1 != r10) goto L_0x005c;
    L_0x004f:
        r1 = r2 + 6;
        r1 = r11.pack(r12, r1, r8, r0);
        if (r1 != 0) goto L_0x005c;
    L_0x0057:
        r1 = r2 + 8;
        r2 = r3 + -8;
        goto L_0x0068;
    L_0x005c:
        r1 = r9;
        goto L_0x0005;
    L_0x005e:
        r12 = "Invalid length";
        android.util.Log.e(r5, r12);
        return r0;
    L_0x0064:
        r1 = r2;
        goto L_0x0005;
    L_0x0066:
        r1 = r2;
    L_0x0067:
        r2 = 0;
    L_0x0068:
        if (r2 <= r7) goto L_0x00d4;
    L_0x006a:
        r3 = r11.pack(r12, r1, r4, r0);
        r9 = 1229531648; // 0x49492a00 float:823968.0 double:6.074693478E-315;
        if (r3 == r9) goto L_0x007e;
    L_0x0073:
        r10 = 1296891946; // 0x4d4d002a float:2.14958752E8 double:6.40749757E-315;
        if (r3 == r10) goto L_0x007e;
    L_0x0078:
        r12 = "Invalid byte order";
        android.util.Log.e(r5, r12);
        return r0;
    L_0x007e:
        if (r3 != r9) goto L_0x0082;
    L_0x0080:
        r3 = 1;
        goto L_0x0083;
    L_0x0082:
        r3 = 0;
    L_0x0083:
        r9 = r1 + 4;
        r4 = r11.pack(r12, r9, r4, r3);
        r4 = r4 + r8;
        r9 = 10;
        if (r4 < r9) goto L_0x00ce;
    L_0x008e:
        if (r4 <= r2) goto L_0x0091;
    L_0x0090:
        goto L_0x00ce;
    L_0x0091:
        r1 = r1 + r4;
        r2 = r2 - r4;
        r4 = r1 + -2;
        r4 = r11.pack(r12, r4, r8, r3);
    L_0x0099:
        r9 = r4 + -1;
        if (r4 <= 0) goto L_0x00d4;
    L_0x009d:
        r4 = 12;
        if (r2 < r4) goto L_0x00d4;
    L_0x00a1:
        r4 = r11.pack(r12, r1, r8, r3);
        r10 = 274; // 0x112 float:3.84E-43 double:1.354E-321;
        if (r4 != r10) goto L_0x00c8;
    L_0x00a9:
        r1 = r1 + r7;
        r12 = r11.pack(r12, r1, r8, r3);
        if (r12 == r6) goto L_0x00c7;
    L_0x00b0:
        r1 = 3;
        if (r12 == r1) goto L_0x00c4;
    L_0x00b3:
        r1 = 6;
        if (r12 == r1) goto L_0x00c1;
    L_0x00b6:
        if (r12 == r7) goto L_0x00be;
    L_0x00b8:
        r12 = "Unsupported orientation";
        android.util.Log.e(r5, r12);
        return r0;
    L_0x00be:
        r12 = 270; // 0x10e float:3.78E-43 double:1.334E-321;
        return r12;
    L_0x00c1:
        r12 = 90;
        return r12;
    L_0x00c4:
        r12 = 180; // 0xb4 float:2.52E-43 double:8.9E-322;
        return r12;
    L_0x00c7:
        return r0;
    L_0x00c8:
        r1 = r1 + 12;
        r2 = r2 + -12;
        r4 = r9;
        goto L_0x0099;
    L_0x00ce:
        r12 = "Invalid offset";
        android.util.Log.e(r5, r12);
        return r0;
    L_0x00d4:
        r12 = "Orientation not found";
        android.util.Log.e(r5, r12);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.luban.Checker.getOrientation(byte[]):int");
    }

    java.lang.String extSuffix(com.slzhibo.library.ui.view.widget.luban.InputStreamProvider r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = new android.graphics.BitmapFactory$Options;	 Catch:{ Exception -> 0x001b }
        r0.<init>();	 Catch:{ Exception -> 0x001b }
        r1 = 1;	 Catch:{ Exception -> 0x001b }
        r0.inJustDecodeBounds = r1;	 Catch:{ Exception -> 0x001b }
        r3 = r3.open();	 Catch:{ Exception -> 0x001b }
        r1 = 0;	 Catch:{ Exception -> 0x001b }
        android.graphics.BitmapFactory.decodeStream(r3, r1, r0);	 Catch:{ Exception -> 0x001b }
        r3 = r0.outMimeType;	 Catch:{ Exception -> 0x001b }
        r0 = "image/";	 Catch:{ Exception -> 0x001b }
        r1 = ".";	 Catch:{ Exception -> 0x001b }
        r3 = r3.replace(r0, r1);	 Catch:{ Exception -> 0x001b }
        return r3;
    L_0x001b:
        r3 = ".jpg";
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.luban.Checker.extSuffix(com.slzhibo.library.ui.view.widget.luban.InputStreamProvider):java.lang.String");
    }

    boolean needCompress(int i, String str) {
        if (i <= 0) {
            return true;
        }
        File file = new File(str);
        if (file.exists() == null || file.length() <= ((long) (i << 10))) {
            return false;
        }
        return true;
    }

    private int pack(byte[] bArr, int i, int i2, boolean z) {
        if (z) {
            i += i2 - 1;
            z = true;
        } else {
            z = true;
        }
        int i3 = 0;
        while (true) {
            int i4 = i2 - 1;
            if (i2 <= 0) {
                return i3;
            }
            i3 = (bArr[i] & 255) | (i3 << 8);
            i += z;
            i2 = i4;
        }
    }

    private byte[] toByteArray(java.io.InputStream r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = 0;
        if (r6 != 0) goto L_0x0006;
    L_0x0003:
        r6 = new byte[r0];
        return r6;
    L_0x0006:
        r1 = new java.io.ByteArrayOutputStream;
        r1.<init>();
        r2 = 4096; // 0x1000 float:5.74E-42 double:2.0237E-320;
        r2 = new byte[r2];
    L_0x000f:
        r3 = r2.length;	 Catch:{ Exception -> 0x0025 }
        r3 = r6.read(r2, r0, r3);	 Catch:{ Exception -> 0x0025 }
        r4 = -1;	 Catch:{ Exception -> 0x0025 }
        if (r3 == r4) goto L_0x001b;	 Catch:{ Exception -> 0x0025 }
    L_0x0017:
        r1.write(r2, r0, r3);	 Catch:{ Exception -> 0x0025 }
        goto L_0x000f;
    L_0x001b:
        r1.close();	 Catch:{ IOException -> 0x001e }
    L_0x001e:
        r6 = r1.toByteArray();
        return r6;
    L_0x0023:
        r6 = move-exception;
        goto L_0x002b;
    L_0x0025:
        r6 = new byte[r0];	 Catch:{ all -> 0x0023 }
        r1.close();	 Catch:{ IOException -> 0x002a }
    L_0x002a:
        return r6;
    L_0x002b:
        r1.close();	 Catch:{ IOException -> 0x002e }
    L_0x002e:
        goto L_0x0030;
    L_0x002f:
        throw r6;
    L_0x0030:
        goto L_0x002f;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.luban.Checker.toByteArray(java.io.InputStream):byte[]");
    }
}
