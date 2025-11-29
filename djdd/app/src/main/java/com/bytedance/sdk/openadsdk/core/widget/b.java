package com.bytedance.sdk.openadsdk.core.widget;

import a.b.a.g0;
import a.b.a.h0;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: InstallDialog.java */
/* loaded from: classes.dex */
public class b extends AlertDialog {

    /* renamed from: a  reason: collision with root package name */
    private TextView f2762a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f2763b;

    /* renamed from: c  reason: collision with root package name */
    private Button f2764c;

    /* renamed from: d  reason: collision with root package name */
    private Button f2765d;

    /* renamed from: e  reason: collision with root package name */
    private Context f2766e;

    /* renamed from: f  reason: collision with root package name */
    private String f2767f;

    /* renamed from: g  reason: collision with root package name */
    private String f2768g;

    /* renamed from: h  reason: collision with root package name */
    private String f2769h;

    /* renamed from: i  reason: collision with root package name */
    private String f2770i;

    /* renamed from: j  reason: collision with root package name */
    private Drawable f2771j;

    /* renamed from: k  reason: collision with root package name */
    private a f2772k;

    /* compiled from: InstallDialog.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًٍَََََُُِِّْْْٕٟٖٟٕٜٖٟٟٖ٘ٛٞٙٞٓٝٚٝٓٞٝٝ  reason: not valid java name and contains not printable characters */
        private static int m1845(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 626281404;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍٍََُُُِِِّّّْْٜٖٟٜٖٗٙ٘ٚٞٞٛٝٔٚٗ٘ٔٝٝ  reason: not valid java name and contains not printable characters */
        private static String m1846(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38673));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 55319));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43911));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(Dialog dialog);

        void b(Dialog dialog);
    }

    public b(Context context) {
        super(context, z.g(context, m1839("胖뿼\ueb5bﾜ胗뿻\ueb70ﾐ胏뿗\ueb60ﾖ胃뿤\ueb6bﾘ").intern()));
        this.f2766e = context;
    }

    private void b() {
        TextView textView = this.f2762a;
        if (textView != null) {
            textView.setText(this.f2767f);
            Drawable drawable = this.f2771j;
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = this.f2771j.getIntrinsicHeight();
                int c2 = ag.c(this.f2766e, 45.0f);
                if (intrinsicWidth > c2 || intrinsicWidth < c2) {
                    intrinsicWidth = c2;
                }
                if (intrinsicHeight > c2 || intrinsicHeight < c2) {
                    intrinsicHeight = c2;
                }
                this.f2771j.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                this.f2762a.setCompoundDrawables(this.f2771j, null, null, null);
                this.f2762a.setCompoundDrawablePadding(ag.c(this.f2766e, 10.0f));
            }
        }
        TextView textView2 = this.f2763b;
        if (textView2 != null) {
            textView2.setText(this.f2768g);
        }
        Button button = this.f2764c;
        if (button != null) {
            button.setText(this.f2769h);
        }
        Button button2 = this.f2765d;
        if (button2 != null) {
            button2.setText(this.f2770i);
        }
    }

    /* renamed from: ًًًٌٌُُُُُِّّْْْٜٟٖٜٜٝٗٔٗٛٓٔٝٙٗٔٙ٘ٚٝ٘ٙٝٞ  reason: not valid java name and contains not printable characters */
    private static String m1839(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 32930));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49032));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60164));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًََََُُّْْْٖٕٜٜٕٕٟٚٓٔٙٓٛٓٚٛٗٝٔٝٗٗٔ٘٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m1840(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1470584486;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public b c(@g0 String str) {
        this.f2769h = str;
        return this;
    }

    public b d(@g0 String str) {
        this.f2770i = str;
        return this;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(z.f(this.f2766e, m1839("胖뿼\ueb5bﾖ背뿻\ueb70ﾞ胎뿤\ueb5bﾛ胋뿩\ueb68ﾐ胅뿗\ueb68ﾞ胛뿧\ueb71ﾋ").intern()));
        setCanceledOnTouchOutside(true);
        a();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        b();
    }

    private void a() {
        this.f2762a = (TextView) findViewById(z.e(this.f2766e, m1839("胖뿼\ueb5bﾖ背뿻\ueb70ﾞ胎뿤\ueb5bﾋ胋뿼\ueb68ﾚ").intern()));
        this.f2763b = (TextView) findViewById(z.e(this.f2766e, m1839("胖뿼\ueb5bﾖ背뿻\ueb70ﾞ胎뿤\ueb5bﾜ胍뿦\ueb70ﾚ背뿼").intern()));
        this.f2764c = (Button) findViewById(z.e(this.f2766e, m1839("胖뿼\ueb5bﾖ背뿻\ueb70ﾞ胎뿤\ueb5bﾝ胖뿦\ueb5bﾆ胇뿻").intern()));
        this.f2765d = (Button) findViewById(z.e(this.f2766e, m1839("胖뿼\ueb5bﾖ背뿻\ueb70ﾞ胎뿤\ueb5bﾝ胖뿦\ueb5bﾑ胍").intern()));
        this.f2764c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.b.1
            /* renamed from: ٌََََُُِِِّّّْْْٜٟٕٟٖٟٕٝٝٞٓٞٓٝٗٝٗ٘ٗٙٓٚ٘ٚ  reason: not valid java name and contains not printable characters */
            private static String m1841(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 14300));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 45443));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 41146));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٍٍٍَََِِّّْٟٜٜٕٕٟٖٞٝٛٚٚٚٝٝٙٝٝٙٓٝٚ٘ٓٛ  reason: not valid java name and contains not printable characters */
            private static int m1842(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1366700855);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.this.dismiss();
                if (b.this.f2772k != null) {
                    b.this.f2772k.a(b.this);
                }
            }
        });
        this.f2765d.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.b.2
            /* renamed from: ًًٌٍٍٍََُُُُِّّٟٕٜٖٟٕٖٓٙٓٞٙٙٗٚٓٞٓٞ٘ٗٗٛٛٞ  reason: not valid java name and contains not printable characters */
            private static int m1843(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1328502099;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٍٍََِِّٟٖٟٕٖٖٛٞٞٛٚٗٓٔٞٙٚٔٞٓٓٛٓٙٛٙٝٛٚ  reason: not valid java name and contains not printable characters */
            private static String m1844(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 33351));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 55398));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 48263));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.this.dismiss();
                if (b.this.f2772k != null) {
                    b.this.f2772k.b(b.this);
                }
            }
        });
    }

    public b a(@g0 String str) {
        this.f2767f = str;
        return this;
    }

    public b a(Drawable drawable) {
        this.f2771j = drawable;
        return this;
    }

    public b a(a aVar) {
        this.f2772k = aVar;
        return this;
    }

    public b a(@h0 DialogInterface.OnCancelListener onCancelListener) {
        setOnCancelListener(onCancelListener);
        return this;
    }

    public b b(@g0 String str) {
        this.f2768g = str;
        return this;
    }
}
