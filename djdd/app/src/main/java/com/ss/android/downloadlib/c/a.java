package com.ss.android.downloadlib.c;

import a.b.a.g0;
import a.b.a.h0;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.a.a.a.i;
import d.k.a.a.a.d.c;

/* compiled from: DefaultDownloadUIFactory.java */
/* loaded from: classes.dex */
public class a implements i {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultDownloadUIFactory.java */
    /* renamed from: com.ss.android.downloadlib.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class DialogInterface$OnClickListenerC0133a implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.a.a.d.c f5710a;

        DialogInterface$OnClickListenerC0133a(d.k.a.a.a.d.c cVar) {
            this.f5710a = cVar;
        }

        /* renamed from: ًٌٌٌٌٍَُُِِّّْٕٖٟٜٜٜٞٔٔٞٓٓٗٝٚ٘ٞٔٞٙٙٝٚٞٛٛ  reason: not valid java name and contains not printable characters */
        private static String m4800(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28311));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64030));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18720));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍَُُُُُُِِّْٕٕٜٟٜٕٙٓٗٔ٘٘ٚٓ٘ٙٗٛٛ٘ٝٝٓٔ٘ٞ  reason: not valid java name and contains not printable characters */
        private static int m4801(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-147711350);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            c.AbstractC0284c cVar = this.f5710a.f9631h;
            if (cVar != null) {
                cVar.b(dialogInterface);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultDownloadUIFactory.java */
    /* loaded from: classes.dex */
    public static class b implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.a.a.d.c f5711a;

        b(d.k.a.a.a.d.c cVar) {
            this.f5711a = cVar;
        }

        /* renamed from: ًٌٌٌٍٍََُِِِِٜٖٕٜٟٕٕٟٜٖٞٓٛٚٝٝٔٚٝٗ٘ٛٝٗٓٗٛ  reason: not valid java name and contains not printable characters */
        private static int m4802(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 900197557;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍَََُُُُّّْْْٟٜٜٜ٘ٔٝٗ٘ٞٞٝٞٛٙٙ٘٘ٔٛٚ٘  reason: not valid java name and contains not printable characters */
        private static String m4803(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61528));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24543));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43353));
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
            c.AbstractC0284c cVar = this.f5711a.f9631h;
            if (cVar != null) {
                cVar.c(dialogInterface);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultDownloadUIFactory.java */
    /* loaded from: classes.dex */
    public static class c implements DialogInterface.OnCancelListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.a.a.d.c f5712a;

        c(d.k.a.a.a.d.c cVar) {
            this.f5712a = cVar;
        }

        /* renamed from: ًٌٌٍٍَُّّّْْْٜٜٜٕٖٕٖٕٖٖٔ٘ٗٙٓٚٚٞٓ٘ٔٛٙٛٞٝٛ  reason: not valid java name and contains not printable characters */
        private static String m4804(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28024));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 6986));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59644));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٍَُُّّّْْٜٕٕٟٖٖٜٜٓٞ٘ٛٝٗ٘ٛٓٔٝٓٛ٘ٓٞٗٙٛ  reason: not valid java name and contains not printable characters */
        private static int m4805(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-280428564);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            c.AbstractC0284c cVar = this.f5712a.f9631h;
            if (cVar != null) {
                cVar.a(dialogInterface);
            }
        }
    }

    /* renamed from: ًًٍَََُُُُِّْْْْْٖٕٕٟٟٜٕٟٙٙٗٙٗٞٓٔٓٚٝٔٞٙٚ  reason: not valid java name and contains not printable characters */
    private static int m4798(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1643596125);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٍٍََُُُِِّْْٜٕٟٕٜٕٕٞ٘ٚٚٛٝ٘ٙٛٔٞ٘ٙٗٞ  reason: not valid java name and contains not printable characters */
    private static String m4799(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19989));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60453));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44702));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.k.a.a.a.a.i
    public void a(@h0 Context context, String str, Drawable drawable, int i2) {
        Toast.makeText(context, str, 0).show();
    }

    @Override // d.k.a.a.a.a.i
    public Dialog b(@g0 d.k.a.a.a.d.c cVar) {
        return a(cVar);
    }

    private static Dialog a(d.k.a.a.a.d.c cVar) {
        if (cVar == null) {
            return null;
        }
        AlertDialog show = new AlertDialog.Builder(cVar.f9624a).setTitle(cVar.f9625b).setMessage(cVar.f9626c).setPositiveButton(cVar.f9627d, new b(cVar)).setNegativeButton(cVar.f9628e, new DialogInterface$OnClickListenerC0133a(cVar)).show();
        show.setCanceledOnTouchOutside(cVar.f9629f);
        show.setOnCancelListener(new c(cVar));
        Drawable drawable = cVar.f9630g;
        if (drawable != null) {
            show.setIcon(drawable);
        }
        return show;
    }
}
