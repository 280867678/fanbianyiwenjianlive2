package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.core.aa;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.video.b.d;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.b;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.video.renderview.b;
import com.bytedance.sdk.openadsdk.core.widget.e;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: NativeVideoController.java */
/* loaded from: classes.dex */
public class f implements c, d, ai.a {
    private WeakReference<c.AbstractC0066c> C;
    private WeakReference<a> D;
    private int E;
    private int F;
    private long R;
    private int T;

    /* renamed from: b  reason: collision with root package name */
    private h f2501b;

    /* renamed from: c  reason: collision with root package name */
    private final WeakReference<ViewGroup> f2502c;

    /* renamed from: g  reason: collision with root package name */
    private d f2506g;

    /* renamed from: h  reason: collision with root package name */
    private c.a f2507h;

    /* renamed from: k  reason: collision with root package name */
    private long f2510k;
    private List<Runnable> l;
    private boolean m;
    private final WeakReference<Context> n;
    private final boolean o;
    private final k r;
    private String u;
    private WeakReference<e> v;

    /* renamed from: d  reason: collision with root package name */
    private final ai f2503d = new ai(this);

    /* renamed from: e  reason: collision with root package name */
    private long f2504e = 0;

    /* renamed from: f  reason: collision with root package name */
    private long f2505f = 0;

    /* renamed from: i  reason: collision with root package name */
    private long f2508i = 0;

    /* renamed from: j  reason: collision with root package name */
    private long f2509j = 0;
    private boolean p = false;
    private boolean q = false;
    private boolean s = true;
    private boolean t = false;
    private long w = 0;
    private boolean x = false;
    private boolean y = false;
    private boolean z = false;
    private boolean A = false;
    private boolean B = true;
    private int G = 0;
    private boolean H = false;
    private boolean I = true;
    private final Runnable J = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.2
        /* renamed from: ًٌٌٍَُُِْْْْٖٜٟٖٕٟٜٜٟٕٟٕٗٗٚ٘ٝٔٙٞٙٔٓٔٗ٘ٔٓ  reason: not valid java name and contains not printable characters */
        private static int m1635(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 294562243;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٍُُِِِّّّْٟٟٜٕٖٟٜٜٟٗٞٔٝٗٗٚٛٙٗ٘ٓٛ٘ٝٔٚٚٚ  reason: not valid java name and contains not printable characters */
        private static String m1636(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 22899));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17824));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59382));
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
            if (f.this.f2506g != null) {
                f.this.f2506g.e();
            }
        }
    };
    private final Runnable K = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.3
        /* renamed from: ٌٌٍَُِِِّْْْْٖٕٕٟٜٕٖٕٟٕٟٞٗٙٙٝ٘ٞ٘ٗٔٙٔٝٔٛٚ  reason: not valid java name and contains not printable characters */
        private static String m1637(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 37089));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 65154));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 54751));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌََُُِِّّّّْٜٖٖٜٜٜٕٕٝٙٗٝٚٝٗٛٛٚٞٙٚٙٚٞٝ٘  reason: not valid java name and contains not printable characters */
        private static int m1638(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1195230528);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.this.f2507h != null) {
                f.this.f2507h.a();
            }
        }
    };
    private final Runnable L = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.4
        /* renamed from: ًٌٌٍٍٍََُِِِّْٖٟٖٖٕٟٛٗٛٝٔٚٔٝٓٞٝٗٗٛٔٓٝٚٚٗ  reason: not valid java name and contains not printable characters */
        private static String m1639(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20095));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 61420));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8861));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌَُُُّّٕٕٖٖٟٜٜ٘٘ٝٝٛٛٞٔ٘ٛ٘ٞٗٗٛ٘ٙٙٞٝ٘ٗٔٝ  reason: not valid java name and contains not printable characters */
        private static int m1640(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1806570038;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.this.f2506g != null) {
                if (f.this.f2510k <= 0) {
                    f.this.f2506g.e();
                }
                f.this.f2506g.f();
            }
            f.this.f2503d.postDelayed(this, 200L);
        }
    };
    private int M = 0;
    private long N = 0;

    /* renamed from: a  reason: collision with root package name */
    Runnable f2500a = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.5
        /* renamed from: ًٍٍٍٍََِْْٕٟٖٟٕٖٟٟٜٖٕٖٙٛٛ٘ٚٔٔٞٓٝٚ٘ٓٞٞٛٓٔ  reason: not valid java name and contains not printable characters */
        private static int m1641(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1395156961);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍََُُِّّّْْْْْٖٖٖٕٟٟٙٛٗٙٔٝٝٝٞ٘ٛٚٞٓٞٔ  reason: not valid java name and contains not printable characters */
        private static String m1642(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23864));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33311));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55582));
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
            if (f.this.f2501b != null) {
                f.this.f2501b.a(f.this.r, f.this.n, false);
                f.this.f2501b.w();
                f.this.d(true);
                s.e(m1642("嵶艾\ud96aﾖ嵎艺\ud948ﾖ嵜艺\ud971ﾼ嵗艱\ud96aﾍ嵗艳\ud972ﾚ嵊").intern(), m1642("ೂᜆ贐ꎪ␂ﳌ뺂枊洹눞\ue91f쿾洹눞\ue91fﾌ嵐艰\ud969ﾾ嵜艜\ud97fﾍ嵜").intern());
            }
        }
    };
    private long O = 0;
    private long P = 0;
    private boolean Q = false;
    private final BroadcastReceiver S = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.6
        /* renamed from: ًًٌٌٍَََُُُُِِّّّْْٕٕٜٟٜٖٟٖٗ٘٘ٚٔٚٔٛٗٔٓٙٝ  reason: not valid java name and contains not printable characters */
        private static String m1643(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23742));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32286));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25724));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍٍٍٍٍََُُِّْٜٕٕٜٖٖٟٖٟٖٜٖٟٖٝٚٛٞٝ٘ٛٙ٘  reason: not valid java name and contains not printable characters */
        private static int m1644(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1851703208);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (m1643("峟繰搘ﾍ峑繷搘\uffd1峗繰搈ﾚ峐繪摒ﾞ峝繪搕ﾐ峐縰搯ﾼ峬繛搹ﾱ峡繑携ﾹ").intern().equals(action)) {
                f.this.h();
            } else if (m1643("峟繰搘ﾍ峑繷搘\uffd1峐繻搈\uffd1峝繱搒ﾑ岐繝搳ﾱ峰繛搿ﾫ峷繈搵ﾫ峧繁搿ﾷ峿繐搻ﾺ").intern().equals(action)) {
                f.this.d(context);
            }
        }
    };
    private boolean U = false;

    /* compiled from: NativeVideoController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.f$7  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass7 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2517a = new int[e.a.values().length];

        static {
            try {
                f2517a[e.a.f2817a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2517a[e.a.f2818b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2517a[e.a.f2819c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }

        /* renamed from: ًٌٌٌٍٍُُُِِِِّّّْْْٜٟٟٖٕٓٙٝ٘٘ٗٗٙٞٞٗٙٔٞٙٙ  reason: not valid java name and contains not printable characters */
        private static String m1645(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25224));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 39917));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58038));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌََََََُُِِّّّّٖٕٕٜٖٕٝٝٓٗٚٞٓٓٙٛٔٚٞٝٝٗٚٔٙ  reason: not valid java name and contains not printable characters */
        private static int m1646(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2105944492);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: NativeVideoController.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًٌٌٌٍََُِّّّٖٖٖٜٟٜٕٖٟٜٗٔٙٗٗٛٗٝ٘ٙٔٝٙٞٚٛٗ  reason: not valid java name and contains not printable characters */
        private static int m1647(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2076027294);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٍَُِِّّّّّٖٕٕٕٜٟٟٗٝٞٞٛ٘ٞٚٔٛٛ٘٘ٝٛٚ٘ٗٚٗٛٓٞ  reason: not valid java name and contains not printable characters */
        private static String m1648(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17925));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ '\t'));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9343));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(int i2);

        void e();
    }

    public f(Context context, ViewGroup viewGroup, k kVar, String str, boolean z) {
        boolean z2 = false;
        this.u = m1631("錉\ufe6d叫ﾚ錈﹥叭ﾠ錍﹤").intern();
        this.E = 0;
        this.F = 0;
        this.T = 1;
        this.T = u.c(context);
        b(z);
        this.u = str;
        try {
            this.E = viewGroup.getWidth();
            this.F = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        this.f2502c = new WeakReference<>(viewGroup);
        this.n = new WeakReference<>(context);
        this.r = kVar;
        b(context);
        this.o = Build.VERSION.SDK_INT >= 17 ? true : z2;
    }

    private boolean A() {
        WeakReference<Context> weakReference = this.n;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    private void B() {
        List<Runnable> list = this.l;
        if (list != null && !list.isEmpty()) {
            Iterator it = new ArrayList(this.l).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            this.l.clear();
        }
    }

    private void C() {
        d dVar = this.f2506g;
        if (dVar != null) {
            dVar.a(false, this.f2508i, !this.t);
            y();
        }
        if (this.p) {
            com.bytedance.sdk.openadsdk.c.d.a(this.n.get(), this.r, this.u, m1631("錊﹥召ﾛ錳﹣另ﾑ錘﹩叧ﾊ錉").intern(), o(), q(), c());
        }
    }

    private void D() {
        this.P = SystemClock.elapsedRealtime() - this.O;
        if (!this.p) {
            Map<String, Object> a2 = af.a(this.P, this.r, t());
            if (this.B) {
                com.bytedance.sdk.openadsdk.c.d.j(this.n.get(), this.r, this.u, m1631("錊﹥召ﾛ錳﹡叼ﾋ錃﹟叹ﾓ錍ﹹ").intern(), a2);
            } else if (this.f2508i <= 0) {
                com.bytedance.sdk.openadsdk.c.d.j(this.n.get(), this.r, this.u, m1631("錊﹥召ﾛ錳ﹰ句ﾞ錕").intern(), a2);
            }
            this.p = true;
        }
    }

    private void E() {
        if (this.f2502c.get() != null && !aa.a(this.f2502c.get(), 20, 0)) {
            s.e(m1631("錢﹡叽ﾖ錚﹥叟ﾖ錈﹥另ﾼ錃\ufe6e叽ﾍ錃\ufe6c句ﾚ錞").intern(), m1631("錃\ufe6e叚ﾋ錍ﹴ召ﾺ錞ﹲ另ﾍ鍌꿺욐꯱켹蜺ⵚ顣ଙ츁授쿾ꍭ츁授쿾").intern());
            this.f2501b.a(this.r, this.n, false);
            d(true);
            l();
        }
    }

    private void F() {
        String intern = m1631("錢﹡叽ﾖ錚﹥叟ﾖ錈﹥另ﾼ錃\ufe6e叽ﾍ錃\ufe6c句ﾚ錞").intern();
        s.b(intern, m1631("錎﹥可ﾐ錞﹥厩ﾞ錙ﹳ召ﾨ錄﹥叧ﾶ錂ﹶ叠ﾌ錅﹢句ﾚꍭ츁授쿾ꍭ츁授").intern());
        if (this.f2502c.get() != null && !aa.a(this.f2502c.get(), 20, 0)) {
            s.b(intern, m1631("錅\ufe6e厩ﾏ錍\ufe75叺ﾚ錻﹨召ﾑ錥\ufe6e叿ﾖ錟﹩叫ﾓ錉츁授쿾ꍭ츁授쿾").intern());
            d();
        }
    }

    private void G() {
        String intern = m1631("錯﹨叨ﾑ錋﹥叟ﾖ錈﹥另ﾬ錅ﹺ召").intern();
        s.b(intern, m1631("錷ﹳ叽ﾚ錜\ufe2d厹ﾢ鍌︠叝ﾾ錫︠叠ﾌ鍌\ufe27及ﾗ錍\ufe6e叮ﾚ錺﹩叭ﾚ錃\ufe53叠ﾅ錉\ufe27厩\uffd1鍂\ufe2e厧\uffd1鍂\ufe2e厩ﾌ錘﹡叻ﾋ鍌︠只ﾗ錍\ufe6e叮ﾚ錺﹩叭ﾚ錃\ufe53叠ﾅ錉︠厷\uffc1鍒︾厷\uffc1鍒︾厷\uffc1鍒︾厷\uffc1鍒︾厷\uffc1鍒︾厷\uffc1鍒").intern());
        try {
            Context context = null;
            RelativeLayout.LayoutParams layoutParams = null;
            boolean z = false;
            if (!(this.n == null || this.n.get() == null || H() == null || this.f2506g == null || this.f2506g.a() == null)) {
                boolean z2 = this.n.get().getResources().getConfiguration().orientation == 1;
                s.b(intern, m1631("錷ﹳ叽ﾚ錜\ufe2d去ﾢ鍌︾厷\uffc1鍒︾厩ﾖ錟﹖召ﾜ錘﹩只ﾞ錀︽").intern() + z2);
                float b2 = (float) ag.b(this.n.get());
                StringBuilder sb = new StringBuilder();
                sb.append(m1631("錷ﹳ叽ﾚ錜\ufe2d厺ﾢ鍌︾厷\uffc1鍒︾厩ﾌ錏ﹲ召ﾚ錂﹗叠ﾛ錘﹨厴").intern());
                sb.append(b2);
                sb.append(m1631("鍀ﹳ只ﾍ錉﹥叧ﾷ錉﹩叮ﾗ錘︽").intern());
                sb.append(ag.c(this.n.get()));
                s.b(intern, sb.toString());
                MediaPlayer a2 = this.f2506g.a();
                float videoWidth = a2.getVideoWidth();
                float videoHeight = a2.getVideoHeight();
                s.b(intern, m1631("錷ﹳ叽ﾚ錜\ufe2d厽ﾢ鍌﹇召ﾋ鍌ﹴ叡ﾚ鍌ﹶ叠ﾛ錉\ufe6f叞ﾖ錈ﹴ叡\uffdf錍\ufe6e叭\uffdf錚﹩叭ﾚ錃﹈召ﾖ錋﹨叽\uffdf錊ﹲ另ﾒ鍌\ufe6d召ﾛ錅﹡叙ﾓ錍ﹹ召ﾍ鍌\ufe2c厩ﾉ錅﹤召ﾐ錤﹥叠ﾘ錄ﹴ厴").intern() + videoHeight + m1631("鍀ﹶ叠ﾛ錉\ufe6f叞ﾖ錈ﹴ叡ￂ").intern() + videoWidth);
                String intern2 = m1631("鍒︾厥\uffdf錅﹦厩ﾉ錍\ufe6c叼ﾚ鍌﹩叺\uffdf錊﹡句ﾌ錉︺厩ﾜ錃\ufe6e叽ﾖ錂\ufe75召\uffdf錘\ufe6f厩ﾏ錉ﹲ可ﾐ錞\ufe6d厩\uffd1鍂\ufe2e厧").intern();
                if (videoWidth >= videoHeight) {
                    float f2 = CropImageView.DEFAULT_ASPECT_RATIO;
                    if (videoHeight > CropImageView.DEFAULT_ASPECT_RATIO && videoWidth > CropImageView.DEFAULT_ASPECT_RATIO) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m1631("錷ﹳ叽ﾚ錜\ufe2d厼ﾢ鍌︾厷\uffdf鍌ﹶ叠ﾛ錉\ufe6f叞ﾖ錈ﹴ叡\uffdf鍐︠叿ﾖ錈﹥另ﾷ錉﹩叮ﾗ錘︠厤\uffc1錚﹡句ﾊ錉︺厷\uffc1").intern());
                        if (videoWidth < videoHeight) {
                            z = true;
                        }
                        sb2.append(z);
                        sb2.append(intern2);
                        s.b(intern, sb2.toString());
                        if (z2) {
                            f2 = (videoHeight * b2) / videoWidth;
                        }
                        s.b(intern, m1631("錷ﹳ叽ﾚ錜\ufe2d县ﾢ鍌︾厷\uffc1鍒︾厩ﾉ錤﹥叠ﾘ錄ﹴ厩ￂ鍌\ufe28叿ﾖ錈﹥另ﾷ錉﹩叮ﾗ錘︠厣\uffdf錟﹣叻ﾚ錉\ufe6e叞ﾖ錈ﹴ叡ￖ鍌\ufe2f厩ﾉ錅﹤召ﾐ錻﹩叭ﾋ錄︠厤ￒ鍒︠只ﾞ錀﹣叼ﾓ錍ﹴ召\uffdf錘﹨召\uffdf錍﹤叨ﾏ錘﹩叿ﾚ鍌﹨召ﾖ錋﹨叽\uffdf鍀︠叿ﾷ錉﹩叮ﾗ錘︽").intern() + f2);
                        if (!Float.valueOf(f2).isNaN()) {
                            s.b(intern, m1631("錷ﹳ叽ﾚ錜\ufe2d厾ﾢ鍌︠厷\uffc1鍒︾厷\uffdf錚﹈召ﾖ錋﹨叽\uffdf錏﹨召ﾜ錇︠叹ﾞ錟ﹳ厩\uffde").intern());
                            if (z2) {
                                layoutParams = new RelativeLayout.LayoutParams((int) b2, (int) f2);
                                layoutParams.addRule(13);
                            }
                            if (layoutParams != null) {
                                s.b(intern, m1631("錷ﹳ叽ﾚ錜\ufe2d厱ﾢ鍌︾厷\uffc1鍒︾厩ﾜ錞﹥叨ﾋ錉︠叅ﾞ錕\ufe6f叼ﾋ錼﹡叻ﾞ錁ﹳ厩ﾙ錅\ufe6e叠ﾌ錄︠厨\uffdf鍒︾厩ﾌ錏ﹲ召ﾚ錂﹗叠ﾛ錘﹨厩ￂ鍌").intern() + b2 + m1631("池ﹶ叁ﾚ錅\ufe67叡ﾋ鍌︽").intern() + f2);
                                if (H() instanceof TextureView) {
                                    ((TextureView) H()).setLayoutParams(layoutParams);
                                    s.b(intern, m1631("錷ﹳ叽ﾚ錜\ufe2d厰ﾢ鍌︾厷\uffc1鍒︾厩ﾌ錉ﹴ叅ﾞ錕\ufe6f叼ﾋ錼﹡叻ﾞ錁ﹳ厩ﾋ錃︠叝ﾚ錔ﹴ叼ﾍ錉﹖叠ﾚ錛︠只ﾐ錁ﹰ句ﾚ錘﹥厩\uffde鍌︾厷\uffc1鍒︾厷\uffc1").intern());
                                } else if (H() instanceof SurfaceView) {
                                    ((SurfaceView) H()).setLayoutParams(layoutParams);
                                    s.b(intern, m1631("錷ﹳ叽ﾚ錜\ufe2d厰ﾢ鍌︾厷\uffc1鍒︾厩ﾌ錉ﹴ叅ﾞ錕\ufe6f叼ﾋ錼﹡叻ﾞ錁ﹳ厩ﾋ錃︠叚ﾊ錞﹦叨ﾜ錉﹖叠ﾚ錛︠只ﾐ錁ﹰ句ﾚ錘﹥厩\uffde鍒︾厷\uffc1鍒︾厷").intern());
                                }
                                s.b(intern, m1631("錷ﹳ叽ﾚ錜\ufe2d厸ￏ錱︠召ﾑ錈︠厳\uffdf錏﹨叨ﾑ錋﹥叟ﾖ錈﹥另ﾬ錅ﹺ召\uffdf錄﹡叺\uffdf錏\ufe6f古ﾏ錀﹥叽ﾚ鍌︡厩\uffc1鍒︾厷\uffc1鍒︾厷\uffc1鍒︾厷\uffc1鍒︾厷\uffc1鍒︾厷\uffc1鍒︾厷\uffc1鍒︾厷\uffc1鍌").intern());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(m1631("錷ﹳ叽ﾚ錜\ufe2d厼ﾢ鍌︾厷\uffdf鍄ﹶ叠ﾛ錉\ufe6f叞ﾖ錈ﹴ叡\uffdf鍐︠叿ﾖ錈﹥另ﾷ錉﹩叮ﾗ錘︠叵ﾃ鍌ﹶ叠ﾛ錉\ufe6f叁ﾚ錅\ufe67叡ﾋ鍌︼厴\uffdf鍜︠叵ﾃ鍌ﹶ叠ﾛ錉\ufe6f叞ﾖ錈ﹴ叡\uffdf鍐︽厩ￏ鍅︠厤\uffc1錚﹡句ﾊ錉︺厷\uffc1").intern());
                if (videoWidth < videoHeight) {
                    z = true;
                }
                sb3.append(z);
                sb3.append(intern2);
                s.b(intern, sb3.toString());
                return;
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append(m1631("錷ﹳ叽ﾚ錜\ufe2d厸ﾢ鍌︾厷\uffc1鍒︾厩ﾒ錯\ufe6f叧ﾋ錉ﹸ叽ﾭ錉﹦厴").intern());
            sb4.append(this.n);
            sb4.append(m1631("鍀\ufe6d及ﾐ錂ﹴ召ﾇ錘﹒召ﾙ鍂\ufe67召ﾋ鍄\ufe29厴").intern());
            if (this.n != null) {
                context = this.n.get();
            }
            sb4.append(context);
            sb4.append(m1631("鍀\ufe67召ﾋ錥﹒召ﾑ錈﹥叻ﾩ錅﹥叾ￗ鍅︠厴").intern());
            sb4.append(H());
            s.b(intern, sb4.toString());
            StringBuilder sb5 = new StringBuilder();
            sb5.append(m1631("錷ﹳ叽ﾚ錜\ufe2d厸ﾢ鍌︾厷\uffc1鍒︾厩ﾒ錡﹥叭ﾖ錍﹐句ﾞ錕﹥叻ﾯ錞\ufe6f叱ﾆ鍌︽厴\uffdf錂\ufe75句ﾓ鍖").intern());
            sb5.append(this.f2506g == null);
            sb5.append(m1631("鍀\ufe6d叄ﾚ錈﹩叨ﾯ錀﹡台ﾚ錞﹐叻ﾐ錔ﹹ厧ﾘ錉ﹴ叄ﾚ錈﹩叨ﾯ錀﹡台ﾚ錞\ufe28厠\uffdf鍑︽厩ﾑ錙\ufe6c句ￅ").intern());
            if (this.f2506g != null && this.f2506g.a() == null) {
                z = true;
            }
            sb5.append(z);
            s.b(intern, sb5.toString());
        } catch (Throwable th) {
            s.b(intern, m1631("錷ﹳ叽ﾚ錜\ufe2d厸ￎ錱︠厷\uffc1鍒︾厷\uffdf錏﹨叨ﾑ錋﹥叟ﾖ錈﹥另ﾬ錅ﹺ召\uffdf錉ﹲ叻ﾐ錞︠厨\uffde鍍︡厨\uffdf汶").intern() + th.toString());
        }
    }

    private b H() {
        h hVar;
        WeakReference<Context> weakReference = this.n;
        if (weakReference == null || weakReference.get() == null || this.n.get().getResources().getConfiguration().orientation != 1 || (hVar = this.f2501b) == null) {
            return null;
        }
        return hVar.o();
    }

    private void I() {
        if (A()) {
            h(!this.Q);
            if (!(this.n.get() instanceof Activity)) {
                s.b(m1631("錢﹡叽ﾖ錚﹥叟ﾖ錈﹥另ﾼ錃\ufe6e叽ﾍ錃\ufe6c句ﾚ錞").intern(), m1631("錏\ufe6f叧ﾋ錉ﹸ叽\uffdf錅ﹳ厩ﾑ錃ﹴ厩ﾞ錏ﹴ叠ﾉ錅ﹴ台ￓ鍌\ufe6e另ﾋ鍌ﹳ叼ﾏ錜\ufe6f叻ﾋ鍌ﹴ叡ﾖ錟︠可ﾊ錂﹣叽ﾖ錃\ufe6e厧").intern());
                return;
            }
            h hVar = this.f2501b;
            if (hVar != null) {
                hVar.b(this.f2502c.get());
                this.f2501b.b(false);
            }
            a(1);
            WeakReference<e> weakReference = this.v;
            e eVar = weakReference != null ? weakReference.get() : null;
            if (eVar != null) {
                eVar.a(this.Q);
            }
        }
    }

    private void J() {
        h hVar = this.f2501b;
        if (hVar != null) {
            hVar.c(0);
            this.f2501b.a(false, false);
            this.f2501b.b(false);
            this.f2501b.b();
            this.f2501b.d();
        }
    }

    private void K() {
        if (!this.U && this.I) {
            Context origApplicationContext = StubApp.getOrigApplicationContext(n.a().getApplicationContext());
            this.U = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(m1631("錍\ufe6e叭ﾍ錃﹩叭\uffd1錂﹥叽\uffd1錏\ufe6f叧ﾑ鍂﹃叆ﾱ錢﹅及ﾫ錥﹖叀ﾫ錵﹟及ﾷ錭﹎収ﾺ").intern());
            try {
                origApplicationContext.registerReceiver(this.S, intentFilter);
            } catch (Exception unused) {
            }
        }
    }

    private void L() {
        if (this.U && this.I) {
            Context origApplicationContext = StubApp.getOrigApplicationContext(n.a().getApplicationContext());
            this.U = false;
            try {
                origApplicationContext.unregisterReceiver(this.S);
            } catch (Exception unused) {
            }
        }
    }

    private boolean x() {
        String intern = m1631("錢﹡叽ﾖ錚﹥叟ﾖ錈﹥另ﾼ錃\ufe6e叽ﾍ錃\ufe6c句ﾚ錞").intern();
        s.b(intern, m1631("錞﹥叽ﾍ錕﹃另ﾊ錂ﹴ厴").intern() + this.G);
        int i2 = this.G;
        if (1 <= i2) {
            h hVar = this.f2501b;
            if (hVar != null) {
                hVar.w();
                this.f2501b.a(this.r, this.n, false);
            }
            return false;
        } else if (this.f2506g == null) {
            return false;
        } else {
            this.G = i2 + 1;
            s.b(intern, m1631("錅ﹳ叙ﾓ錍ﹹ叠ﾑ錋︽").intern() + this.f2506g.g() + m1631("鍀﹩叺ﾯ錍\ufe75叺ﾚ錈︽").intern() + this.f2506g.i() + m1631("鍀﹩叺ﾯ錞﹥叹ﾞ錞﹥叭ￂ").intern() + this.f2506g.k() + m1631("鍀﹩叺ﾬ錘﹡叻ﾋ錉﹤厴").intern() + this.f2506g.h());
            return !this.f2506g.g() || !this.f2506g.i() || !this.f2506g.k() || !this.f2506g.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        z();
        this.f2503d.postDelayed(this.L, 800L);
    }

    private void z() {
        this.f2503d.removeCallbacks(this.L);
    }

    /* renamed from: ًًًًٍَََُُُُُُّّٖٟٟٜٜٗٔ٘ٙ٘ٔٔٙ٘ٚٚ٘ٚٙٝٞٛٛٝ  reason: not valid java name and contains not printable characters */
    private static String m1631(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37740));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 65024));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21385));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍٍََُِِِّْْْٟٕٜٜٜٟٟٖٖٛ٘ٞٝٗٙٓٗ٘ٓٗٓٚٗٝٛٔ  reason: not valid java name and contains not printable characters */
    private static int m1632(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-87823364);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(Map<String, Object> map) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void f(b bVar, View view) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void l() {
        d dVar = this.f2506g;
        if (dVar != null) {
            dVar.c();
            this.f2506g = null;
        }
        if (!af.a(this.r) || this.M == 2) {
            this.f2501b.a(this.r, this.n, true);
        }
        ai aiVar = this.f2503d;
        if (aiVar != null) {
            aiVar.removeCallbacks(this.L);
            this.f2503d.removeCallbacks(this.K);
            this.f2503d.removeCallbacks(this.J);
            this.f2503d.removeCallbacksAndMessages(null);
        }
        z();
        List<Runnable> list = this.l;
        if (list != null) {
            list.clear();
        }
        if (this.s) {
            L();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long m() {
        return this.f2508i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long n() {
        if (t() == null) {
            return 0L;
        }
        return t().n();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long o() {
        d dVar = this.f2506g;
        if (dVar == null) {
            return 0L;
        }
        return dVar.o() + this.w;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long p() {
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public int q() {
        return com.bytedance.sdk.openadsdk.core.video.c.a.a(this.f2509j, this.f2510k);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long r() {
        return this.f2510k;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean s() {
        return this.x;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public d t() {
        return this.f2506g;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public h u() {
        return this.f2501b;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean v() {
        return this.z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean w() {
        return this.H;
    }

    @SuppressLint({"InflateParams"})
    private void b(Context context) {
        View view;
        EnumSet noneOf = EnumSet.noneOf(b.a.class);
        noneOf.add(b.a.f2493a);
        noneOf.add(b.a.f2497e);
        if (this.s) {
            view = c(context);
        } else {
            view = LayoutInflater.from(StubApp.getOrigApplicationContext(context.getApplicationContext())).inflate(z.f(context, m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳﹤召ﾋ錍﹩句ﾠ錀﹡台ﾐ錙ﹴ").intern()), (ViewGroup) null, false);
        }
        if (view != null) {
            if (this.s) {
                this.f2501b = new h(context, view, true, noneOf, this.r, this, a());
            } else {
                this.f2501b = new g(context, view, true, noneOf, this.r, this, false);
            }
            this.f2501b.a(this);
        }
    }

    private View c(Context context) {
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setId(z.e(context, m1631("錘ﹴ取ﾍ錃\ufe6f叽ﾠ錚﹩召ﾈ").intern()));
        relativeLayout.setBackgroundColor(-16777216);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout2.setId(z.e(context, m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳\ufe6c另ﾞ錈﹩叧ﾘ錳ﹲ召ﾋ錞ﹹ取ﾓ錍ﹹ另ﾊ錘").intern()));
        relativeLayout2.setBackgroundColor(0);
        relativeLayout2.setGravity(17);
        relativeLayout2.setLayoutParams(layoutParams);
        relativeLayout.addView(relativeLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        imageView.setId(z.e(context, m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳\ufe6c另ﾞ錈﹩叧ﾘ錳﹣另ﾉ錉ﹲ取ﾖ錁﹡叮ﾚ").intern()));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setLayoutParams(layoutParams2);
        relativeLayout2.addView(imageView);
        ProgressBar progressBar = new ProgressBar(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        progressBar.setId(z.e(context, m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳\ufe6c另ﾞ錈﹩叧ﾘ錳ﹰ叻ﾐ錋ﹲ召ﾌ錟").intern()));
        layoutParams3.addRule(13, -1);
        progressBar.setLayoutParams(layoutParams3);
        progressBar.setIndeterminateDrawable(z.c(context, m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳\ufe6c另ﾞ錈﹩叧ﾘ錳ﹰ叻ﾐ錋ﹲ召ﾌ錟﹟叫ﾞ錞").intern()));
        relativeLayout2.addView(progressBar);
        ImageView imageView2 = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        imageView2.setId(z.e(context, m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳ﹰ句ﾞ錕").intern()));
        layoutParams4.addRule(13, -1);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(z.d(context, m1631("錘ﹴ取ﾏ錀﹡台ﾠ錁\ufe6f叿ﾚ錎﹡叻ﾠ錘﹥叱ﾋ錜﹡叮ﾚ").intern()));
        imageView2.setVisibility(8);
        imageView2.setLayoutParams(layoutParams4);
        relativeLayout.addView(imageView2);
        ProgressBar progressBar2 = new ProgressBar(context, null, z.g(context, m1631("錘ﹴ取ﾨ錅﹤叮ﾚ錘﹟叙ﾍ錃\ufe67叻ﾚ錟ﹳ友ﾞ錞﹟叁ﾐ錞﹩右ﾐ錂ﹴ叨ﾓ").intern()));
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()));
        progressBar2.setMax(100);
        progressBar2.setId(z.e(context, m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳ﹰ叻ﾐ錋ﹲ召ﾌ錟").intern()));
        progressBar2.setBackgroundColor(0);
        progressBar2.setIndeterminateDrawable(null);
        progressBar2.setProgressDrawable(z.c(context, m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳ﹰ叻ﾐ錋ﹲ召ﾌ錟﹟叭ﾍ錍ﹷ叨ﾝ錀﹥").intern()));
        progressBar2.setVisibility(8);
        layoutParams5.addRule(12, -1);
        progressBar2.setLayoutParams(layoutParams5);
        relativeLayout.addView(progressBar2);
        ViewStub viewStub = new ViewStub(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        viewStub.setId(z.e(context, m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳﹡叭ﾠ錏\ufe6f叿ﾚ錞").intern()));
        viewStub.setLayoutParams(layoutParams6);
        viewStub.setLayoutResource(z.f(context, m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳﹡叭ﾠ錏\ufe6f叿ﾚ錞﹟句ﾞ錕\ufe6f叼ﾋ").intern()));
        relativeLayout.addView(viewStub);
        ViewStub viewStub2 = new ViewStub(context);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(13, -1);
        viewStub2.setId(z.e(context, m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳﹤叻ﾞ錛﹟句ﾞ錕\ufe6f叼ﾋ錳ﹶ叠ﾚ錛\ufe53叽ﾊ錎").intern()));
        viewStub2.setLayoutParams(layoutParams7);
        viewStub2.setLayoutResource(z.f(context, m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳﹤叻ﾞ錛﹟叫ﾋ錂﹟句ﾞ錕\ufe6f叼ﾋ").intern()));
        relativeLayout.addView(viewStub2);
        return relativeLayout;
    }

    public void d() {
        d dVar = this.f2506g;
        if (dVar != null) {
            dVar.b();
        }
    }

    public void e(long j2) {
        this.N = j2;
    }

    public boolean f() {
        d dVar = this.f2506g;
        return dVar != null && dVar.g();
    }

    public void g(boolean z) {
        h hVar = this.f2501b;
        if (hVar != null) {
            hVar.e();
        }
        h hVar2 = this.f2501b;
        if (hVar2 != null && z) {
            hVar2.u();
        }
        C();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void h() {
        d dVar = this.f2506g;
        if (dVar != null) {
            dVar.b();
        }
        if (!this.q && this.p) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                String intern = m1631("錥ﹳ及ﾞ錂﹌另ﾞ錈﹐叨ﾊ錟﹥叅ﾐ錋").intern();
                String intern2 = m1631("錟ﹰ取ﾒ錙\ufe6c叽ﾖ錳ﹳ叠ﾑ錋\ufe6c召ﾠ錍ﹰ叹ﾠ錈﹡叽ﾞ錳﹣句ﾞ錟ﹳ").intern();
                if (com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2, intern, true)) {
                    com.bytedance.sdk.openadsdk.c.d.a(this.n.get(), this.r, this.u, m1631("錊﹥召ﾛ錳ﹰ叨ﾊ錟﹥").intern(), o(), q(), c());
                }
                com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2, intern, (Boolean) true);
                return;
            }
            if (t.a().b()) {
                com.bytedance.sdk.openadsdk.c.d.a(this.n.get(), this.r, this.u, m1631("錊﹥召ﾛ錳ﹰ叨ﾊ錟﹥").intern(), o(), q(), c());
            }
            t.a().a(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void i() {
        d dVar = this.f2506g;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void j() {
        h hVar = this.f2501b;
        if (hVar != null) {
            hVar.e();
        }
        h hVar2 = this.f2501b;
        if (hVar2 != null) {
            hVar2.u();
        }
        C();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void k() {
        a(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void e(b bVar, View view) {
        a(bVar, view, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void f(boolean z) {
        this.I = z;
    }

    public void a(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        h hVar = this.f2501b;
        if (hVar != null) {
            hVar.a(drawVideoListener);
        }
    }

    public void d(long j2) {
        this.f2508i = j2;
        long j3 = this.f2509j;
        long j4 = this.f2508i;
        if (j3 <= j4) {
            j3 = j4;
        }
        this.f2509j = j3;
        h hVar = this.f2501b;
        if (hVar != null) {
            hVar.e();
        }
        d dVar = this.f2506g;
        if (dVar != null) {
            dVar.a(true, this.f2508i, !this.t);
            y();
        }
    }

    public boolean e() {
        d dVar = this.f2506g;
        return dVar == null || dVar.l();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void e(boolean z) {
        this.B = z;
    }

    public void a(int i2, int i3) {
        if (i2 != 0 && i3 != 0) {
            this.E = i2;
            this.F = i3;
            s.b(m1631("錢﹡叽ﾖ錚﹥叟ﾖ錈﹥另ﾼ錃\ufe6e叽ﾍ錃\ufe6c句ﾚ錞").intern(), m1631("錛﹩叭ﾋ錄︽").intern() + i2 + m1631("錄﹥叠ﾘ錄ﹴ厴").intern() + i3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void g() {
        if (u.c(n.a()) != 0) {
            l();
            a(this.r.t().g(), this.r.G(), this.E, this.F, null, this.r.J(), 0L, b());
            d(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(c.AbstractC0066c cVar) {
        this.C = new WeakReference<>(cVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean a(String str, String str2, int i2, int i3, List<String> list, String str3, long j2, boolean z) {
        String intern = m1631("錘﹡叮ﾠ錚﹩叭ﾚ錃﹟叹ﾓ錍ﹹ").intern();
        s.b(intern, m1631("錷ﹶ叠ﾛ錉\ufe6f叔\uffdf錟ﹴ叨ﾍ錘︠叇ﾞ錘﹩叿ﾚ錺﹩叭ﾚ錃﹃另ﾑ錘ﹲ另ﾓ錀﹥叻ￜ錜\ufe6c叨ﾆ錺﹩叭ﾚ錃﹕叻ﾓ鍌﹡叧ﾛ鍌ﹶ叠ﾛ錉\ufe6f厩ﾊ錞\ufe6c厩ﾖ錟︠厳\ufff2鍦").intern() + str);
        if (TextUtils.isEmpty(str)) {
            s.e(intern, m1631("錷ﹶ叠ﾛ錉\ufe6f叔\uffdf錜\ufe6c叨ﾆ鍌ﹶ叠ﾛ錉\ufe6f厩ﾌ錘\ufe6f叹\uffdf鍀︠叫ﾚ錏﹡叼ﾌ錉︠叧ﾐ鍌ﹶ叠ﾛ錉\ufe6f厩ﾖ錂﹦另").intern());
            return false;
        }
        this.t = z;
        this.f2508i = j2;
        if (j2 <= 0) {
            this.q = false;
            this.p = false;
        }
        if (j2 > 0) {
            this.f2508i = j2;
            long j3 = this.f2509j;
            long j4 = this.f2508i;
            if (j3 <= j4) {
                j3 = j4;
            }
            this.f2509j = j3;
        }
        h hVar = this.f2501b;
        if (hVar != null) {
            hVar.e();
            if (this.M == 0) {
                this.f2501b.d();
            }
            this.f2501b.c(i2, i3);
            this.f2501b.c(this.f2502c.get());
            this.f2501b.a(i2, i3);
        }
        if (this.f2506g == null) {
            this.f2506g = new d(this.f2503d);
        }
        s.b(intern, m1631("錷ﹶ叠ﾛ錉\ufe6f叔\uffdf錂﹥叾\uffdf錡﹥叭ﾖ錍﹐句ﾞ錕﹥叻").intern());
        this.f2505f = 0L;
        try {
            a(str);
            return true;
        } catch (Exception e2) {
            s.e(intern, m1631("錷ﹶ叠ﾛ錉\ufe6f叔\uffdf錅\ufe6e叿ﾐ錇﹥厩ﾱ錍ﹴ叠ﾉ錉﹖叠ﾛ錉\ufe6f及ﾐ錂ﹴ叻ﾐ錀\ufe6c召ﾍ鍏ﹰ句ﾞ錕﹖叠ﾛ錉\ufe6f厩ﾜ錍\ufe75叺ﾚ鍌﹥叱ﾜ錉ﹰ叽ﾖ錃\ufe6e厩ￅ").intern() + e2.toString());
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void d(b bVar, View view) {
        if (this.Q) {
            h(false);
            h hVar = this.f2501b;
            if (hVar != null) {
                hVar.b(this.f2502c.get());
            }
            a(1);
            return;
        }
        a(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void b(boolean z) {
        this.s = z;
        h hVar = this.f2501b;
        if (hVar != null) {
            hVar.c(z);
        }
    }

    private void h(boolean z) {
        this.Q = z;
    }

    private boolean d(int i2) {
        k kVar;
        int c2 = u.c(n.a());
        if (c2 == 0) {
            h();
            this.x = true;
            h hVar = this.f2501b;
            if (hVar != null) {
                hVar.a(this.r, this.n, false);
            }
        }
        if (c2 != 4 && c2 != 0) {
            h hVar2 = this.f2501b;
            if (hVar2 != null) {
                hVar2.e();
            }
            h();
            this.x = true;
            this.y = false;
            h hVar3 = this.f2501b;
            if (!(hVar3 == null || (kVar = this.r) == null)) {
                return hVar3.a(i2, kVar.t());
            }
        } else if (c2 == 4) {
            this.x = false;
            h hVar4 = this.f2501b;
            if (hVar4 != null) {
                hVar4.q();
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void b(long j2) {
        this.w = j2;
    }

    public boolean b() {
        return this.t;
    }

    private void b(int i2) {
        h hVar;
        this.M++;
        if (A() && (hVar = this.f2501b) != null) {
            hVar.w();
            c.a aVar = this.f2507h;
            if (aVar != null) {
                aVar.a(this.f2505f, com.bytedance.sdk.openadsdk.core.video.c.a.a(this.f2508i, this.f2510k));
            }
            this.f2505f = System.currentTimeMillis() - this.f2504e;
            if (!af.a(this.r) || this.M >= 2) {
                this.f2501b.a(this.r, this.n, true);
            }
            if (!this.q) {
                com.bytedance.sdk.openadsdk.c.d.a(this.n.get(), this.r, this.u, m1631("錊﹥召ﾛ錳\ufe6f叿ﾚ錞").intern(), o(), 100, c());
                this.q = true;
                long j2 = this.f2510k;
                a(j2, j2);
                long j3 = this.f2510k;
                this.f2508i = j3;
                this.f2509j = j3;
            }
            if (!this.s && this.Q) {
                e(this.f2501b, null);
            }
            this.z = true;
            if (af.a(this.r) && this.M < 2) {
                g();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(long j2) {
        this.f2508i = j2;
        long j3 = this.f2509j;
        long j4 = this.f2508i;
        if (j3 <= j4) {
            j3 = j4;
        }
        this.f2509j = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Context context) {
        int c2 = u.c(context);
        a(context, c2);
        if (c2 == 4) {
            this.x = false;
        }
    }

    public boolean a() {
        return this.s;
    }

    private void a(String str) {
        String intern = m1631("錘﹡叮ﾠ錚﹩叭ﾚ錃﹟叹ﾓ錍ﹹ").intern();
        s.b(intern, m1631("錷ﹶ叠ﾛ錉\ufe6f叔\uffdf錢﹡叽ﾖ錚﹥叟ﾖ錈﹥另ﾼ錃\ufe6e叽ﾍ錃\ufe6c句ﾚ錞︣叹ﾓ錍ﹹ叟ﾖ錈﹥另\uffdf錄﹡叺\uffdf錅\ufe6e叿ﾐ錇﹥厩\uffde").intern());
        if (this.f2506g != null) {
            com.bytedance.sdk.openadsdk.core.video.a.a aVar = new com.bytedance.sdk.openadsdk.core.video.a.a();
            aVar.f2436a = str;
            k kVar = this.r;
            if (kVar != null) {
                if (kVar.t() != null) {
                    aVar.f2439d = this.r.t().j();
                }
                aVar.f2437b = String.valueOf(af.d(this.r.J()));
            }
            aVar.f2438c = 0;
            this.f2506g.a(aVar);
            s.b(intern, m1631("錷ﹶ叠ﾛ錉\ufe6f叔\uffdf錡﹥叭ﾖ錍﹐句ﾞ錕﹥叻ﾯ錞\ufe6f叱ﾆ鍌﹨叨ﾌ鍌ﹳ召ﾋ錨﹡叽ﾞ錿\ufe6f叼ﾍ錏﹥厩\uffde").intern());
        }
        this.f2504e = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str)) {
            this.f2501b.d(8);
            this.f2501b.d(0);
            a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.f.1
                /* renamed from: ًًًًٌٌٌٌٍٍَُُُُِّْْٟٙٓٚٔٔٞٚٛٗٚٗٝٞٗ٘ٝٔ٘ٗٙ  reason: not valid java name and contains not printable characters */
                private static String m1633(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 46255));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 18759));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 28191));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌٍٍٍَُُِِّّْْٖٜٕٖٖٖٖٖٕ٘ٝٗٛٚٚٞٔٓٔٔٗٗٝٓٛٝٛ  reason: not valid java name and contains not printable characters */
                private static int m1634(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-2010242279);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    f.this.f2504e = System.currentTimeMillis();
                    f.this.f2501b.c(0);
                    if (f.this.f2506g != null && f.this.f2508i == 0) {
                        f.this.f2506g.a(true, 0L, !f.this.t);
                    } else if (f.this.f2506g != null) {
                        f.this.f2506g.a(true, f.this.f2508i, !f.this.t);
                    }
                    if (f.this.f2503d != null) {
                        f.this.f2503d.postDelayed(f.this.J, 100L);
                    }
                    f.this.y();
                }
            });
        }
        if (this.s) {
            K();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void d(boolean z) {
        this.z = z;
    }

    private void b(Runnable runnable) {
        if (this.l == null) {
            this.l = Collections.synchronizedList(new ArrayList());
        }
        this.l.add(runnable);
    }

    private void b(int i2, int i3) {
        if (this.r != null) {
            boolean f2 = f();
            String intern = f2 ? m1631("錜\ufe6c叨ﾆ錳﹥叻ﾍ錃ﹲ").intern() : m1631("錜\ufe6c叨ﾆ錳ﹳ叽ﾞ錞ﹴ取ﾚ錞ﹲ另ﾍ").intern();
            Map<String, Object> a2 = af.a(this.r, i2, i3, t());
            if (f2) {
                a2.put(m1631("錈\ufe75叻ﾞ錘﹩另ﾑ").intern(), Long.valueOf(o()));
                a2.put(m1631("錜﹥叻ﾜ錉\ufe6e叽").intern(), Integer.valueOf(q()));
                a2.put(m1631("錎\ufe75可ﾙ錉ﹲ叺ﾠ錘﹩古ﾚ").intern(), Long.valueOf(n()));
            }
            com.bytedance.sdk.openadsdk.c.d.k(this.n.get(), this.r, this.u, intern, a2);
        }
    }

    public f(Context context, ViewGroup viewGroup, k kVar, String str) {
        boolean z = false;
        this.u = m1631("錉\ufe6d叫ﾚ錈﹥叭ﾠ錍﹤").intern();
        this.E = 0;
        this.F = 0;
        this.T = 1;
        this.T = u.c(context);
        try {
            this.E = viewGroup.getWidth();
            this.F = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        this.f2502c = new WeakReference<>(viewGroup);
        this.u = str;
        this.n = new WeakReference<>(context);
        this.r = kVar;
        b(context);
        this.o = Build.VERSION.SDK_INT >= 17 ? true : z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(b bVar, int i2) {
        if (this.f2506g != null) {
            z();
        }
        h hVar = this.f2501b;
        if (hVar != null) {
            hVar.c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(e eVar) {
        this.v = new WeakReference<>(eVar);
    }

    private void a(Runnable runnable) {
        if (runnable != null) {
            if (!this.f2501b.k() || !this.m) {
                b(runnable);
            } else {
                runnable.run();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(b bVar, View view) {
        b(bVar, view, false, false);
    }

    public void b(b bVar, View view, boolean z, boolean z2) {
        if (A()) {
            h(!this.Q);
            if (!(this.n.get() instanceof Activity)) {
                s.b(m1631("錢﹡叽ﾖ錚﹥叟ﾖ錈﹥另ﾼ錃\ufe6e叽ﾍ錃\ufe6c句ﾚ錞").intern(), m1631("錏\ufe6f叧ﾋ錉ﹸ叽\uffdf錅ﹳ厩ﾑ錃ﹴ厩ﾞ錏ﹴ叠ﾉ錅ﹴ台ￓ鍌\ufe6e另ﾋ鍌ﹳ叼ﾏ錜\ufe6f叻ﾋ鍌ﹴ叡ﾖ錟︠可ﾊ錂﹣叽ﾖ錃\ufe6e厧").intern());
                return;
            }
            if (this.Q) {
                a(z ? 8 : 0);
                h hVar = this.f2501b;
                if (hVar != null) {
                    hVar.a(this.f2502c.get());
                    this.f2501b.b(false);
                }
            } else {
                a(1);
                h hVar2 = this.f2501b;
                if (hVar2 != null) {
                    hVar2.b(this.f2502c.get());
                    this.f2501b.b(false);
                }
            }
            WeakReference<e> weakReference = this.v;
            e eVar = weakReference != null ? weakReference.get() : null;
            if (eVar != null) {
                eVar.a(this.Q);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(c.a aVar) {
        this.f2507h = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(boolean z) {
        if (this.s) {
            this.N = o();
        }
        if (!this.q && this.p) {
            if (z) {
                com.bytedance.sdk.openadsdk.c.d.a(this.n.get(), this.r, this.u, m1631("錊﹥召ﾛ錳﹢叻ﾚ錍﹫").intern(), this.N, q(), c());
                this.q = false;
            } else {
                com.bytedance.sdk.openadsdk.c.d.a(this.n.get(), this.r, this.u, m1631("錊﹥召ﾛ錳ﹰ叨ﾊ錟﹥").intern(), this.N, q(), c());
            }
        }
        l();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void c(long j2) {
        this.f2510k = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void c(boolean z) {
        this.t = z;
        d dVar = this.f2506g;
        if (dVar != null) {
            dVar.a(z);
        }
    }

    protected Map<String, Object> c() {
        return af.a(this.r, n(), t());
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void c(b bVar, View view) {
        h hVar = this.f2501b;
        if (hVar != null) {
            hVar.g();
        }
        a(true);
    }

    private boolean c(int i2) {
        return this.f2501b.b(i2);
    }

    private boolean c(int i2, int i3) {
        s.b(m1631("錸﹔叟ﾖ錈﹥另ﾳ錍\ufe6e叭ﾖ錂\ufe67叙ﾞ錋﹥又ﾜ錘﹩叿ﾖ錘ﹹ").intern(), m1631("錣\ufe6e双ﾍ錞\ufe6f叻\uffdf鍁︠双ﾍ錞\ufe6f叻\uffdf錏\ufe6f叭ﾚ鍖︠").intern() + i2 + m1631("鍌﹅叱ﾋ錞﹡厩ﾜ錃﹤召ￅ鍌").intern() + i3);
        boolean z = i2 == -1010 || i2 == -1007 || i2 == -1004 || i2 == -110 || i2 == 100 || i2 == 200;
        if (i3 == 1 || i3 == 700 || i3 == 800) {
            return true;
        }
        return z;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        WeakReference<Context> weakReference;
        WeakReference<a> weakReference2;
        if (this.f2501b != null && message != null && (weakReference = this.n) != null && weakReference.get() != null) {
            int i2 = message.what;
            if (i2 == 108) {
                Object obj = message.obj;
                if ((obj instanceof Long) && ((Long) obj).longValue() > 0) {
                    this.f2510k = ((Long) message.obj).longValue();
                }
            } else if (i2 != 109) {
                String intern = m1631("錢﹡叽ﾖ錚﹥叟ﾖ錈﹥另ﾼ錃\ufe6e叽ﾍ錃\ufe6c句ﾚ錞").intern();
                if (i2 == 308) {
                    s.e(intern, m1631("\uf7c1鬾ס赉\uf36d꿺욐\uffdf錿﹔又ﾫ錳﹅叛ﾭ錣﹒厩ￍ鍜︰厩쿾ꍭ츁授쿾ꍭ츁").intern());
                    E();
                    b(g.k0.i.k.HTTP_PERM_REDIRECT, 0);
                } else if (i2 != 309) {
                    switch (i2) {
                        case 302:
                            b(i2);
                            return;
                        case 303:
                            int i3 = message.arg1;
                            int i4 = message.arg2;
                            b(i3, i4);
                            s.e(intern, m1631("錯﹁叅ﾳ錮﹁及ﾴ錳﹏叇ﾠ錩﹒叛ﾰ錾츁授ﾝ錉﹦另ﾍ錉︠叠ﾌ錺﹩叭ﾚ錃﹐句ﾞ錕﹩叧ﾘꍭ츁授쿾ꍭ").intern());
                            if (!f() || i4 == -1004) {
                                s.e(intern, m1631("슖欙އ\uffdf錉ﹲ叻ﾐ錞﹣另ﾛ錉\ufe2c召ﾇ錘ﹲ叨쿾ꍭ츁授쿾ꍭ츁").intern() + i3 + m1631("鍀").intern() + i4);
                                if (c(i3, i4)) {
                                    s.e(intern, m1631("슖欙އꎪ\uea56胓㐕枊ꍭ츁授쿾ꍭ츁授").intern());
                                    this.f2501b.a(this.r, this.n, false);
                                    d(true);
                                    l();
                                }
                                h hVar = this.f2501b;
                                if (hVar != null) {
                                    hVar.w();
                                }
                                c.a aVar = this.f2507h;
                                if (aVar != null) {
                                    aVar.b(this.f2505f, com.bytedance.sdk.openadsdk.core.video.c.a.a(this.f2508i, this.f2510k));
                                }
                                WeakReference<c.AbstractC0066c> weakReference3 = this.C;
                                if (weakReference3 != null && weakReference3.get() != null && !f()) {
                                    this.C.get().a(i3, i4);
                                    return;
                                }
                                return;
                            }
                            return;
                        case 304:
                            int i5 = message.arg1;
                            h hVar2 = this.f2501b;
                            if (hVar2 != null) {
                                if (i5 == 3 || i5 == 702) {
                                    this.f2501b.w();
                                    this.f2503d.removeCallbacks(this.f2500a);
                                    this.H = false;
                                } else if (i5 == 701) {
                                    hVar2.t();
                                    this.f2503d.postDelayed(this.f2500a, 8000L);
                                    this.H = true;
                                }
                            }
                            if (this.o && i5 == 3) {
                                if (!(!this.s || (weakReference2 = this.D) == null || weakReference2.get() == null)) {
                                    this.D.get().e();
                                }
                                this.f2503d.removeCallbacks(this.f2500a);
                            }
                            if (this.o && i5 == 3) {
                                D();
                                return;
                            }
                            return;
                        case 305:
                            WeakReference<c.AbstractC0066c> weakReference4 = this.C;
                            if (!(weakReference4 == null || weakReference4.get() == null)) {
                                this.C.get().f();
                            }
                            ai aiVar = this.f2503d;
                            if (aiVar != null) {
                                aiVar.removeCallbacks(this.K);
                            }
                            if (!this.o) {
                                D();
                            }
                            h hVar3 = this.f2501b;
                            if (hVar3 != null) {
                                hVar3.w();
                            }
                            this.f2503d.removeCallbacks(this.f2500a);
                            return;
                        case 306:
                            h hVar4 = this.f2501b;
                            if (hVar4 != null) {
                                hVar4.w();
                                return;
                            }
                            return;
                        default:
                            switch (i2) {
                                case 311:
                                    G();
                                    return;
                                case 312:
                                    if (x()) {
                                        s.e(intern, m1631("錯﹁叅ﾳ錮﹁及ﾴ錳﹏叇ﾠ錾﹅叝ﾭ錵﹟叟ﾶ錨﹅叆ﾠ錸﹉叄ﾺ鍁\ufe2e厧\uffd1鍂濍\ud85c\uffd1鍂\ufe2e厧").intern());
                                        l();
                                        this.f2506g = null;
                                        a(this.r.t().g(), this.r.G(), this.E, this.F, null, this.r.J(), 0L, b());
                                        return;
                                    }
                                    s.c(intern, m1631("\udd61郡\ude3a颞\udd9aČ㙩錪ʡ痕").intern());
                                    return;
                                case 313:
                                    F();
                                    return;
                                case 314:
                                    try {
                                        ((Boolean) message.obj).booleanValue();
                                    } catch (Throwable unused) {
                                    }
                                    this.O = SystemClock.elapsedRealtime();
                                    return;
                                default:
                                    return;
                            }
                    }
                } else {
                    s.c(intern, m1631("錿\ufe53叄ﾚ錈﹩叨ﾯ錀﹡台ﾚ錞﹗叻ﾞ錜ﹰ召ﾍ鍌濊㚷녹ꍮ츂掋쿽ꍮ").intern());
                }
            } else {
                Object obj2 = message.obj;
                if (obj2 instanceof Long) {
                    this.f2508i = ((Long) obj2).longValue();
                    long j2 = this.f2509j;
                    long j3 = this.f2508i;
                    if (j2 <= j3) {
                        j2 = j3;
                    }
                    this.f2509j = j2;
                    a(this.f2508i, this.f2510k);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(b bVar, SurfaceHolder surfaceHolder) {
        this.m = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(b bVar, SurfaceTexture surfaceTexture) {
        this.m = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, View view) {
        if (this.f2506g != null && A()) {
            if (this.f2506g.g()) {
                h();
                this.f2501b.b(true, false);
                this.f2501b.c();
            } else if (!this.f2506g.i()) {
                h hVar = this.f2501b;
                if (hVar != null) {
                    hVar.c(this.f2502c.get());
                }
                d(this.f2508i);
                h hVar2 = this.f2501b;
                if (hVar2 != null) {
                    hVar2.b(false, false);
                }
            } else {
                g(false);
                h hVar3 = this.f2501b;
                if (hVar3 != null) {
                    hVar3.b(false, false);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, int i2) {
        if (this.f2506g != null) {
            y();
            a(this.R, c(i2));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, int i2, boolean z) {
        if (A()) {
            long l = (((float) (i2 * this.f2510k)) * 1.0f) / z.l(this.n.get(), m1631("錘ﹴ取ﾉ錅﹤召ﾐ錳ﹰ叻ﾐ錋ﹲ召ﾌ錟﹟古ﾞ錔").intern());
            if (this.f2510k > 0) {
                this.R = (int) l;
            } else {
                this.R = 0L;
            }
            h hVar = this.f2501b;
            if (hVar != null) {
                hVar.a(this.R);
            }
        }
    }

    private void a(long j2, long j3) {
        this.f2508i = j2;
        this.f2510k = j3;
        this.f2501b.a(j2, j3);
        this.f2501b.a(com.bytedance.sdk.openadsdk.core.video.c.a.a(j2, j3));
        try {
            if (this.f2507h != null) {
                this.f2507h.a(j2, j3);
            }
        } catch (Throwable th) {
            s.c(m1631("錢﹡叽ﾖ錚﹥叟ﾖ錈﹥另ﾼ錃\ufe6e叽ﾍ錃\ufe6c句ﾚ錞").intern(), m1631("錃\ufe6e叙ﾍ錃\ufe67叻ﾚ錟ﹳ叜ﾏ錈﹡叽ﾚ鍌﹥叻ﾍ錃ﹲ厳\uffdf").intern(), th);
        }
    }

    public void a(int i2) {
        if (A()) {
            boolean z = i2 == 0 || i2 == 8;
            Context context = this.n.get();
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                try {
                    activity.setRequestedOrientation(i2);
                } catch (Throwable unused) {
                }
                if (!z) {
                    activity.getWindow().setFlags(1024, 1024);
                } else {
                    activity.getWindow().clearFlags(1024);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, View view, boolean z, boolean z2) {
        if (this.s) {
            h();
        }
        if (z && !this.s && !e()) {
            this.f2501b.b(!f(), false);
            this.f2501b.a(z2, true, false);
        }
        d dVar = this.f2506g;
        if (dVar == null || !dVar.g()) {
            this.f2501b.c();
            return;
        }
        this.f2501b.c();
        this.f2501b.b();
    }

    public void a(b bVar, View view, boolean z) {
        I();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, SurfaceHolder surfaceHolder) {
        this.m = true;
        d dVar = this.f2506g;
        if (dVar != null) {
            dVar.a(surfaceHolder);
            B();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(b bVar, SurfaceTexture surfaceTexture) {
        this.m = true;
        d dVar = this.f2506g;
        if (dVar != null) {
            dVar.a(surfaceTexture);
            B();
        }
    }

    private void a(long j2, boolean z) {
        if (this.f2506g != null) {
            if (z) {
                J();
            }
            this.f2506g.a(j2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.d
    public void a(e.a aVar, String str) {
        int i2 = AnonymousClass7.f2517a[aVar.ordinal()];
        if (i2 == 1) {
            h();
        } else if (i2 == 2) {
            a(true);
        } else if (i2 == 3) {
            j();
            this.x = false;
            this.y = true;
        }
    }

    private void a(Context context, int i2) {
        if (A() && context != null && this.T != i2) {
            this.T = i2;
            if (!(i2 == 4 || i2 == 0)) {
                this.y = false;
            }
            if (!this.y && !v()) {
                d(2);
            }
            WeakReference<a> weakReference = this.D;
            if (weakReference != null && weakReference.get() != null) {
                this.D.get().a(this.T);
            }
        }
    }

    public void a(Context context) {
        int c2 = u.c(context);
        a(context, c2);
        if (c2 == 4) {
            this.x = false;
            j();
        }
    }

    public void a(a aVar) {
        this.D = new WeakReference<>(aVar);
    }
}
