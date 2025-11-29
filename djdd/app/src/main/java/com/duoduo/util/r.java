package com.duoduo.util;

import android.content.Context;
import android.support.v4.content.c;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Arrays;

/* compiled from: IOUtils.java */
/* loaded from: classes.dex */
public class r {
    public static final int MAX_BUFFER_BYTES = 2048;

    public static void a(String str, String str2) {
    }

    public static byte[] a(InputStream inputStream, int i2) throws IOException {
        if (i2 <= 0) {
            return null;
        }
        int i3 = 0;
        try {
            byte[] bArr = new byte[i2];
            while (i3 < i2) {
                try {
                    int read = inputStream.read(bArr, i3, i2 - i3);
                    if (read <= 0) {
                        break;
                    }
                    i3 += read;
                } catch (IndexOutOfBoundsException e2) {
                    e2.printStackTrace();
                    return null;
                }
            }
            return bArr;
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    public static CharSequence b(InputStream inputStream, int i2) throws IOException {
        Exception e2;
        ByteArrayOutputStream byteArrayOutputStream;
        int min = Math.min(i2, (int) MAX_BUFFER_BYTES);
        try {
            byte[] bArr = new byte[min];
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(MAX_BUFFER_BYTES);
                while (i2 > 0) {
                    try {
                        int read = inputStream.read(bArr, 0, min);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                        i2 -= read;
                    } catch (Exception e3) {
                        e2 = e3;
                        e2.printStackTrace();
                        byteArrayOutputStream.close();
                        return null;
                    }
                }
                String byteArrayOutputStream2 = byteArrayOutputStream.toString();
                byteArrayOutputStream.close();
                return byteArrayOutputStream2;
            } catch (Exception e4) {
                e2 = e4;
                byteArrayOutputStream = null;
            }
        } catch (OutOfMemoryError unused) {
        }
    }

    public static ReadableByteChannel c(InputStream inputStream) {
        if (inputStream != null) {
            return Channels.newChannel(inputStream);
        }
        return null;
    }

    public static long d(InputStream inputStream) throws IOException {
        try {
            byte[] bArr = new byte[4];
            if (inputStream.markSupported()) {
                inputStream.mark(4);
            }
            int read = inputStream.read(bArr, 0, 4);
            if (read <= 0) {
                return -1L;
            }
            if (read >= 4) {
                return ((bArr[0] << 24) & (-16777216)) | ((bArr[1] << 16) & 16711680) | ((bArr[2] << 8) & 65280) | (bArr[3] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            }
            inputStream.reset();
            return -1L;
        } catch (OutOfMemoryError unused) {
            return -1L;
        }
    }

    public static String e(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        Exception e2;
        boolean z;
        String str = null;
        if (inputStream != null) {
            try {
                byte[] bArr = new byte[1024];
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream(MAX_BUFFER_BYTES);
                    while (true) {
                        z = false;
                        try {
                            int read = inputStream.read(bArr, 0, 1024);
                            if (read <= 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                            try {
                                Thread.sleep(10L);
                            } catch (InterruptedException unused) {
                                z = true;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            byteArrayOutputStream.close();
                            inputStream.close();
                            return str;
                        }
                    }
                    if (!z) {
                        str = byteArrayOutputStream.toString();
                    }
                    byteArrayOutputStream.close();
                    inputStream.close();
                } catch (Exception e4) {
                    e2 = e4;
                    byteArrayOutputStream = null;
                }
            } catch (OutOfMemoryError unused2) {
            }
        }
        return str;
    }

    public static byte[] f(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        Exception e2;
        boolean z;
        byte[] bArr = null;
        if (inputStream != null) {
            try {
                byte[] bArr2 = new byte[MAX_BUFFER_BYTES];
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream(MAX_BUFFER_BYTES);
                    while (true) {
                        z = false;
                        try {
                            int read = inputStream.read(bArr2, 0, MAX_BUFFER_BYTES);
                            if (read <= 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, read);
                            try {
                                Thread.sleep(10L);
                            } catch (InterruptedException unused) {
                                z = true;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            byteArrayOutputStream.close();
                            inputStream.close();
                            return bArr;
                        }
                    }
                    if (!z) {
                        bArr = byteArrayOutputStream.toByteArray();
                    }
                    byteArrayOutputStream.close();
                    inputStream.close();
                } catch (Exception e4) {
                    e2 = e4;
                    byteArrayOutputStream = null;
                }
            } catch (OutOfMemoryError unused2) {
            }
        }
        return bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
        r0.append(m4065("綉⿱").intern());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String g(java.io.InputStream r5) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = -1
            r2 = -1
        L_0x0007:
            int r2 = r5.read()     // Catch: Exception -> 0x0028
            if (r2 == r1) goto L_0x0036
            char r3 = (char) r2     // Catch: Exception -> 0x0028
            r4 = 10
            if (r3 != r4) goto L_0x0020
            java.lang.String r5 = "綉⿱"
            java.lang.String r5 = m4065(r5)     // Catch: Exception -> 0x0028
            java.lang.String r5 = r5.intern()     // Catch: Exception -> 0x0028
            r0.append(r5)     // Catch: Exception -> 0x0028
            goto L_0x0036
        L_0x0020:
            r4 = 13
            if (r3 == r4) goto L_0x0007
            r0.append(r3)     // Catch: Exception -> 0x0028
            goto L_0x0007
        L_0x0028:
            int r5 = r0.length()
            if (r5 != 0) goto L_0x0036
            if (r2 != r1) goto L_0x0033
            r5 = 0
            return r5
        L_0x0033:
            java.lang.String r5 = ""
            return r5
        L_0x0036:
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.r.g(java.io.InputStream):java.lang.String");
    }

    public static int h(InputStream inputStream) throws IOException {
        try {
            byte[] bArr = new byte[2];
            if (inputStream.markSupported()) {
                inputStream.mark(2);
            }
            int read = inputStream.read(bArr);
            if (read <= 0) {
                return -1;
            }
            if (read != 1) {
                return ((bArr[0] << 8) & 65280) | (bArr[1] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            }
            inputStream.reset();
            return -1;
        } catch (OutOfMemoryError unused) {
            return -1;
        }
    }

    /* renamed from: ًٌٌٌٍٍَُُِِّّْْْٟٜٜٖٕٕٜٟٜٓٝٞٞٗٓٝٛٚٓٛٞٙٗٗ  reason: not valid java name and contains not printable characters */
    private static String m4065(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 32132));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12283));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25413));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍَََََِّْْٖٜٖٜٖٜٜٖٗٝٞٙٗ٘ٞٙٓٗٚٞٔٚٓٞٓٗٔٞ  reason: not valid java name and contains not printable characters */
    private static int m4066(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-487456859);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static CharSequence a(InputStream inputStream, int i2, String str) throws IOException {
        Exception e2;
        ByteArrayOutputStream byteArrayOutputStream;
        int min = Math.min(i2, (int) MAX_BUFFER_BYTES);
        try {
            byte[] bArr = new byte[min];
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(MAX_BUFFER_BYTES);
                while (i2 > 0) {
                    try {
                        int read = inputStream.read(bArr, 0, min);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                        i2 -= read;
                    } catch (Exception e3) {
                        e2 = e3;
                        e2.printStackTrace();
                        byteArrayOutputStream.close();
                        return null;
                    }
                }
                String byteArrayOutputStream2 = byteArrayOutputStream.toString(str);
                byteArrayOutputStream.close();
                return byteArrayOutputStream2;
            } catch (Exception e4) {
                e2 = e4;
                byteArrayOutputStream = null;
            }
        } catch (OutOfMemoryError unused) {
        }
    }

    public static void b(OutputStream outputStream, int i2) throws IOException {
        outputStream.write(new byte[]{(byte) ((i2 >> 8) & ISdkLite.REGION_UNSET), (byte) (i2 & ISdkLite.REGION_UNSET)});
        outputStream.flush();
    }

    public static long b(InputStream inputStream) throws IOException {
        long j2 = 0;
        if (inputStream != null) {
            try {
                byte[] bArr = new byte[1024];
                try {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        j2 = -1;
                    }
                    while (read != -1) {
                        j2 += read;
                        read = inputStream.read(bArr);
                    }
                } catch (IOException e2) {
                    throw e2;
                }
            } catch (OutOfMemoryError unused) {
            }
        }
        return j2;
    }

    public static void a(OutputStream outputStream, int i2) throws IOException {
        outputStream.write(new byte[]{(byte) ((i2 >> 24) & ISdkLite.REGION_UNSET), (byte) ((i2 >> 16) & ISdkLite.REGION_UNSET), (byte) ((i2 >> 8) & ISdkLite.REGION_UNSET), (byte) (i2 & ISdkLite.REGION_UNSET)});
        outputStream.flush();
    }

    public static void a(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes());
        outputStream.flush();
    }

    public static String b(InputStream inputStream, String str) throws IOException {
        Exception e2;
        ByteArrayOutputStream byteArrayOutputStream;
        boolean z;
        String str2 = null;
        if (inputStream != null) {
            try {
                byte[] bArr = new byte[1024];
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream(MAX_BUFFER_BYTES);
                    while (true) {
                        z = false;
                        try {
                            int read = inputStream.read(bArr, 0, 1024);
                            if (read <= 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                            try {
                                Thread.sleep(10L);
                            } catch (InterruptedException unused) {
                                z = true;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            byteArrayOutputStream.close();
                            inputStream.close();
                            return str2;
                        }
                    }
                    if (!z) {
                        str2 = byteArrayOutputStream.toString(str);
                    }
                    byteArrayOutputStream.close();
                    inputStream.close();
                } catch (Exception e4) {
                    e2 = e4;
                    byteArrayOutputStream = null;
                }
            } catch (OutOfMemoryError unused2) {
            }
        }
        return str2;
    }

    public static void a(OutputStream outputStream, String str, String str2) throws IOException {
        outputStream.write(str.getBytes(str2));
        outputStream.flush();
    }

    public static void a(OutputStream outputStream, String str, int i2) throws IOException {
        byte[] bytes = str.getBytes(m4065("緱⾏挣ￒ綼").intern());
        if (i2 <= bytes.length) {
            outputStream.write(bytes, 0, i2);
        } else {
            outputStream.write(bytes);
            try {
                byte[] bArr = new byte[i2 - bytes.length];
                Arrays.fill(bArr, (byte) 0);
                outputStream.write(bArr);
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
            }
        }
        outputStream.flush();
    }

    public static int b(byte[] bArr, boolean z) {
        return (int) a(bArr, 2, z);
    }

    public static String b(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            String str = new String(bArr);
            fileInputStream.close();
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public static void a(OutputStream outputStream, String str, String str2, int i2) throws IOException {
        byte[] bytes = str.getBytes(str2);
        if (i2 <= bytes.length) {
            outputStream.write(bytes, 0, i2);
        } else {
            outputStream.write(bytes);
            try {
                byte[] bArr = new byte[i2 - bytes.length];
                Arrays.fill(bArr, (byte) 0);
                outputStream.write(bArr);
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
            }
        }
        outputStream.flush();
    }

    public static String b(String str) {
        return b(new File(str));
    }

    public static WritableByteChannel a(OutputStream outputStream) {
        if (outputStream != null) {
            return Channels.newChannel(outputStream);
        }
        return null;
    }

    public static byte[] a(int i2) {
        if (i2 > 0) {
            try {
                byte[] bArr = new byte[i2];
                Arrays.fill(bArr, (byte) 0);
                return bArr;
            } catch (OutOfMemoryError unused) {
                return null;
            }
        } else {
            throw new IllegalArgumentException(m4065("編⾞挫ﾘ緰⾓捥ﾒ緱⾈挱\uffdf緦⾞捥ﾘ緰\u2fdb捵").intern());
        }
    }

    public static int a(byte[] bArr, int i2, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            throw new NullPointerException(m4065("緷⾔挰ﾍ緧⾞捥ﾐ緶\u2fdb挱ﾞ緶⾜挠ﾋ綤⾚挷ﾍ緥⾂捥ﾖ緷\u2fdb挫ﾊ編⾗捤").intern());
        }
        int length = bArr.length;
        int length2 = bArr2.length;
        if (i2 >= length || length - i2 < length2) {
            return -1;
        }
        while (i2 <= length - length2) {
            int i3 = 0;
            while (i3 < length2 && bArr[i2 + i3] == bArr2[i3]) {
                i3++;
            }
            if (i3 == length2) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static int a(byte[] bArr, boolean z) {
        return (int) a(bArr, 4, z);
    }

    public static long a(byte[] bArr, int i2, boolean z) {
        if (bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException(m4065("緦⾂挱ﾚ綤⾚挷ﾍ緥⾂捥ﾖ緷\u2fdb挫ﾊ編⾗捥ﾐ緶\u2fdb挠ﾒ練⾏挼\uffde").intern());
        }
        int min = Math.min(i2, bArr.length);
        long j2 = 0;
        if (z) {
            for (int i3 = 0; i3 < min; i3++) {
                j2 = (j2 << 8) | (bArr[i3] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            }
        } else {
            for (int i4 = min - 1; i4 >= 0; i4--) {
                j2 = (j2 << 8) | (bArr[i4] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            }
        }
        return j2;
    }

    public static String a(InputStream inputStream, String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, str));
            StringBuilder sb = new StringBuilder();
            while (true) {
                try {
                    try {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            sb.append(readLine + m4065("綎").intern());
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        bufferedReader.close();
                        inputStream.close();
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                        inputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                    throw th;
                }
            }
            bufferedReader.close();
            inputStream.close();
            return sb.toString();
        } catch (UnsupportedEncodingException e5) {
            e5.printStackTrace();
            return "";
        }
    }

    public static byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = inputStream.read(bArr, 0, 1024);
                    if (read <= 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    byteArrayOutputStream.close();
                    return null;
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused) {
            }
            return byteArray;
        } catch (OutOfMemoryError unused2) {
            byteArrayOutputStream.close();
            return null;
        }
    }

    public static byte[] a(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] a(String str) {
        return a(new File(str));
    }

    public static void a(Closeable... closeableArr) {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public static boolean a() {
        return -1 != c.a((Context) App.d(), m4065("緥⾕挡ﾍ緫⾒挡\uffd1練⾞挷ﾒ緭⾈挶ﾖ緫⾕捫ﾭ緁⾺持ﾠ緁⾣挑ﾺ緖⾵挄ﾳ緛⾨挑ﾰ緖⾺挂ﾺ").intern());
    }
}
