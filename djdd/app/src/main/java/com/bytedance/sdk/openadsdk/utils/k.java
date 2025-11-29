package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.os.Environment;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* compiled from: FileUtils.java */
/* loaded from: classes.dex */
public class k {

    /* compiled from: FileUtils.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.k$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ٌٍٍٍََِّّّْْْٟٕٜٜٜٖٖٖٟٓٞٞٔٞٗٔٓٞٝٙٚ٘ٙٙٗٞٞ  reason: not valid java name and contains not printable characters */
        private static int m2483(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1155545402);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍَََُّّْٟٖٟٜٖٕٖٖٖٜٕٙٔٔٔٛٓٗٝٗٔٓٞٝ٘٘ٙٔٓٔ  reason: not valid java name and contains not printable characters */
        private static String m2484(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13424));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23326));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 16530));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: FileUtils.java */
    /* loaded from: classes.dex */
    private static final class a implements Comparator<File> {
        private a() {
        }

        private int a(long j2, long j3) {
            if (j2 < j3) {
                return -1;
            }
            return j2 == j3 ? 0 : 1;
        }

        /* renamed from: ٌٍٍََُُُُِّّْْٕٟٟٕٜٖٟٕٜٜٛٞٛٙٓٞٝٓ٘ٗٚٔ٘ٞٙٔ  reason: not valid java name and contains not printable characters */
        private static int m2485(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1631091210;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍٍَََُِِْْْْٜٜٟٟٕٜٖٖٞ٘ٓٛٝٝٓٗٓٔٔٛٝٔ٘  reason: not valid java name and contains not printable characters */
        private static String m2486(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 55874));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 45439));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 16048));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: a */
        public int compare(File file, File file2) {
            return a(file.lastModified(), file2.lastModified());
        }

        /* synthetic */ a(AnonymousClass1 r1) {
            this();
        }
    }

    public static File a(Context context, boolean z, String str, String str2) {
        String a2 = a(context);
        if (z) {
            str = m2482("麣").intern() + x.a(context) + m2482("麡").intern() + str;
        }
        String str3 = a2 + str;
        File file = new File(str3);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(str3, str2);
    }

    public static void b(File file) throws IOException {
        if (file.exists()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (!file.setLastModified(currentTimeMillis)) {
                e(file);
                if (file.lastModified() < currentTimeMillis) {
                    s.d(m2482("黊뵑ꙭﾚ黿").intern(), m2482("黀뵙꙲ﾋ麬뵕ꙮﾛ黥뵞Ꙩﾚ黨봘ꙥﾞ黸뵝꘡").intern() + new Date(file.lastModified()) + m2482("麬뵑꙲\uffdf黢뵗ꙵ\uffdf黿뵝ꙵ\uffdf黪뵗꙳\uffdf黪뵑ꙭﾚ麬").intern() + file.getAbsolutePath());
                }
            }
        }
    }

    public static void c(File file) {
        if (file != null && file.exists()) {
            try {
                if (file.isFile()) {
                    file.delete();
                } else {
                    File[] listFiles = file.listFiles();
                    if (listFiles != null && listFiles.length > 0) {
                        for (File file2 : listFiles) {
                            if (file2.isDirectory()) {
                                c(file2);
                            } else {
                                try {
                                    file2.delete();
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                    file.delete();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
        if (r2 == null) goto L_0x004d;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] d(java.io.File r7) {
        /*
            r0 = 0
            if (r7 == 0) goto L_0x004d
            boolean r1 = r7.isFile()
            if (r1 == 0) goto L_0x004d
            boolean r1 = r7.exists()
            if (r1 == 0) goto L_0x004d
            boolean r1 = r7.canRead()
            if (r1 == 0) goto L_0x004d
            long r1 = r7.length()
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L_0x004d
            long r1 = r7.length()     // Catch: all -> 0x0049
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: all -> 0x0049
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: all -> 0x0049
            r2.<init>(r7)     // Catch: all -> 0x0049
            int r7 = r1.intValue()     // Catch: all -> 0x0047
            byte[] r7 = new byte[r7]     // Catch: all -> 0x0047
            int r3 = r2.read(r7)     // Catch: all -> 0x0047
            long r3 = (long) r3     // Catch: all -> 0x0047
            long r5 = r1.longValue()     // Catch: all -> 0x0047
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x0043
            r2.close()     // Catch: all -> 0x0042
        L_0x0042:
            return r7
        L_0x0043:
            r2.close()     // Catch: all -> 0x004d
            goto L_0x004d
        L_0x0047:
            goto L_0x004a
        L_0x0049:
            r2 = r0
        L_0x004a:
            if (r2 == 0) goto L_0x004d
            goto L_0x0043
        L_0x004d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.k.d(java.io.File):byte[]");
    }

    private static void e(File file) throws IOException {
        long j2;
        long length = file.length();
        if (length == 0) {
            f(file);
            return;
        }
        RandomAccessFile randomAccessFile = null;
        try {
            randomAccessFile = new RandomAccessFile(file, m2482("黾뵏ꙥ").intern());
            j2 = length - 1;
        } catch (Throwable unused) {
        }
        try {
            randomAccessFile.seek(j2);
            byte readByte = randomAccessFile.readByte();
            randomAccessFile.seek(j2);
            randomAccessFile.write(readByte);
        } catch (Throwable unused2) {
            if (randomAccessFile == null) {
                return;
            }
            randomAccessFile.close();
        }
        randomAccessFile.close();
    }

    private static void f(File file) throws IOException {
        if (!file.delete() || !file.createNewFile()) {
            throw new IOException(m2482("黉뵊꙳ﾐ黾봘꙳ﾚ黯뵊Ꙥﾞ黸뵝꘡ﾅ黩뵊ꙮￒ黿뵑ꙻﾚ麬뵞Ꙩﾓ黩봘").intern() + file);
        }
    }

    /* renamed from: ًًًًٌٌٍٍَُُِِّٖٕٖٕٕٗٞٓٔٝٛ٘ٗٓٝٔٝٔٓٓٛٔٙ٘ٝ٘  reason: not valid java name and contains not printable characters */
    private static int m2481(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2112946037;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٍٍَََُُُُِِّْٕٟٕٖٕٖ٘ٝٞ٘٘ٗٝٔٓٓٞٚٔٔٗٝٞ  reason: not valid java name and contains not printable characters */
    private static String m2482(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40588));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48440));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42497));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private static String a(Context context) {
        File file;
        if (context == null) {
            return null;
        }
        if (m2482("黡뵗ꙴﾑ黸뵝ꙥ").intern().equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) {
            file = context.getExternalCacheDir();
        } else {
            file = null;
        }
        if (file == null) {
            file = context.getCacheDir();
        }
        if (file == null) {
            return null;
        }
        return file.getPath();
    }

    public static List<File> a(File file) {
        LinkedList linkedList = new LinkedList();
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return linkedList;
        }
        List<File> asList = Arrays.asList(listFiles);
        Collections.sort(asList, new a(null));
        return asList;
    }
}
