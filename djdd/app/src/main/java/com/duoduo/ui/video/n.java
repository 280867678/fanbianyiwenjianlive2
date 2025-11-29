package com.duoduo.ui.video;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.media.j;
import com.duoduo.util.a0;
import com.duoduo.util.g;
import com.duoduo.util.h;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.w;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.b.a.u.k.l;
import d.e.b.g.q;
import d.e.d.h1.m;
import d.e.d.h1.r;
import d.e.d.h1.s;
import d.e.d.o;
import d.e.d.u0.c;
import d.e.d.v0.a.b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: UserDetailFragment.java */
/* loaded from: classes.dex */
public class n extends r implements View.OnClickListener {
    private static final String y1 = "UserFragment";
    private static final int z1 = 0;
    private TextView d1;
    private TextView e1;
    private TextView f1;
    private TextView g1;
    private TextView h1;
    private TextView i1;
    private TextView j1;
    private ImageView k1;
    private ImageView l1;
    private ImageView m1;
    private ImageView n1;
    private TextView o1;
    private TextView p1;
    private TextView q1;
    private ImageView r1;
    private TextView s1;
    private v t1;
    private d.e.d.v0.a.e.b u1;
    private p v1;
    private int w1;
    private b.c x1 = new a();

    /* compiled from: UserDetailFragment.java */
    /* loaded from: classes.dex */
    class a implements b.c {
        a() {
        }

        /* renamed from: ًًًٌٌٌٌٌٍَََُُُِْْٕٕٟٟٜٖٖٖ٘ٗٚٙٓٓٙٙٓٗٔ٘ٞٗ  reason: not valid java name and contains not printable characters */
        private static String m3383(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15266));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 9601));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56287));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍََُِِِّّْْٟٟٖٖٜٕٟٜٜٚٛٚٔٗ٘ٛٔ٘ٚٛٗٔٚٚٝٝ  reason: not valid java name and contains not printable characters */
        private static int m3384(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1057620535);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.d.v0.a.b.c
        public void a(View view, RecyclerView.d0 d0Var, int i2) {
            if (i2 > 0) {
                o.a(n.this.b(), (ArrayList) n.this.v1.f(), n.this.v1.f(i2 - 1), ((m) n.this).H0, ((r) n.this).Y0, m3383("㯷◲\udbbaﾍ㯦◤\udbabﾞ㯋◭").intern());
            }
        }

        @Override // d.e.d.v0.a.b.c
        public boolean b(View view, RecyclerView.d0 d0Var, int i2) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserDetailFragment.java */
    /* loaded from: classes.dex */
    public class b extends l<Bitmap> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: UserDetailFragment.java */
        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Bitmap f4308a;

            /* compiled from: UserDetailFragment.java */
            /* renamed from: com.duoduo.ui.video.n$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class RunnableC0097a implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Bitmap f4310a;

                RunnableC0097a(Bitmap bitmap) {
                    this.f4310a = bitmap;
                }

                /* renamed from: ٍٍُُُِِِّٕٜٟٖٟٖٖٜٕٖٜٟٟٚٚٞٛٝ٘٘ٛٔٚٔٙٝٔ٘ٗٙٞ  reason: not valid java name and contains not printable characters */
                private static String m3389(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 16466));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 47289));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 61162));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٍٍُُُِِِْْْٜٜٕٜٖٜٟٕٕٜٖٖٖ٘ٞٚٚٞٝٝٝٝٛٝٞٔ  reason: not valid java name and contains not printable characters */
                private static int m3390(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 2107092545;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    n.this.k1.setImageBitmap(this.f4310a);
                }
            }

            a(Bitmap bitmap) {
                this.f4308a = bitmap;
            }

            /* renamed from: ًٌٌَُِّّْْْْٟٕٟٟٜٜٕٜٝٛٚٔٝٚٛٔٓٞ٘ٞٚٔٗٝٝٓٚٝ  reason: not valid java name and contains not printable characters */
            private static int m3387(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 210566041;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٌٍََََُُِِِّّّْْْْْٜٜٖٖٜٟٖٟٟٟٞٓٗٓٛٚٙٗٙٝ  reason: not valid java name and contains not printable characters */
            private static String m3388(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 48943));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 64126));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 51986));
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
                n.this.k1.post(new RunnableC0097a(com.duoduo.util.u0.b.a(this.f4308a, 20)));
            }
        }

        b() {
        }

        /* renamed from: ًًًًََُُُُُِِّْْْٜٟٟٟٕٜٜٙ٘ٔٛٗٞٙٝ٘ٔٙٗٞٚٝٚ  reason: not valid java name and contains not printable characters */
        private static int m3385(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 860624682;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍَََُُِِِّْْْْٟٕٕٕٖٖٖٖٙٙ٘ٚٛٚٓٗٛٞٛ٘ٙٛ  reason: not valid java name and contains not printable characters */
        private static String m3386(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 2744));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49352));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1211));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.b.a.u.k.n
        public /* bridge */ /* synthetic */ void a(@g0 Object obj, @h0 d.b.a.u.l.f fVar) {
            a((Bitmap) obj, (d.b.a.u.l.f<? super Bitmap>) fVar);
        }

        public void a(@g0 Bitmap bitmap, @h0 d.b.a.u.l.f<? super Bitmap> fVar) {
            w.a(w.b.NORMAL, new a(bitmap));
        }
    }

    /* compiled from: UserDetailFragment.java */
    /* loaded from: classes.dex */
    class c implements a0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Video f4312a;

        c(Video video) {
            this.f4312a = video;
        }

        /* renamed from: ًًٌٌٌٌٌٍَُُُِِِِّّْٟٕٟٖٜٕٞٛٙٚٞٛٔٚٙٙٛٔٚٔٛ  reason: not valid java name and contains not printable characters */
        private static int m3391(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-896909715);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍََََُُُُِِِّْْْْٟٜٟٟٜٟٙٓٝٔٙٚٔٓٝٚٔ  reason: not valid java name and contains not printable characters */
        private static String m3392(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 55125));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 27196));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 51568));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            n.this.a(this.f4312a);
        }
    }

    /* compiled from: UserDetailFragment.java */
    /* loaded from: classes.dex */
    class d implements q.g {
        d() {
        }

        /* renamed from: ًًٌٌٌٌٌٌََََََُّْْْٖٟٜٕٕٔٔٗ٘ٛ٘ٛٙ٘ٓٝٛٝٓٛٓ  reason: not valid java name and contains not printable characters */
        private static String m3393(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 9798));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 3202));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47618));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٍٍٍٍٍََِِِِِّْٟٟٜٜٕٖٞ٘ٚٗٝٛٗٓٗ٘٘ٗٛٞٝٔٙ  reason: not valid java name and contains not printable characters */
        private static int m3394(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 659295366;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.b.g.q.g
        public void a() {
            n.this.M0();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserDetailFragment.java */
    /* loaded from: classes.dex */
    public class e implements c.n0 {
        e() {
        }

        /* renamed from: ًًٌٍٍٍَََُُُِِّّْْٟٟٖٟٖٜٟٟٜٜ٘ٚٙٙ٘ٛٗٞٔٚٓٛ  reason: not valid java name and contains not printable characters */
        private static int m3395(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 770756806;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٍٍَُُِِِّْْْْٕٖٕٖٕٜٕٕٖٝٙٗٚٞٝٗٗٓٚ٘ٝٙٛ٘  reason: not valid java name and contains not printable characters */
        private static String m3396(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17448));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32414));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 30154));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.e.d.u0.c.n0
        public void a() {
        }

        @Override // d.e.d.u0.c.n0
        public void onSuccess() {
            int i2 = m3395(-1177958925);
            boolean equals = k0.b(i2).equals(n.this.o1.getText());
            int i3 = m3395(-1177959036);
            if (equals) {
                n.this.o1.setText(k0.b(m3395(-1177959037)));
                TextView textView = n.this.i1;
                String b2 = k0.b(i3);
                v vVar = n.this.t1;
                int i4 = vVar.m - 1;
                vVar.m = i4;
                textView.setText(String.format(b2, Integer.valueOf(i4)));
                n.this.t1.t = 0;
                return;
            }
            n.this.o1.setText(n.this.c(i2));
            TextView textView2 = n.this.i1;
            String c2 = n.this.c(i3);
            v vVar2 = n.this.t1;
            int i5 = vVar2.m + 1;
            vVar2.m = i5;
            textView2.setText(String.format(c2, Integer.valueOf(i5)));
            n.this.t1.t = 1;
        }
    }

    /* compiled from: UserDetailFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class f {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4316a = new int[j.values().length];

        static {
            try {
                f4316a[j.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4316a[j.TRACK_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }

        /* renamed from: ًًًًٌٍٍَُِِّّّْْٖٟٟٖٖٟٖٟٕٞٛٞٛٚٞٚٓٛٛٔٝٔٛٔ  reason: not valid java name and contains not printable characters */
        private static int m3397(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 768046691;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌَُُّّْْْٕٕٟٜٟٟٜٜٛٛٝٗٔٞٙٙ٘ٔٙٞٝٚٛٓ٘ٙٓ  reason: not valid java name and contains not printable characters */
        private static String m3398(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23854));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 26633));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33695));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    public n() {
        this.I0 = true;
        this.f0 = k0.b(m3381(1011630902));
        this.g0 = k0.b(m3381(1011630122));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0() {
        d.e.d.u0.c.a(this.t1, k0.b(m3381(1011630198)).equals(this.o1.getText()), this.w0, new e());
    }

    private void N0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = new com.duoduo.data.model.q(q.b.Category);
            this.H0.f3681e = g2.getInt(g.PARAM_KEY_ID);
            this.H0.f3682f = g2.getString(g.PARAM_KEY_TITLE);
            com.duoduo.data.model.q qVar = this.H0;
            qVar.f3678b = q.c.MusicLib;
            qVar.f3679c = q.c.User;
            this.t1 = (v) d.e.b.a.UserMap.get(qVar.f3681e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01ee  */
    /* JADX WARN: Type inference failed for: r3v10, types: [android.content.Context, com.duoduo.dj.App] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void O0() {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.ui.video.n.O0():void");
    }

    /* renamed from: ًًًَُِِّّّّْْْْٜٟٖٕٟٜٜٕٟٛٙٚ٘ٛٝٝٗٝٛٛٔٞ٘٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m3381(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1158452803;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٍٍََََُُِِِِّْٜٕٟٖٜٝٔٓٝٙٛٝٛٛٚٞٝٓٞٛ  reason: not valid java name and contains not printable characters */
    private static String m3382(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50756));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 15845));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58783));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.e.d.h1.m
    protected com.duoduo.util.w0.f A0() {
        if (this.H0 == null) {
            return null;
        }
        return d.e.b.c.c(this.t1.f3717a, d.e.b.g.q.k().f8059c != null ? d.e.b.g.q.k().f8059c.f3717a : 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected void D0() {
        if (!d.e.b.g.q.k().f8060d || this.t1.f3717a != d.e.b.g.q.k().f8059c.f3717a) {
            this.G0.setVisibility(8);
            return;
        }
        this.G0.setText(k0.b(m3381(1011630378)));
        this.G0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
        o.b(b());
    }

    @Override // d.e.d.h1.m
    protected void G0() {
        if (d.e.b.g.q.k().f8060d && this.t1.f3717a == d.e.b.g.q.k().f8059c.f3717a) {
            d.e.b.g.q.k().a((Activity) b());
            o.b(b());
        }
    }

    public void e0() {
        n.super.e0();
        o0.b(m3382("옑㶖\ue5faﾍ였㶀\ue5ebﾞ옭㶉\ue5d9ﾍ옥㶂\ue5f2ﾚ옪㶑").intern());
    }

    public void f0() {
        n.super.f0();
        o0.c(m3382("옑㶖\ue5faﾍ였㶀\ue5ebﾞ옭㶉\ue5d9ﾍ옥㶂\ue5f2ﾚ옪㶑").intern());
    }

    public void g0() {
        n.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        n.super.h0();
        i.b.a.c.e().g(this);
    }

    @Override // d.e.d.h1.r
    protected com.duoduo.util.w0.f j(int i2) {
        return d.e.b.c.j(this.H0.f3681e, i2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_user_header /* 2131296745 */:
                if (this.t1.f3725i != -1) {
                    com.duoduo.ui.widgets.b bVar = new com.duoduo.ui.widgets.b();
                    bVar.c(this.t1.a());
                    bVar.a(h(), m3382("옥㶓\ue5feﾋ옥㶗").intern());
                    return;
                }
                return;
            case R.id.tv_ban_user /* 2131297361 */:
                d.e.d.u0.c.a(this.t1.f3717a, h());
                return;
            case R.id.tv_chat_user /* 2131297376 */:
                o.a(b(), this.t1);
                return;
            case R.id.tv_cnt_comment /* 2131297380 */:
                o.c(b(), this.t1);
                return;
            case R.id.tv_cnt_fans /* 2131297382 */:
                o.a(b(), this.t1, 0);
                return;
            case R.id.tv_cnt_follower /* 2131297384 */:
                o.a(b(), this.t1, 1);
                return;
            case R.id.tv_edit_info /* 2131297401 */:
                o.l(b());
                return;
            case R.id.tv_follow_user /* 2131297405 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new d());
                return;
            default:
                return;
        }
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Video f2;
        int i2 = ((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position;
        if (i2 >= 1 && (f2 = this.v1.f(i2 - 1)) != null) {
            contextMenu.setHeaderTitle(f2.f3578b);
            contextMenu.add(0, 0, 0, g.CONTEXT_MENU_OFFLINE);
            n.super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        int i2 = f.f4316a[fVar.f7831b.ordinal()];
        if (i2 == 1 || i2 == 2) {
            com.duoduo.util.v0.a.c(m3382("옑㶖\ue5faﾍ옂㶗\ue5feﾘ옩㶀\ue5f1ﾋ").intern(), m3382("옔㶉\ue5feﾆ왤㶠\ue5e9ﾚ옪㶑\ue5a5\uffdf옔㶩\ue5deﾦ옍㶫\ue5d8").intern());
            H0();
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return m3381(1011827661);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        v a2;
        if (!m.b(jSONObject) && (a2 = v.a(jSONObject)) != null) {
            this.t1 = a2;
            O0();
            List<Video> b2 = Video.b(jSONObject);
            if (b2 != null) {
                this.z0 = true;
                this.v1.b(b2);
                return;
            }
            K0();
        }
    }

    public final void c(Bundle bundle) {
        n.super.c(bundle);
        N0();
        this.v1 = new p(b());
        this.u1 = new d.e.d.v0.a.e.b(this.v1);
        com.duoduo.data.model.q qVar = this.H0;
        String intern = m3382("옑㶖\ue5faﾍ였㶀\ue5ebﾞ옭㶉").intern();
        if (qVar != null) {
            o0.d(intern, qVar.b());
        } else {
            o0.d(intern, m3382("옑㶋\ue5f4ﾑ옫㶒\ue5f1ﾬ옶㶆").intern());
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // d.e.d.h1.r, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        View inflate = LayoutInflater.from(App.d()).inflate(m3381(1011827294), (ViewGroup) null);
        this.w1 = s.a(App.d(), h.DP_WIDTH);
        this.k1 = (ImageView) inflate.findViewById(R.id.iv_song_cover);
        this.l1 = (ImageView) inflate.findViewById(R.id.hot_user_vip_icon);
        int i2 = this.w1;
        double d2 = i2;
        Double.isNaN(d2);
        this.k1.setLayoutParams(new RelativeLayout.LayoutParams(i2, (int) (d2 * 0.6d)));
        this.r1 = (ImageView) inflate.findViewById(R.id.iv_user_header);
        this.r1.setOnClickListener(this);
        this.d1 = (TextView) inflate.findViewById(R.id.tv_user_name);
        this.e1 = (TextView) inflate.findViewById(R.id.tv_user_id);
        this.f1 = (TextView) inflate.findViewById(R.id.tv_user_intro);
        this.s1 = (TextView) inflate.findViewById(R.id.tv_flower_cnt);
        this.m1 = (ImageView) inflate.findViewById(R.id.iv_user_cert);
        this.n1 = (ImageView) inflate.findViewById(R.id.iv_user_original);
        this.q1 = (TextView) inflate.findViewById(R.id.tv_edit_info);
        this.q1.setOnClickListener(this);
        this.o1 = (TextView) inflate.findViewById(R.id.tv_follow_user);
        this.o1.setOnClickListener(this);
        this.p1 = (TextView) inflate.findViewById(R.id.tv_chat_user);
        this.p1.setOnClickListener(this);
        if (!d.e.b.g.q.k().f8060d || this.t1.f3717a != d.e.b.g.q.k().f8059c.f3717a) {
            this.o1.setVisibility(0);
            this.p1.setVisibility(0);
            this.q1.setVisibility(8);
        } else {
            this.o1.setVisibility(8);
            this.p1.setVisibility(8);
            this.q1.setVisibility(0);
        }
        View findViewById = inflate.findViewById(R.id.tv_ban_user);
        if (d.e.b.g.q.k().g()) {
            findViewById.setVisibility(0);
            findViewById.setOnClickListener(this);
        } else {
            findViewById.setVisibility(8);
        }
        this.g1 = (TextView) inflate.findViewById(R.id.tv_cnt_play);
        this.h1 = (TextView) inflate.findViewById(R.id.tv_cnt_comment);
        if (this.t1.f3717a == d.e.b.g.q.k().c() || d.e.b.g.q.k().e()) {
            this.h1.setVisibility(0);
        } else {
            this.h1.setVisibility(8);
        }
        this.i1 = (TextView) inflate.findViewById(R.id.tv_cnt_fans);
        this.j1 = (TextView) inflate.findViewById(R.id.tv_cnt_follower);
        this.h1.setOnClickListener(this);
        this.i1.setOnClickListener(this);
        this.j1.setOnClickListener(this);
        O0();
        this.S0.removeAllViews();
        this.u1.e();
        this.u1.b(inflate);
        this.u1.a(this.T0);
        this.S0.setLayoutManager(new GridLayoutManager(i(), 3));
        this.S0.setAdapter(this.u1);
        this.v1.a(this.x1);
        if (d.e.b.g.q.k().f8059c != null) {
            int i3 = d.e.b.g.q.k().f8059c.f3717a;
            int i4 = this.t1.f3717a;
        }
        if (d.e.b.a.IsNeedRefreshUserInfo) {
            H0();
            d.e.b.a.IsNeedRefreshUserInfo = false;
        }
        RootActivity.a(view);
    }

    public static n a(com.duoduo.data.model.q qVar) {
        n nVar = new n();
        nVar.m(a(qVar.f3682f, qVar.f3681e));
        return nVar;
    }

    protected static Bundle a(String str, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(g.PARAM_KEY_ID, i2);
        bundle.putString(g.PARAM_KEY_TITLE, str);
        return bundle;
    }

    public boolean a(MenuItem menuItem) {
        if (!G() || !Y()) {
            return false;
        }
        int a2 = this.v1.a();
        int i2 = ((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position;
        if (a2 <= i2 || i2 < 1) {
            return false;
        }
        Video f2 = this.v1.f(i2 - 1);
        if (menuItem.getItemId() == 0 && f2 != null) {
            a0.a(b(), String.format(k0.b(m3381(1011631965)), f2.s), new c(f2), null);
        }
        return n.super.a(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Video video) {
        d.e.d.u0.c.a(video, (c.n0) null);
    }

    @Override // d.e.d.h1.r
    protected void a(JSONObject jSONObject, int i2) {
        if (!m.b(jSONObject)) {
            List<Video> b2 = Video.b(jSONObject);
            if (b2 != null) {
                this.z0 = true;
                this.v1.a(b2);
                com.duoduo.util.v0.a.a(m3382("옑㶬\ue5bfﾬ옫㶋\ue5f8ﾯ옥㶗\ue5ecﾚ옶").intern(), m3382("옊㶊\ue5bfﾏ옥㶗\ue5ecﾚ옶㷅\ue5fcﾐ옪㶑\ue5faﾑ옰㷋").intern() + b2.size());
                return;
            }
            K0();
        }
    }
}
