package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.blankj.utilcode.util.s */
/* loaded from: classes.dex */
public final class ConvertUtils {

    /* renamed from: a */
    private static final int f12894a = 8192;

    /* renamed from: b */
    private static final char[] f12895b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: c */
    private static final char[] f12896c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static long m29088a(long j, int i) {
        if (j < 0) {
            return -1L;
        }
        return j * i;
    }

    /* renamed from: b */
    public static double m29066b(long j, int i) {
        if (j < 0) {
            return -1.0d;
        }
        return j / i;
    }

    /* renamed from: d */
    public static long m29050d(long j, int i) {
        return j * i;
    }

    private ConvertUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static String m29090a(int i) {
        return Integer.toHexString(i);
    }

    /* renamed from: a */
    public static int m29076a(String str) {
        return Integer.parseInt(str, 16);
    }

    /* renamed from: a */
    public static String m29072a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            for (int i = 7; i >= 0; i--) {
                sb.append(((b >> i) & 1) == 0 ? '0' : '1');
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static byte[] m29060b(String str) {
        int length = str.length() % 8;
        int length2 = str.length() / 8;
        if (length != 0) {
            while (length < 8) {
                str = "0" + str;
                length++;
            }
            length2++;
        }
        byte[] bArr = new byte[length2];
        for (int i = 0; i < length2; i++) {
            for (int i2 = 0; i2 < 8; i2++) {
                bArr[i] = (byte) (bArr[i] << 1);
                bArr[i] = (byte) (bArr[i] | (str.charAt((i * 8) + i2) - '0'));
            }
        }
        return bArr;
    }

    /* renamed from: b */
    public static char[] m29058b(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return null;
        }
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = (char) (bArr[i] & 255);
        }
        return cArr;
    }

    /* renamed from: a */
    public static byte[] m29068a(char[] cArr) {
        if (cArr == null || cArr.length <= 0) {
            return null;
        }
        int length = cArr.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) cArr[i];
        }
        return bArr;
    }

    /* renamed from: c */
    public static String m29052c(byte[] bArr) {
        return m29069a(bArr, true);
    }

    /* renamed from: a */
    public static String m29069a(byte[] bArr, boolean z) {
        if (bArr == null) {
            return "";
        }
        char[] cArr = z ? f12895b : f12896c;
        int length = bArr.length;
        if (length <= 0) {
            return "";
        }
        char[] cArr2 = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            cArr2[i] = cArr[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr2[i3] = cArr[bArr[i2] & 15];
        }
        return new String(cArr2);
    }

    /* renamed from: c */
    public static byte[] m29054c(String str) {
        if (UtilsBridge.m29853o(str)) {
            return new byte[0];
        }
        int length = str.length();
        if (length % 2 != 0) {
            str = "0" + str;
            length++;
        }
        char[] charArray = str.toUpperCase().toCharArray();
        byte[] bArr = new byte[length >> 1];
        for (int i = 0; i < length; i += 2) {
            bArr[i >> 1] = (byte) ((m29092a(charArray[i]) << 4) | m29092a(charArray[i + 1]));
        }
        return bArr;
    }

    /* renamed from: a */
    private static int m29092a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'A' && c <= 'F') {
            return (c - 'A') + 10;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: d */
    public static String m29048d(byte[] bArr) {
        return m29070a(bArr, "");
    }

    /* renamed from: a */
    public static String m29070a(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, m29046e(str));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return new String(bArr);
        }
    }

    /* renamed from: d */
    public static byte[] m29049d(String str) {
        return m29075a(str, "");
    }

    /* renamed from: a */
    public static byte[] m29075a(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(m29046e(str2));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return str.getBytes();
        }
    }

    /* renamed from: e */
    public static JSONObject m29045e(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new JSONObject(new String(bArr));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m29073a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.toString().getBytes();
    }

    /* renamed from: f */
    public static JSONArray m29043f(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new JSONArray(new String(bArr));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m29074a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        return jSONArray.toString().getBytes();
    }

    /* renamed from: a */
    public static <T> T m29071a(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        T createFromParcel = creator.createFromParcel(obtain);
        obtain.recycle();
        return createFromParcel;
    }

    /* renamed from: a */
    public static byte[] m29083a(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        parcelable.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object m29042g(byte[] r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.ObjectInputStream r1 = new java.io.ObjectInputStream     // Catch: all -> 0x001d, Exception -> 0x001f
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: all -> 0x001d, Exception -> 0x001f
            r2.<init>(r3)     // Catch: all -> 0x001d, Exception -> 0x001f
            r1.<init>(r2)     // Catch: all -> 0x001d, Exception -> 0x001f
            java.lang.Object r3 = r1.readObject()     // Catch: Exception -> 0x001b, all -> 0x002f
            r1.close()     // Catch: IOException -> 0x0016
            goto L_0x001a
        L_0x0016:
            r0 = move-exception
            r0.printStackTrace()
        L_0x001a:
            return r3
        L_0x001b:
            r3 = move-exception
            goto L_0x0021
        L_0x001d:
            r3 = move-exception
            goto L_0x0031
        L_0x001f:
            r3 = move-exception
            r1 = r0
        L_0x0021:
            r3.printStackTrace()     // Catch: all -> 0x002f
            if (r1 == 0) goto L_0x002e
            r1.close()     // Catch: IOException -> 0x002a
            goto L_0x002e
        L_0x002a:
            r3 = move-exception
            r3.printStackTrace()
        L_0x002e:
            return r0
        L_0x002f:
            r3 = move-exception
            r0 = r1
        L_0x0031:
            if (r0 == 0) goto L_0x003b
            r0.close()     // Catch: IOException -> 0x0037
            goto L_0x003b
        L_0x0037:
            r0 = move-exception
            r0.printStackTrace()
        L_0x003b:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.ConvertUtils.m29042g(byte[]):java.lang.Object");
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0033: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:22:0x0033 */
    /* renamed from: a */
    public static byte[] m29077a(Serializable serializable) {
        Throwable th;
        Exception e;
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        try {
            if (serializable == null) {
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeObject(serializable);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        objectOutputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return byteArray;
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Exception e5) {
                e = e5;
                objectOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (objectOutputStream2 != null) {
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: h */
    public static Bitmap m29041h(byte[] bArr) {
        return UtilsBridge.m29869h(bArr);
    }

    /* renamed from: a */
    public static byte[] m29087a(Bitmap bitmap) {
        return UtilsBridge.m29943a(bitmap);
    }

    /* renamed from: a */
    public static byte[] m29086a(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i) {
        return UtilsBridge.m29942a(bitmap, compressFormat, i);
    }

    /* renamed from: i */
    public static Drawable m29040i(byte[] bArr) {
        return UtilsBridge.m29865i(bArr);
    }

    /* renamed from: a */
    public static byte[] m29085a(Drawable drawable) {
        return UtilsBridge.m29941a(drawable);
    }

    /* renamed from: a */
    public static byte[] m29084a(Drawable drawable, Bitmap.CompressFormat compressFormat, int i) {
        return UtilsBridge.m29940a(drawable, compressFormat, i);
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: a */
    public static String m29089a(long j) {
        return m29056c(j, 3);
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: c */
    public static String m29056c(long j, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("precision shouldn't be less than zero!");
        } else if (j < 0) {
            throw new IllegalArgumentException("byteSize shouldn't be less than zero!");
        } else if (j < 1024) {
            return String.format("%." + i + "fB", Double.valueOf(j));
        } else if (j < 1048576) {
            return String.format("%." + i + "fKB", Double.valueOf(j / 1024.0d));
        } else if (j < IjkMediaMeta.f37937X) {
            return String.format("%." + i + "fMB", Double.valueOf(j / 1048576.0d));
        } else {
            return String.format("%." + i + "fGB", Double.valueOf(j / 1.073741824E9d));
        }
    }

    /* renamed from: e */
    public static long m29047e(long j, int i) {
        return j / i;
    }

    /* renamed from: f */
    public static String m29044f(long j, int i) {
        return UtilsBridge.m29949a(j, i);
    }

    /* renamed from: a */
    public static ByteArrayOutputStream m29081a(InputStream inputStream) {
        try {
            if (inputStream == null) {
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = inputStream.read(bArr, 0, 8192);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        try {
                            break;
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
                inputStream.close();
                return byteArrayOutputStream;
            } catch (IOException e2) {
                e2.printStackTrace();
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            throw th;
        }
    }

    /* renamed from: a */
    public ByteArrayInputStream m29079a(OutputStream outputStream) {
        if (outputStream == null) {
            return null;
        }
        return new ByteArrayInputStream(((ByteArrayOutputStream) outputStream).toByteArray());
    }

    /* renamed from: b */
    public static byte[] m29063b(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        return m29081a(inputStream).toByteArray();
    }

    /* renamed from: j */
    public static InputStream m29039j(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        return new ByteArrayInputStream(bArr);
    }

    /* renamed from: b */
    public static byte[] m29061b(OutputStream outputStream) {
        if (outputStream == null) {
            return null;
        }
        return ((ByteArrayOutputStream) outputStream).toByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.OutputStream m29038k(byte[] r2) {
        /*
            r0 = 0
            if (r2 == 0) goto L_0x0039
            int r1 = r2.length
            if (r1 > 0) goto L_0x0007
            goto L_0x0039
        L_0x0007:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x001a, IOException -> 0x001c
            r1.<init>()     // Catch: all -> 0x001a, IOException -> 0x001c
            r1.write(r2)     // Catch: IOException -> 0x0018, all -> 0x002c
            r1.close()     // Catch: IOException -> 0x0013
            goto L_0x0017
        L_0x0013:
            r2 = move-exception
            r2.printStackTrace()
        L_0x0017:
            return r1
        L_0x0018:
            r2 = move-exception
            goto L_0x001e
        L_0x001a:
            r2 = move-exception
            goto L_0x002e
        L_0x001c:
            r2 = move-exception
            r1 = r0
        L_0x001e:
            r2.printStackTrace()     // Catch: all -> 0x002c
            if (r1 == 0) goto L_0x002b
            r1.close()     // Catch: IOException -> 0x0027
            goto L_0x002b
        L_0x0027:
            r2 = move-exception
            r2.printStackTrace()
        L_0x002b:
            return r0
        L_0x002c:
            r2 = move-exception
            r0 = r1
        L_0x002e:
            if (r0 == 0) goto L_0x0038
            r0.close()     // Catch: IOException -> 0x0034
            goto L_0x0038
        L_0x0034:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0038:
            throw r2
        L_0x0039:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.ConvertUtils.m29038k(byte[]):java.io.OutputStream");
    }

    /* renamed from: a */
    public static String m29080a(InputStream inputStream, String str) {
        if (inputStream == null) {
            return "";
        }
        try {
            ByteArrayOutputStream a = m29081a(inputStream);
            return a == null ? "" : a.toString(m29046e(str));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static InputStream m29059b(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return new ByteArrayInputStream(str.getBytes(m29046e(str2)));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m29078a(OutputStream outputStream, String str) {
        if (outputStream == null) {
            return "";
        }
        try {
            return new String(m29061b(outputStream), m29046e(str));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static OutputStream m29053c(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return m29038k(str.getBytes(m29046e(str2)));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static List<String> m29055c(InputStream inputStream) {
        return m29062b(inputStream, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.String> m29062b(java.io.InputStream r4, java.lang.String r5) {
        /*
            r0 = 0
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: all -> 0x0029, IOException -> 0x002b
            r1.<init>()     // Catch: all -> 0x0029, IOException -> 0x002b
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x0029, IOException -> 0x002b
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: all -> 0x0029, IOException -> 0x002b
            java.lang.String r5 = m29046e(r5)     // Catch: all -> 0x0029, IOException -> 0x002b
            r3.<init>(r4, r5)     // Catch: all -> 0x0029, IOException -> 0x002b
            r2.<init>(r3)     // Catch: all -> 0x0029, IOException -> 0x002b
        L_0x0014:
            java.lang.String r4 = r2.readLine()     // Catch: IOException -> 0x0027, all -> 0x003b
            if (r4 == 0) goto L_0x001e
            r1.add(r4)     // Catch: IOException -> 0x0027, all -> 0x003b
            goto L_0x0014
        L_0x001e:
            r2.close()     // Catch: IOException -> 0x0022
            goto L_0x0026
        L_0x0022:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0026:
            return r1
        L_0x0027:
            r4 = move-exception
            goto L_0x002d
        L_0x0029:
            r4 = move-exception
            goto L_0x003d
        L_0x002b:
            r4 = move-exception
            r2 = r0
        L_0x002d:
            r4.printStackTrace()     // Catch: all -> 0x003b
            if (r2 == 0) goto L_0x003a
            r2.close()     // Catch: IOException -> 0x0036
            goto L_0x003a
        L_0x0036:
            r4 = move-exception
            r4.printStackTrace()
        L_0x003a:
            return r0
        L_0x003b:
            r4 = move-exception
            r0 = r2
        L_0x003d:
            if (r0 == 0) goto L_0x0047
            r0.close()     // Catch: IOException -> 0x0043
            goto L_0x0047
        L_0x0043:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0047:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.ConvertUtils.m29062b(java.io.InputStream, java.lang.String):java.util.List");
    }

    /* renamed from: b */
    public static Bitmap m29064b(Drawable drawable) {
        return UtilsBridge.m29904b(drawable);
    }

    /* renamed from: b */
    public static Drawable m29065b(Bitmap bitmap) {
        return UtilsBridge.m29905b(bitmap);
    }

    /* renamed from: a */
    public static Bitmap m29082a(View view) {
        return UtilsBridge.m29937a(view);
    }

    /* renamed from: a */
    public static int m29091a(float f) {
        return UtilsBridge.m29951a(f);
    }

    /* renamed from: b */
    public static int m29067b(float f) {
        return UtilsBridge.m29909b(f);
    }

    /* renamed from: c */
    public static int m29057c(float f) {
        return UtilsBridge.m29895c(f);
    }

    /* renamed from: d */
    public static int m29051d(float f) {
        return UtilsBridge.m29889d(f);
    }

    /* renamed from: e */
    private static String m29046e(String str) {
        return (UtilsBridge.m29853o(str) || !Charset.isSupported(str)) ? "UTF-8" : str;
    }
}
