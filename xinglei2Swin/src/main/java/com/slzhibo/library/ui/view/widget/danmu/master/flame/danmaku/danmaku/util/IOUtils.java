package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util;

import java.io.InputStream;

public class IOUtils {
    public static String getString(InputStream inputStream) {
        inputStream = getBytes(inputStream);
        if (inputStream == null) {
            return null;
        }
        return new String(inputStream);
    }

    public static byte[] getBytes(java.io.InputStream r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.io.ByteArrayOutputStream;	 Catch:{ IOException -> 0x001d }
        r0.<init>();	 Catch:{ IOException -> 0x001d }
        r1 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;	 Catch:{ IOException -> 0x001d }
        r1 = new byte[r1];	 Catch:{ IOException -> 0x001d }
    L_0x0009:
        r2 = r4.read(r1);	 Catch:{ IOException -> 0x001d }
        r3 = -1;	 Catch:{ IOException -> 0x001d }
        if (r2 == r3) goto L_0x0015;	 Catch:{ IOException -> 0x001d }
    L_0x0010:
        r3 = 0;	 Catch:{ IOException -> 0x001d }
        r0.write(r1, r3, r2);	 Catch:{ IOException -> 0x001d }
        goto L_0x0009;	 Catch:{ IOException -> 0x001d }
    L_0x0015:
        r4.close();	 Catch:{ IOException -> 0x001d }
        r4 = r0.toByteArray();	 Catch:{ IOException -> 0x001d }
        return r4;
    L_0x001d:
        r4 = 0;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.IOUtils.getBytes(java.io.InputStream):byte[]");
    }

    public static void closeQuietly(java.io.InputStream r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r0 == 0) goto L_0x0005;
    L_0x0002:
        r0.close();	 Catch:{ IOException -> 0x0005 }
    L_0x0005:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.IOUtils.closeQuietly(java.io.InputStream):void");
    }

    public static void closeQuietly(java.io.OutputStream r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r0 == 0) goto L_0x0005;
    L_0x0002:
        r0.close();	 Catch:{ IOException -> 0x0005 }
    L_0x0005:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.IOUtils.closeQuietly(java.io.OutputStream):void");
    }
}
