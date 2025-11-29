package com.tencent.beacon.base.net.p033c;

import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p028e.ELog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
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
    */
    public static byte[] m12799b(byte[] bArr) throws Exception {
        Throwable th;
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream;
        Exception e;
        byte[] bArr2;
        ByteArrayOutputStream byteArrayOutputStream = null;
        byte[] bArr3 = null;
        byteArrayOutputStream = null;
        byteArrayOutputStream = null;
        byteArrayOutputStream = null;
        byteArrayOutputStream = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    try {
                        byte[] bArr4 = new byte[1024];
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        while (true) {
                            try {
                                int read = gZIPInputStream.read(bArr4, 0, bArr4.length);
                                if (read != -1) {
                                    byteArrayOutputStream2.write(bArr4, 0, read);
                                } else {
                                    bArr3 = byteArrayOutputStream2.toByteArray();
                                    byteArrayOutputStream2.flush();
                                    byteArrayOutputStream2.close();
                                    gZIPInputStream.close();
                                    byteArrayInputStream.close();
                                    return bArr3;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                gZIPInputStream = gZIPInputStream;
                                AttaReport b = AttaReport.m13056b();
                                StringBuilder sb = new StringBuilder();
                                sb.append("unzipData length: ");
                                sb.append(bArr.length);
                                b.m13059a("509", sb.toString(), e);
                                ELog.m12908a(e);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("unGzip error ");
                                sb2.append(e.toString());
                                ELog.m12904b(sb2.toString(), new Object[0]);
                                if (byteArrayOutputStream != null) {
                                }
                                if (gZIPInputStream != null) {
                                }
                                if (byteArrayInputStream != null) {
                                }
                                return bArr3;
                            } catch (Throwable th2) {
                                th = th2;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                if (gZIPInputStream != null) {
                                    gZIPInputStream.close();
                                }
                                if (byteArrayInputStream != null) {
                                    byteArrayInputStream.close();
                                }
                                throw th;
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        bArr3 = null;
                        gZIPInputStream = gZIPInputStream;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e4) {
                e = e4;
                bArr2 = null;
                bArr3 = bArr2;
                gZIPInputStream = bArr2;
                AttaReport b2 = AttaReport.m13056b();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("unzipData length: ");
                sb3.append(bArr.length);
                b2.m13059a("509", sb3.toString(), e);
                ELog.m12908a(e);
                StringBuilder sb22 = new StringBuilder();
                sb22.append("unGzip error ");
                sb22.append(e.toString());
                ELog.m12904b(sb22.toString(), new Object[0]);
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                if (gZIPInputStream != null) {
                    gZIPInputStream.close();
                }
                if (byteArrayInputStream != null) {
                    byteArrayInputStream.close();
                }
                return bArr3;
            } catch (Throwable th4) {
                th = th4;
                gZIPInputStream = null;
            }
        } catch (Exception e5) {
            e = e5;
            byteArrayInputStream = null;
            bArr2 = null;
        } catch (Throwable th5) {
            th = th5;
            byteArrayInputStream = null;
            gZIPInputStream = null;
        }
    }
}
