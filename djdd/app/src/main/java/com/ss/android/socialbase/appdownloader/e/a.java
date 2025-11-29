package com.ss.android.socialbase.appdownloader.e;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.appdownloader.d;

/* compiled from: DefaultAlertDialogBuilder.java */
/* loaded from: classes.dex */
public class a extends d.e {

    /* renamed from: a  reason: collision with root package name */
    private AlertDialog.Builder f5784a;

    /* compiled from: DefaultAlertDialogBuilder.java */
    /* renamed from: com.ss.android.socialbase.appdownloader.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0140a implements d.k {

        /* renamed from: a  reason: collision with root package name */
        private AlertDialog f5785a;

        public C0140a(AlertDialog.Builder builder) {
            if (builder != null) {
                this.f5785a = builder.show();
            }
        }

        /* renamed from: ًٍٍٍَُُُِِِّْْْْٟٖٖٟٖٟٖٜٕٚٞٗٓٙٙ٘ٚٚٚٞٚٗ٘ٚ  reason: not valid java name and contains not printable characters */
        private static String m4932(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21656));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 1527));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 38935));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍََََََُُِِّّْْٖٖٟٖٕٟٕٝ٘ٔٔ٘ٝٚٞٙٛ٘٘ٗٗ  reason: not valid java name and contains not printable characters */
        private static int m4933(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1099918476);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.ss.android.socialbase.appdownloader.d.k
        public void a() {
            AlertDialog alertDialog = this.f5785a;
            if (alertDialog != null) {
                alertDialog.show();
            }
        }

        @Override // com.ss.android.socialbase.appdownloader.d.k
        public boolean b() {
            AlertDialog alertDialog = this.f5785a;
            if (alertDialog != null) {
                return alertDialog.isShowing();
            }
            return false;
        }
    }

    public a(Context context) {
        this.f5784a = new AlertDialog.Builder(context);
    }

    /* renamed from: ًٌٌٍٍٍََِِِّّّّْٜٖٕٟٟٝٝٙٞٙٛٝٔٓٛٛٓٗٗٛٚٓٙٙ  reason: not valid java name and contains not printable characters */
    private static String m4930(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64097));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51166));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18514));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌََََُُُِّْْٟٕٟٕٕٖٕٕٓٙٓٞٔٚٔ٘ٞٔٓ٘ٙ٘ٚٔٔٓ  reason: not valid java name and contains not printable characters */
    private static int m4931(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-943714692);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ss.android.socialbase.appdownloader.d.l
    public d.l a(int i2) {
        AlertDialog.Builder builder = this.f5784a;
        if (builder != null) {
            builder.setTitle(i2);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.d.l
    public d.l b(int i2, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = this.f5784a;
        if (builder != null) {
            builder.setPositiveButton(i2, onClickListener);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.d.l
    public d.l a(String str) {
        AlertDialog.Builder builder = this.f5784a;
        if (builder != null) {
            builder.setMessage(str);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.d.l
    public d.l a(int i2, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = this.f5784a;
        if (builder != null) {
            builder.setNegativeButton(i2, onClickListener);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.d.l
    public d.l a(DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder = this.f5784a;
        if (builder != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.d.l
    public d.k a() {
        return new C0140a(this.f5784a);
    }
}
