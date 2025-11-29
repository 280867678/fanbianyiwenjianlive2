package com.duoduo.ui.widgets.FileDialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Environment;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.duoduo.util.j;
import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import java.io.File;
import java.util.ArrayList;

/* compiled from: FileDialog.java */
/* loaded from: classes.dex */
public class a extends Dialog {
    public static final int FILE_MODE_OPEN_FILE_MULTI = 2;
    public static final int FILE_MODE_OPEN_FILE_SINGLE = 5;
    public static final int FILE_MODE_OPEN_FOLDER_MULTI = 1;
    public static final int FILE_MODE_OPEN_FOLDER_SINGLE = 4;
    public static final int FILE_MODE_OPEN_MULTI = 0;
    public static final int FILE_MODE_OPEN_SINGLE = 3;

    /* compiled from: FileDialog.java */
    /* renamed from: com.duoduo.ui.widgets.FileDialog.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0099a {

        /* renamed from: c  reason: collision with root package name */
        private b f4455c;

        /* renamed from: d  reason: collision with root package name */
        private FileDialogView f4456d;

        /* renamed from: e  reason: collision with root package name */
        private Context f4457e;

        /* renamed from: a  reason: collision with root package name */
        private int f4453a = 0;

        /* renamed from: b  reason: collision with root package name */
        private String f4454b = Environment.getExternalStorageDirectory().getAbsolutePath();

        /* renamed from: f  reason: collision with root package name */
        private boolean f4458f = true;

        /* renamed from: g  reason: collision with root package name */
        private boolean f4459g = true;

        /* renamed from: h  reason: collision with root package name */
        private String f4460h = k0.b(m3560(744247574));

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: FileDialog.java */
        /* renamed from: com.duoduo.ui.widgets.FileDialog.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class View$OnClickListenerC0100a implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f4461a;

            View$OnClickListenerC0100a(a aVar) {
                this.f4461a = aVar;
            }

            /* renamed from: ًًًًًًٌٌٌٍََُِِّّّْْْٕٜٕٕٜٟٟٜٕٖٛٞ٘ٓٞٝٔٙٔ  reason: not valid java name and contains not printable characters */
            private static String m3561(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 47443));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 50439));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 17162));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًٍٍََُُُِِِّّّٟٕٟٜٖٙٞٓٓٞٔٝٚٛٝٗ٘ٔٝ٘ٔٙٚ  reason: not valid java name and contains not printable characters */
            private static int m3562(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-394556756);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C0099a.this.f4455c != null) {
                    if (C0099a.this.f4456d.getSelectedFiles().size() > 0) {
                        C0099a.this.f4455c.a(C0099a.this.f4456d.getSelectedFiles());
                    } else {
                        C0099a.this.f4455c.a();
                    }
                }
                this.f4461a.dismiss();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: FileDialog.java */
        /* renamed from: com.duoduo.ui.widgets.FileDialog.a$a$b */
        /* loaded from: classes.dex */
        public class b implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f4463a;

            b(a aVar) {
                this.f4463a = aVar;
            }

            /* renamed from: ًًٍٍٍٍٍٍُُُِِّْْٟٜٕٕٜٕٟٟٖٜٟٝٝٔٙٞٛٝٛٙٔٓٚٓ  reason: not valid java name and contains not printable characters */
            private static int m3563(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2062608715;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٌٌٍٍُِِْٜٖٟٟٜٞٙٛٓٛ٘ٛٓٗٓٔٓٓٚٓ٘ٞٝٗٞٝ٘  reason: not valid java name and contains not printable characters */
            private static String m3564(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 5434));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 11386));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 22822));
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
                if (C0099a.this.f4455c != null) {
                    C0099a.this.f4455c.a();
                }
                this.f4463a.dismiss();
            }
        }

        public C0099a(Context context) {
            this.f4457e = context;
        }

        /* renamed from: ًًًًٍٍَََُّّْٖٖٖٖٕٖٜٜٕٜٔٚٗٔ٘ٗٛٚٚٞٔٛٚٚٛٚٔ  reason: not valid java name and contains not printable characters */
        private static String m3559(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49460));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62266));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 27364));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍٍٍََُِِِْٟٟٜٖٕٟٟٜٕٟٙٙٔٛٝٚٔ٘ٛ٘ٞٝ٘ٓٚ  reason: not valid java name and contains not printable characters */
        private static int m3560(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1480002643;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public C0099a a(boolean z) {
            this.f4459g = z;
            return this;
        }

        public C0099a b(boolean z) {
            this.f4458f = z;
            return this;
        }

        public C0099a a(int i2) {
            this.f4453a = i2;
            return this;
        }

        public C0099a b(String str) {
            this.f4460h = str;
            return this;
        }

        public C0099a a(String str) {
            this.f4454b = str;
            return this;
        }

        public C0099a a(b bVar) {
            this.f4455c = bVar;
            return this;
        }

        public a a(int i2, int i3) {
            a aVar = new a(this.f4457e);
            this.f4456d = new FileDialogView(this.f4457e);
            this.f4456d.setFileMode(this.f4453a);
            this.f4456d.setInitialPath(this.f4454b);
            this.f4456d.a();
            aVar.setTitle(this.f4460h);
            aVar.setCancelable(this.f4459g);
            aVar.setCanceledOnTouchOutside(this.f4458f);
            aVar.setContentView(this.f4456d, new ViewGroup.LayoutParams(-1, -1));
            if (i2 > 0 && i3 > 0) {
                aVar.getWindow().setLayout(i2, i3);
            }
            ((TextView) this.f4456d.findViewById(R.id.tv_dialog_title)).setText(this.f4460h);
            ((Button) this.f4456d.findViewById(R.id.button_dialog_file_ok)).setOnClickListener(new View$OnClickListenerC0100a(aVar));
            ((Button) this.f4456d.findViewById(R.id.button_dialog_file_cancel)).setOnClickListener(new b(aVar));
            return aVar;
        }

        public a a(Activity activity) {
            return a(j.e(activity), j.d(activity));
        }
    }

    /* compiled from: FileDialog.java */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ًٌٍٍَََُِِِّّّّّْٟٖٖٖٟٜٞٗٗٛٙٔٚٚٔٛٛٛٙٙٔٓٙ  reason: not valid java name and contains not printable characters */
        private static int m3565(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1384700136);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍٍٍٍََََُِِْْٕٕٟٟٟٖٕٜ٘ٔ٘ٝٓٛٗٛٙ٘ٙٗ٘ٝ  reason: not valid java name and contains not printable characters */
        private static String m3566(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7090));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 20220));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 21551));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void a(ArrayList<File> arrayList);
    }

    public a(Context context) {
        super(context, m3558(1310798304));
    }

    /* renamed from: ًٌٍٍُِِِِِِّّّْٖٜٖٜٕٜٕٝٔٓٗٚٛٚٞٔٞٝٝٞٚٔٝ٘ٔ  reason: not valid java name and contains not printable characters */
    private static String m3557(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49626));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 15948));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 56729));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍََََُُِِْْْٟٕٖٕٖٜٕٜٜٖٔٞٙٓٛٚٗ٘ٛٞٛٙٗ  reason: not valid java name and contains not printable characters */
    private static int m3558(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1717457871);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public a(Context context, int i2) {
        super(context, i2);
    }

    public a(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }
}
