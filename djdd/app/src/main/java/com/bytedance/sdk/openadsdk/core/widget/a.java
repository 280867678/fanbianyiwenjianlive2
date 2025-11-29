package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: CustomCommonDialog.java */
/* loaded from: classes.dex */
public class a extends Dialog {

    /* renamed from: a  reason: collision with root package name */
    public AbstractC0069a f2749a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f2750b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f2751c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f2752d;

    /* renamed from: e  reason: collision with root package name */
    private Button f2753e;

    /* renamed from: f  reason: collision with root package name */
    private Button f2754f;

    /* renamed from: g  reason: collision with root package name */
    private View f2755g;

    /* renamed from: h  reason: collision with root package name */
    private Context f2756h;

    /* renamed from: i  reason: collision with root package name */
    private String f2757i;

    /* renamed from: j  reason: collision with root package name */
    private String f2758j;

    /* renamed from: k  reason: collision with root package name */
    private String f2759k;
    private String l;
    private int m = -1;
    private boolean n = false;

    /* compiled from: CustomCommonDialog.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0069a {
        /* renamed from: ًٌٌٍٍٍٍََُّّّّٟٜٖٟٜٜٜٜٜٝٔٙٝٓٛٝٛ٘ٚٙٔٔٝٔٙٙ  reason: not valid java name and contains not printable characters */
        private static String m1837(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28888));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 51260));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 46509));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍَََََُِِِْْٕٕٜٜ٘ٗٙٝٓٔٚٛٚٙٛٗٞٔٗٗٙٞٝ  reason: not valid java name and contains not printable characters */
        private static int m1838(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1363871512;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();

        void b();
    }

    public a(Context context) {
        super(context, z.g(context, m1832("뢩\u20fc⤨ﾜ뢨\u20fb⤃ﾐ뢰⃗⤓ﾖ뢼⃤⤘ﾘ").intern()));
        this.f2756h = context;
    }

    private void a() {
        this.f2754f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.a.1
            /* renamed from: ًًًٌٌٌٌٍَََِّْٜٕٖٜٖٖٟٕٜٝ٘ٞٔٛٝ٘ٞ٘ٔ٘٘ٓٝٔ٘ٓ  reason: not valid java name and contains not printable characters */
            private static int m1833(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-722216705);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٍٍُُِِّّْْْْٕٕٜٟٜٕٜٕٟٟٞٔ٘ٝٚٗٝٛٚٓٛٚٗٙٚٛ  reason: not valid java name and contains not printable characters */
            private static String m1834(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 62778));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 56411));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 54394));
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
                AbstractC0069a aVar = a.this.f2749a;
                if (aVar != null) {
                    aVar.a();
                }
            }
        });
        this.f2753e.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.a.2
            /* renamed from: ًًًًًٌٌَََُِِّّْْْٖٖٖٖٕٗ٘ٔٚٚٞٚٙٗٔٚٛ٘ٓٝ٘٘  reason: not valid java name and contains not printable characters */
            private static String m1835(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 59084));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 5693));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 17599));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٌٌٌَََُُّّّّْْٕٟٜٜٝٞٞٛٚٓٓٔٚٞٙٗٙٝٔٗٚٚٗٝ  reason: not valid java name and contains not printable characters */
            private static int m1836(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 576410121;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC0069a aVar = a.this.f2749a;
                if (aVar != null) {
                    aVar.b();
                }
            }
        });
    }

    private void b() {
        if (!TextUtils.isEmpty(this.f2758j)) {
            this.f2751c.setText(this.f2758j);
            this.f2751c.setVisibility(0);
        } else {
            this.f2751c.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.f2757i)) {
            this.f2752d.setText(this.f2757i);
        }
        if (!TextUtils.isEmpty(this.f2759k)) {
            this.f2754f.setText(this.f2759k);
        } else {
            this.f2754f.setText(m1832("삳笒").intern());
        }
        if (!TextUtils.isEmpty(this.l)) {
            this.f2753e.setText(this.l);
        } else {
            this.f2753e.setText(m1832("\ueb0b䴀").intern());
        }
        int i2 = this.m;
        if (i2 != -1) {
            this.f2750b.setImageResource(i2);
            this.f2750b.setVisibility(0);
        } else {
            this.f2750b.setVisibility(8);
        }
        if (this.n) {
            this.f2755g.setVisibility(8);
            this.f2753e.setVisibility(8);
            return;
        }
        this.f2753e.setVisibility(0);
        this.f2755g.setVisibility(0);
    }

    private void c() {
        this.f2753e = (Button) findViewById(z.e(this.f2756h, m1832("뢩\u20fc⤨ﾑ뢸⃯⤃ﾖ뢫⃭").intern()));
        this.f2754f = (Button) findViewById(z.e(this.f2756h, m1832("뢩\u20fc⤨ﾏ뢲\u20fb⤞ﾋ뢴\u20fe⤒").intern()));
        this.f2751c = (TextView) findViewById(z.e(this.f2756h, m1832("뢩\u20fc⤨ﾋ뢴\u20fc⤛ﾚ").intern()));
        this.f2752d = (TextView) findViewById(z.e(this.f2756h, m1832("뢩\u20fc⤨ﾒ뢸\u20fb⤄ﾞ뢺⃭").intern()));
        this.f2750b = (ImageView) findViewById(z.e(this.f2756h, m1832("뢩\u20fc⤨ﾖ뢰⃩⤐ﾚ").intern()));
        this.f2755g = findViewById(z.e(this.f2756h, m1832("뢩\u20fc⤨ﾜ뢲⃤⤂ﾒ뢳⃗⤛ﾖ뢳⃭").intern()));
    }

    /* renamed from: ٌٍٍٍٍَََََُُُِْْٕٜٜٖٕٕٕٜٜٜٜٜٖٛٗٚٓٝٝٞٛٞٙٞ  reason: not valid java name and contains not printable characters */
    private static int m1831(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-856178915);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍَُّْْٖٟٖٕٜٜٖٚ٘ٞٓٓٓٚٛٔٓٓٛٓٞٓ٘ٝٛ٘ٗٝٞٛ  reason: not valid java name and contains not printable characters */
    private static String m1832(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 47325));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8328));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10615));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(z.f(this.f2756h, m1832("뢩\u20fc⤨ﾜ뢨\u20fb⤃ﾐ뢰⃗⤓ﾞ뢴⃤⤘ﾘ뢂⃤⤖ﾆ뢲\u20fd⤃").intern()));
        setCanceledOnTouchOutside(false);
        c();
        b();
        a();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        b();
    }

    public a a(AbstractC0069a aVar) {
        this.f2749a = aVar;
        return this;
    }

    public a a(String str) {
        this.f2757i = str;
        return this;
    }

    public a c(String str) {
        this.l = str;
        return this;
    }

    public a b(String str) {
        this.f2759k = str;
        return this;
    }
}
