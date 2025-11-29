package com.qihoo.util;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: com.qihoo.util.ᵢˏ  reason: contains not printable characters */
/* loaded from: classes.dex */
public final class C0123 {
    /* renamed from: ًٌٍٍََِِِّّّّّّْْْْٖٟٖٕٛٝٔٛٞٚٚٚٙٛٚٛٔٙٞٚٓ  reason: not valid java name and contains not printable characters */
    private static String m4630(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43390));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29918));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44839));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍَُُُِّّْْْٖٕٕٖٜٜٜٜ٘ٔٛٝٝٗٝٚ٘ٗ٘ٓٔٞٗٗٔ  reason: not valid java name and contains not printable characters */
    private static int m4631(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-98768149);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d4, code lost:
        if (r3[18] == 62) goto L_0x00d6;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0198 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac A[Catch: all -> 0x01bb, Exception -> 0x01bd, TryCatch #26 {Exception -> 0x01bd, all -> 0x01bb, blocks: (B:26:0x00a2, B:28:0x00ac, B:30:0x00b3, B:32:0x00ba, B:34:0x00c1, B:36:0x00c8, B:38:0x00ce), top: B:149:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ce A[Catch: all -> 0x01bb, Exception -> 0x01bd, TRY_LEAVE, TryCatch #26 {Exception -> 0x01bd, all -> 0x01bb, blocks: (B:26:0x00a2, B:28:0x00ac, B:30:0x00b3, B:32:0x00ba, B:34:0x00c1, B:36:0x00c8, B:38:0x00ce), top: B:149:0x00a2 }] */
    /* renamed from: ᵢˋ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m4634() {
        /*
            Method dump skipped, instructions count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qihoo.util.C0123.m4634():boolean");
    }

    /* renamed from: ᵢˋ  reason: contains not printable characters */
    public static boolean m4635(Context context, String str, String str2, String str3) {
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        FileOutputStream fileOutputStream2;
        Throwable th;
        String str4 = str2 + m4630("ꥑ").intern() + str3;
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdir();
        }
        try {
            File file2 = new File(str4);
            if (file2.exists()) {
                InputStream open = context.getResources().getAssets().open(str);
                FileInputStream fileInputStream = new FileInputStream(file2);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(open);
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(fileInputStream);
                boolean z = m4636(bufferedInputStream, bufferedInputStream2);
                open.close();
                fileInputStream.close();
                bufferedInputStream.close();
                bufferedInputStream2.close();
                if (z) {
                    m4633((Closeable) null);
                    m4633((Closeable) null);
                    return true;
                }
            }
            inputStream = context.getResources().getAssets().open(str);
            try {
                fileOutputStream2 = new FileOutputStream(str4);
            } catch (Exception e2) {
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = null;
            }
            try {
                byte[] bArr = new byte[7168];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read > 0) {
                        fileOutputStream2.write(bArr, 0, read);
                    } else {
                        fileOutputStream2.flush();
                        m4633(fileOutputStream2);
                        m4633(inputStream);
                        return true;
                    }
                }
            } catch (Exception e3) {
                fileOutputStream = fileOutputStream2;
                m4633(fileOutputStream);
                m4633(inputStream);
                return false;
            } catch (Throwable th3) {
                th = th3;
                m4633(fileOutputStream2);
                m4633(inputStream);
                throw th;
            }
        } catch (Exception e4) {
            fileOutputStream = null;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream2 = null;
            inputStream = null;
        }
    }

    /* renamed from: ᵢˋ  reason: contains not printable characters */
    private static boolean m4636(BufferedInputStream bufferedInputStream, BufferedInputStream bufferedInputStream2) {
        try {
            int available = bufferedInputStream.available();
            int available2 = bufferedInputStream2.available();
            if (available != available2) {
                return false;
            }
            byte[] bArr = new byte[available];
            byte[] bArr2 = new byte[available2];
            bufferedInputStream.read(bArr);
            bufferedInputStream2.read(bArr2);
            for (int i2 = 0; i2 < available; i2++) {
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
            }
            return true;
        } catch (FileNotFoundException e2) {
            return false;
        } catch (IOException e3) {
            return false;
        }
    }

    /* renamed from: ᵢˋ  reason: contains not printable characters */
    private static void m4633(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e2) {
            }
        }
    }

    /* renamed from: ᵢˎ  reason: contains not printable characters */
    public static void m4637() {
        if (Build.VERSION.SDK_INT == 28) {
            try {
                Class.forName(m4632(m4630("ꤏ璠꽓ﾝ꤁璧꽓\uffc1ꤍ璡꽙ﾛꤋ璠꽃\uffc1ꤞ璣꼙\uffbfꤏ璭꽜ﾎ꤉璫꽧ﾎꤜ璽꽒ﾝꥊ璞꽖ﾌ꤅璯꽐ﾊ").intern())).getDeclaredConstructor(String.class).setAccessible(true);
            } catch (Throwable th) {
            }
            try {
                Class<?> cls = Class.forName(m4632(m4630("ꤏ璠꽓ﾝ꤁璧꽓\uffc1ꤏ璾꽇\uffc1꤯璭꽃ﾆꤘ璧꽃ﾖꤺ璦꽅ﾊꤏ璪").intern()));
                Method declaredMethod = cls.getDeclaredMethod(m4632(m4630("ꤍ璻꽅ﾝꤋ璠꽃ﾮꤍ璺꽞ﾙ꤇璺꽎ﾻ꤆璼꽒ﾎꤊ").intern()), new Class[0]);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(null, new Object[0]);
                Field declaredField = cls.getDeclaredField(m4632(m4630("꤃璆꽞ﾋꤊ璫꽙ﾮꤞ璧꽠ﾎꤜ璠꽞ﾁ꤉璝꽟ﾀꤙ璠").intern()));
                declaredField.setAccessible(true);
                declaredField.setBoolean(invoke, true);
            } catch (Throwable th2) {
            }
        }
    }

    /* renamed from: ᵢˋ  reason: contains not printable characters */
    public static String m4632(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            charArray[i2] = (char) (charArray[i2] ^ 16);
        }
        return String.valueOf(charArray);
    }
}
