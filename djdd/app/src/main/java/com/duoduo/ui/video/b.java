package com.duoduo.ui.video;

import a.b.a.h0;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.ui.video.a;
import com.duoduo.ui.widgets.g;
import com.duoduo.util.k0;
import com.duoduo.util.w0.d;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import d.e.d.u0.c;
import java.util.List;
import org.json.JSONObject;

/* compiled from: CommentFragment.java */
/* loaded from: classes.dex */
public class b extends d.e.d.h1.c {
    private r A0;
    private a.g B0;
    private s C0;
    InputMethodManager D0;
    private int E0;
    private EditText F0;
    private Button G0;
    private com.duoduo.data.model.f H0;
    private int I0;
    private int J0;
    private int K0;
    private int L0;
    private boolean M0;
    private boolean N0;
    private Runnable O0;
    private View v0;
    private ImageView w0;
    private TextView x0;
    private ListView y0;
    private com.duoduo.ui.video.d z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class a implements d.b {
        a() {
        }

        /* renamed from: ٌٌٌٌٍٍَِِْْْْٕٟٜٜٟٕٖٕٕٟٔٝٔٞٓٓٔٚٓٞٝٓٗٛٝٔٗ  reason: not valid java name and contains not printable characters */
        private static int m3169(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 428574939;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍََُُُُِّْٕٜٕٕٜٕٜٛٛٔٗٛ٘ٔٛٔٞٞٙٓٞٔٓٛٞٙٓ  reason: not valid java name and contains not printable characters */
        private static String m3170(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54657));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13667));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 5943));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            b.this.M0 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* renamed from: com.duoduo.ui.video.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0092b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f4173a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.f f4174b;

        View$OnClickListenerC0092b(com.duoduo.ui.widgets.g gVar, com.duoduo.data.model.f fVar) {
            this.f4173a = gVar;
            this.f4174b = fVar;
        }

        /* renamed from: ًٌٌَُِِِّّّْْٖٕٟٜٕٟٟٟٓ٘٘ٛٛٓٙٚٛٛٙٗٙٗٞٔٞٝٚ  reason: not valid java name and contains not printable characters */
        private static String m3171(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32605));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 783));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23780));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍَُِِْْٟٖٕٟٖٕٟٟٔٓٓٙٔٗٓٔٔٗٞٔٔٚٞٗٛٙ٘ٛٝ  reason: not valid java name and contains not printable characters */
        private static int m3172(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 505409797;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.duoduo.ui.widgets.g gVar = this.f4173a;
            if (gVar != null) {
                gVar.dismiss();
            }
            d.e.d.u0.c.a(this.f4174b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f4176a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f4177b;

        /* compiled from: CommentFragment.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            /* renamed from: ًٌٌٌٍٍََُُِّْْٟٜٟٟٕٕٟٕٔ٘ٞٝٚٝٔٗٝ٘ٔٓ٘٘ٚٔٞٔ  reason: not valid java name and contains not printable characters */
            private static int m3175(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1919057679);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٍٍٍَََُُُِِِِّّْٜٕٖٕٕٞٔٔٝٚٝٝٝٞٞٛٙٝٚٞ  reason: not valid java name and contains not printable characters */
            private static String m3176(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 37043));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 13022));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 19164));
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
                b bVar = b.this;
                bVar.D0.showSoftInput(bVar.F0, 2);
            }
        }

        c(com.duoduo.ui.widgets.g gVar, int i2) {
            this.f4176a = gVar;
            this.f4177b = i2;
        }

        /* renamed from: ًًٌٌٌٌَُُُِِّّْْٟٖٖٕٕٕٜٕٝٔٔٛٗٚٝٚٓ٘ٓٓٚ٘ٔٚ  reason: not valid java name and contains not printable characters */
        private static int m3173(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 508237189;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍَََُِِِِّّّّّٜٕٟٕٖٟٜٜٕٕ٘ٚٙ٘ٗٔٞٙٚٛٚ٘  reason: not valid java name and contains not printable characters */
        private static String m3174(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 33526));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 9418));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 53439));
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
            com.duoduo.ui.widgets.g gVar = this.f4176a;
            if (gVar != null) {
                gVar.dismiss();
            }
            b bVar = b.this;
            bVar.H0 = bVar.z0.getItem(this.f4177b);
            EditText editText = b.this.F0;
            editText.setHint(k0.b(m3173(-91584804)) + b.this.H0.f3625j);
            b.this.F0.setFocusable(true);
            b.this.F0.requestFocus();
            b bVar2 = b.this;
            if (bVar2.D0 != null) {
                bVar2.F0.postDelayed(new a(), 200L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class d implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f4180a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.f f4181b;

        /* compiled from: CommentFragment.java */
        /* loaded from: classes.dex */
        class a implements c.o0 {
            a() {
            }

            /* renamed from: ًًٌٍََُُِِّّْٖٖٖٕٟٖٟٖٝٚٛٙٚٗٝٛٚٞٚٝٗ٘ٙٔٝٞٛ  reason: not valid java name and contains not printable characters */
            private static String m3179(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 32655));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 938));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 45082));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًٍَُُِِِّّّٖٜٕٖٖٜٜٜٖٖ٘٘ٝٔٓٔٗٓٛ٘ٓٗ٘ٛٓٚ  reason: not valid java name and contains not printable characters */
            private static int m3180(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1624616334;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.e.d.u0.c.o0
            public void a(int i2) {
                d dVar = d.this;
                b.this.a(dVar.f4181b, i2);
            }
        }

        d(com.duoduo.ui.widgets.g gVar, com.duoduo.data.model.f fVar) {
            this.f4180a = gVar;
            this.f4181b = fVar;
        }

        /* renamed from: ًٌٌٌٍٍََََُِِّّّّْْْٕٜٕٜٜٕٟٔٞٛٔٛٚٝٚ٘ٞٝٚٓ  reason: not valid java name and contains not printable characters */
        private static int m3177(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1281879356;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍَََُُُِِّّّّْْْٟٖٖٖٕٟٖٗ٘ٚٝٔٙٓٝٔٚٓٔٝ  reason: not valid java name and contains not printable characters */
        private static String m3178(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3160));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35455));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 42584));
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
            com.duoduo.ui.widgets.g gVar = this.f4180a;
            if (gVar != null) {
                gVar.dismiss();
            }
            d.e.d.u0.c.a((Activity) b.this.b(), (c.o0) new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class e implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f4184a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.f f4185b;

        e(com.duoduo.ui.widgets.g gVar, com.duoduo.data.model.f fVar) {
            this.f4184a = gVar;
            this.f4185b = fVar;
        }

        /* renamed from: ًًٌٌٍَُِِّّْْٜٟٖٕٕٕٕٟٟ٘ٛٝٙٝٞٚٔ٘ٝ٘ٙٙٞٚٓٙٛ  reason: not valid java name and contains not printable characters */
        private static String m3181(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28374));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 10675));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60427));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍَََُُُُِِِٕٟٕٟٟٕٕٖٜٟٙٙٔ٘ٞٝٝ٘ٛٞٞ٘ٙٔٔ٘  reason: not valid java name and contains not printable characters */
        private static int m3182(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 576917515;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.duoduo.ui.widgets.g gVar = this.f4184a;
            if (gVar != null) {
                gVar.dismiss();
            }
            d.e.d.u0.c.b(this.f4185b, b.this.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class f implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f4187a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.f f4188b;

        f(com.duoduo.ui.widgets.g gVar, com.duoduo.data.model.f fVar) {
            this.f4187a = gVar;
            this.f4188b = fVar;
        }

        /* renamed from: ٌٌٍٍَُِِِِّّّْْْْْٖٖٟٟٕٕٞٞٝٚٓٙٔٔٞٛٗٝٙٗٓٛ  reason: not valid java name and contains not printable characters */
        private static int m3183(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 669665887;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍٍََُِِِِِّّّْْٕٖٜٜٜٝٓٗٛٛٓٗٗٝ٘ٛٓٙٗٛ  reason: not valid java name and contains not printable characters */
        private static String m3184(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 11315));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 10301));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 49699));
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
            com.duoduo.ui.widgets.g gVar = this.f4187a;
            if (gVar != null) {
                gVar.dismiss();
            }
            d.e.d.u0.c.a(this.f4188b, b.this.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class g implements q.g {
        g() {
        }

        /* renamed from: ًٌٌٍٍََُُُِّّْْْْٜٖٜٜٟٚٔٗٚٝٞ٘ٔٚٓٞٔ٘٘ٓٙٚ٘  reason: not valid java name and contains not printable characters */
        private static int m3185(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 767752387;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍََُِّْْٕٟٖٜٕٕٖٞٗٗٙ٘ٚٙٝٞٝٛ٘ٞٓٗٝٝٗٓٛ  reason: not valid java name and contains not printable characters */
        private static String m3186(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10139));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17572));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55213));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.e.b.g.q.g
        public void a() {
            b.this.F0();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class h implements c.n0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f4191a;

        h(String str) {
            this.f4191a = str;
        }

        /* renamed from: ًًٍٍََُُِّّٟٟٖٟٕٟٕٟٟٕٟٕٜٞٝٛٗٝٚٞٗٙٗٔٝٝٛٔٙ  reason: not valid java name and contains not printable characters */
        private static String m3187(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 305));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 51339));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15481));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٍَِِِِِّّْٖٖٜٕٕٝٞٝٓٛ٘ٞٞٓٚٓٛٔٞٔٙٔٛٞ  reason: not valid java name and contains not printable characters */
        private static int m3188(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-349656191);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.d.u0.c.n0
        public void a() {
            b.this.F0.setText("");
            b.this.F0.setHint("");
            b.this.H0 = null;
        }

        @Override // d.e.d.u0.c.n0
        public void onSuccess() {
            b.this.E0();
            b.this.F0.setText("");
            b.this.F0.setHint("");
            b.this.H0 = null;
            d.e.b.a.CommentSet.add(this.f4191a);
            d.e.b.a.sTempVideoCommentNumSet.add(Integer.valueOf(b.this.J0));
            if (b.this.C0 != null) {
                b.this.C0.onSuccess();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class i implements d.a<JSONObject> {
        i() {
        }

        /* renamed from: ًًًًٌٌٍَََُُِّْْٖٟٟٖٟٜٜٟٕٕ٘ٓ٘ٗٙٝٛٓٓٙٙٓٙٓ  reason: not valid java name and contains not printable characters */
        private static int m3189(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1236202848);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍََُُِِِِِِّْْٖٟٕٖٜٟٕٝٝٝ٘ٚٙٗٓٛٛٗ٘ٗ  reason: not valid java name and contains not printable characters */
        private static String m3190(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 37575));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52125));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18662));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(JSONObject jSONObject) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class j implements d.c<JSONObject> {
        j() {
        }

        /* renamed from: ًًٌٌٌٍَِِِّّْٖٕٟٖٕٕٕٜٙٝٔٙٚٓٝٓٗٞٔٓٔٞٔٓٛٙٔ  reason: not valid java name and contains not printable characters */
        private static int m3191(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1284619112;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍٍٍُُُُِِْٜٟٖٕٕٙ٘٘ٝٗٚٛٞٔٗٞٙٛٗٓٙٓٓ٘  reason: not valid java name and contains not printable characters */
        private static String m3192(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1992));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42468));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20050));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(JSONObject jSONObject) {
            b.this.a(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class k implements d.b {
        k() {
        }

        /* renamed from: ًًًٌٌٌٌٍٍَُِِّّّْٖٜٟٕٖٟٖٖٖٚٝٞٚٗ٘٘٘ٞ٘ٚٚ٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m3193(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-352452609);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍٍٍَََُِِِّّّّْٟٜٕٟٚٙٙ٘ٙٔٙٚٓٔ٘ٞٙٛٞٙٞ  reason: not valid java name and contains not printable characters */
        private static String m3194(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 45548));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 9545));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 16701));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class l implements View.OnClickListener {
        l() {
        }

        /* renamed from: َََََُِِِِّْٜٟٜٖٜٟٛٞٗٙٞٗٔٙٛٗٗٛٝٔ٘ٝٝٞٗٗٚٗ  reason: not valid java name and contains not printable characters */
        private static String m3195(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3357));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 10469));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 21488));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍََُُُُِِّّْْٜٕٟٜٖٖٖٜٖٖٟٟٗٔٞٝٝٞٞٛٝٚٞٚ  reason: not valid java name and contains not printable characters */
        private static int m3196(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 579715976;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (b.this.A0 != null) {
                b.this.A0.onCancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class m implements AdapterView.OnItemClickListener {
        m() {
        }

        /* renamed from: ًًًًٌٌٌٌٌٌٌٍَِِْْْْٕٖٟٟٕٖٕٕٛ٘ٓٝٞٗٓٛٙٓٗٗ٘  reason: not valid java name and contains not printable characters */
        private static int m3197(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 657752040;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍَََُِِْٟٕٕٖٖٕٟٕٕٟٖٞٔٓٓٓٓٔٞٞٞٙٚٝٞٝٙ٘ٓٗ  reason: not valid java name and contains not printable characters */
        private static String m3198(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60074));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35453));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33604));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            b.this.h(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class n implements AbsListView.OnScrollListener {

        /* renamed from: a  reason: collision with root package name */
        private int f4198a;

        n() {
        }

        /* renamed from: ًًٌٌٌٍََُُِِّّّّْٕٟٕٖٜٛٝٔٞٛٙٙٝ٘ٚٚ٘ٙٞٝٛٓٝ  reason: not valid java name and contains not printable characters */
        private static int m3199(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 670172341;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٌََُُُِِِّّّٕٖٟٖٖٕٖٟٟٖٕٞٞٓٚ٘ٙٛٔٛ٘٘  reason: not valid java name and contains not printable characters */
        private static String m3200(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 29858));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 15422));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61675));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
            this.f4198a = i3 + i2;
            if (b.this.B0 == null) {
                return;
            }
            if (i4 <= 0) {
                b.this.B0.a(true);
            } else if (i2 == 0 && absListView.getChildAt(0).getTop() == 0) {
                b.this.B0.a(true);
            } else {
                b.this.B0.a(false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i2) {
            if (i2 == 0 && this.f4198a >= b.this.y0.getAdapter().getCount() && !b.this.N0) {
                b.this.A0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class o implements View.OnClickListener {
        o() {
        }

        /* renamed from: ًًٌَُُُِِِّّّّّّْٜٜٖٜٟٟٟٟٙٝٙٝٗٛٚٙٗٚٓٞٞٞٚ  reason: not valid java name and contains not printable characters */
        private static String m3201(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24217));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50558));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32948));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍَُِّّْْْْٟٖٕٜٕٖٕٖٟٜٖٞٚ٘ٗٝٛٚٗٚ٘ٛٓٝٗ  reason: not valid java name and contains not printable characters */
        private static int m3202(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 576740690;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.B0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class p implements d.a<JSONObject> {
        p() {
        }

        /* renamed from: ٌٍٍَُّّّْٜٟٕٖٟٜٜٜٕٜٔٓ٘ٙٞٝٛٚٔٗٚٛٛٔٛٗٗٛٝٙٝ  reason: not valid java name and contains not printable characters */
        private static int m3203(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-341368048);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍَََِّّّْْٖٜٕٖٛ٘ٓٝٙٚٔٔٙٞٙٗٝٙٙٙٞٛٝٚ  reason: not valid java name and contains not printable characters */
        private static String m3204(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 11718));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25510));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 4880));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(JSONObject jSONObject) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public class q implements d.c<JSONObject> {
        q() {
        }

        /* renamed from: ًٌٌٌٌٌََُِّّّْْْٕٕٜٕٜٜٓٚٝٝٞ٘ٝٛٔٝٝٔٓٝٙٝٚٝ  reason: not valid java name and contains not printable characters */
        private static String m3205(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14176));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30210));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62597));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٌٍٍٍٍٍُُِّّْٕٖٕٟٖٕٜٕٖٖٗٚٗٚٛٙٓٞ٘ٗٚٔ  reason: not valid java name and contains not printable characters */
        private static int m3206(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1671227266);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(JSONObject jSONObject) {
            b.this.a(jSONObject);
        }
    }

    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public interface r {
        /* renamed from: ًَََََُُُُِِِْْْٕٕٟٖٖٖٖٔٗ٘ٔٓٚٛٚٚٙٗٛٝٓٚٔٛ  reason: not valid java name and contains not printable characters */
        private static int m3207(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1198089756);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍَُُُّّّْٖٕٟٜٕٜٖٝٔٔٓٔٝٞٞٓٛٚٙٝٓ٘ٞٛٓٗ  reason: not valid java name and contains not printable characters */
        private static String m3208(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 16898));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 65434));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1169));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void onCancel();
    }

    /* compiled from: CommentFragment.java */
    /* loaded from: classes.dex */
    public interface s {
        /* renamed from: ًًًًٌٌٌٌٌٍَُِِّّّْٖٖٖٗ٘٘ٝٚٞٓ٘ٛٝٝٚٓٙٗٚٓٙٙ  reason: not valid java name and contains not printable characters */
        private static String m3209(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 45205));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40164));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 12553));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٍٍَُُّّّّٖٟٟٖٟٜٖٜٕٜٛٔٞٗٓٛٓٔٚ٘ٚ٘ٔٗٗٚٝ  reason: not valid java name and contains not printable characters */
        private static int m3210(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2097010874);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onSuccess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0() {
        com.duoduo.util.w0.f z0;
        if (!this.M0 && (z0 = z0()) != null) {
            this.M0 = true;
            com.duoduo.util.w0.k.c().a(z0, new p(), false, new q(), new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0() {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new g());
    }

    private void C0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.I0 = g2.getInt(m3167("噬ᕌ\uf1efﾚ").intern());
            this.J0 = g2.getInt(m3167("噱ᕑ").intern());
            this.K0 = g2.getInt(m3167("噭ᕆ\uf1faﾍ噱ᕑ").intern());
            this.L0 = g2.getInt(m3167("噻ᕚ\uf1eaﾑ噌").intern());
        }
    }

    private void D0() {
        this.y0 = (ListView) this.v0.findViewById(R.id.listView_comment);
        this.F0 = (EditText) this.v0.findViewById(R.id.edit_comment);
        this.G0 = (Button) this.v0.findViewById(R.id.post_comment);
        this.x0 = (TextView) this.v0.findViewById(R.id.commentTotal_comment);
        this.w0 = (ImageView) this.v0.findViewById(R.id.cancel_comment);
        this.w0.setOnClickListener(new l());
        this.y0.setOnItemClickListener(new m());
        this.y0.setOnScrollListener(new n());
        this.G0.setOnClickListener(new o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        com.duoduo.util.w0.k.c().a(z0(), (d.a<JSONObject>) new i(), false, true, (d.c<JSONObject>) new j(), (d.b) new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0() {
        this.F0.clearFocus();
        InputMethodManager inputMethodManager = this.D0;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.F0.getWindowToken(), 0);
        }
        String trim = this.F0.getText().toString().trim();
        d.e.d.u0.c.a(b(), this.H0, this.I0, this.J0, "", this.K0, trim, null, new h(trim));
    }

    /* renamed from: ًًٌٌَُِِِّّّٖٜٟٖٖٟٕٜٜٔٝٔٞٚٔٙٗٚ٘ٓٝٓٛٗٙٚٝٗ  reason: not valid java name and contains not printable characters */
    private static String m3167(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22072));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5429));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61855));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍٍََُّّّْٟٖٕٜٖٖٜٜٖٟٗٗٛٚٝٞٚٓٛ٘ٞٓٚ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m3168(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 42954747;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void f0() {
        b.super.f0();
        E0();
    }

    protected com.duoduo.util.w0.f z0() {
        if (this.I0 == 1) {
            return d.e.b.c.e(this.J0, this.E0);
        }
        return d.e.b.c.k(this.J0, this.E0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.duoduo.dj.App] */
    public void h(int i2) {
        com.duoduo.data.model.f item = this.z0.getItem(i2);
        View inflate = LayoutInflater.from(App.d()).inflate(m3168(-2064122922), (ViewGroup) null, false);
        com.duoduo.ui.widgets.g a2 = new g.a(b()).a(inflate).a();
        if (d.e.b.g.q.k().f8060d) {
            inflate.findViewById(R.id.tv_action_more_4).setVisibility(0);
        } else {
            inflate.findViewById(R.id.tv_action_more_4).setVisibility(8);
        }
        inflate.findViewById(R.id.tv_action_more_4).setOnClickListener(new View$OnClickListenerC0092b(a2, item));
        inflate.findViewById(R.id.tv_action_more_0).setOnClickListener(new c(a2, i2));
        inflate.findViewById(R.id.tv_action_more_2).setOnClickListener(new d(a2, item));
        TextView textView = (TextView) inflate.findViewById(R.id.tv_action_more_3);
        textView.setText(k0.b(m3168(-2064319792)));
        if (d.e.b.g.q.k().e()) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        textView.setOnClickListener(new e(a2, item));
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_action_more_4);
        textView2.setText(k0.b(m3168(-2064319785)));
        if (d.e.b.g.q.k().g()) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        textView2.setOnClickListener(new f(a2, item));
        a2.show();
    }

    public void a(Runnable runnable) {
        this.O0 = runnable;
    }

    public void a(a.g gVar) {
        this.B0 = gVar;
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.v0 = layoutInflater.inflate(m3168(-2064122967), viewGroup, false);
        this.E0 = 0;
        C0();
        return this.v0;
    }

    public void a(View view, @h0 Bundle bundle) {
        b.super.a(view, bundle);
        this.D0 = (InputMethodManager) b().getSystemService(m3167("噑ᕛ\uf1efﾊ噌ᕪ\uf1f2ﾚ噌ᕝ\uf1f0ﾛ").intern());
        D0();
        this.z0 = new com.duoduo.ui.video.d(b());
        this.z0.a(this.O0);
        this.y0.setAdapter((ListAdapter) this.z0);
    }

    public void a(r rVar) {
        this.A0 = rVar;
    }

    public void a(s sVar) {
        this.C0 = sVar;
    }

    protected void a(JSONObject jSONObject) {
        if (this.E0 == 0) {
            int max = Math.max(jSONObject.optInt(m3167("噻ᕚ\uf1eaﾑ噌").intern()), this.L0);
            this.x0.setText(max + m3167("ㅙ黱稥").intern());
        }
        List<com.duoduo.data.model.f> a2 = com.duoduo.data.model.f.a(jSONObject, m3167("噴ᕜ\uf1ecﾋ").intern());
        if (a2 != null) {
            if (a2.size() > 0) {
                this.z0.a(a2);
            }
            this.N0 = a2.size() != 30;
            this.E0++;
            this.M0 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.duoduo.data.model.f fVar, int i2) {
        d.e.d.u0.c.a((Activity) b(), fVar.f3616a, m3167("噻ᕚ\uf1f2ﾒ噝ᕛ\uf1eb").intern(), i2, fVar.f3623h, (View) null, (c.n0) null);
    }
}
