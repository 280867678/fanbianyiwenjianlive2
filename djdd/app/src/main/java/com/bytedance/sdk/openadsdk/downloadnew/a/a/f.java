package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.core.widget.b;
import com.bytedance.sdk.openadsdk.utils.g;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.a.a.a.i;
import d.k.a.a.a.d.c;
import java.lang.ref.WeakReference;

/* compiled from: LibUIFactory.java */
/* loaded from: classes.dex */
public class f implements i {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f2970a;

    /* renamed from: b  reason: collision with root package name */
    private String f2971b = m1977("뷡枃ẖ뇴潮잏ᒲ꣗\ue031媒㇙\uffdd營彦ざ葞鐕").intern();

    /* compiled from: LibUIFactory.java */
    /* loaded from: classes.dex */
    class a implements DialogInterface {
        a() {
        }

        /* renamed from: ًًٌٌٍََُُُُِّّْْْْٟٟٜٜٟٕٕٛٚٞ٘٘ٙٓٞٓٛٛٓٗ٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m1991(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-559824785);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٍٍٍٍََُُِِّّْْْْٟٜٖٜٖٟٜٟٜ٘ٝٙٗٔٓٙ٘ٞٛٙٞ٘ٝٓ  reason: not valid java name and contains not printable characters */
        private static String m1992(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32453));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35410));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62314));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.DialogInterface
        public void cancel() {
        }

        @Override // android.content.DialogInterface
        public void dismiss() {
        }
    }

    public f(Context context) {
        this.f2970a = new WeakReference<>(context);
    }

    private void c(final c cVar) {
        g.a aVar = new g.a() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.f.6
            /* renamed from: ًًٌٌَََُُُُِّّّْٕٖٕٜٖٜٙٙٙٚٔٔٝٗٔٚٔٙٚ٘ٚٞٝٓ  reason: not valid java name and contains not printable characters */
            private static int m1989(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1856308730);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٍَََََََِِِّّْْٖٕٜٕٜٖ٘٘ٛٗٙٗٓٛٛٚٞٛٝٙٛ  reason: not valid java name and contains not printable characters */
            private static String m1990(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 41623));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 13465));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 20185));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.g.a
            public void a() {
                c.AbstractC0284c cVar2 = cVar.f9631h;
                if (cVar2 != null) {
                    cVar2.c(new a());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.utils.g.a
            public void b() {
                c.AbstractC0284c cVar2 = cVar.f9631h;
                if (cVar2 != null) {
                    cVar2.b(new a());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.utils.g.a
            public void c() {
                c.AbstractC0284c cVar2 = cVar.f9631h;
                if (cVar2 != null) {
                    cVar2.a(new a());
                }
            }
        };
        if (cVar.f9633j == 1) {
            g.a(String.valueOf(cVar.hashCode()), cVar.f9625b, cVar.f9626c, cVar.f9627d, cVar.f9628e, aVar);
        } else {
            g.a(String.valueOf(cVar.hashCode()), cVar.f9625b, cVar.f9626c, aVar);
        }
    }

    /* renamed from: ًًًٍٍٍٍٍََُُِْٟٕٖٕٟٟٓٓٝٙٓٞٔٔٚٗٓٗٔٗ٘ٞٝٔٝٞ  reason: not valid java name and contains not printable characters */
    private static String m1977(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57363));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14467));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18269));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍَُُِّّّّْٖٜٟٜٕٖٚٗ٘٘ٓٝٗٛٞٗٗٚٛٙٔ٘ٛٞٛٔ  reason: not valid java name and contains not printable characters */
    private static int m1978(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1183520988);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // d.k.a.a.a.a.i
    public void a(@h0 Context context, String str, Drawable drawable, int i2) {
        if (!TextUtils.isEmpty(this.f2971b) && this.f2971b.equals(str)) {
            str = m1977("뷡枃ẖ뇴潮").intern();
        }
        Toast.makeText(context, str, 0).show();
    }

    private AlertDialog b(Activity activity, final c cVar) {
        return new b(activity).a(cVar.f9625b).b(cVar.f9626c).c(cVar.f9627d).d(cVar.f9628e).a(cVar.f9630g).a(new b.a() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.f.5
            /* renamed from: ًٌٌٍَََََِِِّّّْٜٜٕٖٜٜٜ٘ٔٙٗٙٚٗ٘ٝٔٞٓٗٞٙٓٝ  reason: not valid java name and contains not printable characters */
            private static String m1987(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 48475));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 18956));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 4522));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًًٌٌَُُِّْْْٖٟٜٟٜٕٕٜٜٖٞٝٔٛ٘ٔٛٚٚٝٔٔٞٙٚ  reason: not valid java name and contains not printable characters */
            private static int m1988(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1949061945);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.b.a
            public void a(Dialog dialog) {
                c.AbstractC0284c cVar2 = cVar.f9631h;
                if (cVar2 != null) {
                    cVar2.c(dialog);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.b.a
            public void b(Dialog dialog) {
                c.AbstractC0284c cVar2 = cVar.f9631h;
                if (cVar2 != null) {
                    cVar2.b(dialog);
                }
            }
        }).a(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.f.4
            /* renamed from: ًًًًٌٌٍٍٍََُُُُِِِِِِِّٕٟٜٜٜٟٝ٘ٛٞٙٞٚٗٓٓٚ  reason: not valid java name and contains not printable characters */
            private static String m1985(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 25121));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 13856));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 20034));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٍَّْْٟٖٜٖٜٟٞٔٞٛٚٝٚٗٔٞ٘ٝٞٝٛٔٝٝ٘ٔٞٞ٘ٚ  reason: not valid java name and contains not printable characters */
            private static int m1986(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1446372024);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                c.AbstractC0284c cVar2 = cVar.f9631h;
                if (cVar2 != null) {
                    cVar2.a(dialogInterface);
                }
            }
        });
    }

    /* renamed from: a */
    public AlertDialog b(@g0 c cVar) {
        if (cVar == null) {
            return null;
        }
        Context context = cVar.f9624a;
        if (context != null && (context instanceof Activity)) {
            return a((Activity) context, cVar);
        }
        c(cVar);
        return null;
    }

    private AlertDialog a(Activity activity, final c cVar) {
        if (cVar.f9633j == 1) {
            AlertDialog b2 = b(activity, cVar);
            b2.show();
            return b2;
        }
        AlertDialog.Builder onCancelListener = new AlertDialog.Builder(activity, z.g(activity, Build.VERSION.SDK_INT >= 21 ? m1977("\ue047㣫䜸ﾒ\ue076㢭䜙ﾖ\ue072㣯䜲ﾘ\ue03d㣗䜉ﾻ\ue07c㣴䜳ﾓ\ue07c㣢䜹").intern() : m1977("\ue047㣫䜸ﾒ\ue076㢭䜙ﾖ\ue072㣯䜲ﾘ\ue03d㣗䜉ﾻ\ue07c㣴䜳ﾓ\ue07c㣢䜹ﾰ\ue07f㣧").intern())).setTitle(cVar.f9625b).setMessage(cVar.f9626c).setPositiveButton(cVar.f9627d, new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.f.3
            /* renamed from: ًًًًٌٍٍَََِِِِّٟٟٖٟٕٜٕٗٚٙٝٛٚٚٝٞٔٗ٘ٞٛٔٛٞٔ  reason: not valid java name and contains not printable characters */
            private static String m1983(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 10872));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 33235));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 880));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٍٍٍََُِِّّّْْْٜٜٖٟٟٖٜٛٗٓٚٛٙٞٞٓٔٔٗٞٔٞٗٞٞ  reason: not valid java name and contains not printable characters */
            private static int m1984(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-2107686059);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                c.AbstractC0284c cVar2 = cVar.f9631h;
                if (cVar2 != null) {
                    cVar2.c(dialogInterface);
                }
            }
        }).setNegativeButton(cVar.f9628e, new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.f.2
            /* renamed from: ٌٌٌٍٍٍَْٜٟٖٕٕٟٖٖٕٕٖٛ٘ٔٓٔٙٙٔٞٝٔ٘ٝٙٝٔٔٗٞٙٗ  reason: not valid java name and contains not printable characters */
            private static int m1981(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-371462822);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٍٍٍَُُُُُِِِّّْْٟٜٟٕٟٖٕٛٛٓٗٔٚٗٞٙ٘ٞٚٝٚ٘  reason: not valid java name and contains not printable characters */
            private static String m1982(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 52281));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 36773));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 56260));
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
                c.AbstractC0284c cVar2 = cVar.f9631h;
                if (cVar2 != null) {
                    cVar2.b(dialogInterface);
                }
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.f.1
            /* renamed from: ًًًًٌٌٌٌٍٍٍُِّّّّّٖٟٕٜٖٟٟٕٟٚٛٚ٘ٔٙٙٗٗٗٝٗٗ  reason: not valid java name and contains not printable characters */
            private static int m1979(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 550093899;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٍٍََُُُُِِِِْٕٖٟٜٟٕٚٗٞٗٝٙٚٔٝٛٞٗٙٔٝٛٔٗ  reason: not valid java name and contains not printable characters */
            private static String m1980(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 6309));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 60407));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 51439));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                c.AbstractC0284c cVar2 = cVar.f9631h;
                if (cVar2 != null) {
                    cVar2.a(dialogInterface);
                }
            }
        });
        Drawable drawable = cVar.f9630g;
        if (drawable != null) {
            onCancelListener.setIcon(drawable);
        }
        AlertDialog create = onCancelListener.create();
        create.show();
        return create;
    }
}
