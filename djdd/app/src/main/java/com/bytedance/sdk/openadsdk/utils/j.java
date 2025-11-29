package com.bytedance.sdk.openadsdk.utils;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import d.g.a.a.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: DigestUtils.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f3523a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        if (bArr != null) {
            return a(bArr, 0, bArr.length);
        }
        throw new NullPointerException(m2480("ଯ\u16faᤦﾚାᚣ᤻ﾌ୭᛭ᤧﾓଡ").intern());
    }

    public static String b(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(m2480("ଞᛋᤓￒ\u0b7fᚶᥤ").intern());
            instance.update(str.getBytes(m2480("ଘᛗᤔￒ୵").intern()));
            return a(instance.digest());
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            return "";
        } catch (NoSuchAlgorithmException e3) {
            e3.printStackTrace();
            return "";
        }
    }

    /* renamed from: ًٌٍٍَُُُِِِِِّّْْْٕٟٜٜٔ٘ٔٚٞٞ٘ٗ٘ٚٗٗٗٓٗٛٝٔ  reason: not valid java name and contains not printable characters */
    private static int m2479(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 371274674;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍٍٍٍَُُِّّْٖٕٕٖٟٖٟٟٜٜٕٚٙٓٞٞٓٝٗٗٓٚ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m2480(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2893));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5763));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 6482));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static String a(byte[] bArr, int i2, int i3) {
        if (bArr == null) {
            throw new NullPointerException(m2480("ଯ\u16faᤦﾚାᚣ᤻ﾌ୭᛭ᤧﾓଡ").intern());
        } else if (i2 < 0 || i2 + i3 > bArr.length) {
            throw new IndexOutOfBoundsException();
        } else {
            int i4 = i3 * 2;
            char[] cArr = new char[i4];
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = bArr[i6 + i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
                int i8 = i5 + 1;
                char[] cArr2 = f3523a;
                cArr[i5] = cArr2[i7 >> 4];
                i5 = i8 + 1;
                cArr[i8] = cArr2[i7 & 15];
            }
            return new String(cArr, 0, i4);
        }
    }

    public static String a(File file) {
        FileInputStream fileInputStream;
        Throwable th;
        try {
            MessageDigest instance = MessageDigest.getInstance(m2480("\u0b00ᛇᥧ").intern());
            if (instance == null) {
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[a.DEFAULT_SOCKET_BUFFER_SIZE];
                while (true) {
                    int read = fileInputStream.read(bArr, 0, bArr.length);
                    if (read <= 0) {
                        break;
                    }
                    instance.update(bArr, 0, read);
                }
                String a2 = a(instance.digest());
                try {
                    fileInputStream.close();
                } catch (Exception unused) {
                }
                return a2;
            } catch (Exception unused2) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    public static String a(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest instance = MessageDigest.getInstance(m2480("\u0b00ᛇᥧ").intern());
                    instance.update(str.getBytes(m2480("ଘᛗᤔￒ୵").intern()));
                    return a(instance.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
