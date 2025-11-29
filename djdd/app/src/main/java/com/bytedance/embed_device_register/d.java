package com.bytedance.embed_device_register;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.pgl.sys.ces.out.ISdkLite;
import e.a.a.c.b;
import java.util.Map;

/* loaded from: classes.dex */
final class d {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final Runnable f1232a;

        /* renamed from: b  reason: collision with root package name */
        private final String f1233b;

        /* renamed from: c  reason: collision with root package name */
        private final String f1234c = Log.getStackTraceString(new RuntimeException(m538("\ue0c3憇仴ﾘ\ue0c5憛亽ﾌ\ue0d8憔仾ﾔ\ue0d8憇仼ﾜ\ue0c9").intern()));

        a(Runnable runnable, String str) {
            this.f1232a = runnable;
            this.f1233b = str;
        }

        /* renamed from: ًًًًٌٌٍٍٍَََِِِٕٜٖٖٖٜٜٖٞٞ٘ٛٗٙ٘ٗٝٛٚٞٓٛٓٞ٘  reason: not valid java name and contains not printable characters */
        private static int m537(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1002862692;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍَُِّْٟٖٖٖٕٖٜ٘ٔٝٓٛٝ٘ٔٞ٘ٝٝٝٚٔٙٓٞٛٚ٘ٗ  reason: not valid java name and contains not printable characters */
        private static String m538(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 57516));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25077));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20125));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f1232a.run();
            } catch (Exception e2) {
                e2.printStackTrace();
                c.a(m538("\ue0f8憇仼ﾜ\ue0c7憐仯ﾻ\ue0de").intern(), m538("\ue0f8憝仯ﾚ\ue0cd憑产").intern() + this.f1233b + m538("\ue08c憐以ﾜ\ue0c9憅仩ﾖ\ue0c3憛亗").intern() + this.f1234c, e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, b.FILTER_TYPE_DUPLICATE_MERGE) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: ًًًًٌٍٍَََُُُُِِّْْٖٟٜٟٕٖٗٚ٘ٗٓٞٗٞٓٚٚٓٗٚٙ  reason: not valid java name and contains not printable characters */
    private static int m535(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1534476975;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍَُُُِِِّّْْْٟٖٜٕٟٕٕٜٕٟٖٖٕٓٓ٘ٚٗٙٚٞٚٓٚ  reason: not valid java name and contains not printable characters */
    private static String m536(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 245));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39812));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45449));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long a(String str, long j2) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(String str, int i2) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Runnable runnable) {
        a((String) null, runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(@Nullable String str, Runnable runnable) {
        if (runnable != null) {
            if (TextUtils.isEmpty(str)) {
                str = m536("¡鯶뇨ﾜ\u009e鯡뇻ﾻ\u0087").intern();
            }
            new Thread(new a(runnable, str), str).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> void a(Map<K, V> map, K k2, V v) {
        if (k2 != null && v != null) {
            map.put(k2, v);
        }
    }
}
