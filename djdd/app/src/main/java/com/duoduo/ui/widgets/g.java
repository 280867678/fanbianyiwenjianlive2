package com.duoduo.ui.widgets;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;

/* compiled from: CustomAlertDialog.java */
/* loaded from: classes.dex */
public class g extends Dialog {

    /* compiled from: CustomAlertDialog.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private Context f4657a;

        /* renamed from: b  reason: collision with root package name */
        private String f4658b;

        /* renamed from: c  reason: collision with root package name */
        private String f4659c;

        /* renamed from: d  reason: collision with root package name */
        private String f4660d;

        /* renamed from: e  reason: collision with root package name */
        private String f4661e;

        /* renamed from: f  reason: collision with root package name */
        private View f4662f;

        /* renamed from: g  reason: collision with root package name */
        private View f4663g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f4664h;

        /* renamed from: i  reason: collision with root package name */
        private DialogInterface.OnClickListener f4665i;

        /* renamed from: j  reason: collision with root package name */
        private DialogInterface.OnClickListener f4666j;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CustomAlertDialog.java */
        /* renamed from: com.duoduo.ui.widgets.g$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class View$OnClickListenerC0107a implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ g f4667a;

            View$OnClickListenerC0107a(g gVar) {
                this.f4667a = gVar;
            }

            /* renamed from: ًٌٌٍَُُُُُُُّّّْْْٟٟٟٜٜٜٟٖٜٕٖٟٟ٘ٛٛٙٔٙٙٞٙ  reason: not valid java name and contains not printable characters */
            private static String m3751(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 56305));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 22472));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 63940));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٍََُُُِّّٟٕٟٟٓٞٚٚٛٔٝٚٔٓٚٞٝٙٞٛٔٝ٘ٞٓٙ٘  reason: not valid java name and contains not printable characters */
            private static int m3752(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 748709100;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.this.f4665i != null) {
                    a.this.f4665i.onClick(this.f4667a, -1);
                } else {
                    this.f4667a.dismiss();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CustomAlertDialog.java */
        /* loaded from: classes.dex */
        public class b implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ g f4669a;

            b(g gVar) {
                this.f4669a = gVar;
            }

            /* renamed from: ًًٌٌٍٍٍََُِّْْْْٟٜٖٟٜٜٕٟٟٖٓ٘ٞٔٛٓٞٚ٘ٛٙٔٓٔ  reason: not valid java name and contains not printable characters */
            private static int m3753(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1443474325;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٍٍٍَُُِِّّْْٜٜٖٜٕٕٕٖٟٝٗ٘٘٘ٓٔٔٔٞٔٙٛٓٔ  reason: not valid java name and contains not printable characters */
            private static String m3754(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 19679));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 7546));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 12294));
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
                if (a.this.f4666j != null) {
                    a.this.f4666j.onClick(this.f4669a, -2);
                } else {
                    this.f4669a.dismiss();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CustomAlertDialog.java */
        /* loaded from: classes.dex */
        public class c implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ g f4671a;

            c(g gVar) {
                this.f4671a = gVar;
            }

            /* renamed from: ٌٌٌٍٍٍَِِِِٟٜٕٟٖٔٝٛٙٓٙٙٛٗٛ٘ٙٞٝ٘ٙٙٞ٘ٔٞٞٚٚ  reason: not valid java name and contains not printable characters */
            private static String m3755(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 16930));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 25090));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 51270));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٍَُِِّّّّّْْْْٟٖٟٟٜٗ٘ٞٗ٘ٞٞٝٙٞٔٞ٘ٚٚٞٔ  reason: not valid java name and contains not printable characters */
            private static int m3756(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1830122757);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f4671a.dismiss();
            }
        }

        public a(Context context) {
            this.f4657a = context;
        }

        /* renamed from: ًًًٌٌٌٍََََُِّّْْٟٕٕٖٕٟٗٔٓٔٚٔٛٛٛٔ٘ٗٛٓٙٝ٘  reason: not valid java name and contains not printable characters */
        private static int m3749(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 670182506;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍََُُُِْٕٟٜٖٖٕٕٞٛٚٛ٘ٙٓٚٚٞٔ٘ٙٓٙٚٚٞٔٞٚ  reason: not valid java name and contains not printable characters */
        private static String m3750(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49527));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24479));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45144));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public a a(String str) {
            this.f4659c = str;
            return this;
        }

        public a b(int i2) {
            this.f4658b = (String) this.f4657a.getText(i2);
            return this;
        }

        public a a(int i2) {
            this.f4659c = (String) this.f4657a.getText(i2);
            return this;
        }

        public a b(String str) {
            this.f4658b = str;
            return this;
        }

        public a a(View view) {
            this.f4662f = view;
            return this;
        }

        public a b(View view) {
            this.f4663g = view;
            return this;
        }

        public a a(boolean z) {
            this.f4664h = z;
            return this;
        }

        public a b(int i2, DialogInterface.OnClickListener onClickListener) {
            this.f4660d = (String) this.f4657a.getText(i2);
            this.f4665i = onClickListener;
            return this;
        }

        public a a(int i2, DialogInterface.OnClickListener onClickListener) {
            this.f4661e = (String) this.f4657a.getText(i2);
            this.f4666j = onClickListener;
            return this;
        }

        public a b(String str, DialogInterface.OnClickListener onClickListener) {
            this.f4660d = str;
            this.f4665i = onClickListener;
            return this;
        }

        public a a(String str, DialogInterface.OnClickListener onClickListener) {
            this.f4661e = str;
            this.f4666j = onClickListener;
            return this;
        }

        public g a() {
            LayoutInflater layoutInflater = (LayoutInflater) this.f4657a.getSystemService(m3750("섛忾뀡ﾐ섂快뀇ﾖ섙忹뀴ﾞ섃忺뀪").intern());
            g gVar = new g(this.f4657a, m3749(360344253));
            View view = this.f4663g;
            if (view != null) {
                gVar.setContentView(view);
            } else {
                a(layoutInflater, gVar);
            }
            return gVar;
        }

        private void a(LayoutInflater layoutInflater, g gVar) {
            View inflate = layoutInflater.inflate(m3749(359033432), (ViewGroup) null);
            gVar.addContentView(inflate, new ViewGroup.LayoutParams(-1, -2));
            if (!TextUtils.isEmpty(this.f4658b)) {
                ((TextView) inflate.findViewById(R.id.title)).setText(this.f4658b);
            } else {
                inflate.findViewById(R.id.top_title_layout).setVisibility(8);
            }
            if (this.f4660d != null) {
                ((Button) inflate.findViewById(R.id.positiveButton)).setText(this.f4660d);
                ((Button) inflate.findViewById(R.id.positiveButton)).setOnClickListener(new View$OnClickListenerC0107a(gVar));
            } else {
                inflate.findViewById(R.id.positiveButton).setVisibility(8);
            }
            if (this.f4661e != null) {
                ((Button) inflate.findViewById(R.id.negativeButton)).setText(this.f4661e);
                ((Button) inflate.findViewById(R.id.negativeButton)).setOnClickListener(new b(gVar));
            } else {
                inflate.findViewById(R.id.negativeButton).setVisibility(8);
            }
            if (this.f4661e == null && this.f4660d == null) {
                inflate.findViewById(R.id.confirm_cancel_layout).setVisibility(8);
            }
            if (this.f4664h) {
                Button button = (Button) inflate.findViewById(R.id.close);
                button.setVisibility(0);
                button.setOnClickListener(new c(gVar));
            } else {
                inflate.findViewById(R.id.close).setVisibility(8);
            }
            if (this.f4659c != null) {
                ((TextView) inflate.findViewById(R.id.message)).setText(this.f4659c);
            } else if (this.f4662f != null) {
                ((LinearLayout) inflate.findViewById(R.id.content)).removeAllViews();
                ((LinearLayout) inflate.findViewById(R.id.content)).addView(this.f4662f, new ViewGroup.LayoutParams(-1, -2));
            }
            gVar.setContentView(inflate);
        }
    }

    public g(Context context, int i2) {
        super(context, i2);
    }

    /* renamed from: ًًًٌٌٍٍََِِِّّّّْْْْْٟٖٟٖٟٕٞٞٚٓٚٓٚ٘ٙٓٝٞٝ  reason: not valid java name and contains not printable characters */
    private static int m3747(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1702363024);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٍٍََُُِّّْْْْٕٟٜٕٕٟٝٞٞٔٛٔٓٚٓٚٓٞٚٝ٘  reason: not valid java name and contains not printable characters */
    private static String m3748(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24509));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14781));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4379));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public g(Context context) {
        super(context);
    }
}
