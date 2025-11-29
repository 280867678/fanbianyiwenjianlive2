package com.tencent.beacon.base.net.p033c;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* renamed from: com.tencent.beacon.base.net.c.a */
/* loaded from: classes2.dex */
public final class CompressUtil {
    /* renamed from: a */
    public static byte[] m12802a(int i, byte[] bArr) throws Exception {
        if (i == 1) {
            return m12797d(bArr);
        }
        if (i == 2) {
            return m12801a(bArr);
        }
        return null;
    }

    /* renamed from: b */
    public static byte[] m12800b(int i, byte[] bArr) throws Exception {
        if (i == 1) {
            return m12798c(bArr);
        }
        if (i == 2) {
            return m12799b(bArr);
        }
        return null;
    }

    /* renamed from: c */
    public static byte[] m12798c(byte[] bArr) throws Exception {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ZipInputStream zipInputStream = new ZipInputStream(byteArrayInputStream);
        byte[] bArr2 = null;
        while (zipInputStream.getNextEntry() != null) {
            byte[] bArr3 = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int read = zipInputStream.read(bArr3, 0, bArr3.length);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr3, 0, read);
                }
            }
            bArr2 = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
        }
        zipInputStream.close();
        byteArrayInputStream.close();
        return bArr2;
    }

    /* renamed from: d */
    public static byte[] m12797d(byte[] bArr) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
        ZipEntry zipEntry = new ZipEntry("zip");
        zipEntry.setSize(bArr.length);
        zipOutputStream.putNextEntry(zipEntry);
        zipOutputStream.write(bArr);
        zipOutputStream.closeEntry();
        zipOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }

    /* renamed from: a */
    public static byte[] m12801a(byte[] bArr) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(bArr);
        gZIPOutputStream.finish();
        gZIPOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0096  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m12799b(byte[] r11) throws java.lang.Exception {
        /*
            r0 = 0
            r1 = 0
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: all -> 0x0049, Exception -> 0x004d
            r2.<init>(r11)     // Catch: all -> 0x0049, Exception -> 0x004d
            java.util.zip.GZIPInputStream r3 = new java.util.zip.GZIPInputStream     // Catch: all -> 0x0042, Exception -> 0x0045
            r3.<init>(r2)     // Catch: all -> 0x0042, Exception -> 0x0045
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch: all -> 0x003c, Exception -> 0x003f
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x003c, Exception -> 0x003f
            r5.<init>()     // Catch: all -> 0x003c, Exception -> 0x003f
        L_0x0015:
            int r6 = r4.length     // Catch: all -> 0x0033, Exception -> 0x0037
            int r6 = r3.read(r4, r0, r6)     // Catch: all -> 0x0033, Exception -> 0x0037
            r7 = -1
            if (r6 == r7) goto L_0x0021
            r5.write(r4, r0, r6)     // Catch: all -> 0x0033, Exception -> 0x0037
            goto L_0x0015
        L_0x0021:
            byte[] r1 = r5.toByteArray()     // Catch: all -> 0x0033, Exception -> 0x0037
            r5.flush()     // Catch: all -> 0x0033, Exception -> 0x0037
            r5.close()
            r3.close()
            r2.close()
            goto L_0x009a
        L_0x0033:
            r11 = move-exception
            r1 = r5
            goto L_0x009b
        L_0x0037:
            r4 = move-exception
            r10 = r5
            r5 = r1
            r1 = r10
            goto L_0x0052
        L_0x003c:
            r11 = move-exception
            goto L_0x009b
        L_0x003f:
            r4 = move-exception
            r5 = r1
            goto L_0x0052
        L_0x0042:
            r11 = move-exception
            r3 = r1
            goto L_0x009b
        L_0x0045:
            r3 = move-exception
            r4 = r3
            r3 = r1
            goto L_0x0051
        L_0x0049:
            r11 = move-exception
            r2 = r1
            r3 = r2
            goto L_0x009b
        L_0x004d:
            r2 = move-exception
            r4 = r2
            r2 = r1
            r3 = r2
        L_0x0051:
            r5 = r3
        L_0x0052:
            com.tencent.beacon.a.b.d r6 = com.tencent.beacon.p023a.p025b.AttaReport.m13056b()     // Catch: all -> 0x003c
            java.lang.String r7 = "509"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: all -> 0x003c
            r8.<init>()     // Catch: all -> 0x003c
            java.lang.String r9 = "unzipData length: "
            r8.append(r9)     // Catch: all -> 0x003c
            int r11 = r11.length     // Catch: all -> 0x003c
            r8.append(r11)     // Catch: all -> 0x003c
            java.lang.String r11 = r8.toString()     // Catch: all -> 0x003c
            r6.m13059a(r7, r11, r4)     // Catch: all -> 0x003c
            com.tencent.beacon.p023a.p028e.ELog.m12908a(r4)     // Catch: all -> 0x003c
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: all -> 0x003c
            r11.<init>()     // Catch: all -> 0x003c
            java.lang.String r6 = "unGzip error "
            r11.append(r6)     // Catch: all -> 0x003c
            java.lang.String r4 = r4.toString()     // Catch: all -> 0x003c
            r11.append(r4)     // Catch: all -> 0x003c
            java.lang.String r11 = r11.toString()     // Catch: all -> 0x003c
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: all -> 0x003c
            com.tencent.beacon.p023a.p028e.ELog.m12904b(r11, r0)     // Catch: all -> 0x003c
            if (r1 == 0) goto L_0x008f
            r1.close()
        L_0x008f:
            if (r3 == 0) goto L_0x0094
            r3.close()
        L_0x0094:
            if (r2 == 0) goto L_0x0099
            r2.close()
        L_0x0099:
            r1 = r5
        L_0x009a:
            return r1
        L_0x009b:
            if (r1 == 0) goto L_0x00a0
            r1.close()
        L_0x00a0:
            if (r3 == 0) goto L_0x00a5
            r3.close()
        L_0x00a5:
            if (r2 == 0) goto L_0x00aa
            r2.close()
        L_0x00aa:
            goto L_0x00ac
        L_0x00ab:
            throw r11
        L_0x00ac:
            goto L_0x00ab
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.base.net.p033c.CompressUtil.m12799b(byte[]):byte[]");
    }
}
