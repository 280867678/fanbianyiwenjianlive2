package com.ss.android.downloadlib.f;

import android.annotation.TargetApi;
import android.os.AsyncTask;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.e;

/* compiled from: AsyncTaskUtils.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    static final C0137b f5735a = new c(null);

    /* compiled from: AsyncTaskUtils.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {
        /* renamed from: ًًًٌٌٍَُُِِِِّّّّْْْٕٖٟٕٕٕٖٖٝٓٙ٘ٓٚٙٚٗ٘ٝٓ  reason: not valid java name and contains not printable characters */
        private static int m4840(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1141882078);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٍٍٍَََُُُُِِِِْْٕٕٕٜٖٕٖٛٛٙٚٛٚ٘ٗٞ٘ٗٚٔٝ  reason: not valid java name and contains not printable characters */
        private static String m4841(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 45559));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36482));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7251));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncTaskUtils.java */
    /* renamed from: com.ss.android.downloadlib.f.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0137b {
        private C0137b() {
        }

        /* renamed from: ًٌٌٍٍٍٍٍٍٍََِّْٕٕٟٕٖٖٟٜٕٓٓ٘ٔٓٗ٘ٓٝٝ٘ٙٙٝٝٛ  reason: not valid java name and contains not printable characters */
        private static int m4842(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-286101404);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍََََُِّّْْٕٕٕٕٟٖٕٟٟٖ٘ٓٙٙٓٓٔٞٙٝٚٔٙٞٙٓ  reason: not valid java name and contains not printable characters */
        private static String m4843(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41158));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33855));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 38344));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public <T> void a(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            try {
                asyncTask.execute(tArr);
            } catch (Throwable unused) {
            }
        }

        /* synthetic */ C0137b(a aVar) {
            this();
        }
    }

    /* compiled from: AsyncTaskUtils.java */
    @TargetApi(11)
    /* loaded from: classes.dex */
    private static class c extends C0137b {
        private c() {
            super(null);
        }

        /* renamed from: ًًٌٌٍٍََُِِْْْْْٕٕٜٖٕٕٟٖٔٔٓٗٓٝٓٚ٘ٔٓٝٝٓٔٓ  reason: not valid java name and contains not printable characters */
        private static String m4844(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 489));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 28127));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29093));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٌٌٍٍٍَََُُِّٟٜٖٕٕٕٟٖٔٚٗٓٙٔٓٙٔ٘ٛٞٓٞٚٙ  reason: not valid java name and contains not printable characters */
        private static int m4845(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 455367948;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.ss.android.downloadlib.f.b.C0137b
        public <T> void a(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            try {
                asyncTask.executeOnExecutor(e.c().a(), tArr);
            } catch (Throwable unused) {
            }
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    public static <T> void a(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
        f5735a.a(asyncTask, tArr);
    }

    /* renamed from: ًًٌٍٍَُُِِّْٕٜٕٖٟٖٕٕٚ٘٘ٞٓ٘ٚٓٔٞ٘ٛٙٓٝٚٚٗٙٙ  reason: not valid java name and contains not printable characters */
    private static int m4838(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 119558863;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٍٍٍََُُِِّّْٖٟٜٜٟ٘ٗٞٗٗٛٔٛٞٙٗٝٞ٘ٝٗٓٛٝٚ  reason: not valid java name and contains not printable characters */
    private static String m4839(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 39241));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34085));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64363));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
