package com.duoduo.ui.video;

import a.b.a.h0;
import android.app.Activity;
import android.app.Dialog;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.dj.App;
import com.duoduo.ui.video.PraiseFrameLayout;
import com.duoduo.ui.video.a;
import com.duoduo.ui.video.b;
import com.duoduo.ui.video.f;
import com.duoduo.ui.widgets.g;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.p0;
import com.like.LikeButton;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;
import d.e.b.g.q;
import d.e.d.u0.c;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PlayerFragment.java */
/* loaded from: classes.dex */
public class h extends d.e.d.h1.c implements View.OnClickListener {
    private ImageView A0;
    private ImageView B0;
    private TextView C0;
    private TextView D0;
    private TextView E0;
    private TextView F0;
    private MediaPlayer G0;
    private boolean H0;
    private boolean I0;
    private Video J0;
    private com.duoduo.ui.video.a K0;
    private com.duoduo.ui.video.b L0;
    private TextView M0;
    private ImageView N0;
    private ImageView O0;
    private boolean P0;
    private int S0;
    private int T0;
    private boolean U0;
    private Uri V0;
    private com.duoduo.ui.video.f W0;
    private List<RadioButton> X0;
    private boolean Y0;
    private String Z0;
    private d.d.a.e a1;
    private boolean b1;
    private Uri c1;
    private boolean i1;
    private PraiseFrameLayout v0;
    private CustomVideoView w0;
    private CustomCoverView x0;
    private ImageView y0;
    private LikeButton z0;
    private boolean Q0 = false;
    private boolean R0 = false;
    MediaPlayer.OnCompletionListener d1 = new C0094h();
    private MediaPlayer.OnPreparedListener e1 = new i();
    private MediaPlayer.OnVideoSizeChangedListener f1 = new j();
    private MediaPlayer.OnErrorListener g1 = new l();
    private MediaPlayer.OnInfoListener h1 = new m();
    CompoundButton.OnCheckedChangeListener j1 = new q();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class a implements c.n0 {
        a() {
        }

        /* renamed from: ًًٌٌٍَََُُُُُُْٟٟٟٜٖٕٟٚٝٚٙٝٝٓٝٓٔٙٙ٘ٚ٘ٛٝٛ  reason: not valid java name and contains not printable characters */
        private static String m3271(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41871));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 15519));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15062));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌٍَُِّّْْْٟٕٟٓ٘ٛٚٚٚٔٙٝٛٓٝٓٛ٘ٚٝٝ٘ٛٓٔ  reason: not valid java name and contains not printable characters */
        private static int m3272(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1533123451;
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
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class b implements b.r {
        b() {
        }

        /* renamed from: ًًًٌٌٌٌٍٍٍََُِِّّّّْْٕٕٜٟٕٜٗٝ٘ٝٔٙ٘٘ٔٚٙٞٝ  reason: not valid java name and contains not printable characters */
        private static String m3273(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 50005));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29220));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11011));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍٍَُِّّّْٜٕٜٜٖٟٜٟٖٕٗٙٝ٘ٔٚ٘ٞٗٗٚٓٗٓٝٝٞٞ  reason: not valid java name and contains not printable characters */
        private static int m3274(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1930908485);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.ui.video.b.r
        public void onCancel() {
            h.this.K0.x0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class c implements b.s {
        c() {
        }

        /* renamed from: ًًٌٌٍٍَُِِِّّْْْْْٟٜٖٖٕٟٚٛٛٚٝٛٔٔ٘ٙٝٚٛٞٞٓ  reason: not valid java name and contains not printable characters */
        private static int m3275(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1905769563);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٍََُِِّْْْْْٖٖٕٟٕٖٟٜٜٛٓ٘ٞٚٛٓٚٛٙٗٛٓ٘  reason: not valid java name and contains not printable characters */
        private static String m3276(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14381));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46343));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 4440));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.ui.video.b.s
        public void onSuccess() {
            h.this.D0.setText(String.valueOf(Integer.valueOf(h.this.D0.getText().toString()).intValue() + 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class d implements a.g {
        d() {
        }

        /* renamed from: ًٌٍٍَََُِِِِّّْٟٟٖٖٜٖٙٛٛ٘ٙٙٛٔٚ٘ٙٓٗ٘ٗٙٗٔٗ  reason: not valid java name and contains not printable characters */
        private static int m3277(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1639916601);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌََََُُُُِِْْٕٕٖٕٕٜٙٞٛٙٔٙٗٔٚٓٗٞٞٝٞٝٝٚٗ  reason: not valid java name and contains not printable characters */
        private static String m3278(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 50818));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 16033));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60672));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.ui.video.a.g
        public void a(boolean z) {
            h.this.K0.p(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class e implements Runnable {
        e() {
        }

        /* renamed from: ًًٌٌٌٌٍٍَُُِِّْْٕٕٟٖٜٟٕٟٕٕٜٛٛٝٗٛٞٞٗٚٗٗٔٞ  reason: not valid java name and contains not printable characters */
        private static String m3279(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 40835));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 51165));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 63539));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٍٍٍٍٍٍََُِِِّّْْٟٖٖٕٕٜٕٕٟٜٛٙٞٛٓٚٛٞٝٙٗٓٙ٘  reason: not valid java name and contains not printable characters */
        private static int m3280(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 727819204;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.K0();
            h.this.K0.x0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class f implements q.g {
        f() {
        }

        /* renamed from: ًًٌٌٍٍٍٍََِِّّّْٕٕٜٕٕٓٚٛٞٔٞٙٓٛٗٛٚٞٗٓٓ٘ٗٞ  reason: not valid java name and contains not printable characters */
        private static int m3281(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-159475084);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍٍٍََُُِْْٖٜٕٟٜٕٖٜٟٔٙ٘ٚ٘ٚٚ٘٘ٗٓٗٛٗٗٔ  reason: not valid java name and contains not printable characters */
        private static String m3282(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60331));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38188));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 54677));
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
            if (!d.e.b.g.e.c().c(h.this.J0.f3577a)) {
                d.e.d.u0.c.a(h.this.J0, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((d.e.d.h1.c) h.this).d0.f3678b, "" + ((d.e.d.h1.c) h.this).d0.f3679c);
                d.e.b.a.sTempVideoFavNumSet.add(Integer.valueOf(h.this.J0.f3577a));
                h.this.C0.setText(String.valueOf(Integer.valueOf(h.this.C0.getText().toString()).intValue() + 1));
            }
            if (!h.this.z0.a()) {
                h.this.z0.setLiked(true);
            }
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* compiled from: PlayerFragment.java */
    /* renamed from: com.duoduo.ui.video.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0094h implements MediaPlayer.OnCompletionListener {
        C0094h() {
        }

        /* renamed from: ٌٍٍَُُِِِِِِّّٕٟٕٕٖٖٙٗٓٚٓٓٞ٘ٓٙٛٔٞٛٝٙٓٗٞ٘  reason: not valid java name and contains not printable characters */
        private static String m3285(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 5367));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31430));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2423));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٌٍَُِِّْْٖٖٟٖٖٕٟٞٓٓٓٛٞٚٔٛٚ٘ٙٓٙٝٞٚٔ  reason: not valid java name and contains not printable characters */
        private static int m3286(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1736147149;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            mediaPlayer.start();
            mediaPlayer.setLooping(true);
            o0.d(m3285("ᒤ窳औﾜᒒ窵ऄ").intern());
            h hVar = h.this;
            hVar.b(hVar.J0);
        }
    }

    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    class i implements MediaPlayer.OnPreparedListener {
        i() {
        }

        /* renamed from: ٍٍٍََُُُُُِِِّْْْْٜٕٟٕٜٟٖٓٔٚٙٛ٘ٓٝ٘ٞٚٙٞ٘٘  reason: not valid java name and contains not printable characters */
        private static String m3287(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 47793));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60103));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 48174));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍََََُِْْْْٕٕٟٕٕٖٜٖٛٙٞٔٔٚٙٝٝ٘ٚ٘ٔٓ٘٘  reason: not valid java name and contains not printable characters */
        private static int m3288(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1903029970);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            h.this.H0 = true;
            h.this.i1 = false;
            if (h.this.I0) {
                h.this.G0.start();
                h.this.v0.findViewById(R.id.state_loading_error).setVisibility(8);
            }
        }
    }

    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    class j implements MediaPlayer.OnVideoSizeChangedListener {
        j() {
        }

        /* renamed from: ًًٌٌٌُِِِِِِّّّْْْٟٖٜٜٕٖٞٞٛ٘ٛ٘ٓٞٛٛٓٝٓٓٔٗ  reason: not valid java name and contains not printable characters */
        private static int m3289(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1560898514;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًًٌٍَََََِْٟٜٖٟٕٜٗٓٞٚٛٞٚ٘٘ٓٗٛٔٓٗٙٛٛ٘  reason: not valid java name and contains not printable characters */
        private static String m3290(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24001));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35023));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47429));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i2, int i3) {
            int videoWidth = mediaPlayer.getVideoWidth();
            int videoHeight = mediaPlayer.getVideoHeight();
            if (videoWidth != 0 && videoHeight != 0) {
                h.this.w0.setWidthAndHeight(videoWidth, videoHeight);
            }
        }
    }

    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    class k implements PraiseFrameLayout.d {
        k() {
        }

        /* renamed from: ًًًًٌٍٍَُُِِّْٟٕٕٟٟٟٕٜٕٖٓ٘ٛ٘ٝ٘ٓٞٝٝ٘ٙٛ٘٘ٓ  reason: not valid java name and contains not printable characters */
        private static String m3291(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46227));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43114));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31037));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍََََُُِّٖٖٖٛٞٞٛٚٓٛٓٙٗٔٓٓٔٔٗٗ٘ٝٔٚٞٙٝٔ  reason: not valid java name and contains not printable characters */
        private static int m3292(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 878166352;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.ui.video.PraiseFrameLayout.d
        public void a() {
            h.this.z0();
        }

        @Override // com.duoduo.ui.video.PraiseFrameLayout.d
        public void onClick() {
            if (h.this.G0 != null && h.this.G0.isPlaying()) {
                h.this.G0.pause();
                h.this.P0 = true;
                h.this.O0.setVisibility(0);
            } else if (h.this.G0 != null && h.this.P0) {
                h.this.G0.start();
                h.this.P0 = false;
                h.this.O0.setVisibility(8);
            }
        }
    }

    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    class l implements MediaPlayer.OnErrorListener {
        l() {
        }

        /* renamed from: ٌٌَُُِِّّّّّْْْْٖٟٜٕٜٖٜٜٕٛٝٗٗٓٙٔٚٔٝٓ٘ٛ٘ٓ  reason: not valid java name and contains not printable characters */
        private static String m3293(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 12084));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64981));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 5530));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍَََُُِّّْٟٟٕٖٕٖٙٞٔٞٞٔٛٙٙٞ٘ٙٗٔٝٝٞٓٙٔ  reason: not valid java name and contains not printable characters */
        private static int m3294(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1639858099);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
            h.this.H0 = false;
            if (h.this.S0 > 3) {
                n0.a(k0.b(m3294(843204975)) + i2 + m3293("⼘ﷵ").intern() + i3);
                o0.d(m3293("⽦ﶰᗮﾍ⽍ﶊᖩ").intern());
                return true;
            } else if ((i2 == 1 || i2 == 260 || i2 == 261) && i3 == -1004) {
                h.p(h.this);
                if (h.this.R0) {
                    h hVar = h.this;
                    hVar.a(hVar.A0());
                }
                o0.d(m3293("⽦ﶰᗮﾍ⽍ﶊᗓﾰ⽫\ufd90ᗨﾍ⽛ﶧ").intern());
                return true;
            } else if (((i2 == 1 || i2 == 260) && i3 == -1007) || (i2 == 1 && i3 == 0)) {
                h.p(h.this);
                if (h.this.R0) {
                    h hVar2 = h.this;
                    hVar2.a(hVar2.A0());
                }
                o0.d(m3293("⽦ﶰᗮﾍ⽍ﶊᗜﾖ⽘ﶰᗅﾺ⽆ﶧᗵﾍ").intern());
                return true;
            } else {
                h.p(h.this);
                o0.d(m3293("⽦ﶰᗮﾍ⽍ﶊᗟﾍ⽆ﶺᗨ").intern());
                return true;
            }
        }
    }

    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    class m implements MediaPlayer.OnInfoListener {
        m() {
        }

        /* renamed from: ًًًٌٌٌٍٍٍََُُُِِِّْٜٟٜٜٛٞٗٗٙٞ٘ٙٙٙٓٛٓٔٔٗٔ  reason: not valid java name and contains not printable characters */
        private static int m3295(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-182797609);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًٌٌٍٍٍُّْٜٖٖٖٜٖٕٕ٘٘ٓٔٙٔٛٓٗٞ٘ٚٗٞٝٓٔٓٔ  reason: not valid java name and contains not printable characters */
        private static String m3296(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49436));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23548));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 16220));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i2, int i3) {
            if (i2 != 3) {
                return false;
            }
            h.this.B0();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class n implements Runnable {
        n() {
        }

        /* renamed from: ًًٌٌٍَََُِِّّّّّْْْْْٜٟٟٟٖٕٜٟ٘ٔٛٓٔٔٙٞٙٛٓ  reason: not valid java name and contains not printable characters */
        private static String m3297(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61477));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23736));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15456));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٌٍََِِِّْْٟٕٕٕٖٟٖٕٟٕٚٙٗ٘ٗٞٛٛ٘ٙٗٝٓٙٗ٘  reason: not valid java name and contains not printable characters */
        private static int m3298(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 849655197;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.x0.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class o implements com.like.d {
        o() {
        }

        /* renamed from: ًًٌٌٍََُُُُِِّّْْٟٟٕٟٙٞٙٚٛ٘٘٘ٞٚٗٓٚٔٛٙٝ٘ٝ  reason: not valid java name and contains not printable characters */
        private static String m3299(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 37123));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13921));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47993));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍََََُِّّْْْٕٟٟٖٕٟٟٟٝ٘ٛٙٝٞٔٝ٘ٓ٘٘ٛٗٗٛٓٛ  reason: not valid java name and contains not printable characters */
        private static int m3300(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 702949457;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.like.d
        public void a(LikeButton likeButton) {
            h.this.F0();
        }

        @Override // com.like.d
        public void b(LikeButton likeButton) {
            h.this.F0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class p implements SurfaceHolder.Callback {
        p() {
        }

        /* renamed from: ًًٌٌٌٌٍَُُُُِِِّْٟٕٖٟٕٟٖٜٕٗٞٚٔٚٓٛٓٞٝ٘ٞٞٔ  reason: not valid java name and contains not printable characters */
        private static String m3301(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6083));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31491));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7845));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍَََُُِِّّْْٟٕٟٖٕٖٟٜٙٞٓٝٓٔٚ٘ٚٚٗٞٓٙ٘  reason: not valid java name and contains not printable characters */
        private static int m3302(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1691752033;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (h.this.G0 != null) {
                h.this.G0.setDisplay(surfaceHolder);
                if (h.this.I0) {
                    h.this.G0.start();
                    return;
                }
                return;
            }
            h.this.a(surfaceHolder);
            if (h.this.I0 || h.this.b1) {
                h hVar = h.this;
                hVar.a(hVar.A0());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (h.this.G0 != null && h.this.G0.isPlaying()) {
                h.this.G0.pause();
            }
        }
    }

    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    class q implements CompoundButton.OnCheckedChangeListener {
        q() {
        }

        /* renamed from: ًًٍٍٍٍٍُُُِْٜٖٖٖٕٖٕٟٟٟ٘ٞٗٓٔٚٚ٘ٓٛٞٓٝٚٝٙٞٚ  reason: not valid java name and contains not printable characters */
        private static String m3303(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15598));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19205));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36254));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍٍَََُِِّّْْْٜٖٖٟٕٝ٘ٙٚٓٞٔ٘ٝٛٓٔٓٔٚٝٞ  reason: not valid java name and contains not printable characters */
        private static int m3304(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1729863089;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z && !h.this.Y0) {
                d.e.d.u0.c.b(h.this.J0.f3580d, h.this.J0.f3577a, h.this.J0.f3579c, d.e.b.a.VideoChnMap.get(compoundButton.getText().toString()).intValue());
                for (int i2 = 0; i2 < h.this.X0.size(); i2++) {
                    ((RadioButton) h.this.X0.get(i2)).setChecked(false);
                }
                compoundButton.setChecked(true);
            }
        }
    }

    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    class r implements d.d.a.e {
        r() {
        }

        /* renamed from: ًٍٍٍٍََُُُُِِْْٕٟٟٟٖٖٖٜٛ٘ٝٝٚ٘ٝٙٝ٘ٓٛٔ٘ٙٔٙ  reason: not valid java name and contains not printable characters */
        private static String m3305(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27428));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 10813));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 50265));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٍََََُُِٟٜٖٖٖٖٟٖٝٞٗٓ٘ٓٛٞٞٓٛٝٙٓٞٗٙٗ  reason: not valid java name and contains not printable characters */
        private static int m3306(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1555470783;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.d.a.e
        public void a(File file, String str, int i2) {
            if (str.equals(h.this.J0.e()) && i2 == 100) {
                i.b.a.c.e().c(new d.e.b.f.c0.b(h.this.J0.f3577a, h.this.T0, 0));
            }
        }
    }

    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    class s implements Runnable {
        s() {
        }

        /* renamed from: ًٌٌٌٌٌٌٌٍُِِِّّْْْٟٟٖٕ٘٘ٛٞٛٝٓٞٔٚ٘٘ٓٝ٘ٛٙٗ  reason: not valid java name and contains not printable characters */
        private static int m3307(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1015846042);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٍٍٍَُِّّّْْٖٟٕٟٕٜٕٜٖٟٜٞٛٚ٘ٛٔٝٗٗٚٚٞ  reason: not valid java name and contains not printable characters */
        private static String m3308(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27468));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17563));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43252));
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
            i.b.a.c.e().c(new d.e.b.f.c0.b(h.this.J0.f3577a, h.this.T0, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class u implements Animation.AnimationListener {

        /* compiled from: PlayerFragment.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            /* renamed from: ًًًٌٍٍََُُُّْْٖٜٜٖٕٟٕٚٓٙٓٗٞٓٝ٘ٚٔٓٗٔٝ٘٘ٗٞ  reason: not valid java name and contains not printable characters */
            private static int m3315(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 414701112;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٍََََُِّّّّْْْٖٟٕٟٜٜٟٕٖٛٚٗٙٔٝٛٔ٘ٚ٘ٗٞٛٓ  reason: not valid java name and contains not printable characters */
            private static String m3316(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 56274));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 22378));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 63006));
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
                h.this.N0.setVisibility(8);
            }
        }

        u() {
        }

        /* renamed from: ًًٌٌٌٌٍََُّّّْْٟٟٕٟٖٜٟٜٜٜٛٔٔٚٛٚٗٙٛٓ٘ٚٚٛٗ  reason: not valid java name and contains not printable characters */
        private static int m3313(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 697343944;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍَََِّّْْْٖٕٟٜٖٟٜٖٕ٘ٚ٘ٙٙٓٛٞٓٞٓٔ٘ٚٗ٘ٛ  reason: not valid java name and contains not printable characters */
        private static String m3314(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10732));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23310));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 35241));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            h.this.N0.setImageDrawable(h.this.x().getDrawable(m3313(-1212101684)));
            h.this.N0.postDelayed(new a(), 200L);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class v implements Runnable {

        /* compiled from: PlayerFragment.java */
        /* loaded from: classes.dex */
        class a implements c.o0 {
            a() {
            }

            /* renamed from: ًًًًٌٌٌٍَُُّْٜٕٜٟٜٖٖٞٔٓٓٛٔٙٚٙ٘ٔٞٔٓٝٗٙٔٓٓ  reason: not valid java name and contains not printable characters */
            private static String m3319(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 58277));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 43332));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 60766));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٍٍٍََُُِّّْٟٕٖٟٟٕٖٜٚٔ٘٘ٞٔٓٝٛٛٔٓٞٝٚٔٗٝٚ٘  reason: not valid java name and contains not printable characters */
            private static int m3320(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2017050700;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.e.d.u0.c.o0
            public void a(int i2) {
                h hVar = h.this;
                hVar.a(hVar.J0, i2);
            }
        }

        v() {
        }

        /* renamed from: ًًٍٍَُِِِْْْْٕٖٖٜٜٔٔ٘ٓٝٝٛٓٗٙٞٙٔٔٚٔٝٗٗٙٝٛ  reason: not valid java name and contains not printable characters */
        private static int m3317(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1877456572);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌٌٌٍََُُِِِِّْْْٖٜٟٟٕٛٗٞٙٔٚٚٝٛٞٓٔٔٙٗ  reason: not valid java name and contains not printable characters */
        private static String m3318(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6157));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32384));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36647));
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
            if (h.this.J0 != null) {
                d.e.d.u0.c.a((Activity) h.this.b(), (c.o0) new a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class w implements f.n {
        w() {
        }

        /* renamed from: ًًًًٌٌٌٍٍٍََُُّّّْْٖٖٕٖٓٛ٘ٞٗٙٓٝٗٙٓٙ٘ٗ٘ٔٞ  reason: not valid java name and contains not printable characters */
        private static String m3321(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 19770));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8477));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 41218));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍَََََُُُُِِّّْٕٖٖٕٖٖٖٝٚٙٗٝٗٚٓٔٝٛٗٔٞ  reason: not valid java name and contains not printable characters */
        private static int m3322(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 861511586;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.ui.video.f.n
        public void onCancel() {
            h.this.K0.x0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class x implements a.g {
        x() {
        }

        /* renamed from: ًًٌٍٍٍُُِِّّّْْْْٖٕٖٕٜٟٖٝٔٗٚٙٙٗ٘٘ٞٞ٘ٛٞٚٛ  reason: not valid java name and contains not printable characters */
        private static String m3323(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 44436));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5665));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45965));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٍََُُُُِّّّٕٟٖٟٟٜٕٜٓٛٞٞٙٔٔٞٝٓٝٚٗٝٓ  reason: not valid java name and contains not printable characters */
        private static int m3324(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 703036781;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.ui.video.a.g
        public void a(boolean z) {
            h.this.K0.p(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class y implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f4274a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f4275b;

        y(Dialog dialog, Runnable runnable) {
            this.f4274a = dialog;
            this.f4275b = runnable;
        }

        /* renamed from: ًًٌٌٌََََُُُُُُِّّّّٟٖٜٙٔٙٙٔٞ٘ٓٙٛٔٛ٘ٓ٘ٝٗ  reason: not valid java name and contains not printable characters */
        private static int m3325(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-187174858);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍٍَُُِّْٕٕٖٜٟٜٖٟٖٟٕٞ٘ٛٚٛٞٙٝٔٞٔٞٝٙٙٚ٘  reason: not valid java name and contains not printable characters */
        private static String m3326(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 8573));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57216));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19714));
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
            Dialog dialog = this.f4274a;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.f4275b.run();
        }
    }

    public h() {
        this.g0 = k0.b(m3269(1045316950));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Uri A0() {
        if (this.c1 == null) {
            if (this.R0) {
                String a2 = com.duoduo.ui.video.x.a().a(this.J0.e());
                if (k0.e(a2)) {
                    a2 = this.J0.e();
                }
                this.c1 = Uri.parse(a2);
            } else {
                this.c1 = Uri.parse(this.J0.e());
            }
        }
        return this.c1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0() {
        if (this.i0 && this.H0) {
            this.v0.post(new n());
        }
    }

    private void C0() {
        double b2 = this.J0.b();
        this.x0.setAspect(b2);
        com.duoduo.util.u0.b.a(this.J0.c(), this.x0);
        this.w0.setAspect(b2);
        TextView textView = this.E0;
        textView.setText(m3270("䯋").intern() + this.J0.f3580d);
        if (d.e.b.a.sTempVideoCommentNumSet.contains(Integer.valueOf(this.J0.f3577a))) {
            this.D0.setText(String.valueOf(this.J0.o + 1));
        } else {
            this.D0.setText(String.valueOf(this.J0.o));
        }
        if (d.e.b.a.sTempVideoFavNumSet.contains(Integer.valueOf(this.J0.f3577a))) {
            this.C0.setText(String.valueOf(this.J0.n + 1));
        } else {
            this.C0.setText(String.valueOf(this.J0.n));
        }
        this.M0.setText(String.valueOf(this.J0.l));
        if (!k0.e(this.J0.s)) {
            this.F0.setText(this.J0.s.trim());
        } else {
            this.F0.setText(m3269(1045316957));
        }
        com.duoduo.util.u0.b.c(this.J0.g(), this.y0, m3269(1044988872));
        if (d.e.b.g.q.k().a(this.J0.f3579c)) {
            this.N0.setVisibility(8);
        }
        if (d.e.b.g.e.c().c(this.J0.f3577a)) {
            this.z0.setLiked(true);
        } else {
            this.z0.setLiked(false);
        }
        if (!(this.X0 == null || this.J0.t == 0)) {
            for (int i2 = 0; i2 < this.X0.size(); i2++) {
                RadioButton radioButton = this.X0.get(i2);
                if (this.J0.t == d.e.b.a.VideoChnMap.get(radioButton.getText().toString()).intValue()) {
                    this.Y0 = true;
                    radioButton.setChecked(true);
                } else {
                    radioButton.setChecked(false);
                }
            }
            this.Y0 = false;
        }
    }

    private void D0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.d0 = new com.duoduo.data.model.q(q.b.Category);
            com.duoduo.data.model.q qVar = this.d0;
            q.c cVar = q.c.VideoDetail;
            qVar.f3678b = cVar;
            qVar.f3679c = cVar;
            this.T0 = g2.getInt(m3270("䯻슉鳵ﾖ䯿슏鳩ﾑ").intern());
            this.J0 = (Video) g2.getParcelable(m3270("䯯슇鳲ﾞ").intern());
            this.Z0 = g2.getString(m3270("䯭슔鳩ﾒ䯘슔鳥").intern());
        }
    }

    private void E0() {
        this.w0 = (CustomVideoView) this.v0.findViewById(R.id.surfaceView_fra);
        this.x0 = (CustomCoverView) this.v0.findViewById(R.id.cover_video);
        this.y0 = (ImageView) this.v0.findViewById(R.id.userIcon_video);
        this.z0 = (LikeButton) this.v0.findViewById(R.id.praiseIcon_video);
        this.A0 = (ImageView) this.v0.findViewById(R.id.commentIcon_video);
        this.B0 = (ImageView) this.v0.findViewById(R.id.shareIcon_video);
        if (!d.e.d.u0.c.e()) {
            this.B0.setVisibility(8);
        }
        this.C0 = (TextView) this.v0.findViewById(R.id.praiseNum_video);
        this.D0 = (TextView) this.v0.findViewById(R.id.commentNum_video);
        this.E0 = (TextView) this.v0.findViewById(R.id.userName_video);
        TextPaint paint = this.E0.getPaint();
        if (paint != null) {
            paint.setFakeBoldText(true);
        }
        this.F0 = (TextView) this.v0.findViewById(R.id.introText_video);
        this.M0 = (TextView) this.v0.findViewById(R.id.tv_cnt_play);
        this.N0 = (ImageView) this.v0.findViewById(R.id.iv_follow);
        this.O0 = (ImageView) this.v0.findViewById(R.id.play_icon);
        this.O0.setOnClickListener(this);
        this.y0.setOnClickListener(this);
        this.A0.setOnClickListener(this);
        this.B0.setOnClickListener(this);
        this.N0.setOnClickListener(this);
        this.v0.findViewById(R.id.iv_more).setOnClickListener(this);
        this.v0.findViewById(R.id.userName_video).setOnClickListener(this);
        this.v0.findViewById(R.id.giftIcon_video).setOnClickListener(this);
        this.v0.findViewById(R.id.iv_back).setOnClickListener(this);
        this.z0.setOnLikeListener(new o());
        this.w0.getHolder().addCallback(new p());
        View findViewById = this.v0.findViewById(R.id.ll_video_classify);
        View findViewById2 = this.v0.findViewById(R.id.ll_video_classify2);
        if (d.e.b.g.q.k().g()) {
            this.X0 = new ArrayList();
            findViewById.setVisibility(0);
            findViewById2.setVisibility(0);
            this.X0.add((RadioButton) this.v0.findViewById(R.id.rb_vc_1));
            this.X0.add((RadioButton) this.v0.findViewById(R.id.rb_vc_2));
            this.X0.add((RadioButton) this.v0.findViewById(R.id.rb_vc_3));
            this.X0.add((RadioButton) this.v0.findViewById(R.id.rb_vc_4));
            this.X0.add((RadioButton) this.v0.findViewById(R.id.rb_vc_5));
            this.X0.add((RadioButton) this.v0.findViewById(R.id.rb_vc_6));
            this.X0.add((RadioButton) this.v0.findViewById(R.id.rb_vc_7));
            this.X0.add((RadioButton) this.v0.findViewById(R.id.rb_vc_8));
            for (int i2 = 0; i2 < this.X0.size(); i2++) {
                this.X0.get(i2).setOnCheckedChangeListener(this.j1);
            }
            return;
        }
        findViewById.setVisibility(8);
        findViewById2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0() {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new g());
    }

    private void G0() {
        if (this.K0 == null) {
            this.K0 = new com.duoduo.ui.video.a();
        }
        if (this.W0 == null) {
            this.W0 = new com.duoduo.ui.video.f();
            this.W0.a(new w());
            this.W0.a(new x());
            Bundle bundle = new Bundle();
            bundle.putInt(m3270("䯂슒鳣ﾒ䯂슂").intern(), this.J0.f3577a);
            bundle.putInt(m3270("䯟슉鳓ﾖ䯯").intern(), this.J0.f3579c);
            this.W0.m(bundle);
        }
        this.K0.a(h(), m3270("䯦슡鳯ﾙ䯿슠鳴ﾞ䯬슋鳣ﾑ䯿").intern(), this.W0);
    }

    private void H0() {
        a(new v());
    }

    private void I0() {
        if (!m3270("䯞슕鳣ﾍ䯏슃鳲ﾞ䯢슊").intern().equals(this.Z0) && this.J0.f3579c != 0) {
            K0();
            com.duoduo.data.model.v vVar = new com.duoduo.data.model.v();
            Video video = this.J0;
            vVar.f3717a = video.f3579c;
            vVar.f3720d = video.f3580d;
            d.e.d.o.a(b(), vVar, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0() {
        RotateAnimation rotateAnimation = new RotateAnimation(CropImageView.DEFAULT_ASPECT_RATIO, 180.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(400L);
        rotateAnimation.setAnimationListener(new u());
        this.N0.startAnimation(rotateAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0() {
        MediaPlayer mediaPlayer = this.G0;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            this.G0.pause();
            this.P0 = true;
            this.O0.setVisibility(0);
        }
    }

    private void L0() {
        Video video;
        if (!this.Q0 && (video = this.J0) != null && video.q != null) {
            if (this.R0) {
                this.Q0 = true;
                d.e.b.j.b.a().a(this.J0, m3270("䯆슶鲲").intern(), this.T0);
                return;
            }
            this.V0 = Uri.parse(video.e());
            if (this.G0 != null) {
                a(this.V0);
            }
        }
    }

    private void M0() {
        if (this.K0 == null) {
            this.K0 = new com.duoduo.ui.video.a();
        }
        if (this.L0 == null) {
            this.L0 = new com.duoduo.ui.video.b();
            this.L0.a(new b());
            this.L0.a(new c());
            this.L0.a(new d());
            this.L0.a(new e());
            Bundle bundle = new Bundle();
            bundle.putInt(m3270("䯟슟鳶ﾚ").intern(), 2);
            bundle.putInt(m3270("䯂슂").intern(), this.J0.f3577a);
            bundle.putInt(m3270("䯞슕鳣ﾍ䯂슂").intern(), this.J0.f3579c);
            bundle.putInt(m3270("䯈슉鳳ﾑ䯿").intern(), this.J0.o);
            this.L0.m(bundle);
        }
        this.K0.a(h(), "", this.L0);
    }

    static /* synthetic */ int p(h hVar) {
        int i2 = hVar.S0;
        hVar.S0 = i2 + 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0() {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new f());
    }

    /* renamed from: ًًٌٌٍٍََِّْْٜٕٟٜٕٖٕٖٖٕٜٓ٘ٝٚٚٛٙٝٔٓٚٛٞ٘ٚٚ٘  reason: not valid java name and contains not printable characters */
    private static int m3269(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1362269249;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍٍََُُِِِّْْْٖٟٟٖٟٕٟٕٕٕٓٔٛٔٗٓٙٝٞ٘ٔٙٙٛ  reason: not valid java name and contains not printable characters */
    private static String m3270(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19339));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49894));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40070));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void c0() {
        h.super.c0();
        this.H0 = false;
        i.b.a.c.e().g(this);
        if (!(this.a1 == null || this.J0 == null)) {
            com.duoduo.ui.video.x.a().b(this.a1, this.J0.e());
        }
        MediaPlayer mediaPlayer = this.G0;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.G0 = null;
        }
    }

    public void f0() {
        MediaPlayer mediaPlayer;
        h.super.f0();
        if (this.I0 && !this.H0 && !this.i1 && this.G0 != null) {
            a(A0());
        } else if (this.I0 && (mediaPlayer = this.G0) != null && !mediaPlayer.isPlaying() && this.H0) {
            this.G0.start();
            this.O0.setVisibility(8);
        }
        o0.c(m3270("䯝슏鳢ﾚ䯤슢鳣ﾋ䯪슏鳪ﾹ䯹슇鳡ﾒ䯮슈鳲").intern());
    }

    public void h0() {
        h.super.h0();
        MediaPlayer mediaPlayer = this.G0;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            this.G0.pause();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.commentIcon_video /* 2131296496 */:
                M0();
                return;
            case R.id.giftIcon_video /* 2131296607 */:
                G0();
                return;
            case R.id.iv_back /* 2131296694 */:
                d.e.d.o.b(b());
                return;
            case R.id.iv_follow /* 2131296711 */:
                a(this.J0);
                return;
            case R.id.iv_more /* 2131296720 */:
                H0();
                return;
            case R.id.play_icon /* 2131296998 */:
                MediaPlayer mediaPlayer = this.G0;
                if (mediaPlayer != null && this.P0) {
                    mediaPlayer.start();
                    this.P0 = false;
                    this.O0.setVisibility(8);
                    return;
                }
                return;
            case R.id.shareIcon_video /* 2131297102 */:
                FragmentActivity b2 = b();
                Video video = this.J0;
                d.e.d.u0.c.a((Activity) b2, video, video.s);
                return;
            case R.id.userIcon_video /* 2131297528 */:
            case R.id.userName_video /* 2131297530 */:
                I0();
                return;
            default:
                return;
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventCacheSuccess(d.e.b.f.c0.b bVar) {
        int i2 = this.T0;
        int i3 = bVar.f7834a;
        int i4 = i3 + 1;
        String intern = m3270("䮶싛鲻ￂ䮵").intern();
        if (i2 == i4 && i3 == d.e.b.a.PlayingVideoPosition) {
            com.duoduo.util.v0.a.b(intern, m3270("䯤슈鳃ﾉ䯮슈鳲ﾼ䯪슅鳮ﾚ䯘슓鳥ﾜ䯮슕鳵ￅ").intern() + this.T0);
            this.b1 = true;
            if (this.G0 != null && !this.H0) {
                a(A0());
            }
        } else if (this.T0 == bVar.f7834a + 1 && bVar.f7836c == 1) {
            com.duoduo.util.v0.a.b(intern, m3270("䯤슈鳃ﾉ䯮슈鳲ﾼ䯪슅鳮ﾚ䯘슓鳥ﾜ䯮슕鳵ￔ䯻슔鳣ﾾ䯏시").intern() + this.T0);
            this.b1 = true;
            if (this.G0 != null && !this.H0) {
                a(A0());
            }
        }
    }

    @Override // d.e.d.h1.c
    public void l(boolean z) {
        MediaPlayer mediaPlayer;
        super.l(z);
        this.I0 = z;
        if (this.I0) {
            this.b1 = true;
            if (!this.H0 && this.G0 != null) {
                a(A0());
            } else if (this.H0 && (mediaPlayer = this.G0) != null && !mediaPlayer.isPlaying()) {
                this.G0.start();
                this.O0.setVisibility(8);
            }
            if (this.J0 != null && com.duoduo.ui.video.x.a().b(this.J0.e())) {
                this.v0.postDelayed(new s(), 500L);
                return;
            }
            return;
        }
        MediaPlayer mediaPlayer2 = this.G0;
        if (mediaPlayer2 != null) {
            mediaPlayer2.pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Video video) {
        d.e.b.g.k a2 = d.e.b.g.k.a();
        String str = "" + video.f3577a;
        String intern = m3270("䯝승鳖ﾓ䯪슟").intern();
        if (!a2.e(intern, str)) {
            int i2 = video.f3577a;
            String intern2 = m3270("䯝슏鳢ﾚ䯤슢鳣ﾋ䯪슏鳪").intern();
            p0.a(m3270("䯸슐鳙ﾏ䯧슇鳿").intern(), i2, intern2, intern2, intern2);
            d.e.b.g.k.a().d(intern, "" + video.f3577a);
        }
    }

    public void c(@h0 Bundle bundle) {
        h.super.c(bundle);
        D0();
        com.duoduo.data.model.q qVar = this.d0;
        String intern = m3270("䯝슏鳢ﾚ䯤슢鳣ﾋ䯪슏鳪").intern();
        if (qVar != null) {
            o0.d(intern, qVar.b());
        } else {
            o0.d(intern, m3270("䯞슈鳭ﾑ䯤슑鳨ﾬ䯹슅").intern());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class t implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Video f4265a;

        /* compiled from: PlayerFragment.java */
        /* loaded from: classes.dex */
        class a implements c.n0 {
            a() {
            }

            /* renamed from: ًٌٌٍٍٍٍَُُِّْْْْٕٖٕٕٜٟٖٟٛٚٞٔٗٛٛٞٞٓٓٞٔٔٗٞ  reason: not valid java name and contains not printable characters */
            private static int m3311(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-416258819);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٍٍََََُُُُّّّْٖٜٟٟٕٟٜٕٞٙٝٓٝٛٛٚٝ٘ٝٔٞٓ  reason: not valid java name and contains not printable characters */
            private static String m3312(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 51241));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 34148));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 46944));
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
                h.this.J0();
            }
        }

        t(Video video) {
            this.f4265a = video;
        }

        /* renamed from: ٌٌٍٍٍَُُُِّّْْْْٜٟٕٖٟٟٖٖٕٗٓٓٓٓٙٓٗٛٚٞٔٛ٘ٚ  reason: not valid java name and contains not printable characters */
        private static String m3309(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 8888));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57599));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33387));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍٍَََُُِِِّّّّْٖٜٟٟٟٟٟٛٙٝ٘ٓٚٞٓٔٚٙٓٞٝٞ  reason: not valid java name and contains not printable characters */
        private static int m3310(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1532954329;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.b.g.q.g
        public void a() {
            com.duoduo.data.model.v vVar = new com.duoduo.data.model.v();
            Video video = this.f4265a;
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

    public static h a(int i2, Video video, String str) {
        h hVar = new h();
        Bundle bundle = new Bundle();
        bundle.putInt(m3270("䯻슉鳵ﾖ䯿슏鳩ﾑ").intern(), i2);
        bundle.putParcelable(m3270("䯯슇鳲ﾞ").intern(), video);
        bundle.putString(m3270("䯭슔鳩ﾒ䯘슔鳥").intern(), str);
        hVar.m(bundle);
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerFragment.java */
    /* loaded from: classes.dex */
    public class g implements q.g {
        g() {
        }

        /* renamed from: ًٌٍٍََََُُِِِْْْٖٕٕٟٛ٘ٞٞٓٝٓٓٝٙ٘ٙٚٛ٘٘٘ٛٓٛ  reason: not valid java name and contains not printable characters */
        private static int m3283(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1342002557;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٍٍٍَََُُِِّّٟٟٜٕٜٟٜٞٞٚٗٝٓٞٞٗٝٚٛٛٞٝٝٛٚ٘  reason: not valid java name and contains not printable characters */
        private static String m3284(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3996));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36539));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 52315));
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
            if (!d.e.b.g.e.c().c(h.this.J0.f3577a)) {
                d.e.d.u0.c.a(h.this.J0, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((d.e.d.h1.c) h.this).d0.f3678b, "" + ((d.e.d.h1.c) h.this).d0.f3679c);
                d.e.b.a.sTempVideoFavNumSet.add(Integer.valueOf(h.this.J0.f3577a));
                h.this.C0.setText(String.valueOf(Integer.valueOf(h.this.C0.getText().toString()).intValue() + 1));
                return;
            }
            d.e.d.u0.c.a(h.this.J0);
            d.e.b.a.sTempVideoFavNumSet.remove(Integer.valueOf(h.this.J0.f3577a));
            int intValue = Integer.valueOf(h.this.C0.getText().toString()).intValue();
            if (intValue > 0) {
                intValue--;
            }
            h.this.C0.setText(String.valueOf(intValue));
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            if (h.this.z0.a()) {
                h.this.z0.setLiked(false);
            } else {
                h.this.z0.setLiked(true);
            }
        }
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        i.b.a.c.e().e(this);
        this.v0 = (PraiseFrameLayout) layoutInflater.inflate(m3269(1045250345), viewGroup, false);
        this.v0.setQuicklyClickListener(new k());
        E0();
        C0();
        boolean z = true;
        if (d.e.b.g.f.b().a(m3270("䯘슰鳯ﾛ䯮슉").intern(), m3270("䯞슕鳣ﾯ䯹슉鳾ﾆ").intern(), 1) != 1) {
            z = false;
        }
        this.R0 = z;
        if (this.R0) {
            this.a1 = new r();
            com.duoduo.ui.video.x.a().a(this.a1, this.J0.e());
        }
        return this.v0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SurfaceHolder surfaceHolder) {
        this.G0 = new MediaPlayer();
        this.G0.setDisplay(surfaceHolder);
        this.G0.setAudioStreamType(3);
        this.G0.setOnCompletionListener(this.d1);
        this.G0.setOnPreparedListener(this.e1);
        this.G0.setOnErrorListener(this.g1);
        this.G0.setOnVideoSizeChangedListener(this.f1);
        this.G0.setOnInfoListener(this.h1);
    }

    private void a(Video video) {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new t(video));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    private void a(Runnable runnable) {
        View inflate = LayoutInflater.from(App.d()).inflate(m3269(1045250412), (ViewGroup) null, false);
        inflate.findViewById(R.id.tv_action_more_2).setVisibility(8);
        com.duoduo.ui.widgets.g a2 = new g.a(b()).a(inflate).a();
        TextView textView = (TextView) inflate.findViewById(R.id.tv_action_more_0);
        textView.setVisibility(0);
        textView.setText(com.duoduo.util.g.CONTEXT_MENU_REPORT_COMMENT);
        textView.setOnClickListener(new y(a2, runnable));
        a2.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Video video, int i2) {
        d.e.d.u0.c.a((Activity) b(), video.f3577a, m3270("䯝슏鳢ﾚ䯤").intern(), i2, video.f3579c, (View) null, (c.n0) new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Uri uri) {
        if (!this.i1 && !this.H0) {
            this.i1 = true;
            try {
                this.G0.setDataSource(b(), uri);
                this.G0.prepareAsync();
            } catch (IOException e2) {
                this.i1 = false;
                e2.printStackTrace();
            } catch (IllegalStateException e3) {
                this.i1 = false;
                e3.printStackTrace();
            }
        }
    }
}
