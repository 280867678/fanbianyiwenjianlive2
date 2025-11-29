package com.duoduo.util;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: MessageBoxUtils.java */
/* loaded from: classes.dex */
public class a0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4775a = k0.b(m3879(-392653132));

    /* renamed from: b  reason: collision with root package name */
    private static final String f4776b = k0.b(m3879(-392653131));

    /* renamed from: c  reason: collision with root package name */
    private static final String f4777c = k0.b(m3879(-392653133));

    /* renamed from: d  reason: collision with root package name */
    private static final String f4778d = k0.b(m3879(-392653130));

    /* renamed from: e  reason: collision with root package name */
    private static final String f4779e = k0.b(m3879(-392653129));

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageBoxUtils.java */
    /* loaded from: classes.dex */
    public static class a implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f4780a;

        a(f fVar) {
            this.f4780a = fVar;
        }

        /* renamed from: ًًٌٌٌٌٍٍٍََُِِّّْٟٟٖٜٟٟٝٝٚ٘ٓٚٞٚٚٗٗٓٔٛٞٔٚ  reason: not valid java name and contains not printable characters */
        private static int m3881(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 80019399;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍََََِِِِِْْٖٜٖٖٟٜٜٖٕٖٖٕٜٗٙٔ٘ٚٛٛٔٚٝٗٞ  reason: not valid java name and contains not printable characters */
        private static String m3882(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1335));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36617));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 483));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            f fVar = this.f4780a;
            if (fVar != null) {
                fVar.a(i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageBoxUtils.java */
    /* loaded from: classes.dex */
    public static class b implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f4781a;

        b(f fVar) {
            this.f4781a = fVar;
        }

        /* renamed from: ًٌٌٍُُُِِِِّْْْٕٜٕٕٕٟٟٕٖٖٟٛٞٗٛٓٙٝٗٔٞٓٔ٘ٚ  reason: not valid java name and contains not printable characters */
        private static String m3883(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27050));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59014));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6435));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍََِْْْْٖٟٖٖٕٖٜٕٛٔٞٛٗٓٝٓٛ٘ٝٓٞ٘ٞ٘ٓٗٛ  reason: not valid java name and contains not printable characters */
        private static int m3884(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1905362864;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            f fVar = this.f4781a;
            if (fVar != null) {
                fVar.a(i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageBoxUtils.java */
    /* loaded from: classes.dex */
    public static class c implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f4782a;

        c(f fVar) {
            this.f4782a = fVar;
        }

        /* renamed from: ًًٌٌٍََِّّْْٖٖٜٖٖٜٟٖٟٜ٘ٗٚٓٔٓٛٗٓ٘ٙٛٚٝٝٝٙ٘  reason: not valid java name and contains not printable characters */
        private static String m3885(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 30643));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43255));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58958));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: َََُُِِِِِّْٟٖٜٕٕٖٖٜٜٟٕٔٗٔ٘ٓٛٓٓٚٓٞ٘ٝٗٗٙٙ  reason: not valid java name and contains not printable characters */
        private static int m3886(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 24670635;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            f fVar = this.f4782a;
            if (fVar != null) {
                fVar.a(i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageBoxUtils.java */
    /* loaded from: classes.dex */
    public static class d implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f4783a;

        d(f fVar) {
            this.f4783a = fVar;
        }

        /* renamed from: ًٌٌٌٍٍٍُُُِْْْْٕٖٕٟٟٚ٘ٗ٘ٙٚ٘٘ٔٝٓٞٝٓٚٙٗٗٙٝ  reason: not valid java name and contains not printable characters */
        private static int m3887(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-27320869);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍََََُِِّّّٖٕٟٟٜٜٕٖٞ٘ٗٚٔٓٗٛٛٗٚٚٗٛٞٛٚٝ  reason: not valid java name and contains not printable characters */
        private static String m3888(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 30795));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35533));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23754));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            f fVar = this.f4783a;
            if (fVar != null) {
                fVar.a(i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageBoxUtils.java */
    /* loaded from: classes.dex */
    public static class e implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f4784a;

        e(f fVar) {
            this.f4784a = fVar;
        }

        /* renamed from: ًٌٌٍَََُِْٖٟٜٟٟٖٜٗٙٚٗٙٛٙٗ٘ٞٓ٘ٝٔ٘ٗٗٙٛٛ٘ٞٔ  reason: not valid java name and contains not printable characters */
        private static String m3889(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3698));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13477));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15605));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍٍٍٍََُُُِِّّْٜٕٟٖٖٜٖٖٜٕٙٝٚٔٓ٘ٞٝٔٚٔ  reason: not valid java name and contains not printable characters */
        private static int m3890(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1766228679);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            f fVar = this.f4784a;
            if (fVar != null) {
                fVar.a(i2);
            }
        }
    }

    /* compiled from: MessageBoxUtils.java */
    /* loaded from: classes.dex */
    public interface f {
        /* renamed from: ًًٌٌٌٍَََِِّّّّْْٟٟٕٟٕٟٔٙٛٗٙٙٙٔٚٝٞٗٓٗٝ٘ٛ  reason: not valid java name and contains not printable characters */
        private static int m3891(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-724795089);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٍٍٍََُُُُُِِْٖٟٖٜٕٕٕٜٔٓٗٙٝٚٓٞٝٚٙٝٝٓ  reason: not valid java name and contains not printable characters */
        private static String m3892(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6828));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 388));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 44416));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(int i2);
    }

    public static void a(Activity activity, String str, f fVar, f fVar2) {
        a(activity, f4775a, str, f4776b, fVar, f4779e, fVar2, true);
    }

    public static void b(Activity activity, String str, f fVar, f fVar2) {
        a(activity, f4775a, str, f4777c, fVar, f4778d, fVar2, f4779e, null);
    }

    /* renamed from: ًًًًٌٌٍََُُُُِِِِْٟٕٟٖٖٕٕٕٜٖٜٟٔٔٓ٘ٗٙٚٝٓٗ  reason: not valid java name and contains not printable characters */
    private static int m3879(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1627828375;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍَََُِّّٟٕٟٕٟٕٟٖٟٛٝٚٞٛٗ٘ٞٞٙٚٗٚٔٝٗٗٛٔ  reason: not valid java name and contains not printable characters */
    private static String m3880(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16314));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63970));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 65454));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a(Activity activity, String str, String str2, f fVar, String str3, f fVar2, boolean z) {
        a(activity, f4775a, str, str2, fVar, str3, fVar2, z);
    }

    public static void a(Activity activity, String str, String str2, String str3, f fVar, String str4, f fVar2, boolean z) {
        AlertDialog.Builder positiveButton = new AlertDialog.Builder(activity).setTitle(str).setMessage(str2).setPositiveButton(str3, new a(fVar));
        if (str4 != null) {
            positiveButton = positiveButton.setNegativeButton(str4, new b(fVar2));
        }
        positiveButton.show().setCancelable(z);
    }

    public static void a(Activity activity, String str, String str2, f fVar, String str3, f fVar2) {
        a(activity, f4775a, str, str2, fVar, str3, fVar2, f4779e, null);
    }

    private static void a(Activity activity, String str, String str2, String str3, f fVar, String str4, f fVar2, String str5, f fVar3) {
        new AlertDialog.Builder(activity).setTitle(str).setMessage(str2).setPositiveButton(str3, new e(fVar)).setNeutralButton(str4, new d(fVar2)).setNegativeButton(str5, new c(fVar3)).show();
    }
}
