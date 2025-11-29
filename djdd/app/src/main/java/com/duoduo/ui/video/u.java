package com.duoduo.ui.video;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.VideoView;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.ui.video.f;
import com.duoduo.ui.widgets.g;
import com.duoduo.util.b0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.p0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.e.a.a.c;
import d.e.b.g.q;
import d.e.d.u0.c;
import d.e.d.v0.a.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VideoDetailFragment.java */
/* loaded from: classes.dex */
public class u extends d.e.d.h1.r implements View.OnClickListener {
    public static final int SOFT_INPUT_HIDDEN = 1;
    public static final int SOFT_INPUT_SHOW = 0;
    private static final String T1 = "VideoDetailFragment";
    private static final int U1 = 200;
    private static final int V1 = 900;
    private static final String W1 = "MP4";
    private static final int X1 = 0;
    private static final int Y1 = 1;
    private static final int a2 = 100;
    private Video C1;
    private d.e.d.v0.a.e.b D1;
    private d.e.d.v0.a.b E1;
    private int F1;
    private Timer G1;
    private TimerTask H1;
    private View L1;
    private List<View> M1;
    private List<TextView> N1;
    private List<ImageView> O1;
    InputMethodManager R1;
    private RecyclerView d1;
    private TextView e1;
    private TextView f1;
    private TextView g1;
    private TextView h1;
    private TextView i1;
    private ImageView j1;
    private VideoView k1;
    private TextView l1;
    private EditText m1;
    private ImageView n1;
    private View o1;
    private ImageView p1;
    private ImageView q1;
    private TextView r1;
    private View s1;
    private int u1;
    private long v1;
    private static int Z1 = d.e.d.h1.s.a(App.d(), com.duoduo.util.h.DP_WIDTH);
    private static long b2 = 0;
    private boolean t1 = false;
    private int w1 = 0;
    private int x1 = 0;
    private int y1 = U1;
    private List<v> z1 = null;
    private com.duoduo.data.model.f A1 = null;
    private boolean B1 = false;
    MediaPlayer.OnCompletionListener I1 = new o();
    private MediaPlayer.OnPreparedListener J1 = new p();
    private MediaPlayer.OnErrorListener K1 = new q();
    private int P1 = 0;
    private boolean Q1 = false;
    @SuppressLint({"HandlerLeak"})
    private Handler S1 = new r();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f4335a;

        /* compiled from: VideoDetailFragment.java */
        /* renamed from: com.duoduo.ui.video.u$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0098a implements c.o0 {
            C0098a() {
            }

            /* renamed from: ًًًٌٌٌٍََُْٖٖٟٕٕٟٜٕٗٙٝ٘ٚٝٚٚٙٞٛٙ٘ٚ٘٘ٛٔٚٓٔ  reason: not valid java name and contains not printable characters */
            private static String m3445(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 20493));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 8566));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 40907));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٌٍٍٍَُِِِّّْْٟٜٜٜٖٜٛٔٓٗٝٝٙ٘ٗٚٓٓٛٝٙٓٝٝ  reason: not valid java name and contains not printable characters */
            private static int m3446(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 612345011;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.e.d.u0.c.o0
            public void a(int i2) {
                u uVar = u.this;
                uVar.a(uVar.A1, i2);
            }
        }

        a(com.duoduo.ui.widgets.g gVar) {
            this.f4335a = gVar;
        }

        /* renamed from: ًٍٍََُُُِِِٜٕٟٟٖٜٕٖٖٟٕٕ٘ٔٝٝٛٞ٘٘ٞٔٚٛٛٗ٘ٙٛ  reason: not valid java name and contains not printable characters */
        private static int m3443(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 847443028;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍََََُِّْْٕٕٟٜٖٕٟٟٕ٘٘٘٘ٓٙٓٛٚٗٝٗٗٝٝ  reason: not valid java name and contains not printable characters */
        private static String m3444(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46500));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 552));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1283));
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
            com.duoduo.ui.widgets.g gVar = this.f4335a;
            if (gVar != null) {
                gVar.dismiss();
            }
            d.e.d.u0.c.a((Activity) u.this.b(), (c.o0) new C0098a());
        }
    }

    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    class b implements q.g {
        b() {
        }

        /* renamed from: ًٌٍٍٍٍٍََُُِْْْٜٟٕٕٖٓ٘ٓٙٙٛٔٞٞ٘ٛٞٚٞٗٓٓٚٛٔ  reason: not valid java name and contains not printable characters */
        private static String m3447(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13521));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24263));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45481));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍَُُُُِّّْٖٖٕٜٕٜٕٖٟٕٕٝٓٝٓٙ٘ٗٚٚٞٙٚٞٞٔ  reason: not valid java name and contains not printable characters */
        private static int m3448(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-340999385);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.b.g.q.g
        public void a() {
            u.this.R0();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
            o0.b(m3447("䊪좁").intern(), m3447("淠폢").intern());
        }
    }

    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    class c implements q.g {

        /* compiled from: VideoDetailFragment.java */
        /* loaded from: classes.dex */
        class a implements f.o {
            a() {
            }

            /* renamed from: ًٌٍَََُِّّٕٖٕٜٕٖٜٖٖٟٟٕٔٛٞٚٛٙٗٙٞٔٚٓٞٝٚٓٗٔ  reason: not valid java name and contains not printable characters */
            private static int m3451(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1744072025);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٍٍٍُِِّْْْْٕٟٜٖٟٓٗٙٓٙ٘٘ٔٙٛٔٝٚٞٔٛٝٞٞ٘  reason: not valid java name and contains not printable characters */
            private static String m3452(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 55644));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 43424));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 21945));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.duoduo.ui.video.f.o
            public void a(int i2, int i3, int i4) {
                if (i2 == 0) {
                    u.this.H0();
                }
            }
        }

        c() {
        }

        /* renamed from: ٌٌٍٍََُِّْٕٟٜٜٕٖٟٕٜٜٖٗٞٝٗٙٛٛٚٝٓٚ٘ٚ٘ٔٗٓ٘ٞ  reason: not valid java name and contains not printable characters */
        private static int m3449(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-318809127);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌَََُُِِّّّْْٟٟٖٜٟٕٟٖٜٖٕٞٓٗٝٔٚٓٝٗٞٓ  reason: not valid java name and contains not printable characters */
        private static String m3450(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 2011));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42529));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20888));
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
            d.e.d.u0.c.a(u.this.h(), u.this.C1.f3577a, u.this.C1.f3579c, m3450("ލꙈ凼").intern(), new a());
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    class d implements Runnable {

        /* compiled from: VideoDetailFragment.java */
        /* loaded from: classes.dex */
        class a implements c.o0 {
            a() {
            }

            /* renamed from: ًًٌٍٍٍَََُُِْْْْْْٟٕٖٟٜٗٝٗٔٚ٘ٓٗٛٙٛٛٝٔٝٓٔ  reason: not valid java name and contains not printable characters */
            private static int m3455(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1490131717);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍٍَُِّْْْْٕٖٖٟٟٟٕ٘ٞٞٓٔٓٗٝٚٔٗٔٔٔٙٗٗٞ  reason: not valid java name and contains not printable characters */
            private static String m3456(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 49373));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 13868));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 61784));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.e.d.u0.c.o0
            public void a(int i2) {
                u uVar = u.this;
                uVar.a(uVar.C1, i2);
            }
        }

        d() {
        }

        /* renamed from: ٌٌٍٍَََُِِِٖٕٟٟٟٜٔٙٞٛٝٗٔٛٚٚٓٗٔٝ٘٘ٝٛٛٔٛٔٚ  reason: not valid java name and contains not printable characters */
        private static int m3453(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2059795261);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: َُُُِِِّْٟٟٖٕٜٜٜٖٙٓٞٝٙٛٙٛٝٛٝٚٓٛٙٝ٘ٗٙٔٚٔٓ  reason: not valid java name and contains not printable characters */
        private static String m3454(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15658));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40321));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56735));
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
            if (u.this.C1 != null) {
                d.e.d.u0.c.a((Activity) u.this.b(), (c.o0) new a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class h implements c.n0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f4348a;

        h(String str) {
            this.f4348a = str;
        }

        /* renamed from: ٌٌٌٌٍٍََُُِْٟٟٜٖٕٖٖٕٕٜٙٛٗٔٙٔٞٝٞٗ٘ٔ٘ٗٙٓ٘ٛ  reason: not valid java name and contains not printable characters */
        private static int m3465(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 852449768;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍَِِّّْْٖٕٖٜٕٕٖٜٜٗٗٙٞٚٞ٘ٓٔٓٚٞ٘ٚٔٞٗٝ  reason: not valid java name and contains not printable characters */
        private static String m3466(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46908));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24704));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10169));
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
            u.this.m1.setText("");
            u.this.A1 = null;
            u.this.m1.setHint("");
            d.e.b.a.CommentSet.add(this.f4348a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class i implements c.n0 {
        i() {
        }

        /* renamed from: ًٌٍََُّّْْْْٕٜٜٜٜٜٕٖ٘٘ٗٙٞٝٝٝٙٛٙٓٝٛٚ٘ٗٞٝٓ  reason: not valid java name and contains not printable characters */
        private static String m3467(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6864));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 45114));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26824));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٌٌٍٍٍَُُِّّّْْْْٕٕٜٕٞٙٗٓ٘ٙٔٓٚٓٓٓٚٞ٘ٛ  reason: not valid java name and contains not printable characters */
        private static int m3468(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 542633325;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.d.u0.c.n0
        public void a() {
        }

        @Override // d.e.d.u0.c.n0
        public void onSuccess() {
            u.this.A1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class j implements c.n0 {
        j() {
        }

        /* renamed from: ٌٌٍَُُُِِِِّّّْْٕٖٕٟٕٕٕٗٙٙٔٔٙٗٞٛٝٗٗٝٚٓٔٔ  reason: not valid java name and contains not printable characters */
        private static String m3469(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10766));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62059));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 21369));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍَُّْٟٕٟٜٟٟٕٜٖٟٜٕٕٛٓ٘ٛ٘ٚٓٞٙٓٙٝٛٗ٘ٓٝٛ  reason: not valid java name and contains not printable characters */
        private static int m3470(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1493303543;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.d.u0.c.n0
        public void a() {
        }

        @Override // d.e.d.u0.c.n0
        public void onSuccess() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class k implements b.c {
        k() {
        }

        /* renamed from: ًٌٌٍٍٍََُُِِْْْْٟٜٕٖٟٕٖٝٓٛٝٓٚٛٛٝٓٙ٘ٔٞٔٞٚ  reason: not valid java name and contains not printable characters */
        private static int m3471(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1915204499);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًَََُُِّّْْْْٖٟٕٖٟٕٟٖٞٞٝٚٔٓٓٛٛٔٝٛٓ٘ٓٛٛٗٚ  reason: not valid java name and contains not printable characters */
        private static String m3472(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 19179));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48096));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47948));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.e.d.v0.a.b.c
        public void a(View view, RecyclerView.d0 d0Var, int i2) {
            if (i2 != 0) {
                Object f2 = u.this.E1.f(i2 - 1);
                if (f2 instanceof com.duoduo.data.model.f) {
                    u.this.A1 = (com.duoduo.data.model.f) f2;
                    u.this.V0();
                }
            }
        }

        @Override // d.e.d.v0.a.b.c
        public boolean b(View view, RecyclerView.d0 d0Var, int i2) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class l implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f4353a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f4354b;

        l(Dialog dialog, Runnable runnable) {
            this.f4353a = dialog;
            this.f4354b = runnable;
        }

        /* renamed from: ًٌٌٌٍٍََُُُُْٖٟٖٖٖٜٖٜ٘ٗ٘ٝٙٓٔٗٓ٘ٗٚٝٛٝٝٝٝٔ  reason: not valid java name and contains not printable characters */
        private static int m3473(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 547455651;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍَِْْٜٕٕٜٜٕٕٖٕٜٖٚٗٗٗٞٓٛٞٓ٘ٙٛٞٙٛٚٛٗٝٚ  reason: not valid java name and contains not printable characters */
        private static String m3474(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20065));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11355));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 34281));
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
            Dialog dialog = this.f4353a;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.f4354b.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class m extends RecyclerView.s {
        m() {
        }

        /* renamed from: ًٌٌٍَُُُّّْٖٜٜٟٟٟٟٕٟٟٟٗٛٞٗٙٚٞٗٞ٘ٞٗٞٙٚٙٙٛ  reason: not valid java name and contains not printable characters */
        private static int m3475(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-439352202);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍٍََُُُِِْْٜٕٖٜٟٟٟٜٕٕٕٛٔٔٙٚٝ٘ٚٔٞٓٔ٘  reason: not valid java name and contains not printable characters */
        private static String m3476(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 43699));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44172));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 21910));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(RecyclerView recyclerView, int i2) {
            u.super.a(recyclerView, i2);
        }

        public void a(RecyclerView recyclerView, int i2, int i3) {
            u.super.a(recyclerView, i2, i3);
            LinearLayoutManager layoutManager = u.this.d1.getLayoutManager();
            boolean z = true;
            if (layoutManager.O() > 1) {
                u.this.s1.setVisibility(0);
            } else {
                u.this.s1.setVisibility(8);
            }
            int N = layoutManager.N();
            String intern = m3476("ꫥ곥嗲ﾚꫜ곈嗳ﾋ\uaad2곥嗺ﾹ꫁곭嗱ﾒ\uaad6곢嗢").intern();
            com.duoduo.util.v0.a.a(intern, m3476("\uaad5곥嗤ﾌ\uaac7곚嗿ﾌ\uaada곮嗺ﾚ\uaafa곸嗳ﾒꪉ").intern() + N);
            if (N != 0) {
                z = false;
            }
            u.this.x1 += i3;
            int currentPosition = u.this.k1.getCurrentPosition();
            if (currentPosition > 0) {
                u.this.F1 = currentPosition;
            }
            if (currentPosition == 0) {
                com.duoduo.util.v0.a.c(intern, m3476("ꫠ곩嗢\uffdf\uaac3곣嗥ﾖ\uaac7곥嗹ﾑꪉ견").intern() + u.this.F1);
                u.this.j1.setVisibility(0);
            }
            if (z && !u.this.k1.isPlaying() && b0.a(m3476("ꫥ곥嗲ﾚꫜ곜嗺ﾞ\uaaca").intern(), 500L).booleanValue()) {
                String a2 = d.e.b.j.b.a().a(u.this.C1, m3476("\uaafe곜喢").intern());
                if (a2 != null) {
                    com.duoduo.util.v0.a.c(intern, m3476("ꫀ곸嗷ﾍ\uaac7견嗦ﾓ\uaad2공営ﾉ\uaada골嗳ﾐꪉ견嗹ﾑꪓ곿嗵ﾍꫜ고嗺").intern());
                    u.this.a(Uri.parse(a2));
                    return;
                }
                u.this.k1.seekTo(u.this.F1);
                u.this.k1.start();
                u.this.F1 = 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class n extends TimerTask {

        /* compiled from: VideoDetailFragment.java */
        /* loaded from: classes.dex */
        class a extends c.d {
            a() {
            }

            /* renamed from: ًٌٍٍَََُِِِّْْٕٜٕٟٟٕٜٜٓٚٙٚٙٗٔٛ٘ٛٛٝٞٓٔٙٛٝ  reason: not valid java name and contains not printable characters */
            private static String m3479(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 1369));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 36714));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 1420));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٌٍٍٍَُُِِّْْٖٟٖٕٖٟٜٙٓٔٝٝٞٛٗٚٚٗٚ٘ٔٗٓ  reason: not valid java name and contains not printable characters */
            private static int m3480(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1651817506;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                if (u.this.k1.getCurrentPosition() > 0) {
                    u.this.j1.setVisibility(8);
                }
            }
        }

        n() {
        }

        /* renamed from: ٌٌٌٌٌَُُُِّّْٟٜٕٖٖٟٖٛٚٔٛٗٙٗٝٞٚٗٚ٘ٙٚٔ٘ٗٚٝ  reason: not valid java name and contains not printable characters */
        private static int m3477(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-609086823);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٌٍََُُِْْْْٜٟٜٟٖٕٞٚٝٛٓٛٛٝٔٙٚٞٙٚٔ٘ٚ  reason: not valid java name and contains not printable characters */
        private static String m3478(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 40077));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 34763));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 34436));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            d.e.a.a.c.b().a(new a());
        }
    }

    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    class o implements MediaPlayer.OnCompletionListener {
        o() {
        }

        /* renamed from: ًًٌٍََََُُِِّّْٖٖٕٟٜٟٓ٘ٛٞٗٔٝٗٛٛٗٚٓٙٝ٘ٔ٘ٗ  reason: not valid java name and contains not printable characters */
        private static int m3481(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1408975112);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍٍَُِِِِّْْْْٕٜٜٟٗٚٛٛٔٓٝٙٝٗٚٞٞٗ٘ٚٚٗ  reason: not valid java name and contains not printable characters */
        private static String m3482(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7608));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 45245));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 46820));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            mediaPlayer.start();
            mediaPlayer.setLooping(true);
            o0.d(m3482("\u1deb냈뚇ﾜᷝ냎뚗").intern());
            u uVar = u.this;
            uVar.b(uVar.C1);
        }
    }

    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    class p implements MediaPlayer.OnPreparedListener {
        p() {
        }

        /* renamed from: ًٌٌٌٌٍٍٍَََُُُُِْْْٖٖٟٜٜٜٜٜٙٝٔٙٔٛٓٚٓٞٗ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m3483(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1436558566);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍَََُّّْْْْْٕٕٖٖٗٓٗٝٙٗٔٗٓٞٗٓٛ٘ٔ٘ٚٔٞٞ  reason: not valid java name and contains not printable characters */
        private static String m3484(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54347));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31662));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 50918));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (u.this.v1 > com.duoduo.util.t.T_MS_HOUR) {
                u.this.v1 = System.currentTimeMillis() - u.this.v1;
            }
            u.this.M0();
        }
    }

    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    class q implements MediaPlayer.OnErrorListener {

        /* compiled from: VideoDetailFragment.java */
        /* loaded from: classes.dex */
        class a extends c.d {
            a() {
            }

            /* renamed from: ًٍٍٍَََُُُُِِِّْْْٜٜٟٖٜٙٛٞٗٙٔٚٚٙٔ٘ٚٛٝٝ٘ٔ  reason: not valid java name and contains not printable characters */
            private static int m3487(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-2110601870);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٌٌٌٍٍٍٍٍُُُِِّّّْٕٜٟٜٕٟٕٛٗٛٔٚٙٗ٘٘ٔ٘ٞٓٗٗ  reason: not valid java name and contains not printable characters */
            private static String m3488(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 30742));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 35375));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 21958));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                d.e.b.j.b.a().g(u.this.C1, m3488("硛詿嗲").intern());
            }
        }

        q() {
        }

        /* renamed from: ًًًًٍٍٍُُِِّّّْٜٟٟٟٜٜٜٕٝٔٞٓٝٝٙٚٞٔٛٔٙٗٔٙٚ  reason: not valid java name and contains not printable characters */
        private static String m3485(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 64877));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21668));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 21237));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍٍٍَََُُُُُِِِّّٜٜٕٖٖٖٟٖٝٗٛٔٞٙٔ٘ٚٗٞٗٚ٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m3486(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-316246047);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
            if (u.this.u1 > 3) {
                n0.a(k0.b(m3486(-1628510781)) + i2 + m3485("\ufd41咄").intern() + i3);
                o0.d(m3485("﴿品劁ﾍﴔ哻勆").intern());
                return true;
            } else if ((i2 == 1 || i2 == 260 || i2 == 261) && i3 == -1004) {
                u.f(u.this);
                com.duoduo.util.v0.a.a(m3485("ﴻ响劑ﾚﴂ哠劐ﾋﴌ响劙ﾹﴟ哅劒ﾒﴈ哊劁").intern(), m3485("ﴂ哊劰ﾍﴟ哋劇\uffdf\ufd4d哔劚ﾌﴄ哐劜ﾐﴃ咞勘ￒ\ufd40咚").intern());
                if (u.this.B1) {
                    d.e.a.a.c.b().a(new a());
                }
                o0.d(m3485("﴿品劁ﾍﴔ哻劼ﾰﴲ員劇ﾍﴂ哖").intern());
                return true;
            } else {
                String intern = m3485("ﴠ哴勁").intern();
                if (((i2 == 1 || i2 == 260) && i3 == -1007) || (i2 == 1 && i3 == 0)) {
                    u.f(u.this);
                    if (u.this.B1) {
                        d.e.b.j.b.a().h(u.this.C1, intern);
                    }
                    u.this.U0();
                    o0.d(m3485("﴿品劁ﾍﴔ哻劳ﾖﴁ品努ﾺﴟ哖劚ﾍ").intern());
                    return true;
                }
                u.f(u.this);
                if (u.this.B1) {
                    d.e.b.j.b.a().h(u.this.C1, intern);
                }
                u.this.U0();
                o0.d(m3485("﴿品劁ﾍﴔ哻劰ﾍﴟ哋劇").intern());
                return true;
            }
        }
    }

    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    class r extends Handler {
        r() {
        }

        /* renamed from: ٍََََِْْْٜٖٖٟٟٜٟٖٟٖٖٕٕٟٓٝٛٙٞ٘ٓٛٗٓٓٚ٘ٚٛٗٔ  reason: not valid java name and contains not printable characters */
        private static int m3489(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-600033525);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍَََََََُّٖٜٜٜٜٔٗٙٚٞ٘ٞٙٝٔٛٞٝٙٚٞٚ٘ٛ  reason: not valid java name and contains not printable characters */
        private static String m3490(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 4522));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48059));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61191));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            View view = (View) message.obj;
            int i2 = message.what;
            if (i2 == 0) {
                if (!u.this.R1.showSoftInput(view, 0) && u.this.P1 < 3000) {
                    u.this.P1 += 100;
                    u.this.S1.sendMessageDelayed(Message.obtain(message), 100L);
                } else if (!u.this.Q1) {
                    u.this.P1 = 0;
                    view.requestFocus();
                    u.this.Q1 = true;
                }
            } else if (i2 == 1) {
                u.this.R1.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class s implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f4364a;

        s(com.duoduo.ui.widgets.g gVar) {
            this.f4364a = gVar;
        }

        /* renamed from: ًٌٌٌٌٌٍُُُُُِِِّّْٖٟٟٜٞٝٔٞٗٓٔٚٚٙٞٓٞٗٚٙٔٗ  reason: not valid java name and contains not printable characters */
        private static int m3491(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1302898029);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًًٌٌٌََُُِِِِِّْْْٟٟٕٕٖٕٚ٘ٚٞٙ٘ٗٝٝٔٞٔ  reason: not valid java name and contains not printable characters */
        private static String m3492(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46781));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2723));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32295));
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
            com.duoduo.ui.widgets.g gVar = this.f4364a;
            if (gVar != null) {
                gVar.dismiss();
            }
            d.e.d.u0.c.a(u.this.A1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class t implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.widgets.g f4366a;

        t(com.duoduo.ui.widgets.g gVar) {
            this.f4366a = gVar;
        }

        /* renamed from: ًًٌٌٌٍٍٍٍََُْٟٟٟٜٕٜٝ٘ٞٚٓٗٗ٘ٓ٘ٓٓٓٛٙٝ٘ٙٞٚٗ  reason: not valid java name and contains not printable characters */
        private static int m3493(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2037652791);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍَُِّّّْٖٖٜٖٕٖٜٜٕٓٓٝٞٞٔ٘ٙٝٓٗٞٞٔٚ٘ٞٞٚ٘  reason: not valid java name and contains not printable characters */
        private static String m3494(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 4593));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 3650));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 16840));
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
            com.duoduo.ui.widgets.g gVar = this.f4366a;
            if (gVar != null) {
                gVar.dismiss();
            }
            EditText editText = u.this.m1;
            editText.setHint(k0.b(m3493(-1228486000)) + u.this.A1.f3625j);
            u uVar = u.this;
            uVar.a(0, uVar.m1);
        }
    }

    public u() {
        this.I0 = true;
        this.f0 = k0.b(m3442(710563104));
        this.g0 = k0.b(m3442(710562114));
        this.J0 = false;
        this.K0 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0() {
        this.G1 = new Timer();
        this.H1 = new n();
        this.G1.schedule(this.H1, 0L, 75L);
    }

    private void N0() {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new f());
    }

    private void O0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = new com.duoduo.data.model.q(q.b.Category);
            this.H0.f3681e = g2.getInt(com.duoduo.util.g.PARAM_KEY_ID);
            this.H0.f3682f = g2.getString(com.duoduo.util.g.PARAM_KEY_TITLE);
            com.duoduo.data.model.q qVar = this.H0;
            q.c cVar = q.c.VideoDetail;
            qVar.f3678b = cVar;
            qVar.f3679c = cVar;
            this.C1 = (Video) d.e.b.a.StrMap.get(Integer.valueOf(qVar.f3681e));
        }
    }

    private void P0() {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new g());
    }

    private void Q0() {
        if (this.C1.f3579c != 0) {
            v vVar = new v();
            Video video = this.C1;
            vVar.f3717a = video.f3579c;
            vVar.f3720d = video.f3580d;
            d.e.d.o.d(b(), vVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0() {
        this.m1.clearFocus();
        String trim = this.m1.getText().toString().trim();
        FragmentActivity b3 = b();
        com.duoduo.data.model.f fVar = this.A1;
        Video video = this.C1;
        d.e.d.u0.c.a(b3, fVar, 2, video.f3577a, "", video.f3579c, trim, this.w0, new h(trim));
    }

    private void S0() {
        List<v> list = this.z1;
        if (list == null || list.size() == 0) {
            this.L1.setVisibility(8);
            return;
        }
        this.L1.setVisibility(0);
        for (View view : this.M1) {
            view.setVisibility(8);
        }
        for (int i2 = 0; i2 < this.z1.size(); i2++) {
            v vVar = this.z1.get(i2);
            if (vVar.x > 0) {
                this.N1.get(i2).setText(com.duoduo.util.f.a(vVar.x + m3441("\u20fe搜\u0eedﾘ⃢杖\u0ef2ﾜ\u20ff變\u0ee9ﾜ\u209d彩\u0eefﾖ€變ຯ\uffc1").intern(), 0.8f));
            } else {
                this.N1.get(i2).setText(vVar.y + m3441("\uf8fe◞").intern());
            }
            boolean e2 = k0.e(vVar.f3723g);
            int i3 = m3442(710759499);
            if (!e2) {
                com.duoduo.util.u0.b.c(vVar.b(), this.O1.get(i2), i3);
            } else {
                this.O1.get(i2).setImageResource(i3);
            }
            this.M1.get(i2).setVisibility(0);
        }
    }

    private void T0() {
        this.l1.setText(this.C1.f3578b);
        if (!k0.e(this.C1.s)) {
            this.e1.setText(this.C1.s);
        } else {
            this.e1.setText(m3442(710562121));
        }
        double b3 = this.C1.b();
        int i2 = Z1;
        double d2 = i2;
        Double.isNaN(d2);
        this.w1 = (int) (d2 * b3);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, this.w1);
        this.j1.setLayoutParams(layoutParams);
        com.duoduo.util.u0.b.a(this.C1.c(), this.j1);
        this.k1.setLayoutParams(layoutParams);
        this.o1.setLayoutParams(layoutParams);
        boolean e2 = k0.e(this.C1.f3581e);
        int i3 = m3442(710760412);
        if (!e2) {
            com.duoduo.util.u0.b.c(this.C1.g(), this.q1, i3);
        } else {
            this.q1.setImageResource(i3);
        }
        if (!k0.e(this.C1.s)) {
            this.e1.setText(this.C1.s);
        }
        this.f1.setText("" + this.C1.l);
        this.g1.setText(String.format(k0.b(m3442(710563425)), k0.a(this.C1.m)));
        int i4 = this.C1.n;
        if (d.e.b.g.e.c().c(this.C1.f3577a)) {
            i4++;
        }
        this.h1.setText(String.format(k0.b(m3442(710563345)), k0.a(i4)));
        this.i1.setText(String.format(k0.b(m3442(710563382)), k0.a(this.C1.p)));
        if (d.e.b.g.e.c().c(this.C1.f3577a)) {
            this.h1.setCompoundDrawablesWithIntrinsicBounds(m3442(710759600), 0, 0, 0);
        }
        this.A1 = null;
        if (d.e.b.g.q.k().a(this.C1.f3579c)) {
            this.r1.setBackgroundColor(Color.parseColor(m3441("⃡𧻓ະￏ\u20f2𧻓ະￏ\u20f2").intern()));
            this.r1.setText(this.C1.f3580d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U0() {
        Video video;
        if (!this.t1 && (video = this.C1) != null && video.q != null && b0.a(m3441("₅廒\u0ef4ﾩ₫廙\u0ee5ﾐₗ歹\u0eec").intern(), 500L).booleanValue()) {
            com.duoduo.util.v0.a.b(m3441("ₔ搜\u0ee4ﾚ₭画\u0ee5ﾋ₣搜\u0eecﾹ₰惘\u0ee7ﾒ₧憎\u0ef4").intern(), m3441("₰廒\u0ef1ﾊ₧杖\u0ef4ﾲ₴者\u0ef2ﾓ").intern());
            if (this.B1) {
                this.t1 = true;
                d.e.b.j.b.a().d(this.C1, m3441("\u208f覆ິ").intern());
                return;
            }
            this.k1.setVideoURI(Uri.parse(this.C1.e()));
            int i2 = this.F1;
            if (i2 > 0) {
                this.k1.seekTo(i2);
            }
            this.k1.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public void V0() {
        View inflate = LayoutInflater.from(App.d()).inflate(m3442(710497656), (ViewGroup) null, false);
        com.duoduo.ui.widgets.g a3 = new g.a(b()).a(inflate).a();
        if (d.e.b.g.q.k().f8060d) {
            inflate.findViewById(R.id.tv_action_more_4).setVisibility(0);
        } else {
            inflate.findViewById(R.id.tv_action_more_4).setVisibility(8);
        }
        inflate.findViewById(R.id.tv_action_more_4).setOnClickListener(new s(a3));
        inflate.findViewById(R.id.tv_action_more_0).setOnClickListener(new t(a3));
        inflate.findViewById(R.id.tv_action_more_2).setOnClickListener(new a(a3));
        a3.show();
    }

    static /* synthetic */ int f(u uVar) {
        int i2 = uVar.u1;
        uVar.u1 = i2 + 1;
        return i2;
    }

    /* renamed from: ًًٌٌٌٌٌٍٍٍََِِِّّْْٜٕٖٕٜٜٜٗٝٛٞٞٝٝٛٞٝٙ٘ٙٞ  reason: not valid java name and contains not printable characters */
    private static String m3441(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8386));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64231));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3712));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍََُِّْْٕٜٜٟٟٕٖٖٟٟٟٝٚٙٔٞٚٓٔٞٝ٘ٞٔ٘ٙٞٔٚٝ  reason: not valid java name and contains not printable characters */
    private static int m3442(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-666859435);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // d.e.d.h1.m
    protected com.duoduo.util.w0.f A0() {
        Video video;
        if (this.H0 == null || (video = this.C1) == null) {
            return null;
        }
        return d.e.b.c.k(video.f3577a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected void D0() {
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
        d.e.d.o.b(b());
    }

    @Override // d.e.d.h1.m
    protected void G0() {
    }

    public void a0() {
        u.super.a0();
        String a3 = d.e.b.a.a();
        long j2 = this.v1;
        if (j2 == 0 || j2 >= com.duoduo.util.t.T_MS_HOUR) {
            o0.a(a3, m3441("₇歹\u0ef2ﾐ₰").intern(), -1);
            return;
        }
        o0.a(a3, m3441("ₑ朗\u0ee3ﾜ₧杖\u0ef3").intern(), (int) (j2 / 1000));
    }

    public void e0() {
        u.super.e0();
        o0.b(m3441("ₔ搜\u0ee4ﾚ₭画\u0ee5ﾋ₣搜\u0eecﾹ₰惘\u0ee7ﾒ₧憎\u0ef4").intern());
        VideoView videoView = this.k1;
        if (videoView != null) {
            videoView.pause();
        }
    }

    public void f0() {
        u.super.f0();
        o0.c(m3441("ₔ搜\u0ee4ﾚ₭画\u0ee5ﾋ₣搜\u0eecﾹ₰惘\u0ee7ﾒ₧憎\u0ef4").intern());
        U0();
    }

    public void g0() {
        u.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        u.super.h0();
        i.b.a.c.e().g(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.gift_click /* 2131296610 */:
            case R.id.song_btn_gift /* 2131297126 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new c());
                return;
            case R.id.gift_layout /* 2131296619 */:
            case R.id.gift_more /* 2131296625 */:
                q.b bVar = q.b.Gift;
                q.c cVar = q.c.VideoGift;
                Video video = this.C1;
                d.e.d.o.a(b(), new com.duoduo.data.model.q(bVar, cVar, cVar, video.f3577a, video.f3578b));
                return;
            case R.id.header_action_user_icon /* 2131296648 */:
            case R.id.tv_user_name /* 2131297490 */:
                Q0();
                return;
            case R.id.iv_btn_fav /* 2131296698 */:
                P0();
                return;
            case R.id.iv_btn_share /* 2131296699 */:
                FragmentActivity b3 = b();
                Video video2 = this.C1;
                d.e.d.u0.c.a((Activity) b3, video2, video2.s);
                return;
            case R.id.iv_more /* 2131296720 */:
                a(new d());
                return;
            case R.id.iv_video_cover /* 2131296755 */:
            case R.id.tv_double_click /* 2131297399 */:
            case R.id.vv_media_player /* 2131297559 */:
                if (System.currentTimeMillis() - b2 < 500) {
                    N0();
                }
                b2 = System.currentTimeMillis();
                return;
            case R.id.title_action_follow /* 2131297206 */:
                if (d.e.b.g.q.k().a(this.C1.f3579c)) {
                    Q0();
                    return;
                }
                a(this.C1);
                this.r1.setBackgroundColor(Color.parseColor(m3441("⃡𧻓ະￏ\u20f2𧻓ະￏ\u20f2").intern()));
                this.r1.setText(this.C1.f3580d);
                return;
            case R.id.tv_cnt_download /* 2131297381 */:
            case R.id.tv_cnt_share /* 2131297387 */:
            default:
                return;
            case R.id.tv_cnt_favorite /* 2131297383 */:
                P0();
                return;
            case R.id.tv_send_comment /* 2131297456 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new b());
                return;
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventCacheFailed(d.e.b.f.c0.a aVar) {
        if (aVar.f7832a == 3) {
            n0.a(k0.b(m3442(710562120)));
            o0.d(m3441("₁惘\u0ee3ﾗ₧視\u0eceﾐ₌廒\u0ef4ﾈ₭歹\u0eeb").intern());
        } else {
            n0.a(k0.b(m3442(710562115)) + aVar.f7832a);
            o0.d(m3441("₁惘\u0ee3ﾗ₧視\u0ec5ﾍ₰愈\u0ef2ﾠ").intern() + aVar.f7832a);
        }
        this.t1 = false;
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventDownloadCache(d.e.b.f.c0.c cVar) {
        if (this.k1 != null) {
            a(cVar.f7837a);
            this.t1 = false;
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventLocalCache(d.e.b.f.c0.d dVar) {
        if (this.k1 != null) {
            a(dVar.f7839a);
            this.t1 = false;
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventOnlineCache(d.e.b.f.c0.e eVar) {
        if (this.k1 != null) {
            com.duoduo.util.v0.a.b(m3441("ₔ搜\u0ee4ﾚ₭画\u0ee5ﾋ₣搜\u0eecﾹ₰惘\u0ee7ﾒ₧憎\u0ef4").intern(), eVar.f7842a.toString());
            this.y1 = V1;
            a(eVar.f7842a);
            this.t1 = false;
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return m3442(710497735);
    }

    @g0
    private View e(View view) {
        View inflate = b().getLayoutInflater().inflate(m3442(710497354), (ViewGroup) null);
        View findViewById = inflate.findViewById(R.id.header_place_holder);
        if (this.C1.b() > 1.4d) {
            findViewById.setVisibility(8);
            this.s1.setVisibility(8);
        } else {
            findViewById.setVisibility(0);
            this.s1.setVisibility(0);
        }
        this.j1 = (ImageView) inflate.findViewById(R.id.iv_video_cover);
        this.j1.setOnClickListener(this);
        this.o1 = inflate.findViewById(R.id.tv_double_click);
        this.o1.setOnClickListener(this);
        this.e1 = (TextView) inflate.findViewById(R.id.tv_song_info);
        this.l1 = (TextView) inflate.findViewById(R.id.tv_song_name);
        this.k1 = (VideoView) inflate.findViewById(R.id.vv_media_player);
        this.k1.setOnClickListener(this);
        this.k1.setOnCompletionListener(this.I1);
        this.k1.setOnPreparedListener(this.J1);
        this.k1.setOnErrorListener(this.K1);
        this.f1 = (TextView) inflate.findViewById(R.id.tv_cnt_play);
        this.g1 = (TextView) inflate.findViewById(R.id.tv_cnt_download);
        this.h1 = (TextView) inflate.findViewById(R.id.tv_cnt_favorite);
        this.i1 = (TextView) inflate.findViewById(R.id.tv_cnt_share);
        this.g1.setOnClickListener(this);
        this.h1.setOnClickListener(this);
        this.i1.setOnClickListener(this);
        this.m1 = (EditText) view.findViewById(R.id.et_comment);
        ((TextView) view.findViewById(R.id.tv_send_comment)).setOnClickListener(this);
        view.findViewById(R.id.song_btn_gift).setOnClickListener(this);
        inflate.findViewById(R.id.iv_more).setOnClickListener(this);
        return inflate;
    }

    private void f(View view) {
        RecyclerView recyclerView = this.d1;
        if (recyclerView != null) {
            recyclerView.removeAllViews();
        }
        this.d1 = this.v0;
        this.d1.setLayoutManager(new LinearLayoutManager(b(), 1, false));
        View inflate = b().getLayoutInflater().inflate(m3442(710497668), (ViewGroup) null);
        this.D1.e();
        this.D1.b(view);
        this.D1.a(this.T0);
        this.D1.a(inflate);
        this.d1.setAdapter(this.D1);
        this.E1.a(new k());
        this.d1.a(new m());
    }

    private void g(View view) {
        this.n1 = (ImageView) view.findViewById(R.id.iv_btn_share);
        this.p1 = (ImageView) view.findViewById(R.id.iv_btn_fav);
        this.q1 = (ImageView) view.findViewById(R.id.header_action_user_icon);
        this.r1 = (TextView) view.findViewById(R.id.title_action_follow);
        this.n1.setOnClickListener(this);
        this.p1.setOnClickListener(this);
        this.q1.setOnClickListener(this);
        this.r1.setOnClickListener(this);
        if (d.e.b.g.e.c().c(this.C1.f3577a)) {
            this.p1.setImageResource(m3442(710759600));
        }
        this.s1 = view.findViewById(R.id.comment_layout);
    }

    private void h(View view) {
        this.L1 = view.findViewById(R.id.gift_layout);
        this.M1 = new ArrayList();
        this.M1.add(view.findViewById(R.id.gift_layout_1));
        this.M1.add(view.findViewById(R.id.gift_layout_2));
        this.M1.add(view.findViewById(R.id.gift_layout_3));
        this.M1.add(view.findViewById(R.id.gift_layout_4));
        this.M1.add(view.findViewById(R.id.gift_layout_5));
        this.N1 = new ArrayList();
        this.N1.add((TextView) view.findViewById(R.id.gift_cnt_1));
        this.N1.add((TextView) view.findViewById(R.id.gift_cnt_2));
        this.N1.add((TextView) view.findViewById(R.id.gift_cnt_3));
        this.N1.add((TextView) view.findViewById(R.id.gift_cnt_4));
        this.N1.add((TextView) view.findViewById(R.id.gift_cnt_5));
        this.O1 = new ArrayList();
        this.O1.add((ImageView) view.findViewById(R.id.gift_user_1));
        this.O1.add((ImageView) view.findViewById(R.id.gift_user_2));
        this.O1.add((ImageView) view.findViewById(R.id.gift_user_3));
        this.O1.add((ImageView) view.findViewById(R.id.gift_user_4));
        this.O1.add((ImageView) view.findViewById(R.id.gift_user_5));
        view.findViewById(R.id.gift_click).setOnClickListener(this);
        view.findViewById(R.id.gift_more).setOnClickListener(this);
        this.L1.setOnClickListener(this);
        List<v> list = this.z1;
        if (list == null || list.size() <= 0) {
            this.L1.setVisibility(8);
        } else {
            this.L1.setVisibility(0);
        }
    }

    @Override // d.e.d.h1.r, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        boolean z = true;
        if (d.e.b.g.f.b().a(m3441("ₑ缾\u0ee9ﾛ₧愈").intern(), m3441("ₗ杖\u0ee5ﾯ₰愈\u0ef8ﾆ").intern(), 1) != 1) {
            z = false;
        }
        this.B1 = z;
        g(view);
        View e2 = e(view);
        h(e2);
        f(e2);
        T0();
        S0();
        RootActivity.a(view);
    }

    @Override // d.e.d.h1.r
    protected com.duoduo.util.w0.f j(int i2) {
        return d.e.b.c.k(this.H0.f3681e, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class f implements q.g {
        f() {
        }

        /* renamed from: ًًًٌٌٌَِِِِِّْٟٜٟٜٟٖٟٖٟٜٕٚٝٓٝ٘ٗٓٝٞٙٙٙٗ٘٘  reason: not valid java name and contains not printable characters */
        private static String m3461(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32891));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23812));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59743));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍَُُِِّّّْْْٜٕٕٜٜٟٖٖٟٞٝٙٙٛٔٞٗٚٙٙٞٝٝ  reason: not valid java name and contains not printable characters */
        private static int m3462(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-455411303);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.b.g.q.g
        public void a() {
            if (!d.e.b.g.e.c().c(u.this.C1.f3577a)) {
                d.e.d.u0.c.a(u.this.C1, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((d.e.d.h1.m) u.this).H0.f3678b, "" + ((d.e.d.h1.m) u.this).H0.f3679c);
                u.this.p1.setImageResource(m3462(-426665860));
            }
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.a(n0.e.Error, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        Video a3;
        if (!d.e.d.h1.m.b(jSONObject) && (a3 = Video.a(jSONObject)) != null) {
            this.C1 = a3;
            T0();
            this.z0 = true;
            JSONObject jSONObject2 = null;
            try {
                jSONObject2 = jSONObject.getJSONObject(m3441("₋望\u0ee5ﾒ").intern());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            ArrayList arrayList = new ArrayList();
            List<com.duoduo.data.model.f> a4 = com.duoduo.data.model.f.a(jSONObject2);
            if (a4 != null && a4.size() > 0) {
                this.z0 = true;
                arrayList.add(new com.duoduo.data.model.c(0, k0.b(m3442(710562825))));
                arrayList.addAll(a4);
            }
            List<com.duoduo.data.model.f> a5 = com.duoduo.data.model.f.a(jSONObject, m3441("₎搜\u0ef3ﾋ").intern());
            if (a5 == null || a5.size() <= 0) {
                this.z0 = true;
                K0();
                arrayList.add(new com.duoduo.data.model.c(1, k0.b(m3442(710563358))));
            } else {
                this.z0 = true;
                arrayList.add(new com.duoduo.data.model.c(1, k0.b(m3442(710563356))));
                arrayList.addAll(a5);
                if (a5.size() == 0) {
                    K0();
                }
            }
            this.E1.b(arrayList);
            this.z1 = v.a(jSONObject2, m3441("₅搜\u0ee6ﾋ₱").intern());
            S0();
        }
    }

    public final void c(Bundle bundle) {
        u.super.c(bundle);
        O0();
        this.v1 = System.currentTimeMillis();
        this.E1 = new d.e.d.v0.a.b(b(), new ArrayList());
        this.E1.a(1, new com.duoduo.ui.video.g());
        this.E1.a(2, new com.duoduo.ui.video.c(b()));
        this.D1 = new d.e.d.v0.a.e.b(this.E1);
        com.duoduo.data.model.q qVar = this.H0;
        String intern = m3441("ₔ搜\u0ee4ﾚ₭画\u0ee5ﾋ₣搜\u0eec").intern();
        if (qVar != null) {
            o0.d(intern, qVar.b());
        } else {
            o0.d(intern, m3441("ₗ憎\u0eebﾑ₭敖\u0eeeﾬ₰彩").intern());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class e implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Video f4343a;

        /* compiled from: VideoDetailFragment.java */
        /* loaded from: classes.dex */
        class a implements c.n0 {
            a() {
            }

            /* renamed from: ًًًًٌٍٍٍُُِِّّْْْْٕٜٖٜٜٟٖٟٚٗٝٗٛٝٗٛٛٓٛٔٚٔ  reason: not valid java name and contains not printable characters */
            private static int m3459(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 26449937;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٍُِِِّّّّْٕٖٖٕٜٕٜٟٜٖٕٝٛٓٔ٘٘ٔٔٗٗٓٝٓٓٛٙٙ  reason: not valid java name and contains not printable characters */
            private static String m3460(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 31068));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 47166));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 46121));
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
            }
        }

        e(Video video) {
            this.f4343a = video;
        }

        /* renamed from: ًًٌٌٌٌٌَُِِّّّْْْٜٕٟٖٗٗٙٗٚٔٔٚٞ٘ٔٔ٘ٛٚ٘ٚٞٓ  reason: not valid java name and contains not printable characters */
        private static int m3457(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 421346336;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍََََََُُِِّّّْْٕٟٖٜٟٟٟٕٕٕٛٔٞٗٝٓٝٛٝٞٙ  reason: not valid java name and contains not printable characters */
        private static String m3458(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49501));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24390));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24055));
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
            v vVar = new v();
            Video video = this.f4343a;
            vVar.f3717a = video.f3579c;
            vVar.f3720d = video.f3580d;
            vVar.f3723g = video.f3581e;
            d.e.d.u0.c.a(vVar, false, (View) null, (c.n0) new a());
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailFragment.java */
    /* loaded from: classes.dex */
    public class g implements q.g {
        g() {
        }

        /* renamed from: ًٌٌٌٍُُُّّّْْْٟٖٕٜٟٕٗٙ٘ٞٓٗٔٔٞٔٙٗٞٛٝٝٓٞٚٞ  reason: not valid java name and contains not printable characters */
        private static int m3463(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1406080510);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٌٌٌٌٍََُِِِّّْٟٖٕٕ٘ٞٝٞٞٗ٘ٝٔٗٓ٘ٝٗٛٙ  reason: not valid java name and contains not printable characters */
        private static String m3464(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 44375));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25736));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31215));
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
            if (!d.e.b.g.e.c().c(u.this.C1.f3577a)) {
                d.e.d.u0.c.a(u.this.C1, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((d.e.d.h1.m) u.this).H0.f3678b, "" + ((d.e.d.h1.m) u.this).H0.f3679c);
                u.this.p1.setImageResource(m3463(2097808359));
                return;
            }
            d.e.d.u0.c.a(u.this.C1);
            u.this.p1.setImageResource(m3463(2097808348));
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.a(n0.e.Error, str);
        }
    }

    public static u a(com.duoduo.data.model.q qVar) {
        u uVar = new u();
        uVar.m(a(qVar.f3682f, qVar.f3681e));
        return uVar;
    }

    protected static Bundle a(String str, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(com.duoduo.util.g.PARAM_KEY_ID, i2);
        bundle.putString(com.duoduo.util.g.PARAM_KEY_TITLE, str);
        return bundle;
    }

    protected void a(int i2, View view) {
        this.R1 = (InputMethodManager) b().getSystemService(m3441("₫憎\u0ef0ﾊ₶視\u0eedﾚ₶摒\u0eefﾛ").intern());
        Message obtainMessage = this.S1.obtainMessage(i2);
        obtainMessage.obj = view;
        this.S1.sendMessage(obtainMessage);
    }

    @Override // d.e.d.h1.r
    protected void a(JSONObject jSONObject, int i2) {
        if (!d.e.d.h1.m.b(jSONObject)) {
            int a3 = this.D1.a();
            ArrayList arrayList = new ArrayList();
            List<com.duoduo.data.model.f> a4 = com.duoduo.data.model.f.a(jSONObject, m3441("₎搜\u0ef3ﾋ").intern());
            if (a4 != null) {
                this.z0 = true;
                arrayList.addAll(a4);
                com.duoduo.util.v0.a.a(m3441("ₗ类\u0ea0ﾬ₭憎\u0ee7ﾯ₣歹\u0ef3ﾚ₰").intern(), m3441("₌愈\u0ea0ﾏ₣歹\u0ef3ﾚ₰難\u0ee3ﾐ€望\u0ee5ﾑ₶韛").intern() + a4.size());
            } else {
                arrayList.add(new com.duoduo.data.model.c(1, k0.b(m3442(710563358))));
                K0();
            }
            this.E1.a((List) arrayList, false);
            this.D1.b(a3, arrayList.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Video video) {
        d.e.b.g.k a3 = d.e.b.g.k.a();
        String str = "" + video.f3577a;
        String intern = m3441("ₔ視໐ﾓ₣爵").intern();
        if (!a3.e(intern, str)) {
            int i2 = video.f3577a;
            String intern2 = m3441("ₔ搜\u0ee4ﾚ₭画\u0ee5ﾋ₣搜\u0eec").intern();
            p0.a(m3441("₱晴ໟﾏ₮惘\u0ef9").intern(), i2, intern2, intern2, intern2);
            d.e.b.g.k.a().d(intern, "" + video.f3577a);
        }
    }

    private void a(Video video) {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new e(video));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Uri uri) {
        this.k1.setVideoURI(uri);
        com.duoduo.util.v0.a.c(m3441("ₔ搜\u0ee4ﾚ₭画\u0ee5ﾋ₣搜\u0eecﾹ₰惘\u0ee7ﾒ₧憎\u0ef4").intern(), m3441("₁朗\u0ef2\uffdf₲愈\u0ef3ﾖ₶搜\u0eefﾑ\u20f8難").intern() + this.F1);
        int i2 = this.F1;
        if (i2 > 0) {
            this.k1.seekTo(i2);
        }
        this.k1.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.duoduo.data.model.f fVar, int i2) {
        d.e.d.u0.c.a((Activity) b(), fVar.f3616a, m3441("₁愈\u0eedﾒ₧憎\u0ef4").intern(), i2, fVar.f3623h, (View) null, (c.n0) new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Video video, int i2) {
        d.e.d.u0.c.a((Activity) b(), video.f3577a, m3441("ₔ搜\u0ee4ﾚ₭").intern(), i2, video.f3579c, (View) null, (c.n0) new j());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    private void a(Runnable runnable) {
        View inflate = LayoutInflater.from(App.d()).inflate(m3442(710497656), (ViewGroup) null, false);
        inflate.findViewById(R.id.tv_action_more_2).setVisibility(8);
        com.duoduo.ui.widgets.g a3 = new g.a(b()).a(inflate).a();
        TextView textView = (TextView) inflate.findViewById(R.id.tv_action_more_0);
        textView.setVisibility(0);
        textView.setText(com.duoduo.util.g.CONTEXT_MENU_REPORT_COMMENT);
        textView.setOnClickListener(new l(a3, runnable));
        a3.show();
    }
}
