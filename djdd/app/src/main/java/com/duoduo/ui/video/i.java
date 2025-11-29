package com.duoduo.ui.video;

import a.b.a.h0;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.util.b0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.p0;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.b.a.q.p.p;
import d.b.a.u.k.n;
import d.e.a.a.c;
import d.e.b.g.k;
import d.e.b.g.q;
import d.e.d.h1.s;
import d.e.d.i1.f;
import d.e.d.o;
import d.e.d.u0.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: RoomFragment.java */
/* loaded from: classes.dex */
public class i extends Fragment implements View.OnClickListener, TextureView.SurfaceTextureListener {
    public static final int SOFT_INPUT_HIDDEN = 1;
    public static final int SOFT_INPUT_SHOW = 0;
    private static final String U0 = "RoomFragment";
    private static final int V0 = 200;
    private static final int W0 = 900;
    private static final String X0 = "MP4";
    private static final int Y0 = 0;
    private static final int Z0 = 1;
    private static final int b1 = 100;
    public Video G0;
    private Timer H0;
    private TimerTask I0;
    private View M0;
    private List<View> N0;
    private List<TextView> O0;
    private List<ImageView> P0;
    InputMethodManager S0;
    private TextView d0;
    private List<Video> e0;
    private TextView f0;
    private TextView g0;
    private TextView h0;
    private TextView i0;
    private TextView j0;
    private ImageView k0;
    private MediaPlayer l0;
    private TextureView m0;
    private Surface n0;
    private TextView o0;
    private EditText p0;
    private ImageView q0;
    private View r0;
    private ImageView s0;
    private ImageView t0;
    private TextView u0;
    private View v0;
    private int x0;
    private long y0;
    private static int a1 = s.a(App.d(), com.duoduo.util.h.DP_WIDTH);
    private static long c1 = 0;
    private boolean w0 = false;
    private int z0 = 0;
    private int A0 = 0;
    private boolean B0 = false;
    private int C0 = V0;
    private List<v> D0 = null;
    private com.duoduo.data.model.f E0 = null;
    private boolean F0 = false;
    MediaPlayer.OnCompletionListener J0 = new c();
    private MediaPlayer.OnPreparedListener K0 = new d();
    private MediaPlayer.OnErrorListener L0 = new e();
    private int Q0 = 0;
    private boolean R0 = false;
    @SuppressLint({"HandlerLeak"})
    private Handler T0 = new g();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomFragment.java */
    /* loaded from: classes.dex */
    public class a extends TimerTask {

        /* compiled from: RoomFragment.java */
        /* renamed from: com.duoduo.ui.video.i$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0095a extends c.d {
            C0095a() {
            }

            /* renamed from: ٌٍٍٍٍََََِِّّْٖٜٖٟٜٕٕٕٜٝ٘ٙٗٛٗٙ٘ٝٗٗٞٝٚ٘ٛٞ  reason: not valid java name and contains not printable characters */
            private static int m3331(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2015490006;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٌٌٌٍٍٍٍٍُِّْْٖٖٕٕٜٖ٘٘ٗٞٚٙٛٔٙٗٙ٘ٛٗٝٗ  reason: not valid java name and contains not printable characters */
            private static String m3332(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 2691));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 10563));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 13657));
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
                if (i.this.l0.getCurrentPosition() > 0) {
                    i.this.k0.setVisibility(8);
                    i.this.H0.cancel();
                }
            }
        }

        a() {
        }

        /* renamed from: ًًًٌٌٌٍُِِِِّْٟٜٜٟٜٜٜٚٝ٘ٞٛٗٛٛٚٙ٘ٛٞٓٛٗٚٗٞ  reason: not valid java name and contains not printable characters */
        private static int m3329(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-161380605);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍٍٍََُُُُُِِّٟٕٜٜٜٟٚٝٛٗٝٛٞ٘ٔ٘ٞٙٓٝٛٔٓٔٔ  reason: not valid java name and contains not printable characters */
        private static String m3330(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60940));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64165));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19014));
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
            d.e.a.a.c.b().a(new C0095a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomFragment.java */
    /* loaded from: classes.dex */
    public class b implements c.n0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f4279a;

        b(String str) {
            this.f4279a = str;
        }

        /* renamed from: ًًٌٌٍٍُُِّّّْٜٟٟٕٟٖٖٟٟٝٙٝٗٗٝٞ٘ٙٛٗٙٛٝٛٝٛٝ  reason: not valid java name and contains not printable characters */
        private static String m3333(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39185));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33252));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55928));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍَُُِِّّْْٟٟٜٕٜٜ٘ٝٚٛٛٞٙٞٔ٘ٔٙٙٞٗٗٓٞٙٚٓ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m3334(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1534075787;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.d.u0.c.n0
        public void a() {
        }

        @Override // d.e.d.u0.c.n0
        public void onSuccess() {
            i.this.p0.setText("");
            i.this.E0 = null;
            i.this.p0.setHint("");
            d.e.b.a.CommentSet.add(this.f4279a);
        }
    }

    /* compiled from: RoomFragment.java */
    /* loaded from: classes.dex */
    class c implements MediaPlayer.OnCompletionListener {
        c() {
        }

        /* renamed from: ًًًًٌٍٍََُُِِِّّْْْٖٕٟٜٖٖٜٕٟٕٕ٘ٛٔٞٓٓ٘ٓٚٚ  reason: not valid java name and contains not printable characters */
        private static String m3335(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49762));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 26520));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10238));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍٍٍٍَُُِِِْٟٕٖٟٖٕٜٟٕٕٕٟٟٛٛٝٔٝٛٛ٘ٔٓ٘  reason: not valid java name and contains not printable characters */
        private static int m3336(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-812353591);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            mediaPlayer.start();
            mediaPlayer.setLooping(true);
            o0.d(m3335("숱柭➝ﾜ숇柫➍").intern());
            i iVar = i.this;
            iVar.d(iVar.G0);
        }
    }

    /* compiled from: RoomFragment.java */
    /* loaded from: classes.dex */
    class d implements MediaPlayer.OnPreparedListener {
        d() {
        }

        /* renamed from: ًٍٍٍَُُُُُِِّّْْٖٕٕٕٔٞٞٗ٘ٞٛٚٔٔٞٚ٘ٛٝٞٓ٘ٗٛ  reason: not valid java name and contains not printable characters */
        private static String m3337(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 64251));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36743));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 22442));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍََُِّّْْْْٜٕٕٖٖٟٖٖٕٝٗ٘ٗٛٙٙٛٝ٘٘ٚٚٓٛ  reason: not valid java name and contains not printable characters */
        private static int m3338(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1639975404);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            i.this.l0.start();
            if (i.this.y0 > t.T_MS_HOUR) {
                i.this.y0 = System.currentTimeMillis() - i.this.y0;
            }
            i.this.A0();
        }
    }

    /* compiled from: RoomFragment.java */
    /* loaded from: classes.dex */
    class e implements MediaPlayer.OnErrorListener {

        /* compiled from: RoomFragment.java */
        /* loaded from: classes.dex */
        class a extends c.d {
            a() {
            }

            /* renamed from: ًًٌٌٍٍٍٍُُُُِّْٜٜٕٜٜٟٕٝٝ٘٘ٙٔٚٙٛٝٞ٘ٗٙٓٚٔٗ  reason: not valid java name and contains not printable characters */
            private static int m3341(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1506814471);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٍٍَُُُّْٜٕٕٕٟٕٖٖٖٖ٘ٙٗٙٔٙٚ٘ٛ٘ٝٓٛٝٓٝٝٔٞٞٚ  reason: not valid java name and contains not printable characters */
            private static String m3342(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 50913));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 58079));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 63049));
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
                d.e.b.j.b.a().g(i.this.G0, m3342("욬\ue28f\uf67d").intern());
            }
        }

        e() {
        }

        /* renamed from: ًًًٌٌٌٌٍٍٍٍٍَُِِِِّّْْٕٕٟٖٟٜٟٟٕٞٓ٘ٞٚٓٝٛٝ  reason: not valid java name and contains not printable characters */
        private static String m3339(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15160));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8613));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26550));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍَُُُِِِِّّْْٖٜٖٖٕٟٖٗٗٓٛٚٚٗٗٗٗٗٚٓٚ٘٘  reason: not valid java name and contains not printable characters */
        private static int m3340(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1503429534;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
            if (i.this.x0 > 3) {
                n0.a(i.this.c(m3340(-510551364)) + i2 + m3339("㬔ↅ").intern() + i3);
                o0.d(m3339("㭪⇀柂ﾍ㭁⇺枅").intern());
                return true;
            } else if ((i2 == 1 || i2 == 260 || i2 == 261) && i3 == -1004) {
                i.l(i.this);
                com.duoduo.util.v0.a.a(m3339("㭪⇊柙ﾒ㭾⇗柗ﾘ㭕⇀柘ﾋ").intern(), m3339("㭗⇋柳ﾍ㭊⇊柄\uffdf㬘⇕柙ﾌ㭑⇑柟ﾐ㭖↟枛ￒ㬕↛").intern());
                if (i.this.F0) {
                    d.e.a.a.c.b().a(new a());
                }
                o0.d(m3339("㭪⇀柂ﾍ㭁⇺柿ﾰ㭧⇠柄ﾍ㭗⇗").intern());
                return true;
            } else {
                String intern = m3339("㭵⇵枂").intern();
                if (((i2 == 1 || i2 == 260) && i3 == -1007) || (i2 == 1 && i3 == 0)) {
                    i.l(i.this);
                    if (i.this.F0) {
                        d.e.b.j.b.a().h(i.this.G0, intern);
                    }
                    i.this.H0();
                    o0.d(m3339("㭪⇀柂ﾍ㭁⇺柰ﾖ㭔⇀柩ﾺ㭊⇗柙ﾍ").intern());
                    return true;
                }
                i.l(i.this);
                if (i.this.F0) {
                    d.e.b.j.b.a().h(i.this.G0, intern);
                }
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomFragment.java */
    /* loaded from: classes.dex */
    public class f implements d.b.a.u.f<Drawable> {
        f() {
        }

        /* renamed from: ٌٌٌٍٍٍٍٍَََُِِّّّّٖٜٜٔٝٙٝٚٙٙٛٚٙٓٚ٘ٚٙٓٓ٘ٗ  reason: not valid java name and contains not printable characters */
        private static int m3343(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1642566355);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٍٍَََُُّّْْْٜٟٜٟٖٟٖٝٓٙٔٓٙٛٗٞ٘ٝٙٞٗٛٔٓٚٛٛ  reason: not valid java name and contains not printable characters */
        private static String m3344(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10964));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 34167));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29826));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.b.a.u.f
        public boolean a(@h0 p pVar, Object obj, n<Drawable> nVar, boolean z) {
            return false;
        }

        public boolean a(Drawable drawable, Object obj, n<Drawable> nVar, d.b.a.q.a aVar, boolean z) {
            i.this.k0.setVisibility(0);
            i.this.m0.setVisibility(0);
            return false;
        }
    }

    /* compiled from: RoomFragment.java */
    /* loaded from: classes.dex */
    class g extends Handler {
        g() {
        }

        /* renamed from: ًًًًٌٌٌٌٍَُّّْْٕٕٕٖٟٜٖ٘ٛٓٚٗٝ٘ٗٗٛٚٗٔٓٛ٘ٔٓ  reason: not valid java name and contains not printable characters */
        private static int m3345(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1697946650);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍَََُِّْٟٜٖٟٕٖٟٜٜٖٟٕٓ٘ٞٙٚ٘ٝٞٙٔٓٞٗ٘ٗٔٓ  reason: not valid java name and contains not printable characters */
        private static String m3346(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15473));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17526));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45154));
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
                if (!i.this.S0.showSoftInput(view, 0) && i.this.Q0 < 3000) {
                    i.this.Q0 += 100;
                    i.this.T0.sendMessageDelayed(Message.obtain(message), 100L);
                } else if (!i.this.R0) {
                    i.this.Q0 = 0;
                    view.requestFocus();
                    i.this.R0 = true;
                }
            } else if (i2 == 1) {
                i.this.S0.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }
    }

    /* compiled from: RoomFragment.java */
    /* loaded from: classes.dex */
    class h implements q.g {
        h() {
        }

        /* renamed from: ًًٌٌٌٍٍََُُّْٟٖٕٜٟٓٔٞٛٞٛٔٗٚٙ٘ٙٝٝٞٓٛٓٚٝٚٔ  reason: not valid java name and contains not printable characters */
        private static String m3347(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17596));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13249));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43554));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًًٌٍٍٍٍٍَََِِِّْْٕٖٜٖٕٜ٘٘ٛٙٔٚٗٓٗٛٞٓٝ  reason: not valid java name and contains not printable characters */
        private static int m3348(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1747943622;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.b.g.q.g
        public void a() {
            i.this.E0();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
            o0.b(m3347("㋇ꖇ").intern(), m3347("ᶍ뻤").intern());
        }
    }

    /* compiled from: RoomFragment.java */
    /* renamed from: com.duoduo.ui.video.i$i  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0096i implements q.g {

        /* compiled from: RoomFragment.java */
        /* renamed from: com.duoduo.ui.video.i$i$a */
        /* loaded from: classes.dex */
        class a implements f.k {
            a() {
            }

            /* renamed from: ًًٌٌٌٍََُِِّْْٟٕٕٕٜٟٜٖٙٚٚٝٞٗٛ٘ٞٙٓ٘ٛٔٚٝٞٛ  reason: not valid java name and contains not printable characters */
            private static String m3351(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 45048));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 11464));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 41786));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٌٌٍٍَََُُُِّّّّّْْْٕٟٕٖٖٜٕٕٙٛٙٚٙٞٛٛٔٚٙ  reason: not valid java name and contains not printable characters */
            private static int m3352(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1993278836;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.e.d.i1.f.k
            public void a(int i2) {
            }
        }

        C0096i() {
        }

        /* renamed from: ًًًًًٌٌٌٍٍَََّّّْْْٕٜٖٟٟٜٜٕٕٔٝٙ٘ٝٛٗٗٗٔٛٗ  reason: not valid java name and contains not printable characters */
        private static String m3349(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 40026));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 61897));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 50692));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍٍٍَُُُُّّّّٜٟٖ٘ٔٚٚٝٛٛٔٗٓٓٙٙٙٛٞٝٔٔٝٗ٘  reason: not valid java name and contains not printable characters */
        private static int m3350(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1970891602);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.b.g.q.g
        public void a() {
            d.e.d.i1.f a2 = d.e.d.i1.f.a(i.this.b());
            View a3 = i.this.b().a();
            Video video = i.this.G0;
            a2.a(a3, m3349("鰌\uf1a0왠").intern(), video.f3577a, video.f3579c, new a());
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0() {
        this.H0 = new Timer();
        this.I0 = new a();
        this.H0.schedule(this.I0, 0L, 75L);
    }

    private void B0() {
        if (!d.e.b.g.e.c().c(this.G0.f3577a)) {
            d.e.d.u0.c.a(this.G0, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + q.c.VideoDetail, "" + q.c.VideoDetail);
            this.s0.setImageResource(m3328(-226128792));
        }
    }

    public static i C0() {
        Bundle bundle = new Bundle();
        i iVar = new i();
        iVar.m(bundle);
        return iVar;
    }

    private void D0() {
        if (this.G0.f3579c != 0) {
            v vVar = new v();
            Video video = this.G0;
            vVar.f3717a = video.f3579c;
            vVar.f3720d = video.f3580d;
            o.d(b(), vVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        this.p0.clearFocus();
        String trim = this.p0.getText().toString().trim();
        FragmentActivity b2 = b();
        com.duoduo.data.model.f fVar = this.E0;
        Video video = this.G0;
        d.e.d.u0.c.a(b2, fVar, 2, video.f3577a, "", video.f3579c, trim, null, new b(trim));
    }

    private void F0() {
        List<v> list = this.D0;
        if (list == null || list.size() == 0) {
            this.M0.setVisibility(8);
            return;
        }
        this.M0.setVisibility(0);
        for (View view : this.N0) {
            view.setVisibility(8);
        }
        for (int i2 = 0; i2 < this.D0.size(); i2++) {
            v vVar = this.D0.get(i2);
            if (vVar.x > 0) {
                this.O0.get(i2).setText(com.duoduo.util.f.a(vVar.x + m3327("쭀蠪\uf68bﾘ쭜蠰\uf694ﾜ쭁衤\uf68fﾜ쬣蠠\uf689ﾖ쬒衤\uf6c9\uffc1").intern(), 0.8f));
            } else {
                this.O0.get(i2).setText(vVar.y + m3327("ፀ坺").intern());
            }
            boolean e2 = k0.e(vVar.f3723g);
            int i3 = m3328(-226128749);
            if (!e2) {
                com.duoduo.util.u0.b.c(vVar.b(), this.P0.get(i2), i3);
            } else {
                this.P0.get(i2).setImageResource(i3);
            }
            this.N0.get(i2).setVisibility(0);
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [android.content.Context, com.duoduo.dj.App] */
    private void G0() {
        this.o0.setText(this.G0.f3578b);
        if (!k0.e(this.G0.s)) {
            this.f0.setText(this.G0.s);
        } else {
            this.f0.setText(m3328(-226326127));
        }
        double b2 = this.G0.b();
        int i2 = a1;
        double d2 = i2;
        Double.isNaN(d2);
        this.z0 = (int) (d2 * b2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, this.z0);
        layoutParams.addRule(13, -1);
        this.k0.setLayoutParams(layoutParams);
        this.m0.setVisibility(4);
        this.k0.setVisibility(4);
        d.b.a.c.f(App.d()).a(this.G0.c()).a((d.b.a.u.f<Drawable>) new f()).a(this.k0);
        this.m0.setLayoutParams(layoutParams);
        boolean e2 = k0.e(this.G0.f3581e);
        int i3 = m3328(-226128124);
        if (!e2) {
            com.duoduo.util.u0.b.c(this.G0.g(), this.t0, i3);
        } else {
            this.t0.setImageResource(i3);
        }
        if (!k0.e(this.G0.s)) {
            this.f0.setText(this.G0.s);
        }
        this.g0.setText("" + this.G0.l);
        this.h0.setText(String.format(c(m3328(-226324807)), k0.a(this.G0.m)));
        int i4 = this.G0.n;
        if (d.e.b.g.e.c().c(this.G0.f3577a)) {
            i4++;
        }
        this.i0.setText(String.format(c(m3328(-226324791)), k0.a(i4)));
        this.j0.setText(String.format(c(m3328(-226324754)), k0.a(this.G0.p)));
        if (d.e.b.g.e.c().c(this.G0.f3577a)) {
            this.i0.setCompoundDrawablesWithIntrinsicBounds(m3328(-226128792), 0, 0, 0);
        }
        this.E0 = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0() {
        Video video;
        if (!this.w0 && (video = this.G0) != null && video.q != null && b0.a(m3327("쬻蠦\uf692ﾩ쬕蠧\uf683ﾐ쬩蠱\uf68a").intern(), 500L).booleanValue()) {
            com.duoduo.util.v0.a.b(m3327("쬮蠬\uf689ﾒ쬺蠱\uf687ﾘ쬑蠦\uf688ﾋ").intern(), m3327("쬎蠦\uf697ﾊ쬙蠰\uf692ﾲ쬊蠖\uf694ﾓ쭆衣").intern() + this.G0.e());
            if (this.F0) {
                this.w0 = true;
                d.e.b.j.b.a().d(this.G0, m3327("쬱蠓\uf6d2").intern());
                return;
            }
            this.w0 = true;
            c(this.G0.e());
        }
    }

    static /* synthetic */ int l(i iVar) {
        int i2 = iVar.x0;
        iVar.x0 = i2 + 1;
        return i2;
    }

    /* renamed from: ًًًٍٍٍََََُِِّّّّْْٜٜٜٕٟٖٟٕٜ٘ٚٚ٘ٝٙٙٚٞٝٔٙ  reason: not valid java name and contains not printable characters */
    private static String m3327(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52092));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34883));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63206));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍََُِِّْٜٜٜٜٕٜٜٟٖٞٝٝٝٝٓ٘ٓٝٗٚٛٚٙٓٝٔٙٔ٘  reason: not valid java name and contains not printable characters */
    private static int m3328(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1633642355);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void e0() {
        i.super.e0();
        MediaPlayer mediaPlayer = this.l0;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    public void g0() {
        i.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        i.super.h0();
        i.b.a.c.e().g(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.gift_layout /* 2131296619 */:
            case R.id.gift_more /* 2131296625 */:
                q.b bVar = q.b.Gift;
                q.c cVar = q.c.SongGift;
                Video video = this.G0;
                o.a(b(), new com.duoduo.data.model.q(bVar, cVar, cVar, video.f3577a, video.f3578b));
                return;
            case R.id.header_action_user_icon /* 2131296648 */:
            case R.id.tv_user_name /* 2131297490 */:
                D0();
                return;
            case R.id.iv_btn_fav /* 2131296698 */:
                B0();
                return;
            case R.id.iv_btn_share /* 2131296699 */:
                FragmentActivity b2 = b();
                Video video2 = this.G0;
                d.e.d.u0.c.a((Activity) b2, video2, video2.s);
                return;
            case R.id.iv_video_cover /* 2131296755 */:
            case R.id.tv_double_click /* 2131297399 */:
            case R.id.vv_media_player /* 2131297559 */:
                if (System.currentTimeMillis() - c1 < 500) {
                    B0();
                }
                c1 = System.currentTimeMillis();
                return;
            case R.id.song_btn_gift /* 2131297126 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new C0096i());
                return;
            case R.id.title_action_follow /* 2131297206 */:
                if (d.e.b.g.q.k().f8059c != null) {
                    if (k.a().e(m3327("쬺蠏\uf6b1").intern() + d.e.b.g.q.k().f8059c.f3717a, "" + this.G0.f3579c)) {
                        D0();
                        return;
                    }
                }
                c(this.G0);
                this.u0.setBackgroundColor(Color.parseColor(m3327("쭟衳\uf6d6ￏ쭌衳\uf6d6ￏ쭌").intern()));
                this.u0.setText(this.G0.f3580d);
                return;
            case R.id.tv_cnt_download /* 2131297381 */:
            case R.id.tv_cnt_share /* 2131297387 */:
            default:
                return;
            case R.id.tv_cnt_favorite /* 2131297383 */:
                B0();
                return;
            case R.id.tv_send_comment /* 2131297456 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new h());
                return;
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventCacheFailed(d.e.b.f.c0.a aVar) {
        if (aVar.f7832a == 3) {
            n0.a(c(m3328(-226326128)));
            o0.d(m3327("쬿蠢\uf685ﾗ쬙蠜\uf6a8ﾐ쬲蠦\uf692ﾈ쬓蠱\uf68d").intern());
        } else {
            n0.a(c(m3328(-226326117)) + aVar.f7832a);
            o0.d(m3327("쬿蠢\uf685ﾗ쬙蠜\uf6a3ﾍ쬎蠬\uf694ﾠ").intern() + aVar.f7832a);
        }
        this.w0 = false;
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventDownloadCache(d.e.b.f.c0.c cVar) {
        if (this.l0 != null) {
            a(cVar.f7837a);
            this.w0 = false;
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventLocalCache(d.e.b.f.c0.d dVar) {
        if (this.l0 != null) {
            a(dVar.f7839a);
            this.w0 = false;
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventOnlineCache(d.e.b.f.c0.e eVar) {
        if (this.l0 != null) {
            com.duoduo.util.v0.a.b(m3327("쬮蠬\uf689ﾒ쬺蠱\uf687ﾘ쬑蠦\uf688ﾋ").intern(), eVar.f7842a.toString());
            this.C0 = W0;
            a(eVar.f7842a);
            this.w0 = false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.n0 = new Surface(surfaceTexture);
        this.l0.setSurface(this.n0);
        this.l0.setAudioStreamType(3);
        H0();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    void x0() {
        y0();
        z0();
    }

    void y0() {
        this.w0 = false;
        this.l0.stop();
        this.l0.reset();
        this.l0.setSurface(this.n0);
    }

    void z0() {
        this.k0.setVisibility(0);
        G0();
    }

    private void c(Video video) {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new j(video));
    }

    private void d(View view) {
        this.k0 = (ImageView) view.findViewById(R.id.iv_video_cover);
        this.k0.setOnClickListener(this);
        this.r0 = view.findViewById(R.id.tv_double_click);
        this.r0.setOnClickListener(this);
        this.f0 = (TextView) view.findViewById(R.id.tv_song_info);
        this.o0 = (TextView) view.findViewById(R.id.tv_song_name);
        this.m0 = (TextureView) view.findViewById(R.id.vv_media_player);
        this.m0.setOnClickListener(this);
        this.m0.setSurfaceTextureListener(this);
        this.l0 = new MediaPlayer();
        this.l0.setOnCompletionListener(this.J0);
        this.l0.setOnPreparedListener(this.K0);
        this.l0.setOnErrorListener(this.L0);
        this.t0 = (ImageView) view.findViewById(R.id.header_action_user_icon);
        this.g0 = (TextView) view.findViewById(R.id.tv_cnt_play);
        this.h0 = (TextView) view.findViewById(R.id.tv_cnt_comment);
        this.i0 = (TextView) view.findViewById(R.id.tv_cnt_favorite);
        this.j0 = (TextView) view.findViewById(R.id.tv_cnt_share);
        this.h0.setOnClickListener(this);
        this.i0.setOnClickListener(this);
        this.j0.setOnClickListener(this);
        this.B0 = true;
    }

    private void e(View view) {
        this.M0 = view.findViewById(R.id.gift_layout);
        this.N0 = new ArrayList();
        this.N0.add(view.findViewById(R.id.gift_layout_1));
        this.N0.add(view.findViewById(R.id.gift_layout_2));
        this.N0.add(view.findViewById(R.id.gift_layout_3));
        this.N0.add(view.findViewById(R.id.gift_layout_4));
        this.N0.add(view.findViewById(R.id.gift_layout_5));
        this.O0 = new ArrayList();
        this.O0.add((TextView) view.findViewById(R.id.gift_cnt_1));
        this.O0.add((TextView) view.findViewById(R.id.gift_cnt_2));
        this.O0.add((TextView) view.findViewById(R.id.gift_cnt_3));
        this.O0.add((TextView) view.findViewById(R.id.gift_cnt_4));
        this.O0.add((TextView) view.findViewById(R.id.gift_cnt_5));
        this.P0 = new ArrayList();
        this.P0.add((ImageView) view.findViewById(R.id.gift_user_1));
        this.P0.add((ImageView) view.findViewById(R.id.gift_user_2));
        this.P0.add((ImageView) view.findViewById(R.id.gift_user_3));
        this.P0.add((ImageView) view.findViewById(R.id.gift_user_4));
        this.P0.add((ImageView) view.findViewById(R.id.gift_user_5));
        view.findViewById(R.id.gift_more).setOnClickListener(this);
        this.M0.setOnClickListener(this);
        List<v> list = this.D0;
        if (list == null || list.size() <= 0) {
            this.M0.setVisibility(8);
        } else {
            this.M0.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Video video) {
        this.G0 = video;
    }

    private void c(String str) {
        try {
            this.l0.setDataSource(str);
            this.l0.prepareAsync();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomFragment.java */
    /* loaded from: classes.dex */
    public class j implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Video f4290a;

        /* compiled from: RoomFragment.java */
        /* loaded from: classes.dex */
        class a implements c.n0 {
            a() {
            }

            /* renamed from: ًًٌٌٌٍَِِِّّّْْٕٟٕٖٖٜٟٜٜٔٓٔٔٞٝٛٝٛ٘ٞٝٛ٘ٗٔ  reason: not valid java name and contains not printable characters */
            private static String m3355(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 13890));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 27362));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 40529));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٍُُُِِِِّّْْٕٟٜٟٟٖٟٙٝٗٓ٘٘٘ٔٗٝ٘ٝٓ٘ٞٚٓٙٗ  reason: not valid java name and contains not printable characters */
            private static int m3356(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1834680894;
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

        j(Video video) {
            this.f4290a = video;
        }

        /* renamed from: ًٌٌٍٍََُُِْٕٕٜٜٖٖٕٟٕٟٟٕٟ٘ٓ٘ٔٓٓٝٙٙٛٗ٘ٓٛٞٓ  reason: not valid java name and contains not printable characters */
        private static String m3353(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 65101));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64767));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 41798));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍُُِِِّْْٟٕٕٖٜٖٕٖٖٚ٘ٚٝٓٞٗٔٞٝٛٞٞٛٚٙ٘ٓ  reason: not valid java name and contains not printable characters */
        private static int m3354(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1016415118);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.b.g.q.g
        public void a() {
            v vVar = new v();
            Video video = this.f4290a;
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
    public void a(Video video) {
        if (this.B0) {
            b(video);
            x0();
        }
    }

    @h0
    public View a(LayoutInflater layoutInflater, @h0 ViewGroup viewGroup, @h0 Bundle bundle) {
        boolean z = false;
        View inflate = layoutInflater.inflate(m3328(-226390893), viewGroup, false);
        if (d.e.b.g.f.b().a(m3327("쬯蠕\uf68fﾛ쬙蠬").intern(), m3327("쬩蠰\uf683ﾯ쬎蠬\uf69eﾆ").intern(), 1) == 1) {
            z = true;
        }
        this.F0 = z;
        d(inflate);
        G0();
        this.y0 = System.currentTimeMillis();
        return inflate;
    }

    protected void a(int i2, View view) {
        this.S0 = (InputMethodManager) b().getSystemService(m3327("쬕蠭\uf696ﾊ쬈蠜\uf68bﾚ쬈蠫\uf689ﾛ").intern());
        Message obtainMessage = this.T0.obtainMessage(i2);
        obtainMessage.obj = view;
        this.T0.sendMessage(obtainMessage);
    }

    private void a(Uri uri) {
        c(uri.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Video video) {
        if (video != null) {
            k a2 = k.a();
            String str = "" + video.f3577a;
            String intern = m3327("쬪蠜\uf6b6ﾓ쬝蠺").intern();
            if (!a2.e(intern, str)) {
                int i2 = video.f3577a;
                String intern2 = m3327("쬪蠪\uf682ﾚ쬓蠇\uf683ﾋ쬝蠪\uf68a").intern();
                p0.a(m3327("쬏蠵\uf6b9ﾏ쬐蠢\uf69f").intern(), i2, intern2, intern2, intern2);
                k.a().d(intern, "" + video.f3577a);
            }
        }
    }
}
